import java.util.*;
import java.io.*;

class Main {
    public static void main(String args[]) throws Exception {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        String filename = args[0];

        // Read file
        BufferedReader br = new BufferedReader(
            new FileReader(filename));

        String line;

        while((line = br.readLine()) != null) {
            list.add(line);
        }

        br.close();

        int choice;

        do {
            System.out.println("\n1. Insert line");
            System.out.println("2. Delete line");
            System.out.println("3. Append line");
            System.out.println("4. Modify line");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:
                    System.out.print("Enter position: ");
                    int p = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter line: ");
                    String ins = sc.nextLine();

                    list.add(p - 1, ins);
                    break;

                case 2:
                    System.out.print("Enter line number: ");
                    int d = sc.nextInt();

                    list.remove(d - 1);
                    break;

                case 3:
                    System.out.print("Enter line: ");
                    String app = sc.nextLine();

                    list.add(app);
                    break;

                case 4:
                    System.out.print("Enter line number: ");
                    int m = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new line: ");
                    String mod = sc.nextLine();

                    list.set(m - 1, mod);
                    break;

                case 5:
                    // Save file
                    BufferedWriter bw = new BufferedWriter(
                        new FileWriter(filename));

                    for(String s : list) {
                        bw.write(s);
                        bw.newLine();
                    }

                    bw.close();

                    System.out.println("File saved successfully.");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(choice != 5);

        sc.close();
    }
}