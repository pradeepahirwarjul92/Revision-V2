package in.heg.kno;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

public class Example03 {
	
	public static void main(String[] args) {
		
		Map<String, String> map = new HashMap();
		
		map.put("KEY01", "Employee01");
		map.put("KEY03", "Employee03");
		map.put("KEY02", "Employee02");
		map.put("KEY04", "Employee04");		
	
		//System.out.println(map);
		
		//Map<String,String> sortedMap = map.entrySet().stream().sorted(Comparator.naturalOrder()). 
		
		
		//System.out.println(sortedMap);
		
		ConcurrentHashMap<Integer, String> employees = 
				new ConcurrentHashMap<Integer, String>();
		
		employees.put(101, null);
		String name = employees.get(101);
		if(name == null) {
			System.out.println("Employee doec not exist");
		}
		
		
		
		
		
		
	}

}
