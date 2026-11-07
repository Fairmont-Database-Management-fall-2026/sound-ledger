-- Member query: streaming history with timestamps, newest first.
-- Change @user_id to the member you want to look up.

SET @user_id = 21;

SELECT st.stream_id,
       st.`time`,
       s.title,
       (SELECT GROUP_CONCAT(IFNULL(sa.name, g.name) ORDER BY IFNULL(sa.name, g.name) SEPARATOR ', ')
        FROM artist_has_song ahs
        JOIN artist a ON a.artist_id = ahs.artist_id
        LEFT JOIN solo_artist sa ON sa.artist_id = a.artist_id
        LEFT JOIN `group` g ON g.artist_id = a.artist_id
        WHERE ahs.song_id = s.song_id) AS artists,
       s.url
FROM stream st
JOIN song s ON s.song_id = st.song_id
WHERE st.user_id = @user_id
ORDER BY st.`time` DESC, st.stream_id DESC;
