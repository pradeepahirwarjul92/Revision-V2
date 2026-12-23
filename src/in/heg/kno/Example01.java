package in.heg.kno;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Example01 {
	
	public static void main(String[] args) {
		
		List<String> names = new ArrayList<>();
		names.add("A");
		names.add("B");
		names.add("C");
		
		ListIterator<String> iterator = 	names.listIterator();
		
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		
		System.out.println("\n====== Backward ======== ");
		
		while(iterator.hasPrevious()) {
			System.out.println(iterator.previous());
		}
		
	}

}
