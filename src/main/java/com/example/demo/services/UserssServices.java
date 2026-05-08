package com.example.demo.services;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Entity.Trips;
import com.example.demo.Entity.Userss;

public interface UserssServices 
{
	public void Register(Userss u1,MultipartFile image);
	
	public List<Userss>Allinfo();
	
	public void delete(int id);
	
	

}
