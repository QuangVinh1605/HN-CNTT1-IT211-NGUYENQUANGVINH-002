package re.edu.hackathon.dto.response;

import lombok.Data;
import re.edu.hackathon.entity.contains.Enums;

@Data
public class GamingGearResponseDto {
    private Long id;
    private String productName;
    private String serialCode;
    private Double price;
    private Enums type;
}