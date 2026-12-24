
package Adi_Harel_and_Idan_Izmailov;
import java.util.*;
import java.util.HashSet;
import java.util.Objects;

public class doctor extends lecturer {
    private Set<String> articles = new HashSet<String>();

    public doctor(String name, String id, DegreeType degree_type, String degree_name, float salary, Set<String> arrArticles)
    {
        super(name,id,degree_type,degree_name,salary);
    }

    public doctor(String name, String id, DegreeType degree_type, String degree_name, float salary, ArrayList<String> articles)
    {
        super(name,id,degree_type,degree_name,salary);
        articles.addAll(articles);
    }

    public Set<String> getArticles() {
        return articles;
    }

    public void setArticles(Set<String> articles) {
        this.articles = articles;
    }

    @Override
    public int compareTo(doctor other)
    {
        return (int)(this.articles.size() - other.articles.size());
    }

    public int getCount_articles()
    {
        return this.articles.size();
    }

    @Override
    public String toString() {
        return "{" +
                super.toString() +
                ", articles=" + articles +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        doctor doctor = (doctor) o;
        return Objects.deepEquals(articles, doctor.articles);
    }

}