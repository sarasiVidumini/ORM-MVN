package entity;


import jakarta.persistence.*;

import java.math.BigDecimal;


@Entity
@Table(name = "customer_table")

public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Embedded

    private FullName fullName;

    @Transient
    private String debitCardNumber;

    @Lob
    private String address;

    private BigDecimal price;


    @Column(name = "customer_name" , nullable = false)
    private String name;


    public Customer() {}

    public Customer(int id , String name , FullName fullName, String debitCardNumber, String address, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.fullName = fullName;
        this.debitCardNumber = debitCardNumber;
        this.address = address;
        this.price = price;

    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public FullName getFullName() {
        return fullName;
    }
    public void setFullName(FullName fullName) {
        this.fullName = fullName;
    }
    public String getDebitCardNumber() {
        return debitCardNumber;
    }
    public void setDebitCardNumber(String debitCardNumber) {
        this.debitCardNumber = debitCardNumber;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public BigDecimal getPrice() {
        return price;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }


}
