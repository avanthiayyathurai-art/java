package food.java.copy;
import java.io.*;
public class food {

	static int packet(int r,int unit,int arr[]){
		int foodneed=r*unit;
		int start=0;
		int used=0;
		for(int f:arr){
			start+=f;
			used++;
			if(start>=foodneed){
				return used;
			}
		}
		 return-1;
	}
		public static void main(String args[]){
			int r=7;
			int unit=2;
			int used[]={2,8,3,5,7,4,1,2};
			int result=packet(r,unit,used);
			System.out.println("packet used:"+result);
			
			}
		

	}


