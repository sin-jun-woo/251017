package com.github.supercoding.web.controller;

import com.github.supercoding.service.ElectronicStoreItemService;
import com.github.supercoding.web.dto.BuyOrder;
import com.github.supercoding.web.dto.Item;
import com.github.supercoding.web.dto.ItemBody;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController: 이 클래스가 RESTful API의 엔드포인트를 제공하는 컨트롤러임을 나타냅니다.
// 이 어노테이션을 사용하면 각 메소드의 반환값이 자동으로 JSON 형태로 변환되어 HTTP 응답 본문에 포함됩니다.
@RestController
// @RequestMapping("/api"): 이 컨트롤러 내의 모든 메소드에 대한 공통 URL 경로를 "/api"로 지정합니다.
// 예를 들어, @GetMapping("/items")는 최종적으로 "/api/items" 경로에 매핑됩니다.
@RequestMapping("/api")
// @RequiredArgsConstructor: Lombok 어노테이션으로, final로 선언된 필드를 인자로 받는 생성자를 자동으로 생성합니다.
// 이를 통해 Spring의 생성자 기반 의존성 주입(DI)을 간편하게 구현할 수 있습니다.
@RequiredArgsConstructor
public class ElectronicStoreController {

    // final 키워드를 사용하여 이 서비스 객체가 생성 시 반드시 주입되어야 함을 명시합니다.
    // 비즈니스 로직을 처리하는 서비스 계층의 의존성을 주입받습니다.
    private final ElectronicStoreItemService electronicStoreItemService;

    /**
     * 새로운 상품을 등록하는 API 엔드포인트입니다.
     * HTTP POST 요청을 "/api/items" 경로로 받습니다.
     * @param itemBody HTTP 요청 본문(body)에 담겨온 상품 정보 (JSON)
     * @return 생성된 상품의 ID를 포함한 문자열
     */
    @PostMapping("/items")
    // @RequestBody: 요청 본문의 JSON 데이터를 ItemBody 객체로 변환하여 매핑합니다.
    public String registerItem(@RequestBody ItemBody itemBody) {
        // 1. 서비스 계층의 saveItem 메소드를 호출하여 상품 정보를 저장합니다.
        Integer itemId = electronicStoreItemService.saveItem(itemBody);
        // 2. 저장 후 생성된 상품 ID를 포함한 성공 메시지를 반환합니다.
        return "ID : " + itemId;
    }

    /**
     * 모든 상품 목록을 조회하는 API 엔드포인트입니다.
     * HTTP GET 요청을 "/api/items" 경로로 받습니다.
     * @return 모든 상품 정보(Item DTO)를 담은 리스트
     */
    @GetMapping("/items")
    public List<Item> getAllItems() {
        // 서비스 계층의 findAllItem 메소드를 호출하여 모든 상품을 조회하고 반환합니다.
        return electronicStoreItemService.findAllItem();
    }

    /**
     * 특정 ID의 상품 하나를 조회하는 API 엔드포인트입니다.
     * HTTP GET 요청을 "/api/items/{id}" 형태의 경로로 받습니다.
     * @param id URL 경로의 일부로 전달된 상품 ID
     * @return 조회된 상품 정보(Item DTO)
     */
    @GetMapping("/items/{id}")
    // @PathVariable: URL 경로에 포함된 변수({id})를 메소드의 매개변수(id)와 바인딩합니다.
    public Item getItemById(@PathVariable String id) {
        // 서비스 계층의 findItemById 메소드를 호출하여 특정 상품을 조회하고 반환합니다.
        return electronicStoreItemService.findItemById(id);
    }

    /**
     * 쿼리 파라미터를 사용하여 특정 ID의 상품을 조회하는 API 엔드포인트입니다.
     * HTTP GET 요청을 "/api/items-query?id=..." 형태로 받습니다.
     * @param id URL의 쿼리 파라미터로 전달된 상품 ID
     * @return 조회된 상품 정보(Item DTO)
     */
    @GetMapping("/items-query")
    // @RequestParam: URL의 쿼리 파라미터("id")를 메소드의 매개변수(id)와 바인딩합니다.
    public Item getItemByQueryId(@RequestParam("id") String id) {
        // findItemById 메소드를 재사용하여 상품을 조회하고 반환합니다.
        return electronicStoreItemService.findItemById(id);
    }

    /**
     * 여러 개의 ID에 해당하는 상품 목록을 조회하는 API 엔드포인트입니다.
     * HTTP GET 요청을 "/api/items-queries?id=...&id=..." 형태로 받습니다.
     * @param ids URL의 쿼리 파라미터로 전달된 여러 개의 상품 ID 리스트
     * @return 조회된 상품 정보(Item DTO) 리스트
     */
    @GetMapping("/items-queries")
    // @RequestParam: 동일한 이름("id")의 여러 쿼리 파라미터를 List<String>으로 받습니다.
    public List<Item> getItemByQueryId(@RequestParam("id") List<String> ids) {
        // 서비스 계층의 findItemsByIds 메소드를 호출하여 여러 상품을 조회하고 반환합니다.
        return electronicStoreItemService.findItemsByIds(ids);
    }

    /**
     * 특정 ID의 상품을 삭제하는 API 엔드포인트입니다.
     * HTTP DELETE 요청을 "/api/items/{id}" 경로로 받습니다.
     * @param id 삭제할 상품의 ID
     * @return 삭제 완료 메시지
     */
    @DeleteMapping("/items/{id}")
    public String deleteItemById(@PathVariable String id) {
        // 서비스 계층의 deleteItem 메소드를 호출하여 상품을 삭제합니다.
        electronicStoreItemService.deleteItem(id);
        // 삭제 성공 메시지를 반환합니다.
        return "Object with id =" + id + "has been deleted";
    }

    /**
     * 특정 ID의 상품 정보를 수정하는 API 엔드포인트입니다.
     * HTTP PUT 요청을 "/api/items/{id}" 경로로 받습니다.
     * @param id 수정할 상품의 ID
     * @param itemBody 수정할 새로운 상품 정보 (JSON)
     * @return 수정이 완료된 상품 정보(Item DTO)
     */
    @PutMapping("/items/{id}")
    public Item updateItem(@PathVariable String id, @RequestBody ItemBody itemBody) {
        // 서비스 계층의 updateItem 메소드를 호출하여 상품 정보를 수정하고, 수정된 결과를 반환합니다.
        return electronicStoreItemService.updateItem(id, itemBody);
    }

    /**
     * 상품을 구매하는 API 엔드포인트입니다.
     * HTTP POST 요청을 "/api/items/buy" 경로로 받습니다.
     * @param buyOrder 구매할 상품 ID와 수량을 담은 주문 정보 (JSON)
     * @return 구매 처리 결과 메시지
     */
    @PostMapping("/items/buy")
    public String buyItem(@RequestBody BuyOrder buyOrder) {
        // 서비스 계층의 buyItems 메소드를 호출하여 구매 로직을 처리합니다.
        Integer OrderItemNums = electronicStoreItemService.buyItems(buyOrder);
        // 실제로 구매된 상품 개수를 포함한 결과 메시지를 반환합니다.
        return "요청하신 Item 중 " + OrderItemNums + "개를 구매 하였습니다.";
    }
}
