import java.util.Scanner;
class Evenoddinarr {
public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.print("Enter number of elements");
int n = scan.nextInt();
int i;
int[] arr = new int[n];
System.out.println("Enter element");
for (i = 0; i < n; i++) {
arr[i] = scan.nextInt();
}
int even = 0, odd = 0;
for (i = 0; i < n; i++) {
if (arr[i] % 2 == 0){
even++;
}
else {
odd++;
}
}
int[] evenarr = new int[even];
int[] oddarr = new int[odd];
int e = 0, o = 0;
for (i = 0; i < n; i++) {
if (arr[i] % 2 == 0) {
evenarr[e++] = arr[i];
}
else{
oddarr[o++] = arr[i];
}
}
System.out.print("even array ");
for (i = 0; i < evenarr.length; i++) {
System.out.print(evenarr[i]);
if (i < evenarr.length - 1){
System.out.print(",");
}
}
System.out.print("\nlength " + evenarr.length);
System.out.print("\nodd array ");
for (i = 0; i < oddarr.length; i++) {
System.out.print(oddarr[i]);
if (i < oddarr.length - 1) {
System.out.print(",");
}
}
System.out.print("\nlength " + oddarr.length);
System.out.print("\nSIYA YADAV 24CSU202");
}
}
