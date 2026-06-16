import java.util.Scanner;

public class StudentsGradeTracker {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] names = new String[n];
        int [] marks = new int[n];

        int sum=0;
        int highestMarks = Integer.MIN_VALUE;
        int lowestMarks = Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            System.out.print("Enter the name of student " + (i+1) + ": ");
            names[i] = sc.nextLine();
            System.out.print("Enter the marks of student " + (i+1) + ": ");
            marks[i] = sc.nextInt();
            sc.nextLine();

            sum += marks[i];
            if(marks[i] > highestMarks){
                highestMarks = marks[i];
            }
            if(marks[i] < lowestMarks){
                lowestMarks = marks[i];
            }
        }
        double average = (double) sum / n;
        System.out.println("");
        System.out.printf("%-15s %-10s\n", "Name", "Marks");
        for(int i=0; i<n; i++){ 
            System.out.printf("%-15s %-10d\n", names[i], marks[i]);
        }
        System.out.println("");
        System.out.println("Average Marks: " + average);
        System.out.println("Highest Marks: " + highestMarks);
        System.out.println("Lowest Marks: " + lowestMarks);

    }
    
}
