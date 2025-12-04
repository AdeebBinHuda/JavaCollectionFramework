package arrayClalss;

import java.util.Arrays;

public class Arrclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     
		//Arrays  class     bineary search
		/*  int[] number= {1,2,3,4,5,8,9,11,12,24};
         int index=Arrays.binarySearch(number,4);
         
         System.out.println("the index of element 4 is:"+index);
	*/
		
		int[]  numbers= {10,2,4,6,2,45,23,57,1};
		Arrays.sort(numbers);
         
		Arrays.fill(numbers, 12);
		for(int x:numbers) {
			System.out.print(x+" ");
		}
	}

}
