package com.github.supercoding.repository.reservations;

import java.time.LocalDateTime;

// 'Reservation' 클래스: 항공권 예약 정보를 담는 데이터 객체(DTO 또는 Entity)입니다.
public class Reservation {
    // --- 필드(멤버 변수) 선언 ---
    private Integer reservationId;    // 예약 고유 ID (Primary Key)
    private Integer passengerId;      // 예약을 한 승객의 ID (Foreign Key)
    private Integer airlineTicketId;  // 예약된 항공권의 ID (Foreign Key)
    private String reservationStatus; // 예약 상태 (예: "대기", "확정", "취소")
    private LocalDateTime reserveAt;  // 예약이 생성된 시각

    // 생성자: 새로운 예약을 생성할 때 사용됩니다.
    // 승객 ID와 항공권 ID를 받아 초기 예약 객체를 만듭니다.
    public Reservation(Integer passengerId, Integer airlineTicketId) {
        this.passengerId = passengerId;
        this.airlineTicketId = airlineTicketId;
        // reservationStatus는 기본값으로 "대기"를 설정합니다.
        this.reservationStatus = "대기";
        // reserveAt은 객체가 생성되는 현재 시각으로 설정합니다.
        this.reserveAt = LocalDateTime.now();
    }

    // --- Getter와 Setter 메소드들 ---
    // private으로 선언된 필드에 외부에서 안전하게 접근하고 값을 수정할 수 있도록 제공하는 메소드들입니다.

    public Integer getReservationId() {
        return reservationId;
    }

    public void setReservationId(Integer reservationId) {
        this.reservationId = reservationId;
    }

    public Integer getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(Integer passengerId) {
        this.passengerId = passengerId;
    }

    public Integer getAirlineTicketId() {
        return airlineTicketId;
    }

    public void setAirlineTicketId(Integer airlineTicketId) {
        this.airlineTicketId = airlineTicketId;
    }

    public String getReservationStatus() {
        return reservationStatus;
    }

    public void setReservationStatus(String reservationStatus) {
        this.reservationStatus = reservationStatus;
    }

    public LocalDateTime getReserveAt() {
        return reserveAt;
    }

    public void setReserveAt(LocalDateTime reserveAt) {
        this.reserveAt = reserveAt;
    }

    // equals() 메소드 오버라이딩: 두 Reservation 객체가 같은지 비교하는 방법을 정의합니다.
    @Override
    public boolean equals(Object o) {
        // 1. 메모리 주소값이 같으면 같은 객체입니다.
        if (this == o) {
            return true;
        }
        // 2. 비교 대상이 Reservation 클래스의 인스턴스가 아니면 다른 객체입니다.
        if (!(o instanceof Reservation)) {
            return false;
        }

        // 3. 형변환 후 reservationId가 같으면 두 객체를 같은 것으로 간주합니다.
        // 즉, 다른 속성이 달라도 reservationId만 같으면 동일한 예약으로 취급합니다.
        Reservation that = (Reservation) o;

        return reservationId.equals(that.reservationId);
    }

    // hashCode() 메소드 오버라이딩: 객체의 해시 코드를 반환합니다.
    // equals()에서 reservationId만으로 동등성을 비교했으므로, hashCode()도 reservationId를 기반으로 생성해야 합니다.
    // 이렇게 해야 HashSet, HashMap 등의 해시 기반 컬렉션에서 객체가 올바르게 동작합니다.
    @Override
    public int hashCode() {
        return reservationId.hashCode();
    }
}
