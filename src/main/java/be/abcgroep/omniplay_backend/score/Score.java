package be.abcgroep.omniplay_backend.score;


import be.abcgroep.omniplay_backend.activity.Activity;
import be.abcgroep.omniplay_backend.user.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Score {
    public Score(User user, Activity activity, String result, short xpEarned, LocalDate scoreDate) {
        this.user = user;
        this.activity = activity;
        this.result = result;
        this.xpEarned = xpEarned;
        this.scoreDate = scoreDate;
    }

    private Long id;
    private User user;
    private Activity activity;
    private String result;
    private short xpEarned;
    private LocalDate scoreDate;
}