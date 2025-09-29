package services;

import java.util.*;

public class LeaderboardService {
    public List<Map.Entry<String, Double>> getTopDonors(Map<String, Double> donorTotals) {
        List<Map.Entry<String, Double>> list = new ArrayList<>(donorTotals.entrySet());
        list.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));
        return list;
    }
}