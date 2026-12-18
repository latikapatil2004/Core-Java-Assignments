class ABC
{
	 public void add(int a,int b)
	 {
		 int sum=a+b;
		 System.out.println("Addition : "+sum);
	 }
	 public void add(int b,int c,int d)
	 {
		  int sum=b+c+d;
		 System.out.println("Addition :"+sum);
	 }
}
class Nine
{
	public static void main(String[]args)
	{
		ABC a=new ABC();
		a.add(10,200);
		a.add(20,30,20);
	}
}
