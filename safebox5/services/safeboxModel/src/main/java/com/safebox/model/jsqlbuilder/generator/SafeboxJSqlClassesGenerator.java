package com.safebox.model.jsqlbuilder.generator;

import java.util.Arrays;

import com.jsqlbuilder.jsqlbuilder.JSqlClassesGenerator;

public class SafeboxJSqlClassesGenerator {	
	
	public static void main(String[] args) {
		final JSqlClassesGenerator jSqlClassesGenerator = new JSqlClassesGenerator();
		jSqlClassesGenerator.generateClasses(Arrays.asList(new String[] {"com.safebox.model.schema"}));
		System.out.println("Classes generated...");
	}
}
