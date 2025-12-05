public class Member {
    private String memberId;
    private String name;
    private String email;
    private String phoneNumber;
    private int registrationYear;
    private String membershipType;

    private static int totalMembers = 0;

    public Member() {
        totalMembers++;
        this.memberId = String.format("MBR%03d", totalMembers);
    }

    public Member(String name, String email, String phoneNumber, int registrationYear, String membershipType) {
        this();
        setName(name);
        setEmail(email);
        setPhoneNumber(phoneNumber);
        setRegistrationYear(registrationYear);
        setMembershipType(membershipType);
    }

    // Methods

    public void displayInfo() {
        System.out.println("Member ID: " + memberId);
        System.out.println("Nama: " + name);
        System.out.println("Email: " + email);
        System.out.println("Telepon: " + phoneNumber);
        System.out.println("Tahun Daftar: " + registrationYear);
        System.out.println("Membership: " + membershipType);
        System.out.println("Lama Member: " + getMembershipDuration() + " tahun");
        System.out.println("Batas Pinjam: " + getMaxBorrowLimit() + " buku");
    }

    public void upgradeMembership(String newType) {
        if (membershipType.equals("Silver") && newType.equals("Gold")) {
            membershipType = "Gold";
        } else if (membershipType.equals("Gold") && newType.equals("Platinum")) {
            membershipType = "Platinum";
        } else {
            System.out.println("Upgrade tidak valid!");
        }
    }

    public int getMaxBorrowLimit() {
        switch (membershipType) {
            case "Platinum" : return 10;
            case "Gold" : return 7;
            default: return 5;
        }
    }

    public int getMembershipDuration() {
        return 2025 - registrationYear;
    }

    public double getMembershipDiscount() {
        switch (membershipType) {
            case "Platinum" : return 0.50;
            case "Gold" : return 0.30;
            default: return 0.10;
        }
    }

    public static int getTotalMembers() {
        return totalMembers;
    }

    // Getters & Setters

    public String getMemberId() { return memberId; }
    public String getName() { return name; }

    public void setName(String name) {
        if (name.isEmpty()) throw new IllegalArgumentException("Nama tidak boleh kosong!");
        this.name = name;
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        if (!email.contains("@") || !email.contains("."))
            throw new IllegalArgumentException("Email tidak valid!");
        this.email = email;
    }

    public String getPhoneNumber() { return phoneNumber; }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber.length() <  10 || phoneNumber.length() > 13)
            throw new IllegalArgumentException("Nomor telepon tidak valid!");
        this.phoneNumber = phoneNumber;
    }

    public int getRegistrationYear() { return registrationYear; }

    public void setRegistrationYear(int registrationYear) {
        if (registrationYear < 2015 || registrationYear > 2025)
            throw new IllegalArgumentException("Tahun daftar tidak valid!");
        this.registrationYear = registrationYear;
    }

    public String setMembershipType() { return membershipType; }

    public void setMembershipType(String membershipType) {
        if (!membershipType.equals("Silver") &&
            !membershipType.equals("Gold") &&
            !membershipType.equals("Platinum"))
            throw new IllegalArgumentException("Tipe Membership tidak valid!");
        this.membershipType = membershipType;
    }
}
