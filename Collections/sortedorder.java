import java.util.*;

class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        TreeSet<Integer> set = new TreeSet<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " integers:");

        for(int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }

        System.out.println("Sorted elements: " + set);

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        if(set.contains(key)) {
            System.out.println("Element found");
        }
        else {
            System.out.println("Element not found");
        }

        sc.close();
    }
}
