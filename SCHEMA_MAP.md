# Schema Map

Source: [Dump.sql](/home/retro/Documents/github/sound-ledger/Dump.sql).

## Overview

```mermaid
erDiagram
    user ||--o| administrator : "is admin"
    user ||--o| member : "is member"
    subscription ||--o{ member : "has plan"
    member ||--o{ playlist : "owns"
    playlist ||--o{ playlist_contains : "contains"
    song ||--o{ playlist_contains : "in"
    album ||--o{ song : "has"
    song ||--o{ award : "wins"
    song ||--o{ artist_has_song : "by"
    artist ||--o{ artist_has_song : "performs"
    artist ||--o| solo_artist : "is"
    artist ||--o| group : "is"
    song ||--o{ song_written_by : "written by"
    writer ||--o{ song_written_by : "writes"
    member ||--o{ stream : "streams"
    song ||--o{ stream : "streamed in"
```

## Tables by area

### Users and subscriptions

- **user**: `user_id` (PK), `email`, `name`, `address`, `phone#`, `username`, `password`
- **administrator**: `user_id` (PK, FK → user)
- **member**: `user_id` (PK, FK → user), `plan` d(FK → subscription)
- **subscription**: `name` (PK), `logins`. Rows: Single = 1, Triple = 3

### Playlists and streams

- **playlist**: `playlist_id` (PK), `user_id` (FK → member), `name`, `created`
- **playlist_contains**: `playlist_id` (PK, FK → playlist), `song_id` (PK, FK → song)
- **stream**: `stream_id` (PK), `user_id` (FK → member), `song_id` (FK → song), `time`

### Music catalog

- **album**: `album_id` (PK), `title`, `release`, `genre`, `label`
- **song**: `song_id` (PK), `title`, `release`, `genre`, `duration`, `url`, `streams`, `album_id` (FK → album)
- **award**: `award_id` (PK), `song_id` (FK → song), `name`, `year`
- **writer**: `writer_id` (PK), `name`
- **song_written_by**: `song_id` (PK, FK → song), `writer_id` (PK, FK → writer)

### Artists

- **artist**: `artist_id` (PK), `state`, `country`
- **solo_artist**: `artist_id` (PK, FK → artist), `name`
- **group**: `artist_id` (PK, FK → artist), `name`
- **group_has_artist**: `group` (PK, FK → group.name), `artist` (PK, FK → solo_artist.name)
- **artist_has_song**: `artist_id` (PK, FK → artist), `song_id` (PK, FK → song)

## Notes

- `group` is a reserved word in MySQL, so write it as `` `group` `` in queries.
- `group_has_artist` links by name, not by ID. Renaming an artist breaks the link.
- The dump has no triggers, views, procedures, or active-login table. `subscription.logins` is stored but not enforced.
- Passwords are plain `varchar(45)` values in `user.password`.
