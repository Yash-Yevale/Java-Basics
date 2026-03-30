interface calling{
 	void callback();	
}

class caller implements calling{
	public void callback(){
		System.out.println("Implementing method of interface");
	}
	void callme(){
		System.out.println("Concrete method of class");
	}
}

class interface_demo{
	public static void main(String args[]){
		caller obj =  new caller();
		obj.callback();
		obj.callme();
	}
}