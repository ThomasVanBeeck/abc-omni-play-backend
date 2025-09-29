INSERT INTO USER_TABLE (email, first_name, last_name, app_role, experience_points)
VALUES
('eric.cartman@southpark.com', 'Eric', 'Cartman', 'USER', 0),
('stan.marsh@southpark.com', 'Stan', 'Marsh', 'USER', 0),
('kyle.broflovski@southpark.com', 'Kyle', 'Broflovski', 'USER', 0),
('kenny.mccormick@southpark.com', 'Kenny', 'McCormick', 'USER', 0),
('thomas.vanbeeck@cereus.be', 'Thomas', 'Van Beeck', 'SUPERADMIN', 0),
('wendy.testaburger@testburgers.com', 'Wendy', 'Testaburger', 'USER', 0),
('butters.stotch@southpark.com', 'Butters', 'Stotch', 'USER', 0),
('randy.marsh@southpark.com', 'Randy', 'Marsh', 'USER', 0),
('bebe.stevens@southpark.com', 'Bebe', 'Stevens', 'USER', 0),
('heidi.turner@southpark.com', 'Heidi', 'Turner', 'USER', 0),
('shelley.marsh@southpark.com', 'Shelley', 'Marsh', 'USER', 0)

-- Random activiteit types toevoegen
INSERT INTO ACTIVITY_TYPE_TABLE (name, min_participants, max_participants, duration, has_ranking, teams_per_activity, is_deleted)
VALUES
('Yoga Class', 5, 30, 60, true, 1, false),
('Cooking Workshop', 3, 20, 120, true, 1, false),
('Coding Bootcamp', 10, 50, 180, true, 2, false),
('Team Meeting', 5, 30, 60, false, 1, false),
('Art Exhibition', 10, 50, 120, false, 3, false),
('Photography Workshop', 5, 20, 180, true, 1, false),
('Dance Class', 5, 20, 90, true, 1, false),
('Music Production Workshop', 5, 30, 120, true, 1, false),
('Networking Event', 20, 100, 120, false, 1, false),
('Mindfulness Session', 5, 20, 90, false, 1, false),
('Cooking Competition', 3, 20, 180, true, 2, false),
('Startup Pitch Event', 5, 20, 120, true, 1, false),
('Weekend Getaway', 10, 50, 480, false, 5, false),
('Writing Workshop', 5, 20, 180, false, 1, false),
('Health Seminar', 10, 50, 120, false, 3, false),
('Charity Run', 10, 200, 120, false, 5, false),
('Tech Talk', 10, 50, 120, false, 1, false),
('Sustainability Workshop', 5, 20, 180, false, 1, false),
('Public Speaking Course', 5, 20, 180, false, 1, false),
('Startup Accelerator Program', 10, 60, 600, false, 3, false),
('Team Building Event', 10, 50, 240, false, 5, false),
('Film Screening', 10, 100, 180, false, 3, false),
('Language Exchange', 5, 20, 120, false, 1, false),
('Photography Contest', 5, 30, 180, true, 1, false);

-- Random activiteiten toevoegen
INSERT INTO ACTIVITY_TABLE (owner_id, activity_type_id, competition_id, name, category, description, activity_date, deadline_date, start_time, end_time, status)
VALUES
(1, 1, 1, 'Yoga Class A', 'Health & Fitness', 'A relaxing yoga session to improve flexibility and reduce stress.', '2025-04-01', '2025-04-01', '08:00:00', '09:00:00', 'OPEN'),
(6, 2, 2, 'Cooking Workshop', 'Education', 'A workshop for learning new cooking skills and recipes.', '2025-04-02', '2025-04-02', '10:00:00', '12:00:00', 'FULL'),
(3, 3, NULL, 'Coding Bootcamp xyz', 'Education', 'An intensive coding bootcamp for software development.', '2025-04-05', '2025-04-07', '09:00:00', '17:00:00', 'CLOSED'),
(4, 1, NULL, 'Team Meeting 001', 'Business', 'A meeting to discuss project progress and future steps.', '2025-04-06', '2025-04-06', '13:00:00', '14:00:00', 'OPEN');

-- Activiteiten voor user_id = 5
INSERT INTO ACTIVITY_TABLE (owner_id, activity_type_id, competition_id, name, category, description, activity_date, deadline_date, start_time, end_time, status)
VALUES
(5, 1, NULL, 'Yoga Class B', 'Health & Fitness', 'A relaxing yoga session to improve flexibility and reduce stress.', '2025-04-01', '2025-04-01', '08:00:00', '09:00:00', 'OPEN'),
(5, 2, NULL, 'Cooking Workshop 1', 'Education', 'A workshop for learning new cooking skills and recipes.', '2025-04-02', '2025-04-02', '10:00:00', '12:00:00', 'OPEN'),
(5, 3, NULL, 'Coding Bootcamp abc', 'Education', 'An intensive coding bootcamp for software development.', '2025-04-05', '2025-04-07', '09:00:00', '17:00:00', 'CLOSED'),
(5, 4, NULL, 'Team Meeting 002', 'Business', 'A meeting to discuss project progress and future steps.', '2025-04-06', '2025-04-06', '13:00:00', '14:00:00', 'OPEN'),
(5, 5, NULL, 'Art Exhibition', 'Culture', 'A showcase of contemporary art from local artists.', '2025-04-07', '2025-04-07', '15:00:00', '17:00:00', 'CLOSED'),
(5, 6, NULL, 'Photography Workshop', 'Education', 'Learn the basics of photography and camera settings.', '2025-04-10', '2025-04-10', '09:00:00', '12:00:00', 'OPEN'),
(5, 7, NULL, 'Dance Class', 'Health & Fitness', 'A fun dance class for beginners.', '2025-04-12', '2025-04-12', '18:00:00', '19:30:00', 'CLOSED'),
(5, 8, NULL, 'Music Production Workshop', 'Education', 'Learn how to produce music using digital tools.', '2025-04-15', '2025-04-15', '14:00:00', '16:00:00', 'OPEN'),
(5, 9, NULL, 'Networking Event', 'Business', 'A networking event for professionals in the tech industry.', '2025-04-20', '2025-04-20', '19:00:00', '21:00:00', 'OPEN'),
(5, 1, NULL, 'Mindfulness Session', 'Health & Fitness', 'A mindfulness session to relax and relieve stress.', '2025-04-25', '2025-04-25', '10:00:00', '11:30:00', 'CLOSED'),
(5, 2, NULL, 'Cooking Competition', 'Education', 'A fun cooking competition where participants compete in teams.', '2025-04-26', '2025-04-26', '13:00:00', '15:00:00', 'OPEN'),
(5, 3, NULL, 'Startup Pitch Event', 'Business', 'A pitch event for new startup companies.', '2025-05-01', '2025-05-01', '09:00:00', '11:30:00', 'OPEN'),
(5, 4, NULL, 'Weekend Getaway', 'Travel', 'A weekend trip to explore a new city.', '2025-05-03', '2025-05-03', '07:00:00', '19:00:00', 'CLOSED'),
(5, 5, NULL, 'Writing Workshop', 'Education', 'A workshop for budding writers to improve their skills.', '2025-05-06', '2025-05-06', '10:00:00', '13:00:00', 'OPEN'),
(5, 6, NULL, 'Health Seminar', 'Health & Fitness', 'A seminar discussing various health topics.', '2025-05-09', '2025-05-09', '14:00:00', '16:00:00', 'OPEN'),
(5, 7, NULL, 'Charity Run', 'Sports', 'A 5K charity run to raise money for a good cause.', '2025-05-11', '2025-05-11', '08:00:00', '10:00:00', 'CLOSED'),
(5, 8, NULL, 'Tech Talk', 'Business', 'A tech talk on the latest trends in artificial intelligence.', '2025-05-13', '2025-05-13', '16:00:00', '18:00:00', 'OPEN'),
(5, 9, NULL, 'Sustainability Workshop', 'Education', 'Learn about sustainable living practices.', '2025-05-16', '2025-05-16', '09:00:00', '12:00:00', 'CLOSED'),
(5, 10, NULL, 'Public Speaking Course', 'Education', 'A course to improve public speaking and presentation skills.', '2025-05-19', '2025-05-19', '14:00:00', '17:00:00', 'OPEN'),
(5, 11, NULL, 'Startup Accelerator Program', 'Business', 'An accelerator program to help startups scale.', '2025-05-22', '2025-05-22', '08:00:00', '18:00:00', 'CLOSED'),
(5, 12, NULL, 'Team Building Event', 'Business', 'An event to improve team dynamics and collaboration.', '2025-05-24', '2025-05-24', '10:00:00', '14:00:00', 'OPEN'),
(5, 13, NULL, 'Film Screening', 'Culture', 'A screening of a new independent film.', '2025-05-27', '2025-05-27', '18:00:00', '21:00:00', 'CLOSED'),
(5, 14, NULL, 'Language Exchange', 'Education', 'A session for language learners to practice speaking.', '2025-06-01', '2025-06-01', '17:00:00', '19:00:00', 'OPEN'),
(3, 15, NULL, 'Photography Contest', 'Culture', 'A competition for photographers to showcase their work.', '2025-06-04', '2025-06-04', '09:00:00', '12:00:00', 'OPEN');

-- activiteiten linken voor deelname
INSERT INTO USER_ACTIVITY_TABLE(user_id, activity_id)
VALUES
(1,1),
(6,2),
(3,3),
(4,4),
(5,1),
(5,2),
(5,3),
(5,4),
(5,5),
(5,6),
(5,7),
(5,8),
(5,9),
(5,10),
(5,11),
(5,12),
(5,13),
(5,14),
(5,15),
(5,16),
(5,17),
(5,18),
(5,19),
(5,20),
(5,21),
(5,22),
(5,23),
(5,24),
(5,25),
(5,26),
(5,27),
(3,28),
(5,28);

-- score per afgeronde activiteit
INSERT INTO SCORE_TABLE (user_id, activity_id, result, xp_earned, score_date)
VALUES
    (5, 20, 'win', 100, '2025-03-09'),
    (5, 22, '1st', 150, '2025-03-09'),
    (5, 24, 'loss', 80, '2025-03-09'),
    (5, 26, '2nd', 120, '2025-03-09'),
    (5, 17, 'win', 200, '2025-03-09'),
    (5, 14, 'win', 200, '2025-03-09'),
    (5, 11, 'draw', 200, '2025-03-09'),
    (5, 9, 'win', 200, '2025-03-09'),
    (5, 7, 'loss', 200, '2025-03-09'),
    (5,3,'666th', 666, '2025-03-09');