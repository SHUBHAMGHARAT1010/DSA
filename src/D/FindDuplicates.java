package D;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicates {
	
	public static void main(String[] args) {
		
		int [] num= {12,34,23,11,12,34,23,12,34,45,56,67,56,45,45,34,34,12};
		
		getDuplicates(num);
		
		getDuplicatesUsingHashSet(num);
		
		getDuplicatesUsingFrequency(num);
	}
	
//	1. Using filter() and Set (Most commonly used)

	public static void getDuplicatesUsingHashSet(int [] num) {
		
		if(num==null) throw new IllegalArgumentException("Input is null, Not allowed!");
		
		 Set<Integer> set = new HashSet<>();				
		 
		 HashSet<Integer> duplicates= new HashSet<>();
		 
		System.out.println("Duplicate elements using hashset : ");
		Arrays.stream(num)
	                .boxed()
	                .filter(n -> !set.add(n))
	                .forEach(duplicates::add);

	        System.out.println(duplicates);
	}
	
//	2. Using Collections.frequency() (Easy to understand)
	
	public static void getDuplicatesUsingFrequency(int[] num) {
	
		if(num==null) throw new IllegalArgumentException("Input is null, Not allowed!");
		
		List<Integer> list= Arrays.stream(num).boxed()
				.collect(Collectors.toList());
		
		System.out.println("Duplicate elements using Collections Frequency : ");

		
		list.stream()
		.filter(n-> Collections.frequency(list, n)>1)
		.distinct()
		.collect(Collectors.toList()).forEach(System.out::println);

		
	}
	
	public static void getDuplicates(int[] num) {
		
		if(num==null) throw new IllegalArgumentException("Input is null, Not allowed!");
		
	Map<Integer, Long> map=	Arrays.stream(num).boxed()
		.collect(Collectors.groupingBy(n->n, LinkedHashMap::new, Collectors.counting()));
	
	System.out.println("Duplicate elements : ");
	
	map.entrySet().stream()
	.filter(entry -> entry.getValue()>1)
	.forEach(entry-> System.out.println(entry.getKey()) );
	}


	
}
