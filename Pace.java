public class Pace {
    public static void main(String[] args) {
    /*   
        double miles = 6.2;
        int totalMin = 50;
        double paceNet = totalMin / miles;
        double wholeMin = (int) (totalMin / miles);
        double remainder = ((paceNet % wholeMin) * 60);
        System.out.println("Pace: " + (int) wholeMin + ":" + (int) remainder + " minutes per mile");
    */
    
        double miles = 6.2;
        int totalMin = 50;
        int paceNet = (int) (totalMin * 60 / miles);
        int minutes = (int)(paceNet / 60);
        int seconds = paceNet % 60;
        System.out.println(paceNet);
        System.out.println(String.format("Pace: %d:%02d per mile", minutes, seconds));
}}
