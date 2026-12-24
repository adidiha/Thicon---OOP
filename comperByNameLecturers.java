
package Adi_Harel_and_Idan_Izmailov;
import java.util.Comparator;

public class comperByNameLecturers implements Comparator<lecturer> {

    @Override
    public int compare(lecturer o1, lecturer o2){
        return o1.getName().compareTo(o2.getName());
    }
}
