/*
Isaiah Clark
Project Phase 3
8/1/2025
COP2551C Intro to OOP Java
Description:
This program is a continuation of project phase 2
allowing users to compare each of the specialized
classes allowing for an updated search method
and implementing GUIS
*/
import javax.swing.*;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

// Main application class
public class ProjectPhase3 {
    // Lists holding our fisherman objects
    static List<Professional> professionals;
    static List<Amateur> amateurs;
    static List<Child> children;

    // File names for saving/loading
    static final String PROS_FILE = "pros.dat";
    static final String AMAS_FILE = "amas.dat";
    static final String CHS_FILE = "chs.dat";

    // Load lists from files or create new empty lists if files don't exist
    static {
        professionals = loadList(PROS_FILE);
        amateurs = loadList(AMAS_FILE);
        children = loadList(CHS_FILE);
    }

    // Generic loader with type safety enforced by casting after deserialization
    @SuppressWarnings("unchecked")
    private static <T> List<T> loadList(String filename) {
        File f = new File(filename);
        if (!f.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (List<T>) ois.readObject();
        } catch (Exception e) {
            System.err.println("Could not load " + filename + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }//end <T> List<T> loadList(String filename)

    // Generic saver for lists
    private static <T> void saveList(List<T> list, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(list);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving file: " + filename);
        }
    }//end <T> void saveList(List<T> list, String filename)

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenu());
    }//end main

    static void shutdown() {
        saveList(professionals, PROS_FILE);
        saveList(amateurs, AMAS_FILE);
        saveList(children, CHS_FILE);
        System.exit(0);
    }

    // Main menu window
    static class MainMenu extends JFrame {
        MainMenu() {
            setTitle("Fish Tournament");
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setLayout(new GridLayout(2, 1, 10, 10));
            add(makeButton("Fisherman Menu", e -> new FishermanMenu()));
            add(makeButton("Quit", e -> shutdown()));
            pack();
            setLocationRelativeTo(null);
            setVisible(true);
        }

        JButton makeButton(String text, ActionListener al) {
            JButton btn = new JButton(text);
            btn.addActionListener(al);
            return btn;
        }
    }//end MainMenu extends JFrame

    // Fisherman menu window
    static class FishermanMenu extends JFrame {
        FishermanMenu() {
            setTitle("Fisherman Menu");
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            setLayout(new GridLayout(4, 1, 5, 5));
            add(makeButton("Professional", e -> new ProfMenu()));
            add(makeButton("Amateur", e -> new AmateurMenu()));
            add(makeButton("Child", e -> new ChildMenu()));
            add(makeButton("Back", e -> dispose()));
            pack();
            setLocationRelativeTo(null);
            setVisible(true);
        }

        JButton makeButton(String text, ActionListener al) {
            JButton btn = new JButton(text);
            btn.addActionListener(al);
            return btn;
        }
    }//end FishermanMenu extends JFrame

    // Professional menu
    static class ProfMenu extends JFrame {
        ProfMenu() {
            setTitle("Professional Menu");
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            setLayout(new GridLayout(4, 1, 5, 5));
            add(makeButton("Register Professional", e -> registerProfessional()));
            add(makeButton("Search by SSN", e -> searchProfessional()));
            add(makeButton("Display All", e -> displayAllProfessionals()));
            add(makeButton("Back", e -> dispose()));
            pack();
            setLocationRelativeTo(null);
            setVisible(true);
        }

        JButton makeButton(String text, ActionListener al) {
            JButton btn = new JButton(text);
            btn.addActionListener(al);
            return btn;
        }

        void registerProfessional() {
            Professional p = new Professional();
            p.inputGUI();
            if (p.getSSN() != null && !p.getSSN().isEmpty()) {
                professionals.add(p);
                JOptionPane.showMessageDialog(this, "Professional added.");
            }
        }

        void searchProfessional() {
            String ssn = JOptionPane.showInputDialog(this, "Enter SSN:");
            if (ssn != null && !ssn.isEmpty()) {
                Collections.sort(professionals);
                int idx = Collections.binarySearch(professionals, new Professional(ssn, "", ""));
                if (idx >= 0) {
                    showLargeText(professionals.get(idx).display(), "Professional Details");
                } else {
                    JOptionPane.showMessageDialog(this, "Professional not found.");
                }
            }
        }

        void displayAllProfessionals() {
            Collections.sort(professionals);
            StringBuilder sb = new StringBuilder();
            for (Professional p : professionals) {
                sb.append(p.display()).append("\n");
            }
            showLargeText(sb.toString(), "All Professionals");
        }
    }//end ProfMenu extends JFrame

    // Amateur menu (similar to ProfMenu)
    static class AmateurMenu extends JFrame {
        AmateurMenu() {
            setTitle("Amateur Menu");
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            setLayout(new GridLayout(4, 1, 5, 5));
            add(makeButton("Register Amateur", e -> registerAmateur()));
            add(makeButton("Search by SSN", e -> searchAmateur()));
            add(makeButton("Display All", e -> displayAllAmateurs()));
            add(makeButton("Back", e -> dispose()));
            pack();
            setLocationRelativeTo(null);
            setVisible(true);
        }

        JButton makeButton(String text, ActionListener al) {
            JButton btn = new JButton(text);
            btn.addActionListener(al);
            return btn;
        }

        void registerAmateur() {
            Amateur a = new Amateur();
            a.inputGUI();
            if (a.getSSN() != null && !a.getSSN().isEmpty()) {
                amateurs.add(a);
                JOptionPane.showMessageDialog(this, "Amateur added.");
            }
        }

        void searchAmateur() {
            String ssn = JOptionPane.showInputDialog(this, "Enter SSN:");
            if (ssn != null && !ssn.isEmpty()) {
                Collections.sort(amateurs);
                int idx = Collections.binarySearch(amateurs, new Amateur(ssn, "", ""));
                if (idx >= 0) {
                    showLargeText(amateurs.get(idx).display(), "Amateur Details");
                } else {
                    JOptionPane.showMessageDialog(this, "Amateur not found.");
                }
            }
        }

        void displayAllAmateurs() {
            Collections.sort(amateurs);
            StringBuilder sb = new StringBuilder();
            for (Amateur a : amateurs) {
                sb.append(a.display()).append("\n");
            }
            showLargeText(sb.toString(), "All Amateurs");
        }
    }//end AmateurMenu extends JFrame

    // Child menu (similar to ProfMenu and AmateurMenu)
    static class ChildMenu extends JFrame {
        ChildMenu() {
            setTitle("Child Menu");
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            setLayout(new GridLayout(4, 1, 5, 5));
            add(makeButton("Register Child", e -> registerChild()));
            add(makeButton("Search by SSN", e -> searchChild()));
            add(makeButton("Display All", e -> displayAllChildren()));
            add(makeButton("Back", e -> dispose()));
            pack();
            setLocationRelativeTo(null);
            setVisible(true);
        }

        JButton makeButton(String text, ActionListener al) {
            JButton btn = new JButton(text);
            btn.addActionListener(al);
            return btn;
        }

        void registerChild() {
            Child c = new Child();
            c.inputGUI();
            if (c.getSSN() != null && !c.getSSN().isEmpty()) {
                children.add(c);
                JOptionPane.showMessageDialog(this, "Child added.");
            }
        }

        void searchChild() {
            String ssn = JOptionPane.showInputDialog(this, "Enter SSN:");
            if (ssn != null && !ssn.isEmpty()) {
                Collections.sort(children);
                int idx = Collections.binarySearch(children, new Child(ssn, "", ""));
                if (idx >= 0) {
                    showLargeText(children.get(idx).display(), "Child Details");
                } else {
                    JOptionPane.showMessageDialog(this, "Child not found.");
                }
            }
        }

        void displayAllChildren() {
            Collections.sort(children);
            StringBuilder sb = new StringBuilder();
            for (Child c : children) {
                sb.append(c.display()).append("\n");
            }
            showLargeText(sb.toString(), "All Children");
        }
    }//end ChildMenu extends JFrame

    // Utility method to display large text in a scroll pane dialog
    static void showLargeText(String text, String title) {
        JTextArea area = new JTextArea(text);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(area);
        scrollPane.setPreferredSize(new Dimension(400, 300));
        JOptionPane.showMessageDialog(null, scrollPane, title, JOptionPane.INFORMATION_MESSAGE);
    }
}//end ProjectPhase3

// --- Fisherman classes ---
// All implement Comparable by SSN, Serializable for saving/loading

class Professional implements Comparable<Professional>, Serializable {
    private static final long serialVersionUID = 1L;
    private String ssn;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;

    public Professional() {}

    public Professional(String ssn, String fn, String ln) {
        this.ssn = ssn;
        this.firstName = fn;
        this.lastName = ln;
    }

    public void inputGUI() {
        ssn = JOptionPane.showInputDialog("Enter SSN (9 digits):");
        if (ssn == null) return;
        firstName = JOptionPane.showInputDialog("Enter first name:");
        if (firstName == null) return;
        lastName = JOptionPane.showInputDialog("Enter last name:");
        if (lastName == null) return;
        phone = JOptionPane.showInputDialog("Enter phone number:");
        if (phone == null) return;
        email = JOptionPane.showInputDialog("Enter email:");
        if (email == null) return;
    }

    public String getSSN() {
        return ssn;
    }

    public String display() {
        return String.format("Professional: %s %s, SSN: %s, Phone: %s, Email: %s",
                firstName, lastName, ssn, phone, email);
    }

    @Override
    public int compareTo(Professional o) {
        return ssn.compareTo(o.ssn);
    }
}//end Professional implements Comparable<Professional>, Serializable

class Amateur implements Comparable<Amateur>, Serializable {
    private static final long serialVersionUID = 1L;
    private String ssn;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;

    public Amateur() {}

    public Amateur(String ssn, String fn, String ln) {
        this.ssn = ssn;
        this.firstName = fn;
        this.lastName = ln;
    }

    public void inputGUI() {
        ssn = JOptionPane.showInputDialog("Enter SSN (9 digits):");
        if (ssn == null) return;
        firstName = JOptionPane.showInputDialog("Enter first name:");
        if (firstName == null) return;
        lastName = JOptionPane.showInputDialog("Enter last name:");
        if (lastName == null) return;
        phone = JOptionPane.showInputDialog("Enter phone number:");
        if (phone == null) return;
        email = JOptionPane.showInputDialog("Enter email:");
        if (email == null) return;
    }

    public String getSSN() {
        return ssn;
    }

    public String display() {
        return String.format("Amateur: %s %s, SSN: %s, Phone: %s, Email: %s",
                firstName, lastName, ssn, phone, email);
    }

    @Override
    public int compareTo(Amateur o) {
        return ssn.compareTo(o.ssn);
    }
}//end Amateur implements Comparable<Amateur>, Serializable

class Child implements Comparable<Child>, Serializable {
    private static final long serialVersionUID = 1L;
    private String ssn;
    private String firstName;
    private String lastName;
    private String parentSSN;
    private String phone;
    private String email;

    public Child() {}

    public Child(String ssn, String fn, String ln) {
        this.ssn = ssn;
        this.firstName = fn;
        this.lastName = ln;
    }

    public void inputGUI() {
        ssn = JOptionPane.showInputDialog("Enter SSN (9 digits):");
        if (ssn == null) return;
        firstName = JOptionPane.showInputDialog("Enter first name:");
        if (firstName == null) return;
        lastName = JOptionPane.showInputDialog("Enter last name:");
        if (lastName == null) return;
        parentSSN = JOptionPane.showInputDialog("Enter Parent SSN:");
        if (parentSSN == null) return;
        phone = JOptionPane.showInputDialog("Enter phone number:");
        if (phone == null) return;
        email = JOptionPane.showInputDialog("Enter email:");
        if (email == null) return;
    }

    public String getSSN() {
        return ssn;
    }

    public String display() {
        return String.format("Child: %s %s, SSN: %s, Parent SSN: %s, Phone: %s, Email: %s",
                firstName, lastName, ssn, parentSSN, phone, email);
    }

    @Override
    public int compareTo(Child o) {
        return ssn.compareTo(o.ssn);
    }
}//end Child implements Comparable<Child>, Serializable
