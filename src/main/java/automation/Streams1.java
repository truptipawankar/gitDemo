package automation;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.reporters.AbstractXmlReporter.Count;

import com.sun.tools.javac.util.List;


public class Streams1 {
    //
	//public static void main(String[] args) {
//		// TODO Auto-generated method stub
	@Test
	public void regular()
	{
      ArrayList<String> name = new ArrayList<String>();
      name.add("Ahhan");
      name.add("Adaah");
      name.add("Mani");
      name.add("Ravi");
      name.add("Aaradhya");
      int count=0;
      for(int i=0; i<name.size();i++) {
    	 String actualcount= name.get(i);
    	 if(actualcount.startsWith("A")) {
    		 count++;
    	 }
      }
      System.out.println(count);
	}
	@Test
	public void stream1() {
	
		 ArrayList<String> name = new ArrayList<String>();
	      name.add("Ahhan");
	      name.add("Adaah");
	      name.add("Mani");
	      name.add("Ravi");
	      name.add("Aaradhya");
	     Long c= name.stream().filter(s->s.startsWith("A")).count();
	     System.out.println(c);
	     
	     
	  Long d = Stream.of("Ahhan","Adaah","Mani","Ravi","Aaradhya").filter(s->
	  {
		  s.startsWith("A");
		  return true;
	 }).count();
	  
	  System.out.println(d);
	  name.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
	  name.stream().filter(s->s.length()>4).limit(2).forEach(s->System.out.println(s));
	  
		Stream.of("Ameed","Haya","Shiddat", "Tara","Mina").filter(s->s.endsWith("a")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
	}
	
	public void stram2() 
	{
		ArrayList<String> name = new ArrayList<String>();
	      name.add("Ahhan");
	      name.add("Adaah");
	      name.add("Mani");
	      name.add("Ravi");
	      name.add("Aaradhya");
		

		
List<String>names1=(List<String>) Arrays.asList("Ameed","Haya","Shiddat", "Tara","Mina");
names1.stream().filter(s->s.startsWith("A")).sorted().map(s->s.replace("a", "z")).forEach(s->System.out.println(s));
	
Stream<String> newStream = Stream.concat(name.stream(), names1.stream());
 boolean flag =newStream.anyMatch(s->s.equalsIgnoreCase("Ravi"));
 System.out.println(flag);
Assert.assertTrue(flag);
	}	
	
	@Test
	public void via() {
		
	java.util.List<Integer>values=Arrays.asList(1,3,9,3,4,7,9,1,6);
	values.stream().distinct().forEach(s->System.out.println(s));
	java.util.List<Integer> li=values.stream().distinct().sorted().collect(Collectors.toList());
	System.out.println(li);
	System.out.println(li.get(3));
	
		
	}
	
	
	
}
	
	
	
	
