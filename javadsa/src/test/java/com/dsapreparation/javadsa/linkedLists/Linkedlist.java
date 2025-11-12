package com.dsapreparation.javadsa.linkedLists;

public class Linkedlist {
    static class Node {
        int data;
        Node next;

        Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node convertArrayToList(int[] arr) {
    	if (arr == null || arr.length == 0) {
            return null; // Return null for empty array or null input
        }
    	
    	Node head= new Node(arr[0]);
    	Node mover= head;
    	for(int i=1;i<arr.length;i++) {
    		Node temp = new Node(arr[i]);
    		mover.next=temp;
    		mover=temp;
    	}
    	return head;
    }
    
    public static int lengthofLL(Node head)
    {
    	if(head==null) return 0;
    	int count=0;
    	Node temp = head;
    	while(temp!=null)
    	{
    		count++;
    		temp=temp.next;
    	}
    	return count;
    }
    
    public static boolean serachForElement(Node head, int ele)
    {
    	Node temp = head;
    	
    	while(temp!=null)
    	{
    		if(temp.data==ele) return true;
    		temp= temp.next;
    	}
    	return false;
    }
    
    public static void printelementsinlist(Node head)
    {
    	Node temp=head;
    	while(temp!=null)
    	{
    		System.out.print(temp.data+"   ->");
    		temp=temp.next;
    	}
    	System.out.print("null");
    	System.out.println();

    }
    public static Node removeHead(Node head)
    {
    	if(head==null) return head;
    	head= head.next;
    return head;
    }
    
    
    public static Node removetail(Node head)
    {
    	if(head==null || head.next==null) return null;
    	Node temp = head;
    	
    	while(temp.next.next !=null)
    	{
    		temp=temp.next;
    	}
    	temp.next=null;
    	
    	return head;
    }
    
  
   public static Node deletionAtKthPosition(Node head,int k)
   {
	   if(k<1||head==null) return head;
	   if(k==1)
	   {
		   head=head.next;
		   return head;
	   }
	   Node prev=null;
	   int count=1;
	   Node temp=head;
	   while(count<k && temp!=null)
	   {
		   prev=temp;
		   temp=temp.next;
		   count++;
	   }
	   
	   if(temp==null)
	   {
		   System.out.println("K is exceeded the limit");
		   return head;
	   }
	   
	   prev.next= temp.next;
	   return head;
   }
   
   
public static Node deleteAsPerValue(Node head, int value)
{
	if(head==null) {
		System.out.println("List is empty");
		return null; /// this is emptylist
	}
	

	if(head.data==value)
	{
		head=head.next;
		return head;
	}
	Node prev=null;
	Node temp =head;
	while(temp!=null)
	{
		if(temp.data==value) 
		{
		prev.next=temp.next;
		return head;	
		}
		prev=temp;
		temp=temp.next;
		
		
	}
	
	System.out.println("The element "+ value +" not present in the list");
	return head;
}

public static Node insertionAthead(Node head,int value)
{
	
	return  new Node(value,head);
	
}

public static Node insertionAttail(Node head,int value)
{
	Node newnode= new Node(value);
	if(head==null)
	{
		return newnode;
	}
	Node temp=head;
	while(temp.next!=null)
	{
		
		temp=temp.next;
	}
	temp.next =newnode;
	
	return head;
	
}

public static Node insertatKthposition(Node head,int k,int ele)
{
	Node newnode = new Node(ele);
	
	if(k<=0)
		{
		System.out.println("Invalid position");
		return head;
		}
	if(head==null)
	{
		if(k==1)
		{
			return newnode;
		}
		else return head;
	}
	
	if(k==1)
	{
		newnode.next=head;
		
		return newnode;
	}
	
	Node temp =head;
	int count=0;
	while(temp!=null)
	{
		count++;
		if(count==k-1)
		{
			newnode.next=temp.next;
			temp.next= newnode;
			
			return head;
		}
		temp=temp.next;
	}
	
	System.out.println("position "+k +" exceeded the list length");
	return head;	
}


public static Node insertBeforeAnElement(Node head,int element,int value)
{
	
	Node newnode= new Node(element);
	if(head==null) return head;
	if(head.data==value)
	{
		return new Node(element,head);
	}
	Node temp=head;
	
	while(temp.next!=null)
	{
		if(temp.next.data==value)
		{
			newnode.next= temp.next;
			temp.next= newnode;
			return head;
		}
		temp=temp.next;
	}
	
	System.out.println("the given"+value+ " is not present in the list");
	return head;
}
    public static void main(String[] args) {
    	//int ele =10;
//        int[] arr = {45, 10, 12, 85};
//       Node head =  convertArrayToList(arr);
//       printelementsinlist(head);
//       int count= lengthofLL(head);
//       boolean isElementPresent = serachForElement(head,ele);
//       System.out.println("count is "+ count);
//       System.out.println("Is element present-----" + isElementPresent);
//     Node latestheadafterheadremoval=  removeHead(head);
//       printelementsinlist(latestheadafterheadremoval);
//     Node latestheadaftertailremoval= removetail(latestheadafterheadremoval);
//     printelementsinlist(latestheadaftertailremoval);
     int[] arr1 = {12,85,96};
     Node head1 =  convertArrayToList(arr1);
//     Node removekthelement =deletionAtKthPosition(head1,8);
//     printelementsinlist(removekthelement);
//     Node removenodewithvalue= deleteAsPerValue(head1,200);
//     printelementsinlist(removenodewithvalue);

  head1=  insertionAthead( head1, 752);
     printelementsinlist(head1);
     
     head1 = insertionAttail(head1,258);
     printelementsinlist(head1);
     
     head1 = insertatKthposition(head1,1,2000);
     printelementsinlist(head1);
     
     head1 = insertBeforeAnElement(head1,1000,12);
     printelementsinlist(head1);

head1=  removeHead(head1);
printelementsinlist(head1);

       
    }
}
