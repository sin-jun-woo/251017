package com.github.supercoding.web.controller;


import com.github.supercoding.service.AirReservationService;
import com.github.supercoding.web.dto.airline.ReservationRequest;
import com.github.supercoding.web.dto.airline.ReservationResult;
import com.github.supercoding.web.dto.airline.Ticket;
import com.github.supercoding.web.dto.airline.TicketResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController: 이 클래스가 RESTful 웹 서비스의 컨트롤러임을 나타냅니다.
// 이 어노테이션이 붙은 클래스의 모든 메소드는 기본적으로 @ResponseBody를 포함하게 되어,
// 반환되는 객체가 자동으로 JSON 형태로 변환되어 HTTP 응답 본문에 담깁니다.
@RestController
// @RequestMapping: 이 컨트롤러의 모든 핸들러 메소드에 대한 공통 URL 경로를 지정합니다.
// 여기서는 모든 요청 경로가 "/v1/api/air-reservation"으로 시작됩니다.
@RequestMapping("/v1/api/air-reservation")
public class AirReservationController {

    // 비즈니스 로직을 처리할 AirReservationService를 의존성으로 선언합니다.
    // final로 선언하지 않았지만, 생성자를 통해 주입받습니다.
    private AirReservationService airReservationService;

    // 생성자: Spring의 의존성 주입(DI)을 통해 AirReservationService의 인스턴스를 주입받습니다.
    // Spring 컨테이너가 이 컨트롤러를 생성할 때, 등록된 AirReservationService 빈(Bean)을 자동으로 전달해줍니다.
    public AirReservationController(AirReservationService airReservationService) {
        this.airReservationService = airReservationService;
    }

    // @GetMapping: HTTP GET 요청을 처리하는 메소드임을 나타냅니다.
    // "/tickets" 경로에 대한 GET 요청을 이 메소드가 처리합니다.
    // 최종 URL: /v1/api/air-reservation/tickets
    @GetMapping("/tickets")
    // @RequestParam: URL의 쿼리 파라미터(query parameter)를 메소드의 매개변수와 바인딩합니다.
    // 예: /tickets?user-Id=1&airline-ticket-type=왕복
    public TicketResponse findAirlineTickets(@RequestParam("user-Id") Integer userId,
                                             @RequestParam("airline-ticket-type") String ticketType ){
        // 1. AirReservationService의 메소드를 호출하여 비즈니스 로직을 수행합니다.
        //    사용자 ID와 티켓 타입을 전달하여 해당하는 항공권 목록을 조회합니다.
        List<Ticket> tickets = airReservationService.findUserFavoritePlaceTickets(userId, ticketType);
        // 2. 조회된 항공권 리스트(List<Ticket>)를 응답용 DTO인 TicketResponse 객체로 감싸서 반환합니다.
        //    @RestController에 의해 이 객체는 JSON 형식으로 변환되어 클라이언트에게 응답됩니다.
        return new TicketResponse(tickets);
    }

    // @PostMapping: HTTP POST 요청을 처리하는 메소드임을 나타냅니다.
    // "/reservations" 경로에 대한 POST 요청을 이 메소드가 처리합니다.
    // 최종 URL: /v1/api/air-reservation/reservations
    @PostMapping("/reservations")
    // @RequestBody: HTTP 요청의 본문(body)에 담긴 JSON 데이터를 ReservationRequest 객체로 변환(역직렬화)하여 매핑합니다.
    public ReservationResult makeReservation(@RequestBody ReservationRequest reservationRequest){
        // 1. 클라이언트로부터 받은 예약 요청 데이터(reservationRequest)를 서비스 계층으로 전달하여 예약을 진행합니다.
        // 2. 서비스 계층에서 반환된 예약 결과(ReservationResult)를 그대로 클라이언트에게 반환합니다.
        //    이 객체 또한 JSON 형식으로 변환되어 응답됩니다.
        return airReservationService.makeReservation(reservationRequest);
    }
}
