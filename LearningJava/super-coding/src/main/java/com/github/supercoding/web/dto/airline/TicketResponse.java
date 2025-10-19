package com.github.supercoding.web.dto.airline;

import java.util.List;

// 항공권 목록을 클라이언트에게 응답(Response)으로 보내기 위한 DTO(Data Transfer Object) 클래스입니다.
public class TicketResponse {
    // 여러 개의 Ticket 객체를 담을 리스트입니다.
    // 이 필드명("tickets")이 JSON 응답에서 key가 됩니다. (예: {"tickets": [...]})
    private List<Ticket> tickets;

    // 생성자: Ticket 리스트를 인자로 받아 tickets 필드를 초기화합니다.
    // 서비스나 컨트롤러에서 응답 객체를 생성할 때 이 생성자를 사용합니다.
    public TicketResponse(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    // 기본 생성자(No-argument constructor):
    // Jackson과 같은 라이브러리가 JSON 데이터를 객체로 변환(역직렬화)할 때 필요할 수 있습니다.
    // 이 클래스는 주로 응답(직렬화)용이지만, 프레임워크 호환성을 위해 포함하는 것이 좋은 습관입니다.
    public TicketResponse() {
    }

    // tickets 필드의 값을 반환하는 getter 메소드입니다.
    // Jackson 라이브러리는 이 메소드를 호출하여 'tickets' 필드의 값을 가져와 JSON으로 변환합니다.
    public List<Ticket> getTickets() {
        return tickets;
    }
}
