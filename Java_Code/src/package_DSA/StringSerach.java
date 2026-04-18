package package_DSA;
class String_S{
	public int search_String(char[] letter,char key,int str,int last) {
		while(str<=last) {
			int mid=(last+str)/2;
			if(letter[mid]==key) {
				return mid+1;
			}
			else if(letter[mid]>key){
				last=mid-1;
			}
			else {
				str=mid+1;
			}
		}
		
		return -1;
		
	}
}

public class StringSerach {

	public static void main(String[] args) {
		char letter[]= {'a','c','f','g','p','z'};
		String_S obj = new String_S();
        int str=0,last=letter.length-1;
		char key='g';
		int res=obj.search_String(letter,key,str,last);
		System.out.print("Char is "+key+" found at position:"+res);
		

	}

}
