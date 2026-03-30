import java.lang.String;

class StringMethod
{
	public static void main(String args[])
	{
		System.out.println("Use Of charAt() Method.");
		String x = "Yash";
		System.out.println(x.charAt(2));
		System.out.println();
		
		System.out.println("Use Of concat() Method.");
		String y = "book";
		System.out.println( y.concat(" author") );
		System.out.println();
		
		System.out.println("Use Of length() Method.");
		String a = "01234567";
		System.out.println( a.length() );
		System.out.println();
		
		System.out.println("Use Of replace() Method.");
		String b = "YAsh";
		System.out.println( b.replace('a', 'A') );
		System.out.println();
		
		System.out.println("Use Of equalsIgnoreCase() Method.");
		String z = "Exit"; 
		System.out.println( z.equalsIgnoreCase("EXIT")); 
		System.out.println( z.equalsIgnoreCase("tixe"));
		System.out.println();
		
		
	}
}
