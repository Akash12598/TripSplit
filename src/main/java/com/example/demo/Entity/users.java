package com.example.demo.Entity;

import java.time.LocalDate;

import org.apache.catalina.User;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class users
{
	@Id
	private String userId;
	@OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id")
    private UserProfile userProfile;
	private String is_phone_verified;
	private String acount_status;
	private String last_login_at;
	public String getUserId()
	{
		return userId;
	}
	public void setUserId(String userId)
	{
		this.userId = userId;
	}
	public UserProfile getUserProfile() 
	{
		return userProfile;
	}
	public void setUserProfile(UserProfile userProfile) 
	{
		this.userProfile = userProfile;
	}
	public String getIs_phone_verified() 
	{
		return is_phone_verified;
	}
	public void setIs_phone_verified(String is_phone_verified) 
	{
		this.is_phone_verified = is_phone_verified;
	}
	public String getAcount_status()
	{
		return acount_status;
	}
	public void setAcount_status(String acount_status)
	{
		this.acount_status = acount_status;
	}
	public String getLast_login_at()
	{
		return last_login_at;
	}
	public void setLast_login_at(String last_login_at) 
	{
		this.last_login_at = last_login_at;
	}
	@Override
	public String toString() 
	{
		return "users [userId=" + userId + ", userProfile=" + userProfile + ", is_phone_verified=" + is_phone_verified
				+ ", acount_status=" + acount_status + ", last_login_at=" + last_login_at + "]";
	}
}
