package com.example.market.Util;

import com.example.market.DTO.PageInfoDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

/*
 * PageInfo
 *
 * ▶ 역할
 * - Spring Data JPA의 Page 객체를 기반으로
 *   화면(HTML)에서 사용할 페이징 정보를 계산하는 유틸 컴포넌트
 *
 * ▶ 주요 기능
 * - 페이지 번호 블록 계산
 * - 이전 / 다음 페이지 이동 번호 계산
 * - 전체 페이지 수 및 전체 데이터 수 제공
 *
 * ▶ 설정 정보
 * - paging.pageNumber-limit 값을 application.properties에서 주입받음
 *
 * ▶ 사용 대상
 * - Controller 또는 Service 계층
 * - Thymeleaf 페이징 UI 구성 시 사용
 *
 * ▶ 처리 흐름
 * 1. Page 객체로부터 전체 페이지 수 및 전체 데이터 수 조회
 * 2. 현재 페이지 번호 계산 (DB 기준 → 화면 기준)
 * 3. 페이지 번호 블록의 시작/끝 값 계산
 * 4. 이전/다음 페이지 이동 번호 계산
 * 5. PageInfoDTO로 페이징 정보 반환
 *
 * ▶ 특징
 * - @Component로 스프링 빈 등록
 * - 페이징 계산 로직을 Controller에서 분리
 * - 화면 로직과 비즈니스 로직 분리
 */
@Component
public class PageInfo {
    @Value("${paging.pageNumber-limit}")
    int blockLimt;

    /*
     * 페이지 정보 만들기
     * @param page
     * @return
     */
    public PageInfoDTO getPageInfo(Page<?> page){
        int totalPages = page.getTotalPages();
        long totalRecords = page.getTotalElements();

        //유효성검사(페이지 작업이 가능한지)
        if(totalPages == 0) { //페이지가 존재하지 않으면 초기값
            return new PageInfoDTO(0,0,0,0,0,0,0);
        }

        int current = page.getNumber()+1; //데이터베이스 페이지번호+1 =>HTML출력용 번호
        int halfBlock = blockLimt/2; //페이번호 목록에 중간값(1,2,<3>,4,5)
        int start = Math.max(1, current-halfBlock); //시작페이지번호(<1>)
        int end = Math.min(totalPages, start+blockLimt-1); //<5>

        int prev = Math.max(1, current-blockLimt); //current-1 1페이지단위
        int next = Math.min(totalPages, current+blockLimt); //current+1 1페이지단위

        int last = totalPages;

        return new PageInfoDTO(start,end,prev,current,next,last,totalRecords);
    }
}