package com.github.supercoding.repository.users;

// 'UserEntity' 클래스: 사용자 정보를 담는 데이터 객체(Entity)입니다.
// 데이터베이스의 'user' 테이블과 직접적으로 매핑되는 구조를 가집니다.
public class UserEntity {
    // --- 필드(멤버 변수) 선언 ---
    private Integer userId;          // 사용자 고유 ID (Primary Key)
    private String userName;         // 사용자 이름
    private String likeTravelPlace;  // 선호하는 여행지
    private String phoneNum;         // 전화번호

    // 생성자: 객체를 생성하면서 모든 필드 값을 초기화합니다.
    public UserEntity(Integer userId, String userName, String likeTravelPlace, String phoneNum) {
        this.userId = userId;
        this.userName = userName;
        this.likeTravelPlace = likeTravelPlace;
        this.phoneNum = phoneNum;
    }

    // --- Getter와 Setter 메소드들 ---
    // private으로 선언된 필드에 외부에서 안전하게 접근하고 값을 수정할 수 있도록 제공하는 메소드들입니다.
    // 이를 '캡슐화(Encapsulation)'라고 합니다.

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getLikeTravelPlace() {
        return likeTravelPlace;
    }

    public void setLikeTravelPlace(String likeTravelPlace) {
        this.likeTravelPlace = likeTravelPlace;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    // equals() 메소드 오버라이딩: 두 UserEntity 객체가 같은지 비교하는 방법을 정의합니다.
    @Override
    public boolean equals(Object o) {
        // 1. 메모리 주소값이 같으면 같은 객체입니다.
        if (this == o) {
            return true;
        }
        // 2. 비교 대상이 UserEntity 클래스의 인스턴스가 아니면 다른 객체입니다.
        if (!(o instanceof UserEntity)) {
            return false;
        }

        // 3. 형변환 후 userId가 같으면 두 객체를 같은 것으로 간주합니다.
        // 즉, 다른 속성(이름, 선호 여행지 등)이 달라도 userId만 같으면 동일한 사용자로 취급합니다.
        UserEntity that = (UserEntity) o;

        return userId.equals(that.userId);
    }

    // hashCode() 메소드 오버라이딩: 객체의 해시 코드를 반환합니다.
    // equals()에서 userId만으로 동등성을 비교했으므로, hashCode()도 userId를 기반으로 생성해야 합니다.
    // 이렇게 해야 HashSet, HashMap 등의 해시 기반 컬렉션에서 객체가 올바르게 동작합니다.
    @Override
    public int hashCode() {
        return userId.hashCode();
    }
}
