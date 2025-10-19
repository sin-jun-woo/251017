package com.github.supercoding.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// @Getter: Lombok 어노테이션으로, 이 클래스의 모든 필드에 대한 getter 메소드(getCpu(), getCapacity())를 자동으로 생성합니다.
@Getter
// @Setter: Lombok 어노테이션으로, 이 클래스의 모든 필드에 대한 setter 메소드(setCpu(), setCapacity())를 자동으로 생성합니다.
@Setter
// @NoArgsConstructor: Lombok 어노테이션으로, 파라미터가 없는 기본 생성자(public Spec() {})를 자동으로 생성합니다.
// Jackson과 같은 라이브러리가 JSON 데이터를 객체로 변환(역직렬화)할 때 이 생성자가 필요합니다.
@NoArgsConstructor
// @AllArgsConstructor: Lombok 어노테이션으로, 이 클래스의 모든 필드를 인자로 받는 생성자(public Spec(String cpu, String capacity))를 자동으로 생성합니다.
@AllArgsConstructor
// Spec 클래스는 상품의 상세 사양 정보를 담기 위한 DTO(Data Transfer Object)입니다.
// 주로 다른 DTO(예: Item, ItemBody)에 포함되어 중첩된(nested) JSON 구조를 표현하는 데 사용됩니다.
public class Spec {
    // CPU 사양을 저장하는 필드입니다.
    private String cpu;
    // 저장 공간(용량) 사양을 저장하는 필드입니다.
    private String capacity;

}
