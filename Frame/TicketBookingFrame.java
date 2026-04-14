package Frame;

import Entity.BusTicket;
import javax.swing.*;
import java.awt.*;
import java.io.*;

public class TicketBookingFrame extends JFrame {

    //  Private UI components 
    private JComboBox<String> cbFrom, cbTo;
    private JComboBox<Integer> cbSeat;
    private JTextField txtName, txtPhone;
    private JTextArea area;
    private JRadioButton rbMale, rbFemale;

    //  Constructor 
    public TicketBookingFrame() {
        setTitle("Bus Ticket Booking System");
        setSize(900, 500);
        setLayout(null);
		getContentPane().setBackground(new Color(230, 159, 0)); // Light blue

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        //  BUS LOGO 
        ImageIcon busIcon = new ImageIcon("picture/bus_logo.png");
        Image busImg = busIcon.getImage().getScaledInstance(120, 80, Image.SCALE_SMOOTH);
        JLabel busLogo = new JLabel(new ImageIcon(busImg));
        busLogo.setBounds(20, 10, 120, 80);
        add(busLogo);

        //  AIUB LOGO
        ImageIcon aiubIcon = new ImageIcon("picture/aiub_logo.png");
        Image aiubImg = aiubIcon.getImage().getScaledInstance(120, 80, Image.SCALE_SMOOTH);
        JLabel aiubLogo = new JLabel(new ImageIcon(aiubImg));
        aiubLogo.setBounds(740, 10, 120, 80);
        add(aiubLogo);

        String[] routes = {"DHAKA", "FARIDPUR", "MAGURA", "JHENAIDAH", "MEHERPUR"};

        //  LEFT SIDE 
        addLabel("Leaving From:", 30, 120);
        cbFrom = new JComboBox<>(routes);
        cbFrom.setBounds(160, 120, 180, 25);
        add(cbFrom);

        addLabel("Name:", 30, 160);
        txtName = new JTextField();
        txtName.setBounds(160, 160, 180, 25);
        add(txtName);

        addLabel("Phone:", 30, 200);
        txtPhone = new JTextField();
        txtPhone.setBounds(160, 200, 180, 25);
        add(txtPhone);

        addLabel("Gender:", 30, 240);
        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");
        rbMale.setBounds(160, 240, 70, 25);
        rbFemale.setBounds(230, 240, 80, 25);

        ButtonGroup bg = new ButtonGroup();
        bg.add(rbMale);
        bg.add(rbFemale);
        add(rbMale);
        add(rbFemale);

        addLabel("Choose Seat:", 30, 280);
        Integer[] seats = new Integer[40];
        for (int i = 0; i < 40; i++) seats[i] = i + 1;
        cbSeat = new JComboBox<>(seats);
        cbSeat.setBounds(160, 280, 180, 25);
        add(cbSeat);
		
          JButton btnBook = new JButton("Book Ticket");
          btnBook.setBounds(100, 330, 200, 35);
		  btnBook.setBackground(new Color(34, 139, 34));
		  btnBook.setForeground(Color.WHITE);
          add(btnBook);

        // RIGHT SIDE 
        addLabel("Going To:", 500, 120);
        cbTo = new JComboBox<>(routes);
        cbTo.setBounds(620, 120, 180, 25);
        add(cbTo);

        area = new JTextArea();
        area.setEditable(false);
        JScrollPane sp = new JScrollPane(area);
        sp.setBounds(450, 160, 350, 200);
        add(sp);

        JButton btnExit = new JButton("Exit");
        btnExit.setBounds(580, 380, 120, 30);
		btnExit.setBackground(Color.RED);
		btnExit.setForeground(Color.WHITE);
        add(btnExit);

        // Event Listeners 
        btnBook.addActionListener(e -> bookTicket());
        btnExit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    //  Private helper method to add labels 
    private void addLabel(String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(x, y, 120, 25);
        add(lbl);
    }

    //  Private method to handle ticket booking 
    private void bookTicket() {
        try {
            BusTicket ticket = new BusTicket();
            String gender = rbMale.isSelected() ? "Male" : "Female";

            String info =
                    "Name: " + txtName.getText() + "\n" +
                    "Phone: " + txtPhone.getText() + "\n" +
                    "Gender: " + gender + "\n" +
                    "From: " + cbFrom.getSelectedItem() + "\n" +
                    "To: " + cbTo.getSelectedItem() + "\n" +
                    "Seat: " + cbSeat.getSelectedItem() + "\n" +
                    "Fare: " + ticket.getFare();

            area.setText(info);

            // Save to file
            BufferedWriter bw = new BufferedWriter(
                    new FileWriter("Data/ticketdata.txt", true)
            );
            bw.write(info.replace("\n", " | "));
            bw.newLine();
            bw.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error!");
        }
    }
}
