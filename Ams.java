import java.io.*;
class Ams
{
public static void main(String args[])throws IOException
{
InputStreamReader isr=new InputStreamReader(System.in);
BufferedReader br=new BufferedReader(isr);

System.out.println("Amstrong Number");
System.out.println("---------------");
System.out.println("Enter the number:");
String s1=br.readLine();
int n=Integer.parseInt(s1);

System.out.println("Report");

int sum=0;
int num=n;
int r;
while(n>0)
{
r=n%10;
n=n/10;
sum=sum + ( r * r * r );
}
if(num == sum)
{
System.out.println(num +"is an amstrong number");
}
else
{
System.out.println(num +"is not a amstrong number");
}

}
}
