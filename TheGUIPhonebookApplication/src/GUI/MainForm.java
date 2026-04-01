package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainForm extends JFrame{
    private JPanel mainPnl;
    private JLabel fnLbl;
    private JLabel sexLbl;
    private JLabel ageLbl;
    private JLabel contactListLbl;
    private JLabel lnLbl;
    private JLabel addressLbl;
    private JLabel phoneNoLbl;
    private JTextField fnTxtFld;
    private JTextField lnTxtFld;
    private JTextArea addressTxtArea;
    private JTextField phoneNoTxtFld;
    private JButton addContactBtn;
    private JButton viewContactBtn;
    private JButton deleteContactBtn;
    private JRadioButton maleRadBtn;
    private JRadioButton femaleRadBtn;
    private JList<Contact> list;
    private JSpinner ageSpn;
    private PhonebookDirectory phonebook;
    private JScrollPane listSrollPane;
    private JScrollPane adrressSrollPane;
    private DefaultListModel<Contact> model;
    private Contact contact;

    public MainForm() {
        this.setTitle("Design Preview [GUIPhoneBook]");
        this.setSize(600, 490);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        phonebook = new PhonebookDirectory();

        mainPnl = new JPanel();
        mainPnl.setLayout(null);

        // Contact List
        contactListLbl = new JLabel("Contact List");
        contactListLbl.setBounds(10, 5, 100, 25);
        mainPnl.add(contactListLbl);

        // List
        model = new DefaultListModel<>();
        list = new JList<>(model);
        listSrollPane = new JScrollPane(list);
        listSrollPane.setBounds(10, 30, 350, 170);
        list.setModel(model);
        mainPnl.add(listSrollPane);

        // First Name Label
        fnLbl = new JLabel("First Name:");
        fnLbl.setBounds(10, 230, 100, 25);
        mainPnl.add(fnLbl);

        // First Name Text Field
        fnTxtFld = new JTextField();
        fnTxtFld.setBounds(110, 230, 100, 25);
        fnTxtFld.setSize(200, 30);
        mainPnl.add(fnTxtFld);

        // Last Name label
        lnLbl = new JLabel("Last Name:");
        lnLbl.setBounds(10, 265, 100, 25);
        mainPnl.add(lnLbl);

        // Last Name Text Field
        lnTxtFld = new JTextField();
        lnTxtFld.setBounds(110, 265, 100, 25);
        lnTxtFld.setSize(200, 30);
        mainPnl.add(lnTxtFld);

        // Address Label
        addressLbl = new JLabel("Address:");
        addressLbl.setBounds(10, 300, 100, 25);
        mainPnl.add(addressLbl);

        // Address Text Area
        addressTxtArea = new JTextArea(5, 20);
        adrressSrollPane = new JScrollPane(addressTxtArea);
        adrressSrollPane.setBounds(110, 300, 250, 100);
        mainPnl.add(adrressSrollPane);

        // Phone Number Label
        phoneNoLbl = new JLabel("Phone Number:");
        phoneNoLbl.setBounds(10, 410, 100, 25);
        mainPnl.add(phoneNoLbl);

        // Phone Number Text Field
        phoneNoTxtFld = new JTextField();
        phoneNoTxtFld.setBounds(110, 410, 100, 25);
        phoneNoTxtFld.setSize(250, 30);
        mainPnl.add(phoneNoTxtFld);

        // View Contact Details Button
        viewContactBtn = new JButton("View Contact Details");
        viewContactBtn.setBounds(385, 110, 100, 25);
        viewContactBtn.setSize(170, 30);
        mainPnl.add(viewContactBtn);

        viewContactBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewContact();
            }
        });

        // Delete Contact Button
        deleteContactBtn = new JButton("Delete Contact");
        deleteContactBtn.setBounds(385, 143, 100, 25);
        deleteContactBtn.setSize(170, 30);
        mainPnl.add(deleteContactBtn);

        deleteContactBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteContact();
            }
        });

        // Sex Label
        sexLbl = new JLabel("Sex:");
        sexLbl.setBounds(385, 230, 100, 25);
        mainPnl.add(sexLbl);

        // Male and Female Radio Button
        maleRadBtn = new JRadioButton("Male");
        maleRadBtn.setBounds(410, 230, 100, 25);
        mainPnl.add(maleRadBtn);

        femaleRadBtn = new JRadioButton("Female");
        femaleRadBtn.setBounds(410, 250, 100, 25);
        mainPnl.add(femaleRadBtn);

        ButtonGroup btnGrp = new ButtonGroup();
        btnGrp.add(maleRadBtn);
        btnGrp.add(femaleRadBtn);

        // Age Label
        ageLbl = new JLabel("Age:");
        ageLbl.setBounds(385, 300, 100, 25);
        mainPnl.add(ageLbl);

        // Age spinner
        ageSpn = new JSpinner(new SpinnerNumberModel(1, 1, 120, 1));
        ageSpn.setBounds(420, 300, 40, 25);
        mainPnl.add(ageSpn);

        // Add Contact Button
        addContactBtn = new JButton("Add Contact");
        addContactBtn.setBounds(385, 410, 170, 30);
        mainPnl.add(addContactBtn);

        addContactBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addContact();
            }
        });

        this.setResizable(false);
        this.add(mainPnl, BorderLayout.CENTER);
        this.setVisible(true);
    }

    // Method to Add Contact
    public void addContact() {
        try {
            String firstName = fnTxtFld.getText().trim();
            String lastName = lnTxtFld.getText().trim();
            String address = addressTxtArea.getText().trim();
            String phone = phoneNoTxtFld.getText().trim();
            String age = ageSpn.getValue().toString();

            String sex = "";
            if (maleRadBtn.isSelected()) {
                sex = "Male";
            } else if (femaleRadBtn.isSelected()) {
                sex = "Female";
            }

            if (firstName.isEmpty() || lastName.isEmpty() || phone.isEmpty() || sex.isEmpty() || address.isEmpty()) {
                throw new IllegalArgumentException("Please fill all required fields!");
            }

            char[] phoneNumber = phone.toCharArray();
            for (char c : phoneNumber) {
                if (!Character.isDigit(c)) {
                    throw new IllegalArgumentException("Phone number must contain digits only!");
                }
            }

            contact = new Contact(firstName, lastName, address, phone, sex, age);
            phonebook.addContact(contact);

            model.clear();
            for (Contact c : phonebook.getAllContacts()) {
                model.addElement(c);
            }

            // Clear fields
            fnTxtFld.setText("");
            lnTxtFld.setText("");
            addressTxtArea.setText("");
            phoneNoTxtFld.setText("");
            maleRadBtn.setSelected(false);
            femaleRadBtn.setSelected(false);
            ageSpn.setValue(1);
        }catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Method to View Contact
    public void viewContact() {
        try {
            int selectedIndex = list.getSelectedIndex();

            if (selectedIndex == -1) {
                throw new IllegalArgumentException("Please select a contact to view!");
            }

            contact = phonebook.getAllContacts().get(selectedIndex);

            String message =    "First Name: " + contact.getFirstName() + "\n" +
                                "Last Name: " + contact.getLastName() + "\n" +
                                "Address: " + contact.getAddress() + "\n" +
                                "Phone: " + contact.getPhoneNumber() + "\n" +
                                "Sex: " + contact.getSex() + "\n" +
                                "Age: " + contact.getAge();

            JOptionPane.showMessageDialog(null, message, "Contact Details", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Method to Delete Contact
    public void deleteContact() {
        try {
            int selectedIndex = list.getSelectedIndex();

            if (selectedIndex == -1) {
                throw new IllegalArgumentException("Please select a contact to delete!");
            }

            // Delete from phone directory
            phonebook.deleteContact(selectedIndex);

            model.clear();
            for (Contact c : phonebook.getAllContacts()) {
                model.addElement(c);
            }

            JOptionPane.showMessageDialog(null, "Contact deleted successfully!");
        } catch (IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new MainForm();
    }
}
