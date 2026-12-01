package D;

public class MissingNumber {
	
	public static void main(String[] args) {
		
		int num[]= {3,4,5,1,6};
		
		System.out.println("Missing Number is : "+getMissingNumber(num));
		
		
	}
	
	public static int getMissingNumber(int [] num) {
		
		if(num==null) throw new IllegalArgumentException("Array should not null.");
		int size=num.length;
		int sum=0;
		
		for(int i=0;i<size-1;i++) {
			sum+=num[i];	
		}
		
		
		int expSum =(size*(size+1))/2;
		
//		System.out.println(sum);
//		System.out.println(expSum );
		
		return expSum -sum;
	}

}
