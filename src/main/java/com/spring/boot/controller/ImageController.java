package com.spring.boot.controller;

import java.awt.font.ImageGraphicAttribute;  
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.PrintWriter;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Base64;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;


import com.oreilly.servlet.MultipartRequest;

import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import org.springframework.web.servlet.ModelAndView;

import com.spring.boot.dto.csCreatedDTO;
import com.spring.boot.mapper.ImageService;

import com.spring.boot.util.MyUtil;

@RestController
public class ImageController {

	@Resource
	private ImageService imageservice;

	@Autowired
	MyUtil myUtil;
	
	Connection conn;

	@RequestMapping(value = "csCreated.action", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView csCreated(csCreatedDTO dto, HttpServletRequest request) throws Exception {

		ModelAndView mav = new ModelAndView();

		mav.setViewName("thorcar/csCreated");
		return mav;
	}

	@RequestMapping(value = "csWrite.action", method = { RequestMethod.GET, RequestMethod.POST })

	public ModelAndView csWrite(csCreatedDTO dto, HttpServletRequest request, HttpServletResponse response) throws Exception {

		DefaultFileRenamePolicy policy = new DefaultFileRenamePolicy();

		String uploads = request.getRealPath("/assets/uploads");
		ModelAndView mav = new ModelAndView();
		MultipartRequest multi = new MultipartRequest(request, uploads, 5 * 1024 * 1024, "UTF-8", policy);

		System.out.println(multi.getParameter("subject"));
		System.out.println(multi.getParameter("name"));
		System.out.println(multi.getParameter("email"));
		System.out.println(multi.getParameter("content"));
		System.out.println(multi.getParameter("password"));

		Enumeration en = multi.getFileNames();
		String strName = (String) en.nextElement();
		String fname = multi.getFilesystemName(strName);

		System.out.println(uploads);
		System.out.println(fname);

		byte[] imageFile = null;	//이 변수는 파일을 그대로 넣는것
		String imgStrBase64 = "";	// 파일을 바이너리로 풀어서 Base64인코딩을 위한 용도

		ByteArrayOutputStream baos = null;
		FileInputStream fis = null;

		try {
			baos = new ByteArrayOutputStream();
			fis = new FileInputStream(uploads + File.separator + fname);

			byte[] buf = new byte[1024];
			int read = 0;

			while ((read = fis.read(buf, 0, buf.length)) != -1) {
				baos.write(buf, 0, read);
			}
			imageFile = baos.toByteArray();	// 이거슨 그냥 파일
			imgStrBase64 = Base64.getEncoder().encodeToString(imageFile);	// 컴퓨터가 잘 읽을 수 있게 파일을 테이터로 풀어줌. 문
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (baos != null) {
				baos.close();
			}
			if (fis != null) {
				fis.close();
			}
		}
		
		int maxNum = imageservice.maxNum();
		
	    dto.setNum(maxNum + 1);
        dto.setSubject(multi.getParameter("subject"));
        dto.setName(multi.getParameter("name"));
        dto.setEmail(multi.getParameter("email"));
        dto.setContent(multi.getParameter("content"));
        dto.setPassword(multi.getParameter("password"));
        dto.setImagefile(fname);
        
      
        imageservice.insertData(dto);
        response.setContentType("text/html; charset=UTF-8");
		 
		PrintWriter out = response.getWriter();
		 
		out.println("<script>alert('후기등록 감사합니다'); location.href='/csBoard.action';</script>");
		 
		out.flush();
		
		
		
		// 아래 값들로 DB 입력
		
		//multi.getParameter("subject")
		//multi.getParameter("name")
		//multi.getParameter("email")
		//multi.getParameter("content")
		//multi.getParameter("password")
		//imgFile
		
		
		mav.setViewName("thorcar/csCreated");
		return mav;

	}

	@RequestMapping(value = "csBoard.action", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView csBoard(csCreatedDTO dto, HttpServletRequest request,  HttpServletResponse response) throws Exception {
		
		String pageNum = request.getParameter("pageNum");
	    
		   int currentPage = 1;
		   
		   if(pageNum!=null) {
		     currentPage = Integer.parseInt(pageNum);
		   }
		   
		   String searchKey = request.getParameter("searchKey");
			String searchValue = request.getParameter("searchValue");
			
			if (searchValue != null) {

				if (request.getMethod().equalsIgnoreCase("GET")) {
					searchValue = URLDecoder.decode(searchValue, "UTF-8");
				}

			} else {
				searchKey = "subject";
				searchValue = "";

			}
		
		//전체 데이터의 갯수
		   int dataCount = imageservice.getDataCount(searchKey, searchValue);
				   
				   
		   //한페이지에 표시할 데이터 갯수
		   int numPerPage = 3;
		   
		   //전체 페이지의 갯수
		   int totalPage = myUtil.getPageCount(numPerPage, dataCount); //totalpage=12
		   
		   //전체 페이지의 갯수가 삭제로 인해 현재 페이지보다 작아질 경우 
		   if(currentPage>totalPage){
		      currentPage=totalPage;
		   }
		   
		   //db에서 가져올 데이터의 시작과 끝
		   int start = (currentPage-1)*numPerPage+1; //numperpage:3
		   int end = currentPage*numPerPage;
		   
		   
		   List<csCreatedDTO> lists = imageservice.getLists(start, end, searchKey, searchValue); //start,end안쓰면 에러생김 
		   
		   //페이징처리
		   String param = "";
	          if(!searchValue.equals("")){
	             
	             param = "?searchKey=" + searchKey;
	             param+= "&searchValue=" + URLEncoder.encode(searchValue, "UTF-8");
	             
	          }
		         
		   String listUrl = "/csBoard.action" + param;
		   String pageIndexList = 
		            myUtil.pageIndexList(currentPage, totalPage, listUrl);
		   
		   String articleUrl = "/csArticle.action";

			if (param.equals("")) {
				articleUrl += "?pageNum=" + currentPage;
			} else {
				articleUrl += param + "&pageNum=" + currentPage;
			}
		   
		   ModelAndView mav = new ModelAndView();

			mav.addObject("lists", lists);
			mav.addObject("pageIndexList", pageIndexList);
			mav.addObject("dataCount", dataCount);
			mav.addObject("articleUrl", articleUrl);

		   
		   mav.setViewName("thorcar/csBoard");
			return mav;

		
	}
	
	@RequestMapping(value = "csArticle.action", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView csArticle(csCreatedDTO dto, HttpServletRequest request) throws Exception {

		int num = Integer.parseInt(request.getParameter("num"));
		String pageNum = request.getParameter("pageNum");

		String searchKey = request.getParameter("searchKey");
		String searchValue = request.getParameter("searchValue");

		if (searchValue != null) {
			searchValue = URLDecoder.decode(searchValue, "UTF-8");
		}

		imageservice.updateHitCount(num);

		dto = imageservice.getReadData(num);

		if (dto == null) {

			ModelAndView mav = new ModelAndView();

			mav.setViewName("redirect:/csBoard.action?pageNum=" + pageNum);

			return mav;
		}

		int lineSu = dto.getContent().split("\n").length;

		dto.setContent(dto.getContent().replaceAll("\n", "<br/>"));

		String param = "pageNum=" + pageNum;

		if (searchValue != null) {
			param += "&searchKey=" + searchKey;
			param += "&searchValue=" + URLEncoder.encode(searchValue, "UTF-8");
		}

		

		ModelAndView mav = new ModelAndView();

		mav.setViewName("thorcar/csArticle");

		mav.addObject("dto", dto);
		mav.addObject("params", param);
		mav.addObject("lineSu", lineSu);
		mav.addObject("pageNum", pageNum);

		return mav;

	}

	
	

	
}
