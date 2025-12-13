package com.itheima.exception;

import com.itheima.domain.Result;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Objects;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 业务异常
     */
    @ExceptionHandler(BizException.class)
    public Result<?> handleBizException(BizException e) {
        return Result.error(e.getMessage(), null);
    }

    /**
     * 拦截参数校验异常
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<?> handleValidationExceptions(MethodArgumentNotValidException ex) {
        ex.printStackTrace();
        String msg = Objects.requireNonNull(ex.getBindingResult().getFieldError()).getDefaultMessage();
        return Result.error(msg, null);
    }

    /**
     * 兜底异常（防止系统直接 500）
     */
    @ExceptionHandler(Exception.class)
    public Result<Exception> handleException(Exception e) {
        e.printStackTrace();
        return Result.error("系统异常，请稍后再试", null);
    }
}
