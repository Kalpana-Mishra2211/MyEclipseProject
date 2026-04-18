package package_DSA;

public class Matrix {

	public static void main(String[] args) {
		int arr[][]= {{1,1,1},{1,0,1},{1,1,1}};
	
		
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
	             if(arr[i][j]==0) {
				for(int k=0;k<3;k++) {
					arr[i][k]=0;
					arr[k][i]=0;
					
				}
				
				}
	             
				System.out.print(arr[i][j]);
			}
			System.out.println();
		}

	}

}
 