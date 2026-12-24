
package Adi_Harel_and_Idan_Izmailov;
import java.util.*;
import java.util.Objects;

public class professor extends doctor{
    private String institute;

    public professor(String name, String id, DegreeType degree_type, String degree_name, float salary, String institute)
    {
        super(name,id,degree_type,degree_name,salary, new HashSet<String>());
        setInstitute(institute);
    }

    public professor(String name, String id, DegreeType degree_type, String degree_name, float salary, Set<String> arrArticles, String institute)
    {
        super(name,id,degree_type,degree_name,salary,arrArticles);
        setInstitute(institute);
    }

    public String getInstitute() {
        return institute;
    }

    public void setInstitute(String institute) {
        this.institute = institute;
    }

    @Override
    public String toString() {
        return "{" +
                super.toString() +
                ", institute='" + institute + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        professor professor = (professor) o;
        return Objects.equals(institute, professor.institute);
    }

}