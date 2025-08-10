/*import java.io.*;
import java.util.*;
import java.lang.*;
class Check{
public int display(){
int n;
System.out.println("RIGHT HALF PYRAMID PATTERN");
Scanner sc = new Scanner(System.in);
n=sc.nextInt();
System.out.println("");
for(int i=0;i<n;i++){
for(int j=0;j<=i;j++){
System.out.print("*");
}
System.out.println("");
}
return 0;
}
}
public class Patterns{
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
int n;
System.out.println("RIGHT HALF PYRAMID PATTERN USING NUMBER");
Scanner sc = new Scanner(System.in);
n=sc.nextInt();
System.out.println("");
for(int i=0;i<n;i++){
for(int j=0;j<=i;j++){
System.out.print(j+1);
}
System.out.println("");
}

return 0;
}
}
public class Patterns{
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
int n;
System.out.println("RIGHT HALF PYRAMID PATTERN USING ALPHABETS");
Scanner sc = new Scanner(System.in);
n=sc.nextInt();
System.out.println("");
for(int i=0;i<n;i++){
for(int j=0;j<=i;j++){
System.out.print((char)('A'+j));
}
System.out.println("");
}

return 0;
}
}
public class Patterns{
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
int n;
System.out.println("LEFT HALF PYRAMID PATTERN");
Scanner sc = new Scanner(System.in);
n=sc.nextInt();
System.out.println("");
for(int i=0;i<n;i++){
for(int j=0;j<2*(n-i)-1;j++){
System.out.print(" ");
}
for(int k=0;k<=i;k++){
System.out.print("* ");
}
System.out.println("");
}

return 0;
}
}
public class Patterns{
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
int n;
System.out.println("INVERTED RIGHT HALF PYRAMID PATTERN");
Scanner sc = new Scanner(System.in);
n=sc.nextInt();
System.out.println("");
for(int i=0;i<n;i++){
for(int j=0;j<n-i;j++){
System.out.print("* ");
}
System.out.println("");
}

return 0;
}
}
public class Patterns{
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
int n;
System.out.println("INVERTED LEFT HALF PYRAMID PATTERN");
Scanner sc = new Scanner(System.in);
n=sc.nextInt();
System.out.println("");
for(int i=0;i<n;i++){
for(int j=0;j<2*i;j++){
System.out.print(" ");
}
for(int k=0;k<n-i;k++){
System.out.print("* ");
}
System.out.println("");
}

return 0;
}
}
public class Patterns{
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
int n;
System.out.println("INVERTED FULL PYRAMID PATTERN");
Scanner sc = new Scanner(System.in);
n=sc.nextInt();
System.out.println("");
for(int i=0;i<n;i++){
for(int j=0;j<2*i;j++){
System.out.print(" ");
}
for(int k=0;k<2*(n-i)-1;k++){
System.out.print("* ");
}
System.out.println("");
}

return 0;
}
}
public class Patterns{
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
int n;
System.out.println("FULL PYRAMID PATTERN");
Scanner sc = new Scanner(System.in);
n=sc.nextInt();
System.out.println("");
for(int i=0;i<n;i++){
for(int j=0;j<2*(n-i)-1;j++){
System.out.print(" ");
}
for(int k=0;k<2*i+1;k++){
System.out.print("* ");
}
System.out.println("");
}

return 0;
}
}
public class Patterns{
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
int n;
System.out.println("RHOMBUS PATTERN");
Scanner sc = new Scanner(System.in);
n=sc.nextInt();
System.out.println("");
for(int i=0;i<n;i++){
for(int j=0;j<2*(n-i)-1;j++){
System.out.print(" ");
}
for(int k=0;k<n;k++){
System.out.print("* ");
}
System.out.println("");
}

return 0;
}
}
public class Patterns{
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
int n;
System.out.println("DIAMOND PATTERN");
Scanner sc = new Scanner(System.in);
n=sc.nextInt();
System.out.println("");
for(int i=0;i<2*n-1;i++){
int comp;
if(i<n){
comp=2*(n-i)-1;
}
else{
comp=2*(i-n+1)+1;
}
for(int j=0;j<comp;j++){
System.out.print(" ");
}
for(int k=0;k<2*n-comp;k++){
System.out.print("* ");
}
System.out.println("");
}

return 0;
}
}
public class Patterns{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}