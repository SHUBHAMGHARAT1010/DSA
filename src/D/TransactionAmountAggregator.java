package D;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransactionAmountAggregator {

	record Transaction (String accountName, Long amount) {}
	
	public static Map<String,Long> calculateTotalByAccount(List<Transaction> list){
		
		Map<String, Long> total= new HashMap<>();
		
		for(Transaction tr: list) {
			
//			if(map.containsKey(tr.accountName)) {
//				Long value= map.get(tr.accountName)+tr.amount;
//				
//				map.put(tr.accountName, value);
//			}else {
//				map.put(tr.accountName, tr.amount);
//			}
			/*
			- If the account doesn't exist, it inserts the amount.
			- If the account already exists, it adds the existing amount and new amount.
			- Long::sum is a method reference equivalent to (oldValue, newValue) -> oldValue + newValue
			*/
			total.merge(tr.accountName, tr.amount, Long::sum);
			
		}
		
		return total;
	}
	
	public static void main(String[] args) {
		
		
		List<Transaction> list= new ArrayList<>();
		
		
		list.add(new Transaction("Account1",10000L));
		list.add(new Transaction("Account2",20000L));
		list.add(new Transaction("Account1",5000L));
		list.add(new Transaction("Account2",50000L));
		
		
		System.out.println(calculateTotalByAccount(list));
		
	}
	
	
}

