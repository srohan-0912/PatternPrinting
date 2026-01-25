//123454321
// 1234321
//  12321
//   121
//    1

package Pattern;

public class NumberPyramidInvert {
public static void main(String[] args) {
	int n=4;
	for(int i=n;i>=0;i--) {
		for(int sp=0;sp<n-i;sp++) {
			System.out.print(" ");
		}
		for(int num=1;num<=i+1;num++) {
			System.out.print(num);
		}
		for(int num=i;num>0;num--) {
			System.out.print(num);
		}
		System.out.println();
	}
}
}
