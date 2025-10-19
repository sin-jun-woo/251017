// /Users/shin-junwoo/슈퍼코딩/코드 설명/251017/LearningJava/super-coding/src/main/java/com/github/supercoding/config/JdbcConfig.java

package com.github.supercoding.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

// @Configuration: 이 클래스가 Spring의 설정 파일임을 나타냅니다.
// Spring 컨테이너는 이 클래스를 스캔하여 @Bean으로 정의된 객체(Bean)들을 생성하고 관리합니다.
@Configuration
public class JdbcConfig {

    // @Bean: 이 메소드가 반환하는 객체를 Spring의 Bean으로 등록하라는 의미입니다.
    // 이 Bean은 애플리케이션의 다른 부분에서 주입받아 사용할 수 있습니다.
    @Bean
    public DataSource dataSource1(){
        // DriverManagerDataSource: JDBC 드라이버를 통해 데이터베이스 연결을 생성하는 가장 간단한 DataSource 구현체입니다.
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        // 데이터베이스 접속에 사용할 사용자 이름을 설정합니다.
        dataSource.setUsername("root");
        // 데이터베이스 접속에 사용할 비밀번호를 설정합니다.
        dataSource.setPassword("wnsdn0204");
        // 사용할 JDBC 드라이버 클래스의 전체 이름을 설정합니다. 여기서는 MySQL 드라이버를 사용합니다.
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        // 접속할 데이터베이스의 URL을 설정합니다. 'chapter_96' 데이터베이스에 연결합니다.
        dataSource.setUrl("jdbc:mysql://localhost:3306/chapter_96?useUnicode=true&characterEncoding=UTF-8");
        // 설정이 완료된 DataSource 객체를 반환합니다.
        return dataSource;
    }

    // 두 번째 데이터베이스 연결을 위한 DataSource Bean을 설정합니다.
    @Bean
    public DataSource dataSource2(){
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setUsername("root");
        dataSource.setPassword("wnsdn0204");
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        // 이번에는 'chapter_97' 데이터베이스에 연결하도록 URL을 설정합니다.
        dataSource.setUrl("jdbc:mysql://localhost:3306/chapter_97?useUnicode=true&characterEncoding=UTF-8");
        return dataSource;
    }

    // 첫 번째 데이터베이스(dataSource1)를 사용하기 위한 JdbcTemplate Bean을 설정합니다.
    // JdbcTemplate은 JDBC를 더 쉽고 편리하게 사용할 수 있도록 도와주는 Spring의 클래스입니다.
    @Bean
    public JdbcTemplate jdbcTemplate1(){
        // dataSource1() 메소드를 호출하여 이전에 정의한 dataSource1 Bean을 주입받아 JdbcTemplate을 생성합니다.
        return new JdbcTemplate(dataSource1());
    }

    // 두 번째 데이터베이스(dataSource2)를 사용하기 위한 JdbcTemplate Bean을 설정합니다.
    @Bean
    public JdbcTemplate jdbcTemplate2(){
        // dataSource2() 메소드를 호출하여 dataSource2 Bean을 주입받아 JdbcTemplate을 생성합니다.
        return new JdbcTemplate(dataSource2());
    }

    // 첫 번째 데이터베이스(dataSource1)에 대한 트랜잭션 관리자 Bean을 설정합니다.
    // @Bean(name = "tm1"): 이 Bean의 이름을 "tm1"으로 명시적으로 지정합니다.
    @Bean(name = "tm1")
    public PlatformTransactionManager transactionManager1(){
        // DataSourceTransactionManager는 JDBC 트랜잭션을 관리하는 구현체입니다.
        // dataSource1()을 사용하여 dataSource1에 대한 트랜잭션을 관리하도록 설정합니다.
        return new DataSourceTransactionManager(dataSource1());
    }

    // 두 번째 데이터베이스(dataSource2)에 대한 트랜잭션 관리자 Bean을 설정합니다.
    // @Bean(name = "tm2"): 이 Bean의 이름을 "tm2"로 지정합니다.
    @Bean(name = "tm2")
    public PlatformTransactionManager transactionManager2(){
        // dataSource2()를 사용하여 dataSource2에 대한 트랜잭션을 관리하도록 설정합니다.
        return new DataSourceTransactionManager(dataSource2());
    }

}
