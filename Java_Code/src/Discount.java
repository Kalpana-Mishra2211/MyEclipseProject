
public class Discount {

	public static void main(String[] args) {
		int cost=1500,discount;
		
		if(cost>1000) {
			discount=(cost*20/100);
			discount=cost-discount;
			System.out.println("Discount 20%:"+discount);
		}
		else {
			discount=(cost*10/100);
			discount=cost-discount;
			System.out.println(" Discount 10%:"+discount);
		}
		
	}

	}


