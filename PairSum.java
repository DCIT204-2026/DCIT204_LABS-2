import java.util.Scanner;
public class PairSum{
    
public static void findSumPair(int[] array,int tarsum,int size){
for(int i=0;i<size;i++){
for(int j=0;j<size;j++){
if(array[i]+array[j]==tarsum && i!=j){
System.out.println("matching pairs' index and value are: index "+" "+i+"(value:"+array[i]+")"+" "+"and"+" "+"index:"+j+"(value:"+array[j]+")");
int equate=array[i]+array[j];
System.out.println("equation:"+array[i]+"+"+array[j]+"="+equate);
}
}
}
}




 static void main(String[] args) {
Scanner s=new Scanner(System.in);

System.out.println("Enter number of elements");
int arrsize=s.nextInt();
int[] array=new int[arrsize];

System.out.println("Enter targetsum");
int tSum=s.nextInt();


for(int i=0;i<arrsize;i++){
System.out.println("Enter number"+" "+i);
array[i]=s.nextInt();
}
s.close();
System.out.println("the array is:");
for(int i=0;i<arrsize;i++){
    System.out.println(array[i]);
}
findSumPair(array,tSum, arrsize);
}
}


