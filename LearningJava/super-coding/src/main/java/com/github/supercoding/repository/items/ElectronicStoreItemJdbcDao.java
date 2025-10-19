package com.github.supercoding.repository.items;

// import lombok.RequiredArgsConstructor; // 현재 코드에서는 사용되지 않음
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

// @Repository: 이 클래스가 데이터 접근 계층(DAO)의 컴포넌트임을 Spring 컨테이너에 알립니다.
// Spring은 이 클래스를 스캔하여 Bean으로 등록하고 관리합니다.
@Repository
// ElectronicStoreLtemRepository 인터페이스를 구현합니다.
// 이를 통해 데이터 접근 계층의 구현과 역할을 분리할 수 있습니다.
public class ElectronicStoreItemJdbcDao implements ElectronicStoreLtemRepository {

    // final JdbcTemplate: JDBC를 더 쉽고 편리하게 사용하도록 도와주는 Spring의 핵심 클래스입니다.
    // 데이터베이스 연결, 쿼리 실행, 결과 처리, 예외 처리 등을 간소화해줍니다.
    private final JdbcTemplate jdbcTemplate;

    // RowMapper: 데이터베이스 쿼리 결과(ResultSet)의 각 행(row)을 특정 자바 객체(ItemEntity)로 변환(mapping)하는 방법을 정의합니다.
    // static으로 선언하여 이 클래스의 모든 인스턴스가 동일한 RowMapper를 공유하게 하여 메모리를 효율적으로 사용합니다.
    static RowMapper<ItemEntity> itemEntityRowMapper = (((rs, rowNum) ->
            // ItemEntity의 Builder 패턴을 사용하여 ResultSet의 데이터를 객체 필드에 매핑합니다.
            new ItemEntity.ItemEntityBuilder()
                    .id(rs.getInt("id"))
                    .name(rs.getNString("name")) // name 컬럼 값을 가져옵니다.
                    .type(rs.getNString("type")) // type 컬럼 값을 가져옵니다.
                    .price(rs.getInt("price"))
                    .storeId(rs.getInt("store_id"))
                    .stock(rs.getInt("stock"))
                    .cpu(rs.getNString("cpu"))
                    .capacity(rs.getNString("capacity")).build())); // 최종적으로 ItemEntity 객체를 생성합니다.


    // 생성자: ElectronicStoreItemJdbcDao 객체가 생성될 때 호출됩니다.
    // @Qualifier("jdbcTemplate1"): Spring 컨테이너에 동일한 타입(JdbcTemplate)의 Bean이 여러 개 있을 때,
    // "jdbcTemplate1"이라는 이름을 가진 Bean을 주입하도록 명시합니다. (JdbcConfig.java에 정의됨)
    public ElectronicStoreItemJdbcDao(@Qualifier("jdbcTemplate1") JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // item 테이블의 모든 데이터를 조회하는 메소드입니다.
    @Override
    public List<ItemEntity> findAllItems() {
        // jdbcTemplate.query(): SELECT 쿼리를 실행하고, 결과를 리스트 형태로 반환합니다.
        // 첫 번째 인자: 실행할 SQL 쿼리
        // 두 번째 인자: 쿼리 결과를 객체로 매핑할 RowMapper
        return jdbcTemplate.query("SELECT * FROM item", itemEntityRowMapper);
    }

    // 새로운 아이템을 데이터베이스에 저장하는 메소드입니다.
    @Override
    public Integer saveItem(ItemEntity itemEntity) {
        // jdbcTemplate.update(): INSERT, UPDATE, DELETE 등 데이터 변경을 위한 쿼리를 실행합니다.
        // '?'는 파라미터 바인딩을 위한 위치 지정자이며, 뒤따르는 인자들로 순서대로 치환됩니다.
        jdbcTemplate.update("INSERT INTO item(name, type, price, cpu, capacity) VALUES (?, ?, ?, ?, ?)",
                itemEntity.getName(), itemEntity.getType(), itemEntity.getPrice(),
                itemEntity.getCpu(), itemEntity.getCapacity());

        // 방금 삽입한 아이템의 ID를 조회하기 위해, name으로 다시 아이템을 조회합니다.
        // jdbcTemplate.queryForObject(): 단 하나의 결과 행만 반환하는 쿼리에 사용됩니다.
        ItemEntity itemEntityFound = jdbcTemplate.queryForObject("SELECT * FROM item WHERE name = ?", itemEntityRowMapper, itemEntity.getName());
        // 조회된 아이템의 ID를 반환합니다.
        return itemEntityFound.getId();
    }

    // 특정 ID를 가진 아이템의 정보를 수정하는 메소드입니다.
    @Override
    public ItemEntity updateItemEntity(Integer idInt, ItemEntity itemEntity) {
        // jdbcTemplate.update()를 사용하여 특정 ID를 가진 아이템의 정보를 수정합니다.
        jdbcTemplate.update("UPDATE item " +
                        "SET name = ?, type = ?, price = ?, cpu =?, capacity = ?" +
                        "WHERE id = ?",
                itemEntity.getName(), itemEntity.getType(), itemEntity.getPrice(),
                itemEntity.getCpu(), itemEntity.getCapacity(), idInt);

        // 수정된 아이템 정보를 다시 조회하여 반환합니다.
        return jdbcTemplate.queryForObject("SELECT * FROM item WHERE id = ?", itemEntityRowMapper, idInt);
    }

    // 특정 ID를 가진 아이템을 삭제하는 메소드입니다.
    @Override
    public void deleteItem(int idInt) {
        // jdbcTemplate.update()를 사용하여 특정 ID의 아이템을 삭제합니다.
        jdbcTemplate.update("DELETE FROM item WHERE id = ?", idInt);
    }

    // 특정 ID를 가진 아이템 하나를 조회하는 메소드입니다.
    @Override
    public ItemEntity findItemById(Integer idInt) {
        // jdbcTemplate.queryForObject()를 사용하여 ID로 아이템을 조회하고 ItemEntity 객체로 반환합니다.
        return jdbcTemplate.queryForObject("SELECT * FROM item WHERE id = ?", itemEntityRowMapper, idInt);
    }

    // 특정 아이템의 재고 수량을 수정하는 메소드입니다.
    @Override
    public void updateItemStock(Integer itemId, Integer stock) {
        // jdbcTemplate.update()를 사용하여 특정 아이템의 'stock' 컬럼 값만 수정합니다.
        jdbcTemplate.update("UPDATE item " +
                        "SET stock = ? " +
                        "WHERE id = ?",
                stock, itemId);
    }
}
