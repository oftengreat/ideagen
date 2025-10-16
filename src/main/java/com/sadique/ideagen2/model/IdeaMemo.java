package com.sadique.ideagen2.model;

import org.springframework.data.annotation.Id;

public class IdeaMemo {
	
	@Id
	public int _id;
	public String ideaCategory;
	public String idea;
	

	public int get_id() {
		return _id;
	}

	public void set_id(int _id) {
		this._id = _id;
	}


	public String getIdeaCategory() {
		return ideaCategory;
	}

	public void setIdeaCategory(String ideaCategory) {
		this.ideaCategory = ideaCategory;
	}

	public String getIdea() {
		return idea;
	}

	public void setIdea(String idea) {
		this.idea = idea;
	}
	
	
}
