package co.edu.ustavillavo.garbage_collector.dto.response;

import java.time.Instant;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {

    private boolean succes;
    private String massage;
    private int code;
    private List<String> errors;
    private T data;
    private Instant timestamp;
    private String path;

    public static <T> ApiResponse<T> success(String massage, int code, T data, String path) {
        return ApiResponse.<T>builder()
                .succes(true)
                .massage(massage)
                .code(code)
                .errors(List.of())
                .data(data)
                .timestamp(Instant.now())
                .path(path)
                .build();
    }

    public static <T> ApiResponse<T> error(String massage, int code, List<String> errors, String path) {
        return ApiResponse.<T>builder()
                .succes(false)
                .massage(massage)
                .code(code)
                .errors(errors)
                .data(null)
                .timestamp(Instant.now())
                .path(path)
                .build();
    }
}