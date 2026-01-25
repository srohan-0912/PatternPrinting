//12345
//   4
//  3
// 2
//12345

package Pattern;

public class ZnumberPattern {
public static void main(String[] args) {
	int n=5;
	//First Row
	for(int i=1;i<=n;i++) {
		System.out.print(i);
	}
	System.out.println();
	//Middle Row
	for(int i=n-1;i>=2;i-- ) {
		for(int sp=1;sp<=i-1;sp++) {
			System.out.print(" ");
		}
		System.out.println(i);
	}
	
	//Last Row
	for(int i=1;i<=n;i++) {
		System.out.print(i);
	}
}
}
