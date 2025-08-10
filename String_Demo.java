/*import java.io.*;
import java.lang.*;
import java.util.*;
class Check{
public int display(){
System.out.println("PALINDROME");
String s = "abc";
int n=0;
for(int i=0;i<s.length();i++){
for(int j=s.length()-1;j>=0;j--){
if(s.charAt(i)==s.charAt(j)){
n=1;
}
else{
n=0;
}
}
}
if(n==1){
System.out.println(n);
}
else{
System.out.println(n);
}
return 0;
}
}
public class String_Demo{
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
System.out.println("REVERSE A STRING");
String s = "abc";
for(int i=s.length()-1;i>=0;i--){
System.out.print(s.charAt(i));
}
return 0;
}
}
public class String_Demo{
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
System.out.println("REVERSE A WORD");
Stack<String> n = new Stack<String>();
StringBuilder name=new StringBuilder();
String s = "I AM GOING TO BE WIN";
StringBuilder word = new StringBuilder();
for(int i=0;i<s.length();i++){
if(s.charAt(i)!=' '){
word.append(s.charAt(i));
}
else if(word.length()>0){
n.push(word.toString());
word.setLength(0);
}
}
if(word.length()>0){
n.push(word.toString());
}
while(!n.isEmpty()){
name.append(n.pop());
if(!n.isEmpty()){
name.append(' ');
}
}

System.out.println(name+" ");

return 0;
}
}
public class String_Demo{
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
System.out.println("COUNT A WORD,CHARACTERS,SPACE");
String s = "I GOT PLACED IN PAYODA COMPANY";
int n=s.length(),m=0,l=0,count=0;
for(int i=0;i<n;i++){
if(s.charAt(i)==' '){
m++;
}
else if(s.charAt(i)!=' '){
l++;
}
}
System.out.println("Space : "+m);
System.out.println("Letters : "+l);
System.out.println("Words : "+(m+1));
return 0;
}
}
public class String_Demo{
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
System.out.println("FIND REPEATING LETTER");
String s = "AEPPLAE";
String n="";
for(int i=0;i<s.length();i++){
for(int j=i+1;j<s.length();j++){
if(s.charAt(i)==s.charAt(j)){
n+=s.charAt(i);
}
}
}
System.out.println(n);
return 0;
}
}
public class String_Demo{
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
System.out.println("ANALOGRAM");
String a[]={"abcd123"};
String b[]={"aaaabcd123"};
if(b[0].contains(a[0])){
System.out.println("YES");
}
else{
System.out.println("NO");
}
return 0;
}
}
public class String_Demo{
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
System.out.println("PALAGRAM");
String s = "qwertyuioplkjhgfdsazxcvbnm";
if(s.chars().distinct().count()==26){
System.out.println("YES");
}
else{
System.out.println("NO");
}
System.out.println(s.length());
return 0;
}
}
public class String_Demo{
public static void main(String args[]){
Check c = new Check();
c.display();
}
}*/