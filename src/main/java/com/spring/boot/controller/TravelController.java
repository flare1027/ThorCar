package com.spring.boot.controller;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.spring.boot.dto.TravelDTO;
import com.spring.boot.mapper.TravelService;

@RestController
public class TravelController {
	
	@Resource
	private TravelService travelService;

	
	@RequestMapping(value = "/travel.action",method = {RequestMethod.GET, RequestMethod.POST})
	public ModelAndView travel(TravelDTO dto,HttpServletRequest request) throws Exception{
		
		String p_name = request.getParameter("p_name");
		
		
		
		
		List<TravelDTO> lists = 
			travelService.getLists();
		
		travelService.updateHitCount(p_name);
 		
 		
		
		ModelAndView mav = new ModelAndView();
		mav.addObject("lists", lists);
		
		mav.setViewName("thorcar/travel");
		return mav;
		
	}
	
	@RequestMapping(value = "/seoul.action",method = {RequestMethod.GET, RequestMethod.POST})
	public ModelAndView seoul(HttpServletRequest request) throws Exception{
		ModelAndView mav = new ModelAndView();
		mav.setViewName("thorcar/seoul");
		return mav;
	}
	@RequestMapping(value = "/incheon.action",method = {RequestMethod.GET, RequestMethod.POST})
	public ModelAndView incheon(HttpServletRequest request) throws Exception{
		ModelAndView mav = new ModelAndView();
		mav.setViewName("thorcar/incheon");
		return mav;
	}
	@RequestMapping(value = "/jeju.action",method = {RequestMethod.GET, RequestMethod.POST})
	public ModelAndView jeju(HttpServletRequest request) throws Exception{
		ModelAndView mav = new ModelAndView();
		mav.setViewName("thorcar/jeju");
		return mav;
	}
	@RequestMapping(value = "/busan.action",method = {RequestMethod.GET, RequestMethod.POST})
	public ModelAndView busan(HttpServletRequest request) throws Exception{
		ModelAndView mav = new ModelAndView();
		mav.setViewName("thorcar/busan");
		return mav;
	}
	@RequestMapping(value = "/kangwon.action",method = {RequestMethod.GET, RequestMethod.POST})
	public ModelAndView kangwon(HttpServletRequest request) throws Exception{
		ModelAndView mav = new ModelAndView();
		mav.setViewName("thorcar/kangwon");
		return mav;
	}
	@RequestMapping(value = "/daegu.action",method = {RequestMethod.GET, RequestMethod.POST})
	public ModelAndView daegu(HttpServletRequest request) throws Exception{
		ModelAndView mav = new ModelAndView();
		mav.setViewName("thorcar/daegu");
		return mav;
	}
	@RequestMapping(value = "/gwangju.action",method = {RequestMethod.GET, RequestMethod.POST})
	public ModelAndView gwangju(HttpServletRequest request) throws Exception{
		ModelAndView mav = new ModelAndView();
		mav.setViewName("thorcar/gwangju");
		return mav;
	}
	
	
}
