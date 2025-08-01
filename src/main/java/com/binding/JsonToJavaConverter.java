package com.binding;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;

public class JsonToJavaConverter {

	public static void main(String[] args) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		Student student = mapper.readValue(new File("student.json"), Student.class);
		System.out.println(student);
	}
}
