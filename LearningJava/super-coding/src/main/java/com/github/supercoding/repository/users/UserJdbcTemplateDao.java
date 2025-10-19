package com.github.supercoding.repository.users;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

// @Repository: 이 클래스가 데이터 접근 계층(DAO)의 컴포넌트임을 Spring 컨테이너에 알립니다.
// Spring은 이 클래스를 스캔하여 Bean으로 등록하고 관리합니다.
@Repository
// UserRepository 인터페이스를 구현합니다.
// 이를 통해 데이터 접근 계층의 구현과 역할을 분리할 수 있습니다.
public class UserJdbcTemplateDao implements UserRepository {

    // JdbcTemplate: JDBC를 더 쉽고 편리하게 사용하도록 도와주는 Spring의 클래스입니다.
    private JdbcTemplate jdbcTemplate;

    // 생성자: UserJdbcTemplateDao 객체가 생성될 때 호출됩니다.
    // @Qualifier("jdbcTemplate2"): Spring 컨테이너에 동일한 타입(JdbcTemplate)의 Bean이 여러 개 있을 때,
    // "jdbcTemplate2"라는 이름을 가진 Bean을 주입하도록 명시합니다. (JdbcConfig.java에 정의됨)
    public UserJdbcTemplateDao(@Qualifier("jdbcTemplate2") JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // RowMapper: 데이터베이스 쿼리 결과(ResultSet)의 각 행(row)을 UserEntity 객체로 변환(mapping)하는 방법을 정의합니다.
    // static으로 선언하여 이 클래스의 모든 인스턴스가 동일한 RowMapper를 공유하게 하여 메모리를 효율적으로 사용합니다.
    static RowMapper<UserEntity> userEntityRowMapper = ((rs, rowNums) ->
            // ResultSet(rs)에서 각 컬럼의 데이터를 가져와 UserEntity 객체를 생성하고 반환합니다.
            new UserEntity(
                    rs.getInt("user_id"),             // user_id 컬럼 값
                    rs.getNString("user_name"),       // user_name 컬럼 값
                    rs.getNString("like_travel_place"),// like_travel_place 컬럼 값
                    rs.getNString("phone_num")        // phone_num 컬럼 값
            ));


    // UserRepository 인터페이스의 메소드를 오버라이드(재정의)합니다.
    @Override
    public UserEntity findUserById(Integer userId) {
        // jdbcTemplate.queryForObject(): SELECT 쿼리를 실행하여 단 하나의 결과(객체)를 반환받을 때 사용합니다.
        // 첫 번째 인자: 실행할 SQL 쿼리. '?'는 파라미터 바인딩을 위한 위치 지정자입니다.
        // 두 번째 인자: 쿼리 결과를 객체로 매핑할 RowMapper.
        // 세 번째 인자: '?'에 들어갈 값(userId).
        // 만약 쿼리 결과가 없거나 2개 이상이면 예외(Exception)가 발생합니다.
        return jdbcTemplate.queryForObject("SELECT * FROM users WHERE user_id = ?", userEntityRowMapper, userId);
    }
}
