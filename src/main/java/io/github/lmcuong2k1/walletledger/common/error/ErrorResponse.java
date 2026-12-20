package io.github.lmcuong2k1.walletledger.common.error;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
public record ErrorResponse(
        String code,
        String message,
        Instant timestamp,
        String path,
        Map<String,String> fieldErrors
) {
    ErrorResponse(String code,String message,String path,Map<String,String> fieldErrors) {
        this(code,message, Instant.now(), path, fieldErrors);
    }
}
