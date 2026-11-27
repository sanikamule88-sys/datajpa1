package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.BookDetails;
import com.example.demo.repo.BookRepo;
 @Service
public class BookServiceImpl implements BookService
{
    @Autowired
	 BookRepo bookRepo;

	@Override
	public void BookStore(BookDetails D) {
		// TODO Auto-generated method stub
		bookRepo.save(D);
	}
}
