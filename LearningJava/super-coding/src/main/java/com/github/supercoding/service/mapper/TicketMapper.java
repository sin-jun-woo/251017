package com.github.supercoding.service.mapper;

import com.github.supercoding.repository.airlineTicket.AirlineTicket;
import com.github.supercoding.web.dto.airline.Ticket;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// @Mapper: 이 인터페이스가 MapStruct 매퍼임을 나타냅니다.
// 빌드 시 MapStruct 라이브러리가 이 인터페이스의 구현 클래스를 자동으로 생성합니다.
@Mapper
public interface TicketMapper {

    // DateTimeFormatter: LocalDateTime 객체를 특정 형식의 문자열로 변환하기 위한 포맷을 정의합니다.
    // "yyyy-MM-dd HH:mm:ss" 형식 (예: "2023-10-27 15:30:00")을 사용합니다.
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // 싱글톤 인스턴스: Mappers.getMapper()를 통해 생성된 매퍼 구현체의 인스턴스를 얻습니다.
    // 이를 통해 의존성 주입 없이도 다른 곳에서 'TicketMapper.INSTANCE'로 매퍼를 쉽게 사용할 수 있습니다.
    TicketMapper INSTANCE = Mappers.getMapper(TicketMapper.class);

    // @Mapping: 원본 객체(source)와 대상 객체(target)의 필드 이름이 다를 때 매핑 규칙을 지정합니다.
    // source: 원본 객체(AirlineTicket)의 필드 이름
    // target: 대상 객체(Ticket)의 필드 이름

    // AirlineTicket의 'departureLocation' 필드를 Ticket의 'depart' 필드로 매핑합니다.
    @Mapping(target = "depart", source = "departureLocation")
    // AirlineTicket의 'arrivalLocation' 필드를 Ticket의 'arrival' 필드로 매핑합니다.
    @Mapping(target = "arrival", source = "arrivalLocation")
    // AirlineTicket의 'departureAt' 필드를 Ticket의 'departureTime' 필드로 매핑합니다.
    // qualifiedByName = "convert": 매핑 시 'convert'라는 이름으로 지정된 커스텀 메소드를 사용하라는 의미입니다.
    @Mapping(target = "departureTime", source = "departureAt", qualifiedByName = "convert")
    // AirlineTicket의 'returnAt' 필드를 Ticket의 'returnTime' 필드로 매핑합니다.
    @Mapping(target = "returnTime", source = "returnAt", qualifiedByName = "convert")
    // AirlineTicket 객체를 Ticket DTO 객체로 변환하는 메소드입니다.
    // @Mapping으로 지정하지 않은 필드들(예: ticketId, ticketType)은 이름이 같기 때문에 자동으로 매핑됩니다.
    Ticket airlineTicketToTicket(AirlineTicket airlineTicket);

    // @Named("convert"): 이 메소드의 이름을 "convert"로 지정합니다.
    // 위 @Mapping 어노테이션에서 이 이름을 사용하여 LocalDateTime 타입을 String 타입으로 변환하는 로직을 호출합니다.
    static String localDateTimeToString(LocalDateTime localDateTime){
        // LocalDateTime 객체를 위에서 정의한 formatter를 사용하여 문자열로 변환하고 반환합니다.
        return localDateTime.format(formatter);
    }
}
