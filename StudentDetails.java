import java.util.Scanner;
class Student{
String USN;
String Name;
String Branch;
String Phone;
}

public class StudentDetails{
public static void main(String[]args){
Scanner sc = new Scanner(System.in);

System.out.println("enter the number of Students:");
int N = sc.nextInt();

Student[]S = new Student[N];
for(int i=0;i<N;i++){
S[i] = new Student();

System.out.println("\n enter the deatils of Student"+(i+1));

System.out.println("enter USN:");
S[i].USN = sc.next();

System.out.println("enter Name:");
S[i].Name = sc.next();

System.out.println("enter Branch:");
S[i].Branch  = sc.next();

System.out.println("enter Phone:");
S[i].Phone = sc.next();
}

System.out.println("\n-----------STUDENT DETAILS----------");
System.out.printf("%-15s %-15s %-15s %-15s%n",
 "USM","Name","Branch","Phone");

for(int i=0; i<N; i++) {
 System.out.printf("%-15s %-15s %-15s %-15s%n",
  S[i].USN, S[i].Name,
  S[i].Branch, S[i].Phone);
 }
 sc.close();
 }
}

