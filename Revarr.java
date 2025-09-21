import java.util.Scanner;
class Revarr{
public static void main(String[] args){
Scanner scan=new Scanner(System.in);
System.out.print("Enter number of elements");
int n=scan.nextInt();
int[] arr=new int[n];
System.out.println("Enter numbers:");
for(int i=0;i<n;i++){
arr[i]=scan.nextInt();
}
int[] rev=new int[n];
for(int i=0;i<n;i++){
rev[i]=arr[n-1-i];
}
for(int i=0;i<n;i++){
System.out.print(rev[i]+" ");
}
System.out.print("\nSIYA YADAV 24CSU202");
}
}
