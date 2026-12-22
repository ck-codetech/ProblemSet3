package P3B;
public class Clock {
    private int hour;
    private int minute; 
    private int second;
    private int totalSec;
    public Clock(){
        hour = 0;
        minute = 0;
        second = 0;
        totalSec = 0;
    }
    
    public Clock(int inithour, int initminute, int initsecond){
        hour = inithour;
        minute = initminute;
        second = initsecond;
        totalSec = totalSeconds();
    }
    
    public void sethour(int setHour){
        hour = setHour;
    }
    
    public void setminute(int setminute){
        minute = setminute;
    }
    
    public void setsecond(int setsecond){
        second = setsecond;
    }
    
    public void convertDaylightSaving(int hourChange) {
        if (hourChange == 1) {
            hour = hour + 1;
            
        } else if (hourChange == -1) {
            hour = hour - 1;
        }
        totalSeconds();
    }
    
    
    
    public int gethour(){
        return hour;
    }
    
    public int getminute(){
        return minute;
    }
    
    public int getsecond(){
        return second;
    }
    
    
    public int totalSeconds(){
        totalSec = hour * 60 * 60 + minute * 60 + second;
        return totalSec;
    }
    
    public String toString(){
        totalSeconds();

        return "Time in hours " + hour + ":" + minute + ":" + second + " Time in seconds: " + totalSec;
    }
}