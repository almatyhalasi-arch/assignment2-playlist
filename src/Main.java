public class Main {
    public static void main(String[] args) {
        // 1. Artists and songs (two songs share artist1; one song titled with student name)
        Artist artist1 = new Artist("Aru Nova", "pop", 2018);
        Artist artist2 = new Artist("Nurlan Beats", "electronic", 2021);

        Song s1 = new Song("Aershen", artist1, 185);
        Song s2 = new Song("Night Drive", artist1, 212);
        Song s3 = new Song("Steppe Echo", artist2, 240);
        Song s4 = new Song("Morning Mist", artist2, 165);

        System.out.println("=== Valid Artists ===");
        System.out.println(artist1 + " | active in 2026: " + artist1.isActiveIn(2026));
        System.out.println(artist2 + " | active in 2020: " + artist2.isActiveIn(2020));
        System.out.println("s1 and s2 share same Artist object: " + (s1.getArtist() == s2.getArtist()));

        // 2. Invalid artist and invalid song
        System.out.println("\n=== Invalid Artist & Song (Safe Defaults) ===");
        Artist badArtist = new Artist("   ", null, 1800);
        Song badSong = new Song("", null, -5);
        System.out.println("Invalid Artist: " + badArtist);
        System.out.println("Invalid Song:   " + badSong);

        // 3. Two playlists sharing one song object (s1: "Aershen")
        Playlist study = new Playlist("Study Mix", 5);
        study.add(s1);
        study.add(s2);
        study.add(s3);

        Playlist chill = new Playlist("Chill Vibes", 5);
        chill.add(s1); // shared song object
        chill.add(s4);

        // playAll() at least 3 times across playlists and add some likes
        study.playAll();
        study.playAll();
        chill.playAll();

        s1.like();
        s1.like();
        s2.like();
        s3.like();
        boolean extraLike = s3.like(); // already 2 plays, so second like succeeds
        boolean tooManyLike = s3.like(); // 2 plays, 2 likes -> rejected
        System.out.println("\n=== Like Rule Check on s3 ===");
        System.out.println("s3 2nd like accepted: " + extraLike + ", 3rd like accepted: " + tooManyLike
                + ", likeRate: " + String.format("%.2f", s3.likeRate()));

        System.out.println("\n=== Playlist Reports ===");
        study.printReport();
        chill.printReport();

        // 4. Proof that the shared song has the same plays in both playlists
        System.out.println("\n=== Shared Song Proof ===");
        Song inStudy = study.get(0);
        Song inChill = chill.get(0);
        System.out.println("Same Song object (==): " + (inStudy == inChill));
        System.out.println("Plays before extra playAll -> Study: " + inStudy.getPlays()
                + ", Chill: " + inChill.getPlays());
        chill.playAll();
        System.out.println("Plays after chill.playAll() -> Study: " + study.get(0).getPlays()
                + ", Chill: " + chill.get(0).getPlays());

        // 5. moveUp, remove, and mostPlayed()
        System.out.println("\n=== moveUp, remove, mostPlayed ===");
        System.out.println("Most played in Study: " + study.mostPlayed());

        boolean moved = study.moveUp(2); // move "Steppe Echo" up above "Night Drive"
        System.out.println("moveUp(2) on Study succeeded: " + moved);
        study.printReport();

        Song removed = study.remove(1); // remove "Steppe Echo"
        System.out.println("Removed index 1 from Study: " + removed);
        study.printReport();

        // 6. Proof that getSongs() returns a copy
        System.out.println("\n=== Defensive Copy Proof (getSongs) ===");
        Song[] snapshot = study.getSongs();
        System.out.println("Snapshot length: " + snapshot.length + ", snapshot[0]: " + snapshot[0].getTitle());
        snapshot[0] = null; // modify the returned array
        System.out.println("After setting snapshot[0] = null:");
        System.out.println("  snapshot[0]     = " + snapshot[0]);
        System.out.println("  study.get(0)    = " + study.get(0));
        System.out.println("  study.getCount()= " + study.getCount());
    }
}
