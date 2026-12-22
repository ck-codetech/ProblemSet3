package P3B;
public class clockDriver{
    public static void main(String[] args){
        Clock time1 = new Clock();
        Clock time2 = new Clock(3, 45, 16);
        

       time2.convertDaylightSaving(1);
       time2.setsecond(0);
       time2.totalSeconds(); 
       time2.totalSeconds();
       System.out.print("the time in seconds is: " + time2.totalSeconds() + "The time in hours is: " );
       System.out.println(time2);
       System.out.println(time2.toString());
        
    }
}