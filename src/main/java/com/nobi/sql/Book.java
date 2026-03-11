/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nobi.sql;

/**
 *
 * @author Admin
 */
public class Book {
    public String Book_ID, Book_name, Book_author, Publisher, Publish_date, Import_date;
    public float Price; 

    public Book(String Book_ID, String Book_name, String Book_author, String Publisher, String Publish_date, String Import_date, float Price) {
        this.Book_ID = Book_ID;
        this.Book_name = Book_name;
        this.Book_author = Book_author;
        this.Publisher = Publisher;
        this.Publish_date = Publish_date;
        this.Import_date = Import_date;
        this.Price = Price;
    }

    public String getBook_ID() {
        return Book_ID;
    }

    public void setBook_ID(String Book_ID) {
        this.Book_ID = Book_ID;
    }

    public String getBook_name() {
        return Book_name;
    }

    public void setBook_name(String Book_name) {
        this.Book_name = Book_name;
    }

    public String getBook_author() {
        return Book_author;
    }

    public void setBook_author(String Book_author) {
        this.Book_author = Book_author;
    }

    public String getPublisher() {
        return Publisher;
    }

    public void setPublisher(String Publisher) {
        this.Publisher = Publisher;
    }

    public String getPublish_date() {
        return Publish_date;
    }

    public void setPublish_date(String Publish_date) {
        this.Publish_date = Publish_date;
    }

    public String getImport_date() {
        return Import_date;
    }

    public void setImport_date(String Import_date) {
        this.Import_date = Import_date;
    }

    public float getPrice() {
        return Price;
    }

    public void setPrice(float Price) {
        this.Price = Price;
    }
}

