package com.github.supercoding.repository.airlineTicket;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

// @Repository: 이 클래스가 데이터 접근 계층(DAO, Data Access Object)의 컴포넌트임을 Spring 컨테이너에 알립니다.
// Spring은 이 클래스를 스캔하여 Bean으로 등록하고 관리합니다.
@Repository
// AirlineTicketRepository 인터페이스를 구현합니다.
// 이를 통해 AirlineTicketRepository 타입으로 이 클래스의 인스턴스를 참조할 수 있습니다. (다형성)
public class AirlineTicketJdbcTemplateDao implements AirlineTicketRepository {

    // JdbcTemplate: JDBC를 더 쉽고 편리하게 사용하도록 도와주는 Spring의 클래스입니다.
    // 데이터베이스 연결, 쿼리 실행, 결과 처리, 예외 처리 등을 간소화해줍니다.
    private final JdbcTemplate jdbcTemplate;

    // 생성자: AirlineTicketJdbcTemplateDao 객체가 생성될 때 호출됩니다.
    // @Qualifier("jdbcTemplate2"): Spring 컨테이너에 동일한 타입(JdbcTemplate)의 Bean이 여러 개 있을 때,
    // "jdbcTemplate2"라는 이름을 가진 Bean을 주입하도록 명시합니다.
    // (JdbcConfig.java에 jdbcTemplate1과 jdbcTemplate2가 정의되어 있습니다.)
    public AirlineTicketJdbcTemplateDao(@Qualifier("jdbcTemplate2") JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // RowMapper: 데이터베이스 쿼리 결과(ResultSet)의 각 행(row)을 특정 자바 객체로 변환(mapping)하는 방법을 정의합니다.
    // static으로 선언하여 이 클래스의 모든 인스턴스가 동일한 RowMapper를 공유하게 하여 메모리를 효율적으로 사용합니다.
    static RowMapper<AirlineTicket> airlineTicketRowMapper = (((rs, rowNum) ->
            // ResultSet(rs)에서 각 컬럼의 데이터를 가져와 AirlineTicket 객체를 생성하고 반환합니다.
            new AirlineTicket(
                    rs.getInt("ticket_id"),
                    rs.getString("ticket_type"),
                    rs.getString("departure_loc"), // getNString 대신 getString을 사용하는 것이 일반적입니다.
                    rs.getString("arrival_loc"),
                    rs.getDate("departure_at"),
                    rs.getDate("return_at"),
                    rs.getDouble("tax"),
                    rs.getDouble("total_price")
            )
    ));

    // AirlineTicketAndFlightInfo 객체를 위한 RowMapper입니다.
    static RowMapper<AirlineTicketAndFlightInfo> airlineTicketAndFlightInfoRowMapper
            = (((rs, rowNum) ->
            // JOIN 쿼리 결과에서 각 테이블의 컬럼 데이터를 가져와 AirlineTicketAndFlightInfo 객체를 생성합니다.
            new AirlineTicketAndFlightInfo(
                    rs.getInt("A.ticket_id"),    // airline_ticket 테이블(별칭 A)의 ticket_id
                    rs.getDouble("F.flight_price"), // flight 테이블(별칭 F)의 flight_price
                    rs.getDouble("F.charge"),       // flight 테이블(별칭 F)의 charge
                    rs.getDouble("A.tax"),          // airline_ticket 테이블(별칭 A)의 tax
                    rs.getDouble("A.total_price")   // airline_ticket 테이블(별칭 A)의 total_price
            )
    ));

    // AirlineTicketRepository 인터페이스의 메소드를 오버라이드(재정의)합니다.
    @Override
    public List<AirlineTicket> findAllAirlineTicketsWithPlaceAndTicketType(String likePlace, String ticketType) {
        // jdbcTemplate.query(): SELECT 쿼리를 실행하고 결과를 리스트 형태로 반환합니다.
        // 첫 번째 인자: 실행할 SQL 쿼리. '?'는 파라미터 바인딩을 위한 위치 지정자입니다.
        // 두 번째 인자: 쿼리 결과를 객체로 매핑할 RowMapper.
        // 세 번째, 네 번째 인자: '?'에 순서대로 들어갈 값들.
        return jdbcTemplate.query("SELECT * FROM airline_ticket " +
                "WHERE arrival_loc = ? AND ticket_type = ?", airlineTicketRowMapper, likePlace, ticketType);
    }

    // AirlineTicketRepository 인터페이스의 메소드를 오버라이드(재정의)합니다.
    @Override
    public List<AirlineTicketAndFlightInfo> findAllAirLineTicketAndFlightInfo(Integer airlineTicketId) {
        // airline_ticket 테이블(별칭 A)과 flight 테이블(별칭 F)을 ticket_id를 기준으로 INNER JOIN합니다.
        // 특정 ticket_id를 가진 항공권과 관련된 항공편 정보를 함께 조회합니다.
        return jdbcTemplate.query("SELECT A.ticket_id, A.tax, A.total_price, F.flight_price, F.charge " +
                "    FROM airline_ticket A " +
                "         INNER JOIN flight F " +
                "         ON A.ticket_id = F.ticket_id " +
                "     WHERE A.ticket_id = ?", airlineTicketAndFlightInfoRowMapper, airlineTicketId);
    }
}
