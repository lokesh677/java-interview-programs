import java.io.*;
class Sum
{
public static void main(String args[])throws IOException
{
InputStreamReader isr=new InputStreamReader(System.in);
BufferedReader br=new BufferedReader(isr);

System.out.println("Sum of N number");
System.out.println("---------------");
System.out.println("Enter the Number:");
String s1=br.readLine();
int a=Integer.parseInt(s1);

System.out.println("Report");
int sum=0;
for(int i=1; i<=a; i++)
{
System.out.println("+" +i);
sum+=i;
}
System.out.println("="+sum);
}
}
