package com.dsapreparation.javadsa.linkedLists;

public class Doublylinkedlist {

	
	static class Node{
		
		int data;
		Node back;
		Node next;
		
		
		Node(int data,Node next,Node back)
		{
			this.data=data;
			this.next=next;
			this.back=back;

			}
		
		Node(int data) 
		{
			this.data=data;
			this.back=null;
			this.next=null;
			
		}
	}
	
	public static Node convertArrToDLL(int[] arr)
	{
		if(arr==null || arr.length==0) return null;
		Node head= new Node(arr[0]);
		Node prev = head; /// dont directly tamper the head
		
		for(int i=1;i<arr.length;i++)
		{
			Node newnode = new Node(arr[i],null,prev);
			prev.next= newnode;
			prev=newnode;
		}
		return head;
	}
	
	public static void print(Node head)
	{
	
		while(head!=null)
		{
			System.out.print(head.data +" ->");
			head=head.next;
		}
		System.out.print("null");
		System.out.println("");
	}
	
	public static Node removeHead(Node head)
	{
		if(head==null || head.next==null) return null;
		
		Node oldhead= head;
		head=head.next;
		oldhead.next=null;
		head.back=null;
		return head;
	
	}
	public static Node removeTail(Node head)
	{
		if(head==null || head.next==null) return null;
		Node temp=head;
		
		while(temp.next!=null)
		{
			temp=temp.next;
		}
		Node prev= temp.back;
		prev.next=null;
		temp.back=null;
		return head;
	}
	
	
	public static Node deleteAtthekthposition(Node head, int k)
	{
		if(head==null || k<=0) {
			System.out.println("Invalid position or empty list");
			return head;
		}
		Node temp= head;
		int count=1;
		while(temp!=null && count<k)
		{
			temp= temp.next;
			count++;
		}
		
		if(temp==null)
		{
			System.out.println("the vallue"+ k+ "exceeded the limit");
			return head;
		}
		
		Node prev= temp.back;
		Node front = temp.next;
		 if (prev==null)
		{   
			 if(front!=null)
			 {
			front.back=null;
			temp.next=null;
			 return front;
			 }
		}
		else if (front==null)
		{  // remove tail
			 prev.next=null;
			 temp.back=null;
			 return head;
		}
		
		{	prev.next=front;
			front.back =prev;
			temp.back=null;
			temp.next=null;
			return head;
			
		}
	}
	
	
	public static void deleteatNthnode(Node temp)
	{
		if(temp==null) return;
		Node prev= temp.back;
		Node front=temp.next;
		if(prev==null)
		{
			if(front!=null)
			{
				front.back=null;
			}
			return;
		}
		if(front==null)
		{
			prev.next=null;
			temp.back=null;
		}
		else {
		prev.next=front;
		front.back=prev;
		temp.next=null;
		temp.back=null;
		}
		
	}
	
	public static Node insertbeforehead(Node head, int value)
	{
		if(head==null)
		{
			 
			return new Node(value,null,null);
			}
		Node newhead= new Node(value,head,null);
		head.back=newhead;
		return newhead;	
	}
	
	public static Node insertaftertail(Node head, int value)
	{
		if(head==null)
		{
			 
			return new Node(value,null,null);}
		Node temp =head;
		while(temp.next!=null)
		{
			temp=temp.next;
		}
		Node newtail = new Node(value);
		temp.next=newtail;
		newtail.back=temp;
	return head;	
	}
	
	
	public static Node inserBeforeTail(Node head,int value)
	{
		if(head==null)
		{
			return new Node(value,null,null);
		}
		else if(head.next==null)
		{
			Node newnode= new Node(value,head,null);
			head.back=newnode;
			return newnode;
			
		}
		else {
		Node temp=head;
		while(temp.next!=null)
		{
		temp=temp.next;	
		}
		Node prev= temp.back;
		Node newnode= new Node(value,temp,prev);
		temp.back=newnode;
		prev.next=newnode;
		
		return head;
		}
	}
	
	
	public static Node insertAtKthelement(Node head,int value, int k)
	{
		if( k<=0) {
			System.out.println("invalid k value");
		}
		if(head==null)  return (k==1) ? new Node(value):null;
		if(k==1) {
			Node newNode = new Node(value, head, null);
	        head.back = newNode;  
	        return newNode;	
	        }
		Node temp=head;
		int count=1;
		
		while(temp!=null && count<k-1)
		{
			temp=temp.next;
			count++;
		}

		if(temp==null|| count<k-1)
		{
			System.out.println(k+" this exceeds the limit");
			return head;
		}
		  if (temp.next == null) {
		        Node newNode = new Node(value, null, temp);
		        temp.next = newNode;
		        return head;
		    }
		Node front =temp.next;
		Node newnode =new Node(value,front,temp);
		temp.next=newnode;
		front.back=newnode;
		return head;
		
	}
	
	
	public static void insertAtNode(Node temp, int value)
	{
		if(temp==null) return ;
		if(temp.next==null)
		{
			Node newnode= new Node(value,temp,null);
			temp.back=newnode;
			return;
		}
		
		Node prev= temp.back;
		Node newnode= new Node(value,temp,prev);
		prev.next= newnode;
		temp.back=newnode;
//		newnode.back=prev;
//		newnode.next=temp;
		
		
		
	}
	public static void main(String[] args) {
		int[] arr = {8,10,15,18,17};
		Node head= convertArrToDLL(arr);
		//print(head);
//		Node head1 = removeHead(head);
//		print(head1);
//		 head1 = removeTail(head1);
//		print(head1);

//		head= deleteAtthekthposition(head,4);
//		print(head);
//		deleteatNthnode(head.next.next.next.next);
//		 print(head);
//		Node newhead=insertbeforehead(head,965);
//		print(newhead);
//		Node headafterinsetingattail=insertaftertail(newhead,3);
//		print(headafterinsetingattail);
 Node head1= insertAtKthelement(head,99,1);
 print(head1);
 insertAtNode(head.next,1);
 print(head);
	}

}
