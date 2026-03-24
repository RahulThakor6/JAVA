
class Shape {
double d1,d2;
void getData(double d1,double d2)
{
	this.d1=d1;
	this.d2=d2;
}
}
class rectangle extends Shape{
	double Area(){
	return d1*d2;
}
}
class triangle extends Shape{
	double Area(){
	return 0.5*d1*d2;
}
}

class ShapeMain
{
	public static void main(String [] arg){
	  rectangle r1 = new rectangle();
	r1.getData(8,10);
	double  RecArea=r1.Area();
System.out.println("area Of rectangle:"+RecArea);

triangle t1 =new triangle();
	t1.getData(8,10);
	double TriArea=t1.Area();
System.out.println("area Of triangle:"+TriArea);
}
}



