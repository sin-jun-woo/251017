// /Users/shin-junwoo/슈퍼코딩/코드 설명/251017/LearningJava/super-coding/src/main/java/com/github/supercoding/repository/airlineTicket/AirlineTicketRepository.java

package com.github.supercoding.repository.airlineTicket;

import java.util.List;

// public interface AirlineTicketRepository: 항공권 데이터에 접근하기 위한 메소드들의 명세(규칙)를 정의하는 인터페이스입니다.
// 이 인터페이스를 구현하는 클래스는 여기에 정의된 메소드들을 반드시 구현해야 합니다.
// 이를 통해 데이터 접근 방식(예: JDBC, JPA 등)이 변경되어도 서비스 코드의 변경을 최소화할 수 있습니다.
public interface AirlineTicketRepository {

    /**
     * 도착지와 항공권 종류를 기준으로 모든 항공권 정보를 조회하는 메소드를 정의합니다.
     * @param likePlace    조회할 도착지 (예: "Paris")
     * @param ticketType   조회할 항공권 종류 (예: "왕복")
     * @return             조건에 맞는 AirlineTicket 객체들의 리스트(List)
     */
    List<AirlineTicket> findAllAirlineTicketsWithPlaceAndTicketType(String likePlace, String ticketType);

    /**
     * 특정 항공권 ID에 해당하는 항공권 및 항공편의 상세 정보를 조회하는 메소드를 정의합니다.
     * @param airlineTicketId 조회할 항공권의 ID
     * @return                조건에 맞는 AirlineTicketAndFlightInfo 객체들의 리스트(List)
     */
    List<AirlineTicketAndFlightInfo> findAllAirLineTicketAndFlightInfo(Integer airlineTicketId);
}
