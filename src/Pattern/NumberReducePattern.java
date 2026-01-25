//1 2 3 4
//1 2 3
//1 2
//1
//

package Pattern;

public class NumberReducePattern {
public static void main(String[] args) {
	int n=4;
	
	for(int i=0;i<n;i++) {
		int num=1;
		for(int j=0;j<n-i;j++) {
		System.out.print(num+" ");
		num++;
        }	
		System.out.println();
	}
		
}
}
