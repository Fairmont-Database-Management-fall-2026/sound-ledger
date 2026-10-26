# COMP 4410 Music Streaming Database

A MySQL database and Java GUI for a mock online music streaming service. The system is designed to manage a music catalog, member subscriptions and listening sessions, playlists, streaming history, and administrator reporting.

## Team

- Seth Audia
- Kensington McGill
- Sarah Reneau
- Landen Riley

## Project Status

Status as of October 26, 2026. Phase I and Phase II design work has been completed and documented. Phase III implementation and demonstrations remain.

### Completed

- **Phase I: Conceptual design (October 2)**: project purpose, enterprise assumptions, and an ER diagram were prepared.
- **Phase II: Logical design (report dated October 19)**: the ER model was revised; relational schemas, keys, relationships, and a MySQL Workbench schema/table model were documented.
- **Landen Riley** completed the constraints task for Phase I and the ER-to-relational-schema conversion for Phase II, according to the team task lists.

### Remaining Work

- Build and verify the MySQL database, integrity constraints, and sufficient sample data.
- Implement login/logout triggers or equivalent database logic that records active member sessions and enforces each subscription's simultaneous-login limit (one or three).
- Build the Java GUI and connect it to MySQL. The interface should support member and administrator workflows.
- Implement and test the required queries:
  - Browse songs using artist, album, genre, release-date range, and keywords, with filters for award-winning songs and songs not previously streamed; show each song's Spotify or Apple Music link.
  - View a member's timestamped streaming history, playlists and their songs, and most-listened-to artists.
  - Let administrators see members who streamed a selected song, hourly stream counts for the last 24 hours, the top ten songs for the last month, and artists ranked by stream count.
- Implement and test the required transactions: mock song streaming with timestamp recording; create/delete playlists and add/remove songs; update a member profile; add/remove members; and add/remove or edit songs, albums, and artists as an administrator.
- Complete the query demonstration by **November 6, 2026**, and demonstrate the finished system on **December 4, 2026**.
- Prepare the final report with the purpose, assumptions, ER and schema diagrams, GUI screenshots, trigger explanations, limitations, and possible improvements. Submit the zipped source folder through Blackboard.

Implementation task owners and progress should be updated here as the team assigns and completes the work.

## Project Requirements

- **Database:** MySQL.
- **Application:** Java GUI; streaming is a mock activity and does not play audio.
- **Plans:** one active login or up to three simultaneous active logins per membership.
- **Core data:** songs, albums, artists (solo artists and music groups), group members, songwriters, awards, users, subscription plans, playlists, and stream events.
