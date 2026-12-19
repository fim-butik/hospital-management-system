package Model;

import java.io.Serializable;

public abstract class HospitalStaff implements Serializable {
    private static final long serialVersionUID = 1L;
    String ID;
    String Name;
    double Salary;

    public abstract String toString();
    public abstract void Work();
}
