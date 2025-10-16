package com.sadique.ideagen2.model;

import org.springframework.data.annotation.Id;

public class BasicChannelElement /*extends BasicIdeaElement*/{
	@Id
	public int _id;
	public String ideaElement;
	
	/*@Override*/
	public int get_id() {
		return _id;
	}

	/*@Override*/
	public void set_id(int _id) {
		this._id = _id;
	}

	/*@Override*/
	public String getIdeaElement() {
		return ideaElement;
	}

	/*@Override*/
	public void setIdeaElement(String ideaElement) {
		this.ideaElement = ideaElement;
	}

}
