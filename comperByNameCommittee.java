
package Adi_Harel_and_Idan_Izmailov;
import java.util.Comparator;


public class comperByNameCommittee implements Comparator<committee>{

@Override
    public int compare(committee o1, committee o2){
        return o1.getName().compareTo(o2.getName());
    }
}