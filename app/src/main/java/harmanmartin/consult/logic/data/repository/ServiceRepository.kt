package harmanmartin.consult.logic.data.repository

import harmanmartin.consult.logic.data.model.ServiceModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.time.LocalTime

class ServiceRepository {
    private val services: List<ServiceModel> = listOf(
        ServiceModel(
            id = 1,
            name = "Strategic Business Planning",
            description = "Develop a robust long-term strategy aligned with your company's vision and market realities. We analyse your competitive landscape, define growth objectives, and co-create a roadmap to outperform competitors and unlock new revenue streams.",
            category = "Strategy",
            price = 2500.00,
            durationMinutes = 120,
            features = listOf(
                "Competitive landscape analysis",
                "SWOT & PESTLE frameworks",
                "3-year roadmap creation",
                "KPI definition & tracking",
                "Executive presentation"
            ),
            availableTime = listOf(LocalTime.of(9, 0), LocalTime.of(14, 0)),
            imageUrl = "https://insidecenter.com.br/wp-content/uploads/2023/05/planejamento-vendas-startups.jpg"
        ),
        ServiceModel(
            id = 2,
            name = "Organisational Restructuring",
            description = "Transform your organisational design to improve agility, reduce costs, and align roles with strategic priorities. We facilitate the redesign of reporting structures, team responsibilities, and decision-making processes.",
            category = "Organisational",
            price = 3200.00,
            durationMinutes = 180,
            features = listOf(
                "Current-state assessment",
                "Role clarity workshops",
                "New org-chart design",
                "Change impact analysis",
                "Transition planning"
            ),
            availableTime = listOf(LocalTime.of(10, 0), LocalTime.of(15, 0)),
            imageUrl = "https://elcina.com/assets/img/about_organisation.jpg"
        ),
        ServiceModel(
            id = 3,
            name = "Operational Efficiency Audit",
            description = "Identify bottlenecks, waste, and inefficiencies across your core operations. Using lean and six-sigma methodologies, we uncover cost-saving opportunities and design optimised workflows that improve throughput and reduce errors.",
            category = "Operations",
            price = 1800.00,
            durationMinutes = 90,
            features = listOf(
                "Process mapping & analysis",
                "Waste identification (lean)",
                "Efficiency benchmarking",
                "Quick-win recommendations",
                "Implementation support"
            ),
            availableTime = listOf(LocalTime.of(9, 30), LocalTime.of(13, 0)),
            imageUrl = "https://jujumexico.com/wp-content/uploads/2022/12/Como-estructurar-un-plan.jpg"
        ),
        ServiceModel(
            id = 4,
            name = "Change Management Programme",
            description = "Lead your organisation through transformation with confidence. We design and execute stakeholder engagement plans, communication strategies, and training programmes that drive adoption and minimise resistance to change.",
            category = "Change",
            price = 2800.00,
            durationMinutes = 150,
            features = listOf(
                "Stakeholder mapping",
                "Communication strategy",
                "Training programme design",
                "Resistance management",
                "Progress monitoring"
            ),
            availableTime = listOf(LocalTime.of(11, 0), LocalTime.of(16, 0)),
            imageUrl = "https://wallpapers.com/images/hd/exchange-1920-x-1080-wallpaper-e9cj5vetvzdprpbe.jpg"
        ),
        ServiceModel(
            id = 5,
            name = "Executive Leadership Coaching",
            description = "One-to-one coaching sessions for C-suite and senior leaders looking to sharpen strategic thinking, communication, and leadership presence. Fully tailored to your personal and professional development goals.",
            category = "Leadership",
            price = 950.00,
            durationMinutes = 60,
            features = listOf(
                "Personal leadership assessment",
                "Bespoke coaching agenda",
                "360° feedback facilitation",
                "Ongoing session support",
                "Progress reviews"
            ),
            availableTime = listOf(LocalTime.of(8, 0), LocalTime.of(12, 0), LocalTime.of(17, 0)),
            imageUrl = "https://marketing.webassets.siemens-healthineers.com/63ee3fa6dc70da56/6457b603f03a/v/dd4901c4c169/siemens-healthineers_es_public-private-partnerships_value-for-money.jpg"
        ),
        ServiceModel(
            id = 6,
            name = "Market Entry Strategy",
            description = "Expand into new markets with a data-driven entry strategy. We research target geographies, analyse demand signals, size the opportunity, and design a market entry playbook including go-to-market tactics and risk mitigation plans.",
            category = "Strategy",
            price = 3500.00,
            durationMinutes = 180,
            features = listOf(
                "Market sizing & segmentation",
                "Competitive positioning",
                "Entry mode selection",
                "Go-to-market playbook",
                "Risk & mitigation framework"
            ),
            availableTime = listOf(LocalTime.of(10, 0), LocalTime.of(14, 0)),
            imageUrl = "https://ipexx-systems.de/wp-content/uploads/2024/02/ITProjekte-Titelbild.jpg"
        ),
        ServiceModel(
            id = 7,
            name = "HR Strategy & Talent Planning",
            description = "Build a people strategy that attracts, develops, and retains the talent your business needs to thrive. We cover workforce planning, succession management, compensation benchmarking, and culture development.",
            category = "Organisational",
            price = 2200.00,
            durationMinutes = 120,
            features = listOf(
                "Workforce planning analysis",
                "Succession mapping",
                "Compensation benchmarking",
                "Culture & engagement audit",
                "Talent acquisition strategy"
            ),
            availableTime = listOf(LocalTime.of(9, 0), LocalTime.of(15, 0)),
            imageUrl = "https://connecteam.com/wp-content/uploads/2023/12/essential-employee-training-tools.jpg"
        ),
        ServiceModel(
            id = 8,
            name = "Digital Transformation Advisory",
            description = "Navigate the complexity of digital transformation with an expert advisory partner. We help you define a digital roadmap, select enabling technologies, manage technology vendors, and build internal digital capabilities.",
            category = "Operations",
            price = 4000.00,
            durationMinutes = 240,
            features = listOf(
                "Digital maturity assessment",
                "Technology roadmap design",
                "Vendor evaluation & selection",
                "Change & adoption planning",
                "ROI modelling"
            ),
            availableTime = listOf(LocalTime.of(10, 30), LocalTime.of(14, 30)),
            imageUrl = "https://cdn.blastness.biz/media/1410/top/thumbs/full/iot.jpg"
        ),
    )

    fun observeAll(): Flow<List<ServiceModel>> {
        return flowOf(services)
    }

    fun observeById(id: Int): Flow<ServiceModel?> {
        val service = services.firstOrNull { service -> service.id == id }
        return flowOf(service)
    }

    fun getById(id: Int): ServiceModel? {
        return services.firstOrNull { service -> service.id == id }
    }
}
