/*import java.io.*;
import java.lang.*;
import java.util.*;
class Check{
public int display(){
//Scanner sc = new Scanner(System.in);
int a[]={10,20,30,40,50};
int n=a.length;
for(int k:a){
System.out.print(k+" ");
}
int sum=0,sum1=a[0];
for(int i=0;i<n;i++){
for(int j=0;j<n;j++){
if(a[i]>a[j]){
sum=a[i];
}
}
}
for(int i=0;i<n;i++){
for(int j=0;j<n;j++){
if(a[i]<sum1){
sum1=a[i];
}
}
}
System.out.println("\nGreatest Number : "+sum);
System.out.println("Smallest Number : "+sum1);
return 0;
}
}
public class Arrays_demo{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}*/




/*import java.io.*;
import java.lang.*;
import java.util.*;
class Check{
public int display(){
System.out.println("FIND SCEOND LARGEST NUMBER");
int a[]={10,30,50,40,20};
int n=a.length;
int b[]=new int[n];
for(int k:a){
System.out.print(k+" ");
}
for(int i=0;i<n;i++){
b[i]=a[i];
}
System.out.println();
for(int i:b){
System.out.print(i+" ");
}
System.out.println();
Arrays.sort(a);
for(int i:a){
System.out.print(i+" ");
}
System.out.println();
int found=0;
for(int i=0;i<n;i++){
if(a[i]==b[i]){
found=1;
}
else{
found=0;
}
}
if(found==1){
System.out.println("IT IS SORTED");
}
else{
System.out.println("IT IS NOT SORTED");
}
System.out.println("\n"+a[n-2]);
return 0;
}
}
public class Arrays_demo{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}*/




/*import java.io.*;
import java.lang.*;
import java.util.*;
class Check{
public int display(){
System.out.println("REVERSE A STRING AND ARRAY");
String n="BALAJI";
String m="";
for(int i=n.length()-1;i>=0;i--){
m+=n.charAt(i);
}
System.out.println(m);
return 0;
}
}
public class Arrays_demo{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}*/




/*import java.io.*;
import java.lang.*;
import java.util.*;
class Check{
public int display(){
System.out.println("REMOVE DUPLICATE FROM ARRAY");
int a[]={1,2,4,5,2};
int m = a.length;
Set<Integer>n=new HashSet<Integer>();
for(int i=0;i<m;i++){
n.add(a[i]);
}
System.out.println(n);
return 0;
}
}
public class Arrays_demo{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}*/




/*import java.io.*;
import java.lang.*;
import java.util.*;
class Check{
public int display(){
System.out.println("REMOVE AND INSERT AT SPECIFIC POSITION FROM ARRAY");
int a[]={1,2,4,5,2};
int m = a.length;
ArrayList<Integer> n = new ArrayList<Integer>();
for(int i=0;i<m;i++){
n.add(a[i]);
}
n.add(1,3);
n.remove(2);
n.remove(2);
System.out.println(n);
return 0;
}
}
public class Arrays_demo{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}*/

