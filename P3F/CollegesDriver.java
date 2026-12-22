package P3F;

public class CollegesDriver {
    public static void main(String[] args) {
        String[] colleges = new String[3];
        colleges[0] = new String("UCLA");
        colleges[1] = new String("USC");
        colleges[2] = new String("UC Berkeley");
        
        System.out.println(colleges[0].compareTo(colleges[1]));
    }
}