INSERT INTO users (object_id, first_name, last_name, app_role, experience_points)
VALUES

('0377fa2d-8691-4ac4-91a0-734c0be7d187', 'Eric', 'Cartman', 'ADMIN', 0),
('a4f33d91-1cb8-4f33-bc5c-bf0e7ec2bfe2', 'Stan', 'Marsh', 'USER', 0),
('cbeae6f2-d4a5-4e3e-9d9b-bf214e4899ec', 'Kyle', 'Broflovski', 'USER', 0),
('d3b8fcef-b939-42cf-90f7-1d7c62538e93', 'Kenny', 'McCormick', 'USER', 0),
('0377fa2d-8691-4ac4-91a0-734c0be7d58a', 'Thomas','Van Beeck','USER', 100),
('61f3a9cc-5ff3-43d2-a2d7-e3219a4e1d18', 'Wendy', 'Testaburger', 'USER', 80),
('ef8a67a7-44f4-4e1f-b2d9-9348d0669a9d', 'Leopold', 'Stotch', 'USER', 60),
('c89c9e6f-7134-4ce5-a9ad-2aa1e3792361', 'Randy', 'Marsh', 'USER', 30),
('a7eaa92c-8f3b-4e67-bd53-b4a49d4ae229', 'Bebe', 'Stevens', 'USER', 20),
('00d08b8e-84db-4d84-8f1c-9a52c54a1086', 'Heidi', 'Turner', 'USER', 0),
('fab4a113-f905-4d28-84c6-350d69b0c4cd', 'Shelley', 'Marsh', 'USER', 0);

INSERT INTO activity_types (name, min_participants, max_participants, duration, has_ranking, teams_per_activity, is_deleted)
VALUES
('Darts, 2 players', 2, 2, 30, false, 2, false),
('Darts, unlimited, ranked', 2, 12, 50, true, 0, false),
('Darts, 2 teams', 4, 12, 30, true, 2, false),
('Karting, large group', 8, 20, 60, true, 0, false),
('Karting, small group', 2, 12, 60, true, 0, false),
('Karting, 2 teams', 4, 20, 60, false, 2, false),
('Karting, 4 teams', 4, 20, 60, false, 4, false),
('Foosball, 2 teams', 2, 8, 20, false, 2, false),
('Other, 2 teams', 2, 60, 60, false, 2, false),
('Other, 4 teams', 4, 60, 75, false, 4, false),
('Other, 8 teams', 8, 60, 90, false, 4, false),
('Other, ranked', 2, 60, 60, true, 0, false);

INSERT INTO activities (owner_id, activity_type_id, competition_id, name, category, description, activity_date, deadline_date, start_time, end_time, activity_status)
VALUES
(1, 3, NULL, 'Darts with 2 teams', 'Darts', 'Who wants to play darts? 4 players in 2 teams.', '2025-08-01', '2025-07-25', '10:00:00', '11:00:00', 'OPEN'),
(6, 1, NULL, 'Darts with me', 'Darts', 'Looking for a darts player to challenge me.', '2025-09-01', '2025-08-28', '13:00:00', '14:00:00', 'OPEN'),
(5, 4, NULL, 'Karting for everyone', 'Karting', 'Who wants to kart? Join us for a great race at the Noorderlaan karting track.', '2025-08-05', '2025-08-02', '14:00:00', '16:00:00', 'OPEN'),
(5, 8, NULL, 'Foosball match 001', 'Foosball', 'We need at least 4 players. Who wants to join?', '2025-08-06', '2025-08-05', '14:00:00', '15:00:00', 'OPEN'),
(6, 12, NULL, '5 km run 4 fun!', 'Running', 'Join us for a 5 km run. Who will be the fastest? We start this session at the office building.', '2025-10-05', '2025-10-01', '13:00:00', '14:20:00', 'OPEN'),
(9, 12, NULL, '10 km run', 'Running', 'Join us for a 10 km run. We start at the church in Kalmthout.', '2023-10-05', '2023-10-01', '13:00:00', '14:20:00', 'CLOSED');

INSERT INTO activity_participants(participant_id, activity_id)
VALUES
(1,1),
(2,1),
(6,2),
(5,3),
(11,3),
(10,3),
(1,3),
(5,4),
(6,5),
(5,5),
(4,5),
(3,5),
(2,5),
(9,6),
(8,6),
(7,6),
(6,6),
(5,6);

INSERT INTO scores (user_id, activity_id, result, xp_earned, score_date)
VALUES
    (5, 6, '1st', 100, '2025-03-09'),
    (6, 6, '2nd', 80, '2025-03-09'),
    (7, 6, '3rd', 60, '2025-03-09'),
    (8, 6, '4th', 30, '2025-03-09'),
    (9, 6, '5th', 20, '2025-03-09');