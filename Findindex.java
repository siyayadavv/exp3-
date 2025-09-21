import java.util.Scanner;

public class Findindex {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
System.out.print("Enter the size of the array: ");
int n = scanner.nextInt();
int[] array = new int[n];
System.out.println("Enter " + n + " elements:");
for (int i = 0; i < n; i++) {
array[i] = scanner.nextInt();
}
System.out.print("Enter the number to search: ");
int target = scanner.nextInt();
System.out.print("Array elements: ");
for (int i = 0; i < n; i++) {
System.out.print(array[i] + " ");
}
System.out.println();
int index = -1;
for (int i = 0; i < n; i++) {
if (array[i] == target) {
index = i;
break;
}
}
System.out.println("Index of the number: " + index);
scanner.close();
}
}
