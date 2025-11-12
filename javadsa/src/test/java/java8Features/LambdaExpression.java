package java8Features;

@FunctionalInterface
interface Shape{
	
	public void draw();
}

//class Rectangle implements Shape{
//
//	@Override
//	public void draw() {
//System.out.println("Draw shape for rectangle");		
//	}
//}
//
//
//class Square implements Shape{
//
//	@Override
//	public void draw() {
//System.out.println("Draw shape for square");		
//	}	
//}

public class LambdaExpression {
	
	
	public static void drawTheShape(Shape s)
	{
		s.draw();
	}
	
	public static void main(String[] args)
	{
		
//		Rectangle rec = new Rectangle();
//		rec.draw();
//		Square sq = new Square();
//		sq.draw();
		drawTheShape(()->System.out.println("Draw shape for rectangle"));
		drawTheShape(()->System.out.println("Draw shape for square"));
		drawTheShape(()->System.out.println("Draw shape for circle"));
	}

}
