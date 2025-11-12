package java8Features;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.*;
public class StreamsPractice {
	
	public static void main(String[] args) {
		
		List<Integer> newlist = List.of(8,6,5,9,10,1,7);
		System.out.print(newlist);
		Consumer<Integer> consumer= new Consumer<Integer>() {
		/// Consumer Interface with For Each	

			@Override
			public void accept(Integer t) {
				System.out.println(t);
				
			}
		};
		newlist.forEach(System.out::println);
		
		
		Map<Integer,String> mp = Map.of(1,"Mounika",2,"Vamsi",3,"Hanvika",4,"boy");
		
		mp.forEach((key,value)->System.out.println(key +"------"+value));
		
		
		//Predicate with filter
		//Function with Map
		//Comparator with sorted
		Function<Integer,String> func= new Function<Integer,String>(){
			
			public String apply(Integer t)
			{
				String s="";
				for(int i=0;i<t;i++)
				{
					s+="*";
				}
				return s;
			}
		};
	long count=newlist.stream().filter(t-> t%2==0).sorted(Comparator.reverseOrder()).map(func).peek(System.out::println).count();
	System.out.println("the count of even numbers is  " + count);
	

	List<String> employees = Arrays.asList("John","Alexandra","Ben","David","Christina","Amy");
	
	employees.stream().filter(eachemp->eachemp.length()>=5).map(String::toUpperCase).sorted().forEach(System.out::println);
	
	
	String sentence = "Our channel provides amazing Automation content for Java and Selenium learners and Professionals";
	String[] sentArr= sentence.split(" ");
	System.out.println(Arrays.toString(sentArr));
	Comparator<String> lencomp = new Comparator<String>(){

		@Override
		public int compare(String x, String y) {
			// TODO Auto-generated method stub
			return Integer.compare(x.length(),y.length());
		}
		
	};
	Arrays.stream(sentArr)
	.filter(eachstr->eachstr.startsWith("A")||eachstr.startsWith("a"))
	.map(String::toLowerCase)
	.map(String->new StringBuilder(String).reverse().toString())
	.sorted(Comparator.comparingInt(String::length))
	.forEach(eachstring-> System.out.println(eachstring +"----"+eachstring.length()));
	
	
	 String[] fruits = {"Apple", "Banana", "Avacado", "Mango", "Apricot"};
     Set<String> fvrtfruits = Set.of("Mango", "Papaya", "Avacado");
     Arrays.stream(fruits)
     .filter(eachfruit->fvrtfruits.contains(eachfruit))
     .sorted(Comparator.reverseOrder()).forEach(System.out::println);
}
}
