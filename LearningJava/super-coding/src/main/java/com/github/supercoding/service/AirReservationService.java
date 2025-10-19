package com.github.supercoding.service;


import com.github.supercoding.repository.airlineTicket.AirlineTicket;
import com.github.supercoding.repository.airlineTicket.AirlineTicketAndFlightInfo;
import com.github.supercoding.repository.airlineTicket.AirlineTicketRepository;
import com.github.supercoding.repository.passenger.Passenger;
import com.github.supercoding.repository.passenger.PassengerRepository;
import com.github.supercoding.repository.reservations.Reservation;
import com.github.supercoding.repository.reservations.ReservationRepository;
import com.github.supercoding.repository.users.UserEntity;
import com.github.supercoding.repository.users.UserRepository;
import com.github.supercoding.service.mapper.TicketMapper;
import com.github.supercoding.web.dto.airline.ReservationRequest;
import com.github.supercoding.web.dto.airline.ReservationResult;
import com.github.supercoding.web.dto.airline.Ticket;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

// @Service: 이 클래스가 비즈니스 로직을 담당하는 서비스 계층의 컴포넌트임을 Spring 컨테이너에 알립니다.
@Service
public class AirReservationService {

    // --- 의존성 주입(Dependency Injection)을 위한 필드 선언 ---
    // 각 Repository는 데이터베이스의 특정 테이블에 접근하는 역할을 합니다.
    private UserRepository userRepository;
    private AirlineTicketRepository airlineTicketRepository;
    private PassengerRepository passengerReposiotry; // 'repository'의 오타가 있지만, 코드 동작에는 영향이 없습니다.
    private ReservationRepository reservationRepository;

    // 생성자: Spring이 이 클래스의 인스턴스를 생성할 때, 필요한 Repository 구현체들을 자동으로 주입(Injection)해줍니다.
    public AirReservationService(UserRepository userRepository, AirlineTicketRepository airlineTicketRepository, PassengerRepository passengerReposiotry, ReservationRepository reservationRepository) {
        this.userRepository = userRepository;
        this.airlineTicketRepository = airlineTicketRepository;
        this.passengerReposiotry = passengerReposiotry;
        this.reservationRepository = reservationRepository;
    }

    /**
     * 특정 사용자가 선호하는 여행지의 항공권을 조회하는 메소드입니다.
     * @param userId 사용자 ID
     * @param ticketType 항공권 종류 (예: "왕복", "편도")
     * @return 조회된 항공권 정보를 담은 Ticket DTO 리스트
     */
    public List<Ticket> findUserFavoritePlaceTickets(Integer userId, String ticketType) {
        // 1. 사용자 ID로 사용자 정보를 조회합니다.
        UserEntity userEntity = userRepository.findUserById(userId);
        // 2. 조회된 사용자 정보에서 선호하는 여행지를 가져옵니다.
        String likePlace = userEntity.getLikeTravelPlace();

        // 3. 선호 여행지와 항공권 종류를 조건으로 항공권 목록을 데이터베이스에서 조회합니다.
        List<AirlineTicket> airlineTickets
                = airlineTicketRepository.findAllAirlineTicketsWithPlaceAndTicketType(likePlace, ticketType);

        // 4. 조회된 AirlineTicket 엔티티 리스트를 Ticket DTO 리스트로 변환합니다.
        //    - stream()으로 리스트를 스트림으로 변환합니다.
        //    - map()을 사용하여 각 AirlineTicket 객체를 TicketMapper를 통해 Ticket DTO로 매핑합니다.
        //    - collect()로 변환된 Ticket DTO들을 새로운 리스트로 수집합니다.
        List<Ticket> tickets = airlineTickets.stream().map(TicketMapper.INSTANCE::airlineTicketToTicket).collect(Collectors.toList());
        return tickets;
    }

    // @Transactional: 이 메소드 전체를 하나의 트랜잭션으로 묶습니다.
    // 메소드 내의 모든 데이터베이스 작업이 성공적으로 완료되어야 최종 커밋(commit)되고,
    // 중간에 예외가 발생하면 모든 작업이 롤백(rollback)됩니다.
    // transactionManager = "tm2": 여러 트랜잭션 관리자 중 'tm2'(JdbcConfig에 정의됨)를 사용하도록 지정합니다.
    @Transactional(transactionManager = "tm2")
    public ReservationResult makeReservation(ReservationRequest reservationRequest) {
        // 1. 요청 DTO에서 사용자 ID와 항공권 ID를 가져옵니다.
        Integer userId = reservationRequest.getUserId();
        Integer airlineTicketId= reservationRequest.getAirlineTicketId();

        // 2. 사용자 ID를 이용해 승객(Passenger) 정보를 조회합니다.
        Passenger passenger = passengerReposiotry.findPassengerByUserId(userId);
        Integer passengerId= passenger.getPassengerId();

        // 3. 항공권 ID로 항공권과 항공편의 상세 정보(가격 등)를 조회합니다.
        List<AirlineTicketAndFlightInfo> airlineTicketAndFlightInfos
                = airlineTicketRepository.findAllAirLineTicketAndFlightInfo(airlineTicketId);

        // 4. 조회된 승객 ID와 항공권 ID로 새로운 예약(Reservation) 객체를 생성합니다.
        Reservation reservation = new Reservation(passengerId, airlineTicketId);
        // 5. 생성된 예약 정보를 데이터베이스에 저장하고, 성공 여부를 반환받습니다.
        Boolean isSuccess = reservationRepository.saveReservation(reservation);

        // 6. 예약 결과를 담을 DTO(ReservationResult)를 생성하기 위해 정보를 가공합니다.
        //    - 항공편 정보 리스트에서 각 가격(price, charge)을 추출하여 리스트로 만듭니다.
        List<Integer> prices = airlineTicketAndFlightInfos.stream().map(AirlineTicketAndFlightInfo::getPrice).collect(Collectors.toList());
        List<Integer> charges = airlineTicketAndFlightInfos.stream().map(AirlineTicketAndFlightInfo::getCharge).collect(Collectors.toList());
        //    - 세금(tax)과 총가격(totalPrice)은 첫 번째 정보에서 가져옵니다.
        //      (findFirst().get()은 결과가 없을 경우 예외를 발생시킬 수 있습니다.)
        Integer tax = airlineTicketAndFlightInfos.stream().map(AirlineTicketAndFlightInfo::getTax).findFirst().get();
        Integer totalPrice = airlineTicketAndFlightInfos.stream().map(AirlineTicketAndFlightInfo::getTotalPrice).findFirst().get();

        // 7. 최종 예약 결과 DTO를 생성하여 반환합니다.
        return new ReservationResult(prices, charges, tax, totalPrice, isSuccess);
    }
}
