package io.github.lmcuong2k1.walletledger.common.error;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handlerBusinessException(BusinessException businessException, HttpServletRequest request) {
        ErrorCode errorCode = businessException.getErrorCode();
        ErrorResponse body = new ErrorResponse(
                errorCode.name(),
                errorCode.getDescription(),
                request.getRequestURI(),
                null
        );
        return ResponseEntity.status(errorCode.getStatusCode()).body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handlerValidation(MethodArgumentNotValidException methodArgumentNotValidException, HttpServletRequest httpServletRequest) {
        Map<String, String> fieldErrors = new HashMap<>();
        for (FieldError fieldError : methodArgumentNotValidException.getBindingResult().getFieldErrors()) {
            String keyErr = fieldError.getField();
            String valueErr = fieldError.getDefaultMessage();
            fieldErrors.put(keyErr, valueErr);
        }
        ErrorResponse body = new ErrorResponse(
                ErrorCode.VALIDATION_FAILED.name(),
                ErrorCode.VALIDATION_FAILED.getDescription(),
                httpServletRequest.getRequestURI(),
                fieldErrors
        );
        return ResponseEntity.status(ErrorCode.VALIDATION_FAILED.getStatusCode()).body(body);
    }

    @ExceptionHandler(MissingRequestHeaderException.class)
    public ResponseEntity<ErrorResponse> handleMissingHeader(MissingRequestHeaderException missingRequestHeaderException,HttpServletRequest httpServletRequest){

        String headerName = missingRequestHeaderException.getHeaderName();
        Map<String,String> fieldErrors = Map.of(
                headerName,"Thiếu header bắt buộc!"
        );
        log.warn("Thiếu header cần thiết '{}' tại {}",headerName,httpServletRequest.getRequestURI());
        ErrorResponse body = ErrorResponse.builder().fieldErrors(fieldErrors)
                .code(ErrorCode.VALIDATION_FAILED.name()).message(ErrorCode.VALIDATION_FAILED.getDescription()).path(httpServletRequest.getRequestURI()).timestamp(Instant.now()).build();
        return ResponseEntity.status(ErrorCode.VALIDATION_FAILED.getStatusCode()).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnknown(Exception exception,HttpServletRequest httpServletRequest){
        log.error("Lỗi không mong đợi tại {}",httpServletRequest.getRequestURI(),exception);
        return ResponseEntity.status(ErrorCode.INTERNAL_ERROR.getStatusCode()).body(new ErrorResponse(ErrorCode.INTERNAL_ERROR.name(),ErrorCode.INTERNAL_ERROR.getDescription(),httpServletRequest.getRequestURI(),null));
    }
}
