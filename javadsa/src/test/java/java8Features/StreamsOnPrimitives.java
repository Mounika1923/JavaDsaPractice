package java8Features;

import java.util.Arrays;
import java.util.stream.IntStream;

public class StreamsOnPrimitives {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		IntStream.of(7,5,7,1,5,6,9,7,1,4).distinct().limit(4).forEach(System.out::println);
		int[] number = {5,12,14,18,20,12,24,26,28,30};
		String[] sarr=Arrays.stream(number).distinct().filter(eachnum->eachnum%2==0 && eachnum>10).mapToObj(String::valueOf)
		.skip(2).limit(3).toArray(String[]::new);
		System.out.println(Arrays.toString(sarr));
	}

}
