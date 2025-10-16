package com.learning.oops;
class LibraryAccount {
    private String memberId;
    private String memberName;
    private int booksIssued;

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public int getBooksIssued() {
        return booksIssued;
    }

    public void issueBook() {
        if (booksIssued < 5) {
            booksIssued++;
            System.out.println("Book issued. Total books: " + booksIssued);
        } else {
            System.out.println("Cannot issue more books. Limit reached.");
        }
    }

    public void returnBook() {
        if (booksIssued > 0) {
            booksIssued--;
            System.out.println("Book returned. Total books: " + booksIssued);
        } else {
            System.out.println("No books to return.");
        }
    }
}

public class EncapsulationDemo  {
    public static void main(String[] args) {
        LibraryAccount account = new LibraryAccount();
        account.setMemberId("LIB789");
        account.setMemberName("Sarah");

        account.issueBook();
        account.issueBook();
        account.returnBook();

        System.out.println("Member ID: " + account.getMemberId());
        System.out.println("Member Name: " + account.getMemberName());
        System.out.println("Books Issued: " + account.getBooksIssued());
    }
}

/*
 * output
 * 
 * Book issued. Total books: 1 Book issued. Total books: 2 Book returned. Total books: 1
 * Member ID: LIB789 Member Name: Sarah Books Issued: 1
 */