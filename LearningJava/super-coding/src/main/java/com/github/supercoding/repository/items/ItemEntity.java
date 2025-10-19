package com.github.supercoding.repository.items;

import lombok.*;

// --- Lombok 어노테이션 ---
// @Getter: 모든 필드에 대한 getter 메소드(예: getId(), getName())를 자동으로 생성합니다.
// @Setter: 모든 필드에 대한 setter 메소드(예: setId(), setName())를 자동으로 생성합니다.
// @AllArgsConstructor: 모든 필드를 인자로 받는 생성자를 자동으로 생성합니다.
// @EqualsAndHashCode(of = "id"): equals()와 hashCode() 메소드를 오버라이드합니다.
//   'of = "id"' 설정으로 인해 두 객체의 'id' 필드 값이 같으면 동일한 객체로 간주합니다.
// @ToString: toString() 메소드를 오버라이드하여, 객체의 필드 값을 보기 좋은 문자열로 출력해줍니다. (디버깅에 유용)
// @Builder: 빌더 패턴을 사용할 수 있게 해줍니다. new ItemEntity.ItemEntityBuilder().name("...").build() 와 같이 객체를 생성할 수 있습니다.
@Getter
@Setter
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString
@Builder
public class ItemEntity {
    // --- 필드(멤버 변수) 선언 ---
    private Integer id;         // 아이템 고유 ID (Primary Key)
    private String name;        // 아이템 이름
    private String type;        // 아이템 종류 (예: "노트북", "핸드폰")
    private Integer price;      // 가격
    private Integer storeId;    // 상점 ID (Foreign Key)
    private Integer stock;      // 재고 수량
    private String cpu;         // CPU 사양 (노트북, PC 등의 경우)
    private String capacity;    // 저장 공간 (예: "512GB")

    // --- 사용자 정의 생성자 ---
    // 일부 필드만으로 객체를 생성할 때 사용하기 위해 별도로 정의된 생성자입니다.
    // @AllArgsConstructor 어노테이션에 의해 모든 필드를 받는 생성자도 이미 존재합니다.
    // 이 생성자는 아이템을 처음 등록할 때처럼 storeId나 stock이 아직 정해지지 않은 경우에 유용할 수 있습니다.
    public ItemEntity(Integer id, String name, String type, Integer price, String cpu, String capacity) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
        this.storeId = null; // storeId는 null로 초기화합니다.
        this.stock = 0;      // stock(재고)은 0으로 초기화합니다.
        this.cpu = cpu;
        this.capacity = capacity;
    }

}
