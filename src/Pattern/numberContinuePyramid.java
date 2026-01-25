//   1
//  234
// 56789
//10111213141516

package Pattern;

public class numberContinuePyramid {
public static void main(String[] args) {
	int n=4;
	int num=1;
	for(int i=0;i<n;i++) {
		for(int sp=0;sp<n-i-1;sp++) {
			System.out.print(" ");
		}
		for(int st=0;st<2*i+1;st++) {
			System.out.print(num);
		     num++;
		}	
		//num++;       
		System.out.println();
	}
}
}
