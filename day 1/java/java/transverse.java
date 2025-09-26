package transverse.java;

import java.util.Scanner;

public class transverse {

	public static void main(String[] args) {
		int arr[]=new int[100];
		int size;
		System.out.println("enter the size");
		Scanner s=new Scanner(System.in);
		size=s.nextInt();
		System.out.println("enter the array value");
		for(int i=0;i<size;i++){
			arr[i]=s.nextInt();
		}
		System.out.println("forward atternate elements:'");
		for(int i=0;i<size;i+=2){
			System.out.println(arr[i]+" ");
		}
		System.out.println();
		System.out.println("Baclward alternate elements");
		for(int i=size-1;i>=0;i-=2){
			System.out.println(arr[i]+" ");
			
		
		}
		
		
		

	}

}
