package com.example.market.Repository;

import com.example.market.Entity.MarketEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/*
 * MarketRepository
 *
 * ▶ 역할
 * - MarketEntity에 대한 데이터 접근 계층
 * - 중고거래 상품 데이터베이스 CRUD 작업 담당
 *
 * ▶ 주요 기능
 * - 기본 CRUD 제공 (JpaRepository 상속)
 * - 페이징, 정렬 기능 제공
 *
 * ▶ 특징
 * - SQL 작성 없이 JPA 메서드 사용
 * - Service 계층에서 호출됨
 */
public interface MarketRepository extends JpaRepository<MarketEntity, Long> {

}
