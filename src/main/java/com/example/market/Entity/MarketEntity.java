package com.example.market.Entity;

/*
 * MarketEntity
 *
 * ▶ 역할
 * - 중고거래 상품 정보를 데이터베이스에 저장하기 위한 엔티티 클래스
 * - JPA를 통해 상품 테이블과 매핑됨
 *
 * ▶ 주요 기능
 * - 상품 제목, 설명, 가격, 카테고리, 상태 관리
 * - 조회수, 좋아요 수, 상품 이미지 정보 관리
 *
 * ▶ 특징
 * - @Entity로 선언되어 JPA 관리 대상
 * - DB 테이블의 컬럼 구조를 그대로 반영
 * - 비즈니스 로직을 포함하지 않음
 */

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "market")
@Getter @Setter
@ToString @Builder
@AllArgsConstructor @NoArgsConstructor
public class MarketEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long            id;             //상품번호
    @Column(name = "title", length = 100, nullable = false)
    private String          title;          //상품제목
    @Column(name = "description", length = 500)
    private String          description;    //상품상세설명
    @Column(name = "price", nullable = false)
    private Integer         price;          //판매가격
    @Column(name = "category")
    private String          category;       //상품카테고리
    @Column(name = "status")
    private String          status;         //상품 상태 (판매중 / 세일중 / 예약 / 판매중단)
    @Column(name = "viewCount")
    private Integer         viewCount;      //조회수
    @Column(name = "likeCount")
    private Integer         likeCount;      //좋아요 수
    @Column(name = "imageFileName", length = 255)
    private String          imageFileName;  //업로드한 상품 이미지 파일명
    @Column(name = "regDate")
    private LocalDateTime   regDate;        //등록일
    @Column(name = "modDate")
    private LocalDateTime   modDate;        //수정일
}