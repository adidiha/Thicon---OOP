
package Adi_Harel_and_Idan_Izmailov;
import java.io.Serializable;
import java.util.*;
import java.util.Arrays;
import java.util.Objects;

public class committee implements Comparable<committee>, Cloneable, Serializable, Articles, compareBySize
{
    public static final long serialVersionUID = 1l; // serialized number

    private String name;
    private Set<lecturer> lecturers_lst = new HashSet<lecturer> ();
    private lecturer head_lecturer;
    private DegreeType type;

    public committee(String name, lecturer head_lecturer, DegreeType type) throws NameException
    {
        setName(name);
        setHead_lecturer(head_lecturer);
        setType(type);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<lecturer> getLecturers_lst() {
        return lecturers_lst;
    }

    public void setLecturers_lst(Set<lecturer> lecturers_lst) {

        this.lecturers_lst = lecturers_lst;
    }

    public DegreeType getType() {
        return type;
    }

    public void setType(DegreeType type) {
        this.type = type;
    }

    public lecturer getHead_lecturer() {
        return head_lecturer;
    }

    public void setHead_lecturer(lecturer head_lecturer) throws NameException {
        if(this.lecturers_lst != null) {
            if (check(head_lecturer) == -1)
                this.head_lecturer = head_lecturer;
            else throw new NameException("this lecturer is already in committee");
        }
        if(this.lecturers_lst == null)
            this.head_lecturer = head_lecturer;
    }

    @Override
    public String toString() {
        return "committee{" +
                "name='" + name + '\'' +
                ", lecturers_lst=" + lecturers_lst +
                ", head_lecturer=" + head_lecturer +
                ", type=" + type +
                '}';
    }

    public void addLecturer(lecturer p) throws NameException, WrongTypeException
    {
        if(check(p) == -1)
        {
            if(p.getDegree_type() == this.type)
            {
                this.lecturers_lst.add(p);
            }
            else throw new WrongTypeException("this lecturer is not from the same type as needed in the committee");
        }
        else throw new NameException("this lecturer is already in committee");
    }

    public void remove(lecturer p) {
        this.lecturers_lst.remove(p);
    }


    public int check(lecturer p)
    {
        if(this.lecturers_lst != null) {
            for (lecturer lec: lecturers_lst) {
                if (this.lecturers_lst != null && lec == p)
                    return 1;
            }
        }
        return -1;
    }
    // make it into interface
    //  public int compareBySize(committee other)
    //  {
    //      return (int)(this.lecturers_lst.size() - other.lecturers_lst.size());
    //  }
    
    @Override
    public int compareTo(committee other){
        return name.compareTo(other.name);
    }

    // make into interface
    // public int countTotalArticles()
    // {
    //     int count = 0;
    //     for(lecturer lec: lecturers_lst)
    //     {
    //         if(lec instanceof doctor)
    //             count += ((doctor) lec).getCount_articles();
    //     }
    //     return count;
    // }

    public committee clone() throws CloneNotSupportedException
    {
        committee committee_clone = (committee) super.clone();
        committee_clone.setName(this.name + "-new");
        return committee_clone;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        committee committee = (committee) o;
        return Objects.equals(name, committee.name) && Objects.deepEquals(lecturers_lst, committee.lecturers_lst) && Objects.equals(head_lecturer, committee.head_lecturer);
    }

    @Override
     public int countTotalArticles()
     {
         int count = 0;
         for(lecturer lec: lecturers_lst)
         {
             if(lec instanceof doctor)
                 count += ((doctor) lec).getCount_articles();
         }
         return count;
     }

     @Override
     public int compareBySize(committee other)
     {
        return (int)(this.lecturers_lst.size() - other.lecturers_lst.size());
     }
}
