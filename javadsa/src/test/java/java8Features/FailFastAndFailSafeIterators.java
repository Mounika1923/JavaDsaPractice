package java8Features;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class FailFastAndFailSafeIterators {

	public static void main(String[] args) {

		
		List<String> list = new ArrayList<>(Arrays.asList("A","B","C"));
		
		Iterator<String> it = list.iterator();
		
		while(it.hasNext())
		{
			String ele= it.next();
			if(ele=="B")
			{
				list.remove("B");
				list.add("R");
			}
		}
		System.out.println(list);
		
	}

}
