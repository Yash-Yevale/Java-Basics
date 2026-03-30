import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.Iterator;
class CollectionInterface
{
	public static void main(String[] args)
	{
		Set<Integer>set = new HashSet<>();
		
		System.out.println("Use Of add() Collection Interface.");
		set.add(2);
		set.add(5);
		set.add(6);
		set.add(8);
		set.add(10);
		set.add(12);
		System.out.println("Initial collection :" +set);
		System.out.println();
		
		System.out.println("Use Of addAll() Collection Interface.");
		Collections.addAll(set,11,12,13,14,15);
		System.out.println("Final Collection:"+set);
		System.out.println();
		
		System.out.println("Use Of size() Collection Interface.");
		int size = set.size();
		System.out.println("Size of Collection:"+size);
		System.out.println();
		
		System.out.println("Use Of contains() Collection Interface.");
		Boolean val = set.contains(5);
		if(val)
		{
			System.out.println("5 Is Present In The Collection");
		}
		else
		{
			System.out.println("5 Is Not Present In The Collection");
		}
		System.out.println();
		
		System.out.println("Use Of Iterator() Collection Interface.");
		Iterator<Integer>iterator = set.iterator();
		while(iterator.hasNext())
		{
			System.out.println(iterator.next());
		}
		System.out.println();
		
		System.out.println("Use Of remove() Collection Interface.");
		set.remove(8);
		System.out.println("After removing 8 \nCollection:"+set);
		System.out.println();
		
		System.out.println("Use Of removeAll() And clear() Collection Interface.");
		set.clear();
		set.removeAll(set);
		System.out.println("Set:"+set);
		System.out.println();
	}
}