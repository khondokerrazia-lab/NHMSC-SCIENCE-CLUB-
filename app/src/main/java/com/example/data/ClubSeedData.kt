package com.example.data

import com.example.model.*

object ClubSeedData {

    val SUPER_ADMIN_EMAIL = "khondokerrazia0@gmail.com"
    val SUPER_ADMIN_ALT_EMAIL = "khondokerrazia@gmail.com"

    val SUPER_ADMIN_EMAILS = setOf(
        "khondokerrazia0@gmail.com",
        "khondokerrazia@gmail.com",
        "shamsuddin@nhmsc.edu",
        "nusrat.admin@nhmsc.org",
        "nusrat.panel@nhmsc.org"
    )

    val initialUsers = listOf(
        User(
            id = "u_super_admin_1",
            name = "Khondoker Razia",
            email = SUPER_ADMIN_EMAIL,
            role = UserRole.SUPER_ADMIN,
            department = "Science Club Executive",
            phone = "+880 1700-000001",
            bio = "Super Admin 1 & Executive Director of NHMSC Science Club.",
            joinedDate = "2024-01-10"
        ),
        User(
            id = "u_super_admin_2",
            name = "Dr. A. K. M. Shamsuddin",
            email = "shamsuddin@nhmsc.edu",
            role = UserRole.SUPER_ADMIN,
            department = "Faculty Advisor - Physics",
            phone = "+880 1700-000002",
            bio = "Super Admin 2 & Physics Research Mentor.",
            joinedDate = "2024-02-01"
        ),
        User(
            id = "u_super_admin_3",
            name = "Nusrat Jahan",
            email = "nusrat.admin@nhmsc.org",
            role = UserRole.SUPER_ADMIN,
            department = "Executive Committee",
            phone = "+880 1700-000003",
            bio = "Super Admin 3 & General Secretary.",
            joinedDate = "2024-03-15"
        ),
        User(
            id = "u_leader_1",
            name = "Tariq Hasan",
            email = "tariq.leader@nhmsc.org",
            role = UserRole.TEAM_LEADER,
            department = "Robotics & AI Team",
            phone = "+880 1700-000004",
            bio = "Team Lead for Autonomous Rover Research Project.",
            joinedDate = "2024-05-10"
        ),
        User(
            id = "u_leader_2",
            name = "Sabiha Anjum",
            email = "sabiha.leader@nhmsc.org",
            role = UserRole.TEAM_LEADER,
            department = "Astronomy & Astrophysics",
            phone = "+880 1700-000005",
            bio = "Lead Developer for Solar Telescope Mapping.",
            joinedDate = "2024-06-20"
        ),
        User(
            id = "u_member_1",
            name = "Ayman Rahman",
            email = "ayman.member@nhmsc.org",
            role = UserRole.MEMBER,
            department = "Computer Science Grade 11",
            phone = "+880 1700-000006",
            bio = "Enthusiastic science club programmer & science fair participant.",
            joinedDate = "2025-01-05"
        ),
        User(
            id = "u_member_2",
            name = "Faria Hossain",
            email = "faria.member@nhmsc.org",
            role = UserRole.MEMBER,
            department = "Biochemistry Grade 12",
            phone = "+880 1700-000007",
            bio = "Passionate about genetics and molecular biology projects.",
            joinedDate = "2025-02-12"
        ),
        User(
            id = "u_guest_1",
            name = "Visitor Guest",
            email = "guest@nhmsc.org",
            role = UserRole.GUEST,
            department = "Public Guest",
            phone = "",
            bio = "Exploring NHMSC Science Club events and public resources.",
            joinedDate = "2026-07-01"
        )
    )

    val initialAnnouncements = listOf(
        Announcement(
            id = "ann_1",
            title = "🚀 Annual NHMSC National Science Festival 2026 Announced!",
            content = "We are thrilled to announce our flagship Science Festival featuring Project Showcases, Olympiads, Scientific Wall Magazines, and Robotics Competitions. Registration opens next week!",
            category = "Urgent",
            authorName = "Khondoker Razia",
            authorRole = "Super Admin",
            timestamp = "2026-07-20 09:30 AM",
            isUrgent = true
        ),
        Announcement(
            id = "ann_2",
            title = "🔬 Advanced Spectroscopy Lab Workshop",
            content = "Join us this Friday in Physics Lab 3 for a hands-on workshop on absorption spectroscopy and quantum excitation models.",
            category = "Workshop",
            authorName = "Dr. A. K. M. Shamsuddin",
            authorRole = "Panel Member",
            timestamp = "2026-07-18 02:15 PM",
            isUrgent = false
        ),
        Announcement(
            id = "ann_3",
            title = "🏆 National Physics Olympiad Winners Honored",
            content = "Congratulations to our club members who secured top 3 regional ranks in the Bangladesh Physics Olympiad!",
            category = "Competition",
            authorName = "Nusrat Jahan",
            authorRole = "Panel Member",
            timestamp = "2026-07-10 11:00 AM",
            isUrgent = false
        )
    )

    val initialProjects = listOf(
        Project(
            id = "proj_1",
            title = "🤖 Autonomous Terrain Exploration Rover",
            description = "Designing a micro-controller-powered rover equipped with LiDAR mapping, computer vision obstacle avoidance, and soil analysis sensors.",
            teamLeaderId = "u_leader_1",
            teamLeaderName = "Tariq Hasan",
            progressPercentage = 75,
            status = "In Progress",
            memberNamesJson = "Tariq Hasan, Ayman Rahman, Tanvir Ahmed",
            tags = "Robotics, AI, Electronics",
            fileUrlsJson = "https://example.com/rover_schematics.pdf, https://example.com/source_code.zip",
            imageUrl = "https://picsum.photos/seed/rover/600/400",
            lastUpdated = "2026-07-22"
        ),
        Project(
            id = "proj_2",
            title = "🔭 Solar Flare Spectrum Mapping",
            description = "High-resolution optical tracking of solar prominence flares using automated telescope mounts and spectrophotometers.",
            teamLeaderId = "u_leader_2",
            teamLeaderName = "Sabiha Anjum",
            progressPercentage = 90,
            status = "In Progress",
            memberNamesJson = "Sabiha Anjum, Faria Hossain",
            tags = "Astronomy, Physics, Optics",
            fileUrlsJson = "https://example.com/solar_data.csv",
            imageUrl = "https://picsum.photos/seed/telescope/600/400",
            lastUpdated = "2026-07-21"
        ),
        Project(
            id = "proj_3",
            title = "🌱 Eco-Friendly Water Purification Biofilter",
            description = "Low-cost water filtration membrane utilizing agricultural waste and activated charcoal for rural clean water access.",
            teamLeaderId = "u_super_admin",
            teamLeaderName = "Khondoker Razia",
            progressPercentage = 100,
            status = "Completed",
            memberNamesJson = "Khondoker Razia, Dr. Shamsuddin, Faria Hossain",
            tags = "Biochemistry, Ecology, Innovation",
            fileUrlsJson = "https://example.com/biofilter_report.pdf",
            imageUrl = "https://picsum.photos/seed/water/600/400",
            lastUpdated = "2026-06-30"
        )
    )

    val initialEvents = listOf(
        Event(
            id = "evt_1",
            title = "🌌 Stargazing & Astronomical Observation Night",
            description = "Night sky observation event featuring deep-space telescope viewings of Saturn's rings and Jupiter's Galilean moons.",
            date = "2026-08-05",
            time = "07:30 PM",
            venue = "NHMSC Campus Roof Observatory",
            category = "Observation",
            rsvpCount = 42,
            isUpcoming = true,
            passcode = "STAR2026"
        ),
        Event(
            id = "evt_2",
            title = "💻 Artificial Intelligence & Neural Networks Bootcamp",
            description = "Hands-on coding workshop exploring machine learning fundamentals, Python data science libraries, and neural networks.",
            date = "2026-08-12",
            time = "10:00 AM",
            venue = "Computer Lab 1",
            category = "Workshop",
            rsvpCount = 38,
            isUpcoming = true,
            passcode = "AIBOOT"
        ),
        Event(
            id = "evt_3",
            title = "🧪 Inter-College Chemistry Science Quiz",
            description = "Speed round chemistry problem-solving competition covering thermodynamics, organic reactions, and electrochemistry.",
            date = "2026-07-15",
            time = "02:00 PM",
            venue = "Auditorium Hall B",
            category = "Competition",
            rsvpCount = 65,
            isUpcoming = false,
            passcode = "CHEMQUIZ"
        )
    )

    val initialResources = listOf(
        LearningResource(
            id = "res_1",
            title = "Quantum Mechanics Essentials & Wave Equations",
            subject = "Physics",
            resourceType = "PDF Document",
            linkUrl = "https://arxiv.org/abs/quant-ph",
            description = "Comprehensive study notes covering wave-particle duality, Schrödinger equation, and quantum state vectors.",
            uploaderName = "Dr. A. K. M. Shamsuddin",
            dateAdded = "2026-07-12"
        ),
        LearningResource(
            id = "res_2",
            title = "Python for Scientific Computing & Data Analysis",
            subject = "Computer Science",
            resourceType = "Video Lecture",
            linkUrl = "https://youtube.com/results?search_query=scientific+python",
            description = "Step-by-step video series introducing NumPy, SciPy, Matplotlib, and Pandas for laboratory data analysis.",
            uploaderName = "Tariq Hasan",
            dateAdded = "2026-07-08"
        ),
        LearningResource(
            id = "res_3",
            title = "CRISPR-Cas9 Gene Editing Mechanism Overview",
            subject = "Biology",
            resourceType = "Research Paper",
            linkUrl = "https://nature.com/articles/crispr",
            description = "Detailed breakdown of molecular gene scissors, guide RNA sequences, and biomedical applications.",
            uploaderName = "Nusrat Jahan",
            dateAdded = "2026-06-25"
        )
    )

    val initialGallery = listOf(
        GalleryItem(
            id = "gal_1",
            title = "Robotics Lab Testing Session",
            category = "Lab Experiments",
            imageUrl = "https://picsum.photos/seed/roboticslab/800/600",
            description = "Club members assembling motor drivers and sensor arrays for the regional robotics competition.",
            date = "2026-07-14"
        ),
        GalleryItem(
            id = "gal_2",
            title = "Annual Science Exhibition Ribbon Cutting",
            category = "Science Fair",
            imageUrl = "https://picsum.photos/seed/sciencefair/800/600",
            description = "Inauguration ceremony led by panel advisor Dr. Shamsuddin and executive student leaders.",
            date = "2026-06-20"
        ),
        GalleryItem(
            id = "gal_3",
            title = "Field Trip to Atomic Energy Research Establishment",
            category = "Field Trips",
            imageUrl = "https://picsum.photos/seed/fieldtrip/800/600",
            description = "Exclusive educational tour exploring research reactors, isotope production, and radiation physics.",
            date = "2026-05-18"
        )
    )

    val initialCertificates = listOf(
        Certificate(
            id = "cert_1",
            title = "Certificate of Honor & Excellence",
            recipientName = "Khondoker Razia",
            recipientEmail = SUPER_ADMIN_EMAIL,
            certificateType = "Leadership Excellence",
            certificateCode = "NHMSC-2026-EXC-001",
            issueDate = "2026-07-01",
            issuerName = "NHMSC Science Club Executive Panel"
        ),
        Certificate(
            id = "cert_2",
            title = "Certificate of Project Achievement",
            recipientName = "Tariq Hasan",
            recipientEmail = "tariq.leader@nhmsc.org",
            certificateType = "Project Innovation",
            certificateCode = "NHMSC-2026-PRJ-002",
            issueDate = "2026-06-28",
            issuerName = "NHMSC Science Club Advisory Board"
        )
    )

    val initialLogs = listOf(
        ActivityLog(
            id = "log_1",
            userEmail = SUPER_ADMIN_EMAIL,
            userRole = "SUPER_ADMIN",
            action = "System Initialization",
            details = "NHMSC Science Club platform database seeded and verified successfully.",
            timestamp = "2026-07-24 10:00:00"
        ),
        ActivityLog(
            id = "log_2",
            userEmail = "shamsuddin@nhmsc.edu",
            userRole = "PANEL_MEMBER",
            action = "Resource Uploaded",
            details = "Uploaded Quantum Mechanics Essentials study guide to Learning Hub.",
            timestamp = "2026-07-23 14:20:00"
        )
    )
}
