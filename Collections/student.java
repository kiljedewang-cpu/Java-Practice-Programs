import java.util.*;

class Main {
    public static void main(String args[]) {

        Hashtable<String, Double> ht = new Hashtable<>();
        ht.put("Arther", 85.5);
        ht.put("Rogen", 78.0);
        ht.put("Kevin", 92.5);
        ht.put("May", 88.0);

        // Display Hashtable
        System.out.println("Student Details:");

        for(String name : ht.keySet()) {
            System.out.println(name + " : " + ht.get(name) + "%");
        }

        // Search for a student
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name to search: ");
        String search = sc.nextLine();

        if(ht.containsKey(search)) {
            System.out.println("Percentage of " + search + " is "
                               + ht.get(search) + "%");
        }
        else {
            System.out.println("Student not found");
        }

        sc.close();
    }
}
