package com.example.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.model.CustomerRewards;
import com.example.model.Transaction;

@Service
public class RewardsService {
	
	public int calculateTotalPoints(BigDecimal amount) {
		int roundedValue = amount.intValue();
	    int totalPoints = 0;

	    if (roundedValue > 100) {
	    	// 2 points over 100
	        totalPoints += (roundedValue - 100) * 2;  
	     // 1 point per dollar between 50–100
	        totalPoints += 50;                    
	    } else if (roundedValue > 50) {
	    	 // 1 point per dollar over 50
	        totalPoints += (roundedValue - 50);       
	    }
	    return totalPoints;
	}
	
	public Map<String, CustomerRewards> findTotalRewardsPerCustomer(List<Transaction> transactions) {
		
		
		
		
		Map<String, Map<YearMonth,Integer>> customerIdAndPointsInYearMonth = new HashMap<>();
		transactions.forEach(transaction -> {
			BigDecimal transactionAmount = transaction.getTransactionAmount();
			int points = calculateTotalPoints(transactionAmount);
			LocalDate transactionDate = transaction.getTransactionDate();
			 YearMonth yearMonth = YearMonth.from(transactionDate);
			 
			String customerId = transaction.getCustomerId();
			customerIdAndPointsInYearMonth.computeIfAbsent(customerId, k -> new HashMap<>()).merge(yearMonth, points,
					Integer::sum);
			
			
		});
		return customerIdAndPointsInYearMonth.entrySet().stream().collect(Collectors.toMap(
	            Map.Entry::getKey,
	            e -> {
	                Map<String, Integer> monthlyPoints = e.getValue().entrySet().stream()
	                    .sorted(Map.Entry.comparingByKey())
	                    .collect(Collectors.toMap(
	                        kv -> kv.getKey().toString(),
	                        Map.Entry::getValue,
	                        (a, b) -> a,
	                        LinkedHashMap::new
	                    ));
	                int total = monthlyPoints.values().stream().mapToInt(Integer::intValue).sum();
	                return new CustomerRewards(monthlyPoints, total);
	            },
	            (a, b) -> a,
	            LinkedHashMap::new
	        ));
	}
	
	public List<Transaction> sampleData() {
		return List.of(new Transaction("C1", new BigDecimal("120.00"), java.time.LocalDate.parse("2025-08-21")),
				new Transaction("C1", new BigDecimal("75.00"), java.time.LocalDate.parse("2025-09-10")),
				new Transaction("C2", new BigDecimal("45.00"), java.time.LocalDate.parse("2025-09-12")),
				new Transaction("C1", new BigDecimal("200.00"), java.time.LocalDate.parse("2025-10-05")),
				new Transaction("C2", new BigDecimal("130.00"), java.time.LocalDate.parse("2025-10-15")),
				new Transaction("C3", new BigDecimal("50.00"), java.time.LocalDate.parse("2025-10-20")));
	}
	
	 
	
	

}
