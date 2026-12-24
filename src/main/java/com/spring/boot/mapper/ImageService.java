package com.spring.boot.mapper;


import java.util.List;
import java.util.Map;

import com.spring.boot.dto.csCreatedDTO;


public interface ImageService {
	

		
	public void insertData(csCreatedDTO dto) throws Exception;
	
	public int maxNum() throws Exception;
		
	public int getDataCount(String searchKey, String searchValue) throws Exception;
	
	public List<csCreatedDTO> getLists(int start, int end, String searchKey, String searchValue) throws Exception;
	
	public List<csCreatedDTO> getLists1() throws Exception;
	
	public List<csCreatedDTO> preReadData(String searchKey, String searchValue) throws Exception;
		
    public List<csCreatedDTO> nextReadData(String searchKey, String searchValue) throws Exception;
		
    public csCreatedDTO getReadData(int num) throws Exception;
			
	public void deleteData(int num) throws Exception;
			
	int saveImage(csCreatedDTO userImage);
	
	Map<String, Object> selectImage(int idx);	
	
	public void updateHitCount(int num) throws Exception;
	

	

}
