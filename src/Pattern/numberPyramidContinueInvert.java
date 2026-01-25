//4444444
// 33333
//  222
//   1


package Pattern;

public class numberPyramidContinueInvert {
public static void main(String[] args) {
	int n=3;
	int num=4;
	for(int i=n;i>=0;i--) {
		for(int sp=0;sp<n-i;sp++) {
			System.out.print(" ");
		}
		for(int st=0;st<2*i+1;st++) {
			System.out.print(num);
		}
		num--;
		System.out.println();
	}
}
}
