import java.util.*;

public class StudentManager {
    static ArrayList<Student> studentList= new ArrayList<>();
    static HashMap<Integer,Student> studentMap= new HashMap<>();
    static Stack<Student> undoStack = new Stack<>();
    static Queue<Student> requestQueue=new LinkedList<>();
    static  LinkedList<String> activityLog=new LinkedList<>();

    static Scanner sc=new Scanner(System.in);

    public static void main(String[] args){
        int choice;
        do {
            System.out.println("/n==== Student Record Manager ====");
            System.out.println("1. Add Students");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Students");
            System.out.println("5. Undo Delete");
            System.out.println("6. Add admission Request ");
            System.out.println("7. Process Request ");
            System.out.println("8. View Activity Log");
            System.out.println("9. Exit");
            System.out.print("Enter choice : ");

            choice=sc.nextInt();

            switch (choice){
                case 1 -> addStudent();
                case 2 -> viewStudent();
                case 3 -> searchStudent();
                case 4 -> deleteStudent();
                case 5 -> undoDelete();
                case 6 -> addRequest();
                case 7 -> processRequest();
                case 8 -> viewLog();
                case 9 -> System.out.println("Program Ended");

                default -> System.out.println("Invalid Choice");
            }
        }while (choice!=9);

    }
    static void addStudent(){
        System.out.print("Roll No : ");
        int roll=sc.nextInt();
        sc.nextLine();

        if (studentMap.containsKey(roll)){
            System.out.println("Student is already exist! ");
            return;
        }
        System.out.print("Name : ");
        String name=sc.nextLine();
        System.out.print("Marks: ");
        double marks = sc.nextDouble();

        Student s =new Student(roll,name,marks);
        studentList.add(s);
        studentMap.put(roll,s);
        activityLog.add("Added Student: "+ roll);

        System.out.println("Student Added Successfully");
    }
    static void viewStudent(){
        if (studentList.isEmpty()){
            System.out.println("No Record Found");
            return;
        }
        System.out.println("Roll | Name | Marks");
        for (Student s : studentList){
            System.out.println(s);
        }

    }
    static void searchStudent(){
        System.out.println("Enter Roll No: ");
        int roll =sc.nextInt();

        Student s =studentMap.get(roll);
        if (s!=null){
            System.out.println("Found :"+ s);
        }else {
            System.out.println("student not Found");
        }
    }static void deleteStudent() {
        System.out.print("Enter Roll No to Delete: ");
        int roll = sc.nextInt();

        Student s = studentMap.remove(roll);
        if (s != null) {
            studentList.remove(s);
            undoStack.push(s);
            activityLog.add("Deleted Student: " + roll);
            System.out.println("Student Deleted");
        } else {
            System.out.println("Student Not Found");
        }
    }

    /* Undo Delete */
    static void undoDelete() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to Undo");
            return;
        }
        Student s = undoStack.pop();
        studentList.add(s);
        studentMap.put(s.rollNo, s);
        activityLog.add("Undo Delete: " + s.rollNo);
        System.out.println("Undo Successful");
    }

    /* Add Admission Request */
    static void addRequest() {
        System.out.print("Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Marks: ");
        double marks = sc.nextDouble();

        requestQueue.add(new Student(roll, name, marks));
        activityLog.add("Added Admission Request: " + roll);
        System.out.println("Request Added");
    }

    /* Process Request */
    static void processRequest() {
        if (requestQueue.isEmpty()) {
            System.out.println("No Pending Requests");
            return;
        }
        Student s = requestQueue.poll();
        studentList.add(s);
        studentMap.put(s.rollNo, s);
        activityLog.add("Processed Request: " + s.rollNo);
        System.out.println("Request Approved: " + s);
    }

    /* View Activity Log */
    static void viewLog() {
        if (activityLog.isEmpty()) {
            System.out.println("No Activity Found");
            return;
        }
        for (String log : activityLog) {
            System.out.println(log);
        }
}
}
