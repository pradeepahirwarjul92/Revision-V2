package in.heg.kno;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.stream.Collectors;

public class Example04 {
	public static void main(String[] args) {
		Map<Integer, String> map = new HashMap<>();

		map.put(1, "Banana");
		map.put(2, "Apple");
		map.put(3, "Mango");

		// System.out.println(map);

		Map<Integer, String> sortedMap = map.entrySet().stream().sorted(Map.Entry.comparingByValue())
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (a, b) -> a, LinkedHashMap::new));
		// System.out.println(sortedMap);

		Queue<Integer> queue = new LinkedList<>();
		queue.add(10);
		queue.add(20);
		queue.add(30);

		System.out.println(queue);
		System.out.println(queue.poll());
		System.out.println(queue);

		System.out.println("\n======== Deque Testing ===========");

		Deque<Integer> deque = new ArrayDeque<>();
		deque.addFirst(10);
		deque.addLast(20);
		deque.addFirst(40);

		System.out.println(deque);

		System.out.println(deque.removeFirst());

		System.out.println(deque);

		
		List<String> names =
			    Arrays.asList(
			        "John", "Jack", "David",
			        "Daniel", "Alex"
			    );

			Map<Character, List<String>> result =
			    names.stream()
			        .collect(Collectors.groupingBy(
			            name -> name.charAt(0)
			        ));

			System.out.println(result);
			
			
			List<Integer> numbers =
				    Arrays.asList(10, 20, 30, 40);

				boolean result1 = numbers.stream()
				    .anyMatch(n -> n > 30);  // true

				boolean result2 = numbers.stream()
				    .allMatch(n -> n > 5);   // true

				boolean result3 = numbers.stream()
				    .noneMatch(n -> n < 0);  // true
				
				System.out.println();
				
				List<Integer> numbers1 =
					    Arrays.asList(10, 20, 30, 40, 50);

				numbers1.stream()
					    .limit(3)
					    .forEach(System.out::println);
				
				System.out.println();
				
				numbers.stream()
			    .skip(2)
			    .forEach(System.out::println);
				
				System.out.println();
				
				numbers.stream()
			    .peek(n -> System.out.println("Original: " + n))
			    .map(n -> n * 2)
			    .forEach(System.out::println);
				
				System.out.println();
				
				List<Integer> numbers2 =
					    Arrays.asList(10, 20, 30);
				
				int sum = numbers2.stream()
						.mapToInt(Integer::intValue)
						.sum();
				
				System.out.println(sum);
				
			
				List<String> names1 =
					    Arrays.asList("John", "David", "Alex");
				
				Map<String,Integer> map2=	names1.stream().collect(Collectors.toMap(name -> name,String::length));
				
			String maxName = map2.entrySet()
					.stream()
					.max(Map.Entry.comparingByValue())
					.get()
					.getKey();
				
			System.out.println(maxName);
			
			
		Map<String,Integer> sortedMap2 =	map2.entrySet()
			.stream()
			.sorted(Map.Entry.comparingByValue())
			.collect(Collectors.toMap(
					Map.Entry::getKey, 
					Map.Entry::getValue,
					(a,b) -> a, 
					LinkedHashMap::new)
					);
		
		Map<String, Integer> sortedMap3 =	map2.entrySet()
		.stream()
		.sorted(Map.Entry.<String,Integer>comparingByValue().reversed())
		.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (a,b) -> a, LinkedHashMap::new));
			
			System.out.println(sortedMap2);
			
			System.out.println(sortedMap3);
			
				
	}

}
