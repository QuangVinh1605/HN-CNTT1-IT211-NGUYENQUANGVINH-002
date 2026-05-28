package re.edu.hackathon.dto.request;

import jakarta.validation.constraints.Positive;
import lombok.Data;
import re.edu.hackathon.entity.contains.Enums;

@Data
public class GamingGearsPatchDto {
    private String productName;
    private String serialCode;
    @Positive(message = "Giá phải lớn hơn 0")
    private Double price;
    private Enums type;
}