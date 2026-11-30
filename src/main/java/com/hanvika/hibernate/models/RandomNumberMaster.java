package com.hanvika.hibernate.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.hanvika.hibernate.common.BaseEntity;


@Entity
@Table(name  = "RANDOM_NUMBER_MASTER")
public class RandomNumberMaster extends BaseEntity{

	private static final long serialVersionUID = 1L;

	public RandomNumberMaster()
	{
		
	}

	public RandomNumberMaster(Long id) {
		this.id = id;
	}

	public RandomNumberMaster(String id) {
		this.id = Long.parseLong(id);
	}

	@Column(name = "RANDOM_NUMBER", nullable = false, unique = true, columnDefinition = "NVARCHAR(32)")
	private String randomNumber;
	
	@Column(name = "CODES_YEAR", nullable = false, columnDefinition = "NVARCHAR(8)")
	private String codesYear;
	
	
}
