package org.tnsif.cg.c2tc.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListDemo
{
	public static void main(String[] args) {
		List<String> students=new ArrayList<>();
		students.add("Rajat");
		students.add("prakash");
		students.add("Mohanlal");
		students.add("Tejas");
		students.add(1,"Anil");
		System.out.println("list "+students);
		System.out.println("Index 2: "+students.get(2));
		students.set(2, "Pawan");
		students.remove("Tejas");
		System.out.println("Update list : "+students);
		System.out.println("Has Anil :"+students.contains("Anil"
				+ ""
				+ ""
				+ ""));
		System.out.println("Size :"+students.size());
		Collections.sort(students);
		System.out.println("Sorted list :"+students);
		
	}

}
