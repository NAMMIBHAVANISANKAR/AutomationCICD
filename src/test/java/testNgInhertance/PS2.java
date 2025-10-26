package testNgInhertance;

public class PS2 extends PS3 {
	
	int a; // global or local level variable
	
	public PS2(int a){ // instance variable 
		super(a); // parent class constructor is invoked
		this.a = a;
	}

	public int increment() {
		a = a+1;
		return a;
	}
	
	public int decrement() {
		a = a-1;
		return a;
	}

}
