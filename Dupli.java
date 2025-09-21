import java.util.Scanner;
class Dupli{
public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.print("Enter number of elements");
int n = scan.nextInt();
int i;
int j;
int[] arr = new int[n];
System.out.println("Enter element");
for (i = 0; i < n; i++) {
arr[i] = scan.nextInt();
}
for (i=0;i<n;i++){
for(j=i+1;j<n;j++){
if(arr[i]==arr[j]){
arr[j]=arr[n-1];
n--;
j--;
}
}
}
System.out.println("Array after removing duplicates: ");
for(i=0;i<n;i++){
System.out.print(arr[i]+" ");

}
System.out.println("\n Siya Yadav 24csu202");
}
}