package collectionFramework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Arraylist {
      public static void main(String[] args) {
		/*ArrayList<String>students=new ArrayList<>();
		students.add("Adeeb");
		System.out.println("NAme:"+students);*/
    	  
    	
    	  
    	 /*List<Integer> list= new ArrayList<>();
         list.add(1);
         list.add(2);
         System.out.println(list);
    	
         list.add(4);
         System.out.println(list);//this will add end of the list
         
         list.add(2,50);//this will add 50 at the index 2;
         
         System.out.println(list);
         
         List<Integer> newlist = new ArrayList<>();
         newlist.add(100);
         newlist.add(150);
         
         list.addAll(newlist);     //adding new list
         System.out.println(list);
          
         System.out.println(list.get(2));  //get element from the list
         */
    	  
    	  /*List<Integer> list= new ArrayList<>();
          list.add(1);
          list.add(2); 
          list.add(5);
          list.add(4);
          list.add(8);
          list.add(12);
          System.out.println(list);
          
          list.remove(1);  //remove from index 1
          System.out.println(list);
          
          list.remove(Integer.valueOf(12));//remove specific integer value if are there
          System.out.println(list);
          
          list.clear();
          System.out.println(list);//clear whole list
          */
    	  
    	 List<Integer> list= new ArrayList<>();
          list.add(10);
          list.add(20); 
          list.add(50);
          list.add(40);
          list.add(80);
          list.add(120);
          System.out.println(list);
          
          for(int i=0;i<list.size();i++) {  //using for loop
        	  System.out.println("Element into index "+ i+" is: "+list.get(i));
          }
          
          for(Integer l: list) {
        	  System.out.println("element is:"+l);
          }
          
          Iterator<Integer> it= list.iterator();
          while(it.hasNext()) {
        	  System.out.println("elements :"+it.next());
          }
          list.set(2, 30);   //set value into index
          System.out.println(list);
          System.out.println(list.contains(100));  //if the given value is there then true/false
	}
}
