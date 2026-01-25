//4. Zoho SPECIAL Patterns (Asked Frequently)
//(a) X Pattern
//
//For input = 5
//
//*   *
// * *
//  *
// * *
//*   *

package Pattern;

public class Xpattern {
public static void main(String[] args) {
	int n=5;
	for(int i=1;i<=n;i++) {
		for(int j=1;j<=n;j++) {
			if(i == j || i+j-1 == n) {
				System.out.print("*");
			}
			else {
				System.out.print(" ");
			}
		}
		System.out.println();
	}
}
}
