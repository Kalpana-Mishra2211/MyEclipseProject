package package_DSA;

class Merge1 {
	public void merger(int arr[], int str, int end) {
		if (str >= end) {
			return;
		}
		int mid =str +(end - str) / 2;
		merger(arr, str, mid);
		merger(arr, mid + 1, end);
		merger_data(arr, str, mid, end);

	}
	

	public void display(int arr[]) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}

	public void merger_data(int[] arr, int str, int mid, int end) {
		int temp[] = new int[end - str + 1];
		int start = str;
		int start_2 = mid + 1;
		int tempindex = 0;

		while (start <= mid && start_2 <= end) {
			if (arr[start] < arr[start_2]) {
				temp[tempindex] = arr[start];
				start++;
			} else {
				temp[tempindex] = arr[start_2];
				start_2++;
			}
			tempindex++;
		}
		while (start <= mid) {
			temp[tempindex++] = arr[start];
			start++;
		}
		while (start_2 <= end) {
			temp[tempindex++] = arr[start_2];
			start_2++;
		}
//		System.out.println(Arrays.toString(temp));
		for (int i = 0, j = str; i < temp.length; j++, i++) {
//		System.out.print(temp[i]+" ");
			arr[j] = temp[i];
//			 System.out.println(arr[j]+" = "+temp[i]);
		}

	}
}

public class Merge_Sort {

	public static void main(String[] args) {
		int arr[] = { 14, 2, 33, 5, 11 };
		int str = 0, end = arr.length - 1;
		Merge1 mg = new Merge1();
		mg.merger(arr, str, end);
		mg.display(arr);

	}

}
