package Day23;

public class AnagramWithoutHashingButMethod {

	
	
	public static String sort(String s ) {
		
		 char[] arr = s.toCharArray();
		 
		 for(int i=0; i<arr.length; i++) {
			 for(int j =0; j<arr.length -i-1; j++) {
				 if(arr[j] > arr[j+1]) {
					 char temp = arr[j];
					 arr[j] = arr[j+1];
					 arr[j+1] = temp;
					 i++;
					 j--;
				 }
			 }
		 }
		 
		return new String(arr);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String s1 = "cat";
		String s2 = "act";
		
		if(s1.length()!= s2.length()) {
			System.out.println("not anagram");
			return;
		}
		
		 String s3 = sort(s1);
	 String s4 = 	sort(s2);
	 
	 if(s3.contentEquals(s4)) {
		 System.out.println("anagram");
	 }
	 else {
		 System.out.println("not an anagram");
	 }
		
		
	}

}
