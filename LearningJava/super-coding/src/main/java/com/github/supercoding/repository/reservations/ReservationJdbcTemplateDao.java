package com.github.supercoding.repository.reservations;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.Timestamp;

// @Repository: 이 클래스가 데이터 접근 계층(DAO)의 컴포넌트임을 Spring 컨테이너에 알립니다.
// Spring은 이 클래스를 스캔하여 Bean으로 등록하고 관리합니다.
@Repository
// ReservationRepository 인터페이스를 구현합니다.
// 이를 통해 데이터 접근 계층의 구현과 역할을 분리할 수 있습니다.
public class ReservationJdbcTemplateDao implements ReservationRepository {

    // JdbcTemplate: JDBC를 더 쉽고 편리하게 사용하도록 도와주는 Spring의 클래스입니다.
    private JdbcTemplate template;

    // 생성자: ReservationJdbcTemplateDao 객체가 생성될 때 호출됩니다.
    // @Qualifier("jdbcTemplate2"): Spring 컨테이너에 동일한 타입(JdbcTemplate)의 Bean이 여러 개 있을 때,
    // "jdbcTemplate2"라는 이름을 가진 Bean을 주입하도록 명시합니다. (JdbcConfig.java에 정의됨)
    public ReservationJdbcTemplateDao(@Qualifier("jdbcTemplate2") JdbcTemplate jdbcTemplate) {
        this.template = jdbcTemplate;
    }

    // ReservationRepository 인터페이스의 메소드를 오버라이드(재정의)합니다.
    @Override
    public Boolean saveReservation(Reservation reservation) {
        // template.update(): INSERT, UPDATE, DELETE 등 데이터 변경을 위한 쿼리를 실행하고, 영향을 받은 행(row)의 수를 반환합니다.
        // 첫 번째 인자: 실행할 SQL 쿼리. '?'는 파라미터 바인딩을 위한 위치 지정자입니다.
        // 나머지 인자들: '?'에 순서대로 들어갈 값들입니다.
        Integer rowNums = template.update("INSERT INTO reservation(passenger_id, airline_ticket_id, reservation_status, reserve_at) VALUES (? ,? , ?, ? )",
                reservation.getPassengerId(),
                reservation.getAirlineTicketId(),
                reservation.getReservationStatus(),
                // reservation.getReserveAt() (LocalDateTime)을 데이터베이스의 DATETIME 또는 TIMESTAMP 타입에 맞게 변환합니다.
                // LocalDateTime -> Timestamp -> java.sql.Date 순으로 변환하고 있습니다.
                // (참고: Timestamp.valueOf(localDateTime)을 직접 사용하는 것이 더 일반적입니다.)
                new Date(Timestamp.valueOf(reservation.getReserveAt()).getTime()));
        
        // update 메소드가 반환한 값(영향을 받은 행의 수)이 0보다 크면 true를, 아니면 false를 반환합니다.
        // 즉, INSERT가 성공적으로 이루어졌는지(1개 이상의 행이 추가되었는지) 여부를 반환합니다.
        return rowNums > 0;
    }
}
