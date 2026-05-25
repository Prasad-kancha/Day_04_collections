package List;

import java.util.*;

public class RemoveDupli {
	public static void main(String[] args) {
		
		ArrayList<Integer> nums=new ArrayList<>();
		nums.add(10);
		nums.add(20);
		nums.add(10);
		nums.add(30);
		nums.add(20);
		
		System.out.println("list of elements with duplicate elements");
		System.out.println(nums);
		
		for(int n:nums) {
			System.out.print(n+" ");
		}
		
		System.out.println("list of elements with no duplicates");
		
		HashSet<Integer> set=new HashSet<>(nums);
		System.out.println(set);
		for(int n:nums) {
			System.out.print(n+" ");
		}
		
	}

}
