package com.example.market.Util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

/*
 * FileUpload
 *
 * ▶ 역할
 * - 파일 업로드 및 삭제를 담당하는 공통 유틸리티 클래스
 * - Service 계층에서 호출되어 파일 시스템과의 작업을 처리
 *
 * ▶ 주요 기능
 * - MultipartFile 업로드
 * - UUID 기반 파일명 생성
 * - 업로드 디렉터리 자동 생성
 * - 업로드된 파일 삭제
 * - 파일 다운로드용 Resource 반환
 *
 * ▶ 설정 정보
 * - imgUploadLocation 값을 application.properties에서 주입받음
 *
 * ▶ 처리 흐름 (업로드)
 * 1. 업로드 파일 존재 여부 확인
 * 2. 원본 파일명에서 확장자 추출
 * 3. UUID를 이용해 중복되지 않는 파일명 생성
 * 4. 업로드 디렉터리 존재 여부 확인 및 생성
 * 5. 파일 저장 후 저장된 파일명 반환
 *
 * ▶ 처리 흐름 (삭제)
 * 1. 파일명 null 또는 빈 값 여부 확인
 * 2. 지정된 경로에서 파일 삭제
 *
 * ▶ 특징
 * - @Component로 스프링 빈 등록
 * - 파일 처리 로직을 Service와 분리하여 재사용성 향상
 * - 실제 파일명 대신 저장된 파일명만 반환하여 보안 강화
 */
@Component
public class FileUpload {

    @Value("${imgUploadLocation}")
    private String uploadPath;

    /*
     * 파일업로드
     * @param imgFile
     * @return 저장된 파일명
     */
    public String uploadFile(MultipartFile imgFile) {
        if(imgFile.isEmpty()) return "";

        String oriFileName = imgFile.getOriginalFilename();
        String extension = oriFileName.substring(oriFileName.lastIndexOf("."));
        String saveFileName = UUID.randomUUID() + extension;

        File uploadDir = new File(uploadPath);
        if(!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        try {
            imgFile.transferTo(new File(uploadDir, saveFileName));
            return saveFileName;
        } catch(IOException e) {
            throw new RuntimeException("파일 업로드 실패", e);
        }
    }

    /*
     * 파일삭제
     * @param fileName
     */
    public void deleteFile(String fileName) {
        if(fileName == null || fileName.isEmpty()) return;

        File targetFile = new File(uploadPath, fileName);
        if(targetFile.exists()) {
            targetFile.delete();
        }
    }

    /*
     * 파일 다운로드용 Resource 반환
     * @param fileName 저장된 파일명
     * @return Resource (파일이 존재하지 않으면 null 반환)
     */
    public Resource getFileAsResource(String fileName) {
        if(fileName == null || fileName.isEmpty()) return null;

        File file = new File(uploadPath, fileName);
        if(!file.exists()) return null;

        return new FileSystemResource(file);
    }
}
