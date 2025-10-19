package com.github.supercoding.repository.storeSales;

import lombok.*;

import java.util.Objects; // 현재 코드에서는 사용되지 않는 import 문입니다.

// --- Lombok 어노테이션 ---
// @Getter: 모든 필드에 대한 getter 메소드(예: getId(), getStoreName())를 자동으로 생성합니다.
@Getter
// @Setter: 모든 필드에 대한 setter 메소드(예: setId(), setStoreName())를 자동으로 생성합니다.
@Setter
// @AllArgsConstructor: 모든 필드를 인자로 받는 생성자(StoreSales(Integer id, String storeName, Integer amount))를 자동으로 생성합니다.
@AllArgsConstructor
// @EqualsAndHashCode(of = "id"): equals()와 hashCode() 메소드를 오버라이드합니다.
// 'of = "id"' 설정으로 인해 두 객체의 'id' 필드 값이 같으면 동일한 객체로 간주합니다.
@EqualsAndHashCode(of = "id")
// @ToString: toString() 메소드를 오버라이드하여, 객체의 필드 값을 보기 좋은 문자열로 출력해줍니다. (디버깅에 유용)
@ToString
// @Builder: 빌더 패턴을 사용할 수 있게 해줍니다. new StoreSales.StoreSalesBuilder().storeName("...").build() 와 같이 객체를 생성할 수 있습니다.
@Builder
public class StoreSales {
    // --- 필드(멤버 변수) 선언 ---
    private Integer id;         // 판매 기록의 고유 ID (Primary Key)
    private String storeName;   // 상점 이름
    private Integer amount;     // 판매량 또는 판매 금액
}
