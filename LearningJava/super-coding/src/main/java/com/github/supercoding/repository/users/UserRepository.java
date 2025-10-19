package com.github.supercoding.repository.users;

/**
 * 사용자(User) 데이터에 접근하기 위한 메소드의 명세(규칙)를 정의하는 인터페이스입니다.
 * 이 인터페이스를 구현하는 클래스는 여기에 선언된 메소드를 반드시 구현해야 합니다.
 * 이를 통해 데이터 접근 방식(예: JDBC, JPA)이 변경되더라도, 이 인터페이스를 사용하는
 * 서비스 코드의 변경을 최소화할 수 있습니다. (느슨한 결합)
 */
public interface UserRepository {

    /**
     * 사용자 ID(userId)를 이용해 해당하는 사용자 정보를 조회합니다.
     * @param userId 조회할 사용자의 ID
     * @return 조회된 UserEntity 객체. 구현에 따라 해당하는 사용자가 없으면 예외가 발생할 수 있습니다.
     */
    UserEntity findUserById(Integer userId);
}
