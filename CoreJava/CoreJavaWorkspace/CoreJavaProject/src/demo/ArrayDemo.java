package demo;

public class ArrayDemo {
public static void main(String[] args) {
	int[]arr1 = new int[5];
	arr1[0] =10;
	arr1[1] =20;
	arr1[2] =30;
	arr1[3] =40;
	arr1[4] =50;
	
	System.out.println("Integer Array Elements: ");
	for(int i = 0; i<arr1.length;i++) {
		System.out.println(arr1[i]);
	}
	float arr2[] = {10.5f,20.2f,30.5f};
	System.out.println("float Array Elements: ");
	for(int i = 0; i<arr2.length;i++) {
		System.out.println(arr2[i]);
	}
	char[]arr3 = {'V','i','v','e','k'};
	System.out.println("character array elements :");
	for(int i = 0; i <arr3.length;i++) {//arr3.length : no of elements in 1D Array
		System.out.println(arr3[i]);
	}
	int[] arr4[] = new int[3][3];//2D array
     arr4 [0][0] =10;
     arr4 [0][1] =20;
     arr4 [0][2] =70;
     arr4 [1][0] =30;
     arr4 [1][2] =80;
     arr4 [1][1] =40;
     arr4 [2][0] =50;
     arr4 [2][1] =60;
     arr4 [2][2] =90;
     System.out.println("1st 2D array element :");
     for(int i = 0; i <arr4.length;i++){//arr4.length =3: no of rows in 2D array
    	for(int j = 0; j<arr4.length;j++) {
    		System.out.print(arr4[i][j]+" ");
    	}
    	System.out.println();
    	
     }
     long []arr5[] = {{10,20,30},{40,50,60}};
     System.out.println("2nd 2D array element :");
     for(int i = 0; i <arr5.length;i++){//arr5.length =>2 : no of rows in 2D array
    	for(int j = 0; j<arr5[0].length;j++) {//arr5[0].length =3: no of elements in 0th row
    		System.out.print(arr5[i][j]+" ");
    	}
    	System.out.println();
    	
     }
    		short[] []arr6 = {{10,20,30},{10,20},{10,20,30,40}};
    		System.out.println("3rd 2D array element :");
    	     for(int i = 0; i <arr6.length;i++){//arr6.length => 3: no of rows in 2D array
    	    	for(int j = 0; j<arr6[i].length;j++) {//arr6[i].length : no of elements in i row
    	    		System.out.print(arr6[i][j]+" ");
    	    	}
    	    	System.out.println();
    	    	
    	     }
    	     int[][] arr7 = new int[3][]; //jagged array
    	     arr7[0] = new int[] {10,20,30};
    	     arr7[1] = new int[] {10,20,30,40};
    	     arr7[2] = new int[] {10,20};
    	     System.out.println("4th 2D array element :");
    	     for(int i = 0; i <arr7.length;i++){
    	    	for(int j = 0; j<arr7[i].length;j++) {
    	    		System.out.print(arr7[i][j]+" ");
    	    	}
    	    	System.out.println();
    	    	
    	     }
    	     int[] arr8 = new int[5];
    	     System.out.println("Array elements :");
    	     for(int i = 0; i < arr8.length;i++) {
    	    	 System.out.println(arr8[i]);
    	     }
    	     
}
}
