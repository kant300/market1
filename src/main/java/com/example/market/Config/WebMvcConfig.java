package com.example.market.Config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/*
 * WebMvcConfig
 *
 * ▶ 역할
 * - Spring MVC 설정을 담당하는 설정 클래스
 * - 정적 리소스(업로드 이미지) 접근 경로를 매핑
 *
 * ▶ 주요 기능
 * - 서버 로컬 파일 시스템에 저장된 파일을
 *   웹 브라우저에서 접근 가능하도록 설정
 *
 * ▶ 설정 정보
 * - uploadPath 값을 application.properties에서 주입받음
 *
 * ▶ 사용 대상
 * - 파일 업로드 기능
 * - 이미지 미리보기 및 화면 출력
 *
 * ▶ 처리 흐름
 * 1. application.properties에서 uploadPath 로드
 * 2. addResourceHandlers()를 통해 리소스 핸들러 등록
 * 3. /images/* 요청을 로컬 파일 경로로 매핑
 *
 * ▶ 특징
 * - @Configuration으로 설정 클래스 선언
 * - WebMvcConfigurer 구현
 * - 파일 업로드 후 별도 Controller 없이 이미지 접근 가능
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    @Value("${uploadPath}")
    String uploadPath;

    /*
     * WebMvcConfigurer에 리소스 추가
     * @param registry
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/images/**")
                .addResourceLocations(uploadPath);
    }
}