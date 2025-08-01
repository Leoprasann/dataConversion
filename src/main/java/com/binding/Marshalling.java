package com.binding;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import java.io.File; 

public class Marshalling {
public static void main(String[] args) throws Exception {
	
	Student s = new Student();
	s.setId(100);
	s.setName("Pradeep");
	s.setRank(1);
	
	JAXBContext jaxbContext = JAXBContext.newInstance(Student.class);
	Marshaller marshaller = jaxbContext.createMarshaller();
	marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
	marshaller.marshal(s, System.out);
	marshaller.marshal(s, new File("student.xml"));
	
}
}
