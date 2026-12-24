
package Adi_Harel_and_Idan_Izmailov;
import java.util.Collection;
import java.util.Comparator;


public class compareByNameReverseCommittee implements Comparator<committee>{

    @Override
    public int compare(committee o1, committee o2){
        return o2.getName().compareTo(o1.getName());
    }
}