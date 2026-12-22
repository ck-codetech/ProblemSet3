package P3C;

public class StudentDriver{
    public static void main(String[] args){
        double[] grade = new double[5];
        grade[0] = (int)((Math.random() * 4.0000001) * 100) / (double)100;
        grade[1] = (int)((Math.random() * 4.0000001) * 100) / (double)100;
        grade[2] = (int)((Math.random() * 4.0000001) * 100) / (double)100;
        grade[3] = (int)((Math.random() * 4.0000001) * 100) / (double)100;
        grade[4] = (int)((Math.random() * 4.0000001) * 100) / (double)100;
        
        Student random = new Student();
        Student senior = new Student("Mickey", "mouse", grade);
            
        System.out.println(senior);
        
    }
}
