package com.example.model;

import java.util.Map;

public class CustomerRewards {
	private Map<String, Integer> monthlyPoints;
	private int totalRewards;
	
	

	public CustomerRewards(Map<String, Integer> monthlyPoints, int totalRewards) {
		this.monthlyPoints = monthlyPoints;
		this.totalRewards = totalRewards;
	}

	public Map<String, Integer> getMonthlyPoints() {
		return monthlyPoints;
	}

	public void setMonthlyPoints(Map<String, Integer> monthlyPoints) {
		this.monthlyPoints = monthlyPoints;
	}

	public int getTotalRewards() {
		return totalRewards;
	}

	public void setTotalRewards(int totalRewards) {
		this.totalRewards = totalRewards;
	}

}
