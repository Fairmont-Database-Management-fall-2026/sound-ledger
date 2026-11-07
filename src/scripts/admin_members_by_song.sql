-- Administrator query: members who have streamed a particular song.
-- Change @song_id to the song you want to look up.

SET @song_id = 1;

SELECT u.user_id,
       u.name,
       u.email,
       COUNT(st.stream_id) AS streams,
       MAX(st.`time`)      AS last_streamed
FROM stream st
JOIN member m ON m.user_id = st.user_id
JOIN user u ON u.user_id = m.user_id
WHERE st.song_id = @song_id
GROUP BY u.user_id, u.name, u.email
ORDER BY streams DESC, u.name;
