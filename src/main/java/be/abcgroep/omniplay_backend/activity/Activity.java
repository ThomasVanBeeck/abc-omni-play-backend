package be.abcgroep.omniplay_backend.activity;

import be.abcgroep.omniplay_backend.activity_type.ActivityType;
import be.abcgroep.omniplay_backend.user.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Activity {

    private Long id;
    private User owner;
    private ActivityType activityType;
    private Long competitionId = null;
    private String name;
    private String category;
    private String description;
    private LocalDate activityDate;
    private LocalDate deadlineDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private ActivityStatus activityStatus = ActivityStatus.OPEN;
    private List<User> participants = new ArrayList<>();
}