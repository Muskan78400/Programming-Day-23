package Day23;

import java.util.Arrays;

public class AnagramWithoutHashingUsingInbuiltMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1 = "Fairy";
		String s2 = "Actpe";
		
		if(s1.length() != s2.length()) {
			System.out.println("not anagram");
			return;
		}
		char[] arr1 = s1.toCharArray();
		for(int i=0; i<arr1.length; i++) {
			for(int j =0; j<arr1.length-i-1; j++) {
				
				if(arr1[j] > arr1[j+1]) {char temp =  arr1[j];
				arr1[j] = arr1[j+1];
				arr1[j+1] = temp;
				}
				
			}
			
		}
		
		String sorted1 = new String(arr1);
		System.out.println(arr1);
		
		char[] arr2 = s2.toCharArray();
		for(int i=0; i<arr2.length; i++) {
			for(int j =0; j<arr2.length-i-1; j++) {
				
				if(arr2[j] > arr2[j+1])
				{char temp =  arr1[j];
				arr2[j] = arr2[j+1];
				arr2[j+1] = temp;
				}
				
			}
			
		}
		
		String sorted2 = new String(arr2);
		System.out.println(arr2);
		
		if(sorted1.equalsIgnoreCase(sorted2)) {
			System.out.println("angaram");
		}
		else {
			System.out.println("not an angram");
		}

	}

}
