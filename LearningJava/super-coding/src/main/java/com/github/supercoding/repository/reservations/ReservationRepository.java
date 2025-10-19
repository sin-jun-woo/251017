package com.github.supercoding.repository.reservations;

/**
 * 예약(Reservation) 데이터에 접근하기 위한 메소드의 명세(규칙)를 정의하는 인터페이스입니다.
 * 이 인터페이스를 구현하는 클래스는 여기에 선언된 메소드를 반드시 구현해야 합니다.
 * 이를 통해 데이터 접근 방식(예: JDBC, JPA)이 변경되더라도, 이 인터페이스를 사용하는
 * 서비스 코드의 변경을 최소화할 수 있습니다. (느슨한 결합)
 */
public interface ReservationRepository {

    /**
     * 새로운 예약 정보를 데이터베이스에 저장합니다.
     * @param reservation 저장할 예약 정보를 담고 있는 Reservation 객체
     * @return 예약 저장이 성공하면 true, 실패하면 false를 반환합니다.
     */
    Boolean saveReservation(Reservation reservation);
}
