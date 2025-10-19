package com.github.supercoding.web.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

// @Getter: Lombok 어노테이션으로, 이 클래스의 모든 필드에 대한 getter 메소드(getItemId(), getItemNums())를 자동으로 생성합니다.
@Getter
// @NoArgsConstructor: Lombok 어노테이션으로, 파라미터가 없는 기본 생성자(public BuyOrder() {})를 자동으로 생성합니다.
// 이 생성자는 Jackson과 같은 라이브러리가 JSON 데이터를 이 객체로 변환(역직렬화)할 때 필요합니다.
@NoArgsConstructor
// BuyOrder 클래스는 상품 구매 요청 시 필요한 데이터를 담는 DTO(Data Transfer Object)입니다.
public class BuyOrder {
    // 구매할 상품의 ID를 저장하는 필드입니다.
    private Integer itemId;
    // 구매할 상품의 수량을 저장하는 필드입니다.
    private Integer itemNums;

}
