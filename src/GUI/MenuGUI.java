package GUI;

import javax.swing.*;

import Model.Appointment;
import Model.Doctor;
import Model.Hospital;
import Model.Patient;
import util.HospitalFileManager;

import java.awt.*;

public class MenuGUI extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Hospital hospital = new Hospital();
    private JTextArea outputArea = new JTextArea(12, 40);

    public MenuGUI() {
        setTitle("Hospital Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel menuPanel = new JPanel(new GridLayout(0, 1, 5, 5));

        JButton admitPatientBtn = new JButton("Admit Patient");
        JButton bookAppointmentBtn = new JButton("Book Appointment");
        JButton searchBtn = new JButton("Search Object by ID");
        JButton exitBtn = new JButton("Exit");
        JButton saveBtn = new JButton("Save");
        JButton loadBtn = new JButton("Load");
        JButton backupBtn = new JButton("Backup");


        menuPanel.add(admitPatientBtn);
        menuPanel.add(bookAppointmentBtn);
        menuPanel.add(searchBtn);
        menuPanel.add(exitBtn);
        menuPanel.add(saveBtn);
        menuPanel.add(loadBtn);
        menuPanel.add(backupBtn);

        outputArea.setEditable(false);

        add(menuPanel, BorderLayout.WEST);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        admitPatientBtn.addActionListener(e -> admitPatient());
        bookAppointmentBtn.addActionListener(e -> bookAppointment());
        searchBtn.addActionListener(e -> searchById());
        exitBtn.addActionListener(e -> System.exit(0));
        saveBtn.addActionListener(e -> saveSystem());
        loadBtn.addActionListener(e -> loadSystem());
        backupBtn.addActionListener(e -> backupSystem());


        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void admitPatient() {
        String id = JOptionPane.showInputDialog(this, "Patient ID:");
        if (id == null) return;
        id = id.strip();
        if (id.isEmpty() || hospital.findById(id) != null) {
            outputArea.append("Enter a non-empty, unused ID.\n");
            return;
        }
        String name = JOptionPane.showInputDialog(this, "Patient name:");
        if (name == null) return;
        if (name.isBlank()) {
            outputArea.append("Enter a patient name.\n");
            return;
        }
        Patient patient = new Patient(id, name.strip());
        hospital.admitPatient(patient);
        outputArea.append("Patient admitted: " + patient + "\n");
    }

    private void bookAppointment() {
        String id = JOptionPane.showInputDialog(this, "Admitted patient ID:");
        if (id == null) return;
        Object existing = hospital.findById(id.strip());
        if (!(existing instanceof Patient patient)) {
            outputArea.append("Admit the patient before booking an appointment.\n");
            return;
        }
        if (hospital.getDoctors().isEmpty()) {
            outputArea.append("No doctor available.\n");
            return;
        }
        String dateInput = JOptionPane.showInputDialog(this, "Date (YYYY-MM-DD):");
        if (dateInput == null) return;
        java.time.LocalDate date;
        try {
            date = java.time.LocalDate.parse(dateInput.strip());
        } catch (java.time.format.DateTimeParseException ex) {
            outputArea.append("Enter a valid date in YYYY-MM-DD format.\n");
            return;
        }

        Doctor doctor = hospital.getDoctors().get(0);
        String appointmentId;
        do {
            appointmentId = "A-" + java.util.UUID.randomUUID();
        } while (hospital.findById(appointmentId) != null);
        Appointment appointment = new Appointment(
                appointmentId, patient, doctor, date.toString(),
                150.0, false, false, false
        );
        hospital.bookAppointment(appointment);
        outputArea.append("Appointment booked: " + appointment + "\n");
    }

    private void searchById() {
        String id = JOptionPane.showInputDialog("Enter ID:");
        if (id == null) return;

        Object obj = hospital.findById(id);
        if (obj == null) {
            outputArea.append("No object found with ID " + id + "\n");
        } else {
            outputArea.append(obj.toString() + "\n");
        }
    }
    
    private void saveSystem() {
        try {
            HospitalFileManager.save(hospital, "hospital.dat");
            outputArea.append("System saved successfully\n");
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void loadSystem() {
        try {
            hospital = HospitalFileManager.load("hospital.dat");
            outputArea.append("System loaded successfully\n");
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void backupSystem() {
        try {
            String name = JOptionPane.showInputDialog(
                    this,
                    "Backup name (leave empty for default):"
            );

            if (name == null) return;
            name = name.strip();
            if (!name.isEmpty() && !name.matches("[A-Za-z0-9_-]{1,60}")) {
                outputArea.append("Use 1 to 60 letters, digits, underscores, or hyphens for the backup name.\n");
                return;
            }
            if (name.isEmpty()) {
                HospitalFileManager.backup(hospital);
                outputArea.append("Backup created (default)\n");
            } else {
                HospitalFileManager.backupAs(hospital, name);
                outputArea.append("Backup created: " + name + ".bak\n");
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

}

