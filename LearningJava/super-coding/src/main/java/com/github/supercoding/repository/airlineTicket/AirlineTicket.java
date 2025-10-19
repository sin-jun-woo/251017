// /Users/shin-junwoo/슈퍼코딩/코드 설명/251017/LearningJava/super-coding/src/main/java/com/github/supercoding/repository/airlineTicket/AirlineTicket.java

package com.github.supercoding.repository.airlineTicket;

import java.sql.Date;
import java.time.LocalDateTime;

// 항공권 정보를 담는 클래스입니다. (DTO 또는 VO 역할)
public class AirlineTicket {
    // 필드(멤버 변수) 선언: 항공권의 각 속성을 나타냅니다.
    private Integer ticketId;           // 항공권 ID
    private String ticketType;          // 항공권 종류 (예: "왕복", "편도")
    private String departureLocation;   // 출발지
    private String arrivalLocation;     // 도착지
    private LocalDateTime departureAt;  // 출발 시각
    private LocalDateTime returnAt;     // 돌아오는 시각
    private Double tax;                 // 세금
    private Double totalPrice;          // 총 가격

    // 기본 생성자: 아무런 인자 없이 객체를 생성할 때 사용됩니다.
    // Spring이나 다른 프레임워크에서 객체를 생성할 때 필요할 수 있습니다.
    public AirlineTicket() {
    }

    // 모든 필드를 인자로 받는 생성자: 객체를 생성하면서 동시에 모든 값을 초기화할 때 사용됩니다.
    // 데이터베이스에서 조회한 결과를 객체로 매핑할 때 주로 사용됩니다.
    public AirlineTicket(Integer ticketId, String ticketType, String departureLocation, String arrivalLocation, Date departureAt, Date returnAt, Double tax, Double totalPrice) {
        this.ticketId = ticketId;
        this.ticketType = ticketType;
        this.departureLocation = departureLocation;
        this.arrivalLocation = arrivalLocation;
        // java.sql.Date(날짜만 있음)를 java.time.LocalDateTime(날짜와 시간)으로 변환합니다.
        // atStartOfDay()는 해당 날짜의 자정(00:00:00)으로 시간을 설정합니다.
        this.departureAt = departureAt.toLocalDate().atStartOfDay();
        this.returnAt = returnAt.toLocalDate().atStartOfDay();
        this.tax = tax;
        this.totalPrice = totalPrice;
    }

    // --- Getter와 Setter 메소드들 ---
    // private 필드에 외부에서 안전하게 접근하고 값을 수정할 수 있도록 제공하는 메소드들입니다.

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public String getDepartureLocation() {
        return departureLocation;
    }

    public void setDepartureLocation(String departureLocation) {
        this.departureLocation = departureLocation;
    }

    public String getArrivalLocation() {
        return arrivalLocation;
    }

    public void setArrivalLocation(String arrivalLocation) {
        this.arrivalLocation = arrivalLocation;
    }

    public String getTicketType() {
        return ticketType;
    }

    public void setTicketType(String ticketType) {
        this.ticketType = ticketType;
    }

    public LocalDateTime getDepartureAt() {
        return departureAt;
    }

    public void setDepartureAt(LocalDateTime departureAt) {
        this.departureAt = departureAt;
    }

    public LocalDateTime getReturnAt() {
        return returnAt;
    }

    public void setReturnAt(LocalDateTime returnAt) {
        this.returnAt = returnAt;
    }

    public Double getTax() {
        return tax;
    }

    public void setTax(Double tax) {
        this.tax = tax;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    // equals() 메소드 오버라이딩: 두 AirlineTicket 객체가 같은지 비교하는 방법을 정의합니다.
    @Override
    public boolean equals(Object o) {
        // 1. 메모리 주소값이 같으면 같은 객체입니다.
        if (this == o) {
            return true;
        }
        // 2. 비교 대상이 AirlineTicket 클래스의 인스턴스가 아니면 다른 객체입니다.
        if (!(o instanceof AirlineTicket)) {
            return false;
        }

        // 3. ticketId가 같으면 두 객체를 같은 것으로 간주합니다.
        // 즉, 다른 속성(출발지, 도착지 등)이 달라도 ticketId만 같으면 동일한 항공권으로 취급합니다.
        AirlineTicket that = (AirlineTicket) o;
        return ticketId.equals(that.ticketId);
    }

    // hashCode() 메소드 오버라이딩: 객체의 해시 코드를 반환합니다.
    // equals()에서 ticketId만으로 동등성을 비교했으므로, hashCode()도 ticketId를 기반으로 생성해야 합니다.
    // 이렇게 해야 HashSet, HashMap 등에서 객체가 올바르게 동작합니다.
    @Override
    public int hashCode() {
        return ticketId.hashCode();
    }
}
