package com.sadique.ideagen2.model;

import org.springframework.data.annotation.Id;

public class IdeaConfig {
	@Id
	public int _id;
	public String category;
	public int ideaLength = 2;
	

	public int get_id() {
		return _id;
	}

	public void set_id(int _id) {
		this._id = _id;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public int getIdeaLength() {
		return ideaLength;
	}

	public void setIdeaLength(int ideaLength) {
		this.ideaLength = ideaLength;
	}
	
	
}
