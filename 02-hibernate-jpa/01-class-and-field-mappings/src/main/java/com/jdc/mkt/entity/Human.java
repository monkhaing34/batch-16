package com.jdc.mkt.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "human_tbl")
@IdClass(HumanPk.class)
public class Human {
	
//	@EmbeddedId
//	private HumanPk id;
	private String name;
	
	@Id
	private String phone;
	@Id
	private String email;

	
	

}
