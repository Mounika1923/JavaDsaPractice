package java8Features;

public  class Students implements Comparable<Students>{
	String name;
	int age;
	int marks;
	
	public Students(String name,int age,int marks)
	{
		this.name=name;
		this.age=age;
		this.marks= marks;
		
	}
	@Override
	public int compareTo(Students anotherStudent) {
		
//		int x = this.age;
//		int y = o.age;
		//return (x<y)?-1:((x==y)? 0:1);
		//return x-y;
	//	return anotherStudent.name.compareTo(this.name);
		return Integer.compare(this.age,anotherStudent.age);
	}

	 @Override
	public String toString()
	{
		return name+"----"+age+"----"+marks;
	}
	
}

 
 