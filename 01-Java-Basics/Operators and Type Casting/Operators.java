public class Operators{
    public static void main (String[] args){
        int seconds = 4000;
        
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int sec = seconds % 60;
        System.out.println(seconds + " seconds = " + hours + " hr " + minutes + " min " + sec + " sec");
        
        int score1 = 85;
        int score2 = 90;
        int score3 = 78;
        
        double average = (double)(score1 + score2 + score3) / 3;
        System.out.println("Average of 85, 90, 78 = " + average);
        
        boolean isEven = seconds % 2 == 0;
        System.out.println("Is 4000 even? " + isEven);
    }
}