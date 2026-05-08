package ma.abdelali.digitalbanking.dtos;

import lombok.*;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatRequest {
    private String message;
    private String conversationId;
}
