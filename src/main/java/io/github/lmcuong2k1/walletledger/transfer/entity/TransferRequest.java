package io.github.lmcuong2k1.walletledger.transfer.entity;

import io.github.lmcuong2k1.walletledger.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity(name = "TransferRequest")
@Table(name = "transfer_requests",uniqueConstraints = @UniqueConstraint(name = "uq_transfer_user_key",columnNames = {"request_user_id","idempotency_key"}))
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TransferRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "reference_id",unique = true,nullable = false)
    private String referenceId;

    @Column(name = "request_hash",nullable = false)
    private String requestHash;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "request_user_id",referencedColumnName = "id",nullable = false)
    private User requestUser;

    @Column(name = "idempotency_key",nullable = false)
    private String idempotencyKey;

    @Column(name = "created_at")
    @CreationTimestamp
    private Instant createdAt;

    public TransferRequest(String referenceId, String requestHash, User requestUser, String idempotencyKey) {
        this.referenceId = referenceId;
        this.requestHash = requestHash;
        this.requestUser = requestUser;
        this.idempotencyKey = idempotencyKey;
    }
}
