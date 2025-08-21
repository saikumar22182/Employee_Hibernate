package Model;

import javax.persistence.*;

@Entity
@Table(name = "employee2")
public class Employee2 {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int empId;

    private String empFirstName;
    private String empLastName;
    private int empAge;
    private String empDOB;
    private int empSal;
    private String empLocation;

    public Employee2(){}

    public Employee2( String empFirstName, String empLastName, int empAge, String empDOB, int empSal, String empLocation) {

        this.empFirstName = empFirstName;
        this.empLastName = empLastName;
        this.empAge = empAge;
        this.empDOB = empDOB;
        this.empSal = empSal;
        this.empLocation = empLocation;
    }

    @Override
    public String toString() {
        return "Employee2{" +
                "empId=" + empId +
                ", empFirstName='" + empFirstName + '\'' +
                ", empLastName='" + empLastName + '\'' +
                ", empAge=" + empAge +
                ", empDOB='" + empDOB + '\'' +
                ", empSal=" + empSal +
                ", empLocation='" + empLocation + '\'' +
                '}';
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpFirstName() {
        return empFirstName;
    }

    public void setEmpFirstName(String empFirstName) {
        this.empFirstName = empFirstName;
    }

    public String getEmpLastName() {
        return empLastName;
    }

    public void setEmpLastName(String empLastName) {
        this.empLastName = empLastName;
    }

    public int getEmpAge() {
        return empAge;
    }

    public void setEmpAge(int empAge) {
        this.empAge = empAge;
    }

    public String getEmpDOB() {
        return empDOB;
    }

    public void setEmpDOB(String empDOB) {
        this.empDOB = empDOB;
    }

    public int getEmpSal() {
        return empSal;
    }

    public void setEmpSal(int empSal) {
        this.empSal = empSal;
    }

    public String getEmpLocation() {
        return empLocation;
    }

    public void setEmpLocation(String empLocation) {
        this.empLocation = empLocation;
    }
}
