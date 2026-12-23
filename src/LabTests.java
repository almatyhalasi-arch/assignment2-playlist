public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else           { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        // Normal cases
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        check("Normal: Artist fields, isActiveIn, and toString",
                aru.getName().equals("Aru Nova")
                && aru.getGenre().equals("pop")
                && aru.getDebutYear() == 2018
                && aru.isActiveIn(2025)
                && !aru.isActiveIn(2017)
                && aru.toString().equals("Aru Nova (pop, since 2018)"));

        Song track = new Song("Aershen", aru, 185);
        track.play();
        track.play();
        boolean liked = track.like();
        check("Normal: Song play, like, likeRate, and duration",
                liked
                && track.getPlays() == 2
                && track.getLikes() == 1
                && Math.abs(track.likeRate() - 0.5) < 1e-9
                && track.duration().equals("3:05"));

        Song track2 = new Song("Horizon", aru, 200);
        Playlist mix = new Playlist("Mix", 5);
        boolean added1 = mix.add(track);
        boolean added2 = mix.add(track2);
        mix.playAll();
        boolean moved = mix.moveUp(1);
        Song removed = mix.remove(0);
        check("Normal: Playlist add, playAll, totalSeconds, moveUp, remove",
                added1 && added2
                && moved
                && removed == track2
                && mix.getCount() == 1
                && mix.get(0) == track
                && mix.get(1) == null
                && mix.totalSeconds() == 185);

        Playlist second = new Playlist("Second", 3);
        second.add(track);
        int playsBefore = track.getPlays();
        second.playAll();
        check("Normal: Shared Song updates plays in both playlists",
                mix.get(0) == second.get(0)
                && mix.get(0).getPlays() == playsBefore + 1
                && second.get(0).getPlays() == playsBefore + 1);

        // Boundary cases
        Artist a1900 = new Artist("Classic", "jazz", 1900);
        Artist a2026 = new Artist("Fresh", "indie", 2026);
        check("Boundary: Artist debutYear 1900 and 2026 accepted, exact year active",
                a1900.getDebutYear() == 1900 && a1900.isActiveIn(1900)
                && a2026.getDebutYear() == 2026 && a2026.isActiveIn(2026));

        Song sMin = new Song("Intro", aru, 1);
        Song sMax = new Song("Long", aru, 3600);
        sMin.play();
        boolean firstLike = sMin.like();
        boolean secondLike = sMin.like();
        check("Boundary: Song seconds 1 and 3600 valid, like stops at plays",
                sMin.getSeconds() == 1 && sMin.duration().equals("0:01")
                && sMax.getSeconds() == 3600 && sMax.duration().equals("60:00")
                && firstLike && !secondLike && sMin.getLikes() == 1);

        Playlist pLow = new Playlist("Low", 0);
        Playlist pHigh = new Playlist("High", 500);
        Song tie1 = new Song("Tie1", aru, 100);
        Song tie2 = new Song("Tie2", aru, 100);
        tie1.play();
        tie2.play();
        Playlist tieList = new Playlist("Tie", 2);
        tieList.add(tie1);
        tieList.add(tie2);
        check("Boundary: Playlist capacity clamped 1..100 and mostPlayed tie returns first",
                pLow.getCapacity() == 1
                && pHigh.getCapacity() == 100
                && pLow.add(tie1)
                && !pLow.add(tie2)
                && tieList.mostPlayed() == tie1
                && !tieList.moveUp(0)
                && tieList.moveUp(1)
                && tieList.get(0) == tie2);

        // Invalid cases
        Artist badArtist = new Artist("   ", null, 1899);
        Artist futureArtist = new Artist("Future", "", 2027);
        check("Invalid: Artist defaults and unknown year not active",
                badArtist.getName().equals("Unknown artist")
                && badArtist.getGenre().equals("other")
                && badArtist.getDebutYear() == 0
                && !badArtist.isActiveIn(2025)
                && badArtist.toString().equals("Unknown artist (other)")
                && futureArtist.getGenre().equals("other")
                && futureArtist.getDebutYear() == 0);

        Song badSong = new Song(null, null, 0);
        Song tooLong = new Song("   ", aru, 3601);
        check("Invalid: Song defaults, unknown duration, 0 plays like/likeRate",
                badSong.getTitle().equals("Untitled")
                && badSong.getArtist().getName().equals("Unknown artist")
                && badSong.getSeconds() == 0
                && badSong.duration().equals("-:--")
                && !badSong.like()
                && badSong.likeRate() == 0.0
                && tooLong.getTitle().equals("Untitled")
                && tooLong.getSeconds() == 0);

        Playlist badList = new Playlist("  ", -3);
        boolean addedValid = badList.add(tie1);
        boolean addedDup = badList.add(tie1);
        Playlist emptyList = new Playlist("Empty", 5);
        check("Invalid: Playlist blank name, add(null), duplicate (==), bad index, empty mostPlayed",
                badList.getName().equals("New playlist")
                && !badList.add(null)
                && addedValid && !addedDup
                && badList.get(-1) == null && badList.get(1) == null
                && badList.remove(-1) == null && badList.remove(1) == null
                && !badList.moveUp(-1) && !badList.moveUp(1)
                && emptyList.mostPlayed() == null);

        Song removedOnly = badList.remove(0);
        check("Boundary: Removing the only song leaves playlist empty",
                removedOnly == tie1
                && badList.getCount() == 0
                && badList.get(0) == null
                && badList.totalSeconds() == 0
                && badList.mostPlayed() == null);

        // Defensive copy check
        Song[] copy = tieList.getSongs();
        Song originalFirst = tieList.get(0);
        copy[0] = null;
        check("Copy: getSongs() returns a new array of length count",
                copy.length == tieList.getCount()
                && tieList.get(0) == originalFirst
                && tieList.getCount() == 2);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}
