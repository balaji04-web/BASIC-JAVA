/*import java.io.*;
import java.util.*;
import java.lang.*;
class Check{
public int display(){
int n,sum;
System.out.println("FIND LAST DIGIT");
Scanner sc = new Scanner(System.in);
n=sc.nextInt();
sum=n%10;
System.out.println(sum);
return 0;
}
}
public class Numbers{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}*/


/*import java.io.*;
import java.util.*;
import java.lang.*;
class Check{
public int display(){
int n,sum;
System.out.println("FIND FIRST DIGIT");
Scanner sc = new Scanner(System.in);
n=sc.nextInt();
sum=n;
while(sum>=10){
sum=sum/10;
}
System.out.println(sum);
return 0;
}
}
public class Numbers{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}*/


/*import java.io.*;
import java.util.*;
import java.lang.*;
class Check{
public int display(){
System.out.println("GCD AND LCM OF THE GIVEN NUMBER");
int n1,n2,gcd=0,lcm;
Scanner sc = new Scanner(System.in);
n1=sc.nextInt();
n2=sc.nextInt();
for(int i=1;i<=n1 && i<=n2;i++){
if(n1%i==0 && n2%i==0){
gcd=i;
}
}
lcm=n1*n2/gcd;
System.out.println("GCD : "+gcd);
System.out.println("LCM : "+lcm);
return 0;
}
}
public class Numbers{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}*/






/*import java.io.*;
import java.util.*;
import java.lang.*;
class Check{
public int display(){
System.out.println("FACTORIAL OF THE NUMBER");
int fact=1,n;
Scanner sc = new Scanner(System.in);
n=sc.nextInt();
for(int i=1;i<=n;i++){
fact*=i;
}
System.out.println(fact);
return 0;
}
}
public class Numbers{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}*/





/*import java.io.*;
import java.util.*;
import java.lang.*;
class Check{
public int display(){
System.out.println("FIBNACCI OF THE NUMBER");
int n1=0,n2=1,n,fib=0;
Scanner sc = new Scanner(System.in);
n=sc.nextInt();
for(int i=0;i<n;i++){
System.out.println(n1+" "+i);
fib = n1+n2;
n1 = n2;
n2 = fib;
}
System.out.println(n1);
return 0;
}
}
public class Numbers{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}*/





/*import java.io.*;
import java.util.*;
import java.lang.*;
class Check{
/*public int display(){
System.out.println("PALINDROME");
int n,rev=0,n1,n2;
Scanner sc = new Scanner(System.in);
n=sc.nextInt();
return 0;
}/*

public int palin(int m){
int n=m,rev=0;
while(n>0){
rev=rev*10+n%10;
n=n/10;
}
System.out.println(rev);
return 0;
}

}
public class Numbers{
public static void main(String args[]){
Check c = new Check();
System.out.println("PALINDROME IN GIVEN RANGE");
int num,count,n1,n2;
Scanner sc = new Scanner(System.in);
n1=sc.nextInt();
n2=sc.nextInt();
count=n1;
while(count<=n2){
num=count;
c.palin(num);
count++;
}
}
}*/





/*import java.io.*;
import java.util.*;
import java.lang.*;
class Check{
public int display(){
Scanner sc = new Scanner(System.in);
int m = sc.nextInt();
int n =sc.nextInt();
int i,j;
for(i=m;i<n;i++){
for(j=2;j<i;j++){
if(i%j==0){
break;
}
}
if(i==j){
System.out.println(i);
}
}
return 0;
}
}
public class Numbers{
public static void main(String args[]){
Check c = new Check();
System.out.println("PRIME NUMBER IN A GIVEN RANGE");
c.display();
}
}*/




/*import java.io.*;
import java.util.*;
import java.lang.*;
class Check{
public int display(){
Scanner sc = new Scanner(System.in);
int m = sc.nextInt();
int n =sc.nextInt();
int i,j;
for(i=m;i<n;i++){
for(j=2;j<i;j++){
if(i%j==0){
break;
}
}
if(i==j){
System.out.println(i);
}
}
return 0;
}
}
public class Numbers{
public static void main(String args[]){
Check c = new Check();
System.out.println("PRIME NUMBER IN A GIVEN RANGE");
c.display();
}
}*/





/*import java.io.*;
import java.util.*;
import java.lang.*;
class Check{
public int display(){
System.out.println("ULGY NUMBERS");
int n;
Scanner sc = new Scanner(System.in);
n = sc.nextInt();
if(n%2==0){
n=n/2;
}
if(n%3==0){
n=n/3;
}
if(n%5==0){
n=n/5;
}
if(n==1){
System.out.println("Yes");
}
else{
System.out.println("No");
}
return 0;
}
}
public class Numbers{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}*/







/*import java.io.*;
import java.util.*;
import java.lang.*;
class Check{
public int display(){
System.out.println("ABUNDANT NUMBERS");
int n;
Scanner sc = new Scanner(System.in);
n = sc.nextInt();
int sum=0;
for(int i=1;i<n/2;i++){
sum+=i;
}
if(sum>n){
System.out.println("YES");
}
else{
System.out.println("NO");
}
return 0;
}
}
public class Numbers{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}*/






/*import java.io.*;
import java.util.*;
import java.lang.*;
class Check{
public int display(){
System.out.println("PERFECT NUMBERS");
int n;
Scanner sc = new Scanner(System.in);
n = sc.nextInt();
int sum=0;
for(int i=1;i<=n/2;i++){
sum+=i;
}
System.out.println(sum);
if(sum==n){
System.out.println("YES");
}
else{
System.out.println("NO");
}
return 0;
}
}
public class Numbers{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}*/







import java.io.*;
import java.util.*;
import java.lang.*;
class Check{
public int display(){
System.out.println("AUTOMORPHIC NUMBERS");
int n;
Scanner sc = new Scanner(System.in);
n = sc.nextInt();
int m=n*n;
int flag=1;
while(n>0){
if(n%10 != m%10){
flag=0;
}
n/=10;
m/=10;
}
if(flag==1){
System.out.println("Yes");
}
else{
System.out.println("No");
}
return 0;
}
}
public class Numbers{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}