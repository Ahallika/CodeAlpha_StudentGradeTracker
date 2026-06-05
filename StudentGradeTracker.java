import java.util.*;
public class StudentGradeTracker{
    public static void grades(int[] marks)
        {
            for(int i=0;i<marks.length;i++)
        {
            if(marks[i]>=40)
            {
                System.out.println("A");
            }
            else if(marks[i]>=30 && marks[i]<40)
            {
                System.out.println("B");
            }
            else if(marks[i]>=20 && marks[i]<30)
            {
                System.out.println("C");
            }
            else
            {
                System.out.println("F");
            }
        }
        
        }
    public static void report(int[] marks,String[] name,int highest,int lowest)
    {
        for(int i=0;i<marks.length;i++)
        {
            System.out.println(name[i]);
            System.out.println(marks[i]);
            if(marks[i]>highest)
            {
                highest=marks[i];
            }
            
        }
        for(int i=0;i<marks.length;i++)
        {
            if(marks[i]<lowest)
            {
                lowest=marks[i];
            }

        }
        
        System.out.println("Highest marks:"+highest);
        System.out.println("lowest marks:"+lowest);

    }
    
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of students:");
        int n=sc.nextInt();         //number of students;
        int marks[]=new int[n];     //marks in array;
        String name[]=new String[n];        //students names in array
        int sum=0;
        System.out.println("Enter name and their marks(out of 50):");
        for(int i=0;i<n;i++)
        {
            name[i]=sc.next();
            marks[i]=sc.nextInt();
            sum+=marks[i];

        }
        float avg=sum/n;
        System.out.println("Average marks:"+avg);
        int highest=marks[0];
        int lowest=marks[0];
        System.out.println("Students Report:");
        report(marks,name,highest,lowest);
        System.out.println("Grading System for all students(Grades):");
        grades(marks);
        

    }
}