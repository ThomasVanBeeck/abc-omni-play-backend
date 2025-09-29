package be.abcgroep.omniplay_backend.config;

import be.abcgroep.omniplay_backend.activity_type.ActivityTypeEntity;
import be.abcgroep.omniplay_backend.activity_type.ActivityTypePort;
import be.abcgroep.omniplay_backend.xp_mapping.XpMappingEntity;
import be.abcgroep.omniplay_backend.xp_mapping.XpMappingPort;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(XpMappingPort xpMappingPort, ActivityTypePort activityTypePort) {
        return args -> {

            if (xpMappingPort.count() == 0) {
                xpMappingPort.save(new XpMappingEntity("Win", (short) 80, false));
                xpMappingPort.save(new XpMappingEntity("Loss", (short) 10, false));
                xpMappingPort.save(new XpMappingEntity("Draw", (short) 30, false));
                xpMappingPort.save(new XpMappingEntity("1st", (short) 100, true));
                xpMappingPort.save(new XpMappingEntity("2nd", (short) 80, true));
                xpMappingPort.save(new XpMappingEntity("3rd", (short) 60, true));
                xpMappingPort.save(new XpMappingEntity("4th", (short) 30, true));
                xpMappingPort.save(new XpMappingEntity("5th", (short) 20, true));
                xpMappingPort.save(new XpMappingEntity("6th", (short) 15, true));
                xpMappingPort.save(new XpMappingEntity("7th", (short) 10, true));
                xpMappingPort.save(new XpMappingEntity("8th", (short) 10, true));
                xpMappingPort.save(new XpMappingEntity("9th", (short) 10, true));
                xpMappingPort.save(new XpMappingEntity("10th", (short) 10, true));
                xpMappingPort.save(new XpMappingEntity("11th", (short) 10, true));
                xpMappingPort.save(new XpMappingEntity("12th", (short) 10, true));
                xpMappingPort.save(new XpMappingEntity("Other", (short) 10, true));
            }

            if (activityTypePort.count() == 0) {
                activityTypePort.save(new ActivityTypeEntity(1L, "Darts, 2 players", (short) 2, (short) 2, (short) 30, false, (short) 2, false));
                activityTypePort.save(new ActivityTypeEntity(2L, "Darts, unlimited, ranked", (short) 2, (short) 12, (short) 50, true, (short) 0, false));
                activityTypePort.save(new ActivityTypeEntity(3L, "Darts, 2 teams!", (short) 4, (short) 12, (short) 30, false, (short) 2, false));
                activityTypePort.save(new ActivityTypeEntity(4L, "Karting, large group", (short) 8, (short) 20, (short) 60, true, (short) 0, false));
                activityTypePort.save(new ActivityTypeEntity(5L, "Karting, small group", (short) 2, (short) 12, (short) 60, true, (short) 0, false));
                activityTypePort.save(new ActivityTypeEntity(6L, "Karting, 2 teams", (short) 4, (short) 20, (short) 60, false, (short) 2, false));
                activityTypePort.save(new ActivityTypeEntity(7L, "Karting, 4 teams", (short) 4, (short) 20, (short) 60, false, (short) 4, false));
                activityTypePort.save(new ActivityTypeEntity(8L, "Foosball, 2 teams", (short) 2, (short) 8, (short) 20, false, (short) 2, false));
                activityTypePort.save(new ActivityTypeEntity(9L, "Other, 2 teams", (short) 2, (short) 60, (short) 60, false, (short) 2, false));
                activityTypePort.save(new ActivityTypeEntity(10L, "Other, 4 teams", (short) 4, (short) 60, (short) 75, false, (short) 4, false));
                activityTypePort.save(new ActivityTypeEntity(11L, "Other, 8 teams", (short) 8, (short) 60, (short) 90, false, (short) 4, false));
                activityTypePort.save(new ActivityTypeEntity(12L, "Other, ranked", (short) 2, (short) 60, (short) 60, true, (short) 0, false));
            }

        };
    }
}
