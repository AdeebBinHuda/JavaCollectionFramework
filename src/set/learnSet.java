package set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class learnSet {
    public static void main(String[] args) {
		//Set<Integer> set = new HashSet<>();
		Set<Integer> set = new LinkedHashSet<>();
		
		set.add(32);
		set.add(2);
		set.add(54);
		set.add(21);
		set.add(65);
		
		System.out.println(set);
		
		set.remove(54);//remove element
		System.out.println(set);
		//contains()   true/false
		System.out.println(set.contains(54));
		//empty()   boolean  true/false
		System.out.println(set.isEmpty());
		
		set.clear();
		System.out.println(set);
		
		
	}
}
