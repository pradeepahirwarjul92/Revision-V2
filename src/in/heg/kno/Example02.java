package in.heg.kno;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Example02 {

	public static void main(String[] args) {

		List<Integer> numbers = 
				new ArrayList<>(Arrays.asList(10, 20, 30));

		Iterator<Integer> iterator = 
				numbers.iterator();

		while (iterator.hasNext()) {

			Integer number = iterator.next();

			if (number == 20) {

				iterator.remove();

			}
		}

		System.out.println(numbers);

	}

}
