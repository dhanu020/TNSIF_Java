package org.tnsif.cg.c2tc.collections;

import java.util.ArrayList;
import java.util.Collections;

class Person implements Comparable<Person>

{
	String name;
	int age;
	
	Person(String name,int age)
	{
		this.name=name;
		this.age=age;
	}
	
	void displayInfo()
	{
		System.out.println("Name : "+name +"  Age: "+age);
	}

	@Override
	public int compareTo(Person other) {
		
		return this.name.compareTo(other.name);
	}
}




public class ComparableDemo {

	public static void main(String[] args) {
		ArrayList<Person>  people=new ArrayList<>();
		people.add(new Person("jagdish",30));
		people.add(new Person("Akash",20));
		people.add(new Person("Bhai",40));
		
		Collections.sort(people);
        
		for(Person person:people)
		{
			person.displayInfo();
		}
	}

}