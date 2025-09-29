package be.abcgroep.omniplay_backend.score.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IncomingScoreDTO {
    private long userId;
    private String result;
}
