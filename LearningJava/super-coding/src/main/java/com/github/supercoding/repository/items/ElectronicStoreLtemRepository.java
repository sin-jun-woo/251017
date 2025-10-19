package com.github.supercoding.repository.items;

import java.util.List;

/**
 * 전자 상점의 아이템(item) 데이터에 접근하기 위한 메소드들의 명세를 정의하는 인터페이스입니다.
 * 이 인터페이스를 구현하는 클래스는 여기에 정의된 CRUD(Create, Read, Update, Delete) 및
 * 기타 데이터 관련 작업을 수행하는 실제 코드를 작성해야 합니다.
 * 이를 통해 데이터 접근 기술(예: JDBC, JPA)이 변경되더라도 서비스 계층의 코드 변경을 최소화할 수 있습니다.
 */
public interface ElectronicStoreLtemRepository {

    /**
     * 모든 아이템 정보를 조회합니다.
     * @return ItemEntity 객체들의 리스트
     */
    List<ItemEntity> findAllItems();

    /**
     * 새로운 아이템을 데이터베이스에 저장합니다.
     * @param itemEntity 저장할 아이템의 정보를 담은 객체
     * @return 저장된 후 생성된 아이템의 ID
     */
    Integer saveItem(ItemEntity itemEntity);

    /**
     * 특정 ID를 가진 아이템의 정보를 수정합니다.
     * @param idInt 수정할 아이템의 ID
     * @param itemEntity 새로운 아이템 정보를 담은 객체
     * @return 수정된 아이템의 정보를 담은 객체
     */
    ItemEntity updateItemEntity(Integer idInt, ItemEntity itemEntity);

    /**
     * 특정 ID를 가진 아이템을 삭제합니다.
     * @param parseInt 삭제할 아이템의 ID
     */
    void deleteItem(int parseInt);

    /**
     * 특정 ID를 가진 아이템의 정보를 조회합니다.
     * @param idInt 조회할 아이템의 ID
     * @return 조회된 아이템 정보를 담은 객체
     */
    ItemEntity findItemById(Integer idInt);

    /**
     * 특정 아이템의 재고 수량을 수정합니다.
     * @param itemId 재고를 수정할 아이템의 ID
     * @param i      새로운 재고 수량
     */
    void updateItemStock(Integer itemId, Integer i);
}
