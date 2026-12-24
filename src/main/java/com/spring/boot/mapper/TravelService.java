package com.spring.boot.mapper;

import java.util.List;

import com.spring.boot.dto.TravelDTO;

public interface TravelService {
	
	public void insertData(TravelDTO dto) throws Exception;
	
	public TravelDTO getReadData(String p_name) throws Exception;
	
	public int getDataCount() throws Exception;
	
	public TravelDTO getReadPlace(String place) throws Exception;
	
	public void updateHitCount(String p_name) throws Exception;
	
	public void updateData(TravelDTO dto) throws Exception;
	
	public void deleteData(String p_name) throws Exception;
	
	public List<TravelDTO> getLists() throws Exception;


}
