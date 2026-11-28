package dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateProductRequest {
    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    private Double amount;

    @NotNull(message = "Term is required")
    @Positive(message = "Term must be positive")
    private Integer term;

    @NotNull(message = "Type is required")
    @Size(min = 3, max = 50, message = "Type must be between 3 and 50 characters")
    private String type;

    public boolean isValid() {
        return amount != null && amount > 0 &&
               term != null && term > 0 &&
               type != null && !type.trim().isEmpty();
    }

    public String validate() {
        if (amount == null || amount <= 0) {
            return "Amount must be a positive number";
        }
        if (term == null || term <= 0) {
            return "Term must be a positive number";
        }
        if (type == null || type.trim().isEmpty()) {
            return "Type is required and cannot be empty";
        }
        if (type.length() < 3 || type.length() > 50) {
            return "Type must be between 3 and 50 characters";
        }
        return null;
    }
}