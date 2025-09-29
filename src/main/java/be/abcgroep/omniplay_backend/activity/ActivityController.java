package be.abcgroep.omniplay_backend.activity;

import be.abcgroep.omniplay_backend.activity.DTO.*;
import be.abcgroep.omniplay_backend.score.Score;
import be.abcgroep.omniplay_backend.score.ScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("v1/api/activity")
public class ActivityController {

    private final ActivityService activityService;
    private final ScoreService scoreService;

    @Autowired
    public ActivityController(ActivityService activityService, ScoreService scoreService) {
        this.activityService = activityService;
        this.scoreService = scoreService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ActivityDTO> getById(@PathVariable Long id) {
        return activityService.findById(id)
                .map(activity -> ResponseEntity.ok(ActivityMapper.toDTO(activity)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/detailed/{id}")
    public ResponseEntity<ActivityDetailedDTO> getDetailedById(@PathVariable Long id) {
        return activityService.findById(id)
                .map(activity -> ResponseEntity.ok(ActivityMapper.toDetailedDTO(activity)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/scoreform/{id}")
    public ResponseEntity<ActivityScoreFormDTO> getScoreFormById(@PathVariable Long id) {
        return activityService.findById(id)
                .map(activity -> ResponseEntity.ok(ActivityMapper.toScoreFormDTO(activity)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user-open-full/{userId}")
    public ResponseEntity<Page<ActivityDTO>> getOpenFullForUser(
            @PathVariable Long userId,
            Pageable pageable) {
        Page<Activity> domainPage = activityService.findOpenFullActivitiesByUserId(userId, pageable);
        List<ActivityDTO> dtoActivities = ActivityMapper.listToDTO(domainPage.getContent());
        Page<ActivityDTO> pageResult = new PageImpl<>(dtoActivities, pageable, domainPage.getTotalElements());
        return ResponseEntity.ok(pageResult);
    }

    @GetMapping("/user-closed-scores/{userId}")
    public ResponseEntity<Page<ActivityResultDTO>> getClosedForUserAndScores(
            @PathVariable Long userId,
            Pageable pageable) {

        Page<Activity> domainPage = activityService.findClosedActivitiesByUserId(userId, pageable);
        List<Activity> activities = domainPage.getContent();
        List<ActivityResultDTO> dtoActivitiesWithResults = new ArrayList<>();

        for (Activity activity : activities) {
            String activityResult = scoreService.findByUserIdAndActivityId(userId, activity.getId())
                    .map(Score::getResult)
                    .orElse(null);
            if(activityResult != null) {
            ActivityResultDTO resultDTO = ActivityMapper.withResultToDTO(activity, activityResult);
            dtoActivitiesWithResults.add(resultDTO);
            }
        }

        Page<ActivityResultDTO> pageResult = new PageImpl<>(dtoActivitiesWithResults, pageable, dtoActivitiesWithResults.size());
        return ResponseEntity.ok(pageResult);
    }

    @GetMapping("/all-upcoming/")
    public ResponseEntity<Page<ActivityDTO>> getUpcomingActivities(
            Pageable pageable) {
        Page<Activity> domainPage = activityService.findUpcomingActivities(pageable);
        List<ActivityDTO> dtoActivities = ActivityMapper.listToDTO(domainPage.getContent());
        Page<ActivityDTO> pageResult = new PageImpl<>(dtoActivities, pageable, domainPage.getTotalElements());
        return ResponseEntity.ok(pageResult);
    }

    @PostMapping("/{activityId}/join")
    public ResponseEntity<?> joinActivity(@AuthenticationPrincipal Jwt jwt, @PathVariable Long activityId, @RequestBody Long userId) {
        String objectId = jwt.getClaim("oid");
        try {
            activityService.joinActivity(activityId, userId, objectId);
            return ResponseEntity.ok().build();
        } catch (ResponseStatusException e) {
            return ResponseEntity.status(e.getStatusCode()).body(e.getReason());
        }
    }

    @PostMapping("/{activityId}/leave")
    public ResponseEntity<?> leaveActivity(@AuthenticationPrincipal Jwt jwt, @PathVariable Long activityId, @RequestBody Long userId) {
        String objectId = jwt.getClaim("oid");
        try {
            activityService.leaveActivity(activityId, userId, objectId);
            return ResponseEntity.ok().build();
        } catch (ResponseStatusException e) {
            return ResponseEntity.status(e.getStatusCode()).body(e.getReason());
        }
    }



    @PostMapping("/new")
    public ResponseEntity<?> newActivity(@AuthenticationPrincipal Jwt jwt, @RequestBody ActivityIncomingDTO dto) {
        String objectId = jwt.getClaim("oid");
        try {
            activityService.newActivity(dto, objectId);
            return ResponseEntity.ok().build();
        } catch (ResponseStatusException e) {
            return ResponseEntity.status(e.getStatusCode()).body(e.getReason());
        }
    }

    @PutMapping("/{activityId}/edit")
    public ResponseEntity<?> editActivity(@AuthenticationPrincipal Jwt jwt, @PathVariable Long activityId, @RequestBody ActivityIncomingDTO dto) {
        String objectId = jwt.getClaim("oid");
        try {
            activityService.editActivity(activityId, dto, objectId);
            return ResponseEntity.ok().build();
        } catch (ResponseStatusException e) {
            return ResponseEntity.status(e.getStatusCode()).body(e.getReason());
        }
    }

    @PatchMapping("/{activityId}")
    public ResponseEntity<?> cancelActivity(@AuthenticationPrincipal Jwt jwt, @PathVariable Long activityId, @RequestBody Map<String, String> requestBody) {
        String objectId = jwt.getClaim("oid");
        String statusString = requestBody.get("status");
        ActivityStatus status = ActivityStatus.fromString(statusString);
        try {
            activityService.cancelActivity(activityId, status, objectId);
            return ResponseEntity.ok().build();
        } catch (ResponseStatusException e) {
            return ResponseEntity.status(e.getStatusCode()).body(e.getReason());
        }
    }

    @PostMapping("/{activityId}/kick-user")
    public ResponseEntity<?> kickUserFromActivity(@AuthenticationPrincipal Jwt jwt, @PathVariable Long activityId, @RequestBody Long userId) {
        String objectId = jwt.getClaim("oid");
        try {
            activityService.kickUserFromActivity(activityId, userId, objectId);
            return ResponseEntity.ok().build();
        } catch (ResponseStatusException e) {
            return ResponseEntity.status(e.getStatusCode()).body(e.getReason());
        }
    }
}