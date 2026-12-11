package com.example.mlimi365.model

data class CropGuide(
    val id: String,
    val name: String,
    val emoji: String,
    val category: String,
    val plantingSeason: String,
    val plantingGuide: String,
    val spacing: String,
    val fertilizer: String,
    val weeding: String,
    val harvesting: String,
    val nameNy: String = "",
    val categoryNy: String = "",
    val plantingSeasonNy: String = "",
    val plantingGuideNy: String = "",
    val spacingNy: String = "",
    val fertilizerNy: String = "",
    val weedingNy: String = "",
    val harvestingNy: String = ""
)

data class MonthInfo(
    val monthNumber: Int, // 1 to 12
    val monthName: String,
    val periodTitle: String,
    val seasonType: String, // "Dry", "Land Prep", "Planting & Rainy", "Weeding", "Harvest"
    val description: String,
    val activities: List<String>,
    val suitableCrops: List<String>,
    val monthNameNy: String = "",
    val periodTitleNy: String = "",
    val seasonTypeNy: String = "",
    val descriptionNy: String = "",
    val activitiesNy: List<String> = emptyList()
)

object OfflineFarmingRepository {
    val crops: MutableList<CropGuide> = mutableListOf(
        CropGuide(
            id = "maize",
            name = "Maize",
            emoji = "🌽",
            category = "Cereals",
            plantingSeason = "Nov – Dec (Rainy Season)",
            plantingGuide = "Plant 2-3 seeds per station at a depth of 3-5 cm with the onset of reliable rains.",
            spacing = "75 cm between rows and 25 cm between stations (1 seed per hole) or 90 cm x 50 cm (2 seeds).",
            fertilizer = "Apply basal dressing (NPK / Compound D) at planting (2 bags per acre). Top dress with Urea when maize is knee-high (at 4-6 weeks).",
            weeding = "First weeding at 2-3 weeks after germination. Second weeding before top-dressing / canopy closure.",
            harvesting = "Harvest when cobs turn brown, husks are dry, and grain moisture content is around 20-25% (test hardness with thumbnail).",
            nameNy = "Chimanga",
            categoryNy = "Mbeu Za Mbuto (Cereals)",
            plantingSeasonNy = "Novembala – Disembala (Nthawi ya Mvula)",
            plantingGuideNy = "Dzalani mbewu 2-3 pa dzenje pa mozama wa 3-5 cm mukangofika mvula yabwino yokwanira.",
            spacingNy = "75 cm pakati pa mizere ndi 25 cm pakati pa mapando (mbewu 1 pa dzenje) kapena 90 cm x 50 cm (mbewu 2).",
            fertilizerNy = "Ikani feteleza wa m'munsi (NPK / Compound D) podzala. Thirani feteleza wa Urea mbewu ikafika pa bondo (masabata 4-6).",
            weedingNy = "Kupala koyamba patatha masabata 2-3 pambuyo pomera. Kupala kachiwiri musanathire feteleza wachiwiri wa Urea.",
            harvestingNy = "Kololani zokolola zikauma pa munda ndi pakamanga zokolola zakucha ndiponso mankhusu akauma."
        ),
        CropGuide(
            id = "beans",
            name = "Beans",
            emoji = "🫘",
            category = "Legumes",
            plantingSeason = "Nov – Jan (Rainy Season)",
            plantingGuide = "Plant certified disease-free seeds in shallow furrows 3-5 cm deep.",
            spacing = "50 cm between rows and 10 cm between plants.",
            fertilizer = "Usually requires little nitrogen. Apply basal D fertilizer if soils are poor. Inoculation can improve nitrogen fixation.",
            weeding = "Keep weed-free during early vegetative growth (first 4 weeks). Avoid weeding when plants are wet to prevent disease spread.",
            harvesting = "Harvest when pods turn yellow/brown and rattle when shaken. Can be pulled whole and sun-dried.",
            nameNy = "Nyemba",
            categoryNy = "Mbewu za Nyemba (Legumes)",
            plantingSeasonNy = "Novembala – Januwale (Nthawi ya Mvula)",
            plantingGuideNy = "Dzalani mbewu zamtundu wabwino pakuya kwa 3-5 cm pa dzenje pambuyo pokonza munda.",
            spacingNy = "50 cm pakati pa mizere ndi 10 cm pakati pa mbewu zili m'munda.",
            fertilizerNy = "Nyemba zimasowa feteleza wochepa wa nitrogen. Thirani feteleza wa D ngati nthaka ndi yopanda mphamvu.",
            weedingNy = "Palani m'masabata 4 oyamba. Musapalire konyowa kwambiri kupewa kufalitsa matenda pa mbewu.",
            harvestingNy = "Kololani zitsontho zikayamba kuthothoka, kusanduka achikasu ndi kuuma bwino."
        ),
        CropGuide(
            id = "groundnuts",
            name = "Groundnuts",
            emoji = "🥜",
            category = "Legumes",
            plantingSeason = "Nov – Dec (Rainy Season)",
            plantingGuide = "Shelled kernels should be treated with fungicides before planting. Plant 1 seed per hole at 4-5 cm depth.",
            spacing = "45 cm between rows and 10-15 cm between plants.",
            fertilizer = "Apply gypsum at flowering for proper pod filling and shell development. Avoid excess nitrogen.",
            weeding = "Weed early before pegging starts. Do not disturb soil or turn branches once pegging and flowering begin.",
            harvesting = "Harvest when leaves turn yellow and inner shells show dark veins. Pull plants and cure in stacks.",
            nameNy = "Mtedza",
            categoryNy = "Mbewu za Nyemba (Legumes)",
            plantingSeasonNy = "Novembala – Disembala (Nthawi ya Mvula)",
            plantingGuideNy = "Dzalani mbewu 1 pa dzenje m'mozama wa 4-5 cm pambuyo posankha mbewu zathanzi.",
            spacingNy = "45 cm pakati pa mizere ndi 10-15 cm pakati pa mapando.",
            fertilizerNy = "Thirani feteleza wa Gypsum pa nthawi yamaluwa kuti mtedza udzaze ndi kukulitsa mtedza m'nthaka.",
            weedingNy = "Palani koyamba msanga musanayambe kuphuka maluwa. Musasokoneze nthaka maluwa akayamba kuthira m'nthaka.",
            harvestingNy = "Kololani masamba akayamba kusanduka achikasu ndi zikoko zam'kati zikayamba kuuma."
        ),
        CropGuide(
            id = "soybeans",
            name = "Soybeans",
            emoji = "🌱",
            category = "Legumes",
            plantingSeason = "Nov – Dec (Rainy Season)",
            plantingGuide = "Plant in well-drained soils at 3 cm depth. Inoculate seeds with Rhizobium inoculant for better yields.",
            spacing = "45-60 cm between rows and 5 cm between plants.",
            fertilizer = "Low nitrogen requirement. Apply single superphosphate (SSP) at planting for root and nodule development.",
            weeding = "Keep weed-free for the first 4-6 weeks until crop canopy covers the ground.",
            harvesting = "Harvest when 90% of pods have turned brown and seeds rattle inside. Cut at base or pull.",
            nameNy = "Soya",
            categoryNy = "Mbewu za Nyemba (Legumes)",
            plantingSeasonNy = "Novembala – Disembala (Nthawi ya Mvula)",
            plantingGuideNy = "Dzalani m'nthaka yakonzedwa bwino pa mozama wa 3 cm pambuyo poikamo inoculant.",
            spacingNy = "45-60 cm pakati pa mizere ndi 5 cm pakati pa mbewu.",
            fertilizerNy = "Kufunika kwa feteleza wa nitrogen ndi kochepa. Thirani Single Superphosphate (SSP) podzala.",
            weedingNy = "Palani m'masabata 4-6 oyamba mpaka masamba aphimbe nthaka yonse.",
            harvestingNy = "Kololani 90% ya zitsontho zikauma ndikusanduka za maula ndiponso mbewu zikalira m'zitsontho."
        ),
        CropGuide(
            id = "cassava",
            name = "Cassava",
            emoji = "🥔",
            category = "Tubers",
            plantingSeason = "Nov – Jan (Rainy Season)",
            plantingGuide = "Use healthy disease-free stem cuttings (20-30 cm long). Plant horizontally or slanted with 2/3 underground.",
            spacing = "1m x 1m spacing for optimal root expansion.",
            fertilizer = "Farmyard manure or NPK compound applied 4-6 weeks after sprouting if soils are depleted.",
            weeding = "Frequent weeding required during the first 3-4 months until the canopy closes.",
            harvesting = "Harvest from 8 to 12 months depending on variety by carefully digging up roots.",
            nameNy = "Chinangwa",
            categoryNy = "Mbewu za M'nthaka (Tubers)",
            plantingSeasonNy = "Novembala – Januwale (Nthawi ya Mvula)",
            plantingGuideNy = "Dzalani zithonje zathanzi (20-30 cm ya kutali) mwa kugona kapena kupendama pa mozama wabwino.",
            spacingNy = "1m x 1m pakati pa zithonje kuti mbatata zikule bwino m'nthaka.",
            fertilizerNy = "Manyowa a ziweto kapena NPK thirani pambuyo pa masabata 4-6 zithonje zitaphukira.",
            weedingNy = "Palani pafupipafupi m'miyezi 3-4 oyamba musanaphimbe nthaka.",
            harvestingNy = "Kololani kuyambira miyezi 8 mpaka 12 kudalira mtundu wa chinangwa powumba mosamala."
        ),
        CropGuide(
            id = "sweet_potatoes",
            name = "Sweet Potatoes",
            emoji = "🍠",
            category = "Tubers",
            plantingSeason = "Nov – Feb (Rainy Season)",
            plantingGuide = "Use healthy vine cuttings (30 cm long). Plant on ridges with 2/3 of the vine buried.",
            spacing = "90 cm between ridges and 30 cm between plants.",
            fertilizer = "Potassium-rich fertilizers or compost manure help root tuber enlargement.",
            weeding = "Earthing up and weeding during the first 6 weeks before vines cover the ridges.",
            harvesting = "Harvest when leaves begin to yellow (3.5 to 5 months after planting).",
            nameNy = "Mbatata",
            categoryNy = "Mbewu za M'nthaka (Tubers)",
            plantingSeasonNy = "Novembala – Febuluwale (Nthawi ya Mvula)",
            plantingGuideNy = "Dzalani miyala ya mbatata zathanzi (30 cm) pa miyala yomangidwa pa munda.",
            spacingNy = "90 cm pakati pa miyala ndi 30 cm pakati pa miyala yapafupi.",
            fertilizerNy = "Manyowa a ziweto kapena feteleza wa Potassium amathandiza kukulitsa mbatata m'nthaka.",
            weedingNy = "Palani ndikukundira miyala m'masabata 6 oyamba musanaphimbe chilichonse.",
            harvestingNy = "Kololani masamba akayamba kusanduka achikasu patapita miyezi 3.5 mpaka 5."
        ),
        CropGuide(
            id = "tomatoes",
            name = "Tomatoes",
            emoji = "🍅",
            category = "Vegetables",
            plantingSeason = "All year round (Rainy with shelter / Irrigation in Dry)",
            plantingGuide = "Raise seedlings in a nursery for 4 weeks before transplanting strong seedlings.",
            spacing = "60-75 cm between rows and 45-50 cm between plants.",
            fertilizer = "Apply basal NPK at transplanting. Top dress with Calcium Nitrate and potassium at flowering and fruiting stages.",
            weeding = "Regular shallow weeding. Stake indeterminate varieties for clean fruit and disease prevention.",
            harvesting = "Harvest when fruits reach firm ripe stage (turning red/orange).",
            nameNy = "Tomatoes",
            categoryNy = "Masamba (Vegetables)",
            plantingSeasonNy = "Chaka Chonse (Mvula / Dimba)",
            plantingGuideNy = "Bzalani m'mbeu koyamba masabata 4 musanadzale m'munda waukulu.",
            spacingNy = "60-75 cm pakati pa mizere ndi 45-50 cm pakati pa tomato.",
            fertilizerNy = "Thirani feteleza wa NPK podzala. Onjezerani Calcium Nitrate ndi Potassium pa nthawi ya maluwa ndi zipatso.",
            weedingNy = "Palani mosamala nthawi zonse. Chirikizani tomato ndi zikondamoyo kuthawitsa matenda.",
            harvestingNy = "Kololani mukawona tomato wako wayamba kufiira ndi kukhala otsekemera."
        ),
        CropGuide(
            id = "cabbage",
            name = "Cabbage",
            emoji = "🥬",
            category = "Vegetables",
            plantingSeason = "Cool season / Irrigation year-round",
            plantingGuide = "Sow seeds in a nursery bed for 4-5 weeks, then transplant sturdy seedlings into well-manured plots.",
            spacing = "45-60 cm between rows and 45 cm between plants.",
            fertilizer = "Apply compound fertilizer at planting and top-dress with nitrogen fertilizer at 3 and 6 weeks after transplanting.",
            weeding = "Shallow weeding is essential as cabbages have shallow root systems.",
            harvesting = "Harvest when heads are firm and compact when squeezed by hand.",
            nameNy = "Kabichi",
            categoryNy = "Masamba (Vegetables)",
            plantingSeasonNy = "Nthawi ya Ozizira / Dimba",
            plantingGuideNy = "Bzalani pa mbeu masabata 4-5 musanadzale pa munda wanufa bwino ndi manyowa.",
            spacingNy = "45-60 cm pakati pa mizere ndi 45 cm pakati pa kabichi.",
            fertilizerNy = "Thirani feteleza wa NPK podzala ndi Urea pa masabata 3 ndi 6.",
            weedingNy = "Palani mosamala kwambiri chifukwa kabichi ali ndi mizu yapafupi.",
            harvestingNy = "Kololani mitu ikakhala yolimba ndi kudzalira bwino."
        ),
        CropGuide(
            id = "carrots",
            name = "Carrots",
            emoji = "🥕",
            category = "Vegetables",
            plantingSeason = "Cool season / Irrigation",
            plantingGuide = "Plant seeds directly in loose, well-drained sandy loam soil at 1 cm depth. Avoid stony soils to prevent forked roots.",
            spacing = "20-30 cm between rows and 5 cm between plants (thin after germination).",
            fertilizer = "Apply well-rotted compost before planting. Avoid excess nitrogen which causes excessive leaf growth instead of roots.",
            weeding = "Keep weed-free especially when seedlings are young and slow-growing.",
            harvesting = "Harvest when roots reach desired size (2.5 to 4 months after planting) by pulling gently.",
            nameNy = "Karoti",
            categoryNy = "Masamba (Vegetables)",
            plantingSeasonNy = "Nthawi ya Ozizira / Dimba",
            plantingGuideNy = "Dzalani mbewu mwachindunji m'nthaka yosanja bwino yopanda miyala pa mozama wa 1 cm.",
            spacingNy = "20-30 cm pakati pa mizere ndi 5 cm pakati pa karoti (chepetsani zikaphukira).",
            fertilizerNy = "Ikani manyowa ovunda bwino musanadzale. Pewerani feteleza wambiri wa nitrogen.",
            weedingNy = "Palani pafupipafupi makamaka zikali zazing'ono.",
            harvestingNy = "Kololani pambuyo pa miyezi 2.5 mpaka 4 pokokera mosamala."
        ),
        CropGuide(
            id = "sorghum",
            name = "Sorghum",
            emoji = "🌾",
            category = "Cereals",
            plantingSeason = "Nov – Dec (Drought tolerant)",
            plantingGuide = "Plant shallow (2-3 cm) in rows with onset of rains. Highly resilient to dry spells.",
            spacing = "60-75 cm between rows and 15-20 cm between plants.",
            fertilizer = "Apply light top-dressing of Urea or NPK at 4 weeks after emergence.",
            weeding = "Weed early during the first 4 weeks.",
            harvesting = "Harvest when grain is hard and moisture is below 20%. Cut heads and sun dry.",
            nameNy = "Mapira",
            categoryNy = "Mbeu Za Mbuto (Cereals)",
            plantingSeasonNy = "Novembala – Disembala (Opilira Chilala)",
            plantingGuideNy = "Dzalani pa mozama wa 2-3 cm mvula yabwino ikayamba kufika.",
            spacingNy = "60-75 cm pakati pa mizere ndi 15-20 cm pakati pa planti.",
            fertilizerNy = "Thirani feteleza wa Urea kapena NPK masabata 4 pambuyo pofulumira.",
            weedingNy = "Palani koyamba msanga m'masabata 4 oyamba.",
            harvestingNy = "Kololani mapira akakhala owuma, olimba ndikuyanika padzuwa."
        )
    )

    fun addOrUpdateCrop(crop: CropGuide, context: android.content.Context? = null) {
        val index = crops.indexOfFirst { it.id.equals(crop.id, ignoreCase = true) || it.name.equals(crop.name, ignoreCase = true) }
        if (index >= 0) {
            crops[index] = crop
        } else {
            crops.add(0, crop)
        }
        try {
            FirebaseReminderRepository.syncCropToRemote(crop)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        if (context != null) {
            try {
                val db = com.example.mlimi365.db.MlimiDatabase.getInstance(context)
                val entity = com.example.mlimi365.db.CropEntity(
                    id = crop.id,
                    name = crop.name,
                    emoji = crop.emoji,
                    category = crop.category,
                    plantingSeason = crop.plantingSeason,
                    plantingGuide = crop.plantingGuide,
                    spacing = crop.spacing,
                    fertilizer = crop.fertilizer,
                    weeding = crop.weeding,
                    harvesting = crop.harvesting
                )
                db.cropDao().insertCrop(entity)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun removeCrop(cropId: String, context: android.content.Context? = null) {
        crops.removeAll { it.id.equals(cropId, ignoreCase = true) || it.name.equals(cropId, ignoreCase = true) }
        try {
            FirebaseReminderRepository.deleteCropFromRemote(cropId)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        if (context != null) {
            try {
                val db = com.example.mlimi365.db.MlimiDatabase.getInstance(context)
                db.cropDao().deleteCropById(cropId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    val calendarMonths = listOf(
        MonthInfo(
            monthNumber = 1,
            monthName = "January",
            periodTitle = "Rainy & Weeding Season",
            seasonType = "Rainy / Weeding",
            description = "Peak rainfall period. Crops like maize and beans are growing rapidly. Critical time for weeding and first top-dressing.",
            activities = listOf(
                "Apply top-dressing fertilizer (Urea) to maize",
                "Conduct second weeding to keep fields clean",
                "Monitor for pests (Fall Armyworm) and diseases"
            ),
            suitableCrops = listOf("Maize", "Beans", "Soybeans", "Sweet Potatoes"),
            monthNameNy = "Januwale",
            periodTitleNy = "Nthawi ya Mvula ndi Kupala Udzu",
            seasonTypeNy = "Mvula / Kupala",
            descriptionNy = "Nthawi yomwe mvula imagwa kwambiri. Mbewu monga chimanga ndi nyemba zikukula kwambiri. Nthawi yoyenera kupala ndi kuthira feteleza wachiwiri wa Urea.",
            activitiesNy = listOf(
                "Thirani feteleza wa Urea pa chimanga",
                "Palani munda kachiwiri kuti munda ukhale waudzu wopanda",
                "Kuyang'anira zowononga (mbedza/armyworm) ndi matenda"
            )
        ),
        MonthInfo(
            monthNumber = 2,
            monthName = "February",
            periodTitle = "Rainy & Vegetative Growth",
            seasonType = "Rainy / Growth",
            description = "Vegetative growth continues. Legumes flowering and podding. Late planting of short-season crops.",
            activities = listOf(
                "Apply gypsum to groundnuts at flowering",
                "Ensure proper drainage in waterlogged fields",
                "Continue pest scouting"
            ),
            suitableCrops = listOf("Beans", "Soybeans", "Vegetables", "Sweet Potatoes"),
            monthNameNy = "Febuluwale",
            periodTitleNy = "Nthawi ya Mvula ndi Kukula kwa Mbewu",
            seasonTypeNy = "Mvula / Kukula",
            descriptionNy = "Kukula kwa mbewu kukupitilira. Mbewu za nyemba zikuchita maluwa ndi zitsontho.",
            activitiesNy = listOf(
                "Thirani Gypsum pa mtedza pa nthawi yamaluwa",
                "Wongolani madzi m'minda yodzala madzi",
                "Pitilizani kuyang'anira zowononga"
            )
        ),
        MonthInfo(
            monthNumber = 3,
            monthName = "March",
            periodTitle = "Late Rains & Maturation",
            seasonType = "Maturation",
            description = "Rains begin to taper off towards late March. Crops start grain filling and tuber enlargement.",
            activities = listOf(
                "Monitor maize grain filling stage",
                "Prepare storage granaries and bags",
                "Plan for late-season vegetable production"
            ),
            suitableCrops = listOf("Tomatoes", "Vegetables", "Sorghum"),
            monthNameNy = "Machi",
            periodTitleNy = "Mapeto a Mvula ndi Kucha kwa Mbewu",
            seasonTypeNy = "Kucha kwa Mbewu",
            descriptionNy = "Mvula ikuyamba kuchepa chakumapeto kwa Machi. Mbewu zikuyamba kudzaza mbuto m'zitsontho.",
            activitiesNy = listOf(
                "Kuyang'anira kudzaza kwa chimanga",
                "Kukonza nkhokwe ndi matumba osungira zokolola",
                "Kukonzekera kulima masamba m'dimba"
            )
        ),
        MonthInfo(
            monthNumber = 4,
            monthName = "April",
            periodTitle = "End of Rains & Drying",
            seasonType = "Harvest Prep",
            description = "End of rainy season. Crops begin drying in the field. Pre-harvest preparations.",
            activities = listOf(
                "Stop weeding as crops mature",
                "Inspect crop dryness in fields",
                "Prepare drying yards"
            ),
            suitableCrops = listOf("Tomatoes", "Vegetables"),
            monthNameNy = "Epulo",
            periodTitleNy = "Kutha kwa Mvula ndi Kuuma kwa Mbewu",
            seasonTypeNy = "Kukonzekera Kukolola",
            descriptionNy = "Kutha kwa nthawi ya mvula. Mbewu zikuyamba kuuma m'munda ndikukonzekera kukolola.",
            activitiesNy = listOf(
                "Lekani kupala udzu mbewu zikatha kucha",
                "Kuyendera zokolola m'munda kuwona kuuma kwake",
                "Kukonza malo owanikirapo zokolola"
            )
        ),
        MonthInfo(
            monthNumber = 5,
            monthName = "May",
            periodTitle = "Harvest Season Begins",
            seasonType = "Harvest",
            description = "Main harvesting period for maize, beans, groundnuts, and soybeans. Cool dry weather begins.",
            activities = listOf(
                "Harvest matured maize, beans, and groundnuts",
                "Dry crops properly before storage",
                "Store grains in hermetic bags or treated silos"
            ),
            suitableCrops = listOf("Maize", "Beans", "Groundnuts", "Soybeans", "Sorghum"),
            monthNameNy = "Mei",
            periodTitleNy = "Kuyamba kwa Nthawi ya Kukolola",
            seasonTypeNy = "Kukolola",
            descriptionNy = "Nthawi yayikulu yokolola chimanga, nyemba, mtedza ndi soya. Nthawi ya mphepo ndi ozizira yayanika.",
            activitiesNy = listOf(
                "Kololani chimanga, nyemba ndi mtedza waocha",
                "Yanikani zokolola bwino musanasunge",
                "Sungani mbewu m'matumba ndi m'nkhokwe zotetezedwa"
            )
        ),
        MonthInfo(
            monthNumber = 6,
            monthName = "June",
            periodTitle = "Harvesting & Threshing",
            seasonType = "Harvest",
            description = "Threshing of legumes and shelling of maize. Storing harvests safely.",
            activities = listOf(
                "Thresh beans and soybeans",
                "Shell maize and check moisture content",
                "Market surplus produce"
            ),
            suitableCrops = listOf("Maize", "Groundnuts", "Sorghum"),
            monthNameNy = "Juni",
            periodTitleNy = "Kukolola ndi Kupuntha Mbewu",
            seasonTypeNy = "Kukolola / Kupuntha",
            descriptionNy = "Kupuntha mbewu za nyemba ndi kugontha chimanga. Kusunga zokolola mwa chitetezo.",
            activitiesNy = listOf(
                "Punthani nyemba ndi soya",
                "Gonthani chimanga ndikuwona kuuma kwake",
                "Gulitsani zokolola zopitirira muyeso"
            )
        ),
        MonthInfo(
            monthNumber = 7,
            monthName = "July",
            periodTitle = "Post-Harvest & Dry Season",
            seasonType = "Dry Season",
            description = "Post-harvest period. Livestock grazing on crop residues. Irrigation farming for winter crops.",
            activities = listOf(
                "Manage crop residues (avoid burning)",
                "Irrigate winter vegetables (dimba farming)",
                "Repair farm tools and equipment"
            ),
            suitableCrops = listOf("Tomatoes", "Cabbages", "Leafy Vegetables"),
            monthNameNy = "Julayi",
            periodTitleNy = "Pambuyo pa Zokolola ndi Chilimwe",
            seasonTypeNy = "Chilimwe",
            descriptionNy = "Nthawi yapambuyo pakukolola. Kulima masamba m'madimba pazaulimi wothira madzi.",
            activitiesNy = listOf(
                "Samalirani zotsalira za mbewu (pewerani kuwotcha)",
                "Thirirani masamba a m'dimba",
                "Konzani zida zolimira"
            )
        ),
        MonthInfo(
            monthNumber = 8,
            monthName = "August",
            periodTitle = "Dry Season & Land Prep Planning",
            seasonType = "Dry Season",
            description = "Dry season. Time to plan for the next season, procure seeds and fertilizers.",
            activities = listOf(
                "Procure certified seeds and fertilizers early",
                "Plan crop rotation and field mapping",
                "Maintain irrigation systems"
            ),
            suitableCrops = listOf("Tomatoes", "Onions"),
            monthNameNy = "Ogasti",
            periodTitleNy = "Chilimwe ndi Kukonzekera Kulima",
            seasonTypeNy = "Chilimwe",
            descriptionNy = "Nthawi ya chilimwe. Nthawi yakonzekera zaulimi wa chaka chikubwera ndi kugula mbewu.",
            activitiesNy = listOf(
                "Gulani mbewu zovomerezeka ndi feteleza msanga",
                "Konzani ndandanda yosinthanitsa mbewu m'munda",
                "Samalirani zolimbikitsira madzi"
            )
        ),
        MonthInfo(
            monthNumber = 9,
            monthName = "September",
            periodTitle = "Land Preparation (Early)",
            seasonType = "Land Prep",
            description = "Early land preparation, clearing fields, and making ridges or basins (conservation agriculture).",
            activities = listOf(
                "Clear fields and make manure application",
                "Construct ridges and swales for water harvesting",
                "Test soil if possible"
            ),
            suitableCrops = listOf("Vegetables (Irrigation)"),
            monthNameNy = "Sitimbala",
            periodTitleNy = "Kukonza Munda (Koyamba)",
            seasonTypeNy = "Kukonza Munda",
            descriptionNy = "Kuyamba kukonza munda msanga, kusesa zikukula ndi kumanga miyala kapena zinjere.",
            activitiesNy = listOf(
                "Sani munda ndikuthiramo manyowa a ziweto",
                "Mangani miyala osunga madzi m'munda",
                "Kuyeza nthaka ngati n'kotheka"
            )
        ),
        MonthInfo(
            monthNumber = 10,
            monthName = "October",
            periodTitle = "Land Preparation & Pre-Rains",
            seasonType = "Land Prep",
            description = "Hot dry month before rains. Finalizing land preparation, manure incorporation, and seed selection.",
            activities = listOf(
                "Finalize ridge making and pitting",
                "Treat seeds with protectants",
                "Wait for reliable planting rains"
            ),
            suitableCrops = listOf("Seed selection & testing"),
            monthNameNy = "Okutobala",
            periodTitleNy = "Kukonza Munda ndi Musana wa Mvula",
            seasonTypeNy = "Kukonza Munda",
            descriptionNy = "Mwezi wa kutentha musanagwe mvula. Malizitsani kukonza miyala ndi kuika manyowa m'munda.",
            activitiesNy = listOf(
                "Malizitsani kumanga miyala ndi makwalala",
                "Sankhani ndi kuteteza mbewu podzala",
                "Dikirani mvula yokwanira podzala"
            )
        ),
        MonthInfo(
            monthNumber = 11,
            monthName = "November",
            periodTitle = "Start of Rainy & Planting Season",
            seasonType = "Planting",
            description = "First rains arrive. Major planting period for maize, beans, groundnuts, and all rainfed crops.",
            activities = listOf(
                "Plant maize, beans, and groundnuts with first rains",
                "Apply basal fertilizer at planting",
                "Plant cassava and sweet potato vines"
            ),
            suitableCrops = listOf("Maize", "Beans", "Groundnuts", "Soybeans", "Cassava"),
            monthNameNy = "Novembala",
            periodTitleNy = "Kuyamba kwa Mvula ndi Kudzala",
            seasonTypeNy = "Kudzala",
            descriptionNy = "Mvula yoyamba ikugwa. Nthawi yayikulu yodzala chimanga, nyemba, mtedza ndi mbewu zonse.",
            activitiesNy = listOf(
                "Dzalani chimanga, nyemba ndi mtedza mvula yoyamba ikagwa",
                "Thirani feteleza wa m'munsi (NPK) podzala",
                "Dzalani zithonje za chinangwa ndi mbatata"
            )
        ),
        MonthInfo(
            monthNumber = 12,
            monthName = "December",
            periodTitle = "Peak Planting & Germination",
            seasonType = "Planting",
            description = "Continuing planting and early weeding. Crop germination and early vegetative growth.",
            activities = listOf(
                "Complete late plantings",
                "Re-sow areas with poor germination (gapping)",
                "Perform first weeding"
            ),
            suitableCrops = listOf("Maize", "Beans", "Soybeans", "Sweet Potatoes"),
            monthNameNy = "Disembala",
            periodTitleNy = "Kumaliza Kudzala ndi Kuphukira",
            seasonTypeNy = "Kudzala / Kuphukira",
            descriptionNy = "Kupitiliza kudzala ndi kupala m'masabata oyamba. Mbewu zikumeranso bwino m'munda.",
            activitiesNy = listOf(
                "Malizitsani kudzala m'minda yotsalira",
                "Kubzala patsogolo pofuna kudzanja mbewu zosamera",
                "Chitani kupala koyamba kwa udzu"
            )
        )
    )

    val videos: MutableList<FarmingVideo> = mutableListOf(
        FarmingVideo(
            id = "v1",
            title = "Modern Hybrid Maize Planting & Spacing Techniques",
            description = "Step-by-step video demonstration on planting depth (3-5cm), ridge spacing (75cm), and basal fertilizer placement.",
            videoUrl = "https://www.youtube.com/watch?v=maize_demo",
            duration = "08:45",
            cropTag = "Maize",
            isPremium = true,
            titleNy = "Njira Zamakono Zodzala Chimanga cha Mbeu Yosakaniza",
            descriptionNy = "Kanema wa chitsogozo pa mozama wodzala, miyeso ya mizere ndi kuthira feteleza wam'munsi."
        ),
        FarmingVideo(
            id = "v2",
            title = "Fall Armyworm Identification & IPM Biological Control",
            description = "Learn how to scout for Fall Armyworm (Spodoptera frugiperda) and apply integrated pest management in Malawi.",
            videoUrl = "https://www.youtube.com/watch?v=armyworm_demo",
            duration = "12:20",
            cropTag = "Maize",
            isPremium = true,
            titleNy = "Kuzindikira Mbedza ndi Kuiteteza Ndi Mankhwala a Chipangizo",
            descriptionNy = "Phunzirani kusakasaka mbedza pachimanga ndikuyigwiritsa ntchito njira zamakono zochizira."
        ),
        FarmingVideo(
            id = "v3",
            title = "Groundnut Inoculation & Gypsum Application Masterclass",
            description = "Maximize pod filling and oil yield with proper Rhizobium inoculant and Gypsum application at flowering.",
            videoUrl = "https://www.youtube.com/watch?v=groundnut_demo",
            duration = "06:30",
            cropTag = "Groundnuts",
            isPremium = true,
            titleNy = "Phunziro la Kuthira Gypsum ndi Inoculant pa Mtedza",
            descriptionNy = "Kanema wophunzitsa njira zokulitsira zitsontho za mtedza pogwiritsa ntchito Gypsum."
        )
    )

    val pdfs: MutableList<FarmingPdf> = mutableListOf(
        FarmingPdf(
            id = "pdf1",
            title = "Official Malawi Commercial Maize Production Manual (DAES)",
            description = "Comprehensive 48-page technical guide covering soil testing, seed varieties, fertilizer rates, and storage.",
            pdfUrl = "https://mlimi365.org/manuals/malawi_maize_guide.pdf",
            fileSize = "3.8 MB",
            priceMwk = 2000.0,
            category = "Cereals",
            titleNy = "Buku Lathunthu la Zaulimi wa Chimanga m'Malawi",
            descriptionNy = "Buku la masamba 48 lofotokoza zatsatanetsatane za mbewu za chimanga, feteleza ndi kusunga zokolola."
        ),
        FarmingPdf(
            id = "pdf2",
            title = "Legume & Soybean Agronomy Field Guide (Ministry of Agriculture)",
            description = "Complete practical handbook on soybean, bean, and groundnut production, inoculants, and pest management.",
            pdfUrl = "https://mlimi365.org/manuals/legumes_field_guide.pdf",
            fileSize = "2.4 MB",
            priceMwk = 2000.0,
            category = "Legumes",
            titleNy = "Buku la Ulimi wa Soya, Nyemba ndi Mtedza",
            descriptionNy = "Chitsogozo cha m'munda pa kasamalidwe ka mbewu za nyemba ndi soya."
        ),
        FarmingPdf(
            id = "pdf3",
            title = "Post-Harvest Grain Loss Prevention & Hermetic Storage Guide",
            description = "Learn how to use Purdue Improved Crop Storage (PICS) bags and metal silos to protect harvested maize without chemicals.",
            pdfUrl = "https://mlimi365.org/manuals/pics_hermetic_storage.pdf",
            fileSize = "1.9 MB",
            priceMwk = 2000.0,
            category = "Storage",
            titleNy = "Kuteteza Mbewu Zatsopano m'Matumba a PICS ndi Nkhokwe",
            descriptionNy = "Phunzirani kusunga chimanga popanda mankhwala ogwiritsa ntchito matumba osalowa mpweya."
        )
    )

    fun addOrUpdateVideo(video: FarmingVideo) {
        val index = videos.indexOfFirst { it.id == video.id }
        if (index >= 0) videos[index] = video else videos.add(0, video)
        try {
            FirebaseReminderRepository.syncVideoToRemote(video)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun removeVideo(videoId: String) {
        videos.removeAll { it.id == videoId }
        try {
            FirebaseReminderRepository.deleteVideoFromRemote(videoId)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun addOrUpdatePdf(pdf: FarmingPdf) {
        val index = pdfs.indexOfFirst { it.id == pdf.id }
        if (index >= 0) pdfs[index] = pdf else pdfs.add(0, pdf)
        try {
            FirebaseReminderRepository.syncPdfToRemote(pdf)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun removePdf(pdfId: String) {
        pdfs.removeAll { it.id == pdfId }
        try {
            FirebaseReminderRepository.deletePdfFromRemote(pdfId)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    val quizzes: MutableList<QuizItem> = mutableListOf(
        QuizItem(
            id = "quiz_1",
            question = "When is the best time to apply top-dressing fertilizer (Urea) to maize?",
            optionA = "At planting time with seed",
            optionB = "When maize is knee-high (4-6 weeks)",
            optionC = "Right after harvesting",
            optionD = "During the dry season",
            correctAnswerIndex = 1,
            explanation = "Urea top-dressing is best applied when maize is knee-high (4-6 weeks) when roots can efficiently absorb nitrogen."
        )
    )

    val successStories: MutableList<SuccessStoryItem> = mutableListOf(
        SuccessStoryItem(
            id = "story_1",
            farmerName = "John Banda",
            location = "Lilongwe District",
            storyText = "By following timely planting in November and proper fertilizer placement, my maize yield doubled from 15 bags to 32 bags per acre!"
        )
    )

    fun addOrUpdateQuiz(quiz: QuizItem) {
        val index = quizzes.indexOfFirst { it.id == quiz.id }
        if (index >= 0) quizzes[index] = quiz else quizzes.add(0, quiz)
        try {
            com.google.firebase.firestore.FirebaseFirestore.getInstance()
                .collection("quizzes").document(quiz.id).set(quiz)
        } catch (e: Exception) {}
    }

    fun removeQuiz(id: String) {
        quizzes.removeAll { it.id == id }
        try {
            com.google.firebase.firestore.FirebaseFirestore.getInstance()
                .collection("quizzes").document(id).delete()
        } catch (e: Exception) {}
    }

    fun addOrUpdateSuccessStory(story: SuccessStoryItem) {
        val index = successStories.indexOfFirst { it.id == story.id }
        if (index >= 0) successStories[index] = story else successStories.add(0, story)
        try {
            com.google.firebase.firestore.FirebaseFirestore.getInstance()
                .collection("success_stories").document(story.id).set(story)
        } catch (e: Exception) {}
    }

    fun removeSuccessStory(id: String) {
        successStories.removeAll { it.id == id }
        try {
            com.google.firebase.firestore.FirebaseFirestore.getInstance()
                .collection("success_stories").document(id).delete()
        } catch (e: Exception) {}
    }

    fun fetchCommunityContentFromFirestore(onLoaded: () -> Unit = {}) {
        try {
            val db = com.google.firebase.firestore.FirebaseFirestore.getInstance()
            db.collection("quizzes").get().addOnSuccessListener { snapshot ->
                if (!snapshot.isEmpty) {
                    quizzes.clear()
                    for (doc in snapshot.documents) {
                        val q = doc.toObject(QuizItem::class.java)
                        if (q != null) quizzes.add(q)
                    }
                }
                onLoaded()
            }.addOnFailureListener { onLoaded() }
            db.collection("success_stories").get().addOnSuccessListener { snapshot ->
                if (!snapshot.isEmpty) {
                    successStories.clear()
                    for (doc in snapshot.documents) {
                        val s = doc.toObject(SuccessStoryItem::class.java)
                        if (s != null) successStories.add(s)
                    }
                }
                onLoaded()
            }.addOnFailureListener { onLoaded() }
        } catch (e: Exception) {
            onLoaded()
        }
    }
}

data class QuizItem(
    val id: String = "",
    val question: String = "",
    val optionA: String = "",
    val optionB: String = "",
    val optionC: String = "",
    val optionD: String = "",
    val correctAnswerIndex: Int = 0,
    val explanation: String = ""
)

data class SuccessStoryItem(
    val id: String = "",
    val farmerName: String = "",
    val location: String = "",
    val storyText: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

data class FarmingVideo(
    val id: String,
    val title: String,
    val description: String,
    val videoUrl: String,
    val duration: String,
    val cropTag: String,
    val isPremium: Boolean = true,
    val titleNy: String = "",
    val descriptionNy: String = ""
)

data class FarmingPdf(
    val id: String,
    val title: String,
    val description: String,
    val pdfUrl: String,
    val fileSize: String,
    val priceMwk: Double = 2000.0,
    val category: String,
    val titleNy: String = "",
    val descriptionNy: String = ""
)

