package re.edu.hackathon.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import re.edu.hackathon.entity.contains.Enums;

@Data
public class GamingGearsRequestDto {
    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String productName;

    @NotBlank(message = "Serial code không được để trống")
    private String serialCode;

    @NotNull(message = "Giá không được để trống")
    @Positive(message = "Giá phải lớn hơn 0")
    private Double price;

    @NotNull(message = "Loại thiết bị không được để trống")
    private Enums type;
}