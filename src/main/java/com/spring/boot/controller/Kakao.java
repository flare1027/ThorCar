package com.spring.boot.controller;


import java.io.IOException;
import java.io.PrintWriter;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.websocket.Session;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.spring.boot.Scheduler;
import com.spring.boot.dto.AmountVO;
import com.spring.boot.dto.KakaoPayApprovalVO;
import com.spring.boot.dto.KakaoPayReadyVO;
import com.spring.boot.dto.LoginDTO;
import com.spring.boot.dto.ThorOrdDTO;
import com.spring.boot.mapper.ThorService;
import com.spring.boot.service.KakaoPay;

import lombok.Setter;
import lombok.extern.java.Log;

@Log
@Controller
public class Kakao {
   
   @Resource
   private ThorService thorService;
   
   @Resource
   Scheduler scheduler;

   
   @Setter(onMethod_ = @Autowired)
    private KakaoPay kakaopay;
    
    
    @GetMapping("kakaoPay")
    public void kakaoPayGet() {
        
    }
    
    @PostMapping("kakaoPay")
    public String kakaoPay(KakaoPayReadyVO vo,HttpServletRequest request) {
        log.info("kakaoPay post............................................");
        
        String sublevel = request.getParameter("sublevel");
        String subprice;
        
        if(sublevel==null || (sublevel.equals(""))) {
           
           sublevel = "Basic";
           subprice = "590000";
           
        }else {
           subprice = request.getParameter("subprice");
        }
        
        return "redirect:" + kakaopay.kakaoPayReady(sublevel, subprice);
    }
    
    @GetMapping("kakaoPaySuccess")
    public ModelAndView kakaoPaySuccess(@RequestParam("pg_token") String pg_token, 
          Model model, ThorOrdDTO dto, HttpSession session) throws Exception {
        log.info("kakaoPaySuccess get............................................");
        log.info("kakaoPaySuccess pg_token : " + pg_token);
        ModelAndView mav = new ModelAndView();
        KakaoPayApprovalVO vo = new KakaoPayApprovalVO();
        
        LoginDTO l_dto = (LoginDTO)session.getAttribute("loginDTO");
        
        int currentnum = thorService.getReadnumfromcurrentid(l_dto.getId());
        
        vo = kakaopay.kakaoPayInfo(pg_token);
        AmountVO a_vo = new AmountVO();
        model.addAttribute("info", vo);
        
        a_vo = vo.getAmount();
        
        System.out.println(vo.getSid());
        System.out.println(a_vo.getTotal());
        	
        dto.setSid(vo.getSid());
        dto.setCar_num(0);
        dto.setCus_num(currentnum);
        dto.setTotal_amount(a_vo.getTotal());
        dto.setLastdate("1993/06/18");
        dto.setCreated_at(vo.getCreated_at());
        dto.setQuantity(1);
        model.addAttribute("dto", dto);
        
        thorService.insertData1(dto);
        scheduler.startScheduler();
        mav.setViewName("thorcar/kakaoPaySuccess");
      return mav;
    }

    @GetMapping("kakaoPayCancel")
    public void kakaoPayCancelGet() {
       scheduler.stopScheduler();
        
    }
    
    @PostMapping("kakaoPayCancel")
    public void kakaoPayCancel(HttpServletResponse response, HttpSession session) throws Exception {
        log.info("kakaoPay post............................................");
        kakaopay.kakaoPayCancel();
        
        LoginDTO l_dto = (LoginDTO)session.getAttribute("loginDTO");
        int currentnum = thorService.getReadnumfromcurrentid(l_dto.getId());
        
        thorService.deleteData(currentnum);
        response.setContentType("text/html; charset=UTF-8");
        
        PrintWriter out = response.getWriter();
         
        out.println("<script>alert('구독이 취소되었습니다.'); location.href='/reservation.action';</script>");
        
        scheduler.stopScheduler();
         
        out.flush();
    }
}