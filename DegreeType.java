
package Adi_Harel_and_Idan_Izmailov;
public enum DegreeType {
    FIRST, SECOND, DOCTOR, PROFESSOR;

    public static DegreeType fromString(String s)
    {
        switch(s.toUpperCase())
        {
            case "PROFESSOR":
                return PROFESSOR;
            case "DOCTOR":
                return DOCTOR;

            case "SECOND":
                return SECOND;

            case "FIRST":
                return FIRST;

            default:
                return null;
        }
    }
}
