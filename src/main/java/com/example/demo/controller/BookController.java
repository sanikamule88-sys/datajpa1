package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.BookDetails;
import com.example.demo.service.BookService;

@RestController
public class BookController
{
	@Autowired
	BookService bookService;
	
	@PostMapping("/store")
	public String Savebook(@RequestBody BookDetails b ) 
	{
		bookService.BookStore(b);
		return"stored";
	}
}
