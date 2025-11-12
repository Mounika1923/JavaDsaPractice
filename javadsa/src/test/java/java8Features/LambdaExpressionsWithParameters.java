package java8Features;

interface Addition{
	public int add(int a , int b);
}



public class LambdaExpressionsWithParameters {

//	public static int additionOperation(Addition a)
//	{
//		
//	}
	
	public static void main(String[] args) {

		Addition a =(c,b)-> c+b;
	
		System.out.println(	a.add(85,90));
	
		
	}

}
