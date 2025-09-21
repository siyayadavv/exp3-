import java.util.Scanner;
class Suminarr{
public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.print("Enter number of elements");
int n = scan.nextInt();
int i;
int[] arr = new int[n];
System.out.println("Enter numbers:");
for (i = 0; i < n; i++) {
arr[i] = scan.nextInt();
}
int sum=0;
for(i=0;i<n;i++){
sum+=arr[i];
}
int suma=0;
System.out.print("sum of all is"+sum);
for(i=0;i<n;i+=2){
suma+=arr[i];}
System.out.print("\nsum of alternate is"+suma);
System.out.print("\nSIYA YADAV 24CSU202");
}
}