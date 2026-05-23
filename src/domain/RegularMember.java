/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author ADMIN
 */

  class RegularMember extends Member {
    private static final double STANDARD_FINE_PER_DAY = 5000.0; // 5k/ngày

    public RegularMember(String memberId, String fullName) {
        super(memberId, fullName);
        this.maxBorrowLimit = 5; 
    }

    @Override
    public double calculateFine(int overdueDays) {
        return overdueDays > 0 ? overdueDays * STANDARD_FINE_PER_DAY : 0.0;
    }
} 
   