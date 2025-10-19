// /Users/shin-junwoo/슈퍼코딩/코드 설명/251017/LearningJava/super-coding/src/main/java/com/github/supercoding/repository/airlineTicket/AirlineTicketAndFlightInfo.java

package com.github.supercoding.repository.airlineTicket;

// 항공권과 항공편의 가격 정보를 함께 담기 위한 클래스입니다. (DTO - Data Transfer Object)
// 데이터베이스 조회 결과를 특정 형태로 매핑할 때 사용될 수 있습니다.
public class AirlineTicketAndFlightInfo {
    // 필드(멤버 변수) 선언
    private Integer ticketId;   // 항공권 ID
    private Integer price;      // 기본 가격
    private Integer charge;     // 수수료
    private Integer tax;        // 세금
    private Integer totalPrice; // 총 가격

    // 생성자: 객체를 생성하면서 필드 값을 초기화합니다.
    // Double 타입의 가격 관련 정보를 받아서 Integer 타입으로 변환하여 저장합니다.
    public AirlineTicketAndFlightInfo(Integer ticketId, Double price, Double charge, Double tax, Double totalPrice) {
        this.ticketId = ticketId;
        // price.intValue(): Double 값을 Integer로 변환합니다. 이 과정에서 소수점 이하는 버려집니다. (예: 150.7 -> 150)
        this.price = price.intValue();
        // charge.intValue(): Double 값을 Integer로 변환합니다.
        this.charge = charge.intValue();
        // tax.intValue(): Double 값을 Integer로 변환합니다.
        this.tax = tax.intValue();
        // totalPrice.intValue(): Double 값을 Integer로 변환합니다.
        this.totalPrice = totalPrice.intValue();
    }

    // --- Getter와 Setter 메소드들 ---
    // private으로 선언된 필드에 외부에서 접근하고 값을 수정할 수 있도록 하는 메소드들입니다.
    // 이러한 메소드를 '접근자(Accessor)'와 '설정자(Mutator)'라고 부릅니다.

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public Integer getCharge() {
        return charge;
    }

    public void setCharge(Integer charge) {
        this.charge = charge;
    }

    public Integer getTax() {
        return tax;
    }

    public void setTax(Integer tax) {
        this.tax = tax;
    }

    public Integer getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Integer totalPrice) {
        this.totalPrice = totalPrice;
    }
}
