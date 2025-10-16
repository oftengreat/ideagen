package com.sadique.ideagen2.dao;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.sadique.ideagen2.model.IdeaMemo;

public interface IdeaRepository extends MongoRepository<IdeaMemo, String>{

	public List<IdeaMemo> findByIdeaCategory(String category);
	public IdeaMemo findBy_id(int id);
}
