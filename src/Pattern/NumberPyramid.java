// Number Pyramid
//    1
//   121
//  12321
// 1234321
package Pattern;

public class NumberPyramid {
public static void main(String[] args) {
	int n=5;
	for(int i=0;i<n;i++) {
		//space
		for(int sp=0;sp<n-i-1;sp++) {
			System.out.print(" ");
		}
		 // 2. Print increasing numbers
		for(int num=1;num<=i+1;num++) {
			System.out.print(num);
		}
		//3. Print Decreasing Number
		for(int num=i;num>=1;num--) {
			System.out.print(num);
		}
		System.out.println();
	}
	
}
}
