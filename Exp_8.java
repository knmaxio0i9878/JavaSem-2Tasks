import java.util.Scanner;

class Exp_8{
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter Number of Students: ");
	int numStudents = sc.nextInt();
	int presentCount = 0;
        int absentCount = 0;

	boolean[] attendance = new boolean[numStudents];
	
	System.out.print("Enter attendance (true/false) for each student: ");
        for (int i = 0; i < numStudents; i++) {
            attendance[i] = sc.nextBoolean();
	if (attendance[i] == true) {
                presentCount++;
            } else {
                absentCount++;
            }
        
        }
	
	
  System.out.println("Present Students: " + presentCount);
        System.out.println("Absent Students: " + absentCount);

        sc.close();
            
}
}