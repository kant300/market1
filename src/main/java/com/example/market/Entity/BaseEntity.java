package com.example.market.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/*
 * BaseEntity
 *
 * ▶ 역할
 * - 모든 Entity에서 공통으로 사용하는
 *   등록일자 / 수정일자 필드를 관리하는 추상 클래스
 *
 * ▶ 주요 기능
 * - 엔티티 생성 시 등록일자 자동 저장
 * - 엔티티 수정 시 수정일자 자동 갱신
 *
 * ▶ 사용 대상
 * - 생성/수정 시간 관리가 필요한 모든 Entity
 *
 * ▶ 적용 방법
 * - BaseEntity를 상속받아 사용
 *
 * ▶ 특징
 * - @MappedSuperclass 사용
 *   → 테이블로 생성되지 않고, 컬럼만 상속
 * - Spring Data JPA Auditing 기능 사용
 * - 중복 코드 제거 및 유지보수성 향상
 */
@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {
    @Column(name="regDate", updatable = false)
    @CreatedDate
    private LocalDateTime regDate;
    @Column(name="modDate")
    @LastModifiedDate
    private LocalDateTime modDate;
}
