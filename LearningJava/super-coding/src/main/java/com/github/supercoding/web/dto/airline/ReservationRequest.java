package com.github.supercoding.web.dto.airline;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

// @JsonNaming: Jackson 라이브러리가 JSON 데이터를 이 객체로 변환(역직렬화)하거나,
// 이 객체를 JSON 데이터로 변환(직렬화)할 때 사용할 이름 변환 전략을 지정합니다.
// PropertyNamingStrategies.SnakeCaseStrategy.class:
// JSON의 스네이크 케이스(snake_case, 예: user_id)와
// Java의 카멜 케이스(camelCase, 예: userId)를 자동으로 변환해줍니다.
// 예를 들어, {"user_id": 1, "airline_ticket_id": 100} 형태의 JSON이 오면
// 이 클래스의 userId와 airlineTicketId 필드에 각각 매핑됩니다.
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class ReservationRequest {
    // 사용자의 ID를 저장하는 필드입니다.
    private Integer userId;
    // 항공권의 ID를 저장하는 필드입니다.
    private Integer airlineTicketId;

    // 기본 생성자(No-argument constructor):
    // Jackson과 같은 라이브러리가 JSON 데이터를 객체로 변환(역직렬화)할 때,
    // 먼저 이 생성자를 호출하여 객체의 인스턴스를 생성한 후, 필드 값을 채워넣습니다.
    // 따라서 역직렬화를 위해서는 기본 생성자가 필요합니다.
    public ReservationRequest() {
    }

    // userId 필드의 값을 반환하는 getter 메소드입니다.
    public Integer getUserId() {
        return userId;
    }

    // airlineTicketId 필드의 값을 반환하는 getter 메소드입니다.
    public Integer getAirlineTicketId() {
        return airlineTicketId;
    }
}
