package com.hanvika.hibernate.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import com.hanvika.hibernate.common.BaseEntity;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "CENTRAL_DB_STATE_MASTER")
public class CentralDB_StateMaster extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public CentralDB_StateMaster() {
	}

	@Column(name = "STATE", columnDefinition = "NVARCHAR(100)", unique = true)
	private String state;

	@Column(name = "LANGUAGE", columnDefinition = "NVARCHAR(20)")
	private String language;

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

}
