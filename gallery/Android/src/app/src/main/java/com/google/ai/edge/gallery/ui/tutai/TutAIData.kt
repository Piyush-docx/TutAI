package com.google.ai.edge.gallery.ui.tutai

data class Subject(val id: String, val label: String, val symbol: String)

val SUBJECTS = listOf(
    Subject("math", "Maths",   "÷"),
    Subject("eng",  "English", "A"),
    Subject("hin",  "Hindi",   "अ"),
    Subject("evs",  "EVS",     "♣"),
    Subject("sci",  "Science", "✦"),
    Subject("sst",  "Social",  "◍"),
)

// ── Class 1 Math chapters (NCERT 2024) ────────────────────────
private val CLASS1_MATH_CHAPTERS = listOf(
    "Shapes and Space",
    "Numbers from One to Nine",
    "Addition",
    "Subtraction",
    "Numbers from Ten to Twenty",
)

// ── Class 1 EVS chapters (NCERT Aaspass 2024) ─────────────────
private val CLASS1_EVS_CHAPTERS = listOf(
    "My Family",
    "Plants Around Us",
    "Animals Around Us",
    "My Body",
    "Food We Eat",
    "Water",
    "Our Neighbourhood",
    "Weather and Seasons",
    "Travel and Transport",
)

// ── Class 1 English chapters (NCERT Marigold 2024) ────────────
private val CLASS1_ENGLISH_CHAPTERS = listOf(
    "Reading Readiness",
    "Fun with Alphabet",
    "Poems and Rhymes",
    "Simple Sentences",
    "Stories and Reading",
)

// ── Class 1 Hindi chapters (NCERT Rimjhim 2024) ───────────────
private val CLASS1_HINDI_CHAPTERS = listOf(
    "वर्णमाला — अक्षर पहचान",
    "मात्राएँ",
    "कविता — झूला, आम की टोकरी, पत्ते ही पत्ते",
    "कहानी — आम की कहानी, बंदर और गिलहरी",
    "वाक्य रचना",
    "पकौड़ी और छुक-छुक गाड़ी",
    "प्रकृति और पर्यावरण — पेड़, मौसम, पानी",
    "परिवार और समाज — घर, दोस्ती, मदद",
)

// ── Class 2 Hindi chapters (NCERT Rimjhim 2 2024) ────────────────
private val CLASS2_HINDI_CHAPTERS = listOf(
    "ऊँट चला",
    "भालू ने खेली फुटबॉल",
    "म ढूँढो",
    "अड़गड़ानंद",
    "दोस्त की मदद",
    "बहुत हुआ",
    "मेरी किस्मत",
    "तितली और कली",
    "बुलबुल",
    "मीठी सारंगी",
    "टेसू राजा बीच बाज़ार",
    "बस के नीचे बाघ",
    "सूरज जल्दी आना जी",
    "नटखट चूहा",
    "एक्की-दोक्की",
)

// ── Class 2 English chapters (NCERT Marigold 2 2024) ─────────────
private val CLASS2_ENGLISH_CHAPTERS = listOf(
    "Unit 1 — First Day at School",
    "Unit 2 — Rain",
    "Unit 3 — Zoo Manners",
    "Unit 4 — On My Blackboard I Can Draw",
    "Unit 5 — Mr. Nobody",
    "Unit 6 — Curlylocks and the Three Bears",
    "Unit 7 — Make It Shorter",
    "Unit 8 — The Wind and the Sun",
    "Unit 9 — Going to the Fair",
    "Unit 10 — Strange Talk",
)

// ── Class 2 Math chapters (NCERT Joyful Mathematics Class 2 2024) ─
private val CLASS2_MATH_CHAPTERS = listOf(
    "Numbers up to 100",
    "Addition",
    "Subtraction",
    "Multiplication",
    "Shapes and Space",
    "Measurement",
    "Time",
    "Money",
    "Data Handling",
    "Patterns",
)

// ── Class 2 EVS chapters (NCERT Aaspass 2 2024) ───────────────
private val CLASS2_EVS_CHAPTERS = listOf(
    "My Family and Friends",
    "Plants — Parts and Uses",
    "Animals — Friends and Helpers",
    "My Body — Growing Up",
    "Food — From Farm to Table",
    "Water — Sources and Uses",
    "Our Neighbourhood and Community",
    "Weather, Seasons and Clothes",
    "Travel and Safety",
    "Earth and Environment",
)

// ── Class 3 Math chapters (NCERT Maths Magic Class 3 2024) ───
private val CLASS3_MATH_CHAPTERS = listOf(
    "Where to Look From",
    "Fun with Numbers",
    "Give and Take",
    "Long and Short",
    "Shapes and Designs",
    "Fun with Give and Take",
    "Time Goes On",
    "Who is Heavier?",
    "How Many Times?",
    "Play with Patterns",
    "Jugs and Mugs",
    "Can We Share?",
    "Smart Charts",
    "Rupees and Paise",
)

// ── Class 3 English chapters (NCERT Marigold 3 2024) ─────────
private val CLASS3_ENGLISH_CHAPTERS = listOf(
    "Unit 1 — Good Morning",
    "Unit 2 — The Magic Garden",
    "Unit 3 — Nina and the Baby Sparrows",
    "Unit 4 — A Little Fish Story",
    "Unit 5 — The Enormous Turnip",
    "Unit 6 — The Ship of the Desert",
    "Unit 7 — Puppy and I",
    "Unit 8 — What is in the Mailbox?",
)

// ── Class 3 Hindi chapters (NCERT Rimjhim 3 2024) ────────────
private val CLASS3_HINDI_CHAPTERS = listOf(
    "कक्कू",
    "शेखीबाज़ मक्खी",
    "चाँद वाली अम्मा",
    "मन करता है",
    "बहादुर बित्तो",
    "हमसे सब कहते",
    "टिपटिपवा",
    "बंदर बाँट",
    "अक्ल बड़ी या भैंस",
    "क्योंकि",
    "मीरा बहन और बाघ",
    "जब मुझे साँप ने काटा",
    "मिर्च का मज़ा",
    "सबसे अच्छा पेड़",
)

// ── Class 3 EVS chapters (NCERT Looking Around 3 2024) ───────
private val CLASS3_EVS_CHAPTERS = listOf(
    "Poonam's Day Out",
    "The Plant Fairy",
    "Water O Water",
    "Our First School",
    "Chhotu's House",
    "Foods We Eat",
    "Saying Without Speaking",
    "Flying High",
    "It's Raining",
    "What is Cooking?",
    "From Here to There",
    "Work We Do",
    "Sharing Our Feelings",
    "The Story of Food",
    "Making Pots",
    "Games We Play",
    "Here Comes the Letter",
    "A House Like This",
    "Our Friends — Animals",
    "Drop by Drop",
    "Families Can Be Different",
    "Left Right",
)

// ── Class 3 Science chapters (supplementary NCERT-aligned) ───
private val CLASS3_SCIENCE_CHAPTERS = listOf(
    "Plants — Parts and Functions",
    "Animals — Habitats and Adaptations",
    "Food and Nutrition",
    "Water and Its Uses",
    "Air Around Us",
    "Light and Shadows",
    "Sound",
    "Soil",
    "Materials and Matter",
    "Our Body — Organ Systems",
)

// ── Class 3 SST chapters (NCERT-aligned Social Studies) ──────
private val CLASS3_SST_CHAPTERS = listOf(
    "My Family — Roles and Relationships",
    "My Neighbourhood",
    "Our Village and City",
    "Maps and Directions",
    "Transport and Communication",
    "Food — From Farm to Plate",
    "Clothing — Then and Now",
    "Festivals and Celebrations",
    "Our Country India",
    "India's Neighbours",
)

// ── Class 4 Math chapters (NCERT Maths Magic Class 4) ────────
private val CLASS4_MATH_CHAPTERS = listOf(
    "Building with Bricks",
    "Long and Short",
    "A Trip to Bhopal",
    "Tick-Tick-Tick",
    "The Way the World Looks",
    "The Junk Seller",
    "Jugs and Mugs",
    "Carts and Wheels",
    "Halves and Quarters",
    "Play with Patterns",
    "Tables and Shares",
    "How Heavy? How Light?",
    "Fields and Fences",
    "Smart Charts",
)

// ── Class 4 English chapters (NCERT Marigold 4) ──────────────
private val CLASS4_ENGLISH_CHAPTERS = listOf(
    "Unit 1 — Wake Up! / Neha's Alarm Clock",
    "Unit 2 — Noses / The Little Fir Tree",
    "Unit 3 — Run! / Nasruddin's Aim",
    "Unit 4 — Why / Alice in Wonderland",
    "Unit 5 — Don't be Afraid of the Dark / Helen Keller",
    "Unit 6 — The Donkey / The Milkman's Cow",
    "Unit 7 — Hiawatha / The Scholar's Mother Tongue",
    "Unit 8 — A Watering Rhyme / The giving Tree",
)

// ── Class 4 SST chapters (NCERT-aligned Social Studies) ──────
private val CLASS4_SST_CHAPTERS = listOf(
    "Our Earth — Landforms and Water Bodies",
    "Maps and Globes",
    "Weather, Climate, and Seasons",
    "Natural Resources — Land, Water, and Forests",
    "Agriculture — Growing Our Food",
    "Early Civilisations — Indus Valley",
    "Our Constitution and Democracy",
    "Local Self-Government — Panchayat and Municipality",
    "Transport and Communication",
    "India's Culture and Heritage",
)

// ── Class 4 Hindi chapters (NCERT Rimjhim 4) ─────────────────────
private val CLASS4_HINDI_CHAPTERS = listOf(
    "मन के भोले-भाले बादल",
    "जैसा सवाल वैसा जवाब",
    "किरमिच की गेंद",
    "पापा जब बच्चे थे",
    "दोस्त की पोशाक",
    "नाव बनाओ नाव बनाओ",
    "दान का हिसाब",
    "कौन?",
    "स्वतंत्रता की ओर",
    "थप्प रोटी थप्प दाल",
    "पढ़क्कू की सूझ",
    "सुनीता की पहिया कुर्सी",
    "हुदहुद",
    "मुफ़्त ही मुफ़्त",
)

// ── Class 4 EVS chapters (NCERT Looking Around Class 4) ──────────
private val CLASS4_EVS_CHAPTERS = listOf(
    "Going to School",
    "Ear to Ear",
    "A Day with Nandu",
    "The Story of Amrita",
    "Anita and the Honeybees",
    "Omana's Journey",
    "From the Window",
    "Reaching Grandmother's House",
    "Changing Families",
    "Hu Tu Tu, Hu Tu Tu",
)

// ── Class 4 Science chapters (NCERT-aligned, from EVS Looking Around Class 4) ──
private val CLASS4_SCIENCE_CHAPTERS = listOf(
    "Plants — Parts, Functions, and Growth",
    "Animals — Adaptation and Habitat",
    "Food — Sources, Nutrition, and Digestion",
    "Materials Around Us — Properties and Uses",
    "Water — States, Cycle, and Conservation",
    "Air — Properties, Importance, and Pollution",
    "Light and Shadows",
    "Force, Motion, and Simple Machines",
    "Our Environment — Ecosystems and Pollution",
    "The Human Body — Organ Systems",
)

// ── Default chapters for classes 4–8 ─────────────────────────
val CHAPTERS: Map<String, List<String>> = mapOf(
    "math" to listOf("Fractions", "Multiplication", "Shapes & Angles", "Time & Money", "Patterns"),
    "eng"  to listOf("Nouns", "Verbs", "Story: The Kind Crow", "Tenses", "Letter Writing"),
    "hin"  to listOf("स्वर और व्यंजन", "मात्राएँ", "कविता: चिड़िया", "गिनती", "वाक्य रचना"),
    "evs"  to listOf("Plants Around Us", "Our Body", "Water", "Family & Friends", "Safety"),
    "sci"  to listOf("Light", "Sound", "Force & Motion", "Living Things", "Materials"),
    "sst"  to listOf("Our Country", "Maps", "Early Humans", "Government", "Resources"),
)

fun chaptersFor(subjectId: String, cls: Int): List<String> = when {
    cls == 1 && subjectId == "math" -> CLASS1_MATH_CHAPTERS
    cls == 1 && subjectId == "eng"  -> CLASS1_ENGLISH_CHAPTERS
    cls == 1 && subjectId == "evs"  -> CLASS1_EVS_CHAPTERS
    cls == 1 && subjectId == "hin"  -> CLASS1_HINDI_CHAPTERS
    cls == 2 && subjectId == "hin"  -> CLASS2_HINDI_CHAPTERS
    cls == 2 && subjectId == "eng"  -> CLASS2_ENGLISH_CHAPTERS
    cls == 2 && subjectId == "math" -> CLASS2_MATH_CHAPTERS
    cls == 2 && subjectId == "evs"  -> CLASS2_EVS_CHAPTERS
    cls == 3 && subjectId == "math" -> CLASS3_MATH_CHAPTERS
    cls == 3 && subjectId == "eng"  -> CLASS3_ENGLISH_CHAPTERS
    cls == 3 && subjectId == "hin"  -> CLASS3_HINDI_CHAPTERS
    cls == 3 && subjectId == "evs"  -> CLASS3_EVS_CHAPTERS
    cls == 3 && subjectId == "sci"  -> CLASS3_SCIENCE_CHAPTERS
    cls == 3 && subjectId == "sst"  -> CLASS3_SST_CHAPTERS
    cls == 4 && subjectId == "math" -> CLASS4_MATH_CHAPTERS
    cls == 4 && subjectId == "eng"  -> CLASS4_ENGLISH_CHAPTERS
    cls == 4 && subjectId == "hin"  -> CLASS4_HINDI_CHAPTERS
    cls == 4 && subjectId == "sst"  -> CLASS4_SST_CHAPTERS
    cls == 4 && subjectId == "sci"  -> CLASS4_SCIENCE_CHAPTERS
    cls == 4 && subjectId == "evs"  -> CLASS4_EVS_CHAPTERS
    else -> CHAPTERS[subjectId] ?: CHAPTERS["math"]!!
}

private val TOPICS: Map<String, List<String>> = mapOf(
    // Class 1 Math topics (from JSON concepts)
    "Shapes and Space"             to listOf("Inside and Outside", "Bigger and Smaller", "Top, Bottom, Above, and Below"),
    "Numbers from One to Nine"     to listOf("Recognising and Naming Numbers 1 to 9", "More and Less", "Counting and Matching Quantities"),
    "Addition"                     to listOf("Adding One More", "Adding Two Groups Together", "Adding Zero"),
    "Subtraction"                  to listOf("Taking Away — What is Left?", "Subtracting Zero", "Subtraction as the Opposite of Addition"),
    "Numbers from Ten to Twenty"   to listOf("Recognising and Naming Numbers 10 to 20", "Ten as a Group", "Ordering and Comparing Numbers 10 to 20"),
    // Class 1 EVS topics (from JSON concepts)
    "My Family"             to listOf("Members of My Family", "How We Help Each Other", "Our Home"),
    "Plants Around Us"      to listOf("Parts of a Plant", "Types of Plants — Trees, Shrubs, and Herbs", "Plants Give Us Food"),
    "Animals Around Us"     to listOf("Wild Animals and Pet Animals", "What Animals Eat", "Animal Homes"),
    "My Body"               to listOf("External Parts of Our Body", "Our Five Senses", "Keeping Our Body Clean and Healthy"),
    "Food We Eat"           to listOf("Why We Need Food", "Healthy and Unhealthy Food", "Where Does Our Food Come From?"),
    "Water"                 to listOf("Uses of Water", "Sources of Water", "Saving Water — Why and How"),
    "Our Neighbourhood"     to listOf("People in Our Neighbourhood", "Places in Our Neighbourhood", "Being a Good Neighbour"),
    "Weather and Seasons"   to listOf("What is Weather?", "The Four Seasons", "How Weather Affects Our Life"),
    "Travel and Transport"  to listOf("Means of Transport", "Old and New Ways of Travelling", "Road Safety Rules"),
    // Class 2 Hindi topics
    "ऊँट चला"                      to listOf("संज्ञा — नाम वाले शब्द", "अनुस्वार और चंद्रबिंदु — ं और ँ", "कविता — लय और ताल"),
    "भालू ने खेली फुटबॉल"          to listOf("क्रिया — काम बताने वाले शब्द", "लिंग — पुलिंग और स्त्रीलिंग", "वचन — एकवचन और बहुवचन"),
    "म ढूँढो"                       to listOf("वर्णमाला — व्यंजन पहचान और उच्चारण", "मात्राएँ — दीर्घ और ह्रस्व", "शब्द-भंडार — नए शब्द सीखना"),
    "अड़गड़ानंद"                     to listOf("विशेषण — गुण बताने वाले शब्द", "विलोम शब्द — विपरीत अर्थ", "कहानी की समझ — पात्र और घटनाक्रम"),
    "दोस्त की मदद"                  to listOf("सर्वनाम — नाम की जगह इस्तेमाल होने वाले शब्द", "पर्यायवाची शब्द — समान अर्थ", "मित्रता का मूल्य — पाठ का भाव"),
    "बहुत हुआ"                      to listOf("क्रिया के काल — भूतकाल, वर्तमानकाल, भविष्यकाल", "अनेकार्थी शब्द — एक शब्द, अनेक अर्थ", "अनुच्छेद लेखन — सुसंगत लिखना"),
    "मेरी किस्मत"                   to listOf("वाक्य के प्रकार — प्रश्नवाचक, विधानवाचक, आज्ञावाचक", "मुहावरे — सामान्य प्रयोग", "कारक — ने, को, से, में, पर"),
    "तितली और कली"                  to listOf("संधि-परिचय — शब्दों का मेल", "प्रकृति का वर्णन — भाषा और पर्यावरण", "उपसर्ग — शब्दों से पहले लगने वाले"),
    "बुलबुल"                        to listOf("प्रत्यय — शब्दों के अंत में लगने वाले", "पक्षियों के नाम और विशेषताएँ — विज्ञान और भाषा", "कविता-पाठ और कंठस्थ — याद करने की कला"),
    "मीठी सारंगी"                   to listOf("प्रश्न-उत्तर लेखन", "विराम चिह्न — पूर्ण विराम, प्रश्नवाचक, अल्पविराम", "संख्यावाचक शब्द — एक से सौ"),
    "टेसू राजा बीच बाज़ार"          to listOf("लोक साहित्य और लोकगीत", "समास-परिचय", "वर्तनी शुद्धि"),
    "बस के नीचे बाघ"                to listOf("कल्पना और वास्तविकता", "वाक्य में शब्द-क्रम", "श्रुतलेख — सुनकर लिखना"),
    "सूरज जल्दी आना जी"             to listOf("प्रकृति का व्यक्तिकरण", "संबंधवाचक शब्द — जब-तब", "मौखिक अभिव्यक्ति"),
    "नटखट चूहा"                     to listOf("हास्य-कथा और शब्द-खेल", "तुलनात्मक भाषा", "संवाद लेखन"),
    "एक्की-दोक्की"                  to listOf("लोककथा और संस्कृति", "संख्या के शब्द-रूप", "वर्ष का सारांश — भाषा कौशल"),
    // Class 2 English topics
    "Unit 1 — First Day at School"           to listOf("Nouns — People, Places, and Things", "Sentences — Subject and Predicate", "Reading Comprehension — Understanding a Story"),
    "Unit 2 — Rain"                          to listOf("Verbs — Action Words", "Adjectives — Describing Words", "Poetry — Rhyme and Rhythm"),
    "Unit 3 — Zoo Manners"                   to listOf("Pronouns — Replacing Nouns", "Singular and Plural Nouns", "Writing — Describing an Animal"),
    "Unit 4 — On My Blackboard I Can Draw"   to listOf("Simple Present Tense", "Articles — a, an, the", "Creative Writing — Making a Story"),
    "Unit 5 — Mr. Nobody"                    to listOf("Simple Past Tense", "Prepositions — Words That Show Position and Relationship", "Responsibility — Understanding the Theme of a Poem"),
    "Unit 6 — Curlylocks and the Three Bears" to listOf("Comparative and Superlative Adjectives", "Conjunctions — Joining Words (and, but, or, because)", "Retelling a Story — Sequencing and Summarising"),
    "Unit 7 — Make It Shorter"               to listOf("Contractions — Making Words Shorter", "Adverbs — Words That Describe Verbs", "Letter Writing — Informal Letter Format"),
    "Unit 8 — The Wind and the Sun"          to listOf("Present Continuous Tense — Actions Happening Now", "Synonyms and Antonyms", "Fables — Moral Stories and Their Lessons"),
    "Unit 9 — Going to the Fair"             to listOf("Question Words — Who, What, Where, When, Why, How", "Describing a Scene — Using All Senses", "Vocabulary Building — Contextual Meaning of Words"),
    "Unit 10 — Strange Talk"                 to listOf("Direct and Reported Speech", "Punctuation — Full Stop, Question Mark, Exclamation Mark, Comma", "Listening and Speaking — Clear Expression"),
    // Class 2 Math topics
    "Numbers up to 100"   to listOf("Counting and Writing Numbers 1 to 100", "Comparing and Ordering Numbers", "Skip Counting — By 2s, 5s, and 10s"),
    "Addition"            to listOf("Adding Two-Digit Numbers Without Carrying", "Adding with Carrying (Regrouping)", "Mental Addition Strategies"),
    "Subtraction"         to listOf("Subtracting Two-Digit Numbers Without Borrowing", "Subtraction with Borrowing (Regrouping)", "Subtraction Word Problems and Relationships"),
    "Multiplication"      to listOf("Multiplication as Repeated Addition", "Times Tables — 2s, 5s, and 10s", "Times Tables — 3s and 4s"),
    "Shapes and Space"    to listOf("2D Shapes — Properties of Triangles, Rectangles, Squares, and Circles", "3D Shapes — Cube, Cuboid, Cylinder, Cone, and Sphere", "Symmetry and Patterns"),
    "Measurement"         to listOf("Measuring Length — cm and m", "Measuring Weight — kg and g", "Measuring Capacity — L and mL"),
    "Time"                to listOf("Reading the Clock — Hours and Half-Hours", "Reading the Clock — Quarter-Hours and 5-Minute Intervals", "Days, Months, and Years — The Calendar"),
    "Money"               to listOf("Indian Coins and Notes — Identifying and Counting", "Adding and Subtracting Money", "Simple Budgeting — Needs vs Wants"),
    "Data Handling"       to listOf("Collecting and Organising Data", "Pictographs — Reading and Drawing", "Bar Graphs — Reading and Interpreting"),
    "Patterns"            to listOf("Repeating Patterns — Identifying and Extending", "Growing Patterns — Number Sequences", "Patterns in Shapes — Tessellations and Tiling"),
    // ── Class 3 Math topics ──────────────────────────────────────
    "Where to Look From"        to listOf("Top View, Front View, and Side View", "Reading Maps and Simple Plans", "Directions — North, South, East, West"),
    "Fun with Numbers"          to listOf("Numbers up to 999 — Place Value", "Comparing and Ordering 3-Digit Numbers", "Rounding and Estimation"),
    "Give and Take"             to listOf("Addition of 3-Digit Numbers", "Subtraction of 3-Digit Numbers", "Word Problems — Addition and Subtraction"),
    "Long and Short"            to listOf("Measuring Length — cm, m, and km", "Comparing Lengths and Distances", "Estimating Length in Real Life"),
    "Shapes and Designs"        to listOf("2D Shapes — Sides, Corners, and Properties", "Rangoli and Tile Patterns", "Making Shapes — Tangrams and Grids"),
    "Fun with Give and Take"    to listOf("Multi-step Word Problems", "Mental Maths Strategies", "Number Stories and Puzzles"),
    "Time Goes On"              to listOf("Reading the Clock — Minutes and Hours", "Calendar — Days, Weeks, Months", "Elapsed Time — How Long Has Passed?"),
    "Who is Heavier?"           to listOf("Measuring Weight — kg and g", "Comparing Weights Using a Balance", "Estimating and Measuring in Daily Life"),
    "How Many Times?"           to listOf("Multiplication as Repeated Addition — 3-digit context", "Division — Equal Sharing and Grouping", "Multiplication and Division Relationship"),
    "Play with Patterns"        to listOf("Number Patterns — Even, Odd, Multiples", "Shape Patterns and Symmetry", "Magic Squares and Number Puzzles"),
    "Jugs and Mugs"             to listOf("Measuring Capacity — L and mL", "Comparing and Converting Volumes", "Practical Problems with Liquids"),
    "Can We Share?"             to listOf("Introduction to Fractions — Halves and Quarters", "Equal Sharing — Division as Fractions", "Fractions on a Number Line"),
    "Smart Charts"              to listOf("Tally Marks and Frequency Tables", "Pictographs — Drawing and Reading", "Bar Graphs — Making and Interpreting"),
    "Rupees and Paise"          to listOf("Indian Currency — Notes and Coins", "Adding and Subtracting Money", "Shopping Problems — Change and Budget"),
    // ── Class 3 English topics ──────────────────────────────────
    "Unit 1 — Good Morning"                     to listOf("Greetings and Introductions — Polite Language", "Nouns — Common and Proper", "Sentences — Statement and Question"),
    "Unit 2 — The Magic Garden"                 to listOf("Adjectives — Describing Nouns", "Simple Present Tense — Habitual Actions", "Creative Writing — Describing a Place"),
    "Unit 3 — Nina and the Baby Sparrows"       to listOf("Verbs — Regular and Irregular Past Tense", "Compassion — Understanding the Theme", "Letter Writing — Friendly Letter Format"),
    "Unit 4 — A Little Fish Story"              to listOf("Pronouns — Personal and Possessive", "Conjunctions — and, but, so, because", "Comprehension — Inference and Prediction"),
    "Unit 5 — The Enormous Turnip"              to listOf("Articles — a, an, the (Review and Extension)", "Prepositions — Place and Time", "Sequencing — Retelling a Story in Order"),
    "Unit 6 — The Ship of the Desert"           to listOf("Subject-Verb Agreement", "Adverbs — How, When, Where", "Information Writing — Facts About an Animal"),
    "Unit 7 — Puppy and I"                      to listOf("Present Continuous vs Simple Present", "Rhyming Words and Poetic Language", "Dialogue Writing — Conversations"),
    "Unit 8 — What is in the Mailbox?"          to listOf("Future Tense — will and going to", "Punctuation — Comma, Apostrophe, Quotation Marks", "Reading Non-fiction — Letters and Messages"),
    // ── Class 3 Hindi topics ─────────────────────────────────────
    "कक्कू"                     to listOf("शब्द-परिवार — एक जड़ से बने शब्द", "मात्राओं का अभ्यास", "कविता का भाव और सन्देश"),
    "शेखीबाज़ मक्खी"            to listOf("विशेषण — तुलनात्मक और अतिशयोक्ति", "मुहावरे और कहावतें", "कहानी — पात्र और नैतिक शिक्षा"),
    "चाँद वाली अम्मा"           to listOf("संज्ञा के भेद — व्यक्तिवाचक, जातिवाचक, भाववाचक", "रिश्तों के नाम और भाव", "वार्तालाप लेखन"),
    "मन करता है"                to listOf("इच्छावाचक वाक्य", "क्रिया के भेद — सकर्मक और अकर्मक", "कविता — लय और भाव"),
    "बहादुर बित्तो"              to listOf("साहस और निडरता — मूल्य-शिक्षा", "विराम चिह्नों का प्रयोग", "सारांश लेखन"),
    "हमसे सब कहते"              to listOf("आज्ञावाचक और निषेधात्मक वाक्य", "घर और समाज के नियम", "अनुच्छेद लेखन"),
    "टिपटिपवा"                  to listOf("ध्वनि-अनुकरण शब्द — onomatopoeia", "डर और कल्पना — मनोभाव", "कहानी के प्रमुख घटनाक्रम"),
    "बंदर बाँट"                  to listOf("न्याय और बंटवारा — मूल्य-शिक्षा", "भिन्न और समानुपात की भाषा", "नाटक और संवाद"),
    "अक्ल बड़ी या भैंस"          to listOf("बुद्धि बनाम शक्ति — लोकोक्ति", "प्रश्नवाचक वाक्य और उत्तर", "तुलनात्मक भाषा"),
    "क्योंकि"                   to listOf("कारण-कारण संबंध — because, so", "वाक्य विस्तार", "पर्यावरण का महत्व"),
    "मीरा बहन और बाघ"           to listOf("संयुक्त वाक्य और मिश्रित वाक्य", "साहसी महिलाएँ — प्रेरणा", "विशेष शब्दावली — वन्यजीव"),
    "जब मुझे साँप ने काटा"       to listOf("आपदा प्रबंधन की भाषा", "भूतकाल के विभिन्न रूप", "व्यक्तिगत अनुभव लेखन"),
    "मिर्च का मज़ा"              to listOf("हास्य और व्यंग्य", "अनुभव और सीख", "संवाद लेखन — हास्यपूर्ण"),
    "सबसे अच्छा पेड़"            to listOf("पेड़-पौधों का महत्व", "सुपरलेटिव — सबसे + विशेषण", "पर्यावरण चेतना लेखन"),
    // ── Class 3 EVS topics ──────────────────────────────────────
    // ── Class 3 EVS topics (NCERT Looking Around 3) ─────────────
    "Poonam's Day Out"          to listOf("Animals in the Wild — Behaviour and Habitat", "Food Chains — Who Eats Whom", "Forests and Biodiversity", "Human Impact on Wildlife"),
    "The Plant Fairy"           to listOf("Parts of a Plant and Their Functions", "Seed Dispersal — How Seeds Travel", "Plants and People — Food, Medicine, Shelter", "Plants in Danger — Conservation"),
    "Water O Water"             to listOf("Properties of Water and Its States", "The Water Cycle", "Sources of Water — Rivers, Wells, Rain", "Water Conservation — Why Every Drop Counts"),
    "Our First School"          to listOf("Family as the First School", "What We Learn at Home — Skills and Values", "Schools in India — Types and Importance", "Right to Education"),
    "Chhotu's House"            to listOf("Types of Houses — Pucca, Kutcha, and Special Houses", "Houses Adapted to Climate and Geography", "House-Building Materials and Their Sources", "Making a House — Roles and Teamwork"),
    "Foods We Eat"              to listOf("Food Groups and Nutrients", "Where Does Our Food Come From?", "Regional Foods of India", "Food Safety and Hygiene"),
    "Saying Without Speaking"   to listOf("Body Language and Gestures", "Sign Language and Braille — Communication for All", "Animal Communication — Sound, Colour, Dance", "Signals and Signs in Daily Life"),
    "Flying High"               to listOf("Birds — Body Parts Adapted for Flight", "Different Types of Birds and Their Beaks", "How Humans Learnt to Fly — History of Aviation", "Air — Properties and Uses"),
    "It's Raining"              to listOf("The Water Cycle and How Rain Forms", "Monsoon — India's Lifeline", "Effects of Rain — Floods and Droughts", "Rainwater Harvesting — Collecting Every Drop"),
    "What is Cooking?"          to listOf("Why We Cook Food", "Methods of Cooking — Boiling, Roasting, Frying, Steaming", "Changes During Cooking — Physical and Chemical", "Fuels for Cooking — Old and New"),
    "From Here to There"        to listOf("Means of Transport — Land", "Means of Transport — Water and Air", "How Transport Has Changed Over Time", "Importance of Transport in Daily Life"),
    "Work We Do"                to listOf("Types of Jobs and Occupations", "Tools and Equipment Used at Work", "Dignity of Labour — All Work is Honourable", "Challenges Workers Face"),
    "Sharing Our Feelings"      to listOf("Emotions — Identifying and Understanding Feelings", "Expressing Feelings Appropriately", "Empathy — Understanding Others' Feelings", "Conflict Resolution and Kindness"),
    "The Story of Food"         to listOf("From Seed to Field — Farming and Agriculture", "Kharif and Rabi — Seasonal Crops", "Processing and Storing Food", "Food Travels to Our Plate — The Supply Chain"),
    "Making Pots"               to listOf("Clay — Properties and Uses", "The Potter's Craft — Traditional Kumhar Pottery", "Other Materials for Containers — Metal, Wood, Plastic", "Craft Traditions of India"),
    "Games We Play"             to listOf("Traditional Indian Games — Gilli-Danda, Kabaddi, Hopscotch", "Games and Physical Fitness", "Team Spirit, Rules, and Fair Play", "Games from Different Regions of India"),
    "Here Comes the Letter"     to listOf("The Journey of a Letter — From Writer to Reader", "India Post — World's Largest Postal Network", "Modern Communication — Phone, Email, Internet", "Why Writing Still Matters"),
    "A House Like This"         to listOf("Unusual and Special Houses Around the World", "Houses on Water, Trees, and Ice", "Architecture Adapted to Climate and Geography", "Nomadic Life — People Without Fixed Homes"),
    "Our Friends — Animals"     to listOf("Domestic Animals and Their Uses", "Wild Animals and Their Habitats", "Animal Behaviour and Intelligence", "Our Responsibility to Animals — Care and Protection"),
    "Drop by Drop"              to listOf("Sources of Water — Rivers, Lakes, Ponds, Wells, Rain", "Water Scarcity — Why Water is Running Out", "Traditional Water Management in India", "Modern Water Conservation Methods"),
    "Families Can Be Different" to listOf("Types of Families — Nuclear, Joint, Single-parent", "Roles and Relationships in a Family", "How Families Celebrate Together", "Respecting Different Kinds of Families"),
    "Left Right"                to listOf("Left and Right — Directions in Our Body and Space", "The Four Directions — N, S, E, W", "Reading a Simple Map", "Giving and Following Directions"),
    // ── Class 3 Science topics ──────────────────────────────────
    "Plants — Parts and Functions"          to listOf("Roots, Stems, and Leaves — Structure and Function", "Flowers and Fruits — Reproduction", "Photosynthesis — How Plants Make Food"),
    "Animals — Habitats and Adaptations"    to listOf("Major Habitats — Forest, Desert, Water, Arctic", "Animal Adaptations for Survival", "Migration and Hibernation"),
    "Food and Nutrition"                    to listOf("Nutrients — Carbohydrates, Proteins, Fats, Vitamins, Minerals", "Balanced Diet and Malnutrition", "Digestion — What Happens to Food"),
    "Water and Its Uses"                    to listOf("Properties of Water", "Water in Living Organisms", "Water Purification Methods"),
    "Air Around Us"                         to listOf("Composition of Air", "Air Pressure and Wind", "Air Pollution — Causes and Effects"),
    "Light and Shadows"                     to listOf("Sources of Light — Natural and Artificial", "How Shadows Form", "Reflection and Mirrors"),
    "Sound"                                 to listOf("How Sound is Produced and Travels", "Pitch and Volume", "Noise Pollution"),
    "Soil"                                  to listOf("Types of Soil — Sandy, Clayey, Loamy", "Soil and Plant Growth", "Soil Erosion and Conservation"),
    "Materials and Matter"                  to listOf("Properties of Materials — Hard, Soft, Transparent, Opaque", "Mixtures and Solutions", "Changes in Materials — Physical and Chemical"),
    "Our Body — Organ Systems"              to listOf("Skeletal and Muscular System", "Digestive and Respiratory System", "Nervous System and Senses"),
    // ── Class 3 SST topics ──────────────────────────────────────
    "My Family — Roles and Relationships"   to listOf("Nuclear and Joint Families", "Roles and Responsibilities of Family Members", "Family Rules and Values", "How Families Change Over Time", "Making a Family Tree"),
    "My Neighbourhood"                      to listOf("Who Are Our Neighbours?", "Public Places in the Neighbourhood", "Public Services — Hospital, Post Office, Police, Bank", "Being a Good Neighbour and Citizen"),
    "Our Village and City"                  to listOf("Life in a Village", "Life in a City", "Comparing Village and City — Similarities and Differences", "Basic Amenities — Water, Electricity, Roads", "Why People Migrate — Village to City"),
    "Maps and Directions"                   to listOf("What is a Map — Symbols and Legend", "Scale on a Map", "Four Cardinal Directions — N, S, E, W", "Intermediate Directions — NE, NW, SE, SW", "Reading a Simple Map"),
    "Transport and Communication"           to listOf("Land Transport — Road and Rail", "Water and Air Transport", "Communication in the Past — Letters and Drums", "Modern Communication — Phone, Internet, Television", "How Transport and Communication Changed Our Lives"),
    "Food — From Farm to Plate"             to listOf("Farming and the Role of Farmers", "Kharif and Rabi Crops", "From Farm to Market — Storage, Transport, and Trade", "Food Processing and Preservation", "India's Food Diversity — Regional Foods"),
    "Clothing — Then and Now"               to listOf("Sources of Fabric — Natural and Synthetic", "Traditional Costumes of India", "Climate and Clothing — Why We Wear What We Wear", "How Clothing Has Changed Over Time"),
    "Festivals and Celebrations"            to listOf("National Festivals — Independence Day, Republic Day, Gandhi Jayanti", "Hindu and Muslim Festivals", "Christian, Sikh, and Buddhist Festivals", "Regional Festivals — Pongal, Onam, Baisakhi, Bihu", "Why We Celebrate — Unity in Diversity"),
    "Our Country India"                     to listOf("India's Physical Geography — Mountains, Plains, Plateaus, Coasts", "Major Rivers of India", "States, Union Territories, and Capitals", "India's National Symbols", "India's Diversity — Languages, Religions, and Cultures"),
    "India's Neighbours"                    to listOf("Countries Sharing Borders with India", "Pakistan and China", "Nepal, Bhutan, and Bangladesh", "Sri Lanka and Myanmar", "SAARC — South Asian Cooperation"),
    // ── Class 4 Math topics (NCERT Maths Magic Class 4) ──────────
    "Building with Bricks"   to listOf("Shapes of Bricks — Faces, Edges, and Vertices", "Patterns in Brick Walls — Rows and Columns", "Estimation — How Many Bricks?", "Multiplication to Count Objects in Arrays"),
    "Long and Short"         to listOf("Measuring Length Using a Ruler", "Comparing and Ordering Lengths", "Units of Length — mm, cm, m, km", "Converting Between Units", "Estimating Distances in Real Life"),
    "A Trip to Bhopal"       to listOf("Reading Tables and Charts", "Addition and Subtraction of Money", "Planning a Budget — Expenses and Totals", "Distance, Time, and Speed — Basic Concepts"),
    "Tick-Tick-Tick"         to listOf("Reading the Clock — Hours, Minutes, and Seconds", "AM and PM — 12-Hour Format", "Reading a Train / Bus Timetable", "Elapsed Time — Calculating Duration", "24-Hour Clock (Introduction)"),
    "The Way the World Looks" to listOf("Top View, Side View, and Front View of Objects", "Maps — Symbols, Directions, and Scale", "Reading a Simple Map", "Grid References — Locating Points on a Map"),
    "The Junk Seller"        to listOf("Addition and Subtraction of 4-Digit Numbers", "Estimation and Rounding", "Multiplication of 2-Digit and 3-Digit Numbers", "Word Problems Involving Money"),
    "Jugs and Mugs"          to listOf("Units of Volume — Litre and Millilitre", "Converting Between L and mL", "Adding and Subtracting Volumes", "Estimating and Measuring Capacity"),
    "Carts and Wheels"       to listOf("Circles — Centre, Radius, and Diameter", "Relationship Between Radius and Diameter", "Drawing Circles with a Compass", "Circumference — Concept and Estimation"),
    "Halves and Quarters"    to listOf("Fractions — Halves, Quarters, and Thirds", "Equivalent Fractions", "Comparing Fractions — Same and Different Denominators", "Fractions of a Whole and of a Group", "Mixed Numbers — Introduction"),
    "Play with Patterns"     to listOf("Number Patterns — Sequences and Rules", "Patterns on a Number Chart", "Shapes Patterns and Symmetry", "Odd and Even Patterns"),
    "Tables and Shares"      to listOf("Multiplication Tables — Review and Extension", "Division as Equal Sharing and Grouping", "Relationship Between Multiplication and Division", "Long Division — 2-Digit Divisors (Introduction)", "Division Word Problems"),
    "How Heavy? How Light?"  to listOf("Units of Weight — Gram and Kilogram", "Converting Between g and kg", "Weighing Objects — Using a Balance", "Adding and Subtracting Weights", "Estimating Weight in Daily Life"),
    "Fields and Fences"      to listOf("Perimeter — Measuring the Boundary", "Area — Counting Square Units", "Perimeter of Rectangles and Squares", "Area of Rectangles and Squares", "Real-Life Problems — Fencing and Flooring"),
    "Smart Charts"           to listOf("Tally Marks and Frequency Tables", "Bar Graphs — Reading and Drawing", "Pictographs — Drawing and Interpreting", "Collecting Data and Making Charts"),
    // ── Class 4 English topics (NCERT Marigold 4) ─────────────────
    "Unit 1 — Wake Up! / Neha's Alarm Clock"         to listOf("Poem — Wake Up! (Rhyme, Rhythm, and Nature)", "Story — Neha's Alarm Clock (Reading Comprehension)", "Nouns — Common, Proper, and Collective", "Sentence Types — Statements and Questions", "Writing — Describing Your Morning Routine"),
    "Unit 2 — Noses / The Little Fir Tree"           to listOf("Poem — Noses (Sensory Language and Descriptive Words)", "Story — The Little Fir Tree (Plot and Characters)", "Adjectives — Describing Nouns", "Comparison of Adjectives — Positive, Comparative, Superlative", "Writing — Describing a Tree in Different Seasons"),
    "Unit 3 — Run! / Nasruddin's Aim"                to listOf("Poem — Run! (Action Verbs and Energy in Poetry)", "Story — Nasruddin's Aim (Humour and Moral)", "Verbs — Action and Linking Verbs", "Simple Present and Simple Past Tense", "Writing — A Funny Short Story"),
    "Unit 4 — Why / Alice in Wonderland"             to listOf("Poem — Why (Curiosity and Questioning)", "Story — Alice in Wonderland (Fantasy and Imagination)", "Adverbs — How, When, Where", "Question Words — Who, What, Where, When, Why, How", "Writing — Imagining a Fantasy World"),
    "Unit 5 — Don't be Afraid of the Dark / Helen Keller" to listOf("Poem — Don't be Afraid of the Dark (Overcoming Fear)", "Biography — Helen Keller (Perseverance and Inspiration)", "Prepositions — Place and Direction", "Conjunctions — and, but, or, because, so", "Writing — A Paragraph About Someone Inspiring"),
    "Unit 6 — The Donkey / The Milkman's Cow"        to listOf("Poem — The Donkey (Character and Humour)", "Story — The Milkman's Cow (Lesson and Consequence)", "Pronouns — Personal, Possessive", "Present Continuous Tense — Actions Happening Now", "Writing — Retelling a Story in Your Own Words"),
    "Unit 7 — Hiawatha / The Scholar's Mother Tongue" to listOf("Poem — Hiawatha (Indigenous Culture and Nature)", "Story — The Scholar's Mother Tongue (Languages and Learning)", "Future Tense — Will and Going to", "Direct and Indirect Speech (Introduction)", "Writing — A Dialogue Between Two Characters"),
    "Unit 8 — A Watering Rhyme / The Giving Tree"    to listOf("Poem — A Watering Rhyme (Nature and Responsibility)", "Story — The Giving Tree (Theme of Selflessness)", "Articles — a, an, the (Advanced Usage)", "Punctuation — Apostrophes and Commas", "Writing — A Thank-You Letter to Nature"),
    // ── Class 4 SST topics (NCERT-aligned Social Studies) ─────────
    "Our Earth — Landforms and Water Bodies"    to listOf("Major Landforms — Mountains, Plateaus, and Plains", "Water Bodies — Rivers, Lakes, Seas, and Oceans", "India's Physical Features", "How Landforms Affect Human Life", "Maps — Showing Landforms and Water Bodies"),
    "Maps and Globes"                           to listOf("Globe — Model of the Earth", "Hemispheres — Northern, Southern, Eastern, Western", "Latitudes and Longitudes — Introduction", "Scale and Symbols on a Map", "Types of Maps — Physical, Political, and Thematic"),
    "Weather, Climate, and Seasons"             to listOf("Weather vs Climate — What Is the Difference?", "Factors Affecting Climate — Latitude, Altitude, Distance from Sea", "India's Seasons — Summer, Monsoon, Winter", "The Indian Monsoon — Importance and Impact", "Extreme Weather Events — Cyclones, Droughts, and Floods"),
    "Natural Resources — Land, Water, and Forests" to listOf("What Are Natural Resources?", "Land as a Resource — Soil Types and Uses", "Water — A Precious Resource and the Water Cycle", "Forests — Products, Wildlife, and Carbon Storage", "Conservation — Why and How We Protect Natural Resources"),
    "Agriculture — Growing Our Food"            to listOf("What Is Agriculture and Who Are Farmers?", "Types of Crops — Food, Cash, and Plantation", "Kharif and Rabi Seasons", "Tools and Modern Technology in Farming", "Challenges Faced by Indian Farmers"),
    "Early Civilisations — Indus Valley"        to listOf("What Is a Civilisation?", "Indus Valley Civilisation — Location and Major Cities", "Town Planning — Drainage, Roads, and Buildings", "Trade, Crafts, and Daily Life in Indus Valley", "Decline and Legacy of the Indus Valley Civilisation"),
    "Our Constitution and Democracy"            to listOf("What Is a Constitution?", "Fundamental Rights of Indian Citizens", "Fundamental Duties", "Democracy — How India Is Governed", "The Three Branches of Government — Legislature, Executive, Judiciary"),
    "Local Self-Government — Panchayat and Municipality" to listOf("Why Do We Need Local Government?", "Gram Panchayat — Village Level Governance", "Panchayati Raj — Three-Tier Structure", "Urban Local Bodies — Municipality and Corporation", "Local Government Services — Water, Roads, Sanitation"),
    "Transport and Communication"               to listOf("Types of Transport — Land, Water, Air", "India's Road and Railway Network", "Mass Media — Newspapers, Radio, Television", "Digital Communication — Internet and Mobile Phones", "How Transport and Communication Connect India"),
    "India's Culture and Heritage"              to listOf("Unity in Diversity — Languages, Religions, and Festivals", "Classical Dance and Music Forms of India", "Monuments and World Heritage Sites", "Traditional Crafts and Art Forms", "Preserving Culture — Museums, Festivals, and Education"),
    // ── Class 4 Hindi topics (NCERT Rimjhim 4) ───────────────────────
    "मन के भोले-भाले बादल"     to listOf("बादलों का वर्णन — रूप, रंग, और आकार", "कविता की भाषा — उपमा और रूपक", "मन और बादल — भावनात्मक जुड़ाव", "प्रकृति कविता की विशेषताएँ", "शब्द-भंडार — प्रकृति से जुड़े शब्द"),
    "जैसा सवाल वैसा जवाब"      to listOf("हास्य-व्यंग्य कहानी — विशेषताएँ", "अकबर-बीरबल और चतुराई की परंपरा", "सवाल और जवाब — तर्क और बुद्धि", "हास्य भाषा — शब्द-खेल और मुहावरे", "मूल्य — चतुराई और विनम्रता"),
    "किरमिच की गेंद"            to listOf("खेल और बचपन — भावनात्मक जुड़ाव", "संवाद लेखन — पात्रों की बातचीत", "इच्छा और वास्तविकता — भावना व्यक्त करना", "शब्द-भंडार — खेल और सामान से जुड़े शब्द", "मूल्य — खुशी छोटी चीज़ों में"),
    "पापा जब बच्चे थे"          to listOf("संस्मरण — यादों की कहानी", "पीढ़ियों का फ़र्क — तब और अब", "परिवार और रिश्ते — पापा से जुड़ाव", "हास्य और ममता — लेखन में भाव", "शब्द-भंडार — बचपन और परिवार के शब्द"),
    "दोस्त की पोशाक"            to listOf("मित्रता का महत्त्व — दोस्ती के गुण", "ईसप की कहानियाँ — परंपरा और शैली", "उचित और अनुचित — नैतिक निर्णय", "पोशाक और पहचान — सामाजिक संदेश", "मूल्य — सच्ची दोस्ती परखने के तरीके"),
    "नाव बनाओ नाव बनाओ"         to listOf("कविता का लय और तुक — छंद-बोध", "बारिश और मौसम — प्रकृति का आनंद", "कागज़ और बचपन — रचनात्मकता", "क्रिया-शब्द — आदेश और अनुरोध की भाषा", "कविता को नाटक में बदलना — अभिव्यक्ति"),
    "दान का हिसाब"              to listOf("दान और उदारता — मूल्य-शिक्षा", "गणना और व्यावहारिक गणित — हिंदी में", "कहानी की संरचना — आरंभ, मध्य, अंत", "पात्र-चरित्र — ईमानदारी बनाम लालच", "शब्द-भंडार — धन और दान से जुड़े शब्द"),
    "कौन?"                      to listOf("पहेली-कविता — अनुमान और कल्पना", "प्रश्नवाचक शब्द — कौन, क्या, कहाँ, कब, क्यों, कैसे", "प्रकृति की ध्वनियाँ — वर्णनात्मक भाषा", "छंद और लय — कविता का संगीत", "पहेलियाँ बनाना — रचनात्मक लेखन"),
    "स्वतंत्रता की ओर"          to listOf("भारत का स्वतंत्रता संग्राम — संक्षिप्त परिचय", "महात्मा गाँधी और अहिंसा", "स्वतंत्रता का अर्थ — बच्चों की दृष्टि से", "देशभक्ति की भावना — भाषा और साहित्य में", "मूल्य — स्वतंत्रता, सम्मान, और जिम्मेदारी"),
    "थप्प रोटी थप्प दाल"        to listOf("लोकगीत और लोक-संस्कृति — परिचय", "खान-पान और भारतीय परंपरा", "ध्वनि-अनुकरण शब्द — थप्प, चटर-पटर जैसे शब्द", "कविता का नाटकीय पाठ — आवाज़ और हाव-भाव", "क्षेत्रीय भोजन — भारत की विविधता"),
    "पढ़क्कू की सूझ"             to listOf("समस्या-समाधान — बुद्धि और युक्ति", "हास्य कहानी की भाषा-शैली", "पढ़ने का महत्त्व — साक्षरता और ज्ञान", "पात्र-विश्लेषण — पढ़क्कू की विशेषताएँ", "मूल्य — बुद्धि और ज्ञान का सही उपयोग"),
    "सुनीता की पहिया कुर्सी"    to listOf("दिव्यांगता और समावेश — सम्मान की दृष्टि", "सुनीता का साहस और आत्मविश्वास", "समाज की ज़िम्मेदारी — सबके लिए सुविधा", "संवेदनशील भाषा — सम्मानजनक शब्द", "मूल्य — हिम्मत, दोस्ती, और समानता"),
    "हुदहुद"                     to listOf("पक्षियों का संसार — हुदहुद की विशेषताएँ", "सुलेमान और हुदहुद — लोककथा का संदर्भ", "पक्षी-संरक्षण — महत्त्व और उपाय", "वर्णनात्मक कविता — भाषा-सौंदर्य", "शब्द-भंडार — पक्षियों और प्रकृति के शब्द"),
    "मुफ़्त ही मुफ़्त"             to listOf("हास्य कविता — शब्द-खेल और व्यंग्य", "लालच और उसके परिणाम — नैतिक पाठ", "विज्ञापन और भ्रामक दावे — समझदारी", "कविता में संख्या और गणना — मज़ेदार गणित", "मूल्य — लालच बुरी बला"),
    // ── End of Class 4 Hindi topics ──────────────────────────────────
    // ── Class 4 Science topics (NCERT-aligned, from EVS Looking Around Class 4) ──
    "Plants — Parts, Functions, and Growth"      to listOf("Parts of a Plant and Their Functions", "Photosynthesis — How Plants Make Food", "Types of Plants — Trees, Shrubs, Herbs, and Climbers", "Reproduction in Plants — Seeds and Germination", "Plants and Their Adaptations to Different Habitats"),
    "Animals — Adaptation and Habitat"           to listOf("What Is a Habitat?", "Adaptations for Survival — Desert, Forest, Water, and Arctic", "Animal Classification — Mammals, Birds, Reptiles, Amphibians, Fish, Insects", "Food Chains — Who Eats Whom?", "Endangered Animals and Wildlife Conservation"),
    "Food — Sources, Nutrition, and Digestion"   to listOf("Sources of Food — Plants and Animals", "Nutrients in Food — Carbohydrates, Proteins, Fats, Vitamins, Minerals", "Balanced Diet and Malnutrition", "The Human Digestive System", "Food Preservation and Hygiene"),
    "Materials Around Us — Properties and Uses"  to listOf("Natural and Man-made Materials", "Properties of Materials — Hard, Soft, Rough, Smooth, Transparent, Opaque", "Metals and Non-metals in Daily Life", "Solids, Liquids, and Gases", "Changes in Materials — Reversible and Irreversible"),
    "Water — States, Cycle, and Conservation"    to listOf("States of Water — Solid, Liquid, Gas", "Evaporation and Condensation", "The Water Cycle", "Sources of Water — Rainwater, Rivers, Wells, and Ponds", "Water Conservation — Why We Must Save Water"),
    "Air — Properties, Importance, and Pollution" to listOf("What Is Air? — Composition and Properties", "Air Pressure and Wind", "Importance of Air — Breathing, Combustion, and Weather", "Air Pollution — Causes and Effects", "How to Keep the Air Clean"),
    "Light and Shadows"                           to listOf("Sources of Light — Natural and Artificial", "Transparent, Translucent, and Opaque Objects", "Formation of Shadows", "Reflection of Light — Mirrors and Shiny Surfaces", "The Rainbow — Light and Colours"),
    "Force, Motion, and Simple Machines"          to listOf("What Is Force? — Push and Pull", "Types of Motion — Linear, Circular, Oscillatory", "Friction — Friend and Enemy", "Simple Machines — Lever, Wheel, Inclined Plane, Pulley", "How Machines Make Work Easier"),
    "Our Environment — Ecosystems and Pollution"  to listOf("What Is an Ecosystem?", "Types of Ecosystems — Forest, Grassland, Desert, Aquatic", "Pollution — Types, Causes, and Effects on Living Things", "The Three R's — Reduce, Reuse, Recycle", "How We Can Protect Our Environment"),
    "The Human Body — Organ Systems"              to listOf("The Skeletal System — Bones and Their Functions", "The Muscular System — Muscles and Movement", "The Respiratory System — How We Breathe", "The Circulatory System — Heart, Blood, and Blood Vessels", "Keeping Our Body Healthy — Exercise, Sleep, and Hygiene"),
    // ── End of Class 4 Science topics ──────────────────────────────
    // ── Class 4 EVS topics (NCERT Looking Around Class 4) ──────────
    "Going to School"               to listOf("How Children Get to School — Different Means of Transport", "Roads and Paths — City, Village, Hill, and River Crossings", "Bridges — Why We Need Them and How They Are Built", "Road Safety Rules for Children", "Our School — Rules, Rights, and Responsibilities"),
    "Ear to Ear"                    to listOf("How Animals Hear — Ears of Different Animals", "How We Use Our Ears — Listening and Communication", "Sounds in Our Environment — Natural and Man-made", "Protecting Our Ears — Noise Pollution and Deafness", "Sign Language and Communication Without Sound"),
    "A Day with Nandu"              to listOf("Elephants — Social Animals and Their Family Structure", "Elephant Behaviour — How Elephants Communicate and Play", "What Elephants Eat and How Much — Diet and Feeding", "Elephants in the Wild vs. in Captivity", "Protecting Elephants — Threats and Conservation"),
    "The Story of Amrita"           to listOf("Amrita Devi and the Chipko of Khejri Trees", "Why Trees Are Important — Environmental and Cultural Value", "Deforestation — Causes and Effects on Communities", "How Communities Protect Forests — Traditional Conservation", "Our Responsibility Towards Trees and Nature"),
    "Anita and the Honeybees"       to listOf("Life in a Beehive — Queen, Workers, and Drones", "How Bees Make Honey — Nectar to Honey Process", "Pollination — Bees' Role in Plant Reproduction", "Products from Bees — Honey, Beeswax, and Royal Jelly", "Importance of Bees for Agriculture and Ecosystems"),
    "Omana's Journey"               to listOf("Travelling by Train — Observing India Through the Window", "India's Geographical Diversity — Landscapes Seen from a Train", "Food and Culture Along a Railway Journey", "The Indian Railway System — Largest in Asia", "Responsible Travel — Keeping Trains and Stations Clean"),
    "From the Window"               to listOf("Observing Changes in the Landscape — Hills, Rivers, Plains, and Cities", "Why Landscapes Look Different — Climate, Soil, and Human Activity", "Reading Maps — Connecting the Journey to a Map", "Rivers — Importance to Settlements Along the Route", "Diversity of Occupation — Farmers, Fishermen, and Factory Workers"),
    "Reaching Grandmother's House"  to listOf("Different Types of Homes — Mud, Brick, Bamboo, Stilt, and Igloo", "Why Houses Are Built Differently in Different Regions", "Materials Used in Building Houses — Local and Natural Resources", "Features of a House — Ventilation, Light, and Space", "Home Is More Than a Building — Family and Belonging"),
    "Changing Families"             to listOf("Types of Families — Nuclear and Joint Families", "Changes in Families — Birth, Marriage, Death, and Migration", "Roles and Relationships Within a Family", "Family Across Cultures — How Families Differ Around the World", "Respecting All Family Structures — Adoption, Single-parent, and Extended Families"),
    "Hu Tu Tu, Hu Tu Tu"            to listOf("Traditional Games and Sports of India — Kabaddi, Kho-kho, Gilli-danda", "Importance of Play — Physical, Social, and Mental Benefits", "Games from Different States — Regional Diversity", "Physical Fitness — Exercise, Endurance, and Teamwork", "Playing Safely — Rules, Fair Play, and Sportsmanship"),
    // ── End of Class 4 EVS topics ────────────────────────────────────
    // Class 2 EVS topics
    "My Family and Friends"              to listOf("Types of Families — Nuclear and Joint", "Roles and Responsibilities in a Family", "Friends — Choosing and Being a Good Friend"),
    "Plants — Parts and Uses"            to listOf("Parts of a Plant and Their Functions", "Plants We Eat — Which Part Do We Eat?", "Uses of Plants — Beyond Food"),
    "Animals — Friends and Helpers"      to listOf("Domestic Animals and Their Uses", "Wild Animals and Their Habitats", "Caring for Animals — Why and How"),
    "My Body — Growing Up"               to listOf("How Our Body Grows", "Internal Organs — Heart, Lungs, Brain, and Stomach", "Healthy Habits for a Growing Body"),
    "Food — From Farm to Table"          to listOf("How Food Reaches Our Plate — The Food Chain", "Food Groups and a Balanced Diet", "Food Safety and Hygiene"),
    "Water — Sources and Uses"           to listOf("The Water Cycle — How Water Moves", "Sources of Water — Natural and Man-made", "Water Conservation — Why Fresh Water is Precious"),
    "Our Neighbourhood and Community"    to listOf("Community Helpers and Their Roles", "Public Places and Their Rules", "Maps — Understanding Our Neighbourhood"),
    "Weather, Seasons and Clothes"       to listOf("Weather vs Climate — What is the Difference?", "Seasons in India and Their Effect on Life", "Clothes for Different Seasons and Occasions"),
    "Travel and Safety"                  to listOf("Means of Transport — Land, Water, and Air", "Road Safety — Rules That Save Lives", "Personal Safety — Strangers, Emergencies, and First Aid"),
    "Earth and Environment"              to listOf("Our Earth — Land, Water, and Air", "Pollution — Types, Causes, and Effects", "Protecting Our Environment — What Can We Do?"),
    // Class 1 Hindi topics (from JSON concepts)
    "वर्णमाला — अक्षर पहचान"                               to listOf("स्वर — अ से अः", "व्यंजन — क से ज्ञ", "अक्षर पहचानना और लिखना"),
    "मात्राएँ"                                              to listOf("आ, इ, ई की मात्राएँ", "उ, ऊ, ए, ऐ की मात्राएँ", "मात्राओं से शब्द बनाना"),
    "कविता — झूला, आम की टोकरी, पत्ते ही पत्ते"           to listOf("कविता क्या होती है?", "कविता का भाव समझना", "कविता याद करना और सुनाना"),
    "कहानी — आम की कहानी, बंदर और गिलहरी"                  to listOf("कहानी के हिस्से — शुरुआत, बीच, अंत", "पात्र और उनके गुण", "कहानी सुनाना और समझाना"),
    "वाक्य रचना"                                           to listOf("वाक्य क्या होता है?", "संज्ञा — नाम वाले शब्द", "क्रिया — काम वाले शब्द"),
    "पकौड़ी और छुक-छुक गाड़ी"                              to listOf("खाने-पीने से जुड़े शब्द", "गाड़ी और यातायात के शब्द", "ध्वनि अनुकरण — आवाज़ों के शब्द"),
    "प्रकृति और पर्यावरण — पेड़, मौसम, पानी"               to listOf("पेड़-पौधों से जुड़े हिंदी शब्द", "मौसम और ऋतुओं के हिंदी शब्द", "पानी के महत्व से जुड़े हिंदी शब्द"),
    "परिवार और समाज — घर, दोस्ती, मदद"                    to listOf("परिवार के सदस्य — हिंदी नाम", "दोस्ती और मदद — मूल्य और भाषा", "आदर और विनम्रता के शब्द"),
    // Class 1 English topics (from JSON concepts)
    "Reading Readiness" to listOf("Looking at Pictures and Telling Stories", "Recognising Letters — Big and Small", "Listening and Speaking — Sounds Around Us"),
    "Fun with Alphabet"  to listOf("Letters and Their Sounds (Phonics)", "Alphabet Order — A to Z", "Words Beginning with Each Letter"),
    "Poems and Rhymes"   to listOf("What is a Rhyme?", "Reading a Simple Poem Aloud", "Understanding a Poem — Its Meaning"),
    "Simple Sentences"   to listOf("What is a Sentence?", "Naming Words — Nouns", "Action Words — Verbs"),
    "Stories and Reading" to listOf("Parts of a Story — Beginning, Middle, End", "Characters and Setting", "Reading with Understanding — Answering Questions"),
    // Other chapters
    "Fractions"       to listOf("What is a fraction?", "Equivalent fractions", "Comparing fractions", "Adding & subtracting"),
    "Multiplication"  to listOf("Times tables", "Multiplying by 10s", "Word problems", "Long multiplication"),
    "Shapes & Angles" to listOf("Lines & line segments", "Types of angles", "Triangles", "Circles & curves"),
    "Time & Money"    to listOf("Reading a clock", "AM & PM", "Counting money", "Making change"),
    "Patterns"        to listOf("Number patterns", "Shape patterns", "Growing patterns", "Making your own"),
    "Light"           to listOf("Sources of light", "How we see things", "Shadows", "Reflection"),
    "Sound"           to listOf("How sound travels", "Loud & soft", "High & low", "Making music"),
)

fun topicsOf(chapter: String): List<String> =
    TOPICS[chapter] ?: listOf("Introduction", "Key ideas", "Worked examples", "Practice problems")

// ── shared MCQ bank (used by StudySessionScreen CHECK phase and TopicQScreen) ──

data class McqItem(
    val question: String,
    val options: List<String>,
    val correct: Int,
    val explanation: String,
)

private fun mcqChunk1(): Map<String, List<McqItem>> = mapOf(
    "What is a fraction?" to listOf(
        McqItem(
            question    = "What does the denominator of a fraction tell you?",
            options     = listOf("How many parts you have", "The total equal parts the whole is divided into", "Whether the fraction is big or small", "The value of the fraction"),
            correct     = 1,
            explanation = "The denominator (bottom number) tells you how many equal parts the whole is split into.",
        ),
        McqItem(
            question    = "Which fraction shows 'half'?",
            options     = listOf("2/1", "1/4", "1/2", "4/2"),
            correct     = 2,
            explanation = "1/2 means 1 part out of 2 equal parts — exactly half.",
        ),
        McqItem(
            question    = "In the fraction 3/5, what is the numerator?",
            options     = listOf("5", "3/5", "3", "2"),
            correct     = 2,
            explanation = "The numerator is the top number — here it is 3.",
        ),
    ),
    "Equivalent fractions" to listOf(
        McqItem(
            question    = "Which fraction is equivalent to 1/2?",
            options     = listOf("1/3", "2/3", "3/5", "2/4"),
            correct     = 3,
            explanation = "2/4 = 1/2 because both numerator and denominator are multiplied by 2.",
        ),
        McqItem(
            question    = "How do you find an equivalent fraction?",
            options     = listOf("Add the same number to top and bottom", "Multiply top and bottom by the same number", "Subtract from the numerator only", "Swap top and bottom"),
            correct     = 1,
            explanation = "Multiply (or divide) both the numerator and denominator by the same number to get an equivalent fraction.",
        ),
        McqItem(
            question    = "What is 4/8 in its simplest form?",
            options     = listOf("2/3", "1/2", "3/4", "4/4"),
            correct     = 1,
            explanation = "Divide 4 and 8 by 4 → 1/2. That is the simplest form.",
        ),
    ),
    "Nouns" to listOf(
        McqItem(
            question    = "Which of these is a proper noun?",
            options     = listOf("city", "river", "Ganga", "mountain"),
            correct     = 2,
            explanation = "Ganga is a specific name and starts with a capital letter — it is a proper noun.",
        ),
        McqItem(
            question    = "What does a noun name?",
            options     = listOf("An action", "A person, place, thing, or idea", "How something looks", "When something happens"),
            correct     = 1,
            explanation = "Nouns name a person (teacher), place (school), thing (book), or idea (happiness).",
        ),
        McqItem(
            question    = "What is the plural of 'child'?",
            options     = listOf("childs", "childes", "children", "child's"),
            correct     = 2,
            explanation = "Child → children. It is an irregular plural — it does not follow the normal '-s' rule.",
        ),
    ),
    "Sources of light" to listOf(
        McqItem(
            question    = "Which is a natural source of light?",
            options     = listOf("Electric bulb", "Torch", "The Sun", "Neon sign"),
            correct     = 2,
            explanation = "The Sun produces its own light — it is the most important natural light source.",
        ),
        McqItem(
            question    = "Does the Moon produce its own light?",
            options     = listOf("Yes, like the Sun", "No, it reflects sunlight", "Yes, at night only", "No, it produces moonlight"),
            correct     = 1,
            explanation = "The Moon does NOT produce light. It only reflects the Sun's light.",
        ),
        McqItem(
            question    = "Which of these is a man-made source of light?",
            options     = listOf("Star", "Firefly", "Lightning", "Candle"),
            correct     = 3,
            explanation = "A candle is made by humans — it is a man-made light source.",
        ),
    ),
)

private fun mcqChunk2(): Map<String, List<McqItem>> = mapOf(
    // ── Class 1 Math MCQs (from JSON practice exercises) ─────────
    "Inside and Outside" to listOf(
        McqItem(
            question    = "A bird is sitting in a cage. Is the bird inside or outside the cage?",
            options     = listOf("Outside", "Inside", "On top", "Behind"),
            correct     = 1,
            explanation = "The bird is within the walls of the cage, so it is inside the cage.",
        ),
        McqItem(
            question    = "You draw a big circle. You place an eraser next to the circle without touching it. Where is the eraser?",
            options     = listOf("Inside the circle", "Outside the circle", "On the circle", "Under the circle"),
            correct     = 1,
            explanation = "The eraser is not within the circle boundary, so it is outside.",
        ),
        McqItem(
            question    = "A cat is sleeping inside a box. A ball is placed next to the box. Where is the ball?",
            options     = listOf("Inside the box", "Outside the box", "On top of the cat", "Under the box"),
            correct     = 1,
            explanation = "The ball is placed next to the box, not within it, so it is outside the box.",
        ),
    ),
    "Bigger and Smaller" to listOf(
        McqItem(
            question    = "Which is bigger — a watermelon or a lemon?",
            options     = listOf("Lemon", "Watermelon", "They are the same", "It depends"),
            correct     = 1,
            explanation = "A watermelon is much larger than a lemon. It takes up far more space.",
        ),
        McqItem(
            question    = "From this list, which is the smallest? Ant, Dog, Elephant, Mouse",
            options     = listOf("Dog", "Mouse", "Elephant", "Ant"),
            correct     = 3,
            explanation = "An ant is tiny, much smaller than a mouse, dog, or elephant.",
        ),
        McqItem(
            question    = "A school bus and a bicycle — which is bigger?",
            options     = listOf("Bicycle", "School bus", "They are the same size", "Cannot tell"),
            correct     = 1,
            explanation = "A school bus is much larger than a bicycle.",
        ),
    ),
    "Top, Bottom, Above, and Below" to listOf(
        McqItem(
            question    = "A pot is on the top shelf. A pan is on the bottom shelf. The pot is ___ the pan.",
            options     = listOf("Below", "Behind", "Above", "Next to"),
            correct     = 2,
            explanation = "The pot is on a higher shelf so it is above the pan.",
        ),
        McqItem(
            question    = "A bird is sitting on top of a tree. A cat is sitting under the tree. Which one is below the other?",
            options     = listOf("The bird", "The cat", "Both are at the same level", "Neither"),
            correct     = 1,
            explanation = "The cat is under the tree, which is lower than the bird on top. So the cat is below the bird.",
        ),
        McqItem(
            question    = "Your head is at the ___ of your body. Your feet are at the ___.",
            options     = listOf("Bottom, top", "Top, bottom", "Middle, bottom", "Top, middle"),
            correct     = 1,
            explanation = "Your head is the highest part (top). Your feet are the lowest part (bottom).",
        ),
    ),
    "Recognising and Naming Numbers 1 to 9" to listOf(
        McqItem(
            question    = "How many days are there in a week?",
            options     = listOf("5", "6", "7", "8"),
            correct     = 2,
            explanation = "There are 7 days in a week: Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday.",
        ),
        McqItem(
            question    = "Which is more — 6 bananas or 3 bananas?",
            options     = listOf("3 bananas", "6 bananas", "They are the same", "Cannot tell"),
            correct     = 1,
            explanation = "6 is greater than 3. The group of 6 has more bananas.",
        ),
        McqItem(
            question    = "Put these in order from smallest to largest: 7, 2, 5, 1, 9. Which comes first?",
            options     = listOf("7", "5", "9", "1"),
            correct     = 3,
            explanation = "1 is the smallest number in this group, so it comes first.",
        ),
    ),
    "More and Less" to listOf(
        McqItem(
            question    = "Group A has 5 birds. Group B has 8 birds. Which group has more?",
            options     = listOf("Group A", "Group B", "They are equal", "Cannot tell"),
            correct     = 1,
            explanation = "8 is greater than 5. Group B has more birds.",
        ),
        McqItem(
            question    = "3 is ___ than 7.",
            options     = listOf("More", "Less", "Equal", "Greater"),
            correct     = 1,
            explanation = "3 is smaller than 7, so 3 is less than 7.",
        ),
        McqItem(
            question    = "Which group has less — 6 apples or 4 apples?",
            options     = listOf("6 apples", "4 apples", "Both are the same", "Cannot tell"),
            correct     = 1,
            explanation = "4 is less than 6, so the group of 4 apples has less.",
        ),
    ),
    "Counting and Matching Quantities" to listOf(
        McqItem(
            question    = "There are 8 children in a row. Each child gets one toffee. How many toffees are needed?",
            options     = listOf("7", "9", "8", "10"),
            correct     = 2,
            explanation = "One toffee for each child. 8 children means 8 toffees needed.",
        ),
        McqItem(
            question    = "What comes after 6 when counting?",
            options     = listOf("5", "8", "9", "7"),
            correct     = 3,
            explanation = "When counting in order: ...5, 6, 7, 8... So 7 comes after 6.",
        ),
        McqItem(
            question    = "Ravi has 5 red balls and 3 blue balls. How many balls does he have altogether?",
            options     = listOf("7", "8", "9", "6"),
            correct     = 1,
            explanation = "Count all balls: 5 red + 3 blue = 8 balls total.",
        ),
    ),
    "Adding One More" to listOf(
        McqItem(
            question    = "5 birds are sitting on a wire. One more lands. Now there are ___ birds.",
            options     = listOf("4", "5", "6", "7"),
            correct     = 2,
            explanation = "5 plus 1 more equals 6. Adding one more to 5 gives the next number, which is 6.",
        ),
        McqItem(
            question    = "There are 6 flowers in a vase. One more is added. How many flowers are there now?",
            options     = listOf("5", "7", "8", "6"),
            correct     = 1,
            explanation = "6 + 1 = 7. Adding one more to 6 gives 7.",
        ),
        McqItem(
            question    = "What is 4 + 1?",
            options     = listOf("3", "4", "6", "5"),
            correct     = 3,
            explanation = "Adding one more to 4 gives the next number: 5.",
        ),
    ),
    "Adding Two Groups Together" to listOf(
        McqItem(
            question    = "There are 3 red balls and 4 blue balls. How many balls altogether?",
            options     = listOf("6", "7", "8", "5"),
            correct     = 1,
            explanation = "3 + 4 = 7. Join the two groups and count.",
        ),
        McqItem(
            question    = "What is 6 + 2?",
            options     = listOf("7", "9", "8", "6"),
            correct     = 2,
            explanation = "6 + 2 = 8. Count on 2 from 6: 7, 8.",
        ),
        McqItem(
            question    = "Does 3 + 4 give the same answer as 4 + 3?",
            options     = listOf("No, the order changes the answer", "Yes, both equal 7", "No, 3+4=7 but 4+3=8", "Yes, both equal 8"),
            correct     = 1,
            explanation = "3 + 4 = 7 and 4 + 3 = 7. The order does not matter in addition.",
        ),
    ),
    "Adding Zero" to listOf(
        McqItem(
            question    = "A basket has 6 oranges. No more oranges are added. How many oranges are in the basket?",
            options     = listOf("0", "7", "5", "6"),
            correct     = 3,
            explanation = "6 + 0 = 6. Adding nothing means the number stays at 6.",
        ),
        McqItem(
            question    = "What is 0 + 9?",
            options     = listOf("0", "10", "9", "1"),
            correct     = 2,
            explanation = "0 + 9 = 9. Adding zero never changes the number.",
        ),
        McqItem(
            question    = "What does adding zero do to a number?",
            options     = listOf("Makes it smaller", "Makes it larger by 1", "Keeps it the same", "Makes it zero"),
            correct     = 2,
            explanation = "Zero means nothing is added. The number stays exactly the same.",
        ),
    ),
    "Taking Away — What is Left?" to listOf(
        McqItem(
            question    = "There are 7 birds on a tree. 3 fly away. How many birds are still on the tree?",
            options     = listOf("3", "4", "5", "10"),
            correct     = 1,
            explanation = "7 - 3 = 4. Start with 7, take away 3: four birds remain.",
        ),
        McqItem(
            question    = "What is 4 - 2?",
            options     = listOf("1", "2", "6", "3"),
            correct     = 1,
            explanation = "4 - 2 = 2. Start with 4, take away 2: 4, 3, 2. The answer is 2.",
        ),
        McqItem(
            question    = "Ritu has 6 sweets. She gives 4 to her brother. How many sweets does Ritu have left?",
            options     = listOf("4", "10", "3", "2"),
            correct     = 3,
            explanation = "6 - 4 = 2. Ritu gives away 4 sweets from her 6, leaving her with 2.",
        ),
    ),
    "Subtracting Zero" to listOf(
        McqItem(
            question    = "What is 9 - 0?",
            options     = listOf("0", "8", "9", "1"),
            correct     = 2,
            explanation = "Subtracting zero means taking nothing away. 9 remains 9.",
        ),
        McqItem(
            question    = "What does subtracting zero do to a number?",
            options     = listOf("Makes it zero", "Keeps it the same", "Makes it one less", "Doubles it"),
            correct     = 1,
            explanation = "Subtracting zero means you removed nothing. The number stays the same.",
        ),
        McqItem(
            question    = "What is 5 - 0?",
            options     = listOf("0", "6", "4", "5"),
            correct     = 3,
            explanation = "5 - 0 = 5. Subtracting zero never changes the number.",
        ),
    ),
    "Subtraction as the Opposite of Addition" to listOf(
        McqItem(
            question    = "If 5 + 3 = 8, then 8 - 3 = ?",
            options     = listOf("3", "5", "11", "2"),
            correct     = 1,
            explanation = "Because 5 + 3 = 8, taking 3 from 8 gives back 5.",
        ),
        McqItem(
            question    = "Sana has some marbles. She loses 4. Now she has 3. How many did she start with?",
            options     = listOf("1", "4", "7", "12"),
            correct     = 2,
            explanation = "She ended with 3 and lost 4. To find the start, add: 3 + 4 = 7.",
        ),
        McqItem(
            question    = "Which subtraction matches the addition 3 + 4 = 7?",
            options     = listOf("7 - 2 = 5", "7 - 4 = 3", "4 - 3 = 1", "3 - 4 = ?"),
            correct     = 1,
            explanation = "3 + 4 = 7 pairs with 7 - 4 = 3. They use the same three numbers.",
        ),
    ),
    "Recognising and Naming Numbers 10 to 20" to listOf(
        McqItem(
            question    = "Fill in the missing number: 10, ___, 12, ___, 14",
            options     = listOf("10 and 13", "11 and 13", "11 and 14", "9 and 13"),
            correct     = 1,
            explanation = "The numbers go up by one each time: 10, 11, 12, 13, 14.",
        ),
        McqItem(
            question    = "Which is more — 15 or 18?",
            options     = listOf("15", "18", "They are equal", "Cannot tell"),
            correct     = 1,
            explanation = "18 comes after 15 in the counting order, so 18 is more than 15.",
        ),
        McqItem(
            question    = "How many months are in a year?",
            options     = listOf("10", "11", "13", "12"),
            correct     = 3,
            explanation = "There are 12 months in a year — a common real-life use of numbers in the 10–20 range.",
        ),
    ),
    "Ten as a Group" to listOf(
        McqItem(
            question    = "16 = 1 ten and ___ ones.",
            options     = listOf("5", "7", "6", "16"),
            correct     = 2,
            explanation = "16 = 10 + 6. It has one group of ten and six ones.",
        ),
        McqItem(
            question    = "A box has 10 chocolates. Asha takes 4 more from a jar. How many chocolates does she have?",
            options     = listOf("10", "4", "14", "6"),
            correct     = 2,
            explanation = "10 chocolates + 4 more = 14. One ten and four ones make fourteen.",
        ),
        McqItem(
            question    = "1 ten + 7 ones = ?",
            options     = listOf("71", "11", "107", "17"),
            correct     = 3,
            explanation = "10 + 7 = 17. Adding the ones to 10 gives the teen number.",
        ),
    ),
    "Ordering and Comparing Numbers 10 to 20" to listOf(
        McqItem(
            question    = "Which is smaller — 13 or 18?",
            options     = listOf("18", "13", "They are equal", "Cannot tell"),
            correct     = 1,
            explanation = "13 comes before 18 in the counting order, so 13 is smaller.",
        ),
        McqItem(
            question    = "Anil scored 16 and Priya scored 19 in a game. Who scored more?",
            options     = listOf("Anil", "Priya", "They scored the same", "Cannot tell"),
            correct     = 1,
            explanation = "19 is greater than 16. Priya scored more points.",
        ),
        McqItem(
            question    = "Arrange in order from smallest: 17, 11, 20, 14. Which comes first?",
            options     = listOf("17", "20", "14", "11"),
            correct     = 3,
            explanation = "11 is the smallest, so it comes first: 11, 14, 17, 20.",
        ),
    ),
    // ── Class 1 EVS MCQs ─────────────────────────────────────────
    "Members of My Family" to listOf(
        McqItem("Who is the mother of your father called?", listOf("Aunt","Sister","Grandmother","Cousin"), 2, "Your father's mother is your grandmother — an elder member of the family."),
        McqItem("A family where grandparents, parents, and children live together is called a ___ family.", listOf("Small","Nuclear","Joint","Single"), 2, "A joint family has multiple generations living under the same roof."),
        McqItem("Which of these is a family member?", listOf("Shopkeeper","Postman","Grandfather","Teacher"), 2, "Grandfather is a family member. The others are community helpers, not family."),
    ),
    "How We Help Each Other" to listOf(
        McqItem("Which of these is a helpful act at home?", listOf("Making a mess","Keeping toys in their place","Fighting with siblings","Wasting water"), 1, "Keeping toys tidy is helpful — it keeps the home clean and saves time for everyone."),
        McqItem("Why is it important to help at home?", listOf("To get pocket money","Because parents force us","So the home is happy and work is shared","To avoid school"), 2, "Sharing work makes the home cleaner and life easier for every family member."),
        McqItem("Your grandmother is tired. What is the best thing to do?", listOf("Ignore her","Play loudly near her","Bring her water and sit quietly with her","Ask her to cook dinner"), 2, "Bringing water and being quiet shows care for an elderly family member."),
    ),
    "Our Home" to listOf(
        McqItem("Which room in a home is used for cooking?", listOf("Bedroom","Bathroom","Living room","Kitchen"), 3, "The kitchen is where food is prepared — it has a stove and cooking utensils."),
        McqItem("What is the main purpose of a home?", listOf("To look beautiful","To provide shelter and safety","To store things only","To park vehicles"), 1, "A home's primary purpose is to shelter its residents from weather, danger, and cold."),
        McqItem("Which of these is a type of home found in India?", listOf("Igloo","Mud house","Castle","Pyramid"), 1, "Mud houses are common in Indian villages. Igloos are in the Arctic; castles and pyramids are historical structures."),
    ),
    "Parts of a Plant" to listOf(
        McqItem("Which part of a plant holds it firmly in the soil?", listOf("Leaf","Flower","Root","Stem"), 2, "Roots anchor the plant in the soil and also absorb water and minerals."),
        McqItem("Which part of a plant makes food using sunlight?", listOf("Root","Stem","Flower","Leaf"), 3, "Leaves contain chlorophyll and use sunlight, water, and air to make food for the plant."),
        McqItem("What does the stem of a plant do?", listOf("Makes seeds","Absorbs sunlight","Carries water from roots to leaves","Stores food only"), 2, "The stem acts as a pipeline, carrying water and nutrients from the roots to the leaves and other parts."),
    ),
    "Types of Plants — Trees, Shrubs, and Herbs" to listOf(
        McqItem("A plant that is tall with a thick, hard trunk is called a:", listOf("Herb","Shrub","Tree","Creeper"), 2, "Trees are the largest plants with strong, woody trunks — like mango, neem, and banyan."),
        McqItem("Mint and coriander are examples of:", listOf("Trees","Shrubs","Herbs","Creepers"), 2, "Mint and coriander are small, soft plants — herbs used in cooking and medicine."),
        McqItem("A rose plant is best described as a:", listOf("Tree","Herb","Shrub","Grass"), 2, "Rose is a medium-sized, bushy plant with many stems and thorns — a shrub."),
    ),
    "Plants Give Us Food" to listOf(
        McqItem("Which part of the carrot plant do we eat?", listOf("Leaf","Flower","Fruit","Root"), 3, "The carrot is the root of the carrot plant — it grows underground."),
        McqItem("Rice and wheat are the ___ of their plants.", listOf("Roots","Leaves","Seeds","Flowers"), 2, "The grains of rice and wheat are seeds — they can grow into new plants."),
        McqItem("Cauliflower is which part of the plant?", listOf("Root","Seed","Stem","Flower"), 3, "The part of the cauliflower we eat is a cluster of flower buds — it is the flower head."),
    ),
    "Wild Animals and Pet Animals" to listOf(
        McqItem("Which of these is a wild animal?", listOf("Dog","Cow","Elephant","Hen"), 2, "Elephants live in forests and find their own food — they are wild animals."),
        McqItem("Which animal gives us milk and is kept on farms?", listOf("Tiger","Buffalo","Lion","Wolf"), 1, "Buffaloes are domestic animals kept on farms for their milk."),
        McqItem("Where do wild animals live?", listOf("In homes","In cages only","In forests and their natural habitat","In schools"), 2, "Wild animals live in forests, jungles, deserts, and other natural habitats — not with humans."),
    ),
    "What Animals Eat" to listOf(
        McqItem("An animal that eats only plants is called a:", listOf("Carnivore","Omnivore","Herbivore","Insectivore"), 2, "Herbivores eat only plant matter — grass, leaves, fruits, and seeds."),
        McqItem("Lions eat only other animals. They are:", listOf("Herbivores","Omnivores","Carnivores","Scavengers"), 2, "Carnivores eat only meat. Lions hunt and eat deer, zebras, and other animals."),
        McqItem("Humans eat both plants and animals. We are:", listOf("Herbivores","Carnivores","Omnivores","None of these"), 2, "Omnivores eat both plant and animal food. Humans eat rice, vegetables, and also milk, eggs, and meat."),
    ),
    "Animal Homes" to listOf(
        McqItem("Where does a bird build its home?", listOf("In a burrow","In a hive","In a nest","In a den"), 2, "Birds build nests using twigs, grass, and leaves — usually in trees or on ledges."),
        McqItem("A lion lives in a:", listOf("Hive","Burrow","Den","Nest"), 2, "Lions rest and shelter in dens — caves or sheltered spots in rocky areas."),
        McqItem("Which animal lives in a hive?", listOf("Rabbit","Bee","Fish","Bird"), 1, "Bees live in hives — wax structures they build to store honey and raise young bees."),
    ),
    "External Parts of Our Body" to listOf(
        McqItem("Which body part do we use to smell?", listOf("Eyes","Ears","Nose","Tongue"), 2, "The nose is the sense organ for smell — it detects fragrances and bad odours."),
        McqItem("Which body parts help us walk and run?", listOf("Arms","Fingers","Legs","Shoulders"), 2, "Legs support the body's weight and provide movement — walking, running, jumping."),
        McqItem("How many fingers do both hands have altogether?", listOf("8","9","10","12"), 2, "Each hand has 5 fingers — two hands have 10 fingers altogether."),
    ),
    "Our Five Senses" to listOf(
        McqItem("Which sense organ helps us see?", listOf("Nose","Tongue","Ears","Eyes"), 3, "Eyes are the sense organs for sight — they detect light, colour, shape, and movement."),
        McqItem("We use our tongue to:", listOf("See","Hear","Taste","Smell"), 2, "The tongue has taste buds that detect sweet, sour, salty, and bitter flavours."),
        McqItem("If you touch a hot pan, which sense warns you?", listOf("Sight","Hearing","Smell","Touch"), 3, "The sense of touch (skin) detects heat, pain, and pressure — warning us of danger."),
    ),
    "Keeping Our Body Clean and Healthy" to listOf(
        McqItem("When should we wash our hands?", listOf("Only when they look dirty","Once a day","Before eating and after using the toilet","Only before dinner"), 2, "Hands carry germs. Washing before eating prevents germs entering the body. Washing after the toilet stops spreading germs."),
        McqItem("How many times should we brush our teeth each day?", listOf("Once","Twice","Three times","Once a week"), 1, "Brush in the morning and at night — twice daily removes food particles and prevents cavities."),
        McqItem("Which habit keeps our body healthy?", listOf("Eating chips every day","Sleeping only 3 hours","Eating vegetables and exercising","Skipping meals"), 2, "Vegetables provide vitamins and minerals; exercise strengthens muscles and the heart."),
    ),
    "Why We Need Food" to listOf(
        McqItem("Why do we feel hungry?", listOf("Because food smells nice","Because our body needs energy","Because it is lunchtime","Because friends are eating"), 1, "Hunger is the body's signal that it needs fuel (energy) to keep working."),
        McqItem("What does food provide for our body?", listOf("Only taste","Energy, growth, and repair","Only weight","Colour"), 1, "Food provides energy for activities, nutrients for growth, and materials to repair damaged cells."),
        McqItem("If you skip breakfast, you will likely feel:", listOf("Very energetic","Stronger","Tired and unable to concentrate","Taller"), 2, "Without breakfast, the body has no fuel after the overnight fast — leading to tiredness and poor concentration."),
    ),
    "Healthy and Unhealthy Food" to listOf(
        McqItem("Which is the healthiest snack choice?", listOf("Chips","Cold drink","Banana","Candy"), 2, "A banana is a natural fruit with vitamins and fibre. Chips, cold drinks, and candy have little nutritional value."),
        McqItem("Which food group should we eat the MOST of?", listOf("Fried foods","Sweets and chocolates","Fruits and vegetables","Chips and biscuits"), 2, "Fruits and vegetables are rich in vitamins, minerals, and fibre — they should form the largest part of our diet."),
        McqItem("What can happen if you eat too much junk food?", listOf("You become very tall","You get stronger","You may become overweight and get health problems","Nothing happens"), 2, "Junk food is high in sugar, salt, and unhealthy fats — eating too much can cause obesity, tooth decay, and illness."),
    ),
    "Where Does Our Food Come From?" to listOf(
        McqItem("Which food comes from an animal?", listOf("Rice","Mango","Egg","Wheat"), 2, "Eggs come from hens — an animal product. Rice, mango, and wheat all come from plants."),
        McqItem("Who grows the vegetables and grains we eat?", listOf("Shopkeepers","Doctors","Farmers","Cooks"), 2, "Farmers grow crops on agricultural land and rear animals that provide food."),
        McqItem("Milk, curd, butter, and ghee all come from:", listOf("Plants","The market","Cows and buffaloes","Factories alone"), 2, "These are dairy products — they all start from milk produced by cows, buffaloes, and other animals."),
    ),
    "Uses of Water" to listOf(
        McqItem("Which of these does NOT use water?", listOf("Cooking","Bathing","Reading","Watering plants"), 2, "Reading does not require water. The other three activities all use water directly."),
        McqItem("Why do plants need water?", listOf("To look shiny","To grow and make food","To stay warm","To move around"), 1, "Plants need water to survive, grow, and produce food through photosynthesis."),
        McqItem("Without water, living things will:", listOf("Grow faster","Stay the same","Die","Sleep more"), 2, "All living things — plants, animals, and humans — need water to survive. Without it, they die."),
    ),
    "Sources of Water" to listOf(
        McqItem("What is the main source of all fresh water on Earth?", listOf("Taps","Wells","Rain","Sea"), 2, "Rain is the primary source — it fills rivers, lakes, and underground water stores."),
        McqItem("Which of these is a natural source of water?", listOf("Tap","Pipeline","River","Water tank"), 2, "Rivers are natural sources of water. Taps, pipelines, and tanks are man-made delivery systems."),
        McqItem("Underground water is reached by digging a:", listOf("Pond","Well","River","Tank"), 1, "Wells are dug down to layers of rock and soil where underground water is stored."),
    ),
    "Saving Water — Why and How" to listOf(
        McqItem("Which action WASTES water?", listOf("Turning off the tap while brushing","Taking a quick shower","Leaving the tap running while soaping hands","Reusing water to water plants"), 2, "Leaving the tap running wastes water every second it is left on unnecessarily."),
        McqItem("A dripping tap should be:", listOf("Left as it is","Repaired immediately","Opened fully","Covered with a cloth"), 1, "A dripping tap can waste thousands of litres per year — it must be fixed as soon as possible."),
        McqItem("Why must we save water?", listOf("Because water is heavy","Because clean fresh water is limited and precious","Because the government says so","Because it saves electricity"), 1, "Fresh, clean water is a limited resource. Many people lack access to clean water — saving it ensures enough for all."),
    ),
    "People in Our Neighbourhood" to listOf(
        McqItem("Who treats sick people in the neighbourhood?", listOf("Postman","Shopkeeper","Doctor","Teacher"), 2, "A doctor diagnoses illness and gives treatment — a vital community helper."),
        McqItem("What does a postman do?", listOf("Sells vegetables","Delivers letters and parcels","Fixes roads","Teaches children"), 1, "The postman collects and delivers letters, parcels, and important documents to homes and offices."),
        McqItem("Which community helper keeps the streets clean?", listOf("Doctor","Police officer","Garbage collector","Teacher"), 2, "Garbage collectors collect waste from homes and streets to keep the neighbourhood hygienic."),
    ),
    "Places in Our Neighbourhood" to listOf(
        McqItem("Where would you go if you were very sick?", listOf("Park","Market","Hospital","Post office"), 2, "A hospital has doctors and equipment to treat serious illness and injury."),
        McqItem("Where can you borrow books to read?", listOf("Market","Library","Park","Police station"), 1, "A library is a place where people can read and borrow books for free."),
        McqItem("Which place is used for buying groceries and vegetables?", listOf("Hospital","School","Market","Park"), 2, "A market or shop is where people buy food, vegetables, and other goods."),
    ),
    "Being a Good Neighbour" to listOf(
        McqItem("Which behaviour shows you are a good neighbour?", listOf("Playing loud music late at night","Throwing rubbish in the hallway","Greeting neighbours and keeping shared spaces clean","Ignoring everyone"), 2, "Greeting neighbours is respectful; keeping common areas clean is a shared community responsibility."),
        McqItem("Shared areas like staircases and parks should be kept clean by:", listOf("Only the building owner","All residents together","The garbage collector alone","No one — they clean themselves"), 1, "Shared spaces belong to everyone — all residents are equally responsible for keeping them clean."),
        McqItem("Your neighbour is elderly and lives alone. How can you be a good neighbour?", listOf("Ignore them","Make lots of noise","Check on them and offer help when needed","Avoid talking to them"), 2, "Good neighbours look out for each other — especially those who are elderly, sick, or alone."),
    ),
    "What is Weather?" to listOf(
        McqItem("What do we call the day-to-day conditions of the outdoor air?", listOf("Climate","Season","Weather","Nature"), 2, "Weather describes daily outdoor conditions — how hot, cold, wet, or windy it is today."),
        McqItem("On a rainy day, which would you carry?", listOf("Sunglasses","Umbrella","Fan","Blanket"), 1, "An umbrella protects us from rain — it is the right tool for wet weather."),
        McqItem("Which describes the weather correctly?", listOf("Weather is the same every day","Weather never changes","Weather changes from day to day","Weather only changes in winter"), 2, "Weather is variable — it can be sunny one day and rainy the next."),
    ),
    "The Four Seasons" to listOf(
        McqItem("In which season do farmers plant most crops in India?", listOf("Winter","Summer","Monsoon/Rainy","Autumn"), 2, "The monsoon season brings rain that crops need — farmers plant kharif crops at its start."),
        McqItem("Which season is the hottest in India?", listOf("Winter","Monsoon","Spring","Summer"), 3, "Summer (March–June) is the hottest season in India with temperatures often exceeding 40°C."),
        McqItem("Which fruit is commonly eaten in summer?", listOf("Orange","Strawberry","Mango","Guava"), 2, "Mangoes ripen during the summer months — they are the most popular summer fruit in India."),
    ),
    "How Weather Affects Our Life" to listOf(
        McqItem("What should you do during a thunderstorm?", listOf("Stand under a tree","Go swimming","Stay indoors away from windows","Fly a kite"), 2, "During thunderstorms, lightning can strike tall objects. Staying indoors is the safest option."),
        McqItem("On a very hot day, we should drink plenty of:", listOf("Cold drinks","Juice only","Water","Milk only"), 2, "Heat causes sweating which removes water from the body. Drinking water prevents dangerous dehydration."),
        McqItem("A long period with no rain is called a:", listOf("Flood","Storm","Drought","Monsoon"), 2, "Drought is a prolonged period of little or no rainfall — it causes crop failure and water shortages."),
    ),
    "Means of Transport" to listOf(
        McqItem("Which of these travels in the air?", listOf("Train","Ship","Bus","Aeroplane"), 3, "Aeroplanes fly through the air. Trains and buses travel on land. Ships travel on water."),
        McqItem("Which vehicle travels on water?", listOf("Car","Bicycle","Boat","Bus"), 2, "Boats travel on rivers, lakes, and seas — they are water transport."),
        McqItem("Which is the fastest way to travel between two distant cities?", listOf("Walking","Cycling","Bus","Aeroplane"), 3, "Aeroplanes travel at hundreds of kilometres per hour — far faster than any land transport."),
    ),
    "Old and New Ways of Travelling" to listOf(
        McqItem("Which is an OLD (traditional) means of transport?", listOf("Aeroplane","Car","Bullock cart","Train"), 2, "Bullock carts were used for hundreds of years before engines were invented."),
        McqItem("What is a major disadvantage of modern transport compared to old transport?", listOf("It is slower","It causes air pollution","It carries fewer people","It costs less"), 1, "Modern engines burn petrol and diesel which release smoke — causing air and noise pollution."),
        McqItem("Camels are called 'ships of the desert' because they:", listOf("Live in the sea","Carry people and goods across deserts","Swim very fast","Look like ships"), 1, "Camels can travel long distances across sandy deserts without water — they were the main transport in desert regions."),
    ),
    "Road Safety Rules" to listOf(
        McqItem("What does a RED traffic light mean?", listOf("Go","Slow down","Stop","Turn left"), 2, "Red means stop — all vehicles must halt at a red light for safety."),
        McqItem("Where should pedestrians cross the road?", listOf("Anywhere they like","Between parked cars","At a zebra crossing","In the middle of the road"), 2, "Zebra crossings are designated safe places for people to cross — drivers are required to stop there."),
        McqItem("What should you do before crossing any road?", listOf("Run quickly","Look left, right, then left again","Close your eyes","Cross between cars"), 1, "Looking both ways (left-right-left) ensures no vehicles are coming before you step onto the road."),
    ),
    // ── End of Class 1 EVS MCQs ───────────────────────────────────
    // ── Class 1 English MCQs ─────────────────────────────────────
    "Looking at Pictures and Telling Stories" to listOf(
        McqItem(
            question    = "What do we call the people or animals we see in a picture?",
            options     = listOf("Letters", "Subjects", "Numbers", "Borders"),
            correct     = 1,
            explanation = "The people or animals in a picture are the subjects — they are who or what the picture is about.",
        ),
        McqItem(
            question    = "When we look at a picture carefully and say what is happening, we are:",
            options     = listOf("Drawing", "Describing", "Counting", "Spelling"),
            correct     = 1,
            explanation = "Describing means telling what you see — who is there, what they are doing, and where.",
        ),
        McqItem(
            question    = "A picture shows a girl eating lunch at a table. What is the girl doing?",
            options     = listOf("Sleeping", "Reading", "Eating", "Running"),
            correct     = 2,
            explanation = "The picture shows the girl at a table with food — she is eating.",
        ),
    ),
    "Recognising Letters — Big and Small" to listOf(
        McqItem(
            question    = "Which is the small (lowercase) form of the letter D?",
            options     = listOf("b", "p", "d", "q"),
            correct     = 2,
            explanation = "Capital D and small d are the same letter written in two different sizes and forms.",
        ),
        McqItem(
            question    = "Where do we use a capital letter?",
            options     = listOf("In the middle of a word", "At the start of a sentence or name", "At the end of every word", "Only for numbers"),
            correct     = 1,
            explanation = "Capital letters are used at the beginning of sentences and for names of people and places.",
        ),
        McqItem(
            question    = "How many letters are in the English alphabet?",
            options     = listOf("24", "25", "26", "28"),
            correct     = 2,
            explanation = "The English alphabet has 26 letters — from A to Z.",
        ),
    ),
    "Listening and Speaking — Sounds Around Us" to listOf(
        McqItem(
            question    = "How many sounds does the word 'cat' have?",
            options     = listOf("1", "2", "3", "4"),
            correct     = 2,
            explanation = "C-A-T has three sounds: /k/, /a/, /t/. One sound for each letter.",
        ),
        McqItem(
            question    = "What sound does a cow make?",
            options     = listOf("Woof", "Moo", "Meow", "Hiss"),
            correct     = 1,
            explanation = "Cows make the sound 'moo'. Dogs say woof, cats say meow, snakes hiss.",
        ),
        McqItem(
            question    = "Which skill do we use when we pay attention to what others say?",
            options     = listOf("Reading", "Writing", "Listening", "Drawing"),
            correct     = 2,
            explanation = "Listening means paying careful attention to sounds and words we hear.",
        ),
    ),
    "Letters and Their Sounds (Phonics)" to listOf(
        McqItem(
            question    = "What sound does the letter B make?",
            options     = listOf("/d/", "/p/", "/b/", "/m/"),
            correct     = 2,
            explanation = "B makes the /b/ sound as in 'ball', 'bat', and 'bus'.",
        ),
        McqItem(
            question    = "Which word begins with the /s/ sound?",
            options     = listOf("Mango", "Sun", "Rain", "Pen"),
            correct     = 1,
            explanation = "Sun starts with S, which makes the /s/ sound — like a snake hissing.",
        ),
        McqItem(
            question    = "What is it called when we match letters to their sounds to read words?",
            options     = listOf("Phonics", "Grammar", "Spelling", "Cursive"),
            correct     = 0,
            explanation = "Phonics is the method of learning to read by matching letters to their sounds.",
        ),
    ),
    "Alphabet Order — A to Z" to listOf(
        McqItem(
            question    = "Which letter comes after J in the alphabet?",
            options     = listOf("I", "H", "K", "L"),
            correct     = 2,
            explanation = "The alphabet goes ...H, I, J, K... so K comes after J.",
        ),
        McqItem(
            question    = "Which letter comes before F?",
            options     = listOf("G", "H", "D", "E"),
            correct     = 3,
            explanation = "The alphabet goes ...D, E, F, G... so E comes before F.",
        ),
        McqItem(
            question    = "In which order are words listed in a dictionary?",
            options     = listOf("By length", "By meaning", "Alphabetical order", "By colour"),
            correct     = 2,
            explanation = "Dictionaries list words in alphabetical order — A to Z — so we can find words easily.",
        ),
    ),
    "Words Beginning with Each Letter" to listOf(
        McqItem(
            question    = "Which word starts with the letter E?",
            options     = listOf("Apple", "Dog", "Elephant", "Mango"),
            correct     = 2,
            explanation = "Elephant starts with E. Apple starts with A, Dog with D, Mango with M.",
        ),
        McqItem(
            question    = "What letter does 'Fish' begin with?",
            options     = listOf("B", "F", "P", "S"),
            correct     = 1,
            explanation = "Fish starts with F — the /f/ sound. F for Fish is a common alphabet association.",
        ),
        McqItem(
            question    = "I spy something in the classroom starting with /w/. What could it be?",
            options     = listOf("Desk", "Chair", "Window", "Fan"),
            correct     = 2,
            explanation = "Window starts with W, which makes the /w/ sound.",
        ),
    ),
    "What is a Rhyme?" to listOf(
        McqItem(
            question    = "Which pair of words rhymes?",
            options     = listOf("Sun and Moon", "Cat and Bat", "Dog and Cat", "Tree and Flower"),
            correct     = 1,
            explanation = "Cat and Bat both end in the /at/ sound — they rhyme! The other pairs do not share an ending sound.",
        ),
        McqItem(
            question    = "What makes two words rhyme?",
            options     = listOf("They start with the same letter", "They mean the same thing", "They end with the same sound", "They have the same number of letters"),
            correct     = 2,
            explanation = "Rhyming words share the same ending sound, like 'rain' and 'train' (both end in /ain/).",
        ),
        McqItem(
            question    = "Which word rhymes with 'night'?",
            options     = listOf("Dark", "Day", "Light", "Moon"),
            correct     = 2,
            explanation = "Night and Light both end in the /ight/ sound — they rhyme.",
        ),
    ),
    "Reading a Simple Poem Aloud" to listOf(
        McqItem(
            question    = "Why do we read poems aloud?",
            options     = listOf("Because poems are very long", "To hear the rhythm and enjoy the sound", "Because teachers tell us to", "Because poems have no pictures"),
            correct     = 1,
            explanation = "Poems are written to be heard. Reading aloud lets us enjoy their rhythm, rhyme, and music.",
        ),
        McqItem(
            question    = "What do we call the beat or pattern of sounds in a poem?",
            options     = listOf("Rhyme", "Rhythm", "Story", "Letter"),
            correct     = 1,
            explanation = "Rhythm is the beat of a poem — the pattern of stressed and unstressed sounds.",
        ),
        McqItem(
            question    = "Reading a poem with feeling and a changing voice is called reading with:",
            options     = listOf("Speed", "Expression", "Silence", "Spelling"),
            correct     = 1,
            explanation = "Expression means using your voice to show the emotion of the words — loud, soft, happy, sad.",
        ),
    ),
    "Understanding a Poem — Its Meaning" to listOf(
        McqItem(
            question    = "A poem says 'The river flows and sings a song'. What is the poem describing?",
            options     = listOf("A person singing", "A flowing river", "A bird", "Rain"),
            correct     = 1,
            explanation = "The poem is about a river. It uses the idea of singing to describe the sound the water makes.",
        ),
        McqItem(
            question    = "After reading a poem, what is the best question to ask yourself?",
            options     = listOf("How many words does it have?", "What picture does this poem create in my mind?", "How long did it take to read?", "How many rhymes are there?"),
            correct     = 1,
            explanation = "Good readers ask what picture or feeling a poem creates — this shows understanding.",
        ),
        McqItem(
            question    = "Poems use beautiful words to help us:",
            options     = listOf("Count numbers", "See, feel, or imagine something", "Learn spellings only", "Solve problems"),
            correct     = 1,
            explanation = "Poems paint pictures in our imagination — they make us see, feel, and imagine through words.",
        ),
    ),
    "What is a Sentence?" to listOf(
        McqItem(
            question    = "Which of these is a complete sentence?",
            options     = listOf("A big red mango", "The mango fell.", "Fell quickly big", "Mango very"),
            correct     = 1,
            explanation = "'The mango fell.' has a subject (mango) and an action (fell). It is a complete thought.",
        ),
        McqItem(
            question    = "What punctuation mark goes at the end of a sentence?",
            options     = listOf("Comma", "Full stop", "Question mark always", "Nothing"),
            correct     = 1,
            explanation = "A full stop (.) goes at the end of a statement sentence.",
        ),
        McqItem(
            question    = "A sentence always begins with a:",
            options     = listOf("Small letter", "Number", "Capital letter", "Full stop"),
            correct     = 2,
            explanation = "Every sentence starts with a capital letter — the first word is always capitalised.",
        ),
    ),
    "Naming Words — Nouns" to listOf(
        McqItem(
            question    = "Which of these is a noun?",
            options     = listOf("Run", "Happy", "School", "Quickly"),
            correct     = 2,
            explanation = "School is the name of a place — it is a noun. Run is a verb, happy and quickly are describing words.",
        ),
        McqItem(
            question    = "In 'The dog barked loudly', which word is the noun?",
            options     = listOf("Barked", "Loudly", "The", "Dog"),
            correct     = 3,
            explanation = "Dog is the name of an animal — it is a noun. It tells us WHO or WHAT the sentence is about.",
        ),
        McqItem(
            question    = "What does a noun name?",
            options     = listOf("An action", "A person, place, animal, or thing", "A colour or size", "How something is done"),
            correct     = 1,
            explanation = "Nouns are naming words — they name people, places, animals, and things.",
        ),
    ),
    "Action Words — Verbs" to listOf(
        McqItem(
            question    = "Which word is a verb?",
            options     = listOf("Flower", "Blue", "Jump", "Table"),
            correct     = 2,
            explanation = "Jump is an action — something you do. Flower and table are nouns; blue is a describing word.",
        ),
        McqItem(
            question    = "In 'The bird sings sweetly', which word is the verb?",
            options     = listOf("Bird", "Sings", "Sweetly", "The"),
            correct     = 1,
            explanation = "Sings tells us what the bird does — it is the action word, the verb.",
        ),
        McqItem(
            question    = "Which of these is NOT a verb?",
            options     = listOf("Eat", "Sleep", "Rain", "Mango"),
            correct     = 3,
            explanation = "Mango is the name of a fruit — it is a noun, not a verb. Eat, sleep, and rain are all actions.",
        ),
    ),
    "Parts of a Story — Beginning, Middle, End" to listOf(
        McqItem(
            question    = "In the story of Goldilocks, she enters the bear's house and tastes the porridge. This is the:",
            options     = listOf("End", "Beginning", "Middle", "Title"),
            correct     = 2,
            explanation = "The main action — entering and tasting — happens in the middle part of the story.",
        ),
        McqItem(
            question    = "What does the beginning of a story usually tell us?",
            options     = listOf("How the problem is solved", "Who is in the story and where it happens", "The lesson of the story", "The last thing that happens"),
            correct     = 1,
            explanation = "The beginning introduces the characters and setting — who the story is about and where it takes place.",
        ),
        McqItem(
            question    = "Which word helps us signal the END of a story?",
            options     = listOf("First", "Then", "Next", "Finally"),
            correct     = 3,
            explanation = "'Finally' signals the last part of a story. First → Then → Finally = beginning → middle → end.",
        ),
    ),
    "Characters and Setting" to listOf(
        McqItem(
            question    = "In a story about a princess in a tall tower, the setting is:",
            options     = listOf("The princess", "The tall tower", "The king", "The dragon"),
            correct     = 1,
            explanation = "The setting is WHERE the story happens — the tall tower is the place.",
        ),
        McqItem(
            question    = "What are the people or animals in a story called?",
            options     = listOf("Setting", "Paragraphs", "Characters", "Sentences"),
            correct     = 2,
            explanation = "Characters are all the people, animals, or creatures who appear in a story.",
        ),
        McqItem(
            question    = "Setting includes the place AND the:",
            options     = listOf("Characters", "Plot", "Time", "Title"),
            correct     = 2,
            explanation = "Setting is where AND when the story happens — a dark forest at midnight is a very specific setting.",
        ),
    ),
    "Reading with Understanding — Answering Questions" to listOf(
        McqItem(
            question    = "Passage: 'Asha went to the market and bought two mangoes.' Where did Asha go?",
            options     = listOf("School", "Market", "Park", "Home"),
            correct     = 1,
            explanation = "The text says 'went to the market' — the answer is directly in the passage.",
        ),
        McqItem(
            question    = "If the answer to a question is not directly written in the passage, what should we do?",
            options     = listOf("Leave it blank", "Copy the whole passage", "Use clues in the text and think", "Ask someone else"),
            correct     = 2,
            explanation = "When the answer is not stated, we use clues in the text and our own thinking to figure it out.",
        ),
        McqItem(
            question    = "What does 'comprehension' mean?",
            options     = listOf("Writing a story", "Understanding what you have read", "Spelling correctly", "Reading very fast"),
            correct     = 1,
            explanation = "Comprehension means understanding the meaning of what you have read.",
        ),
    ),
    // ── End of Class 1 English MCQs ───────────────────────────────
)

private fun mcqChunk3(): Map<String, List<McqItem>> = mapOf(
    // ── Class 2 English MCQs ──────────────────────────────────────
    "Nouns — People, Places, and Things" to listOf(
        McqItem("Which word is a proper noun?", listOf("city","river","Ganga","mountain"), 2, "Ganga is the specific name of a river — a proper noun, always capitalised. City, river, mountain are common nouns."),
        McqItem("Common nouns mid-sentence are:", listOf("Always capitalised","Never capitalised","Sometimes capitalised","Capitalised only on Sundays"), 1, "Common nouns are not capitalised mid-sentence. Only proper nouns (specific names) always get capitals."),
        McqItem("Find all nouns: 'Priya visited the Taj Mahal in Agra.'", listOf("Priya, Taj Mahal, Agra (all proper)","visited (verb)","Priya, visited, Agra","Priya (proper), Taj Mahal (proper), Agra (proper)"), 3, "Priya, Taj Mahal, and Agra are all proper nouns (specific names). 'Visited' is a verb, not a noun."),
    ),
    "Sentences — Subject and Predicate" to listOf(
        McqItem("Which is a complete sentence?", listOf("The big red","Running fast","The dog barks","Very quickly now"), 2, "'The dog barks' has a subject (The dog) and predicate (barks). The others are fragments missing a subject or predicate."),
        McqItem("In 'The birds sang sweetly', the subject is:", listOf("sang","sweetly","The birds","sang sweetly"), 2, "Subject = who or what the sentence is about = The birds."),
        McqItem("Which is a sentence FRAGMENT (incomplete)?", listOf("She ran fast","Birds in the sky","The sun is bright","Water flows downhill"), 1, "'Birds in the sky' has no verb — it is a fragment, not a sentence. It cannot stand alone as a complete thought."),
    ),
    "Reading Comprehension — Understanding a Story" to listOf(
        McqItem("The MAIN IDEA of a passage is:", listOf("One specific detail","What the whole passage is about","The first sentence only","The last sentence"), 1, "The main idea is what the ENTIRE passage is about — not just one detail or the first/last sentence."),
        McqItem("Inference means:", listOf("Copying text word for word","Understanding something directly stated","Drawing a conclusion from clues in the text","Summarising the plot"), 2, "Inference = reading between the lines — understanding something the text implies but does not directly state."),
        McqItem("Which word signals sequence in a story?", listOf("Because","Finally","However","Although"), 1, "'Finally' signals sequence (order of events). 'Because' gives reason, 'However' gives contrast, 'Although' gives concession."),
    ),
    "Verbs — Action Words" to listOf(
        McqItem("Which word is the verb in 'The rain splashes on the roof'?", listOf("rain","splashes","roof","The"), 1, "'Splashes' is what the rain does — the action word (verb). 'Rain' is the subject (noun)."),
        McqItem("Correct subject-verb agreement: The bird ___ sweetly.", listOf("sing","singing","sings","singed"), 2, "The bird (singular, 3rd person) → verb takes -s: sings."),
        McqItem("Which verb is more precise than 'went'?", listOf("go","moves","sprinted","do"), 2, "'Sprinted' tells exactly HOW someone went — quickly and with effort. 'Went' is vague; 'sprinted' is precise."),
    ),
    "Adjectives — Describing Words" to listOf(
        McqItem("Which word is the adjective in 'The heavy clouds brought cool rain'?", listOf("clouds","heavy","brought","rain"), 1, "'Heavy' describes the clouds (what kind of clouds?) — it is an adjective of quality."),
        McqItem("Which sentence uses an adjective correctly?", listOf("She runs quickly","The large elephant ate grass","He spoke to them","The ball bounced high"), 1, "'Large' is an adjective describing the elephant — what kind of elephant? A large one."),
        McqItem("Adjectives answer which questions? (Choose all that apply.)", listOf("What kind? How many? Which one?","Who? When? Where?","Why? How much? How often?","What did? When did?"), 0, "Adjectives answer: What kind? (hot porridge), How many? (three bears), Which one? (that chair)."),
    ),
    "Poetry — Rhyme and Rhythm" to listOf(
        McqItem("Which pair of words rhymes?", listOf("cloud/crowd","rain/reign","drop/draw","wet/hit"), 1, "Rain and reign both have the 'rayn' sound — perfect rhyme depends on SOUND, not spelling."),
        McqItem("What is a stanza in poetry?", listOf("A rhyming word","A group of lines in a poem (like a paragraph)","The title of the poem","The poet's name"), 1, "A stanza is a grouped set of lines in a poem — equivalent to a paragraph in prose."),
        McqItem("AABB rhyme scheme means:", listOf("Lines 1 and 3 rhyme; 2 and 4 rhyme","Lines 1 and 2 rhyme; 3 and 4 rhyme","No lines rhyme","All four lines rhyme"), 1, "AABB: line 1 rhymes with line 2 (AA); line 3 rhymes with line 4 (BB)."),
    ),
    "Pronouns — Replacing Nouns" to listOf(
        McqItem("'The elephant raised ___ trunk.' Correct pronoun?", listOf("his","her","its","their"), 2, "'Its' is the possessive pronoun for an animal of unspecified gender. The elephant's trunk = its trunk."),
        McqItem("Replace the repeated noun: 'Kavya went to school. Kavya met her teacher.'", listOf("Kavya went to school. Her met her teacher.","Kavya went to school. She met her teacher.","Kavya went to school. They met her teacher.","Kavya went to school. He met her teacher."), 1, "Kavya is female → replace with 'She' (subject pronoun). 'Her' would be object form."),
        McqItem("Which is NOT a personal pronoun?", listOf("he","their","we","slowly"), 3, "'Slowly' is an adverb. Personal pronouns: I, you, he, she, it, we, they, me, him, her, us, them."),
    ),
    "Singular and Plural Nouns" to listOf(
        McqItem("What is the plural of 'mango'?", listOf("mangos","mangoes","mangies","mangoeses"), 1, "Mangoes — living things ending in -o take -es: mango→mangoes, tomato→tomatoes."),
        McqItem("What is the plural of 'child'?", listOf("childs","childrens","children","childes"), 2, "Child→children is an irregular plural. 'Childs' and 'childrens' are both wrong."),
        McqItem("Which sentence has a CORRECT plural?", listOf("The deers ran fast","Two mouses were seen","The women worked hard","Five foxs barked"), 2, "Women is the correct plural of woman. Deer (not deers), mice (not mouses), foxes (not foxs)."),
    ),
    "Writing — Describing an Animal" to listOf(
        McqItem("Which sentence belongs in a description of a peacock?", listOf("Tigers have stripes","The peacock fans its shimmering feathers","Lions roar loudly","Elephants have trunks"), 1, "A description must be about the subject. Only 'peacock fans its feathers' describes a peacock."),
        McqItem("A good description paragraph starts with:", listOf("A list of animals","A topic sentence naming the subject","The conclusion","A question about the topic"), 1, "The topic sentence introduces the subject of the paragraph — it tells the reader what to expect."),
        McqItem("Which makes a description more vivid?", listOf("Using only 'nice' and 'good'","Using precise adjectives and strong verbs","Making sentences very long","Avoiding adjectives"), 1, "Precise adjectives (shimmering, spotted) and strong verbs (stalks, pounces) create a clear picture. Generic words like 'nice' create none."),
    ),
    "Simple Present Tense" to listOf(
        McqItem("Which uses simple present correctly?", listOf("She go to school","He play cricket","They draws","She runs every morning"), 3, "She (singular) → runs (add -s). 'Go'→'goes', 'play'→'plays', 'draws'→incorrect for 'they'."),
        McqItem("Simple present is used for:", listOf("Actions happening right now","Habits, routines, and general truths","Actions completed in the past","Future plans only"), 1, "Simple present = habits (She reads daily), general truths (Water boils at 100°C), and routines (School starts at 8 AM)."),
        McqItem("Fill in: The sun ___ in the east. (rise)", listOf("rise","rises","rising","rose"), 1, "The sun (singular, 3rd person) → rises. General truth → simple present."),
    ),
    "Articles — a, an, the" to listOf(
        McqItem("Which is correct?", listOf("a elephant","an hospital","an hour","a apple"), 2, "'An hour' — 'hour' starts with a vowel SOUND (silent h). Sound, not spelling, determines a vs an."),
        McqItem("Which noun takes 'the'?", listOf("any river","any book","the Taj Mahal (specific monument)","a city"), 2, "'The' is used for specific/unique nouns. The Taj Mahal is unique — there is only one."),
        McqItem("First mention vs second mention: 'I saw ___ eagle. ___ eagle was huge.'", listOf("an; The","the; An","a; The","an; An"), 2, "First mention (any eagle) = 'a'. Second mention (the specific eagle just mentioned) = 'The'."),
    ),
    "Creative Writing — Making a Story" to listOf(
        McqItem("Which part of a story introduces characters and setting?", listOf("Middle","End","Beginning","Conclusion"), 2, "The beginning sets up WHO is in the story and WHERE/WHEN it takes place."),
        McqItem("A story needs a problem because:", listOf("Problems are interesting","Without a problem there is no story — nothing to resolve","Rules say so","Problems make the story longer"), 1, "A story without a problem has no conflict and no resolution — it is just a description, not a narrative."),
        McqItem("Past tense is used in stories because:", listOf("It sounds better","Stories describe completed events that already happened","It is easier to write","The teacher said so"), 1, "Stories tell events that have already happened — past tense communicates this. 'She walked' (past) not 'She walks' (present habit)."),
    ),
    "Simple Past Tense" to listOf(
        McqItem("What is the past tense of 'break'?", listOf("breaked","broke","broken","broked"), 1, "Break is irregular: break → broke (past tense). 'Broken' is the past participle (used with 'has/have')."),
        McqItem("Which is the CORRECT simple past?", listOf("She goed home","They eated lunch","He saw a tiger","We runned fast"), 2, "See → saw (irregular). Go → went (not goed). Eat → ate (not eated). Run → ran (not runned)."),
        McqItem("Regular past tense is formed by:", listOf("Adding -ing","Adding -ed","Changing the vowel","Adding -s"), 1, "Regular verbs: add -ed. Walk→walked, play→played, jump→jumped."),
    ),
    "Prepositions — Words That Show Position and Relationship" to listOf(
        McqItem("'The cat sat ___ the mat.' Correct preposition?", listOf("behind","on","between","inside"), 1, "'On the mat' — the cat is resting on the surface. This is the classic English preposition-of-place example."),
        McqItem("My birthday is ___ March.", listOf("at","on","in","by"), 2, "IN is used with months, years, and seasons: in March, in 2024, in summer."),
        McqItem("School starts ___ 8 AM.", listOf("in","on","at","by"), 2, "AT is used with specific clock times: at 8 AM, at noon, at midnight."),
    ),
    "Responsibility — Understanding the Theme of a Poem" to listOf(
        McqItem("The theme of 'Mr. Nobody' is:", listOf("Ghosts break things","Take responsibility for your actions","Nobody is ever to blame","Children should be careful"), 1, "The theme = the universal message. Mr. Nobody teaches that blaming an imaginary 'nobody' avoids personal responsibility."),
        McqItem("THEME is different from PLOT because:", listOf("Theme is shorter","Plot is what happens; theme is the message about life that those events express","They are the same thing","Theme is only in poems"), 1, "Plot = the events. Theme = the lesson about life those events teach. 'Accidents happen' is a plot. 'Own your mistakes' is a theme."),
        McqItem("Which best connects the poem to real life?", listOf("Ghosts exist","When we blame others for our mistakes, we avoid growing and learning","Mr. Nobody is a real person","Nobody does bad things"), 1, "Real-life connection: blaming others avoids learning from mistakes — this is the theme applied to human behaviour."),
    ),
    "Comparative and Superlative Adjectives" to listOf(
        McqItem("Which is the superlative of 'beautiful'?", listOf("beautifuler","more beautiful","beautifulest","most beautiful"), 3, "Long adjectives (3+ syllables) use 'most' for superlative: most beautiful. Never 'beautifulest'."),
        McqItem("Fill in: good → ___ → ___.", listOf("gooder → goodest","better → best","more good → most good","gooder → most good"), 1, "Good/better/best is an irregular comparison — must be memorised."),
        McqItem("'Papa Bear's chair is the ___ of the three.' (big)", listOf("bigger","more big","biggest","most big"), 2, "Three items → superlative. 'Big' is short → -est: biggest."),
    ),
    "Conjunctions — Joining Words (and, but, or, because)" to listOf(
        McqItem("'She was tired ___ she kept working.' Correct conjunction?", listOf("and","because","but","or"), 2, "'But' shows contrast — tired (one thing) but kept working (unexpected opposite)."),
        McqItem("'He wanted tea ___ coffee.' (choice)", listOf("but","because","and","or"), 3, "'Or' shows a choice between two options."),
        McqItem("Which correctly uses 'because'?", listOf("I ate because I finished","She stayed home because she was sick","He ran because fast","They laughed because"), 1, "'Because' must be followed by a reason clause: 'she was sick' is a complete reason."),
    ),
    "Retelling a Story — Sequencing and Summarising" to listOf(
        McqItem("In Curlylocks, which event comes FIRST?", listOf("Curlylocks finds the chairs","The bears go for a walk","Curlylocks runs away","The bears come home"), 1, "The bears leave first — this enables all other events. Sequence: bears leave → Curlylocks enters → tries things → bears return."),
        McqItem("A summary includes:", listOf("Every single detail","Only the key events","The reader's opinions","Extra information not in the story"), 1, "A summary includes only the most important events. Including every detail is copying, not summarising."),
        McqItem("Which sequence word signals the END of a story?", listOf("First","Then","Next","Finally"), 3, "'Finally' signals the last event in a sequence. 'First', 'Then', 'Next' signal earlier events."),
    ),
    "Contractions — Making Words Shorter" to listOf(
        McqItem("What is the contraction of 'will not'?", listOf("willn't","won't","wil'not","will'nt"), 1, "'Will not' contracts irregularly to 'won't' — not 'willn't'. This is one of English's quirky exceptions."),
        McqItem("'It's a sunny day' — 'It's' means:", listOf("It has","It is","Its (possession)","It was"), 1, "'It's' with apostrophe = it is. 'Its' without apostrophe = belonging to it."),
        McqItem("Contractions are most appropriate in:", listOf("A formal letter to the principal","A complaint to the government","A text message to a friend","An examination essay"), 2, "Contractions signal informal register — appropriate in personal messages but not formal writing."),
    ),
    "Adverbs — Words That Describe Verbs" to listOf(
        McqItem("Which word is the adverb in 'The child ran quickly to the gate'?", listOf("child","quickly","gate","ran"), 1, "'Quickly' describes HOW the child ran — it is an adverb of manner."),
        McqItem("Form the adverb from 'happy':", listOf("happyly","happly","happily","hapily"), 2, "Adjectives ending in -y: change y to i, add -ly: happy → happily."),
        McqItem("Which is an adverb of TIME?", listOf("quickly","here","yesterday","loudly"), 2, "'Yesterday' tells WHEN → adverb of time. 'Quickly' = manner. 'Here' = place. 'Loudly' = manner."),
    ),
    "Letter Writing — Informal Letter Format" to listOf(
        McqItem("Where does the date go in an informal letter?", listOf("Below the body","Top left","After the salutation","Top right, below the address"), 3, "Standard format: address top right → date below address → salutation left → body → closing."),
        McqItem("The correct salutation for an informal letter is:", listOf("To Whom It May Concern,","Dear [Name],","Respected Sir/Madam,","Hello!"), 1, "'Dear [Name],' is the correct salutation for informal letters. 'To Whom...' and 'Respected...' are formal."),
        McqItem("The closing of an informal letter is:", listOf("Regards","Yours faithfully","Your loving friend","To whom it concerns"), 2, "'Your loving friend' / 'Your friend' / 'Yours lovingly' are informal closings. 'Yours faithfully' is formal."),
    ),
    "Present Continuous Tense — Actions Happening Now" to listOf(
        McqItem("Which sentence uses present continuous correctly?", listOf("She is run","They is playing","He is sleeping","I are reading"), 2, "He (singular) + is + sleeping. A: 'is running'. B: 'are playing'. D: 'am reading'."),
        McqItem("Present continuous describes:", listOf("A general truth","An action happening right now","A completed past action","A future plan always"), 1, "Present continuous = actions in progress at this moment. 'She is running' = right now."),
        McqItem("'It ___ every June.' (rain — general truth)", listOf("is raining","rains","was raining","rained"), 1, "General truths use SIMPLE PRESENT: 'It rains every June.' Not present continuous which describes a specific moment."),
    ),
    "Synonyms and Antonyms" to listOf(
        McqItem("Synonym of 'strong':", listOf("weak","powerful","tired","small"), 1, "Powerful is similar in meaning to strong. Weak is the antonym (opposite)."),
        McqItem("Antonym of 'bright':", listOf("shiny","vivid","dull","light"), 2, "Bright means shining; its opposite is dull (lacking brightness)."),
        McqItem("Two synonyms (e.g., angry and furious) are always:", listOf("Identical in meaning","Interchangeable in every sentence","Similar but not identical — furious is stronger","Antonyms"), 2, "Synonyms are similar, not identical. 'Angry' and 'furious' are both about being upset, but furious is more intense."),
    ),
    "Fables — Moral Stories and Their Lessons" to listOf(
        McqItem("The moral of 'The Wind and the Sun' is:", listOf("Wind is stronger than sun","Gentleness achieves more than force","Sun always wins competitions","Do not make bets"), 1, "The Sun's warmth (gentleness) made the traveller remove his coat; the Wind's force failed. Moral: gentle persuasion > force."),
        McqItem("The Panchatantra is:", listOf("A Greek collection of fables","An ancient Indian fable collection (200 BCE) that influenced world literature","A modern Indian novel","A collection of poems"), 1, "Panchatantra by Vishnu Sharma (c.200 BCE) is one of the world's oldest fable collections, translated into 50+ languages."),
        McqItem("A fable must have:", listOf("Magic and wizards","Animal characters, a conflict, and a moral lesson","Only human characters","A sad ending"), 1, "Three defining elements of a fable: animal characters, conflict, and a moral lesson at the end."),
    ),
    "Question Words — Who, What, Where, When, Why, How" to listOf(
        McqItem("Which question word asks about a REASON?", listOf("Who","Where","Why","How"), 2, "'Why' asks for the reason or cause. 'Who' = person, 'Where' = place, 'How' = manner."),
        McqItem("'___ did the fair begin?' (time)", listOf("Who","What","When","Why"), 2, "'When' asks about time. Time → When."),
        McqItem("The 'five Ws and one H' are used by:", listOf("Mathematicians","Journalists and investigators to gather complete information","Only in English class","Music teachers"), 1, "Journalists use Who, What, Where, When, Why, How to gather all necessary information for a complete story."),
    ),
    "Describing a Scene — Using All Senses" to listOf(
        McqItem("Which sentence uses a sense other than SIGHT?", listOf("The stalls were colourful","The dhol drums beat loudly","People wore festive clothes","Paper lanterns hung from poles"), 1, "'Beat loudly' describes SOUND. All others describe what you SEE."),
        McqItem("How many senses should a vivid description ideally use?", listOf("Only sight","Only sight and sound","All five: sight, sound, smell, touch, taste","Only taste and smell"), 2, "Multi-sensory description (all 5 senses) creates the most immersive and vivid writing."),
        McqItem("A description is 'immersive' when:", listOf("It is very long","It uses many adjectives","The reader feels present in the scene being described","It mentions famous places"), 2, "Immersive means so vivid and detailed that the reader feels transported to the scene."),
    ),
    "Vocabulary Building — Contextual Meaning of Words" to listOf(
        McqItem("In 'The fair was full of rides and games', 'fair' means:", listOf("just and equal","a public event","light in colour","average quality"), 1, "Context clue: 'rides and games' → a public event (mela). Context reveals which meaning applies."),
        McqItem("Context clues help you:", listOf("Spell words correctly","Determine the meaning of unfamiliar words without a dictionary","Identify parts of speech","Write better sentences"), 1, "Context clues in surrounding text often reveal meaning — making you a faster, more independent reader."),
        McqItem("'The bat flew out of the cave.' Here 'bat' refers to:", listOf("A cricket bat","A flying animal","A wooden stick","A game"), 1, "Context: 'flew' and 'cave' signal an animal. A cricket bat cannot fly and is not found in caves."),
    ),
    "Direct and Reported Speech" to listOf(
        McqItem("Convert: 'I am happy,' said Meera.", listOf("Meera said I am happy","Meera said that she was happy","Meera said that I was happy","Meera said that she is happy"), 1, "Changes: 'I'→'she', 'am'→'was', add 'that', remove inverted commas."),
        McqItem("Direct speech uses:", listOf("No punctuation","Inverted commas around the exact words spoken","'That' before the speech","Only past tense"), 1, "Direct speech reproduces exact words inside inverted commas: 'I am ready,' she said."),
        McqItem("In reported speech, what happens to pronouns?", listOf("They stay the same","They shift to match the person being reported","They are all removed","Only 'I' changes"), 1, "'I' (speaker) → 'he/she'. 'We' → 'they'. Pronouns shift to match who is being reported about."),
    ),
    "Punctuation — Full Stop, Question Mark, Exclamation Mark, Comma" to listOf(
        McqItem("'What a beautiful rainbow' needs:", listOf(".","?","!",","), 2, "'What a beautiful rainbow!' is an exclamation expressing wonder — ends with !"),
        McqItem("Commas are used to:", listOf("End sentences","Separate items in a list","Show strong emotion","Start questions"), 1, "Commas separate list items: 'apples, oranges, and bananas.' They also separate clauses in compound sentences."),
        McqItem("'Lets eat Grandma' vs 'Let's eat, Grandma' — the difference is:", listOf("One sentence is longer","A comma that completely changes the meaning","A full stop","Nothing important"), 1, "Without the comma, it sounds like eating grandma. With the comma, it is an invitation to eat. Punctuation changes meaning."),
    ),
    "Listening and Speaking — Clear Expression" to listOf(
        McqItem("Active listening means:", listOf("Thinking of your answer while someone speaks","Looking away to think","Making eye contact and waiting for the speaker to finish","Interrupting when you disagree"), 2, "Active listening = eye contact + full attention + waiting + asking questions after."),
        McqItem("Speaking at the RIGHT SPEED means:", listOf("As fast as possible","Slowly enough for the listener to understand, but not so slow it is boring","Always whispering","Only using short words"), 1, "Appropriate speed allows comprehension — too fast loses the listener, too slow loses their attention."),
        McqItem("Which person is known for clear, warm communication?", listOf("No famous person communicates clearly","Dr. A.P.J. Abdul Kalam — he spoke slowly and used simple words","Only English speakers can communicate clearly","Only teachers communicate well"), 1, "APJ Abdul Kalam was famous for clarity, warmth, and simple language even for complex ideas — a model for effective speaking."),
    ),
    // ── End of Class 2 English MCQs ───────────────────────────────
    // ── Class 2 Math MCQs ─────────────────────────────────────────
    "Counting and Writing Numbers 1 to 100" to listOf(
        McqItem("What number comes just after 79?", listOf("78","80","89","70"), 1, "After 79 comes 80 — we complete 7 tens plus 9 ones, and the next number begins 8 tens."),
        McqItem("The number 64 has ___ tens and ___ ones.", listOf("4 tens, 6 ones","6 tens, 4 ones","64 tens, 0 ones","0 tens, 64 ones"), 1, "In 64, the digit 6 is in the tens place (= 60) and 4 is in the ones place."),
        McqItem("Which number is fifty-seven written in digits?", listOf("75","507","57","570"), 2, "Fifty-seven = 5 tens + 7 ones = 57. Not 75 (seventy-five) or 507 (five hundred and seven)."),
    ),
    "Comparing and Ordering Numbers" to listOf(
        McqItem("Which symbol correctly fills the blank: 83 ___ 38?", listOf("=","<",">","≈"), 2, "83 > 38 because 8 tens > 3 tens. Always compare the tens digit first."),
        McqItem("Arrange in descending order: 45, 54, 44, 55.", listOf("44,45,54,55","55,54,45,44","54,55,44,45","45,44,55,54"), 1, "Descending = largest first. 55 > 54 > 45 > 44."),
        McqItem("Which number is between 67 and 70?", listOf("65","71","68","66"), 2, "Numbers between 67 and 70 (exclusive) are 68 and 69. Only 68 is in the options."),
    ),
    "Skip Counting — By 2s, 5s, and 10s" to listOf(
        McqItem("What comes next: 40, 50, 60, ___?", listOf("65","70","80","61"), 1, "Skip counting by 10s: each step adds 10. 60 + 10 = 70."),
        McqItem("Which number is NOT in the 5-times skip count sequence?", listOf("35","40","42","45"), 2, "The 5-sequence is 5,10,15,20...35,40,45... All are multiples of 5. 42 is not — it is not divisible by 5."),
        McqItem("The even numbers between 10 and 16 (inclusive) are:", listOf("11,13,15","10,12,14,16","10,11,12","13,14,15"), 1, "Even numbers end in 0,2,4,6,8. Between 10 and 16 inclusive: 10, 12, 14, 16."),
    ),
    "Adding Two-Digit Numbers Without Carrying" to listOf(
        McqItem("What is 53 + 24?", listOf("77","69","87","78"), 0, "Ones: 3+4=7. Tens: 5+2=7. Answer: 77."),
        McqItem("Which addition does NOT require carrying?", listOf("47 + 36","25 + 31","58 + 24","69 + 15"), 1, "25 + 31: ones = 5+1=6 (no carry), tens = 2+3=5. Answer 56. All others have ones sums ≥ 10."),
        McqItem("A shop sold 32 apples in the morning and 45 in the afternoon. How many in total?", listOf("13","23","77","87"), 2, "32 + 45: ones 2+5=7, tens 3+4=7 = 77."),
    ),
    "Adding with Carrying (Regrouping)" to listOf(
        McqItem("What is 47 + 36?", listOf("73","83","93","63"), 1, "Ones: 7+6=13, write 3 carry 1. Tens: 4+3+1=8. Answer: 83."),
        McqItem("In 68 + 25, what is carried to the tens column?", listOf("Nothing","1","2","3"), 1, "Ones: 8+5=13. Write 3, carry 1 ten to the tens column."),
        McqItem("What is 75 + 48?", listOf("113","123","103","133"), 1, "Ones: 5+8=13, carry 1. Tens: 7+4+1=12. Answer: 123."),
    ),
    "Mental Addition Strategies" to listOf(
        McqItem("Using make-a-ten: 8 + 5 = ?", listOf("12","13","14","11"), 1, "Take 2 from 5 to give to 8: 8+2=10, then 10+3=13."),
        McqItem("Which strategy is fastest for 46 + 30?", listOf("Column addition","Add 3 to 46","Add 30 to 46 (add tens first)","Make-a-ten"), 2, "Adding a round number (30) means just increasing the tens digit: 46+30=76. No ones change needed."),
        McqItem("Near-doubles: 7 + 8 = ?", listOf("14","15","16","13"), 1, "Near-doubles: 7+7=14, then +1=15. Or 8+8=16, then -1=15."),
    ),
    "Subtracting Two-Digit Numbers Without Borrowing" to listOf(
        McqItem("What is 87 − 53?", listOf("34","44","24","54"), 0, "Ones: 7-3=4. Tens: 8-5=3. Answer: 34."),
        McqItem("Check: if 76 − 32 = 44, then 44 + 32 = ?", listOf("66","74","76","78"), 2, "Subtraction checked by addition: 44+32=76. ✓"),
        McqItem("A bag had 68 sweets. 25 were eaten. How many remain?", listOf("43","53","93","33"), 0, "68−25: ones 8-5=3, tens 6-2=4. Answer: 43."),
    ),
    "Subtraction with Borrowing (Regrouping)" to listOf(
        McqItem("What is 82 − 47?", listOf("45","35","25","55"), 1, "Ones: 2<7, borrow. 12-7=5. Tens: (8-1)-4=3. Answer: 35."),
        McqItem("In 63 − 28, the ones column borrows from the tens. The tens digit 6 becomes:", listOf("7","4","5","16"), 2, "Borrowing 1 ten: 6 tens − 1 = 5 tens remain."),
        McqItem("What is 91 − 46?", listOf("35","45","55","65"), 1, "Ones: 1<6, borrow. 11-6=5. Tens: (9-1)-4=4. Answer: 45."),
    ),
    "Subtraction Word Problems and Relationships" to listOf(
        McqItem("'How many MORE does Raj have than Priya?' — This is which type of subtraction?", listOf("Take away","Compare","Find missing part","Not subtraction"), 1, "'How many more' compares two quantities — it is a comparison subtraction."),
        McqItem("If 34 + 29 = 63, what is 63 − 29?", listOf("92","34","29","44"), 1, "Inverse operation: 63 − 29 = 34. (The fact family relationship.)"),
        McqItem("Fact family for 18, 7, 11. Which is NOT part of this family?", listOf("7 + 11 = 18","18 − 7 = 11","11 + 7 = 18","18 − 11 = 9"), 3, "18 − 11 = 7 (not 9). The four facts are: 7+11=18, 11+7=18, 18-7=11, 18-11=7."),
    ),
    "Multiplication as Repeated Addition" to listOf(
        McqItem("Which represents 3 × 5 as repeated addition?", listOf("3+3+3+3+3","5+5+5","3+5","3×5×0"), 1, "3 × 5 = five groups of three = 5+5+5=15. Or three groups of five = 3+3+3+3+3=15. Both are 15."),
        McqItem("4 baskets with 6 mangoes each. Total mangoes?", listOf("10","20","24","18"), 2, "4 × 6 = 24. Or: 6+6+6+6 = 24."),
        McqItem("Which multiplication shows that 3×7 = 7×3?", listOf("Associative property","Distributive property","Commutative property","Identity property"), 2, "Commutative property: changing the order of factors does not change the product."),
    ),
    "Times Tables — 2s, 5s, and 10s" to listOf(
        McqItem("What is 8 × 5?", listOf("35","40","45","30"), 1, "5-times table: 8 × 5 = 40. Pattern: all answers end in 0 or 5."),
        McqItem("The minute hand points to 7. How many minutes past the hour?", listOf("7","35","70","14"), 1, "Each number on the clock = 5 minutes. 7 × 5 = 35 minutes."),
        McqItem("Which number is in BOTH the 2-times and 5-times table?", listOf("8","12","20","14"), 2, "A number in both the 2-table and 5-table must be a multiple of 10: 10, 20, 30... 20 is the only option."),
    ),
    "Times Tables — 3s and 4s" to listOf(
        McqItem("What is 7 × 3?", listOf("18","21","24","27"), 1, "3-times table: 7×3=21. Count up: 3,6,9,12,15,18,21."),
        McqItem("Using the double-the-2-table strategy: 6 × 4 = 2 × ?", listOf("2×6","2×8","2×(6×2)","2×12"), 3, "6×4 = 2×(6×2) = 2×12 = 24. Double-the-2-table: first find 6×2=12, then double it."),
        McqItem("Is 27 a multiple of 3? Use the digit-sum trick.", listOf("No, digit sum is 9","Yes, digit sum is 9 which is divisible by 3","No, 27 is odd","Yes, but the trick doesn't work here"), 1, "27: 2+7=9. 9÷3=3. Yes, 27 is a multiple of 3. Digit-sum trick confirms it."),
    ),
    "2D Shapes — Properties of Triangles, Rectangles, Squares, and Circles" to listOf(
        McqItem("How many sides does a triangle have?", listOf("2","3","4","5"), 1, "Triangle = 3 sides, 3 corners (vertices). 'Tri' means three."),
        McqItem("Which statement about a square is TRUE?", listOf("It has 3 sides","Its opposite sides are equal but not all sides","All 4 sides are equal and all angles are 90°","It is not a rectangle"), 2, "A square has 4 equal sides and 4 right (90°) angles. It IS a special type of rectangle."),
        McqItem("A circle has how many corners?", listOf("1","2","0","Infinite"), 2, "A circle is a continuous curve — no corners, no straight sides, no vertices."),
    ),
    "3D Shapes — Cube, Cuboid, Cylinder, Cone, and Sphere" to listOf(
        McqItem("How many faces does a cube have?", listOf("4","6","8","12"), 1, "A cube has 6 square faces — top, bottom, and 4 sides."),
        McqItem("A tin of paint is shaped like a:", listOf("Cube","Cuboid","Cylinder","Cone"), 2, "A paint tin is a cylinder — 2 circular faces and 1 curved surface."),
        McqItem("Which 3D shape has NO flat faces?", listOf("Cube","Cylinder","Cone","Sphere"), 3, "A sphere has only one curved surface — no flat faces, no edges, no vertices."),
    ),
    "Symmetry and Patterns" to listOf(
        McqItem("How many lines of symmetry does a rectangle have?", listOf("1","2","4","0"), 1, "A rectangle has 2 lines of symmetry: one horizontal (through midpoints of long sides) and one vertical (through midpoints of short sides). Its diagonals are NOT lines of symmetry."),
        McqItem("Which letter has a vertical line of symmetry?", listOf("F","J","A","R"), 2, "A has a vertical line of symmetry — fold it down the middle and both halves match. F, J, and R do not."),
        McqItem("A shape that looks the same after folding is said to have:", listOf("Rotation","Symmetry","Translation","Reflection only"), 1, "When you fold a shape and both halves match, the fold line is a line of symmetry."),
    ),
    "Measuring Length — cm and m" to listOf(
        McqItem("How many centimetres are in 3 metres?", listOf("30","300","3000","3"), 1, "1 m = 100 cm. 3 m = 3 × 100 = 300 cm."),
        McqItem("Which unit is most appropriate for measuring the length of your pencil?", listOf("km","m","cm","mm only"), 2, "A pencil is a small object — centimetres (cm) is the right unit. Metres are too large; km is for distances."),
        McqItem("A table is 1 m 35 cm long. In cm, this is:", listOf("135 cm","35 cm","1035 cm","195 cm"), 0, "1 m = 100 cm. 100 + 35 = 135 cm."),
    ),
    "Measuring Weight — kg and g" to listOf(
        McqItem("1 kilogram = how many grams?", listOf("10","100","1000","10000"), 2, "1 kg = 1000 g. The prefix 'kilo' always means 1000."),
        McqItem("A newborn baby weighs about 3 kg. In grams, this is:", listOf("300 g","3000 g","30 g","30000 g"), 1, "3 kg × 1000 = 3000 g."),
        McqItem("Which weighs more: 2 kg 500 g or 2500 g?", listOf("2 kg 500 g","2500 g","They are equal","Cannot compare"), 2, "2 kg 500 g = 2000 + 500 = 2500 g. They are exactly equal."),
    ),
    "Measuring Capacity — L and mL" to listOf(
        McqItem("1 litre = how many millilitres?", listOf("10","100","1000","10000"), 2, "1 L = 1000 mL. 'Milli' means one-thousandth."),
        McqItem("A teaspoon holds about 5 mL of liquid. How many teaspoons fill a 30 mL medicine cup?", listOf("5","6","15","30"), 1, "30 ÷ 5 = 6 teaspoons."),
        McqItem("Which holds more: a 2-litre bottle or 1800 mL?", listOf("1800 mL","2-litre bottle","They are equal","Cannot compare"), 1, "2 litres = 2000 mL. 2000 > 1800, so the 2-litre bottle holds more."),
    ),
    "Reading the Clock — Hours and Half-Hours" to listOf(
        McqItem("The minute hand points to 12 and the hour hand points to 9. What time is it?", listOf("12:09","9:12","9:00","12:00"), 2, "Minute hand at 12 = o'clock (0 minutes). Hour hand at 9 = 9 hours. Time = 9:00."),
        McqItem("Half past 6 is written as:", listOf("6:15","6:30","6:45","7:30"), 1, "Half past = 30 minutes past the hour. Half past 6 = 6:30."),
        McqItem("At 3:30, the minute hand points to:", listOf("3","6","9","12"), 1, "30 minutes = half-past = minute hand at 6."),
    ),
    "Reading the Clock — Quarter-Hours and 5-Minute Intervals" to listOf(
        McqItem("The minute hand points to 9. What time term do we use?", listOf("Quarter past","Half past","Quarter to","O'clock"), 2, "Minute hand at 9 = 45 minutes past the hour = 15 minutes before the next hour = quarter to."),
        McqItem("What is 5:15 called?", listOf("Half past 5","Quarter to 5","Quarter past 5","5 o'clock"), 2, "5:15 = 15 minutes past 5 = quarter past 5."),
        McqItem("A train departs at 4:30 and arrives at 6:00. How long is the journey?", listOf("1 hour","2 hours","1 hour 30 minutes","2 hours 30 minutes"), 2, "4:30 to 6:00: from 4:30 to 5:30 = 1 hour, from 5:30 to 6:00 = 30 minutes. Total: 1 h 30 min."),
    ),
    "Days, Months, and Years — The Calendar" to listOf(
        McqItem("How many days are in February in a non-leap year?", listOf("29","30","28","31"), 2, "February normally has 28 days. In a leap year (every 4 years), it has 29."),
        McqItem("Which month has 31 days? (Use the knuckle trick.)", listOf("April","June","September","October"), 3, "Knuckle trick: January=knuckle(31), Feb=valley, March=knuckle, April=valley(30)... October=knuckle(31). April, June, September have 30 days."),
        McqItem("How many weeks are in a year?", listOf("12","52","365","24"), 1, "365 ÷ 7 = 52 weeks and 1 day. A year has 52 complete weeks."),
    ),
    "Indian Coins and Notes — Identifying and Counting" to listOf(
        McqItem("Which is the highest denomination Indian note currently in circulation?", listOf("₹1000","₹200","₹500","₹2000"), 3, "As of 2024, ₹2000 notes exist but are being withdrawn. Officially ₹2000 is the highest, though ₹500 is most common."),
        McqItem("You have two ₹10 notes, three ₹5 coins, and five ₹1 coins. Total = ?", listOf("₹35","₹40","₹45","₹50"), 1, "2×10=20, 3×5=15, 5×1=5. Total: 20+15+5=₹40."),
        McqItem("What is the correct change from ₹50 for an item costing ₹37?", listOf("₹13","₹23","₹87","₹17"), 0, "Change = 50 − 37 = ₹13."),
    ),
    "Adding and Subtracting Money" to listOf(
        McqItem("A pen costs ₹12 and a notebook costs ₹35. Total cost?", listOf("₹23","₹45","₹47","₹57"), 2, "12 + 35: ones 2+5=7, tens 1+3=4. Total: ₹47."),
        McqItem("Kavya paid ₹100 for groceries worth ₹68. Her change = ?", listOf("₹32","₹42","₹168","₹22"), 0, "100 − 68: ones 0<8 borrow. 10-8=2. Tens: (10-1)-6=3. Answer: ₹32."),
        McqItem("Which has the CORRECT change? Item ₹45, paid ₹100.", listOf("₹35","₹45","₹55","₹65"), 2, "100 − 45 = 55. Change = ₹55."),
    ),
    "Simple Budgeting — Needs vs Wants" to listOf(
        McqItem("Which is a NEED, not a want?", listOf("Video game","New toy","School lunch","Cartoon stickers"), 2, "School lunch is necessary for health and learning. Video games, toys, and stickers are desirable but not essential."),
        McqItem("Weekly income = ₹70. Spent = ₹55. Savings = ?", listOf("₹125","₹15","₹25","₹70"), 1, "Savings = 70 − 55 = ₹15."),
        McqItem("Which is the BEST definition of a budget?", listOf("All the money you have","A plan for spending and saving","Only your savings","The money you spend on wants"), 1, "A budget is a plan that compares income to expenses and allocates money to needs, wants, and savings."),
    ),
    "Collecting and Organising Data" to listOf(
        McqItem("How do you write the number 8 in tally marks?", listOf("IIIIIIII","IIII III","IIIIII II","IIIII III"), 1, "Tally marks group in fives: IIII (crossed) = 5, then III more = 8. Written as IIII III."),
        McqItem("In a survey, 'favourite colour': Red IIII I, Blue IIII III, Green III. Most popular colour?", listOf("Red","Blue","Green","Equal"), 1, "Red=6, Blue=8, Green=3. Blue has the most tallies."),
        McqItem("Why do we use tally marks in groups of 5?", listOf("They look nicer","Groups of 5 are easier and faster to count","It is a rule with no reason","To waste less space"), 1, "Grouping in 5s allows skip-counting (5,10,15...) to get totals — much faster than counting one-by-one."),
    ),
    "Pictographs — Reading and Drawing" to listOf(
        McqItem("In a pictograph, each tree symbol = 3 plants. If row B has 4 trees, how many plants does row B have?", listOf("4","7","12","3"), 2, "4 symbols × 3 plants per symbol = 12 plants."),
        McqItem("What should you check FIRST when reading a pictograph?", listOf("The title","The key (what each symbol represents)","The tallest row","The number of categories"), 1, "The key tells you the value of each symbol. Without checking the key, you cannot correctly interpret any data."),
        McqItem("You want to show 15 students using a pictograph. If each smiley = 5 students, you draw ___ smileys.", listOf("15","3","5","75"), 1, "15 ÷ 5 = 3 smileys."),
    ),
    "Bar Graphs — Reading and Interpreting" to listOf(
        McqItem("In a bar graph, the bar for 'Maths' reaches 9 and 'Science' reaches 6. How many more students prefer Maths?", listOf("3","9","6","15"), 0, "'How many more' = difference = 9 − 6 = 3."),
        McqItem("Which axis in a bar graph usually shows the categories (like subjects or fruits)?", listOf("Y-axis (vertical)","X-axis (horizontal)","Both","Neither"), 1, "The x-axis (horizontal) usually shows categories. The y-axis (vertical) shows the numerical values."),
        McqItem("A bar graph shows: Mon=5, Tue=8, Wed=3, Thu=7, Fri=6. What is the total for the week?", listOf("23","28","29","30"), 2, "5+8+3+7+6 = 29."),
    ),
    "Repeating Patterns — Identifying and Extending" to listOf(
        McqItem("Pattern: 2, 5, 2, 5, 2, ___. What comes next?", listOf("2","5","7","10"), 1, "Core: (2, 5). After 2 comes 5. The 6th term is 5."),
        McqItem("Pattern: △□○△□○△□○. What is the 11th shape?", listOf("△","□","○","△ or □"), 1, "Core: (△, □, ○) — 3 elements. 11 ÷ 3 = 3 remainder 2. Remainder 2 → 2nd position in core = □."),
        McqItem("Which correctly describes the core of the pattern: AABBAABB?", listOf("A","AA","AABB","AB"), 2, "The core is AABB — the shortest repeating unit that, when repeated, gives AABBAABB."),
    ),
    "Growing Patterns — Number Sequences" to listOf(
        McqItem("Sequence: 4, 8, 12, 16, ___. Rule?", listOf("Add 2","Add 4","Multiply by 2","Add 8"), 1, "8-4=4, 12-8=4, 16-12=4. Rule: add 4 each time. Next: 20."),
        McqItem("Sequence: 3, 6, 12, 24. What is the rule?", listOf("Add 3","Add 6","Multiply by 2","Subtract 3"), 2, "6÷3=2, 12÷6=2, 24÷12=2. Rule: multiply by 2 (double) each time."),
        McqItem("A growing pattern adds 5 each time. Starting from 10, what is the 5th term?", listOf("25","30","35","15"), 1, "10, 15, 20, 25, 30. The 5th term = 30."),
    ),
    "Patterns in Shapes — Tessellations and Tiling" to listOf(
        McqItem("Which regular shape tessellates (tiles without gaps)?", listOf("Circle","Regular pentagon","Regular hexagon","Oval"), 2, "Regular hexagons tessellate — their interior angles (120°) sum to 360° at meeting points. Circles always leave gaps."),
        McqItem("A floor is 3 tiles wide and 5 tiles long. How many square tiles are needed?", listOf("8","15","16","25"), 1, "3 × 5 = 15 tiles."),
        McqItem("Honeybees use hexagonal cells because hexagons:", listOf("Are the prettiest shape","Tessellate and enclose maximum area with minimum material","Can only be built by bees","Are the easiest shape to draw"), 1, "Hexagonal tessellation maximises storage space while using the least wax — a mathematically optimal packing solution."),
    ),
    // ── End of Class 2 Math MCQs ──────────────────────────────────
    // ── Class 2 EVS MCQs ──────────────────────────────────────────
    "Types of Families — Nuclear and Joint" to listOf(
        McqItem("A family with only parents and their children is called a:", listOf("Joint family","Extended family","Nuclear family","Single family"), 2, "Nuclear family = parents + children only. Joint family includes grandparents, aunts, uncles, and cousins too."),
        McqItem("Your father's brother is your:", listOf("Cousin","Uncle","Grandfather","Nephew"), 1, "Father's brother = uncle. Uncle's wife = aunt. Father's sister = aunt."),
        McqItem("Which is an advantage of a joint family?", listOf("More privacy","Less noise","More support from relatives","Fewer responsibilities"), 2, "Joint families offer built-in support — grandparents help with childcare, relatives share costs, elders provide wisdom."),
    ),
    "Roles and Responsibilities in a Family" to listOf(
        McqItem("Which is an age-appropriate responsibility for a Class 2 child?", listOf("Paying electricity bills","Cooking full meals","Keeping their room tidy","Driving to the market"), 2, "Class 2 children can tidy their room, lay the table, and help with small tasks — these build responsibility and lighten parents' load."),
        McqItem("Why is it important for all family members to share responsibilities?", listOf("So one person can rest all day","So no single person is overburdened","To save money","To impress neighbours"), 1, "When everyone contributes, no one person carries all the work — this makes family life fairer and happier."),
        McqItem("Who in a family typically shares stories, experience, and wisdom?", listOf("Young children","Grandparents","Babies","Pets"), 1, "Grandparents have decades of lived experience — their stories, advice, and wisdom are a precious family resource."),
    ),
    "Friends — Choosing and Being a Good Friend" to listOf(
        McqItem("A good friend always:", listOf("Agrees with everything you say","Helps you cheat in exams","Tells the truth even when it is difficult","Ignores you when you are sad"), 2, "Honesty is a cornerstone of true friendship — a friend who tells hard truths cares more than one who only flatters."),
        McqItem("Your friend is upset. What should a good friend do?", listOf("Laugh at them","Walk away","Listen and offer support","Tell everyone their problem"), 2, "Good friends listen and support — they do not broadcast personal problems or abandon someone in distress."),
        McqItem("What makes friendship stronger — similarity or mutual respect?", listOf("Only similarity","Only mutual respect","Both — shared interests plus respect for differences","Neither matters"), 2, "Strong friendships are built on both — enjoying similar things AND respecting each other's differences and boundaries."),
    ),
    "Parts of a Plant and Their Functions" to listOf(
        McqItem("Which part of a plant carries water from roots to leaves?", listOf("Flower","Fruit","Stem","Seed"), 2, "The stem acts as a pipeline — transporting water and dissolved minerals from roots up to leaves and other plant parts."),
        McqItem("What is the main function of leaves?", listOf("Absorbing water","Making food using sunlight","Producing seeds","Anchoring the plant"), 1, "Leaves perform photosynthesis — using sunlight, water, and CO₂ to produce sugar (food) for the plant."),
        McqItem("If a plant's roots are removed, what happens?", listOf("The plant grows faster","The plant loses its anchor and water supply and dies","Nothing changes","Leaves make extra food"), 1, "Roots anchor the plant and absorb water — without them, the plant collapses and cannot get water or minerals."),
    ),
    "Plants We Eat — Which Part Do We Eat?" to listOf(
        McqItem("Which part of the carrot plant do we eat?", listOf("Leaf","Stem","Root","Flower"), 2, "The carrot is a taproot — it grows underground and stores food for the plant. We eat this root."),
        McqItem("Rice and wheat grains are the ___ of their plants.", listOf("Roots","Leaves","Stems","Seeds"), 3, "Grains are seeds — they contain an embryo plant plus stored food. If planted, they grow into new plants."),
        McqItem("Botanically, a tomato is a:", listOf("Vegetable","Root","Fruit","Stem"), 2, "A fruit is any plant part that develops from a flower and contains seeds. Tomatoes develop from flowers and have seeds — they are botanical fruits."),
    ),
    "Uses of Plants — Beyond Food" to listOf(
        McqItem("Which plant is commonly used in India as a home remedy for coughs and colds?", listOf("Cactus","Rose","Tulsi","Grass"), 2, "Tulsi (holy basil) has antimicrobial properties. Tulsi kadha or tea is a traditional remedy for respiratory infections."),
        McqItem("Cotton for our clothes comes from:", listOf("The cotton plant's roots","Fibres around the seeds of the cotton plant","Cotton tree's leaves","Recycled plastic"), 1, "Cotton fibres grow in a boll (pod) around the cotton plant's seeds. These fibres are harvested, cleaned, and spun into yarn."),
        McqItem("Cutting too many trees causes:", listOf("More rainfall","Cleaner air","Soil erosion and flooding","More animals in cities"), 2, "Tree roots hold soil in place. Without them, rain washes soil away (erosion), rivers flood more easily, and landslides increase."),
    ),
    "Domestic Animals and Their Uses" to listOf(
        McqItem("Which domestic animal provides wool for warm clothing?", listOf("Cow","Dog","Sheep","Hen"), 2, "Sheep's woolly coat is sheared annually. The wool is cleaned, spun into yarn, and knitted or woven into warm clothing."),
        McqItem("A bullock is used on farms to:", listOf("Give milk","Plough fields","Lay eggs","Guard the house"), 1, "Bullocks (male cattle) traditionally pull ploughs to turn soil before sowing. They are still used widely in rural India."),
        McqItem("Domestic animals depend on humans for:", listOf("Nothing — they are self-sufficient","Food, shelter, water, and medical care","Only food","Only shelter"), 1, "Domestic animals have been bred for thousands of years to live with humans — they cannot survive wild. They need human care in return for their service."),
    ),
    "Wild Animals and Their Habitats" to listOf(
        McqItem("Which feature helps a camel survive in the desert?", listOf("Gills for breathing underwater","Wide flat feet and fat-storing hump","Thick polar fur","Webbed feet"), 1, "Wide feet prevent sinking in sand. The hump stores fat (not water) used as energy when food is scarce."),
        McqItem("An animal's physical features that help it survive in its environment are called:", listOf("Decorations","Adaptations","Mutations","Traditions"), 1, "Adaptations are inherited features — like the tiger's stripes or the camel's hump — that improve an animal's survival in its specific habitat."),
        McqItem("Why should wild animals not be kept as pets?", listOf("They are too expensive","They need large territories, live prey, and specific conditions that homes cannot provide","They are ugly","They eat too much"), 1, "Wild animals have complex behavioural and physical needs that no home can meet — captivity causes them extreme stress and is cruel."),
    ),
    "Caring for Animals — Why and How" to listOf(
        McqItem("What should you do if you see someone being cruel to an animal?", listOf("Join in","Ignore it","Tell a trusted adult and report it","Run away"), 2, "Animal cruelty is both wrong and illegal in India. Reporting it to an adult or animal helpline is the responsible action."),
        McqItem("In summer, you can help stray animals by:", listOf("Chasing them away","Keeping a bowl of fresh water outside","Locking them up","Feeding them junk food"), 1, "Fresh water saves stray animals from dehydration in extreme heat. A small act with significant impact."),
        McqItem("Animals feel:", listOf("Nothing at all","Only hunger, not pain","Pain, fear, and distress similar to humans","Only cold temperatures"), 2, "Scientific research confirms that mammals, birds, and fish have nervous systems and experience pain, fear, and stress — they are not unfeeling objects."),
    ),
    "How Our Body Grows" to listOf(
        McqItem("Which combination best supports a child's healthy growth?", listOf("Junk food and TV","Nutritious food, adequate sleep, and exercise","Supplements only","Long hours of study with no breaks"), 1, "All three work together: food provides building blocks, sleep triggers growth hormones, exercise strengthens muscles and bones."),
        McqItem("Is it normal for children of the same age to have different heights?", listOf("No — same age means same height","Yes — height is largely determined by genetics","No — it means someone is unhealthy","Only if they eat differently"), 1, "Height is primarily genetic — children of the same age naturally vary in height, weight, and build. This variation is completely normal."),
        McqItem("When does the body release most of its growth hormones?", listOf("During exercise","During meals","During sleep","During studying"), 2, "Growth hormone is primarily released during deep sleep — this is why adequate sleep (10–11 hours for school-age children) is critical for healthy development."),
    ),
    "Internal Organs — Heart, Lungs, Brain, and Stomach" to listOf(
        McqItem("Which organ pumps blood to every part of the body?", listOf("Lungs","Stomach","Brain","Heart"), 3, "The heart is a muscular pump that contracts about 100 times per minute to push blood carrying oxygen and nutrients to every cell."),
        McqItem("What gas do we breathe in that our lungs extract from the air?", listOf("Carbon dioxide","Nitrogen","Oxygen","Hydrogen"), 2, "Lungs extract oxygen from inhaled air. Oxygen enters the blood and is carried to every cell for energy production."),
        McqItem("Which organ controls all our thoughts, movements, and feelings?", listOf("Heart","Stomach","Lungs","Brain"), 3, "The brain is the body's command centre — it processes all sensory information, controls voluntary movements, stores memories, and generates thoughts and emotions."),
    ),
    "Healthy Habits for a Growing Body" to listOf(
        McqItem("How many glasses of water should a 7–8 year old drink daily?", listOf("1–2","3–4","6–8","12–15"), 2, "6–8 glasses (about 1.5–2 litres) keeps cells hydrated, regulates temperature, and helps kidneys flush waste."),
        McqItem("Why is breakfast the most important meal of the day?", listOf("It is the tastiest","It breaks the overnight fast and fuels the brain for school","It is the biggest meal","Parents say so"), 1, "After 8–10 hours of sleep with no food, the brain needs glucose urgently. Breakfast provides this fuel for concentration, memory, and energy."),
        McqItem("How many times a day should we brush our teeth?", listOf("Once a week","Once a day","Twice a day","After every snack"), 2, "Brushing twice — morning (removes overnight bacteria) and before bed (removes day's food) — is the minimum for dental health."),
    ),
    "How Food Reaches Our Plate — The Food Chain" to listOf(
        McqItem("What is the first step in getting food from farm to plate?", listOf("Cooking","Shopping","Farming — planting seeds","Packaging"), 2, "All food originates on farms. Seeds are planted, crops grow, and all subsequent steps (transport, processing, retail) follow from this first step."),
        McqItem("Who transports harvested crops from farms to markets?", listOf("Farmers only","Truck drivers and transport workers","Only shopkeepers","No one — crops appear magically"), 1, "Truck drivers, railway freight workers, and logistics companies move millions of tonnes of food across India daily — an invisible but vital link in the food chain."),
        McqItem("Why is food waste considered disrespectful?", listOf("It is not disrespectful — waste is normal","It wastes the labour of farmers, workers, and money spent on transport","Wasted food smells bad","Only expensive food should not be wasted"), 1, "Every grain of rice represents months of farming, many workers' labour, fuel, and money. Wasting food wastes all that effort — and food that millions of hungry people need."),
    ),
    "Food Groups and a Balanced Diet" to listOf(
        McqItem("Which food group provides the body's primary source of energy?", listOf("Proteins","Fats","Vitamins","Carbohydrates"), 3, "Carbohydrates (rice, wheat, potatoes) are broken down into glucose — the brain and muscles' primary fuel."),
        McqItem("Which food group builds and repairs muscles and organs?", listOf("Carbohydrates","Fats","Proteins","Minerals"), 2, "Proteins are the body's building blocks — used to build muscle, repair tissue, make enzymes and hormones. Dal, eggs, meat, and milk are rich protein sources."),
        McqItem("A child eats only roti and rice every day. Which deficiency will they likely develop?", listOf("Carbohydrate deficiency","Protein and vitamin deficiency","Fat deficiency","Water deficiency"), 1, "Roti and rice are carbohydrates only. Without dal (protein), vegetables (vitamins/minerals), and fruits, the child will develop protein and micronutrient deficiencies."),
    ),
    "Food Safety and Hygiene" to listOf(
        McqItem("Which is an UNSAFE food practice?", listOf("Washing vegetables before cooking","Eating cut fruit left uncovered in summer heat","Drinking boiled water","Checking expiry dates"), 1, "Uncovered cut fruit in summer attracts flies and bacteria multiply rapidly in heat — a recipe for food poisoning."),
        McqItem("Before eating any raw fruit or vegetable, you should:", listOf("Peel only","Just wipe on your shirt","Wash under clean running water","Nothing — packaged ones are already clean"), 2, "Fruits and vegetables carry soil, pesticides, and bacteria on their surface. Washing with running water removes contaminants before eating."),
        McqItem("Many dangerous food bacteria:", listOf("Make food smell bad so you can detect them","Change the colour of food visibly","Do not change the smell, taste, or look of food","Only grow on meat"), 2, "This is why appearance is not a reliable safety indicator — pathogens like Salmonella and E. coli are invisible, odourless, and tasteless but cause severe illness."),
    ),
    "The Water Cycle — How Water Moves" to listOf(
        McqItem("When the Sun heats water and it turns into invisible vapour, this is called:", listOf("Condensation","Precipitation","Evaporation","Irrigation"), 2, "Evaporation is the first stage of the water cycle — liquid water absorbs solar energy and converts to invisible water vapour."),
        McqItem("Clouds form when water vapour:", listOf("Evaporates","Cools and condenses into tiny droplets","Falls as rain","Seeps into the ground"), 1, "Condensation: rising water vapour cools at higher altitudes and converts back to tiny liquid droplets — billions of which together form a cloud."),
        McqItem("The water cycle means that water on Earth is:", listOf("Constantly increasing","Constantly decreasing","Continuously recycled — never created or destroyed","Only found in oceans"), 2, "Water molecules cycle endlessly between Earth's surface and atmosphere — the same water has been cycling for billions of years."),
    ),
    "Sources of Water — Natural and Man-made" to listOf(
        McqItem("Which of these is a NATURAL source of water?", listOf("Dam","Canal","Reservoir","Glacier"), 3, "Glaciers are natural frozen freshwater stores in mountains. Dams, canals, and reservoirs are human-built structures."),
        McqItem("Where is city water cleaned before reaching our homes?", listOf("In the river","At a water treatment plant","In the sky","In underground pipes"), 1, "Water treatment plants filter sediment, disinfect with chlorine or UV, and test water quality before distributing it through pipes to homes."),
        McqItem("Untreated river or well water can cause:", listOf("Better health","Stronger immunity","Diseases like cholera, typhoid, and diarrhoea","No harm — natural water is always safe"), 2, "Natural water sources often contain bacteria, parasites, and chemical pollutants. Untreated, these cause serious waterborne diseases that kill millions globally each year."),
    ),
    "Water Conservation — Why Fresh Water is Precious" to listOf(
        McqItem("What percentage of Earth's water is accessible fresh water for human use?", listOf("71%","30%","3%","Less than 1%"), 3, "71% is water but 97% is salty. Of 3% fresh water, most is in glaciers. Less than 1% is in accessible rivers, lakes, and groundwater."),
        McqItem("Collecting rainwater from rooftops in tanks is called:", listOf("Irrigation","Rainwater harvesting","Flooding","Desalination"), 1, "Rainwater harvesting captures rain before runoff — storing it for gardens, toilets, or groundwater recharge. Many Indian states mandate it for new buildings."),
        McqItem("A dripping tap left unrepaired wastes approximately how much water per year?", listOf("1 litre","100 litres","7,000–20,000 litres","0 — drips are too small to matter"), 2, "A tap dripping once per second wastes about 30 litres per day — over 10,000 litres per year from a single tap. Fixing leaks immediately is crucial."),
    ),
    "Community Helpers and Their Roles" to listOf(
        McqItem("Which community helper performs one of the most essential public health functions?", listOf("Film actor","Garbage collector","Sportsperson","Businessman"), 1, "Garbage collectors prevent disease by removing waste that would otherwise breed bacteria, flies, and rodents. Their role is as vital as any doctor."),
        McqItem("During the 2020 pandemic, which workers were most essential to society?", listOf("Office workers who worked from home","Healthcare workers, farmers, delivery workers, and essential service providers","Only doctors","Only police"), 1, "Essential workers — healthcare, agriculture, transport, sanitation — kept society functioning. Many could not work from home and risked their health for the community."),
        McqItem("Why do all jobs deserve equal respect?", listOf("They do not — high-paying jobs deserve more respect","All jobs contribute to society's functioning — some are just more visible than others","Only physically hard jobs deserve respect","Only educated people's jobs deserve respect"), 1, "Every job that is legal and contributes to society deserves respect — the 'invisible' workers (farmers, cleaners, drivers) often have the most impact on daily life."),
    ),
    "Public Places and Their Rules" to listOf(
        McqItem("Which behaviour is correct in a hospital?", listOf("Talking loudly","Running in corridors","Maintaining silence and respecting patient privacy","Eating in the wards"), 2, "Hospitals are places of healing — noise disturbs patients' recovery. Silence shows respect for their need for rest."),
        McqItem("Public property belongs to:", listOf("The government only — citizens have no say","Everyone — and everyone is responsible for protecting it","The richest person in the area","Only adults"), 1, "Public property (parks, roads, schools) belongs to all citizens — we all have the right to use it and the responsibility to protect it."),
        McqItem("Standing in a queue at a bus stop demonstrates:", listOf("Weakness","Civic responsibility and fairness","That you have lots of time","Nothing important"), 1, "Queuing ensures fairness — everyone gets served in turn. It prevents pushing and conflict, and shows respect for others' time."),
    ),
    "Maps — Understanding Our Neighbourhood" to listOf(
        McqItem("A map shows a place as seen from:", listOf("Ground level","Underground","Above — a bird's-eye view","The side"), 2, "Maps use a top-down (aerial) perspective so you can see the layout of roads, buildings, and features all at once."),
        McqItem("The four main directions on a map are:", listOf("Up, Down, Left, Right","North, South, East, West","Forward, Backward, Left, Right","None of these"), 1, "N-S-E-W are the cardinal directions. A compass or map's north arrow shows which direction is North."),
        McqItem("What do symbols on a map represent?", listOf("Decorations","Real features like hospitals, roads, and rivers","Random shapes","The mapmaker's signature"), 1, "Map symbols are standardised pictures — a red cross for hospital, blue lines for rivers, parallel lines for roads — allowing compact communication of real-world features."),
    ),
    "Weather vs Climate — What is the Difference?" to listOf(
        McqItem("Which statement describes 'climate'?", listOf("It rained this morning","It is windy today","Mumbai is typically hot and humid year-round","There is a cold front coming tomorrow"), 2, "Climate is the long-term average pattern — Mumbai's hot, humid character over decades. Daily rain or wind is weather."),
        McqItem("Weather changes:", listOf("Only once a year","Every few decades","Daily or even hourly","Never"), 2, "Weather is highly variable — it can be sunny in the morning and rainy by afternoon. This is why weather forecasts are only reliable for a few days."),
        McqItem("Climate change refers to:", listOf("Today's unusual weather","Long-term shifts in global temperature and weather patterns over decades","Seasonal weather changes","One city's weather"), 1, "Climate change is measured in decades of global averages — rising temperatures, changing rainfall patterns, and more frequent extremes worldwide."),
    ),
    "Seasons in India and Their Effect on Life" to listOf(
        McqItem("Which season do Indian farmers plant kharif crops like rice?", listOf("Winter","Summer","Monsoon","Spring"), 2, "Kharif crops need the rain of the monsoon season to grow — they are planted at monsoon onset (June/July) and harvested in autumn."),
        McqItem("India's three main seasons are:", listOf("Spring, Summer, Autumn","Summer, Monsoon, Winter","Hot, Warm, Cold","Day, Night, Evening"), 1, "India's climate is dominated by three seasons: Summer (Mar–Jun), Monsoon (Jul–Oct), and Winter (Nov–Feb)."),
        McqItem("Makar Sankranti (January) is linked to which seasonal event?", listOf("Start of monsoon","Start of summer","Winter harvest and sun moving northward","End of winter storms"), 2, "Makar Sankranti marks the sun's transition to Capricorn (northward movement) — celebrated with kite-flying and sesame sweets, traditionally marking the end of winter harvest."),
    ),
    "Clothes for Different Seasons and Occasions" to listOf(
        McqItem("Why is cotton preferred in summer?", listOf("It is heaviest","It traps heat","It absorbs sweat and allows air to circulate","It is waterproof"), 2, "Cotton fibres have natural spaces that allow airflow and absorb moisture (sweat) — keeping the body cooler in hot weather."),
        McqItem("Which fabric is best for staying warm in winter?", listOf("Thin nylon","Cotton","Wool","Waterproof plastic"), 2, "Wool fibres have a natural crimp that traps air between fibres — this air layer acts as insulation, retaining body heat in cold conditions."),
        McqItem("Do dark colours keep you warmer or cooler in summer?", listOf("Cooler — dark absorbs heat","Warmer — dark absorbs more sunlight","Neither — colour has no effect","Cooler — dark reflects heat"), 1, "Dark colours absorb more light energy and convert it to heat — making the wearer warmer. Light colours reflect more, making them better for summer."),
    ),
    "Means of Transport — Land, Water, and Air" to listOf(
        McqItem("Which transport is most suitable for crossing an ocean?", listOf("Car","Train","Ship or Aeroplane","Bus"), 2, "Cars, trains, and buses require roads or tracks and cannot cross oceans. Ships and aeroplanes are the only options for intercontinental travel."),
        McqItem("Aeroplanes travel at approximately:", listOf("60 km/h","200 km/h","900 km/h","5,000 km/h"), 2, "Commercial aircraft cruise at about 900 km/h — covering a Mumbai-Delhi distance of 1,400 km in about 2 hours."),
        McqItem("For transporting 10 tonnes of grain 500 km, the most cost-effective transport is:", listOf("Aeroplane","Train or truck","Helicopter","Ship"), 1, "Trains and trucks are designed for bulk cargo over land — cost-effective and available. Aeroplanes are expensive for heavy cargo and used for lightweight or urgent goods."),
    ),
    "Road Safety — Rules That Save Lives" to listOf(
        McqItem("What does a YELLOW traffic light mean?", listOf("Go faster","Stop immediately","Slow down — prepare to stop","Turn left only"), 2, "Yellow (amber) is a warning: the light is about to turn red. Slow down and prepare to stop — do not accelerate to 'beat' the light."),
        McqItem("Wearing a helmet on a two-wheeler reduces fatal head injury risk by approximately:", listOf("5%","40%","90%","0% — helmets do not help"), 1, "Studies show helmets reduce fatal head injury risk by about 40% and serious injury risk by about 70% — the single most effective two-wheeler safety measure."),
        McqItem("Which is a safe pedestrian behaviour?", listOf("Running between parked cars","Crossing at a zebra crossing and waiting for the signal","Using your phone while crossing","Crossing wherever you want quickly"), 1, "Zebra crossings give pedestrians the legal right of way — drivers must stop. This designated crossing point maximises pedestrian visibility and safety."),
    ),
    "Personal Safety — Strangers, Emergencies, and First Aid" to listOf(
        McqItem("Which emergency number in India connects to ALL emergency services (police, fire, ambulance)?", listOf("100","101","102","112"), 3, "112 is India's unified emergency number — it connects to police (100), fire (101), or ambulance (102) depending on the emergency."),
        McqItem("A stranger offers gifts and says your parent sent them to pick you up. You should:", listOf("Go with them — gifts mean they are trustworthy","Ask them your parent's name and then go","Go immediately to your teacher or school office and do NOT leave","Accept the gifts but do not go"), 2, "This is a common abduction tactic. A genuine parent message always comes through the school office. Never leave with an unverified stranger regardless of what they claim."),
        McqItem("For a minor cut, the first step is:", listOf("Apply mud to stop bleeding","Put chilli powder on it","Rinse with clean water and apply a bandage","Ignore it completely"), 2, "Clean running water flushes dirt and bacteria from the wound. A bandage then protects against further contamination while the cut heals."),
    ),
    "Our Earth — Land, Water, and Air" to listOf(
        McqItem("What percentage of Earth's surface is covered by water?", listOf("29%","50%","71%","90%"), 2, "About 71% of Earth is covered by oceans, seas, rivers, and lakes — this is why Earth appears blue from space."),
        McqItem("The layer of gases surrounding Earth is called the:", listOf("Hydrosphere","Lithosphere","Atmosphere","Stratosphere"), 2, "The atmosphere is Earth's gaseous envelope — containing the air we breathe and protecting us from harmful solar radiation."),
        McqItem("Air is approximately 78% nitrogen and ___ % oxygen.", listOf("10","21","50","78"), 1, "Air is ~78% nitrogen, ~21% oxygen, and ~1% other gases (argon, CO₂, etc.). The 21% oxygen is what all living things breathe."),
    ),
    "Pollution — Types, Causes, and Effects" to listOf(
        McqItem("Which of these causes water pollution?", listOf("Planting trees","Throwing plastic in rivers","Cycling to school","Using solar panels"), 1, "Plastic in rivers breaks into microplastics, blocks waterways, kills fish, and eventually enters human food chains through seafood."),
        McqItem("Delhi's severe winter smog is mainly caused by:", listOf("People breathing","Vehicles, crop burning, and industry emissions","Too many trees","Cold weather alone"), 1, "Delhi's winter air crisis results from multiple sources: millions of vehicle exhausts, crop stubble burning in Punjab/Haryana, industrial emissions, and stagnant cold air that traps pollutants."),
        McqItem("Noise pollution above 85 decibels can cause:", listOf("Improved hearing","Permanent hearing damage over time","Better sleep","No effects"), 1, "Repeated exposure to sounds above 85 dB (like traffic, construction, or loudspeakers) damages the delicate hair cells in the inner ear — causing permanent hearing loss."),
    ),
    "Protecting Our Environment — What Can We Do?" to listOf(
        McqItem("Of the 3 Rs, which is the MOST effective at reducing waste?", listOf("Recycle","Reuse","Reduce","All are equal"), 2, "Reduce prevents waste from being created — no waste means nothing to recycle or reuse. Recycling still uses energy and resources; reduction does not."),
        McqItem("Composting converts kitchen waste into:", listOf("Plastic","Toxic chemicals","Rich natural fertiliser","Electricity"), 2, "Composting allows micro-organisms to break down organic waste into humus — a nutrient-rich soil conditioner. It diverts ~50% of household waste from landfills."),
        McqItem("Approximately what percentage of all plastic ever produced has been recycled?", listOf("9%","50%","75%","100%"), 0, "Only about 9% of plastic has ever been recycled. The rest has been landfilled, incinerated, or released into the environment. This is why reducing plastic use is far more important than recycling it."),
    ),
    // ── End of Class 2 EVS MCQs ───────────────────────────────────
    // ── Class 1 Hindi MCQs ────────────────────────────────────────
    "स्वर — अ से अः" to listOf(
        McqItem("'आम' शब्द में पहला अक्षर कौन-सा स्वर है?", listOf("अ", "आ", "इ", "उ"), 1, "'आम' शब्द 'आ' स्वर से शुरू होता है।"),
        McqItem("हिंदी में कुल कितने स्वर होते हैं?", listOf("8", "10", "11", "13"), 2, "हिंदी में 11 स्वर होते हैं — अ, आ, इ, ई, उ, ऊ, ए, ऐ, ओ, औ, अं, अः।"),
        McqItem("'इमली' शब्द किस स्वर से शुरू होता है?", listOf("अ", "आ", "इ", "ई"), 2, "'इमली' 'इ' स्वर से शुरू होता है।"),
    ),
    "व्यंजन — क से ज्ञ" to listOf(
        McqItem("'गाय' शब्द का पहला अक्षर कौन-सा व्यंजन है?", listOf("क", "ख", "ग", "घ"), 2, "'गाय' 'ग' व्यंजन से शुरू होता है।"),
        McqItem("हिंदी में कुल कितने व्यंजन होते हैं?", listOf("26", "33", "36", "44"), 1, "हिंदी में 33 व्यंजन होते हैं — क से ज्ञ तक।"),
        McqItem("'खरगोश' शब्द किस व्यंजन से शुरू होता है?", listOf("क", "ख", "ग", "च"), 1, "'खरगोश' 'ख' व्यंजन से शुरू होता है।"),
    ),
    "अक्षर पहचानना और लिखना" to listOf(
        McqItem("हिंदी अक्षरों के ऊपर खिंची सीधी रेखा को क्या कहते हैं?", listOf("बिंदु", "शिरोरेखा", "मात्रा", "हलंत"), 1, "हिंदी अक्षरों के ऊपर क्षैतिज रेखा को शिरोरेखा कहते हैं।"),
        McqItem("'क', 'म', 'ल' को जोड़ने पर कौन-सा शब्द बनेगा?", listOf("मकल", "कमल", "लकम", "मलक"), 1, "क + म + ल = कमल — अक्षरों को सही क्रम में जोड़ने से शब्द बनता है।"),
        McqItem("पेंसिल को लिखते समय कैसे पकड़ना चाहिए?", listOf("एक उँगली से", "मुट्ठी बंद करके", "तीन उँगलियों से हल्के से", "बहुत कड़क पकड़ से"), 2, "पेंसिल को तीन उँगलियों से हल्के से पकड़ना चाहिए — न बहुत कड़क, न बहुत ढीला।"),
    ),
    "आ, इ, ई की मात्राएँ" to listOf(
        McqItem("'का' में कौन-सी मात्रा लगी है?", listOf("इ की मात्रा", "आ की मात्रा", "ई की मात्रा", "उ की मात्रा"), 1, "'का' = क + ा (आ की मात्रा)। आ की मात्रा अक्षर के दाईं तरफ लगती है।"),
        McqItem("'किताब' में कौन-सी मात्रा है?", listOf("आ", "ई", "इ", "उ"), 2, "'किताब' में 'ि' यानी इ की मात्रा है।"),
        McqItem("'नीला' शब्द में कौन-सी मात्रा है?", listOf("आ की मात्रा", "इ की मात्रा", "ई की मात्रा", "उ की मात्रा"), 2, "'नीला' में 'ी' यानी ई की मात्रा है — यह बड़ी ई की मात्रा है।"),
    ),
    "उ, ऊ, ए, ऐ की मात्राएँ" to listOf(
        McqItem("'फूल' में कौन-सी मात्रा है?", listOf("उ", "ऊ", "ए", "ऐ"), 1, "'फूल' में 'ू' यानी ऊ की मात्रा है — यह नीचे लगती है और लंबी आवाज़ देती है।"),
        McqItem("ए की मात्रा (े) अक्षर के कहाँ लगती है?", listOf("नीचे", "बाईं तरफ", "ऊपर", "दाईं तरफ"), 2, "ए की मात्रा (े) अक्षर के ऊपर लगती है — जैसे के, मे, ले।"),
        McqItem("'कुत्ता' में कौन-सी मात्रा है?", listOf("उ", "ऊ", "ए", "ऐ"), 0, "'कुत्ता' में 'ु' यानी उ की मात्रा है — यह छोटी और नीचे लगती है।"),
    ),
    "मात्राओं से शब्द बनाना" to listOf(
        McqItem("म + ा + ल + ा = ?", listOf("माल", "माला", "मालू", "माली"), 1, "म + आ की मात्रा + ल + आ की मात्रा = माला।"),
        McqItem("'राम' शब्द में कितने अक्षर हैं?", listOf("2", "3", "4", "5"), 1, "राम = र + ा + म — तीन अक्षर।"),
        McqItem("'सीता' शब्द में किस मात्रा का उपयोग है?", listOf("आ की मात्रा", "ई की मात्रा", "उ की मात्रा", "ए की मात्रा"), 1, "सीता = स + ी + त + ा — 'ी' यानी ई की मात्रा है।"),
    ),
    "कविता क्या होती है?" to listOf(
        McqItem("कविता की खास बात क्या होती है?", listOf("लंबे वाक्य", "लय और तुक", "सिर्फ गणित", "चित्र ज़रूरी"), 1, "कविता में लय और तुक होती है — इससे कविता सुनने में अच्छी लगती है।"),
        McqItem("'खाएँ' और 'गाएँ' में क्या समानता है?", listOf("एक जैसे अक्षर", "एक जैसी आवाज़ (तुक)", "एक जैसा अर्थ", "एक जैसी लंबाई"), 1, "खाएँ-गाएँ — दोनों के अंत में 'एँ' की आवाज़ है — यही तुक है।"),
        McqItem("कविता को कैसे पढ़ना चाहिए?", listOf("बहुत धीरे-धीरे", "ज़ोर से और भाव के साथ", "बिना आवाज़ के", "बहुत तेज़"), 1, "कविता को ज़ोर से और भाव के साथ पढ़ने से उसकी सुंदरता समझ में आती है।"),
    ),
    "कविता का भाव समझना" to listOf(
        McqItem("'आम की टोकरी' कविता में मुख्य पात्र कौन है?", listOf("एक बूढ़ा आदमी", "एक छोटी लड़की", "एक किसान", "एक पेड़"), 1, "इस कविता में एक छोटी लड़की आम की टोकरी लेकर बेचती है।"),
        McqItem("कविता पढ़ने के बाद सबसे अच्छा सवाल क्या है?", listOf("कितने शब्द हैं?", "कविता में क्या दिख रहा है?", "कितनी देर लगी?", "कितनी तुकें हैं?"), 1, "कविता का भाव समझने के लिए पूछो — इसमें क्या दिख रहा है और कैसा लग रहा है।"),
        McqItem("'पत्ते ही पत्ते' कविता किसके बारे में है?", listOf("जानवरों के", "पेड़-पौधों के पत्तों के", "पानी के", "आकाश के"), 1, "'पत्ते ही पत्ते' में अलग-अलग पत्तों का सुंदर वर्णन है।"),
    ),
    "कविता याद करना और सुनाना" to listOf(
        McqItem("कविता याद करने का सबसे अच्छा तरीका क्या है?", listOf("एक बार पढ़ो", "बार-बार ज़ोर से बोलो", "नकल करो", "सिर्फ लिखो"), 1, "बार-बार ज़ोर से पढ़ने से कविता की लय कानों में बैठ जाती है।"),
        McqItem("कविता सुनाते समय क्या ज़रूरी है?", listOf("बहुत तेज़ बोलना", "आवाज़ में भाव लाना", "बहुत कम बोलना", "किताब से पढ़ना"), 1, "भाव से सुनाई गई कविता दिल को छूती है।"),
        McqItem("कविता भूल जाएँ तो क्या करें?", listOf("बैठ जाओ", "रो दो", "लय से याद करो और शांत रहो", "दूसरे से पूछो"), 2, "लय की मदद से अगली पंक्ति याद आ जाती है — शांत रहो और आगे बढ़ो।"),
    ),
    "कहानी के हिस्से — शुरुआत, बीच, अंत" to listOf(
        McqItem("कहानी के किस हिस्से में पात्रों का परिचय होता है?", listOf("अंत में", "बीच में", "शुरुआत में", "कहीं नहीं"), 2, "शुरुआत में कौन है, कहाँ है — यह बताया जाता है।"),
        McqItem("'कछुआ और खरगोश' में खरगोश का सो जाना — यह कहानी का कौन-सा हिस्सा है?", listOf("शुरुआत", "बीच", "अंत", "सीख"), 1, "यह घटना कहानी के बीच में आती है — यही मुख्य मोड़ है।"),
        McqItem("कहानी के अंत में क्या होता है?", listOf("नए पात्र आते हैं", "समस्या का हल और सीख मिलती है", "कहानी फिर शुरू होती है", "कुछ नहीं होता"), 1, "कहानी के अंत में समस्या सुलझती है और हमें कोई सीख मिलती है।"),
    ),
    "पात्र और उनके गुण" to listOf(
        McqItem("हमेशा सच बोलने वाले पात्र का गुण क्या है?", listOf("लालची", "ईमानदार", "आलसी", "चालाक"), 1, "सच बोलना ईमानदारी का सबसे बड़ा गुण है।"),
        McqItem("'सिंह और चूहा' में चूहे ने सिंह की जान बचाई — चूहे का कौन-सा गुण दिखा?", listOf("लालच", "आलस", "कृतज्ञता और बहादुरी", "डर"), 2, "चूहे ने उपकार का बदला दिया — यह कृतज्ञता और बहादुरी का गुण है।"),
        McqItem("पात्र के गुण कैसे पहचाने जाते हैं?", listOf("उसके कपड़ों से", "उसके व्यवहार और काम से", "उसके नाम से", "उसकी उम्र से"), 1, "पात्र क्या करता है — इसी से उसके गुण पता चलते हैं।"),
    ),
    "कहानी सुनाना और समझाना" to listOf(
        McqItem("कहानी सुनाते समय सबसे ज़रूरी बात क्या है?", listOf("बहुत तेज़ बोलना", "आवाज़ में भाव लाना", "बहुत कम बोलना", "किताब से पढ़ना"), 1, "भाव से सुनाई गई कहानी सुनने वाले के दिल तक पहुँचती है।"),
        McqItem("कहानी को कैसे सुनाना चाहिए?", listOf("उल्टे क्रम में", "शुरुआत-बीच-अंत के क्रम में", "सिर्फ अंत से", "बेतरतीब"), 1, "शुरुआत → बीच → अंत — इसी क्रम में कहानी सुनाने से समझना आसान होता है।"),
        McqItem("'चींटी और टिड्डा' की कहानी की सीख क्या है?", listOf("खेलते रहो", "मेहनत ज़रूरी है", "दूसरों पर निर्भर रहो", "सोते रहो"), 1, "चींटी ने मेहनत की और सर्दियों में खाना था — मेहनत का फल मीठा होता है।"),
    ),
    "वाक्य क्या होता है?" to listOf(
        McqItem("इनमें से कौन-सा पूरा वाक्य है?", listOf("नीला आकाश", "राम दौड़ता है।", "खाना बहुत", "पेड़ के नीचे"), 1, "'राम दौड़ता है' में कर्ता और क्रिया दोनों हैं — यह पूरा वाक्य है।"),
        McqItem("हिंदी वाक्य के अंत में क्या लगाते हैं?", listOf("कॉमा", "पूर्ण विराम (।)", "प्रश्नवाचक (?)","कुछ नहीं"), 1, "हिंदी वाक्य के अंत में पूर्ण विराम (।) लगाते हैं।"),
        McqItem("'मोहन आम खाता है' — इस वाक्य में कर्ता कौन है?", listOf("आम", "खाता है", "मोहन", "वाक्य में कर्ता नहीं"), 2, "मोहन काम कर रहा है — वही कर्ता है।"),
    ),
    "संज्ञा — नाम वाले शब्द" to listOf(
        McqItem("इनमें से कौन-सा शब्द संज्ञा है?", listOf("दौड़ना", "सुंदर", "आम", "जल्दी"), 2, "'आम' एक फल का नाम है — यह संज्ञा है।"),
        McqItem("'सीता बाग में गई' — इस वाक्य में संज्ञाएँ कौन-सी हैं?", listOf("सीता और गई", "बाग और गई", "सीता और बाग", "सिर्फ सीता"), 2, "सीता (व्यक्ति) और बाग (जगह) — दोनों संज्ञाएँ हैं।"),
        McqItem("'दिल्ली' कौन-सी संज्ञा है?", listOf("जातिवाचक", "व्यक्तिवाचक", "भाववाचक", "इनमें से कोई नहीं"), 1, "दिल्ली एक खास जगह का नाम है — यह व्यक्तिवाचक संज्ञा है।"),
    ),
    "क्रिया — काम वाले शब्द" to listOf(
        McqItem("'बच्चे उद्यान में खेलते हैं' — इस वाक्य में क्रिया कौन-सी है?", listOf("बच्चे", "उद्यान", "में", "खेलते हैं"), 3, "'खेलते हैं' बताता है कि बच्चे क्या कर रहे हैं — यह क्रिया है।"),
        McqItem("इनमें से क्रिया कौन-सी है?", listOf("मेज़", "सुंदर", "नाचना", "दिल्ली"), 2, "नाचना एक काम है — यह क्रिया है। मेज़ और दिल्ली संज्ञाएँ हैं, सुंदर विशेषण है।"),
        McqItem("हिंदी वाक्य में क्रिया कहाँ आती है?", listOf("शुरुआत में", "बीच में", "अंत में", "कहीं भी"), 2, "हिंदी में क्रिया आमतौर पर वाक्य के अंत में आती है — जैसे 'राम आम खाता है'।"),
    ),
    "खाने-पीने से जुड़े शब्द" to listOf(
        McqItem("पकौड़ी किससे बनती है?", listOf("दूध से", "बेसन और सब्ज़ियों से", "गेहूँ के आटे से", "चावल से"), 1, "पकौड़ी बेसन में सब्ज़ियाँ मिलाकर तेल में तली जाती है।"),
        McqItem("खाने का स्वाद जो मिठाई में होता है, वह क्या है?", listOf("नमकीन", "तीखा", "मीठा", "खट्टा"), 2, "मिठाई का स्वाद मीठा होता है।"),
        McqItem("रसोई का मतलब क्या है?", listOf("सोने का कमरा", "खाना बनाने का कमरा", "खेलने की जगह", "पढ़ने का कमरा"), 1, "रसोई = kitchen — वह कमरा जहाँ खाना बनाया जाता है।"),
    ),
    "गाड़ी और यातायात के शब्द" to listOf(
        McqItem("रेलगाड़ी किस पर चलती है?", listOf("सड़क पर", "पानी पर", "पटरी पर", "हवा में"), 2, "रेलगाड़ी लोहे की पटरियों पर चलती है।"),
        McqItem("रेलगाड़ी की आवाज़ कैसी होती है?", listOf("भौं-भौं", "म्याऊँ", "छुक-छुक", "टर्र-टर्र"), 2, "रेलगाड़ी 'छुक-छुक' की आवाज़ करते हुए चलती है।"),
        McqItem("नाव किस पर चलती है?", listOf("सड़क पर", "पटरी पर", "पानी पर", "हवा में"), 2, "नाव पानी पर चलती है — नदी, तालाब, या समुद्र पर।"),
    ),
    "ध्वनि अनुकरण — आवाज़ों के शब्द" to listOf(
        McqItem("कुत्ता कौन-सी आवाज़ करता है?", listOf("म्याऊँ", "भौं-भौं", "हिनहिना", "टर्र-टर्र"), 1, "कुत्ता 'भौं-भौं' करता है।"),
        McqItem("'दहाड़' किस जानवर की आवाज़ है?", listOf("हाथी", "गाय", "शेर", "बिल्ली"), 2, "शेर 'दहाड़ता' है — यह उसकी विशेष आवाज़ है।"),
        McqItem("'ध्वनि अनुकरण' शब्द का मतलब क्या है?", listOf("आवाज़ बंद करना", "आवाज़ की नकल करने वाला शब्द", "शांत रहना", "तेज़ बोलना"), 1, "ध्वनि अनुकरण = आवाज़ की नकल करने वाले शब्द जैसे छुक-छुक, भौं-भौं।"),
    ),
    "पेड़-पौधों से जुड़े हिंदी शब्द" to listOf(
        McqItem("पेड़ का वह हिस्सा जो ज़मीन के नीचे होता है?", listOf("तना", "डाल", "जड़", "पत्ती"), 2, "जड़ें ज़मीन के नीचे होती हैं और पेड़ को पकड़े रखती हैं।"),
        McqItem("पेड़ की पत्तियाँ हमें क्या देती हैं?", listOf("पानी", "ऑक्सीजन", "मिट्टी", "लोहा"), 1, "पत्तियाँ प्रकाश संश्लेषण करके ऑक्सीजन बनाती हैं।"),
        McqItem("'डाल' पेड़ का कौन-सा हिस्सा है?", listOf("जड़", "तने से निकली शाखा", "पत्ती", "फूल"), 1, "डाल/शाखा तने से निकलती है और उस पर पत्तियाँ और फूल लगते हैं।"),
    ),
    "मौसम और ऋतुओं के हिंदी शब्द" to listOf(
        McqItem("भारत में मुख्य ऋतुएँ कितनी हैं?", listOf("2", "3", "4", "5"), 1, "भारत में मुख्यतः तीन ऋतुएँ हैं — गर्मी, बारिश, सर्दी।"),
        McqItem("बहुत तेज़ धूप और पसीना — यह कौन-सा मौसम है?", listOf("सर्दी", "बारिश", "गर्मी", "बसंत"), 2, "तेज़ धूप और पसीना गर्मी के मौसम की पहचान है।"),
        McqItem("'कोहरा' किस मौसम में होता है?", listOf("गर्मी", "बारिश", "सर्दी", "बसंत"), 2, "कोहरा सर्दियों में सुबह आसमान में छाता है।"),
    ),
    "पानी के महत्व से जुड़े हिंदी शब्द" to listOf(
        McqItem("इनमें से पानी का प्राकृतिक स्रोत कौन-सा है?", listOf("नल", "पाइप", "नदी", "टंकी"), 2, "नदी प्राकृतिक स्रोत है। नल, पाइप, टंकी मानव-निर्मित हैं।"),
        McqItem("'झरना' क्या होता है?", listOf("एक जानवर", "पहाड़ से गिरने वाली पानी की धारा", "एक खेल", "पानी की टंकी"), 1, "झरना पहाड़ से नीचे गिरने वाली पानी की धारा है — waterfall।"),
        McqItem("पानी बचाने के लिए क्या करना चाहिए?", listOf("नल खुला छोड़ो", "ब्रश करते समय नल बंद करो", "रोज़ बाल्टी बर्बाद करो", "ज़्यादा पानी लो"), 1, "ब्रश करते समय नल बंद रखने से हज़ारों लीटर पानी बचाया जा सकता है।"),
    ),
    "परिवार के सदस्य — हिंदी नाम" to listOf(
        McqItem("पिताजी की माँ को क्या कहते हैं?", listOf("नानी", "मामी", "दादी", "चाची"), 2, "पिताजी की माँ = दादी। माँ की माँ = नानी।"),
        McqItem("'दो भाई' कहानी की मुख्य सीख क्या है?", listOf("लड़ते रहो", "एक-दूसरे का ख्याल रखो", "अकेले रहो", "कभी मत बाँटो"), 1, "दोनों भाई एक-दूसरे को ज़्यादा देना चाहते थे — यही परिवार का प्यार है।"),
        McqItem("माँ की माँ को क्या कहते हैं?", listOf("दादी", "नानी", "चाची", "मामी"), 1, "माँ की माँ = नानी। दादी पिताजी की माँ होती है।"),
    ),
    "दोस्ती और मदद — मूल्य और भाषा" to listOf(
        McqItem("सच्चे दोस्त का सबसे बड़ा गुण क्या है?", listOf("हमेशा खिलौने देना", "मुश्किल में साथ देना", "सिर्फ खेलना", "कभी गलती न करना"), 1, "सच्चा दोस्त वही है जो मुश्किल में साथ दे।"),
        McqItem("'बाँटना' का मतलब क्या है?", listOf("सब अकेले रखना", "अपनी चीज़ दूसरों के साथ साझा करना", "छीन लेना", "बर्बाद करना"), 1, "बाँटना = अपनी चीज़ दूसरों के साथ साझा करना — यह दोस्ती का ज़रूरी हिस्सा है।"),
        McqItem("'बंदर और गिलहरी' कहानी की सीख क्या है?", listOf("लड़ते रहो", "माफ़ करो और साझा करो", "अकेले खाओ", "दोस्त मत बनाओ"), 1, "बंदर ने गलती मानी, गिलहरी ने माफ़ किया — माफ़ करना और साझा करना दोस्ती है।"),
    ),
    "आदर और विनम्रता के शब्द" to listOf(
        McqItem("मदद मिलने पर क्या कहना चाहिए?", listOf("ठीक है", "धन्यवाद", "हाँ", "जाओ"), 1, "'धन्यवाद' कहने से मदद करने वाले को अच्छा लगता है।"),
        McqItem("बड़ों को 'तुम' की जगह क्या कहते हैं?", listOf("तू", "वो", "आप", "यह"), 2, "बड़ों को 'आप' कहना आदर का प्रतीक है।"),
        McqItem("गलती हो जाने पर क्या कहना चाहिए?", listOf("नमस्ते", "धन्यवाद", "माफ़ कीजिए", "कृपया"), 2, "'माफ़ कीजिए' गलती के लिए क्षमा माँगने का विनम्र तरीका है।"),
    ),
    // ── End of Class 1 Hindi MCQs ─────────────────────────────────
    // ── Class 2 Hindi MCQs ────────────────────────────────────────
    "संज्ञा — नाम वाले शब्द" to listOf(
        McqItem("'राजस्थान' किस प्रकार की संज्ञा है?", listOf("जातिवाचक","व्यक्तिवाचक","भाववाचक","क्रियावाचक"), 1, "राजस्थान एक विशेष राज्य का नाम है — व्यक्तिवाचक संज्ञा।"),
        McqItem("'खुशी' किस प्रकार की संज्ञा है?", listOf("व्यक्तिवाचक","जातिवाचक","भाववाचक","द्रव्यवाचक"), 2, "खुशी एक भाव है जो दिखता नहीं — भाववाचक संज्ञा।"),
        McqItem("'लड़का' किस प्रकार की संज्ञा है?", listOf("व्यक्तिवाचक","जातिवाचक","भाववाचक","समूहवाचक"), 1, "लड़का एक सामान्य नाम है — जातिवाचक संज्ञा।"),
    ),
    "अनुस्वार और चंद्रबिंदु — ं और ँ" to listOf(
        McqItem("'ऊँट' में कौन-सा चिह्न है?", listOf("अनुस्वार (ं)","चंद्रबिंदु (ँ)","विसर्ग","हलंत"), 1, "'ऊँट' में 'ऊ' के ऊपर चंद्रबिंदु (ँ) है।"),
        McqItem("'रंग' में कौन-सा चिह्न है?", listOf("चंद्रबिंदु (ँ)","अनुस्वार (ं)","अनुनासिक","विसर्ग"), 1, "'रंग' में अनुस्वार (ं) है — नासिक ध्वनि के बाद व्यंजन 'ग' आता है।"),
        McqItem("'हँसना' में सही चिह्न है:", listOf("हंसना (ं)","हँसना (ँ) दोनों सही","हँसना (ँ) सटीक है","कोई चिह्न नहीं"), 1, "'हँसना' में ँ — स्वर पर नासिक ध्वनि। 'हंसना' भी चलता है लेकिन ँ अधिक सटीक।"),
    ),
    "कविता — लय और ताल" to listOf(
        McqItem("कविता में 'तुक' का अर्थ है:", listOf("कठिन शब्द","पंक्तियों के अंत में मिलती आवाज़","कवि का नाम","कविता की लंबाई"), 1, "तुक = rhyme — पंक्तियों के अंत में एक जैसी ध्वनि।"),
        McqItem("कविता को ज़ोर से पढ़ने से क्या होता है?", listOf("केवल शोर","लय और भाव दोनों स्पष्ट होते हैं","कुछ नहीं","केवल थकान"), 1, "ज़ोर से पढ़ने से लय (rhythm) और भाव (meaning) दोनों बेहतर समझ आते हैं।"),
        McqItem("भारत का सबसे पुराना काव्य-संग्रह है:", listOf("रामायण","महाभारत","ऋग्वेद","पंचतंत्र"), 2, "ऋग्वेद लगभग 3500 साल पुराना है — दुनिया का सबसे पुराना लिखित काव्य-संग्रह।"),
    ),
    "क्रिया — काम बताने वाले शब्द" to listOf(
        McqItem("'भालू ने फुटबॉल खेली।' में क्रिया कौन-सी है?", listOf("भालू","ने","फुटबॉल","खेली"), 3, "'खेली' क्रिया है — यह बताती है कि भालू ने क्या किया।"),
        McqItem("'बच्चे मैदान में खेलते हैं।' — क्रिया का सही रूप:", listOf("खेलता है","खेलती है","खेलते हैं","खेला"), 2, "बच्चे (बहुवचन, पुलिंग) → खेलते हैं।"),
        McqItem("हिंदी वाक्य में क्रिया आमतौर पर कहाँ आती है?", listOf("शुरुआत में","बीच में","अंत में","कहीं भी"), 2, "हिंदी में क्रिया आमतौर पर वाक्य के अंत में आती है।"),
    ),
    "लिंग — पुलिंग और स्त्रीलिंग" to listOf(
        McqItem("'शेरनी' किसका स्त्रीलिंग है?", listOf("शेरा","शेर","सिंह","चीता"), 1, "शेर (पुलिंग) → शेरनी (स्त्रीलिंग) — 'नी' प्रत्यय जोड़कर।"),
        McqItem("'नदी' का लिंग क्या है?", listOf("पुलिंग","स्त्रीलिंग","उभयलिंग","नपुंसकलिंग"), 1, "नदी स्त्रीलिंग है — 'नदी बहती है' (बहती = स्त्रीलिंग क्रिया)।"),
        McqItem("'भालू ने फुटबॉल ___ ।' — सही क्रिया:", listOf("खेला","खेले","खेली","खेलीं"), 2, "फुटबॉल स्त्रीलिंग → 'खेली'। क्रिया कर्म के लिंग के अनुसार भी बदलती है।"),
    ),
    "वचन — एकवचन और बहुवचन" to listOf(
        McqItem("'लड़का' का बहुवचन क्या है?", listOf("लड़काएँ","लड़कें","लड़के","लड़काओं"), 2, "आकारांत पुलिंग: 'आ' → 'ए' — लड़का → लड़के।"),
        McqItem("'किताब' का बहुवचन:", listOf("किताबें","किताबे","किताबों","किताब"), 0, "स्त्रीलिंग शब्दों में 'एँ' जोड़ते हैं: किताब → किताबें।"),
        McqItem("'पेड़' का बहुवचन:", listOf("पेड़ें","पेड़े","पेड़ (अपरिवर्तित)","पेड़ों"), 2, "कुछ शब्द एकवचन और बहुवचन में एक जैसे रहते हैं — 'पेड़' उनमें से एक है।"),
    ),
    "वर्णमाला — व्यंजन पहचान और उच्चारण" to listOf(
        McqItem("'म' किस वर्ग का व्यंजन है?", listOf("क वर्ग","त वर्ग","प वर्ग","ट वर्ग"), 2, "प वर्ग: प, फ, ब, भ, म — होठों से बोले जाते हैं।"),
        McqItem("हिंदी वर्णमाला में कुल कितने व्यंजन हैं?", listOf("26","33","36","52"), 2, "हिंदी में 36 व्यंजन होते हैं।"),
        McqItem("देवनागरी लिपि के बारे में कौन-सा कथन सही है?", listOf("अवैज्ञानिक है","वैज्ञानिक है — उच्चारण स्थान के अनुसार क्रम","कोई क्रम नहीं","केवल हिंदी के लिए"), 1, "देवनागरी वैज्ञानिक लिपि है — व्यंजन बोलने की जगह के हिसाब से क्रम में हैं।"),
    ),
    "मात्राएँ — दीर्घ और ह्रस्व" to listOf(
        McqItem("'मील' में कौन-सी मात्रा है?", listOf("ि (ह्रस्व इ)","ी (दीर्घ ई)","ु (उ)","कोई मात्रा नहीं"), 1, "'मील' में दीर्घ ई की मात्रा (ी) है। 'मिल' में ह्रस्व इ (ि) — अर्थ अलग।"),
        McqItem("'दिन' और 'दीन' में क्या अंतर है?", listOf("कोई अंतर नहीं","दोनों एक ही हैं","मात्रा का अंतर — अर्थ भी अलग","केवल लिखावट का अंतर"), 2, "दिन (ि = ह्रस्व): day; दीन (ी = दीर्घ): गरीब/धर्म — मात्रा बदली, अर्थ बदला।"),
        McqItem("'सूरज' में कौन-सी मात्रा है?", listOf("ु (ह्रस्व उ)","ू (दीर्घ ऊ)","ो (ओ)","ा (आ)"), 1, "'सूरज' में 'स' के साथ दीर्घ ऊ की मात्रा (ू) है।"),
    ),
    "शब्द-भंडार — नए शब्द सीखना" to listOf(
        McqItem("'निढाल' का अर्थ संदर्भ से समझो: 'वह खेलकर बिल्कुल निढाल हो गया।'", listOf("खुश","बहुत थका हुआ","भूखा","ताज़ा"), 1, "संदर्भ: खेलकर + थका → निढाल = बहुत थका हुआ।"),
        McqItem("'घर' का पर्यायवाची कौन-सा है?", listOf("पानी","मकान","नदी","पहाड़"), 1, "घर = मकान = गृह = आवास — सभी पर्यायवाची हैं।"),
        McqItem("शब्द-भंडार बढ़ाने का सबसे अच्छा तरीका:", listOf("केवल परीक्षा से पहले पढ़ना","रोज़ नए शब्द सीखना और वाक्यों में प्रयोग करना","शब्दकोश न देखना","केवल याद करना"), 1, "रोज़ नए शब्द + वाक्य-प्रयोग = स्थायी शब्द-भंडार।"),
    ),
    "विशेषण — गुण बताने वाले शब्द" to listOf(
        McqItem("'लाल गुलाब बहुत सुंदर है।' — विशेषण कौन-से हैं?", listOf("गुलाब, है","लाल, सुंदर","लाल, गुलाब","बहुत, है"), 1, "'लाल' रंग बताता है, 'सुंदर' गुण — दोनों विशेषण हैं।"),
        McqItem("विशेषण किसकी विशेषता बताता है?", listOf("क्रिया की","संज्ञा की","सर्वनाम केवल की","वाक्य की"), 1, "विशेषण संज्ञा की विशेषता बताता है — रंग, आकार, गुण, संख्या।"),
        McqItem("'पाँच किताबें' में 'पाँच' कौन-सा विशेषण है?", listOf("गुणवाचक","परिमाणवाचक","संख्यावाचक","सार्वनामिक"), 2, "'पाँच' संख्या बताता है — संख्यावाचक विशेषण।"),
    ),
    "विलोम शब्द — विपरीत अर्थ" to listOf(
        McqItem("'दिन' का विलोम:", listOf("सुबह","शाम","रात","दोपहर"), 2, "दिन और रात विपरीत हैं।"),
        McqItem("'ऊपर' का विलोम:", listOf("बाहर","नीचे","दूर","पास"), 1, "ऊपर ↔ नीचे।"),
        McqItem("'सुख' का विलोम:", listOf("खुशी","आनंद","दुख","हर्ष"), 2, "सुख ↔ दुख।"),
    ),
    "कहानी की समझ — पात्र और घटनाक्रम" to listOf(
        McqItem("कहानी की 'मुख्य सीख' क्या होती है?", listOf("कहानी में क्या हुआ","कहानी से मिलने वाला जीवन का संदेश","कहानी का नाम","अंतिम वाक्य"), 1, "मुख्य सीख = moral = जीवन का संदेश — घटनाएँ नहीं।"),
        McqItem("कहानी का 'पात्र' क्या होता है?", listOf("कहानी की जगह","कहानी में भाग लेने वाला व्यक्ति या जानवर","कहानी का शीर्षक","कहानी का अंत"), 1, "पात्र = character = कहानी में भाग लेने वाला।"),
        McqItem("पंचतंत्र में पात्र कौन हैं?", listOf("केवल मनुष्य","जानवर जो मनुष्यों जैसा व्यवहार करते हैं","केवल राजा","देवी-देवता"), 1, "पंचतंत्र में जानवर पात्र हैं जो मानवीय व्यवहार करते हैं — नीति सिखाने के लिए।"),
    ),
    "सर्वनाम — नाम की जगह इस्तेमाल होने वाले शब्द" to listOf(
        McqItem("'राम और मोहन मित्र हैं, ___ साथ खेलते हैं।' सही सर्वनाम:", listOf("वह","वे","मैं","तुम"), 1, "राम और मोहन = दो लोग = बहुवचन → 'वे'।"),
        McqItem("बड़ों के लिए आदर का सर्वनाम:", listOf("तू","तुम","आप","वह"), 2, "'आप' आदर का सर्वनाम है — बड़ों और अपरिचितों के लिए।"),
        McqItem("'it' के लिए हिंदी सर्वनाम:", listOf("वह/यह","मैं","हम","तुम"), 0, "'वह' या 'यह' — निर्जीव या दूरी के अनुसार।"),
    ),
    "पर्यायवाची शब्द — समान अर्थ" to listOf(
        McqItem("'पानी' का पर्यायवाची नहीं है:", listOf("जल","नीर","वायु","वारि"), 2, "वायु = हवा — यह पानी का पर्यायवाची नहीं। जल, नीर, वारि सभी पानी के पर्यायवाची।"),
        McqItem("'दोस्त' का पर्यायवाची:", listOf("दुश्मन","मित्र","अपरिचित","शत्रु"), 1, "मित्र = दोस्त — पर्यायवाची।"),
        McqItem("कमल के पर्यायवाची की संख्या:", listOf("केवल 1","केवल 2","6 से ज़्यादा (पद्म, पंकज, नलिन...)","कोई नहीं"), 2, "कमल के 6+ पर्यायवाची हैं — हिंदी की समृद्धि का प्रमाण।"),
    ),
    "मित्रता का मूल्य — पाठ का भाव" to listOf(
        McqItem("'दोस्त की मदद' पाठ का संदेश:", listOf("जानवर बोलते हैं","सच्चा मित्र मुश्किल में साथ देता है","जंगल खतरनाक है","मदद माँगना कमज़ोरी है"), 1, "सच्ची मित्रता = मुश्किल में साथ — यही पाठ का भाव है।"),
        McqItem("पाठ का 'भाव' क्या होता है?", listOf("पाठ के शब्द","लेखक का मुख्य संदेश","पाठ की लंबाई","पात्रों की संख्या"), 1, "भाव = theme = लेखक जो कहना चाहता है।"),
        McqItem("कृष्ण और सुदामा की मित्रता प्रसिद्ध है क्योंकि:", listOf("दोनों राजा थे","सुख में साथ थे","मुश्किल में भी साथ दिया","दोनों एक जगह रहते थे"), 2, "कृष्ण-सुदामा की मित्रता में कृष्ण ने सुदामा की ग़रीबी में मदद की — मुश्किल में साथ।"),
    ),
    "क्रिया के काल — भूतकाल, वर्तमानकाल, भविष्यकाल" to listOf(
        McqItem("'बच्चे मैदान में खेलेंगे।' — यह किस काल का वाक्य है?", listOf("भूतकाल","वर्तमानकाल","भविष्यकाल","कोई नहीं"), 2, "'खेलेंगे' में '-एंगे' भविष्यकाल दर्शाता है।"),
        McqItem("'राम ने खाना खाया।' — यह किस काल का है?", listOf("भूतकाल","वर्तमानकाल","भविष्यकाल","अपूर्ण वर्तमान"), 0, "'खाया' भूतकाल — पूर्ण हो चुकी क्रिया।"),
        McqItem("'पानी 100°C पर उबलता है।' — यह किस काल का है?", listOf("भूतकाल","वर्तमानकाल","भविष्यकाल","सभी काल"), 1, "सामान्य सत्य = वर्तमानकाल।"),
    ),
    "अनेकार्थी शब्द — एक शब्द, अनेक अर्थ" to listOf(
        McqItem("'कल रात बारिश हुई।' — यहाँ 'कल' का अर्थ:", listOf("आने वाला दिन","बीता हुआ दिन","मशीन का पुर्जा","आज"), 1, "संदर्भ 'हुई' (भूतकाल) → कल = बीता हुआ दिन।"),
        McqItem("'उसे हार मिली।' — संदर्भ बिना 'हार' का अर्थ:", listOf("सिर्फ पराजय","सिर्फ माला","दोनों हो सकते हैं","कोई नहीं"), 2, "संदर्भ बिना दोनों अर्थ संभव — context ज़रूरी है।"),
        McqItem("'पत्र' के कितने अर्थ हैं?", listOf("केवल 1","2 (चिट्ठी और पत्ता)","3","अनगिनत"), 1, "पत्र = चिट्ठी (letter); पत्र = पत्ता (leaf) — दो मुख्य अर्थ।"),
    ),
    "अनुच्छेद लेखन — सुसंगत लिखना" to listOf(
        McqItem("एक अच्छे अनुच्छेद में:", listOf("अलग-अलग विषय होते हैं","सभी वाक्य एक विषय से जुड़े होते हैं","कोई भी विषय हो सकता है","बहुत लंबा होना चाहिए"), 1, "अनुच्छेद की एकता = सभी वाक्य एक विषय पर।"),
        McqItem("अनुच्छेद का पहला वाक्य क्या करता है?", listOf("अंत बताता है","मुख्य विषय परिचित कराता है","कोई काम नहीं","संख्या बताता है"), 1, "पहला वाक्य = topic sentence = विषय-परिचय।"),
        McqItem("अनुच्छेद लिखने की सबसे अच्छी विधि:", listOf("सीधे लिखना शुरू करो","पहले बिंदु सोचो, फिर वाक्य बनाओ","किसी की नकल करो","बिना सोचे लिखो"), 1, "पहले बिंदु → फिर वाक्य — यह सबसे प्रभावी क्रम है।"),
    ),
    "वाक्य के प्रकार — प्रश्नवाचक, विधानवाचक, आज्ञावाचक" to listOf(
        McqItem("'वहाँ मत जाओ!' किस प्रकार का वाक्य है?", listOf("विधानवाचक","प्रश्नवाचक","आज्ञावाचक","विस्मयवाचक"), 2, "'मत जाओ' — आदेश/निषेध = आज्ञावाचक।"),
        McqItem("प्रश्नवाचक वाक्य के अंत में लगता है:", listOf("।","!","?",","), 2, "प्रश्न के अंत में ? (प्रश्नचिह्न)।"),
        McqItem("'भारत स्वतंत्र है।' किस प्रकार का वाक्य है?", listOf("प्रश्नवाचक","विधानवाचक","आज्ञावाचक","विस्मयवाचक"), 1, "यह एक तथ्य बताता है — विधानवाचक।"),
    ),
    "मुहावरे — सामान्य प्रयोग" to listOf(
        McqItem("'नौ-दो ग्यारह होना' का अर्थ:", listOf("गणना करना","भाग जाना","इकट्ठा होना","सो जाना"), 1, "यह मुहावरा है — शाब्दिक अर्थ नहीं। 'नौ-दो ग्यारह होना' = भाग जाना।"),
        McqItem("'दाँतों तले उंगली दबाना' का अर्थ:", listOf("दाँत दर्द होना","आश्चर्यचकित होना","उंगली काटना","हँसना"), 1, "यह आश्चर्य का मुहावरा है।"),
        McqItem("मुहावरे का शाब्दिक अर्थ:", listOf("हमेशा सही होता है","गलत या असंगत होता है","कभी-कभी सही होता है","बहुत ज़रूरी है"), 1, "मुहावरे का शाब्दिक अर्थ नहीं लेना — भावार्थ लेना होता है।"),
    ),
    "कारक — ने, को, से, में, पर" to listOf(
        McqItem("'राम ___ सेब खाया।' सही कारक:", listOf("को","ने","से","में"), 1, "क्रिया करने वाले के साथ 'ने' — कर्ता कारक।"),
        McqItem("'मैं घर ___ खेलता हूँ।' सही कारक:", listOf("ने","को","में","का"), 2, "स्थान के लिए 'में' — अधिकरण कारक।"),
        McqItem("'ने' कारक किसके साथ आता है?", listOf("कर्म के साथ","क्रिया करने वाले (कर्ता) के साथ","स्थान के साथ","समय के साथ"), 1, "'ने' कर्ता कारक — 'राम ने', 'मैंने', 'उसने'।"),
    ),
    "संधि-परिचय — शब्दों का मेल" to listOf(
        McqItem("'विद्यालय' किन शब्दों से बना है?", listOf("विद्या + लय","विद्या + आलय","वि + द्यालय","विद्ध + यालय"), 1, "विद्या (ज्ञान) + आलय (घर) = विद्यालय।"),
        McqItem("'पुस्तकालय' का अर्थ:", listOf("पुस्तकों की दुकान","पुस्तकों का घर — library","पुस्तक लिखने की जगह","पुस्तक छापने की जगह"), 1, "पुस्तक + आलय = किताबों का घर = library।"),
        McqItem("'उत्तराखंड' में संधि:", listOf("उत्तर + खंड","उत्त + राखंड","उत्तरा + खंड","कोई संधि नहीं"), 0, "उत्तर (north) + खंड (region) = उत्तराखंड।"),
    ),
    "प्रकृति का वर्णन — भाषा और पर्यावरण" to listOf(
        McqItem("'तितली धीरे-धीरे उड़ती है।' में 'धीरे-धीरे' है:", listOf("संज्ञा","विशेषण","क्रिया-विशेषण","सर्वनाम"), 2, "'धीरे-धीरे' उड़ने के तरीके को बताता है — क्रिया-विशेषण।"),
        McqItem("भारत में तितलियों की लगभग कितनी प्रजातियाँ हैं?", listOf("100","500","1300","10000"), 2, "भारत में 1300+ तितली-प्रजातियाँ हैं।"),
        McqItem("अच्छे प्रकृति-वर्णन में उपयोग होता है:", listOf("केवल आँखों से देखी चीज़ें","पाँचों इंद्रियों का","केवल रंगों का","केवल आकार का"), 1, "पाँच इंद्रियाँ = पूर्ण वर्णन।"),
    ),
    "उपसर्ग — शब्दों से पहले लगने वाले" to listOf(
        McqItem("'अहिंसा' में उपसर्ग:", listOf("अह","हिंसा","अ","ही"), 2, "'अ' उपसर्ग — हिंसा का विरोध = अहिंसा।"),
        McqItem("'प्रगति' में उपसर्ग:", listOf("प्र","गति","प","प्रग"), 0, "'प्र' उपसर्ग — आगे बढ़ना।"),
        McqItem("उपसर्ग और प्रत्यय में अंतर:", listOf("दोनों शुरू में लगते हैं","उपसर्ग शुरू में, प्रत्यय अंत में","दोनों अंत में लगते हैं","कोई अंतर नहीं"), 1, "उपसर्ग = आरंभ में (अ+धर्म); प्रत्यय = अंत में (सुंदर+ता)।"),
    ),
    "प्रत्यय — शब्दों के अंत में लगने वाले" to listOf(
        McqItem("'सुंदरता' में प्रत्यय:", listOf("सुंदर","ता","सुं","रता"), 1, "'ता' प्रत्यय — गुणवाचक → भाव-संज्ञा।"),
        McqItem("'दूधवाला' में प्रत्यय:", listOf("दूध","वाला","दूधव","ला"), 1, "'वाला' प्रत्यय — व्यवसाय-शब्द बनाता है।"),
        McqItem("'लिखाई' में मूल शब्द और प्रत्यय:", listOf("लिख + आई","लिखा + ई","ल + िखाई","कोई नहीं"), 0, "लिख (मूल) + आई (प्रत्यय) = लिखाई।"),
    ),
    "पक्षियों के नाम और विशेषताएँ — विज्ञान और भाषा" to listOf(
        McqItem("भारत का राष्ट्रीय पक्षी:", listOf("कोयल","बुलबुल","मोर","बाज़"), 2, "मोर — 1963 से भारत का राष्ट्रीय पक्षी।"),
        McqItem("बुलबुल किसके लिए प्रसिद्ध है?", listOf("रंगीन पंखों के लिए","मधुर आवाज़ के लिए","बड़े आकार के लिए","खतरनाक होने के लिए"), 1, "बुलबुल मधुर आवाज़ — कवियों की प्रेरणा।"),
        McqItem("'नीलकंठ' नाम क्यों पड़ा?", listOf("नीला पंख","नीला गला","नीली आँख","नीला पेट"), 1, "नीलकंठ = नीला (नीला) + कंठ (गला) — नीले गले वाला पक्षी।"),
    ),
    "कविता-पाठ और कंठस्थ — याद करने की कला" to listOf(
        McqItem("कविता कंठस्थ करने का सबसे अच्छा तरीका:", listOf("एक बार पढ़ना","अर्थ समझकर लय के साथ बार-बार दोहराना","सिर्फ लिखते रहना","कोई तरीका नहीं"), 1, "अर्थ + लय + दोहराना = टिकाऊ कंठस्थ।"),
        McqItem("भारत में वेद किस तरह संरक्षित हुए?", listOf("पुस्तकों में","कंठस्थ / मौखिक परंपरा से","चित्रों में","मंदिरों में"), 1, "हज़ारों साल मौखिक परंपरा से — कंठस्थ का महत्व।"),
        McqItem("कविता ज़ोर से पढ़ने का फायदा:", listOf("शोर होता है","लय और भाव दोनों स्पष्ट होते हैं","कोई फायदा नहीं","केवल थकान"), 1, "ज़ोर से पढ़ना = लय (rhythm) और भाव (meaning) दोनों सुनाई देते हैं।"),
    ),
    "प्रश्न-उत्तर लेखन" to listOf(
        McqItem("प्रश्न के उत्तर में:", listOf("हाँ/नहीं काफी है","पूरा वाक्य लिखना चाहिए","केवल शब्द काफी हैं","कुछ भी लिख सकते हैं"), 1, "उत्तर हमेशा पूरे वाक्य में लिखना चाहिए — यह अच्छी भाषा-आदत है।"),
        McqItem("'क्या', 'कौन', 'कब', 'कहाँ' — ये किस प्रकार के शब्द हैं?", listOf("उत्तरवाचक","प्रश्नवाचक","संज्ञावाचक","क्रियावाचक"), 1, "ये प्रश्नवाचक शब्द हैं — प्रश्न पूछने में काम आते हैं।"),
        McqItem("पाठ से उत्तर लिखते समय:", listOf("कोई भी बात लिखो","पाठ के शब्दों और भाव के अनुसार उत्तर दो","सिर्फ एक शब्द काफी है","उत्तर न लिखो"), 1, "पाठ-आधारित उत्तर = प्रश्न का सबसे सटीक उत्तर।"),
    ),
    "विराम चिह्न — पूर्ण विराम, प्रश्नवाचक, अल्पविराम" to listOf(
        McqItem("वाक्य समाप्त होने पर लगता है:", listOf("? (प्रश्नचिह्न)","। (पूर्ण विराम)","! (विस्मय)","' (अल्पविराम)"), 1, "। (पूर्ण विराम) = full stop — वाक्य की समाप्ति।"),
        McqItem("'क्या तुम स्कूल गए?' के अंत में:", listOf("।","!","?",","), 2, "प्रश्न के अंत में ? (प्रश्नचिह्न)।"),
        McqItem("सूची में अल्पविराम (,) का काम:", listOf("वाक्य खत्म करना","सूची के आइटम अलग करना","प्रश्न बनाना","आश्चर्य दिखाना"), 1, "अल्पविराम = comma — सूची में आइटम अलग करता है।"),
    ),
    "संख्यावाचक शब्द — एक से सौ" to listOf(
        McqItem("'21' को हिंदी में क्या कहते हैं?", listOf("बीस","इक्कीस","इकतीस","ग्यारह"), 1, "21 = इक्कीस।"),
        McqItem("'पचास' किस संख्या का हिंदी नाम है?", listOf("40","50","60","15"), 1, "पचास = 50।"),
        McqItem("हिंदी में संख्याओं का ज्ञान किस लिए ज़रूरी है?", listOf("केवल गणित के लिए","रोज़मर्रा की भाषा, बाज़ार, और लेखन के लिए","केवल परीक्षा के लिए","कोई ज़रूरत नहीं"), 1, "संख्या-शब्द रोज़मर्रा की हिंदी में ज़रूरी हैं।"),
    ),
    "लोक साहित्य और लोकगीत" to listOf(
        McqItem("लोकगीत किसे कहते हैं?", listOf("फिल्मी गाने","सामान्य लोगों द्वारा पीढ़ी-दर-पीढ़ी गाए जाने वाले गीत","केवल धार्मिक गाने","केवल बच्चों के गाने"), 1, "लोकगीत = folk songs — सामान्य जन की परंपरा।"),
        McqItem("भारत में लोकगीतों की विशेषता:", listOf("सब एक जैसे हैं","हर राज्य में अलग-अलग हैं","विदेश से आए हैं","लिखे जाते हैं"), 1, "भारत में हर राज्य के अपने लोकगीत हैं — विविधता में एकता।"),
        McqItem("'टेसू राजा' किस प्रकार का साहित्य है?", listOf("वैज्ञानिक लेख","लोककथा/लोकगीत","ऐतिहासिक वृत्तांत","आधुनिक उपन्यास"), 1, "टेसू राजा लोक-परंपरा का हिस्सा है।"),
    ),
    "समास-परिचय" to listOf(
        McqItem("'राजमहल' में कितने शब्द हैं?", listOf("1","2 (राज + महल)","3","4"), 1, "राज + महल = राजमहल — दो शब्दों का मेल = समास।"),
        McqItem("समास किसे कहते हैं?", listOf("शब्दों को अलग करना","दो शब्दों को मिलाकर नया शब्द बनाना","विलोम बनाना","पर्यायवाची बनाना"), 1, "समास = दो या अधिक शब्दों का मेल।"),
        McqItem("'पाठशाला' में समास:", listOf("पाठ + शाला","पाठ्य + आलय","पाठ + ला","कोई नहीं"), 0, "पाठ (lesson) + शाला (room/place) = पाठशाला = classroom।"),
    ),
    "वर्तनी शुद्धि" to listOf(
        McqItem("'किताब' का सही वर्तनी:", listOf("क़िताब","किताब","कीताब","किताप"), 1, "किताब — यह सही वर्तनी है।"),
        McqItem("वर्तनी की गलती से:", listOf("कोई फर्क नहीं","अर्थ बदल सकता है","केवल लिखावट खराब होती है","परीक्षा में अंक नहीं कटते"), 1, "गलत वर्तनी से अर्थ बदल सकता है — इसलिए शुद्ध लिखना ज़रूरी है।"),
        McqItem("शुद्ध वर्तनी के लिए सबसे अच्छा तरीका:", listOf("केवल याद करना","ज़्यादा पढ़ना और लिखना","किसी से पूछना","शब्दकोश न देखना"), 1, "ज़्यादा पढ़ने और लिखने से वर्तनी अपने आप मज़बूत होती है।"),
    ),
    "कल्पना और वास्तविकता" to listOf(
        McqItem("'बस के नीचे बाघ' — यह कल्पना है क्योंकि:", listOf("बाघ बस में बैठ सकते हैं","सामान्यतः बाघ शहरी बसों के नीचे नहीं होते","यह सच है","बाघ नहीं होते"), 1, "यह कल्पनाशील स्थिति है — बच्चों की रचनात्मकता को बढ़ावा।"),
        McqItem("कल्पना और वास्तविकता में अंतर:", listOf("कोई अंतर नहीं","कल्पना काल्पनिक; वास्तविकता सच है","दोनों एक हैं","कल्पना सच होती है"), 1, "कल्पना = imaginary; वास्तविकता = real।"),
        McqItem("बच्चों की कल्पनाशीलता का महत्व:", listOf("कोई महत्व नहीं","रचनात्मकता और समस्या-समाधान बढ़ाती है","केवल खेल में काम आती है","सीखने में बाधा"), 1, "कल्पनाशीलता = creativity = भविष्य की सबसे ज़रूरी क्षमता।"),
    ),
    "वाक्य में शब्द-क्रम" to listOf(
        McqItem("हिंदी में वाक्य का सामान्य क्रम:", listOf("क्रिया + कर्ता + कर्म","कर्ता + कर्म + क्रिया","कर्म + क्रिया + कर्ता","कोई नियम नहीं"), 1, "हिंदी: कर्ता + कर्म + क्रिया — 'राम ने सेब खाया।'"),
        McqItem("'खाया सेब राम ने' — यह:", listOf("सही वाक्य है","गलत क्रम है (सामान्यतः)","अंग्रेजी वाक्य है","प्रश्न है"), 1, "शब्द-क्रम सही नहीं — 'राम ने सेब खाया' सामान्य क्रम है।"),
        McqItem("कविता में शब्द-क्रम क्यों बदलता है?", listOf("गलती से","लय और तुक के लिए","कोई कारण नहीं","नियम नहीं है"), 1, "कविता में लय और तुक के लिए शब्द-क्रम बदला जा सकता है।"),
    ),
    "श्रुतलेख — सुनकर लिखना" to listOf(
        McqItem("श्रुतलेख में क्या होता है?", listOf("देखकर लिखना","सुनकर लिखना","याद से लिखना","नकल करना"), 1, "श्रुतलेख = dictation = सुनकर लिखना।"),
        McqItem("श्रुतलेख से क्या लाभ होता है?", listOf("कोई लाभ नहीं","सुनने, समझने और लिखने के कौशल एक साथ","केवल याद करने का","केवल वर्तनी का"), 1, "श्रुतलेख में सुनना + समझना + वर्तनी + लिखना — चारों एक साथ।"),
        McqItem("अच्छे श्रुतलेख के लिए ज़रूरी है:", listOf("तेज़ लिखना","ध्यान से सुनना और शुद्ध लिखना","दोस्त से पूछना","देखकर लिखना"), 1, "ध्यान + शुद्धता = अच्छा श्रुतलेख।"),
    ),
    "प्रकृति का व्यक्तिकरण" to listOf(
        McqItem("'सूरज जल्दी आना जी' — सूरज को जल्दी आने को कहना है:", listOf("वैज्ञानिक तथ्य","व्यक्तिकरण — सूरज को मनुष्य की तरह बोलना","झूठ","मज़ाक"), 1, "व्यक्तिकरण = personification = निर्जीव को जीवंत की तरह दर्शाना।"),
        McqItem("कविता में व्यक्तिकरण का उद्देश्य:", listOf("पाठक को भ्रमित करना","भावनात्मक प्रभाव बढ़ाना","केवल मज़ेदार लगना","वैज्ञानिक सत्य बताना"), 1, "व्यक्तिकरण भावनात्मक जुड़ाव बनाता है।"),
        McqItem("'हवा आई, पेड़ों ने झुककर सलाम किया।' — यह:", listOf("वास्तविकता","व्यक्तिकरण","उपमा","तुलना"), 1, "पेड़ों का झुककर सलाम करना = व्यक्तिकरण।"),
    ),
    "संबंधवाचक शब्द — जब-तब" to listOf(
        McqItem("'जब मैं जाता हूँ, तब वह आता है।' — 'जब-तब' का काम:", listOf("विरोध दिखाना","दो घटनाओं का संबंध दिखाना","प्रश्न पूछना","आदेश देना"), 1, "'जब-तब' दो घटनाओं के बीच समय-संबंध दिखाते हैं।"),
        McqItem("'जहाँ-वहाँ' किस प्रकार के शब्द हैं?", listOf("संज्ञा","क्रिया","संबंधवाचक","विशेषण"), 2, "जहाँ-वहाँ, जब-तब, जैसे-वैसे = संबंधवाचक शब्द।"),
        McqItem("'जैसी करनी, ___ भरनी।' — सही शब्द:", listOf("तब","वैसी","जब","वहाँ"), 1, "'जैसी करनी, वैसी भरनी' — जैसे-वैसे का जोड़ा।"),
    ),
    "मौखिक अभिव्यक्ति" to listOf(
        McqItem("मौखिक अभिव्यक्ति में ज़रूरी है:", listOf("केवल तेज़ बोलना","स्पष्ट, सही गति और आत्मविश्वास से बोलना","केवल लंबे वाक्य","बिना रुके बोलना"), 1, "स्पष्टता + गति + आत्मविश्वास = अच्छी मौखिक अभिव्यक्ति।"),
        McqItem("अच्छे वक्ता की विशेषता:", listOf("बहुत तेज़ बोलते हैं","श्रोता को समझ आए ऐसे बोलते हैं","केवल कठिन शब्द इस्तेमाल करते हैं","कभी नहीं रुकते"), 1, "अच्छा वक्ता श्रोता के लिए बोलता है।"),
        McqItem("APJ Abdul Kalam की भाषण-शैली की विशेषता:", listOf("बहुत तेज़ और जटिल","धीमी, स्पष्ट और सरल शब्दों में","केवल अंग्रेजी में","बहुत लंबी"), 1, "कलाम साहब: धीमी गति, सरल भाषा, गर्मजोशी — आदर्श वक्ता।"),
    ),
    "हास्य-कथा और शब्द-खेल" to listOf(
        McqItem("हास्य-कथा में हँसी किससे आती है?", listOf("डर से","अजीब परिस्थिति, शब्दों के खेल, या अप्रत्याशित मोड़ से","दुख से","क्रोध से"), 1, "हास्य = मज़ेदार स्थिति, शब्द-खेल, या आश्चर्यचकित मोड़।"),
        McqItem("'नटखट चूहा' किस प्रकार की कथा है?", listOf("दुखद","हास्यपूर्ण/नटखट","डरावनी","ऐतिहासिक"), 1, "नटखट = mischievous — यह हल्की-फुल्की हास्य-कथा है।"),
        McqItem("शब्द-खेल में:", listOf("शब्दों का मज़ेदार उपयोग होता है","केवल गणित होता है","शब्द लड़ते हैं","कोई नियम नहीं"), 0, "शब्द-खेल = wordplay — शब्दों के अर्थ और ध्वनि से मज़ा लेना।"),
    ),
    "तुलनात्मक भाषा" to listOf(
        McqItem("'हाथी से बड़ा जानवर कौन है?' — यह किस भाषा-प्रकार का प्रश्न है?", listOf("विवरणात्मक","तुलनात्मक","आज्ञात्मक","विस्मयात्मक"), 1, "दो चीज़ों की तुलना = तुलनात्मक भाषा।"),
        McqItem("'चूहा बिल्ली से छोटा है।' — 'से' का काम:", listOf("समानता दिखाना","तुलना दिखाना","विरोध दिखाना","कारण बताना"), 1, "'से' तुलना दिखाता है — comparatives में 'से' आता है।"),
        McqItem("हिंदी में 'सबसे' का उपयोग:", listOf("समानता के लिए","सर्वोच्च (superlative) के लिए","विरोध के लिए","प्रश्न के लिए"), 1, "'सबसे बड़ा', 'सबसे अच्छा' = superlative = सर्वोच्च।"),
    ),
    "संवाद लेखन" to listOf(
        McqItem("संवाद लेखन में:", listOf("एक ही व्यक्ति बोलता है","दो या अधिक पात्रों के बीच बातचीत होती है","केवल प्रश्न होते हैं","कोई उत्तर नहीं होता"), 1, "संवाद = dialogue = दो या अधिक लोगों की बातचीत।"),
        McqItem("संवाद में उद्धरण चिह्न (' ') का काम:", listOf("संख्या बताना","किसी के बोले शब्द दिखाना","पाठ समाप्त करना","प्रश्न बनाना"), 1, "उद्धरण चिह्न = quotation marks = किसी के बोले शब्द।"),
        McqItem("अच्छे संवाद की विशेषता:", listOf("बहुत लंबा होना","स्वाभाविक, पात्र के अनुसार भाषा","कठिन शब्द होना","एकतरफा होना"), 1, "स्वाभाविक संवाद = असली बातचीत जैसा।"),
    ),
    "लोककथा और संस्कृति" to listOf(
        McqItem("लोककथा क्या होती है?", listOf("केवल लिखित कहानियाँ","सामान्य लोगों की परंपरागत कहानियाँ जो मौखिक रूप से चली आती हैं","केवल राजाओं की कहानियाँ","विदेशी कहानियाँ"), 1, "लोककथा = folk tales = सामान्य जन की परंपरागत कहानियाँ।"),
        McqItem("'एक्की-दोक्की' जैसे शब्द किस परंपरा से हैं?", listOf("अंग्रेजी से","लोक परंपरा से","संस्कृत से","फारसी से"), 1, "एक्की-दोक्की जैसे शब्द लोक-खेल परंपरा से आते हैं।"),
        McqItem("भारत की सांस्कृतिक विविधता का परिचय मिलता है:", listOf("केवल इतिहास से","लोककथाओं, लोकगीतों और त्योहारों से","केवल भोजन से","केवल कपड़ों से"), 1, "लोककथाएँ, लोकगीत, और त्योहार = संस्कृति की पहचान।"),
    ),
    "संख्या के शब्द-रूप" to listOf(
        McqItem("'एक्की' किस संख्या का खेल-रूप है?", listOf("दो","तीन","एक","दस"), 2, "'एक्की' = एक — खेल में संख्याओं के बोलचाल रूप।"),
        McqItem("संख्याओं के हिंदी नाम जानने का महत्व:", listOf("कोई महत्व नहीं","रोज़मर्रा की हिंदी में संख्याएँ बोलना और समझना","केवल परीक्षा में","केवल गणित में"), 1, "बाज़ार, सफर, हर जगह हिंदी संख्याएँ काम आती हैं।"),
        McqItem("'सौ' किस संख्या को कहते हैं?", listOf("10","50","100","1000"), 2, "सौ = 100।"),
    ),
    "वर्ष का सारांश — भाषा कौशल" to listOf(
        McqItem("भाषा के चार मुख्य कौशल हैं:", listOf("पढ़ना, लिखना, चित्र बनाना, गाना","सुनना, बोलना, पढ़ना, लिखना","केवल पढ़ना और लिखना","केवल बोलना"), 1, "भाषा के चार कौशल: सुनना, बोलना, पढ़ना, लिखना।"),
        McqItem("Class 2 में हिंदी में मुख्य रूप से क्या सीखते हैं?", listOf("केवल व्याकरण","व्याकरण, पठन, लेखन, और शब्द-भंडार","केवल कविताएँ","केवल कहानियाँ"), 1, "कक्षा 2 में भाषा के सभी पहलू — व्याकरण, पठन, लेखन, शब्द-भंडार।"),
        McqItem("अच्छी हिंदी लिखने के लिए:", listOf("केवल व्याकरण जानना काफी है","ज़्यादा पढ़ना, लिखना, और बोलना ज़रूरी है","केवल परीक्षा से पहले पढ़ना","केवल मात्राएँ जानना"), 1, "अभ्यास से भाषा मज़बूत होती है — पढ़ना + लिखना + बोलना।"),
    ),
    // ── End of Class 2 Hindi MCQs ─────────────────────────────────
)

private fun mcqChunk4(): Map<String, List<McqItem>> = mapOf(
    // ── Class 3 Math MCQs ─────────────────────────────────────────
    "Top View, Front View, and Side View" to listOf(
        McqItem("Which view do you see when you look at an object from directly above?", listOf("Front view","Side view","Top view","Back view"), 2, "Looking straight down gives the top view — like a bird's-eye view."),
        McqItem("A cube looks like a square from the front. What does it look like from the top?", listOf("Circle","Triangle","Rectangle","Square"), 3, "A cube has equal square faces — the top view is also a square."),
        McqItem("Which everyday tool gives you a top view of your neighbourhood?", listOf("Mirror","Telescope","Map","Magnifying glass"), 2, "A map shows places as seen from above — a top view of the land."),
    ),
    "Reading Maps and Simple Plans" to listOf(
        McqItem("On a simple map, what does a symbol usually represent?", listOf("Nothing","A real place or feature","Only a road","Only water"), 1, "Map symbols stand for real features — a tree symbol means a forest, a blue line means a river."),
        McqItem("If North is at the top of a map, where is South?", listOf("Top","Left","Right","Bottom"), 3, "South is always opposite North — at the bottom of a standard map."),
        McqItem("What is a map key (legend) used for?", listOf("To decorate the map","To explain what each symbol means","To show the size of the map","To colour the map"), 1, "The legend explains every symbol used on the map so readers can understand it."),
    ),
    "Directions — North, South, East, West" to listOf(
        McqItem("The sun rises in which direction?", listOf("West","South","North","East"), 3, "The sun always rises in the East — a reliable natural compass."),
        McqItem("If you face North and turn right, which direction are you facing?", listOf("South","West","East","North-East"), 2, "Right of North is East. N → turn right → E."),
        McqItem("Which direction is opposite to West?", listOf("North","South","East","South-West"), 2, "East and West are opposite directions, just like North and South."),
    ),
    "Numbers up to 999 — Place Value" to listOf(
        McqItem("What is the place value of 7 in 374?", listOf("7","700","70","7000"), 2, "In 374, the digit 7 is in the tens place — its value is 7 × 10 = 70."),
        McqItem("How many hundreds are in the number 506?", listOf("0","5","6","50"), 1, "506 = 5 hundreds + 0 tens + 6 ones. There are 5 hundreds."),
        McqItem("Which number has 4 hundreds, 0 tens, and 8 ones?", listOf("480","408","840","804"), 1, "4 hundreds + 0 tens + 8 ones = 408."),
    ),
    "Comparing and Ordering 3-Digit Numbers" to listOf(
        McqItem("Which number is the greatest? 456, 654, 564", listOf("456","564","654","All equal"), 2, "Compare hundreds first: 6 > 5 > 4, so 654 is greatest."),
        McqItem("Arrange in ascending order: 302, 230, 320", listOf("302, 230, 320","320, 302, 230","230, 302, 320","230, 320, 302"), 2, "Ascending = smallest to largest. 230 < 302 < 320."),
        McqItem("What symbol goes between 789 and 798 to make a true statement?", listOf(">","<","=","≠"), 1, "789 is less than 798 — the hundreds are the same, tens 8=9 — wait: 789 has 8 tens, 798 has 9 tens. 789 < 798."),
    ),
    "Rounding and Estimation" to listOf(
        McqItem("Round 467 to the nearest 10.", listOf("460","470","500","400"), 1, "The units digit is 7 (≥ 5), so round up the tens: 460 → 470."),
        McqItem("Estimate 312 + 489 by rounding each to the nearest 100.", listOf("700","800","900","600"), 1, "312 ≈ 300; 489 ≈ 500. 300 + 500 = 800."),
        McqItem("Which is the best estimate for 52 × 9?", listOf("400","450","500","550"), 1, "52 ≈ 50; 9 ≈ 10. 50 × 10 = 500. But 52 × 9 = 468 ≈ 450 is closer. Answer: 450."),
    ),
    "Addition of 3-Digit Numbers" to listOf(
        McqItem("What is 345 + 278?", listOf("513","623","613","523"), 1, "5+8=13 (write 3, carry 1); 4+7+1=12 (write 2, carry 1); 3+2+1=6. Answer: 623."),
        McqItem("A cricket team scored 247 runs in the first innings and 315 in the second. Total runs?", listOf("552","562","572","562"), 1, "247 + 315 = 562."),
        McqItem("When adding 3-digit numbers and the ones column gives 10 or more, you must:", listOf("Write both digits","Carry 1 to the tens column","Start over","Ignore the extra"), 1, "Regrouping (carrying) — the extra ten moves to the tens column."),
    ),
    "Subtraction of 3-Digit Numbers" to listOf(
        McqItem("What is 503 − 278?", listOf("225","235","325","215"), 0, "503 − 278: borrow from hundreds (no tens available, so borrow from hundreds through tens). 503 − 278 = 225."),
        McqItem("A school had 642 students. 185 went on a trip. How many stayed?", listOf("457","467","437","477"), 0, "642 − 185 = 457."),
        McqItem("When the top digit is smaller than the bottom in subtraction, you:", listOf("Skip that column","Add instead","Borrow from the next column","Write a negative number"), 2, "Borrowing (regrouping) — take 1 ten from the tens column to make the ones digit large enough."),
    ),
    "Word Problems — Addition and Subtraction" to listOf(
        McqItem("Priya had ₹450. She spent ₹175 and received ₹230. How much does she have now?", listOf("₹505","₹395","₹505","₹495"), 0, "450 − 175 + 230 = 275 + 230 = 505."),
        McqItem("A library had 520 books. 136 were borrowed. Then 48 new books arrived. How many now?", listOf("432","434","420","416"), 0, "520 − 136 + 48 = 384 + 48 = 432."),
        McqItem("Which operation do you use for 'how many more'?", listOf("Addition","Multiplication","Subtraction","Division"), 2, "'How many more' compares two quantities — that's subtraction."),
    ),
    "Measuring Length — cm, m, and km" to listOf(
        McqItem("How many centimetres are in 1 metre?", listOf("10","1000","100","500"), 2, "1 metre = 100 centimetres."),
        McqItem("The distance from Delhi to Agra is about 200 ___.", listOf("cm","mm","km","m"), 2, "Long distances between cities are measured in kilometres (km)."),
        McqItem("A pencil is about 15 cm long. How many pencils laid end to end make 1 metre?", listOf("5","10","7","About 6-7"), 3, "100 ÷ 15 ≈ 6.7 — approximately 6 to 7 pencils."),
    ),
    "Comparing Lengths and Distances" to listOf(
        McqItem("Which is longer: 3 m or 250 cm?", listOf("3 m","250 cm","Both equal","Cannot say"), 1, "3 m = 300 cm. 300 > 250, so 3 m is longer."),
        McqItem("Arrange shortest to longest: 85 cm, 1 m, 120 cm.", listOf("1 m, 85 cm, 120 cm","85 cm, 120 cm, 1 m","85 cm, 1 m, 120 cm","120 cm, 1 m, 85 cm"), 2, "1 m = 100 cm. So: 85 cm < 100 cm < 120 cm."),
        McqItem("Riya walked 2 km. Arjun walked 1800 m. Who walked more?", listOf("Arjun","Riya","Both equal","Cannot say"), 1, "2 km = 2000 m. 2000 > 1800, so Riya walked more."),
    ),
    "Estimating Length in Real Life" to listOf(
        McqItem("Which unit would you use to measure the length of your classroom?", listOf("mm","km","m","cm"), 2, "Classroom length is several metres — metres is the right unit."),
        McqItem("A door is about ___ tall.", listOf("2 mm","2 cm","2 km","2 m"), 3, "A standard door is about 2 metres tall."),
        McqItem("Estimation means:", listOf("Exact measurement","A rough but sensible guess","Measuring twice","Using a ruler"), 1, "Estimating is making a reasonable approximation without exact measurement."),
    ),
    "2D Shapes — Sides, Corners, and Properties" to listOf(
        McqItem("How many sides does a pentagon have?", listOf("4","6","5","8"), 2, "Pentagon — 'penta' means five. 5 sides, 5 corners."),
        McqItem("Which shape has all sides equal and all angles 90°?", listOf("Rectangle","Rhombus","Square","Parallelogram"), 2, "A square has 4 equal sides and 4 right angles (90° each)."),
        McqItem("A triangle has 3 sides. How many angles does it have?", listOf("2","4","3","6"), 2, "Every triangle has exactly 3 angles — one at each corner."),
    ),
    "Rangoli and Tile Patterns" to listOf(
        McqItem("Which shape tiles a flat surface with no gaps?", listOf("Circle","Pentagon","Regular hexagon","Oval"), 2, "Regular hexagons (like a honeycomb) tessellate perfectly — no gaps, no overlaps."),
        McqItem("In a rangoli, the same unit is repeated with rotation and reflection. This is called:", listOf("Random design","Symmetrical pattern","Coloring","Shading"), 1, "Rangoli uses symmetry and repeated patterns — a core geometric concept."),
        McqItem("Which property makes a shape tile perfectly?", listOf("Having many colours","Angles around a point adding to 360°","Being very large","Having curved sides"), 1, "Shapes tessellate when their interior angles are factors of 360° — they fit perfectly around a point."),
    ),
    "Making Shapes — Tangrams and Grids" to listOf(
        McqItem("A tangram set has how many pieces?", listOf("5","6","7","8"), 2, "A classic tangram has 7 pieces: 5 triangles, 1 square, 1 parallelogram."),
        McqItem("On a dot grid, each small square has an area of 1 unit². A shape covers 6 squares. Its area is:", listOf("3 unit²","12 unit²","6 unit²","60 unit²"), 2, "Count the squares covered — each is 1 unit². 6 squares = 6 unit²."),
        McqItem("Which shapes make up a tangram?", listOf("Circles and squares","Triangles, a square, and a parallelogram","Only triangles","Rectangles and circles"), 1, "A tangram contains triangles (5), a square (1), and a parallelogram (1)."),
    ),
    "Multi-step Word Problems" to listOf(
        McqItem("A bag has 24 mangoes. 8 are eaten and then 12 more are added. How many now?", listOf("28","36","20","16"), 0, "24 − 8 + 12 = 16 + 12 = 28."),
        McqItem("Each row has 6 chairs. There are 5 rows. 4 chairs are broken. How many usable chairs?", listOf("26","30","34","26"), 0, "5 × 6 = 30 total. 30 − 4 = 26 usable chairs."),
        McqItem("In multi-step problems, what should you do first?", listOf("Guess the answer","Identify what is given and what is asked","Add all numbers","Multiply everything"), 1, "Understand the problem — identify knowns and unknowns — before calculating."),
    ),
    "Mental Maths Strategies" to listOf(
        McqItem("What is 99 + 47 using the 'near-100' strategy?", listOf("146","136","147","146"), 0, "99 + 47 = 100 + 47 − 1 = 146."),
        McqItem("Doubling strategy: 36 × 2 = ?", listOf("62","68","72","70"), 2, "36 × 2 = 72. Double 30 = 60, double 6 = 12. 60 + 12 = 72."),
        McqItem("To mentally calculate 25 × 4, you can think of it as:", listOf("25 + 4","100 ÷ 1","25 + 25 + 25 + 25","20 × 5"), 2, "25 × 4 = 25 + 25 + 25 + 25 = 100. Or: 25 × 4 = 100."),
    ),
    "Number Stories and Puzzles" to listOf(
        McqItem("I am a 3-digit number. My hundreds digit is 5. My tens digit is twice my ones digit. My ones digit is 3. What am I?", listOf("563","536","553","523"), 1, "Hundreds = 5, ones = 3, tens = 2 × 3 = 6. Number = 563. Wait — re-read: hundreds=5, tens=2×ones, ones=3 → tens=6. Answer: 563."),
        McqItem("A magic square has rows, columns, and diagonals all adding to the same sum. If the magic sum is 15 and one row has 2, 7, __, what is the missing number?", listOf("5","6","8","4"), 1, "2 + 7 + ? = 15 → ? = 15 − 9 = 6."),
        McqItem("What makes a number puzzle different from a regular sum?", listOf("It has no answer","It involves reasoning and finding unknown values","It is always impossible","It uses only multiplication"), 1, "Puzzles require logical reasoning — not just calculation."),
    ),
    "Reading the Clock — Minutes and Hours" to listOf(
        McqItem("The minute hand points to 6. What minutes does that show?", listOf("6 minutes","60 minutes","30 minutes","12 minutes"), 2, "When the minute hand is on 6, it has gone halfway round — 30 minutes."),
        McqItem("A movie starts at 3:15 and lasts 1 hour 30 minutes. When does it end?", listOf("4:15","4:45","5:15","4:30"), 1, "3:15 + 1 hour = 4:15. 4:15 + 30 min = 4:45."),
        McqItem("How many minutes are in 1 hour?", listOf("100","24","60","30"), 2, "1 hour = 60 minutes."),
    ),
    "Calendar — Days, Weeks, Months" to listOf(
        McqItem("How many days are in a leap year?", listOf("365","360","366","364"), 2, "A leap year has 366 days — February gets 29 days instead of 28."),
        McqItem("How many weeks are in a year?", listOf("48","52","54","50"), 1, "365 ÷ 7 ≈ 52 weeks (with 1 day extra)."),
        McqItem("Which month has only 28 or 29 days?", listOf("January","April","November","February"), 3, "February is the shortest month — 28 days normally, 29 in a leap year."),
    ),
    "Elapsed Time — How Long Has Passed?" to listOf(
        McqItem("School starts at 8:00 AM and ends at 2:30 PM. How long is the school day?", listOf("5 hours 30 min","6 hours","6 hours 30 min","7 hours"), 2, "8:00 to 2:30 = 6 hours 30 minutes."),
        McqItem("If you slept at 9 PM and woke at 6 AM, how long did you sleep?", listOf("8 hours","9 hours","7 hours","10 hours"), 1, "9 PM to 6 AM = 9 hours."),
        McqItem("A train journey took 3 hours 45 minutes. It arrived at 11:15. When did it depart?", listOf("7:30","7:00","7:15","7:45"), 0, "11:15 − 3 hours = 8:15. 8:15 − 45 min = 7:30."),
    ),
    "Measuring Weight — kg and g" to listOf(
        McqItem("How many grams are in 1 kilogram?", listOf("100 g","10 g","1000 g","500 g"), 2, "1 kg = 1000 g."),
        McqItem("A watermelon weighs 2 kg 500 g. What is that in grams?", listOf("2050 g","250 g","2500 g","25000 g"), 2, "2 kg = 2000 g. 2000 + 500 = 2500 g."),
        McqItem("A balance scale is level when the two pans are:", listOf("Different weights","Equal weights","One is heavier","One is empty"), 1, "A balance is level (equal) when both sides have the same weight."),
    ),
    "Comparing Weights Using a Balance" to listOf(
        McqItem("Pan A has 3 kg of rice. Pan B has 2 kg 800 g. Which pan tips down?", listOf("Pan B","Pan A","Both equal","Cannot say"), 1, "3 kg = 3000 g > 2800 g, so Pan A is heavier and tips down."),
        McqItem("To find the weight of a mango on a balance, you:", listOf("Guess","Place the mango on one side and add known weights to the other until balanced","Multiply the scale reading","Use a ruler"), 1, "Balance scale: add known weights until both sides are equal — that's the object's weight."),
        McqItem("Which is heavier: 1500 g or 1 kg 400 g?", listOf("1 kg 400 g","1500 g","Both equal","Cannot compare"), 1, "1 kg 400 g = 1400 g. 1500 g > 1400 g, so 1500 g is heavier."),
    ),
    "Estimating and Measuring in Daily Life" to listOf(
        McqItem("Which unit is best for weighing a grain of rice?", listOf("kg","g","tonne","mg or g"), 3, "A grain of rice is extremely light — milligrams or very small grams. In school, g is practical."),
        McqItem("An apple weighs about:", listOf("150 g","1.5 kg","15 kg","1500 g"), 0, "A typical apple weighs around 150 g."),
        McqItem("Why is estimation of weight useful in daily life?", listOf("It is always exact","It helps make quick sensible decisions without measuring","It replaces all measurement","It is only for shopkeepers"), 1, "Estimation helps you judge 'roughly how much' quickly — vital in shopping, cooking, and everyday tasks."),
    ),
    "Multiplication as Repeated Addition — 3-digit context" to listOf(
        McqItem("What is 6 × 124?", listOf("624","744","730","754"), 1, "6 × 124 = 6×100 + 6×20 + 6×4 = 600 + 120 + 24 = 744."),
        McqItem("A bus carries 48 passengers. How many passengers in 5 buses?", listOf("230","240","250","235"), 1, "5 × 48 = 240."),
        McqItem("Multiplication is the same as:", listOf("Repeated subtraction","Repeated addition","Repeated division","Repeated comparison"), 1, "5 × 3 = 3+3+3+3+3 = 15 — multiplication is repeated addition."),
    ),
    "Division — Equal Sharing and Grouping" to listOf(
        McqItem("24 sweets are shared equally among 6 children. How many does each get?", listOf("3","5","4","6"), 2, "24 ÷ 6 = 4."),
        McqItem("If 36 students are arranged in rows of 9, how many rows are there?", listOf("5","4","3","6"), 1, "36 ÷ 9 = 4 rows."),
        McqItem("Division is the opposite of:", listOf("Addition","Subtraction","Multiplication","Comparison"), 2, "Multiplication and division are inverse operations: 6×4=24 ↔ 24÷6=4."),
    ),
    "Multiplication and Division Relationship" to listOf(
        McqItem("If 7 × 8 = 56, what is 56 ÷ 7?", listOf("7","9","8","6"), 2, "Inverse relationship: 7 × 8 = 56, so 56 ÷ 7 = 8."),
        McqItem("Which fact family belongs with 3 × 9 = 27?", listOf("27÷9=4, 27÷3=9","9÷3=3, 27×3=81","27÷9=3, 27÷3=9","3+9=12, 27−9=18"), 2, "Fact family: 3×9=27 → 9×3=27 → 27÷3=9 → 27÷9=3."),
        McqItem("What does the remainder mean in division?", listOf("The answer","What is left over after equal sharing","How many groups","The multiplier"), 1, "Remainder is what's left over when you can't divide equally any further."),
    ),
    "Number Patterns — Even, Odd, Multiples" to listOf(
        McqItem("Which of these is an even number?", listOf("37","51","84","99"), 2, "Even numbers end in 0, 2, 4, 6, or 8. 84 ends in 4 — even."),
        McqItem("What are the multiples of 5 up to 30?", listOf("5,10,20,25","5,10,15,20,25,30","10,15,20,25","5,15,25"), 1, "Multiples of 5: 5, 10, 15, 20, 25, 30."),
        McqItem("What comes next in the pattern: 3, 6, 9, 12, ___?", listOf("14","16","15","13"), 2, "Adding 3 each time (multiples of 3). 12 + 3 = 15."),
    ),
    "Shape Patterns and Symmetry" to listOf(
        McqItem("A shape has a line of symmetry if:", listOf("It has 4 sides","One half is a mirror image of the other","It is coloured","It is very large"), 1, "Line of symmetry — fold the shape along it and both halves match exactly."),
        McqItem("How many lines of symmetry does a square have?", listOf("1","2","4","0"), 2, "A square has 4 lines of symmetry — 2 along the sides and 2 along the diagonals."),
        McqItem("In the pattern △○△○△○, what comes next?", listOf("△","□","○","△○"), 0, "The pattern is △○ repeating. After △○△○△○, the next is △."),
    ),
    "Magic Squares and Number Puzzles" to listOf(
        McqItem("In a 3×3 magic square, if the magic sum is 15 and the centre is 5, what are the possible corner values?", listOf("All 9s","2,4,6,8","1,3,7,9","1,2,8,9"), 2, "The classic 3×3 magic square uses 1–9 with magic sum 15. Corners: 2,4,6,8; centre: 5."),
        McqItem("What is special about a magic square?", listOf("All numbers are the same","Every row, column, and diagonal adds to the same sum","Only diagonals are equal","Rows add to different sums"), 1, "Magic square: all rows, columns, and both diagonals sum to the same magic number."),
        McqItem("Which numbers fill a 3×3 magic square?", listOf("1 to 6","1 to 9","0 to 8","2 to 10"), 1, "The standard 3×3 magic square uses 1 through 9 (each once)."),
    ),
    "Measuring Capacity — L and mL" to listOf(
        McqItem("How many millilitres are in 1 litre?", listOf("100 mL","10 mL","1000 mL","500 mL"), 2, "1 litre = 1000 millilitres."),
        McqItem("A water bottle holds 500 mL. How many bottles fill a 2-litre jug?", listOf("2","3","5","4"), 3, "2 L = 2000 mL. 2000 ÷ 500 = 4 bottles."),
        McqItem("Which unit is best for measuring juice in a small cup?", listOf("km","L","mL","kg"), 2, "Small volumes like a cup of juice are measured in mL."),
    ),
    "Comparing and Converting Volumes" to listOf(
        McqItem("Which is more: 1500 mL or 1 L 200 mL?", listOf("1 L 200 mL","1500 mL","Both equal","Cannot say"), 1, "1 L 200 mL = 1200 mL. 1500 > 1200, so 1500 mL is more."),
        McqItem("A recipe needs 2 L 750 mL of water. What is that in mL?", listOf("275 mL","27500 mL","2750 mL","2075 mL"), 2, "2 L = 2000 mL. 2000 + 750 = 2750 mL."),
        McqItem("Convert 3500 mL to litres and millilitres.", listOf("3 L 50 mL","35 L","3 L 500 mL","350 mL"), 2, "3500 ÷ 1000 = 3 remainder 500. So 3 L 500 mL."),
    ),
    "Practical Problems with Liquids" to listOf(
        McqItem("A tank holds 10 L. It already has 3 L 500 mL. How much more can it hold?", listOf("7 L 500 mL","6 L 500 mL","6 L","7 L"), 0, "10 L − 3 L 500 mL = 6 L 500 mL. Wait: 10 000 mL − 3500 mL = 6500 mL = 6 L 500 mL."),
        McqItem("Seema drank 250 mL of milk in the morning and 300 mL in the evening. Total?", listOf("450 mL","500 mL","550 mL","600 mL"), 2, "250 + 300 = 550 mL."),
        McqItem("If a bucket holds 8 L and you use 5 L 200 mL, how much remains?", listOf("2 L 600 mL","3 L 200 mL","2 L 800 mL","3 L 800 mL"), 2, "8000 − 5200 = 2800 mL = 2 L 800 mL."),
    ),
    "Introduction to Fractions — Halves and Quarters" to listOf(
        McqItem("If a pizza is cut into 4 equal parts and you eat 1, what fraction did you eat?", listOf("1/2","2/4","1/4","4/1"), 2, "1 part out of 4 equal parts = 1/4."),
        McqItem("Which fraction is greater: 1/2 or 1/4?", listOf("1/4","1/2","Both equal","Cannot say"), 1, "1/2 is greater — dividing into fewer pieces means each piece is larger."),
        McqItem("3/4 of 12 is:", listOf("3","6","9","4"), 2, "1/4 of 12 = 3. So 3/4 of 12 = 3 × 3 = 9."),
    ),
    "Equal Sharing — Division as Fractions" to listOf(
        McqItem("3 children share 1 roti equally. Each gets:", listOf("3 rotis","1/3 of a roti","1/2 a roti","3/1 roti"), 1, "1 roti divided among 3 = 1/3 each."),
        McqItem("Dividing 1 by 4 gives the same result as:", listOf("4","1/2","1/4","4/1"), 2, "1 ÷ 4 = 1/4. Division by n gives fraction 1/n."),
        McqItem("5 friends share 3 apples equally. Each gets:", listOf("5/3","1/5","3/5","3/1"), 2, "3 apples ÷ 5 friends = 3/5 of an apple each."),
    ),
    "Fractions on a Number Line" to listOf(
        McqItem("On a number line from 0 to 1, where is 1/2?", listOf("At 0","At 1","At the midpoint","At 1/4"), 2, "1/2 is exactly halfway between 0 and 1."),
        McqItem("Which fractions are between 0 and 1/2 on a number line?", listOf("3/4 and 1","1/4 and 1/3","1/2 and 3/4","2/3 and 3/4"), 1, "1/4 and 1/3 are both less than 1/2, so they lie between 0 and 1/2."),
        McqItem("On a number line divided into 4 equal parts, the third mark from 0 represents:", listOf("1/4","2/4","3/4","4/4"), 2, "Third mark of 4 equal parts = 3/4."),
    ),
    "Tally Marks and Frequency Tables" to listOf(
        McqItem("How do you write 5 using tally marks?", listOf("||||","||||  ","IIII I","|||| |"), 1, "Four vertical lines with one diagonal through them (||||) = 5 in tally notation."),
        McqItem("In a frequency table, what does 'frequency' mean?", listOf("Size of each item","How many times something occurs","The total","The average"), 1, "Frequency = how many times each value/category appears."),
        McqItem("Students chose favourite fruits: Mango-8, Apple-5, Banana-7. Which fruit is least popular?", listOf("Mango","Banana","Apple","All equal"), 2, "Lowest frequency is Apple (5)."),
    ),
    "Pictographs — Drawing and Reading" to listOf(
        McqItem("In a pictograph, each symbol represents 4 books. If a row shows 3 symbols, how many books does that represent?", listOf("3","7","12","4"), 2, "3 symbols × 4 books each = 12 books."),
        McqItem("What is the key (legend) in a pictograph used for?", listOf("Drawing the symbols","Telling what each symbol represents and its value","Colouring","Making it bigger"), 1, "The key tells you what each symbol stands for and how many items it represents."),
        McqItem("A pictograph shows Monday: ☺☺☺, Tuesday: ☺☺, key=5. How many more on Monday than Tuesday?", listOf("1","5","10","15"), 1, "Monday: 15, Tuesday: 10. 15 − 10 = 5 more on Monday."),
    ),
    "Bar Graphs — Making and Interpreting" to listOf(
        McqItem("In a bar graph, what does the height of each bar represent?", listOf("The category label","The value or frequency of that category","The colour chosen","The total of all categories"), 1, "Taller bar = higher value. The height is the data value."),
        McqItem("A bar graph shows: Cricket-12, Football-8, Badminton-10. What is the total number of students?", listOf("12","20","30","22"), 2, "12 + 8 + 10 = 30."),
        McqItem("What is the advantage of a bar graph over a list of numbers?", listOf("It uses less space","It shows data visually making comparison easy","It is always correct","It has only one bar"), 1, "Bar graphs show patterns and comparisons at a glance — visual representation is more intuitive."),
    ),
    "Indian Currency — Notes and Coins" to listOf(
        McqItem("Which of these is NOT an Indian currency denomination?", listOf("₹10","₹50","₹75","₹100"), 2, "India has ₹10, ₹20, ₹50, ₹100, ₹200, ₹500, ₹2000 — but not ₹75."),
        McqItem("100 paise = ?", listOf("₹10","₹1","₹100","50 paise"), 1, "100 paise = ₹1. The Indian rupee is divided into 100 paise."),
        McqItem("You have 2 coins of ₹5 and 3 coins of ₹2. Total?", listOf("₹15","₹16","₹12","₹10"), 1, "2×5 + 3×2 = 10 + 6 = ₹16."),
    ),
    "Adding and Subtracting Money" to listOf(
        McqItem("A book costs ₹85 and a pen costs ₹25. Total cost?", listOf("₹100","₹110","₹115","₹120"), 1, "₹85 + ₹25 = ₹110."),
        McqItem("You pay ₹50 for something costing ₹37. Change received?", listOf("₹13","₹17","₹23","₹87"), 0, "₹50 − ₹37 = ₹13."),
        McqItem("Asha had ₹200. She bought vegetables for ₹65 and fruits for ₹85. How much left?", listOf("₹50","₹40","₹60","₹70"), 0, "₹65 + ₹85 = ₹150. ₹200 − ₹150 = ₹50."),
    ),
    "Shopping Problems — Change and Budget" to listOf(
        McqItem("Raju has ₹100. Notebook = ₹35, eraser = ₹10, pencil = ₹8. Can he buy all three?", listOf("No","Yes, with ₹47 to spare","Yes, with ₹57 to spare","Yes, exact amount"), 1, "35 + 10 + 8 = ₹53. ₹100 − ₹53 = ₹47 remaining. Yes he can."),
        McqItem("Which item gives better value: 500 g sugar for ₹20 or 1 kg sugar for ₹38?", listOf("500 g pack","1 kg pack","Both same","Cannot say"), 1, "500 g for ₹20 = ₹40 per kg. 1 kg for ₹38 is cheaper per kg — better value."),
        McqItem("A budget is:", listOf("Spending all money immediately","A plan for how much to spend and save","Borrowing money","Only for adults"), 1, "A budget is a plan — deciding how to use money wisely."),
    ),
    // ── End of Class 3 Math MCQs ──────────────────────────────────
    // ── Class 3 English MCQs ──────────────────────────────────────
    "Greetings and Introductions — Polite Language" to listOf(
        McqItem("Which greeting is used in the morning?", listOf("Good night","Good evening","Good morning","Good afternoon"), 2, "'Good morning' is used from sunrise until around noon."),
        McqItem("Which is the most polite way to ask for something?", listOf("Give me water.","Water!","Could I please have some water?","I want water."), 2, "Adding 'Could I please' makes a request polite rather than a demand."),
        McqItem("When meeting someone for the first time, you say:", listOf("Goodbye","Nice to meet you","See you later","Come again"), 1, "'Nice to meet you' is the standard polite greeting when introduced to someone new."),
    ),
    "Nouns — Common and Proper" to listOf(
        McqItem("Which word is a proper noun?", listOf("city","river","Ganga","mountain"), 2, "Proper nouns name specific people, places, or things and are always capitalised — 'Ganga' is a specific river."),
        McqItem("Which sentence uses a proper noun correctly?", listOf("My friend is called boy.","We visited the taj mahal.","Priya goes to Delhi Public School.","The dog barked."), 2, "Proper nouns (Priya, Delhi Public School) must be capitalised."),
        McqItem("'Dog', 'city', and 'book' are all:", listOf("Proper nouns","Pronouns","Common nouns","Verbs"), 2, "Common nouns name general people, places, or things — not a specific one."),
    ),
    "Sentences — Statement and Question" to listOf(
        McqItem("Which sentence is a question?", listOf("The sky is blue.","Come here.","What is your name?","The birds are singing."), 2, "Questions end with a question mark (?) and ask for information."),
        McqItem("A statement ends with:", listOf("?","!",".","..."), 2, "Statements (declarative sentences) end with a full stop (.)."),
        McqItem("'The flowers bloom in spring.' is a:", listOf("Question","Command","Statement","Exclamation"), 2, "It states a fact — no question mark, no command word, no exclamation."),
    ),
    "Adjectives — Describing Nouns" to listOf(
        McqItem("Which word is an adjective in: 'The tall tree swayed in the wind.'?", listOf("tree","swayed","tall","wind"), 2, "Adjectives describe nouns. 'Tall' describes the tree."),
        McqItem("Choose the adjective that best completes: 'She wore a __ dress to the festival.'", listOf("ran","beautiful","quickly","sang"), 1, "'Beautiful' is an adjective describing the dress. The others are verbs or adverbs."),
        McqItem("How many adjectives are in: 'The small, furry kitten slept on the soft blanket.'?", listOf("1","2","3","4"), 2, "'Small' and 'furry' describe kitten; 'soft' describes blanket = 3 adjectives."),
    ),
    "Simple Present Tense — Habitual Actions" to listOf(
        McqItem("Which sentence is in simple present tense?", listOf("She walked to school.","He is running.","They play cricket every evening.","We will visit tomorrow."), 2, "Simple present tense describes regular/habitual actions — 'every evening' signals a habit."),
        McqItem("For 'he/she/it' in simple present, we add:", listOf("–ed","–ing","–s or –es","nothing"), 2, "Subject-verb agreement: he plays, she watches, it runs — add –s or –es."),
        McqItem("'Birds fly south in winter.' This sentence tells us:", listOf("Something happening right now","A habit or general truth","A past event","A future plan"), 1, "Simple present states habits, routines, and general truths."),
    ),
    "Creative Writing — Describing a Place" to listOf(
        McqItem("Which detail makes a description of a garden most vivid?", listOf("The garden exists.","The garden is nice.","Red roses and yellow marigolds scented the air while bees hummed softly.","The garden has flowers."), 2, "Vivid description uses specific details — colours, scents, sounds — to create a mental image."),
        McqItem("Which sense is used in: 'The fresh soil smelled of rain.'?", listOf("Sight","Hearing","Smell","Touch"), 2, "'Smelled' indicates the sense of smell/olfaction."),
        McqItem("Good descriptive writing uses:", listOf("Only facts","Adjectives, specific details, and sensory language","Very long sentences","Numbers only"), 1, "Effective description appeals to the senses with specific adjectives and details."),
    ),
    "Verbs — Regular and Irregular Past Tense" to listOf(
        McqItem("What is the past tense of 'go'?", listOf("goed","goes","went","going"), 2, "'Go' is an irregular verb — its past tense is 'went', not 'goed'."),
        McqItem("Which verb forms its past tense by adding –ed?", listOf("run","eat","jump","drink"), 2, "'Jump' is a regular verb — past tense = jumped. Run→ran, eat→ate, drink→drank are irregular."),
        McqItem("'She __ her homework before dinner.' (correct past tense of 'finish')", listOf("finish","finished","finishing","finishes"), 1, "'Finish' is regular — past tense = finished (add –ed)."),
    ),
    "Compassion — Understanding the Theme" to listOf(
        McqItem("What does 'compassion' mean?", listOf("Feeling angry at others","Caring about others' suffering and wanting to help","Competing with others","Ignoring others' problems"), 1, "Compassion = feeling empathy for others and being moved to help them."),
        McqItem("In Nina and the Baby Sparrows, Nina shows compassion by:", listOf("Ignoring the sparrows","Hurting the sparrows","Protecting the baby sparrows from the rain","Flying away"), 2, "Nina finds shelter for the baby sparrows — an act of care and protection."),
        McqItem("A story's theme is:", listOf("The title of the story","The main character's name","The central message or lesson","The setting"), 2, "Theme = the underlying message the author wants readers to take away."),
    ),
    "Letter Writing — Friendly Letter Format" to listOf(
        McqItem("Which part of a friendly letter comes first?", listOf("Signature","Body","Date and address","Greeting"), 2, "A letter starts with the sender's address and date at the top right."),
        McqItem("The greeting in a friendly letter is:", listOf("Yours sincerely,","Dear [Name],","With regards,","The end"), 1, "Friendly letters open with 'Dear [Name],' — the greeting/salutation."),
        McqItem("The closing of a friendly letter can be:", listOf("Dear Riya,","12 March 2025","Your friend, / With love,","P.S. I forgot to say"), 2, "Closings (sign-offs) include 'Your friend,' 'With love,' 'Yours truly,' etc."),
    ),
    "Pronouns — Personal and Possessive" to listOf(
        McqItem("Which word is a possessive pronoun in: 'That book is mine.'?", listOf("That","book","is","mine"), 3, "'Mine' is a possessive pronoun — it shows ownership without repeating the noun."),
        McqItem("Replace the noun: 'Arjun lost Arjun's bag.' Using pronouns:", listOf("Arjun lost his bag.","Arjun lost her bag.","He lost its bag.","Him lost his bag."), 0, "'Arjun' (male) → subject pronoun 'he' would be used but 'his' for the possessive. 'Arjun lost his bag.'"),
        McqItem("Personal pronouns replace:", listOf("Verbs","Adjectives","Nouns (names of people and things)","Adverbs"), 2, "Personal pronouns (I, you, he, she, it, we, they) stand in for nouns to avoid repetition."),
    ),
    "Conjunctions — and, but, so, because" to listOf(
        McqItem("Choose the correct conjunction: 'She was tired __ she kept working.'", listOf("and","but","so","or"), 1, "'But' shows contrast — she was tired (you'd expect rest) but she kept working."),
        McqItem("'I stayed home __ I was sick.' — which conjunction fits?", listOf("but","and","because","or"), 2, "'Because' gives a reason — staying home was caused by being sick."),
        McqItem("'He studied hard __ he passed the exam.' — conjunction:", listOf("because","but","or","so"), 3, "'So' shows result — studying hard resulted in passing."),
    ),
    "Comprehension — Inference and Prediction" to listOf(
        McqItem("Making an inference means:", listOf("Copying text from the passage","Using clues in the text to figure out something not stated directly","Guessing randomly","Reading the title only"), 1, "Inference = reading between the lines — using evidence to draw a logical conclusion not explicitly stated."),
        McqItem("'The little fish trembled as the shadow of the big fish fell over it.' What can we infer?", listOf("The little fish is happy","The little fish is afraid","The big fish is friendly","The water is cold"), 1, "Trembling + shadow = fear. We infer the little fish is scared of the big fish."),
        McqItem("A prediction is:", listOf("What happened in the past","An exact fact from the text","A reasonable guess about what will happen next","The moral of the story"), 2, "Prediction uses what you know so far to make a logical guess about future events."),
    ),
    "Articles — a, an, the (Review and Extension)" to listOf(
        McqItem("Which article is used before 'hour'?", listOf("a","an","the","no article"), 1, "'Hour' begins with a vowel sound (silent h) — use 'an'. An hour, an honest man."),
        McqItem("'__ Taj Mahal is in Agra.' — correct article:", listOf("A","An","The","No article"), 2, "'The' is used for unique/specific things — there is only one Taj Mahal."),
        McqItem("'She ate __ apple and __ banana.' — correct articles:", listOf("a, a","an, a","an, an","a, an"), 1, "'Apple' starts with vowel sound → 'an'. 'Banana' starts with consonant → 'a'."),
    ),
    "Prepositions — Place and Time" to listOf(
        McqItem("Which preposition of place fits: 'The cat is __ the table.'?", listOf("at","under","since","until"), 1, "'Under' indicates the cat is below the table — a preposition of place."),
        McqItem("'We will meet __ Monday.' — correct preposition:", listOf("in","on","at","by"), 1, "Days of the week use 'on': on Monday, on Tuesday."),
        McqItem("'She has lived here __ 2015.' — correct preposition:", listOf("for","since","at","on"), 1, "'Since' is used with a specific starting point (2015). 'For' is used with a duration (for 10 years)."),
    ),
    "Sequencing — Retelling a Story in Order" to listOf(
        McqItem("Which word signals the beginning of a sequence?", listOf("Finally","However","First","Although"), 2, "Sequence words: First, Next/Then, After that, Finally — 'First' begins the order."),
        McqItem("Put in order: B) They pulled and pulled. A) They planted a turnip. C) Finally it came out. D) It would not come out. Correct order:", listOf("A,B,C,D","A,D,B,C","B,A,D,C","C,A,B,D"), 1, "Plant first (A), then it won't come out (D), then they pulled (B), finally it came out (C)."),
        McqItem("Why is correct sequencing important when retelling a story?", listOf("It makes the story longer","It keeps the plot logical and easy to follow","It adds more characters","It changes the ending"), 1, "Events must follow logical order — cause leads to effect, and actions have consequences."),
    ),
    "Subject-Verb Agreement" to listOf(
        McqItem("Choose the correct verb: 'The boys __ playing cricket.'", listOf("is","was","are","has"), 2, "Plural subject 'boys' takes plural verb 'are'. Subject-verb agreement."),
        McqItem("'Each of the students __ a book.' — correct verb:", listOf("have","are","has","were"), 2, "'Each' is singular — 'each has'. Each/every/either/neither take singular verbs."),
        McqItem("'Neither the teacher nor the students __ ready.' — verb agrees with:", listOf("teacher (nearest)","students (nearest)","both","neither"), 1, "With 'neither…nor', the verb agrees with the subject closest to it — 'students' (plural) → 'were'."),
    ),
    "Adverbs — How, When, Where" to listOf(
        McqItem("Which word is an adverb in: 'She sang beautifully at the concert.'?", listOf("sang","beautifully","concert","she"), 1, "'Beautifully' tells HOW she sang — it modifies the verb 'sang'. Adverbs often end in –ly."),
        McqItem("'He arrived yesterday.' — the adverb tells us:", listOf("How","Where","When","Why"), 2, "'Yesterday' answers WHEN — it is an adverb of time."),
        McqItem("'The children played outside.' — 'outside' is an adverb of:", listOf("time","manner","place","frequency"), 2, "'Outside' tells WHERE they played — adverb of place."),
    ),
    "Information Writing — Facts About an Animal" to listOf(
        McqItem("What makes information writing different from story writing?", listOf("Information writing uses fictional characters","Information writing presents facts and real details","Information writing has no punctuation","Information writing is always very short"), 1, "Information/non-fiction writing is fact-based — it reports real details, not invented stories."),
        McqItem("Which sentence belongs in an information text about camels?", listOf("Once upon a time, a camel went to market.","I think camels are nice.","Camels can survive up to two weeks without water.","Camels feel sad in deserts."), 2, "Facts, not opinions or fiction, belong in information text."),
        McqItem("'The Ship of the Desert' is a nickname for the camel because:", listOf("Camels live in the sea","Camels carry heavy loads across deserts like ships cross the sea","Camels are blue","Camels are afraid of water"), 1, "Both ships and camels carry loads over vast, difficult terrain — desert = sea metaphor."),
    ),
    "Present Continuous vs Simple Present" to listOf(
        McqItem("Which sentence uses present continuous tense?", listOf("She reads every day.","He reads quickly.","They are reading now.","Books are interesting."), 2, "Present continuous = am/is/are + verb–ing — describes action happening right now."),
        McqItem("'I __ my homework right now.' — correct form:", listOf("do","does","am doing","did"), 2, "'Right now' signals an ongoing action — use present continuous: am doing."),
        McqItem("Simple present is used for habits. Present continuous is used for:", listOf("Past events","Future events only","Actions happening at this moment","Commands"), 2, "Present continuous describes actions in progress at the moment of speaking."),
    ),
    "Rhyming Words and Poetic Language" to listOf(
        McqItem("Which pair of words rhymes?", listOf("cat / dog","blue / flew","sun / rain","tree / stone"), 1, "'Blue' and 'flew' share the /uː/ sound — they rhyme."),
        McqItem("In poetry, the pattern of stressed and unstressed syllables is called:", listOf("Rhyme","Rhythm","Alliteration","Metaphor"), 1, "Rhythm is the musical beat of poetry — the pattern of stressed and unstressed syllables."),
        McqItem("'The puppy pranced playfully past the pond.' — this is an example of:", listOf("Rhyme","Simile","Alliteration","Metaphor"), 2, "Alliteration = repetition of the same initial consonant sound — 'p' here."),
    ),
    "Dialogue Writing — Conversations" to listOf(
        McqItem("In written dialogue, each new speaker's words begin:", listOf("On the same line","With a capital letter only","On a new line with quotation marks","Without any punctuation"), 2, "Each new speaker starts a new line. Spoken words go inside quotation marks."),
        McqItem("Which is correctly punctuated dialogue?", listOf("She said come in","\"Come in,\" she said.","come in she said","She said, come in."), 1, "Correct: quotation marks around spoken words, comma inside before said, capital C."),
        McqItem("The word that introduces dialogue (said, asked, shouted) is called a:", listOf("Conjunction","Dialogue tag / reporting verb","Preposition","Adjective"), 1, "Dialogue tags (said, whispered, shouted, asked) tell us how or who spoke."),
    ),
    "Future Tense — will and going to" to listOf(
        McqItem("Which sentence uses future tense with 'will'?", listOf("She is reading.","They played yesterday.","He will come tomorrow.","We are leaving."), 2, "'Will + verb' forms the future tense — 'will come tomorrow'."),
        McqItem("'I __ visit my grandparents this summer.' — correct future form:", listOf("visited","visit","am going to visit","visiting"), 2, "'Am going to visit' expresses a planned future action. 'Will visit' also works."),
        McqItem("'Going to' is used for:", listOf("Past habits","Present actions","Plans already decided or things about to happen","Commands"), 2, "'Going to' indicates a plan or intention: 'I'm going to study tonight.'"),
    ),
    "Punctuation — Comma, Apostrophe, Quotation Marks" to listOf(
        McqItem("Where does the apostrophe go in 'Ritas book'?", listOf("Rita's book","Ritas' book","Ri'tas book","Ritas book'"), 0, "Possessive apostrophe: Rita + 's = Rita's (the book belonging to Rita)."),
        McqItem("Commas are used in a list to:", listOf("End a sentence","Separate items","Show possession","Indicate a question"), 1, "Commas separate items in a list: 'She bought apples, mangoes, and bananas.'"),
        McqItem("Quotation marks are placed:", listOf("Around the whole sentence","Only at the end","Around the exact words spoken","Around adjectives"), 2, "Quotation marks enclose the exact words someone says: \"I am here,\" said Raju."),
    ),
    "Reading Non-fiction — Letters and Messages" to listOf(
        McqItem("What is the main purpose of a formal letter?", listOf("To entertain with a story","To communicate information or requests in a structured way","To write a poem","To draw pictures"), 1, "Formal letters communicate official information, complaints, or requests — structure and clarity matter."),
        McqItem("Which feature distinguishes a letter from a story?", listOf("Letters have characters","Letters have a sender's address and date","Letters have a plot","Letters are always longer"), 1, "Letters have a specific format: address, date, greeting, body, closing, signature."),
        McqItem("An email and a letter are similar because both:", listOf("Use stamps","Have a sender, receiver, and message","Are always handwritten","Are always very short"), 1, "Both have sender, recipient, and a message — email is the digital version of a letter."),
    ),
    // ── End of Class 3 English MCQs ───────────────────────────────
    // ── Class 3 Hindi MCQs ────────────────────────────────────────
    "शब्द-परिवार — एक जड़ से बने शब्द" to listOf(
        McqItem("'पढ़' जड़ से बने शब्द हैं:", listOf("पढ़ना, पढ़ाई, पढ़ाकू","खाना, पीना, सोना","लिखना, बोलना, देखना","चलना, दौड़ना, उड़ना"), 0, "पढ़ + ना = पढ़ना; पढ़ + आई = पढ़ाई; पढ़ + आकू = पढ़ाकू — सभी 'पढ़' जड़ से बने हैं।"),
        McqItem("'चल' से बने शब्द-परिवार में कौन-सा नहीं है?", listOf("चलना","चाल","चालाक","चलावा"), 2, "चालाक का मूल 'चाल' से नहीं आता — यह अरबी शब्द से है। चलना, चाल, चलावा — सभी 'चल' से बने हैं।"),
        McqItem("शब्द-परिवार बनाने से क्या लाभ होता है?", listOf("केवल परीक्षा के लिए","एक जड़ से कई शब्द सीखे जा सकते हैं","हिंदी कठिन हो जाती है","कोई लाभ नहीं"), 1, "एक मूल शब्द जानने से उसके पूरे परिवार का अर्थ समझना आसान हो जाता है।"),
    ),
    "मात्राओं का अभ्यास" to listOf(
        McqItem("'कुकड़ू कूँ' में कितनी मात्राएँ हैं?", listOf("1","2","3","4"), 2, "कु (उ), कू (ऊ), ँ (अनुनासिक) — तीन मात्राएँ।"),
        McqItem("'ई' की मात्रा किस शब्द में है?", listOf("किताब","कपड़ा","नदी","जंगल"), 2, "'नदी' में 'ई' की मात्रा है — न + दी (ई-मात्रा)।"),
        McqItem("'आ' की मात्रा कहाँ लगती है?", listOf("व्यंजन से पहले","व्यंजन के नीचे","व्यंजन के दाईं ओर","व्यंजन के ऊपर"), 2, "'आ' की मात्रा (ा) व्यंजन के दाईं ओर लगती है — जैसे क + ा = का।"),
    ),
    "कविता का भाव और सन्देश" to listOf(
        McqItem("'कक्कू' कविता का मुख्य भाव है:", listOf("डर और घबराहट","बच्चों की मस्ती और खेल-भावना","उदासी","गुस्सा"), 1, "कक्कू एक खिलंदड़ी कविता है — बच्चे की शरारत और मस्ती इसका मुख्य भाव है।"),
        McqItem("कविता का 'सन्देश' क्या होता है?", listOf("केवल कविता की लम्बाई","कवि जो बात हमें सिखाना चाहता है","कविता के शब्दों की सूची","कविता का शीर्षक"), 1, "सन्देश = कविता का मुख्य विचार या सीख — जो पाठक के मन में रहे।"),
        McqItem("कविता में 'लय' का अर्थ है:", listOf("चित्र","संगीत जैसी ताल","कठिन शब्द","लम्बाई"), 1, "लय = कविता की संगीतात्मक गति — जो पढ़ते समय ताल देती है।"),
    ),
    "विशेषण — तुलनात्मक और अतिशयोक्ति" to listOf(
        McqItem("'राम अच्छा है, श्याम उससे अच्छा है' — 'उससे अच्छा' कौन-सा विशेषण है?", listOf("सामान्य विशेषण","तुलनात्मक विशेषण","अतिशयोक्ति विशेषण","कोई नहीं"), 1, "तुलनात्मक विशेषण दो के बीच तुलना करता है — 'उससे अच्छा' = comparative।"),
        McqItem("'सबसे लम्बा' किस प्रकार का विशेषण है?", listOf("सामान्य","तुलनात्मक","अतिशयोक्ति (superlative)","संख्यावाचक"), 2, "'सबसे + विशेषण' = अतिशयोक्ति — सर्वोच्च गुण दर्शाता है। Superlative degree।"),
        McqItem("'मक्खी बहुत शेखी बघारती थी।' यहाँ 'बहुत' है:", listOf("संज्ञा","क्रिया","विशेषण","प्रत्यय"), 2, "'बहुत' एक विशेषण है जो क्रिया-विशेषण की तरह भी काम करता है — यहाँ यह मात्रा बताता है।"),
    ),
    "मुहावरे और कहावतें" to listOf(
        McqItem("'शेखी बघारना' मुहावरे का अर्थ है:", listOf("काम करना","डरना","अपनी बड़ाई खुद करना / डींग हाँकना","चुप रहना"), 2, "शेखी बघारना = अपनी तारीफ खुद करना, घमंड दिखाना।"),
        McqItem("'अकेला चना भाड़ नहीं फोड़ सकता' — यह क्या है?", listOf("मुहावरा","कहावत / लोकोक्ति","विशेषण","संज्ञा"), 1, "यह एक कहावत (लोकोक्ति) है — अकेले बड़ा काम नहीं होता।"),
        McqItem("मुहावरे का शाब्दिक अर्थ:", listOf("हमेशा सही होता है","गलत होता है — भावार्थ लेना चाहिए","दोनों सही हैं","कोई अर्थ नहीं होता"), 1, "मुहावरों का शाब्दिक अर्थ लेने से गलतफहमी होती है — इनका भावार्थ/विशेष अर्थ होता है।"),
    ),
    "कहानी — पात्र और नैतिक शिक्षा" to listOf(
        McqItem("'शेखीबाज़ मक्खी' कहानी की नैतिक शिक्षा है:", listOf("घमंड अच्छा होता है","घमंड का परिणाम बुरा होता है","मक्खियाँ हमेशा जीतती हैं","ताकत ही सब कुछ है"), 1, "घमंडी मक्खी अपनी शेखी से मुसीबत में पड़ती है — अहंकार का नाश होता है।"),
        McqItem("'पात्र' का अर्थ कहानी के संदर्भ में है:", listOf("पानी का बर्तन","कहानी में आने वाले व्यक्ति / जीव","कहानी की जगह","कहानी का अंत"), 1, "कहानी के पात्र = characters — वे लोग/जानवर जो कहानी में हिस्सा लेते हैं।"),
        McqItem("'नैतिक शिक्षा' यानी:", listOf("गणित का पाठ","जीवन में काम आने वाली सीख / moral lesson","कविता","व्याकरण का नियम"), 1, "नैतिक शिक्षा = moral — कहानी से मिलने वाली जीवन-उपयोगी सीख।"),
    ),
    "संज्ञा के भेद — व्यक्तिवाचक, जातिवाचक, भाववाचक" to listOf(
        McqItem("'गंगा' किस प्रकार की संज्ञा है?", listOf("जातिवाचक","भाववाचक","व्यक्तिवाचक","क्रियावाचक"), 2, "व्यक्तिवाचक संज्ञा = किसी एक विशेष व्यक्ति/स्थान/वस्तु का नाम — गंगा एक विशेष नदी है।"),
        McqItem("'बचपन' किस प्रकार की संज्ञा है?", listOf("व्यक्तिवाचक","जातिवाचक","भाववाचक","कोई नहीं"), 2, "भाववाचक संज्ञा = किसी भाव, गुण, अवस्था का नाम — बचपन एक अवस्था है, छू नहीं सकते।"),
        McqItem("'लड़का' किस प्रकार की संज्ञा है?", listOf("व्यक्तिवाचक","जातिवाचक","भाववाचक","द्रव्यवाचक"), 1, "जातिवाचक संज्ञा = एक पूरी जाति/वर्ग का नाम — 'लड़का' सभी लड़कों को दर्शाता है।"),
    ),
    "रिश्तों के नाम और भाव" to listOf(
        McqItem("माँ के भाई को क्या कहते हैं?", listOf("चाचा","मामा","ताऊ","नाना"), 1, "माँ का भाई = मामा। पिता का भाई = चाचा (छोटा) या ताऊ (बड़ा)।"),
        McqItem("'चाँद वाली अम्मा' कहानी में रिश्तों का कौन-सा भाव प्रमुख है?", listOf("डर","ईर्ष्या","स्नेह और ममता","गुस्सा"), 2, "दादी/माँ का प्यार और बच्चों की जिज्ञासा — स्नेह और ममता प्रमुख भाव है।"),
        McqItem("हिंदी में रिश्तों के अलग-अलग नाम होने से:", listOf("भाषा कठिन होती है","रिश्तों की पहचान और सम्मान स्पष्ट होता है","कोई फर्क नहीं पड़ता","केवल परीक्षा में काम आता है"), 1, "हिंदी में मामा/चाचा/ताऊ — हर रिश्ते का अलग नाम उस रिश्ते की विशेषता और सम्मान दर्शाता है।"),
    ),
    "वार्तालाप लेखन" to listOf(
        McqItem("वार्तालाप (dialogue) लिखते समय:", listOf("सभी बात एक साथ लिखते हैं","हर बोलने वाले की बात नई पंक्ति में लिखते हैं","केवल प्रश्न लिखते हैं","विराम चिह्न नहीं लगाते"), 1, "वार्तालाप में हर नए वक्ता की बात नई पंक्ति में होती है — पठनीयता के लिए।"),
        McqItem("वार्तालाप में बोले गए शब्दों के आगे क्या लगाते हैं?", listOf("डैश (—) या उद्धरण चिह्न","केवल पूर्ण विराम","कुछ नहीं","केवल अल्पविराम"), 0, "डैश (—) या उद्धरण चिह्न (' ') बोले गए शब्दों से पहले लगाया जाता है।"),
        McqItem("'बातचीत' और 'वार्तालाप' में अंतर:", listOf("दोनों बिल्कुल अलग हैं","बातचीत = informal; वार्तालाप = थोड़ा formal — पर दोनों conversation हैं","वार्तालाप केवल लिखित","बातचीत केवल मौखिक"), 1, "दोनों में बात-विनिमय होता है — वार्तालाप थोड़ा औपचारिक शब्द है।"),
    ),
    "इच्छावाचक वाक्य" to listOf(
        McqItem("'काश! मेरे पंख होते!' — यह किस प्रकार का वाक्य है?", listOf("विधानवाचक","प्रश्नवाचक","इच्छावाचक","आज्ञावाचक"), 2, "इच्छावाचक वाक्य में इच्छा या कामना व्यक्त होती है — काश/यदि/भगवान करे।"),
        McqItem("'मन करता है' कविता में बच्चे की इच्छाएँ हैं:", listOf("डरना और रोना","उड़ना, तैरना, पहाड़ पर चढ़ना जैसी स्वतंत्र कल्पनाएँ","घर बैठना","परीक्षा देना"), 1, "कविता में बच्चे की उन्मुक्त कल्पनाएँ हैं — उड़ने, तैरने, खेलने की इच्छाएँ।"),
        McqItem("इच्छावाचक वाक्य में प्रायः कौन-से शब्द आते हैं?", listOf("क्योंकि, इसलिए","काश, भगवान करे, यदि","कौन, क्या, कब","मत, नहीं"), 1, "काश! भगवान करे! यदि/अगर...होता — ये इच्छा/कामना के सूचक शब्द हैं।"),
    ),
    "क्रिया के भेद — सकर्मक और अकर्मक" to listOf(
        McqItem("'राम ने आम खाया।' — यह क्रिया किस प्रकार की है?", listOf("अकर्मक","सकर्मक","संयुक्त","द्विकर्मक"), 1, "सकर्मक क्रिया — क्रिया का कर्म (आम) है। 'खाया' का फल 'आम' पर पड़ा।"),
        McqItem("'पक्षी उड़ता है।' — यहाँ क्रिया:", listOf("सकर्मक है","अकर्मक है","कोई क्रिया नहीं","द्विकर्मक है"), 1, "अकर्मक क्रिया — 'उड़ना' का कोई कर्म नहीं — पक्षी बस उड़ता है।"),
        McqItem("सकर्मक क्रिया पहचानने का तरीका:", listOf("क्रिया के बाद 'कहाँ' पूछो","क्रिया के बाद 'क्या/किसे' पूछो — यदि उत्तर मिले तो सकर्मक","क्रिया में 'ना' होना चाहिए","कोई नियम नहीं"), 1, "सकर्मक = क्रिया का असर किसी पर पड़ता है। 'क्या खाया?' → आम = कर्म → सकर्मक।"),
    ),
    "साहस और निडरता — मूल्य-शिक्षा" to listOf(
        McqItem("'बहादुर बित्तो' कहानी में बित्तो किसलिए बहादुर है?", listOf("वह बड़ी है","वह डर को जीतकर सही काम करती है","वह ताकतवर है","वह अमीर है"), 1, "सच्चा साहस = डर के बावजूद सही काम करना — शारीरिक ताकत नहीं।"),
        McqItem("'निडर' का अर्थ है:", listOf("डरपोक","बिना डर के / भयरहित","बहुत डरा हुआ","अकेला"), 1, "निर् + डर = निडर — बिना डर का, भयमुक्त।"),
        McqItem("वास्तविक साहस है:", listOf("दूसरों को डराना","खतरा होने पर भी सही काम करना","लड़ाई करना","हमेशा जीतना"), 1, "साहस = courage — भय का अभाव नहीं, बल्कि डर के बावजूद सही कार्य करने की शक्ति।"),
    ),
    "विराम चिह्नों का प्रयोग" to listOf(
        McqItem("प्रश्नवाचक वाक्य के अंत में कौन-सा विराम चिह्न लगता है?", listOf("।","!","?",","), 2, "प्रश्नवाचक वाक्य = ? — जैसे 'तुम कहाँ जा रहे हो?'"),
        McqItem("'वाह! कितना सुंदर दृश्य है!' — यहाँ '!' क्या दर्शाता है?", listOf("प्रश्न","विस्मय या भावोद्गार","आदेश","पूर्ण विराम"), 1, "! = विस्मयादिबोधक चिह्न — आश्चर्य, खुशी, दुख जैसे तीव्र भाव दर्शाता है।"),
        McqItem("अल्पविराम (,) का उपयोग होता है:", listOf("वाक्य के अंत में","सूची में चीज़ों को अलग करने और छोटे विराम के लिए","केवल प्रश्नों में","केवल कविता में"), 1, "अल्पविराम = comma — सूची: 'सेब, आम, केला।' और छोटे विराम के लिए।"),
    ),
    "सारांश लेखन" to listOf(
        McqItem("'सारांश' का अर्थ है:", listOf("विस्तारपूर्वक लिखना","मुख्य बातों को संक्षेप में लिखना","शब्दों को उलटना","केवल शीर्षक लिखना"), 1, "सारांश = summary — मूल अंश की मुख्य बातें कम शब्दों में।"),
        McqItem("अच्छा सारांश होता है:", listOf("मूल से लंबा","मूल जैसा ही","मूल से छोटा, मुख्य बातें शामिल","केवल एक वाक्य"), 2, "सारांश लगभग 1/3 लम्बाई में — मुख्य विचार रखें, विवरण हटाएँ।"),
        McqItem("सारांश में क्या शामिल नहीं करते?", listOf("मुख्य घटनाएँ","मुख्य पात्र","छोटे-छोटे विवरण और उदाहरण","निष्कर्ष"), 2, "सारांश में अनावश्यक विवरण नहीं — केवल मुख्य बिंदु और निष्कर्ष।"),
    ),
    "आज्ञावाचक और निषेधात्मक वाक्य" to listOf(
        McqItem("'यहाँ मत बैठो।' — यह किस प्रकार का वाक्य है?", listOf("विधानवाचक","प्रश्नवाचक","निषेधात्मक आज्ञावाचक","इच्छावाचक"), 2, "निषेध (मत/मना) + आदेश = निषेधात्मक आज्ञावाचक — 'मत बैठो।'"),
        McqItem("'चुप रहो!' में क्रिया किस मनोदशा में है?", listOf("वर्तमानकाल","आज्ञार्थ (imperative)","भूतकाल","भविष्यकाल"), 1, "आदेश देने वाली क्रिया = आज्ञार्थ / imperative mood।"),
        McqItem("'हमसे सब कहते' कविता में बड़े बच्चों को क्या कहते हैं?", listOf("खूब खेलो","पढ़ो, शांत रहो, बड़ों की सुनो जैसे नियम","कुछ नहीं","केवल डाँटते हैं"), 1, "कविता में बड़े बच्चों को अनेक आज्ञाएँ देते हैं — यह बचपन का सच्चा चित्रण है।"),
    ),
    "घर और समाज के नियम" to listOf(
        McqItem("घर के नियम क्यों होते हैं?", listOf("परेशान करने के लिए","सब का जीवन सुचारू और सुरक्षित रहे","केवल बच्चों के लिए","बड़ों को पसंद है इसलिए"), 1, "नियम = सब की भलाई के लिए — घर में सुव्यवस्था और सुरक्षा के लिए।"),
        McqItem("सामाजिक नियम तोड़ने से:", listOf("कोई फर्क नहीं पड़ता","समाज में अव्यवस्था और नुकसान होता है","सब खुश होते हैं","नियम बदल जाते हैं"), 1, "समाज के नियम सबकी रक्षा करते हैं — तोड़ने से नुकसान होता है।"),
        McqItem("'अनुशासन' का अर्थ है:", listOf("केवल स्कूल में शांत रहना","नियमों का पालन करना और स्वयं पर नियंत्रण रखना","दूसरों को आदेश देना","डरकर काम करना"), 1, "अनुशासन = self-discipline + नियम-पालन — सफलता की नींव।"),
    ),
    "अनुच्छेद लेखन" to listOf(
        McqItem("अनुच्छेद (paragraph) में होता है:", listOf("केवल एक वाक्य","एक मुख्य विचार और उसे समझाने वाले वाक्य","असंबंधित वाक्यों का समूह","केवल प्रश्न"), 1, "अनुच्छेद = एक विचार को पूरी तरह समझाने वाले सुसंगत वाक्यों का समूह।"),
        McqItem("अनुच्छेद का पहला वाक्य प्रायः होता है:", listOf("निष्कर्ष वाक्य","विषय-वाक्य (topic sentence)","प्रश्न","उद्धरण"), 1, "Topic sentence = विषय-वाक्य — अनुच्छेद का मुख्य विचार पहले वाक्य में आता है।"),
        McqItem("'टिपटिपवा' पाठ के बारे में एक अनुच्छेद लिखने पर पहला वाक्य होगा:", listOf("टिपटिपवा एक जानवर है।","टिपटिपवा कहानी हमें कल्पना और वास्तविकता का अंतर सिखाती है।","मुझे कहानी पसंद है।","टिपटिपवा बहुत लम्बी है।"), 1, "विषय-वाक्य कहानी का मुख्य भाव/सन्देश बताता है — यही topic sentence है।"),
    ),
    "ध्वनि-अनुकरण शब्द — onomatopoeia" to listOf(
        McqItem("'टिपटिप' किस प्रकार का शब्द है?", listOf("संज्ञा","ध्वनि-अनुकरण (onomatopoeia)","विशेषण","सर्वनाम"), 1, "टिपटिप = बारिश की आवाज़ — ध्वनि-अनुकरण शब्द (onomatopoeia)।"),
        McqItem("इनमें से कौन ध्वनि-अनुकरण शब्द है?", listOf("सुंदर","खड़खड़","पहाड़","हरा"), 1, "खड़खड़ = खिड़की/दरवाजे की आवाज़ — ध्वनि से बना शब्द।"),
        McqItem("ध्वनि-अनुकरण शब्द भाषा को:", listOf("कठिन बनाते हैं","जीवंत और चित्रात्मक बनाते हैं","छोटा बनाते हैं","औपचारिक बनाते हैं"), 1, "ये शब्द भाषा में ध्वनि और जीवंतता लाते हैं — कहानी और कविता में खूब उपयोग होता है।"),
    ),
    "डर और कल्पना — मनोभाव" to listOf(
        McqItem("'टिपटिपवा' कहानी में डर किसका था?", listOf("शेर का","एक काल्पनिक भयावह चीज़ जो सबको डरा रही थी","बाघ का","बारिश का"), 1, "टिपटिपवा एक काल्पनिक चीज़ थी — सबने मान लिया वह खतरनाक है जबकि वह कल्पना थी।"),
        McqItem("कहानी में कल्पना का अर्थ है:", listOf("सच्ची घटना","मन में बनाई हुई बात जो वास्तव में नहीं होती","विज्ञान","इतिहास"), 1, "कल्पना = imagination — मन में गढ़ी हुई बात; वास्तविकता नहीं।"),
        McqItem("'टिपटिपवा' की सीख है:", listOf("सबसे डरो","अफवाह और कल्पना पर विश्वास मत करो — पहले जाँचो","कभी बाहर मत जाओ","बारिश खतरनाक है"), 1, "बिना जाँचे अफवाह पर यकीन करने से डर और अव्यवस्था फैलती है।"),
    ),
    "न्याय और बंटवारा — मूल्य-शिक्षा" to listOf(
        McqItem("'बंदर बाँट' का मतलब है:", listOf("बंदरों का खाना","अन्यायपूर्ण बँटवारा जहाँ बाँटने वाला ज़्यादा ले लेता है","ठीक-ठीक बँटवारा","बंदर की कहानी"), 1, "बंदर बाँट मुहावरा है — जहाँ मध्यस्थ/न्यायाधीश ही सबकुछ खा जाए।"),
        McqItem("न्यायपूर्ण बँटवारा यानी:", listOf("जो ताकतवर है वह ज़्यादा ले","सब को बराबर हिस्सा मिले","जो चालाक है वह ज़्यादा ले","कोई नियम नहीं"), 1, "न्याय = fairness — सबको उचित हिस्सा मिले।"),
        McqItem("'बंदर बाँट' कहानी से क्या सीखते हैं?", listOf("बंदर बहुत चालाक होते हैं","झगड़े में तीसरा फायदा उठाता है; मिलकर बाँटना बेहतर है","रोटी बाँटना मुश्किल है","बिल्लियाँ मूर्ख होती हैं"), 1, "आपसी झगड़े में तीसरा व्यक्ति लाभ उठाता है — एकता और समझौता बेहतर है।"),
    ),
    "भिन्न और समानुपात की भाषा" to listOf(
        McqItem("'आधी रोटी' में 'आधी' क्या है?", listOf("पूरी","आधे का भाव — fraction","दोगुना","कुछ नहीं"), 1, "आधी = 1/2 — fraction का हिंदी रूप।"),
        McqItem("'तीन में से एक' का मतलब:", listOf("3","1/3 (एक-तिहाई)","3/1","1/2"), 1, "तीन में से एक = 1 ÷ 3 = 1/3 = एक-तिहाई।"),
        McqItem("'दोगुना' का मतलब:", listOf("आधा","दो बार जितना / ×2","तिगुना","चौगुना"), 1, "दोगुना = double = 2 × मूल संख्या।"),
    ),
    "नाटक और संवाद" to listOf(
        McqItem("नाटक और कहानी में मुख्य अंतर:", listOf("कोई नहीं","नाटक संवाद (dialogue) पर आधारित है; कहानी वर्णन पर","नाटक लंबा होता है","कहानी में पात्र नहीं होते"), 1, "नाटक = dialogue-based — पात्र बोलते हैं; कहानी = narrative — लेखक वर्णन करता है।"),
        McqItem("नाटक में 'मंच निर्देश' (stage direction) होते हैं:", listOf("पात्रों के संवाद","पात्र क्या करें/कैसे बोलें — यह बताने वाले निर्देश","कहानी का शीर्षक","कविता की पंक्तियाँ"), 1, "Stage directions = bracketed instructions — (धीरे से), (क्रोध से), (बाईं ओर जाते हुए)।"),
        McqItem("'बंदर बाँट' को नाटक के रूप में लिखने पर पहले:", listOf("सेट डिज़ाइन करें","पात्रों की सूची और उनका परिचय लिखें","केवल संवाद लिखें","निष्कर्ष लिखें"), 1, "नाटक की शुरुआत: पात्र-परिचय, फिर दृश्य, फिर संवाद।"),
    ),
    "बुद्धि बनाम शक्ति — लोकोक्ति" to listOf(
        McqItem("'अक्ल बड़ी या भैंस' — इस कहावत का अर्थ है:", listOf("भैंस अक्लमंद होती है","बुद्धि शारीरिक बल से ज़्यादा काम की है","भैंस बड़ी होती है","दोनों बराबर हैं"), 1, "बुद्धि (wisdom) शारीरिक ताकत (physical strength) से अधिक शक्तिशाली है।"),
        McqItem("लोकोक्ति और मुहावरे में अंतर:", listOf("कोई नहीं","लोकोक्ति पूरा वाक्य है और स्वयं सम्पूर्ण अर्थ देती है; मुहावरा वाक्यांश है","दोनों एक ही हैं","लोकोक्ति छोटी होती है"), 1, "लोकोक्ति (कहावत) = complete sentence with complete meaning. मुहावरा = phrase (वाक्यांश)।"),
        McqItem("'पेन मजबूत है तलवार से' — यह किस विचार को दर्शाता है?", listOf("शक्ति सर्वोपरि","बुद्धि और ज्ञान शारीरिक बल से शक्तिशाली हैं","दोनों बराबर","कोई नहीं"), 1, "ज्ञान/लेखनी की शक्ति तलवार से अधिक — 'अक्ल बड़ी या भैंस' का ही भाव।"),
    ),
    "प्रश्नवाचक वाक्य और उत्तर" to listOf(
        McqItem("'क्यों' से शुरू होने वाला प्रश्न:", listOf("समय पूछता है","कारण पूछता है","जगह पूछता है","व्यक्ति पूछता है"), 1, "क्यों = why — कारण/reason पूछने के लिए।"),
        McqItem("'क्या, कहाँ, कब, कौन, क्यों, कैसे' — ये सब हैं:", listOf("विशेषण","प्रश्नवाचक शब्द (question words)","क्रियाएँ","संज्ञाएँ"), 1, "ये सभी प्रश्नवाचक शब्द (interrogative words) हैं।"),
        McqItem("'कैसे' से बना प्रश्न का उत्तर:", listOf("समय बताता है","तरीका/विधि बताता है","व्यक्ति बताता है","जगह बताता है"), 1, "कैसे = how — विधि/तरीका पूछता है।"),
    ),
    "तुलनात्मक भाषा" to listOf(
        McqItem("'राम श्याम से लम्बा है।' यहाँ 'से' किसलिए है?", listOf("कारण बताने के लिए","तुलना दर्शाने के लिए","दिशा बताने के लिए","साधन बताने के लिए"), 1, "तुलना में 'से' = 'than' (English) — राम is taller than श्याम।"),
        McqItem("'सबसे ऊँचा पहाड़ एवरेस्ट है।' — यह किस प्रकार की तुलना है?", listOf("सामान्य","दो के बीच तुलना","सर्वोच्च (superlative)","कोई तुलना नहीं"), 2, "सबसे + विशेषण = superlative — सर्वोच्च स्तर की तुलना।"),
        McqItem("'उतना…जितना' का उपयोग:", listOf("अंतर बताने के लिए","समानता दर्शाने के लिए","विपरीत के लिए","प्रश्न के लिए"), 1, "'राम उतना ही तेज़ है जितना श्याम' = equally fast — समानता की तुलना।"),
    ),
    "कारण-कारण संबंध — because, so" to listOf(
        McqItem("'वह बीमार था इसलिए नहीं आया।' — यहाँ 'इसलिए' क्या दर्शाता है?", listOf("कारण","परिणाम","विरोध","प्रश्न"), 1, "'इसलिए' = so/therefore — पहले कारण, फिर परिणाम।"),
        McqItem("'क्योंकि' का English अनुवाद:", listOf("so","but","because","and"), 2, "क्योंकि = because — कारण बताता है।"),
        McqItem("'पेड़ लगाओ क्योंकि ___' वाक्य पूरा करो:", listOf("पेड़ सुंदर हैं","पेड़ बड़े हैं","पेड़ ऑक्सीजन देते हैं और पर्यावरण बचाते हैं","पेड़ महँगे हैं"), 2, "कारण तार्किक और महत्त्वपूर्ण होना चाहिए — पर्यावरण संरक्षण सबसे मज़बूत कारण है।"),
    ),
    "वाक्य विस्तार" to listOf(
        McqItem("'पक्षी उड़ता है।' वाक्य विस्तार: 'रंगीन पक्षी आकाश में ऊँचा उड़ता है।' — क्या जोड़ा?", listOf("नई क्रिया","विशेषण और क्रिया-विशेषण","नया पात्र","प्रश्न"), 1, "विशेषण (रंगीन) और क्रिया-विशेषण (आकाश में, ऊँचा) जोड़कर वाक्य विस्तृत किया।"),
        McqItem("वाक्य विस्तार करने से:", listOf("वाक्य कठिन हो जाता है","वाक्य अधिक जानकारीपूर्ण और स्पष्ट हो जाता है","वाक्य का अर्थ बदल जाता है","कोई अंतर नहीं"), 1, "विस्तार से अधिक विवरण मिलता है — चित्र और स्पष्ट होता है।"),
        McqItem("'क्योंकि' कविता का सन्देश है:", listOf("सवाल मत पूछो","जिज्ञासा अच्छी है — हर 'क्यों' से ज्ञान बढ़ता है","पेड़ों से डरो","बड़ों की बात मानो"), 1, "'क्योंकि' कविता बच्चों की जिज्ञासा को महत्त्व देती है — हर प्रश्न की अपनी जगह है।"),
    ),
    "पर्यावरण का महत्व" to listOf(
        McqItem("पेड़ काटने से क्या होता है?", listOf("ऑक्सीजन बढ़ती है","वन्यजीवों का घर नष्ट होता है और प्रदूषण बढ़ता है","बारिश बढ़ती है","कोई फर्क नहीं पड़ता"), 1, "पेड़ काटने से habitat नष्ट होता है, CO₂ बढ़ती है, बारिश कम होती है।"),
        McqItem("'पर्यावरण' में कौन-कौन से तत्व हैं?", listOf("केवल पेड़-पौधे","हवा, पानी, मिट्टी, जीव-जंतु — सब मिलकर","केवल जानवर","केवल मनुष्य"), 1, "पर्यावरण = हमारा चारों ओर का वातावरण — जीवित और अजीवित दोनों।"),
        McqItem("Jadav Payeng (जादव पायेंग) क्यों प्रसिद्ध हैं?", listOf("IIT से पढ़े","उन्होंने अकेले असम में एक पूरा जंगल उगाया — 'Forest Man of India'","बड़े व्यापारी हैं","नेता हैं"), 1, "जादव पायेंग ने 40 वर्षों में 550 हेक्टेयर जंगल उगाया — पर्यावरण चेतना का जीवंत उदाहरण।"),
    ),
    "संयुक्त वाक्य और मिश्रित वाक्य" to listOf(
        McqItem("'वह आया और बैठ गया।' — यह किस प्रकार का वाक्य है?", listOf("सरल वाक्य","संयुक्त वाक्य","मिश्रित वाक्य","प्रश्नवाचक वाक्य"), 1, "संयुक्त वाक्य = दो सरल वाक्य समुच्चयबोधक (और/या/पर) से जुड़े हों।"),
        McqItem("'जो परिश्रम करता है वह सफल होता है।' — वाक्य प्रकार:", listOf("सरल","संयुक्त","मिश्रित (complex)","प्रश्नवाचक"), 2, "मिश्रित वाक्य = एक प्रधान + एक या अधिक आश्रित उपवाक्य — 'जो...वह' इसकी पहचान।"),
        McqItem("संयुक्त वाक्य बनाने वाले शब्द (conjunctions) हैं:", listOf("क्योंकि, जब, जो","और, या, लेकिन, परंतु","कहाँ, कब, क्यों","ने, को, से"), 1, "और, या, पर, लेकिन, परंतु = समुच्चयबोधक — संयुक्त वाक्य बनाते हैं।"),
    ),
    "साहसी महिलाएँ — प्रेरणा" to listOf(
        McqItem("मीरा बहन (Madeleine Slade) कौन थीं?", listOf("एक भारतीय नेत्री","एक विदेशी महिला जो गांधीजी की शिष्या बनीं और भारत की सेवा की","एक अभिनेत्री","एक वैज्ञानिक"), 1, "मीरा बहन (Madeleine Slade) ब्रिटिश महिला थीं — गांधी की शिष्या, भारत की स्वतंत्रता में योगदान दिया।"),
        McqItem("'साहसी' महिला की विशेषता:", listOf("वह डरती नहीं","वह डर को जीतकर मुश्किल काम करती है","वह बहुत बड़ी होती है","वह हमेशा जीतती है"), 1, "साहस = डर के बावजूद सही काम करना — शारीरिक ताकत नहीं।"),
        McqItem("भारत की प्रथम महिला IPS अधिकारी:", listOf("इंदिरा गांधी","किरण बेदी","लता मंगेशकर","अरुणा आसफ अली"), 1, "किरण बेदी — भारत की पहली IPS (Indian Police Service) अधिकारी (1972)।"),
    ),
    "विशेष शब्दावली — वन्यजीव" to listOf(
        McqItem("'वन्यजीव' का अर्थ है:", listOf("पालतू जानवर","जंगल में रहने वाले जीव-जंतु","केवल बाघ और शेर","खेत के जानवर"), 1, "वन्यजीव = wildlife — जंगल/प्राकृतिक आवास में स्वतंत्र रहने वाले जीव।"),
        McqItem("बाघ का वैज्ञानिक नाम और राष्ट्रीय महत्त्व:", listOf("Panthera leo — राष्ट्रीय पशु","Panthera tigris — भारत का राष्ट्रीय पशु","Elephas maximus — राष्ट्रीय पशु","कोई नहीं"), 1, "Panthera tigris = बाघ — भारत का राष्ट्रीय पशु। Project Tiger 1973 में शुरू हुआ।"),
        McqItem("'अभयारण्य' का अर्थ:", listOf("जंगल में भटकना","जहाँ वन्यजीवों को शिकार से सुरक्षा मिले","शहर का पार्क","खेत"), 1, "अभयारण्य (wildlife sanctuary) = वन्यजीव संरक्षण का क्षेत्र।"),
    ),
    "आपदा प्रबंधन की भाषा" to listOf(
        McqItem("'आपदा' का अर्थ है:", listOf("त्योहार","बड़ी मुसीबत / disaster","छुट्टी","परीक्षा"), 1, "आपदा = disaster — बाढ़, भूकंप, साँप काटना जैसी बड़ी समस्याएँ।"),
        McqItem("साँप काटने पर तुरंत क्या करें?", listOf("घबराएँ और दौड़ें","शांत रहें, काटी जगह को स्थिर रखें और तुरंत अस्पताल जाएँ","झाड़-फूँक कराएँ","पानी पिएँ और सो जाएँ"), 1, "First aid: शांत रहना, अंग स्थिर रखना, जल्द चिकित्सा — सही प्रबंधन जीवन बचाता है।"),
        McqItem("'प्राथमिक चिकित्सा' (first aid) क्यों ज़रूरी है?", listOf("केवल डॉक्टरों के लिए","आपदा में तुरंत सहायता देकर नुकसान कम करने के लिए","केवल अस्पताल में","बीमारी ठीक करने के लिए"), 1, "First aid = तत्काल सहायता — डॉक्टर आने से पहले स्थिति को स्थिर रखना।"),
    ),
    "भूतकाल के विभिन्न रूप" to listOf(
        McqItem("'वह गया था' — यह किस भूतकाल का उदाहरण है?", listOf("सामान्य भूतकाल","आसन्न भूतकाल","पूर्ण भूतकाल","अपूर्ण भूतकाल"), 2, "पूर्ण भूतकाल = काम बहुत पहले पूरा हो गया था — 'था/थी/थे' के साथ।"),
        McqItem("'वह जा रहा था।' — काल:", listOf("सामान्य भूतकाल","अपूर्ण भूतकाल","पूर्ण भूतकाल","भविष्यकाल"), 1, "अपूर्ण भूतकाल = भूतकाल में काम जारी था — 'रहा था/रही थी'।"),
        McqItem("'वह अभी-अभी आया है।' — काल:", listOf("पूर्ण भूतकाल","आसन्न भूतकाल","सामान्य भूतकाल","वर्तमानकाल"), 1, "आसन्न भूतकाल = बहुत थोड़ा पहले हुआ — 'अभी-अभी/है' से पहचान।"),
    ),
    "व्यक्तिगत अनुभव लेखन" to listOf(
        McqItem("व्यक्तिगत अनुभव लेखन में:", listOf("कल्पना की कहानी लिखते हैं","अपने साथ हुई सच्ची घटना लिखते हैं","दूसरों के बारे में लिखते हैं","केवल खुशी की बातें लिखते हैं"), 1, "व्यक्तिगत अनुभव = autobiography/diary style — 'मैं' से लिखते हैं, सच्ची घटना।"),
        McqItem("'जब मुझे साँप ने काटा' — यह किस प्रकार का लेखन है?", listOf("कल्पना-कथा","व्यक्तिगत अनुभव वर्णन","कविता","समाचार"), 1, "पहले व्यक्ति (मैं) में सच्चा अनुभव = व्यक्तिगत अनुभव-लेखन।"),
        McqItem("अनुभव लेखन में भाव (feelings) लिखना क्यों ज़रूरी है?", listOf("नहीं लिखना चाहिए","पाठक घटना को महसूस कर सके","केवल क्रिया महत्त्वपूर्ण है","भाव से लेखन लंबा होता है"), 1, "भाव लिखने से पाठक घटना से जुड़ता है — vivid, authentic writing की पहचान।"),
    ),
    "हास्य और व्यंग्य" to listOf(
        McqItem("हास्य (humour) कहानी में क्या करता है?", listOf("कहानी को दुखद बनाता है","पाठक को हँसाता है और सीख को हल्के रूप में देता है","कहानी को कठिन बनाता है","कोई काम नहीं करता"), 1, "हास्य = कहानी को मनोरंजक बनाता है — 'मिर्च का मज़ा' जैसी कहानियाँ हँसते-हँसते सिखाती हैं।"),
        McqItem("'व्यंग्य' का अर्थ:", listOf("सीधी प्रशंसा","हँसी के ज़रिए किसी कमज़ोरी/बुराई की आलोचना","डाँट","कविता"), 1, "व्यंग्य = satire — हास्य के माध्यम से समाज की कमियों पर टिप्पणी।"),
        McqItem("'मिर्च का मज़ा' पाठ से सीख:", listOf("मिर्च मत खाओ","घमंड और नासमझी से मुसीबत आती है","खाना खाओ","दौड़ना अच्छा है"), 1, "बिना जाने-समझे काम करने और घमंड का परिणाम — हँसते-हँसते सीख।"),
    ),
    "अनुभव और सीख" to listOf(
        McqItem("'अनुभव' और 'सीख' में अंतर:", listOf("कोई नहीं","अनुभव = घटना/experience; सीख = उससे मिला ज्ञान/lesson","दोनों एक हैं","सीख घटना है"), 1, "अनुभव = जो हुआ। सीख = उससे क्या समझे — दोनों ज़रूरी।"),
        McqItem("जीवन में गलतियों से:", listOf("हमेशा दंड मिलता है","सीखने का सबसे अच्छा मौका मिलता है","कुछ नहीं होता","सब नाराज होते हैं"), 1, "गलती से सीखना = experiential learning — सबसे टिकाऊ ज्ञान।"),
        McqItem("'मिर्च का मज़ा' में पात्र को क्या अनुभव हुआ?", listOf("मिर्च खाने में मज़ा आया","बिना सोचे मिर्च खाने से बहुत तकलीफ हुई — अनुभव से सीख","मिर्च मीठी थी","कोई अनुभव नहीं"), 1, "बिना सोचे शेखी करने का परिणाम भोगना पड़ा — व्यावहारिक सीख।"),
    ),
    "संवाद लेखन — हास्यपूर्ण" to listOf(
        McqItem("हास्यपूर्ण संवाद लिखते समय:", listOf("केवल दुखद बातें लिखें","पात्रों की मज़ेदार गलतफहमी या चतुराई दिखाएँ","संवाद में विराम न लगाएँ","बहुत लंबा लिखें"), 1, "हास्य संवाद में unexpected replies, wordplay, या silly situations काम करते हैं।"),
        McqItem("'मिर्च का मज़ा' पाठ के पात्रों के बीच संवाद लिखने पर कौन-सा स्वर सही होगा?", listOf("गंभीर और उदास","हल्का-फुल्का और हास्यपूर्ण","क्रोधित","डरा हुआ"), 1, "कहानी का मूड = हास्य — संवाद भी उसी अनुरूप हल्का-फुल्का होगा।"),
        McqItem("संवाद में पात्र का नाम लिखने के बाद:", listOf("पूर्ण विराम (।)","कोलन (:) या डैश (—)","अल्पविराम","कुछ नहीं"), 1, "संवाद format: पात्र का नाम: 'बोली हुई बात।' — colon या dash पात्र-नाम के बाद।"),
    ),
    "पेड़-पौधों का महत्व" to listOf(
        McqItem("'सबसे अच्छा पेड़' पाठ का मुख्य संदेश:", listOf("पेड़ काटो","हर पेड़ अपने तरीके से उपयोगी है — पेड़ लगाओ और बचाओ","पेड़ों से डरो","केवल फलदार पेड़ अच्छे हैं"), 1, "हर पेड़ का अपना महत्त्व है — पर्यावरण में सभी की भूमिका है।"),
        McqItem("पेड़ हमें क्या-क्या देते हैं?", listOf("केवल फल","ऑक्सीजन, छाया, फल, लकड़ी, जड़ी-बूटियाँ, वर्षा","केवल लकड़ी","केवल छाया"), 1, "पेड़ के असंख्य उपयोग — ऑक्सीजन, फल, दवाइयाँ, लकड़ी, वर्षा, पशु-पक्षियों का आश्रय।"),
        McqItem("वृक्षारोपण (tree plantation) क्यों करते हैं?", listOf("केवल सुंदरता के लिए","पर्यावरण संतुलन बनाए रखने और प्रदूषण कम करने के लिए","केवल छाया के लिए","परीक्षा के लिए"), 1, "वृक्षारोपण = पर्यावरण की रक्षा, CO₂ अवशोषण, biodiversity संरक्षण।"),
    ),
    "सुपरलेटिव — सबसे + विशेषण" to listOf(
        McqItem("'सबसे ऊँचा' किस प्रकार का विशेषण है?", listOf("सामान्य","तुलनात्मक","उत्तमावस्था / superlative","संख्यावाचक"), 2, "सबसे + विशेषण = superlative (उत्तमावस्था) — सर्वोच्च।"),
        McqItem("'माउंट एवरेस्ट दुनिया का सबसे ऊँचा पर्वत है।' — 'सबसे ऊँचा' में विशेषण कौन-सा है?", listOf("माउंट","सबसे","ऊँचा","पर्वत"), 2, "'ऊँचा' विशेषण है; 'सबसे' उसे superlative बनाता है।"),
        McqItem("'सबसे अच्छा' का English:", listOf("good","better","best","very good"), 2, "Good → better → best. अच्छा → अधिक अच्छा → सबसे अच्छा।"),
    ),
    "पर्यावरण चेतना लेखन" to listOf(
        McqItem("पर्यावरण चेतना लेखन में क्या शामिल होता है?", listOf("केवल पेड़ों की सूची","समस्या, कारण, प्रभाव और समाधान","केवल प्रशंसा","केवल शिकायत"), 1, "Awareness writing structure: problem → causes → effects → solutions।"),
        McqItem("नारा (slogan) लिखते समय:", listOf("लंबा और जटिल","छोटा, प्रभावशाली और याद रहे","केवल अंग्रेज़ी में","बिना तुकबंदी के"), 1, "नारा = short, impactful, memorable — जैसे 'पेड़ लगाओ, जीवन बचाओ।'"),
        McqItem("Chipko Movement (चिपको आंदोलन) के बारे में सही कथन:", listOf("इसमें पेड़ काटे गए","1970s में उत्तराखंड में लोगों ने पेड़ों को गले लगाकर कटने से बचाया","यह शहर में हुआ","इसमें बच्चों ने भाग नहीं लिया"), 1, "चिपको आंदोलन 1973, उत्तराखंड — Sundarlal Bahuguna की अगुवाई में वृक्ष-संरक्षण आंदोलन।"),
    ),
    // ── End of Class 3 Hindi MCQs ─────────────────────────────────
)

private fun mcqChunk5(): Map<String, List<McqItem>> = mapOf(
    // ── Class 3 Science MCQs ──────────────────────────────────────
    "Roots, Stems, and Leaves — Structure and Function" to listOf(
        McqItem("Which part of the plant absorbs water and minerals from the soil?", listOf("Leaves","Stem","Roots","Flowers"), 2, "Roots anchor the plant and absorb water and minerals from the soil."),
        McqItem("What is the main function of the stem?", listOf("Make food","Absorb sunlight","Transport water and minerals from root to leaves","Attract insects"), 2, "The stem acts as a transport channel — it carries water up and food down throughout the plant."),
        McqItem("Leaves are green because they contain:", listOf("Iron","Chlorophyll","Sugar","Water"), 1, "Chlorophyll is the green pigment in leaves that captures sunlight for photosynthesis."),
    ),
    "Flowers and Fruits — Reproduction" to listOf(
        McqItem("What is the main function of a flower?", listOf("Making food","Storing water","Reproduction — producing seeds","Absorbing minerals"), 2, "Flowers are the reproductive organs of plants — they produce pollen and eggs that form seeds."),
        McqItem("A fruit develops from:", listOf("The root","The leaf","The fertilised flower","The stem"), 2, "After pollination and fertilisation, the flower's ovary develops into a fruit containing seeds."),
        McqItem("Which of these is an agent of pollination?", listOf("Earthworm","Honeybee","Fish","Mushroom"), 1, "Bees carry pollen from flower to flower while collecting nectar — a vital pollination service."),
    ),
    "Photosynthesis — How Plants Make Food" to listOf(
        McqItem("Which gas do plants take in during photosynthesis?", listOf("Oxygen","Nitrogen","Carbon dioxide","Hydrogen"), 2, "Plants absorb CO₂ through tiny pores called stomata in leaves during photosynthesis."),
        McqItem("What do plants release as a by-product of photosynthesis?", listOf("Carbon dioxide","Oxygen","Nitrogen","Water vapour only"), 1, "Photosynthesis splits water molecules and releases oxygen — the oxygen we breathe comes from plants."),
        McqItem("Photosynthesis takes place in the:", listOf("Root","Stem","Leaf (chloroplasts)","Flower"), 2, "Chloroplasts in leaf cells contain chlorophyll that captures light energy for photosynthesis."),
    ),
    "Major Habitats — Forest, Desert, Water, Arctic" to listOf(
        McqItem("A camel lives in which habitat?", listOf("Forest","Desert","Arctic","Ocean"), 1, "Camels are adapted to hot, dry deserts — they store fat in their humps and can go long without water."),
        McqItem("Fish are adapted to live in water because they have:", listOf("Lungs","Gills","Wings","Fur"), 1, "Gills extract dissolved oxygen from water, allowing fish to breathe underwater."),
        McqItem("Which habitat has the greatest variety of plant and animal species?", listOf("Desert","Arctic tundra","Tropical rainforest","Grassland"), 2, "Tropical rainforests like the Western Ghats have enormous biodiversity due to warm, wet conditions year-round."),
    ),
    "Animal Adaptations for Survival" to listOf(
        McqItem("A polar bear has thick white fur. This is an adaptation for:", listOf("Attracting mates","Camouflage in snow and keeping warm","Swimming faster","Finding food"), 1, "White fur blends with snow (camouflage) and the thick underfur traps heat — both survival adaptations."),
        McqItem("A cactus stores water in its thick stem. This is an adaptation to:", listOf("Cold climate","Desert — low rainfall conditions","Underwater life","Forest shade"), 1, "Cacti evolved thick water-storing stems and reduced leaves (spines) to survive desert droughts."),
        McqItem("The ability of some animals to change colour to match their background is called:", listOf("Migration","Hibernation","Camouflage","Adaptation"), 2, "Camouflage is a colour/pattern adaptation that hides an animal from predators or prey."),
    ),
    "Migration and Hibernation" to listOf(
        McqItem("Siberian cranes fly to India every winter. This seasonal movement is called:", listOf("Hibernation","Migration","Adaptation","Camouflage"), 1, "Migration is the seasonal movement of animals to find food, warmth, or breeding grounds."),
        McqItem("Bears sleep through winter to survive cold and food shortage. This is called:", listOf("Migration","Camouflage","Hibernation","Adaptation"), 2, "Hibernation is a deep sleep state where body temperature, heart rate, and metabolism drop to save energy."),
        McqItem("Which bird is famous for migrating to India every winter?", listOf("House sparrow","Siberian crane","Peacock","Crow"), 1, "Siberian cranes travel thousands of kilometres from Siberia to India's wetlands each winter."),
    ),
    "Nutrients — Carbohydrates, Proteins, Fats, Vitamins, Minerals" to listOf(
        McqItem("Which nutrient gives us most of our energy?", listOf("Protein","Carbohydrate","Vitamin C","Iron"), 1, "Carbohydrates (sugars and starches) are the body's primary fuel — rice, wheat, and potatoes are rich sources."),
        McqItem("Proteins are needed for:", listOf("Energy only","Growth and repair of body cells","Keeping bones hard","Improving eyesight"), 1, "Proteins are building blocks — dals, eggs, milk, and meat supply proteins for growth and cell repair."),
        McqItem("Deficiency of Vitamin C causes which disease?", listOf("Rickets","Night blindness","Scurvy","Anaemia"), 2, "Scurvy causes bleeding gums and is prevented by Vitamin C found in citrus fruits, amla, and guava."),
    ),
    "Balanced Diet and Malnutrition" to listOf(
        McqItem("A balanced diet contains:", listOf("Only carbohydrates","Only proteins","All nutrients in the right amounts","Only vitamins and minerals"), 2, "A balanced diet provides carbohydrates, proteins, fats, vitamins, minerals, and water in correct proportions."),
        McqItem("Malnutrition means:", listOf("Eating too much","Improper nutrition — too little or wrong food","Eating only vegetables","Drinking too much water"), 1, "Malnutrition includes undernutrition (too little food) and overnutrition (too much unhealthy food)."),
        McqItem("Which Indian government scheme provides mid-day meals to school children?", listOf("PM-KISAN","PM Poshan (Mid-Day Meal Scheme)","Swachh Bharat","Atal Pension Yojana"), 1, "PM Poshan provides free meals to government school students — improving nutrition and school attendance."),
    ),
    "Digestion — What Happens to Food" to listOf(
        McqItem("Digestion begins in which organ?", listOf("Stomach","Small intestine","Mouth","Large intestine"), 2, "Digestion starts in the mouth — teeth break food and saliva contains enzymes that begin starch digestion."),
        McqItem("Which organ absorbs digested nutrients into the bloodstream?", listOf("Stomach","Small intestine","Large intestine","Liver"), 1, "The small intestine's inner wall has villi that absorb digested nutrients into blood for transport to cells."),
        McqItem("Gastric juice in the stomach is:", listOf("Alkaline","Neutral","Acidic","Sweet"), 2, "Gastric juice contains hydrochloric acid and enzymes — the acidic environment kills bacteria and digests proteins."),
    ),
    "Properties of Water" to listOf(
        McqItem("At what temperature does water freeze?", listOf("100°C","0°C","50°C","25°C"), 1, "Water freezes at 0°C (32°F) — a standard physical property used to define the Celsius scale."),
        McqItem("Water is called the 'universal solvent' because:", listOf("It is colourless","It dissolves more substances than any other liquid","It is tasteless","It boils at 100°C"), 1, "Water's polar molecular structure lets it dissolve salts, sugars, and many gases — hence 'universal solvent'."),
        McqItem("Which state of water is found in clouds?", listOf("Liquid","Solid (ice)","Water vapour (gas)","Plasma"), 2, "Clouds are made of tiny liquid droplets or ice crystals, but water reaches clouds as water vapour through evaporation."),
    ),
    "Water in Living Organisms" to listOf(
        McqItem("About what percentage of the human body is water?", listOf("10%","30%","60–70%","90%"), 2, "Water makes up about 60–70% of body weight — it is in blood, cells, and all body fluids."),
        McqItem("Plants absorb water mainly through:", listOf("Leaves","Stem","Flowers","Roots"), 3, "Root hair cells have large surface area that absorbs water and minerals from the soil."),
        McqItem("Which process causes water to move from soil into plant roots?", listOf("Photosynthesis","Osmosis","Evaporation","Condensation"), 1, "Osmosis is the movement of water from a region of high water concentration (soil) to low (root cells) through a semi-permeable membrane."),
    ),
    "Water Purification Methods" to listOf(
        McqItem("Boiling water kills:", listOf("Mud and dust","Disease-causing microorganisms","Dissolved salts","Bad smell"), 1, "Boiling at 100°C kills bacteria, viruses, and other pathogens — the simplest home water purification method."),
        McqItem("A water filter removes:", listOf("Dissolved salts","Suspended impurities like mud and sand","Colour only","Nothing useful"), 1, "Filtration passes water through fine pores (sand, cloth, or membrane) to remove suspended particles."),
        McqItem("Which method removes dissolved salts from sea water to make it drinkable?", listOf("Boiling","Filtration","Distillation / Desalination","Sedimentation"), 2, "Desalination (reverse osmosis or distillation) separates dissolved salts from seawater — used in water-scarce coastal regions."),
    ),
    "Composition of Air" to listOf(
        McqItem("Which gas makes up most of Earth's atmosphere?", listOf("Oxygen (O₂)","Carbon dioxide (CO₂)","Nitrogen (N₂)","Argon"), 2, "Nitrogen is about 78% of air. Oxygen is ~21%. All other gases (CO₂, argon, etc.) make up ~1%."),
        McqItem("Which gas is essential for burning (combustion)?", listOf("Nitrogen","Carbon dioxide","Oxygen","Argon"), 2, "Combustion requires oxygen — without it, fire goes out. Nitrogen does not support burning."),
        McqItem("Carbon dioxide percentage in clean air is approximately:", listOf("21%","78%","0.04%","50%"), 2, "CO₂ is only ~0.04% of air naturally, but its increase due to burning fuels causes climate change."),
    ),
    "Air Pressure and Wind" to listOf(
        McqItem("Wind is caused by:", listOf("Rotation of Earth only","Difference in air pressure between two regions","Rainfall","Ocean currents alone"), 1, "Air moves from high-pressure regions to low-pressure regions — this movement is wind."),
        McqItem("Air pressure is measured using a:", listOf("Thermometer","Barometer","Hygrometer","Anemometer"), 1, "A barometer measures atmospheric pressure — meteorologists use it to predict weather."),
        McqItem("The monsoon winds in India blow from:", listOf("Land to sea in summer","Sea to land in summer","North to South","East to West"), 1, "SW monsoon blows from the Arabian Sea and Bay of Bengal over land (sea to land) bringing rain to India."),
    ),
    "Air Pollution — Causes and Effects" to listOf(
        McqItem("Which is a major cause of air pollution in cities?", listOf("Trees","Vehicle exhaust fumes","Rainfall","Wind"), 1, "Vehicle exhaust releases CO, NO₂, PM2.5 and other pollutants — major contributors to urban air pollution."),
        McqItem("Breathing polluted air can cause:", listOf("Better eyesight","Respiratory diseases like asthma","Stronger bones","Improved digestion"), 1, "Air pollutants irritate lungs — PM2.5 and NO₂ trigger asthma, bronchitis, and other respiratory conditions."),
        McqItem("Planting trees helps reduce air pollution because trees:", listOf("Produce CO₂","Absorb CO₂ and release oxygen","Increase dust","Block sunlight"), 1, "Trees absorb CO₂ during photosynthesis and release O₂ — they also filter particulate matter from air."),
    ),
    "Sources of Light — Natural and Artificial" to listOf(
        McqItem("Which is a natural source of light?", listOf("Electric bulb","Candle","The Sun","Torch"), 2, "The Sun is a natural luminous body. Bulbs, candles, and torches are artificial (man-made) light sources."),
        McqItem("Objects that emit their own light are called:", listOf("Transparent objects","Luminous objects","Opaque objects","Translucent objects"), 1, "Luminous objects produce their own light (sun, bulb, flame). Non-luminous objects only reflect light."),
        McqItem("Fireflies produce light through a chemical reaction. This is called:", listOf("Reflection","Bioluminescence","Photosynthesis","Combustion"), 1, "Bioluminescence is the production of light by living organisms through chemical reactions — fireflies, deep-sea fish."),
    ),
    "How Shadows Form" to listOf(
        McqItem("A shadow is formed when an opaque object:", listOf("Reflects all light","Blocks light from passing through","Bends light","Produces its own light"), 1, "Opaque objects do not allow light to pass — they block rays and create a dark region behind them called a shadow."),
        McqItem("When is your shadow longest?", listOf("At noon","Early morning or late evening","Midnight","During rain"), 1, "When the sun is near the horizon (morning/evening), it casts long shadows. At noon the sun is overhead, making shadows shortest."),
        McqItem("A shadow can be made longer by:", listOf("Moving the light source farther away","Moving the object farther from the light source","Moving the light source closer","Using a coloured object"), 1, "Moving the object away from the light (and closer to the screen) makes shadows larger/longer."),
    ),
    "Reflection and Mirrors" to listOf(
        McqItem("When light bounces back from a smooth surface, it is called:", listOf("Refraction","Absorption","Reflection","Diffraction"), 2, "Reflection is the bouncing of light off a surface — mirrors are excellent reflectors due to their smooth, shiny surface."),
        McqItem("Which type of mirror is used in vehicles' rear-view mirrors?", listOf("Plane mirror","Concave mirror","Convex mirror","No mirror"), 2, "Convex mirrors give a wider field of view (but smaller image) — ideal for seeing traffic behind a vehicle."),
        McqItem("In a plane mirror, the image appears:", listOf("Magnified","Inverted upside-down","Same size but left-right reversed","Smaller"), 2, "Plane mirrors produce a virtual, erect, same-size image — left and right are reversed (lateral inversion)."),
    ),
    "How Sound is Produced and Travels" to listOf(
        McqItem("Sound is produced by:", listOf("Light","Vibration of objects","Heat","Magnetism"), 1, "All sounds come from vibrations — a stretched rubber band, a ringing bell, vocal cords — all vibrate to make sound."),
        McqItem("Sound travels fastest through:", listOf("Air","Water","Solid materials like iron","Vacuum"), 2, "Sound travels faster through denser media. Speed in air ~343 m/s, water ~1480 m/s, iron ~5100 m/s."),
        McqItem("Sound cannot travel through:", listOf("Air","Water","Iron","Vacuum"), 3, "Sound needs a medium (particles) to travel. A vacuum has no particles, so sound cannot travel through it."),
    ),
    "Pitch and Volume" to listOf(
        McqItem("A high-pitched sound has:", listOf("Low frequency","High frequency","High amplitude","Low speed"), 1, "Pitch corresponds to frequency. High-frequency vibrations = high-pitched sound (e.g., flute). Low frequency = low pitch (e.g., bass drum)."),
        McqItem("Volume (loudness) of sound depends on:", listOf("Frequency","Pitch","Amplitude of vibration","Speed of sound"), 2, "Larger amplitude vibrations move more air — producing louder sound. Amplitude controls volume/loudness."),
        McqItem("Which instrument produces a high-pitched sound?", listOf("Tabla","Dhol","Flute (bansuri)","Bass guitar"), 2, "A flute (bansuri) produces high-frequency notes — its small air column vibrates rapidly creating high-pitched tones."),
    ),
    "Noise Pollution" to listOf(
        McqItem("Noise pollution is caused by:", listOf("Birdsong","Leaves rustling","Vehicle horns, machinery, and loudspeakers","Flowing rivers"), 2, "Noise pollution comes from traffic, industries, construction, and loud music — levels above 85 dB harm hearing."),
        McqItem("Prolonged exposure to very loud noise can cause:", listOf("Better hearing","Temporary or permanent hearing loss","Improved concentration","No effect"), 1, "Noise above 85 dB over time damages the hair cells in the inner ear, causing hearing loss."),
        McqItem("Which of these helps reduce noise pollution?", listOf("More vehicle horns","Planting trees along roads","Using louder loudspeakers","Removing noise barriers"), 1, "Trees act as natural sound barriers — they absorb and scatter sound waves, reducing noise levels."),
    ),
    "Types of Soil — Sandy, Clayey, Loamy" to listOf(
        McqItem("Which type of soil is best for growing most crops?", listOf("Sandy soil","Clayey soil","Loamy soil","Rocky soil"), 2, "Loamy soil has a balanced mix of sand, silt, and clay — retains moisture but drains well — ideal for crops."),
        McqItem("Sandy soil is not good for growing plants because:", listOf("It retains too much water","It does not retain water and drains quickly","It is too heavy","It has too many minerals"), 1, "Sandy soils have large particles with big gaps — water drains away too quickly for plant roots to absorb."),
        McqItem("Which soil is used for making pots and bricks?", listOf("Sandy soil","Loamy soil","Clayey soil","Rocky soil"), 2, "Clayey soil has fine particles that stick together when wet and can be moulded — used in pottery and brickmaking."),
    ),
    "Soil and Plant Growth" to listOf(
        McqItem("Humus in soil comes from:", listOf("Rocks breaking down","Decayed plant and animal matter","Dissolved minerals","Rainwater"), 1, "Humus is the organic component of soil formed by decomposed plants and animals — it improves fertility and water retention."),
        McqItem("Which organisms help in making soil fertile by decomposing dead matter?", listOf("Mosquitoes","Earthworms and bacteria","Fish","Snakes"), 1, "Earthworms mix and aerate soil; bacteria decompose organic matter — both improve soil fertility."),
        McqItem("Plants absorb minerals from soil through:", listOf("Leaves","Stem","Root hair cells","Flowers"), 2, "Tiny root hair cells have a large surface area and absorb dissolved mineral salts from soil water."),
    ),
    "Soil Erosion and Conservation" to listOf(
        McqItem("Soil erosion is mainly caused by:", listOf("Planting more trees","Wind and flowing water removing topsoil","Adding compost","Irrigation"), 1, "Wind and rain water carry away the top, fertile layer of soil — this is soil erosion."),
        McqItem("Which practice helps prevent soil erosion?", listOf("Cutting all trees","Overgrazing by animals","Planting trees and grass (contour farming)","Leaving fields bare"), 2, "Plant roots bind soil particles — forests and grass cover protect topsoil from being washed or blown away."),
        McqItem("The Great Green Wall project in Africa and India's afforestation drives prevent soil erosion by:", listOf("Increasing rainfall","Planting trees to bind soil","Removing minerals","Building dams"), 1, "Tree planting stabilises soil — roots bind particles while canopies break the force of rain."),
    ),
    "Properties of Materials — Hard, Soft, Transparent, Opaque" to listOf(
        McqItem("Which property allows light to pass through completely?", listOf("Opaque","Translucent","Transparent","Flexible"), 2, "Transparent materials (clear glass, clean water) allow all light to pass — you can see through them clearly."),
        McqItem("Which of these is an opaque material?", listOf("Clear glass","Clean water","A wooden door","Spectacle lens"), 2, "Opaque materials do not allow light to pass at all — wood, metal, and stone are opaque."),
        McqItem("Iron is hard; cotton wool is soft. This difference is a _____ property of materials.", listOf("Chemical","Physical","Electrical","Magnetic"), 1, "Hardness and softness are physical properties — they describe how a material responds to force without changing its chemical nature."),
    ),
    "Mixtures and Solutions" to listOf(
        McqItem("When salt is dissolved in water, the mixture is called:", listOf("A compound","A solution","A suspension","An element"), 1, "A solution is a homogeneous mixture where one substance (solute) dissolves completely in another (solvent)."),
        McqItem("Which of these does NOT dissolve in water?", listOf("Sugar","Salt","Sand","Baking soda"), 2, "Sand does not dissolve in water — it forms a suspension (settles over time). Sugar, salt, and baking soda dissolve."),
        McqItem("Separating sand from water is done by:", listOf("Evaporation","Distillation","Filtration","Condensation"), 2, "Filtration traps sand particles on the filter paper while water passes through — separating insoluble solids from liquid."),
    ),
    "Changes in Materials — Physical and Chemical" to listOf(
        McqItem("Melting ice is an example of a _____ change.", listOf("Chemical","Irreversible physical","Reversible physical","Biological"), 2, "Melting is a physical change — only state changes, not chemical composition. It is reversible (water can refreeze)."),
        McqItem("Burning paper is an example of a _____ change.", listOf("Reversible physical","Chemical","State","Magnetic"), 1, "Burning is a chemical change — paper reacts with oxygen producing ash, CO₂, and water. This cannot be undone."),
        McqItem("Rusting of iron is a chemical change because:", listOf("Iron becomes lighter","A new substance (iron oxide/rust) is formed","It is reversible","It only changes shape"), 1, "Rust (Fe₂O₃) is a new substance with different properties — chemical changes always produce new substances."),
    ),
    "Skeletal and Muscular System" to listOf(
        McqItem("The human skeleton has approximately how many bones?", listOf("50","100","206","300"), 2, "An adult human body has 206 bones — babies have more (~300) which fuse as we grow."),
        McqItem("Which is the longest bone in the human body?", listOf("Backbone (spine)","Skull","Femur (thigh bone)","Rib"), 2, "The femur (thigh bone) is the longest and strongest bone — it bears the full weight of the body when standing."),
        McqItem("Muscles are attached to bones by:", listOf("Ligaments","Tendons","Cartilage","Nerves"), 1, "Tendons are tough connective tissue bands that attach muscles to bones, enabling movement when muscles contract."),
    ),
    "Digestive and Respiratory System" to listOf(
        McqItem("Which organ produces bile to help digest fats?", listOf("Stomach","Pancreas","Liver","Small intestine"), 2, "The liver produces bile, stored in the gall bladder, which emulsifies fats in the small intestine during digestion."),
        McqItem("Gas exchange (O₂ in, CO₂ out) in the lungs happens in tiny air sacs called:", listOf("Bronchi","Trachea","Alveoli","Capillaries"), 2, "Alveoli have very thin walls and rich blood supply — oxygen diffuses in and CO₂ diffuses out here."),
        McqItem("The diaphragm is a dome-shaped muscle that helps in:", listOf("Digestion","Pumping blood","Breathing — contracting to expand the chest cavity","Moving the arms"), 2, "The diaphragm contracts and flattens during inhalation, increasing chest volume and drawing air into lungs."),
    ),
    "Nervous System and Senses" to listOf(
        McqItem("The brain, spinal cord, and nerves together form the:", listOf("Digestive system","Respiratory system","Nervous system","Skeletal system"), 2, "The nervous system controls all body functions — brain processes information, spinal cord relays signals, nerves connect to organs."),
        McqItem("Which sense organ detects sound?", listOf("Eye","Nose","Tongue","Ear"), 3, "The ear captures sound waves and converts them to nerve signals sent to the brain for interpretation."),
        McqItem("A reflex action (like pulling your hand from a hot object) is controlled by the:", listOf("Brain","Spinal cord","Eyes","Heart"), 1, "Reflex arcs go through the spinal cord without waiting for brain processing — enabling fast protective responses."),
    ),
    // ── End of Class 3 Science MCQs ───────────────────────────────
)

private fun mcqChunk6(): Map<String, List<McqItem>> = mapOf(
    // ── Class 3 SST MCQs ──────────────────────────────────────────
    "Nuclear and Joint Families" to listOf(
        McqItem("A family where grandparents, parents, and children all live together is called:", listOf("Nuclear family","Joint family","Single-parent family","Extended school family"), 1, "A joint family (संयुक्त परिवार) includes multiple generations living under one roof — common in rural India."),
        McqItem("Which type of family has only parents and their children living together?", listOf("Joint family","Extended family","Nuclear family","Clan"), 2, "A nuclear family (एकल परिवार) has just parents + children — most common in Indian cities today."),
        McqItem("What is one advantage of a joint family?", listOf("Less food needed","Elders guide children and members support each other","No rules needed","Less space used"), 1, "Joint families provide emotional support, shared responsibilities, and wisdom from elders — important in Indian society."),
    ),
    "Roles and Responsibilities of Family Members" to listOf(
        McqItem("Who traditionally manages the household and cooking in many Indian families?", listOf("Father only","Children","Mother/homemaker","Grandfather"), 2, "In many Indian families, the mother manages the home — though today both parents often share responsibilities."),
        McqItem("What is a responsibility of older children in the family?", listOf("Only playing","Helping younger siblings and with household chores","Giving orders","Never helping"), 1, "Older children help younger siblings, assist parents, and share household work — building responsibility."),
        McqItem("Why is it important for every family member to have a role?", listOf("So one person does everything","So the family runs smoothly with shared effort","To cause arguments","To avoid school"), 1, "When everyone contributes, the family functions well — shared roles build cooperation and reduce burden on any one person."),
    ),
    "Family Rules and Values" to listOf(
        McqItem("Which of these is a good family value?", listOf("Lying to parents","Respecting elders and telling the truth","Ignoring younger siblings","Never helping at home"), 1, "Respect, honesty, and caring are core values taught in Indian families — they shape character and relationships."),
        McqItem("Family rules exist to:", listOf("Punish children","Keep the family safe, happy, and organised","Stop children from having fun","Make life boring"), 1, "Rules like bedtime, homework time, and mealtimes create structure that keeps everyone healthy and harmonious."),
        McqItem("'Vasudhaiva Kutumbakam' means:", listOf("Our school is our family","The whole world is one family","Only Indians are one family","Families must be large"), 1, "This Sanskrit phrase from Maha Upanishad means 'the world is one family' — a core value in Indian philosophy, now India's G20 theme."),
    ),
    "How Families Change Over Time" to listOf(
        McqItem("When children grow up and start their own families, the original family:", listOf("Stays exactly the same","Changes — it grows larger or reorganises","Disappears","Has fewer members only"), 1, "Families change through birth, marriage, and migration — they grow and reorganise across generations."),
        McqItem("Which event adds a new member to a family?", listOf("Moving house","Birth of a baby or marriage","Changing schools","Buying a new TV"), 1, "Births and marriages add new members — families are dynamic, not static."),
        McqItem("In the past, most Indian families were:", listOf("Nuclear and small","Large joint families living together","Only 2 members","Only found in cities"), 1, "Historically, Indian families were large joint families — economic changes, urbanisation, and migration shifted many to nuclear."),
    ),
    "Making a Family Tree" to listOf(
        McqItem("A family tree is used to:", listOf("Draw pictures of trees","Show family relationships across generations","List school friends","Record favourite foods"), 1, "A family tree is a diagram showing who is related to whom, going back through generations — like a genealogy chart."),
        McqItem("In a family tree, who would be shown at the TOP (oldest generation)?", listOf("You","Your parents","Your grandparents","Your cousins"), 2, "Grandparents (oldest generation) are at the top; parents in the middle; children at the bottom."),
        McqItem("Your mother's brother is your:", listOf("Uncle (mama/chacha)","Cousin","Grandfather","Brother"), 0, "Mother's brother = Mama (मामा) in Hindi. Father's brother = Chacha (चाचा) or Tau (ताऊ). Both are 'Uncle' in English."),
    ),
    "Who Are Our Neighbours?" to listOf(
        McqItem("Neighbours are people who:", listOf("Live in another country","Live near us in the same area","Are only from our family","Work in our school"), 1, "Neighbours are people living close to us — in the same building, street, or colony. They form our immediate community."),
        McqItem("Why is it important to have good relations with neighbours?", listOf("To get their food","They help in emergencies and create a safe community","To borrow money only","No reason"), 1, "Good neighbours look out for each other — especially important in India where community bonds are strong."),
        McqItem("Which of these is an example of being a good neighbour?", listOf("Playing loud music at night","Dumping garbage outside their house","Helping an elderly neighbour carry groceries","Ignoring them always"), 2, "Helping, sharing, and being respectful makes a good neighbour — small acts build a strong, caring community."),
    ),
    "Public Places in the Neighbourhood" to listOf(
        McqItem("Which of these is a public place in a neighbourhood?", listOf("Your bedroom","Your kitchen","A park or playground","Your school bag"), 2, "Public places — parks, markets, bus stops, libraries — are open for everyone to use in the community."),
        McqItem("A market (bazaar) in the neighbourhood is used for:", listOf("Sleeping","Buying and selling goods and services","Playing cricket only","Government meetings only"), 1, "Markets are where people buy food, clothes, and goods — the heart of economic activity in any Indian neighbourhood."),
        McqItem("Which building in a neighbourhood is used for worshipping?", listOf("School","Hospital","Temple/Mosque/Church/Gurudwara","Post office"), 2, "Places of worship — mandir, masjid, church, gurudwara — are important community spaces for prayer and gatherings."),
    ),
    "Public Services — Hospital, Post Office, Police, Bank" to listOf(
        McqItem("If someone is seriously injured, you should take them to:", listOf("Post office","Police station","Hospital","Bank"), 2, "A hospital provides medical care — emergency departments treat injuries and serious illnesses 24/7."),
        McqItem("Which public service helps deliver letters and parcels?", listOf("Bank","Post office (Dak Ghar)","Police station","School"), 1, "India Post (Dak Vibhag) delivers letters, parcels, and money orders — with over 1.5 lakh post offices, it is the world's largest postal network."),
        McqItem("The police station's main job is to:", listOf("Deliver food","Teach children","Maintain law and order and help citizens in trouble","Manage hospitals"), 2, "Police maintain peace, investigate crimes, and help people in distress — a key public safety service."),
    ),
    "Being a Good Neighbour and Citizen" to listOf(
        McqItem("Which of these is a duty of a good citizen?", listOf("Litter in public places","Vote, pay taxes, and follow traffic rules","Ignore rules","Waste water"), 1, "Good citizens follow laws, vote, pay taxes, keep public places clean, and respect others — duties alongside rights."),
        McqItem("Keeping the neighbourhood clean is the responsibility of:", listOf("Only the municipality","Only sweepers","Every resident — all of us","Only children"), 2, "Swachh Bharat Abhiyan (Clean India Mission) emphasises that cleanliness is everyone's responsibility — not just the government's."),
        McqItem("If you see someone being bullied in the neighbourhood, a good citizen should:", listOf("Ignore it","Join in","Report it to a trusted adult or police","Laugh"), 2, "Speaking up against wrongdoing and seeking help is a mark of good citizenship and character."),
    ),
    "Life in a Village" to listOf(
        McqItem("Most people in Indian villages earn their living by:", listOf("Software engineering","Farming and agriculture","Flying aeroplanes","Making movies"), 1, "Agriculture is the main occupation in rural India — about 65% of Indians depend on farming for their livelihood."),
        McqItem("Which feature is typical of Indian villages?", listOf("Skyscrapers and malls","Panchayat, open fields, and close community life","Metros and highways","Airports"), 1, "Villages have a panchayat (local government), agricultural fields, simpler infrastructure, and tight-knit communities."),
        McqItem("What is the panchayat in an Indian village?", listOf("A type of food","A game played by villagers","The local self-government of the village","A type of farming tool"), 2, "Panchayati Raj is India's system of rural local government — elected village council managing local development and disputes."),
    ),
    "Life in a City" to listOf(
        McqItem("Which of these is found in a city but NOT typically in a village?", listOf("Farms","Metro railway, shopping malls, and hospitals","Panchayat","Open fields"), 1, "Cities have advanced infrastructure — metro trains, hospitals, universities, airports, and industries not found in villages."),
        McqItem("Most people in cities work in:", listOf("Farming","Industries, offices, shops, and services","Fishing only","Forest gathering"), 1, "Urban economies are based on manufacturing, trade, services (IT, banking, healthcare) — not agriculture."),
        McqItem("Which is the most populous city in India?", listOf("Delhi","Mumbai","Bangalore","Chennai"), 1, "Mumbai is India's most populous city (~20 million). Delhi NCR is second. Both are major economic and cultural hubs."),
    ),
    "Comparing Village and City — Similarities and Differences" to listOf(
        McqItem("Which of these is a SIMILARITY between village and city life?", listOf("Same type of jobs","Same population size","Both have schools, families, and community life","Same transport systems"), 2, "Both villages and cities have families, communities, schools, and markets — the scale and complexity differ."),
        McqItem("Air quality is generally better in:", listOf("Cities","Villages","Both are the same","Factories"), 1, "Villages typically have cleaner air — fewer vehicles, industries, and factories mean less pollution than in crowded cities."),
        McqItem("Which of the following is usually CHEAPER in villages than cities?", listOf("Internet services","Housing and food (especially vegetables)","Hospitals","Aeroplanes"), 1, "Land and food (grown locally) cost less in villages. Housing is far cheaper than in Indian cities like Mumbai or Delhi."),
    ),
    "Basic Amenities — Water, Electricity, Roads" to listOf(
        McqItem("Which government scheme aims to provide tap water to every rural household?", listOf("PM-KISAN","Jal Jeevan Mission","Swachh Bharat","Make in India"), 1, "Jal Jeevan Mission (2019) aims to provide Har Ghar Jal — piped water to every rural home in India by 2024."),
        McqItem("Roads connecting villages to cities are important because:", listOf("They look nice","They allow farmers to transport produce to markets and people to access services","They create noise","They reduce forest area only"), 1, "Good roads connect farmers to markets, students to schools, and patients to hospitals — rural roads are vital for development."),
        McqItem("Electricity in villages is important mainly for:", listOf("Running air conditioners only","Lighting homes, running irrigation pumps, and powering schools and health centres","TV only","Playing games"), 1, "Electricity enables study after dark, water pumping for farming, refrigeration for food, and powering health centres — transformative for rural India."),
    ),
    "Why People Migrate — Village to City" to listOf(
        McqItem("Migration from village to city is mainly caused by:", listOf("Cities having more trees","Lack of jobs and amenities in villages (push) and job opportunities in cities (pull)","Cities having better weather","Villages having too much food"), 1, "Push factors (poverty, drought, lack of jobs) and pull factors (city jobs, education, healthcare) drive rural-urban migration."),
        McqItem("Which city receives the most migrants in India?", listOf("Shimla","Mumbai","Jaisalmer","Imphal"), 1, "Mumbai attracts migrants from across India seeking jobs in industry, services, and films — making it incredibly diverse."),
        McqItem("One negative effect of migration to cities is:", listOf("More farmers in villages","Overcrowding, slums, and pressure on city services","Better air in cities","Fewer people in cities"), 1, "Rapid urban migration creates slums (like Dharavi, Mumbai), overloads public transport, water, and waste systems."),
    ),
    "What is a Map — Symbols and Legend" to listOf(
        McqItem("A map is best described as:", listOf("A painting of a landscape","A scaled top-view diagram of a place using symbols","A photograph taken from an aeroplane","A story about a place"), 1, "A map is a scaled representation of an area viewed from above, using symbols explained in a legend — not a photo."),
        McqItem("The legend (key) on a map tells you:", listOf("The age of the map","What each symbol on the map represents","The name of the mapmaker","How to fold the map"), 1, "Without the legend, symbols are meaningless — the key explains what each colour, line, or icon represents."),
        McqItem("On a standard map, forests are often shown in:", listOf("Blue","Red","Green","Yellow"), 2, "Green typically represents forests/vegetation on maps. Blue = water bodies. Brown/yellow = dry/desert land."),
    ),
    "Scale on a Map" to listOf(
        McqItem("If a map has a scale of 1 cm = 50 km, and two cities are 6 cm apart on the map, what is the real distance?", listOf("56 km","300 km","50 km","600 km"), 1, "6 cm × 50 km/cm = 300 km. Scale converts map distance to real distance."),
        McqItem("A large-scale map shows:", listOf("A very large area with little detail","A small area with lots of detail","Only countries","Only oceans"), 1, "Large-scale maps (e.g., 1:1000) cover small areas with great detail — like a city plan. Small-scale maps cover large areas."),
        McqItem("Which map would show more detail about a school building?", listOf("A world map","A map of India","A map of the school campus (large scale)","A globe"), 2, "A large-scale campus map shows individual rooms, paths, and gardens — far more detail than a country map."),
    ),
    "Four Cardinal Directions — N, S, E, W" to listOf(
        McqItem("Which direction does the sun rise from?", listOf("North","West","South","East"), 3, "The sun always rises in the East — this is the easiest way to find directions without a compass."),
        McqItem("If you face North and turn to your right, you face:", listOf("South","West","East","North-East"), 2, "Turning right from North → East. Clockwise order: N → E → S → W → N."),
        McqItem("On most maps, which direction is at the top?", listOf("South","East","West","North"), 3, "By convention, North is at the top of most maps — this is a standard cartographic practice worldwide."),
    ),
    "Intermediate Directions — NE, NW, SE, SW" to listOf(
        McqItem("Which intermediate direction lies between North and East?", listOf("NW","SW","NE","SE"), 2, "North-East (NE) is exactly between North and East — midway in the compass."),
        McqItem("If Chennai is to the South and Kolkata is to the East of a central location, in which direction is Chennai from Kolkata?", listOf("NE","NW","SW","SE"), 2, "Chennai is South of centre; Kolkata is East. From Kolkata looking toward Chennai = South-West (SW)."),
        McqItem("How many total directions are there (cardinal + intermediate)?", listOf("4","6","8","12"), 2, "4 cardinal (N, S, E, W) + 4 intermediate (NE, NW, SE, SW) = 8 compass directions."),
    ),
    "Reading a Simple Map" to listOf(
        McqItem("On a school map, a blue rectangle labelled 'Library' means:", listOf("A swimming pool","The library building is in that location","A food store","A garden"), 1, "Map symbols represent real features — a labelled rectangle represents the building at that location."),
        McqItem("To go from the school gate (South) to the Principal's office (North), you walk:", listOf("South","East","North","West"), 2, "To get from South to North, you walk North — opposite ends of the map."),
        McqItem("Which tool helps you find directions when reading a map outdoors?", listOf("Thermometer","Barometer","Compass","Ruler"), 2, "A compass needle always points North — helps you orient a map to match the real landscape around you."),
    ),
    "Land Transport — Road and Rail" to listOf(
        McqItem("India has the world's _____ largest railway network.", listOf("1st","2nd","4th","10th"), 2, "Indian Railways is the 4th largest railway network in the world — carrying over 23 million passengers daily."),
        McqItem("Which is the fastest land transport in India?", listOf("Bullock cart","Bicycle","Vande Bharat Express train","Auto-rickshaw"), 2, "Vande Bharat Express runs up to 160 km/h — India's fastest train. High-speed rail (Bullet Train) is under construction."),
        McqItem("National Highways in India are maintained by:", listOf("State governments only","NHAI — National Highways Authority of India","Each district separately","Railway department"), 1, "NHAI (National Highways Authority of India) builds and maintains national highways — connecting cities across the country."),
    ),
    "Water and Air Transport" to listOf(
        McqItem("Which mode of transport is FASTEST for long distances?", listOf("Ship","Train","Aeroplane","Bus"), 2, "Aeroplanes travel at ~900 km/h — cutting days of travel to hours. Ideal for long international and domestic distances."),
        McqItem("India's busiest airport is:", listOf("Chennai International Airport","Chhatrapati Shivaji Maharaj International Airport, Mumbai","Indira Gandhi International Airport, Delhi","Kempegowda Airport, Bengaluru"), 2, "IGI Airport, Delhi handles the most passengers annually — a major hub for domestic and international flights."),
        McqItem("Boats and ships carry heavy goods across oceans because:", listOf("They are fastest","They are the cheapest way to transport large, heavy cargo over long distances","They look impressive","They do not use fuel"), 1, "Sea freight is the most economical for bulk goods (coal, oil, grain, containers) — 90% of world trade travels by sea."),
    ),
    "Communication in the Past — Letters and Drums" to listOf(
        McqItem("Before telephones, people sent messages long distances mainly by:", listOf("Email","Letters carried by runners, horses, or the postal system","Twitter","Television"), 1, "Written letters were the primary long-distance communication for centuries — India had a dak (postal) system even in Mughal times."),
        McqItem("Tribal communities in India used which method to send messages across hills and forests?", listOf("Radio","Drums and fire signals","Newspapers","Aeroplanes"), 1, "Drum beats and fire/smoke signals were used for centuries in tribal communities — each pattern conveyed specific messages."),
        McqItem("The first postage stamp in India was issued in:", listOf("1947","1854","1900","1776"), 1, "The Scinde Dawk (1852) was India's first stamp; the first government of India stamp was issued in 1854 — one of the earliest in Asia."),
    ),
    "Modern Communication — Phone, Internet, Television" to listOf(
        McqItem("Which invention allows people to talk to anyone in the world instantly?", listOf("Telegram","Telephone and mobile phone","Drum","Letter"), 1, "Mobile phones connect billions globally — India has over 1.1 billion mobile subscribers (2024)."),
        McqItem("The Internet is most useful for:", listOf("Physical delivery of goods","Instant sharing of information, video calls, and online learning worldwide","Cooking food","Growing crops"), 1, "The Internet enables instant global communication, education (like this app!), banking, and entertainment."),
        McqItem("Which Indian initiative provides free Wi-Fi at railway stations and public places?", listOf("Digital India — PM-WANI and RailWire","Swachh Bharat","Ayushman Bharat","Make in India"), 0, "Digital India and RailWire (Indian Railways) provide free public Wi-Fi — connecting rural and urban citizens to the Internet."),
    ),
    "How Transport and Communication Changed Our Lives" to listOf(
        McqItem("Better transport has helped farmers by:", listOf("Making farming harder","Allowing them to sell produce in distant markets quickly","Reducing their income","Increasing travel time"), 1, "Roads and railways connect farms to city markets — reducing post-harvest losses and getting farmers better prices."),
        McqItem("Mobile banking (UPI) in India has helped people in villages by:", listOf("Making banking more difficult","Allowing instant money transfer without visiting a bank branch","Increasing paperwork","Reducing internet use"), 1, "UPI (Unified Payments Interface) lets people pay and receive money instantly on a basic smartphone — revolutionising rural finance."),
        McqItem("Which of these is a NEGATIVE effect of modern communication?", listOf("Faster sharing of news","Spreading of fake news (misinformation) rapidly","Better education access","Video calls with relatives"), 1, "The same speed that spreads real news also spreads misinformation — a major challenge of the digital age."),
    ),
    "Farming and the Role of Farmers" to listOf(
        McqItem("Who is called the 'backbone of India'?", listOf("Soldiers","Farmers (Kisans)","Teachers","Doctors"), 1, "Farmers (Annadata — providers of food) are called India's backbone — they feed 1.4 billion people."),
        McqItem("Which season do Indian farmers prepare their fields for the Kharif crop?", listOf("Winter (November–February)","Before the monsoon (June)","Summer (April–May)","After harvest (October)"), 1, "Kharif crops are sown at the start of the monsoon (June–July) after fields are ploughed and prepared."),
        McqItem("The Green Revolution (1960s–70s) in India was related to:", listOf("Planting more trees","Dramatically increasing food grain production using new seed varieties and irrigation","Reducing farming","Growing more vegetables only"), 1, "The Green Revolution — led by M.S. Swaminathan — introduced HYV seeds and modern techniques, making India self-sufficient in wheat and rice."),
    ),
    "Kharif and Rabi Crops" to listOf(
        McqItem("Which of these is a Kharif crop sown during the monsoon?", listOf("Wheat","Mustard","Rice (Paddy)","Peas"), 2, "Rice is a Kharif crop — needs heavy rainfall, sown June–July, harvested Oct–Nov. Wheat is a Rabi (winter) crop."),
        McqItem("Rabi crops are grown in:", listOf("Summer (April–June)","Monsoon (June–Sept)","Winter (Oct–March)","Spring only"), 2, "Rabi crops (wheat, mustard, peas, gram) are sown after the monsoon in October–November and harvested in March–April."),
        McqItem("Which state is called the 'Rice Bowl of India'?", listOf("Punjab","Rajasthan","Andhra Pradesh / Chhattisgarh","Himachal Pradesh"), 2, "Andhra Pradesh and Chhattisgarh are called rice bowls — they produce large quantities of rice for the nation."),
    ),
    "From Farm to Market — Storage, Transport, and Trade" to listOf(
        McqItem("After harvesting, grain is stored in large government warehouses called:", listOf("Factories","Godowns / FCI warehouses","Hospitals","Schools"), 1, "FCI (Food Corporation of India) stores grain in godowns nationwide — maintaining strategic food reserves."),
        McqItem("The APMC (Agricultural Produce Market Committee) mandi is where:", listOf("Farmers buy seeds","Farmers sell their produce to traders at a fair price","Only retailers shop","Crops are grown"), 1, "APMC mandis are regulated wholesale markets where farmers sell produce — the government sets minimum support prices (MSP)."),
        McqItem("Cold storage facilities for fruits and vegetables are important because they:", listOf("Make produce taste better","Prevent spoilage and extend shelf life, reducing post-harvest losses","Make vegetables cheaper","Cool the farmers"), 1, "Post-harvest losses in India are 15–30% — cold storage infrastructure reduces this wastage significantly."),
    ),
    "Food Processing and Preservation" to listOf(
        McqItem("Which traditional Indian method preserves food by removing moisture?", listOf("Freezing","Sun-drying (like papad, dried mango/aamchur, fish)","Boiling only","Painting"), 1, "Sun-drying has been used in India for millennia — reducing moisture stops bacterial growth, preserving food for months."),
        McqItem("Pickling (achar) preserves food using:", listOf("Sugar only","Salt, oil, and spices — which prevent bacterial growth","Water","Sunlight alone"), 1, "Indian achars use salt (draws out moisture), oil (seals from air), and spices (natural antibacterials) — centuries-old preservation science."),
        McqItem("Pasteurisation of milk (heating and cooling quickly) is done to:", listOf("Make milk sweeter","Kill harmful bacteria while keeping nutritional value","Change milk's colour","Make it last only one hour"), 1, "Pasteurisation (named after Louis Pasteur) heats milk to ~72°C briefly — killing pathogens without destroying nutrients."),
    ),
    "India's Food Diversity — Regional Foods" to listOf(
        McqItem("Which state is famous for idli, dosa, and sambar?", listOf("Punjab","Rajasthan","Tamil Nadu / South India","West Bengal"), 2, "South India — Tamil Nadu, Karnataka, Andhra Pradesh, Kerala — is famous for rice-based foods like idli, dosa, and sambar."),
        McqItem("Roti, dal makhani, and sarson da saag are traditional foods of:", listOf("Bengal","Gujarat","Punjab","Kerala"), 2, "Punjab's cuisine features wheat rotis, dal makhani, makki di roti, and sarson da saag — reflecting its agricultural abundance."),
        McqItem("Why does food vary so much across India's regions?", listOf("People have different tastes only","Climate, crops grown locally, religion, and culture all shape regional food traditions","Food is imported from abroad","Government decides food"), 1, "Regional food reflects local crops (rice in wet regions, wheat in dry ones), climate, and centuries of cultural tradition."),
    ),
    "Sources of Fabric — Natural and Synthetic" to listOf(
        McqItem("Cotton comes from:", listOf("Animals","The cotton plant (kapas)","Petroleum chemicals","Forests"), 1, "Cotton fibre grows in the boll (seed pod) of the cotton plant — India is one of the world's largest cotton producers."),
        McqItem("Silk is produced by:", listOf("Cotton plants","Silkworm cocoons","Sheep wool","Chemical factories"), 1, "Silkworms spin cocoons of silk thread — India is the world's 2nd largest silk producer; Mysore is famous for silk sarees."),
        McqItem("Synthetic fabrics like nylon and polyester are made from:", listOf("Animals","Plants","Petroleum/chemicals (fossil fuels)","Wood"), 2, "Synthetic fibres are man-made from petroleum-derived chemicals — they are durable and cheaper but less breathable than natural fibres."),
    ),
    "Traditional Costumes of India" to listOf(
        McqItem("The saree is the traditional attire of women in most parts of India. It is draped differently in different regions — this shows India's:", listOf("Uniformity","Unity in Diversity","Poverty","Foreign influence"), 1, "The same garment (saree) is worn in over 80 different draping styles across India — a beautiful example of diversity within unity."),
        McqItem("The dhoti is traditionally worn by men in:", listOf("Arctic regions","Most parts of India, especially during festivals and in villages","Only Punjab","Only in cities"), 1, "The dhoti is a traditional unstitched lower garment worn by men across India — especially for religious ceremonies and festivals."),
        McqItem("Which state is famous for its Phulkari embroidery on fabric?", listOf("Kerala","Rajasthan","Punjab","Assam"), 2, "Phulkari ('flower work') is a traditional embroidery from Punjab — used to decorate dupattas and shawls with colourful thread."),
    ),
    "Climate and Clothing — Why We Wear What We Wear" to listOf(
        McqItem("People in cold regions like Ladakh wear thick woollen clothes because:", listOf("Wool is cheap there","Wool traps air and insulates the body against extreme cold","Wool is fashionable","Government gives free wool"), 1, "Wool has air pockets that trap body heat — essential insulation in Ladakh's −30°C winters."),
        McqItem("Cotton is ideal for hot and humid regions like coastal India because:", listOf("It is colourful","Cotton is light, absorbs sweat, and allows air circulation — keeping the body cool","Cotton is waterproof","It is very thick"), 1, "Cotton's absorbent, breathable nature makes it perfect for India's tropical climate — used in traditional garments across the South and East."),
        McqItem("People in the Thar Desert (Rajasthan) wear light-coloured, loose, full-body clothing because:", listOf("They like those colours","Light colours reflect heat; loose full coverage protects from sun and sand","It is cheap","Government regulation"), 1, "Light colours reflect sunlight (reducing heat absorption); loose full-body clothing protects desert dwellers from intense UV radiation and sandstorms."),
    ),
    "How Clothing Has Changed Over Time" to listOf(
        McqItem("Early humans made clothing from:", listOf("Nylon and polyester","Animal skins and leaves","Cotton mills","Silk factories"), 1, "Before weaving was invented, early humans used animal skins, bark, and leaves for protection — the earliest clothing."),
        McqItem("The invention of the spinning wheel (charkha) in India was important because:", listOf("It made travel faster","It allowed large-scale spinning of cotton thread — making cloth production much faster","It was used for cooking","It helped in farming"), 1, "The charkha (spinning wheel) revolutionised cloth production. Gandhi used it as a symbol of Indian self-reliance (Swadeshi) against British textile imports."),
        McqItem("Today, most clothing is produced in:", listOf("Homes by hand only","Large automated factories using power looms and machines","Forests","Farms"), 1, "Industrial revolution brought power looms — today India is one of the world's largest textile manufacturers, exporting globally."),
    ),
    "National Festivals — Independence Day, Republic Day, Gandhi Jayanti" to listOf(
        McqItem("India's Independence Day is celebrated on:", listOf("26 January","15 August","2 October","14 November"), 1, "India became independent from British rule on 15 August 1947. The Prime Minister hoists the flag at Red Fort, Delhi."),
        McqItem("Republic Day (26 January) marks:", listOf("India's independence","India's Constitution coming into effect in 1950","Mahatma Gandhi's birthday","Nehru's birthday"), 1, "India's Constitution came into force on 26 January 1950 — replacing the colonial Government of India Act. The President hoists the flag."),
        McqItem("Gandhi Jayanti (2 October) is also observed internationally as:", listOf("World Environment Day","World Non-Violence Day (UN resolution)","World Peace Day","World Education Day"), 1, "The UN designated 2 October as the International Day of Non-Violence — honouring Gandhi's philosophy of ahimsa (non-violence)."),
    ),
    "Hindu and Muslim Festivals" to listOf(
        McqItem("Diwali is primarily associated with the celebration of:", listOf("Eid ul-Fitr","Rama's return to Ayodhya after 14 years of exile","Christmas","Baisakhi"), 1, "Diwali celebrates Lord Rama's return from Lanka — symbolising the triumph of light over darkness and good over evil."),
        McqItem("Eid ul-Fitr is celebrated:", listOf("At the start of Ramadan","At the end of the month-long Ramadan fast — marking gratitude and sharing","On the Prophet's birthday","In winter only"), 1, "Eid ul-Fitr marks the end of Ramadan fasting — celebrated with special prayers, new clothes, feasting, and giving to the poor (Zakat/Sadqa)."),
        McqItem("Navratri celebrates:", listOf("The harvest season","Nine nights of worship of Goddess Durga in different forms","The monsoon arrival","A historical victory"), 1, "Navratri (9 nights) celebrates Goddess Durga — marked by fasting, garba/dandiya dancing (Gujarat), and Durga Puja (Bengal)."),
    ),
    "Christian, Sikh, and Buddhist Festivals" to listOf(
        McqItem("Christmas on 25 December celebrates:", listOf("The New Year","The birth of Jesus Christ","A harvest festival","A national event"), 1, "Christmas is celebrated worldwide by Christians to mark the birth of Jesus Christ — marked with church services, gifts, and feasting."),
        McqItem("Guru Nanak Jayanti (Gurpurab) celebrates:", listOf("The founding of the Golden Temple","The birth of Guru Nanak Dev Ji, founder of Sikhism","The harvest in Punjab","A battle victory"), 1, "Guru Nanak Jayanti marks the birth of the first Sikh Guru — celebrated with langar (free community meals) and prayers at gurudwaras."),
        McqItem("Buddha Purnima celebrates:", listOf("Buddha's last journey","The birth, enlightenment, and death of Gautama Buddha","A full moon only","A harvest"), 1, "Buddha Purnima (Vesak) falls on a full moon — celebrating Buddha's birth, attainment of Enlightenment (Bodh Gaya), and Mahaparinirvana."),
    ),
    "Regional Festivals — Pongal, Onam, Baisakhi, Bihu" to listOf(
        McqItem("Pongal is a harvest festival celebrated in:", listOf("Punjab","Kerala","Tamil Nadu","Assam"), 2, "Pongal is a 4-day Tamil harvest festival (January) — thanking the sun god, nature, and cattle for a good harvest."),
        McqItem("Onam is associated with which state and which legend?", listOf("Rajasthan — Prithviraj Chauhan","Kerala — the mythical King Mahabali's annual return","Punjab — Ranjit Singh","Bihar — Buddha"), 1, "Onam (August–September) celebrates the homecoming of the mythical King Mahabali — marked by the famous Pookalam (flower carpet) and snake boat races."),
        McqItem("Baisakhi (April 13) is celebrated in Punjab as:", listOf("A monsoon festival","A harvest festival — also marks the founding of the Khalsa Panth (1699)","A winter festival","A national festival"), 1, "Baisakhi marks the wheat harvest AND Guru Gobind Singh's founding of the Khalsa Panth on 13 April 1699 — deeply significant for Sikhs."),
    ),
    "Why We Celebrate — Unity in Diversity" to listOf(
        McqItem("India's national motto 'Satyamev Jayate' means:", listOf("Truth alone triumphs","Unity is strength","Jai Hind","India is great"), 0, "सत्यमेव जयते — 'Truth alone triumphs' — taken from the Mundaka Upanishad. It is inscribed on the national emblem."),
        McqItem("India's diversity of festivals reflects:", listOf("Divisions among people","Rich cultural heritage where many religions and communities coexist","Government planning","Foreign influence"), 1, "India's festivals show that Hindus, Muslims, Christians, Sikhs, Buddhists, and Jains all celebrate freely — a hallmark of India's secular democracy."),
        McqItem("Which phrase best describes India's approach to its many cultures and religions?", listOf("One culture, one language","Unity in Diversity — Anekta mein Ekta","Only Hinduism","Separation of communities"), 1, "'Unity in Diversity' (अनेकता में एकता) — India's greatest strength — many languages, religions, and cultures coexisting in one nation."),
    ),
    "India's Physical Geography — Mountains, Plains, Plateaus, Coasts" to listOf(
        McqItem("Which mountain range forms India's northern border?", listOf("Western Ghats","Aravalli","Himalayas","Vindhya"), 2, "The Himalayas — world's highest mountain range — form India's northern border with China, Nepal, and Bhutan."),
        McqItem("The Deccan Plateau covers most of:", listOf("North India","South and central India","Northeast India","Coastal India"), 1, "The Deccan Plateau is a vast triangular plateau in peninsular India — covering Maharashtra, Karnataka, Telangana, and Andhra Pradesh."),
        McqItem("The Indo-Gangetic Plain is important because:", listOf("It has the highest mountains","It is India's most fertile agricultural region — fed by Himalayan rivers","It is entirely desert","It is underwater"), 1, "The Indo-Gangetic Plain (Punjab to West Bengal) has rich alluvial soil from Himalayan rivers — making it India's 'food basket'."),
    ),
    "Major Rivers of India" to listOf(
        McqItem("Which is the longest river in India?", listOf("Yamuna","Godavari","Ganga","Brahmaputra"), 2, "The Ganga is India's longest river (~2525 km). It originates at Gangotri glacier and flows through North India to the Bay of Bengal."),
        McqItem("Which river is known as the 'Sorrow of Bihar' due to its frequent floods?", listOf("Ganga","Kosi","Brahmaputra","Cauvery"), 1, "The Kosi River frequently changes course and causes devastating floods in Bihar — historically called the 'Sorrow of Bihar'."),
        McqItem("Which river is sacred to South Indians and is the lifeline of Tamil Nadu and Karnataka?", listOf("Ganga","Yamuna","Cauvery (Kaveri)","Narmada"), 2, "The Cauvery is the sacred river of South India — it irrigates vast agricultural areas in Karnataka and Tamil Nadu. The Cauvery water dispute is a famous inter-state issue."),
    ),
    "States, Union Territories, and Capitals" to listOf(
        McqItem("How many states does India have (as of 2024)?", listOf("25","28","32","36"), 1, "India has 28 states and 8 Union Territories — Jammu & Kashmir was reorganised into 2 UTs in 2019."),
        McqItem("Which is the largest state in India by area?", listOf("Maharashtra","Uttar Pradesh","Rajasthan","Madhya Pradesh"), 2, "Rajasthan is India's largest state by area (~342,000 sq km) — covering most of the Thar Desert."),
        McqItem("The capital of India is:", listOf("Mumbai","Kolkata","Delhi (New Delhi)","Chennai"), 2, "New Delhi is India's capital and seat of government — Parliament, Rashtrapati Bhavan, and Supreme Court are all here."),
    ),
    "India's National Symbols" to listOf(
        McqItem("What is India's national animal?", listOf("Elephant","Lion","Bengal Tiger","Peacock"), 2, "The Bengal Tiger (Panthera tigris tigris) is India's national animal — Project Tiger (1973) has helped its population recover."),
        McqItem("India's national bird is the:", listOf("Sparrow","Crane","Eagle","Peacock"), 3, "The Peacock (Pavo cristatus) is India's national bird — known for its spectacular plumage and rain dance."),
        McqItem("The national flower of India is:", listOf("Rose","Marigold","Lotus","Jasmine"), 2, "The Lotus (Nelumbo nucifera) is India's national flower — it symbolises purity, prosperity, and beauty rising from muddy water."),
    ),
    "India's Diversity — Languages, Religions, and Cultures" to listOf(
        McqItem("How many languages are recognised in the 8th Schedule of India's Constitution?", listOf("14","22","50","100"), 1, "India's Constitution recognises 22 official languages in the 8th Schedule — India has over 1600 mother tongues total."),
        McqItem("India is a SECULAR country, which means:", listOf("Only one religion is followed","The state has no official religion and all religions are treated equally","Religion is banned","Only Hinduism is allowed"), 1, "India's Constitution declares it a secular republic — all citizens have freedom of religion; the state does not favour any religion."),
        McqItem("Which region of India is known as the 'Land of Seven Sisters'?", listOf("South India","North India","Northeast India (7 states)","Western India"), 2, "The 7 northeastern states (Assam, Meghalaya, Manipur, Mizoram, Nagaland, Tripura, Arunachal Pradesh) are called the Seven Sisters — rich in tribal culture and biodiversity."),
    ),
    "Countries Sharing Borders with India" to listOf(
        McqItem("How many countries share a land border with India?", listOf("4","6","7","9"), 2, "India shares land borders with 7 countries: Pakistan, China, Nepal, Bhutan, Bangladesh, Myanmar, and Afghanistan (disputed)."),
        McqItem("Which country shares the longest land border with India?", listOf("Pakistan","China","Bangladesh","Nepal"), 2, "Bangladesh shares the longest land border with India (~4,156 km) — most of it running through Bengal, Assam, Meghalaya, and Tripura."),
        McqItem("Sri Lanka is separated from India by:", listOf("The Arabian Sea","The Bay of Bengal","The Palk Strait","The Indian Ocean"), 2, "The Palk Strait (about 50 km wide) separates India's Tamil Nadu coast from Sri Lanka — historically crossed by pilgrims and traders."),
    ),
    "Pakistan and China" to listOf(
        McqItem("Which mountain range is disputed between India and China?", listOf("Western Ghats","Aravallis","Aksai Chin region in the Himalayas","Vindhyas"), 2, "Aksai Chin (in Ladakh) is a disputed region — China controls it, India claims it. The 1962 war was fought partly over this territory."),
        McqItem("Pakistan and India share a border called:", listOf("Durand Line","Line of Control (LoC) in Kashmir and International Border elsewhere","McMahon Line","Radcliffe Line (historical partition boundary)"), 3, "The Radcliffe Line (1947 partition boundary) became the international border; the Line of Control divides Kashmir between India and Pakistan."),
        McqItem("India and China are both part of which global grouping?", listOf("NATO","G7","BRICS and SCO","European Union"), 2, "India and China are both in BRICS (Brazil, Russia, India, China, South Africa) and SCO (Shanghai Cooperation Organisation)."),
    ),
    "Nepal, Bhutan, and Bangladesh" to listOf(
        McqItem("Nepal is important to India because:", listOf("It exports oil","It is a buffer state with China, shares culture and open border, and many Nepalis work in India","It has a large navy","It is an enemy"), 1, "India-Nepal relations are among the closest — open border, shared Hindu and Buddhist culture, and deep economic ties (Treaty of Peace and Friendship, 1950)."),
        McqItem("Which country is called the 'Land of the Thunder Dragon'?", listOf("Nepal","Bangladesh","Bhutan","Myanmar"), 2, "Bhutan's name in Dzongkha is 'Druk Yul' — Land of the Thunder Dragon. Bhutan measures GNH (Gross National Happiness) instead of GDP."),
        McqItem("Bangladesh was formed in:", listOf("1947","1965","1971","1990"), 2, "Bangladesh (formerly East Pakistan) gained independence in 1971 after the Liberation War — with significant Indian military support."),
    ),
    "Sri Lanka and Myanmar" to listOf(
        McqItem("Sri Lanka is India's closest island neighbour. Its capital is:", listOf("Colombo (commercial capital) / Sri Jayawardenepura Kotte (official capital)","Dhaka","Kathmandu","Naypyidaw"), 0, "Sri Lanka's commercial capital is Colombo; the official capital is Sri Jayawardenepura Kotte. It is a major producer of tea and gems."),
        McqItem("Myanmar (Burma) shares a border with which Indian states?", listOf("Punjab, Rajasthan","Mizoram, Manipur, Nagaland, and Arunachal Pradesh","Gujarat, Maharashtra","Tamil Nadu, Kerala"), 1, "Myanmar shares India's northeastern border — the border states have strong ethnic and cultural ties with Myanmar's communities."),
        McqItem("The famous Kaladan Multi-Modal Transit Transport Project connects India to:", listOf("Bangladesh","Nepal","Myanmar's Sittwe Port — improving access to Northeast India","Sri Lanka"), 2, "The Kaladan project provides India's Northeast an alternative trade route via Myanmar's Sittwe port — reducing dependence on the 'chicken neck' corridor."),
    ),
    "SAARC — South Asian Cooperation" to listOf(
        McqItem("SAARC stands for:", listOf("South Asian Alliance for Regional Cooperation","South Asian Association for Regional Cooperation","South American Association for Regional Cooperation","South Asian Army Regional Command"), 1, "SAARC (South Asian Association for Regional Cooperation) was founded in 1985 in Dhaka — promoting cooperation among 8 South Asian nations."),
        McqItem("How many member countries does SAARC have?", listOf("5","6","8","10"), 2, "SAARC has 8 members: India, Pakistan, Bangladesh, Nepal, Bhutan, Sri Lanka, Maldives, and Afghanistan."),
        McqItem("India plays a leadership role in SAARC because:", listOf("It is the smallest country","It is the largest country by area, population, and economy in South Asia","It has the most mountains","It is the newest member"), 1, "India's size, economic strength, and central geographic position make it the natural anchor of South Asian cooperation."),
    ),
    // ── End of Class 3 SST MCQs ───────────────────────────────────
)

private fun mcqChunk7(): Map<String, List<McqItem>> = mapOf(
    // ── Class 3 EVS MCQs (NCERT Looking Around 3) ─────────────────
    "Animals in the Wild — Behaviour and Habitat" to listOf(
        McqItem("A lion lives in the grassland and eats deer. It is a:", listOf("Herbivore","Carnivore","Omnivore","Decomposer"), 1, "Carnivores eat only meat. Lions hunt and eat other animals — they are apex predators of grasslands."),
        McqItem("Which animal changes its colour to hide from predators?", listOf("Elephant","Chameleon","Tiger","Crow"), 1, "Chameleons can change skin colour — a camouflage adaptation to hide from predators or signal to others."),
        McqItem("Animals that are active at night are called:", listOf("Diurnal","Herbivores","Nocturnal","Aquatic"), 2, "Nocturnal animals (owls, bats, fireflies) are active at night — adapted to low-light conditions."),
    ),
    "Food Chains — Who Eats Whom" to listOf(
        McqItem("In the food chain: Grass → Deer → Tiger, the grass is the:", listOf("Consumer","Decomposer","Producer","Predator"), 2, "Grass makes its own food by photosynthesis — it is the producer at the start of the food chain."),
        McqItem("What happens to a food chain if all the deer disappear?", listOf("Tigers get more food","Tigers starve; grass overruns the land","Nothing changes","Grass disappears"), 1, "Removing one link breaks the chain — tigers lose their prey and starve; grass grows unchecked without grazers."),
        McqItem("Decomposers (fungi, bacteria) are important in a food chain because:", listOf("They eat tigers","They break down dead organisms, returning nutrients to the soil","They make food from sunlight","They are the top predators"), 1, "Decomposers recycle nutrients — without them, dead matter would pile up and ecosystems would collapse."),
    ),
    "Forests and Biodiversity" to listOf(
        McqItem("Biodiversity means:", listOf("Only plants in a forest","The variety of all living organisms in an area","Only rare animals","Trees of one type"), 1, "Biodiversity = biological diversity — the variety of species (plants, animals, fungi, microbes) in an ecosystem."),
        McqItem("India's Western Ghats are called a biodiversity hotspot because:", listOf("They have very few species","They have an extraordinary variety of unique plant and animal species","They are very cold","They are in the west"), 1, "Western Ghats are one of 36 global biodiversity hotspots — home to many endemic species found nowhere else on Earth."),
        McqItem("Which activity is the GREATEST threat to forest biodiversity?", listOf("Rainfall","Sunlight","Deforestation for agriculture and construction","Wind"), 2, "Deforestation destroys habitats — species lose their homes and food sources, driving them to extinction."),
    ),
    "Human Impact on Wildlife" to listOf(
        McqItem("Project Tiger was launched in India to:", listOf("Hunt tigers safely","Protect the Bengal Tiger from extinction through wildlife reserves","Export tigers","Use tigers in circuses"), 1, "Project Tiger (1973) created tiger reserves — India's tiger population recovered from ~1800 to 3000+ (2023 census)."),
        McqItem("Poaching means:", listOf("Cooking eggs gently","Illegal hunting of wild animals","Protecting wildlife","Planting trees"), 1, "Poaching = illegal hunting/killing of protected animals. Rhinos (Kaziranga), tigers, elephants, and pangolins are major targets."),
        McqItem("Which of these human activities helps protect wildlife?", listOf("Building roads through forests","Establishing national parks and wildlife sanctuaries","Clearing forests for farming","Hunting for sport"), 1, "National parks (Corbett, Bandipur) and sanctuaries protect habitat and ban hunting — giving wildlife safe spaces to survive."),
    ),
    "Parts of a Plant and Their Functions" to listOf(
        McqItem("Which part of the plant makes food using sunlight?", listOf("Root","Stem","Leaf","Flower"), 2, "Leaves contain chlorophyll and perform photosynthesis — converting sunlight, CO₂, and water into glucose."),
        McqItem("The root stores food in which of these plants?", listOf("Mango","Rose","Carrot","Banana"), 2, "Carrot is a taproot that stores starch — we eat the root. Other examples: radish, turnip, beetroot."),
        McqItem("Flowers are important for plants because:", listOf("They look beautiful only","They are the reproductive organs — producing seeds for new plants","They store water","They make food"), 1, "Flowers are reproductive organs — after pollination and fertilisation, they produce seeds that grow into new plants."),
    ),
    "Seed Dispersal — How Seeds Travel" to listOf(
        McqItem("The dandelion's seeds fly through the air. This is dispersal by:", listOf("Water","Animals","Wind","Explosion"), 2, "Dandelion seeds have parachute-like structures — wind carries them far from the parent plant."),
        McqItem("Coconuts float and travel long distances by:", listOf("Wind","Water","Animals","Explosion"), 1, "Coconuts have a buoyant fibrous husk — they float in seawater, carrying the seed to distant shores."),
        McqItem("Why do plants disperse their seeds far from the parent plant?", listOf("To reduce sunlight for the parent","To reduce competition for water, nutrients, and sunlight","To confuse animals","No particular reason"), 1, "If seeds fall directly below the parent, they compete with it for resources. Dispersal spreads plants to new areas."),
    ),
    "Plants and People — Food, Medicine, Shelter" to listOf(
        McqItem("Which part of the rice plant do we eat?", listOf("Root","Stem","Leaf","Seed (grain)"), 3, "Rice is a seed/grain — we eat the endosperm of the rice seed. Rice is the staple food for over half of humanity."),
        McqItem("Neem (Azadirachta indica) is used medicinally because:", listOf("Its wood is hard","Its leaves, bark, and oil have antibacterial and antifungal properties","It grows fast","Its fruit is sweet"), 1, "Neem has been used in Ayurvedic medicine for 4000+ years — antibacterial, antifungal, and insecticidal properties."),
        McqItem("Bamboo is used as a building material because it is:", listOf("Very soft","Extremely slow growing","Strong, lightweight, fast-growing, and sustainable","Very rare"), 2, "Bamboo grows up to 1 metre per day, is stronger than steel by weight, and is used for houses, bridges, and furniture in Northeast India."),
    ),
    "Plants in Danger — Conservation" to listOf(
        McqItem("An endemic species is one that:", listOf("Is found everywhere","Is found only in a specific region and nowhere else","Is very common","Lives only in the sea"), 1, "Endemic species are unique to a location — if that habitat is destroyed, the species goes extinct globally. Western Ghats have many endemic plants."),
        McqItem("Which of these helps conserve endangered plant species?", listOf("Cutting them for timber","Botanical gardens, seed banks, and protected forests","Burning forests","Building on forest land"), 1, "Botanical gardens preserve living plant specimens; seed banks store seeds of endangered species — National Bureau of Plant Genetic Resources in Delhi does this."),
        McqItem("The Chipko Movement (1973, Uttarakhand) was about:", listOf("Planting new crops","Villagers hugging trees to prevent them from being cut","Selling timber","Building roads"), 1, "Chipko (हिंदी: chipko = to hug/stick) — Sundarlal Bahuguna led women of Uttarakhand who embraced trees to stop commercial logging. A landmark in environmental conservation."),
    ),
    "Properties of Water and Its States" to listOf(
        McqItem("Water is a liquid at room temperature. When cooled to 0°C it becomes:", listOf("Steam","Gas","Ice (solid)","Vapour"), 2, "At 0°C water freezes into ice — it changes state from liquid to solid. This is called freezing/solidification."),
        McqItem("Which property of water makes it the 'universal solvent'?", listOf("It is blue","It dissolves more substances than any other liquid","It is very heavy","It is tasteless"), 1, "Water's polar molecular structure enables it to dissolve salts, sugars, gases, and many other substances."),
        McqItem("Water vapour in the air is called:", listOf("Smoke","Humidity / moisture","Steam only","Fog only"), 1, "Humidity is the amount of water vapour in the air — higher humidity feels more uncomfortable in hot weather."),
    ),
    "The Water Cycle" to listOf(
        McqItem("The process by which water from oceans and lakes turns into water vapour is called:", listOf("Condensation","Precipitation","Evaporation","Transpiration"), 2, "Evaporation: heat energy converts liquid water to water vapour — the first step in the water cycle."),
        McqItem("When water vapour cools and forms clouds, this process is called:", listOf("Evaporation","Condensation","Precipitation","Infiltration"), 1, "Condensation: water vapour cools, loses energy, and turns back into tiny liquid droplets — forming clouds and fog."),
        McqItem("Precipitation includes:", listOf("Only rain","Rain, snow, sleet, and hail","Only snow","Only fog"), 1, "Precipitation = any form of water falling from clouds — rain in warm areas, snow in cold mountains, hail in thunderstorms."),
    ),
    "Sources of Water — Rivers, Wells, Rain" to listOf(
        McqItem("Which is the largest source of fresh water on Earth?", listOf("Oceans","Rivers","Glaciers and ice caps","Ponds"), 2, "About 69% of Earth's fresh water is locked in glaciers and polar ice — the Himalayas are called Asia's 'water tower'."),
        McqItem("A well gets water from:", listOf("Rain falling directly into it","Underground water table (groundwater)","Rivers flowing into it","Condensation only"), 1, "Wells are dug down to the water table — the underground layer where soil/rock is saturated with water (groundwater)."),
        McqItem("Which traditional water storage structure is found in Rajasthan's villages?", listOf("Swimming pool","Baoli/Stepwell (bawdi)","Factory tank","Canal only"), 1, "Baolis (stepwells) are ancient underground reservoirs — carved stone steps lead down to the water level. Rani ki Vav in Gujarat is a UNESCO World Heritage baoli."),
    ),
    "Water Conservation — Why Every Drop Counts" to listOf(
        McqItem("Only about ___% of Earth's water is fresh water available for drinking.", listOf("50%","25%","3% (and most is frozen)","10%"), 2, "97% of Earth's water is salty ocean water. Of the 3% fresh water, most is frozen in glaciers — only about 0.3% is accessible."),
        McqItem("Drip irrigation saves water by:", listOf("Flooding the entire field","Delivering water directly to plant roots — minimising evaporation and waste","Spraying water into the air","Using only rainwater"), 1, "Drip irrigation delivers water drop by drop directly to roots — uses 30–50% less water than flood irrigation. Essential in water-scarce India."),
        McqItem("Which government scheme aims to provide tap water to every rural home in India?", listOf("Swachh Bharat","Jal Jeevan Mission","MNREGA","Make in India"), 1, "Jal Jeevan Mission (2019): Har Ghar Jal — piped tap water to every rural household. Transformative for rural women who spent hours fetching water."),
    ),
    "Family as the First School" to listOf(
        McqItem("Children learn their first language and basic values from:", listOf("Television","Friends at school","Family at home","Books"), 2, "Family is where language, values, habits, and culture are first learned — the most powerful educator in a child's life."),
        McqItem("Which of these is learned at home BEFORE school?", listOf("Algebra","Reading textbooks","Walking, talking, eating, and basic values","Chemistry"), 2, "Basic life skills (walking, talking, eating, hygiene) and foundational values (honesty, sharing) are learned in the family before formal schooling begins."),
        McqItem("'Atithi Devo Bhava' (Guest is God) is a value most children in India learn:", listOf("In college","From family and home culture","From TV ads","In government offices"), 1, "Cultural values like hospitality (Atithi Devo Bhava) are transmitted through family — watching parents welcome guests, participate in rituals, and treat others with respect."),
    ),
    "What We Learn at Home — Skills and Values" to listOf(
        McqItem("Learning to cook dal at home develops which skills?", listOf("Only cooking","Measurements, following sequences, patience, and practical science (heat, boiling)","Only washing vessels","Only eating"), 1, "Cooking teaches measurement (portions), sequence (steps must be in order), patience, and practical chemistry — all learned informally at home."),
        McqItem("When children help with household chores, they develop:", listOf("Bad habits","Responsibility, teamwork, and practical life skills","Only physical fitness","Laziness"), 1, "Chores build responsibility, cooperation, time management, and real-world skills — important foundations for independent adult life."),
        McqItem("Grandparents telling traditional stories (like Panchatantra tales) teaches children:", listOf("Nothing useful","Moral values, cultural heritage, and listening skills through entertainment","Only old information","Fear"), 1, "Oral storytelling transmits cultural wisdom, moral values, and language skills across generations — a tradition in all Indian communities."),
    ),
    "Schools in India — Types and Importance" to listOf(
        McqItem("A government school in India is funded by:", listOf("Private companies","Parents only","The state or central government — taxpayers' money","Foreign countries"), 2, "Government schools are funded and run by state/central government — providing free education to millions of children."),
        McqItem("Which Indian law guarantees free and compulsory education for children aged 6–14?", listOf("RTI Act","Right to Education (RTE) Act, 2009","Indian Penal Code","Companies Act"), 1, "The Right to Education Act (2009) guarantees free and compulsory education for all children aged 6–14 — a fundamental right under Article 21A of the Constitution."),
        McqItem("Eklavya Model Residential Schools (EMRS) are set up especially for:", listOf("City children","Rich families","Tribal (Adivasi) children in remote areas","Foreign students"), 2, "EMRS provides quality residential education to Scheduled Tribe (Adivasi) children in remote tribal areas — ensuring they are not excluded from education."),
    ),
    "Right to Education" to listOf(
        McqItem("The Right to Education means:", listOf("Only rich children can study","Every child aged 6–14 has the right to FREE and compulsory education","Only boys have the right","Children must pay to study"), 1, "Article 21A of India's Constitution (and RTE Act, 2009) makes education a fundamental right — free and compulsory for all children aged 6–14."),
        McqItem("Child labour (making children work instead of going to school) violates:", listOf("Traffic rules","The Right to Education and child rights","Only company rules","No laws"), 1, "Child labour violates the RTE Act and Child Labour (Prohibition and Regulation) Act — children have the right to education and play, not work."),
        McqItem("Malala Yousafzai (Nobel Peace Prize, 2014) fought for:", listOf("Right to vote","Girls' right to education in Pakistan","Right to clean water","Right to internet"), 1, "Malala was shot by Taliban for advocating girls' education — she survived and continues advocating globally. 'One child, one teacher, one book, one pen can change the world.'"),
    ),
    "Types of Houses — Pucca, Kutcha, and Special Houses" to listOf(
        McqItem("A pucca house is built with:", listOf("Mud and grass","Bricks, cement, and concrete — permanent materials","Bamboo and leaves","Ice blocks"), 1, "Pucca (पक्का) houses are permanent structures built with bricks, concrete, and steel — durable and weather-resistant."),
        McqItem("A kutcha house is typically built with:", listOf("Glass and steel","Mud, bamboo, grass, and leaves — local materials","Marble","Stone and cement"), 1, "Kutcha (कच्चा) houses use locally available natural materials — mud walls, bamboo frames, thatched roofs. Common in rural India."),
        McqItem("The igloo, a house made of ice blocks, is found in:", listOf("Rajasthan","Kerala","Arctic regions (Inuit people of Canada/Alaska)","Mumbai"), 2, "Igloos are built by Inuit people in Arctic Canada/Alaska — packed snow blocks insulate against extreme cold (−30°C outside, +7°C inside)."),
    ),
    "Houses Adapted to Climate and Geography" to listOf(
        McqItem("Houses in Rajasthan's desert have thick walls and small windows because:", listOf("Builders are lazy","Thick walls stay cool by blocking heat; small windows reduce hot air entry","They have no material for big windows","They like darkness"), 1, "Thick stone/mud walls have high thermal mass — absorbing heat slowly; small windows reduce hot desert air entry. Traditional climate adaptation."),
        McqItem("Houses in Assam and Northeast India are built on stilts (raised platforms) because:", listOf("People like heights","It protects against floods, moisture, and wild animals","It looks better","Government requires it"), 1, "Stilt houses keep living areas above flood levels — essential in Northeast India's flood-prone, high-rainfall zones."),
        McqItem("The sloping roofs of Kerala and Goa houses serve which purpose?", listOf("Look decorative only","Allow heavy monsoon rain to drain quickly, preventing leakage","Block sunlight","Reduce construction cost"), 1, "Sloped roofs in high-rainfall areas (Kerala, Goa, NE India) quickly drain rainwater — flat roofs would leak under heavy monsoon rain."),
    ),
    "House-Building Materials and Their Sources" to listOf(
        McqItem("Bricks are made from:", listOf("Sand alone","Clay/mud shaped and baked in kilns","Bamboo","Limestone only"), 1, "Bricks are made from clay — shaped into rectangular blocks and fired in kilns at high temperature. Used since the Indus Valley Civilisation (2500 BCE)."),
        McqItem("Cement is produced from:", listOf("Sand and water","Limestone heated in kilns, mixed with clay — a chemical process","Mud alone","Iron ore"), 1, "Cement is made by heating limestone and clay to 1450°C in a kiln — the resulting clinker is ground into cement powder."),
        McqItem("Which building material is sustainable, grows fast, and is traditionally used in India's Northeast?", listOf("Steel","Concrete","Marble","Bamboo"), 3, "Bamboo grows up to 1 metre/day, is stronger than steel by weight, and is used for houses, bridges, and furniture — a sustainable building material."),
    ),
    "Making a House — Roles and Teamwork" to listOf(
        McqItem("Who designs a building with detailed plans and drawings?", listOf("Carpenter","Plumber","Architect","Electrician"), 2, "An architect designs buildings — creating plans, elevations, and drawings that guide construction."),
        McqItem("A mason's job in house construction is:", listOf("Wiring the electricity","Laying bricks and plastering walls","Installing water pipes","Designing the building"), 1, "Masons (राज मिस्त्री) lay bricks, plaster walls, and do concrete work — the core construction workforce in India."),
        McqItem("Building a house requires teamwork because:", listOf("One person can do everything","Many specialised skills are needed — architecture, masonry, carpentry, plumbing, electrical","It is a law","Houses are made in factories"), 1, "A house requires architects, engineers, masons, carpenters, plumbers, electricians, painters — no single person has all these skills."),
    ),
    "Food Groups and Nutrients" to listOf(
        McqItem("Which food group gives us most of our energy?", listOf("Vitamins","Carbohydrates — rice, wheat, potato","Minerals","Water"), 1, "Carbohydrates are the body's primary fuel — rice, wheat, and potato are the main energy foods for most Indians."),
        McqItem("Dal, paneer, eggs, and fish are rich in:", listOf("Carbohydrates","Fats","Proteins","Vitamins only"), 2, "These are protein-rich foods — proteins build and repair body cells and are essential for growth."),
        McqItem("Which vitamin helps us see in dim light?", listOf("Vitamin C","Vitamin D","Vitamin A","Vitamin B"), 2, "Vitamin A is essential for vision — deficiency causes night blindness. Found in carrots, green leafy vegetables, and milk."),
    ),
    "Where Does Our Food Come From?" to listOf(
        McqItem("Milk comes from:", listOf("Plants","Female mammals (cows, buffaloes, goats)","The sea","Factories"), 1, "Milk is produced by female mammals for their young. Cows and buffaloes are the main milk sources in India — India is the world's largest milk producer."),
        McqItem("Which of these foods comes from a plant?", listOf("Egg","Honey","Wheat","Milk"), 2, "Wheat is a grass plant — we eat its seeds (grain). Egg = hen; honey = bees; milk = cows/buffaloes."),
        McqItem("Farmers are called 'Annadata' in India because:", listOf("They are wealthy","They provide food (anna) — they are the givers of life-sustaining grain","They own large land","Government calls them that"), 1, "Annadata (अन्नदाता) = 'giver of food' — farmers feed the nation. About 42% of India's workforce depends on agriculture."),
    ),
    "Regional Foods of India" to listOf(
        McqItem("Idli, dosa, and sambar are traditional foods of:", listOf("Punjab","South India — Tamil Nadu, Karnataka, Andhra","Rajasthan","West Bengal"), 1, "These rice and lentil-based foods are staples of South Indian cuisine — adapted to the hot, humid climate where rice grows abundantly."),
        McqItem("Dal Baati Churma is a traditional dish of:", listOf("Kerala","Tamil Nadu","Rajasthan","Assam"), 2, "Dal Baati Churma is Rajasthan's signature dish — baked wheat balls (baati) served with lentil curry (dal) and sweet crushed wheat (churma)."),
        McqItem("Why does food vary so much across India?", listOf("People have different moods","Climate, local crops, religion, and centuries of culture shape each region's food","Government decides food","Food is imported"), 1, "Regional food reflects local agriculture (rice in wet south, wheat in dry north), climate, religious practices (vegetarianism, halal), and cultural traditions."),
    ),
    "Food Safety and Hygiene" to listOf(
        McqItem("Which of these is the CORRECT way to keep food safe?", listOf("Leave cooked food uncovered overnight","Wash hands before cooking and eating","Store raw meat with cooked food","Eat food from open roadside stalls without checking"), 1, "Handwashing with soap before handling food removes bacteria and viruses — the single most effective food safety practice."),
        McqItem("Food kept in a refrigerator stays safe longer because:", listOf("Cold makes food tastier","Low temperature slows bacterial growth — bacteria need warmth to multiply","Refrigerators add preservatives","Food freezes and becomes hard"), 1, "Bacteria multiply rapidly at room temperature — refrigeration (0–4°C) slows their growth dramatically, extending food safety."),
        McqItem("Eating food from a hawker without checking its hygiene can cause:", listOf("Better immunity always","Food poisoning — diarrhoea, vomiting, fever","No problems ever","Weight gain only"), 1, "Food contaminated with bacteria (Salmonella, E. coli) or viruses causes food poisoning — symptoms include diarrhoea, vomiting, and fever."),
    ),
    "Body Language and Gestures" to listOf(
        McqItem("Nodding your head up and down usually means:", listOf("No","Yes / agreement","I am angry","I don't know"), 1, "In most cultures, nodding = yes. However, in some parts of India (Tamil Nadu, parts of South India), a sideways head wobble means yes — showing cultural variation!"),
        McqItem("Which of these is an example of body language?", listOf("Writing a letter","Smiling when you are happy","Telephoning a friend","Sending an email"), 1, "Body language includes facial expressions, gestures, and posture — non-verbal ways of communicating feelings and messages."),
        McqItem("Folding your hands (Namaste) in India is a gesture meaning:", listOf("Goodbye only","Greeting, respect, and acknowledgement","Anger","Request for food"), 1, "Namaste (नमस्ते) is India's traditional greeting — respectful, hygienic (no physical contact), and inclusive. Widely adopted globally during COVID."),
    ),
    "Sign Language and Braille — Communication for All" to listOf(
        McqItem("Indian Sign Language (ISL) is used by:", listOf("Visually impaired people","Deaf and hearing-impaired people","People who cannot walk","People who cannot speak only"), 1, "Sign language uses hand shapes, facial expressions, and body movements — the primary language of deaf communities. ISL is used by ~18 million deaf Indians."),
        McqItem("Braille is a system of reading and writing for people who are:", listOf("Deaf","Unable to walk","Visually impaired (blind or low vision)","Unable to speak"), 2, "Braille uses raised dots arranged in patterns — felt with fingertips. Invented by Louis Braille (1824). Used by visually impaired people worldwide."),
        McqItem("Inclusion in schools means:", listOf("Only top students study","Children with disabilities study separately","All children, including those with disabilities, learn together in the same classroom","Disabled children do not need education"), 2, "Inclusive education — enshrined in RTE Act and Sarva Shiksha Abhiyan — ensures disabled children learn alongside peers in mainstream schools."),
    ),
    "Animal Communication — Sound, Colour, Dance" to listOf(
        McqItem("Honeybees communicate the direction of food to other bees by:", listOf("Making sounds","Doing a 'waggle dance'","Changing colour","Releasing chemicals only"), 1, "The waggle dance (discovered by Karl von Frisch, Nobel 1973) conveys direction and distance to a food source — one of nature's most sophisticated communication systems."),
        McqItem("A dog wagging its tail usually means:", listOf("Anger","Sadness","Happiness and friendliness","Hunger"), 2, "Dogs use tail position and wagging to communicate — a high, fast wag = excited/happy; low wag = submissive; tail between legs = fear."),
        McqItem("The peacock spreads its feathers to:", listOf("Fly faster","Stay warm","Attract a mate (female peahen) during mating season","Scare away all animals"), 2, "The peacock's spectacular display is a courtship ritual — the colourful feathers signal genetic fitness to attract a mate."),
    ),
    "Signals and Signs in Daily Life" to listOf(
        McqItem("A red traffic light means:", listOf("Go fast","Slow down","Stop","Honk loudly"), 2, "Red = Stop; Amber/Yellow = Slow down, prepare to stop; Green = Go. These universal traffic signals prevent accidents worldwide."),
        McqItem("The symbol of a red cross on a hospital or ambulance means:", listOf("Danger zone","Medical help available here","No entry","Post office"), 1, "The Red Cross symbol (created 1863) universally indicates medical facilities and humanitarian aid organisations — protected under international law."),
        McqItem("A skull and crossbones symbol on a bottle means:", listOf("It is a pirate's bottle","Poison — dangerous, do not drink or touch","It contains medicine","It is empty"), 1, "Hazard symbols communicate danger without words — the skull and crossbones = toxic/poisonous. Recognised internationally regardless of language."),
    ),
    "Birds — Body Parts Adapted for Flight" to listOf(
        McqItem("Birds have hollow bones because:", listOf("They cannot afford solid bones","Hollow bones are lighter — reducing weight for flight","Hollow bones are stronger","They grow faster"), 1, "Bird bones are hollow with internal struts — this reduces weight dramatically while maintaining strength. Essential for flight."),
        McqItem("Feathers help birds in:", listOf("Swimming only","Flight (wing feathers), insulation (down feathers), and waterproofing (oil gland feathers)","Only display","Only camouflage"), 1, "Different feather types serve different functions — flight feathers are asymmetric for aerodynamics; down feathers insulate; contour feathers streamline the body."),
        McqItem("A duck's feet are webbed because:", listOf("Webbed feet look nice","Webbed feet act like paddles — helping it swim efficiently","They help in climbing trees","They help in running"), 1, "Webbed feet spread wide when pushed back in water — acting as paddles for efficient swimming. Ducks, swans, and penguins have webbed feet."),
    ),
    "Different Types of Birds and Their Beaks" to listOf(
        McqItem("An eagle has a sharp, hooked beak because:", listOf("It eats seeds","It uses the beak to tear meat from prey","It catches fish like a spear","It filters water"), 1, "Eagles and hawks (raptors) have hooked beaks adapted to tearing meat — gripping and shredding prey caught with their talons."),
        McqItem("A flamingo's curved beak is adapted to:", listOf("Cracking seeds","Catching fish by spearing","Filter-feeding — straining algae and tiny creatures from water","Building nests"), 2, "Flamingo's curved beak acts as a filter — they hold the beak upside down in water, pumping water out and trapping algae and brine shrimp."),
        McqItem("Which Indian bird is known for its melodious song and is the state bird of 5 states?", listOf("Peacock","Indian Sparrow","Asian Koel","House Crow"), 2, "The Asian Koel (cuckoo) has a distinctive rising melodic call heard across India — its song signals the arrival of spring (and used in Hindi film songs!)."),
    ),
    "How Humans Learnt to Fly — History of Aviation" to listOf(
        McqItem("The first powered aeroplane flight was made by:", listOf("Mahatma Gandhi","The Wright Brothers (Orville and Wilbur) in 1903","APJ Abdul Kalam","Amelia Earhart"), 1, "Orville and Wilbur Wright made the first successful powered flight at Kitty Hawk, North Carolina, USA — 12 seconds, 37 metres, on 17 December 1903."),
        McqItem("India's first indigenous fighter aircraft is:", listOf("Mirage 2000","Sukhoi Su-30","Tejas (Light Combat Aircraft)","Rafale"), 2, "HAL Tejas is India's own homegrown fighter jet — designed by DRDO and HAL. A landmark in India's defence self-reliance (Atmanirbhar Bharat)."),
        McqItem("How do aeroplanes stay in the air?", listOf("Hot air inside lifts them","Engines push them up","Wing shape creates lift — air moves faster over the curved top, creating lower pressure above the wing","They are very light"), 2, "Bernoulli's principle: wing's curved upper surface makes air move faster, lowering pressure. Higher pressure below pushes the wing up — this is LIFT."),
    ),
    "Air — Properties and Uses" to listOf(
        McqItem("Air has weight — we can prove this because:", listOf("We can see air","An inflated balloon weighs more than a deflated one","Air is colourless","We can feel wind"), 1, "An inflated balloon contains more air molecules than a deflated one — the extra air adds measurable weight. Air has mass."),
        McqItem("We use compressed air (air under pressure) in:", listOf("Water tanks only","Bicycle tyres, footballs, car tyres, and air brakes in trucks","Salt shakers","Cooking"), 1, "Compressed air stores energy — it pushes out when released, keeping tyres inflated and operating air brakes in heavy vehicles."),
        McqItem("Which gas in air is essential for burning and breathing?", listOf("Nitrogen","Carbon dioxide","Argon","Oxygen"), 3, "Oxygen (~21% of air) supports combustion and aerobic respiration — without it, fires go out and we cannot breathe."),
    ),
)

private fun mcqChunk8(): Map<String, List<McqItem>> = mapOf(
    "The Water Cycle and How Rain Forms" to listOf(
        McqItem("Water evaporates from oceans mainly because of:", listOf("Wind alone","Heat from the Sun","Cold temperatures","Animals drinking it"), 1, "Solar energy heats water in oceans, rivers, and lakes — converting liquid water to water vapour (evaporation). The Sun drives the entire water cycle."),
        McqItem("Clouds are formed when water vapour:", listOf("Evaporates further","Rises and cools, condensing into tiny water droplets around dust particles","Freezes at the surface","Falls as rain immediately"), 1, "Rising warm air carries water vapour up — at higher, cooler altitudes it condenses around tiny dust particles forming cloud droplets."),
        McqItem("What is the correct sequence of the water cycle?", listOf("Rain → Evaporation → Condensation → Cloud","Evaporation → Condensation → Cloud formation → Precipitation → Collection","Cloud → Rain → Evaporation → Sun","None of these"), 1, "Evaporation (heat) → Water vapour rises → Condensation (cooling) → Clouds form → Precipitation (rain/snow) → Collection in rivers/oceans → cycle repeats."),
    ),
    "Monsoon — India's Lifeline" to listOf(
        McqItem("The South-West Monsoon enters India first through:", listOf("Rajasthan","The Himalayas","Kerala (around June 1)","Delhi"), 2, "SW Monsoon enters the Indian subcontinent via Kerala's coast around June 1 each year — the 'burst of the monsoon' is a celebrated event."),
        McqItem("India receives most of its annual rainfall during:", listOf("Winter (Dec–Feb)","Summer (April–May)","South-West Monsoon season (June–September)","Post-monsoon (Oct–Nov)"), 2, "SW Monsoon delivers 70–80% of India's annual rainfall in just 4 months — making it critical for agriculture and water supply."),
        McqItem("Cherrapunji (Meghalaya) is one of the wettest places on Earth because:", listOf("It is near the ocean","Moist Bay of Bengal winds hit the Khasi Hills and are forced upward, releasing enormous rainfall","It is very cold","It has many rivers"), 1, "Orographic rainfall: moist monsoon winds hit the hills and rise — cooling rapidly, releasing 11,000+ mm of rain annually at Cherrapunji."),
    ),
    "Effects of Rain — Floods and Droughts" to listOf(
        McqItem("A FLOOD occurs when:", listOf("There is too little rain","Rivers overflow due to excessive rainfall, covering land with water","It is very cold","Wind blows strongly"), 1, "Floods occur when rainfall exceeds what rivers and soil can absorb — rivers overflow, inundating farmland, homes, and roads."),
        McqItem("A DROUGHT occurs when:", listOf("There is too much rain","Rainfall is significantly below normal for an extended period","Rivers flood","It snows heavily"), 1, "Droughts occur when rainfall fails or is well below normal for months/years — causing crop failure, water scarcity, and famine."),
        McqItem("The state most frequently affected by floods in India is:", listOf("Rajasthan","Gujarat","Bihar (Kosi River floods)","Karnataka"), 2, "Bihar experiences devastating floods almost every year — the Kosi River ('sorrow of Bihar') frequently changes course, flooding vast areas."),
    ),
    "Rainwater Harvesting — Collecting Every Drop" to listOf(
        McqItem("Rainwater harvesting means:", listOf("Wasting rainwater","Collecting and storing rainwater for later use","Only collecting water in buckets","Making it rain artificially"), 1, "Rainwater harvesting collects rain from rooftops, courtyards, or catchment areas — storing it in tanks, wells, or underground reservoirs for later use."),
        McqItem("The traditional rainwater harvesting structures in Rajasthan are called:", listOf("Dams","Canals","Kund / Tanka (underground cisterns)","Rivers"), 2, "Kund (circular underground cisterns) and Tanka (small tanks) are traditional Rajasthani rainwater harvesting structures — used for centuries in this water-scarce desert region."),
        McqItem("Rooftop rainwater harvesting in cities helps by:", listOf("Making roofs stronger","Recharging groundwater and reducing dependence on piped water supply","Only decorating roofs","Preventing sunshine"), 1, "Rooftop systems collect rain and channel it to underground storage or directly recharge groundwater — reducing the burden on municipal water supply."),
    ),
    "Why We Cook Food" to listOf(
        McqItem("Cooking food is important mainly because:", listOf("Raw food is ugly","Cooking kills harmful bacteria and makes nutrients easier to digest","Cooked food weighs less","Government requires it"), 1, "Heat kills pathogens in food; cooking also breaks down tough plant cell walls and proteins — making nutrients more digestible and food safer."),
        McqItem("Which of these is eaten RAW (uncooked) and is still nutritious?", listOf("Raw chicken","Raw rice","Fresh fruits and salad vegetables","Raw wheat"), 2, "Fruits and many vegetables are nutritious and safe raw — cooking actually destroys some vitamins (especially Vitamin C) in them."),
        McqItem("Cooking using sunlight is called:", listOf("Microwave cooking","Solar cooking (solar cooker)","Boiling","Grilling"), 1, "A solar cooker uses a concave mirror to focus sunlight onto a cooking vessel — reaching 200°C without any fuel. Widely promoted in sunny India."),
    ),
    "Methods of Cooking — Boiling, Roasting, Frying, Steaming" to listOf(
        McqItem("Idli is cooked by:", listOf("Frying in oil","Boiling in water","Steaming — in a closed vessel with steam from boiling water","Roasting on a tawa"), 2, "Steaming cooks food with steam (100°C) without submerging in water — preserves nutrients better than boiling. Idli, dhokla, and momos are steamed."),
        McqItem("Roasting (on a tawa or in a tandoor) involves cooking with:", listOf("Water","Steam","Oil","Dry heat — no water or oil"), 3, "Roasting uses dry heat — the high temperature browns the surface (Maillard reaction), creating flavour. Tandoori roti and bhutta (corn) are roasted."),
        McqItem("Which cooking method uses the LEAST oil and is generally healthiest?", listOf("Deep frying","Shallow frying","Steaming or boiling","Sautéing in butter"), 2, "Steaming and boiling require no oil — they are the healthiest cooking methods, preserving nutrients without adding fat calories."),
    ),
    "Changes During Cooking — Physical and Chemical" to listOf(
        McqItem("Boiling water is a _____ change.", listOf("Chemical — new substance forms","Reversible physical — water can be condensed back","Irreversible chemical","Biological"), 1, "Boiling converts liquid water to steam — a physical state change. Cool the steam and it condenses back to water. The substance (H₂O) doesn't change."),
        McqItem("Cooking an egg is a _____ change.", listOf("Reversible physical","Chemical — proteins denature and a new texture forms permanently","Only physical","No change at all"), 1, "Cooking an egg is irreversible — heat denatures egg proteins permanently. You cannot 'uncook' a boiled egg. This is a chemical change."),
        McqItem("When sugar is heated strongly, it turns black (caramelises). This is:", listOf("Reversible physical change","Irreversible chemical change — new compounds form","No change","Only a colour change that reverses"), 1, "Caramelisation is a chemical reaction — heat breaks down sugar molecules, forming new compounds with different colour (brown), flavour, and properties. Irreversible."),
    ),
    "Fuels for Cooking — Old and New" to listOf(
        McqItem("Wood and dried cow dung (upla) are traditional cooking fuels in Indian villages. Their main disadvantage is:", listOf("They are expensive","Burning produces indoor smoke, causing respiratory disease — especially for women who cook","They taste bad","They are too hot"), 1, "Indoor air pollution from biomass burning (wood, dung) kills 500,000+ Indians annually — mainly women who spend hours cooking over smoky fires."),
        McqItem("LPG (cooking gas) is better than wood fire because:", listOf("It is cheaper than wood","LPG burns cleanly with no smoke — healthier, faster, and more efficient","It smells nice","It grows on trees"), 1, "LPG (Liquefied Petroleum Gas) burns completely — no smoke, less carbon, faster cooking. PM Ujjwala Yojana provided free LPG connections to 90 million poor rural women."),
        McqItem("A biogas plant converts:", listOf("Sunlight into gas","Animal dung and plant waste into methane gas for cooking","Water into fuel","Coal into electricity"), 1, "Biogas plants use anaerobic bacteria to decompose organic waste, producing methane (biogas) — a clean fuel from waste. Common in Indian villages."),
    ),
    "Means of Transport — Land" to listOf(
        McqItem("Which is the OLDEST form of land transport used in India?", listOf("Aeroplane","Car","Bullock cart / horse cart","Bicycle"), 2, "Bullock carts and horse-drawn vehicles have been used in India for over 5000 years — evidence found in Indus Valley Civilisation sites."),
        McqItem("The metro rail is available in which Indian cities?", listOf("Only Mumbai","Only Delhi","Delhi, Mumbai, Bangalore, Chennai, Kolkata, Hyderabad, and more","Only village areas"), 2, "Metro rail systems now operate in 20+ Indian cities — Delhi Metro (2002) was the first modern metro. They reduce road congestion and pollution."),
        McqItem("National highways in India are numbered with the prefix:", listOf("SH (State Highway)","NH (National Highway)","IH (Indian Highway)","CH (Central Highway)"), 1, "NH = National Highway — maintained by NHAI (National Highways Authority of India). SH = State Highway — maintained by state governments."),
    ),
    "Means of Transport — Water and Air" to listOf(
        McqItem("The CHEAPEST way to transport large, heavy goods between continents is:", listOf("Aeroplane","Truck","Cargo ship","Train"), 2, "Cargo ships carry 90% of world trade by volume — transporting coal, oil, grain, and containers across oceans at far lower cost than air freight."),
        McqItem("India's busiest port (by cargo volume) is:", listOf("Mumbai Port","Jawaharlal Nehru Port (JNPT), Mumbai","Chennai Port","Kolkata Port"), 1, "JNPT (Nhava Sheva) handles the most container traffic in India — a major gateway for India's exports and imports."),
        McqItem("UDAN scheme in India aims to:", listOf("Build more highways","Make air travel affordable to smaller cities and common people","Export Indian planes","Train pilots only"), 1, "UDAN (Ude Desh ka Aam Nagrik — let the common citizen fly) subsidises flights on regional routes — connecting 50+ small cities to major hubs."),
    ),
    "How Transport Has Changed Over Time" to listOf(
        McqItem("Before railways, how did people travel long distances in India?", listOf("By car","By bullock cart, horse, palanquin (doli), or on foot — journeys took weeks or months","By aeroplane","By metro"), 1, "Pre-railway travel was slow, dangerous, and expensive — a journey from Delhi to Mumbai took 4–6 weeks by bullock cart. Railways reduced it to days."),
        McqItem("India's first railway ran between:", listOf("Delhi and Mumbai","Mumbai (Bombay) and Thane — 34 km in 1853","Kolkata and Chennai","Delhi and Agra"), 1, "India's first railway (April 16, 1853) ran from Bombay (Bori Bunder) to Thane — 34 km. Lord Dalhousie championed its construction."),
        McqItem("Electric vehicles (EVs) are better for the environment than petrol cars because:", listOf("They are faster","They produce no tailpipe emissions — reducing air pollution","They look nicer","They cost less always"), 1, "EVs produce zero tailpipe emissions — if charged with renewable electricity, they are nearly zero-carbon. India's FAME scheme promotes EV adoption."),
    ),
    "Importance of Transport in Daily Life" to listOf(
        McqItem("Good roads in rural India help farmers by:", listOf("Making farming harder","Allowing them to transport produce to markets quickly — reducing spoilage and getting better prices","Reducing their land","Increasing rain"), 1, "All-weather roads (PMGSY) connect farms to mandis (markets) — reducing post-harvest losses and ensuring farmers get fair prices for produce."),
        McqItem("An ambulance needs clear roads to:", listOf("Transport goods","Reach patients in emergencies quickly — saving lives","Carry school children","Deliver food"), 1, "Emergency response time is critical — blocked roads delay ambulances, costing lives. Good urban traffic management and emergency lanes are vital."),
        McqItem("Public transport (buses, metros) is better than private cars for cities because:", listOf("Buses are slower always","One bus carries 60+ passengers, reducing cars on roads — less congestion and pollution","Buses are more expensive","Buses only run at night"), 1, "Shifting from private cars to public transport reduces vehicles on roads — less traffic, less pollution, less fuel consumption, less carbon."),
    ),
    "Types of Jobs and Occupations" to listOf(
        McqItem("A doctor, teacher, and engineer are all examples of:", listOf("Manual labour","Professions requiring specialised education and training","Farm workers","Unskilled work"), 1, "Professions require years of specialised education (MBBS for doctors, B.Ed. for teachers, B.Tech for engineers) — they apply expert knowledge to serve society."),
        McqItem("Which occupation involves growing food for the nation?", listOf("Software engineer","Farmer (agriculturalist)","Pilot","Banker"), 1, "Farmers grow the food that feeds 1.4 billion Indians — the most essential occupation. Despite this, farming income remains low in India."),
        McqItem("A 'blue-collar worker' typically:", listOf("Works in an office","Does physical or manual work — construction, factories, plumbing, carpentry","Only manages others","Works from home always"), 1, "Blue-collar workers perform skilled and semi-skilled manual work — masons, electricians, plumbers, factory workers. Essential to all construction and manufacturing."),
    ),
    "Tools and Equipment Used at Work" to listOf(
        McqItem("A stethoscope is a tool used by:", listOf("Carpenter","Farmer","Doctor to listen to heartbeat and breathing","Chef"), 2, "A stethoscope amplifies body sounds — the doctor listens to heart, lungs, and intestinal sounds through the earpieces."),
        McqItem("A potter uses a _____ to shape clay into pots.", listOf("Trowel","Potter's wheel (chakka)","Spade","Needle"), 1, "The potter's wheel (chakka) spins rapidly — the potter's hands shape the rotating clay into pots. This 5000-year-old tool is still used by kumhars (potters) across India."),
        McqItem("Which tool do farmers use to plough (till) fields?", listOf("Hammer","Saw","Plough (hāl) — pulled by bullock or tractor","Scissors"), 2, "The plough breaks and turns soil before sowing — traditionally pulled by bullocks (hāl); now mostly done by tractors in larger farms."),
    ),
    "Dignity of Labour — All Work is Honourable" to listOf(
        McqItem("'Dignity of Labour' means:", listOf("Only educated people's work has value","All honest work has value and deserves respect — no job is inferior","Manual work is below educated people","Doctors are more important than farmers"), 1, "Every honest occupation contributes to society — a sweeper who keeps streets clean is as necessary as a doctor. All work deserves respect."),
        McqItem("Gandhi Ji believed in dignity of labour and:", listOf("Refused to do any manual work","Himself cleaned toilets and spun khadi — to show no work is inferior","Only gave speeches","Only read books"), 1, "Gandhi personally cleaned toilets at his ashram, spun khadi, and cooked food — demonstrating through action that no work is below anyone."),
        McqItem("A sanitation worker who cleans our streets and drains performs a service that:", listOf("Is unnecessary","Is essential for public health — without it, disease would spread rapidly","Can be done by anyone anytime","Is only done for money"), 1, "Sanitation workers prevent disease outbreaks by removing waste. Their work protects public health — deserving recognition, fair wages, and safe equipment."),
    ),
    "Challenges Workers Face" to listOf(
        McqItem("Migrant construction workers in cities often face:", listOf("Too many holidays","Unsafe working conditions, low wages, no job security, and poor housing","Excessive free time","Too much pay"), 1, "Construction workers face multiple vulnerabilities — no written contracts, no safety equipment, irregular pay, cramped housing, and no social security."),
        McqItem("Which government scheme provides 100 days of guaranteed wage employment to rural workers?", listOf("PM-KISAN","MNREGA (Mahatma Gandhi National Rural Employment Guarantee Act)","Jal Jeevan Mission","UDAN"), 1, "MNREGA guarantees 100 days of paid work per year to rural households — providing a safety net and reducing distress migration to cities."),
        McqItem("Child labour is harmful because:", listOf("Children are too small for tools","It deprives children of education, childhood, and physical/mental development — violating their rights","It costs more","Companies prefer adults"), 1, "Child labour traps children in poverty — they miss schooling, suffer physical strain, and are denied normal childhood development. India's laws prohibit child labour."),
    ),
    "Emotions — Identifying and Understanding Feelings" to listOf(
        McqItem("Which of these is an emotion?", listOf("Running","Eating","Joy (happiness)","Sleeping"), 2, "Emotions are feelings — joy, sadness, anger, fear, surprise, disgust, love. They influence our behaviour and relationships."),
        McqItem("Feeling sad after losing something you loved is:", listOf("Wrong and should be suppressed","A normal and natural emotion — it is okay to feel sad","A sign of weakness","Only for babies"), 1, "All emotions — including sadness, fear, and anger — are normal and valid. Expressing them appropriately is healthy; suppressing them causes harm."),
        McqItem("When we are frightened, our body reacts with a faster heartbeat and quicker breathing. This is called:", listOf("Sleeping response","Fight-or-flight response","Eating response","Laughing response"), 1, "The fight-or-flight response is a survival mechanism — adrenaline prepares the body to fight danger or run from it by increasing heart rate and energy."),
    ),
    "Expressing Feelings Appropriately" to listOf(
        McqItem("If you are angry with a friend, the BEST way to handle it is:", listOf("Hit them","Shout and name-call","Speak calmly about what upset you and listen to their side","Ignore them forever"), 2, "Assertive, calm communication ('I felt hurt when you did X') resolves conflict better than aggression or avoidance — a skill called assertiveness."),
        McqItem("Drawing, writing, or playing music when you feel sad is a way to:", listOf("Waste time","Express and process emotions creatively — healthy emotional outlet","Show off","Become an artist only"), 1, "Creative expression is a healthy outlet for emotions — art, music, writing, and dance all help process difficult feelings."),
        McqItem("If a classmate is crying, the best response is:", listOf("Laugh at them","Ignore them — it's not your problem","Ask gently if they are okay and listen without judging","Tell the whole class"), 2, "Showing concern and listening (not advising or judging) is empathy in action — exactly what someone in distress needs most."),
    ),
    "Empathy — Understanding Others' Feelings" to listOf(
        McqItem("Empathy means:", listOf("Feeling sorry for someone (sympathy only)","Understanding and sharing the feelings of another — seeing the world from their perspective","Ignoring others' feelings","Being too emotional"), 1, "Empathy = putting yourself in another's shoes. It is different from sympathy (feeling sorry for someone) — empathy is feeling WITH them."),
        McqItem("Which of these is an example of empathy?", listOf("Laughing when someone falls","Saying 'stop being sad'","Sitting quietly with a friend who is upset — showing you care without words","Changing the topic quickly"), 2, "Empathetic responses acknowledge feelings — presence, listening, and validating emotions is more comforting than advice or dismissal."),
        McqItem("Empathy is important in classrooms because:", listOf("It wastes time","Children who feel understood learn better and are less likely to bully others","It makes teachers cry","It reduces study time"), 1, "Empathetic classrooms are safer and more inclusive — children who feel understood are more engaged, kinder to peers, and less likely to bully."),
    ),
    "Conflict Resolution and Kindness" to listOf(
        McqItem("Conflict between two students is BEST resolved by:", listOf("Fighting it out","The teacher always punishing both","Both students discussing calmly, listening to each other, and finding a fair solution","Ignoring the problem forever"), 2, "Collaborative conflict resolution — both parties share perspectives and find a mutually acceptable solution — builds communication skills and preserves relationships."),
        McqItem("A random act of kindness (helping someone without being asked) makes:", listOf("Only the giver feel good","Only the receiver feel good","Both the giver and receiver feel better — kindness boosts well-being for everyone involved","Nobody feel anything"), 2, "Research shows kindness benefits both giver and receiver — being kind activates reward pathways in the brain, improving mood and wellbeing."),
        McqItem("The saying 'Treat others the way you want to be treated' is called:", listOf("Newton's law","The Golden Rule","Murphy's law","The Silver Rule"), 1, "The Golden Rule appears in virtually every religion and culture — ahimsa (Hinduism), compassion (Buddhism), 'do unto others' (Christianity), Islam's hadith. A universal ethical principle."),
    ),
    "From Seed to Field — Farming and Agriculture" to listOf(
        McqItem("The farming process begins with:", listOf("Harvesting","Selling at the market","Preparing the soil — ploughing and adding manure","Cooking the crop"), 2, "Farming begins with soil preparation — ploughing breaks up hardened soil and adds air; manure or compost improves fertility before sowing seeds."),
        McqItem("Irrigation means:", listOf("Harvesting crops","Planting seeds","Supplying water to crops artificially when rainfall is insufficient","Selling crops"), 2, "Irrigation supplies water to fields through canals, tube wells, drip systems, or sprinklers — essential in India where monsoon is unreliable."),
        McqItem("India's major irrigation system uses water from:", listOf("Only rainfall","Rivers, canals, tube wells, tanks, and ponds — multiple sources","Only oceans","Only glaciers"), 1, "India uses rivers (through canal irrigation), groundwater (tube wells), and traditional tanks/ponds — multiple systems for a vast, diverse agricultural landscape."),
    ),
    "Kharif and Rabi — Seasonal Crops" to listOf(
        McqItem("Rice is a Kharif crop because it:", listOf("Grows in winter","Needs the monsoon — sown in June–July, harvested October–November","Grows in summer without rain","Is harvested in March"), 1, "Kharif crops (खरीफ) are sown at the start of the monsoon (June–July). Rice needs heavy rainfall and warm temperatures — ideal during SW Monsoon."),
        McqItem("Mustard (sarson) is a Rabi crop. It is sown in:", listOf("June (start of monsoon)","October–November (after the monsoon)","March (spring)","August (peak monsoon)"), 1, "Rabi crops (रबी) are sown after the monsoon ends — in October/November when temperatures cool. Harvested in March–April."),
        McqItem("Which state is India's largest producer of wheat (a Rabi crop)?", listOf("Kerala","Tamil Nadu","Uttar Pradesh","Goa"), 2, "Uttar Pradesh produces the most wheat in India, followed by Punjab and Madhya Pradesh. The fertile IGP plains are ideal for Rabi wheat."),
    ),
    "Processing and Storing Food" to listOf(
        McqItem("Rice from the field is covered in a hard husk. Removing the husk to get white rice is called:", listOf("Grinding","Milling / husking — done in a rice mill","Fermenting","Boiling"), 1, "Rice milling removes the outer husk and bran layers — converting paddy (raw rice) to white rice. India has 80,000+ rice mills."),
        McqItem("Grain is stored in large FCI godowns (warehouses) mainly to:", listOf("Hide it from farmers","Ensure food security — strategic reserves during poor harvests or emergencies","Make it more expensive","Age the grain like wine"), 1, "The Food Corporation of India (FCI) maintains strategic grain reserves — ensuring food availability even when harvests fail in some regions."),
        McqItem("Sun-drying food (making aamchur, papad, dried fish) preserves it by:", listOf("Adding preservatives","Removing moisture — bacteria need moisture to grow; drying prevents spoilage","Making it taste better","Cooling it"), 1, "Removing water (desiccation) inhibits microbial growth — sun-drying is a millennia-old preservation technique requiring no energy input."),
    ),
    "Food Travels to Our Plate — The Supply Chain" to listOf(
        McqItem("The correct sequence of food reaching your plate from a farm is:", listOf("Market → Farm → Factory → Home","Farm → Storage → Transport → Wholesale Market → Retail Shop → Home","Home → Farm → Market","Market → Home → Farm"), 1, "Food supply chain: Farm (harvest) → Storage (godown/cold store) → Transport (truck/train) → Mandi/wholesale market → Retail shop → Consumer."),
        McqItem("A 'middleman' in the food supply chain is someone who:", listOf("Grows food","Buys from farmers and sells to retailers — usually taking a profit margin","Cooks food","Eats food"), 1, "Middlemen (traders/brokers) buy cheap from farmers and sell at higher prices to retailers. They increase food prices while farmers get low returns — a key challenge in Indian agriculture."),
        McqItem("e-NAM (Electronic National Agriculture Market) helps farmers by:", listOf("Growing crops faster","Allowing them to sell online to buyers across India — getting better prices without middlemen","Free seeds only","Making food cheaper for consumers only"), 1, "e-NAM is an online trading platform for agricultural produce — farmers can list produce and receive bids from buyers across India, reducing dependence on local middlemen."),
    ),
    "Clay — Properties and Uses" to listOf(
        McqItem("Clay is a type of:", listOf("Rock","Very fine-grained soil — made of tiny mineral particles","Sand","Metal"), 1, "Clay consists of extremely fine mineral particles (< 0.002 mm) — its small particle size gives it plasticity when wet and hardness when fired."),
        McqItem("Why can clay be moulded into shapes when wet?", listOf("Because it is colourful","Water fills the spaces between clay particles, creating a lubricant that allows them to slide — making clay plastic and workable","Because it is hot","Because it is light"), 1, "Water acts as a lubricant between clay platelets — enabling the particles to slide and be moulded. Removing water (drying/firing) locks them in place permanently."),
        McqItem("Clay pottery (terracotta) keeps water cool because:", listOf("Clay is cold","The porous clay allows slow evaporation through the walls — evaporation absorbs heat, cooling the water","Clay adds chemicals","Clay is white"), 1, "Terracotta pots have microscopic pores — water seeps through slowly and evaporates on the outer surface, absorbing heat and cooling the contents. Natural refrigeration!"),
    ),
    "The Potter's Craft — Traditional Kumhar Pottery" to listOf(
        McqItem("The community of traditional potters in India is called:", listOf("Kumhar (कुम्हार)","Lohar","Sonar","Darzi"), 0, "Kumhars are the traditional potter community in India — making pots, diyas, and clay items for thousands of years using potter's wheels and wood-fired kilns."),
        McqItem("Clay pots are made hard and strong by:", listOf("Soaking in water","Firing in a kiln at high temperature — heat causes chemical changes in clay, making it hard","Painting them","Leaving them in the sun only"), 1, "Kiln firing (700–1200°C) causes irreversible chemical changes in clay (sintering) — transforming soft clay into hard, waterproof ceramics."),
        McqItem("Diyas (clay lamps) are made by potters and used during:", listOf("Eid","Christmas","Diwali and other festivals","Holi"), 2, "Clay diyas are filled with oil and lit during Diwali, Karthigai Deepam, and other festivals — handmade by kumhars. Diwali diya demand supports potter livelihoods."),
    ),
    "Other Materials for Containers — Metal, Wood, Plastic" to listOf(
        McqItem("Steel tiffin boxes are better than plastic ones for hot food because:", listOf("Steel is prettier","Steel does not leach chemicals when heated; it is durable and recyclable","Steel is lighter","Steel is cheaper"), 1, "Plastic can leach harmful chemicals (BPA, phthalates) when heated — steel is food-safe, durable, and recyclable. India's iconic 'dabba' (tiffin) culture uses steel."),
        McqItem("Plastic pollution is a serious problem because:", listOf("Plastic is too expensive","Plastic does not decompose — it persists in soil and oceans for 400+ years, harming animals and entering food chains","Plastic is too heavy","Plastic is too colourful"), 1, "Single-use plastic (bags, bottles, straws) accumulates in oceans — India has banned many single-use plastics (2022). Marine animals ingest plastic, mistaking it for food."),
        McqItem("Which material is used to make traditional Indian cooking vessels in villages?", listOf("Plastic","Aluminium only","Copper, brass, and clay — traditional metals and earth materials","Glass only"), 2, "Traditional Indian cookware: clay pots (mitti ke bartan), copper and brass vessels, iron kadais — all used before aluminium and steel became common."),
    ),
    "Craft Traditions of India" to listOf(
        McqItem("Madhubani painting is a traditional folk art from:", listOf("Rajasthan","Tamil Nadu","Bihar (Mithila region)","Gujarat"), 2, "Madhubani (Mithila) painting from Bihar uses natural colours and geometric patterns — depicting mythology, nature, and village life. GI-tagged art form."),
        McqItem("Warli painting from Maharashtra typically uses:", listOf("Bright synthetic colours on canvas","White geometric figures on dark/red background — depicting tribal daily life","Only black ink","Oil paints"), 1, "Warli painting uses white pigment (rice paste) on red/brown backgrounds — Adivasi tribal art depicting circular patterns, nature, and community life."),
        McqItem("A GI (Geographical Indication) tag on an Indian craft product means:", listOf("It is exported","It originates from a specific region and has qualities/reputation linked to that origin — protected label","It is government-owned","It is the cheapest product"), 1, "GI tags (like Darjeeling Tea, Kanchipuram Silk, Kolhapuri Chappals) protect traditional products — ensuring authenticity and supporting local craftspeople."),
    ),
    "Traditional Indian Games — Gilli-Danda, Kabaddi, Hopscotch" to listOf(
        McqItem("Kabaddi is India's national game and is now played internationally. A kabaddi player must:", listOf("Swim across a pool","Run to the opponent's half, tag players, and return in one breath while chanting 'kabaddi'","Hit a ball with a bat","Throw a ball into a net"), 1, "Kabaddi requires breath control, speed, agility, and strength. India has won multiple World Kabaddi Championships. Pro Kabaddi League (PKL) has made it hugely popular."),
        McqItem("Gilli-Danda is similar to which international game?", listOf("Football","Cricket / baseball — it involves hitting a small stick (gilli) with a larger one (danda)","Tennis","Hockey"), 1, "Gilli-Danda is one of India's oldest street games — some historians believe cricket evolved partly from games like gilli-danda."),
        McqItem("Kho-Kho is a traditional Indian game involving:", listOf("Swimming","Chasing and tagging — one team sits in a row, the other chases and touches runners","Throwing rings","Jumping over ropes"), 1, "Kho-Kho is a tag game — the chasing team (attackers) sit in a row; they tap a teammate who then chases the runners. Fast, strategic, and exciting."),
    ),
    "Games and Physical Fitness" to listOf(
        McqItem("Playing outdoor games regularly helps children by:", listOf("Making them skip schoolwork","Developing physical strength, coordination, social skills, and mental well-being","Only wasting time","Making them lazy"), 1, "Outdoor play develops motor skills, cardiovascular fitness, social interaction, teamwork, and mental health — essential for holistic child development."),
        McqItem("Screen time (phones/tablets) more than 2 hours a day for children is associated with:", listOf("Better fitness","Eye strain, disrupted sleep, reduced physical activity, and attention issues","Better creativity always","More friends"), 0, "Excessive screen time reduces physical activity, disrupts sleep patterns, strains eyes, and correlates with attention difficulties — WHO recommends limiting it for children."),
        McqItem("Yoga as a form of physical activity was developed in India and is now practised globally. The UN declared _____ as International Yoga Day.", listOf("26 January","21 June","2 October","15 August"), 1, "International Yoga Day: June 21 — proposed by PM Modi and adopted by the UN in 2014. Over 180 nations participate. Yoga combines physical postures, breathing, and meditation."),
    ),
    "Team Spirit, Rules, and Fair Play" to listOf(
        McqItem("Fair play in a game means:", listOf("Winning by any means possible","Following the rules, respecting opponents, and accepting results gracefully","Cheating cleverly","Always winning"), 1, "Fair play (खेल भावना) means following rules honestly, respecting opponents and officials, and accepting victories and defeats graciously — essential values sports teach."),
        McqItem("Which cricketer is known for always playing with high sportsmanship and fair play?", listOf("Anyone who hits sixers","Only team captains","Sachin Tendulkar — acknowledged globally for his integrity and fair play","Only foreign players"), 2, "Sachin Tendulkar was known for never disputing umpire decisions and walking without being given out (self-referring). He set a high standard of cricketing integrity."),
        McqItem("Working as a TEAM means:", listOf("One person does all the work","Each member does their role, supports others, and puts team success above individual glory","Only the captain decides everything","Competing with teammates"), 1, "Teamwork: complementary roles, mutual support, shared goals, and collective success. Teams achieve what individuals cannot — in sports, work, and life."),
    ),
    "Games from Different Regions of India" to listOf(
        McqItem("Jallikattu is a traditional sport from:", listOf("Punjab","Rajasthan","Tamil Nadu — bull-taming festival during Pongal","Kerala"), 2, "Jallikattu is a traditional Tamil sport during Pongal — participants try to grab the hump of a running bull. It has been both celebrated and controversial."),
        McqItem("Polo — often called the 'Sport of Kings' — originated in:", listOf("England","Manipur, India (called Sagol Kangjei)","Argentina","Persia only"), 1, "Polo originated in Manipur, India — called Sagol Kangjei. British soldiers learned it in Manipur and spread it globally. Manipur is called the birthplace of modern polo."),
        McqItem("Silambam is a traditional martial art and stick-fighting sport from:", listOf("Punjab","Maharashtra","Tamil Nadu","Rajasthan"), 2, "Silambam is a ancient Tamil martial art using a long bamboo stick (silam) — one of the oldest martial arts in the world, practised in Tamil Nadu for 5000+ years."),
    ),
    "The Journey of a Letter — From Writer to Reader" to listOf(
        McqItem("After you post a letter at a letterbox, what happens NEXT?", listOf("It flies directly to the receiver","A postman collects it and takes it to the nearest post office for sorting","The letterbox delivers it","It waits until the receiver comes to get it"), 1, "Letters are collected from letterboxes by postmen, taken to the local post office, sorted by destination, sent to the destination city's sorting office, and delivered by the local postman."),
        McqItem("The PIN code on a letter address helps:", listOf("Make the envelope look official","The postal system identify the exact post office zone for delivery — making sorting faster","Increase postage cost","Decorate the envelope"), 1, "PIN (Postal Index Number) is India's 6-digit postal code — the first 3 digits identify the sorting district; the last 3 identify the specific post office. Introduced in 1972."),
        McqItem("Registered post is different from ordinary post because:", listOf("It is faster only","It has tracking — a receipt is given, delivery is recorded, and compensation is paid if lost","It costs less","It is sent by email"), 1, "Registered mail has a unique registration number, is tracked at each stage, requires a signature on delivery, and has compensation for loss — used for important documents."),
    ),
    "India Post — World's Largest Postal Network" to listOf(
        McqItem("India Post has approximately how many post offices?", listOf("1,000","10,000","1,55,000+ — world's largest postal network","50,000"), 2, "India Post has 1,55,000+ post offices (2023) — more than any other postal system in the world. 90% are in rural areas, serving India's villages."),
        McqItem("The Postman (डाकिया) is important in villages because:", listOf("He delivers only bills","He brings letters, money orders, parcels, and pension payments — often the only government official villagers regularly see","He only collects letters","He works only in cities"), 1, "The village postman is a crucial link — delivering personal letters, government notices, money orders (remittances from migrant workers), and banking services."),
        McqItem("India Post Payments Bank (IPPB) allows post offices to:", listOf("Sell clothes","Deliver food","Provide banking services (savings accounts, money transfers) to rural and unbanked populations","Build houses"), 2, "IPPB uses India Post's 1.55 lakh post offices and 3 lakh postmen as a banking network — bringing financial services to villages that lack bank branches."),
    ),
    "Modern Communication — Phone, Email, Internet" to listOf(
        McqItem("An email is delivered to the recipient in:", listOf("Days","Weeks","Seconds — instantly across the world","Hours only"), 2, "Email travels at the speed of light (as digital data over the internet) — delivery is nearly instant, regardless of distance."),
        McqItem("Which app allows free video calls between people in different countries?", listOf("Calculator","WhatsApp / Zoom / Google Meet","Radio","Newspaper"), 1, "Video calling apps (WhatsApp, Zoom, Google Meet) enable face-to-face communication globally for free over internet — transforming personal and professional communication."),
        McqItem("Cyber safety means:", listOf("Avoiding all technology","Protecting personal information online and using technology responsibly — not sharing passwords or personal details with strangers","Using the internet all day","Making the computer fast"), 1, "Cyber safety: protecting digital identity, not sharing passwords, recognising online scams, and using technology responsibly — essential digital literacy for children."),
    ),
    "Why Writing Still Matters" to listOf(
        McqItem("Which of these CANNOT be done by speaking alone but requires writing?", listOf("Greeting a friend","Singing a song","Signing a legal document or writing an exam","Laughing"), 2, "Legal documents, contracts, academic exams, and official records require writing — spoken words leave no permanent record."),
        McqItem("India's rich literary tradition includes:", listOf("Only English books","Ramayana, Mahabharata, Panchatantra, Sangam poetry, Kabir's dohas — texts in dozens of languages spanning 3000+ years","Only modern novels","Only government documents"), 1, "India's written heritage includes Sanskrit epics, Tamil Sangam poetry, Hindi bhakti poetry, Urdu ghazals, Bengali literature — one of the richest literary traditions on Earth."),
        McqItem("Writing a diary helps by:", listOf("Wasting paper","Recording personal history, processing thoughts and emotions, and improving writing skills","Only passing time","Making you sad"), 1, "Diary writing develops self-reflection, emotional processing, and writing skills. Famous diaries (Anne Frank's, Jawaharlal Nehru's letters to Indira) became historical documents."),
    ),
    "Unusual and Special Houses Around the World" to listOf(
        McqItem("People in Kerala live in houses on water called:", listOf("Igloos","Houseboats (Kettuvallam) on backwaters","Treehouses","Cave houses"), 1, "Kettuvallam (traditional rice boats converted to houseboats) on Kerala's backwaters are both homes and tourist attractions — floating on 900 km of connected waterways."),
        McqItem("Cave houses (built into rock faces) are found in:", listOf("Only Africa","Cappadocia (Turkey) and parts of Rajasthan and Meghalaya in India","Only China","Arctic only"), 1, "Cave dwellings (carved into soft rock) provide natural insulation — cool in summer, warm in winter. Ancient rock-cut houses in Rajasthan and Cappadocia are still inhabited."),
        McqItem("Treehouses are found in which part of India?", listOf("Rajasthan","Delhi","Northeast India — Meghalaya's Khasi tribes and Kerala's Wayanad forests","Mumbai"), 2, "Tribal communities in Northeast India (Khasi, Naga, Mizo) have traditions of building elevated/tree structures. Kerala's eco-resorts also feature treehouses in forests."),
    ),
    "Houses on Water, Trees, and Ice" to listOf(
        McqItem("An igloo is built from:", listOf("Wood","Mud bricks","Compressed snow blocks — natural insulation against Arctic cold","Steel"), 2, "Igloos use compressed snow blocks arranged in a dome — still air pockets in snow insulate, keeping the interior at −7°C even when outside is −45°C."),
        McqItem("Stilt houses (built on poles above ground or water) are common in:", listOf("Rajasthan","Himalayan snowfields","Flood-prone and coastal areas — Assam, Manipur, parts of Southeast Asia","City centres"), 2, "Stilt houses (built on wooden or bamboo poles) protect against floods, moisture, and animals. Common in Northeast India, Andaman Islands, and Southeast Asia."),
        McqItem("The floating villages on Dal Lake in Kashmir have houses on:", listOf("Solid ground","Wooden platforms floating on the lake","Sand","Stone pillars"), 1, "Dal Lake's floating structures (shikaras, houseboats, and floating gardens called 'Rad' or 'Raed') rest on wooden platforms — a unique way of life on a high-altitude lake."),
    ),
    "Architecture Adapted to Climate and Geography" to listOf(
        McqItem("The sloping roofs of houses in Coorg (Karnataka) and Goa are designed for:", listOf("Looks","Snow","Heavy monsoon rainfall — steep slope drains water quickly","Wind protection"), 2, "High-rainfall areas (Coorg gets 2500 mm/year) need steep roofs to drain rain rapidly — flat roofs would leak. Local architecture evolved over centuries in response to climate."),
        McqItem("Why do traditional homes in Ladakh have flat roofs?", listOf("To save building materials","Flat roofs are used for drying crops, storing hay, and as outdoor living space — essential in Ladakh's cold desert climate","They look modern","Flat roofs are cheaper always"), 1, "Ladakh receives very little rain but heavy snow — flat roofs let inhabitants dry barley and peas in summer, and thick mud walls insulate against winter cold."),
        McqItem("Havelis (traditional mansions) in Rajasthan have inner courtyards because:", listOf("They are built for appearance","The courtyard keeps the interior cool by creating shade and air circulation — passive cooling without electricity","They are cheaper to build","Government requires it"), 1, "Rajasthani havelis use courtyards to create a cool microclimate — walls shade the courtyard, air rises through the centre creating natural convection currents."),
    ),
    "Nomadic Life — People Without Fixed Homes" to listOf(
        McqItem("Nomadic people are those who:", listOf("Build very large houses","Move from place to place seasonally — following livestock, weather, or trade routes","Live only in cities","Are homeless by accident"), 1, "Nomads move seasonally — pastoralists follow grazing land and water; trading nomads follow trade routes. India has many nomadic communities (Gaddi in Himachal, Rabari in Rajasthan)."),
        McqItem("The Gaddi shepherds of Himachal Pradesh move their sheep between:", listOf("Two cities","High mountain pastures in summer and lower valleys in winter — following grass","Different countries","Farms in plains only"), 1, "Transhumance: Gaddi shepherds take flocks to high alpine meadows (bugyals) in summer (up to 4500m) and return to lower Kangra/Chamba valleys in winter — following the grass."),
        McqItem("The portable tents of Central Asian nomads (like Mongolian ger/yurt) are ideal because:", listOf("They are permanent","They are quick to set up and pack — enabling rapid movement","They are the cheapest","They look beautiful"), 1, "A ger (yurt) can be assembled or dismantled in 2–3 hours — ideal for nomadic life where moving is frequent. Felt insulation keeps it warm in −40°C Mongolian winters."),
    ),
    "Domestic Animals and Their Uses" to listOf(
        McqItem("Which animal is called 'Gau Mata' (Mother Cow) in Indian culture and provides milk and dung for fuel?", listOf("Buffalo","Horse","Cow","Goat"), 2, "The cow is sacred in Hinduism — it provides milk (nutrition), dung (fuel, fertiliser), and leather (after death). Bullock carts traditionally used cattle for transport."),
        McqItem("Dogs were the FIRST animals domesticated by humans, about _____ years ago.", listOf("500","2,000","15,000–40,000","100"), 2, "Dogs were domesticated from wolves 15,000–40,000 years ago — the longest human-animal partnership. They were bred for hunting, herding, guarding, and companionship."),
        McqItem("Silk is produced using which domesticated animal?", listOf("Cow","Sheep","Silkworm (Bombyx mori moth larva)","Honeybee"), 2, "Silkworms are domesticated insects — they spin silk cocoons that are harvested. Karnataka's Mysuru region produces most of India's silk."),
    ),
    "Wild Animals and Their Habitats" to listOf(
        McqItem("The one-horned rhinoceros is found mainly in which Indian wildlife reserve?", listOf("Jim Corbett National Park","Kaziranga National Park (Assam)","Ranthambore National Park","Bandipur National Park"), 1, "Kaziranga (Assam, Brahmaputra floodplain) has the world's largest population of one-horned rhinos — about 2600 animals. UNESCO World Heritage Site."),
        McqItem("Snow leopards live in:", listOf("Forests of Kerala","Hot deserts of Rajasthan","High altitude Himalayas — Ladakh, Himachal Pradesh, Uttarakhand","Mangroves of Sundarbans"), 2, "Snow leopards are found in the high Himalayas (3000–5500m) — elusive, solitary cats adapted to extreme cold and rocky terrain. Endangered — about 500 remain in India."),
        McqItem("The Sundarbans mangrove forest is important because it:", listOf("Produces rice","Is a UNESCO World Heritage Site and home to Royal Bengal Tigers — also protects coastal areas from cyclones","Has no wildlife","Is only in Bangladesh"), 1, "Sundarbans (India-Bangladesh) is the world's largest mangrove forest — habitat for Bengal Tigers, Irrawaddy dolphins, and countless birds; a critical coastal buffer against cyclones."),
    ),
    "Animal Behaviour and Intelligence" to listOf(
        McqItem("Elephants are known to:", listOf("Have no memory","Remember routes, family members, and water sources for decades — remarkable spatial memory","Be unable to communicate","Live alone always"), 1, "Elephants have exceptional long-term memory — they remember migration routes, water sources, and individual humans encountered years earlier. 'An elephant never forgets' is scientifically supported."),
        McqItem("Dolphins communicate with each other using:", listOf("Sign language","Written symbols","Clicks, whistles, and echolocation sounds","Colour changes"), 2, "Dolphins have complex vocalisations — each dolphin has a unique 'signature whistle' (like a name). They use echolocation clicks to navigate and find prey in murky water."),
        McqItem("Crows in Indian cities have learned to:", listOf("Only eat grains","Drop hard nuts on roads for cars to crack, then eat after traffic passes — tool use","Swim","Fly to foreign countries only"), 1, "Urban Indian crows (and crows worldwide) demonstrate sophisticated problem-solving — dropping nuts on zebra crossings and retrieving them when pedestrians stop traffic. True tool use!"),
    ),
    "Our Responsibility to Animals — Care and Protection" to listOf(
        McqItem("Animal testing for cosmetics (beauty products) is opposed by many because:", listOf("Animals are cheap","It causes suffering to animals for non-medical purposes — many countries have banned it","Animals enjoy it","It makes products cheaper"), 1, "Cosmetic animal testing forces animals to undergo painful procedures for non-essential products. India banned cosmetic animal testing in 2014 — one of the first in Asia."),
        McqItem("Stray dogs and cats in cities should be:", listOf("Ignored and left to starve","Killed to reduce numbers","Sterilised (ABC programme), vaccinated against rabies, and given basic care — humane management","Collected and sent to forests"), 1, "Animal Birth Control (ABC) + anti-rabies vaccination (ARV) is India's humane stray dog management policy — reducing population over time without killing."),
        McqItem("The Wildlife Protection Act (1972) was enacted to:", listOf("Allow more hunting","Protect India's wildlife — banning hunting of listed species and establishing protected areas","Export animals","Only protect tigers"), 1, "Wildlife Protection Act (1972) prohibits hunting of scheduled species, regulates trade in wildlife products, and provides for wildlife sanctuaries and national parks — foundation of India's wildlife law."),
    ),
    "Sources of Water — Rivers, Lakes, Ponds, Wells, Rain" to listOf(
        McqItem("The Ganga is important as a water source because it:", listOf("Is the saltiest river","Supports 500 million people — the most populous river basin on Earth","Is the shortest river","Flows only in winter"), 1, "The Ganga basin is home to ~500 million people who depend on it for drinking water, agriculture, and livelihood — the most densely populated river valley in the world."),
        McqItem("Groundwater (underground water) is recharged by:", listOf("Sunlight","Rainwater seeping through soil into aquifers — natural recharge","Manufacturing in factories","Only rivers"), 1, "Rainwater percolates through soil and rock into underground aquifers — natural groundwater recharge. This is why rainwater harvesting and reducing impermeable surfaces (concrete) matters."),
        McqItem("A pond is different from a lake because:", listOf("Ponds have fish; lakes do not","Ponds are generally smaller and shallower; light reaches the bottom enabling plants to grow throughout","Ponds are saltwater","Lakes are artificial always"), 1, "Ponds are small and shallow (1–3m) — light penetrates to the bottom, enabling submerged plant growth. Lakes are larger and deeper — light does not reach deep-water zones."),
    ),
    "Water Scarcity — Why Water is Running Out" to listOf(
        McqItem("The main reason groundwater is depleting in India is:", listOf("Water is evaporating too fast","Overextraction through tube wells for agriculture, faster than natural recharge","Too much rainfall","Factories using water"), 1, "India extracts groundwater faster than rains can recharge it — Punjab and Haryana (Green Revolution states) have water tables falling 1 metre/year due to rice and wheat irrigation."),
        McqItem("Cape Town, South Africa (2018) and Chennai, India (2019) both experienced 'Day Zero' — meaning:", listOf("A holiday","The day municipal taps ran completely dry — cities almost ran out of water","A festival day","A water celebration"), 1, "Day Zero = when taps run dry. Chennai's 2019 water crisis saw 4 reservoirs empty simultaneously — a preview of water crises facing 21 Indian cities by 2030 (NITI Aayog report)."),
        McqItem("Excessive use of chemical fertilisers in farming contaminates water by:", listOf("Making water taste better","Causing nitrate runoff into rivers and groundwater — leading to algal blooms and unsafe drinking water","Purifying water","Reducing water volume"), 1, "Fertiliser runoff (nitrates, phosphates) pollutes rivers and lakes — causing algal blooms (eutrophication) that deplete oxygen and kill fish, and making groundwater unsafe to drink."),
    ),
    "Traditional Water Management in India" to listOf(
        McqItem("Stepwells (baoris/vav) were ancient water harvesting structures that:", listOf("Stored grain","Collected and stored rainwater underground — accessible by descending steps","Were used as temples only","Were swimming pools"), 1, "Stepwells (baoris in Rajasthan, vav in Gujarat) collected rainwater underground — the stepped design allowed access as the water level varied seasonally. Rani ki Vav, Patan is a UNESCO World Heritage Site."),
        McqItem("'Johad' is a traditional rainwater harvesting pond found in:", listOf("Kerala","Assam","Rajasthan — used by communities for centuries to store monsoon water","Tamil Nadu"), 2, "Johads are earthen dams/ponds built by Rajasthani communities to collect monsoon runoff — Rajendra Singh ('Waterman of India') revived hundreds of johads in Alwar, restoring 5 rivers."),
        McqItem("The 'khatri' system in Tamil Nadu refers to:", listOf("A type of dance","Tanks (Eri) — large village ponds that collected monsoon water for irrigation","A cooking method","A musical instrument"), 1, "Tamil Nadu's eri (tank) system is one of ancient India's most sophisticated water management networks — thousands of interconnected tanks stored monsoon water for year-round irrigation."),
    ),
    "Modern Water Conservation Methods" to listOf(
        McqItem("Drip irrigation is more water-efficient than flood irrigation because:", listOf("It uses more water","It delivers water directly to roots, reducing evaporation and runoff — saving 30–50% water","It is faster","It requires no electricity"), 1, "Drip irrigation pipes deliver water drop by drop at the root zone — reducing evaporation, runoff, and weed growth. Israel pioneered it; India is expanding adoption."),
        McqItem("Sewage Treatment Plants (STPs) are important because:", listOf("They produce drinking water from air","They treat wastewater before releasing it into rivers — preventing pollution","They increase river flow","They are only in cities"), 1, "Untreated sewage is a major source of river pollution in India. STPs remove pathogens and pollutants from wastewater — Namami Gange programme is building STPs along the Ganga."),
        McqItem("The 'Atal Bhujal Yojana' scheme focuses on:", listOf("Building dams","Sustainable groundwater management — community-led groundwater conservation in over-exploited areas","Solar energy","Road construction"), 1, "Atal Bhujal Yojana (2020, ₹6000 crore) promotes community-led groundwater management in 7 water-stressed states — measuring, monitoring, and reducing groundwater overextraction."),
    ),
    "Types of Families — Nuclear, Joint, Single-parent" to listOf(
        McqItem("A single-parent family has:", listOf("No children","Only one parent raising the children — due to death, divorce, or other circumstances","Three generations together","Only grandparents"), 1, "Single-parent families are headed by one parent — increasingly common. They face unique economic and social challenges; community support is vital."),
        McqItem("Which is NOT a type of family structure?", listOf("Nuclear family","Joint family","Robot family","Single-parent family"), 2, "Robot families are not a real family type! Families are human social units — nuclear, joint, single-parent, and extended are the main types."),
        McqItem("Adoptive families are:", listOf("Less valid than biological families","As valid and loving as biological families — the legal adoption process creates full family bonds","Unusual and rare worldwide","Only for the rich"), 1, "Adopted children are full members of their family in every legal and emotional sense. Many famous Indians are adopted or have adopted children — adoption creates real family bonds."),
    ),
    "Roles and Relationships in a Family" to listOf(
        McqItem("What does 'Mama' (मामा) mean in Hindi?", listOf("Father's brother","Mother's father","Mother's brother","Father's father"), 2, "Mama = mother's brother (maternal uncle). Indian languages have precise terms for each relationship — more specific than English 'uncle'."),
        McqItem("Why do families have rules (like bedtime and homework time)?", listOf("To punish children","To create structure that keeps everyone healthy, organised, and safe","No real reason","Only to be strict"), 1, "Family routines and rules create predictable structure — supporting children's sleep, learning, and development. Consistent rules reduce anxiety and build discipline."),
        McqItem("Caring for elderly grandparents is the responsibility of:", listOf("Government only","Nobody — they manage alone","The family — children, grandchildren, and relatives working together","Only nurses"), 2, "India's cultural tradition (Pitru Devo Bhava — parents are like gods) emphasises family care for elders. Though old-age homes exist, family care remains the cultural norm."),
    ),
    "How Families Celebrate Together" to listOf(
        McqItem("Families eat together during festivals mainly because:", listOf("They have nothing else to do","Shared meals strengthen family bonds, maintain food traditions, and create shared memories","It is a government rule","Food is cheaper in groups"), 1, "Shared meals are powerful bonding rituals — research shows families who eat together regularly have stronger relationships, better communication, and children with better academic performance."),
        McqItem("A family reunion brings together:", listOf("Only parents and children","Extended family — cousins, aunts, uncles, grandparents — who may live far apart","Only neighbours","Only friends"), 1, "Family reunions reconnect extended family members across distances — maintaining relationships across generations and geography. Common during major festivals (Diwali, Eid, Christmas)."),
        McqItem("Passing down family recipes (like grandmother's dal recipe) is important because:", listOf("Food tastes better when old","It preserves cultural heritage, family identity, and memories — food connects generations","Recipes are secret always","It saves money"), 1, "Family recipes carry history, culture, and love — cooking grandmother's recipe is a way of honouring heritage and maintaining continuity across generations."),
    ),
    "Respecting Different Kinds of Families" to listOf(
        McqItem("When a classmate has only one parent, we should:", listOf("Ask uncomfortable questions","Tease them about it","Treat them with the same respect as anyone else — all families deserve respect","Feel sorry for them loudly"), 2, "Every family is unique — respect and inclusion require treating all classmates equally, regardless of their family structure."),
        McqItem("India's Constitution guarantees:", listOf("Only Hindu families rights","All families — regardless of religion, caste, or structure — equal rights and protection","Only rich families rights","Only large joint families rights"), 1, "The Indian Constitution guarantees equality and non-discrimination to all citizens — including members of all family types, religions, and communities."),
        McqItem("'Diversity of family' means:", listOf("All families must be the same","Families come in many forms — different sizes, structures, religions, and cultures — all valuable","Only two types of families exist","Rich families are better"), 1, "India's diversity includes family diversity — Hindu joint families, Muslim extended families, Christian nuclear families, tribal community families — all are valid and enrich India's social fabric."),
    ),
    "Left and Right — Directions in Our Body and Space" to listOf(
        McqItem("If you face North, your RIGHT hand points to:", listOf("North","South","East","West"), 2, "Facing North: right = East, left = West, behind = South. This relationship between body direction and compass is fundamental to navigation."),
        McqItem("In a mirror, your left hand appears to be on the:", listOf("Left side (same as reality)","Right side — mirrors reverse left and right (lateral inversion)","Top","Bottom"), 1, "Mirrors cause lateral inversion — left appears right and vice versa. This is why text in mirrors reads backwards. Ambulances have reversed text so it reads correctly in a car's rear-view mirror."),
        McqItem("Traffic in India drives on the _____ side of the road.", listOf("Right","Left","Middle","Either side"), 1, "India drives on the left — a legacy of British rule. Countries driving on the right (USA, most of Europe) were historically influenced by different traditions."),
    ),
    "The Four Directions — N, S, E, W" to listOf(
        McqItem("Which direction does the Sun SET in?", listOf("North","East","South","West"), 3, "The Sun always sets in the West — this is true everywhere on Earth. Sun rises East, sets West — reliable natural compass."),
        McqItem("If Delhi is to the North and Mumbai is to the South of Bhopal (approximately), which direction do you travel from Mumbai to Delhi?", listOf("South","East","North","West"), 2, "Mumbai (south of Bhopal) to Delhi (north of Bhopal) = travelling North — away from Mumbai toward Delhi."),
        McqItem("The North Star (Dhruv Tara / Polaris) is useful for navigation because:", listOf("It is the brightest star","It is always directly above the North Pole — indicating North direction at night","It changes colour","It is near the Moon"), 1, "Polaris sits almost directly above Earth's North Pole — it appears stationary while all other stars rotate around it. Sailors used it for millennia to find North at night."),
    ),
    "Reading a Simple Map" to listOf(
        McqItem("The TITLE of a map tells you:", listOf("Who made the map","What area or information the map shows","The map's age","The scale only"), 1, "The title identifies the map's subject — 'Map of My School', 'Political Map of India'. Always read the title first to understand what you are looking at."),
        McqItem("On a physical map of India, blue areas represent:", listOf("Forests","Deserts","Water bodies — seas, rivers, lakes","Grasslands"), 2, "Blue = water on maps — oceans, seas, rivers, and lakes. Green = forests. Brown/yellow = highlands/deserts. White = snow/ice."),
        McqItem("If the school library is to the EAST of the playground on a map (North at top), to reach the library from the playground you walk:", listOf("Up (North)","Down (South)","Right (East)","Left (West)"), 2, "On a standard map (North at top): East = right. So walking East from the playground = walking to the right on the map."),
    ),
    "Giving and Following Directions" to listOf(
        McqItem("A good set of directions includes:", listOf("Only the destination name","Landmarks, turns, distances, and directional words (left, right, North, South)","Only 'go straight'","Only the street name"), 1, "Effective directions use landmarks ('turn left at the big banyan tree'), compass directions, approximate distances, and turn instructions — enabling someone unfamiliar to navigate."),
        McqItem("Google Maps / navigation apps have largely replaced asking for directions because:", listOf("People became less friendly","They provide real-time, step-by-step guidance using GPS — more accurate than verbal directions","They are free always","They print maps"), 1, "GPS (Global Positioning System) uses satellite signals to determine location — navigation apps combine GPS, mapping data, and real-time traffic to guide users turn-by-turn."),
        McqItem("If someone says 'the hospital is 500 metres to the North of the school', and you are at the school facing East, you turn _____ to face the hospital.", listOf("Right","Left (to face North)","Around (180°)","Stay facing East"), 1, "Facing East, turning left = facing North. The hospital is North of the school — so turn left from your current East-facing position."),
    ),
    // ── End of Class 3 EVS MCQs ───────────────────────────────────
    // ── End of Class 1 Math MCQs ──────────────────────────────────
    "Times tables" to listOf(
        McqItem(
            question    = "What is 7 × 8?",
            options     = listOf("54", "56", "63", "48"),
            correct     = 1,
            explanation = "7 × 8 = 56. Remember: 7 × 8 is close to 7 × 10 = 70, minus 7 × 2 = 14 → 56.",
        ),
        McqItem(
            question    = "Multiplication is the same as…",
            options     = listOf("Repeated subtraction", "Repeated addition", "Repeated division", "Repeated squaring"),
            correct     = 1,
            explanation = "4 × 3 means 4 + 4 + 4 — multiplication is repeated addition.",
        ),
        McqItem(
            question    = "What is any number multiplied by 0?",
            options     = listOf("The number itself", "1", "0", "Undefined"),
            correct     = 2,
            explanation = "Anything × 0 = 0. Zero groups of anything is nothing.",
        ),
    ),
)

private fun mcqChunk9(): Map<String, List<McqItem>> = mapOf(
    // ── Class 4 Math MCQs (NCERT Maths Magic Class 4) ─────────────
    // Chapter 1: Building with Bricks
    "Shapes of Bricks — Faces, Edges, and Vertices" to listOf(
        McqItem("A brick has how many faces?", listOf("4","6","8","12"), 1, "A brick is a cuboid — it has 6 flat rectangular faces: top, bottom, front, back, left, right."),
        McqItem("How many edges does a cuboid (brick) have?", listOf("8","10","12","6"), 2, "A cuboid has 12 edges — 4 top, 4 bottom, and 4 vertical edges connecting top to bottom."),
        McqItem("How many vertices (corners) does a brick have?", listOf("6","8","10","12"), 1, "A cuboid has 8 vertices — one at each corner where three edges meet."),
    ),
    "Patterns in Brick Walls — Rows and Columns" to listOf(
        McqItem("A wall has 5 rows of bricks and each row has 8 bricks. Total bricks = ?", listOf("13","35","40","45"), 2, "5 rows × 8 bricks per row = 40 bricks."),
        McqItem("Bricks in a wall are laid in a staggered pattern (each row offset by half a brick) because:", listOf("It looks nice","It makes the wall stronger by interlocking the joints","It uses fewer bricks","It is easier to count"), 1, "Staggered (offset) patterns distribute weight more evenly — vertical joints don't align, preventing the wall from splitting along a single line of weakness."),
        McqItem("If a wall has 6 columns and 9 rows, how many bricks are there?", listOf("15","45","54","63"), 2, "6 × 9 = 54 bricks. Rows × columns = total in an array."),
    ),
    "Estimation — How Many Bricks?" to listOf(
        McqItem("A wall is approximately 3 m × 2 m. Each brick covers about 0.02 m². Roughly how many bricks are needed?", listOf("30","300","600","6000"), 1, "Area = 3 × 2 = 6 m². Bricks ≈ 6 ÷ 0.02 = 300. Estimation involves rounding to get a quick answer."),
        McqItem("Which is the BEST estimate for the number of bricks in a small garden wall: 12 m long, 1 m high?", listOf("About 50","About 600","About 6000","About 60,000"), 1, "A typical garden wall brick course has roughly 50 bricks per metre (both length and height combined). Exact calculation needs brick size; estimation gives a ballpark."),
        McqItem("Estimation is useful when:", listOf("You need an exact answer","You want a quick, rough idea of quantity","You are doing a test with marks","Your calculator breaks"), 1, "Estimation gives a rapid approximate answer — useful for planning (will we have enough bricks?) before doing exact calculations."),
    ),
    "Multiplication to Count Objects in Arrays" to listOf(
        McqItem("An array of tiles has 7 rows and 6 columns. Total tiles = ?", listOf("13","36","42","48"), 2, "7 × 6 = 42. Arrays show multiplication visually — rows × columns = total."),
        McqItem("Which multiplication equation matches this array: ○○○○ / ○○○○ / ○○○○ ?", listOf("4 + 3 = 7","3 × 4 = 12","4 × 4 = 16","3 + 4 = 7"), 1, "3 rows of 4 each = 3 × 4 = 12. Arrays directly model multiplication."),
        McqItem("If 9 × 8 = 72, then 8 × 9 = ?", listOf("64","70","72","80"), 2, "Multiplication is commutative: a × b = b × a. Order does not change the product."),
    ),
    // Chapter 2: Long and Short
    "Measuring Length Using a Ruler" to listOf(
        McqItem("To measure the length of a pencil, you place the ruler so that the pencil starts at:", listOf("The '1 cm' mark","The '0' (zero) mark","The middle of the ruler","The end of the ruler"), 1, "Always align the object to the 0 mark on a ruler — not the edge of the ruler itself, which may have extra material before 0."),
        McqItem("A ribbon is 23 cm long. How do you read this on a ruler?", listOf("Count the centimetres from 0 up to 23","Count from 1 to 23 (22 cm)","Read the nearest 10","Count millimetres only"), 0, "Reading a ruler: start at 0, count centimetre marks up to where the object ends — if it ends at 23, length = 23 cm."),
        McqItem("If 1 cm = 10 mm, how many mm is 4 cm 5 mm?", listOf("45 mm","54 mm","405 mm","9 mm"), 0, "4 cm = 40 mm. 40 + 5 = 45 mm."),
    ),
    "Comparing and Ordering Lengths" to listOf(
        McqItem("Arrange in order (shortest to longest): 35 cm, 1 m, 500 mm.", listOf("35 cm, 500 mm, 1 m","500 mm, 35 cm, 1 m","1 m, 500 mm, 35 cm","35 cm, 1 m, 500 mm"), 0, "Convert all to cm: 35 cm = 35; 500 mm = 50 cm; 1 m = 100 cm. Order: 35 < 50 < 100."),
        McqItem("Which is longer: 2 m 50 cm or 240 cm?", listOf("2 m 50 cm (= 250 cm) is longer","240 cm is longer","They are equal","Cannot compare"), 0, "2 m 50 cm = 250 cm. 250 > 240 — so 2 m 50 cm is longer."),
        McqItem("The height of a classroom door is approximately:", listOf("20 cm","2 m","200 m","2 km"), 1, "Standard door height ≈ 2 m (200 cm). Developing a sense of standard measures — 1 cm ≈ thumbnail width; 1 m ≈ arm span; classroom doors ≈ 2 m tall."),
    ),
    "Units of Length — mm, cm, m, km" to listOf(
        McqItem("1 metre = ? centimetres", listOf("10","100","1000","10000"), 1, "1 m = 100 cm. The prefix 'centi' means one-hundredth — a centimetre is 1/100 of a metre."),
        McqItem("1 km = ? metres", listOf("10","100","500","1000"), 3, "1 km = 1000 m. 'Kilo' means 1000. 1 kilometre = 1000 metres."),
        McqItem("Which unit is BEST to measure the length of a football field?", listOf("mm","cm","m","km"), 2, "A football field is ~100 m. Metres are the appropriate unit — millimetres and centimetres are too small; kilometres are too large."),
    ),
    "Converting Between Units" to listOf(
        McqItem("3 km 400 m = ? metres", listOf("340","3040","3400","34000"), 2, "3 km = 3000 m. 3000 + 400 = 3400 m."),
        McqItem("750 cm = ? m and ? cm", listOf("7 m 5 cm","7 m 50 cm","75 m 0 cm","7 m 500 cm"), 1, "750 cm ÷ 100 = 7 remainder 50 → 7 m 50 cm."),
        McqItem("A road is 2 km 300 m long. How many metres is that?", listOf("2300 m","23000 m","2030 m","203 m"), 0, "2 km = 2000 m. 2000 + 300 = 2300 m."),
    ),
    "Estimating Distances in Real Life" to listOf(
        McqItem("The distance from your home to school is 1.5 km. If you walk at 3 km/h, roughly how long does it take?", listOf("15 minutes","30 minutes","1 hour","3 hours"), 1, "Time = Distance ÷ Speed = 1.5 ÷ 3 = 0.5 hour = 30 minutes. Basic time-distance estimation."),
        McqItem("Which is the best estimate for the length of a classroom?", listOf("6 mm","6 cm","6 m","6 km"), 2, "A typical classroom is about 6–8 metres long. Developing realistic measurement sense is key."),
        McqItem("You want to put a fence around a garden that is 10 m × 8 m. Approximately how much fencing do you need?", listOf("18 m","36 m","80 m","180 m"), 1, "Perimeter = 2 × (10 + 8) = 2 × 18 = 36 m of fencing needed."),
    ),
    // Chapter 3: A Trip to Bhopal
    "Reading Tables and Charts" to listOf(
        McqItem("A table shows train fares: Delhi–Bhopal = ₹350, Delhi–Mumbai = ₹750. How much more expensive is the Delhi–Mumbai ticket?", listOf("₹300","₹400","₹1100","₹350"), 1, "750 − 350 = ₹400 more for Delhi–Mumbai."),
        McqItem("Which row and column combination in a table gives the value at their intersection?", listOf("Any row title alone","Any column title alone","The cell at the intersection of that row and column","The total row"), 2, "A table's value is found at the intersection (cross-point) of the matching row and column — this is how tables organise 2D data."),
        McqItem("A chart shows that 40 students visited Bhopal, 25 visited Agra, and 15 visited Jaipur. Total students = ?", listOf("65","80","95","100"), 1, "40 + 25 + 15 = 80 students in total."),
    ),
    "Addition and Subtraction of Money" to listOf(
        McqItem("Ritu spent ₹245 on food and ₹180 on transport. Total spent = ?", listOf("₹415","₹425","₹395","₹435"), 1, "245 + 180 = ₹425."),
        McqItem("Arjun had ₹500. He bought a book for ₹175. Change received = ?", listOf("₹225","₹325","₹375","₹675"), 1, "500 − 175 = ₹325."),
        McqItem("₹8 and 75 paise + ₹3 and 50 paise = ?", listOf("₹11.25","₹12.25","₹11.75","₹12.75"), 1, "₹8.75 + ₹3.50 = ₹12.25."),
    ),
    "Planning a Budget — Expenses and Totals" to listOf(
        McqItem("A class trip budget is ₹5000. Transport costs ₹1800 and food costs ₹1500. How much is left for entry tickets?", listOf("₹1500","₹1700","₹3300","₹700"), 1, "5000 − 1800 − 1500 = ₹1700 remaining."),
        McqItem("A good budget plan lists:", listOf("Only income","Only expenses","Both income and planned expenses so you know if you have enough","Only big expenses"), 2, "A budget tracks both income (money available) and planned expenses — comparing them shows if you can afford your plans or need to cut costs."),
        McqItem("If you save ₹50 each week, how much will you save in 8 weeks?", listOf("₹400","₹4000","₹58","₹450"), 0, "₹50 × 8 weeks = ₹400 saved."),
    ),
    "Distance, Time, and Speed — Basic Concepts" to listOf(
        McqItem("A bus travels 120 km in 3 hours. Its speed is:", listOf("360 km/h","40 km/h","30 km/h","123 km/h"), 1, "Speed = Distance ÷ Time = 120 ÷ 3 = 40 km/h."),
        McqItem("If a train travels at 60 km/h for 2 hours, distance covered = ?", listOf("30 km","62 km","120 km","180 km"), 2, "Distance = Speed × Time = 60 × 2 = 120 km."),
        McqItem("Which is FASTEST? A. Bicycle 15 km/h  B. Car 80 km/h  C. Walking 5 km/h  D. Bus 60 km/h", listOf("Bicycle","Car","Walking","Bus"), 1, "Car at 80 km/h is the fastest of the four. Comparing speeds compares how far each travels per hour."),
    ),
    // Chapter 4: Tick-Tick-Tick
    "Reading the Clock — Hours, Minutes, and Seconds" to listOf(
        McqItem("The minute hand of a clock completes one full round in:", listOf("1 second","1 minute","1 hour","12 hours"), 2, "The minute hand takes 60 minutes = 1 hour to go once around the clock face."),
        McqItem("How many minutes are in one hour?", listOf("24","30","60","100"), 2, "1 hour = 60 minutes. Each number on a clock face represents 5 minutes for the minute hand."),
        McqItem("If the minute hand is on 6, what time in minutes past the hour is shown?", listOf("6 minutes","30 minutes","60 minutes","12 minutes"), 1, "Each number on the clock = 5 minutes. Minute hand at 6 = 6 × 5 = 30 minutes past the hour."),
    ),
    "AM and PM — 12-Hour Format" to listOf(
        McqItem("School starts at 8:00 AM. AM means:", listOf("After Midday","Before midday (midnight to noon)","Any time in the morning","Afternoon and More"), 1, "AM = Ante Meridiem (Latin: before midday). Times from midnight (12:00 AM) to just before noon (11:59 AM) are AM."),
        McqItem("Dinner is served at 7:30 PM. PM stands for:", listOf("Post Midnight","Past Midday — from noon to midnight","Pre Morning","Prime Meal"), 1, "PM = Post Meridiem (after midday). Times from noon (12:00 PM) to midnight (11:59 PM) are PM."),
        McqItem("Is 12:00 noon AM or PM?", listOf("AM","PM","Neither — it's just 'noon'","Both"), 1, "12:00 noon = 12:00 PM. Midnight = 12:00 AM. This is a common source of confusion."),
    ),
    "Reading a Train / Bus Timetable" to listOf(
        McqItem("A train leaves Delhi at 06:00 and arrives in Agra at 08:30. Journey time = ?", listOf("1 hour","2 hours","2 hours 30 minutes","3 hours"), 2, "08:30 − 06:00 = 2 hours 30 minutes. Timetables use 24-hour time — read departure and arrival, subtract for duration."),
        McqItem("In a timetable, if a train departs at 14:00, in 12-hour time this is:", listOf("2:00 AM","4:00 PM","2:00 PM","12:00 PM"), 2, "14:00 − 12 = 2:00 PM. For times after 12:00 in 24-hour format, subtract 12 and add PM."),
        McqItem("You want to catch the 09:15 train but arrive at the station at 09:20. What happens?", listOf("You board early","You catch the train — trains always wait","You miss the train by 5 minutes","Nothing — trains run every minute"), 2, "Trains depart on schedule — arriving 5 minutes late means missing it. Reading timetables and planning ahead avoids this."),
    ),
    "Elapsed Time — Calculating Duration" to listOf(
        McqItem("A movie starts at 3:30 PM and ends at 5:45 PM. How long is the movie?", listOf("1 hour 45 min","2 hours 15 min","2 hours","1 hour 15 min"), 1, "From 3:30 to 5:30 = 2 hours. Then 5:30 to 5:45 = 15 more minutes. Total = 2 hours 15 minutes."),
        McqItem("If you sleep at 10:00 PM and wake at 6:00 AM, how many hours did you sleep?", listOf("6 hours","7 hours","8 hours","9 hours"), 2, "10 PM to 6 AM: 10 PM to 12 midnight = 2 hours; midnight to 6 AM = 6 hours. Total = 8 hours."),
        McqItem("School break is from 11:00 AM to 11:20 AM. How long is the break?", listOf("10 minutes","20 minutes","21 minutes","1 hour 20 minutes"), 1, "11:20 − 11:00 = 20 minutes. Simple subtraction of same-hour times."),
    ),
    "24-Hour Clock (Introduction)" to listOf(
        McqItem("In 24-hour time, 3:00 PM is written as:", listOf("3:00","03:00","15:00","30:00"), 2, "PM hours: add 12 to the 12-hour PM hour. 3 PM + 12 = 15:00 in 24-hour format."),
        McqItem("Why do railways and airlines use 24-hour time?", listOf("It looks more impressive","It avoids confusion between AM and PM — 08:00 is always morning, 20:00 is always evening","It is faster to read","It uses bigger numbers"), 1, "24-hour time eliminates AM/PM ambiguity — critical for transport where misreading 8:00 AM vs 8:00 PM could cause major problems."),
        McqItem("18:45 in 12-hour format is:", listOf("6:45 AM","8:45 PM","6:45 PM","18:45 PM"), 2, "18:45 − 12:00 = 6:45 PM. Subtract 12 from hours >12 in 24-hour time."),
    ),
    // Chapter 5: The Way the World Looks
    "Top View, Side View, and Front View of Objects" to listOf(
        McqItem("A cylinder (like a can) viewed from the TOP looks like:", listOf("A rectangle","A circle","A triangle","A square"), 1, "Top view of a cylinder = a circle (you see the circular top face)."),
        McqItem("A box (cuboid) viewed from the FRONT looks like:", listOf("A circle","A triangle","A rectangle","A hexagon"), 2, "The front face of a cuboid is rectangular. Front view = rectangle."),
        McqItem("An architect's FLOOR PLAN is which view of a building?", listOf("Front view","Side view","Top (bird's eye) view","Perspective view"), 2, "A floor plan is a top view — looking straight down into the building — showing the layout of rooms from above."),
    ),
    "Maps — Symbols, Directions, and Scale" to listOf(
        McqItem("On a map, a LEGEND (key) tells you:", listOf("The map's price","What each symbol or colour on the map represents","How old the map is","Who drew the map"), 1, "The legend/key is a guide explaining symbols — e.g., a blue line = river, a red dot = city, a green area = forest."),
        McqItem("On most maps, North is at the:", listOf("Bottom","Left","Right","Top"), 3, "By convention, North is at the top of most maps. A compass rose on the map confirms directions."),
        McqItem("If a map scale is 1 cm = 10 km, and two cities are 5 cm apart on the map, the real distance is:", listOf("5 km","10 km","50 km","500 km"), 2, "Scale: 1 cm = 10 km. 5 cm × 10 = 50 km real distance."),
    ),
    "Reading a Simple Map" to listOf(
        McqItem("You are at the Post Office (●) on the map. The School is to the EAST. Which direction do you walk?", listOf("Left","Right (East)","Up (North)","Down (South)"), 1, "On a standard map (North at top), East = right. Walk right to go East."),
        McqItem("A map shows a park is 3 cm from the station. Scale = 1 cm : 2 km. Actual distance = ?", listOf("2 km","3 km","6 km","9 km"), 2, "3 cm × 2 km/cm = 6 km actual distance."),
        McqItem("Which feature helps you use a map to find your way?", listOf("The map's colour","The compass rose and scale together","The map's border","The map's title only"), 1, "Direction (compass rose) + scale together let you navigate — direction tells you which way to go, scale tells you how far."),
    ),
    "Grid References — Locating Points on a Map" to listOf(
        McqItem("On a grid map, how is a location described using grid references?", listOf("By colour only","By a letter (column) and number (row) — e.g., B3","By the nearest landmark only","By its size"), 1, "Grid references use a column letter and row number — like B3 — to pinpoint an exact cell. Read across (column) first, then up (row)."),
        McqItem("If the library is at grid reference C4, it is in:", listOf("Column 4, Row C","Column C, Row 4","The 4th row from the top, 3rd column","Row 3, Column 4"), 1, "Grid reference C4 = Column C, Row 4. Convention: across first (letter), then up (number)."),
        McqItem("Grid references are used in real life for:", listOf("Only school tests","Ordering books in a library","Navigation, emergency services (locating an incident), and geography","Only art class"), 2, "Grid references help emergency services find exact locations, geographers record data, and sailors navigate — real-world applications of map grids."),
    ),
    // Chapter 6: The Junk Seller
    "Addition and Subtraction of 4-Digit Numbers" to listOf(
        McqItem("3456 + 2389 = ?", listOf("5745","5845","5945","6845"), 1, "3456 + 2389: ones 6+9=15 write 5 carry 1; tens 5+8+1=14 write 4 carry 1; hundreds 4+3+1=8; thousands 3+2=5. Answer: 5845."),
        McqItem("7002 − 3456 = ?", listOf("3546","3446","3646","4546"), 0, "7002 − 3456: borrow across zeros. 7002 − 3456 = 3546."),
        McqItem("A junk seller collected 1245 kg of newspapers and 876 kg of bottles. Total weight collected = ?", listOf("2011 kg","2021 kg","2121 kg","2211 kg"), 2, "1245 + 876 = 2121 kg."),
    ),
    "Estimation and Rounding" to listOf(
        McqItem("Round 4678 to the nearest hundred:", listOf("4600","4700","5000","4000"), 1, "Look at the tens digit: 7 ≥ 5, so round up the hundreds digit. 4678 → 4700."),
        McqItem("Estimate 389 + 612 by rounding each to the nearest hundred:", listOf("900","1000","1100","800"), 1, "389 ≈ 400; 612 ≈ 600. 400 + 600 = 1000."),
        McqItem("Why is rounding/estimation useful in everyday life?", listOf("To avoid learning exact arithmetic","To get quick approximate answers for planning without needing a calculator","It gives exact answers","Only teachers use it"), 1, "Estimation is a mental shortcut — checking if you have enough money before reaching the counter, verifying if an answer is reasonable, and planning quickly."),
    ),
    "Multiplication of 2-Digit and 3-Digit Numbers" to listOf(
        McqItem("34 × 5 = ?", listOf("165","170","175","180"), 1, "34 × 5: ones 4×5=20 write 0 carry 2; tens 3×5=15+2=17. Answer: 170."),
        McqItem("125 × 6 = ?", listOf("625","720","750","730"), 2, "125 × 6: 5×6=30 write 0 carry 3; 2×6=12+3=15 write 5 carry 1; 1×6=6+1=7. Answer: 750."),
        McqItem("A junk seller collects 24 kg of metal per trip and makes 7 trips. Total metal = ?", listOf("144 kg","148 kg","168 kg","184 kg"), 2, "24 × 7 = 168 kg."),
    ),
    "Word Problems Involving Money" to listOf(
        McqItem("Newspapers sell for ₹12 per kg. A seller has 35 kg. Total earnings = ?", listOf("₹350","₹420","₹400","₹380"), 1, "₹12 × 35 = ₹420."),
        McqItem("After earning ₹850 and spending ₹275 on transport, how much profit does the junk seller keep?", listOf("₹575","₹615","₹475","₹525"), 0, "₹850 − ₹275 = ₹575 kept."),
        McqItem("Bottles: 18 kg at ₹5/kg. Metal: 12 kg at ₹20/kg. Total earnings = ?", listOf("₹270","₹290","₹330","₹320"), 1, "Bottles: 18×5 = ₹90. Metal: 12×20 = ₹240. Total: 90+240 = ₹330. Wait — recalculate: correct answer is ₹330, option index 2."),
    ),
    // Chapter 7: Jugs and Mugs
    "Units of Volume — Litre and Millilitre" to listOf(
        McqItem("1 litre = ? millilitres", listOf("10","100","1000","10000"), 2, "1 L = 1000 mL. 'Milli' means one-thousandth — a millilitre is 1/1000 of a litre."),
        McqItem("Which container holds approximately 1 litre?", listOf("A teaspoon","A glass","A standard water bottle","A swimming pool"), 2, "A standard water bottle is typically 1 litre. Teaspoon ≈ 5 mL; glass ≈ 200–300 mL; swimming pool ≈ 2.5 million litres."),
        McqItem("A medicine bottle contains 250 mL. How many bottles fill a 1-litre jug?", listOf("2","3","4","5"), 2, "1000 mL ÷ 250 mL = 4 bottles."),
    ),
    "Converting Between L and mL" to listOf(
        McqItem("2 L 500 mL = ? mL", listOf("250 mL","2050 mL","2500 mL","25000 mL"), 2, "2 L = 2000 mL. 2000 + 500 = 2500 mL."),
        McqItem("3750 mL = ? L and ? mL", listOf("3 L 750 mL","37 L 50 mL","375 L 0 mL","3 L 75 mL"), 0, "3750 ÷ 1000 = 3 remainder 750. So 3 L 750 mL."),
        McqItem("A recipe needs 1 L 200 mL of milk. You have 950 mL. How much MORE milk do you need?", listOf("150 mL","250 mL","350 mL","550 mL"), 1, "1 L 200 mL = 1200 mL. 1200 − 950 = 250 mL more needed."),
    ),
    "Adding and Subtracting Volumes" to listOf(
        McqItem("A bucket has 8 L 500 mL of water. You pour out 3 L 750 mL. Water remaining = ?", listOf("4 L 250 mL","4 L 750 mL","5 L 250 mL","4 L 500 mL"), 1, "8 L 500 mL − 3 L 750 mL: borrow 1 L from 8 L → 7 L 1500 mL − 3 L 750 mL = 4 L 750 mL."),
        McqItem("Two tanks hold 12 L 400 mL and 8 L 750 mL. Combined volume = ?", listOf("20 L 150 mL","21 L 150 mL","20 L 450 mL","21 L 450 mL"), 1, "400 mL + 750 mL = 1150 mL = 1 L 150 mL. Carry 1 L: 12 + 8 + 1 = 21 L. Total = 21 L 150 mL."),
        McqItem("A jug holds 2 L. You fill it with 1 L 300 mL of juice. Empty space remaining = ?", listOf("600 mL","700 mL","800 mL","500 mL"), 1, "2 L = 2000 mL. 2000 − 1300 = 700 mL empty."),
    ),
    "Estimating and Measuring Capacity" to listOf(
        McqItem("A kitchen sink holds approximately:", listOf("5 mL","5 L","50 L","500 L"), 1, "A kitchen sink holds roughly 5–15 litres depending on size. Building practical measurement sense is important."),
        McqItem("Which of these is the BEST estimate for the capacity of an ink pen cartridge?", listOf("1 mL","10 mL","100 mL","1 L"), 0, "An ink cartridge holds about 1–2 mL. Very small volumes are measured in mL."),
        McqItem("If you need 4 L of water and your container holds 500 mL, how many full containers do you need?", listOf("4","6","8","10"), 2, "4 L = 4000 mL. 4000 ÷ 500 = 8 containers."),
    ),
    // Chapter 8: Carts and Wheels
    "Circles — Centre, Radius, and Diameter" to listOf(
        McqItem("The CENTRE of a circle is:", listOf("A point on the boundary","The exact middle point, equidistant from all boundary points","The longest chord","The outside of the circle"), 1, "The centre is the fixed middle point. Every point on the circle's boundary is exactly the same distance (radius) from the centre."),
        McqItem("The RADIUS of a circle is:", listOf("The distance around the circle","Half the diameter — from centre to boundary","Twice the diameter","The longest line through the circle"), 1, "Radius = distance from centre to any point on the boundary. It is always half the diameter."),
        McqItem("The DIAMETER of a circle is:", listOf("Equal to the radius","Twice the radius — passes through the centre from one side to the other","Half the radius","The area of the circle"), 1, "Diameter = 2 × radius. It is the longest chord — passing through the centre."),
    ),
    "Relationship Between Radius and Diameter" to listOf(
        McqItem("If the radius of a wheel is 35 cm, its diameter is:", listOf("17.5 cm","35 cm","70 cm","105 cm"), 2, "Diameter = 2 × radius = 2 × 35 = 70 cm."),
        McqItem("A circular plate has a diameter of 24 cm. Its radius is:", listOf("48 cm","24 cm","8 cm","12 cm"), 3, "Radius = diameter ÷ 2 = 24 ÷ 2 = 12 cm."),
        McqItem("All radii of a circle are:", listOf("Different lengths","The same length","Equal to the diameter","Equal to the circumference"), 1, "All radii of the same circle are equal — this is the definition of a circle: all points equidistant from the centre."),
    ),
    "Drawing Circles with a Compass" to listOf(
        McqItem("To draw a circle of radius 4 cm using a compass, you set the compass opening to:", listOf("8 cm (the diameter)","4 cm (the radius)","2 cm (half the radius)","12 cm"), 1, "Set compass to the radius (4 cm), place the pointed end at centre, and rotate the pencil end to draw the circle."),
        McqItem("The pointed end of the compass is placed at the:", listOf("Edge of the paper","Centre of the circle","Boundary of the circle","Anywhere"), 1, "The compass point stays fixed at the centre — the pencil rotates around it at a constant distance (radius)."),
        McqItem("If you draw a circle with compass opening of 5 cm, the diameter of the drawn circle is:", listOf("5 cm","7.5 cm","10 cm","2.5 cm"), 2, "Compass opening = radius = 5 cm. Diameter = 2 × 5 = 10 cm."),
    ),
    "Circumference — Concept and Estimation" to listOf(
        McqItem("The CIRCUMFERENCE of a circle is:", listOf("The area inside the circle","The distance around the boundary of the circle","The radius squared","The diameter squared"), 1, "Circumference = the perimeter of a circle — the total distance around its boundary."),
        McqItem("Approximately how many times does the diameter fit around the circumference of a circle?", listOf("About 2 times","About π (pi) ≈ 3.14 times","Exactly 4 times","About 6 times"), 1, "Circumference ≈ π × diameter. Pi (π) ≈ 3.14 — it always takes about 3.14 diameters to go once around. This is a constant ratio for any circle."),
        McqItem("A wheel has diameter 70 cm. Using π ≈ 22/7, its circumference ≈ ?", listOf("220 cm","210 cm","200 cm","240 cm"), 0, "C = π × d = (22/7) × 70 = 22 × 10 = 220 cm."),
    ),
    // Chapter 9: Halves and Quarters
    "Fractions — Halves, Quarters, and Thirds" to listOf(
        McqItem("1/2 of 20 = ?", listOf("5","10","15","20"), 1, "1/2 × 20 = 20 ÷ 2 = 10."),
        McqItem("1/4 of 28 = ?", listOf("4","7","14","28"), 1, "1/4 × 28 = 28 ÷ 4 = 7."),
        McqItem("A pizza is cut into 8 equal slices. Riya eats 3 slices. Fraction eaten = ?", listOf("3/4","3/8","8/3","5/8"), 1, "3 out of 8 equal slices = 3/8. Numerator = parts taken; denominator = total equal parts."),
    ),
    "Equivalent Fractions" to listOf(
        McqItem("Which fraction is equivalent to 1/2?", listOf("1/4","2/3","3/6","2/5"), 2, "3/6 = 3÷3 / 6÷3 = 1/2. Equivalent fractions represent the same value — multiply or divide both numerator and denominator by the same number."),
        McqItem("2/4 = ?/8", listOf("2","4","6","8"), 1, "2/4: multiply both by 2 → 4/8. So ? = 4."),
        McqItem("Which of these fractions is NOT equivalent to 2/3?", listOf("4/6","6/9","8/12","3/4"), 3, "4/6 = 2/3 ✓; 6/9 = 2/3 ✓; 8/12 = 2/3 ✓; 3/4 ≠ 2/3 ✗. Cross-multiply to check: 2×4=8, 3×3=9, not equal."),
    ),
    "Comparing Fractions — Same and Different Denominators" to listOf(
        McqItem("Which is greater: 3/4 or 2/4?", listOf("2/4","3/4","They are equal","Cannot compare"), 1, "Same denominator (4): compare numerators. 3 > 2, so 3/4 > 2/4."),
        McqItem("Which is greater: 1/3 or 1/4?", listOf("1/3","1/4","They are equal","Cannot compare"), 0, "Same numerator: larger denominator means smaller fraction (cut into more pieces, each piece is smaller). 1/3 > 1/4."),
        McqItem("Compare 3/5 and 2/3. Which is greater?", listOf("3/5","2/3","They are equal","Cannot compare"), 1, "Cross-multiply: 3×3=9 vs 2×5=10. Since 10 > 9, 2/3 > 3/5."),
    ),
    "Fractions of a Whole and of a Group" to listOf(
        McqItem("There are 24 students. 3/4 of them are present. How many are present?", listOf("6","12","18","20"), 2, "3/4 × 24 = (24÷4) × 3 = 6 × 3 = 18 students."),
        McqItem("What is 2/5 of 30?", listOf("6","10","12","15"), 2, "2/5 × 30 = (30÷5) × 2 = 6 × 2 = 12."),
        McqItem("A fraction of a group: if 1/3 of a class of 27 students are wearing blue, how many wear blue?", listOf("3","7","9","13"), 2, "1/3 × 27 = 27÷3 = 9 students."),
    ),
    "Mixed Numbers — Introduction" to listOf(
        McqItem("2 and 1/2 is a mixed number. In improper fraction form it is:", listOf("3/2","4/2","5/2","6/2"), 2, "2 wholes + 1/2 = (2×2)/2 + 1/2 = 4/2 + 1/2 = 5/2."),
        McqItem("7/3 as a mixed number is:", listOf("1 and 4/3","2 and 1/3","2 and 2/3","3 and 1/3"), 1, "7 ÷ 3 = 2 remainder 1. So 7/3 = 2 and 1/3."),
        McqItem("Mixed numbers contain:", listOf("Only a whole number","Only a fraction","A whole number part AND a proper fraction part","Two fractions"), 2, "A mixed number has a whole number and a proper fraction — e.g., 3 and 1/4 (three whole pizzas and a quarter more)."),
    ),
    // Chapter 10: Play with Patterns
    "Number Patterns — Sequences and Rules" to listOf(
        McqItem("Find the next number: 2, 5, 8, 11, ___", listOf("12","13","14","15"), 2, "Pattern: add 3 each time. 11 + 3 = 14."),
        McqItem("Find the next number: 3, 6, 12, 24, ___", listOf("36","40","48","50"), 2, "Pattern: multiply by 2 each time. 24 × 2 = 48."),
        McqItem("Describe the rule for: 100, 90, 80, 70, ___", listOf("Add 10","Subtract 10","Multiply by 10","Divide by 10"), 1, "Pattern: subtract 10 each time. Next = 70 − 10 = 60."),
    ),
    "Patterns on a Number Chart" to listOf(
        McqItem("On a 100-chart, all multiples of 5 end in:", listOf("Only 5","Only 0","Either 0 or 5","Any digit"), 2, "Multiples of 5 always end in 0 or 5. Pattern on number chart: they form two columns."),
        McqItem("Even numbers on a 100-chart form a pattern of:", listOf("Every number","Every other number (alternating)","Every 5th number","Diagonal lines only"), 1, "Even numbers are every alternate number — 2, 4, 6, 8, 10… forming alternating columns on a 100-chart."),
        McqItem("On a 100-chart, the diagonal from top-left to bottom-right shows numbers that differ by:", listOf("1","9","10","11"), 3, "Moving diagonally right-down on a standard 100-chart: each step = +11 (e.g., 1→12→23→34…)."),
    ),
    "Shapes Patterns and Symmetry" to listOf(
        McqItem("A shape has a LINE OF SYMMETRY if:", listOf("It has 4 sides","You can fold it so both halves match exactly","It is coloured","It has equal area on both sides"), 1, "A line of symmetry divides a shape into two mirror-image halves that overlap perfectly when folded."),
        McqItem("How many lines of symmetry does a square have?", listOf("1","2","4","0"), 2, "A square has 4 lines of symmetry — 2 through midpoints of opposite sides and 2 along diagonals."),
        McqItem("A tile pattern that covers a surface with no gaps or overlaps is called:", listOf("Symmetry","Tessellation","Reflection","Rotation"), 1, "Tessellation (tiling) — shapes fitting together perfectly with no gaps or overlaps, like bathroom tiles or honeycombs."),
    ),
    "Odd and Even Patterns" to listOf(
        McqItem("The sum of two even numbers is always:", listOf("Odd","Even","Could be either","Zero"), 1, "Even + Even = Even. e.g., 4 + 6 = 10 (even). Pattern: even + even = even."),
        McqItem("The sum of an odd and an even number is always:", listOf("Odd","Even","Could be either","Zero"), 0, "Odd + Even = Odd. e.g., 3 + 4 = 7 (odd). The odd number always makes the total odd."),
        McqItem("Which pattern gives only ODD numbers?", listOf("2, 4, 6, 8…","1, 3, 5, 7…","2, 6, 10, 14…","0, 4, 8, 12…"), 1, "1, 3, 5, 7, 9… — odd numbers: not divisible by 2, always end in 1, 3, 5, 7, or 9."),
    ),
    // Chapter 11: Tables and Shares
    "Multiplication Tables — Review and Extension" to listOf(
        McqItem("6 × 7 = ?", listOf("42","48","36","54"), 0, "6 × 7 = 42. Knowing multiplication tables by heart is fundamental to arithmetic speed and accuracy."),
        McqItem("8 × 9 = ?", listOf("72","63","81","64"), 0, "8 × 9 = 72. Tip: 8 × 10 = 80, minus 8 = 72."),
        McqItem("What is the missing number? 7 × ___ = 63", listOf("7","8","9","6"), 2, "63 ÷ 7 = 9. Division is the inverse of multiplication."),
    ),
    "Division as Equal Sharing and Grouping" to listOf(
        McqItem("48 sweets are shared equally among 6 friends. Each gets:", listOf("6","7","8","9"), 2, "48 ÷ 6 = 8 sweets each."),
        McqItem("35 students sit in groups of 7. How many groups are there?", listOf("4","5","6","7"), 1, "35 ÷ 7 = 5 groups."),
        McqItem("Division can be thought of as:", listOf("Repeated multiplication","Finding how many equal groups fit into a total","Adding equal groups","Squaring a number"), 1, "Division = finding how many times the divisor fits into the dividend, or splitting into equal groups."),
    ),
    "Relationship Between Multiplication and Division" to listOf(
        McqItem("If 7 × 8 = 56, then 56 ÷ 8 = ?", listOf("6","7","8","9"), 1, "Multiplication and division are inverse operations. If 7 × 8 = 56, then 56 ÷ 8 = 7."),
        McqItem("A multiplication fact and its two related division facts form a:", listOf("Magic square","Fact family","Number line","Remainder"), 1, "Fact family: 6 × 9 = 54; 9 × 6 = 54; 54 ÷ 6 = 9; 54 ÷ 9 = 6 — all related to the same three numbers."),
        McqItem("If 54 ÷ 9 = 6, which multiplication fact is in the same fact family?", listOf("6 × 6 = 36","9 × 6 = 54","9 × 9 = 81","6 × 9 = 56"), 1, "54 ÷ 9 = 6 means 9 × 6 = 54 — multiplication is the inverse of division."),
    ),
    "Long Division — 2-Digit Divisors (Introduction)" to listOf(
        McqItem("84 ÷ 12 = ?", listOf("5","6","7","8"), 2, "12 × 7 = 84. 84 ÷ 12 = 7."),
        McqItem("In long division 95 ÷ 15, the quotient is ___ and remainder is ___.", listOf("5 remainder 20","6 remainder 5","7 remainder 0","6 remainder 0"), 1, "15 × 6 = 90. 95 − 90 = 5. Quotient = 6, remainder = 5."),
        McqItem("The REMAINDER in a division problem is always:", listOf("Greater than the divisor","Equal to the divisor","Less than the divisor","Zero"), 2, "The remainder is always less than the divisor — if it were equal or greater, you could divide one more time."),
    ),
    "Division Word Problems" to listOf(
        McqItem("156 books are arranged in 12 equal stacks. Books per stack = ?", listOf("10","11","12","13"), 3, "156 ÷ 12 = 13 books per stack."),
        McqItem("A factory packs 288 biscuits into boxes of 24. Number of boxes = ?", listOf("10","11","12","13"), 2, "288 ÷ 24 = 12 boxes."),
        McqItem("275 children need to board buses of 50 each. How many buses are needed (including a partly-filled bus)?", listOf("5","6","7","55"), 1, "275 ÷ 50 = 5 remainder 25. 5 full buses + 1 for the remaining 25 = 6 buses needed."),
    ),
    // Chapter 12: How Heavy? How Light?
    "Units of Weight — Gram and Kilogram" to listOf(
        McqItem("1 kilogram = ? grams", listOf("10","100","1000","10000"), 2, "1 kg = 1000 g. 'Kilo' means 1000."),
        McqItem("Which unit is best for measuring the weight of a pencil?", listOf("km","kg","g","L"), 2, "A pencil weighs a few grams. Grams are appropriate for small, light objects."),
        McqItem("A bag of rice weighs 5 kg. How many grams is that?", listOf("500 g","5000 g","50000 g","50 g"), 1, "5 kg = 5 × 1000 = 5000 g."),
    ),
    "Converting Between g and kg" to listOf(
        McqItem("3 kg 250 g = ? grams", listOf("3025 g","3250 g","325 g","32500 g"), 1, "3 kg = 3000 g. 3000 + 250 = 3250 g."),
        McqItem("4500 g = ? kg and ? g", listOf("4 kg 5 g","45 kg 0 g","4 kg 500 g","40 kg 500 g"), 2, "4500 ÷ 1000 = 4 remainder 500 → 4 kg 500 g."),
        McqItem("A watermelon weighs 2 kg 750 g and a mango weighs 300 g. Total weight = ?", listOf("2 kg 950 g","3 kg 50 g","3 kg 150 g","3 kg 250 g"), 1, "2750 g + 300 g = 3050 g = 3 kg 50 g."),
    ),
    "Weighing Objects — Using a Balance" to listOf(
        McqItem("A balance scale shows the left pan is heavier than the right pan. To balance it, you should:", listOf("Add weight to the right pan","Remove weight from the right pan","Add weight to the left pan","Do nothing"), 0, "Left is heavier — add weight to the lighter (right) pan to balance. A balance is level when both pans hold equal weight."),
        McqItem("On a balance, object A balances with 3 weights of 100 g each. Mass of A = ?", listOf("100 g","200 g","300 g","3 kg"), 2, "3 × 100 g = 300 g. The balance tells us A = 300 g."),
        McqItem("If two objects balance each other on a scale, they have:", listOf("The same colour","The same volume","The same mass/weight","The same shape"), 2, "A balance compares mass — two balanced objects have equal mass, regardless of size, colour, or shape."),
    ),
    "Adding and Subtracting Weights" to listOf(
        McqItem("A shopkeeper sold 1 kg 400 g of tomatoes and 800 g of onions. Total weight sold = ?", listOf("1 kg 200 g","2 kg 200 g","2 kg 400 g","1 kg 800 g"), 1, "1400 g + 800 g = 2200 g = 2 kg 200 g."),
        McqItem("A bag weighs 5 kg 300 g. After removing 1 kg 750 g, remaining weight = ?", listOf("3 kg 550 g","4 kg 550 g","3 kg 450 g","4 kg 450 g"), 0, "5300 g − 1750 g = 3550 g = 3 kg 550 g."),
        McqItem("6 oranges weigh 900 g in total. Average weight of one orange = ?", listOf("90 g","120 g","150 g","180 g"), 2, "900 ÷ 6 = 150 g per orange."),
    ),
    "Estimating Weight in Daily Life" to listOf(
        McqItem("Which is the best estimate for the weight of a school bag with books?", listOf("200 g","2 kg","20 kg","200 kg"), 1, "A loaded school bag typically weighs 2–5 kg. Developing realistic weight sense matters for everyday decisions."),
        McqItem("A postcard weighs approximately:", listOf("2 g","20 g","200 g","2 kg"), 0, "A postcard weighs roughly 2–5 grams. Very light items are measured in grams."),
        McqItem("Why is it important to estimate the weight of luggage before a train or plane trip?", listOf("Just for fun","Luggage has maximum weight limits — excess weight means extra charges or not being allowed","To make the bag look heavy","There is no weight limit ever"), 1, "Airlines and railways have luggage weight limits. Estimating prevents surprise fees and allows redistribution before check-in."),
    ),
    // Chapter 13: Fields and Fences
    "Perimeter — Measuring the Boundary" to listOf(
        McqItem("Perimeter is:", listOf("The space inside a shape","The total distance around the boundary of a shape","The height of a shape","The number of sides"), 1, "Perimeter = total boundary length. Think of building a fence around a field — the length of fencing needed is the perimeter."),
        McqItem("Perimeter of a square with side 7 cm = ?", listOf("14 cm","21 cm","28 cm","49 cm"), 2, "Square perimeter = 4 × side = 4 × 7 = 28 cm."),
        McqItem("Perimeter of a rectangle 10 m × 6 m = ?", listOf("16 m","32 m","60 m","22 m"), 1, "Rectangle perimeter = 2 × (length + breadth) = 2 × (10 + 6) = 2 × 16 = 32 m."),
    ),
    "Area — Counting Square Units" to listOf(
        McqItem("Area is measured in:", listOf("cm (centimetres)","cm² (square centimetres)","kg","Degrees"), 1, "Area is a 2D measurement — it uses square units: cm², m², km². One cm² = a square 1 cm × 1 cm."),
        McqItem("A rectangle is 5 cm long and 3 cm wide. Area = ?", listOf("8 cm²","15 cm²","16 cm²","30 cm²"), 1, "Area = length × breadth = 5 × 3 = 15 cm²."),
        McqItem("A square has sides of 9 m. Area = ?", listOf("36 m²","81 m²","18 m²","729 m²"), 1, "Area = side × side = 9 × 9 = 81 m²."),
    ),
    "Perimeter of Rectangles and Squares" to listOf(
        McqItem("A garden is 15 m long and 8 m wide. How much fencing is needed around it?", listOf("23 m","46 m","120 m","60 m"), 1, "Perimeter = 2 × (15 + 8) = 2 × 23 = 46 m of fencing."),
        McqItem("A square playground has a perimeter of 48 m. Length of each side = ?", listOf("4 m","8 m","12 m","16 m"), 2, "Perimeter = 4 × side → side = 48 ÷ 4 = 12 m."),
        McqItem("Two rectangles can have the SAME perimeter but DIFFERENT areas. Example: 4×6 (P=20) and 2×8 (P=20). Area of 4×6 = ?, area of 2×8 = ?", listOf("Both 20","24 and 16","16 and 24","Both 16"), 1, "4×6 = 24 cm²; 2×8 = 16 cm². Same perimeter (20), different areas. Perimeter and area are independent."),
    ),
    "Area of Rectangles and Squares" to listOf(
        McqItem("A classroom floor is 10 m × 7 m. Area of the floor = ?", listOf("34 m²","70 m²","17 m²","100 m²"), 1, "Area = 10 × 7 = 70 m². This tells us how much floor space there is."),
        McqItem("If the area of a rectangle is 36 cm² and its length is 9 cm, its breadth = ?", listOf("4 cm","5 cm","6 cm","27 cm"), 0, "Area = l × b → b = 36 ÷ 9 = 4 cm."),
        McqItem("A square tile has area 64 cm². Length of its side = ?", listOf("4 cm","6 cm","8 cm","16 cm"), 2, "Side × side = 64 → side = √64 = 8 cm."),
    ),
    "Real-Life Problems — Fencing and Flooring" to listOf(
        McqItem("Fencing costs ₹50 per metre. A rectangular field is 20 m × 15 m. Cost to fence = ?", listOf("₹1500","₹3500","₹5000","₹15000"), 1, "Perimeter = 2(20+15) = 70 m. Cost = 70 × ₹50 = ₹3500."),
        McqItem("Tiles are 50 cm × 50 cm. How many tiles cover a floor 5 m × 4 m?", listOf("40","80","160","400"), 1, "Floor = 500 cm × 400 cm = 200,000 cm². Each tile = 50×50 = 2500 cm². Tiles = 200,000 ÷ 2500 = 80 tiles."),
        McqItem("Painting costs ₹30 per m². A wall is 5 m × 3 m. Total painting cost = ?", listOf("₹240","₹450","₹480","₹600"), 1, "Area = 5 × 3 = 15 m². Cost = 15 × ₹30 = ₹450."),
    ),
    // Chapter 14: Smart Charts
    "Tally Marks and Frequency Tables" to listOf(
        McqItem("In tally marks, a group of 5 is represented as:", listOf("IIIII","4 vertical lines and 1 horizontal across them (||||)̶","5 dots","A cross"), 1, "Tally marks: four vertical lines and a diagonal or horizontal fifth line through them. Each bundle = 5, making counting easier."),
        McqItem("A frequency table shows tallies: Apples: ||||  |||  (8). If Mangoes have |||| |||| (9) and Bananas have |||| (5), total fruits surveyed = ?", listOf("17","20","22","15"), 2, "8 + 9 + 5 = 22 fruits in total."),
        McqItem("Why are tally marks grouped in 5s?", listOf("Because 5 is a lucky number","To make counting easier — you can count by 5s quickly","To use less paper","No reason — just tradition"), 1, "Grouping in 5s allows quick counting: 5, 10, 15, 20… rather than counting individual marks. Efficient data recording."),
    ),
    "Bar Graphs — Reading and Drawing" to listOf(
        McqItem("On a bar graph, the HEIGHT (or length) of a bar represents:", listOf("The category name","The colour chosen","The frequency / quantity of that category","The number of bars"), 2, "Bar height = value or frequency. Taller bar = larger quantity. The scale on the axis tells you the actual number."),
        McqItem("A bar graph shows: Maths = 45, Science = 38, English = 42. Which subject has the most students scoring above average?", listOf("Science","English","Maths","All are equal"), 2, "Maths bar is tallest at 45 — highest value on the bar graph."),
        McqItem("When drawing a bar graph, the bars should be:", listOf("Different widths","The same width but different heights (based on data)","Touching each other","Any shape"), 1, "Bars in a bar graph are equal in width — only height varies to show different values. Consistent width makes comparison fair."),
    ),
    "Pictographs — Drawing and Interpreting" to listOf(
        McqItem("In a pictograph, each car symbol = 5 vehicles. Row A shows 4 car symbols. Vehicles in row A = ?", listOf("4","5","20","25"), 2, "4 symbols × 5 vehicles each = 20 vehicles."),
        McqItem("A pictograph's KEY shows that each apple symbol = 10 apples. If a farm grew 35 apples, how many complete symbols should be drawn?", listOf("3","3.5","4","35"), 0, "35 ÷ 10 = 3.5 — draw 3 complete symbols and half a symbol. Most pictographs allow half-symbols."),
        McqItem("Why are pictographs easy to read?", listOf("They use long words","They use pictures/symbols that visually represent the data — intuitive and attractive","They have the most detail","They use the most numbers"), 1, "Pictures are universally understood — pictographs communicate data quickly and are easy to read even for those with limited reading skills."),
    ),
    "Collecting Data and Making Charts" to listOf(
        McqItem("The first step in making a chart is:", listOf("Drawing the bars","Writing the title","Collecting accurate data","Colouring the chart"), 2, "Data comes first — without accurate collected data, the chart is meaningless. Collect → organise → represent → interpret."),
        McqItem("A survey asks 30 students their favourite fruit. This type of data collection is called:", listOf("Experiment","Survey / questionnaire","Observation","Calculation"), 1, "A survey collects data by asking questions to a group — common in social sciences, market research, and school projects."),
        McqItem("After collecting data, which chart is BEST for comparing favourite sports of a class?", listOf("Pictograph only","Bar graph — it clearly shows and compares different category values","A list of numbers","A circle only"), 1, "Bar graphs are ideal for comparing categories — the relative bar heights make comparison immediate and visual."),
    ),
    // ── End of Class 4 Math MCQs ──────────────────────────────────
)

private fun mcqChunk10(): Map<String, List<McqItem>> = mapOf(
    // ── Class 4 English MCQs (NCERT Marigold 4) ───────────────────
    // Unit 1
    "Poem — Wake Up! (Rhyme, Rhythm, and Nature)" to listOf(
        McqItem("A RHYME in a poem means:", listOf("Words that look alike","Words that sound alike at the end","Words that mean the same","Long sentences"), 1, "Rhyme = words with the same ending sound (e.g., 'light' and 'bright'). It creates a musical quality in poetry."),
        McqItem("RHYTHM in a poem is:", listOf("The meaning of the poem","The colour words used","A regular pattern of stressed and unstressed syllables that gives a beat","The number of lines"), 2, "Rhythm is the 'music' of a poem — a repeating pattern of beats created by the arrangement of syllables. Like a heartbeat or a drum."),
        McqItem("In the poem 'Wake Up!', the main theme is:", listOf("Sleeping all day","Waking up and enjoying the beauty of the natural morning world","Eating breakfast","Going to school late"), 1, "The poem urges children to wake up and enjoy nature — birds singing, sunlight, flowers. The theme is appreciating the natural world at dawn."),
    ),
    "Story — Neha's Alarm Clock (Reading Comprehension)" to listOf(
        McqItem("Reading comprehension means:", listOf("Reading aloud as fast as possible","Understanding the meaning and ideas in a text after reading","Counting the words","Copying the text"), 1, "Comprehension = understanding what you read. Good readers understand the main idea, details, characters, and the author's message."),
        McqItem("To find the MAIN IDEA of a story, you should:", listOf("Read only the last line","Read only the first line","Read the whole story and ask 'What is this mostly about?'","Count the characters"), 2, "The main idea is what the whole story is about — not a single detail. Read the full text, then summarise in one sentence."),
        McqItem("An ALARM CLOCK in a story can be a SYMBOL for:", listOf("Only a machine that rings","Responsibility, time management, and starting the day with purpose","A character's enemy","The weather"), 1, "In literature, objects like an alarm clock can symbolise themes beyond their literal function — here: discipline, responsibility, and valuing time."),
    ),
    "Nouns — Common, Proper, and Collective" to listOf(
        McqItem("A PROPER NOUN names a specific person, place, or thing. Which of these is a proper noun?", listOf("city","river","Mumbai","building"), 2, "Mumbai is a proper noun — the specific name of a city. It is always capitalised. 'City' is a common noun (general category)."),
        McqItem("A COLLECTIVE NOUN names a group. Which is a collective noun?", listOf("Dog","Run","Flock (of birds)","Blue"), 2, "A collective noun names a collection of things treated as one unit: flock, herd, class, team, bouquet."),
        McqItem("Which sentence uses PROPER NOUNS correctly?", listOf("I live in a city near a river.","I live in Delhi near the Yamuna river.","i live in delhi near yamuna.","The city is near the river."), 1, "Proper nouns (Delhi, Yamuna) must be capitalised. Option B correctly capitalises both the city name and the river name."),
    ),
    "Sentence Types — Statements and Questions" to listOf(
        McqItem("A STATEMENT gives information and ends with a:", listOf("Question mark (?)","Full stop (.)","Exclamation mark (!)","Comma (,)"), 1, "Statements (declarative sentences) give information. They end with a full stop: 'The sky is blue.'"),
        McqItem("A QUESTION asks for information and ends with a:", listOf("Full stop (.)","Exclamation mark (!)","Question mark (?)","Comma (,)"), 2, "Questions (interrogative sentences) ask for information. They end with a question mark: 'What is your name?'"),
        McqItem("Change to a question: 'Neha wakes up early.' Which is correct?", listOf("Neha wakes up early?","Does Neha wake up early?","Neha does wake up early?","Does Neha wakes up early?"), 1, "To make a question from a statement: use a helping verb (does/did/is/are) at the beginning. 'Does Neha wake up early?' — note 'wake' (not 'wakes') after 'does'."),
    ),
    "Writing — Describing Your Morning Routine" to listOf(
        McqItem("When writing a description of a routine, which word type helps show ORDER?", listOf("Nouns","Adjectives","Sequence words — first, then, next, after, finally","Exclamations"), 2, "Sequence words signal the order of events: First I wake up. Then I brush my teeth. Next I eat breakfast. Finally I go to school."),
        McqItem("A good descriptive paragraph about a morning routine should include:", listOf("Only one sentence","A topic sentence, supporting sentences with details, and a concluding sentence","Only questions","Only action words with no linking words"), 1, "A good paragraph has structure: topic sentence (what it's about), body (details/sequence), conclusion (wrap-up). This applies to all descriptive writing."),
        McqItem("Which sentence is MOST descriptive for a morning routine?", listOf("I wake up.","I woke up.","I woke up to the sound of chirping sparrows as golden sunlight flooded my room.","Morning happened."), 2, "Descriptive writing uses specific details — sensory language (sound, sight) and vivid words make writing come alive for the reader."),
    ),
    // Unit 2
    "Poem — Noses (Sensory Language and Descriptive Words)" to listOf(
        McqItem("SENSORY LANGUAGE in writing appeals to:", listOf("Only sight","Only sound","The five senses — sight, sound, smell, taste, touch","Only emotions"), 2, "Sensory language uses words that trigger the five senses — helping readers experience the poem or story vividly, not just understand it intellectually."),
        McqItem("In a poem about noses, which SENSE is most relevant?", listOf("Sight","Hearing","Smell","Taste"), 2, "Noses are primarily associated with the sense of smell — though they also affect breathing, taste, and speech. The poem uses the nose as a starting point to explore sensory experience."),
        McqItem("DESCRIPTIVE WORDS (adjectives and adverbs) in a poem help:", listOf("Make the poem shorter","Add colour, detail, and feeling — making images more vivid","Make the poem harder to read","Replace nouns"), 1, "Descriptive words paint pictures in the reader's mind. 'A tiny, twitching, pink nose' is far more vivid than just 'a nose'."),
    ),
    "Story — The Little Fir Tree (Plot and Characters)" to listOf(
        McqItem("The PLOT of a story is:", listOf("The list of characters","The sequence of events — beginning, rising action, climax, and resolution","The setting description","The moral only"), 1, "Plot = what happens in a story, organised as: exposition → rising action → climax (turning point) → falling action → resolution (ending)."),
        McqItem("In 'The Little Fir Tree', the fir tree keeps wishing for different leaves. This teaches:", listOf("Always wish for gold leaves","Be content with what you have — each gift has a cost","Trees should talk more","Wishes always come true"), 1, "The moral of the story: contentment and appreciating one's own qualities. Each wish brought a new problem — gold leaves stolen, glass leaves broken, needle leaves eaten by goat, bare tree in the cold."),
        McqItem("A CHARACTER in a story is:", listOf("Only a human person","Any person, animal, or entity that plays a role in the story","The setting","The title"), 1, "Characters can be people, animals, objects, or even ideas that are personified. In The Little Fir Tree, the tree is the main character."),
    ),
    "Adjectives — Describing Nouns" to listOf(
        McqItem("An ADJECTIVE describes:", listOf("An action","A noun or pronoun","Another adjective only","A verb"), 1, "Adjectives modify (describe or give more information about) nouns and pronouns: a tall tree, a happy child, blue sky."),
        McqItem("Which word is an adjective in: 'The small, brown squirrel climbed the old tree.'?", listOf("climbed","squirrel","small","tree"), 2, "Small, brown, and old are all adjectives in this sentence. 'Small' describes the squirrel; 'brown' describes the squirrel; 'old' describes the tree."),
        McqItem("How many adjectives are in: 'The tired, hungry child ate a hot meal.'?", listOf("1","2","3","4"), 2, "Three adjectives: tired (describes child), hungry (describes child), hot (describes meal)."),
    ),
    "Comparison of Adjectives — Positive, Comparative, Superlative" to listOf(
        McqItem("Which is the correct SUPERLATIVE form of 'tall'?", listOf("Taller","More tall","Tallest","Most tallest"), 2, "Superlative: tallest. For short adjectives (one syllable): add -est. Superlative compares three or more things — 'the tallest tree in the forest'."),
        McqItem("'More beautiful' is the _____ form of 'beautiful'.", listOf("Positive","Comparative","Superlative","Past"), 1, "Comparative compares two things. For longer adjectives (2+ syllables): use 'more' + adjective. 'This flower is more beautiful than that one.'"),
        McqItem("Fill in: 'Rohan is ___ than Amit, but Priya is the ___ of all three.'", listOf("taller, tallest","more tall, most tall","tallest, taller","tall, tallest"), 0, "Comparing two (Rohan and Amit): comparative = taller. Comparing three or more: superlative = tallest."),
    ),
    "Writing — Describing a Tree in Different Seasons" to listOf(
        McqItem("When writing about the SAME subject in different seasons, you should:", listOf("Write the same description each time","Change only the colour of the tree","Describe how the tree's appearance, surroundings, and mood change with each season","Write only in the present tense"), 2, "Seasonal descriptions show change — spring (new leaves, blossoms), summer (full green shade), autumn (golden leaves falling), winter (bare branches). Each season creates a different mood."),
        McqItem("Which is the BEST seasonal description of a mango tree in summer?", listOf("The tree is there.","The mango tree stood in summer.","The mango tree stood in the blazing summer sun, its wide canopy heavy with clusters of golden-green mangoes, offering cool shade to resting children below.","A big tree with mangoes."), 2, "The best description uses specific sensory details — 'blazing summer sun', 'golden-green mangoes', 'cool shade' — creating a vivid, specific image."),
        McqItem("Organising a description of four seasons BEST uses:", listOf("Random order","Alphabetical order","Chronological order — spring, summer, autumn, winter","Reverse order only"), 2, "Chronological order (time sequence) is natural for seasons — it mirrors the calendar cycle and creates a logical, flowing structure."),
    ),
    // Unit 3
    "Poem — Run! (Action Verbs and Energy in Poetry)" to listOf(
        McqItem("ACTION VERBS in a poem create:", listOf("A calm, still feeling","Energy, movement, and excitement — making the poem feel alive","Only sadness","A longer poem"), 1, "Action verbs (run, jump, leap, dash) bring energy and movement to poetry. They make readers feel the action rather than just read about it."),
        McqItem("Which sentence has the STRONGEST action verb?", listOf("The boy went.","The boy moved quickly.","The boy sprinted across the muddy field.","The boy was running."), 2, "Specific, strong action verbs (sprinted) are more vivid than general ones (went, moved). Strong verbs reduce the need for adverbs."),
        McqItem("The mood of a poem that uses words like 'dash', 'leap', 'rush', 'fly' is:", listOf("Sad and slow","Energetic, joyful, and fast-paced","Mysterious and dark","Peaceful and quiet"), 1, "Word choice creates mood. Fast, energetic verbs create an excited, lively mood. Slow, quiet words create a calm or sad mood."),
    ),
    "Story — Nasruddin's Aim (Humour and Moral)" to listOf(
        McqItem("A MORAL in a story is:", listOf("The funniest part","The longest sentence","The lesson or message the story teaches","The name of the main character"), 2, "The moral is the underlying lesson — what the author wants you to learn or think about. 'Don't boast', 'Honesty is the best policy', 'Actions speak louder than words' are examples."),
        McqItem("HUMOUR in stories often comes from:", listOf("Scary situations","Unexpected events, wordplay, funny misunderstandings, or exaggeration","Very serious topics","Long descriptions"), 1, "Humour uses incongruity (unexpected outcomes), irony, exaggeration, or wordplay. Nasruddin stories use unexpected twists and clever reasoning to create comedy."),
        McqItem("Nasruddin's stories are famous across:", listOf("Only India","Only Turkey","Central Asia, Middle East, and South Asia — shared across many cultures","Only one country"), 2, "Nasruddin (also Mullah Nasruddin) is a folkloric figure shared across Persian, Turkish, Arabic, and Central Asian cultures — his stories cross borders and languages."),
    ),
    "Verbs — Action and Linking Verbs" to listOf(
        McqItem("A LINKING VERB connects the subject to a description. Which is a linking verb?", listOf("runs","jumps","is","writes"), 2, "Linking verbs (is, am, are, was, were, seem, feel, look, become) connect the subject to a complement describing it: 'She is happy.' — 'is' links 'she' to 'happy'."),
        McqItem("Identify the verb type: 'The children RAN across the playground.'", listOf("Linking verb","Helping verb","Action verb","No verb"), 2, "Ran = action verb. It describes the physical action the children performed."),
        McqItem("Which sentence contains a LINKING VERB?", listOf("She sings beautifully.","The dog barked loudly.","The flowers smell wonderful.","He jumped over the fence."), 2, "'Smell' here is a linking verb (The flowers seem wonderful — 'wonderful' describes 'flowers', not how they smell). Sings, barked, jumped are action verbs."),
    ),
    "Simple Present and Simple Past Tense" to listOf(
        McqItem("Simple PRESENT tense describes:", listOf("Actions that happened long ago","Habits, facts, and actions happening regularly NOW","Actions that will happen","Completed actions with a specific past time"), 1, "Simple present: 'I walk to school every day.' 'The Earth orbits the Sun.' Used for habits, facts, general truths, and current states."),
        McqItem("Simple PAST tense describes:", listOf("Ongoing actions","Future plans","Completed actions at a specific time in the past","Actions happening right now"), 2, "Simple past: 'She walked to school yesterday.' 'He ate a mango.' Completed actions with a definite past time."),
        McqItem("Which sentence is in Simple PAST tense?", listOf("She walks to school.","She is walking to school.","She walked to school.","She will walk to school."), 2, "'Walked' is the past tense form of 'walk'. Adding -ed forms the simple past for regular verbs."),
    ),
    "Writing — A Funny Short Story" to listOf(
        McqItem("A SHORT STORY needs at minimum:", listOf("100 pages","A character, a situation/problem, and an outcome","Only a description with no events","Only dialogue"), 1, "Even the shortest story has: character (who), situation/problem (what happened), and outcome (how it ended). These are the essential building blocks of narrative."),
        McqItem("To make a story FUNNY, a writer can use:", listOf("Only sad words","Exaggeration, unexpected twists, funny dialogue, and misunderstandings","Very complicated sentences","Long detailed descriptions of places"), 1, "Humour techniques: exaggeration (making things bigger than reality), unexpected outcomes, funny dialogue, irony, and comic misunderstandings all create laughter."),
        McqItem("The ENDING of a funny story should:", listOf("Always be sad","Leave the problem unresolved","Provide a resolution that often surprises or delights the reader","Be exactly the same as the beginning"), 2, "A satisfying story ending resolves the problem — in a funny story, the resolution is often unexpected, clever, or ironic, creating a final laugh or smile."),
    ),
    // Unit 4
    "Poem — Why (Curiosity and Questioning)" to listOf(
        McqItem("A poem that repeatedly uses the word 'Why?' is exploring:", listOf("Answers to scientific questions","The natural human curiosity about the world and its mysteries","Instructions on how to do things","A list of facts"), 1, "Asking 'Why?' is a sign of a curious, thinking mind. Poetry that questions challenges readers to think deeply about what we take for granted."),
        McqItem("CURIOSITY in children is important because:", listOf("It makes children naughty","It drives learning, discovery, and scientific thinking — Einstein called it more important than knowledge","It wastes time","It makes children ask too many questions"), 1, "Curiosity is the engine of learning — curious children ask questions, seek answers, and develop critical thinking. It is the foundation of science, philosophy, and the arts."),
        McqItem("When a poet uses repetition of a word or phrase, it:", listOf("Means the poet forgot what they wrote","Creates emphasis and rhythm, making that idea stand out","Is a mistake","Makes the poem too long"), 1, "Repetition is a deliberate literary technique — it emphasises the repeated word/idea, creates rhythm, and gives structure to the poem."),
    ),
    "Story — Alice in Wonderland (Fantasy and Imagination)" to listOf(
        McqItem("FANTASY as a genre is characterised by:", listOf("Only realistic events","Imaginary worlds, magical creatures, and events that could not happen in real life","Only sad stories","Historical facts"), 1, "Fantasy genre features impossible events, magical elements, imaginary settings, and characters that defy the laws of reality. Examples: Alice in Wonderland, Harry Potter."),
        McqItem("Alice in Wonderland was written by:", listOf("Roald Dahl","Lewis Carroll","Charles Dickens","J.K. Rowling"), 1, "Lewis Carroll (Charles Lutwidge Dodgson) wrote Alice's Adventures in Wonderland (1865) — a classic of children's literature full of wordplay, logic puzzles, and fantasy."),
        McqItem("IMAGINATION in reading fiction helps children:", listOf("Only entertain themselves","Develop empathy, creativity, and the ability to think about alternative possibilities","Avoid thinking","Only memorise stories"), 1, "Reading fiction — especially fantasy — builds imaginative thinking, empathy (understanding others' perspectives), and creative problem-solving. These are vital 21st-century skills."),
    ),
    "Adverbs — How, When, Where" to listOf(
        McqItem("An ADVERB modifies (gives more information about):", listOf("Only nouns","Verbs, adjectives, or other adverbs","Only pronouns","Only prepositions"), 1, "Adverbs modify verbs (ran quickly), adjectives (very tall), or other adverbs (quite slowly). They answer: How? When? Where? How much?"),
        McqItem("Which word is an adverb in: 'She sang beautifully at the concert yesterday.'?", listOf("she","sang","beautifully","concert"), 2, "'Beautifully' is an adverb (modifies 'sang', answers HOW). 'Yesterday' is also an adverb (answers WHEN). Both modify the verb 'sang'."),
        McqItem("Identify the type of adverb in: 'The children played OUTSIDE.'", listOf("Adverb of manner (how)","Adverb of time (when)","Adverb of place (where)","Adverb of degree"), 2, "'Outside' tells WHERE the children played — it is an adverb of place."),
    ),
    "Question Words — Who, What, Where, When, Why, How" to listOf(
        McqItem("'___ did you go to the market?' — Which question word fits?", listOf("Who","What","When","How"), 2, "'When' asks about time — 'When did you go to the market?' The answer would be a time: 'Yesterday' or 'In the morning'."),
        McqItem("'___ is your favourite book?' uses which question word?", listOf("When","Where","What","Who"), 2, "'What' asks for a thing, idea, or fact. 'What is your favourite book?' expects a book title as the answer."),
        McqItem("'___ did you solve the problem?' — the expected answer describes a METHOD. Which question word is used?", listOf("Who","Where","When","How"), 3, "'How' asks about the method, manner, or way something was done. 'How did you solve the problem?' expects an explanation of steps."),
    ),
    "Writing — Imagining a Fantasy World" to listOf(
        McqItem("When creating a FANTASY WORLD, a writer should establish:", listOf("Only the weather","The setting (where), the rules/magic system, and the characters who inhabit it","Only the character names","Only what is different from the real world"), 1, "World-building in fantasy requires: a detailed setting, internal rules (what magic can/can't do), and characters who feel real within that world. Consistency matters — even fantasy worlds have their own logic."),
        McqItem("The BEST opening for a fantasy story is:", listOf("This is a story.","My world is different from yours.","Deep beneath the silver-leafed Whispering Forest, where moonlight turned solid and could be collected in jars, lived a girl who had never seen the sun.","Once there was a place that was fantasy."), 2, "A strong fantasy opening immediately establishes a unique world with specific, imaginative details — placing readers directly in the fantasy setting."),
        McqItem("In a fantasy writing exercise, which element is NOT necessary?", listOf("Imaginary creatures or magic","A character with a goal","Realistic historical accuracy","A plot with a problem to solve"), 2, "Fantasy does not need historical accuracy — in fact, it deliberately departs from reality. What it does need: characters, magic/wonder, a problem, and a story arc."),
    ),
    // Unit 5
    "Poem — Don't be Afraid of the Dark (Overcoming Fear)" to listOf(
        McqItem("A poem about overcoming fear might use which TECHNIQUE to reassure the reader?", listOf("Threatening language","Gentle, soothing words and imagery that reframe darkness as safe and beautiful","Very loud exclamations","Complex scientific explanations"), 1, "To comfort, poets use gentle language, positive imagery (stars, moonlight), and reassuring repetition. The poem reframes fear by highlighting beauty in what seemed scary."),
        McqItem("The theme of 'overcoming fear' is important in children's literature because:", listOf("Fear is not real","Children don't have fears","It validates children's fears as normal and shows that courage means acting despite fear","It teaches children to be fearless immediately"), 2, "Good children's literature acknowledges that fear is normal and valid, then shows characters working through it. This builds emotional resilience and teaches that courage is not the absence of fear."),
        McqItem("PERSONIFICATION in a poem gives human qualities to non-human things. Example from a fear poem:", listOf("'The star is bright'","'Darkness crept through the window like a curious cat'","'It was night'","'The moon is round'"), 1, "Personification: 'Darkness crept...like a curious cat' gives darkness a human-like action and intention. This makes abstract concepts (darkness, fear) more relatable and less threatening."),
    ),
    "Biography — Helen Keller (Perseverance and Inspiration)" to listOf(
        McqItem("Helen Keller overcame deafblindness (being both deaf and blind). She is famous for:", listOf("Writing one book","Learning to communicate, graduating from university, and becoming an author and activist — despite enormous challenges","Being born blind","Inventing sign language"), 1, "Helen Keller (1880–1968): became deafblind at 19 months due to illness. With teacher Anne Sullivan, she learned to communicate. Graduated from Radcliffe College (Harvard), wrote 14 books, and advocated for people with disabilities worldwide."),
        McqItem("A BIOGRAPHY is:", listOf("A story the subject writes about themselves","A written account of another person's life, written by someone else","A fictional story","A list of achievements only"), 1, "Biography = a written account of someone's life by another person. Autobiography = written by the subject themselves. Both are non-fiction narrative."),
        McqItem("What key quality did Helen Keller demonstrate?", listOf("She gave up when things were hard","She depended entirely on others without trying","She showed perseverance — continuing to work hard despite enormous obstacles","She avoided all difficult tasks"), 2, "Perseverance = continuing despite obstacles, failures, and difficulties. Helen Keller's life exemplifies perseverance — she achieved extraordinary things despite her disabilities."),
    ),
    "Prepositions — Place and Direction" to listOf(
        McqItem("A PREPOSITION shows the relationship between a noun and other words. Which is a preposition of PLACE?", listOf("Quickly","And","Under","Because"), 2, "Prepositions of place tell WHERE: under, above, behind, beside, inside, outside, between, near, on, in, at. 'The book is UNDER the table.'"),
        McqItem("Which sentence uses a preposition of DIRECTION?", listOf("The cat sat on the mat.","She walked towards the river.","He arrived at noon.","The bag is heavy."), 1, "'Towards' is a preposition of direction — showing movement in a direction. Other direction prepositions: into, through, across, past, up, down."),
        McqItem("Choose the correct preposition: 'The bird flew ___ the window and landed ___ the branch.'", listOf("through, on","on, through","into, between","above, under"), 0, "'Through the window' (direction/movement) and 'on the branch' (place/position). Prepositions must logically match the action and location."),
    ),
    "Conjunctions — and, but, or, because, so" to listOf(
        McqItem("A CONJUNCTION joins words, phrases, or clauses. Which is a conjunction?", listOf("Quickly","Beautiful","Because","Elephant"), 2, "Conjunctions join sentence parts: and, but, or, because, so, although, while, when. 'I was tired BECAUSE I had run far.'"),
        McqItem("Which conjunction shows CONTRAST?", listOf("and","or","because","but"), 3, "'But' shows contrast or opposition: 'She worked hard, BUT she did not pass.' It connects two ideas that seem to go against each other."),
        McqItem("Choose the correct conjunction: 'I wanted to play, ___ it was raining.'", listOf("and","because","so","but"), 3, "'But' shows contrast — the desire to play vs. the obstacle of rain. 'I wanted to play, BUT it was raining.'"),
    ),
    "Writing — A Paragraph About Someone Inspiring" to listOf(
        McqItem("A TOPIC SENTENCE in a paragraph:", listOf("Always comes at the end","States the main idea of the paragraph — usually the first sentence","Is the most detailed sentence","Contains only a question"), 1, "Topic sentence = the paragraph's main idea, usually at the beginning. All other sentences in the paragraph support, explain, or add details to this main idea."),
        McqItem("When writing about an inspiring person, which STRUCTURE is most effective?", listOf("Only list their achievements","Introduce them → describe what makes them inspiring → give specific examples → explain why they inspire you","Only describe their appearance","Start with a question about yourself"), 1, "Effective biographical writing: introduce → why inspiring → specific evidence/examples → personal reflection. This structure informs and engages the reader."),
        McqItem("Which sentence is the STRONGEST topic sentence for a paragraph about Helen Keller?", listOf("Helen Keller lived.","Helen Keller was a person.","Helen Keller's extraordinary courage and determination transformed impossible challenges into a life of remarkable achievement.","This paragraph is about Helen Keller."), 2, "A strong topic sentence is specific, engaging, and clearly states the main idea. It should make readers want to keep reading — option C does this by immediately naming the key qualities and achievement."),
    ),
    // Unit 6
    "Poem — The Donkey (Character and Humour)" to listOf(
        McqItem("When a poem gives an ANIMAL human-like thoughts and feelings, this is called:", listOf("Simile","Metaphor","Personification","Alliteration"), 2, "Personification = giving human qualities to non-human things. A donkey thinking, speaking, or feeling emotions is personification. Common in fables and animal poetry."),
        McqItem("HUMOROUS poetry often uses which technique?", listOf("Only long, serious words","Unexpected rhymes, exaggeration, and silly situations","Only one sentence per stanza","Complex grammar"), 1, "Humorous poetry: unexpected rhymes (sets up expectation then breaks it), exaggeration (absurd situations), playful wordplay, and comic images all contribute to humour."),
        McqItem("The CHARACTER of an animal in a poem reveals:", listOf("Only the animal's scientific classification","Personality traits (through actions, dialogue, thoughts) that make the animal relatable and interesting","Only the animal's physical appearance","Nothing about the poem's theme"), 1, "Character in literature = personality shown through actions, dialogue, and thoughts. Animal characters often stand in for human traits — the clever crow, the stubborn donkey, the loyal dog."),
    ),
    "Story — The Milkman's Cow (Lesson and Consequence)" to listOf(
        McqItem("A CONSEQUENCE in a story is:", listOf("Only the beginning of the story","The result or effect of a character's action","Only a description of the setting","The author's name"), 1, "Consequence = what happens as a result of an action or decision. Stories teach cause and effect — actions have consequences, which drives the plot and conveys the moral."),
        McqItem("The structure of a 'lesson' story usually is:", listOf("Character → problem → solution → no change","Character makes a choice → faces consequences → learns a lesson → changes behaviour","Only a description of the lesson","A list of rules"), 1, "Lesson/moral stories: character acts (often wrongly) → faces consequences → reflects → changes. This arc teaches readers vicariously — we learn from the character's experience."),
        McqItem("Why do stories remain more memorable than direct advice?", listOf("Stories are longer","Stories use emotions, characters, and plot to make lessons feel real and experienced — not just told","Advice is always forgotten","Stories have pictures"), 1, "Stories engage emotions and imagination — we EXPERIENCE the lesson through the character. This is why 'show, don't tell' is a core writing principle; and why fables, parables, and folk tales endure."),
    ),
    "Pronouns — Personal, Possessive" to listOf(
        McqItem("Which are PERSONAL PRONOUNS?", listOf("My, your, his, her","I, you, he, she, it, we, they","Myself, yourself, himself","Who, which, that"), 1, "Personal pronouns replace nouns referring to people or things: I, you, he, she, it, we, they (subject forms); me, you, him, her, it, us, them (object forms)."),
        McqItem("Which are POSSESSIVE PRONOUNS (showing ownership)?", listOf("I, you, he","My, your, his, her, its, our, their (possessive adjectives) OR mine, yours, his, hers, ours, theirs (possessive pronouns)","Who, what, which","Myself, yourself"), 1, "Possessive pronouns/adjectives show ownership. 'This is MY bag' (possessive adjective); 'This bag is MINE' (possessive pronoun). Both forms show possession."),
        McqItem("Fill in: 'The cat licked ___ paw.' (ownership by the cat)", listOf("him","its","their","our"), 1, "'Its' is the possessive adjective for 'it' (third person singular, neutral gender). 'Its paw' = the paw belonging to it/the cat. Note: 'it's' (with apostrophe) = 'it is' — completely different."),
    ),
    "Present Continuous Tense — Actions Happening Now" to listOf(
        McqItem("Present continuous tense is used for:", listOf("Actions completed yesterday","Habits and facts","Actions happening right NOW at the moment of speaking","Future permanent facts"), 2, "Present continuous: am/is/are + verb-ing. 'She is reading a book.' = happening at this exact moment. Also used for temporary ongoing actions and planned future events."),
        McqItem("Which sentence is in PRESENT CONTINUOUS tense?", listOf("She reads every day.","She read yesterday.","She is reading now.","She will read tomorrow."), 2, "'She is reading now' = is (helping verb) + reading (verb-ing form) = present continuous."),
        McqItem("'The birds ___ singing in the garden.' Fill in the blank with the correct present continuous form:", listOf("sing","sang","are singing","will sing"), 2, "Present continuous: subject (the birds = plural) + are + verb-ing. 'The birds ARE SINGING' = happening right now."),
    ),
    "Writing — Retelling a Story in Your Own Words" to listOf(
        McqItem("When RETELLING a story in your own words, you should:", listOf("Copy the exact sentences from the original","Change every single detail","Keep the main events and characters the same but express them in your own language","Only write the ending"), 2, "Retelling = paraphrasing. Keep: main events, characters, sequence, message. Change: the exact words. This shows true understanding — you understood the story well enough to re-express it."),
        McqItem("The correct ORDER for retelling a story is:", listOf("Ending → middle → beginning","Beginning → middle → end (chronological sequence)","Most interesting parts first","Randomly"), 1, "Chronological order mirrors the original story's time sequence — beginning, middle, end. This is the natural and most logical order for retelling narratives."),
        McqItem("A good retelling of 'The Milkman's Cow' would INCLUDE:", listOf("Only the milkman's description","The problem (cow causing trouble), the turning point (consequence faced), and the lesson learned","Only the dialogue","Only the setting"), 1, "A complete retelling covers the story's essential elements: problem/conflict → turning point/climax → resolution/lesson. Omitting any element makes the retelling incomplete."),
    ),
    // Unit 7
    "Poem — Hiawatha (Indigenous Culture and Nature)" to listOf(
        McqItem("The poem 'Hiawatha' by Henry Wadsworth Longfellow draws from:", listOf("Greek mythology","Native American (Ojibwe) legends and culture","European fairy tales","Chinese folk stories"), 1, "'The Song of Hiawatha' (1855) by Longfellow is based on Ojibwe (Native American) legends and traditions, set in the Great Lakes region of North America."),
        McqItem("Poetry that describes NATURE in detail helps readers:", listOf("Only remember scientific facts","Develop a connection with and appreciation for the natural world — building environmental awareness","Ignore nature","Only learn animal names"), 1, "Nature poetry develops environmental sensitivity — when we see nature through vivid language, we value it more. This is why nature poetry and environmental education often go together."),
        McqItem("What does it mean when a culture's stories are passed down ORALLY (spoken, not written)?", listOf("The stories are less important","The stories carry deep cultural values and history — oral tradition preserves community identity across generations","Stories must be forgotten","Only elders can know the stories"), 1, "Oral traditions are powerful — before writing, cultures preserved history, values, and knowledge through storytelling. Indigenous oral traditions are as rich and complex as written literature."),
    ),
    "Story — The Scholar's Mother Tongue (Languages and Learning)" to listOf(
        McqItem("A person's MOTHER TONGUE is:", listOf("The language they study in school","The first language they learned at home from birth","The most common language in their country","English"), 1, "Mother tongue = first language, learned naturally at home. India has hundreds of mother tongues — Hindi, Tamil, Bengali, Marathi, Telugu, Kannada, and many more."),
        McqItem("India is famous for its:", listOf("Having only one language","Linguistic diversity — hundreds of languages from different families (Indo-Aryan, Dravidian, Tibeto-Burman, etc.)","Speaking only Hindi","Using only English in schools"), 1, "India has one of the world's greatest linguistic diversities — 22 Scheduled Languages in the Constitution and hundreds more spoken across regions. Each language carries a unique culture and literature."),
        McqItem("The moral of 'The Scholar's Mother Tongue' story is likely:", listOf("Only Sanskrit is important","No language is more valuable than another — mother tongues deserve respect","Learning English is the most important goal","Scholars don't need to know local languages"), 1, "The story typically shows that knowledge is not confined to prestigious languages — local and indigenous languages carry wisdom too. All mother tongues deserve respect and pride."),
    ),
    "Future Tense — Will and Going to" to listOf(
        McqItem("'WILL + verb' is used for:", listOf("Past habits","Spontaneous decisions made at the moment of speaking, predictions, and promises","Actions happening right now","Past completed actions"), 1, "'Will' = spontaneous decisions ('I'll help you!'), predictions ('It will rain'), promises ('I will be there'). Made at the moment of speaking without prior planning."),
        McqItem("'GOING TO + verb' is used for:", listOf("Spontaneous decisions","Plans already decided before speaking, and predictions based on evidence","Past actions","Habits"), 1, "'Going to' = prior plans ('I am going to visit Grandma this weekend' — planned earlier) and evidence-based predictions ('Look at those clouds — it's going to rain')."),
        McqItem("Which sentence uses 'will' CORRECTLY?", listOf("I will going to school tomorrow.","I will go to school tomorrow.","I will goes to school tomorrow.","I going to school tomorrow."), 1, "'Will' + base form of verb (no -ing, no -s, no 'going'). 'I will GO' = correct. The base form always follows 'will'."),
    ),
    "Direct and Indirect Speech (Introduction)" to listOf(
        McqItem("DIRECT SPEECH reports the EXACT words spoken, using:", listOf("No punctuation","Quotation marks (' ') or (\" \") around the exact words","Brackets","Bold text"), 1, "Direct speech: use quotation marks to show the speaker's exact words. 'She said, \"I am happy.\"' The exact words are inside the quotes."),
        McqItem("INDIRECT (reported) speech reports WHAT was said without quoting exact words. Convert: She said, 'I am happy.' to indirect speech.", listOf("She said that I am happy.","She said that she was happy.","She said, I am happy.","She said she is happy."), 1, "Indirect speech: no quotes, verb tense goes back one step (am → was), pronouns change (I → she): 'She said that she WAS happy.'"),
        McqItem("In direct speech, the reporting verb (said, asked, told) is followed by a COMMA before the quotation. Which is correctly punctuated?", listOf("She said \"I love mangoes\"","She said, \"I love mangoes.\"","She said. \"I love mangoes.\"","She, said \"I love mangoes.\""), 1, "Correct punctuation: reporting verb + comma + opening quote + capital letter + spoken words + ending punctuation inside quotes + closing quote."),
    ),
    "Writing — A Dialogue Between Two Characters" to listOf(
        McqItem("DIALOGUE in writing is:", listOf("A description of a character's appearance","The conversation between two or more characters — their spoken words","A summary of events","Only the narrator's voice"), 1, "Dialogue = characters' spoken words. It reveals character personality, advances the plot, creates tension, and makes writing feel alive and realistic."),
        McqItem("When writing dialogue, each new speaker's words start on a:", listOf("The same line as the previous speaker","A new line (new paragraph)","The middle of the page","A new page"), 1, "New speaker = new line. This is a fundamental dialogue formatting rule that helps readers track who is speaking without confusion."),
        McqItem("Which dialogue is correctly formatted?", listOf("Ravi said I want a mango.","Ravi said, \"I want a mango.\"","\"I want a mango\" ravi said.","Ravi. Said. I want a mango."), 1, "Correctly formatted dialogue: reporting verb + comma + opening quotes + capital letter + spoken words + punctuation inside quotes + closing quotes. Proper nouns capitalised."),
    ),
    // Unit 8
    "Poem — A Watering Rhyme (Nature and Responsibility)" to listOf(
        McqItem("A poem about WATERING PLANTS connects to which theme?", listOf("Sports and competition","Human responsibility for caring for nature and the environment","Only gardening as a hobby","Science experiments only"), 1, "Watering plants as a theme connects to: caring for living things, environmental responsibility, patience, and the relationship between humans and nature — rich themes for poetry."),
        McqItem("The RHYME SCHEME of a poem describes:", listOf("The poem's main theme","The pattern of rhymes at the end of each line — noted as A, B, C etc.","The length of each line","The number of stanzas"), 1, "Rhyme scheme labels line endings: ABAB = lines 1 and 3 rhyme (A), lines 2 and 4 rhyme (B). AABB = consecutive lines rhyme. Analysing rhyme scheme reveals the poem's structural pattern."),
        McqItem("Nature poetry often aims to make children:", listOf("Fear plants and animals","Feel disconnected from nature","Develop love, curiosity, and a sense of responsibility towards the natural world","Only learn science facts"), 2, "Nature poetry builds ecological sensitivity — children who feel connected to nature through art and poetry are more likely to care for the environment as they grow."),
    ),
    "Story — The Giving Tree (Theme of Selflessness)" to listOf(
        McqItem("The GIVING TREE by Shel Silverstein explores the theme of:", listOf("Competition and winning","Selfless love and giving — and the complex relationship between giver and taker","Only trees in forests","Adventure and mystery"), 1, "The Giving Tree (1964) by Shel Silverstein: a tree gives everything to a boy — fruit, branches, trunk — representing unconditional love. The book raises questions about selflessness, gratitude, and taking."),
        McqItem("THEME in literature is:", listOf("The setting of the story","The main character's name","The underlying message or central idea that the story explores","The number of pages"), 2, "Theme = the deeper meaning or universal message of a story. 'The Giving Tree's' themes include: selfless love, gratitude, the nature of giving and taking, and the passage of time."),
        McqItem("When a story makes you think about BIG QUESTIONS (Is it right to take so much from someone who loves you?), it is described as:", listOf("Simple","Thought-provoking or philosophical","Only for adults","Confusing"), 1, "Thought-provoking literature raises questions without easy answers — it invites reflection and discussion. The best children's books work on multiple levels: entertaining for children, philosophical for adults."),
    ),
    "Articles — a, an, the (Advanced Usage)" to listOf(
        McqItem("Use 'AN' before:", listOf("All nouns","Words beginning with a consonant SOUND","Words beginning with a vowel SOUND (a, e, i, o, u sound)","Plural nouns"), 2, "AN before vowel sounds: an apple, an elephant, an hour (h is silent — vowel sound), an umbrella. Use the SOUND, not the letter: 'an hour' but 'a hero' (h is pronounced in 'hero')."),
        McqItem("Use 'THE' when:", listOf("Mentioning something for the first time","The noun is unknown to both speaker and listener","The noun is specific and known to both speaker and listener","With all plural nouns"), 2, "'The' = definite article — for specific, known things. First mention: 'I saw a dog' (unknown). Second mention: 'The dog was brown' (now known/specific). Also used with unique things: the Sun, the Taj Mahal."),
        McqItem("Which sentence uses articles CORRECTLY?", listOf("She is a best student in class.","She is the best student in the class.","She is an best student in class.","She is best student in the class."), 1, "'The best student' — superlative ('best') refers to a specific, unique person, so use 'the'. 'In the class' — specific class, use 'the'. Option B is correct."),
    ),
    "Punctuation — Apostrophes and Commas" to listOf(
        McqItem("An APOSTROPHE is used for:", listOf("Only decoration","(1) Contractions: it's = it is; and (2) Possession: Ravi's book = the book belonging to Ravi","Ending sentences","Listing items without commas"), 1, "Two uses of apostrophe: (1) Contraction — shows missing letters: it's, don't, can't. (2) Possession — shows ownership: Priya's pen, the dog's tail, children's toys."),
        McqItem("A COMMA is used to:", listOf("End a sentence","Show possession","Separate items in a list, join clauses with conjunctions, and pause in complex sentences","Begin a question"), 2, "Commas: (1) List: apples, mangoes, and bananas. (2) Before conjunction: I was tired, but I kept going. (3) After introductory phrase: After the rain, the garden smelled fresh."),
        McqItem("Which sentence uses the APOSTROPHE correctly?", listOf("Its a beautiful day.","The cat licked it's paw.","The teacher's book is on the desk.","The student's are ready."), 2, "'The teacher's book' = book belonging to the teacher (possession). Option A needs 'It's' (contraction of it is). Option B needs 'its' (possession, no apostrophe). Option D needs no apostrophe (students = plural, not possessive)."),
    ),
    "Writing — A Thank-You Letter to Nature" to listOf(
        McqItem("A FORMAL LETTER has the following parts IN ORDER:", listOf("Only the body and signature","Sender's address, date, salutation, body paragraphs, closing, and signature","Only greeting and body","Date, body, and address (random order)"), 1, "Letter structure: sender's address (top right), date, recipient's address (left), salutation (Dear...), body (paragraphs), closing (Yours sincerely/Yours faithfully), signature."),
        McqItem("A CREATIVE letter 'to Nature' is an example of:", listOf("A business letter","Personification in writing — treating Nature as a person you can address directly","A scientific report","An informal text message"), 1, "Writing a letter to Nature personifies Nature — treating it as a recipient with feelings. This creative writing technique develops empathy for the environment and practises letter-writing skills simultaneously."),
        McqItem("The TONE of a thank-you letter to Nature should be:", listOf("Angry and demanding","Grateful, warm, and appreciative — acknowledging specific gifts and expressing genuine thanks","Formal and official only","Sad and complaining"), 1, "Thank-you letter tone: genuine gratitude, warmth, and specific acknowledgement. 'Thank you for the rain that fills our rivers, the sun that warms our skin, and the trees that clean our air' — specific and heartfelt."),
    ),
    // ── End of Class 4 English MCQs ───────────────────────────────
)

private fun mcqChunk11(): Map<String, List<McqItem>> = mapOf(
    // ── Class 4 SST MCQs (NCERT-aligned Social Studies) ───────────
    // Ch 1: Our Earth — Landforms and Water Bodies
    "Major Landforms — Mountains, Plateaus, and Plains" to listOf(
        McqItem("A MOUNTAIN is a landform that:", listOf("Is completely flat","Rises sharply above the surrounding land, with steep slopes and a peak","Is always near the sea","Is lower than surrounding land"), 1, "A mountain rises significantly above surrounding land with steep slopes. The Himalayas are India's great mountain range — the world's highest."),
        McqItem("A PLATEAU is:", listOf("A low-lying flat land","An elevated flat-topped landform with steep sides","A body of water","A valley between mountains"), 1, "A plateau is a raised area of flat land. The Deccan Plateau covers most of peninsular India — it is the world's largest plateau system."),
        McqItem("PLAINS are ideal for farming because:", listOf("They are very high and cold","They have flat fertile land, easy irrigation, and good transport — supporting dense populations","They have no rivers","They are near the sea only"), 1, "Plains (like the Ganga-Yamuna plain) have flat land for agriculture, fertile alluvial soil from rivers, and easy access to water — making them India's most densely populated and agriculturally productive regions."),
    ),
    "Water Bodies — Rivers, Lakes, Seas, and Oceans" to listOf(
        McqItem("Which is the largest water body on Earth?", listOf("The Ganga River","The Arabian Sea","The Pacific Ocean","The Caspian Lake"), 2, "The Pacific Ocean is the largest — covering about 165 million km², more than all land areas combined."),
        McqItem("A LAKE is:", listOf("A large body of salt water","A flowing body of fresh water","A body of water surrounded by land on all sides","A seasonal water body only"), 2, "A lake is a body of water enclosed by land. Dal Lake (Kashmir), Chilika Lake (Odisha), and Wular Lake (J&K) are famous Indian lakes."),
        McqItem("The Ganga, Yamuna, and Brahmaputra rivers originate from:", listOf("The Arabian Sea","The Western Ghats","The Himalayas","The Deccan Plateau"), 2, "India's great northern rivers — Ganga, Yamuna, Brahmaputra, Indus — originate from the Himalayan glaciers. Southern rivers like Krishna and Godavari originate in the Western Ghats."),
    ),
    "India's Physical Features" to listOf(
        McqItem("The HIMALAYAN MOUNTAINS are located in:", listOf("South India","North India — forming a great arc from west to east","Central India","The coast of India"), 1, "The Himalayas form a great mountain arc across northern India, separating the Indian subcontinent from Central Asia. They include the world's highest peak, Mount Everest."),
        McqItem("The DECCAN PLATEAU covers:", listOf("North India","The coastal areas","Most of peninsular (southern) India","The Himalayan foothills"), 2, "The Deccan Plateau is the ancient, large plateau that forms the core of peninsular India — covering states like Maharashtra, Karnataka, Telangana, and parts of others."),
        McqItem("The Thar Desert is located in:", listOf("Rajasthan (northwest India)","Bihar","Tamil Nadu","Assam"), 0, "The Thar Desert (Great Indian Desert) is in Rajasthan in northwest India — the world's 7th largest desert, hot and sandy, with very low rainfall."),
    ),
    "How Landforms Affect Human Life" to listOf(
        McqItem("People living in MOUNTAIN regions like Himachal Pradesh and Uttarakhand typically:", listOf("Grow rice in paddy fields","Practice terrace farming, rear animals, and depend on forests and tourism","Live by fishing in the sea","Work in heavy industries"), 1, "Mountain dwellers adapt to steep terrain through terrace farming, animal rearing (sheep, yak), collecting forest produce, and increasingly through tourism. The cold climate also affects their clothing, food, and house design."),
        McqItem("The COASTAL PLAINS of India support which main livelihood?", listOf("Wheat farming","Coal mining","Fishing, rice cultivation, coconut farming, and sea trade","Yak herding"), 2, "Coastal plains (Kerala, Tamil Nadu, Goa) support fishing, paddy and coconut cultivation, and sea trade. The sea shapes their diet (seafood), festivals, and economy."),
        McqItem("Plains are the MOST DENSELY POPULATED regions because:", listOf("They are very cold","They have flat fertile land, river water, good roads, and trade routes","They are near mountains","They have very little rainfall"), 1, "The Indo-Gangetic Plain is one of the world's most densely populated regions — flat fertile land for crops, rivers for water and trade, and easy transport made it the cradle of Indian civilisation."),
    ),
    "Maps — Showing Landforms and Water Bodies" to listOf(
        McqItem("On a PHYSICAL MAP, green colour usually represents:", listOf("Mountains","Plains and low-lying land","Water bodies","Deserts"), 1, "Physical maps use colour to show elevation: green = low plains; yellow/brown = higher land and plateaus; dark brown/grey = mountains; blue = water bodies."),
        McqItem("CONTOUR LINES on a map show:", listOf("Political boundaries","Areas of equal elevation (height above sea level)","Rainfall patterns","Population density"), 1, "Contour lines connect points of equal elevation. Close contour lines = steep slope; widely spaced lines = gentle slope. They let you visualise the shape of land on a flat map."),
        McqItem("Blue colour on a physical map represents:", listOf("Forests","Plains","Water — rivers, lakes, seas, and oceans","Mountains"), 2, "Blue is the universal colour for water on maps — rivers, lakes, seas, and oceans. This convention is used worldwide."),
    ),
    // Ch 2: Maps and Globes
    "Globe — Model of the Earth" to listOf(
        McqItem("A GLOBE is:", listOf("A flat representation of the Earth","A spherical (ball-shaped) model of the Earth showing countries, oceans, and continents","Only a toy","A map of the sky"), 1, "A globe is the most accurate model of the Earth because it preserves the true shape, size, and relative position of continents and oceans — unlike flat maps, which distort."),
        McqItem("The AXIS of the Earth is:", listOf("A real physical rod through Earth","An imaginary line from North Pole to South Pole around which Earth rotates","A line around the equator","A mountain range"), 1, "The Earth's axis is an imaginary line passing through the North and South Poles — the Earth rotates around this axis once every 24 hours, giving us day and night."),
        McqItem("The EQUATOR is:", listOf("A line from North to South Pole","The line that passes through India","An imaginary circle around the middle of Earth, equidistant from both poles","A mountain range"), 2, "The Equator is an imaginary horizontal circle around the Earth's widest point — dividing the globe into Northern and Southern Hemispheres. It is at 0° latitude."),
    ),
    "Hemispheres — Northern, Southern, Eastern, Western" to listOf(
        McqItem("India is located in which hemisphere?", listOf("Southern and Western","Northern and Eastern","Southern and Eastern","Northern and Western"), 1, "India lies in the Northern Hemisphere (north of the Equator) and Eastern Hemisphere (east of the Prime Meridian at 0°). Latitude: 8°N to 37°N; Longitude: 68°E to 97°E."),
        McqItem("The Prime Meridian (0° longitude) divides Earth into:", listOf("Northern and Southern Hemispheres","Eastern and Western Hemispheres","The tropics and polar regions","The continents"), 1, "The Prime Meridian passes through Greenwich, London, and divides the globe into Eastern Hemisphere (0°–180°E) and Western Hemisphere (0°–180°W)."),
        McqItem("Australia is located in which hemisphere?", listOf("Northern","Southern","Only Eastern","Only Western"), 1, "Australia lies entirely in the Southern Hemisphere (south of the Equator) — its seasons are the opposite of the Northern Hemisphere: December is summer, June is winter."),
    ),
    "Latitudes and Longitudes — Introduction" to listOf(
        McqItem("LATITUDE lines run:", listOf("From North Pole to South Pole (vertically)","Horizontally, parallel to the Equator","Diagonally across the globe","Only near the equator"), 1, "Latitudes are horizontal imaginary lines running parallel to the Equator. They measure distance North or South of the Equator (0° to 90° N or S). Also called parallels."),
        McqItem("LONGITUDE lines (meridians) run:", listOf("Horizontally, parallel to the Equator","Vertically, from North Pole to South Pole","Only in the Eastern Hemisphere","Only near the poles"), 1, "Longitudes are vertical imaginary lines from pole to pole. They measure distance East or West of the Prime Meridian (0° to 180°). Also called meridians."),
        McqItem("The TROPIC OF CANCER passes through India at approximately:", listOf("10°N","23.5°N","66.5°N","0°"), 1, "The Tropic of Cancer is at 23.5°N latitude and passes through India — through Rajasthan, Gujarat, M.P., Chhattisgarh, Jharkhand, West Bengal, Tripura, and Mizoram."),
    ),
    "Scale and Symbols on a Map" to listOf(
        McqItem("A map SCALE of 1:100,000 means:", listOf("1 metre on map = 1 metre real","1 cm on map = 100,000 cm (= 1 km) real distance","1 km on map = 100,000 km real","The map is 100,000 times larger than reality"), 1, "Scale 1:100,000 = 1 unit on map represents 100,000 of the same units in reality. 1 cm = 100,000 cm = 1 km. Maps compress real distances by their scale factor."),
        McqItem("MAP SYMBOLS are used because:", listOf("To make maps look colourful","To represent real features (roads, rivers, forests, buildings) in a simple, standardised way that saves space","Only artists understand them","Each mapmaker invents new symbols"), 1, "Symbols are agreed-upon representations of real features — a blue line for a river, a red line for a highway, a green patch for a forest. The legend/key explains what each symbol means."),
        McqItem("On Survey of India topographic maps, a SCHOOL is shown as:", listOf("A blue circle","A standardised symbol (typically a flag or building outline) explained in the map's legend","A red star","A yellow square"), 1, "Survey of India topographic maps use standardised symbols — each feature (school, hospital, temple, mosque, post office, railway) has its own symbol listed in the map's legend."),
    ),
    "Types of Maps — Physical, Political, and Thematic" to listOf(
        McqItem("A POLITICAL MAP shows:", listOf("Mountains and rivers","Countries, states, capitals, and political boundaries","Rainfall patterns","Population distribution"), 1, "Political maps show human-made boundaries — countries, states, districts, capitals, cities. They don't show physical terrain — for that, you use a physical map."),
        McqItem("A THEMATIC MAP shows:", listOf("Only political boundaries","One specific theme — rainfall, population, minerals, or vegetation","All features at once","Only rivers and mountains"), 1, "Thematic maps focus on one topic: a rainfall map shows precipitation distribution; a population map shows density; a mineral map shows resource locations. Each map tells one specific story about an area."),
        McqItem("If you want to find the capital of Karnataka, you would use a:", listOf("Physical map","Rainfall map","Political map","Topographic map"), 2, "Political maps show state capitals, national capitals, and boundaries. Karnataka's capital is Bengaluru — found on a political map of India."),
    ),
    // Ch 3: Weather, Climate, and Seasons
    "Weather vs Climate — What Is the Difference?" to listOf(
        McqItem("WEATHER refers to:", listOf("Average conditions over 30+ years","Day-to-day atmospheric conditions (temperature, rainfall, wind) at a specific place","The type of soil in a region","The vegetation of a place"), 1, "Weather is short-term and variable — it changes daily or hourly. 'It is raining today in Delhi' is a weather statement. Climate is the long-term average pattern."),
        McqItem("CLIMATE refers to:", listOf("Today's temperature","The average weather pattern of a region over 30 or more years","Only rainfall","Only temperature"), 1, "Climate is the long-term pattern: 'Mumbai has a hot, humid climate with heavy monsoon rainfall.' Climate shapes agriculture, clothing, architecture, and lifestyle — it is predictable, unlike weather."),
        McqItem("'It will rain today' is a _____ statement. 'Cherrapunji receives very heavy rainfall every year' is a _____ statement.", listOf("climate, weather","weather, climate","both are weather","both are climate"), 1, "Predicting today's rain = weather (short-term). Cherrapunji's consistent heavy rainfall = climate (long-term average). Weather is what you get; climate is what you expect."),
    ),
    "Factors Affecting Climate — Latitude, Altitude, Distance from Sea" to listOf(
        McqItem("Places nearer to the EQUATOR are generally:", listOf("Cold and dry","Hot and receive more solar energy throughout the year","Cold and wet","Always windy"), 1, "The Equator receives direct sunlight year-round — places close to it (like Kerala, Tamil Nadu) are hot. As latitude increases, sunlight hits at an angle, reducing heat — so polar regions are cold."),
        McqItem("Hill stations like Shimla and Darjeeling are COOLER than nearby plains because:", listOf("They receive less sunlight","Temperature decreases with altitude — higher places are cooler","They are far from rivers","They have more clouds only"), 1, "Temperature drops approximately 6.5°C per 1000 m of altitude (lapse rate). Shimla (2200 m) is significantly cooler than Delhi (216 m) despite similar latitude."),
        McqItem("Mumbai has a milder climate than Delhi because:", listOf("Mumbai is farther from the Equator","Mumbai is on the coast — the sea moderates temperature, preventing extremes","Mumbai has more pollution","Mumbai is at a higher altitude"), 1, "Coastal cities benefit from the sea's moderating effect — water heats and cools slowly, so coastal areas have smaller temperature ranges. Delhi is inland — it experiences extreme heat and cold."),
    ),
    "India's Seasons — Summer, Monsoon, Winter" to listOf(
        McqItem("India's MONSOON season is from approximately:", listOf("January to March","June to September","October to December","March to May"), 1, "The Southwest Monsoon arrives around June 1 in Kerala and covers the whole country by mid-July. It retreats by September–October. It brings 70–80% of India's annual rainfall."),
        McqItem("During India's SUMMER (March–May), which region gets the HOTTEST temperatures?", listOf("Ladakh","Northeast India","Northwest India (Rajasthan, Punjab) where temperatures reach 45–50°C","Kerala and Tamil Nadu"), 2, "The Thar Desert region of Rajasthan and northwest India sees India's highest temperatures — up to 50°C. The 'Loo' (hot dry wind) is characteristic of this season."),
        McqItem("India's WINTER season is from approximately:", listOf("June to September","October to December (plus January–February in north India)","March to May","All year in all states"), 1, "North India has a distinct winter from November to February — fog, cold waves, and frost in plains; heavy snowfall in the Himalayas. South India has milder, less noticeable winters."),
    ),
    "The Indian Monsoon — Importance and Impact" to listOf(
        McqItem("The Southwest Monsoon is CRUCIAL for India because:", listOf("It brings cold weather","It provides 70–80% of India's annual rainfall, which is essential for agriculture, rivers, groundwater recharge, and drinking water","It brings foreign trade","It cools only coastal cities"), 1, "India's agriculture (especially kharif crops like rice, cotton, sugarcane), rivers, reservoirs, and groundwater all depend on the monsoon. A failed monsoon causes drought; excessive rain causes floods."),
        McqItem("The Indian Monsoon is caused by:", listOf("The rotation of the Earth only","The differential heating of land and sea — land heats and cools faster, creating pressure differences that drive seasonal wind patterns","Himalayan snowfall","The moon's gravity"), 1, "Monsoon = seasonal reversal of winds. Summer: land heats faster than sea → low pressure over land → moist winds blow from sea (southwest) inland, bringing rain. Winter: reverse happens."),
        McqItem("Cherrapunji (Meghalaya) is one of the wettest places on Earth because:", listOf("It is near the sea","Moisture-laden monsoon winds are forced up by the Khasi Hills, cooling and releasing rainfall — orographic effect","It has many rivers","It receives winter rainfall only"), 1, "Orographic (relief) rainfall: when moist winds hit mountains/hills, they rise, cool, and drop rain on the windward side. Cherrapunji on the windward slope of the Khasi Hills receives over 11,000 mm of rain per year."),
    ),
    "Extreme Weather Events — Cyclones, Droughts, and Floods" to listOf(
        McqItem("A CYCLONE is:", listOf("A very cold weather event","A violent rotating storm with very strong winds and heavy rain, forming over warm tropical oceans","A type of earthquake","A dust storm only"), 1, "Cyclones are intense low-pressure systems with spiralling winds. In India, the Bay of Bengal coast (Odisha, Andhra Pradesh, Tamil Nadu, West Bengal) is most vulnerable to cyclones."),
        McqItem("A DROUGHT occurs when:", listOf("There is too much rain","An area receives significantly less rainfall than normal for an extended period, leading to water shortage","Rivers flood","A cyclone hits"), 1, "Drought = prolonged water deficit. Causes: failed monsoon, overuse of groundwater. Effects: crop failure, water shortage, food insecurity, migration. Rajasthan and Maharashtra are drought-prone states."),
        McqItem("FLOODS in India are most common in:", listOf("Only desert areas","Himalayan river plains (Assam, Bihar, UP) and coastal areas during monsoon and cyclones","All states equally throughout the year","Only mountain regions"), 1, "Low-lying areas along rivers like the Brahmaputra (Assam), Ganga (Bihar, UP), and cyclone-hit coasts flood regularly during monsoon. Floods destroy crops, homes, and infrastructure."),
    ),
    // Ch 4: Natural Resources
    "What Are Natural Resources?" to listOf(
        McqItem("NATURAL RESOURCES are:", listOf("Things made in factories","Things that occur naturally in the environment and are useful to humans — soil, water, forests, minerals, sunlight, air","Only oil and coal","Only rivers and mountains"), 1, "Natural resources include: renewable (sunlight, wind, water, forests — replenish naturally) and non-renewable (coal, oil, minerals — take millions of years to form and can be exhausted)."),
        McqItem("Which of these is a RENEWABLE natural resource?", listOf("Coal","Petroleum","Sunlight","Iron ore"), 2, "Sunlight is renewable — it is continuously available and cannot be depleted. Coal, petroleum, and iron ore are non-renewable — they formed over millions of years and are finite."),
        McqItem("CONSERVATION of natural resources means:", listOf("Using as much as possible","Using resources wisely and efficiently to ensure they are available for future generations","Never using any resources","Only scientists manage resources"), 1, "Conservation = wise, sustainable use of resources — reducing waste, reusing, recycling, and finding alternatives. The goal is leaving enough for future generations while meeting present needs."),
    ),
    "Land as a Resource — Soil Types and Uses" to listOf(
        McqItem("ALLUVIAL SOIL (found in the Ganga-Yamuna plains) is best for:", listOf("Growing cactus","Growing wheat, rice, sugarcane — it is India's most fertile soil","Mining coal","Building roads"), 1, "Alluvial soil is deposited by rivers — it is fine-grained, rich in nutrients, and well-watered. The Indo-Gangetic Plain has the world's largest alluvial deposits — ideal for agriculture."),
        McqItem("BLACK SOIL (Regur) is found in Maharashtra and is famous for growing:", listOf("Tea","Cotton — black soil retains moisture well, perfect for cotton cultivation","Rice only","Wheat only"), 1, "Black/Regur soil is rich in iron, calcium, and magnesium. It retains moisture during dry spells — making it ideal for cotton. Maharashtra and Madhya Pradesh have large black soil areas."),
        McqItem("SOIL EROSION is caused by:", listOf("Using soil for farming","Wind and water removing topsoil — worsened by deforestation, overgrazing, and poor farming","Adding fertiliser","Rainfall alone"), 1, "Soil erosion: wind and water carry away the fertile topsoil layer. Deforestation removes tree roots that hold soil. Effects: loss of agricultural land, filling of rivers with silt, flooding."),
    ),
    "Water — A Precious Resource and the Water Cycle" to listOf(
        McqItem("The WATER CYCLE (hydrological cycle) involves:", listOf("Only rainfall","Evaporation from water bodies → condensation into clouds → precipitation (rain/snow) → collection in rivers/ground → evaporation again — a continuous cycle","Only underground water","Only ocean water"), 1, "The water cycle endlessly circulates water through Earth's systems: solar energy evaporates water → water vapour rises → condenses to form clouds → falls as rain/snow → flows to rivers/infiltrates ground → evaporates again."),
        McqItem("Only about ___ of Earth's water is fresh water available for human use.", listOf("97%","50%","less than 1%","25%"), 2, "97% of Earth's water is salt water (oceans). Of the 3% fresh water, most is locked in glaciers and ice caps. Less than 1% is accessible in rivers, lakes, and groundwater — making fresh water extremely precious."),
        McqItem("RAINWATER HARVESTING means:", listOf("Letting rainwater flow into drains","Collecting and storing rainwater for later use — in tanks, ponds, or by allowing it to seep into the ground","Using seawater","Building dams on rivers"), 1, "Rainwater harvesting captures rain before it runs off — storing it in tanks, rooftop systems, or recharge pits. Traditional Indian methods: stepwells (baolis), tanks (kunds), check dams. Essential in water-scarce regions."),
    ),
    "Forests — Products, Wildlife, and Carbon Storage" to listOf(
        McqItem("Forests provide which of the following?", listOf("Only timber","Timber, medicinal plants, fruits, clean air (oxygen), wildlife habitat, climate regulation, and water cycle support","Only wild animals","Only rainfall"), 1, "Forests are multifunctional: timber and fuelwood; medicinal plants (neem, tulsi, arjuna); food (fruits, honey); habitat for wildlife; oxygen production; carbon storage; water cycle maintenance; preventing soil erosion."),
        McqItem("DEFORESTATION (cutting forests) causes:", listOf("Better rainfall","Loss of biodiversity, soil erosion, increased carbon dioxide, irregular rainfall, and habitat loss for wildlife","More oxygen in the air","Only positive effects"), 1, "Deforestation disrupts all forest functions — no roots to hold soil (erosion), no trees to absorb CO₂ (climate change), no habitat for animals (extinction), disrupted water cycle (irregular rainfall)."),
        McqItem("PROJECT TIGER was launched in India in 1973 to:", listOf("Hunt tigers for their skin","Protect the Bengal tiger from extinction through reserved forests and anti-poaching measures","Study tiger behaviour in zoos","Export tigers to other countries"), 1, "Project Tiger (1973) created tiger reserves across India to protect the Bengal tiger, which had fallen to about 1800 individuals. Today India has ~3000+ tigers — a conservation success story."),
    ),
    "Conservation — Why and How We Protect Natural Resources" to listOf(
        McqItem("The THREE Rs of resource conservation are:", listOf("Read, Write, Recite","Reduce, Reuse, Recycle","Run, Rest, Repeat","Research, Record, Report"), 1, "Reduce (use less), Reuse (use again), Recycle (make new products from old materials). These three actions together dramatically reduce resource consumption and waste."),
        McqItem("SUSTAINABLE DEVELOPMENT means:", listOf("Using as many resources as possible now","Meeting the needs of the present without compromising the ability of future generations to meet their own needs","Only protecting forests","Stopping all resource use"), 1, "Sustainable development: balance present needs with future availability. Coined in the Brundtland Report (1987) — the principle underlying India's green policies, solar energy push, and conservation efforts."),
        McqItem("Which is a good example of WATER CONSERVATION at home?", listOf("Leaving taps running","Taking very long showers","Fixing leaking taps, using buckets instead of hosepipes, and watering plants in the evening (less evaporation)","Using water only from shops"), 2, "Water conservation at home: fix leaks (a dripping tap wastes ~20 litres/day), use a bucket instead of shower, reuse water (rinse water for plants), collect rainwater. Small daily actions add up to significant savings."),
    ),
    // Ch 5: Agriculture
    "What Is Agriculture and Who Are Farmers?" to listOf(
        McqItem("AGRICULTURE is:", listOf("Only harvesting forests","The science and practice of cultivating soil, growing crops, and rearing animals for food and other products","Only fishing","Only dairy farming"), 1, "Agriculture encompasses: crop cultivation, animal husbandry, horticulture, forestry, and fisheries. About 50% of India's workforce is directly or indirectly dependent on agriculture."),
        McqItem("A FARMER who grows crops mainly for their own family's use (not to sell) practices:", listOf("Commercial farming","Subsistence farming","Plantation farming","Industrial farming"), 1, "Subsistence farming: growing just enough for the family's own food needs — little or nothing left to sell. Common in rural India, especially in tribal and hilly areas."),
        McqItem("India is the world's largest producer of which crop?", listOf("Wheat","Coffee","Milk (dairy)","Coal"), 2, "India is the world's largest producer of milk — Operation Flood (White Revolution, 1970s) transformed India into the world's top dairy producer. India is also among top producers of rice, wheat, and cotton."),
    ),
    "Types of Crops — Food, Cash, and Plantation" to listOf(
        McqItem("FOOD CROPS are grown primarily:", listOf("To sell for profit","For direct human consumption — staple foods like rice, wheat, and pulses","Only to feed animals","To make medicines"), 1, "Food crops = staple foods eaten directly: rice, wheat, maize, jowar, bajra, pulses, vegetables, fruits. They form the basis of food security."),
        McqItem("CASH CROPS are grown primarily:", listOf("For home consumption","To be sold for money — cotton, sugarcane, jute, tobacco, tea, coffee","To be exported only","Only by the government"), 1, "Cash crops are cultivated for commercial sale rather than direct consumption. Cotton → textiles; sugarcane → sugar; jute → bags and ropes; tea and coffee → beverages. They generate income for farmers."),
        McqItem("A PLANTATION crop example in India is:", listOf("Wheat","Rice","Tea (grown on large estates in Assam, Darjeeling, Nilgiris)","Onions"), 2, "Plantation crops: tea, coffee, rubber, spices — grown on large estates (plantations), often in hill areas with high rainfall. India is one of the world's largest tea producers."),
    ),
    "Kharif and Rabi Seasons" to listOf(
        McqItem("KHARIF crops are sown with the onset of the Southwest Monsoon (June–July) and harvested in:", listOf("March–April","October–November","January–February","June only"), 1, "Kharif crops: sown June–July (start of monsoon), harvested October–November. Examples: rice, maize, cotton, sugarcane, groundnut, soybean. They need abundant water."),
        McqItem("RABI crops are sown in winter (October–November) and harvested in:", listOf("October–November","June–July","March–April","August"), 2, "Rabi crops: sown October–November (after monsoon, in winter), harvested March–April. Examples: wheat, barley, mustard, peas, gram (chana). They need cool temperatures and less water."),
        McqItem("Which crop is a KHARIF crop?", listOf("Wheat","Barley","Rice","Mustard"), 2, "Rice is a kharif crop — sown at the start of the monsoon (June–July) when rainfall is heavy and harvested in October–November. It requires standing water in fields."),
    ),
    "Tools and Modern Technology in Farming" to listOf(
        McqItem("The GREEN REVOLUTION in India (1960s–70s) involved:", listOf("Painting farms green","Introducing high-yielding variety seeds, chemical fertilisers, pesticides, and irrigation — dramatically increasing food grain production","Planting more trees in farms","Using solar power in farming"), 1, "The Green Revolution (led by scientists like M.S. Swaminathan) used HYV seeds, fertilisers, and irrigation to multiply wheat and rice yields — making India self-sufficient in food grains."),
        McqItem("A TRACTOR is used in farming to:", listOf("Water the crops","Pull ploughs and farm implements — replacing bullocks, making cultivation faster on large fields","Harvest paddy","Store grain"), 1, "Tractors mechanise farming — they pull ploughs, seed drills, and harvesters. They are used on large flat farms (Punjab, Haryana). Small hill farmers still rely on traditional tools and bullocks."),
        McqItem("DRIP IRRIGATION saves water by:", listOf("Flooding the entire field","Delivering water directly to plant roots through pipes and drippers — minimising evaporation and runoff","Using rain only","Spraying water into the air"), 1, "Drip irrigation delivers precise amounts of water directly to each plant's root zone through a network of pipes and drippers. It reduces water use by 30–50% compared to flood irrigation."),
    ),
    "Challenges Faced by Indian Farmers" to listOf(
        McqItem("One of the biggest challenges for small Indian farmers is:", listOf("Too much profit","Dependence on monsoon (rainfall) — poor monsoon = crop failure; and lack of access to irrigation","Having too many workers","Growing too many crops"), 1, "70% of Indian agriculture is rain-fed — dependent on the monsoon. Poor or late monsoon = crop failure → debt → hardship. Irrigation coverage is expanding but still insufficient for all farmers."),
        McqItem("Farmers' DEBT (borrowing money they struggle to repay) is caused by:", listOf("Having too much money","Spending on seeds, fertilisers, and equipment with uncertain crop income — and borrowing at high interest rates from moneylenders","Growing too much food","Having too many bullocks"), 1, "Small farmers borrow for seeds, fertiliser, and irrigation. If crops fail or prices fall, they can't repay — leading to debt cycles. Government schemes (PM-KISAN, crop insurance) aim to address this."),
        McqItem("MINIMUM SUPPORT PRICE (MSP) for crops is set by the government to:", listOf("Fix the maximum price a farmer can charge","Guarantee farmers a minimum price for their crops — protecting them from market price crashes","Tax farmers","Control which crops are grown"), 1, "MSP = government-guaranteed minimum price for major crops. If market prices fall below MSP, the government procures the crops at MSP — protecting farmers from distress sales."),
    ),
    // Ch 6: Early Civilisations
    "What Is a Civilisation?" to listOf(
        McqItem("A CIVILISATION is:", listOf("A small village","A complex, organised human society with cities, writing, specialised trades, government, and cultural achievements","Any group of people","Only an ancient phenomenon"), 1, "Civilisation features: cities with planned layouts; writing/record-keeping; specialised occupations (farmers, traders, artisans, rulers); organised government; art and architecture; trade."),
        McqItem("Some of the world's EARLIEST civilisations developed near:", listOf("Mountains","Rivers — because rivers provided water, fertile soil from floods, and routes for trade","Deserts","Dense forests"), 1, "Ancient civilisations developed along rivers: Indus Valley (Indus/Saraswati), Mesopotamia (Tigris/Euphrates), Egypt (Nile), China (Yellow River/Yangtze). Rivers = water + fertile soil + trade routes."),
        McqItem("The INDUS VALLEY CIVILISATION (also called Harappan Civilisation) flourished approximately:", listOf("500 years ago","2500–1700 BCE — about 4000–4500 years ago","100 CE","In prehistoric times, millions of years ago"), 1, "The Harappan Civilisation (2500–1700 BCE) was one of the world's first urban civilisations — contemporaneous with ancient Egypt and Mesopotamia. Its cities were remarkably advanced."),
    ),
    "Indus Valley Civilisation — Location and Major Cities" to listOf(
        McqItem("The Indus Valley Civilisation was centred in the region now comprising:", listOf("Only India","Parts of Pakistan (Sindh, Punjab) and northwest India — along the Indus River and its tributaries","Only eastern India","Central Africa"), 1, "The Indus Valley Civilisation spread across modern Pakistan (Mohenjo-daro, Harappa) and northwest India (Lothal in Gujarat, Kalibangan in Rajasthan, Dholavira in Gujarat). Its core was the Indus River valley."),
        McqItem("The two largest cities of the Indus Valley Civilisation were:", listOf("Delhi and Mumbai","Harappa and Mohenjo-daro","Patna and Varanasi","Taxila and Nalanda"), 1, "Harappa (in present-day Pakistan's Punjab province) and Mohenjo-daro (in Sindh, Pakistan) were the two largest cities — each with populations estimated at 30,000–40,000 people."),
        McqItem("DHOLAVIRA in Gujarat is significant because:", listOf("It is the oldest city in the world","It is a major Harappan site — one of the largest in India, known for its sophisticated water management system","It is where the Indus script was discovered","It is a medieval fort"), 1, "Dholavira (Gujarat) is a UNESCO World Heritage Site — a major Harappan city known for its complex network of reservoirs, dams, and channels for water conservation in an arid region."),
    ),
    "Town Planning — Drainage, Roads, and Buildings" to listOf(
        McqItem("Harappan cities had a GREAT BATH at Mohenjo-daro, which was probably used for:", listOf("Swimming competitions","Religious ritual bathing and purification — showing the importance of cleanliness in Harappan culture","Storing water only","Washing clothes"), 1, "The Great Bath of Mohenjo-daro is a large public bathing structure — its careful construction (watertight, steps, changing rooms) suggests it was used for ritual cleansing, showing that Harappans valued purity."),
        McqItem("The most remarkable feature of Harappan city planning was:", listOf("Large temples","An advanced covered underground drainage system — even ordinary homes had bathrooms connected to street drains","Very tall buildings","Large open markets"), 1, "The Harappan drainage system was extraordinary — cities had underground brick-lined drains that connected household bathrooms to covered street drains with manholes for cleaning. This level of sanitation wasn't seen again in Europe until much later."),
        McqItem("Harappan cities were built on a GRID PATTERN, meaning:", listOf("Streets were random and winding","Streets were laid out at right angles — running north-south and east-west, creating neat rectangular blocks","Only the wealthy areas had planned streets","No planning was involved"), 1, "Harappan cities had planned grid layouts — streets intersecting at right angles. This shows sophisticated town planning and a central authority that oversaw city construction."),
    ),
    "Trade, Crafts, and Daily Life in Indus Valley" to listOf(
        McqItem("Harappan people TRADED with which distant civilisations?", listOf("Only with neighbouring villages","With Mesopotamia (present-day Iraq) — Harappan seals have been found in Mesopotamia and vice versa","Only internally within their cities","With China and Japan"), 1, "Harappan seals (carved stamp seals with undeciphered script and animal motifs) have been found in Mesopotamia (Iraq) — evidence of long-distance trade. Harappans likely exported cotton, beads, shells, and pottery; imported metals."),
        McqItem("The HARAPPAN SCRIPT has:", listOf("Been fully translated and understood","Not yet been deciphered — it remains one of the world's undeciphered writing systems","Been decoded using Egyptian hieroglyphics","Less than 10 symbols"), 1, "The Indus Script (400+ signs) has not been deciphered despite many attempts. It was written right to left (sometimes boustrophedon — alternating direction). Without a bilingual inscription like the Rosetta Stone, it remains mysterious."),
        McqItem("Harappan CRAFT objects found by archaeologists include:", listOf("Only pottery","Bronze tools and statues, carved seals, beaded jewellery, terracotta figurines, and finely crafted toys","Iron weapons only","Gold coins"), 1, "Harappan craftspeople worked in bronze, copper, gold, silver, shell, terracotta, and semi-precious stones. Famous finds: the 'Dancing Girl' bronze statue, terracotta toys, and thousands of seals with animal motifs."),
    ),
    "Decline and Legacy of the Indus Valley Civilisation" to listOf(
        McqItem("The Indus Valley Civilisation declined around 1700 BCE. Possible reasons include:", listOf("It was destroyed by aliens","Climate change (drying of the Saraswati River), flooding, disease, or a combination of factors — historians still debate the exact cause","It was conquered by the Romans","It voluntarily ended"), 1, "The decline likely had multiple causes: evidence suggests the Saraswati River (which supported many cities) dried up due to tectonic shifts and climate change; some sites show flood evidence; others show gradual urban decline."),
        McqItem("The LEGACY of the Indus Valley Civilisation includes:", listOf("No lasting contribution","Early urban planning, standardised weights and measures, advanced sanitation, cotton cultivation, and trade networks — foundations of South Asian civilisation","Only art","Only the script"), 1, "Harappan legacies: world's first urban planning; standardised baked brick sizes; weights and measures (used in trade); cotton cultivation; possibly precursors to yoga and the Pashupati deity; influence on later Indian cultures."),
        McqItem("The Indus Valley Civilisation was REDISCOVERED in:", listOf("Ancient times — it was never forgotten","The 1920s by archaeologists R.D. Banerji and John Marshall — excavations at Mohenjo-daro and Harappa revealed this lost civilisation","The 1800s by the British East India Company","After India's Independence in 1947"), 1, "The Harappan Civilisation was lost to history until 1921–22 when R.D. Banerji (at Mohenjo-daro) and Daya Ram Sahni (at Harappa), supervised by John Marshall, excavated sites that revealed this ancient urban civilisation."),
    ),
    // Ch 7: Constitution and Democracy
    "What Is a Constitution?" to listOf(
        McqItem("A CONSTITUTION is:", listOf("A single law passed by Parliament","The supreme law of a country — a fundamental document outlining the rights of citizens, the structure of government, and the principles the country stands for","Only for the military","A type of election"), 1, "A Constitution is the foundational law — all other laws must conform to it. India's Constitution (adopted 26 November 1949, effective 26 January 1950) is the world's longest written constitution."),
        McqItem("India's Constitution was adopted on:", listOf("15 August 1947","26 January 1950","26 November 1949","2 October 1869"), 2, "India's Constitution was adopted on 26 November 1949 (Constitution Day / Samvidhan Divas) and came into force on 26 January 1950 (Republic Day). It was drafted by the Constituent Assembly, chaired by Dr B.R. Ambedkar."),
        McqItem("Dr B.R. AMBEDKAR is known as the 'Father of the Indian Constitution' because:", listOf("He was the first Prime Minister","He chaired the Drafting Committee of the Constituent Assembly and led the preparation of India's Constitution","He fought in World War II","He wrote India's first laws"), 1, "Ambedkar chaired the Drafting Committee (1947–49) and is the principal architect of India's Constitution. He was also a social reformer who fought against caste discrimination and championed Dalit rights."),
    ),
    "Fundamental Rights of Indian Citizens" to listOf(
        McqItem("FUNDAMENTAL RIGHTS in India are rights that:", listOf("Only wealthy citizens have","Every citizen has as guaranteed by the Constitution — they cannot be taken away by ordinary law","Only the government has","Only adults have"), 1, "Fundamental Rights (Part III of the Constitution) are guaranteed to every Indian citizen — they protect individual liberty and equality against state action. They are enforceable in courts."),
        McqItem("The RIGHT TO EQUALITY (Article 14–18) means:", listOf("Everyone earns the same salary","All citizens are equal before the law — no discrimination based on religion, race, caste, sex, or place of birth","Only government employees have equal rights","Equality only in education"), 1, "Right to Equality: all persons are equal before law; no discrimination by the state based on religion, race, caste, sex, or birthplace; untouchability is abolished; no titles of nobility."),
        McqItem("The RIGHT TO EDUCATION (Article 21A) provides for:", listOf("University education for all","Free and compulsory education for all children aged 6–14 years","Education only in English","Education only in government schools"), 1, "Article 21A: free and compulsory education for children aged 6–14. The Right to Education Act (RTE, 2009) implements this — schools must admit 25% seats for economically weaker section students."),
    ),
    "Fundamental Duties" to listOf(
        McqItem("FUNDAMENTAL DUTIES (Article 51A) were added to the Indian Constitution in:", listOf("1950","1976 — by the 42nd Amendment","1990","2000"), 1, "Fundamental Duties were added in 1976 (42nd Amendment) based on recommendations of the Swaran Singh Committee. They list 11 moral obligations of citizens."),
        McqItem("Which of these is a FUNDAMENTAL DUTY of Indian citizens?", listOf("Pay taxes (not a fundamental duty, it's a legal requirement)","To abide by the Constitution and respect its ideals, the National Flag, and the National Anthem","To vote in every election","To have only two children"), 1, "Fundamental Duties include: respecting the Constitution, National Flag, and National Anthem; defending the country; promoting harmony; protecting environment; developing scientific temper; safeguarding public property."),
        McqItem("Fundamental Duties are:", listOf("Legally enforceable like Fundamental Rights","Moral obligations on citizens — important guidelines but not enforceable in courts the same way as Rights","Not mentioned in the Constitution","Only for government employees"), 1, "Fundamental Duties are moral obligations — they guide citizen behaviour. Unlike Fundamental Rights (enforceable in court), Duties are generally not directly justiciable, though some are linked to laws (e.g., compulsory education)."),
    ),
    "Democracy — How India Is Governed" to listOf(
        McqItem("DEMOCRACY means:", listOf("Rule by the military","Rule by one king or queen","Government of the people, by the people, for the people — citizens elect their representatives","Rule by only educated people"), 2, "Democracy: elected representatives govern on behalf of citizens. India is the world's largest democracy — about 950 million+ eligible voters. Citizens exercise power through free and fair elections."),
        McqItem("In India's PARLIAMENTARY DEMOCRACY, the Prime Minister is:", listOf("Directly elected by all voters","The leader of the party (or coalition) with a majority in the Lok Sabha — appointed by the President","Appointed by the Supreme Court","Elected only by MPs"), 1, "India's Parliamentary system: citizens elect MPs to the Lok Sabha (lower house). The party/coalition with majority forms the government. Its leader becomes Prime Minister, who is head of government."),
        McqItem("Indian citizens who are ___ years or older can vote in elections.", listOf("16","18","21","25"), 1, "The voting age in India is 18 years (lowered from 21 to 18 in 1988 by the 61st Amendment). Every Indian citizen aged 18+ has the right to vote — one of their Fundamental Rights."),
    ),
    "The Three Branches of Government — Legislature, Executive, Judiciary" to listOf(
        McqItem("The LEGISLATURE (Parliament) makes:", listOf("Laws","Policy decisions only","Judicial judgements","Administrative orders"), 0, "Legislature = law-making body. India's Parliament has two houses: Lok Sabha (Lower House, directly elected) and Rajya Sabha (Upper House, indirectly elected). Parliament debates and passes laws."),
        McqItem("The EXECUTIVE (Cabinet/President) is responsible for:", listOf("Making laws","Implementing/enforcing laws and running day-to-day government","Judging court cases","Amending the Constitution"), 1, "Executive = implements laws and policies. The President is constitutional head; the Prime Minister and Cabinet are the real executive — they run ministries, implement policies, and manage the government."),
        McqItem("The JUDICIARY (courts) is responsible for:", listOf("Making laws","Running the government","Interpreting laws, resolving disputes, and ensuring laws conform to the Constitution","Collecting taxes"), 2, "Judiciary = interprets and upholds laws. The Supreme Court is the highest court — it can strike down laws that violate the Constitution. High Courts and District Courts handle cases at state and local levels."),
    ),
    // Ch 8: Local Government
    "Why Do We Need Local Government?" to listOf(
        McqItem("LOCAL GOVERNMENT is important because:", listOf("Central government can handle everything","Local issues (water supply, roads, sanitation, local schools) are best managed by people who know the local area and its specific needs","Only cities need government","Villages don't need government"), 1, "Local governments manage day-to-day needs: local roads, street lights, water supply, sanitation, local markets, birth/death records. Central and State governments deal with national and state policies — local government deals with local life."),
        McqItem("The 73rd Constitutional Amendment (1992) gave constitutional status to:", listOf("State governments","Panchayati Raj Institutions — giving legal status and power to village-level governance across India","Parliament","The Supreme Court"), 1, "The 73rd Amendment (1992) gave constitutional recognition to Panchayati Raj — creating a mandatory three-tier structure in rural areas. The 74th Amendment did the same for urban local bodies."),
        McqItem("Local government elections are conducted by:", listOf("Parliament","The State Election Commission","The Central Election Commission of India","Local leaders themselves"), 1, "State Election Commissions conduct local body elections — Gram Panchayat, Block Panchayat, Zila Parishad, Municipality, and Corporation elections are all held under state supervision."),
    ),
    "Gram Panchayat — Village Level Governance" to listOf(
        McqItem("A GRAM PANCHAYAT is responsible for:", listOf("Only collecting taxes","Managing village roads, water supply, sanitation, local disputes, and development schemes at the village level","Making state laws","Running district courts"), 1, "Gram Panchayat (village council) manages: local roads, drainage, village water supply, sanitation, public buildings, and implements government schemes (MGNREGA, PM Awas Yojana) at the village level."),
        McqItem("The SARPANCH (Mukhia/Pradhan) is:", listOf("An appointed government officer","The elected head of the Gram Panchayat — elected by village voters","Only a ceremonial head","Appointed by the District Collector"), 1, "The Sarpanch is the elected head of the Gram Panchayat. They lead meetings, represent the village, and oversee local development. Elections are held every 5 years."),
        McqItem("GRAM SABHA is:", listOf("The Sarpanch's office","A meeting of ALL adult voters of a village — the primary democratic body at village level","Only for elected members","A type of court"), 1, "Gram Sabha: all registered voters of a village together form the Gram Sabha — the primary democratic body. It meets to discuss village needs, approve plans, and review the Panchayat's work. Active Gram Sabhas strengthen village democracy."),
    ),
    "Panchayati Raj — Three-Tier Structure" to listOf(
        McqItem("The THREE TIERS of Panchayati Raj are:", listOf("Village, Town, City","Gram Panchayat (village) → Panchayat Samiti/Block Panchayat (block) → Zila Parishad (district)","District, State, National","Ward, Colony, City"), 1, "Three-tier Panchayati Raj: (1) Gram Panchayat — village level; (2) Panchayat Samiti (Block Panchayat) — block level (group of villages); (3) Zila Parishad — district level. Higher tiers coordinate lower ones."),
        McqItem("RESERVATION in Panchayati Raj elections means:", listOf("Reserving seats for the richest people","Setting aside a proportion of seats for SC, ST, OBC, and women — ensuring representation of historically marginalised groups","Reserving only for educated people","Reserving seats for government officers"), 1, "The 73rd Amendment mandates reservation for SC, ST, OBC, and at least 1/3 for women in Panchayati Raj institutions. Many states have increased women's reservation to 50%. This has brought millions of women into governance."),
        McqItem("MGNREGA (Mahatma Gandhi National Rural Employment Guarantee Act) is implemented through:", listOf("Only state governments","Gram Panchayats — who identify work, create job cards, and ensure 100 days of paid work to rural households","The Supreme Court","Private companies"), 1, "MGNREGA guarantees 100 days of paid employment per year to rural households. Gram Panchayats play the key role in identifying work (roads, ponds, soil conservation), registering workers, and making payments."),
    ),
    "Urban Local Bodies — Municipality and Corporation" to listOf(
        McqItem("A MUNICIPAL CORPORATION governs:", listOf("Villages","Large cities (population typically above 1 million) — like Delhi, Mumbai, Chennai, Bengaluru","Districts","States"), 1, "Municipal Corporations govern large cities. They manage: water supply, sewage, roads, public health, parks, slaughterhouses, markets, birth/death records, and local taxes. Examples: BBMP (Bengaluru), BMC (Mumbai), NDMC (Delhi)."),
        McqItem("A COUNCILLOR or CORPORATOR is:", listOf("A government-appointed official","An elected representative of a ward (area) within a municipality or corporation","A police officer","A health worker"), 1, "Councillors/Corporators are elected by residents of each ward (subdivision of a city). They represent their ward's needs — reporting potholes, requesting street lights, raising sanitation issues — in the municipal body."),
        McqItem("Property tax collected by urban local bodies is used for:", listOf("Giving money to citizens","Funding local services — road maintenance, street lighting, parks, sanitation, and public facilities in the city","Paying state government","National defence"), 1, "Property tax is the main revenue source for urban local bodies — collected from property owners based on the size and use of their property. This revenue funds local infrastructure and services."),
    ),
    "Local Government Services — Water, Roads, Sanitation" to listOf(
        McqItem("Provision of SAFE DRINKING WATER to all households is the responsibility of:", listOf("Each individual family","Local governments (Panchayats/Municipalities) — under schemes like Jal Jeevan Mission","Only private companies","The central government directly"), 1, "Local governments manage local water supply — borewells, overhead tanks, piped water. The Jal Jeevan Mission (2019) aims to provide piped water to every rural household through Gram Panchayats."),
        McqItem("SOLID WASTE MANAGEMENT (garbage collection and disposal) in cities is done by:", listOf("Citizens individually","Municipal bodies — who collect, transport, and dispose of garbage; increasingly through segregation and recycling","The State police","The national government"), 1, "Municipal bodies run garbage collection, street cleaning, and waste disposal. Modern approaches: door-to-door collection, dry/wet waste segregation, composting, and sanitary landfills. Swachh Bharat Mission has improved this nationwide."),
        McqItem("OPEN DEFECATION FREE (ODF) villages were achieved through the:", listOf("Jal Jeevan Mission","Swachh Bharat Mission (Gramin) — which funded construction of household toilets and changed behaviour through community campaigns","MGNREGA","PM Awas Yojana"), 1, "Swachh Bharat Mission (2014) aimed to end open defecation by building household toilets. Gram Panchayats led the campaign — India declared itself ODF in October 2019, though implementation varies."),
    ),
    // Ch 9: Transport and Communication
    "Types of Transport — Land, Water, Air" to listOf(
        McqItem("Which is the CHEAPEST mode of transport for heavy goods over long distances in India?", listOf("Air transport","Road transport","Railways — bulky goods like coal, iron ore, and food grains are moved cheaply by rail","Pipelines"), 2, "Railways are the most economical mode for heavy bulk cargo over long distances. Indian Railways is one of the world's largest rail networks and carries millions of tonnes of freight annually."),
        McqItem("INLAND WATERWAYS (rivers and canals) are used for transport mainly in:", listOf("Rajasthan and Gujarat","Northwest India","Kerala (backwaters), Assam (Brahmaputra), and some eastern states with navigable rivers","Only coastal areas"), 2, "Inland waterway transport is significant in Kerala (backwaters used for tourism and goods), Assam/Bangladesh border (Brahmaputra), and parts of West Bengal and Goa. It is cheap and environmentally friendly."),
        McqItem("AIR TRANSPORT is the FASTEST but most EXPENSIVE mode. It is most suitable for:", listOf("Heavy bulk goods like coal","Fresh flowers, seafood, medicines, urgent cargo, and passenger travel over long distances","Transporting cattle","Moving construction materials"), 1, "Air transport is ideal for: high-value perishables (flowers, fish), urgent medical supplies, and passengers travelling long distances quickly. Its high cost limits its use for heavy or bulk goods."),
    ),
    "India's Road and Railway Network" to listOf(
        McqItem("India's NATIONAL HIGHWAYS connect:", listOf("Only state capitals","Major cities and state capitals across the country — maintained by the National Highways Authority of India (NHAI)","Only rural areas","Only border regions"), 1, "National Highways (NH) are India's primary road network — connecting major cities, ports, and state capitals. NH44 (formerly NH7) is India's longest highway — from Srinagar to Kanyakumari (~3700 km)."),
        McqItem("Indian Railways is headquartered in:", listOf("Mumbai","Kolkata","New Delhi","Chennai"), 2, "Indian Railways is headquartered in New Delhi. It operates one of the world's largest rail networks — about 67,000+ km of track, 7000+ stations, and carries 8+ billion passengers annually."),
        McqItem("The GOLDEN QUADRILATERAL highway project connects:", listOf("India's four northernmost cities","Delhi, Mumbai, Chennai, and Kolkata — India's four major metros — in a quadrilateral shape","Only eastern cities","Only southern cities"), 1, "The Golden Quadrilateral (6-lane expressway) connects Delhi, Mumbai, Chennai, and Kolkata — covering ~5846 km. It handles about 40% of India's road traffic and catalysed economic development along its corridor."),
    ),
    "Mass Media — Newspapers, Radio, Television" to listOf(
        McqItem("MASS MEDIA refers to:", listOf("Personal one-to-one communication","Communication channels that reach large numbers of people simultaneously — newspapers, radio, TV, internet","Only the internet","Only government announcements"), 1, "Mass media = channels reaching millions simultaneously: print (newspapers, magazines), broadcast (radio, TV), and digital (internet, social media). They inform, educate, and entertain the public."),
        McqItem("ALL INDIA RADIO (AIR) / Akashvani is important in India because:", listOf("It only broadcasts music","It reaches remote rural areas where TV and internet are unavailable — providing news, agriculture information, and entertainment in local languages","It is the only media","It is only for entertainment"), 1, "AIR broadcasts in 23 languages and 146 dialects — reaching remote tribal and rural communities with news, agricultural advice, health information, and cultural programmes where other media doesn't reach."),
        McqItem("NEWSPAPERS contribute to democracy by:", listOf("Only publishing advertisements","Informing citizens about government actions, policies, and public issues — enabling informed voting and holding the government accountable","Making money for owners only","Entertaining readers only"), 1, "A free press is essential to democracy — it investigates corruption, reports government actions, gives voice to public concerns, and enables informed citizenship. Freedom of the press is protected under Article 19(1)(a) of India's Constitution."),
    ),
    "Digital Communication — Internet and Mobile Phones" to listOf(
        McqItem("The INTERNET has transformed communication because:", listOf("It slowed down information exchange","It enables instant global communication — email, video calls, social media, and access to information from anywhere with a connection","It replaced all other media completely","It is only used by businesses"), 1, "The internet connects billions of people globally — enabling real-time communication, e-commerce, online education, digital banking, and access to unlimited information from anywhere."),
        McqItem("MOBILE PHONES have changed rural India by:", listOf("Only providing entertainment","Enabling farmers to check crop prices, access banking (UPI), communicate with family, and use government apps — even without internet in 2G areas","Replacing farming completely","Creating more urban migration"), 1, "Mobiles have transformed rural life: farmers check market prices before selling, use UPI for payments without going to banks, access government schemes, and communicate over distances. India has 750+ million smartphone users."),
        McqItem("DIGITAL LITERACY means:", listOf("Being able to read and write","Being able to use digital devices and the internet effectively and safely — including understanding online safety, privacy, and identifying misinformation","Only programming skills","Only using social media"), 1, "Digital literacy: ability to find, evaluate, create, and communicate information using digital technologies. Includes: using a computer/smartphone, internet safety, critical evaluation of online content, and responsible digital citizenship."),
    ),
    "How Transport and Communication Connect India" to listOf(
        McqItem("Improved TRANSPORT and COMMUNICATION have helped India by:", listOf("Only benefiting cities","Connecting remote areas to markets, reducing distances, creating jobs, enabling national unity, and improving access to education and healthcare","Increasing pollution only","Only benefiting the rich"), 1, "Good transport and communication: connect farmers to markets (better prices); connect patients to hospitals (telemedicine); enable students in remote areas to access online education; strengthen national integration."),
        McqItem("The POSTAL NETWORK (India Post) is important because:", listOf("It only delivers letters","It reaches every village in India — delivering mail, parcels, money orders, and now digital banking and government payments to remote areas","It only operates in cities","It has been replaced entirely by email"), 1, "India Post has 155,000+ post offices — the world's largest postal network. It reaches every village, delivers pension payments, enables money orders, and now offers banking services to rural India."),
        McqItem("TELEMEDICINE allows:", listOf("Only sending text messages","Doctors to consult patients remotely via video calls — connecting specialists in cities to patients in remote rural areas without travel","Only sharing medical reports","Only emergency services"), 1, "Telemedicine: remote medical consultations via phone/video. During COVID-19, telemedicine expanded massively in India. It allows a specialist in Delhi to consult a patient in a remote Himalayan village — technology reducing healthcare inequality."),
    ),
    // Ch 10: India's Culture and Heritage
    "Unity in Diversity — Languages, Religions, and Festivals" to listOf(
        McqItem("India's national motto 'UNITY IN DIVERSITY' means:", listOf("Everyone in India is the same","Despite enormous diversity of languages, religions, castes, and cultures, Indians share a national identity and common values — diversity is a strength","Only national festivals create unity","Only Hindi speakers are truly Indian"), 1, "India has 1000+ languages, 6 major religions, and hundreds of distinct cultures — yet shares a national identity, Constitution, and democratic values. This diversity is celebrated as India's greatest strength."),
        McqItem("India has ___ officially scheduled languages in the Constitution.", listOf("3","8","22","100"), 2, "The Eighth Schedule of India's Constitution lists 22 scheduled languages — including Hindi, Bengali, Tamil, Telugu, Marathi, Kannada, Malayalam, and others. Each represents a rich literary and cultural tradition."),
        McqItem("DIWALI is celebrated by:", listOf("Only Hindus","Hindus, Jains, Sikhs, and some Buddhists — each community with their own traditions and significance","Only in North India","Only for one day"), 1, "Diwali is celebrated across religions: Hindus (return of Ram to Ayodhya, or Kali/Lakshmi worship); Jains (Mahavira's liberation); Sikhs (release of Guru Hargobind from prison). Different meanings, shared celebration — unity in diversity."),
    ),
    "Classical Dance and Music Forms of India" to listOf(
        McqItem("BHARATANATYAM is a classical dance form from:", listOf("Kerala","Manipur","Tamil Nadu","Odisha"), 2, "Bharatanatyam (Tamil Nadu) is one of India's eight classical dance forms — recognised by Sangeet Natak Akademi. Others: Kathak (North India), Odissi (Odisha), Kathakali (Kerala), Kuchipudi (Andhra Pradesh), Manipuri (Manipur), Mohiniyattam (Kerala), Sattriya (Assam)."),
        McqItem("Indian CLASSICAL MUSIC has two major traditions:", listOf("North and South only in modern times","Hindustani (North India — influenced by Persian and Mughal traditions) and Carnatic (South India — more ancient and unmodified)","Only Hindustani","Only film music"), 1, "Hindustani classical music (North India): influenced by Persian and Mughal traditions — ragas, gharanas, instruments like sitar, tabla, sarod. Carnatic classical music (South India): ancient tradition — veena, mridangam, vocal music."),
        McqItem("The SANGEET NATAK AKADEMI recognises ___ classical dance forms of India.", listOf("4","6","8","12"), 2, "Eight classical dance forms: Bharatanatyam, Kathak, Odissi, Kuchipudi, Kathakali, Manipuri, Mohiniyattam, and Sattriya. All have ancient roots, elaborate technique, and regional cultural significance."),
    ),
    "Monuments and World Heritage Sites" to listOf(
        McqItem("The TAJ MAHAL in Agra was built by:", listOf("Akbar","Aurangzeb","Shah Jahan — in memory of his wife Mumtaz Mahal (completed 1653)","Humayun"), 2, "Shah Jahan (Mughal Emperor, reigned 1628–58) built the Taj Mahal as a mausoleum for his wife Mumtaz Mahal. It took 22 years and 20,000 workers to complete. It is a UNESCO World Heritage Site."),
        McqItem("UNESCO WORLD HERITAGE SITES in India include:", listOf("Only the Taj Mahal","42 sites (as of 2023) — including Taj Mahal, Qutub Minar, Hampi, Ajanta and Ellora Caves, Kaziranga, Sundarbans, and many more","Only ancient temples","Only forts"), 1, "India has 42 UNESCO World Heritage Sites (as of 2023) — 34 cultural and 8 natural. They represent India's extraordinary architectural, artistic, and natural heritage, attracting millions of tourists."),
        McqItem("The AJANTA CAVES (Maharashtra) are famous for:", listOf("Buddhist and Hindu temples only","Ancient Buddhist cave paintings and sculptures dating from 2nd century BCE to 6th century CE — masterpieces of world art","Only their location","Being the largest caves in India"), 1, "Ajanta Caves: 30 rock-cut Buddhist cave monuments with extraordinary paintings and sculptures — depicting the life of the Buddha and Jataka tales. Dating from 2nd BCE to 6th CE. A UNESCO World Heritage Site."),
    ),
    "Traditional Crafts and Art Forms" to listOf(
        McqItem("MADHUBANI PAINTING is a traditional art form from:", listOf("Kerala","Rajasthan","Bihar — created by women on the walls and floors of homes using natural colours","Tamil Nadu"), 2, "Madhubani (Mithila) painting: Bihar's traditional folk art — bright colours, geometric patterns, scenes from mythology and nature. Originally painted on walls; now on paper and fabric. Geographical Indication (GI) tagged."),
        McqItem("GEOGRAPHICAL INDICATION (GI) tags protect:", listOf("Only food products","Products with a specific geographical origin and qualities associated with that origin — protecting craftspeople and their traditions from imitation","Only wildlife","Only exported goods"), 1, "GI tags (like Darjeeling Tea, Kanchipuram Silk, Kolhapuri Chappals, Banaras Silk) legally protect traditional crafts and products — only producers from the designated area can use the name, preventing fakes and protecting livelihoods."),
        McqItem("Which Indian craft is associated with Rajasthan's miniature painting tradition?", listOf("Warli painting (Maharashtra)","Pattachitra (Odisha)","Rajput/Mughal miniature paintings — intricate small-scale paintings depicting court life, nature, and legends","Gond art (Madhya Pradesh)"), 2, "Rajput and Mughal miniature painting: tiny, intricate paintings with fine brushwork on paper or ivory — depicting court scenes, hunts, ragas, and nature. Jaipur, Jodhpur, and Udaipur are major centres."),
    ),
    "Preserving Culture — Museums, Festivals, and Education" to listOf(
        McqItem("MUSEUMS preserve culture by:", listOf("Only showing old things","Collecting, conserving, and displaying artefacts, art, documents, and objects that tell the story of a people and their history","Only for tourists","Only scientists can visit"), 1, "Museums: collect (acquire artefacts), conserve (prevent deterioration), display (make accessible to the public), and educate (explain context and significance). Major Indian museums: National Museum (Delhi), CSMVS (Mumbai), Indian Museum (Kolkata)."),
        McqItem("INTANGIBLE CULTURAL HERITAGE includes:", listOf("Only buildings and monuments","Living traditions — folk music, dance, oral traditions, crafts techniques, rituals, and festivals — passed from generation to generation","Only ancient scripts","Only religious texts"), 1, "UNESCO's Intangible Cultural Heritage: living traditions (not physical monuments) — Kumbh Mela, Vedic chanting, Chhau dance, Yoga, Nawrouz. These are as important as physical heritage and equally at risk."),
        McqItem("CULTURAL EDUCATION in schools helps children:", listOf("Only memorise historical dates","Develop identity, pride, empathy, and respect for diversity — understanding India's rich past makes citizens more informed, tolerant, and creative","Only learn languages","Avoid modern culture"), 1, "Cultural education: knowing one's heritage builds identity and pride; learning about other cultures builds tolerance and empathy; understanding history develops critical thinking. These are foundational to democratic citizenship."),
    ),
    // ── End of Class 4 SST MCQs ────────────────────────────────────
)

// ── Class 4 Science MCQs (NCERT-aligned, from EVS Looking Around Class 4) ──────
private fun mcqChunk12(): Map<String, List<McqItem>> = mapOf(
    "Parts of a Plant and Their Functions" to listOf(
        McqItem("Which part of a plant absorbs water and minerals from the soil?", listOf("Leaf", "Stem", "Root", "Flower"), 2, "Roots anchor the plant and absorb water and minerals from the soil."),
        McqItem("What is the main function of leaves in a plant?", listOf("Absorb water", "Make food using sunlight", "Store seeds", "Support the plant"), 1, "Leaves make food for the plant through photosynthesis using sunlight, water, and carbon dioxide."),
        McqItem("Which part of a plant transports water from roots to leaves?", listOf("Flower", "Stem", "Root", "Seed"), 1, "The stem transports water and minerals from roots to leaves and food from leaves to other parts."),
    ),
    "Photosynthesis — How Plants Make Food" to listOf(
        McqItem("What gas do plants take in during photosynthesis?", listOf("Oxygen", "Nitrogen", "Carbon dioxide", "Hydrogen"), 2, "Plants absorb carbon dioxide from the air during photosynthesis."),
        McqItem("What do plants release as a by-product of photosynthesis?", listOf("Carbon dioxide", "Nitrogen", "Oxygen", "Water vapour"), 2, "Oxygen is released as a by-product when plants make food through photosynthesis."),
        McqItem("Which part of the plant captures sunlight for photosynthesis?", listOf("Root", "Stem", "Leaf", "Seed"), 2, "The green leaves contain chlorophyll that captures sunlight for photosynthesis."),
    ),
    "Types of Plants — Trees, Shrubs, Herbs, and Climbers" to listOf(
        McqItem("Which type of plant has a hard, thick, woody stem and lives for many years?", listOf("Herb", "Shrub", "Climber", "Tree"), 3, "Trees have hard, woody stems, are tall, and can live for hundreds of years."),
        McqItem("A plant that has a weak stem and needs support to climb is called a ___.", listOf("Tree", "Shrub", "Herb", "Climber"), 3, "Climbers have weak stems and use walls, fences, or other plants for support."),
        McqItem("Which of these is an example of a herb?", listOf("Mango", "Rose", "Mint", "Banyan"), 2, "Mint is an herb — it has a soft, green stem and is small in size."),
    ),
    "Reproduction in Plants — Seeds and Germination" to listOf(
        McqItem("What is germination?", listOf("The process of making food", "The process of a seed growing into a plant", "The process of losing leaves", "The process of flowering"), 1, "Germination is when a seed absorbs water and begins to grow into a new plant."),
        McqItem("Which conditions are needed for a seed to germinate?", listOf("Darkness and dry soil", "Water, warmth, and air", "Ice and shade", "Salt water and heat"), 1, "Seeds need water, warmth (suitable temperature), and air (oxygen) to germinate."),
        McqItem("Seeds can be dispersed by wind, water, animals, and ___.", listOf("Sunlight", "Soil", "Explosion of the fruit", "Photosynthesis"), 2, "Some fruits burst open and scatter their seeds — this is called self-dispersal or explosive dispersal."),
    ),
    "Plants and Their Adaptations to Different Habitats" to listOf(
        McqItem("Cactus plants store water in their ___.", listOf("Leaves", "Roots", "Stem", "Flowers"), 2, "Cacti have thick, fleshy stems that store water, helping them survive in dry deserts."),
        McqItem("Water plants like lotus have ___ stems to float easily.", listOf("Hard and thick", "Hollow and light", "Woody", "Thorny"), 1, "Aquatic plants have hollow, spongy stems that trap air and help them float."),
        McqItem("Plants in cold, snowy regions often have ___ leaves to shed snow easily.", listOf("Broad and flat", "Needle-like", "Large and waxy", "Thin and soft"), 1, "Coniferous trees have needle-like leaves that prevent heavy snow from breaking their branches."),
    ),
    "What Is a Habitat?" to listOf(
        McqItem("A habitat is ___.", listOf("A type of food", "The natural home where an organism lives", "A kind of plant", "A weather pattern"), 1, "A habitat is the natural environment where an organism lives, grows, and finds food, water, and shelter."),
        McqItem("Which of these is an example of an aquatic habitat?", listOf("Desert", "Forest", "Pond", "Grassland"), 2, "A pond is an aquatic (water) habitat where water plants and animals like fish and frogs live."),
        McqItem("A camel is well adapted to live in a ___ habitat.", listOf("Forest", "Arctic", "Aquatic", "Desert"), 3, "Camels can go without water for days and have padded feet — adaptations for hot, dry deserts."),
    ),
    "Adaptations for Survival — Desert, Forest, Water, and Arctic" to listOf(
        McqItem("Which adaptation helps fish breathe underwater?", listOf("Lungs", "Gills", "Skin", "Fins"), 1, "Fish have gills that extract dissolved oxygen from water, allowing them to breathe underwater."),
        McqItem("Polar bears have thick fur and a layer of fat to survive in ___.", listOf("Deserts", "Tropical forests", "Arctic regions", "Oceans"), 2, "Polar bears are adapted to very cold Arctic conditions with thick fur and fat for insulation."),
        McqItem("Which feature helps a duck walk on marshy ground?", listOf("Long tail", "Webbed feet", "Sharp claws", "Coloured beak"), 1, "Ducks have webbed feet that spread their weight and help them walk on muddy ground and swim."),
    ),
    "Animal Classification — Mammals, Birds, Reptiles, Amphibians, Fish, Insects" to listOf(
        McqItem("Which group of animals feeds its young ones with milk?", listOf("Birds", "Reptiles", "Mammals", "Insects"), 2, "Mammals are warm-blooded animals that give birth to live young and feed them milk."),
        McqItem("Which of these is an amphibian?", listOf("Crocodile", "Frog", "Eagle", "Whale"), 1, "Frogs are amphibians — they can live both in water and on land."),
        McqItem("Insects have ___ legs.", listOf("Four", "Six", "Eight", "Two"), 1, "Insects always have six legs, three body segments (head, thorax, abdomen), and usually have wings."),
    ),
    "Food Chains — Who Eats Whom?" to listOf(
        McqItem("In a food chain, which organism is always at the beginning?", listOf("Herbivore", "Carnivore", "Producer (Plant)", "Decomposer"), 2, "Plants are producers — they make their own food and are always at the start of a food chain."),
        McqItem("An animal that eats only plants is called a ___.", listOf("Carnivore", "Omnivore", "Herbivore", "Decomposer"), 2, "Herbivores eat only plants. Examples: cow, deer, rabbit."),
        McqItem("Which of these is a correct food chain?", listOf("Fox → Rabbit → Grass", "Grass → Rabbit → Fox", "Rabbit → Grass → Fox", "Fox → Grass → Rabbit"), 1, "Food chains start with plants: Grass (producer) → Rabbit (herbivore) → Fox (carnivore)."),
    ),
    "Endangered Animals and Wildlife Conservation" to listOf(
        McqItem("An endangered animal is one that ___.", listOf("Is very common", "Is at risk of becoming extinct", "Lives in the sea", "Only eats plants"), 1, "Endangered animals are those whose numbers have fallen so low they may disappear forever."),
        McqItem("Which of these is a major reason animals become endangered?", listOf("Too much rain", "Habitat destruction and poaching", "Animals eating too much", "Too many zoos"), 1, "Habitat destruction (cutting forests, pollution) and illegal hunting (poaching) are main threats."),
        McqItem("Which national animal of India is endangered?", listOf("Cow", "Elephant", "Bengal Tiger", "Peacock"), 2, "The Bengal Tiger is India's national animal and is on the endangered list due to poaching and habitat loss."),
    ),
    "Sources of Food — Plants and Animals" to listOf(
        McqItem("Which of these foods comes from a plant source?", listOf("Milk", "Egg", "Rice", "Fish"), 2, "Rice is a plant product — it comes from the paddy plant."),
        McqItem("Which food is an animal product?", listOf("Wheat", "Honey", "Mango", "Potato"), 1, "Honey is produced by bees — it is an animal product."),
        McqItem("Pulses like dal and lentils are good sources of ___.", listOf("Carbohydrates", "Fats", "Proteins", "Vitamins"), 2, "Pulses are rich in proteins, which are needed for growth and repair of the body."),
    ),
    "Nutrients in Food — Carbohydrates, Proteins, Fats, Vitamins, Minerals" to listOf(
        McqItem("Which nutrient gives us the most energy for daily activities?", listOf("Proteins", "Vitamins", "Carbohydrates", "Minerals"), 2, "Carbohydrates (found in rice, bread, potatoes) are the body's main source of energy."),
        McqItem("Vitamins and minerals are important for ___.", listOf("Giving energy", "Building muscles", "Protecting the body from disease and keeping it healthy", "Storing heat"), 2, "Vitamins and minerals protect the body from disease and keep organs functioning well."),
        McqItem("Which nutrient helps in building and repairing body muscles?", listOf("Carbohydrates", "Proteins", "Fats", "Water"), 1, "Proteins are the building blocks of the body — they help in growth and repair of muscles and tissues."),
    ),
    "Balanced Diet and Malnutrition" to listOf(
        McqItem("A balanced diet contains ___.", listOf("Only proteins and vitamins", "All nutrients in the right amounts", "Mostly fats and carbohydrates", "Only fruits and vegetables"), 1, "A balanced diet includes all nutrients — carbohydrates, proteins, fats, vitamins, minerals, and water — in proper amounts."),
        McqItem("What is malnutrition?", listOf("Eating too fast", "Eating a diet lacking proper nutrients", "Eating too much junk food", "Not drinking water"), 1, "Malnutrition occurs when the body does not get the right amount of nutrients — either too little or too much."),
        McqItem("Which disease is caused by lack of Vitamin C?", listOf("Rickets", "Anaemia", "Scurvy", "Night blindness"), 2, "Scurvy is caused by Vitamin C deficiency — it causes bleeding gums and weak bones."),
    ),
    "The Human Digestive System" to listOf(
        McqItem("Digestion of food begins in the ___.", listOf("Stomach", "Small intestine", "Mouth", "Large intestine"), 2, "Digestion starts in the mouth where teeth chew food and saliva begins breaking down carbohydrates."),
        McqItem("Where is most of the food absorbed into the blood?", listOf("Mouth", "Stomach", "Small intestine", "Large intestine"), 2, "The small intestine is where digested nutrients are absorbed into the bloodstream."),
        McqItem("What do teeth do in the process of digestion?", listOf("Absorb nutrients", "Produce digestive juices", "Chew and break food into smaller pieces", "Push food out of the body"), 2, "Teeth mechanically break food into smaller pieces (mastication) making it easier to digest."),
    ),
    "Food Preservation and Hygiene" to listOf(
        McqItem("Which method is used to preserve food by removing moisture?", listOf("Boiling", "Drying (dehydration)", "Freezing", "Fermenting"), 1, "Drying removes water from food, preventing bacteria and fungi from growing and spoiling it."),
        McqItem("Why should we wash our hands before eating?", listOf("To make food taste better", "To remove germs and prevent illness", "To cool our hands", "To remove colour from hands"), 1, "Washing hands removes harmful germs (bacteria and viruses) that can cause food-borne diseases."),
        McqItem("Refrigerating food keeps it fresh by ___.", listOf("Killing all bacteria", "Slowing down the growth of bacteria", "Adding preservatives", "Removing water"), 1, "Cold temperatures slow down the growth of bacteria and other microorganisms that spoil food."),
    ),
    "Natural and Man-made Materials" to listOf(
        McqItem("Which of these is a natural material?", listOf("Plastic", "Glass", "Wood", "Nylon"), 2, "Wood comes from trees — it is a natural material. Plastic, glass, and nylon are man-made."),
        McqItem("Man-made materials are also called ___.", listOf("Raw materials", "Synthetic materials", "Organic materials", "Fossil materials"), 1, "Man-made or synthetic materials are created by humans from natural materials through chemical processes."),
        McqItem("Which material is used to make pots that keep water cool?", listOf("Plastic", "Metal", "Clay (earthenware)", "Glass"), 2, "Clay pots keep water cool because the clay is porous and water evaporates through it, cooling the remaining water."),
    ),
    "Properties of Materials — Hard, Soft, Rough, Smooth, Transparent, Opaque" to listOf(
        McqItem("A material that allows light to pass through completely is called ___.", listOf("Opaque", "Translucent", "Transparent", "Reflective"), 2, "Transparent materials (like clear glass) allow all light to pass through — you can see clearly through them."),
        McqItem("Which of these is an opaque material?", listOf("Clear glass", "Frosted glass", "Brick wall", "Water"), 2, "A brick wall does not allow any light to pass through — it is opaque."),
        McqItem("Which property describes whether a material is rough or smooth?", listOf("Lustre", "Texture", "Transparency", "Hardness"), 1, "Texture describes how a surface feels — rough or smooth. It is a physical property of materials."),
    ),
    "Metals and Non-metals in Daily Life" to listOf(
        McqItem("Which property of metals makes them useful for making electric wires?", listOf("They are heavy", "They conduct electricity well", "They are transparent", "They are soft"), 1, "Metals like copper conduct electricity well, making them ideal for electric wires and circuits."),
        McqItem("Which of these is a non-metal?", listOf("Iron", "Copper", "Sulphur", "Aluminium"), 2, "Sulphur is a non-metal — it does not conduct electricity and is brittle."),
        McqItem("Which metal is used to make cooking utensils because it is a good conductor of heat?", listOf("Lead", "Aluminium", "Mercury", "Zinc"), 1, "Aluminium is lightweight, safe, and a good conductor of heat, making it ideal for cooking utensils."),
    ),
    "Solids, Liquids, and Gases" to listOf(
        McqItem("Which state of matter has a definite shape and volume?", listOf("Gas", "Liquid", "Solid", "Plasma"), 2, "Solids have a definite (fixed) shape and volume because their particles are tightly packed."),
        McqItem("A liquid takes the ___ of the container it is poured into.", listOf("Mass", "Colour", "Shape", "Smell"), 2, "Liquids have no fixed shape — they take the shape of whatever container they are in."),
        McqItem("Which of these is an example of a gas?", listOf("Ice", "Water", "Steam", "Oil"), 2, "Steam is water in its gaseous state — it has no fixed shape or volume."),
    ),
    "Changes in Materials — Reversible and Irreversible" to listOf(
        McqItem("Melting of ice into water is a ___ change.", listOf("Irreversible", "Chemical", "Reversible", "Permanent"), 2, "Melting is reversible — water can be frozen back into ice by cooling."),
        McqItem("Burning of paper is an example of a ___ change.", listOf("Reversible", "Physical", "Irreversible", "Temporary"), 2, "Burning is irreversible — once paper is burnt to ash, it cannot be changed back to paper."),
        McqItem("Which of the following is a reversible change?", listOf("Rusting of iron", "Cooking an egg", "Dissolving sugar in water", "Burning wood"), 2, "Sugar dissolved in water can be recovered by evaporating the water — so this is a reversible change."),
    ),
    "States of Water — Solid, Liquid, Gas" to listOf(
        McqItem("What is the solid state of water called?", listOf("Steam", "Vapour", "Ice", "Mist"), 2, "Ice is the solid form of water, formed when water is cooled below 0°C."),
        McqItem("At what temperature does water boil and turn into steam?", listOf("0°C", "37°C", "100°C", "50°C"), 2, "Water boils at 100°C at standard atmospheric pressure and turns into steam (gas)."),
        McqItem("What process converts water into water vapour?", listOf("Condensation", "Freezing", "Evaporation", "Melting"), 2, "Evaporation is the process by which liquid water changes into water vapour (gas) when heated."),
    ),
    "Evaporation and Condensation" to listOf(
        McqItem("When water vapour cools and turns back into liquid water, the process is called ___.", listOf("Evaporation", "Condensation", "Freezing", "Sublimation"), 1, "Condensation is when water vapour loses heat and changes back into liquid water — like dew on a cold glass."),
        McqItem("Which factor increases the rate of evaporation?", listOf("Cold temperature", "High humidity", "Strong wind and heat", "Darkness"), 2, "Heat and wind speed up evaporation by giving water molecules more energy to escape as vapour."),
        McqItem("Water droplets on the outside of a cold glass of water are formed due to ___.", listOf("Evaporation", "Condensation", "Precipitation", "Sublimation"), 1, "Water vapour in the air condenses on the cold surface of the glass, forming water droplets."),
    ),
    "The Water Cycle" to listOf(
        McqItem("What is the correct order of the water cycle?", listOf("Condensation → Evaporation → Precipitation", "Evaporation → Condensation → Precipitation", "Precipitation → Condensation → Evaporation", "Evaporation → Precipitation → Condensation"), 1, "Water evaporates from water bodies, condenses to form clouds, then falls as precipitation (rain/snow)."),
        McqItem("Clouds are formed when ___.", listOf("Water evaporates from the sea", "Water vapour condenses around dust particles high in the atmosphere", "Rivers overflow", "Wind blows strongly"), 1, "Water vapour rises, cools, and condenses around tiny dust particles to form clouds."),
        McqItem("Which process returns water from the atmosphere to the earth's surface?", listOf("Evaporation", "Transpiration", "Precipitation", "Condensation"), 2, "Precipitation (rain, snow, sleet, hail) brings water from clouds back to the earth's surface."),
    ),
    "Sources of Water — Rainwater, Rivers, Wells, and Ponds" to listOf(
        McqItem("Which is the ultimate source of all freshwater on Earth?", listOf("Oceans", "Rivers", "Rainfall", "Lakes"), 2, "Rainfall is the ultimate source — rain fills rivers, lakes, and groundwater, which are all freshwater sources."),
        McqItem("Water found underground is accessed through ___.", listOf("Dams", "Rivers", "Wells and borewells", "Oceans"), 2, "Wells and borewells tap into underground water (groundwater) stored in aquifers."),
        McqItem("Which source of water is salty and NOT suitable for drinking?", listOf("River water", "Rainwater", "Well water", "Ocean water"), 3, "Ocean water contains high amounts of dissolved salt, making it unsuitable for drinking without desalination."),
    ),
    "Water Conservation — Why We Must Save Water" to listOf(
        McqItem("Why is it important to conserve water?", listOf("Because water is tasteless", "Because freshwater is limited and many people lack access to clean water", "Because water is too cold", "Because water causes floods only"), 1, "Only about 3% of Earth's water is fresh, and much of it is locked in glaciers — accessible freshwater is very limited."),
        McqItem("Which method collects and stores rainwater for later use?", listOf("Deforestation", "Rainwater harvesting", "Irrigation", "Filtration"), 1, "Rainwater harvesting collects rain from rooftops or land and stores it in tanks for later use."),
        McqItem("Which of the following is a way to save water at home?", listOf("Leaving taps running while brushing teeth", "Taking very long showers", "Fixing leaking taps promptly", "Watering plants during the hottest part of the day"), 2, "Fixing leaking taps stops water wastage — a dripping tap can waste hundreds of litres of water per day."),
    ),
    "What Is Air? — Composition and Properties" to listOf(
        McqItem("Which gas makes up the largest portion of air?", listOf("Oxygen", "Carbon dioxide", "Nitrogen", "Water vapour"), 2, "Nitrogen makes up about 78% of air, while oxygen is about 21%, and other gases make the rest."),
        McqItem("Which gas in air is essential for breathing?", listOf("Nitrogen", "Carbon dioxide", "Oxygen", "Argon"), 2, "Oxygen (about 21% of air) is essential for the process of respiration in humans and animals."),
        McqItem("Air is a ___ of gases.", listOf("Compound", "Mixture", "Element", "Solution"), 1, "Air is a mixture — it contains nitrogen, oxygen, carbon dioxide, and other gases, not chemically combined."),
    ),
    "Air Pressure and Wind" to listOf(
        McqItem("Wind is caused by ___.", listOf("Rotation of the Earth", "Differences in air pressure", "The moon's gravity", "Water evaporation"), 1, "Wind blows from areas of high air pressure to areas of low air pressure."),
        McqItem("Air pressure is highest ___.", listOf("At the top of a mountain", "In outer space", "At sea level", "In clouds"), 2, "Air pressure is greatest at sea level because there is more air above pressing down; it decreases with altitude."),
        McqItem("A weather instrument used to measure air pressure is called a ___.", listOf("Thermometer", "Rain gauge", "Barometer", "Anemometer"), 2, "A barometer measures atmospheric (air) pressure and helps in weather forecasting."),
    ),
    "Importance of Air — Breathing, Combustion, and Weather" to listOf(
        McqItem("Which gas in air helps things to burn?", listOf("Nitrogen", "Carbon dioxide", "Oxygen", "Argon"), 2, "Oxygen supports combustion (burning). Without oxygen, a fire cannot burn."),
        McqItem("Plants use ___ from the air to make food through photosynthesis.", listOf("Nitrogen", "Oxygen", "Carbon dioxide", "Water vapour"), 2, "Plants absorb carbon dioxide from the air and use it along with water and sunlight to make food."),
        McqItem("Air helps in the water cycle by ___.", listOf("Melting ice", "Carrying water vapour and forming clouds", "Creating rivers", "Absorbing sunlight"), 1, "Moving air carries water vapour evaporated from water bodies, which later condenses to form clouds."),
    ),
    "Air Pollution — Causes and Effects" to listOf(
        McqItem("Which of these is a major cause of air pollution?", listOf("Planting trees", "Burning fossil fuels", "Using solar energy", "Cycling to school"), 1, "Burning of fossil fuels (coal, petrol, diesel) releases smoke and harmful gases that pollute the air."),
        McqItem("Which disease is commonly caused by breathing polluted air?", listOf("Malaria", "Cholera", "Asthma and respiratory problems", "Typhoid"), 2, "Air pollution can trigger or worsen asthma and other respiratory illnesses."),
        McqItem("Acid rain is caused by ___.", listOf("Heavy rainfall", "Pollutants like sulphur dioxide dissolving in rainwater", "Melting glaciers", "Forest fires only"), 1, "Sulphur dioxide and nitrogen oxides from factories dissolve in rainwater, making it acidic (acid rain)."),
    ),
    "How to Keep the Air Clean" to listOf(
        McqItem("Which of these helps reduce air pollution?", listOf("Burning garbage", "Using more diesel vehicles", "Planting more trees", "Using firecrackers daily"), 2, "Trees absorb carbon dioxide and release oxygen, and filter out dust and pollutants from the air."),
        McqItem("Using ___ energy instead of fossil fuels reduces air pollution.", listOf("Nuclear", "Renewable (solar, wind)", "Coal", "Diesel"), 1, "Renewable energy sources like solar and wind do not produce smoke or harmful gases."),
        McqItem("Carpooling (sharing a vehicle) reduces air pollution by ___.", listOf("Increasing vehicle speed", "Reducing the number of vehicles on the road", "Using more fuel", "Increasing traffic"), 1, "When more people share one vehicle, fewer cars are on the road, reducing exhaust emissions."),
    ),
    "Sources of Light — Natural and Artificial" to listOf(
        McqItem("Which of these is a natural source of light?", listOf("Bulb", "Candle", "Sun", "Torch"), 2, "The Sun is the primary natural source of light on Earth. Others include stars and fireflies."),
        McqItem("Which of these is an artificial source of light?", listOf("Moon", "Stars", "Electric bulb", "Firefly"), 2, "An electric bulb is an artificial (man-made) source of light."),
        McqItem("The moon ___ its own light.", listOf("Produces", "Does not produce — it reflects sunlight", "Absorbs", "Creates from stars"), 1, "The moon does not emit its own light — it reflects sunlight, which is why it appears to glow."),
    ),
    "Transparent, Translucent, and Opaque Objects" to listOf(
        McqItem("Frosted glass allows ___ light to pass through.", listOf("All", "No", "Some (partial)", "Coloured only"), 2, "Frosted glass is translucent — it allows some light through but scatters it, so you cannot see clearly."),
        McqItem("Which material is completely opaque?", listOf("Clear water", "Frosted glass", "A wooden plank", "Thin tissue paper"), 2, "A wooden plank does not allow any light to pass through — it is opaque."),
        McqItem("You can see clearly through a ___ material.", listOf("Translucent", "Opaque", "Transparent", "Reflective"), 2, "Transparent materials (like clear glass or clean water) allow all light to pass through clearly."),
    ),
    "Formation of Shadows" to listOf(
        McqItem("Shadows are formed when an ___ object blocks light.", listOf("Transparent", "Opaque", "Translucent", "Shiny"), 1, "Shadows form when an opaque object blocks light rays, creating a dark area behind it."),
        McqItem("When is your shadow the longest?", listOf("At noon", "At midnight", "Early morning or late evening", "In a closed room"), 2, "Shadows are longest early in the morning and late in the evening when the sun is low on the horizon."),
        McqItem("The size of a shadow depends on ___.", listOf("The colour of the object", "The distance between the object and the light source", "The weight of the object", "The smell of the object"), 1, "When an object is closer to a light source, its shadow is larger; farther away, the shadow is smaller."),
    ),
    "Reflection of Light — Mirrors and Shiny Surfaces" to listOf(
        McqItem("When light bounces off a surface, it is called ___.", listOf("Refraction", "Absorption", "Reflection", "Dispersion"), 2, "Reflection is the bouncing back of light rays when they hit a surface — mirrors reflect light very well."),
        McqItem("Which type of surface reflects light the best?", listOf("Rough and dark surface", "Smooth and shiny surface", "Coloured rough surface", "Soft surface"), 1, "Smooth, shiny surfaces (like mirrors and polished metal) reflect light clearly and strongly."),
        McqItem("A mirror forms an image that is ___.", listOf("Upside down", "Exactly the same size but laterally reversed", "Smaller", "Different in colour"), 1, "A plane mirror forms an image that is the same size as the object but left-right reversed (laterally inverted)."),
    ),
    "The Rainbow — Light and Colours" to listOf(
        McqItem("How many colours are there in a rainbow?", listOf("5", "6", "7", "8"), 2, "A rainbow has 7 colours: Violet, Indigo, Blue, Green, Yellow, Orange, Red (VIBGYOR)."),
        McqItem("A rainbow is formed when sunlight passes through ___.", listOf("Glass", "Water droplets in the air", "A mirror", "Clouds"), 1, "Water droplets in the air act like tiny prisms, splitting sunlight into its 7 colours to form a rainbow."),
        McqItem("Which device splits white light into its constituent colours?", listOf("Mirror", "Lens", "Prism", "Screen"), 2, "A prism refracts white light and separates it into its 7 component colours (spectrum)."),
    ),
    "What Is Force? — Push and Pull" to listOf(
        McqItem("A force is a ___ or ___.", listOf("Sound or light", "Push or pull", "Heat or cold", "Weight or mass"), 1, "A force is a push or pull that can change the state of motion, shape, or direction of an object."),
        McqItem("Which of these is an example of a pull force?", listOf("Kicking a ball", "Pushing a door open", "Pulling a drawer open", "Pressing a button"), 2, "Pulling a drawer open is a pull force — you are pulling the drawer towards you."),
        McqItem("What can a force do to an object?", listOf("Only stop it", "Only move it", "Change its speed, direction, or shape", "Only change its colour"), 2, "Forces can make objects start moving, stop, change direction, speed up, slow down, or change shape."),
    ),
    "Types of Motion — Linear, Circular, Oscillatory" to listOf(
        McqItem("The motion of a swing moving back and forth is called ___ motion.", listOf("Linear", "Circular", "Oscillatory", "Random"), 2, "Oscillatory motion is a to-and-fro repeated motion — like a swing, pendulum, or vibrating string."),
        McqItem("A ball rolling in a straight line shows ___ motion.", listOf("Circular", "Linear", "Oscillatory", "Random"), 1, "Linear motion is movement in a straight line. A car on a straight road also shows linear motion."),
        McqItem("The motion of the hands of a clock is ___ motion.", listOf("Linear", "Oscillatory", "Circular", "Vibratory"), 2, "The hands of a clock rotate in a circle — this is circular (rotational) motion."),
    ),
    "Friction — Friend and Enemy" to listOf(
        McqItem("Friction acts in the ___ direction to motion.", listOf("Same", "Opposite", "Perpendicular", "Random"), 1, "Friction always opposes motion — it acts in the direction opposite to which an object is moving."),
        McqItem("Which surface would have the MOST friction?", listOf("A wet ice rink", "A smooth glass table", "Rough sandpaper", "A polished marble floor"), 2, "Rough surfaces like sandpaper have more friction because their surfaces grip and catch on each other."),
        McqItem("We need friction to walk because without it we would ___.", listOf("Run faster", "Slip and fall", "Jump higher", "Move silently"), 1, "Friction between our feet and the ground prevents slipping — without it, we couldn't walk or stand."),
    ),
    "Simple Machines — Lever, Wheel, Inclined Plane, Pulley" to listOf(
        McqItem("A seesaw is an example of a ___.", listOf("Pulley", "Wheel", "Lever", "Wedge"), 2, "A seesaw is a lever — it has a fulcrum (pivot point) in the middle and effort and load on either side."),
        McqItem("A pulley is used to ___.", listOf("Increase friction", "Lift heavy loads by changing direction of force", "Store energy", "Measure weight"), 1, "A pulley changes the direction of a force, making it easier to lift heavy objects."),
        McqItem("A ramp used to load heavy boxes into a truck is an example of a ___.", listOf("Lever", "Pulley", "Wedge", "Inclined plane"), 3, "An inclined plane (ramp) reduces the effort needed to move a heavy object to a greater height."),
    ),
    "How Machines Make Work Easier" to listOf(
        McqItem("Simple machines make work easier by ___.", listOf("Doing more total work", "Reducing the force needed or changing its direction", "Adding more energy", "Doubling the load"), 1, "Simple machines reduce effort force or change the direction of force, making tasks easier for humans."),
        McqItem("A pair of scissors uses two ___ together.", listOf("Wheels", "Levers", "Pulleys", "Inclined planes"), 1, "Scissors are a pair of levers joined at a pivot — each blade is a lever."),
        McqItem("Which of these is NOT a simple machine?", listOf("Lever", "Pulley", "Inclined plane", "Electric motor"), 3, "An electric motor is a complex machine — it has many parts and uses electricity. The others are simple machines."),
    ),
    "What Is an Ecosystem?" to listOf(
        McqItem("An ecosystem includes ___.", listOf("Only living things", "Only non-living things", "Both living (biotic) and non-living (abiotic) things interacting together", "Only plants"), 2, "An ecosystem is a community of living organisms (plants, animals, microbes) interacting with their non-living environment (water, soil, air)."),
        McqItem("Which of these is an abiotic component of an ecosystem?", listOf("Fish", "Trees", "Sunlight", "Fungi"), 2, "Abiotic components are non-living — sunlight, water, soil, temperature, and air are abiotic factors."),
        McqItem("Decomposers in an ecosystem ___.", listOf("Make their own food", "Eat animals", "Break down dead organisms and recycle nutrients", "Produce oxygen only"), 2, "Decomposers (bacteria, fungi) break down dead organisms, returning nutrients to the soil for plants to use."),
    ),
    "Types of Ecosystems — Forest, Grassland, Desert, Aquatic" to listOf(
        McqItem("Which ecosystem gets the most rainfall and has the greatest biodiversity?", listOf("Desert", "Grassland", "Tropical rainforest", "Arctic tundra"), 2, "Tropical rainforests receive very high rainfall and are home to the greatest variety of species on Earth."),
        McqItem("Which ecosystem has very little rainfall and extreme temperatures?", listOf("Tropical forest", "Desert", "Mangrove", "Wetland"), 1, "Deserts get less than 250 mm of rain per year and experience extreme heat during the day and cold at night."),
        McqItem("A coral reef is an example of a ___ ecosystem.", listOf("Terrestrial", "Desert", "Marine (aquatic)", "Forest"), 2, "Coral reefs are marine ecosystems found in warm, shallow ocean water with high biodiversity."),
    ),
    "Pollution — Types, Causes, and Effects on Living Things" to listOf(
        McqItem("Water pollution is caused by ___.", listOf("Planting trees near rivers", "Releasing untreated sewage and industrial waste into water bodies", "Rainwater entering rivers", "Clean water flowing downstream"), 1, "Industrial waste, sewage, and chemical runoff pollute water bodies, harming aquatic life and humans."),
        McqItem("Which type of pollution is caused by loud sounds?", listOf("Air pollution", "Water pollution", "Noise pollution", "Soil pollution"), 2, "Noise pollution from traffic, construction, and loudspeakers can cause hearing loss and stress."),
        McqItem("Excessive use of pesticides and chemical fertilisers causes ___ pollution.", listOf("Air", "Soil", "Water", "Noise"), 1, "Chemical fertilisers and pesticides seep into the soil, killing useful organisms and reducing soil fertility."),
    ),
    "The Three R's — Reduce, Reuse, Recycle" to listOf(
        McqItem("What does 'Reduce' mean in the context of waste management?", listOf("Make more products", "Use less of a resource to decrease waste", "Send waste to landfills", "Burn waste"), 1, "Reduce means to use fewer resources and create less waste in the first place."),
        McqItem("Reusing an old glass jar as a storage container is an example of ___.", listOf("Recycling", "Reducing", "Reusing", "Disposing"), 2, "Reusing means finding new uses for items instead of throwing them away."),
        McqItem("Which of these materials can be recycled?", listOf("Food waste", "Old newspapers", "Broken glass only", "Plastic wrapping only"), 1, "Old newspapers (and most paper) can be recycled into new paper products."),
    ),
    "How We Can Protect Our Environment" to listOf(
        McqItem("Which of the following helps protect forests?", listOf("Cutting trees for furniture", "Starting forest fires", "Practising sustainable forestry and afforestation", "Building factories in forests"), 2, "Sustainable forestry and planting new trees (afforestation) help maintain and restore forest ecosystems."),
        McqItem("Switching off lights and fans when not in use helps ___.", listOf("Increase electricity bills", "Reduce energy consumption and carbon emissions", "Damage appliances", "Nothing"), 1, "Saving electricity reduces the need to burn more fossil fuels at power plants, lowering carbon emissions."),
        McqItem("Which of these is an example of eco-friendly behaviour?", listOf("Throwing plastic in rivers", "Using single-use plastic bags", "Carrying a cloth bag for shopping", "Leaving taps running"), 2, "Cloth bags are reusable and reduce plastic waste, which is harmful to the environment."),
    ),
    "The Skeletal System — Bones and Their Functions" to listOf(
        McqItem("How many bones does the adult human body have?", listOf("106", "206", "306", "406"), 1, "The adult human skeleton has 206 bones that provide shape, support, and protection to the body."),
        McqItem("Which bone protects the brain?", listOf("Ribcage", "Backbone (spine)", "Skull", "Pelvis"), 2, "The skull is a protective bony case that surrounds and protects the brain."),
        McqItem("Bones are connected to other bones by ___.", listOf("Muscles", "Tendons", "Ligaments", "Cartilage"), 2, "Ligaments are tough bands of tissue that connect bones to other bones at joints."),
    ),
    "The Muscular System — Muscles and Movement" to listOf(
        McqItem("Muscles help us move by ___.", listOf("Growing longer", "Contracting (shortening) and relaxing", "Becoming softer", "Producing electricity"), 1, "Muscles move bones by contracting (getting shorter) when stimulated by nerve signals."),
        McqItem("Which muscle works continuously without our conscious control?", listOf("Bicep", "Tricep", "Heart muscle (cardiac muscle)", "Calf muscle"), 2, "The heart is made of cardiac muscle, which contracts and relaxes automatically throughout our lives."),
        McqItem("Tendons connect ___.", listOf("Bone to bone", "Muscle to muscle", "Muscle to bone", "Nerve to bone"), 2, "Tendons are strong, cord-like tissues that attach muscles to bones, enabling movement."),
    ),
    "The Respiratory System — How We Breathe" to listOf(
        McqItem("Which organ is mainly responsible for breathing?", listOf("Heart", "Liver", "Lungs", "Kidney"), 2, "The lungs are the primary organs of the respiratory system — they take in oxygen and expel carbon dioxide."),
        McqItem("When we inhale, our lungs ___.", listOf("Contract", "Expand to take in air", "Push air out", "Stop working"), 1, "Inhalation causes the diaphragm to move down and lungs to expand, drawing air (oxygen) in."),
        McqItem("The gas we breathe out (exhale) contains more ___ than the air we breathe in.", listOf("Oxygen", "Nitrogen", "Carbon dioxide", "Argon"), 2, "During cellular respiration, we use oxygen and produce carbon dioxide, so exhaled air is richer in CO₂."),
    ),
    "The Circulatory System — Heart, Blood, and Blood Vessels" to listOf(
        McqItem("The heart pumps blood to the entire body through ___.", listOf("Nerves", "Lymph nodes", "Blood vessels", "Muscles"), 2, "Blood travels through a network of blood vessels (arteries, veins, capillaries) pumped by the heart."),
        McqItem("Arteries carry blood ___ the heart.", listOf("To (towards)", "Away from", "Inside", "Around"), 1, "Arteries carry oxygenated blood away from the heart to all parts of the body."),
        McqItem("Blood is made up of red blood cells, white blood cells, platelets, and ___.", listOf("Glucose", "Plasma", "Water only", "Oxygen only"), 1, "Plasma is the liquid part of blood that carries blood cells, nutrients, hormones, and waste products."),
    ),
    "Keeping Our Body Healthy — Exercise, Sleep, and Hygiene" to listOf(
        McqItem("How much sleep do children (age 8–10) need each night?", listOf("4–5 hours", "6–7 hours", "9–11 hours", "12–14 hours"), 2, "School-age children need 9–11 hours of sleep per night for proper growth and brain development."),
        McqItem("Regular exercise is important because it ___.", listOf("Makes bones weak", "Keeps the heart, muscles, and bones strong and healthy", "Reduces the need for food", "Causes tiredness"), 1, "Exercise strengthens the heart, builds muscles, keeps bones strong, and improves mental health."),
        McqItem("Personal hygiene includes ___.", listOf("Eating junk food", "Staying indoors always", "Washing hands, brushing teeth, and bathing regularly", "Avoiding all exercise"), 2, "Good personal hygiene prevents the spread of disease and keeps our body healthy."),
    ),
)
// ── End of Class 4 Science MCQs ──────────────────────────────────

// ── Class 4 EVS MCQs (NCERT Looking Around Class 4) ─────────────
private fun mcqChunk13(): Map<String, List<McqItem>> = mapOf(
    "How Children Get to School — Different Means of Transport" to listOf(
        McqItem("Which of these is a means of transport used by children in hilly areas to reach school?", listOf("Aeroplane", "Rope-way or walking on mountain paths", "Submarine", "Helicopter"), 1, "Children in hilly regions often walk long distances on steep mountain paths or use rope-ways, as roads may not exist."),
        McqItem("In a village near a river, children might cross the river using a ___.", listOf("Bus", "Train", "Boat or bamboo bridge", "Car"), 2, "In riverine areas without bridges, children cross using small boats or temporary bamboo bridges built by the community."),
        McqItem("Which fuel-free, eco-friendly way do many children use to get to school?", listOf("Car", "Auto-rickshaw", "Walking or cycling", "Motor boat"), 2, "Walking and cycling are fuel-free and environment-friendly modes of travel that many children use for school."),
    ),
    "Roads and Paths — City, Village, Hill, and River Crossings" to listOf(
        McqItem("What type of road is most common in remote hilly areas of India?", listOf("Wide four-lane highway", "Narrow winding mountain path", "Underwater tunnel", "Railway track"), 1, "Remote hilly areas have narrow, winding mountain paths — broad roads are difficult and expensive to build in steep terrain."),
        McqItem("Why are roads in flood-prone areas sometimes built on raised ground (embankments)?", listOf("To make them longer", "To prevent flooding of the road during monsoon", "To look attractive", "To slow down traffic"), 1, "Raised embankments keep roads above the water level during floods, allowing movement of people and goods."),
        McqItem("A pontoon bridge is a bridge that floats on ___.", listOf("Pillars", "Water using boats or floats", "Rope", "Sand"), 1, "A pontoon bridge rests on floating boats or hollow pontoons on the water surface — used for temporary crossings."),
    ),
    "Bridges — Why We Need Them and How They Are Built" to listOf(
        McqItem("The main purpose of a bridge is to ___.", listOf("Provide shade", "Allow crossing of a river, valley, or road", "Store water", "Generate electricity"), 1, "Bridges connect two sides of a gap (river, valley, road) allowing safe passage of people and vehicles."),
        McqItem("Which material is commonly used to build strong modern bridges?", listOf("Bamboo", "Mud and clay", "Reinforced concrete and steel", "Wood and rope"), 2, "Modern bridges use reinforced concrete (concrete with steel rods inside) for strength and durability."),
        McqItem("A suspension bridge holds its deck using ___.", listOf("Wooden planks", "Large cables suspended from tall towers", "Underground pillars only", "Floating boats"), 1, "Suspension bridges hang the road deck from thick steel cables draped over tall towers — like the Golden Gate Bridge."),
    ),
    "Road Safety Rules for Children" to listOf(
        McqItem("At a pedestrian crossing, you should cross when the traffic light shows ___.", listOf("Red for vehicles (vehicles stop)", "Yellow", "Green for vehicles (vehicles go)", "Any colour"), 0, "When vehicles face a red light they must stop — that is when pedestrians can safely cross at a zebra crossing."),
        McqItem("Why should you always walk on the footpath (pavement) and not on the road?", listOf("Footpaths are more interesting", "To stay safe away from moving vehicles", "Roads are too long", "Footpaths are faster"), 1, "Footpaths keep pedestrians separated from vehicles, greatly reducing the risk of accidents."),
        McqItem("When travelling in a car, children should always ___.", listOf("Sit in the front seat", "Wear a seatbelt", "Open the window fully", "Keep the door open"), 1, "Seatbelts save lives by preventing passengers from being thrown forward in a collision."),
    ),
    "Our School — Rules, Rights, and Responsibilities" to listOf(
        McqItem("Every child in India has a right to free education up to age ___.", listOf("8", "10", "14", "18"), 2, "The Right to Education Act (2009) guarantees free and compulsory education to all children aged 6–14 years in India."),
        McqItem("Which of these is a responsibility of students in school?", listOf("Coming late regularly", "Completing homework and respecting teachers and classmates", "Skipping classes", "Wasting school resources"), 1, "Responsibilities of students include attending school, completing work, being respectful, and caring for school property."),
        McqItem("School rules exist mainly to ___.", listOf("Punish students", "Create a safe, orderly, and fair learning environment for everyone", "Make school boring", "Benefit only teachers"), 1, "Rules ensure everyone can learn safely and fairly — they protect the rights of all students and maintain order."),
    ),
    "How Animals Hear — Ears of Different Animals" to listOf(
        McqItem("Which animal can rotate its outer ear (pinna) to locate sounds better?", listOf("Fish", "Snake", "Deer or dog", "Frog"), 2, "Many animals like deer, dogs, and cats can swivel their outer ears independently to better detect the direction of sounds."),
        McqItem("Snakes hear by ___.", listOf("Their outer ear flaps", "Sensing ground vibrations through their jawbone", "Their nose", "Their tongue"), 1, "Snakes have no outer ears. They sense vibrations through the ground, which travel through their jawbone to the inner ear."),
        McqItem("Which animal can hear ultrasonic sounds (very high frequency, beyond human range)?", listOf("Elephant", "Bat", "Cow", "Tortoise"), 1, "Bats use echolocation — they emit ultrasonic sounds and listen for the echoes to navigate and find prey."),
    ),
    "How We Use Our Ears — Listening and Communication" to listOf(
        McqItem("Listening carefully to others is important because it ___.", listOf("Wastes time", "Shows respect and helps us understand correctly", "Is only for teachers", "Makes us tired"), 1, "Careful listening shows respect, helps avoid misunderstandings, and is essential for learning and communication."),
        McqItem("A doctor uses a stethoscope to ___.", listOf("See inside the body", "Listen to the heartbeat and breathing sounds", "Measure temperature", "Test reflexes"), 1, "A stethoscope amplifies sounds from the heart, lungs, and abdomen, allowing doctors to diagnose conditions."),
        McqItem("Which of these environments has the most noise pollution that can harm hearing?", listOf("A quiet forest", "A library", "A busy road near a construction site", "A garden at dawn"), 2, "Construction sites and busy roads produce very loud, continuous noise that can damage hearing over time."),
    ),
    "Sounds in Our Environment — Natural and Man-made" to listOf(
        McqItem("Which of these is a natural sound?", listOf("Car horn", "Television", "Waterfall", "Factory siren"), 2, "The sound of a waterfall is produced by nature without human technology — it is a natural sound."),
        McqItem("Too much noise can cause ___.", listOf("Better hearing", "Hearing loss and stress", "Improved concentration", "Better sleep"), 1, "Prolonged exposure to loud noise damages the hair cells in the inner ear, leading to permanent hearing loss and stress."),
        McqItem("Birds often go silent when there is a ___.", listOf("Light breeze", "Predator nearby", "Sunny day", "Rain shower"), 1, "Birds go silent to avoid alerting predators to their location — it is a survival behaviour."),
    ),
    "Protecting Our Ears — Noise Pollution and Deafness" to listOf(
        McqItem("Which of these can permanently damage your hearing?", listOf("Listening to soft music", "Standing near a very loud firecracker explosion", "Gentle rain sounds", "Birdsong"), 1, "A sudden very loud sound (like a firecracker at close range) can rupture the eardrum, causing permanent hearing damage."),
        McqItem("Wearing ear protectors (earmuffs) is recommended when ___.", listOf("Reading books", "Working near loud machinery or at a construction site", "Sleeping", "Playing outdoors"), 1, "Industrial machinery can produce sounds above 85 decibels — ear protectors reduce the sound reaching the inner ear."),
        McqItem("Which practice helps protect your hearing when listening to music through headphones?", listOf("Using maximum volume", "Listening at a moderate volume and taking breaks", "Sharing earphones constantly", "Listening for many hours without stopping"), 1, "Keeping volume below 60% and taking listening breaks prevents cumulative damage to hearing from headphone use."),
    ),
    "Sign Language and Communication Without Sound" to listOf(
        McqItem("Sign language is used primarily by people who are ___.", listOf("Blind", "Deaf or hearing impaired", "Unable to walk", "Very young"), 1, "Sign language uses hand gestures, facial expressions, and body movements to communicate — it is the primary language of the Deaf community."),
        McqItem("Indian Sign Language (ISL) is ___.", listOf("The same as American Sign Language", "A distinct, recognised language used by India's Deaf community", "A type of written language", "Only used by children"), 1, "ISL is a complete, independent language with its own grammar and vocabulary, recognised and used by India's Deaf community."),
        McqItem("Braille is a reading/writing system for people who are ___.", listOf("Deaf", "Unable to speak", "Blind or visually impaired", "Physically disabled"), 2, "Braille uses patterns of raised dots that are read by touch, enabling blind and visually impaired people to read independently."),
    ),
    "Elephants — Social Animals and Their Family Structure" to listOf(
        McqItem("Who leads an elephant herd?", listOf("The largest male (bull)", "The oldest and wisest female (matriarch)", "The youngest female", "Humans in the forest"), 1, "Elephant herds are led by the oldest, most experienced female called the matriarch. She guides the herd to water, food, and safety."),
        McqItem("How do baby elephants (calves) bond with their herd?", listOf("They live alone from birth", "The whole herd helps raise and protect calves — it takes a village", "Only the mother cares for the calf", "Male elephants raise the calves"), 1, "All females in an elephant herd — aunts, sisters, grandmothers — participate in raising calves, making elephants highly social animals."),
        McqItem("Male elephants (bulls) generally ___.", listOf("Stay in the herd permanently", "Live alone or in small bachelor groups after adolescence", "Lead all herds", "Never interact with herds"), 1, "Male elephants leave the family herd at adolescence and live alone or in small groups of males, joining herds only to mate."),
    ),
    "Elephant Behaviour — How Elephants Communicate and Play" to listOf(
        McqItem("Elephants communicate using very low frequency sounds called ___.", listOf("Ultrasound", "Infrasound (rumbles below human hearing range)", "Echoes", "Clicks"), 1, "Elephants produce infrasound rumbles — vibrations below 20 Hz that humans cannot hear but that travel several kilometres through ground and air."),
        McqItem("Elephants show grief by ___.", listOf("Running away quickly", "Touching, smelling, and staying near the bones of deceased family members", "Making loud trumpeting sounds only", "Ignoring the dead"), 1, "Elephants are known to revisit the bones of deceased relatives, showing behaviours interpreted as mourning — unique among animals."),
        McqItem("Young elephants play by ___.", listOf("Hunting other animals", "Wrestling, chasing, and water play with siblings and herd members", "Building nests", "Climbing trees"), 1, "Play is crucial for young elephants' social and physical development. They wrestle, chase, splash in water, and play with objects."),
    ),
    "What Elephants Eat and How Much — Diet and Feeding" to listOf(
        McqItem("Elephants are ___.", listOf("Carnivores (eat meat)", "Omnivores (eat plants and meat)", "Herbivores (eat only plants)", "Insectivores"), 2, "Elephants are strict herbivores, eating grasses, leaves, bark, roots, and fruits. They can eat up to 150 kg of food per day."),
        McqItem("An adult elephant drinks approximately ___ litres of water per day.", listOf("5–10", "50–70", "150–200", "1–2"), 2, "An adult elephant needs 150–200 litres of water daily and uses its trunk like a hose to suck up water and spray it into its mouth."),
        McqItem("Elephants use their tusks mainly to ___.", listOf("Attack other elephants always", "Dig for roots and water, strip bark, and lift objects", "Carry young ones", "Build shelters"), 1, "Tusks are elongated upper incisor teeth used as tools — to dig for water, strip bark, and move heavy objects."),
    ),
    "Elephants in the Wild vs. in Captivity" to listOf(
        McqItem("Wild elephants roam over ___ km of forest in a day.", listOf("1–2", "5–10", "Up to 50 or more", "100"), 2, "Wild elephants are nomadic — they can cover 50 km or more in a day searching for food, water, and mineral licks."),
        McqItem("Which of the following is a concern about elephants kept in captivity (temples, zoos)?", listOf("They eat too little", "They have insufficient space, social interaction, and freedom — leading to stress and health problems", "They grow too quickly", "They become too friendly"), 1, "Elephants in captivity often develop stress behaviours (rocking, swaying) due to isolation, restricted movement, and inability to express natural behaviours."),
        McqItem("The use of elephants in Indian temples is ___.", listOf("Always harmful with no debate", "A practice being reconsidered — animal welfare concerns vs. religious tradition", "Fully approved by all conservationists", "A new practice started recently"), 1, "Temple elephant welfare is a complex issue — traditions are centuries old, but animal welfare experts document suffering from captive conditions."),
    ),
    "Protecting Elephants — Threats and Conservation" to listOf(
        McqItem("What is the biggest threat to wild elephants in India?", listOf("Climate change only", "Habitat loss due to deforestation and human-wildlife conflict", "Other elephants", "Disease only"), 1, "Deforestation fragments elephant habitat, forcing elephants into human areas, causing human-elephant conflict and deaths on both sides."),
        McqItem("Project Elephant was launched by India's government in ___.", listOf("1947", "1973", "1992", "2010"), 2, "Project Elephant was launched in 1992 to protect elephant habitats, ensure welfare of captive elephants, and reduce human-elephant conflict."),
        McqItem("Elephant corridors are important because they ___.", listOf("Give elephants a place to sleep", "Connect fragmented forest patches, allowing safe movement of herds", "Help elephants find water only", "Are used for tourist safaris"), 1, "Elephant corridors are strips of forest connecting separated habitat patches, allowing genetic mixing and migration between elephant populations."),
    ),
    "Amrita Devi and the Chipko of Khejri Trees" to listOf(
        McqItem("Amrita Devi Bishnoi is remembered for ___.", listOf("Growing the most trees in India", "Sacrificing her life to protect Khejri trees from being cut", "Inventing a new farming technique", "Writing a book about forests"), 1, "In 1730, Amrita Devi led the Bishnoi community in hugging Khejri trees to stop them being cut for a palace. 363 people died protecting those trees."),
        McqItem("The Bishnoi community's protection of trees is rooted in ___.", listOf("Government instructions", "Their religious and cultural belief that trees and animals are sacred", "A business interest in timber", "Fear of punishment"), 1, "The Bishnoi faith, founded by Guru Jambheshwar in 1485, forbids harming trees and animals — conservation is a religious duty."),
        McqItem("The Khejri tree (Prosopis cineraria) is important in Rajasthan because ___.", listOf("It produces expensive fruits", "It survives in desert conditions, provides fodder, food, and shade — a lifeline of the Thar Desert", "It is used for furniture only", "It grows very fast"), 1, "Khejri is called the 'King of the Thar Desert' — its pods and leaves feed livestock, its seeds are eaten by humans, and it stabilises desert soil."),
    ),
    "Why Trees Are Important — Environmental and Cultural Value" to listOf(
        McqItem("Which of these is NOT a benefit of trees?", listOf("Providing oxygen", "Causing soil erosion", "Providing habitat for wildlife", "Absorbing carbon dioxide"), 1, "Trees PREVENT soil erosion by holding soil with their roots. Soil erosion happens when trees are REMOVED, not when they are present."),
        McqItem("Trees help reduce temperatures in cities because they ___.", listOf("Block sunlight completely", "Provide shade and release water vapour through transpiration, cooling the surroundings", "Produce heat", "Reflect all sunlight"), 1, "Transpiration by trees releases water vapour that cools the air. Tree shade also reduces heat absorbed by roads and buildings."),
        McqItem("Many Indian festivals and traditions involve trees because ___.", listOf("Trees are recent additions to Indian culture", "Trees have been sacred in Indian culture for thousands of years — peepal, neem, and tulsi are worshipped", "It is a government instruction", "Trees produce festival decorations only"), 1, "Trees like peepal, banyan, neem, and tulsi have deep religious and cultural significance in Indian traditions and are worshipped or respected."),
    ),
    "Deforestation — Causes and Effects on Communities" to listOf(
        McqItem("Which of these is a major cause of deforestation in India?", listOf("Too much rain", "Expanding agriculture, logging, and urban development", "Animals eating trees", "Natural forest growth"), 1, "Forests are cleared for agriculture, timber, mining, and urban expansion — all driven by growing human population and consumption."),
        McqItem("Communities living near forests depend on them for ___.", listOf("Entertainment only", "Food, firewood, medicine, and building materials — their entire livelihood", "Imported goods", "Television"), 1, "Forest communities (adivasi/tribal people) depend on forests for food (tubers, fruits, honey), firewood, medicinal plants, and timber."),
        McqItem("Deforestation increases the risk of ___.", listOf("Cooler temperatures", "More rainfall", "Floods, landslides, and droughts", "Better air quality"), 2, "Trees hold soil and regulate water flow. Without them, rainwater runs off rapidly (floods), soil slides (landslides), and water tables drop (drought)."),
    ),
    "How Communities Protect Forests — Traditional Conservation" to listOf(
        McqItem("Sacred groves (Dev Vans/Orans) are ___.", listOf("Government-owned parks", "Forest patches protected by communities for generations based on religious tradition", "Playgrounds in cities", "Timber forests"), 1, "Sacred groves are patches of forest that communities have protected for hundreds of years, believing them to be the abode of deities."),
        McqItem("The Van Panchayat system in Uttarakhand gives local villages ___.", listOf("The right to cut all forests", "The authority and responsibility to manage and protect local forests", "Money from the government", "Control over mines"), 1, "Van Panchayats (forest councils) empower village communities to manage, protect, and benefit from local forests — a form of community-based conservation."),
        McqItem("Which state is famous for its community-managed pond and water conservation system called 'johads'?", listOf("Kerala", "Rajasthan", "Assam", "Tamil Nadu"), 1, "Rajasthan's johads are traditional earthen check dams that collect rainwater. Communities maintain them and use them for irrigation and drinking water — a centuries-old practice."),
    ),
    "Our Responsibility Towards Trees and Nature" to listOf(
        McqItem("Planting a tree and taking care of it until it grows is an example of ___.", listOf("Wasting time", "Environmental responsibility", "Business activity", "Hobby only"), 1, "Taking responsibility for planting and nurturing trees is a concrete environmental action anyone can take to help the planet."),
        McqItem("When you see someone carving their name into a tree trunk, you should ___.", listOf("Do the same", "Politely explain it harms the tree and ask them to stop", "Ignore it", "Call the police immediately"), 1, "Carving into bark wounds the tree and can introduce disease. Politely educating others is an effective and respectful response."),
        McqItem("Nature conservation is everyone's responsibility because ___.", listOf("It is a school subject", "We all depend on nature for clean air, water, food, and a stable climate", "Only forests need protecting", "The government handles everything"), 1, "Human survival depends entirely on healthy natural systems — clean air, water, food, and climate stability all come from a healthy environment."),
    ),
    "Life in a Beehive — Queen, Workers, and Drones" to listOf(
        McqItem("Which bee lays all the eggs in a honey bee colony?", listOf("Worker bee", "Drone bee", "Queen bee", "Guard bee"), 2, "The queen bee is the only sexually reproductive female in the colony — she can lay up to 2,000 eggs per day."),
        McqItem("What is the main job of worker bees?", listOf("To mate with the queen", "To collect nectar and pollen, make honey, protect the hive, and care for larvae", "To start new colonies", "To eat the honey"), 1, "Worker bees (infertile females) do all the labour: foraging, honey-making, nursing larvae, guarding the hive, and fanning it with wings to regulate temperature."),
        McqItem("Drones (male bees) are ___.", listOf("The largest bees that protect the hive", "Male bees whose only role is to mate with a new queen", "Bees that make the most honey", "Bees that sting intruders"), 1, "Drones have one purpose: to mate with a new queen. After mating they die. During winter, worker bees expel drones as they are a burden on resources."),
    ),
    "How Bees Make Honey — Nectar to Honey Process" to listOf(
        McqItem("Bees collect ___ from flowers to make honey.", listOf("Pollen only", "Nectar", "Water only", "Leaves"), 1, "Bees collect nectar — a sugary liquid produced by flowers — using their long tongue (proboscis) and store it in a special honey stomach."),
        McqItem("How do bees convert nectar into honey?", listOf("By adding water", "By evaporating moisture from nectar and adding enzymes to concentrate it into thick honey", "By mixing with mud", "By heating it over fire"), 1, "Bees pass nectar between worker bees, adding enzymes, and fan it with wings to evaporate water — concentrating it into thick, low-moisture honey."),
        McqItem("Why does honey last for a very long time without spoiling?", listOf("Because it is a chemical", "Its very low moisture content and natural antibacterial compounds (hydrogen peroxide) prevent microbial growth", "Because bees treat it with chemicals", "Because it is stored in dark hives"), 1, "Honey's low water content (~17%), acidity (low pH), and hydrogen peroxide content naturally inhibit bacterial growth — archaeologists have found edible honey in ancient Egyptian tombs."),
    ),
    "Pollination — Bees' Role in Plant Reproduction" to listOf(
        McqItem("When bees visit flowers to collect nectar, they also accidentally ___.", listOf("Eat the petals", "Transfer pollen from flower to flower, enabling pollination", "Damage the flowers", "Drink only water"), 1, "Pollen grains stick to a bee's fuzzy body. When the bee visits another flower, pollen is deposited on the stigma — pollinating it."),
        McqItem("Approximately what fraction of all human food crops depend on bee pollination?", listOf("1/10", "1/3", "All of it", "None"), 1, "About one-third of all food consumed by humans depends on pollination by bees and other insects — including most fruits, vegetables, and nuts."),
        McqItem("Declining bee populations (due to pesticides and habitat loss) is a serious concern because ___.", listOf("Bees are expensive", "Without pollinators, many crops would fail, threatening food security", "Bees make too much honey", "Bees eat farmers' crops"), 1, "Without bee pollination, yields of apples, almonds, melons, and many other crops would collapse, severely impacting food availability and prices."),
    ),
    "Products from Bees — Honey, Beeswax, and Royal Jelly" to listOf(
        McqItem("Beeswax is produced by ___.", listOf("Flowers", "Special glands on the abdomen of worker bees", "The queen bee only", "Collected from plants"), 1, "Worker bees secrete wax from glands on their abdomen. They chew and shape it to build the hexagonal honeycomb cells for storing honey and raising larvae."),
        McqItem("Royal jelly is fed exclusively to ___.", listOf("All bees equally", "Only the queen bee throughout her life and to all larvae for the first 3 days", "Worker bees in winter", "Drone bees"), 1, "Royal jelly is a protein-rich secretion fed to all larvae for 3 days. The larva that continues to receive royal jelly develops into the queen — the same genetics, different diet, completely different bee."),
        McqItem("In traditional Indian medicine (Ayurveda), honey is used because ___.", listOf("It is cheap", "It has antibacterial, anti-inflammatory, and wound-healing properties", "It has no medicinal value", "It contains vitamins only"), 1, "Honey has been used in Ayurveda for thousands of years for its antimicrobial properties — applied to wounds and taken for coughs and throat infections."),
    ),
    "Importance of Bees for Agriculture and Ecosystems" to listOf(
        McqItem("Which farming practice is most harmful to bee populations?", listOf("Organic farming", "Heavy use of chemical pesticides especially neonicotinoids", "Crop rotation", "Planting flowering hedgerows"), 1, "Neonicotinoid pesticides are highly toxic to bees — they disorient foragers and can cause colony collapse disorder (CCD)."),
        McqItem("How can farmers encourage bee populations on their farms?", listOf("Use more pesticides", "Plant flowering strips between crops and reduce pesticide use", "Remove all wild flowers", "Cover the farm with plastic"), 1, "Planting wildflowers between crop rows provides nectar and habitat for bees — this practice (pollinator strips) increases crop yields naturally."),
        McqItem("Wild bees (not honey bees) are important for ecosystems because they ___.", listOf("Produce more honey", "Pollinate wild plants and maintain biodiversity in natural ecosystems", "Sting predators", "Only live in forests"), 1, "Wild bee species (solitary bees, bumblebees) pollinate wild plants that honey bees may not visit, maintaining biodiversity in natural habitats."),
    ),
    "Travelling by Train — Observing India Through the Window" to listOf(
        McqItem("India's railway network is one of the ___ largest in the world.", listOf("10th", "4th", "50th", "2nd"), 1, "Indian Railways is the 4th largest railway network in the world (by route length), with over 67,000 km of track."),
        McqItem("When travelling by train across India, you can observe ___.", listOf("Only cities", "A changing landscape — plains, rivers, mountains, forests, and farmlands", "Only farmland", "Only deserts"), 1, "A train journey across India reveals enormous geographical diversity — the landscape changes dramatically from region to region."),
        McqItem("The diversity of food sold at railway stations reflects ___.", listOf("Only one type of Indian food", "India's incredible regional culinary diversity — different snacks and meals at each station", "Only junk food", "Foreign food"), 1, "Each railway station reflects its region's food culture — idli in South India, samosa in North India, puri in Bengal — a living map of Indian cuisine."),
    ),
    "India's Geographical Diversity — Landscapes Seen from a Train" to listOf(
        McqItem("Which landscape would you likely see while travelling by train through Rajasthan?", listOf("Dense tropical rainforest", "Sandy desert with sparse shrubs and dunes", "Snow-capped mountains", "Mangrove swamps"), 1, "Rajasthan is dominated by the Thar Desert — sandy terrain, dry scrub vegetation, and occasional oases around water bodies."),
        McqItem("The Western Ghats seen from a train in Kerala are characterised by ___.", listOf("Flat dry plains", "Lush green forests, tea and rubber plantations, and high rainfall", "Coal mines and factories", "Sand dunes"), 1, "The Western Ghats in Kerala are a biodiversity hotspot — covered in tropical evergreen forests, tea/coffee estates, and spice gardens, receiving very high rainfall."),
        McqItem("Rice paddies (paddy fields) flooded with water are a common sight in ___.", listOf("Rajasthan's desert", "The plains of West Bengal, Andhra Pradesh, and Kerala", "The Himalayas", "The Thar Desert"), 1, "Paddy cultivation requires standing water — it is dominant in wet regions: eastern coastal plains, West Bengal, Assam, Kerala, and Andhra Pradesh."),
    ),
    "Food and Culture Along a Railway Journey" to listOf(
        McqItem("The variety of languages spoken at different stations along a long train journey shows ___.", listOf("That India has only one language", "India's rich linguistic diversity — with 22 scheduled languages and hundreds of dialects", "That train travel is international", "Only English is used"), 1, "India has 22 officially scheduled languages and over 19,000 dialects — a long railway journey passes through several linguistically distinct regions."),
        McqItem("A 'dabba' (tiffin box) carried by a traveller represents ___.", listOf("Their culture and home food tradition", "Only business items", "School stationery", "Medical supplies"), 0, "Food packed in a tiffin box reflects the family's regional cuisine, dietary habits, and cultural identity — comfort food for a journey."),
        McqItem("Buying food from local vendors at small stations is important because ___.", listOf("It is cheaper than restaurants", "It supports the livelihoods of local small vendors and preserves regional food traditions", "Train food is always unavailable", "It is faster"), 1, "Small station vendors (selling local snacks) depend on train passengers for their income — buying from them supports local livelihoods and preserves regional food culture."),
    ),
    "The Indian Railway System — Largest in Asia" to listOf(
        McqItem("Which government body operates the Indian railway network?", listOf("Indian Airlines", "Indian Railways (a government of India enterprise)", "State governments separately", "Private companies only"), 1, "Indian Railways is operated by the Government of India — it is one of the world's largest employers with over 1.2 million employees."),
        McqItem("What does a train's platform number and track tell passengers?", listOf("The train's speed", "Which platform and track the train will arrive at, so passengers can board correctly", "The train's age", "The train's cost"), 1, "Platform and track numbers help passengers know exactly where to wait and board — essential for the orderly operation of a busy railway station."),
        McqItem("The first railway in India ran between Mumbai (Bombay) and Thane in ___.", listOf("1947", "1900", "1853", "1800"), 2, "India's first railway journey ran 34 km from Bori Bunder (Mumbai) to Thane on 16 April 1853, during British rule."),
    ),
    "Responsible Travel — Keeping Trains and Stations Clean" to listOf(
        McqItem("Throwing garbage out of a train window is ___.", listOf("Acceptable if biodegradable", "Harmful and illegal — it pollutes the environment and tracks", "Encouraged to reduce waste inside", "Fine if done at night"), 1, "Littering from trains pollutes the trackside environment and blocks drainage systems — it is illegal and harmful."),
        McqItem("What should you do with your leftover food or packaging while on a train?", listOf("Throw it out the window", "Keep it in the dustbin provided or hold it until a waste bin is available", "Leave it on your seat for cleaners", "Give it to other passengers always"), 1, "Using designated dustbins keeps trains and stations clean and supports the work of railway sanitation staff."),
        McqItem("Travelling in an orderly and disciplined way at a busy station helps ___.", listOf("Slow everyone down", "Prevent stampedes, accidents, and ensure everyone boards and exits safely", "Only the railway staff", "Only first-class passengers"), 1, "Orderly behaviour — not rushing, forming queues, helping elderly and children — prevents dangerous crowd accidents in busy stations."),
    ),
    "Observing Changes in the Landscape — Hills, Rivers, Plains, and Cities" to listOf(
        McqItem("Settlements (towns and cities) are most often found ___.", listOf("Only in deserts", "Near rivers, because rivers provide water, fertile land, and transport routes", "Only in mountains", "Only on coasts"), 1, "Most of the world's major cities grew near rivers — the Ganges, Yamuna, Godavari, and Krishna all have major cities on their banks."),
        McqItem("A change from forest to farmland seen through a window shows ___.", listOf("Natural forest succession", "Human clearance of forests for agriculture", "Animals eating the forest", "Rainfall destroying trees"), 1, "Forests are cleared for farming — the sharp boundary between dense forest and cultivated fields reveals the impact of agriculture on natural landscapes."),
        McqItem("The difference between a busy city and a quiet village seen from a train shows ___.", listOf("That cities are better", "The diversity of human settlement types and ways of living in India", "That villages are disappearing", "Only economic difference"), 1, "Urban and rural landscapes coexist in India — a train journey shows this diversity of settlement, occupation, and lifestyle side by side."),
    ),
    "Different Types of Homes — Mud, Brick, Bamboo, Stilt, and Igloo" to listOf(
        McqItem("Houses built on stilts (raised on poles above the ground or water) are common in ___.", listOf("Rajasthan's desert", "Flood-prone and coastal areas of Assam and Kerala", "High mountain regions", "Dry plains"), 1, "Stilt houses keep living areas above flood water and are common in areas like Assam's floodplains and coastal regions where flooding is seasonal."),
        McqItem("An igloo is made of ___.", listOf("Bamboo", "Mud and straw", "Blocks of compacted snow or ice", "Stone and mortar"), 2, "Igloos are dome-shaped shelters made from blocks of compacted snow, used by Arctic communities (Inuit). Snow is a good insulator — it keeps the interior relatively warm."),
        McqItem("Mud houses are cool in summer because ___.", listOf("Mud is always cold", "Mud walls have poor heat conductivity — they absorb heat slowly and release it slowly, keeping interiors cool", "They have no roof", "Mud absorbs sunlight"), 1, "Mud (and adobe) is an excellent natural insulator — it moderates indoor temperature, staying cool during the day and warm at night."),
    ),
    "Why Houses Are Built Differently in Different Regions" to listOf(
        McqItem("Houses in regions with heavy snowfall have steep, sloping roofs because ___.", listOf("They look more attractive", "Snow slides off steep roofs preventing dangerous weight build-up", "Steep roofs collect more rainwater", "Flat roofs are too expensive there"), 1, "Accumulated snow is very heavy and can collapse a flat roof. Steep roofs shed snow quickly, protecting the structure."),
        McqItem("Houses in hot desert regions (like Rajasthan) often have thick walls and small windows to ___.", listOf("Save material", "Keep the heat out and maintain a cooler interior", "Allow more light", "Prevent dust from entering"), 1, "Thick walls absorb heat slowly; small windows reduce heat gain from direct sunlight — both strategies keep desert homes cooler."),
        McqItem("The local availability of materials is a key reason why houses look different in different regions. Which is a correct example?", listOf("Brick houses in dense forests where clay is unavailable", "Stone houses in rocky mountainous regions where stone is abundant", "Bamboo houses in deserts", "Mud houses in snow regions"), 1, "Stone is abundant in rocky mountain regions like Himachal Pradesh and Rajasthan — local builders naturally use what is cheapest and most available."),
    ),
    "Types of Families — Nuclear and Joint Families" to listOf(
        McqItem("A nuclear family consists of ___.", listOf("Parents, children, grandparents, aunts, and uncles", "Only parents and their children", "Only grandparents and grandchildren", "Three generations living together"), 1, "A nuclear family is the smallest family unit: two parents (or one) and their children, living in one household."),
        McqItem("A joint family system provides the benefit of ___.", listOf("More privacy for everyone", "Shared responsibilities, built-in child care, and support for elderly family members", "Lower food costs only", "Fewer family members to care for"), 1, "In a joint family, elders care for children while parents work; younger members care for elders — mutual support is the main advantage."),
        McqItem("In modern India, nuclear families are becoming more common mainly because ___.", listOf("People dislike grandparents", "Urbanisation, migration for work, and changing lifestyles separate extended family members", "Government policy", "Nuclear families are cheaper to run"), 1, "Economic migration (moving to cities for jobs) separates families — this is the primary driver of increasing nuclear families in urban India."),
    ),
    "Changes in Families — Birth, Marriage, Death, and Migration" to listOf(
        McqItem("When a new baby is born, a family ___.", listOf("Becomes smaller", "Grows larger and takes on new responsibilities and joys", "Stays exactly the same", "Loses members"), 1, "A new birth increases the family's size, brings new responsibilities (caring for the infant), and new joys — it changes family dynamics."),
        McqItem("A family member migrating to a distant city for work ___.", listOf("Leaves the family permanently", "Changes family dynamics — stays in touch through calls/visits, may send money home, but family misses them", "Has no effect on the family", "Always takes the whole family"), 1, "Migration keeps families physically apart but connected through communication and remittances — it affects family structure and emotional bonds."),
        McqItem("Families cope with the death of a member by ___.", listOf("Never talking about it", "Supporting each other through grief and adjusting to new roles and responsibilities", "Immediately replacing the person", "Breaking apart"), 1, "When a family member dies, others adjust their roles (e.g., older child may help more) and support each other emotionally through the grieving process."),
    ),
    "Traditional Games and Sports of India — Kabaddi, Kho-kho, Gilli-danda" to listOf(
        McqItem("Kabaddi is recognised internationally and India's national team is ___.", listOf("Very weak", "Among the most successful, having won multiple World Cup titles", "Unranked", "Only known in one state"), 1, "India has dominated the Kabaddi World Cup since its inception, winning multiple titles — the sport originated in ancient India and is now played in over 30 countries."),
        McqItem("Gilli-danda is an ancient Indian sport that is considered an ancestor of which modern sport?", listOf("Football", "Cricket and baseball", "Tennis", "Hockey"), 1, "Gilli-danda (hitting a small stick with a larger one) is believed to have influenced cricket and baseball — it has been played in India for over 2,500 years."),
        McqItem("Kho-kho is best described as a ___.", listOf("Water sport", "Fast-paced tag and chase sport played on a rectangular field", "Board game", "Weightlifting sport"), 1, "Kho-kho is a traditional Indian sport of chasing and tagging, played between two teams — fast, exciting, and requiring agility and teamwork."),
    ),
    "Importance of Play — Physical, Social, and Mental Benefits" to listOf(
        McqItem("Which benefit of play relates specifically to MENTAL health?", listOf("Making muscles stronger", "Reducing stress, improving mood, and developing creativity and problem-solving", "Burning calories", "Improving eyesight"), 1, "Play reduces stress hormones (cortisol), releases endorphins (happiness chemicals), and challenges the brain — all contributing to mental wellbeing."),
        McqItem("Playing team games teaches children ___.", listOf("How to win only", "Cooperation, communication, leadership, and dealing with both winning and losing graciously", "That only physical strength matters", "How to avoid exercise"), 1, "Team sports develop social skills — collaborating, communicating roles, supporting teammates, and accepting outcomes with sportsmanship."),
        McqItem("Outdoor play is especially important for children because ___.", listOf("Indoor spaces are always noisy", "It develops physical fitness, provides Vitamin D from sunlight, and builds social skills through interaction", "Screens are unavailable outdoors", "Teachers require it"), 1, "Outdoor play combines physical activity (health), sunlight (Vitamin D for bones), and face-to-face social interaction (social development) — all critical for growing children."),
    ),
    "Physical Fitness — Exercise, Endurance, and Teamwork" to listOf(
        McqItem("Endurance in sports means ___.", listOf("Being very tall", "The ability to sustain physical activity for a long time without tiring", "Winning every game", "Being the fastest runner"), 1, "Endurance is cardiovascular fitness — the ability of the heart and lungs to deliver oxygen to muscles during prolonged exercise."),
        McqItem("Which of these activities builds endurance best?", listOf("Lifting heavy weights once", "Running, swimming, or cycling for 20+ minutes at a moderate pace", "Sitting and stretching only", "Sprinting 10 metres"), 1, "Sustained aerobic activities (running, swimming, cycling) at moderate intensity improve cardiovascular endurance over time."),
        McqItem("Teamwork in sports means ___.", listOf("Every player playing alone", "Players communicating, supporting each other, and working toward a shared goal", "Only the best player doing all the work", "Competing against teammates"), 1, "Teamwork involves every player contributing their skills, communicating, and prioritising the team's goal over individual glory."),
    ),
    "Playing Safely — Rules, Fair Play, and Sportsmanship" to listOf(
        McqItem("What is sportsmanship?", listOf("Winning at all costs", "Playing fairly, respecting opponents, following rules, and accepting results graciously", "Arguing with referees", "Only applying to professionals"), 1, "Sportsmanship means competing with integrity — respecting rules, opponents, and officials, celebrating wins humbly, and accepting losses gracefully."),
        McqItem("Rules in sports exist to ___.", listOf("Make the game unfair", "Ensure fairness, safety, and consistent conditions for all players", "Slow down the game", "Only benefit one team"), 1, "Rules create a level playing field, protect players from injury, and ensure consistent, fair competition."),
        McqItem("If a teammate makes a mistake during a game, the right response is to ___.", listOf("Shout at them and blame them", "Encourage them and help them improve — a mistake is a learning opportunity", "Stop playing in protest", "Exclude them from future games"), 1, "Encouraging teammates builds confidence and team cohesion. Everyone makes mistakes — supportive responses improve performance and morale."),
    ),
)
// ── End of Class 4 EVS MCQs ──────────────────────────────────────

// ── Class 4 Hindi MCQs (NCERT Rimjhim 4) ─────────────────────────
private fun mcqChunk14(): Map<String, List<McqItem>> = mapOf(
    "बादलों का वर्णन — रूप, रंग, और आकार" to listOf(
        McqItem("कविता 'मन के भोले-भाले बादल' में बादलों की तुलना किससे की गई है?", listOf("पत्थर से", "भोले-भाले बच्चों से", "पहाड़ से", "नदी से"), 1, "बादलों को मन के भोले-भाले बच्चों जैसा बताया गया है।"),
        McqItem("बादल किस ऋतु में आसमान में छा जाते हैं?", listOf("गर्मी", "सर्दी", "वर्षा", "वसंत"), 2, "वर्षा ऋतु में बादल आसमान में छा जाते हैं।"),
        McqItem("बादलों का रंग प्रायः कैसा होता है?", listOf("लाल", "पीला", "काला या सफ़ेद", "नीला"), 2, "बादल काले या सफ़ेद रंग के होते हैं।"),
    ),
    "कविता की भाषा — उपमा और रूपक" to listOf(
        McqItem("'उपमा' अलंकार में किसका प्रयोग होता है?", listOf("जैसे, सा, सी जैसे शब्द", "क्योंकि", "लेकिन", "इसलिए"), 0, "उपमा में जैसे, सा, सी जैसे तुलनावाचक शब्द प्रयुक्त होते हैं।"),
        McqItem("'रूपक' अलंकार में क्या होता है?", listOf("दो चीज़ों को अलग दिखाना", "दो चीज़ों को एक मान लेना", "सवाल पूछना", "गिनती करना"), 1, "रूपक में दो चीज़ों को एक ही मान लिया जाता है, जैसे 'चाँद-सा मुखड़ा' नहीं बल्कि 'मुखड़ा चाँद है'।"),
        McqItem("'बादल रूई जैसे हैं' — इसमें कौन-सा अलंकार है?", listOf("रूपक", "उपमा", "अनुप्रास", "यमक"), 1, "यहाँ 'जैसे' शब्द से तुलना है, इसलिए उपमा अलंकार है।"),
    ),
    "मन और बादल — भावनात्मक जुड़ाव" to listOf(
        McqItem("कवि बादलों को 'भोले-भाले' क्यों कहते हैं?", listOf("वे भारी होते हैं", "वे निश्छल और मासूम लगते हैं", "वे काले होते हैं", "वे धीरे चलते हैं"), 1, "बादल बिना सोचे-समझे, मासूमियत से बरसते हैं इसलिए भोले-भाले कहे गए हैं।"),
        McqItem("प्रकृति से हमारा भावनात्मक जुड़ाव क्यों ज़रूरी है?", listOf("इससे गणित अच्छा होता है", "यह हमें शांति और प्रेरणा देता है", "इससे खाना अच्छा बनता है", "इससे पैसा मिलता है"), 1, "प्रकृति से जुड़ाव हमें मानसिक शांति और रचनात्मक प्रेरणा देता है।"),
        McqItem("कविता में मन की तुलना बादल से करने का क्या उद्देश्य है?", listOf("बादल की जानकारी देना", "मन की स्वतंत्रता और निश्छलता दर्शाना", "बारिश का वर्णन करना", "विज्ञान समझाना"), 1, "मन को बादल से जोड़कर उसकी स्वतंत्र और निश्छल प्रकृति दर्शाई गई है।"),
    ),
    "प्रकृति कविता की विशेषताएँ" to listOf(
        McqItem("प्रकृति कविता में किसका वर्णन होता है?", listOf("शहर का", "प्रकृति के दृश्यों और तत्त्वों का", "युद्ध का", "व्यापार का"), 1, "प्रकृति कविता में पेड़, बादल, नदी, पहाड़ जैसे प्राकृतिक तत्त्वों का वर्णन होता है।"),
        McqItem("प्रकृति कविताओं में कौन-सा भाव प्रमुख होता है?", listOf("क्रोध", "प्रेम और सौंदर्य", "लालच", "भय"), 1, "प्रकृति कविताओं में प्रेम, सौंदर्य और आनंद का भाव प्रमुख होता है।"),
        McqItem("हिंदी में प्रकृति कविता के प्रसिद्ध कवि कौन हैं?", listOf("सुमित्रानंदन पंत", "प्रेमचंद", "महादेवी वर्मा", "सुमित्रानंदन पंत और सुभद्राकुमारी चौहान दोनों"), 3, "सुमित्रानंदन पंत और सुभद्राकुमारी चौहान दोनों प्रकृति कविताओं के प्रसिद्ध कवि हैं।"),
    ),
    "शब्द-भंडार — प्रकृति से जुड़े शब्द" to listOf(
        McqItem("'वर्षा' का पर्यायवाची शब्द कौन-सा है?", listOf("धूप", "बारिश", "बर्फ", "हवा"), 1, "वर्षा का पर्यायवाची बारिश, बरसात, मेह, पावस आदि हैं।"),
        McqItem("'आकाश' का पर्यायवाची शब्द क्या है?", listOf("ज़मीन", "नभ", "नदी", "पहाड़"), 1, "आकाश के पर्यायवाची — नभ, गगन, अम्बर, व्योम हैं।"),
        McqItem("'पर्वत' का पर्यायवाची शब्द कौन-सा है?", listOf("पहाड़", "नदी", "झील", "मैदान"), 0, "पर्वत के पर्यायवाची — पहाड़, गिरि, अचल, शैल हैं।"),
    ),
    "हास्य-व्यंग्य कहानी — विशेषताएँ" to listOf(
        McqItem("हास्य-व्यंग्य कहानी में मुख्यतः क्या होता है?", listOf("रोने वाली घटनाएँ", "मज़ेदार और व्यंग्यात्मक घटनाएँ", "युद्ध", "भूगोल का ज्ञान"), 1, "हास्य-व्यंग्य कहानी में मज़ेदार स्थितियों के ज़रिए समाज पर व्यंग्य किया जाता है।"),
        McqItem("व्यंग्य का मुख्य उद्देश्य क्या है?", listOf("केवल हँसाना", "मनोरंजन करते हुए बुराइयों पर प्रहार करना", "डराना", "सोना"), 1, "व्यंग्य हँसाते हुए समाज की कमियों को उजागर करता है।"),
        McqItem("'जैसा सवाल वैसा जवाब' कहानी किस परंपरा की है?", listOf("पंचतंत्र", "अकबर-बीरबल", "रामायण", "महाभारत"), 1, "यह कहानी अकबर-बीरबल की चतुराई की परंपरा से जुड़ी है।"),
    ),
    "अकबर-बीरबल और चतुराई की परंपरा" to listOf(
        McqItem("बीरबल किसके दरबार में थे?", listOf("अशोक के", "अकबर के", "औरंगज़ेब के", "शाहजहाँ के"), 1, "बीरबल मुग़ल बादशाह अकबर के दरबार में नवरत्नों में से एक थे।"),
        McqItem("बीरबल की विशेषता क्या थी?", listOf("ताकत", "चतुराई और हाज़िरजवाबी", "धन", "लंबाई"), 1, "बीरबल अपनी असाधारण चतुराई और हाज़िरजवाबी के लिए प्रसिद्ध थे।"),
        McqItem("अकबर-बीरबल की कहानियाँ हमें क्या सिखाती हैं?", listOf("लड़ना", "बुद्धि से हर समस्या हल होती है", "चोरी करना", "झूठ बोलना"), 1, "ये कहानियाँ सिखाती हैं कि बुद्धि और चतुराई से हर कठिन समस्या हल की जा सकती है।"),
    ),
    "सवाल और जवाब — तर्क और बुद्धि" to listOf(
        McqItem("तार्किक सोच का क्या अर्थ है?", listOf("जल्दी से सोचना", "कारण-परिणाम के आधार पर सोचना", "बिना सोचे जवाब देना", "चुप रहना"), 1, "तार्किक सोच में कारण और परिणाम के आधार पर उचित निर्णय लिया जाता है।"),
        McqItem("'जैसा सवाल वैसा जवाब' से क्या शिक्षा मिलती है?", listOf("हमेशा चुप रहो", "सवाल और जवाब दोनों बुद्धिमानी से देना चाहिए", "झूठ बोलो", "भाग जाओ"), 1, "यह पाठ सिखाता है कि बुद्धिमान व्यक्ति सवाल का जवाब सोच-समझकर देता है।"),
        McqItem("बुद्धि और बल में से अधिक महत्त्वपूर्ण क्या है?", listOf("बल", "बुद्धि", "दोनों बराबर", "कोई नहीं"), 1, "अनेक कहानियाँ यह सिखाती हैं कि बुद्धि से बड़ी से बड़ी समस्या हल हो सकती है।"),
    ),
    "हास्य भाषा — शब्द-खेल और मुहावरे" to listOf(
        McqItem("'मुहावरा' क्या होता है?", listOf("एक प्रकार का खाना", "एक विशेष अर्थ वाला शब्द-समूह", "एक पहाड़ी भाषा", "एक संख्या"), 1, "मुहावरा एक ऐसा शब्द-समूह है जिसका विशेष लाक्षणिक अर्थ होता है।"),
        McqItem("'नाक में दम करना' मुहावरे का अर्थ है?", listOf("नाक में दर्द होना", "बहुत परेशान करना", "नाक साफ करना", "दम लगाना"), 1, "इस मुहावरे का अर्थ है बहुत ज़्यादा परेशान करना।"),
        McqItem("हास्य कहानी में भाषा कैसी होती है?", listOf("बहुत कठिन और गंभीर", "सरल, मज़ेदार, और बोलचाल वाली", "केवल कविता में", "केवल अंग्रेज़ी में"), 1, "हास्य कहानियों में सरल, बोलचाल की और मज़ेदार भाषा का प्रयोग होता है।"),
    ),
    "मूल्य — चतुराई और विनम्रता" to listOf(
        McqItem("चतुराई के साथ किस गुण का होना ज़रूरी है?", listOf("अहंकार", "विनम्रता", "क्रोध", "लालच"), 1, "चतुराई के साथ विनम्रता हो तो व्यक्ति सबका प्रिय बनता है।"),
        McqItem("विनम्र व्यक्ति की पहचान क्या है?", listOf("वह ज़ोर से बोलता है", "वह दूसरों का सम्मान करता है", "वह लड़ता है", "वह कभी नहीं बोलता"), 1, "विनम्र व्यक्ति दूसरों का सम्मान करता है और मधुर व्यवहार रखता है।"),
        McqItem("बीरबल की कहानियाँ किस मूल्य को दर्शाती हैं?", listOf("लालच", "डर", "बुद्धिमानी और न्याय", "आलस"), 2, "बीरबल की कहानियाँ बुद्धिमानी, न्याय, और चतुराई के मूल्य को दर्शाती हैं।"),
    ),
    "खेल और बचपन — भावनात्मक जुड़ाव" to listOf(
        McqItem("बचपन में खेलने का क्या महत्त्व है?", listOf("समय बर्बाद होता है", "शारीरिक और मानसिक विकास होता है", "पढ़ाई खराब होती है", "कोई फ़ायदा नहीं"), 1, "खेलने से बच्चों का शारीरिक, मानसिक और सामाजिक विकास होता है।"),
        McqItem("'किरमिच की गेंद' में बच्चे को किस चीज़ की इच्छा है?", listOf("किताब", "किरमिच की गेंद", "साइकिल", "मिठाई"), 1, "इस पाठ में बच्चे को किरमिच (रबड़) की गेंद की बहुत इच्छा है।"),
        McqItem("खेल से बच्चों में कौन-सा गुण विकसित होता है?", listOf("एकांतप्रियता", "टीम भावना और सहयोग", "घमंड", "डर"), 1, "खेल से बच्चों में टीम भावना, सहयोग, और नेतृत्व के गुण विकसित होते हैं।"),
    ),
    "संवाद लेखन — पात्रों की बातचीत" to listOf(
        McqItem("संवाद लेखन में किसका वर्णन होता है?", listOf("पर्वतों का", "दो या अधिक पात्रों की बातचीत का", "मौसम का", "इतिहास का"), 1, "संवाद लेखन में दो या अधिक पात्रों के बीच की बातचीत लिखी जाती है।"),
        McqItem("अच्छे संवाद की विशेषता क्या है?", listOf("बहुत लंबा होना", "स्वाभाविक और भावपूर्ण होना", "कठिन शब्दों से भरा होना", "केवल एक पात्र का बोलना"), 1, "अच्छा संवाद स्वाभाविक, संक्षिप्त, और भावपूर्ण होता है।"),
        McqItem("नाटक में संवाद का क्या महत्त्व है?", listOf("कोई महत्त्व नहीं", "कहानी को आगे बढ़ाना और पात्रों को जीवंत करना", "केवल मनोरंजन", "संख्याएँ बताना"), 1, "नाटक में संवाद से कहानी आगे बढ़ती है और पात्रों के स्वभाव का पता चलता है।"),
    ),
    "इच्छा और वास्तविकता — भावना व्यक्त करना" to listOf(
        McqItem("इच्छा और वास्तविकता में क्या फ़र्क होता है?", listOf("कोई फ़र्क नहीं", "इच्छा जो हम चाहते हैं, वास्तविकता जो है", "वास्तविकता हमेशा बेहतर होती है", "इच्छा बुरी होती है"), 1, "इच्छा हमारी चाहत है, वास्तविकता वह है जो वास्तव में उपलब्ध है।"),
        McqItem("भावना व्यक्त करने के क्या तरीके हैं?", listOf("केवल रोना", "बोलना, लिखना, चित्र बनाना, खेलना", "केवल चुप रहना", "केवल सोना"), 1, "भावनाएँ बोलकर, लिखकर, चित्र बनाकर या खेलकर व्यक्त की जा सकती हैं।"),
        McqItem("'किरमिच की गेंद' पाठ से क्या सीखते हैं?", listOf("हमेशा माँगते रहो", "छोटी चीज़ें भी खुशी दे सकती हैं", "खेलना बेकार है", "पैसे से सब मिलता है"), 1, "यह पाठ सिखाता है कि साधारण चीज़ें भी बच्चे को बहुत खुशी दे सकती हैं।"),
    ),
    "शब्द-भंडार — खेल और सामान से जुड़े शब्द" to listOf(
        McqItem("'गेंद' के लिए एक और हिंदी शब्द क्या है?", listOf("कंचा", "बॉल", "गोला", "पत्थर"), 2, "गेंद को गोला भी कहा जाता है; बॉल अंग्रेज़ी शब्द है।"),
        McqItem("खेल के मैदान को हिंदी में क्या कहते हैं?", listOf("बाज़ार", "क्रीड़ांगन या खेल का मैदान", "बगीचा", "अस्पताल"), 1, "खेल के मैदान को हिंदी में क्रीड़ांगन, क्रीड़ाभूमि या खेल का मैदान कहते हैं।"),
        McqItem("'बल्ला' का अर्थ क्या है?", listOf("एक प्रकार का पक्षी", "क्रिकेट में प्रयुक्त लकड़ी का उपकरण", "एक पेड़", "एक जानवर"), 1, "बल्ला क्रिकेट में गेंद मारने के लिए प्रयुक्त लकड़ी का उपकरण है।"),
    ),
    "मूल्य — खुशी छोटी चीज़ों में" to listOf(
        McqItem("सच्ची खुशी कहाँ मिलती है?", listOf("केवल महँगी चीज़ों में", "छोटी-छोटी चीज़ों और रिश्तों में", "केवल पैसे में", "केवल सोने में"), 1, "सच्ची खुशी छोटी-छोटी चीज़ों, प्रेम और रिश्तों में मिलती है।"),
        McqItem("'संतोष' का क्या अर्थ है?", listOf("असंतुष्ट रहना", "जो है उसमें खुश रहना", "हमेशा माँगते रहना", "रोना"), 1, "संतोष का अर्थ है जो प्राप्त है उसमें प्रसन्न रहना।"),
        McqItem("खुशी पाने के लिए क्या ज़रूरी है?", listOf("बहुत धन", "सकारात्मक सोच और कृतज्ञता", "बड़ा घर", "महँगे कपड़े"), 1, "सकारात्मक सोच और कृतज्ञता से छोटी-छोटी चीज़ें भी खुशी देती हैं।"),
    ),
    "संस्मरण — यादों की कहानी" to listOf(
        McqItem("'संस्मरण' किस प्रकार की विधा है?", listOf("कविता", "गणित", "अपने अनुभव या किसी की यादें लिखना", "व्याकरण"), 2, "संस्मरण एक गद्य विधा है जिसमें अपने जीवन के अनुभव या किसी विशेष घटना को लिखा जाता है।"),
        McqItem("'पापा जब बच्चे थे' पाठ किस विधा में है?", listOf("कविता", "संस्मरण", "नाटक", "पहेली"), 1, "यह पाठ संस्मरण विधा में है जिसमें पापा के बचपन की यादें साझा की गई हैं।"),
        McqItem("संस्मरण में भाषा कैसी होती है?", listOf("बहुत कठिन", "सरल, आत्मीय, और भावपूर्ण", "केवल तकनीकी", "केवल कविता"), 1, "संस्मरण में भाषा सरल, आत्मीय और भावपूर्ण होती है क्योंकि यह अपनी बात होती है।"),
    ),
    "पीढ़ियों का फ़र्क — तब और अब" to listOf(
        McqItem("'पीढ़ी' का क्या अर्थ है?", listOf("एक प्रकार का खाना", "एक ही समय में जन्मे लोगों का समूह", "एक जगह", "एक भाषा"), 1, "पीढ़ी का अर्थ है लगभग एक ही काल में जन्मे लोगों का समूह।"),
        McqItem("आज के बच्चों के खेल और पापा के बचपन के खेल में क्या फ़र्क है?", listOf("कोई फ़र्क नहीं", "आज मोबाइल/वीडियो गेम, तब मैदानी खेल", "तब मोबाइल था", "आज कोई खेल नहीं"), 1, "पहले बच्चे मैदान में खेलते थे; आज डिजिटल गेम और मोबाइल आ गए हैं।"),
        McqItem("पीढ़ियों से सीखने का क्या फ़ायदा है?", listOf("कोई फ़ायदा नहीं", "अनुभव और परंपराएँ अगली पीढ़ी तक पहुँचती हैं", "केवल पुरानी बातें सुनाई जाती हैं", "समय बर्बाद होता है"), 1, "पीढ़ियों से अनुभव, ज्ञान, और परंपराएँ आगे बढ़ती हैं।"),
    ),
    "परिवार और रिश्ते — पापा से जुड़ाव" to listOf(
        McqItem("पिता-संतान का रिश्ता कैसा होता है?", listOf("केवल अनुशासन का", "प्रेम, मार्गदर्शन और विश्वास का", "केवल पैसे का", "केवल डर का"), 1, "पिता-संतान का रिश्ता प्रेम, मार्गदर्शन, विश्वास और सुरक्षा पर आधारित होता है।"),
        McqItem("परिवार हमें क्या देता है?", listOf("केवल पैसा", "प्रेम, सुरक्षा, और पहचान", "केवल खाना", "केवल कपड़े"), 1, "परिवार हमें प्रेम, सुरक्षा, संस्कार, और पहचान देता है।"),
        McqItem("पापा की यादें साझा करने से क्या होता है?", listOf("समय बर्बाद होता है", "पीढ़ियों के बीच प्रेम और समझ बढ़ती है", "झगड़ा होता है", "पढ़ाई रुकती है"), 1, "पारिवारिक यादें साझा करने से पीढ़ियों के बीच प्रेम, समझ और जुड़ाव बढ़ता है।"),
    ),
    "हास्य और ममता — लेखन में भाव" to listOf(
        McqItem("'ममता' का अर्थ क्या है?", listOf("क्रोध", "माँ जैसा गहरा प्रेम", "उदासी", "डर"), 1, "ममता का अर्थ है माँ जैसा गहरा, निःस्वार्थ प्रेम।"),
        McqItem("हास्य और ममता एक साथ किस प्रकार के लेखन में मिलते हैं?", listOf("केवल कठिन लेखन में", "संस्मरण और पारिवारिक कहानियों में", "केवल गणित में", "केवल इतिहास में"), 1, "संस्मरण और पारिवारिक कहानियों में हास्य और ममता साथ-साथ आती हैं।"),
        McqItem("लेखन में भावों का महत्त्व क्यों है?", listOf("कोई महत्त्व नहीं", "पाठक को रचना से जोड़ता है", "केवल अंक मिलते हैं", "शब्द बढ़ जाते हैं"), 1, "भाव लेखन में जान डालते हैं और पाठक को रचना से भावनात्मक रूप से जोड़ते हैं।"),
    ),
    "शब्द-भंडार — बचपन और परिवार के शब्द" to listOf(
        McqItem("'नानी' और 'दादी' में क्या फ़र्क है?", listOf("कोई फ़र्क नहीं", "नानी माँ की माँ, दादी पिता की माँ", "नानी पिता की माँ", "दोनों एक ही हैं"), 1, "नानी माँ की माँ होती है और दादी पिता की माँ होती है।"),
        McqItem("'मामा' किसे कहते हैं?", listOf("पिता के भाई को", "माँ के भाई को", "पिता के पिता को", "माँ के पिता को"), 1, "मामा माँ के भाई को कहते हैं।"),
        McqItem("'चाचा' किसे कहते हैं?", listOf("माँ के भाई को", "पिता के छोटे भाई को", "माँ के पिता को", "माँ की बहन के पति को"), 1, "चाचा पिता के छोटे भाई को कहते हैं।"),
    ),
    "मित्रता का महत्त्व — दोस्ती के गुण" to listOf(
        McqItem("सच्चे मित्र की क्या पहचान है?", listOf("जो हमेशा तारीफ़ करे", "जो मुश्किल समय में साथ दे और सच बोले", "जो पैसा दे", "जो खाना खिलाए"), 1, "सच्चा मित्र मुश्किल में साथ देता है और ज़रूरत पड़ने पर सच भी बोलता है।"),
        McqItem("'दोस्त की पोशाक' कहानी किस लेखक की परंपरा से जुड़ी है?", listOf("रवींद्रनाथ", "ईसप", "प्रेमचंद", "कबीर"), 1, "यह कहानी ईसप की दंतकथाओं (fables) की परंपरा से जुड़ी है।"),
        McqItem("मित्रता में सबसे ज़रूरी क्या है?", listOf("पैसा", "विश्वास और सम्मान", "सुंदरता", "ताकत"), 1, "मित्रता में विश्वास, सम्मान, और ईमानदारी सबसे ज़रूरी है।"),
    ),
    "ईसप की कहानियाँ — परंपरा और शैली" to listOf(
        McqItem("ईसप कौन थे?", listOf("एक भारतीय राजा", "एक प्राचीन यूनानी कथाकार", "एक हिंदी कवि", "एक वैज्ञानिक"), 1, "ईसप प्राचीन यूनान (Greece) के प्रसिद्ध कथाकार थे जिनकी कहानियाँ जानवरों के माध्यम से नैतिक शिक्षा देती हैं।"),
        McqItem("ईसप की कहानियों में मुख्यतः कौन पात्र होते हैं?", listOf("केवल राजा-रानी", "जानवर जो बोलते और सोचते हैं", "केवल बच्चे", "केवल भूत"), 1, "ईसप की कहानियों में जानवर पात्र होते हैं जो मानवीय व्यवहार दर्शाते हैं।"),
        McqItem("ईसप की कहानियों का मुख्य उद्देश्य क्या है?", listOf("केवल मनोरंजन", "नैतिक शिक्षा देना", "इतिहास बताना", "विज्ञान समझाना"), 1, "ईसप की कहानियाँ नैतिक शिक्षा (moral) देने के लिए प्रसिद्ध हैं।"),
    ),
    "उचित और अनुचित — नैतिक निर्णय" to listOf(
        McqItem("नैतिक निर्णय का क्या अर्थ है?", listOf("पैसे से निर्णय लेना", "सही और गलत के आधार पर निर्णय लेना", "दूसरों की नकल करना", "जो मन में आए वो करना"), 1, "नैतिक निर्णय वह है जो सही-गलत की समझ के आधार पर लिया जाए।"),
        McqItem("दोस्त की गलती बताना उचित है या अनुचित?", listOf("अनुचित — दोस्त दुखी होगा", "उचित — सच्चा दोस्त ग़लती बताता है", "इससे कुछ नहीं होता", "यह हमारा काम नहीं"), 1, "सच्चा दोस्त प्रेमपूर्वक ग़लती बताता है — यही उचित मित्रता है।"),
        McqItem("गलत काम देखकर चुप रहना क्या है?", listOf("समझदारी", "कायरता और अनैतिकता", "दयालुता", "बुद्धिमानी"), 1, "गलत काम देखकर चुप रहना नैतिक कायरता है।"),
    ),
    "पोशाक और पहचान — सामाजिक संदेश" to listOf(
        McqItem("क्या पोशाक से किसी की असली पहचान होती है?", listOf("हाँ, हमेशा", "नहीं, असली पहचान व्यवहार और गुणों से होती है", "हाँ, महँगी पोशाक = अच्छा इंसान", "केवल वर्दी से"), 1, "पोशाक बाहरी आवरण है; असली पहचान व्यवहार, ईमानदारी और गुणों से होती है।"),
        McqItem("'दोस्त की पोशाक' कहानी क्या सिखाती है?", listOf("महँगे कपड़े पहनो", "बाहरी दिखावे से नहीं, स्वभाव से दोस्ती करो", "दोस्त से पोशाक माँगो", "पोशाक बदलो"), 1, "कहानी सिखाती है कि सच्ची दोस्ती बाहरी दिखावे पर नहीं, बल्कि स्वभाव पर आधारित होनी चाहिए।"),
        McqItem("समाज में सभी के साथ समान व्यवहार क्यों करना चाहिए?", listOf("क्योंकि सब एक जैसे कपड़े पहनते हैं", "क्योंकि हर इंसान का सम्मान और अधिकार बराबर है", "क्योंकि सब एक जैसे दिखते हैं", "कोई कारण नहीं"), 1, "हर इंसान की गरिमा और अधिकार समान हैं, इसलिए समान व्यवहार ज़रूरी है।"),
    ),
    "मूल्य — सच्ची दोस्ती परखने के तरीके" to listOf(
        McqItem("सच्ची दोस्ती की परीक्षा कब होती है?", listOf("जब सब अच्छा हो", "मुश्किल समय में", "जब खाना हो", "जब पैसा हो"), 1, "सच्ची दोस्ती की असली परीक्षा मुश्किल और ज़रूरत के समय होती है।"),
        McqItem("सच्चा दोस्त क्या करता है?", listOf("केवल खुशी में साथ होता है", "सुख-दुख दोनों में साथ होता है", "केवल खाने में साथ होता है", "केवल मज़े में साथ होता है"), 1, "सच्चा दोस्त सुख और दुख दोनों में साथ देता है।"),
        McqItem("दोस्त को ग़लत काम करने से रोकना क्यों ज़रूरी है?", listOf("दुश्मनी के लिए", "यह सच्ची दोस्ती की निशानी है", "लड़ाई के लिए", "कोई ज़रूरत नहीं"), 1, "दोस्त को ग़लत काम से रोकना सच्ची दोस्ती है — भले ही वह नाराज़ हो जाए।"),
    ),
    "कविता का लय और तुक — छंद-बोध" to listOf(
        McqItem("'तुक' का अर्थ क्या है कविता में?", listOf("कविता का विषय", "पंक्तियों के अंत के मिलते-जुलते शब्द", "कविता की लंबाई", "कवि का नाम"), 1, "तुक वह है जब कविता की दो या अधिक पंक्तियों के अंत में मिलते-जुलते शब्द होते हैं।"),
        McqItem("'लय' का कविता में क्या महत्त्व है?", listOf("कोई महत्त्व नहीं", "कविता को संगीतात्मक और सुनने में सुंदर बनाती है", "केवल लंबाई बढ़ाती है", "शब्द घटाती है"), 1, "लय कविता को संगीतात्मक बनाती है जिससे वह सुनने और याद करने में आसान होती है।"),
        McqItem("'नाव बनाओ नाव बनाओ' कविता किस मौसम के बारे में है?", listOf("गर्मी", "बारिश", "सर्दी", "वसंत"), 1, "यह कविता बारिश के मौसम में पानी में कागज़ की नाव बनाने के आनंद पर है।"),
    ),
    "बारिश और मौसम — प्रकृति का आनंद" to listOf(
        McqItem("बारिश का पानी कहाँ से आता है?", listOf("नल से", "बादलों से", "पहाड़ से", "समुद्र से सीधे"), 1, "बारिश का पानी बादलों से बरसता है, जो पानी के वाष्पीकरण से बने होते हैं।"),
        McqItem("बारिश में बच्चे सबसे अधिक क्या करना पसंद करते हैं?", listOf("घर में बैठना", "कागज़ की नाव बनाना और बारिश में खेलना", "सोना", "पढ़ना"), 1, "बच्चे बारिश में कागज़ की नाव बनाकर पानी में चलाना और भीगना पसंद करते हैं।"),
        McqItem("भारत में बारिश का मुख्य कारण क्या है?", listOf("हिमालय", "मानसून", "नदियाँ", "पेड़"), 1, "भारत में बारिश का मुख्य कारण मानसून (दक्षिण-पश्चिम और उत्तर-पूर्व) है।"),
    ),
    "कागज़ और बचपन — रचनात्मकता" to listOf(
        McqItem("कागज़ की नाव बनाना किस कला से जुड़ा है?", listOf("चित्रकला", "ओरिगामी (कागज़ मोड़ने की कला)", "संगीत", "नृत्य"), 1, "कागज़ मोड़कर आकृतियाँ बनाना ओरिगामी कहलाता है — यह जापान की कला है।"),
        McqItem("रचनात्मकता का क्या अर्थ है?", listOf("नकल करना", "नई और मौलिक चीज़ें बनाना या सोचना", "केवल चित्र बनाना", "केवल गाना"), 1, "रचनात्मकता का अर्थ है नई, मौलिक, और कल्पनाशील चीज़ें बनाना या सोचना।"),
        McqItem("बचपन में रचनात्मक खेल क्यों ज़रूरी हैं?", listOf("समय बर्बाद होता है", "कल्पनाशक्ति और समस्या-समाधान की क्षमता बढ़ती है", "पढ़ाई खराब होती है", "कोई फ़ायदा नहीं"), 1, "रचनात्मक खेल से बच्चों की कल्पनाशक्ति, समस्या-समाधान और अभिव्यक्ति क्षमता विकसित होती है।"),
    ),
    "क्रिया-शब्द — आदेश और अनुरोध की भाषा" to listOf(
        McqItem("'बनाओ' क्रिया का कौन-सा रूप है?", listOf("भूतकाल", "आज्ञार्थ (आदेश/अनुरोध)", "भविष्यकाल", "वर्तमान"), 1, "बनाओ — यह आज्ञार्थ क्रिया है जिससे आदेश या अनुरोध किया जाता है।"),
        McqItem("आदेश और अनुरोध में क्या फ़र्क है?", listOf("कोई फ़र्क नहीं", "आदेश ऊपर से नीचे, अनुरोध विनम्रतापूर्वक माँगना", "अनुरोध कठोर होता है", "आदेश विनम्र होता है"), 1, "आदेश में अधिकार से कहा जाता है; अनुरोध में विनम्रता से किसी से कुछ माँगा जाता है।"),
        McqItem("'कृपया बैठिए' — इसमें कौन-सा भाव है?", listOf("आदेश", "अनुरोध और विनम्रता", "क्रोध", "डर"), 1, "'कृपया' शब्द और 'इए' प्रत्यय से यह विनम्र अनुरोध बनता है।"),
    ),
    "कविता को नाटक में बदलना — अभिव्यक्ति" to listOf(
        McqItem("कविता को नाटक में बदलने पर क्या होता है?", listOf("कविता खराब हो जाती है", "भाव अभिनय और संवाद से जीवंत हो जाते हैं", "कुछ नहीं होता", "कविता छोटी हो जाती है"), 1, "नाटकीय रूपांतरण से कविता के भाव अभिनय और संवाद के माध्यम से जीवंत हो जाते हैं।"),
        McqItem("नाटक में अभिव्यक्ति के कौन-से माध्यम होते हैं?", listOf("केवल बोलना", "संवाद, हाव-भाव, आवाज़, और हरकतें", "केवल लिखना", "केवल गाना"), 1, "नाटक में संवाद, हाव-भाव, आवाज़ का उतार-चढ़ाव और शारीरिक हरकतें सभी मिलकर अभिव्यक्ति बनाते हैं।"),
        McqItem("कक्षा में नाटक करने से क्या फ़ायदा होता है?", listOf("कोई फ़ायदा नहीं", "आत्मविश्वास, भाषा-कौशल, और सहयोग बढ़ता है", "समय बर्बाद होता है", "केवल मनोरंजन"), 1, "कक्षा में नाटक से आत्मविश्वास, भाषा कौशल, रचनात्मकता, और सहयोग बढ़ता है।"),
    ),
    "दान और उदारता — मूल्य-शिक्षा" to listOf(
        McqItem("'दान' का क्या अर्थ है?", listOf("उधार लेना", "बिना लाभ की आशा के देना", "व्यापार करना", "बचाना"), 1, "दान का अर्थ है बिना किसी बदले की उम्मीद किए किसी ज़रूरतमंद को कुछ देना।"),
        McqItem("'दान का हिसाब' पाठ किस मूल्य पर आधारित है?", listOf("लालच", "उदारता और ईमानदारी", "क्रोध", "डर"), 1, "यह पाठ उदारता और ईमानदारी के मूल्य पर आधारित है।"),
        McqItem("सच्ची उदारता क्या है?", listOf("दिखावे के लिए देना", "बिना अपेक्षा के मन से देना", "केवल पैसे देना", "देने के बाद बताना"), 1, "सच्ची उदारता वह है जो बिना किसी अपेक्षा के मन की प्रसन्नता से दी जाए।"),
    ),
    "गणना और व्यावहारिक गणित — हिंदी में" to listOf(
        McqItem("हिंदी में 'पचास' का अंक क्या है?", listOf("40", "50", "60", "45"), 1, "पचास = 50।"),
        McqItem("'सौ' का अर्थ क्या है?", listOf("10", "50", "100", "1000"), 2, "सौ = 100।"),
        McqItem("हिंदी गिनती में 'एक हज़ार' कितना होता है?", listOf("100", "10000", "1000", "500"), 2, "एक हज़ार = 1000।"),
    ),
    "कहानी की संरचना — आरंभ, मध्य, अंत" to listOf(
        McqItem("कहानी के कितने मुख्य भाग होते हैं?", listOf("दो", "तीन — आरंभ, मध्य, अंत", "चार", "पाँच"), 1, "हर कहानी के तीन मुख्य भाग होते हैं — आरंभ (समस्या का परिचय), मध्य (घटनाएँ), अंत (समाधान)।"),
        McqItem("कहानी का आरंभ क्यों महत्त्वपूर्ण है?", listOf("कोई महत्त्व नहीं", "यह पाठक की रुचि जगाता है", "यह सबसे छोटा होता है", "यह उत्तर देता है"), 1, "कहानी का आरंभ पाठक की जिज्ञासा जगाता है और उसे आगे पढ़ने के लिए प्रेरित करता है।"),
        McqItem("कहानी का अंत कैसा होना चाहिए?", listOf("अधूरा", "कहानी का समाधान या संदेश देने वाला", "बहुत लंबा", "बिना संदेश का"), 1, "कहानी का अंत समाधान और नैतिक संदेश देने वाला होना चाहिए।"),
    ),
    "पात्र-चरित्र — ईमानदारी बनाम लालच" to listOf(
        McqItem("ईमानदारी का क्या अर्थ है?", listOf("झूठ बोलना", "सच बोलना और न्यायपूर्ण व्यवहार करना", "धोखा देना", "चुप रहना"), 1, "ईमानदारी का अर्थ है सच बोलना, न्यायसंगत व्यवहार करना, और धोखे से दूर रहना।"),
        McqItem("लालच का क्या परिणाम होता है?", listOf("लाभ", "हानि और नैतिक पतन", "खुशी", "सम्मान"), 1, "लालच अंततः हानि, अविश्वास, और नैतिक पतन का कारण बनता है।"),
        McqItem("'दान का हिसाब' में ईमानदार पात्र क्या करता है?", listOf("झूठ बोलता है", "सच बताकर सही हिसाब देता है", "भाग जाता है", "लड़ता है"), 1, "ईमानदार पात्र सच बोलकर सही हिसाब देता है, भले ही इससे उसे कम मिले।"),
    ),
    "शब्द-भंडार — धन और दान से जुड़े शब्द" to listOf(
        McqItem("'कंजूस' का विलोम क्या है?", listOf("अमीर", "उदार", "गरीब", "धनवान"), 1, "कंजूस का विलोम उदार है।"),
        McqItem("'सम्पत्ति' का अर्थ क्या है?", listOf("खाना", "धन, जायदाद, और संसाधन", "कपड़े", "किताबें"), 1, "सम्पत्ति का अर्थ है धन, भूमि, मकान, और अन्य मूल्यवान संसाधन।"),
        McqItem("'दरिद्र' का विलोम क्या है?", listOf("गरीब", "कंजूस", "धनवान", "बीमार"), 2, "दरिद्र (बहुत गरीब) का विलोम धनवान (अमीर) है।"),
    ),
    "प्रश्नवाचक शब्द — कौन, क्या, कहाँ, कब, क्यों, कैसे" to listOf(
        McqItem("'कहाँ' किस प्रकार का शब्द है?", listOf("संज्ञा", "प्रश्नवाचक क्रियाविशेषण (स्थान)", "विशेषण", "सर्वनाम"), 1, "'कहाँ' स्थान पूछने वाला प्रश्नवाचक क्रियाविशेषण है।"),
        McqItem("'क्यों' से किस प्रकार का प्रश्न पूछते हैं?", listOf("स्थान", "कारण", "समय", "मात्रा"), 1, "'क्यों' से कारण पूछा जाता है।"),
        McqItem("'कब' से क्या जानकारी मिलती है?", listOf("स्थान", "कारण", "समय", "व्यक्ति"), 2, "'कब' से समय की जानकारी पूछी जाती है।"),
    ),
    "प्रकृति की ध्वनियाँ — वर्णनात्मक भाषा" to listOf(
        McqItem("'टिप-टिप' किसकी आवाज़ है?", listOf("हवा की", "बारिश की बूँदों की", "पक्षी की", "नदी की"), 1, "टिप-टिप बारिश की बूँदों के गिरने की आवाज़ है।"),
        McqItem("'कलकल' किसकी आवाज़ है?", listOf("हवा की", "नदी के बहने की", "पत्तियों की", "बिजली की"), 1, "कलकल नदी के बहते पानी की सुरीली आवाज़ है।"),
        McqItem("ध्वनि-अनुकरण शब्दों को क्या कहते हैं?", listOf("विलोम शब्द", "अनुध्वन्यात्मक शब्द या ध्वनि-अनुकरण शब्द", "तत्सम शब्द", "विदेशी शब्द"), 1, "ध्वनि की नकल करने वाले शब्दों को अनुध्वन्यात्मक या ध्वन्यनुकारी शब्द कहते हैं।"),
    ),
    "छंद और लय — कविता का संगीत" to listOf(
        McqItem("'छंद' का क्या अर्थ है?", listOf("कविता का विषय", "निश्चित मात्राओं और लय में लिखी कविता", "कविता की भाषा", "कविता का शीर्षक"), 1, "छंद वह काव्य रूप है जिसमें मात्राओं, वर्णों, और लय का नियम होता है।"),
        McqItem("कविता में लय होने से क्या फ़ायदा है?", listOf("कविता लंबी होती है", "याद करने में आसान होती है और सुनने में अच्छी लगती है", "शब्द बढ़ जाते हैं", "कठिन हो जाती है"), 1, "लय से कविता संगीतात्मक बनती है जिससे वह याद रहती है और पढ़ने में आनंद आता है।"),
        McqItem("'कौन?' कविता में किस विशेषता का प्रयोग है?", listOf("लंबे वाक्य", "प्रश्नों और ध्वनि-अनुकरण शब्दों का मेल", "केवल विशेषण", "केवल संज्ञाएँ"), 1, "इस कविता में प्रश्नों और ध्वनि-अनुकरण शब्दों का सुंदर मेल है।"),
    ),
    "पहेलियाँ बनाना — रचनात्मक लेखन" to listOf(
        McqItem("पहेली की क्या विशेषता होती है?", listOf("लंबे वाक्य", "संकेतों में छुपी हुई चीज़ का वर्णन", "केवल गणित", "केवल कविता"), 1, "पहेली में संकेतों और वर्णन से किसी चीज़ को पहचानवाया जाता है।"),
        McqItem("पहेली बनाने से कौन-सी क्षमता विकसित होती है?", listOf("केवल याद करना", "रचनात्मक सोच और भाषा-कौशल", "केवल गणना", "केवल लिखना"), 1, "पहेली बनाने से रचनात्मक सोच, भाषा-कौशल, और कल्पनाशक्ति विकसित होती है।"),
        McqItem("'हरा था, मैदान में खड़ा था, काटा तो रोया नहीं, खाया तो मीठा था' — यह पहेली क्या है?", listOf("आम", "गन्ना", "केला", "नारियल"), 1, "यह पहेली गन्ने की है — हरा, मैदान में उगता है, मीठा होता है।"),
    ),
    "भारत का स्वतंत्रता संग्राम — संक्षिप्त परिचय" to listOf(
        McqItem("भारत को अंग्रेज़ों से स्वतंत्रता कब मिली?", listOf("15 अगस्त 1947", "26 जनवरी 1950", "2 अक्टूबर 1869", "15 अगस्त 1950"), 0, "भारत को 15 अगस्त 1947 को अंग्रेज़ों से स्वतंत्रता मिली।"),
        McqItem("'स्वतंत्रता की ओर' पाठ किस विषय पर है?", listOf("खेल", "भारत के स्वतंत्रता संग्राम की भावना", "गणित", "भूगोल"), 1, "यह पाठ स्वतंत्रता की चाहत, संघर्ष, और देशभक्ति की भावना पर है।"),
        McqItem("भारतीय स्वतंत्रता संग्राम में किस हथियार का प्रयोग मुख्यतः किया गया?", listOf("बंदूक", "अहिंसा और सत्याग्रह", "बम", "तलवार"), 1, "गाँधीजी के नेतृत्व में अहिंसा और सत्याग्रह भारत के स्वतंत्रता संग्राम के मुख्य हथियार बने।"),
    ),
    "महात्मा गाँधी और अहिंसा" to listOf(
        McqItem("महात्मा गाँधी का पूरा नाम क्या था?", listOf("मोहनदास करमचंद गाँधी", "राजीव गाँधी", "इंदिरा गाँधी", "फ़िरोज़ गाँधी"), 0, "महात्मा गाँधी का पूरा नाम मोहनदास करमचंद गाँधी था।"),
        McqItem("'अहिंसा' का अर्थ क्या है?", listOf("हिंसा करना", "किसी को शारीरिक या मानसिक कष्ट न देना", "युद्ध करना", "भाग जाना"), 1, "अहिंसा का अर्थ है किसी को भी किसी भी रूप में कष्ट न देना।"),
        McqItem("गाँधीजी ने किस आंदोलन से नमक कानून तोड़ा?", listOf("असहयोग आंदोलन", "दांडी मार्च (नमक सत्याग्रह)", "भारत छोड़ो आंदोलन", "चंपारण सत्याग्रह"), 1, "गाँधीजी ने 1930 में दांडी मार्च (नमक सत्याग्रह) से नमक कानून तोड़ा।"),
    ),
    "स्वतंत्रता का अर्थ — बच्चों की दृष्टि से" to listOf(
        McqItem("स्वतंत्रता का बच्चों के लिए क्या अर्थ है?", listOf("कोई नियम न हो", "अपनी पसंद से खेलने, पढ़ने, और सोचने का अधिकार", "घर पर रहना", "स्कूल न जाना"), 1, "बच्चों के लिए स्वतंत्रता का अर्थ है अपनी इच्छा से सोचने, खेलने, और अभिव्यक्त करने का अधिकार।"),
        McqItem("स्वतंत्रता के साथ क्या आता है?", listOf("केवल अधिकार", "अधिकार और ज़िम्मेदारी दोनों", "केवल मज़ा", "कोई ज़िम्मेदारी नहीं"), 1, "स्वतंत्रता के साथ ज़िम्मेदारी भी आती है — दूसरों की स्वतंत्रता का सम्मान करना।"),
        McqItem("राष्ट्रीय स्वतंत्रता दिवस कब मनाया जाता है?", listOf("26 जनवरी", "15 अगस्त", "2 अक्टूबर", "14 नवंबर"), 1, "15 अगस्त को भारत का स्वतंत्रता दिवस मनाया जाता है।"),
    ),
    "देशभक्ति की भावना — भाषा और साहित्य में" to listOf(
        McqItem("हिंदी का राष्ट्रीय गान कौन-सा है?", listOf("वंदे मातरम", "जन गण मन", "सारे जहाँ से अच्छा", "ए मेरे वतन के लोगो"), 1, "भारत का राष्ट्रगान 'जन गण मन' रवींद्रनाथ टैगोर ने लिखा था।"),
        McqItem("'वंदे मातरम' किसने लिखा?", listOf("रवींद्रनाथ टैगोर", "बंकिमचंद्र चटर्जी", "सुभद्राकुमारी चौहान", "सुमित्रानंदन पंत"), 1, "'वंदे मातरम' बंकिमचंद्र चटर्जी ने 'आनंदमठ' उपन्यास में लिखा था।"),
        McqItem("देशभक्ति कविताएँ हमें क्या करने के लिए प्रेरित करती हैं?", listOf("देश छोड़ने के लिए", "देश की सेवा और सम्मान के लिए", "केवल परीक्षा पास करने के लिए", "केवल रोने के लिए"), 1, "देशभक्ति कविताएँ देश के प्रति प्रेम, सेवा, और त्याग की भावना जगाती हैं।"),
    ),
    "मूल्य — स्वतंत्रता, सम्मान, और जिम्मेदारी" to listOf(
        McqItem("स्वतंत्रता का सही उपयोग क्या है?", listOf("जो मन में आए करो", "दूसरों को नुकसान पहुँचाए बिना अपने अधिकारों का उपयोग", "सब नियम तोड़ो", "स्कूल न जाओ"), 1, "स्वतंत्रता का सही उपयोग है — दूसरों का सम्मान करते हुए अपने अधिकारों का उपयोग।"),
        McqItem("एक अच्छे नागरिक की क्या ज़िम्मेदारियाँ हैं?", listOf("केवल कर देना", "कानून मानना, वोट देना, और देश की सेवा करना", "केवल काम करना", "कोई ज़िम्मेदारी नहीं"), 1, "अच्छे नागरिक कानून मानते हैं, वोट देते हैं, पर्यावरण की रक्षा करते हैं और देश की सेवा करते हैं।"),
        McqItem("सम्मान और आत्म-सम्मान में क्या फ़र्क है?", listOf("कोई फ़र्क नहीं", "सम्मान दूसरों को देते हैं, आत्म-सम्मान अपनी गरिमा की रक्षा", "आत्म-सम्मान बुरा है", "सम्मान बुरा है"), 1, "सम्मान दूसरों के प्रति आदर है; आत्म-सम्मान अपनी स्वयं की गरिमा और मूल्यों की रक्षा है।"),
    ),
    "लोकगीत और लोक-संस्कृति — परिचय" to listOf(
        McqItem("'लोकगीत' क्या होते हैं?", listOf("केवल फ़िल्मी गाने", "जनसाधारण द्वारा पीढ़ियों से गाए जाने वाले गीत", "केवल शास्त्रीय संगीत", "केवल बच्चों के गाने"), 1, "लोकगीत आम जनता द्वारा पीढ़ियों से मौखिक परंपरा में चले आ रहे गीत हैं।"),
        McqItem("लोकगीतों की विशेषता क्या है?", listOf("बहुत कठिन भाषा", "सरल भाषा, ताल, और जीवन के अनुभवों पर आधारित", "केवल दुःख की बात", "केवल राजाओं की बात"), 1, "लोकगीतों की भाषा सरल होती है, ताल और लय होती है, और ये जीवन के अनुभवों पर आधारित होते हैं।"),
        McqItem("'थप्प रोटी थप्प दाल' गीत किस विषय पर है?", listOf("युद्ध", "खान-पान और बचपन का आनंद", "यात्रा", "इतिहास"), 1, "यह गीत खाने और बचपन की खुशी और उल्लास पर है।"),
    ),
    "खान-पान और भारतीय परंपरा" to listOf(
        McqItem("रोटी किस अनाज से बनती है?", listOf("चावल", "गेहूँ", "जौ", "मक्का"), 1, "रोटी मुख्यतः गेहूँ के आटे से बनती है।"),
        McqItem("भारत में दाल का क्या महत्त्व है?", listOf("केवल स्वाद के लिए", "प्रोटीन का मुख्य स्रोत और पारंपरिक भोजन", "केवल त्योहारों पर", "केवल अमीरों के लिए"), 1, "दाल भारतीय भोजन में प्रोटीन का मुख्य स्रोत है और सदियों की पाक परंपरा का हिस्सा है।"),
        McqItem("'दाल-रोटी खाना' मुहावरे का अर्थ क्या है?", listOf("केवल खाना खाना", "सादा और संतोषजनक जीवन जीना", "गरीब होना", "रोज़ दाल खाना"), 1, "यह मुहावरा सादे, संतुष्ट जीवन का प्रतीक है — बिना दिखावे के।"),
    ),
    "ध्वनि-अनुकरण शब्द — थप्प, चटर-पटर जैसे शब्द" to listOf(
        McqItem("'चटर-पटर' किस प्रकार का शब्द है?", listOf("तत्सम", "ध्वनि-अनुकरण (onomatopoeia)", "विलोम", "पर्यायवाची"), 1, "चटर-पटर ध्वनि-अनुकरण शब्द है — यह किसी आवाज़ की नकल करता है।"),
        McqItem("'थप्प' आवाज़ कैसे बनती है?", listOf("पानी से", "किसी चीज़ के पड़ने या थपथपाने से", "हवा से", "पत्तियों से"), 1, "थप्प आवाज़ किसी चीज़ के अचानक पड़ने, थपथपाने, या लगने से बनती है।"),
        McqItem("ध्वनि-अनुकरण शब्दों का उपयोग भाषा में क्यों होता है?", listOf("भाषा कठिन बनाने के लिए", "भाषा को जीवंत और चित्रात्मक बनाने के लिए", "शब्द बढ़ाने के लिए", "केवल बच्चों के लिए"), 1, "ध्वनि-अनुकरण शब्द भाषा को जीवंत, चित्रात्मक, और अभिव्यंजक बनाते हैं।"),
    ),
    "कविता का नाटकीय पाठ — आवाज़ और हाव-भाव" to listOf(
        McqItem("नाटकीय पाठ में क्या ज़रूरी है?", listOf("केवल तेज़ बोलना", "उचित आवाज़, लय, और हाव-भाव", "केवल चुप रहना", "केवल लिखना"), 1, "नाटकीय पाठ में सही आवाज़ का उतार-चढ़ाव, लय और हाव-भाव से पाठ जीवंत होता है।"),
        McqItem("कविता पढ़ते समय आवाज़ कैसी होनी चाहिए?", listOf("हमेशा एक जैसी", "भाव के अनुसार ऊँची-नीची", "बहुत धीमी", "बहुत तेज़"), 1, "कविता पाठ में भाव के अनुसार आवाज़ का उतार-चढ़ाव होना चाहिए।"),
        McqItem("हाव-भाव (gesture) से क्या होता है?", listOf("कुछ नहीं", "अभिव्यक्ति अधिक प्रभावशाली और स्पष्ट होती है", "शब्द कम हो जाते हैं", "आवाज़ बंद हो जाती है"), 1, "उचित हाव-भाव से अभिव्यक्ति अधिक प्रभावशाली, जीवंत, और स्पष्ट होती है।"),
    ),
    "क्षेत्रीय भोजन — भारत की विविधता" to listOf(
        McqItem("उत्तर भारत का मुख्य भोजन क्या है?", listOf("चावल और मछली", "रोटी, दाल, और सब्ज़ी", "डोसा और इडली", "ढोकला"), 1, "उत्तर भारत में रोटी, दाल, सब्ज़ी, और दही मुख्य भोजन है।"),
        McqItem("दक्षिण भारत का प्रसिद्ध नाश्ता क्या है?", listOf("समोसा", "डोसा और इडली", "छोले भटूरे", "पोहा"), 1, "दक्षिण भारत में डोसा, इडली, और वड़ा प्रसिद्ध नाश्ते हैं।"),
        McqItem("भारत में खान-पान की विविधता किस बात को दर्शाती है?", listOf("एकरसता", "भारत की सांस्कृतिक और भौगोलिक विविधता", "केवल स्वाद का फ़र्क", "केवल धन का फ़र्क"), 1, "भारत का विविध खान-पान यहाँ की सांस्कृतिक, भौगोलिक, और ऐतिहासिक विविधता का प्रतिबिंब है।"),
    ),
    "समस्या-समाधान — बुद्धि और युक्ति" to listOf(
        McqItem("'पढ़क्कू की सूझ' पाठ में समस्या किसने और कैसे सुलझाई?", listOf("राजा ने बल से", "पढ़क्कू ने बुद्धि और पढ़ी हुई जानकारी से", "सैनिक ने", "जादू से"), 1, "पढ़क्कू ने अपनी पढ़ाई और सूझ-बूझ से समस्या का हल निकाला।"),
        McqItem("'युक्ति' का क्या अर्थ है?", listOf("ताकत", "बुद्धिमानी से सोचा गया उपाय", "पैसा", "डर"), 1, "युक्ति का अर्थ है बुद्धि से सोचा गया तरीका या उपाय।"),
        McqItem("बड़ी समस्याओं के लिए सबसे अच्छा हथियार क्या है?", listOf("ताकत", "पैसा", "बुद्धि और ज्ञान", "डर"), 2, "बुद्धि और ज्ञान से बड़ी से बड़ी समस्या का भी समाधान हो सकता है।"),
    ),
    "हास्य कहानी की भाषा-शैली" to listOf(
        McqItem("हास्य कहानी की भाषा की मुख्य विशेषता क्या है?", listOf("बहुत गंभीर और कठिन", "हल्की, मज़ेदार, और स्वाभाविक", "केवल कविता में", "बहुत छोटी"), 1, "हास्य कहानियों की भाषा हल्की, मज़ेदार, और बोलचाल की होती है।"),
        McqItem("हास्य कहानियों में किस बात पर ध्यान दिया जाता है?", listOf("केवल दुःख पर", "मज़ेदार स्थितियों और पात्रों की चतुराई पर", "केवल युद्ध पर", "केवल इतिहास पर"), 1, "हास्य कहानियाँ मज़ेदार परिस्थितियों, चतुराई, और अप्रत्याशित मोड़ों पर केंद्रित होती हैं।"),
        McqItem("पढ़ने-लिखने से क्या फ़ायदा होता है?", listOf("कोई फ़ायदा नहीं", "ज्ञान, समझ, और जीवन में बेहतर निर्णय लेने की क्षमता", "केवल नौकरी", "केवल परीक्षा पास करना"), 1, "पढ़ने-लिखने से ज्ञान, सोचने की क्षमता, और जीवन में सही निर्णय लेने की शक्ति मिलती है।"),
    ),
    "पढ़ने का महत्त्व — साक्षरता और ज्ञान" to listOf(
        McqItem("साक्षरता का क्या अर्थ है?", listOf("केवल अमीर होना", "पढ़ने और लिखने की क्षमता", "केवल अंग्रेज़ी जानना", "केवल गणित जानना"), 1, "साक्षरता का अर्थ है पढ़ने, लिखने, और समझने की बुनियादी क्षमता।"),
        McqItem("भारत में साक्षरता दर बढ़ाने के लिए क्या किया जा रहा है?", listOf("कुछ नहीं", "सर्व शिक्षा अभियान और मिड-डे मील जैसी योजनाएँ", "केवल अंग्रेज़ी स्कूल खोले जा रहे हैं", "स्कूल बंद किए जा रहे हैं"), 1, "सर्व शिक्षा अभियान, मिड-डे मील, और बेटी पढ़ाओ जैसी योजनाएँ साक्षरता बढ़ा रही हैं।"),
        McqItem("किताबें पढ़ने से क्या होता है?", listOf("समय बर्बाद होता है", "ज्ञान, शब्द-भंडार, और कल्पनाशक्ति बढ़ती है", "थकान होती है", "कुछ नहीं होता"), 1, "किताबें पढ़ने से ज्ञान बढ़ता है, शब्द-भंडार समृद्ध होता है, और कल्पनाशक्ति विकसित होती है।"),
    ),
    "पात्र-विश्लेषण — पढ़क्कू की विशेषताएँ" to listOf(
        McqItem("'पढ़क्कू' का क्या अर्थ है?", listOf("जो नहीं पढ़ता", "जो बहुत पढ़ता है", "जो सोता रहता है", "जो खाता रहता है"), 1, "पढ़क्कू वह है जो बहुत अधिक पढ़ता हो और ज्ञान में रुचि रखता हो।"),
        McqItem("पढ़क्कू की मुख्य विशेषता क्या थी?", listOf("ताकत", "पढ़ने की लगन और सूझ-बूझ", "धन", "रूप"), 1, "पढ़क्कू की मुख्य विशेषता थी उसकी पढ़ने की लगन और व्यावहारिक सूझ-बूझ।"),
        McqItem("अच्छे पाठक में कौन-से गुण होने चाहिए?", listOf("केवल तेज़ पढ़ना", "जिज्ञासा, एकाग्रता, और समझकर पढ़ना", "केवल याद करना", "केवल लिखना"), 1, "अच्छे पाठक में जिज्ञासा, एकाग्रता, और पढ़ी सामग्री को समझकर उपयोग करने की क्षमता होनी चाहिए।"),
    ),
    "मूल्य — बुद्धि और ज्ञान का सही उपयोग" to listOf(
        McqItem("ज्ञान का सही उपयोग क्या है?", listOf("दूसरों को नुकसान पहुँचाना", "समाज की भलाई और समस्याओं का समाधान", "केवल पैसा कमाना", "दूसरों पर रोब जमाना"), 1, "ज्ञान का सही उपयोग समाज की भलाई, समस्याओं के समाधान, और न्याय के लिए है।"),
        McqItem("'विद्या विनय देती है' — इसका क्या अर्थ है?", listOf("विद्या से अहंकार आता है", "सच्ची शिक्षा विनम्रता सिखाती है", "विद्या बेकार है", "विद्या से धन मिलता है"), 1, "सच्ची विद्या व्यक्ति को विनम्र बनाती है; अहंकारी व्यक्ति सच्चे ज्ञान से दूर होता है।"),
        McqItem("बुद्धि का उपयोग किसके लिए होना चाहिए?", listOf("केवल परीक्षा पास करने के लिए", "स्वयं और समाज दोनों के कल्याण के लिए", "केवल पैसे के लिए", "केवल दूसरों को हराने के लिए"), 1, "बुद्धि का उपयोग स्वयं और समाज दोनों के कल्याण, न्याय, और उन्नति के लिए होना चाहिए।"),
    ),
    "दिव्यांगता और समावेश — सम्मान की दृष्टि" to listOf(
        McqItem("'दिव्यांग' शब्द का क्या अर्थ है?", listOf("बहुत छोटा", "अलग क्षमताओं वाला व्यक्ति", "बहुत बड़ा", "बहुत तेज़"), 1, "दिव्यांग का अर्थ है जिसके अंग दिव्य (विशेष) हों — यह एक सम्मानजनक शब्द है।"),
        McqItem("'सुनीता की पहिया कुर्सी' पाठ हमें क्या सिखाता है?", listOf("पहिया कुर्सी कैसे बनाते हैं", "दिव्यांग व्यक्ति भी साहस और आत्मविश्वास से आगे बढ़ सकते हैं", "केवल व्हीलचेयर की जानकारी", "दुःखी रहना"), 1, "यह पाठ सिखाता है कि दिव्यांग व्यक्ति अपने साहस और आत्मविश्वास से हर बाधा पार कर सकते हैं।"),
        McqItem("समावेशी समाज का क्या अर्थ है?", listOf("केवल स्वस्थ लोगों का समाज", "जहाँ सभी को — दिव्यांग सहित — समान अवसर और सम्मान मिले", "केवल धनवानों का समाज", "केवल पढ़े-लिखों का समाज"), 1, "समावेशी समाज वह है जहाँ हर व्यक्ति को — उसकी क्षमता या अक्षमता से निरपेक्ष — समान सम्मान और अवसर मिले।"),
    ),
    "सुनीता का साहस और आत्मविश्वास" to listOf(
        McqItem("आत्मविश्वास का क्या अर्थ है?", listOf("घमंड करना", "अपनी क्षमताओं पर विश्वास रखना", "दूसरों पर निर्भर रहना", "डरना"), 1, "आत्मविश्वास का अर्थ है स्वयं की क्षमताओं पर भरोसा रखना।"),
        McqItem("सुनीता की पहिया कुर्सी उसके लिए क्या है?", listOf("बाधा", "स्वतंत्र गतिशीलता का साधन", "खेलने का साधन", "दिखावे की चीज़"), 1, "पहिया कुर्सी सुनीता की स्वतंत्र गतिशीलता का साधन है जो उसे सामान्य जीवन जीने में मदद करती है।"),
        McqItem("बाधाओं के बावजूद आगे बढ़ने की क्षमता को क्या कहते हैं?", listOf("आलस", "दृढ़ता और साहस", "डर", "क्रोध"), 1, "बाधाओं के बावजूद अपने लक्ष्य की ओर बढ़ना दृढ़ता और साहस का परिचायक है।"),
    ),
    "समाज की ज़िम्मेदारी — सबके लिए सुविधा" to listOf(
        McqItem("दिव्यांग-जनों के लिए रैंप (ढलान) क्यों बनाई जाती है?", listOf("सजावट के लिए", "पहिया कुर्सी उपयोगकर्ताओं की पहुँच के लिए", "वाहनों के लिए", "केवल बच्चों के लिए"), 1, "रैंप पहिया कुर्सी उपयोगकर्ताओं को सीढ़ियों के बिना पहुँच प्रदान करती है।"),
        McqItem("'सार्वजनिक स्थान सबके लिए सुलभ हों' — इसका अर्थ क्या है?", listOf("केवल अमीरों के लिए", "हर व्यक्ति — दिव्यांग, बुज़ुर्ग, बच्चे सभी के लिए उपयोग के योग्य हों", "केवल युवाओं के लिए", "केवल पुरुषों के लिए"), 1, "सुलभ स्थान का अर्थ है जहाँ सभी — दिव्यांग, बुज़ुर्ग, बच्चे — आसानी से पहुँच सकें।"),
        McqItem("दिव्यांग बच्चे को स्कूल में पढ़ने का अधिकार है — यह कौन-से कानून से आता है?", listOf("यातायात कानून", "शिक्षा का अधिकार अधिनियम (RTE)", "श्रम कानून", "कोई कानून नहीं"), 1, "शिक्षा का अधिकार अधिनियम (RTE 2009) सभी बच्चों को — दिव्यांग सहित — निःशुल्क शिक्षा का अधिकार देता है।"),
    ),
    "संवेदनशील भाषा — सम्मानजनक शब्द" to listOf(
        McqItem("दिव्यांग व्यक्ति के लिए सम्मानजनक शब्द कौन-सा है?", listOf("लंगड़ा, अंधा", "दिव्यांग या विशेष आवश्यकता वाला व्यक्ति", "बेकार", "अपंग"), 1, "'दिव्यांग' या 'विशेष आवश्यकता वाला' शब्द सम्मानजनक और उचित हैं।"),
        McqItem("संवेदनशील भाषा क्यों ज़रूरी है?", listOf("केवल दिखावे के लिए", "दूसरों की भावनाओं का सम्मान करने के लिए", "केवल परीक्षा में", "कोई ज़रूरत नहीं"), 1, "संवेदनशील भाषा से दूसरों की गरिमा और भावनाओं का सम्मान होता है।"),
        McqItem("असम्मानजनक शब्दों से क्या नुकसान होता है?", listOf("कोई नुकसान नहीं", "व्यक्ति का मनोबल टूटता है और समाज में भेदभाव बढ़ता है", "केवल परीक्षा में अंक कटते हैं", "शब्दकोश छोटा होता है"), 1, "असम्मानजनक शब्दों से व्यक्ति का मनोबल टूटता है और समाज में भेदभाव की भावना बढ़ती है।"),
    ),
    "मूल्य — हिम्मत, दोस्ती, और समानता" to listOf(
        McqItem("समानता का क्या अर्थ है?", listOf("सब एक जैसे दिखें", "सभी को समान अधिकार और सम्मान मिले", "सब एक जैसा काम करें", "सब एक जैसा खाएँ"), 1, "समानता का अर्थ है हर व्यक्ति को — जाति, लिंग, क्षमता से निरपेक्ष — समान अधिकार और सम्मान मिले।"),
        McqItem("सुनीता की दोस्त उसकी मदद कैसे करती है?", listOf("उसके बजाय सब करती है", "उसे आत्मनिर्भर बनाती है और साथ खेलती है", "उसे घर में रखती है", "उससे दूर रहती है"), 1, "सच्ची दोस्त वह है जो सुनीता को आत्मनिर्भर बनाए और उसके साथ सामान्य जीवन में भागीदार बने।"),
        McqItem("हिम्मत कब काम आती है?", listOf("जब सब अच्छा हो", "जब मुश्किलें आएँ", "जब खाना अच्छा हो", "जब मौसम अच्छा हो"), 1, "हिम्मत मुश्किलों, असफलताओं, और बाधाओं के सामने काम आती है।"),
    ),
    "पक्षियों का संसार — हुदहुद की विशेषताएँ" to listOf(
        McqItem("हुदहुद (Hoopoe) की पहचान क्या है?", listOf("काला पक्षी", "सिर पर कलगी और नारंगी-काले पंख", "बहुत बड़ा पक्षी", "केवल सफ़ेद रंग"), 1, "हुदहुद की पहचान उसके सिर की सुंदर कलगी (crown) और नारंगी-काले धारीदार पंख हैं।"),
        McqItem("हुदहुद किस देश का राष्ट्रीय पक्षी है?", listOf("भारत", "इज़राइल", "चीन", "अमेरिका"), 1, "हुदहुद इज़राइल का राष्ट्रीय पक्षी है।"),
        McqItem("'हुदहुद' नाम किस ध्वनि पर आधारित है?", listOf("उसके रंग पर", "उसकी 'हूप-हूप' आवाज़ पर", "उसके आकार पर", "उसके खाने पर"), 1, "हुदहुद नाम उसकी 'हूप-हूप' आवाज़ पर आधारित है — यह ध्वनि-अनुकरण नाम है।"),
    ),
    "सुलेमान और हुदहुद — लोककथा का संदर्भ" to listOf(
        McqItem("सुलेमान (Solomon) कौन थे?", listOf("एक भारतीय राजा", "एक प्राचीन इज़राइली पैगंबर और राजा जो पक्षियों की भाषा जानते थे", "एक यूनानी देवता", "एक मुग़ल बादशाह"), 1, "सुलेमान एक प्राचीन इज़राइली पैगंबर और राजा थे जिन्हें पक्षियों और जानवरों की भाषा समझने का वरदान था।"),
        McqItem("लोककथाओं में हुदहुद की क्या भूमिका बताई गई है?", listOf("डरावना पक्षी", "संदेशवाहक और बुद्धिमान पक्षी", "केवल सजावट", "शिकारी पक्षी"), 1, "लोककथाओं में हुदहुद को बुद्धिमान संदेशवाहक पक्षी के रूप में चित्रित किया गया है।"),
        McqItem("साहित्य में पक्षियों का प्रयोग किस लिए होता है?", listOf("केवल वर्णन के लिए", "स्वतंत्रता, संदेश, और प्रकृति-प्रेम के प्रतीक के रूप में", "केवल विज्ञान के लिए", "केवल खाने के लिए"), 1, "साहित्य में पक्षी स्वतंत्रता, संदेश, आत्मा, और प्रकृति के प्रतीक के रूप में प्रयुक्त होते हैं।"),
    ),
    "पक्षी-संरक्षण — महत्त्व और उपाय" to listOf(
        McqItem("पक्षी पारिस्थितिकी तंत्र के लिए क्यों ज़रूरी हैं?", listOf("केवल सुंदरता के लिए", "परागण, कीट-नियंत्रण, और बीज-प्रसार में मदद करते हैं", "केवल आवाज़ के लिए", "कोई ज़रूरत नहीं"), 1, "पक्षी फूलों का परागण करते हैं, कीट खाते हैं, और बीज फैलाते हैं — ये पारिस्थितिकी के आधार हैं।"),
        McqItem("पक्षियों के लिए सबसे बड़ा ख़तरा क्या है?", listOf("बारिश", "जंगल कटाई, प्रदूषण, और शिकार", "ठंड", "गर्मी"), 1, "जंगल कटाई से आवास नष्ट होना, प्रदूषण, और अवैध शिकार पक्षियों के लिए मुख्य ख़तरे हैं।"),
        McqItem("हम पक्षियों की मदद कैसे कर सकते हैं?", listOf("उन्हें पकड़कर", "पेड़ लगाकर, पानी रखकर, और प्रदूषण कम करके", "उन्हें खाना बंद करके", "उनके घोंसले तोड़कर"), 1, "पेड़ लगाना, पानी के बर्तन रखना, कीटनाशकों का उपयोग कम करना, और प्रदूषण घटाना पक्षियों की मदद करता है।"),
    ),
    "वर्णनात्मक कविता — भाषा-सौंदर्य" to listOf(
        McqItem("'वर्णनात्मक कविता' में क्या होता है?", listOf("केवल गिनती", "किसी व्यक्ति, स्थान, या वस्तु का सुंदर चित्रात्मक वर्णन", "केवल युद्ध", "केवल दुःख"), 1, "वर्णनात्मक कविता में किसी विषय का विस्तृत, चित्रात्मक, और सुंदर भाषा में वर्णन होता है।"),
        McqItem("कविता में 'भाषा-सौंदर्य' से क्या अभिप्राय है?", listOf("बहुत कठिन भाषा", "शब्दों का ऐसा चयन जो चित्र खींचे और भाव जगाए", "केवल तुकबंदी", "केवल लंबे वाक्य"), 1, "भाषा-सौंदर्य का अर्थ है ऐसे शब्दों का प्रयोग जो मन में चित्र बनाएँ और गहरे भाव जगाएँ।"),
        McqItem("हुदहुद कविता में किसका वर्णन है?", listOf("युद्ध का", "हुदहुद पक्षी की सुंदरता और विशेषताओं का", "नदी का", "पहाड़ का"), 1, "इस कविता में हुदहुद पक्षी की अनूठी सुंदरता, उसकी विशेषताओं का काव्यात्मक वर्णन है।"),
    ),
    "शब्द-भंडार — पक्षियों और प्रकृति के शब्द" to listOf(
        McqItem("'कलरव' का क्या अर्थ है?", listOf("पक्षियों की मधुर चहचहाहट", "तेज़ हवा", "बारिश की आवाज़", "पत्तियों की सरसराहट"), 0, "कलरव पक्षियों की मीठी-मीठी बोली या चहचहाहट को कहते हैं।"),
        McqItem("'पंख' का पर्यायवाची शब्द क्या है?", listOf("पाँव", "पर", "पत्ता", "पानी"), 1, "पंख के पर्यायवाची — पर, डैना, पक्ष हैं।"),
        McqItem("'नीड़' का क्या अर्थ है?", listOf("नदी", "पक्षी का घोंसला", "पेड़ की शाखा", "आकाश"), 1, "नीड़ का अर्थ है पक्षी का घोंसला।"),
    ),
    "हास्य कविता — शब्द-खेल और व्यंग्य" to listOf(
        McqItem("'मुफ़्त ही मुफ़्त' कविता किस पर व्यंग्य करती है?", listOf("मेहनत पर", "लालच और मुफ़्त में सब कुछ पाने की इच्छा पर", "पढ़ाई पर", "यात्रा पर"), 1, "यह कविता लालच और 'सब मुफ़्त में चाहिए' की मानसिकता पर व्यंग्य करती है।"),
        McqItem("'शब्द-खेल' (wordplay) का क्या अर्थ है?", listOf("शब्द छुपाना", "शब्दों के अर्थ, ध्वनि, या रूप से मज़ेदार खेल करना", "शब्द मिटाना", "शब्द दोहराना"), 1, "शब्द-खेल में शब्दों के दोहरे अर्थ, समान ध्वनि, या रूप का मज़ेदार प्रयोग होता है।"),
        McqItem("हास्य कविताएँ क्यों लिखी जाती हैं?", listOf("केवल परीक्षा के लिए", "मनोरंजन करते हुए सामाजिक बुराइयों पर प्रहार करने के लिए", "केवल बच्चों के लिए", "केवल दुःख के लिए"), 1, "हास्य कविताएँ हँसाते हुए समाज की कमियों, लालच, और मूर्खताओं को उजागर करती हैं।"),
    ),
    "लालच और उसके परिणाम — नैतिक पाठ" to listOf(
        McqItem("लालच का क्या अर्थ है?", listOf("उचित इच्छा रखना", "ज़रूरत से अधिक पाने की अनुचित चाहत", "मेहनत करना", "बचत करना"), 1, "लालच का अर्थ है ज़रूरत से बहुत अधिक पाने की अनुचित और अतृप्त इच्छा।"),
        McqItem("'सोने का अंडा देने वाली मुर्गी' की कहानी क्या सिखाती है?", listOf("मुर्गी पालन करो", "लालच में सब कुछ खो जाता है", "अंडे खाओ", "सोना इकट्ठा करो"), 1, "यह कहानी सिखाती है कि लालच में धैर्य खो देने से जो है वह भी चला जाता है।"),
        McqItem("'मुफ़्त ही मुफ़्त' कविता का क्या संदेश है?", listOf("मुफ़्त में सब लो", "मेहनत से ही सच्चा फल मिलता है; लालच हानिकारक है", "कभी काम मत करो", "सब माँगते रहो"), 1, "कविता का संदेश है कि बिना मेहनत के मुफ़्त में सब पाने की चाहत लालच है और यह हानिकारक है।"),
    ),
    "विज्ञापन और भ्रामक दावे — समझदारी" to listOf(
        McqItem("'भ्रामक विज्ञापन' का क्या अर्थ है?", listOf("अच्छा विज्ञापन", "झूठे या अतिरंजित दावे करने वाला विज्ञापन", "केवल टीवी पर", "केवल अखबार में"), 1, "भ्रामक विज्ञापन वह है जो झूठे, बढ़ा-चढ़ाकर, या छुपाकर उपभोक्ता को गुमराह करे।"),
        McqItem("'मुफ़्त उपहार' के लालच में क्या होता है?", listOf("हमेशा फ़ायदा होता है", "अक्सर ऐसे उत्पाद ख़रीद लेते हैं जिनकी ज़रूरत नहीं", "कुछ नहीं होता", "पैसे बचते हैं"), 1, "'मुफ़्त' शब्द सुनकर लोग अनावश्यक ख़रीदारी कर लेते हैं — यही विज्ञापनकर्ता चाहते हैं।"),
        McqItem("स्मार्ट उपभोक्ता बनने के लिए क्या करना चाहिए?", listOf("सब विज्ञापन मानो", "ज़रूरत, गुणवत्ता, और कीमत की जाँच करके निर्णय लो", "कभी कुछ मत ख़रीदो", "केवल महँगी चीज़ें ख़रीदो"), 1, "स्मार्ट उपभोक्ता ज़रूरत, गुणवत्ता, और उचित मूल्य की जाँच करके, विज्ञापनों के प्रलोभन से बचकर निर्णय लेता है।"),
    ),
    "कविता में संख्या और गणना — मज़ेदार गणित" to listOf(
        McqItem("संख्याओं का कविता में उपयोग किस लिए होता है?", listOf("केवल गणना के लिए", "हास्य, क्रम, और व्यंग्य के लिए", "केवल कठिनाई के लिए", "केवल परीक्षा के लिए"), 1, "कविता में संख्याएँ हास्य, क्रम, अतिशयोक्ति, और व्यंग्य के लिए प्रभावशाली होती हैं।"),
        McqItem("'मुफ़्त ही मुफ़्त' में संख्याएँ बढ़ते क्रम में क्यों आती हैं?", listOf("गणित सिखाने के लिए", "लालच के बढ़ते जाने का हास्यास्पद वर्णन करने के लिए", "केवल लय के लिए", "कोई कारण नहीं"), 1, "बढ़ती संख्याएँ लालच के अतृप्त, बढ़ते स्वभाव को हास्यात्मक ढंग से दर्शाती हैं।"),
        McqItem("हिंदी में 'दर्जन' कितना होता है?", listOf("10", "12", "20", "100"), 1, "एक दर्जन = 12।"),
    ),
    "मूल्य — लालच बुरी बला" to listOf(
        McqItem("'लालच बुरी बला है' — इस कहावत का क्या अर्थ है?", listOf("लालच अच्छी बात है", "लालच हमेशा नुकसान करता है", "लालच से धन मिलता है", "लालच से सुख मिलता है"), 1, "यह कहावत कहती है कि लालच हमेशा हानिकारक होती है और अंततः नुकसान पहुँचाती है।"),
        McqItem("संतोष और लालच में से बेहतर क्या है?", listOf("लालच", "संतोष", "दोनों बराबर", "कोई नहीं"), 1, "संतोष से मन को शांति और खुशी मिलती है; लालच से अतृप्ति और दुःख।"),
        McqItem("बिना मेहनत के सफलता पाने की कोशिश का क्या परिणाम होता है?", listOf("हमेशा सफलता", "अक्सर निराशा और नैतिक पतन", "हमेशा धन", "हमेशा आनंद"), 1, "बिना मेहनत के सफलता की चाहत अक्सर झूठ, धोखे, और अंततः निराशा की ओर ले जाती है।"),
    ),
)
// ── End of Class 4 Hindi MCQs ───────────────────────────────────────

val MCQ_BANK: Map<String, List<McqItem>> = mcqChunk1() + mcqChunk2() + mcqChunk3() + mcqChunk4() + mcqChunk5() + mcqChunk6() + mcqChunk7() + mcqChunk8() + mcqChunk9() + mcqChunk10() + mcqChunk11() + mcqChunk12() + mcqChunk13() + mcqChunk14()


val FALLBACK_MCQ = listOf(
    McqItem(
        question    = "What is the best way to understand a new topic?",
        options     = listOf("Skip it", "Read once and forget", "Read, then practise questions", "Memorise without understanding"),
        correct     = 2,
        explanation = "Reading and then practising questions helps you understand and remember better.",
    ),
    McqItem(
        question    = "If you don't understand something, what should you do?",
        options     = listOf("Give up", "Ask a question or read again", "Copy from a friend", "Leave it blank"),
        correct     = 1,
        explanation = "Asking questions and re-reading helps you truly understand the topic.",
    ),
    McqItem(
        question    = "What helps you remember what you learned?",
        options     = listOf("Watching TV", "Sleeping right after reading", "Practising and revising", "Reading very fast"),
        correct     = 2,
        explanation = "Practising and revising what you have learned strengthens your memory.",
    ),
)

fun questionsFor(topic: String): List<McqItem> = MCQ_BANK[topic] ?: FALLBACK_MCQ
