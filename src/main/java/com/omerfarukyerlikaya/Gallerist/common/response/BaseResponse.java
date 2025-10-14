package com.omerfarukyerlikaya.Gallerist.common.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ser.Serializers;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class BaseResponse<T> {

    public static final BaseResponse<Void> SUCCESS = createSuccess();

    @Builder.Default
    private LocalDateTime time = LocalDateTime.now();

    private HttpStatus httpStatus;

    private Boolean isSucces;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T response;

    public static <T> BaseResponse<T> successOf(final T response){

        return BaseResponse.<T>builder()
                .httpStatus(HttpStatus.OK)
                .isSucces(true)
                .response(response).build();
    }

    public static <T> BaseResponse<Void> createSuccess(){
        return BaseResponse.<Void>builder()
                .httpStatus(HttpStatus.OK)
                .isSucces(true)
                .build();
    }
}
