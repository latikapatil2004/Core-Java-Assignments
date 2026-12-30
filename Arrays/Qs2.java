class Node
{
	int data;
	Node next;
	Node(int data)
	{
		this.data=data;
		this.next=next;
	}
	
}
class Qs2
{
	public static void main(String[]args)
	{
	Node first=new Node(10);
	Node second=new Node(20);
	Node third=new Node(30);
	Node fourth=new Node(50);
	  
	  first.next=second;
	  second.next=third;
	  third.next=fourth;
	  
	  Node head=first;
	  
	  int search=30;
	  Node temp=head;
	  boolean found=false;
	  while(temp!=null)
	  {
		  if(temp.data==search)
		  {  
		   found=true;
		    break;
		  }
			 temp=temp.next;
		 
	  }
	  
	   
	   if(found)
	   {
	  System.out.println("Data found");
	  }
	  else
	  {
		  System.out.println("Not found");
	  }
	}
}
