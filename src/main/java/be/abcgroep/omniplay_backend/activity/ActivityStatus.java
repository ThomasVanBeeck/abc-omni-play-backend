package be.abcgroep.omniplay_backend.activity;

import com.fasterxml.jackson.annotation.JsonCreator;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public enum ActivityStatus {
    OPEN,
    FULL,
    CLOSED,
    CANCELLED;


    @JsonCreator
    public static ActivityStatus fromString(String status) {
        try {
            return ActivityStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid status value");
        }
    }
}
