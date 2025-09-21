import java.util.Scanner;
class MinMax {
public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.print("Enter number of elements");
int n = scan.nextInt();
int arr[] = new int[n];
System.out.println("Enter no");
for (int i = 0; i < n; i++) {
arr[i] = scan.nextInt();
}
int max=arr[0];
int min=arr[0];
for (int i = 1; i < n; i++){
if (arr[i] < min) {
min = arr[i];
}
if (arr[i] > max) {
max = arr[i];
}
}
System.out.println("Min" + min);
System.out.println("Max" + max);
System.out.print("\nSIYA YADAV 24CSU202");
}
}