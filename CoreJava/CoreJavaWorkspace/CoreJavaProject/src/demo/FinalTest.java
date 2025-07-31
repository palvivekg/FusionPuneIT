package demo;

 final public class FinalTest extends FinalDemo {

	void show() {
		System.out.println("show () in child class");
		
	}
	//display() is final method : can't override
	//void display(){
		
		
// }
	
	//can't inherit FinalTest class as it is final
	//class FinalChild extends FinalTest()
	
}
