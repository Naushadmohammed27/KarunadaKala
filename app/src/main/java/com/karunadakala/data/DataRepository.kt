package com.karunadakala.data

import com.karunadakala.model.ArtForm
import com.karunadakala.model.Artisan
import com.karunadakala.model.Event

object DataRepository {

    val artForms: List<ArtForm> = listOf(
        ArtForm(
            id = "yakshagana",
            name = "Yakshagana",
            emoji = "🎪",
            category = "performance",
            region = "Coastal Karnataka — Udupi, Dakshina Kannada",
            shortDesc = "Ancient dance-drama combining music, dialogue, costume and stage techniques.",
            fullDesc = "Yakshagana is a traditional theatre form that evolved in the coastal districts of Karnataka. It combines dance, music, dialogue and costume to depict stories from the Mahabharata, Ramayana, and Puranas. Performances typically last all night, from dusk to dawn.",
            history = "Dates back to the 11th century. The word Yaksha-Gana literally means \"Song of the Celestials.\" Major troupes (Melas) include Dharmasthala Mela and Kateel Mela.",
            videoTitle = "Yakshagana — Ramayana Scene",
            hasGiTag = false
        ),
        ArtForm(
            id = "kinnal",
            name = "Kinnal Toys",
            emoji = "🪆",
            category = "craft",
            region = "Koppal District, North Karnataka",
            shortDesc = "Hand-carved wooden toys painted with bold natural colors and fine brushwork.",
            fullDesc = "Kinnal craft involves creating wooden figures of gods, animals and folk characters using light, soft wood. The toys are hand-painted using natural colours and fine brushes, following patterns passed down through generations of the Chitrakara community.",
            history = "A 400-year-old tradition originating from the village of Kinnal in Koppal. Recognized with Geographical Indication (GI) tag in 2006.",
            videoTitle = "Kinnal Craftsman at Work",
            hasGiTag = true
        ),
        ArtForm(
            id = "bidriware",
            name = "Bidriware",
            emoji = "🏺",
            category = "craft",
            region = "Bidar, North Karnataka",
            shortDesc = "Metal craft with stunning silver inlay on blackened zinc-copper alloy.",
            fullDesc = "Bidriware is a metal handicraft originating from Bidar. The craft involves casting zinc-copper alloy into shapes, etching intricate patterns, and inlaying pure silver wire. The unique black color comes from a special soil found only near the Bidar fort.",
            history = "Introduced by Persian craftsmen during the Bahmani Sultanate in the 14th century. GI tag awarded in 2000. Named after Bidar city.",
            videoTitle = "Bidriware Silver Inlay Process",
            hasGiTag = true
        ),
        ArtForm(
            id = "dollu",
            name = "Dollu Kunitha",
            emoji = "🥁",
            category = "dance",
            region = "North Karnataka — Dharwad, Gadag",
            shortDesc = "Vigorous drum dance performed by the Kuruba community — bold and energetic.",
            fullDesc = "Dollu Kunitha is a group dance form where performers play large drums (Dollu) tied around their waists while dancing. It is performed by the Kuruba shepherd community during festivals and is known for its high energy, swift body movements and loud rhythmic beats.",
            history = "A folk tradition of the Kuruba community, performed as worship of Beereshwara. Typically involves groups of 16 or more performers.",
            videoTitle = "Dollu Kunitha Live Performance",
            hasGiTag = false
        ),
        ArtForm(
            id = "ilkal",
            name = "Ilkal Weaving",
            emoji = "🧵",
            category = "craft",
            region = "Ilkal, Bagalkot District",
            shortDesc = "Traditional silk-cotton sarees with unique Kasuti embroidery and Tope Teni border.",
            fullDesc = "Ilkal sarees are handwoven silk-cotton sarees with a distinctive Tope Teni border, where the body and border are woven separately and joined using a special technique (Kondi). They feature traditional Kasuti embroidery motifs like lotus, Gopura and chariot.",
            history = "Over 2000 years old tradition. The town of Ilkal in Bagalkot has been a weaving center since ancient times. GI tag awarded in 2010.",
            videoTitle = "Ilkal Handloom Weaving Demo",
            hasGiTag = true
        ),
        ArtForm(
            id = "ganjifa",
            name = "Ganjifa Cards",
            emoji = "🎴",
            category = "craft",
            region = "Mysuru — Chitrakala Tradition",
            shortDesc = "Circular hand-painted playing cards made from cloth, ivory or shell.",
            fullDesc = "Mysore Ganjifa are hand-painted circular cards made by Chitrakara artisans. Each card is individually painted with mythological scenes and requires 3-4 days to complete. A complete set has 8 suits of 12 cards each (96 total).",
            history = "Introduced from Persia via Mughal courts in the 16th century. Mysore Ganjifa is now a rare surviving tradition, kept alive by a handful of families.",
            videoTitle = "Ganjifa Card Painting",
            hasGiTag = false
        ),
        ArtForm(
            id = "lambani",
            name = "Lambani Embroidery",
            emoji = "🪡",
            category = "craft",
            region = "Sandur, Ballari District",
            shortDesc = "Vibrant embroidery by Lambani tribal women using mirrors, beads and thread.",
            fullDesc = "Lambani (Banjara) embroidery is known for its riot of colors, geometric patterns, and use of mirrors, beads, shells and coins. The Lambani women of Sandur create everything from bags to wall hangings to garments with this distinctive style.",
            history = "A nomadic tribal tradition of the Lambani (Banjara) community. GI tag awarded in 2009. Each piece is unique — no two are ever the same.",
            videoTitle = "Lambani Women Embroider",
            hasGiTag = true
        ),
        ArtForm(
            id = "mysorepainting",
            name = "Mysore Painting",
            emoji = "🖼️",
            category = "craft",
            region = "Mysuru — Royal Tradition",
            shortDesc = "Classical style of painting known for its elegance, fine lines and use of gold leaf.",
            fullDesc = "Mysore paintings are known for their elegance, muted colours, and intricate details. Gold foil (Gesso work) is applied to create embossed jewellery and clothing on deities. Subject matter is predominantly religious, depicting gods and goddesses.",
            history = "Developed under the patronage of Mysore kings during the Vijayanagara empire (14th-15th century). GI tag awarded in 2011.",
            videoTitle = "Mysore Painting — Gold Leaf Work",
            hasGiTag = true
        )
    )

    val artisans: List<Artisan> = listOf(
        Artisan("1", "Raju Shilpi", "Bidriware", "WORKSHOP",
            17.9104, 76.8223, "Bidar", "Near Bidar Fort, Bidar",
            "9876500001", "National Award winner, 35 years experience. 2-day workshops available.",
            "", "🏺", 4.8f, true, "Every Saturday 10AM–1PM", "35 years", 5, 80),
        Artisan("2", "Yakshagana Dharmasthala Mela", "Yakshagana", "PERFORMANCE",
            12.9578, 75.2695, "Dakshina Kannada", "Dharmasthala Temple Complex",
            "9876500002", "Most famous Yakshagana troupe. Season runs Oct–May.",
            "", "🎪", 4.9f, false, "Oct to May, Nightly", "200+ years tradition", 70, 20),
        Artisan("3", "Hampamma Chitrakara", "Kinnal Toys", "ARTISAN",
            15.3514, 76.1530, "Koppal", "Kinnal Village, Koppal",
            "9876500003", "5th generation craftsperson. Exports to 12 countries.",
            "", "🪆", 4.7f, true, "Mon–Sat 9AM–5PM", "30 years", 40, 50),
        Artisan("4", "Ilkal Weavers Cooperative", "Ilkal Weaving", "WORKSHOP",
            16.0667, 75.8333, "Bagalkot", "Ilkal Town, Bagalkot",
            "9876500004", "120 weavers cooperative. Loom tours available.",
            "", "🧵", 4.6f, true, "Weekdays 10AM–4PM", "Generations old", 30, 45),
        Artisan("5", "Dollu Kunitha Seva Trust", "Dollu Kunitha", "PERFORMANCE",
            12.9716, 77.5946, "Dharwad", "Cultural Grounds, Dharwad",
            "9876500005", "Award-winning group of 24 performers. Available for events.",
            "", "🥁", 4.5f, false, "Weekends 5PM–8PM", "25 years", 35, 30),
        Artisan("6", "Mysore Heritage Painters", "Mysore Painting", "SHOP",
            12.2958, 76.6394, "Mysuru", "Devaraja Market, Mysuru",
            "9876500006", "Palace-style paintings. Weekday workshops available.",
            "", "🖼️", 4.8f, true, "Daily 10AM–7PM", "40 years", 85, 60)
    )

    val events: List<Event> = listOf(
        Event(1, "🎪", "Yakshagana — Ramayana Night", "Udupi Town Hall", "18 May", "7:00 PM",
            "performance", true, "Free", "An all-night performance by the Dharmasthala Mela troupe depicting scenes from Ramayana. Traditional costumes, live music, and dramatic storytelling.",
            "https://images.unsplash.com/photo-1628155930542-3c7a64e2c833?auto=format&fit=crop&q=80&w=400"),
        Event(2, "🥁", "Dollu Kunitha State Competition", "Dharwad Cultural Grounds", "22 May", "4:00 PM",
            "performance", true, "Free", "15 troupes from across North Karnataka. Special prizes sponsored by the State Government Department of Kannada and Culture.",
            "https://images.unsplash.com/photo-1514525253344-f814d0c9e583?auto=format&fit=crop&q=80&w=400"),
        Event(3, "🏺", "Bidriware Workshop — Beginners", "Bidar Heritage Center", "25 May", "10:00 AM",
            "workshop", false, "₹300", "Learn the ancient art of Bidri silver inlay from master artisan Raju Shilpi. Materials provided. Take home your own small creation.",
            "https://images.unsplash.com/photo-1584622650111-993a426fbf0a?auto=format&fit=crop&q=80&w=400"),
        Event(4, "🪆", "Kinnal Toys Painting Class", "Koppal Art Center", "28 May", "11:00 AM",
            "workshop", false, "₹200", "Paint your own Kinnal toy under the guidance of 5th-generation craftsperson Hampamma. Pre-carved toys provided. Kids welcome.",
            "https://images.unsplash.com/photo-1513364776144-60967b0f800f?auto=format&fit=crop&q=80&w=400"),
        Event(5, "🧵", "Ilkal Saree Exhibition & Sale", "Bengaluru Palace Grounds", "1 Jun", "10:00 AM",
            "performance", true, "Free", "60+ weavers from Ilkal showcase their work. Opportunity to buy directly from the makers. Weaving demonstration every 2 hours.",
            "https://images.unsplash.com/photo-1620799140408-edc6dcb6d633?auto=format&fit=crop&q=80&w=400"),
        Event(6, "🖼️", "Mysore Painting Masterclass", "Mysore Palace Heritage Hall", "5 Jun", "9:00 AM",
            "workshop", false, "₹500", "3-day intensive workshop on classical Mysore painting style including Gesso (gold foil) work. Limited to 12 participants.",
            "https://images.unsplash.com/photo-1579783902614-a3fb3927b6a5?auto=format&fit=crop&q=80&w=400")
    )

    fun getArtById(id: String): ArtForm? = artForms.find { it.id == id }

    fun filterArtsByCategory(category: String): List<ArtForm> =
        if (category == "all") artForms else artForms.filter { it.category == category }

    fun filterEventsByType(type: String): List<Event> = when (type) {
        "all" -> events
        "free" -> events.filter { it.isFree }
        else -> events.filter { it.type == type }
    }

    fun searchAll(query: String): Pair<List<ArtForm>, List<Artisan>> {
        val q = query.lowercase()
        val arts = artForms.filter {
            it.name.lowercase().contains(q) || it.region.lowercase().contains(q) || it.shortDesc.lowercase().contains(q)
        }
        val artists = artisans.filter {
            it.name.lowercase().contains(q) || it.artForm.lowercase().contains(q) || it.district.lowercase().contains(q)
        }
        return Pair(arts, artists)
    }
}
