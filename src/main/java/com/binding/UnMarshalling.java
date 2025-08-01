package com.binding;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import java.io.File;

public class UnMarshalling {

	public static void main(String[] args) throws Exception {
		
		JAXBContext instance = JAXBContext.newInstance(Student.class);
		Unmarshaller unmarshaller = instance.createUnmarshaller();
		Object obj = unmarshaller.unmarshal(new File("student.xml"));
		Student student = (Student) obj;
		System.out.println(student);
	}
}
