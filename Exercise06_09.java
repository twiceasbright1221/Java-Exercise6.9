public class Exercise06_09 {
    public static void main(String[] args) {
    //Printing for the base of the graph
        System.out.println("Feet        Meters      /    Meters       Feet");
        System.out.println("-----------------------------------------------");
        //creating instances or "i" up to 10 instances
        for (int i = 1; i <= 10; i++) {
        //doubles feet by 1 each instance till 10
            double feet = i * 1.0;
        //double meters by 5 each instance
            double meters = i * 5.0;
            
            double feetToMeters = footToMeter(feet);
            double metersToFeet = meterToFoot(meters);
        //formating to try and keep the colums in order
             System.out.println(feet + "        " + feetToMeters + "    /    " + meters + "        " + metersToFeet);
        }
    }
    //code from the book for calculations
    public static double footToMeter(double foot) {
        return 0.305 * foot;
    }

    public static double meterToFoot(double meter) {
        return 3.279 * meter;
    }
}