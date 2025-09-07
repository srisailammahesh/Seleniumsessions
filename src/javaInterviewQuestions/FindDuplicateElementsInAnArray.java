package javaInterviewQuestions;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDuplicateElementsInAnArray {

	public static void main(String[] args) {
		String infra[] = {"Mahesh" , "Srisailam" , "Bhavishya" , "Madhulika" , "Srisailam" , "Bhavishya"};
		
		/**
		 * 1.brute Force
		 * 2.HashSet
		 * 3.HashMap<k,V>
		 * 4.Streams	
		 */

		System.out.println("*************Brute Force**************");
		for(int i = 0 ; i<infra.length; i++) {
			for(int j=i+1; j<infra.length; j++) {
				if(infra[i].equals(infra[j])){
					System.out.println(infra[i]);
				}
			}
		}
		
		System.out.println("*************HashSet**************");
		Set<String> data = new HashSet<String>();
		for(String e : infra) {
			if(data.add(e)== false) {
				System.out.println(e);
			}
		}
		
		System.out.println("*************HashMap**************");
		
		Map<String, Integer> infraMap = new HashMap<String, Integer>();
		 for (String e : infra) {
			 Integer count = infraMap.get(e);
			 if (count == null) {
				 infraMap.put(e, 1);
			 }
			 else {
				 infraMap.put(e, ++count);
			 }
		 }
		 //Print all duplicate Elements:
		 Set<Entry<String, Integer>> entrySet = infraMap.entrySet();
		 for (Entry<String, Integer>entry:entrySet ) {
			 if(entry.getValue()>1) {
				 System.out.println(entry.getKey());
			 }
		 }
		 
		 System.out.println("*************Streams Set & Filter**************");
		 Set<String> dataSet = new HashSet<String>();
		 Set<String> dupSet = 
				 Arrays.asList(infra)
				 .stream()
				 .filter(e -> !dataSet.add(e)).collect(Collectors.toSet());
		 System.out.println(dupSet);
		 
		 System.out.println("*************Streams By Grouping**************");
		Set<String> eleSet = Arrays.asList(infra)
		                 .stream()
		                 .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
		                 .entrySet()
		                 .stream()
		                 .filter(e -> e.getValue()>1)
		                 .map(Map.Entry::getKey)
		                 .collect(Collectors.toSet());
		 System.out.println(eleSet);
	} 

}
