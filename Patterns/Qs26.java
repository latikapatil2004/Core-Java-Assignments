interface A
{
	default void  feature();
}
class Dog implements A
{
	void feature()
	{
		System.out.println("Very Loyal");
	}
}
class Qs26
{
	public static void main(String[]args)
	{
		Dog d=new Dog();
		d.feature();
	}
}