package com.hanvika.hibernate.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import com.hanvika.hibernate.common.BaseEntity;


@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "USER_TYPE_MASTER")
public class UserTypeMaster extends BaseEntity
{

    private static final long serialVersionUID = 1L;

    public UserTypeMaster()
    {

    }

    public UserTypeMaster(Long id)
    {
        this.id = id;
    }

    public UserTypeMaster(String id)
    {
        this.id = Long.parseLong(id);
    }

    @Column(name="NAME")
    private String name;

    @Column(name="DESCRIPTION")
    private String description;
    
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
