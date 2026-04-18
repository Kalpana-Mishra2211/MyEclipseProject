package package_string;

class String1{
	public void UpperClass(String str) {
		
		for(int i=0;i<str.length();i++) {
	if(str.charAt(i)>='A'&&str.charAt(i)<='Z') {
	
	 int str2=str.charAt(i)+32;
	 System.out.print((char)str2);}
		else {
			System.out.print(str.charAt(i));
		}
		}
	}
}


public class String_UpperClass {

	public static void main(String[] args) {
		String1 obj = new String1();
        obj.UpperClass("HelLo THERE GUYS");

	}

}
