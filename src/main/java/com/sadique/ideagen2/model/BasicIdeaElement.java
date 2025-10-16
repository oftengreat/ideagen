package com.sadique.ideagen2.model;

import org.springframework.data.annotation.Id;

public class BasicIdeaElement {
	@Id
	public int _id;
	public String ideaElement;
	public String ideaCategory;
	

	public int get_id() {
		return _id;
	}

	public void set_id(int _id) {
		this._id = _id;
	}

	public String getIdeaElement() {
		return ideaElement;
	}

	public void setIdeaElement(String ideaElement) {
		this.ideaElement = ideaElement;
	}

	public String getIdeaCategory() {
		return ideaCategory;
	}

	public void setIdeaCategory(String ideaCategory) {
		this.ideaCategory = ideaCategory;
	}
	
	
}
