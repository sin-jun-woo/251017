package com.github.supercoding.repository.passenger;

// 'Passenger' 클래스: 승객 정보를 담는 데이터 객체(DTO 또는 Entity)입니다.
// 데이터베이스의 'passenger' 테이블과 1:1로 매핑될 수 있습니다.
public class Passenger {
    // --- 필드(멤버 변수) 선언 ---
    private Integer passengerId; // 승객의 고유 ID (Primary Key)
    private Integer userId;      // 승객과 연결된 사용자의 ID (Foreign Key)
    private String passportNum;  // 여권 번호

    // 생성자: 객체를 생성하면서 모든 필드 값을 초기화합니다.
    public Passenger(Integer passengerId, Integer userId, String passportNum) {
        this.passengerId = passengerId;
        this.userId = userId;
        this.passportNum = passportNum;
    }

    // --- Getter와 Setter 메소드들 ---
    // private으로 선언된 필드에 외부에서 안전하게 접근하고 값을 수정할 수 있도록 제공하는 메소드들입니다.
    // 이를 '캡슐화(Encapsulation)'라고 합니다.

    public Integer getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(Integer passengerId) {
        this.passengerId = passengerId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getPassportNum() {
        return passportNum;
    }

    public void setPassportNum(String passportNum) {
        this.passportNum = passportNum;
    }

    // equals() 메소드 오버라이딩: 두 Passenger 객체가 같은지 비교하는 방법을 정의합니다.
    @Override
    public boolean equals(Object o) {
        // 1. 메모리 주소값이 같으면 같은 객체입니다.
        if (this == o) {
            return true;
        }
        // 2. 비교 대상이 null이거나, Passenger 클래스의 인스턴스가 아니면 다른 객체입니다.
        if (!(o instanceof Passenger)) {
            return false;
        }

        // 3. 형변환 후 passengerId가 같으면 두 객체를 같은 것으로 간주합니다.
        // 즉, userId나 passportNum이 달라도 passengerId만 같으면 동일한 승객으로 취급합니다.
        Passenger passenger = (Passenger) o;

        return passengerId.equals(passenger.passengerId);
    }

    // hashCode() 메소드 오버라이딩: 객체의 해시 코드를 반환합니다.
    // equals()에서 passengerId만으로 동등성을 비교했으므로, hashCode()도 passengerId를 기반으로 생성해야 합니다.
    // 이렇게 해야 HashSet, HashMap 등의 해시 기반 컬렉션에서 객체가 올바르게 동작합니다.
    @Override
    public int hashCode() {
        return passengerId.hashCode();
    }
}
