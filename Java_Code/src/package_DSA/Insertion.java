package package_DSA;
//import java.util.*;

public class Insertion {

	public static void main(String[] args) {
    int arr[]= {3,4,5,6,7,8,5};
for(int i=0;i<arr.length;i++) {
       System.out.print(arr[i]+" ");
        }
      int arr2[]=new int[10];
      for(int i=0;i<arr.length;i++) {
      	arr2[i]=arr[i];
         // System.out.print(arr2[i]+" ");
           }
    
    for(int i=arr2.length-1;i>2;i--) {
       arr2[i]=arr2[i-1];}
    arr2[2]=22;
    
    for(int i=arr2.length-1;i>3;i--) {
       arr2[i]=arr2[i-1];}
    arr2[3]=24;
    //arr2[2]=22;
   
    System.out.println();
    for(int i=0;i<arr2.length;i++) {
      	//arr2[i]=arr[i];
          System.out.print(arr2[i]+" ");
           }
    

	}

}
