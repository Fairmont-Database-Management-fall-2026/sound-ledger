-- Streams per hour since a start time. Bind start_time.
SELECT DATE(time) AS stream_date,
       HOUR(time) AS stream_hour,
       COUNT(*) AS streams
FROM stream
WHERE time >= ?
GROUP BY DATE(time), HOUR(time)
ORDER BY stream_date, stream_hour;