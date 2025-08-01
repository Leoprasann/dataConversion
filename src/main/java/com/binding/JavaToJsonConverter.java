package com.binding;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;

public class JavaToJsonConverter {

	public static void main(String[] args) throws Exception {
		Student student = new Student();
		student.setId(101);
		student.setName("Raju");
		student.setRank(8900);

		ObjectMapper mapper = new ObjectMapper();
	 	mapper.writeValue(new File("student.json"), student);
		System.out.println("JSON File Created...");
		
//		 String json = mapper.writeValueAsString(student);
//	     System.out.println("JSON Output:\n" + json);
	}
}
