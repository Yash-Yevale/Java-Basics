class Cube 
{
	int x;
	int y;
	
	int CubeOfInteger(int x,int y)
	{
		y = (x * x * x );
		return y;
	}
}

class Object
{
	public static void main(String args[])
	{
		int a = 5;
		int b = 0;
		int d;
		
		Cube c = new Cube();
		d = c.CubeOfInteger(a,b);
		
		System.out.println("Cube Of "+a +" Is "+d);
	}
}
