import java.util.Scanner;
public class FindMax{
public static int Fmax(int [] array,int size){
int max=array[0];
for(int i=1;i<size;i++){
if(array[i]>max){
max=array[i];
}
}
return max;
}




public static void main(String[] args) {
Scanner s=new Scanner(System.in);

System.out.println("Enter number of elements");
int arrsize=s.nextInt();
int[] array=new int[arrsize];

for(int i=0;i<arrsize;i++){
System.out.println("Enter number"+" "+i);
array[i]=s.nextInt();
}
s.close();
System.out.println("the array is:");
for(int i=0;i<arrsize;i++){
    System.out.println(array[i]);
}
System.out.println("the maximum of the array is:"+FindMax.Fmax(array, arrsize));
}
}

