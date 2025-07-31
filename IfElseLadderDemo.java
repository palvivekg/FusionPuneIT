public class IfElseLadderDemo{
	public static void main(String[]a){
      int number = 0;
      if (number < 0){
      System.out.println(number+"is Negative Number!!!");

      }
       else if (number>0){
       	System.out.println(number+"is positive Number!!!");

       }
       else{
        System.out.println("number is zero!!!");

       }
        int num1 = 10, num2 = 20 , num3 = 30;
      System.out.println("num1 :"+num1);
      System.out.println("num2 :"+num2);
      System.out.println("num3 :"+num3);
      if(num1 > num2 && num1 >num3){
        System.out.println(num1+" is Greatest number !!!");
      }
      else if (num2 > num1  && num2 > num3){
        System.out.println(num2+" is Greatest number !!!");
      }
      else{
        System.out.println(num3+" is Greatest number !!!");
      }
    }

}  