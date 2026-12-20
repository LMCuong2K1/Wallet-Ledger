package io.github.lmcuong2k1.walletledger.common.error;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@AllArgsConstructor
public enum ErrorCode {
//    BAD_REQUEST(400,"Bad Request!"),
    VALIDATION_FAILED(400,"Validation Failed!"),
    SELF_TRANSFER(400,"Self Transfer!"),

    UNAUTHORIZED(401,"Unauthorized!!"),

    ACCOUNT_LOCKED(403,"Account Locked!"),

//    NOT_FOUND(404,"Not Found!"),
    RECIPIENT_NOT_FOUND(404,"Recipient Not Found!"),

    EMAIL_TAKEN(409,"Email Is Taken!"),
    IDEMPOTENCY_CONFLICT(409,"Idempotency Conflict!"),

    INSUFFICIENT_FUNDS(422,"Số dư của bạn không đủ!"),
    INTERNAL_ERROR(500,"Internet Server Error!");
//    NOT_IMPLEMENTED(501,"Not Implemented!"),
//    BAD_GATEWAY(502,"Bad Gateway!");

    private final int statusCode;
    private final String description;
}
