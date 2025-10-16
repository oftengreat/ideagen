package com.sadique.ideagen2.dao;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.sadique.ideagen2.model.IdeaConfig;

public interface IdeaConfigRepository extends MongoRepository<IdeaConfig, String>{
	public List<IdeaConfig> findByCategory(String category);
	public IdeaConfig findBy_id(int id);
}
