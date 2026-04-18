package package_string;

public class String_word_count2 {
	public static void main(String[] args) {
		int sc = 0;
		int cc = 0;
		int ac = 0;
		int sw = 0;
		int cw = 0;
		int pw = 0;
		int ww = 0;
		int words = 0;
		
		String str = "Rahul RaGhav kKal kalPana";
		
		for( int i=0; i<str.length(); i++){
		    
		    if(str.charAt(i) == ' ' || i== str.length()-1){
		        words++;
		        
		        if(ac == sc){
		            sw++;
		        }
		        else if(ac == cc){
		            cw++;
		        }
		        else if (cc == 1 && sc == (ac-1) ){
		            pw++;
		        }
		        else {
		            ww++;
		        }
		        ac=0;
		        sc=0;
		        cc=0;
		    }
		    
		    else if(str.charAt(i) >='a' && str.charAt(i) <= 'z' ){
		        sc++;
		        ac++;
		    }
		  
		    else if(str.charAt(i) >= 'A' && str.charAt(i) <= 'Z' ){
		        cc++;
		        ac++;
		    }
		}
		System.out.println(sw); 
		System.out.println(cw); 
		System.out.println(pw); 
		System.out.println(ww); 
	}
}

