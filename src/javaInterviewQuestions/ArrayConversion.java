package javaInterviewQuestions;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ArrayConversion {

	public static void main(String[] args) {
		String [] arr = {"M" , "A" , "D"};
		String join = String.join("", arr);
		System.out.println(join);
		
		String Join1 = Arrays.asList("B" , "H" , "A", "V", "I", "S", "H", "Y", "A")
				.stream()
				.collect(Collectors.joining("|"));
		System.out.println(Join1);
		
		String Join2 = Arrays.asList(1,23,45,56,67,89)
				.stream().map(e-> String.valueOf(e))
				.collect(Collectors.joining(";"));
		System.out.println(Join2);
		
		
        System.out.println(joinString("||","a","b","c"));
        System.out.println(joinInt(";", 1,2,3,4,5));
	}
	
	public static String joinString(String seperator, String...values ) {
		StringBuilder sb = new StringBuilder();
		int end = 0;
		
		for (String s : values) {
			if (s!=null) {
				sb.append(s);
				end =sb.length();
				sb.append(seperator);
			}
		}
		return sb.substring(0, end);
	}

	public static String joinInt(String seperator, Integer...values ) {
		StringBuilder sb = new StringBuilder();
		int end = 0;
		
		for (Integer s : values) {
			if (s!=null) {
				sb.append(s);
				end =sb.length();
				sb.append(seperator);
			}
		}
		return sb.substring(0, end);
	}
}
