INSERT INTO public.users (id, name, password, steam_id, vanity_url_name)
VALUES
    ('a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a11', 'Test User 1', '$2a$12$4qKKMvI4q4gKGzXsE4DRI.kI.thmcQgbIfgCT5xEdkIuzsHyS2f5a', null, 'testvanity1');

INSERT INTO public.users (id, name, password, steam_id, vanity_url_name)
VALUES
    ('a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', 'Another User', '$2a$12$P0VTXv4gxV9/noIhvbHo8uZqxX4LO4vxzL/BWZ./CoL0TXT/ot8Ii', 76561210845189818, null);

INSERT INTO public.users (id, name, password, steam_id, vanity_url_name)
VALUES
    ('a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', 'User Three', '$2a$12$T0NVmcEvP8Oj3frqsRIpj.RPhw6WkDEeXwKKufchbcOd9ksArZP8O', 76561228025059002, null);

INSERT INTO public.users (id, name, password, steam_id, vanity_url_name)
VALUES
    ('a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a14', 'NonSteamUser', '$2a$12$T0NVmcEvP8Oj3frusRIpj.RPhw6WkDEeXwKKufchbcOd9ksArZP8O', null, null);

INSERT INTO public.games (id, steam_game_id, title, image_url, tags)
VALUES ('a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890', 1091500, 'Cyberpunk 2077','https://example.com/images/cp2077.png', 'Cyberpunk,RPG,Open World,Sci-fi');

-- Game 2: Elden Ring
INSERT INTO public.games (id, steam_game_id, title, image_url, tags)
VALUES ('c3d4e5f6-a7b8-9012-c3d4-e5f6a7b89012', 1245620, 'Elden Ring', 'https://example.com/images/eldenring.png', 'Souls-like,RPG,Open World,Dark Fantasy');

-- Game 3: Stardew Valley (without details, to test nullability if needed, though your mapping implies details are separate)
INSERT INTO public.games (id, steam_game_id, title)
VALUES ('e5f6a7b8-c9d0-1234-e5f6-a7b8c9d01234', 413150, 'Stardew Valley');

-- Note: If you add a Game 3, you could optionally add its details:
-- INSERT INTO games_details (id, game_id, image_url, tags)
-- VALUES ('f6a7b8c9-d0e1-2345-f6a7-b8c9d0e12345', 'e5f6a7b8-c9d0-1234-e5f6-a7b8c9d01234', 'https://example.com/images/stardew.png', 'Farming Sim,RPG,Pixel Graphics,Relaxing');