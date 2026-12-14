package io.github.lmcuong2k1.walletledger.ledger;

import io.github.lmcuong2k1.walletledger.user.User;
import io.github.lmcuong2k1.walletledger.wallet.Wallet;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity(name = "WalletTransaction")
@Table(name = "wallet_transactions",indexes = @Index(name = "idx_wtx_reference",columnList = "reference_id"))
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WalletTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wallet_id",referencedColumnName = "id",nullable = false)
    private Wallet wallet;

    @Column(name = "reference_id", nullable = false)
    private String referenceId;

    @Column(name = "transaction_type",length = 20,nullable = false)
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    @Column(name = "direction",length = 20,nullable = false)
    @Enumerated(EnumType.STRING)
    private Direction direction;

    @Column(name = "amount",nullable = false)
    private Long amount;

    @Column(name = "balance_before", nullable = false)
    private Long balanceBefore;

    @Column(name = "balance_after",nullable = false)
    private Long balanceAfter;

    @Column(name = "created_at")
    @CreationTimestamp
    private Instant createdAt;

    @Column(name = "description")
    private String description;

    public WalletTransaction(Wallet wallet, String referenceId, TransactionType transactionType, Direction direction, Long amount, Long balanceBefore, Long balanceAfter, String description) {
        this.wallet = wallet;
        this.referenceId = referenceId;
        this.transactionType = transactionType;
        this.direction = direction;
        this.amount = amount;
        this.balanceBefore = balanceBefore;
        this.balanceAfter = balanceAfter;
        this.description = description;
    }
}
