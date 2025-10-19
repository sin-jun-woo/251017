package com.github.supercoding.service;

import com.github.supercoding.repository.items.ElectronicStoreLtemRepository;
import com.github.supercoding.repository.items.ItemEntity;
import com.github.supercoding.repository.storeSales.StoreSales;
import com.github.supercoding.repository.storeSales.StoreSalesRepository;
import com.github.supercoding.service.mapper.ItemMapper;
import com.github.supercoding.web.dto.BuyOrder;
import com.github.supercoding.web.dto.Item;
import com.github.supercoding.web.dto.ItemBody;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

// @Service: 이 클래스가 비즈니스 로직을 처리하는 서비스 계층의 컴포넌트임을 Spring에 알립니다.
@Service
// @RequiredArgsConstructor: final로 선언된 필드들을 인자로 받는 생성자를 자동으로 생성합니다. (Lombok 기능)
// 이를 통해 의존성 주입(DI)을 간편하게 처리할 수 있습니다.
@RequiredArgsConstructor
public class ElectronicStoreItemService {

    // final 키워드를 사용하여 이 레포지토리들이 생성 시 반드시 주입되어야 함을 명시합니다.
    private final ElectronicStoreLtemRepository electronicStoreLtemRepository; // 'Item'에 오타가 있지만, 코드 동작에는 영향이 없습니다.
    private final StoreSalesRepository storeSalesRepository;

    /**
     * 모든 상품 목록을 조회하는 메소드입니다.
     * @return 상품 정보(Item DTO) 리스트
     */
    public List<Item> findAllItem() {
        // 1. 데이터베이스에서 모든 상품 엔티티(ItemEntity)를 조회합니다.
        List<ItemEntity> itemEntities = electronicStoreLtemRepository.findAllItems();
        // 2. 조회된 엔티티 리스트를 스트림(stream)으로 변환합니다.
        List<Item> items = itemEntities.stream()
                // 3. 각 엔티티를 ItemMapper를 사용해 Item DTO(Data Transfer Object)로 변환합니다.
                .map(ItemMapper.INSTANCE::itemEntityToItem)
                // 4. 변환된 Item DTO들을 새로운 리스트로 수집합니다.
                .collect(Collectors.toList());
        // 5. 최종적으로 변환된 DTO 리스트를 반환합니다.
        return items;
    }

    /**
     * 새로운 상품을 등록하는 메소드입니다.
     * @param itemBody 클라이언트로부터 받은 상품 정보
     * @return 생성된 상품의 ID
     */
    public Integer saveItem(ItemBody itemBody) {
        // 1. 클라이언트 요청(ItemBody)을 데이터베이스에 저장할 엔티티(ItemEntity) 객체로 변환합니다.
        //    ID는 데이터베이스에서 자동 생성되므로 null로 설정합니다.
        ItemEntity itemEntity = new ItemEntity(null, itemBody.getName(), itemBody.getType(),
                itemBody.getPrice(), itemBody.getSpec().getCpu(), itemBody.getSpec().getCapacity());
        // 2. 레포지토리를 통해 엔티티를 데이터베이스에 저장하고, 생성된 ID를 반환받아 그대로 반환합니다.
        return electronicStoreLtemRepository.saveItem(itemEntity);
    }

    /**
     * 특정 ID의 상품을 조회하는 메소드입니다.
     * @param id 상품 ID (문자열)
     * @return 조회된 상품 정보(Item DTO)
     */
    public Item findItemById(String id) {
        // 1. 문자열로 받은 ID를 정수(Integer)로 변환합니다.
        Integer idInt = Integer.parseInt(id);
        // 2. 변환된 ID를 이용해 데이터베이스에서 상품 엔티티를 조회합니다.
        ItemEntity itemEntity = electronicStoreLtemRepository.findItemById(idInt);
        // 3. 조회된 엔티티를 ItemMapper를 통해 Item DTO로 변환합니다.
        Item item = ItemMapper.INSTANCE.itemEntityToItem(itemEntity);
        // 4. 변환된 DTO를 반환합니다.
        return item;
    }

    /**
     * 여러 ID에 해당하는 상품 목록을 조회하는 메소드입니다.
     * @param ids 상품 ID 리스트 (문자열)
     * @return 조회된 상품 정보(Item DTO) 리스트
     */
    public List<Item> findItemsByIds(List<String> ids) {
        // 1. 데이터베이스에서 *모든* 상품 엔티티를 조회합니다.
        List<ItemEntity> itemEntities = electronicStoreLtemRepository.findAllItems();
        // 2. 조회된 엔티티 리스트를 스트림으로 변환하고 DTO로 매핑한 후,
        //    입력받은 ids 리스트에 포함된 ID를 가진 상품만 필터링합니다.
        List<Item> items = itemEntities.stream()
                .map(ItemMapper.INSTANCE::itemEntityToItem)
                .filter((item -> ids.contains(item.getId())))
                .collect(Collectors.toList());
        // 3. 필터링된 상품 DTO 리스트를 반환합니다.
        return items;
    }

    /**
     * 특정 ID의 상품을 삭제하는 메소드입니다.
     * @param id 삭제할 상품 ID (문자열)
     */
    public void deleteItem(String id) {
        // 1. 문자열로 받은 ID를 정수(Integer)로 변환합니다.
        Integer idInt = Integer.parseInt(id);
        // 2. 레포지토리를 통해 해당 ID의 상품을 데이터베이스에서 삭제합니다.
        electronicStoreLtemRepository.deleteItem(idInt);
    }

    /**
     * 특정 ID의 상품 정보를 수정하는 메소드입니다.
     * @param id 수정할 상품 ID (문자열)
     * @param itemBody 새로운 상품 정보
     * @return 수정된 상품 정보(Item DTO)
     */
    public Item updateItem(String id, ItemBody itemBody) {
        // 1. 수정할 상품의 ID와 새로운 정보(itemBody)를 바탕으로 ItemEntity 객체를 생성합니다.
        ItemEntity itemEntity = new ItemEntity(Integer.valueOf(id), itemBody.getName(), itemBody.getType(), itemBody.getPrice(),
                itemBody.getSpec().getCpu(), itemBody.getSpec().getCapacity());

        // 2. 레포지토리를 통해 해당 ID의 상품 정보를 새로운 엔티티 정보로 업데이트하고, 수정된 엔티티를 반환받습니다.
        ItemEntity itemEntityUpdated = electronicStoreLtemRepository.updateItemEntity(Integer.valueOf(id), itemEntity);

        // 3. 수정된 엔티티를 ItemMapper를 통해 Item DTO로 변환합니다.
        Item itemUpdated = ItemMapper.INSTANCE.itemEntityToItem(itemEntityUpdated);

        // 4. 수정 완료된 상품 DTO를 반환합니다.
        return itemUpdated;
    }

    // @Transactional: 이 메소드 내의 모든 데이터베이스 작업을 하나의 트랜잭션으로 묶습니다.
    // 작업 중 하나라도 실패하면 모든 변경사항이 롤백(취소)됩니다.
    // transactionManager = "tm1": 여러 트랜잭션 관리자 중 'tm1'을 사용하도록 지정합니다.
    @Transactional(transactionManager = "tm1")
    public Integer buyItems(BuyOrder buyOrder) {
        // 1. 구매 요청(BuyOrder)에서 상품 ID와 구매 수량을 가져옵니다.
        Integer itemId = buyOrder.getItemId();
        Integer itemNums = buyOrder.getItemNums();

        // 2. 상품 ID로 상품 정보를 조회합니다.
        ItemEntity itemEntity = electronicStoreLtemRepository.findItemById(itemId);

        // 3. 상품이 속한 매장이 없으면 예외를 발생시킵니다.
        if(itemEntity.getStoreId() == null) throw new RuntimeException("매장을 찾을 수 없습니다.");
        // 4. 상품 재고가 0 이하면 예외를 발생시킵니다.
        if(itemEntity.getStock() <= 0) throw new RuntimeException("상품의 재고가 없습니다.");

        // 5. 구매 요청 수량과 실제 재고를 비교하여 실제 구매 가능한 수량을 결정합니다.
        Integer successByItemNums;
        if(itemNums >= itemEntity.getStock()) {
            // 요청 수량이 재고보다 많거나 같으면, 재고만큼만 구매합니다.
            successByItemNums = itemEntity.getStock();
        } else {
            // 재고가 충분하면, 요청한 수량만큼 구매합니다.
            successByItemNums = itemNums;
        }

        // 6. (실제 구매 수량 * 단가)로 총가격을 계산합니다.
        Integer totalPrice = successByItemNums * itemEntity.getPrice();

        // 7. 상품의 재고를 (기존 재고 - 구매 수량)으로 업데이트합니다.
        electronicStoreLtemRepository.updateItemStock(itemId, itemEntity.getStock() - successByItemNums);

        // 8. 트랜잭션 테스트를 위한 인위적인 예외 발생 코드 (4개 구매 시 실패)
        if(successByItemNums == 4) throw new RuntimeException("4개를 구매하는건 허락하지 않습니다.");

        // 9. 상품이 속한 매장의 현재 매출 정보를 조회합니다.
        StoreSales storeSales = storeSalesRepository.findStoreSalesById(itemEntity.getStoreId());
        // 10. 매장의 총매출액에 이번 거래의 총가격을 더하여 업데이트합니다.
        storeSalesRepository.updateSalesAmount(itemEntity.getStoreId(), storeSales.getAmount() + totalPrice);

        // 11. 최종적으로 성공적으로 구매한 상품의 개수를 반환합니다.
        return successByItemNums;
    }
}
