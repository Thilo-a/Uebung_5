package h1;

import java.util.Arrays;

public class H1_main {

	public static void main(String[] args) {
		int [] myArray = {1,2};
		
		
		int [] newArray; 
		newArray = new int[myArray.length]; 
		
		for(int i = 0; i < myArray.length; i++) {
			 
			
			newArray[myArray.length - 1 - i] = myArray[i];
			
			
			
			
			
		}
		
		myArray = newArray; 
		
		System.out.println(Arrays.toString(myArray));
		
	}

}
