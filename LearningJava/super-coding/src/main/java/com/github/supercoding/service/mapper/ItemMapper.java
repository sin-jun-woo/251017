package com.github.supercoding.service.mapper;

import com.github.supercoding.repository.items.ItemEntity;
import com.github.supercoding.web.dto.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

// @Mapper: 이 인터페이스가 MapStruct 매퍼임을 나타냅니다.
// 빌드 시 MapStruct 라이브러리가 이 인터페이스의 구현 클래스를 자동으로 생성합니다.
@Mapper
public interface ItemMapper {

    // 싱글톤 인스턴스: Mappers.getMapper()를 통해 생성된 매퍼 구현체의 인스턴스를 얻습니다.
    // 이렇게 하면 의존성 주입 없이도 다른 곳에서 'ItemMapper.INSTANCE'로 매퍼를 쉽게 사용할 수 있습니다.
    ItemMapper INSTANCE = Mappers.getMapper(ItemMapper.class);

    // --- 매핑 메소드 정의 ---

    // @Mapping: 필드 이름이 다르거나 구조가 다를 때, 어떻게 매핑할지 직접 지정하는 어노테이션입니다.
    // source: 원본 객체(ItemEntity)의 필드 이름
    // target: 대상 객체(Item)의 필드 이름

    // "ItemEntity의 'cpu' 필드를 Item 객체 내부의 'spec' 객체의 'cpu' 필드에 매핑하라"는 규칙입니다.
    @Mapping(target = "spec.cpu", source = "cpu")
    // "ItemEntity의 'capacity' 필드를 Item 객체 내부의 'spec' 객체의 'capacity' 필드에 매핑하라"는 규칙입니다.
    @Mapping(target = "spec.capacity", source = "capacity")
    // ItemEntity 객체를 Item DTO 객체로 변환하는 메소드입니다.
    // @Mapping으로 지정하지 않은 필드들(예: id, name, price)은 이름이 같기 때문에 자동으로 매핑됩니다.
    Item itemEntityToItem(ItemEntity itemEntity);
}
