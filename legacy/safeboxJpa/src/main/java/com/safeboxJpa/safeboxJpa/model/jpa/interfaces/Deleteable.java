package com.safeboxJpa.safeboxJpa.model.jpa.interfaces;

public interface Deleteable {

	/**
	 * Abstract methods to be overridden by subclasses.
	 * The propose of this methods is to have them been accessible from Abstract Service
	 * to have a general implementation of MarkedDelted and Recover functions
	 * @return
	 */
	boolean isDeleted();
	
	void setDeleted(boolean isDeleted);
}
