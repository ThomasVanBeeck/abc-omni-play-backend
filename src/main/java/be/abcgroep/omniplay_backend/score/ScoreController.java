package be.abcgroep.omniplay_backend.score;

import be.abcgroep.omniplay_backend.score.DTO.IncomingScoreDTO;
import be.abcgroep.omniplay_backend.score.DTO.ScoreDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("v1/api/score")
public class ScoreController {

    private final ScoreService scoreService;

    @Autowired
    public ScoreController(ScoreService scoreService) {
        this.scoreService = scoreService;
    }

    @GetMapping("/{userId}/{activityId}")
    public ResponseEntity<ScoreDTO> getByUserIdByActivityId(
            @PathVariable Long userId,
            @PathVariable Long activityId) {
        return scoreService.findByUserIdAndActivityId(userId, activityId)
                .map(ScoreMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{activityId}")
    public ResponseEntity<?> newScores(@AuthenticationPrincipal Jwt jwt,
                                       @RequestBody List<IncomingScoreDTO> scoreList,
                                       @PathVariable Long activityId){
        String objectId = jwt.getClaim("oid");
        try {
            scoreService.newScores(scoreList, objectId, activityId);
            return ResponseEntity.ok().build();
        } catch (
        ResponseStatusException e) {
            return ResponseEntity.status(e.getStatusCode()).body(e.getReason());
        }
    }
}