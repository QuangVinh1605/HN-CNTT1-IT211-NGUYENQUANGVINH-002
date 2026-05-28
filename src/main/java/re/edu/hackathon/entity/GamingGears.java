package re.edu.hackathon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;
import re.edu.hackathon.entity.contains.Enums;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class GamingGears {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "ten thiet bi khong duoc de trong")
    private String productName;
    @NotBlank(message = "ma san pham khong duoc de trong")
    private String serialCode;
    @NotNull
    @Positive(message = "gia cua san pham phai >0")
    private Double price;
    @NotNull
    @Enumerated(EnumType.STRING)
    private Enums type;
    @NotNull
    private Boolean isDeleted = false;
}