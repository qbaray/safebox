package com.safebox.model.schema.idgegerator.model;

import com.jsqlbuilder.model.ModelAbstract;

/**
 * Model class representing a SequenceId entity
 * @author ray
 *
 */
public class SequenceIdModel extends ModelAbstract<SequenceIdModel> {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	private String id;
	
	private String char1;
	
	private String char2;

	private Integer numPart;
	
	private String idQualifier;

	public String getChar1() {
		return char1;
	}

	public void setChar1(String char1) {
		this.char1 = char1;
	}

	public String getChar2() {
		return char2;
	}

	public void setChar2(String char2) {
		this.char2 = char2;
	}

	public Integer getNumPart() {
		return numPart;
	}

	public void setNumPart(Integer numPart) {
		this.numPart = numPart;
	}

	public String getIdQualifier() {
		return idQualifier;
	}

	public void setIdQualifier(String idQualifier) {
		this.idQualifier = idQualifier;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
}
