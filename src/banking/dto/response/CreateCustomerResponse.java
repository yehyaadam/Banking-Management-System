package banking.dto.response;

import lombok.*;
import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@ToString
public class CreateCustomerResponse {
    private final UUID customerID;
    private final String fullName;
    private final String email;
    private final String phone;
}
