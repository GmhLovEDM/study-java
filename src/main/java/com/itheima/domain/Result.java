package com.itheima.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {

    private Integer code;
    private T data;
    private String message;

    public static <E> Result<E> success(E data) {
        return new Result<>(200, data, "操作成功");
    }

    public static <E> Result<E> success() {
        return new Result<>(200, null, "操作成功");
    }

    public static <E> Result<E> error(String message, E data){
        return new Result<>(500, data, message);
    }
}
