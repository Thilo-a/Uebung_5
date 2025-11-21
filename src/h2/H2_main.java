package h2;

import java.util.Arrays;

public class H2_main {

	public static void main(String[] args) {
		
		int n = 100; 
		
		int digits = 0; 
		
		int [] a = {0,0,0,0,0,0,0,0,0};
		
		int tempN = n; 
		int arrayIndex = 8; 
		
		if (tempN == 0) {
			digits = 1;
		}else {
			while(tempN> 0) {
				a[arrayIndex] = tempN % 10; 
				digits++;
				tempN /=10;
				arrayIndex--;
			}
		}
		
		
		
		
		System.out.println(n);
		System.out.println(digits);
		System.out.println(Arrays.toString(a));

	}

}
