package com.example.market.Controller;

/*
 * MarketController (Modal 기반)
 *
 * ▶ 역할
 * - 사용자 요청(URL)을 처리하는 컨트롤러
 * - 화면(View)과 Service를 연결
 *
 * ▶ 주요 기능
 * - 상품 목록 요청 처리
 * - Modal 기반 상품 등록/수정 처리
 * - 상품 상세 조회
 * - 상품 삭제
 * - 조회수 및 좋아요 증가 처리
 *
 * ▶ 처리 흐름
 * 1. 사용자 요청 수신
 * 2. Service 호출
 * 3. 결과를 Model 또는 JSON으로 반환
 *
 * ▶ 특징
 * - @Controller 사용
 * - Thymeleaf와 Ajax Modal 연동
 */

import com.example.market.DTO.MarketDTO;
import com.example.market.DTO.PageInfoDTO;
import com.example.market.Service.MarketService;
import com.example.market.Util.FileUpload;
import com.example.market.Util.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequiredArgsConstructor
@RequestMapping("/market")
public class MarketController {
    private final MarketService marketService;
    private final FileUpload fileUpload;
    private final PageInfo pageInfoUtil;

    /*
     * 전체보기 요청
     * 1. 서비스에 전체조회를 처리한다.
     * 2. 페이지정보를 만든다.
     * 3. 결과 DTO와 페이지 정보를 HTML에 전달한다.
     */
    @GetMapping
    public String listForm(@PageableDefault(page = 1) Pageable pageable, Model model){
        Page<MarketDTO> list = marketService.findAll(pageable);
        PageInfoDTO pageInfoDTO = pageInfoUtil.getPageInfo(list);

        model.addAttribute("marketDTO", list);
        model.addAttribute("pageInfoDTO", pageInfoDTO);
        return "market";
    }

   

    /*
     * 개별조회 요청 (Modal에서도 사용)
     * 1. 조회할 id를 서비스에 전달하여 조회한다.
     * 2. 결과 DTO를 JSON으로 반환
     */
    @GetMapping("/read/{id}")
    @ResponseBody
    public MarketDTO readForm(@PathVariable Long id){
        return marketService.findById(id);
    }

    

    /*
     * 등록/수정용 Modal 요청
     * 1. 신규는 빈 DTO 반환, 수정은 기존 DTO 반환
     * 2. JSON으로 Modal에 전달
     */
    @GetMapping({"/insert", "/update/{id}"})
    @ResponseBody
    public MarketDTO modalForm(@PathVariable(required = false) Long id){
        if(id != null) {
            return marketService.findById(id);
        }
        return new MarketDTO();
    }

    /*
     * 등록 처리 (Modal, Ajax)
     * 1. 전달받은 DTO와 파일을 서비스에 전달
     * 2. 처리 결과를 JSON으로 반환
     */
    @PostMapping("/insert")
    @ResponseBody
    public Map<String, Object> insertPorc(MarketDTO marketDTO,
                                          @RequestParam(required = false) MultipartFile imageFile){
        marketService.save(marketDTO, imageFile);

        Map<String, Object> result = new HashMap<>();
        result.put("status", "success");
        result.put("message", "상품이 등록되었습니다.");

        return result;
    }


    /*
     * 수정 처리 (Modal, Ajax)
     * 1. 전달받은 DTO와 파일을 서비스에 전달
     * 2. 처리 결과를 JSON으로 반환
     */
    @PostMapping("/update")
    @ResponseBody
    public Map<String , Object> updateProc(MarketDTO marketDTO,
                                           @RequestParam(required = false) MultipartFile imageFile){
        marketService.update(marketDTO, imageFile);

        Map<String, Object> result = new HashMap<>();
        result.put("status", "success");
        result.put("message", "상품이 수정되었습니다.");

        return result;
    }
    

    /*
     * 삭제처리 요청
     * 1. 조회할 id를 서비스에 전달하여 처리한다.
     */
    @DeleteMapping("/delete/{id}")
    @ResponseBody
    public Map<String, Object> deleteProc(@PathVariable Long id){
        marketService.delete(id);

        Map<String , Object> result = new HashMap<>();
        result.put("status", "success");
        result.put("message", "상품이 삭제되었습니다.");

        return result;
    }
    

    /*
     * 조회수 증가 처리
     * 1. 요청한 상품이 데이터베이스에 존재하는지 조회한다.
     * 2. 해당 상품의 조회수를 1 증가시킨다.
     * 3. 처리 후 상품 DTO를 반환
     */
    @PostMapping("/view/{id}")
    @ResponseBody
    public MarketDTO increaseViewCount(@PathVariable Long id) {
        marketService.increaseViewCount(id);
        return marketService.findById(id);
    }



    /*
     * 좋아요 수 증가 처리
     * 1. 요청한 상품이 데이터베이스에 존재하는지 조회한다.
     * 2. 해당 상품의 좋아요 수를 1 증가시킨다.
     * 3. 처리 후 상품 DTO를 반환
     */
    @PostMapping("/like/{id}")
    @ResponseBody
    public MarketDTO increaseLikeCount(@PathVariable Long id) {
        marketService.increaseLikeCount(id);
        return marketService.findById(id);
    }
    
}
