
import domain.Member;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADMIN
 */
class PremiumMember extends Member {
       private static final double PREMIUM_FINE_PER_DAY = 2000.0; 

    public PremiumMember(String memberId, String fullName) {
        super(memberId, fullName);
        this.maxBorrowLimit = 15; 
    }

    @Override
    public double calculateFine(int overdueDays) {
        return overdueDays > 0 ? overdueDays * PREMIUM_FINE_PER_DAY : 0.0;
    }
}