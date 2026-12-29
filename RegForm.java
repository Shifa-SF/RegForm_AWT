import java.awt.*;
import java.awt.event.*;
import javax.swing.JOptionPane;

public class RegForm{

    RegForm() {

        // Main Frame
        Frame f = new Frame("REGISTER FORM");

        f.setSize(600, 680);
        f.setLayout(new GridBagLayout());
        f.setBackground(new Color(235, 240, 248));

        // Window Closing Functionality
f.addWindowListener(new WindowAdapter() {

    @Override
    public void windowClosing(WindowEvent e) {

        int choice = JOptionPane.showConfirmDialog(
            f,
            "Are you sure you want to exit?",
            "Exit Confirmation",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            f.dispose();
        }
    }
});
        // Main Panel
        Panel p = new Panel();

        p.setPreferredSize(new Dimension(450, 550));
        p.setLayout(null);
        p.setBackground(Color.WHITE);

        // Heading
        Label title = new Label("Create Account");

        title.setBounds(100, 25, 250, 40);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(new Color(35, 55, 90));

        p.add(title);

        // Subtitle
        Label subtitle = new Label("Please fill in your details");

        subtitle.setBounds(125, 65, 220, 25);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        p.add(subtitle);

        // First Name
        Label fname = new Label("First Name");

        fname.setBounds(40, 115, 130, 25);
        fname.setFont(new Font("Arial", Font.BOLD, 14));

        TextField fn = new TextField();

        fn.setBounds(40, 145, 360, 32);
        fn.setFont(new Font("Arial", Font.PLAIN, 14));

        // Last Name
        Label lname = new Label("Last Name");

        lname.setBounds(40, 185, 130, 25);
        lname.setFont(new Font("Arial", Font.BOLD, 14));

        TextField ln = new TextField();

        ln.setBounds(40, 215, 360, 32);
        ln.setFont(new Font("Arial", Font.PLAIN, 14));

        // Email
        Label email = new Label("Email Address");

        email.setBounds(40, 255, 130, 25);
        email.setFont(new Font("Arial", Font.BOLD, 14));

        TextField em = new TextField();

        em.setBounds(40, 285, 360, 32);
        em.setFont(new Font("Arial", Font.PLAIN, 14));

        // Phone Number
        Label phone = new Label("Phone Number");

        phone.setBounds(40, 325, 130, 25);
        phone.setFont(new Font("Arial", Font.BOLD, 14));

        TextField ph = new TextField();

        ph.setBounds(40, 355, 360, 32);
        ph.setFont(new Font("Arial", Font.PLAIN, 14));

        // Password
        Label pass = new Label("Password");

        pass.setBounds(40, 395, 130, 25);
        pass.setFont(new Font("Arial", Font.BOLD, 14));

        TextField pw = new TextField();

        pw.setBounds(40, 425, 360, 32);
        pw.setEchoChar('*');

        // Register Button
        Button register = new Button("Register");

        register.setBounds(40, 485, 170, 38);
        register.setBackground(new Color(45, 85, 160));
        register.setForeground(Color.WHITE);
        register.setFont(new Font("Arial", Font.BOLD, 14));

        // Clear Button
        Button clear = new Button("Clear");

        clear.setBounds(230, 485, 170, 38);
        clear.setBackground(new Color(225, 230, 240));
        clear.setFont(new Font("Arial", Font.BOLD, 14));

        // Register Button Functionality
register.addActionListener(e -> {

    String first = fn.getText();
    String last = ln.getText();
    String mail = em.getText();
    String phoneNo = ph.getText();
    String password = pw.getText();

    if (first.isEmpty() || last.isEmpty() ||
        mail.isEmpty() || phoneNo.isEmpty() ||
        password.isEmpty()) {

        Dialog d = new Dialog(f, "Error", true);

        d.setLayout(new FlowLayout());

        Label msg = new Label("Please fill all the fields!");

        Button ok = new Button("OK");

        ok.addActionListener(a -> d.dispose());

        d.add(msg);
        d.add(ok);

        d.setSize(250, 120);
        d.setLocationRelativeTo(f);
        d.setVisible(true);

    } else {
       System.out.println("========== REGISTRATION DETAILS ==========");
       System.out.println("First Name: " + first);
       System.out.println("Last Name: " + last);
       System.out.println("Email: " + mail);
       System.out.println("Phone Number: " + phoneNo);
       System.out.println("==========================================");

        Dialog d = new Dialog(f, "Success", true);

        d.setLayout(new FlowLayout());

        Label msg = new Label("Registration Successful!");

        Button ok = new Button("OK");

        ok.addActionListener(a -> d.dispose());

        d.add(msg);
        d.add(ok);

        d.setSize(280, 120);
        d.setLocationRelativeTo(f);
        d.setVisible(true);
    }

});

        // Clear Button Functionality
        clear.addActionListener(e -> {

            fn.setText("");
            ln.setText("");
            em.setText("");
            ph.setText("");
            pw.setText("");

        });

        // Add Components to Panel
        p.add(fname);
        p.add(fn);

        p.add(lname);
        p.add(ln);

        p.add(email);
        p.add(em);

        p.add(phone);
        p.add(ph);

        p.add(pass);
        p.add(pw);

        p.add(register);
        p.add(clear);

        // Add Panel to Frame
        f.add(p);

        // Center the Window
        f.setLocationRelativeTo(null);

        // Display Frame
        f.setVisible(true);
    }

    public static void main(String[] args) {

        new RegForm();

    }
}
