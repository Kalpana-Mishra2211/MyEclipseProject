package my_pack;
class Binary{
 
	int rem(int binary,int power) {
		while(binary>0) {
			int Rem=binary%10;
			 //System.out.println(Rem);
			//System.out.println(power);
			if(power==0) {
				
				return Rem;
			}
			else {
				int base=2;
		        int p=pow(base,power);
				//System.out.print(Rem*(p)+" ");
				return Rem*(p);
			}
		}
		return 0;
		
	}
	
private int pow(int base, int power) {
	int x=1;
		while(power!=0) {
			x=x*base;
			power--;
		}
		return x;
	}


public void decimal(int Binary,int decimal,int power) {
   
	
	if(Binary>0) {   
	 decimal = rem(Binary,power)+decimal;
	 if(Binary==1) {
    System.out.print(decimal+" ");}
	 Binary=Binary/10;
	 power++;
	 //if(Binary>0) {
	 decimal(Binary,decimal,power); 
	 }
	// System.out.print(decimal+" ");
	 }
   
}


public class Binary_Decimal {

	public static void main(String[] args) {
		int Binary=11001;
		int decimal=0;
		int power=0;
		Binary bn = new Binary();
		bn.decimal(Binary,decimal,power);

		

	}

}
