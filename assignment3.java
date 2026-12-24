
package Adi_Harel_and_Idan_Izmailov;

import java.io.*;
import java.util.*;
import java.util.Scanner;

public class assignment3
{

    public static void main(String[] args) throws NameException, CloneNotSupportedException, EmptyException, HasDepartmentException, PositiveException, WrongTypeException, IOException, ClassNotFoundException {
        // Adi Harel and Idan Izmailov
        Scanner reader = new Scanner(System.in);
        college College1 = loadCollege(reader);

        System.out.println("Welcome to " + College1.getName() + " college. please select a function:");

        String text_to_print = "0 - exit\n" +
                "1 - add lecturer\n" +
                "2 - add committee\n" +
                "3 - add lecturer to committee\n" +
                "4 - set head committee\n" +
                "5 - remove from committee\n" +
                "6 - add department\n" +
                "7 - average salary\n" +
                "8 - average salary for specific department\n" +
                "9 - information about lecturers\n" +
                "10 - information about committees\n" +
                "11 - add lecturer to department\n" +
                "12 - compare doctor/professor by amount of articles\n" +
                "13 - compare committees by number of members\n" +
                "14 - compare committees by total articles published\n" +
                "15 - clone a committee";
        System.out.println(text_to_print);
        int choice = reader.nextInt();
        reader.nextLine(); // to avoid problems
        while (choice != 0)
        {
            switch(choice) {
                case 1:
                    option1(reader, College1);
                    break;

                case 2:
                    option2(reader, College1);
                    break;

                case 3:
                    option3(reader, College1);
                    break;

                case 4:
                    option4(reader, College1);
                    break;

                case 5:
                    option5(reader, College1);
                    break;

                case 6:
                    option6(reader, College1);
                    break;

                case 7:
                    option7(College1);
                    break;

                case 8:
                    option8(reader, College1);
                    break;

                case 9:
                    option9(reader, College1);
                    break;

                case 10:
                    option10(reader, College1);
                    break;

                case 11:
                    option11(reader, College1);
                    break;

                case 12:
                    option12(reader, College1);
                    break;

                case 13:
                    option13(reader, College1);
                    break;

                case 14:
                    option14(reader, College1);
                    break;

                case 15:
                    option15(reader, College1);
                    break;

                default:
                    defult();
                    break;

            }
            System.out.println(text_to_print);
            choice = reader.nextInt();
            reader.nextLine(); // to avoid problems
        }

        // Case 0 //
        saveCollege(College1);
        reader.close();
    }

    public static String getInformation(Scanner reader, String type)
    {
        System.out.println("Please enter a " + type + " :");
        String name = reader.nextLine();
        return name;
    }

    public static float getInfo(Scanner reader, String type)
    {
        System.out.println("Please enter a " + type + " :");
        float name = reader.nextInt();
        return name;
    }

    public static int getInfoInt(Scanner reader, String type)
    {
        System.out.println("Please enter a " + type + " :");
        int name = reader.nextInt();
        return name;
    }

    public static void checkHiLevelDegree(lecturer p) throws WrongTypeException
    {
        if(p.getDegree_type() == DegreeType.FIRST | p.getDegree_type() == DegreeType.SECOND)
            throw new WrongTypeException("Head committee has to be doctor or professor");
    }

    // public static void checkIfNameExist(String name, college c, String type) throws NameException
    // {
    //     if(c.Exist(name, type) == 1)
    //         throw new NameException("Name " + type + " already exist");
    // }

    public static void checkCorrect(String name, String type) throws EmptyException
    {
        if (name.equals(""))
            throw new EmptyException("this input for " + type + " is empty");
    }

    public static void check_degree(DegreeType degreetype) throws EmptyException {
        if (degreetype == null)
            throw new EmptyException("this input is null");
    }

    public static void check_salary(float salary) throws PositiveException
    {
        if (salary <= 0)
            throw  new PositiveException("the input for salary has to be positive");
    }

    public static Set<String> createArticles(Scanner reader) throws PositiveException
    {
        System.out.println("Please enter the amount of articles you have:");
        int len = reader.nextInt();
        reader.nextLine();
        if(len<0) throw new PositiveException("the length of the array must be positive");
        Set<String> arr = new HashSet<String>();
        for (int i =0 ; i<len; i++)
        {
            System.out.println("Please enter the article name:");
            String title = reader.nextLine();
            arr.add(title);
        }
        return arr;
    }

    public static void option1(Scanner reader, college College1) throws EmptyException,NameException,PositiveException
    {
        String name = getInformation(reader, "lecturer name");
        checkCorrect(name, "name");
        //remove checkIfNameExist(name, College1, "lecturer name");

        String id = getInformation(reader, "id");
        checkCorrect(id, "id");

        String degree_type = getInformation(reader, "degree type: FIRST,SECOND,DOCTOR,PROFESSOR");//write the options
        DegreeType degreetype = DegreeType.fromString(degree_type);
        check_degree(degreetype);

        String degree_name = getInformation(reader, "degree name");
        checkCorrect(degree_name,"degree name");

        float salary = getInfo(reader, "salary");
        check_salary(salary);
        if(degreetype == DegreeType.PROFESSOR)
        {
            Set<String> arrArticles = createArticles(reader);
            System.out.println("Please enter the institute name:");
            String institute = reader.nextLine();
            lecturer p1 = new professor(name, id, degreetype, degree_name, salary, arrArticles, institute);
            College1.addLecturer(p1);
        }
        else if(degreetype == DegreeType.DOCTOR)
        {
            Set<String> arrArticles = createArticles(reader);
            lecturer p1 = new doctor(name, id, degreetype, degree_name, salary, arrArticles);
            College1.addLecturer(p1);
        }
        else {
            lecturer p1 = new lecturer(name, id, degreetype, degree_name, salary) {
                @Override
                public int compareTo(doctor other) {
                    return 0;
                }
            };
            College1.addLecturer(p1);
        }
    }

    public static void option2(Scanner reader, college College1) throws NameException, WrongTypeException, EmptyException {
        String name = getInformation(reader, "committee name");
        //checkIfNameExist(name, College1, "committee name");

        String degree_type = getInformation(reader, "degree type: FIRST,SECOND,DOCTOR,PROFESSOR");//write the options
        DegreeType degreetype = DegreeType.fromString(degree_type);
        check_degree(degreetype);

        String name_head_committee = getInformation(reader, "head committee name");
        lecturer p = College1.getLecturer(name_head_committee);
        checkHiLevelDegree(p);
        committee c1 = new committee(name, p, degreetype);
        College1.addCommittee(c1);
    }

    public static void option3(Scanner reader, college College1) throws NameException, WrongTypeException
    {
        String name_committee = getInformation(reader, "committee name");
        if(College1.Exist(name_committee, "committee name")) {
            throw new NameException("Name committee does not exist");
        }
        else {
            String name = getInformation(reader, "lecturer name");
            if (College1.Exist(name, "lecturer name")) {
                throw new NameException("Name lecturer does not exist");
            }
            lecturer p = College1.getLecturer(name);
            College1.setCommittee_lecturer_lst(name_committee, p);
        }
    }

    public static void option4(Scanner reader, college College1) throws NameException,WrongTypeException
    {
        String name_committee = getInformation(reader, "committee name");
        if(College1.Exist(name_committee, "committee name")) {
            throw new NameException("Name committee does not exist");
        }
        else {
            String name_head_committee = getInformation(reader, "head committee name");
            if (!College1.Exist(name_head_committee, "lecturer name")) {
                lecturer p = College1.getLecturer(name_head_committee);
                checkHiLevelDegree(p);
                College1.setHead_committee(name_committee, p);
            }
            else throw new NameException("Name lecturer does not exist");
        }
    }

    public static void option5(Scanner reader, college College1) throws NameException
    {
        String name_committee = getInformation(reader, "committee name");
        if(College1.Exist(name_committee, "committee name")) {
            throw new NameException("Name committee does not exist");
        }
        else {
            String name = getInformation(reader, "lecturer name");
            if (!College1.Exist(name, "lecturer name")) {
                lecturer p = College1.getLecturer(name);
                College1.removeLecturer_from_committee(name_committee, p);
            }
            else throw new NameException("Name lecturer does not exist");
        }
    }

    public static void option6(Scanner reader, college College1) throws NameException
    {
        String name = getInformation(reader, "department name");
        //checkIfNameExist(name, College1, "department name");
        int counter = getInfoInt(reader, "number of students in the department");
        department d1 = new department(name, counter);
        College1.addDepartment(d1);
    }

    public static void option7(college College1)
    {
        System.out.println("The average salary is: " + College1.Salary());
    }

    public static void option8(Scanner reader, college College1) throws NameException
    {
        String name = getInformation(reader, "department name");
        if(College1.Exist(name, "department name")) {
            throw new NameException("Name lecturer does not exist");
        }
        else
            System.out.println("The average salary in this department is: " + College1.SalaryDep(name));
    }

    public static void option9(Scanner reader, college College1) throws NameException
    {
        System.out.println("Choose how do you like to print:\n 1. By Name\n 2. By Name but reversed\n 3. Not sorted\n");
        int choice = reader.nextInt();
        SortType Choice = SortType.fromString(choice);
        System.out.println(College1.toString_lecturer(Choice));
    }

    public static void option10(Scanner reader, college College1) throws NameException
    {
        System.out.println("Choose how do you like to print:\n 1. By Name\n 2. By Name but reversed\n 3. Not sorted\n");
        int choice = reader.nextInt();
        SortType Choice = SortType.fromString(choice);
        System.out.println(College1.toString_committee(Choice));
    }

    public static void option11(Scanner reader, college College1) throws NameException, HasDepartmentException
    {
        String name = getInformation(reader, "department name");
        if(College1.Exist(name, "department name"))
            throw new NameException("Name department does not exist");
        else
        {
            String name_prof = getInformation(reader, "lecturer name");
            if(College1.Exist(name_prof, "lecturer name"))
                throw new NameException("Name lecturer does not exist");
            else{
                lecturer p = College1.getLecturer(name_prof);
                if(p.getDepartment() == null) {
                    College1.addLecturer_to_department(name, p);
                }
                else throw new HasDepartmentException("This lecturer is already in a department");
            }
        }
    }

    public static void option12(Scanner reader, college College1) throws NameException,WrongTypeException
    {
        String name_prof1 = getInformation(reader, "lecturer name");
        String name_prof2 = getInformation(reader, "lecturer name");
        String answer = College1.comperLecturersByArticales(name_prof1,name_prof2);
        if(answer.equals("does not exist"))
        {
            throw new NameException("This lecturer name does not exist");
        }
        else if(answer.equals("wrong type")) throw new WrongTypeException("one or more is not doctor or professor");
        else if(answer.equals("p1")) System.out.println(name_prof1 + " has more articles than " + name_prof2);
        else if(answer.equals("p2")) System.out.println(name_prof2 + " has more articles than " + name_prof1);
        else System.out.println(name_prof1 + " and " + name_prof2 + " has the same amount of articles");
    }

    public static void option13(Scanner reader, college College1) throws NameException
    {
        String name_comm1 = getInformation(reader, "committee name");
        String name_comm2 = getInformation(reader, "committee name");
        String answer = College1.comperCommitteessByMember(name_comm1,name_comm2);
        if(answer.equals("does not exist"))
            throw new NameException("This committee name doe not exist");
        else if(answer.equals("c1")) System.out.println(name_comm1 + " has more members than " + name_comm2);
        else if(answer.equals("c2")) System.out.println(name_comm2 + " has more members than " + name_comm1);
        else System.out.println(name_comm1 + " and " + name_comm2 + " has the same amount of members");
    }

    public static void option14(Scanner reader, college College1) throws NameException
    {
        String name_comm1 = getInformation(reader, "committee name");
        String name_comm2 = getInformation(reader, "committee name");
        String answer = College1.compareCommitteesByArticles(name_comm1,name_comm2);
        if(answer.equals("does not exist"))
            throw new NameException("This committee name does not exist");
        else if(answer.equals("c1")) System.out.println(name_comm1 + " has more articles than " + name_comm2);
        else if(answer.equals("c2")) System.out.println(name_comm2 + " has more articles than " + name_comm1);
        else System.out.println(name_comm1 + " and " + name_comm2 + " has the same amount of articles");
    }

    public static void option15(Scanner reader, college College1) throws NameException, CloneNotSupportedException
    {
        String name_comm = getInformation(reader, "committee name");
        if(College1.Exist(name_comm, "committee name"))
            throw new NameException("This committee name doe not exist");
        College1.cloneAndAddCommittee(name_comm);
    }

    public static void defult()
    {
        System.out.println("This function does not exist, try again");
    }

    public static college loadCollege(Scanner reader) throws IOException, ClassNotFoundException {

        String college_name = getInformation(reader, "college name");
        String fileName = college_name + ".bin";

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))){
            return (college) ois.readObject();
        }
        catch (FileNotFoundException e){
            System.out.println("No existing data file. Starting fresh.");
            return new college(college_name);
        }
    }

    public static void saveCollege(college college){

        String fileName = college.getName() + ".bin";

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))){
            oos.writeObject(college);
            System.out.println("data saved successfully");
        }
        catch (IOException e){
            System.err.println("failed to save data: " + e.getMessage());
        }

    }
}