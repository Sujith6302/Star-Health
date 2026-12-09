package org.healthcare.models;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Holds the form data needed when creating a pharmacy.
 * Keeping test data in a separate class makes tests easier to read and reuse.
 */
public class PharmacyData {

    private static final AtomicInteger SEQUENCE = new AtomicInteger(0);

    private final String name;
    private final String drugLicense;
    private final String gstNumber;
    private final String ownerName;
    private final String email;
    private final String phone;
    private final String alternatePhone;
    private final String password;
    private final String street;
    private final String city;
    private final String state;
    private final String pincode;
    private final String latitude;
    private final String longitude;
    private final String openingTime;
    private final String closingTime;
    private final String commission;

    public PharmacyData(
            String name,
            String drugLicense,
            String gstNumber,
            String ownerName,
            String email,
            String phone,
            String alternatePhone,
            String password,
            String street,
            String city,
            String state,
            String pincode,
            String latitude,
            String longitude,
            String openingTime,
            String closingTime,
            String commission
    ) {
        this.name = name;
        this.drugLicense = drugLicense;
        this.gstNumber = gstNumber;
        this.ownerName = ownerName;
        this.email = email;
        this.phone = phone;
        this.alternatePhone = alternatePhone;
        this.password = password;
        this.street = street;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
        this.latitude = latitude;
        this.longitude = longitude;
        this.openingTime = openingTime;
        this.closingTime = closingTime;
        this.commission = commission;
    }

    /**
     * Creates a pharmacy object with a unique name and unique contact/license fields.
     */
    public static PharmacyData uniqueSample(String namePrefix) {
        long timestampPart = System.currentTimeMillis() % 1_000_000L;
        int seq = SEQUENCE.incrementAndGet() % 100;
        String suffix = String.format("%06d%02d", timestampPart, seq);
        return sample(namePrefix + " " + suffix);
    }

    /**
     * Creates a ready-to-use pharmacy object with default sample values.
     */
    public static PharmacyData sample(String pharmacyName) {
        long timestampPart = System.currentTimeMillis() % 1_000_000L;
        int seq = SEQUENCE.incrementAndGet() % 100;
        String uniqueDigits = String.format("%06d%02d", timestampPart, seq);
        String uniquePhone = "9" + String.format("%09d", (System.currentTimeMillis() + seq) % 1_000_000_000L);
        return new PharmacyData(
                pharmacyName,
                "DL" + uniqueDigits,
                "33BBBBB1111B2Z6",
                "Sujith",
                "pharmacy" + uniqueDigits + "@gmail.com",
                uniquePhone,
                "9123456789",
                "Admin@123",
                "Anna Nagar",
                "Chennai",
                "Tamil Nadu",
                "600001",
                "12.9716",
                "77.5946",
                "09:00",
                "21:00",
                "10"
        );
    }

    public String getName() {
        return name;
    }

    public String getDrugLicense() {
        return drugLicense;
    }

    public String getGstNumber() {
        return gstNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getAlternatePhone() {
        return alternatePhone;
    }

    public String getPassword() {
        return password;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getPincode() {
        return pincode;
    }

    public String getLatitude() {
        return latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public String getOpeningTime() {
        return openingTime;
    }

    public String getClosingTime() {
        return closingTime;
    }

    public String getCommission() {
        return commission;
    }
}
