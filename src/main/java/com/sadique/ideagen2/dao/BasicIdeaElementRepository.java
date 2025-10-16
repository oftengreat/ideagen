package com.sadique.ideagen2.dao;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.sadique.ideagen2.model.BasicIdeaElement;

public interface BasicIdeaElementRepository extends MongoRepository<BasicIdeaElement, String>{

	public List<BasicIdeaElement> findByIdeaElement(String ideaElement);
	public List<BasicIdeaElement> findByIdeaCategory(String category);
	public BasicIdeaElement findBy_id(int id);
}
