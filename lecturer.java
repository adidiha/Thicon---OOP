
package Adi_Harel_and_Idan_Izmailov;
import java.io.Serializable;
import java.util.*;
import java.util.Arrays;
import java.util.Objects;

public abstract class lecturer implements Serializable, Comparable<lecturer>, Observer
{
    public static final long serialVersionUID = 1l; // serialized number

    private String name;
    private String id;
    private DegreeType degree_type;
    private String degree_name;
    private float salary;
    private String department;
    private Set<String> committees = new HashSet<String>();

    public lecturer(String name, String id, DegreeType degree_type, String degree_name, float salary)
    {
        setName(name);
        setId(id);
        setDegree_type(degree_type);
        setDegree_name(degree_name);
        setSalary(salary);
    }

    public lecturer()
    {
        setName(name);
        setId(id);
        setDegree_type(degree_type);
        setDegree_name(degree_name);
        setSalary(salary);
        setDepartment(department);
    }

    public void addCommittee(String name)
    {
        this.committees.add(name);
    }

    public void removeCommittee(String name) {
        this.committees.remove(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public DegreeType getDegree_type() {
        return degree_type;
    }

    public void setDegree_type(DegreeType degree_type) {
        this.degree_type = degree_type;
    }

    public String getDegree_name() {
        return degree_name;
    }

    public void setDegree_name(String degree_name) {
        this.degree_name = degree_name;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Set<String> getCommittees() {
        return committees;
    }

    public void setCommittees(Set<String> committees) {
        this.committees = committees;
    }

    //may be needed later, check it
    //public abstract int compareTo(doctor other);

    @Override
    public String toString() {
        return "{" +
                "name='" + name + '\'' +
                ", id='" + id + '\'' +
                ", degree_type=" + degree_type +
                ", degree_name='" + degree_name + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                ", committees=" + committees +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        lecturer lecturer = (lecturer) o;
        return Float.compare(salary, lecturer.salary) == 0 && Objects.equals(name, lecturer.name) && Objects.equals(id, lecturer.id) && degree_type == lecturer.degree_type && Objects.equals(degree_name, lecturer.degree_name) && Objects.equals(department, lecturer.department) && Objects.deepEquals(committees, lecturer.committees);
    }

    @Override
    public int compareTo(lecturer l1){
        return name.compareTo(l1.name);
    }

    public abstract int compareTo(doctor other);

    @Override
    public void MyUpdate(committee c)
    {
        System.out.println("Hello " + this.name + " , new committee with the name: " + c.getName());
    }
}
