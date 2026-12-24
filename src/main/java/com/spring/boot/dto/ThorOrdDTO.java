package com.spring.boot.dto;

import java.util.Date;

import lombok.Data;

@Data
public class ThorOrdDTO {
	private int quantity, car_num, total_amount, cus_num;
	private String sid, lastdate ;
	private Date created_at;
	
	 
}
