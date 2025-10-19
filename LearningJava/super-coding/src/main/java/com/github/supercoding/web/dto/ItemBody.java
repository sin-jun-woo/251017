package com.github.supercoding.web.dto;

// Lombok 라이브러리의 어노테이션을 가져옵니다.
import lombok.Getter;
import lombok.NoArgsConstructor;

// @Getter: Lombok 어노테이션으로, 이 클래스의 모든 필드에 대한 getter 메소드(getName(), getType() 등)를 자동으로 생성합니다.
@Getter
// @NoArgsConstructor: Lombok 어노테이션으로, 파라미터가 없는 기본 생성자(public ItemBody() {})를 자동으로 생성합니다.
// 이 생성자는 Jackson과 같은 라이브러리가 JSON 데이터를 이 객체로 변환(역직렬화)할 때 필요합니다.
@NoArgsConstructor
// ItemBody 클래스는 클라이언트로부터 상품 생성 또는 수정 요청을 받을 때,
// HTTP 요청의 본문(body)에 담긴 데이터를 매핑하기 위한 DTO(Data Transfer Object)입니다.
public class ItemBody {

    // 상품의 이름을 저장하는 필드입니다.
    private String name;
    // 상품의 종류(카테고리)를 저장하는 필드입니다.
    private String type;
    // 상품의 가격을 저장하는 필드입니다.
    private Integer price;
    // 상품의 상세 사양(Spec) 정보를 담는 객체 필드입니다.
    // JSON 요청 본문에서 중첩된 객체(nested object)를 매핑하는 데 사용됩니다.
    // 예: {"name": "...", "spec": {"cpu": "...", "capacity": "..."}}
    private Spec spec;

}
