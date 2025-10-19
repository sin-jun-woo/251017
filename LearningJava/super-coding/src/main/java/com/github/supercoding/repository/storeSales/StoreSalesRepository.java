package com.github.supercoding.repository.storeSales;

/**
 * 상점 판매(StoreSales) 데이터에 접근하기 위한 메소드의 명세(규칙)를 정의하는 인터페이스입니다.
 * 이 인터페이스를 구현하는 클래스는 여기에 선언된 메소드를 반드시 구현해야 합니다.
 * 이를 통해 데이터 접근 방식(예: JDBC, JPA)이 변경되더라도, 이 인터페이스를 사용하는
 * 서비스 코드의 변경을 최소화할 수 있습니다. (느슨한 결합)
 */
public interface StoreSalesRepository {

    /**
     * 상점 ID(storeId)를 이용해 해당하는 상점 판매 정보를 조회합니다.
     * @param storeId 조회할 상점의 ID
     * @return 조회된 StoreSales 객체.
     */
    StoreSales findStoreSalesById(Integer storeId);

    /**
     * 특정 상점의 판매량을 수정합니다.
     * @param storeId 판매량을 수정할 상점의 ID
     * @param stock   새로운 판매량 (파라미터 이름이 stock이지만, 실제로는 판매량을 의미합니다)
     */
    void updateSalesAmount(Integer storeId, Integer stock);
}
