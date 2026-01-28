package com.example.market.Service;

import com.example.market.DTO.MarketDTO;
import com.example.market.Entity.MarketEntity;
import com.example.market.Repository.MarketRepository;
import com.example.market.Util.FileUpload;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/*
 * MarketService
 *
 * ▶ 역할
 * - 중고거래 상품에 대한 비즈니스 로직 정의
 * - Controller와 Repository 사이의 중간 계층
 *
 * ▶ 주요 기능
 * - 상품 등록
 * - 상품 목록 조회 (페이징)
 * - 상품 상세 조회
 * - 상품 수정
 * - 상품 삭제
 * - 조회수 증가
 * - 좋아요 증가
 */
@Service
@RequiredArgsConstructor
public class MarketService {

    @Value("${paging.pageItem-limit}")
    int pageLimit = 20;

    private final MarketRepository marketRepository;
    private final FileUpload fileUpload;
    private final ModelMapper modelMapper;


    /*
     * 전체조회 처리    findAll()
     * 1. 데이터베이스에서 조회할 페이지정보를 만든다.Pageable pageable
     * 2. 페이지 정보를 통해 데이터를 조회한다.
     * 3. Controller에 전달할 DTO로 변환한다. Page<MarketDTO>
     */
    public Page<MarketDTO> findAll(Pageable pageable){
        int currentPage = pageable.getPageNumber()-1;
        Pageable page = PageRequest.of(
                currentPage,
                pageLimit,
                Sort.by("id").descending()
        );

        Page<MarketEntity> marketEntities = marketRepository.findAll(page);
        Page<MarketDTO> marketDTOS = marketEntities.map(
                marketEntity-> modelMapper.map(marketEntity, MarketDTO.class)
        );
        return marketDTOS;
    }



    /*
     * 개별조회 처리  findById()
     * 1. 요청한 상품이 존재하는지 조회한다.
     * 2. 조회한 데이터를 Controller에 전달하기 위해 DTO로 변환한다. MarketDTO
     */
    public MarketDTO findById(Long id){
        MarketEntity marketEntity = marketRepository.findById(id).orElseThrow();
        return modelMapper.map(marketEntity, MarketDTO.class);
    }


    /*
     * 신규등록 처리  save()
     * 1. 상품 이미지 파일을 저장한다.
     * 2. 저장된 파일명이 있다면 DTO에 반영한다.
     * 3. 데이터베이스에 저장하기 위해 Entity로 변환한다.
     */
    public void save(MarketDTO dto,
                     MultipartFile imageFile){
        String newImageFileName = fileUpload.uploadFile(imageFile);//파일저장
        if(!newImageFileName.isEmpty()) dto.setImageFileName(newImageFileName);

        MarketEntity marketEntity = modelMapper.map(dto, MarketEntity.class);
        marketEntity.setViewCount(0);
        marketEntity.setLikeCount(0);


        marketRepository.save(marketEntity);
    }



    /*
     * 수정 처리    update()
     * 1. 전달받은 DTO가 데이터베이스에 존재하는지 조회한다.
     * 2. 새 이미지 파일이 있다면 기존 파일을 삭제 후 다시 저장한다.
     * 3. 데이터베이스에 저장하기 위해 Entity로 변환한다.
     */
    public void update(MarketDTO dto,
                     MultipartFile imageFile){
        MarketEntity marketEntity = marketRepository.findById(dto.getId()).orElseThrow();

        String newImageFileName = fileUpload.uploadFile(imageFile);//파일저장
        if(!newImageFileName.isEmpty()) dto.setImageFileName(newImageFileName);

        MarketEntity Entity = modelMapper.map(dto, MarketEntity.class);
        Entity.setViewCount(marketEntity.getViewCount());
        Entity.setLikeCount(marketEntity.getLikeCount());

        marketRepository.save(Entity);
    }


    /*
     * 삭제 처리    delete
     * 1. 요청한 상품이 존재하는지 조회한다.
     * 2. 상품 이미지 파일을 삭제한다.
     * 3. 데이터베이스에서 대상을 삭제한다.
     */
    public void delete(Long id){
        MarketEntity marketEntity = marketRepository.findById(id).orElseThrow();
        fileUpload.deleteFile(marketEntity.getImageFileName());
        marketRepository.deleteById(id);
    }


    /*
     * 조회수 증가 처리    increaseViewCount()
     * 1. 요청한 상품이 데이터베이스에 존재하는지 조회한다.
     * 2. 해당 상품의 조회수를 1 증가시킨다.
     * 3. 트랜잭션 종료 시 변경 사항을 데이터베이스에 반영한다.
     */
    @Transactional
    public void increaseViewCount(Long id){
        MarketEntity marketEntity = marketRepository.findById(id).orElseThrow();
        marketEntity.setViewCount(marketEntity.getViewCount()+1);
    }


    /*
     * 좋아요 수 증가 처리      increaseLikeCount()
     * 1. 요청한 상품이 데이터베이스에 존재하는지 조회한다.
     * 2. 해당 상품의 좋아요 수를 1 증가시킨다.
     * 3. 트랜잭션 종료 시 변경 사항을 데이터베이스에 반영한다.
     */
    @Transactional
    public void increaseLikeCount(Long id){
        MarketEntity marketEntity = marketRepository.findById(id).orElseThrow();
        marketEntity.setLikeCount(marketEntity.getLikeCount()+1);
    }


}
