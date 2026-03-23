public class code99 {
    public static void main(String[] args) {
        student s1=new student("nitin");
        System.err.println(s1.name);
        
        
    }
    
}
class student{
    String name;
    int roll;
    student(String name){
        this.name=name;
        //System.out.println();
    }
}
