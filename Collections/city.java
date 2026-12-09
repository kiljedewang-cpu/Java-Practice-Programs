import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

class CitySTD extends JFrame implements ActionListener {

    HashMap<String, String> map = new HashMap<>();

    JTextField city, code, searchCity, removeCity;
    JTextArea display;
    JButton add, remove, search;

    CitySTD() {

        map.put("Pune", "020");
        map.put("Mumbai", "022");

        setTitle("City STD Codes");
        setSize(450, 350);
        setLayout(new FlowLayout());

        display = new JTextArea(10, 15);
        display.setEditable(false);
        add(display);

        city = new JTextField(10);
        code = new JTextField(8);

        add(new JLabel("City Name:"));
        add(city);

        add(new JLabel("STD Code:"));
        add(code);

        add = new JButton("Add");
        add(add);

        removeCity = new JTextField(10);
        remove = new JButton("Remove");

        add(new JLabel("City to Remove:"));
        add(removeCity);
        add(remove);

        searchCity = new JTextField(10);
        search = new JButton("Search");

        add(new JLabel("City to Search:"));
        add(searchCity);
        add(search);

        add.addActionListener(this);
        remove.addActionListener(this);
        search.addActionListener(this);

        showData();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    void showData() {
        display.setText("");

        for(String c : map.keySet()) {
            display.append(c + "  " + map.get(c) + "\n");
        }
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == add) {

            String c = city.getText();
            String cd = code.getText();

            if(c.isEmpty() || cd.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter all details");
            }
            else if(map.containsKey(c)) {
                JOptionPane.showMessageDialog(this, "City already exists");
            }
            else {
                map.put(c, cd);
                showData();
                JOptionPane.showMessageDialog(this, "City Added");
            }
        }

        if(e.getSource() == remove) {

            String c = removeCity.getText();

            if(map.remove(c) != null) {
                showData();
                JOptionPane.showMessageDialog(this, "City Removed");
            }
            else {
                JOptionPane.showMessageDialog(this, "City Not Found");
            }
        }

        if(e.getSource() == search) {

            String c = searchCity.getText();

            if(map.containsKey(c)) {
                JOptionPane.showMessageDialog(this,
                    "STD Code: " + map.get(c));
            }
            else {
                JOptionPane.showMessageDialog(this, "City Not Found");
            }
        }
    }

    public static void main(String args[]) {
        new CitySTD();
    }
}
