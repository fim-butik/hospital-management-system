package Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Hospital implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private String hospitalName;

    private List<HospitalFloor> floors;
    private List<HospitalRoom> rooms;

    private List<Patient> patients;
    private List<Doctor> doctors;
    private List<Nurse> nurses;

    private List<HospitalEquipment> equipmentList;
    private HospitalFarmacy pharmacy;
    private HospitalFinancial_Accounts financialAccounts;

    private List<Appointment> appointments;

    public Hospital() {
        this("Multi-floor Hospital");
    }

    public Hospital(String hospitalName) {
        this.hospitalName = hospitalName;

        floors = new ArrayList<>();
        rooms = new ArrayList<>();
        patients = new ArrayList<>();
        doctors = new ArrayList<>();
        nurses = new ArrayList<>();
        equipmentList = new ArrayList<>();
        appointments = new ArrayList<>();

        pharmacy = new HospitalFarmacy();
        financialAccounts = new HospitalFinancial_Accounts();

        initHospital();
    }

    private void initHospital() {
        initFloorsAndRooms();
        initStaff();
        initEquipment();
        initMedications();
    }

    private void initFloorsAndRooms() {
        for (int floorNum = 1; floorNum <= 4; floorNum++) {
            HospitalFloor floor = new HospitalFloor(floorNum);

            if (floorNum >= 2) {
                for (int r = 1; r <= 3; r++) {
                    HospitalRoom room =
                            new HospitalRoom("F" + floorNum + "R" + r, floorNum);
                    floor.AddRoom(room);
                    rooms.add(room);
                }
            }
            floors.add(floor);
        }
    }

    private void initStaff() {
        doctors.add(new Doctor("D1", "Dr. Smith", "Cardiology"));
        doctors.add(new Doctor("D2", "Dr. Adams", "Neurology"));
        doctors.add(new Doctor("D3", "Dr. Brown", "Surgery"));

        nurses.add(new Nurse("N1", "Alice"));
        nurses.add(new Nurse("N2", "Emma"));
    }

    private void initEquipment() {
        equipmentList.add(new HospitalEquipment("E1", "MRI Scanner", "Imaging"));
        equipmentList.add(new HospitalEquipment("E2", "X-Ray Machine", "Imaging"));
    }

    private void initMedications() {
        pharmacy.setMedicenes("M1", "Paracetamol", "Pain reliever", 100);
        pharmacy.setMedicenes("M2", "Antibiotic", "Infection treatment", 50);
    }

    public void admitPatient(Patient patient) {
        patients.add(patient);
    }

    public void bookAppointment(Appointment appointment) {
        appointments.add(appointment);
        financialAccounts.addCharge(appointment.calculateCost());
    }

    public Object findById(String id) {

        for (Patient p : patients)
            if (p.getID().equals(id)) return p;

        for (Doctor d : doctors)
            if (d.getID().equals(id)) return d;

        for (Nurse n : nurses)
            if (n.getID().equals(id)) return n;

        for (HospitalEquipment e : equipmentList)
            if (e.getID().equals(id)) return e;

        for (Medication m : pharmacy.getMedicines())
            if (m.getID().equals(id)) return m;

        for (Appointment a : appointments)
            if (a.getID().equals(id)) return a;

        return null;
    }

    public List<Patient> getPatients() { 
    	return patients; 
    	}
    
    public List<Doctor> getDoctors() {
    	return doctors; 
    	}
    
    public List<Nurse> getNurses() {
    	return nurses; 
    	}
    
    public List<HospitalFloor> getFloors() { 
    	return floors; 
    }
    
    public HospitalFarmacy getPharmacy() { 
    	return pharmacy; 
    	}
    
    public HospitalFinancial_Accounts getFinancialAccounts() {
        return financialAccounts;
    }
    
    public String getHospitalName() {
		return hospitalName;
	}
}

