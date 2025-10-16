package com.sadique.ideagen2.dao;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.sadique.ideagen2.model.BasicChannelElement;

public interface BasicChannelElementRepository extends MongoRepository<BasicChannelElement, String>{

	public List<BasicChannelElement> findByIdeaElement(String ideaElement);
	public BasicChannelElement findBy_id(int id);
}
