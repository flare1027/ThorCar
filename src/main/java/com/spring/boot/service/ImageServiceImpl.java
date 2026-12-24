package com.spring.boot.service;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.boot.dto.csCreatedDTO;
import com.spring.boot.mapper.ImageMapper;
import com.spring.boot.mapper.ImageService;

@Service
public class ImageServiceImpl implements ImageService {
	
	@Autowired
	private ImageMapper imageMapper;

	@Override
	public void insertData(csCreatedDTO dto) throws Exception {
		
		imageMapper.insertData(dto);
	}

	@Override
	public int maxNum() throws Exception {
		
		return imageMapper.maxNum();
	}

	@Override
	public int getDataCount(String searchKey, String searchValue) throws Exception {
		
		return imageMapper.getDataCount(searchKey, searchValue);
	}

	@Override
	public List<csCreatedDTO> getLists(int start, int end, String searchKey, String searchValue) throws Exception {
		
		return imageMapper.getLists(start, end, searchKey, searchValue);
	}

	@Override
	public csCreatedDTO getReadData(int num) throws Exception {
		
		return imageMapper.getReadData(num);
	}

	@Override
	public void deleteData(int num) throws Exception {
		
		imageMapper.deleteData(num);
	}

	@Override
	public int saveImage(csCreatedDTO userImage) {
		
		return imageMapper.saveImage(userImage);
	}

	@Override
	public Map<String, Object> selectImage(int idx) {
		
		return imageMapper.selectImage(idx);
		
	}
	
	@Override
	public void updateHitCount(int num) throws Exception {
		
		imageMapper.updateHitCount(num);
		
	}

	@Override
	public List<csCreatedDTO> preReadData(String searchKey, String searchValue)
			throws Exception {
		
		return imageMapper.preReadData(searchKey, searchValue);
	}

	@Override
	public List<csCreatedDTO> nextReadData(String searchKey, String searchValue) throws Exception {
		
		return imageMapper.nextReadData(searchKey, searchValue);
	}

	@Override
	public List<csCreatedDTO> getLists1() throws Exception {
		// TODO Auto-generated method stub
		return imageMapper.getLists1();
	}
	
	


}
