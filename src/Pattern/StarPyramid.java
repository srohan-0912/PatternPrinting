// Star Pyramid (Very Common)
//   Pattern (n = 5)
//    *
//   ***
//  *****
// *******
//*********

package Pattern;

public class StarPyramid {
public static void main(String[] args) {
	int n=5;
	for(int i=0;i<n;i++) {
		//Space
		for(int s=0;s<n-i-1;s++) {
			System.out.print(" ");
		}
		//Print Star
		for(int st=0;st<2*i+1;st++) {
			System.out.print("*");
		}
		System.out.println();
	}
}
}
