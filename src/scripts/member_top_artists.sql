-- Member query: artists a member streams most often, ranked by stream count.
-- Change @user_id to the member you want to look up.
-- A song with several artists counts once for each artist.

SET @user_id = 21;

SELECT a.artist_id,
       IFNULL(sa.name, g.name) AS artist,
       COUNT(st.stream_id) AS streams
FROM stream st
JOIN artist_has_song ahs ON ahs.song_id = st.song_id
JOIN artist a ON a.artist_id = ahs.artist_id
LEFT JOIN solo_artist sa ON sa.artist_id = a.artist_id
LEFT JOIN `group` g ON g.artist_id = a.artist_id
WHERE st.user_id = @user_id
GROUP BY a.artist_id, sa.name, g.name
ORDER BY streams DESC, artist;
