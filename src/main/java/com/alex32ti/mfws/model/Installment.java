// package com.alex32ti.mfws.model;

// import java.math.BigDecimal;
// import java.time.LocalDate;

// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.ManyToOne;
// import jakarta.persistence.Table;
// import lombok.AllArgsConstructor;
// import lombok.Getter;
// import lombok.NoArgsConstructor;
// import lombok.Setter;

// @Getter
// @Setter
// @NoArgsConstructor
// @AllArgsConstructor
// @Table(name = "installments")
// public class Installment {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @ManyToOne
//     private CreditRequest creditRequest;

//     private Integer number;               // Installment ID
//     public BigDecimal amount;                  // Total installment amount
//     public BigDecimal principal;               // Portion of the installment that reduces the outstanding balance
//     public BigDecimal interest;                // Portion of the installment that is interest
//     public LocalDate dueDate;  

// }
