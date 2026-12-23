package in.heg.kno;

public class StringDemo {	
	
	public static void main(String[] args) {
		String s1="Java";
		String s2="Java";
		
		String s3 = new String("Java");
		String s4 = new String("Java");
		
		String s5 = s3.intern();
		
		String s6 ="Ja"+"va";
		
		String s7 = "Ja";
        String s8 = s7 + "va";
        
        String s9 = new String("Python");
        String s10 = "Python";
		
        System.out.println("\n===========");
		
		System.out.println(s1==s2); //true
		 System.out.println(s1 == s3); //false
		 System.out.println(s3 == s4);//false
		 
		  System.out.println(s1 == s5); //true
		  System.out.println(s1 == s6); //true
		  System.out.println(s1 == s8); //true
		  
		  System.out.println(s9 == s10); // false
		  
		 
	}

}
