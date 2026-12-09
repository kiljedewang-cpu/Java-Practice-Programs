import java.util.*;

class Main {
    public static void main(String args[]) {

        LinkedList<String> colors = new LinkedList<>();

        colors.add("red");
        colors.add("blue");
        colors.add("yellow");
        colors.add("orange");

        // i. Display using Iterator
        System.out.println("Original List:");

        Iterator<String> itr = colors.iterator();

        while(itr.hasNext()) {
            System.out.println(itr.next());
        }

        // ii. Display in reverse using ListIterator
        System.out.println("Reverse List:");

        ListIterator<String> litr =
            colors.listIterator(colors.size());

        while(litr.hasPrevious()) {
            System.out.println(litr.previous());
        }

        // iii. Insert pink and green between blue and yellow
        LinkedList<String> newColors = new LinkedList<>();

        newColors.add("pink");
        newColors.add("green");

        colors.addAll(2, newColors);

        System.out.println("Updated List:");
        System.out.println(colors);
    }
}
