/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author ADMIN
 */
public abstract class Member {
    private final String memberId;
    private String fullName;
    private int borrowedCount;
    protected int maxBorrowLimit; // Được thiết lập cụ thể ở lớp con

    public Member(String memberId, String fullName) {
        if (memberId == null || memberId.trim().isEmpty() || fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Thông tin tài khoản không được rỗng!");
        }
        this.memberId = memberId;
        this.fullName = fullName;
        this.borrowedCount = 0;
    }

    public boolean canBorrow() {
        return this.borrowedCount < this.maxBorrowLimit;
    }

    public void incrementBorrowed() {
        if (!canBorrow()) {
            throw new IllegalStateException("Thành viên đã đạt giới hạn mượn sách tối đa!");
        }
        this.borrowedCount++;
    }

    public void decrementBorrowed() {
        if (this.borrowedCount <= 0) {
            throw new IllegalStateException("Lỗi logic: Số lượng sách mượn không thể giảm xuống dưới 0!");
        }
        this.borrowedCount--;
    }

    // Phương thức trừu tượng để triển khai tính Đa hình
    public abstract double calculateFine(int overdueDays);

    public String getMemberId() { return memberId; }
    public int getBorrowedCount() { return borrowedCount; }
}
