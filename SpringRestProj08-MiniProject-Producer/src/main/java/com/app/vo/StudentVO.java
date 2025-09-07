package com.app.vo;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentVO
{
	
	private Integer id;
	
	private String name;
	
	private String city;
	
	private Double fees;
	
    private List<String> courses;
	
}