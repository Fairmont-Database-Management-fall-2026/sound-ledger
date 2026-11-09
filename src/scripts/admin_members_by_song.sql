-- Members who streamed one song, with their stream count. Bind song_id.
SELECT u.user_id,
       u.name,
       COUNT(*) AS streams
FROM stream st
JOIN member m ON m.user_id = st.user_id
JOIN user u ON u.user_id = m.user_id
WHERE st.song_id = ?
GROUP BY u.user_id, u.name
ORDER BY streams DESC;
