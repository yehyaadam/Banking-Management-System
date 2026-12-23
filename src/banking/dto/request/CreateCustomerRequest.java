package banking.dto.request;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CreateCustomerRequest {

    @NotBlank
    String fullName;

    @Email
    @NotBlank
    String email;

    @NotBlank
    String phone;
}
