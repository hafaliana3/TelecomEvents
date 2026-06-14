package com.telecom.events.model

data class SubActivity(
    val id: Int,
    val title: String,
    val description: String,
    val date: String,
    val time: String,
    val location: String,
    val iconRes: Int,
    var isRegistered: Boolean = false
)

data class Event(
    val id: Int,
    val title: String,
    val subtitle: String,
    val description: String,
    val dateRange: String,
    val colorHex: String,
    val emoji: String,
    val subActivities: List<SubActivity>
)

object EventRepository {
    fun getEvents(): List<Event> = listOf(
        Event(
            id = 1,
            title = "Semaine Telecom",
            subtitle = "Semaine de la mention",
            description = "Une semaine dédiée aux découvertes technologiques, à l'innovation et au partage de connaissances en télécommunications.",
            dateRange = "15 – 19 Juil 2025",
            colorHex = "#1A73E8",
            emoji = "📡",
            subActivities = listOf(
                SubActivity(1, "Jardinage", "Activité de verdure et développement durable au campus, plantation d'arbres et sensibilisation à l'environnement.", "15 Juillet 2025", "08h00 – 11h00", "Campus Principal", 0),
                SubActivity(2, "Conférence", "Conférence sur les avancées en 5G, IoT et intelligence artificielle par des experts du domaine telecom.", "17 Juillet 2025", "09h00 – 12h00", "Amphi A", 0),
                SubActivity(3, "Visite d'entreprise", "Visite d'une entreprise leader en télécommunications pour découvrir le monde professionnel.", "19 Juillet 2025", "07h30 – 17h00", "Antananarivo", 0)
            )
        ),
        Event(
            id = 2,
            title = "Excursion",
            subtitle = "Sorties & Compétitions",
            description = "Des activités sportives et ludiques pour renforcer la cohésion entre étudiants et célébrer l'esprit d'équipe.",
            dateRange = "22 – 23 Juil 2025",
            colorHex = "#34A853",
            emoji = "🏆",
            subActivities = listOf(
                SubActivity(4, "Final Inter-classe", "Grande finale des compétitions sportives inter-classes. Football, basketball et volleyball au programme.", "22 Juillet 2025", "14h00 – 18h00", "Terrain de sport", 0),
                SubActivity(5, "Loisir", "Journée de détente et de divertissement : jeux, musique, gastronomie et activités récréatives.", "23 Juillet 2025", "10h00 – 17h00", "Parc Municipal", 0)
            )
        ),
        Event(
            id = 3,
            title = "Mini Projet",
            subtitle = "Concours & Innovation",
            description = "Concours techniques mettant en valeur les compétences algorithmiques et créatives des étudiants en télécom.",
            dateRange = "25 – 26 Juil 2025",
            colorHex = "#FF6D00",
            emoji = "💡",
            subActivities = listOf(
                SubActivity(6, "Concours Get Algo", "Compétition d'algorithmique et de programmation. Résolvez des problèmes complexes en un temps limité.", "25 Juillet 2025", "08h00 – 17h00", "Salle Info 1 & 2", 0),
                SubActivity(7, "Concours de Projet", "Présentation de projets innovants en télécommunications devant un jury de professionnels.", "26 Juillet 2025", "09h00 – 16h00", "Salle Polyvalente", 0)
            )
        ),
        Event(
            id = 4,
            title = "Réception",
            subtitle = "Gala & Célébration",
            description = "La soirée de clôture grandiose pour célébrer tous les lauréats et partager un moment festif inoubliable.",
            dateRange = "28 Juil 2025",
            colorHex = "#9C27B0",
            emoji = "🎉",
            subActivities = listOf(
                SubActivity(8, "Remise de trophées", "Cérémonie officielle de remise de trophées et diplômes pour tous les gagnants des différentes compétitions.", "28 Juillet 2025", "15h00 – 17h00", "Grande Salle", 0),
                SubActivity(9, "Déjeuner dansant", "Soirée festive avec repas gastronomique, musique live et danse pour clôturer en beauté la semaine.", "28 Juillet 2025", "18h00 – 23h00", "Restaurant du Campus", 0)
            )
        )
    )
}
