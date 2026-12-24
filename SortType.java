
package Adi_Harel_and_Idan_Izmailov;

public enum SortType {
    notSorted, byName, byNameReverse;

    public static SortType fromString(int s)
    {
        switch(s)
        {
            case 1:
                return byName;

            case 2:
                return byNameReverse;

            case 3:

            default:
                return notSorted;
        }
    }
}
