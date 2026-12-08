import java.util.Scanner;

public class Ng{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        System.out.print("Name: ");
        String name = in.nextLine();
        
        System.out.print("Written Work: ");
        double writtenWork = in.nextDouble();
        
        System.out.print("Performance Task: ");
        double perfScore = in.nextDouble();
        
        double partialWrittenWork = writtenWork * 0.20;
        double partialPerfTask = perfScore * 0.50;
        
        double gradeBeforeExam = partialWrittenWork + partialPerfTask;
        
        double examScoreNeeded = (75 - gradeBeforeExam)/ 0.30;
        
        double examScorePerfect = (100 * 0.30) + gradeBeforeExam;
        
        System.out.printf("Name: %s%nWritten Work: %.2f%nPerformance Task: %.2f%nGrade Before Exam: %.2f%nExam Score Needed: %.2f%nHighest Possible Grade: %.2f", name, writtenWork, perfScore, gradeBeforeExam, examScoreNeeded, examScorePerfect);
    }
}