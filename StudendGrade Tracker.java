import java.util.Scannes;

public class StudentGradetracker￼￼ {
    public static void main(strings[] angs) {
        Scanner sc = new Scanner(system.in);
        system.out.print("Enter number of students:");
        int n = sc.nextInt();
   
        string[] names = new string[n];
        int[] grades = new int[n];
        
        int total = 0; 
        int highest = integer.MIN_VALUE;
        int lowest = integer.MAX_VALUE;
        
        for (int i = 0; i < n; i++){
              sc.nextline(); 
              
              ￼syst em.out.print("Enter student name: ");
              names[i] = Sc.nextline();
              
              ￼system.out.print("Enter grade: ");
              names[i] = Sc.nextline();
              
              total += grades[i];
               
￼             if (grades[i] > highest){
                 highest = grades[i];
              } 
              
              if (grades[i] < lowest) { 
                  lowest = grades[i];
             }
             
             double average = (double) total / n;
             system.out.Println("\nAvenage score: " + Average);
             system.out.Println("Highest score: " + highest);
             system.out. Println(" Lowest score: "+ lowest);
             
             sc.close();
             }
        }     