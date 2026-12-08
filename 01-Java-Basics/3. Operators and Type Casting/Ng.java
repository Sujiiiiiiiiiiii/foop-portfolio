public class Ng{
    public static void main(String [] args){
        int totalSeconds = 4000;
        int hours = totalSeconds / 3600;
        int remainingHours = totalSeconds % 3600;
        int minutes = remainingHours / 60;
        int seconds = remainingHours % 60;
        
        int a = 85;
        int b = 90;
        int c = 78;
        
        int total = a + b + c;
        
        double avg = (double) total/3;
        
        System.out.println(totalSeconds + " seconds" + " = " + hours + " hr " + minutes + " min " + seconds + " sec");
        System.out.println("Average of " + a + ", " + b + ", " + c + " = " + avg);
        
        int num = 4000;
        System.out.println("Is 4000 even? " + (num % 2 == 0));
    }
}

