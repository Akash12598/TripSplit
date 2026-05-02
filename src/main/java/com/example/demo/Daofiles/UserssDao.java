package com.example.demo.Daofiles;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery.FetchableFluentQuery;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Trips;
import com.example.demo.Entity.Userss;
import com.example.demo.Repository.UserssRepo;
import com.example.demo.services.UserssServices;

@Service
public class UserssDao implements UserssServices 
{
	@Autowired
	UserssRepo r1;

	@Override
	public void Register(Userss u1) 
	{
		r1.save(u1);
	}

	@Override
	public List<Userss> Allinfo() 
	{
		
		return r1.findAll();
	}

	@Override
	public void delete(int id)
	{
		r1.deleteById(id);
	}

	

}
