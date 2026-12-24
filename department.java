
package Adi_Harel_and_Idan_Izmailov;
import java.io.Serializable;
import java.util.*;
import java.util.Arrays;
import java.util.Objects;

public class department implements Serializable, Comparable<department>, Salary
{
    public static final long serialVersionUID = 1l; // serialized number

    private String name;
    private int num_students;
    private Set<lecturer> teaching_lecturer = new HashSet<lecturer>();

    public department(String name, int num_students)
    {
        setName(name);
        setNum_students(num_students);

    }

    // public float averageSalary() make it an interface
    // {
    //     int total = 0;
    //     for(lecturer lec : teaching_lecturer)
    //     {
    //         if(lec != null) {
    //             total += lec.getSalary();
    //         }
    //     }
    //     if(this.teaching_lecturer.size() == 0)
    //         return 0;
    //     return total/this.teaching_lecturer.size();
    // }

    public void addLecturer(lecturer p)
    {
        if(p.getDepartment() == null && !teaching_lecturer.contains(p)) {
            this.teaching_lecturer.add(p);
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNum_students() {
        return num_students;
    }

    public void setNum_students(int num_students) {
        this.num_students = num_students;
    }

    public Set<lecturer> getTeaching_lecturer() {
        return teaching_lecturer;
    }

    public void setTeaching_lecturer(Set<lecturer> teaching_lecturer) {
        this.teaching_lecturer = teaching_lecturer;
    }


    @Override
    public String toString() {
        return "department{" +
                "name='" + name + '\'' +
                ", num_students=" + num_students +
                ", teaching_lecturer=" + teaching_lecturer +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        department that = (department) o;
        return num_students == that.num_students && Objects.equals(name, that.name) && Objects.deepEquals(teaching_lecturer, that.teaching_lecturer);
    }

    @Override
    public int compareTo(department d1){
        return name.compareTo(d1.name);
    }

    @Override
    public float Salary()
     {
         int total = 0;
         for(lecturer lec : teaching_lecturer)
         {
             if(lec != null) {
                 total += lec.getSalary();
             }
         }
         if(this.teaching_lecturer.size() == 0)
             return 0;
         return total/this.teaching_lecturer.size();
     }
}
