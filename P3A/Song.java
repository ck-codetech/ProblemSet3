package P3A;

public class Song
{
    private String title;
    private String artist;
    private double cost;
    private int lengthInSecs;
    int min = 0;
    int leftover = 0;
   
    public Song(){
        title =" ";
        artist = " ";
        cost = 0;
        lengthInSecs = 0;
    }
   
    public Song(String initTitle, String initArtist, double initCost, int initLengthInSecs){
        title = initTitle;
        artist = initArtist;
        cost = initCost;
        lengthInSecs= initLengthInSecs;
    }
   
    public String convertToMinSec(){
        int sec = lengthInSecs % 60;
        int min = lengthInSecs / 60;
       
        String convertToMinSec = " The song length is " + min + " minutes, and " + sec + " seconds";
       
        return convertToMinSec;
    }
   
    public void setlengthInSecs(int setLengthInSecs){
        lengthInSecs = setLengthInSecs;
    }
   
    public int getLengthInSecs(){
        return lengthInSecs;
    }
   
    public String toString(){
        return "title:" + title + ", artist: " + artist + ", cost: " + cost + ",length in seconds: " + lengthInSecs + convertToMinSec();
    }
   
   
}