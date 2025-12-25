//Number Spiral Matrix (Very Important)
//1  2  3
//8  9  4
//7  6  5

package Pattern;

public class NumberSpiralMatrix {
public static void main(String[] args) {
	int n=3;
	int num=1;
	for(int i=1;i<=n;i++) {
		for(int j=1;j<=n;j++) {
			System.out.print(num+" ");
			num++;
		}
		System.out.println();
	}
}
}
