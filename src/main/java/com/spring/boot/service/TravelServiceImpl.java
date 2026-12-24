package com.spring.boot.service;

import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service;
import java.util.List; 

import com.spring.boot.dto.TravelDTO;
import com.spring.boot.mapper.TravelMapper;
import com.spring.boot.mapper.TravelService;

@Service
public class TravelServiceImpl implements TravelService{

	@Autowired
	private TravelMapper travelMapper;
	
	@Override
	public void insertData(TravelDTO dto) throws Exception {
		travelMapper.insertData(dto);
		
	}

	@Override
	public TravelDTO getReadData(String p_name) throws Exception {
		return travelMapper.getReadData(p_name);
	}

	@Override
	public int getDataCount() throws Exception {
		return travelMapper.getDataCount();
	}

	@Override
	public TravelDTO getReadPlace(String place) throws Exception {
		return travelMapper.getReadPlace(place);
	}

	@Override
	public void updateHitCount(String p_name) throws Exception {
		travelMapper.updateHitCount(p_name);
		
	}

	@Override
	public void updateData(TravelDTO dto) throws Exception {
		travelMapper.updateData(dto);
		
	}

	@Override
	public void deleteData(String p_name) throws Exception {
		travelMapper.deleteData(p_name);
		
	}

	@Override
	public List<TravelDTO> getLists() throws Exception {
		return travelMapper.getLists();
	}

	
	
	
}
