package com.example.market.DTO;

import lombok.*;

/*
 * PageInfoDTO
 *
 * ▶ 역할
 * - 화면(HTML)에서 페이징 UI를 구성하기 위한 데이터 전달 객체
 * - PageInfo 유틸 클래스에서 계산된 페이징 정보를 담음
 *
 * ▶ 주요 기능
 * - 시작 페이지 번호
 * - 끝 페이지 번호
 * - 이전 페이지 이동 번호
 * - 현재 페이지 번호
 * - 다음 페이지 이동 번호
 * - 마지막 페이지 번호
 * - 전체 데이터 개수 제공
 *
 * ▶ 사용 대상
 * - Controller → View(Thymeleaf)
 * - 페이징 네비게이션 출력용
 *
 * ▶ 특징
 * - 순수 데이터 전달 객체 (비즈니스 로직 없음)
 * - Lombok을 사용하여 보일러플레이트 코드 제거
 * - PageInfo 클래스와 1:1로 연동되는 DTO
 */
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PageInfoDTO {
    private int start;      //시작페이지번호
    private int end;        //끝페이지번호
    private int prev;       //이전페이지번호
    private int current;    //현재페이지번호
    private int next;       //다음페이지번호
    private int last;       //마지막페이지번호
    private long totalRecords;  //전체갯수
}
