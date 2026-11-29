package com.victoriamangles.mymusic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ModDiscs {

    public record DiscDefinition(
            String id,
            int comparatorOutput,
            int lengthInSeconds
    ) {}

    public static final List<DiscDefinition> ALL = new ArrayList<>();

    static {
        List<String> discIds = new ArrayList<>();
        Map<String, Integer> rawDefaults = new HashMap<>();
        Map<String, Integer> rawComparators = new HashMap<>();

        discIds.add("disc1"); rawComparators.put("disc1", 1); rawDefaults.put("disc1", 590); // Ramin Djawadi - Light of the Seven
        discIds.add("disc2"); rawComparators.put("disc2", 2); rawDefaults.put("disc2", 225); // Rick and Morty: Evil Morty Theme
        discIds.add("disc3"); rawComparators.put("disc3", 3); rawDefaults.put("disc3", 317); // Claude Debussy - Clair de Lune
        discIds.add("disc4"); rawComparators.put("disc4", 4); rawDefaults.put("disc4", 266); // Lost in Space (DjNeratops)
        discIds.add("disc5"); rawComparators.put("disc5", 5); rawDefaults.put("disc5", 243); // Hans Zimmer - Interstellar
        discIds.add("disc6"); rawComparators.put("disc6", 6); rawDefaults.put("disc6", 335); // Eminem & D12 - My Band ft. Cameo
        discIds.add("disc7"); rawComparators.put("disc7", 7); rawDefaults.put("disc7", 249); // TBS - Mein Stern
        discIds.add("disc8"); rawComparators.put("disc8", 8); rawDefaults.put("disc8", 406); // Avenged Sevenfold - Buried Alive
        discIds.add("disc9"); rawComparators.put("disc9", 9); rawDefaults.put("disc9", 246); // Dame - Pave Low
        discIds.add("disc10"); rawComparators.put("disc10", 10); rawDefaults.put("disc10", 507); // Wardruna - Lyfjaberg
        discIds.add("disc11"); rawComparators.put("disc11", 11); rawDefaults.put("disc11", 323); // K.I.Z - Neuruppin
        discIds.add("disc12"); rawComparators.put("disc12", 12); rawDefaults.put("disc12", 219); // Alligatoah - Stay In Touch
        discIds.add("disc13"); rawComparators.put("disc13", 13); rawDefaults.put("disc13", 216); // Twenty One Pilots - Heathens - Stranger Things
        discIds.add("disc14"); rawComparators.put("disc14", 14); rawDefaults.put("disc14", 278); // Hoist the Colours - The Bass Singers
        discIds.add("disc15"); rawComparators.put("disc15", 15); rawDefaults.put("disc15", 206); // Linkin Park - Castle of Glass
        discIds.add("disc16"); rawComparators.put("disc16", 1); rawDefaults.put("disc16", 385); // Metallica - Nothing Else Matters
        discIds.add("disc17"); rawComparators.put("disc17", 2); rawDefaults.put("disc17", 278); // Nirvana - Smells Like Teen Spirit
        discIds.add("disc18"); rawComparators.put("disc18", 3); rawDefaults.put("disc18", 515); // Metallica - Master of Puppets
        discIds.add("disc19"); rawComparators.put("disc19", 4); rawDefaults.put("disc19", 158); // Kids
        discIds.add("disc20"); rawComparators.put("disc20", 5); rawDefaults.put("disc20", 244); // Bloodhound Gang - The Bad Touch
        discIds.add("disc21"); rawComparators.put("disc21", 6); rawDefaults.put("disc21", 254); // Gorillaz - Feel Good Inc.
        discIds.add("disc22"); rawComparators.put("disc22", 7); rawDefaults.put("disc22", 217); // Disturbed - Down With The Sickness
        discIds.add("disc23"); rawComparators.put("disc23", 8); rawDefaults.put("disc23", 249); // Vitas - The 7th Element
        discIds.add("disc24"); rawComparators.put("disc24", 9); rawDefaults.put("disc24", 321); // Daft Punk - One More Time
        discIds.add("disc25"); rawComparators.put("disc25", 10); rawDefaults.put("disc25", 219); // Drowning Pool - Bodies
        discIds.add("disc26"); rawComparators.put("disc26", 11); rawDefaults.put("disc26", 219); // Bad Apple
        discIds.add("disc27"); rawComparators.put("disc27", 12); rawDefaults.put("disc27", 491); // Hiroki Kikuta (Koudelka) - Waterfall
        discIds.add("disc28"); rawComparators.put("disc28", 13); rawDefaults.put("disc28", 235); // Skyrim Theme Song
        discIds.add("disc29"); rawComparators.put("disc29", 14); rawDefaults.put("disc29", 134); // W&W - OIIA OIIA
        discIds.add("disc30"); rawComparators.put("disc30", 15); rawDefaults.put("disc30", 206); // Oliver Tree - Life Goes On
        discIds.add("disc31"); rawComparators.put("disc31", 1); rawDefaults.put("disc31", 92); // Prelude
        discIds.add("disc32"); rawComparators.put("disc32", 2); rawDefaults.put("disc32", 169); // Oliver Tree & Robin Schulz - Miss You
        discIds.add("disc33"); rawComparators.put("disc33", 3); rawDefaults.put("disc33", 137); // Terraria Soundtrack: Overworld Day
        discIds.add("disc34"); rawComparators.put("disc34", 4); rawDefaults.put("disc34", 194); // Noisestorm - Crab Rave
        discIds.add("disc35"); rawComparators.put("disc35", 5); rawDefaults.put("disc35", 262); // ConcernedApe - Spring (The Valley Comes Alive)
        discIds.add("disc36"); rawComparators.put("disc36", 6); rawDefaults.put("disc36", 355); // M83 - Wait
        discIds.add("disc37"); rawComparators.put("disc37", 7); rawDefaults.put("disc37", 224); // Band of Horses - The Funeral
        discIds.add("disc38"); rawComparators.put("disc38", 8); rawDefaults.put("disc38", 315); // Ludovico Einaudi - Experience
        discIds.add("disc39"); rawComparators.put("disc39", 9); rawDefaults.put("disc39", 304); // Pixies - Where Is My Mind (WhyAsk! Remix)
        discIds.add("disc40"); rawComparators.put("disc40", 10); rawDefaults.put("disc40", 205); // LUM!X, Gabry Ponte - Monster (Gabry Ponte 2023 Remix)
        discIds.add("disc41"); rawComparators.put("disc41", 11); rawDefaults.put("disc41", 10); // Boney M - Rasputin
        discIds.add("disc42"); rawComparators.put("disc42", 12); rawDefaults.put("disc42", 10); // Somewhere over the Rainbow - Israel "IZ"
        discIds.add("disc43"); rawComparators.put("disc43", 13); rawDefaults.put("disc43", 10); // Sub Urban - UH OH!
        discIds.add("disc44"); rawComparators.put("disc44", 14); rawDefaults.put("disc44", 10); // Portal - Still Alive
        discIds.add("disc45"); rawComparators.put("disc45", 15); rawDefaults.put("disc45", 10); // Rise Against - Savior
        discIds.add("disc46"); rawComparators.put("disc46", 1); rawDefaults.put("disc46", 10); // The Rasmus - In the Shadows
        discIds.add("disc47"); rawComparators.put("disc47", 2); rawDefaults.put("disc47", 10); // Song of Durin (Complete Edition) - Clamavi De Profundis
        discIds.add("disc48"); rawComparators.put("disc48", 3); rawDefaults.put("disc48", 10); // P.O.D. - Youth of the Nation
        discIds.add("disc49"); rawComparators.put("disc49", 4); rawDefaults.put("disc49", 10); // Ummet Ozcan - Techno Shaman
        discIds.add("disc50"); rawComparators.put("disc50", 5); rawDefaults.put("disc50", 10); // Dame - Mein Haus
        discIds.add("disc51"); rawComparators.put("disc51", 6); rawDefaults.put("disc51", 10); // Eisenfunk - Pong
        discIds.add("disc52"); rawComparators.put("disc52", 7); rawDefaults.put("disc52", 10); // Stoßgebet (Medieval Techno Version)
        discIds.add("disc53"); rawComparators.put("disc53", 8); rawDefaults.put("disc53", 10); // DOOM Eternal OST - The Only Thing They Fear Is You
        discIds.add("disc54"); rawComparators.put("disc54", 9); rawDefaults.put("disc54", 10); // AWOLNATION - Sail
        discIds.add("disc55"); rawComparators.put("disc55", 10); rawDefaults.put("disc55", 10); // AWOLNATION - Jump Sit Stand March
        discIds.add("disc56"); rawComparators.put("disc56", 11); rawDefaults.put("disc56", 10); // The White Stripes - Seven Nation Army
        discIds.add("disc57"); rawComparators.put("disc57", 12); rawDefaults.put("disc57", 10); // Tenacious D - Tribute
        discIds.add("disc58"); rawComparators.put("disc58", 13); rawDefaults.put("disc58", 10); // snowfall
        discIds.add("disc59"); rawComparators.put("disc59", 14); rawDefaults.put("disc59", 10); // stellar
        discIds.add("disc60"); rawComparators.put("disc60", 15); rawDefaults.put("disc60", 10); // Fallen Kingdom - A Minecraft Parody of Coldplay's Viva la Vida
        discIds.add("disc61"); rawComparators.put("disc61", 1); rawDefaults.put("disc61", 10); // Revenge - A Minecraft Parody of Usher's DJ Got Us Fallin' In Love
        discIds.add("disc62"); rawComparators.put("disc62", 2); rawDefaults.put("disc62", 10); // MINECRAFT CREEPER RAP
        discIds.add("disc63"); rawComparators.put("disc63", 3); rawDefaults.put("disc63", 10); // Bring Me The Horizon - Can You Feel My Heart
        discIds.add("disc64"); rawComparators.put("disc64", 4); rawDefaults.put("disc64", 10); // The Cranberries - Zombie
        discIds.add("disc65"); rawComparators.put("disc65", 5); rawDefaults.put("disc65", 10); // Rammstein - Deutschland
        discIds.add("disc66"); rawComparators.put("disc66", 6); rawDefaults.put("disc66", 10); // Rammstein - Mein Herz Brennt
        discIds.add("disc67"); rawComparators.put("disc67", 7); rawDefaults.put("disc67", 10); // Epic Sax Gandalf
        discIds.add("disc68"); rawComparators.put("disc68", 8); rawDefaults.put("disc68", 10); // HEYYEYAAEYAAAEYAEYAA
        discIds.add("disc69"); rawComparators.put("disc69", 9); rawDefaults.put("disc69", 10); // AHHHHH
        discIds.add("disc70"); rawComparators.put("disc70", 10); rawDefaults.put("disc70", 10); // Coffin Dance
        discIds.add("disc71"); rawComparators.put("disc71", 11); rawDefaults.put("disc71", 10); // PIKOTARO - PPAP
        discIds.add("disc72"); rawComparators.put("disc72", 12); rawDefaults.put("disc72", 10); // THE MUFFIN SONG
        discIds.add("disc73"); rawComparators.put("disc73", 13); rawDefaults.put("disc73", 10); // Diggy Diggy Hole
        discIds.add("disc74"); rawComparators.put("disc74", 14); rawDefaults.put("disc74", 10); // Nathan Evans - Wellerman
        discIds.add("disc75"); rawComparators.put("disc75", 15); rawDefaults.put("disc75", 10); // Rahmschnitzel feat. Gronkh - Kohle Metal
        discIds.add("disc76"); rawComparators.put("disc76", 1); rawDefaults.put("disc76", 10); // Peter Fox - Alles neu
        discIds.add("disc77"); rawComparators.put("disc77", 2); rawDefaults.put("disc77", 10); // Deichkind - Bück Dich Hoch
        discIds.add("disc78"); rawComparators.put("disc78", 3); rawDefaults.put("disc78", 10); // SDP feat. Sido - Ne Leiche
        discIds.add("disc79"); rawComparators.put("disc79", 4); rawDefaults.put("disc79", 10); // 257ers - Holland
        discIds.add("disc80"); rawComparators.put("disc80", 5); rawDefaults.put("disc80", 10); // DEICHKIND - Leider Geil
        discIds.add("disc81"); rawComparators.put("disc81", 6); rawDefaults.put("disc81", 10); // Laserkraft 3D - Nein Mann
        discIds.add("disc82"); rawComparators.put("disc82", 7); rawDefaults.put("disc82", 10); // SKRILLEX - Bangarang feat. Sirah
        discIds.add("disc83"); rawComparators.put("disc83", 8); rawDefaults.put("disc83", 10); // Skrillex & Damian Jr. Gong Marley - Make It Bun Dem
        discIds.add("disc84"); rawComparators.put("disc84", 9); rawDefaults.put("disc84", 10); // David Guetta & Showtek - Bad ft. Vassy
        discIds.add("disc85"); rawComparators.put("disc85", 10); rawDefaults.put("disc85", 10); // LMFAO - Party Rock Anthem ft. Lauren Bennett, GoonRock
        discIds.add("disc86"); rawComparators.put("disc86", 11); rawDefaults.put("disc86", 10); // MACKLEMORE & RYAN LEWIS - THRIFT SHOP FEAT. WANZ
        discIds.add("disc87"); rawComparators.put("disc87", 12); rawDefaults.put("disc87", 10); // David Guetta - Play Hard ft. Ne-Yo, Akon
        discIds.add("disc88"); rawComparators.put("disc88", 13); rawDefaults.put("disc88", 10); // Justin Bieber - Sorry
        discIds.add("disc89"); rawComparators.put("disc89", 14); rawDefaults.put("disc89", 10); // Alan Walker - Faded
        discIds.add("disc90"); rawComparators.put("disc90", 15); rawDefaults.put("disc90", 10); // Sia - Chandelier
        discIds.add("disc91"); rawComparators.put("disc91", 1); rawDefaults.put("disc91", 10); // Levels - Avicii
        discIds.add("disc92"); rawComparators.put("disc92", 2); rawDefaults.put("disc92", 10); // Foster The People - Pumped Up Kicks
        discIds.add("disc93"); rawComparators.put("disc93", 3); rawDefaults.put("disc93", 10); // Benny Benassi - Satisfaction
        discIds.add("disc94"); rawComparators.put("disc94", 4); rawDefaults.put("disc94", 10); // Alex Gaudino feat. Crystal Waters - Destination Calabria
        discIds.add("disc95"); rawComparators.put("disc95", 5); rawDefaults.put("disc95", 10); // Lost in Space Vol.2
        discIds.add("disc96"); rawComparators.put("disc96", 6); rawDefaults.put("disc96", 10); // Lost in Space Vol.3
        discIds.add("disc97"); rawComparators.put("disc97", 7); rawDefaults.put("disc97", 10); // Lost in Space Vol.4
        discIds.add("disc98"); rawComparators.put("disc98", 8); rawDefaults.put("disc98", 10); // In a Heartbeat John Murphy Mix By DjNeratops
        discIds.add("disc99"); rawComparators.put("disc99", 9); rawDefaults.put("disc99", 10); // Kontra K - Letzte Träne
        discIds.add("disc100"); rawComparators.put("disc100", 10); rawDefaults.put("disc100", 10); // Lasgo - Something

        // Laengen-Ueberschreibungen aus config/MyMusic/DiscLengths.txt laden -
        // MUSS vor dem Aufbau von ALL passieren, da RecordItem-Laenge nach der
        // Registrierung nicht mehr aenderbar ist.
        ModDiscLengths.load(discIds, rawDefaults);

        for (String id : discIds) {
            int comparator = rawComparators.get(id);
            int defaultLength = rawDefaults.get(id);
            int finalLength = ModDiscLengths.getLength(id, defaultLength);
            ALL.add(new DiscDefinition(id, comparator, finalLength));
        }
    }
}
