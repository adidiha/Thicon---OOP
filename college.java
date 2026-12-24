
package Adi_Harel_and_Idan_Izmailov;
import java.io.Serializable;
import java.util.*;
import java.util.Objects;

public class college implements Serializable, Salary, SalaryDep, compareCommitteesByArticles, compareCommitteesByMember, compareLecturersByArticles
{
    public static final long serialVersionUID = 1l; // serialized number

    private String name;
    private Set<lecturer> lecturers = new HashSet<lecturer>();
    private Set<department> departments = new HashSet<department>();
    private Set<committee> committees = new HashSet<committee>();
    private int lecturer_counter;
    private int dep_counter;
    private int comm_counter;
    private Set<Observer> updates = new HashSet<>();

    public college(String name)
    {
        setName(name);

        this.lecturer_counter = 0;
        this.comm_counter = 0;
        this.dep_counter = 0;
    }

     public boolean Exist(String name, String type)
     {
         if(type.equals("lecturer name")) {
             return lecturers.contains(name);
         }
         else {
             if(type.equals("committee name")) {
                 return committees.contains(name);
             }
             else
             {
                 return departments.contains(name);
             }
         }
     }

    public void addLecturer(lecturer p)
    {
        this.lecturers.add(p);
        this.updates.add(p);
    }

    public void addCommittee(committee c)
    {
        this.committees.add(c);
        updates(c);
    }

    public void addDepartment(department d)
    {
        this.departments.add(d);
    }


    public void setHead_committee(String name_committee, lecturer p) throws NameException
    {
        for(committee com: committees)
        {
            if(com.getName().equals(name_committee))
                com.setHead_lecturer(p);
        }
    }

    public void setCommittee_lecturer_lst(String name_committee, lecturer p) throws NameException, WrongTypeException
    {
        for(committee com: committees)
        {
            if(com.getName().equals(name_committee)) {
                if(!com.getHead_lecturer().getName().equals(p.getName())) {
                    com.addLecturer(p);
                    addCommittee_to_lecturer(name_committee, p);
                }
            }
        }
    }

    public void removeLecturer_from_committee(String name_committee, lecturer p)
    {
        for(committee com: committees)
        {
            if(com.getName().equals(name_committee)) {
                com.remove(p);
                removeCommittee_from_lecturer(name_committee, p);
            }
        }
    }
    
    public void removeCommittee_from_lecturer(String name, lecturer p)
    {
        for(lecturer lec: lecturers)
        {
            if(lec ==  p)
                lec.removeCommittee(name);
        }
    }

    public void addCommittee_to_lecturer(String name, lecturer p)
    {
        for(lecturer lec: lecturers)
        {
            if(lec ==  p)
                lec.addCommittee(name);
        }
    }


    // public float averageSalary()
    // {
    //     if(this.lecturers.size() == 0) {
    //         return 0;
    //     }
    //     else {
    //         float total = 0;
    //         for (lecturer lec: lecturers) {
    //             total += lec.getSalary();
    //         }
    //         return total / this.lecturers.size();
    //     }
    // }

    // public float averageSalary_department(String name)
    // {
    //     for(department dep : departments)
    //     {
    //         if(dep.getName().equals(name))
    //         {
    //             return dep.averageSalary();
    //         }
    //     }
    //     return 0;
    // }

    public lecturer getLecturer(String name)
    {
        lecturer p2 = new lecturer() {
            @Override
            public int compareTo(doctor other) {
                return 0;
            }
        };
        for(lecturer lec: lecturers) {
            if (lec.getName().equals(name))
                p2 = lec;
        }
        return p2;
    }

    public committee getCommittee(String name)
    {
        for(committee com: committees) {
            if (com.getName().equals(name))
                return com;
        }
        return null;
    }

    public String toString_lecturer(SortType choice)
    {
        Iterator<lecturer> it;
        if(choice == SortType.notSorted)
        {it = lecturers.iterator();}
        else if(choice == SortType.byName){
            Set<lecturer> trLec = new TreeSet<>(new comperByNameLecturers());
            trLec.addAll(lecturers);

            it = trLec.iterator();
        }
        else{
            Set<lecturer> trLec = new TreeSet<>(new compareByNameReverseLecturers());
            trLec.addAll(lecturers);
            it = trLec.iterator();
        }


        String total = "lecturers ";
        while(it.hasNext())
        {
            total += it.next().toString();
            total += "\n";
        }
        return total;
    }

    public String toString_committee(SortType choice)
    {
        Iterator<committee> it;
        if(choice == SortType.notSorted)
        {it = committees.iterator();}
        else if(choice == SortType.byName){
            Set<committee> trLec = new TreeSet<>(new comperByNameCommittee());
            trLec.addAll(committees);
            it = trLec.iterator();
        }
        else{
            Set<committee> trLec = new TreeSet<>(new compareByNameReverseCommittee());
            trLec.addAll(committees);
            it = trLec.iterator();
        }

        String total = "";
        while(it.hasNext())
        {
            total += it.next().toString();
            total += "\n";
        }
        return total;
    }

    public void addLecturer_to_department(String name, lecturer p)
    {
        for(department dep : departments)
        {
            if(dep.getName().equals(name)) {
                dep.addLecturer(p);
                addDepartment_to_lecturer(name, p);
            }
        }
    }

    public void addDepartment_to_lecturer(String name, lecturer p)
    {
        for(lecturer lec: lecturers)
        {
            if(lec == p) {
                lec.setDepartment(name);
            }
        }
    }

    // public String comperLecturersByArticales(String name1, String name2)
    // {
    //     if(Exist(name1, "lecturer name")|| Exist(name2, "lecturer name"))
    //     {
    //         return "does not exist";
    //     }
    //     lecturer p1 = getLecturer(name1);
    //     lecturer p2 = getLecturer(name2);
    //     if(!(p1 instanceof doctor) || !(p2 instanceof doctor))
    //     {
    //         return "wrong type";
    //     }
    //     else {
    //         int compare = ((doctor) p1).compareTo((doctor)p2);
    //         if (compare > 0) return "p1";
    //         else if (compare < 0) return "p2";
    //         else return "both";
    //     }
    // } make into interface

    // public String comperCommitteessByMember(String name1, String name2)
    // {
    //     committee c1 = getCommittee(name1);
    //     committee c2 = getCommittee(name2);
    //     if(c1 == null|| c2 == null)
    //     {
    //         return "does not exist";
    //     }
    //     else {
    //         int compare = (c1).compareBySize(c2);
    //         if (compare > 0) return "c1";
    //         else if (compare < 0) return "c2";
    //         else return "both";
    //     }
    // }    make into interface


    // public String compareCommitteesByArticles(String name1, String name2)
    // {
    //     committee c1 = getCommittee(name1);
    //     committee c2 = getCommittee(name2);
    //     if(c1 == null|| c2 == null)
    //     {
    //         return "does not exist";
    //     }
    //     int count1 = c1.countTotalArticles();
    //     int count2 = c2.countTotalArticles();
    //     if(count1 > count2) return "c1";
    //     else if(count2 > count1) return "c2";
    //     else return "both";
    // }   make into interface


    public void cloneAndAddCommittee(String name) throws CloneNotSupportedException
    {
        committee c1 = getCommittee(name);
        committee c2 = c1.clone();
        addCommittee(c2);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<lecturer> getLecturers() {
        return lecturers;
    }

    public void setLecturers(Set<lecturer> lecturers) {
        this.lecturers = lecturers;
    }

    public Set<department> getDepartments() {
        return departments;
    }

    public void setDepartments(Set<department> departments) {
        this.departments = departments;
    }

    public Set<committee> getCommittees() {
        return committees;
    }

    public void setCommittees(Set<committee> committees) {
        this.committees = committees;
    }


    @Override
    public String toString() {
        return "college{" +
                "name='" + name + '\'' +
                ", lecturers=" + lecturers +
                ", departments=" + departments +
                ", committees=" + committees +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        college college = (college) o;
        return Objects.equals(name, college.name) && Objects.deepEquals(lecturers, college.lecturers) && Objects.deepEquals(departments, college.departments) && Objects.deepEquals(committees, college.committees);
    }

    @Override
    public String compareCommitteesByArticles(String name1, String name2) {
        committee c1 = getCommittee(name1);
        committee c2 = getCommittee(name2);
        if(c1 == null|| c2 == null)
        {
            return "does not exist";
        }
        int count1 = c1.countTotalArticles();
        int count2 = c2.countTotalArticles();
        if(count1 > count2) return "c1";
        else if(count2 > count1) return "c2";
        else return "both";
    }

    @Override
    public String comperCommitteessByMember(String name1, String name2)
     {
         committee c1 = getCommittee(name1);
         committee c2 = getCommittee(name2);
         if(c1 == null|| c2 == null)
         {
             return "does not exist";
         }
         else {
             int compare = (c1).compareBySize(c2);
             if (compare > 0) return "c1";
             else if (compare < 0) return "c2";
             else return "both";
         }
     }

     @Override
     public String comperLecturersByArticales(String name1, String name2) {
         if (Exist(name1, "lecturer name") || Exist(name2, "lecturer name")) {
             return "does not exist";
         }
         lecturer p1 = getLecturer(name1);
         lecturer p2 = getLecturer(name2);
         if (!(p1 instanceof doctor) || !(p2 instanceof doctor)) {
             return "wrong type";
         } else {
             int compare = ((doctor) p1).compareTo((doctor) p2);
             if (compare > 0) return "p1";
             else if (compare < 0) return "p2";
             else return "both";
         }
     }

     @Override
     public float SalaryDep(String name)
     {
         for(department dep : departments)
         {
             if(dep.getName().equals(name))
             {
                 return dep.Salary();
             }
         }
         return 0;
     }

     @Override
     public float Salary()
     {
         if(this.lecturers.size() == 0) {
             return 0;
         }
         else {
             float total = 0;
             for (lecturer lec: lecturers) {
                 total += lec.getSalary();
             }
             return total / this.lecturers.size();
         }
     }

     public void updates(committee c)
     {
         for(Observer obs: updates)
         {
             obs.MyUpdate(c);
         }
     }
}
