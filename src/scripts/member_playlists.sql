-- Member query: a member's playlists with song counts, then the songs in each playlist.
-- Change @user_id to the member you want to look up.

SET @user_id = 20;

SELECT p.playlist_id,
       p.name,
       p.created,
       COUNT(pc.song_id) AS song_count
FROM playlist p
LEFT JOIN playlist_contains pc ON pc.playlist_id = p.playlist_id
WHERE p.user_id = @user_id
GROUP BY p.playlist_id, p.name, p.created
ORDER BY p.created DESC, p.playlist_id;

SELECT p.playlist_id,
       p.name AS playlist,
       s.song_id,
       s.title,
       s.url
FROM playlist p
JOIN playlist_contains pc ON pc.playlist_id = p.playlist_id
JOIN song s ON s.song_id = pc.song_id
WHERE p.user_id = @user_id
ORDER BY p.playlist_id, s.title;
