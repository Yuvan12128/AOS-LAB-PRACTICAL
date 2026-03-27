import java.util.Scanner;

public class SegmentedMemory {
    public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
int n, nm, p, x = 0, y = 1, t = 300, of;
System.out.print("Enter the memory size: ");
nm = sc.nextInt();
System.out.print("Enter the number of segments: ");
n = sc.nextInt();
int[] s = new int[n]; // Array to store segment sizes
// Input segment sizes
for (int i = 0; i < n; i++) {
System.out.print("Enter the segment size of " + (i + 1) + ": ");
s[i] = sc.nextInt();
x += s[i];
if (x > nm)
{
System.out.println("Memory full! Segment " + (i + 1) + " is not allocated.");
x -= s[i]; // Remove last segment from allocation
s[i] = 0;
// Mark segment as not allocated
}
}
System.out.println("----- OPERATIONS ------");
while (y == 1)
{
    System.out.print("Enter the segment number for operation: ");
p = sc.nextInt();
System.out.print("Enter the offset: ");
of = sc.nextInt();
if (p <= 0 || p > n)
{
System.out.println("Invalid segment number!");
}
else if (s[p - 1] == 0)
{
System.out.println("Segment is not allocated.");
}
else if (of > s[p - 1]) {
System.out.println("Out of range!");
}
else
{
System.out.println("Segment " + p + " has a physical address range from " + t + " to " +
(t + s[p - 1]));
System.out.println("The address of operation is: " + (t + of));
}
System.out.print("Press 1 to continue, 0 to exit: ");
y = sc.nextInt();
}
sc.close();
}
}