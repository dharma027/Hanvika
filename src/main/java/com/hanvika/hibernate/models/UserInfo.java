package com.hanvika.hibernate.models;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import com.hanvika.hibernate.common.BaseEntity;
import com.hanvika.hibernate.models.UserTypeMaster;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "USER_MASTER")
public class UserInfo extends BaseEntity
{
	private static final long serialVersionUID = 1L;

    public UserInfo()
    {
    }

    public UserInfo(Long id)
    {
        this.id = id; 
    }

    public UserInfo(String id)
    {
        this.id = Long.parseLong(id);
    }
    
    
    @Column(name = "NAME")
    private String name;
    
    @Column(name = "MOBILE_NO")
    private String mobileNo;

    @Column(name = "EMAIL_ID")
    private String emailId;
    
    @Column(name = "EMP_ID")
    private String empId;

    @Column(name = "PASSWORD")
    private String password;

    @OneToOne
    @JoinColumn(name = "USER_TYPE_ID")
    @org.hibernate.annotations.NotFound(action = org.hibernate.annotations.NotFoundAction.IGNORE)
    private UserTypeMaster userType;
    
    
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public UserTypeMaster getUserType() {
		return userType;
	}

	public void setUserType(UserTypeMaster userType) {
		this.userType = userType;
	}

	@Override
	public String toString() {
		return "UserInfo [name=" + name + ", mobileNo=" + mobileNo + ", emailId=" + emailId + ", empId=" + empId
				+ ", password=" + password + ", userType=" + userType + "]";
	}



	

	}