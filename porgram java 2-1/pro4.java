import java.util.Scanner;
class project4{
public static void main(String [] args){
Scanner scanner = new Scanner(System.in);
System.out.println("no of rows:");
int rows = scanner.nextInt();
for(int i = 1; i<=rows; i++) {
	char alphabet = 'A';
for(int j = 1; j<=i; j++) {	
System.out.print(alphabet + " ");
alphabet++;  
}
System.out.println();
}
}
}