package com.example.demo.Entity;

import java.time.LocalDateTime;
import java.time.LocalTime;

import com.example.demo.Enums_Files.Acount_status;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class Users
{

    @Id
    @Column(name = "user_id")
    private String userId;

    @Column(name = "phone_number")
    private Long phoneNumber;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @Column(name="last_login_at")
	private LocalDateTime last_login_At;
    
    @Column(name="is_phone_verified")
    private Boolean is_phone_verified;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "ac_status")
    private Acount_status acStatus;

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Long getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(Long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public LocalDateTime getDeletedAt() {
		return deletedAt;
	}

	public void setDeletedAt(LocalDateTime deletedAt) {
		this.deletedAt = deletedAt;
	}

	public LocalDateTime getLast_login_At() {
		return last_login_At;
	}

	public void setLast_login_At(LocalDateTime last_login_At) {
		this.last_login_At = last_login_At;
	}

	public Boolean getIs_phone_verified() {
		return is_phone_verified;
	}

	public void setIs_phone_verified(Boolean is_phone_verified) {
		this.is_phone_verified = is_phone_verified;
	}

	public Acount_status getAcStatus() {
		return acStatus;
	}

	public void setAcStatus(Acount_status acStatus) {
		this.acStatus = acStatus;
	}

	@Override
	public String toString() {
		return "Users [userId=" + userId + ", phoneNumber=" + phoneNumber + ", createdAt=" + createdAt + ", updatedAt="
				+ updatedAt + ", deletedAt=" + deletedAt + ", last_login_At=" + last_login_At + ", is_phone_verified="
				+ is_phone_verified + ", acStatus=" + acStatus + "]";
	} 
    
    

}
