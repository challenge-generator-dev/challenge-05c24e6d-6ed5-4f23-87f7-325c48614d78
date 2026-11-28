package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private double amount;

    @Column(nullable = false)
    private int term;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private String status;

    public Product(double amount, int term, String type) {
        this.id = UUID.randomUUID();
        this.amount = amount;
        this.term = term;
        this.type = type;
        this.status = "PENDING";
    }

    public void approve() {
        this.status = "APPROVED";
    }

    public void reject() {
        this.status = "REJECTED";
    }

    public boolean isValid() {
        return amount > 0 && term > 0 && type != null && !type.isBlank();
    }
}