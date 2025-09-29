package be.abcgroep.omniplay_backend.activity_type;

import be.abcgroep.omniplay_backend.activity_type.DTO.ActivityTypeDTO;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("v1/api/activity-types")
public class ActivityTypeController {

    private final ActivityTypeService activityTypeService;

    public ActivityTypeController(ActivityTypeService activityTypeService) {
        this.activityTypeService = activityTypeService;
    }

    @GetMapping("/")
    public ResponseEntity<List<ActivityTypeDTO>> findAll() {
    List<ActivityType> domainList = activityTypeService.findAll(Sort.by(Sort.Direction.ASC, "name"));
    List<ActivityTypeDTO> dtoList = ActivityTypeMapper.listToDTO(domainList);
    return ResponseEntity.ok(dtoList);
    }
}