/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author ADMIN
 */
public class Book {
    private String bookId; 
    private String title;
    private String author; 
    private int totalQuantity; 
    private int availableQuantity;
    
    public Book(String bookId, String title, String author, int totalQuantity) throws IllegalAccessException {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID khong duoc rong!");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Tieu de sach khong duoc rong!");
        }
        if (totalQuantity < 0) {
            throw new IllegalAccessException("So luong tong khong the am!");
        }
        
        this.bookId = bookId; 
        this.title = title; 
        this.author = author; 
        this.totalQuantity = totalQuantity;
        this.availableQuantity = availableQuantity; 
             
    }
      public void rentCopy() {
        if (!isAvailable()) {
            throw new IllegalStateException("Sách đã hết trong kho, không thể cho mượn!");
        }
        this.availableQuantity--;
       } 
      
    public void returnCopy() {
        if (this.availableQuantity >= this.totalQuantity) {
            throw new IllegalStateException("Lỗi logic: Số sách trả vượt quá số lượng tổng!");
        }
        this.availableQuantity++;
    }

    public boolean isAvailable() {
        return this.availableQuantity > 0;
    }

    // Chỉ cung cấp Getter, tuyệt đối không tạo Setter cho bookId và availableQuantity
    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public int getAvailableQuantity() { return availableQuantity; }
        
    
}
