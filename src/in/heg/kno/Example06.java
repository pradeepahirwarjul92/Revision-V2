package in.heg.kno;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Example06 {
	public static void main(String[] args) {

		CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> "Hello Java 8");

		future.thenAccept(System.out::println);

		future.join();

		// 36. Find the maximum and minimum number.

		List<Integer> numbers = Arrays.asList(10, 50, 20, 80, 80, 30);

		int maxValue = numbers.stream()
				.max(Integer::compareTo).orElseThrow();
		System.out.println(maxValue);
		
		int minValue = numbers.stream()
				.min(Integer::compareTo).orElseThrow();
		System.out.println(minValue);
		
		System.out.println();
		int secondHighest = numbers.stream()
				.distinct()
				.sorted(Comparator.reverseOrder())
				.skip(1)
				.findFirst()
				.orElseThrow();
		System.out.println(secondHighest);
		
		String str = "programming";
		Map<Character,Long> map = str.chars()
				.mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		Character result = 	map.entrySet().stream()
		.filter(e -> e.getValue() ==1)
		.map(Map.Entry::getKey)
		.findFirst()
		.orElse(null);
		
		System.out.println();
		System.out.println(result);
		
		System.out.println(map);
		
		List<String> names =
			    Arrays.asList("java", "spring", "sql");
		
		List<String> upperList = names.stream()
				.map(String::toUpperCase)
				.collect(Collectors.toList());
		System.out.println(upperList);
		
		
		List<Integer> numbersV1 =
			    Arrays.asList(50, 10, 40, 20, 30);

			// Ascending
			List<Integer> ascending = numbersV1.stream()
			    .sorted()
			    .collect(Collectors.toList());

			// Descending
			List<Integer> descending = numbersV1.stream()
			    .sorted(Comparator.reverseOrder())
			    .collect(Collectors.toList());

			System.out.println();
			System.out.println(ascending);
			System.out.println(descending);
				

	}

}
