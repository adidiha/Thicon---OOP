
package Adi_Harel_and_Idan_Izmailov;
import java.util.Comparator;

public class compareByNameReverseLecturers implements Comparator<lecturer> {

    @Override
    public int compare(lecturer o1, lecturer o2){
        return o2.getName().compareTo(o1.getName());
    }
}
