# COMP 4410 Music Streaming Database

A MySQL database and Java GUI for a mock online music streaming service. The system is designed to manage a music catalog, member subscriptions and listening sessions, playlists, streaming history, and administrator reporting.

## Team

- **Seth Audia:** Built the first JavaFX login page and later moved it into `LoginPage`; added the logout page; created `AdminPage`, `RankRow`, and `StreamRepository` with the top-songs and top-artists reports; built the User Info tabs (favorite artists, and streaming history with timestamps); and fixed the hourly-trend and members-who-streamed admin queries. Later added member profile editing (`ProfileTab`) and made new accounts members.
- **Kensington McGill:** Uploaded and updated the database dump (`Dump.sql`); wrote the first database-backed playlists query (a member's playlists and their songs); and changed login to record the logged-in user's ID. Later added playlist deletion with cascading deletes, adding and removing songs from playlists, the mock streaming updates, and a fix for login/logout warnings.
- **Sarah Reneau:** Added scene switching with the navigation dropdown and the first Browse, User Info, Playlists, Admin, and Logout page layouts; created the `Song`, `Playlist`, and `Stream` classes; added award browsing to song search; and wrote the first versions of the members-who-streamed and hourly-trend admin queries. Later added admin add/remove actions for members, songs, and albums.
- **Landen Riley:** Set up the Maven build and `.env` configuration; wrote the JDBC connection layer (AWS RDS, local database, offline mode); connected login and song browsing to MySQL; reorganized the code into `gui`, `obj`, `repo`, and `jdbc` packages with `Navigator` and separate page classes; moved the SQL into `src/scripts`; added user sessions and account creation; wrote the README and `SCHEMA_MAP.md`; moved navigation into a `Sidebar` and reworked the Browse and admin layouts; made song hyperlinks open in the browser and record the stream; added playlist creation; and wired admin song creation, with its artist and writer links, into one transaction.
- **Honorary Group Sacrifice:** Ian crying in the corner

## Project Assignment

You will need to develop a database application for an online music streaming service. The service offers two subscription plans. A single-login plan allows one active login at a time, while a three-login plan allows up to three simultaneous active logins for the same membership.

The database should store information about songs, including their title, release date, genre, and duration. Each song is associated with an artist and an album and may have one or more songwriters. Each song should also include a hyperlink to its corresponding Spotify or Apple Music page. The database should store information about awards received by songs, including the award name and year. The database should also store information about albums, including the album title, release date, genre, and record label.

The database should store information about artists, including their name and location (state/province and country). An artist may be a solo artist or a music group. The database should also store information about the members of a music group. You **must** use generalization/specialization to represent solo artists and music groups.

A user can either be a member or an administrator. Members can stream music and create playlists, while administrators manage the music collection and member accounts. The database should store information about users including email, name, address, and phone#. The database should also store login credentials for each user. Any user should first log in before interacting with the system. The system must prevent a member from logging in when the maximum number of simultaneous active logins allowed by the member's subscription has been reached. You will need to use trigger(s) to implement the login/logout process for members.

### Queries

- A member should be able to browse the music collection by artist, album, genre, release date (range), and/or keywords. There should be an option for browsing only award-winning songs and songs that the member has not streamed previously. The member should be able to perform all these browsing options from a single interface. Each song in the search result should include an active hyperlink to its Spotify or Apple Music page.
- A member should be able to view his/her streaming history, including the timestamps.
- A member should be able to view his/her playlists and the songs contained in each playlist.
- A member should be able to view the artists he/she listens to most frequently.
- An administrator should be able to view the members who have streamed a particular song.
- An administrator should be able to view the hourly streaming trend in the last 24 hours.
- An administrator should be able to view a list of the top ten songs based on the number of streams during the last one month.
- An administrator should be able to view the most popular artists ranked by the number of streams.

### Transactions

- A member should be able to stream songs from the search results. This is a mock activity and does not require actual streaming. The system should record the member, song, and timestamp for each stream.
- A member should be able to create/delete playlists and add/remove songs from a playlist.
- A member should be able to modify his/her account profile.
- An administrator should be able to add/remove members.
- An administrator should be able to add/remove songs and albums.
- An administrator should be able to modify song, album, and artist information.

### Timeline

- **Preparation:** Each group must create a Google Group and add all group members and the instructor by the end of 09/11.
- **Phase I (Conceptual Design, due 10/02):** Develop an ER diagram for the conceptual schema. The report should include a short description of the project's purpose, any assumptions made about the enterprise, and the detailed ER diagram.
- **Phase II (Logical Design, due 10/16):** Convert the ER diagram into a relational schema. Identify all primary/foreign keys and referential integrity constraints. The report should include the updated ER diagram, the schema diagram, the SQL schemas, and screenshots of successful table creation in MySQL.
- **Phase III (Implementation):** Build the database in MySQL and a functional Java GUI that executes all required queries and transactions. The database must be populated with sufficient sample data, and the implementation must use appropriate integrity constraints and triggers.
  - **Part A (demo queries, 11/06):** Demonstrate all queries (not transactions) in the GUI in the presence of all group members.
  - **Part B (final demo, 12/04):** Demonstrate the finished system in the presence of all group members. The final report should include the project's purpose, the ER diagram with all assumptions, the schema diagram, GUI screenshots of the queries and transactions, an explanation of each trigger, and a discussion of limitations and possible improvements. Email a zipped folder of all source code through Blackboard.

### Grading

Each group receives a group grade based on the criteria below. Individual grades are adjusted based on contribution and peer evaluation. At the end of each phase, each group submits a project task list signed by all members, and each member submits a peer evaluation for every group member.

| Component | Weight |
| --- | --- |
| Conceptual Design | 15% |
| Logical Design | 15% |
| Implementation (A) | 20% |
| Implementation (B) | 50% |

### Groups

- **Group #1:** Jordan Ashcraft, Ryan Baldwin, Jerry Bragg, Krzysztof Kolek
- **Group #2:** Seth Audia, Kensington McGill, Sarah Reneau, Landen Riley
- **Group #3:** Ian Droppleman, Conner Keating, Nathan Mallery, Zachary Nibert
- **Group #4:** Eli Embrey, Mason Floyd, Malakhi Price, Tristan Strushensky

Groups should meet early to assign responsibilities. If you have issues within your group, inform the instructor immediately.

## Getting Started (How to Run the Code)

You do **not** need an AWS account or any AWS setup to run this project. The database already lives on AWS RDS (MySQL) and is reachable over the internet — you just need credentials in a local `.env` file.

### Prerequisites

1. **Java 21 (JDK)** — check with `java -version`.
2. **Maven** — check with `mvn -version`. (On macOS: `brew install maven`.)

That's it. You do **not** need to install MySQL, JavaFX, or any JDBC driver by hand — the `pom.xml` tells Maven to download all of those automatically the first time you build. You never need to edit the xml file.

### One-time setup

1. Clone/pull the repo and open a terminal in the `sound-ledger` folder.
2. Copy the env template:

   ```bash
   cp .env.example .env
   ```

3. Open `.env` and fill in `DB_USER` and `DB_PASSWORD` with your own MySQL login (ask Landen for one if you don't have it yet). `DB_HOST`, `DB_PORT`, and `DB_NAME` are already correct in the template.
4. `.env` is gitignored — never commit it or paste credentials in chat/email.

### Running things

All commands are run from the `sound-ledger` folder.

| What you want to do | Command |
| --- | --- |
| Verify your DB connection works | `mvn compile exec:java` |
| Run the JavaFX GUI (`Main`) | `mvn clean javafx:run` |

Start with `mvn compile exec:java` — it runs `TestConnection`, which just connects to RDS and prints the server version. If you see `Connected!`, your setup is done and `mvn javafx:run` will work too.

### Windows setup and run

1. Install **Java 21 (Temurin JDK 21)** from [adoptium.net](https://adoptium.net) and **Maven** from [maven.apache.org](https://maven.apache.org/download.cgi). Check both in a new PowerShell window:

   ```powershell
   java -version
   mvn -version
   ```

   If `mvn` is not recognized, add Maven's `bin` folder to your `PATH` and open a new window.

2. Open PowerShell in the `sound-ledger` folder and create your `.env` file:

   ```powershell
   Copy-Item .env.example .env
   ```

   Edit `.env` in Notepad or VS Code and fill in your `DB_USER` and `DB_PASSWORD`. Make sure the file is named `.env` and not `.env.txt`. Windows can hide the extension, so check it in File Explorer.

3. Run the GUI:

   ```powershell
   mvn javafx:run
   ```

   The first run downloads JavaFX and other dependencies, so it can take a few minutes. The window stays open until you close the app or press `Ctrl+C` in the terminal.

### Choosing a database at startup

When the GUI starts, it asks which database to use:

- **Landen's AWS** uses the `DB_*` settings in `.env`.
- **Local instance** uses the `LOCAL_DB_*` settings in `.env` and never touches AWS.

The app checks the connection before opening. If it fails, an error appears and you can pick again or quit.

### Troubleshooting

- **`Missing DB_HOST in .env file`** — you skipped the `.env` setup, or you ran Maven from the wrong directory. The `.env` must sit in the same folder as `pom.xml`, and you must run Maven from that folder.
- **`Access denied for user ...`** — wrong `DB_USER`/`DB_PASSWORD` in your `.env`.
- **Connection times out** — this is an AWS-side problem, not your setup. Quick check from any terminal: `nc -z -G 5 comp4410-music-db.cpgs2m2e477j.us-east-2.rds.amazonaws.com 3306` — if it doesn't print "succeeded", tell Landen. Whoever administers the AWS account should verify, in the RDS console (us-east-2):
  1. The `comp4410-music-db` instance status is **Available** (not Stopped).
  2. **Publicly accessible** is set to **Yes**.
  3. The instance's **security group** has an inbound rule allowing **MySQL/Aurora (TCP 3306)** from the team's IPs (or `0.0.0.0/0` for the demo).
  4. If all of the above look right, run `fix-rds-internet-access.sh` in AWS CloudShell to repair the VPC's internet-gateway routing. The script is not in the repo; ask Landen for it.
- **JavaFX/`Main` won't launch** — use `mvn javafx:run` (not `java Main`); the Maven plugin wires up the JavaFX modules for you.

## Project Status

Status as of December 4, 2026. Phase I and Phase II design work has been completed and documented. Phase III implementation and demonstrations remain.

### Completed

- **Phase I: Conceptual design (October 2)**: project purpose, enterprise assumptions, and an ER diagram were prepared.
- **Phase II: Logical design (report dated October 19)**: the ER model was revised; relational schemas, keys, relationships, and a MySQL Workbench schema/table model were documented.
- **Landen Riley** completed the constraints task for Phase I and the ER-to-relational-schema conversion for Phase II, according to the team task lists.

### Remaining Work

- Build and verify the MySQL database, integrity constraints, and sufficient sample data.
- Implement login/logout triggers or equivalent database logic that records active member sessions and enforces each subscription's simultaneous-login limit (one or three).
- Build the Java GUI and connect it to MySQL. The interface should support member and administrator workflows.
- Implement and test the required queries:
  - [ ] Member: browse songs by artist, album, genre, release-date range, and keywords, with filters for award-winning songs and songs not previously streamed; show each song's Spotify or Apple Music link.
    - Partial: the GUI searches one field and one category at a time (Title, Artist, Genre, or Release Date). There is no album or release-date range input, and keyword search is not a separate filter. Award-only and not-streamed checkboxes are wired. Hyperlinks open in the browser.
  - [x] Member: view streaming history with timestamps.
    - Done: the User Info page loads the signed-in member's history from the database.
  - [x] Member: view playlists and the songs in each playlist.
    - Done: the Playlists page loads the signed-in member's playlists from the database, five per page.
  - [ ] Member: view the artists the member listens to most frequently.
    - Not started: `src/scripts/member_top_artists.sql` exists, but no Java code loads it and the GUI does not show it.
  - [x] Administrator: view the members who have streamed a particular song (`src/scripts/admin_members_by_song.sql`). The title filter matches a fragment, not one chosen song.
  - [x] Administrator: view the hourly streaming trend for the last 24 hours (`src/scripts/admin_hourly_streams_24h.sql`). The tab is empty unless streams exist in the last 24 hours.
  - [x] Administrator: view the top ten songs by streams in the last month (`StreamRepository.getTopSongsLastMonth`, Admin Panel tab).
  - [x] Administrator: view the most popular artists ranked by streams (`StreamRepository.getTopArtists`, Admin Panel tab).
- Implement and test the required transactions: mock song streaming with timestamp recording; create/delete playlists and add/remove songs; update a member profile; add/remove members; and add/remove or edit songs, albums, and artists as an administrator.
- Transactions wired to the database so far: stream recording (on hyperlink click), playlist creation, and admin song creation.
- Complete the query demonstration by **November 6, 2026**, and demonstrate the finished system on **December 4, 2026**.
- Prepare the final report with the purpose, assumptions, ER and schema diagrams, GUI screenshots, trigger explanations, limitations, and possible improvements. Submit the zipped source folder through Blackboard.

Implementation task owners and progress should be updated here as the team assigns and completes the work.

## Project Layout

- `src/Main.java`: starts the app, builds the pages, and shows the login page.
- `src/gui/`: JavaFX pages (`LoginPage`, `BrowsePage`, `UserInfoPage`, `PlaylistsPage`, `AdminPage`, `ProfileTab`, `CreateUserPage`) plus `Navigator`, `Sidebar`, `PageLayout`, and `Session`.
- `src/jdbc/`: `DatabaseConnection` (reads `.env` and picks AWS or local), `SqlScripts` (loads SQL files), and `TestConnection`.
- `src/repo/`: repositories that run the queries (`SongRepository`, `UserRepository`, `StreamRepository`, `PlaylistRepository`).
- `src/obj/`: data classes (`Song`, `Playlist`, `User`, `Profile`, `Stream`, `RankRow`).
- `src/scripts/`: every SQL statement, loaded from the classpath as `scripts/<name>.sql`.
- `Dump.sql`: database schema and sample data. `SCHEMA_MAP.md`: table layout notes.
- `class examples/`: course examples and reference PDFs.

## Project Requirements

- **Database:** MySQL.
- **Application:** Java GUI; streaming is a mock activity and does not play audio.
- **Plans:** one active login or up to three simultaneous active logins per membership.
- **Core data:** songs, albums, artists (solo artists and music groups), group members, songwriters, awards, users, subscription plans, playlists, and stream events.
