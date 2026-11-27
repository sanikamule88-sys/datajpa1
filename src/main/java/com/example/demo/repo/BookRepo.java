package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.BookDetails;


public interface BookRepo extends JpaRepository<	BookDetails, Integer>
{

}
