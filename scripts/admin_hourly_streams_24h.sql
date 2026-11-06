-- Administrator query: hourly streaming trend for the last 24 hours.
-- Hours with no streams do not appear in the result.

SELECT DATE(`time`) AS stream_date,
       HOUR(`time`) AS stream_hour,
       COUNT(*) AS streams
FROM stream
WHERE `time` >= NOW() - INTERVAL '24' HOUR
GROUP BY DATE(`time`), HOUR(`time`)
ORDER BY stream_date, stream_hour;