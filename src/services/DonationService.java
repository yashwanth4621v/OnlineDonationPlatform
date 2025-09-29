package services;

import java.util.*;
import models.*;
import exceptions.*;

public class DonationService {
    private static final double MIN_DONATION = 100.0;
    private Map<String, Donor> donorMap = new HashMap<>();
    private List<Donation> donations = new ArrayList<>();
    private Map<String, Double> donorTotals = new HashMap<>();

    public void registerDonor(Donor donor) {
        donorMap.put(donor.getDonorId(), donor);
    }

    public String makeDonation(String donorId, double amount, String category)
            throws InvalidDonationAmountException, DonorNotFoundException {
        if (!donorMap.containsKey(donorId)) {
            throw new DonorNotFoundException("Donor not found: " + donorId);
        }
        if (amount < MIN_DONATION) {
            throw new InvalidDonationAmountException("Minimum donation is ₹" + MIN_DONATION);
        }

        String receiptId = "DON" + new Random().nextInt(999999);
        donations.add(new Donation(donorId, amount, category, receiptId));
        donorTotals.put(donorId, donorTotals.getOrDefault(donorId, 0.0) + amount);

        return receiptId;
    }

    public List<Donation> getDonations() {
        return donations;
    }

    public Map<String, Donor> getDonorMap() {
        return donorMap;
    }

    public Map<String, Double> getDonorTotals() {
        return donorTotals;
    }
}