import java.util.*;
class Linkedlist{
node head;
class node{
int data;
node next;
node(int x){ 
data = x;    //
next = null;
}}
public node insert(int data){
	node new_node = new node(data);
	new_node.next = head;
	head = new_node;
	
	return head;
}
public void delete (){
	if(head == null){
		System.out.println("list is empty, not possible to delete");
		return;
	}
	System.out.println("deleted: " + head.data);
	head = head.next;
}
public void display(){
	node node = head; 
	if (head == null){
		System.out.println("no elements to display");
	} else {
	while (node != null){
		System.out.print(node.data + " " );
		node = node.next;
	}
	System.out.println();
}}

class Main1{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Linkedlist list = new Linkedlist();
		int op, x;
		while(true){
			System.out.println("1.Insertion \n2.deletion \n3.display \n4.exits");
			System.out.println("Enter your option: ");
			op = sc.nextInt();
			switch(op){
				case 1:
				System.out.println("enter value: ");
				int a = sc.nextInt();
				list.insert(a);
				break;
				case 2:
				list.delete();
				break;
				case 3:
				list.display();
				break;
				case 4:
				return;
				default:
break;				}
		}
	}
}
}