package recruitment.dev.employeeservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.Instant;

@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class CompanyDto {
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;
    @NotBlank @Size(max = 160) private String name;
    @Size(max = 180) private String slug;
    @Email @Size(max = 180) private String email;
    @Size(max = 30) private String phone;
    @Size(max = 500) private String address;
    @Size(max = 500) private String website;
    @Size(max = 1000) private String logoUrl;
    @Size(max = 3000) private String description;
    private boolean active;
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Instant createdAt;
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Instant updatedAt;
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long hrCount;
}
