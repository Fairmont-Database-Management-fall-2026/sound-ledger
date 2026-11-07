-- Member query: browse songs by artist, album, genre, release date, and keyword.
-- Set any filter to NULL (or 0 for @award_only) to skip it.
-- @keyword matches song, album, or artist names. @not_streamed_by is a member user_id.
-- A song repeats once per artist and once per award.

SET @artist = 'Queen';
SET @album = NULL;
SET @genre = NULL;
SET @release_from = NULL;
SET @release_to = NULL;
SET @keyword = NULL;
SET @award_only = 0;
SET @not_streamed_by = NULL;

SELECT s.song_id,
       s.title,
       IFNULL(sa.name, g.name) AS artist,
       al.title AS album,
       s.genre,
       s.`release`,
       s.duration,
       s.url
FROM song s
JOIN album al ON al.album_id = s.album_id
JOIN artist_has_song ahs ON ahs.song_id = s.song_id
JOIN artist a ON a.artist_id = ahs.artist_id
LEFT JOIN solo_artist sa ON sa.artist_id = a.artist_id
LEFT JOIN `group` g ON g.artist_id = a.artist_id
LEFT JOIN award aw ON aw.song_id = s.song_id
LEFT JOIN stream st ON st.song_id = s.song_id AND st.user_id = @not_streamed_by
WHERE (@artist IS NULL OR IFNULL(sa.name, g.name) = @artist)
  AND (@album IS NULL OR al.title = @album)
  AND (@genre IS NULL OR s.genre = @genre)
  AND (@release_from IS NULL OR s.`release` >= @release_from)
  AND (@release_to IS NULL OR s.`release` <= @release_to)
  AND (@award_only = 0 OR aw.award_id IS NOT NULL)
  AND (@not_streamed_by IS NULL OR st.stream_id IS NULL)
  AND (@keyword IS NULL
       OR s.title LIKE CONCAT('%', @keyword, '%')
       OR al.title LIKE CONCAT('%', @keyword, '%')
       OR IFNULL(sa.name, g.name) LIKE CONCAT('%', @keyword, '%'))
ORDER BY s.title, artist;
