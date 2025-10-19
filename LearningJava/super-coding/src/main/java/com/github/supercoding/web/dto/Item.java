package com.github.supercoding.web.dto;

// 사용되지 않는 import 문입니다.
import com.github.supercoding.repository.items.ItemEntity;
// Lombok 라이브러리의 어노테이션을 가져옵니다.
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// 사용되지 않는 import 문입니다.
import java.util.Objects;

// @Getter: Lombok 어노테이션으로, 이 클래스의 모든 필드에 대한 getter 메소드(getId(), getName() 등)를 자동으로 생성합니다.
@Getter
// @Setter: Lombok 어노테이션으로, 이 클래스의 모든 필드에 대한 setter 메소드(setId(), setName() 등)를 자동으로 생성합니다.
@Setter
// @NoArgsConstructor: Lombok 어노테이션으로, 파라미터가 없는 기본 생성자(public Item() {})를 자동으로 생성합니다.
// 이 생성자는 Jackson과 같은 라이브러리가 JSON 데이터를 객체로 변환(역직렬화)할 때 필요합니다.
@NoArgsConstructor
// Item 클래스는 클라이언트와 데이터를 주고받을 때 사용되는 DTO(Data Transfer Object)입니다.
// 주로 상품 정보를 클라이언트에게 보여주기 위한 용도로 사용됩니다.
public class Item {
    // 상품의 고유 ID를 저장하는 필드입니다.
    private String id;
    // 상품의 이름을 저장하는 필드입니다.
    private String name;
    // 상품의 종류(카테고리)를 저장하는 필드입니다.
    private String type;
    // 상품의 가격을 저장하는 필드입니다.
    private Integer price;
    // 상품의 상세 사양(Spec) 정보를 담는 객체 필드입니다. Spec 클래스는 별도로 정의되어 있습니다.
    private Spec spec;
}
