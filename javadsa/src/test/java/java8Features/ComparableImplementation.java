package java8Features;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparableImplementation {

	public static void main(String[] args) {

//		List<Student,s> list = new ArrayList<>();
//		list.add(new Students("Mounika",20,250));
//		list.add(new Students("Nnandini",20,960));
//		list.add(new Students("himani",20,1000));
//		list.add(new Students("thiru",19,190));
		
		//This is immutable
		List<Students> list = List.of(new Students("aounika",20,250),
				new Students("vandini",28,960),
				new Students("bimani",21,1000),
				new Students(null,86,190),
				new Students("xhiru",19,10)
				
					);
		
		List<Students> newlist = new ArrayList<>(list);
		
		System.out.println(newlist);
		Collections.sort(newlist);
		System.out.println(newlist);

		Integer[] arr= {8,9,5,6,0,2,8,3};
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		
		//Comparator<Integer> comp =  (x, y) -> y-x;
		//Comparator<Integer> comp =  (x, y) -> Integer.compare(y, x);
//		Comparator<Integer> comp = new Comparator<Integer>(){
//			
//
//			@Override
//			public int compare(Integer o1, Integer o2) {
//				// TODO Auto-generated method stub
//				return o1-o2;
//			}
//		};
		Comparator<Integer> comp =  Comparator.comparingInt((Integer i)-> i).reversed();	
		Arrays.sort(arr, comp);
		System.out.println(Arrays.toString(arr));
		
		Comparator<Students> namecomp1 = new Comparator<Students>() {

			@Override
			public int compare(Students s1, Students s2) {
				// TODO Auto-generated method stub
				return s1.name.compareTo(s2.name);
			}	
		};
		
		Collections.sort(newlist,namecomp1);
		
		Comparator<Students> namecomp = Comparator.comparing(s->s.name,Comparator.nullsLast(Comparator.naturalOrder()));
		Collections.sort(newlist,namecomp.reversed());
		System.out.println(newlist);
		
		Comparator<Students> markscomp = Comparator.comparing(s->s.marks);
		Collections.sort(newlist,markscomp.reversed());
		System.out.println(newlist);


	}

}
