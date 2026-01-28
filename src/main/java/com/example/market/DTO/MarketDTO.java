package com.example.market.DTO;

/*
 * MarketDTO
 *
 * ▶ 역할
 * - Controller ↔ Service 계층 간 데이터 전달 객체
 * - 중고거래 상품 관련 사용자 입력 데이터를 담는 용도
 *
 * ▶ 주요 기능
 * - 상품 제목, 설명, 가격, 카테고리, 상태 정보 전달
 * - 조회수, 좋아요 수, 상품 이미지 정보 관리
 *
 * ▶ 특징
 * - Entity와 분리하여 사용
 * - 파일 업로드 처리를 위한 필드 포함
 * - DB와 직접적인 연관 없음
 */

import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MarketDTO {
    private Long            id;             //상품번호
    private String          title;          //상품제목
    private String          description;    //상품상세설명
    private Integer         price;          //판매가격
    private String          category;       //상품카테고리
    private String          status;         //상품 상태 (판매중 / 세일중 / 예약 / 판매중단)
    private Integer         viewCount;      //조회수
    private Integer         likeCount;      //좋아요 수
    private String          imageFileName;  //업로드한 상품 이미지 파일명
    private LocalDateTime   regDate;        //등록일
    private LocalDateTime   modDate;        //수정일

}
