package com.github.supercoding.web.dto.airline;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import java.util.List;

// @JsonNaming: Jackson 라이브러리가 이 객체를 JSON으로 변환(직렬화)할 때 사용할 이름 변환 전략을 지정합니다.
// PropertyNamingStrategies.SnakeCaseStrategy.class:
// Java의 카멜 케이스(camelCase, 예: totalPrice) 필드명을
// JSON의 스네이크 케이스(snake_case, 예: total_price)로 자동으로 변환해줍니다.
// 클라이언트에게 응답을 보낼 때, 이 객체는 {"total_price": 10000, "is_success": true} 와 같은 형태로 변환됩니다.
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class ReservationResult {
    // 항공권의 가격(들)을 담는 리스트입니다. (여러 구간일 경우)
    private List<Integer> prices;
    // 유류할증료 등 추가 요금(들)을 담는 리스트입니다.
    private List<Integer> charges;
    // 세금을 저장하는 필드입니다.
    private Integer tax;
    // 최종 합계 금액을 저장하는 필드입니다.
    private Integer totalPrice;
    // 예약 성공 여부를 나타내는 필드입니다.
    private Boolean success;

    // 모든 필드를 인자로 받아 초기화하는 생성자입니다.
    // 서비스 계층에서 예약 결과를 생성할 때 이 생성자를 사용합니다.
    public ReservationResult(List<Integer> prices, List<Integer> charges, Integer tax, Integer totalPrice, Boolean success) {
        this.prices = prices;
        this.charges = charges;
        this.tax = tax;
        this.totalPrice = totalPrice;
        this.success = success;
    }

    // 기본 생성자(No-argument constructor):
    // Jackson과 같은 라이브러리가 JSON 데이터를 객체로 변환(역직렬화)할 때 필요할 수 있습니다.
    // 이 클래스는 주로 응답(직렬화)용으로 사용되지만, 프레임워크 호환성을 위해 포함하는 것이 좋은 습관입니다.
    public ReservationResult() {
    }

    // prices 필드의 값을 반환하는 getter 메소드입니다.
    // Jackson은 이 메소드를 호출하여 JSON의 "prices" 필드 값을 가져옵니다.
    public List<Integer> getPrices() {
        return prices;
    }

    // charges 필드의 값을 반환하는 getter 메소드입니다.
    public List<Integer> getCharges() {
        return charges;
    }

    // tax 필드의 값을 반환하는 getter 메소입니다.
    public Integer getTax() {
        return tax;
    }

    // totalPrice 필드의 값을 반환하는 getter 메소드입니다.
    public Integer getTotalPrice() {
        return totalPrice;
    }

    // success 필드의 값을 반환하는 getter 메소드입니다.
    // 필드명이 'success'이므로 Jackson은 이 메소드를 'isSuccess'가 아닌 'getSuccess'로 생성합니다.
    public Boolean getSuccess() {
        return success;
    }
}
