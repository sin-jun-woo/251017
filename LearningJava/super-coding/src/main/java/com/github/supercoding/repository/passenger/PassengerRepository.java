package com.github.supercoding.repository.passenger;

/**
 * 승객(Passenger) 데이터에 접근하기 위한 메소드의 명세(규칙)를 정의하는 인터페이스입니다.
 * 이 인터페이스를 구현하는 클래스는 여기에 정의된 메소드를 반드시 구현해야 합니다.
 * 이를 통해 데이터 접근 방식(예: JDBC, JPA 등)이 변경되어도 서비스 코드의 변경을 최소화할 수 있습니다.
 */
public interface PassengerRepository {

    /**
     * 사용자 ID(userId)를 이용해 해당하는 승객 정보를 조회합니다.
     * @param userId 조회할 사용자의 ID
     * @return 조회된 Passenger 객체. 해당하는 승객이 없으면 예외가 발생할 수 있습니다.
     */
    Passenger findPassengerByUserId(Integer userId);
}
