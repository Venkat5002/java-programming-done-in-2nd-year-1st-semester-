import java.util.Scanner;

class code1 {
    public static void main(String[] args) {
        Scanner lol = new Scanner(System.in);
        int arr1[] = new int[5];
        String arr2[] = new String[2];
        boolean b[] = new boolean[2];

        
        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = lol.nextInt();
        }

        
        lol.nextLine(); 
        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = lol.nextLine();
        }
        for (int i = 0; i < b.length; i++) {
            b[i] = lol.nextBoolean();
        }
        for (int a : arr1) {
            System.out.println(a);
        }
        for (String s : arr2) {
            System.out.println(s);
        }
        for (boolean x : b) {
            System.out.println(x);
        }
    }
}
