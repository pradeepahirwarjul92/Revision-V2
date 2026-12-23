package in.heg.kno;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Example05 {
	
	public static void main(String[] args) {
		List<String> names = Arrays.asList("Java", "Spring", "SQL");
		String result = names.stream()
				.collect(Collectors.joining(", "));
		System.out.println(result);
		
		List<Integer> numbers =
			    Arrays.asList(10, 20, 30);
		
		Stream<Integer> stream =
			    numbers.stream()
			        .filter(n -> {
			            System.out.println("Filtering: " + n);
			            return n > 10;
			        });

			System.out.println("Before terminal operation");
			
			stream.count();
			
			System.out.println();
			
			LocalDate date = LocalDate.now();

			LocalTime time = LocalTime.now();

			LocalDateTime dateTime =
			    LocalDateTime.now();

			System.out.println(date);
			System.out.println(time);
			System.out.println(dateTime);
		
	}

}
