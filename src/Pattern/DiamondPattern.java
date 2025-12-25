//Diamond Pattern 
//    *
//   ***
//  *****
//   ***
//    *
package Pattern;

public class DiamondPattern {
public static void main(String[] args) {
	int n=5;
	for(int i=0;i<n;i++) {
		int mid=n/2;
		//space
		int space=Math.abs(mid-i);
		for(int sp=0;sp<space;sp++) {
			System.out.print("  ");
		}
		//star
		int star=n-2*space;
	for(int st=0;st<star;st++) {
		System.out.print("*");
	}
	System.out.println();
	}
}
}
