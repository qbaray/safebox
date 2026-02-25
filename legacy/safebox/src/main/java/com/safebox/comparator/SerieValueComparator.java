package com.safebox.comparator;

import java.util.Comparator;

import com.safebox.controllers.app.home.HomeForm;
import com.safebox.controllers.app.home.HomeForm.SerieValue;

/**
 * Comparator for Chart Series to sort by day
 * @author Rainier Diaz
 *
 */
public class SerieValueComparator implements Comparator<HomeForm.SerieValue>{
	
	public static final SerieValueComparator SERIE_VALUE_COMPARATOR = new SerieValueComparator();

	@Override
	public int compare(SerieValue arg0, SerieValue arg1) {
		return arg0.getDay() -  arg1.getDay();
	}
}
