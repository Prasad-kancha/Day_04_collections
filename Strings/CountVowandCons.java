package Strings;

import java.util.*;

public class CountVowandCons {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string ");
		String str=sc.next();
		
		str.toLowerCase();
		
		int vowels=0;
		int cons=0;
		
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch>='a' && ch<='z') {
				if(ch=='a' ||ch=='e' ||ch=='i'|| ch=='o'|| ch=='u') {
					vowels++;
				}else {
					cons++;
				}
			}
			
		}
		System.out.println("vowels and consonanst of the string is: vowels are "+vowels+" , consonants are "+cons);
		sc.close();
	}

}
