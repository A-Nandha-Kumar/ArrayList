package ArrayList;

import java.util.*;

class Main{
    public static void main(String [] args){
        Scanner sr = new Scanner(System.in);
        
        ArrayList <Object> arr=new ArrayList<>();
        boolean isExited=false;
        
        while(!isExited){
            System.out.println("1. Add a Student Detail\n2. Display complete list\n3. Display Student Details\n4. Display Specific Student Details \n5. Exit");
            int choice = sr.nextInt();
            sr.nextLine();
            switch(choice){
                case 1:
                    System.out.println("Enter the name");
                    String name = sr.nextLine();
                    System.out.println("Enter the gender");
                    String gender = sr.nextLine();
                    System.out.println("Enter the department");
                    String department = sr.nextLine();
                    arr.add(new College(name, gender, department));
                    break;
                case 2:
                	System.out.println(arr);
                	break;
                case 3:
                    for(Object element : arr){
                        System.out.println(element.toString());
                    }
                    break;
                case 4:
                    System.out.println("Enter the name to find:");
                    String nameToFind = sr.nextLine();
                    List<College> matchedStudents = new ArrayList<>();

                    for (Object obj : arr) {
                        if (obj instanceof College) {
                            College student = (College) obj;
                            if (student.name.equalsIgnoreCase(nameToFind)) {
                                matchedStudents.add(student);
                            }
                        }
                    }

                    if (matchedStudents.isEmpty()) {
                        System.out.println("No student found with the name: " + nameToFind);
                    } else {
                        System.out.println("Matching students:");
                        for (College student : matchedStudents) {
                            System.out.println(student);
                        }
                    }
                    break;
                case 5:
                    isExited=true;
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }

    }
}

class College{
    public String name;
    public String gender;
    public String department;
    
    College(){}
    
    College(String name, String gender, String department){
        this.name = name;
        this.gender = gender;
        this.department = department;
    }
    
    public String toString(){
        return("Name: "+name+" Gender: "+gender+" Department: "+department);
    }
}

