package com.github.supercoding.web.dto.airline;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.github.supercoding.repository.airlineTicket.AirlineTicket;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.format.DateTimeFormatter;

// @JsonNaming: Jackson 라이브러리가 이 객체를 JSON으로 변환(직렬화)할 때 사용할 이름 변환 전략을 지정합니다.
// PropertyNamingStrategies.SnakeCaseStrategy.class:
// Java의 카멜 케이스(camelCase, 예: departureTime) 필드명을
// JSON의 스네이크 케이스(snake_case, 예: departure_time)로 자동으로 변환해줍니다.
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
// @Getter: Lombok 어노테이션으로, 이 클래스의 모든 필드에 대한 getter 메소드(getDepart(), getArrival() 등)를 자동으로 생성합니다.
@Getter
// @Setter: Lombok 어노테이션으로, 이 클래스의 모든 필드에 대한 setter 메소드(setDepart(), setArrival() 등)를 자동으로 생성합니다.
@Setter
// @NoArgsConstructor: Lombok 어노테이션으로, 파라미터가 없는 기본 생성자(public Ticket() {})를 자동으로 생성합니다.
// Jackson과 같은 라이브러리가 JSON을 객체로 변환(역직렬화)할 때 필요할 수 있습니다.
@NoArgsConstructor
public class Ticket {
    // 출발지를 저장하는 필드입니다.
    private String depart;
    // 도착지를 저장하는 필드입니다.
    private String arrival;
    // 출발 시간을 문자열 형태로 저장하는 필드입니다.
    private String departureTime;
    // 돌아오는 시간을 문자열 형태로 저장하는 필드입니다.
    private String returnTime;
    // 항공권의 고유 ID를 저장하는 필드입니다.
    private Integer ticketId;


    // DateTimeFormatter: 날짜/시간 객체(LocalDateTime)를 특정 형식의 문자열로 변환하기 위한 포맷터입니다.
    // static으로 선언되어 이 클래스의 모든 인스턴스가 공유하며, 메모리 효율성을 높입니다.
    // "yyyy-MM-dd HH:mm:ss" 형식 (예: "2023-10-27 15:30:00")을 사용합니다.
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // 생성자: AirlineTicket 엔티티 객체를 인자로 받아 Ticket DTO 객체를 생성합니다.
    // 이 생성자는 데이터베이스 계층의 객체(Entity)를 프레젠테이션 계층(Controller/View)에서 사용할 객체(DTO)로 변환하는 역할을 합니다.
    public Ticket(AirlineTicket airlineTicket){
        // AirlineTicket 객체에서 각 필드 값을 가져와 현재 Ticket 객체의 필드에 할당합니다.
        this.ticketId = airlineTicket.getTicketId();
        this.depart = airlineTicket.getDepartureLocation();
        this.arrival = airlineTicket.getArrivalLocation();
        // LocalDateTime 타입의 출발 시간을 위에서 정의한 formatter를 사용해 지정된 형식의 문자열로 변환합니다.
        this.departureTime = airlineTicket.getDepartureAt().format(formatter);
        // LocalDateTime 타입의 귀환 시간을 formatter를 사용해 지정된 형식의 문자열로 변환합니다.
        this.returnTime = airlineTicket.getReturnAt().format(formatter);

    }

}
