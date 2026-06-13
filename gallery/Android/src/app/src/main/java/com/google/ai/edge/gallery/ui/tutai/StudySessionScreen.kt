package com.google.ai.edge.gallery.ui.tutai

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

private val SSAccent     = Color(0xFFD8693A)
private val SSAccentSoft = Color(0xFFF3D9C8)
private val SSInk        = Color(0xFF2B2824)
private val SSInk60      = Color(0x992B2824)
private val SSInk25      = Color(0x402B2824)
private val SSPaper      = Color(0xFFFBFAF6)
private val SSPaper2     = Color(0xFFF3F0E8)
private val SSWrong      = Color(0xFFF4E3DC)

// ── authored lesson content ───────────────────────────────────

private data class Lesson(
    val explanation: String?,
    val example: String?,
    val keyPoints: List<String?>,
    val source: String,
)

private val AUTHORED_LESSONS: Map<String, Lesson> = mapOf(
    "What is a fraction?" to Lesson(
        explanation = "A fraction represents a part of a whole. When you cut a pizza into 4 equal slices and take 1 slice, you have 1 out of 4 — written as 1/4.",
        example = "If you have 3 oranges out of 8, the fraction is 3/8. The top number (3) is the numerator, the bottom number (8) is the denominator.",
        keyPoints = listOf(
            "The numerator (top number) tells how many parts you have",
            "The denominator (bottom number) tells the total equal parts",
            "1/2 means 1 part out of 2 equal parts — exactly half",
        ),
        source = "authored",
    ),
    "Equivalent fractions" to Lesson(
        explanation = "Two fractions are equivalent when they represent the same amount, even if the numbers look different. Multiply or divide both numerator and denominator by the same number to get an equivalent fraction.",
        example = "1/2 = 2/4 = 4/8. All three fractions are the same amount of pizza — just cut into more pieces.",
        keyPoints = listOf(
            "Multiply top and bottom by the same number → equivalent fraction",
            "Divide top and bottom by the same number → simplest form",
            "1/2 and 3/6 are equivalent — they are the same size",
        ),
        source = "authored",
    ),
    "Times tables" to Lesson(
        explanation = "Times tables (multiplication tables) help you multiply quickly without counting. Knowing them by heart makes maths much faster — from shopping to long division.",
        example = "7 × 8 = 56. If you forget, think: 7 × 8 is close to 7 × 10 = 70, then subtract 7 × 2 = 14. So 70 – 14 = 56.",
        keyPoints = listOf(
            "Multiplication is repeated addition: 4 × 3 means 4 + 4 + 4",
            "The order doesn't matter: 6 × 7 = 7 × 6 (commutative law)",
            "Anything × 0 = 0, and anything × 1 = itself",
        ),
        source = "authored",
    ),
    "Sources of light" to Lesson(
        explanation = "A source of light is any object that produces its own light. The Sun is our most important natural light source. Other sources include fire, electric bulbs, and fireflies.",
        example = "Natural sources: Sun, stars, fireflies. Man-made sources: torch, candle, electric bulb, neon signs.",
        keyPoints = listOf(
            "Natural light sources produce light on their own (Sun, fire)",
            "Man-made light sources are made by humans (bulb, torch)",
            "The Moon does NOT produce light — it only reflects sunlight",
        ),
        source = "authored",
    ),
    "Nouns" to Lesson(
        explanation = "A noun is a word that names a person, place, thing, or idea. Every sentence has at least one noun. Nouns can be common (general) or proper (specific names).",
        example = "\"The dog chased a ball in the park.\" — dog, ball, park are all nouns.",
        keyPoints = listOf(
            "Nouns name a person (teacher), place (school), thing (book), or idea (happiness)",
            "Proper nouns name specific things and start with a capital letter: India, Riya",
            "Plural nouns name more than one: dog → dogs, child → children",
        ),
        source = "authored",
    ),
    // ── Class 1 Math lessons (from JSON concepts) ─────────────────
    "Inside and Outside" to Lesson(
        explanation = "Things can be inside or outside something else. Inside means within the boundary of something, like being inside a room. Outside means not inside, like standing in the garden.",
        example = "When you sit in your classroom, you are inside the room. When you play in the playground, you are outside the classroom. A fish is inside a bowl of water.",
        keyPoints = listOf(
            "Inside means within something — you are within the boundary",
            "Outside means not inside — beyond the boundary",
            "A boundary line (like a wall or circle edge) separates inside from outside",
        ),
        source = "authored",
    ),
    "Bigger and Smaller" to Lesson(
        explanation = "When we compare two things, one can be bigger and the other smaller. Bigger means taking up more space. Smaller means taking up less space. We can also compare more than two things to find the biggest and smallest.",
        example = "An elephant is bigger than a cat. A mango is bigger than a grape. A button is smaller than a football. Among ant, mouse, dog, and elephant — the ant is the smallest.",
        keyPoints = listOf(
            "Bigger means taking up more space than the thing you compare it to",
            "Smaller means taking up less space than the thing you compare it to",
            "We can rank many things from smallest to biggest",
        ),
        source = "authored",
    ),
    "Top, Bottom, Above, and Below" to Lesson(
        explanation = "We use position words to describe where things are. Top is the highest part of something. Bottom is the lowest part. Above means higher than something else, and below means lower than something else.",
        example = "The top shelf in a cupboard is the highest. A bird sitting on a branch is above the ground. A fish swimming deep in a pond is below the surface. Your head is at the top of your body; your feet are at the bottom.",
        keyPoints = listOf(
            "Top is the highest part of one object; above compares two separate things",
            "Bottom is the lowest part; below means lower than something else",
            "Use these words to describe where things are relative to each other",
        ),
        source = "authored",
    ),
    "Recognising and Naming Numbers 1 to 9" to Lesson(
        explanation = "Numbers 1 to 9 are the first numbers we learn. Each number tells us how many things there are. One is the smallest and nine is the largest of these numbers.",
        example = "One sun in the sky. Two eyes on your face. Five fingers on one hand. Seven days in a week. Nine planets were once counted in our solar system.",
        keyPoints = listOf(
            "Each number from 1 to 9 matches a specific quantity of real things",
            "Counting on fingers helps connect the number name to the quantity",
            "6 and 9 look similar but are different — 6 has the loop at the bottom, 9 has it at the top",
        ),
        source = "authored",
    ),
    "More and Less" to Lesson(
        explanation = "When we have two groups of things, one group can have more and the other less. More means a larger quantity. Less means a smaller quantity. We compare two groups to find which has more and which has less.",
        example = "A bag with 7 marbles has more than a bag with 3 marbles. A plate with 2 biscuits has less than a plate with 6 biscuits. Always count before deciding which is more or less.",
        keyPoints = listOf(
            "More means a larger number or quantity than something else",
            "Less means a smaller number or quantity than something else",
            "Even if objects are spread out, what matters is the total count",
        ),
        source = "authored",
    ),
    "Counting and Matching Quantities" to Lesson(
        explanation = "Counting means saying one number for each object as you point to it. Matching means connecting a number to the right group of objects. Count each object exactly once — do not skip any or count any twice.",
        example = "A teacher puts 5 pencils on a table and asks 5 children to each take one — one pencil for one child. If there are 7 pencils and only 4 children, there are pencils left over.",
        keyPoints = listOf(
            "Count each object exactly once — point to each as you count",
            "The last number you say is the total count",
            "Matching links a number to the correct quantity of objects",
        ),
        source = "authored",
    ),
    "Adding One More" to Lesson(
        explanation = "Adding one more to a number gives the next number. When one more thing joins a group, the total becomes one bigger. This is the simplest kind of addition.",
        example = "There are 2 parrots on a tree. One more joins. Now there are 3 parrots. Put 3 pencils on a table, add 1 more, count them: 1, 2, 3, 4 — you now have 4 pencils.",
        keyPoints = listOf(
            "Adding one more always gives the next number in the counting order",
            "You do not need to recount from the beginning — just count on one step",
            "1+1=2, 2+1=3, 3+1=4, 4+1=5 — the pattern keeps going",
        ),
        source = "authored",
    ),
    "Adding Two Groups Together" to Lesson(
        explanation = "Addition means joining two groups to find how many altogether. We write it using the plus sign (+) and the equals sign (=). For example, 2 cows and 1 cow together make 3 cows.",
        example = "Put 4 red beads on one side and 3 blue beads on the other. Push them together. Count all: 1, 2, 3, 4, 5, 6, 7. So 4 + 3 = 7.",
        keyPoints = listOf(
            "The plus sign (+) joins two groups; the equals sign (=) shows the total",
            "The order does not matter: 3 + 4 is the same as 4 + 3 — both equal 7",
            "Joining the two groups and counting all gives the total (the sum)",
        ),
        source = "authored",
    ),
    "Adding Zero" to Lesson(
        explanation = "Zero means none or nothing. When we add zero to a number, the number stays the same. Adding nothing does not change the amount.",
        example = "You have 3 balloons. No more balloons arrive. You still have 3 balloons. 3 + 0 = 3. A piggy bank with 5 rupees — if you add no coins at all, it still has 5 rupees.",
        keyPoints = listOf(
            "Zero means none or nothing — there are no objects in the group",
            "Adding zero to any number leaves it unchanged: 8 + 0 = 8",
            "0 + 5 = 5 — starting with nothing and getting 5 gives a total of 5",
        ),
        source = "authored",
    ),
    "Taking Away — What is Left?" to Lesson(
        explanation = "Subtraction means taking something away from a group. When we remove some objects, fewer are left. We write subtraction using the minus sign (-).",
        example = "There are 5 apples on a table. You eat 2. Now 3 apples are left. 5 take away 2 leaves 3. We write this as 5 - 2 = 3.",
        keyPoints = listOf(
            "Subtraction means taking away from a group",
            "The minus sign (-) means we are taking away",
            "Count back to subtract: for 8 - 3, count back 3 from 8: 8, 7, 6, 5",
        ),
        source = "authored",
    ),
    "Subtracting Zero" to Lesson(
        explanation = "When we take away zero from a number, nothing is removed. The number stays the same. Subtracting zero is just like adding zero — the amount does not change.",
        example = "A bowl has 7 oranges. You take away none. The bowl still has 7 oranges. 7 - 0 = 7. A jar of biscuits — if no one eats any, the jar is still full.",
        keyPoints = listOf(
            "Subtracting zero never changes the number: 9 - 0 = 9",
            "Only subtracting the number itself gives zero: 5 - 5 = 0",
            "This rule connects to adding zero — both leave the number unchanged",
        ),
        source = "authored",
    ),
    "Subtraction as the Opposite of Addition" to Lesson(
        explanation = "Addition and subtraction are opposites. If adding 3 to 4 gives 7, then taking 3 away from 7 gives back 4. We can use this to check our answers.",
        example = "You put 3 apples in a basket that already has 4 apples. Now there are 7 (4 + 3 = 7). Then you take the 3 apples out. You are back to 4 (7 - 3 = 4). Addition and subtraction undo each other.",
        keyPoints = listOf(
            "Addition and subtraction are opposite operations — they undo each other",
            "Every addition fact has matching subtraction facts: 4+5=9 means 9-5=4 and 9-4=5",
            "Use addition to check subtraction: if 8-3=5, check with 5+3=8",
        ),
        source = "authored",
    ),
    "Recognising and Naming Numbers 10 to 20" to Lesson(
        explanation = "After 9 comes 10, then 11, 12, and so on up to 20. These are bigger numbers that come after the single-digit numbers we already know. Ten is a special number because it has a one and a zero.",
        example = "A cricket team has 11 players. There are 12 months in a year. A fortnight is 14 days. A school class might have 20 students.",
        keyPoints = listOf(
            "Numbers 10 to 20 come after all fingers are used when counting",
            "10 comes after 9 — it has a 1 and a 0",
            "In 11, the first digit 1 represents one ten, and the second 1 represents one unit",
        ),
        source = "authored",
    ),
    "Ten as a Group" to Lesson(
        explanation = "Ten is a very important number. We can group ten objects together and call it one ten. Numbers from 11 to 19 all have one ten plus some extra ones. This is the beginning of understanding place value.",
        example = "Think of 10 pencils bundled with a rubber band — that bundle is one ten. Now add 3 loose pencils. You have one ten and three ones, which is 13 (thirteen). 10 + 3 = 13.",
        keyPoints = listOf(
            "Ten objects together make one group of ten",
            "Numbers 11–19 are made of one ten and some ones: 14 = 1 ten + 4 ones",
            "Place value: the first digit tells how many tens, the second tells how many ones",
        ),
        source = "authored",
    ),
    "Ordering and Comparing Numbers 10 to 20" to Lesson(
        explanation = "Just like numbers 1 to 9, we can put numbers 10 to 20 in order and compare them. A number that comes later in counting is bigger. A number that comes earlier is smaller.",
        example = "On a number line from 10 to 20, numbers get bigger as you move right. 16 is to the right of 12, so 16 is bigger than 12. In a queue, student number 17 is further back than number 13 — 17 is greater.",
        keyPoints = listOf(
            "On a number line, numbers to the right are bigger",
            "A number that comes later in counting is greater",
            "Greater than means bigger; less than means smaller",
        ),
        source = "authored",
    ),
    // ── Class 1 EVS lessons ───────────────────────────────────
    "Members of My Family" to Lesson(
        explanation = "A family is a group of people who live together and care for each other. Families can be small (just parents and children) or large joint families with grandparents, aunts, and uncles. Every family member has a special role.",
        example = "In Riya's family: her father earns money, her mother cooks and teaches her, her grandmother tells stories, and her grandfather waters plants. Each person plays a unique role that keeps the family happy and running.",
        keyPoints = listOf("Every family member has a role that helps the whole family", "Families can be small or large — all are equally special", "Grandparents are the parents of your mother or father"),
        source = "authored",
    ),
    "How We Help Each Other" to Lesson(
        explanation = "Family members help each other every day. Even children can do small tasks — keeping their room tidy, watering plants, or laying the table. When everyone shares the work, the home is happier and no one person is overloaded.",
        example = "Arjun keeps his school bag in the right place, folds his clothes, and feeds the dog. His sister waters the plants. His parents cook and earn money. Everybody helps, everybody matters — even small acts count.",
        keyPoints = listOf("Even small tasks like tidying toys or watering plants are helpful", "Helping at home is a responsibility, not just a chore", "Sharing work makes the home a happier, cleaner place"),
        source = "authored",
    ),
    "Our Home" to Lesson(
        explanation = "A home is the place where a family lives. It provides shelter — protection from rain, cold, heat, and danger. Homes come in many types: flats, houses, mud huts, bamboo shelters. Each home has different rooms: bedroom, kitchen, bathroom, and living room.",
        example = "Meena lives in a flat in a city. Her cousin lives in a mud house in a village. Both are homes — they both give shelter and safety to their families. The kitchen is where food is cooked; the bedroom is where the family sleeps.",
        keyPoints = listOf("A home provides shelter and safety — its primary purpose", "Different rooms serve different purposes: cooking, sleeping, bathing", "Homes come in many types — all are equally valid"),
        source = "authored",
    ),
    "Parts of a Plant" to Lesson(
        explanation = "A plant has five main parts, each with a specific job. Roots hold the plant in soil and absorb water. The stem carries water and food upward. Leaves make food using sunlight. Flowers produce seeds. Fruits protect seeds and help them spread.",
        example = "Look at a mango tree: roots underground absorb water, the trunk (stem) carries it up, green leaves make food, white flowers bloom in spring, and green mangoes (fruits) grow containing seeds inside.",
        keyPoints = listOf("Roots = anchor + water absorption", "Leaves = food factory using sunlight", "Flowers → fruits → seeds — the plant's way of reproducing"),
        source = "authored",
    ),
    "Types of Plants — Trees, Shrubs, and Herbs" to Lesson(
        explanation = "Plants are classified by size and structure. Trees are tall with a single thick, woody trunk. Shrubs are medium-sized and bushy with many stems. Herbs are small and soft. We use all three types — for shade, flowers, food, and medicine.",
        example = "In a school garden: the big banyan tree = tree. The rose bushes = shrubs. The small tulsi plant = herb. Three sizes, three types — all are plants! Neem (tree), henna (shrub), and mint (herb) are common examples.",
        keyPoints = listOf("Trees: tall, single thick woody trunk (mango, neem, banyan)", "Shrubs: medium, bushy, many stems (rose, henna, hibiscus)", "Herbs: small, soft (mint, coriander, tulsi)"),
        source = "authored",
    ),
    "Plants Give Us Food" to Lesson(
        explanation = "We eat every part of plants — roots (carrot, radish), stems (sugarcane), leaves (spinach, cabbage), flowers (cauliflower), fruits (mango, tomato), and seeds (rice, wheat, dal). Plants are the primary source of food for humans and animals.",
        example = "A typical Indian meal: rice (seeds), dal (seeds/lentils), palak sabzi (leaves), roti (wheat seeds ground into flour), and a banana (fruit). Your entire meal came from different parts of different plants!",
        keyPoints = listOf("Roots: carrot, radish, beetroot", "Seeds: rice, wheat, all dals and pulses", "Leaves: spinach, cabbage — Fruits: mango, banana, tomato"),
        source = "authored",
    ),
    "Wild Animals and Pet Animals" to Lesson(
        explanation = "Wild animals live freely in nature — forests, jungles, deserts — and find their own food. Pet (domestic) animals live with or near humans and depend on people for food and care. Wild animals belong in their natural habitat.",
        example = "Ramu's dog Moti is a pet — it lives at home and Ramu feeds it. In the forest nearby, tigers and foxes roam freely, hunt their own food, and live without human help. We see wild animals in zoos or wildlife sanctuaries.",
        keyPoints = listOf("Wild animals: live in nature, find own food (tiger, elephant, deer)", "Pet/domestic animals: live with humans, cared for by people (dog, cow, hen)", "Wild animals should NOT be kept as pets — they need their natural habitat"),
        source = "authored",
    ),
    "What Animals Eat" to Lesson(
        explanation = "Animals are classified by what they eat. Herbivores eat only plants (cow, rabbit, deer). Carnivores eat only other animals/meat (lion, eagle, snake). Omnivores eat both plants and animals (dog, crow, bear, humans). This classification helps us understand food chains in nature.",
        example = "A cow eats grass → herbivore. A lion hunts deer → carnivore. A crow eats grains and insects → omnivore. Humans eat rice, vegetables, and also milk and eggs → omnivores too.",
        keyPoints = listOf("Herbivore = plants only (cow, rabbit, goat)", "Carnivore = meat only (lion, eagle, crocodile)", "Omnivore = both plants and animals (crow, bear, humans)"),
        source = "authored",
    ),
    "Animal Homes" to Lesson(
        explanation = "Every animal has a home (habitat) suited to its needs. Birds build nests in trees. Lions rest in dens. Fish live in water. Rabbits live in underground burrows. Bees build hives. Each home provides safety, warmth, and easy access to food.",
        example = "A sparrow's nest high in a tree keeps eggs safe from cats. A rabbit's underground burrow stays warm and hidden from foxes. A bee hive stores honey and protects the colony. Each home is perfectly adapted to the animal's needs.",
        keyPoints = listOf("Nest (bird), Den (lion), Hive (bee), Burrow (rabbit), Water (fish)", "Animal homes provide safety, warmth, and food access", "Removing an animal from its natural home harms it"),
        source = "authored",
    ),
    "External Parts of Our Body" to Lesson(
        explanation = "Our body has many external (outside) parts we can see and touch — head, neck, shoulders, arms, hands, fingers, chest, stomach, back, legs, feet, and toes. Each part has a specific use. Our sense organs (eyes, ears, nose, tongue, skin) are also external parts.",
        example = "We write with our fingers, run with our legs, see with our eyes, hear with our ears, and smell with our nose. Even toes — which we rarely think about — help us balance when we stand and walk.",
        keyPoints = listOf("Every external body part has a specific, important function", "Limbs = arms and legs — used for movement and work", "Sense organs are on the outside: eyes, ears, nose, tongue, skin"),
        source = "authored",
    ),
    "Our Five Senses" to Lesson(
        explanation = "We have five senses: Sight (eyes), Hearing (ears), Smell (nose), Taste (tongue), Touch (skin). Each sense gives different information about the world. Our senses work together — when eating, we use all five senses at once.",
        example = "Eating a mango: EYES see its yellow colour, NOSE smells its fragrance, TONGUE tastes sweetness, HANDS feel its smooth skin, EARS hear the sound of biting. All five senses experienced in one moment!",
        keyPoints = listOf("Sight (eyes), Hearing (ears), Smell (nose), Taste (tongue), Touch (skin)", "All five senses are equally important — no one sense is best", "Senses warn us of danger: smell detects smoke, touch detects heat"),
        source = "authored",
    ),
    "Keeping Our Body Clean and Healthy" to Lesson(
        explanation = "Good hygiene habits protect us from germs and disease. We should bathe daily, brush teeth twice, wash hands before eating and after the toilet, cut nails, and wash hair regularly. Eating healthy food, drinking clean water, sleeping 8–10 hours, and exercising also keep the body strong.",
        example = "Priya brushes teeth → bathes → washes hands before breakfast → washes hands after playing. At night she brushes teeth again. These 5 simple habits block most germs from entering her body and causing illness.",
        keyPoints = listOf("Wash hands before eating and after the toilet — most important habit", "Brush teeth twice daily — morning and night", "Sleep 8–10 hours + exercise + eat vegetables for overall health"),
        source = "authored",
    ),
    "Why We Need Food" to Lesson(
        explanation = "Food is our body's fuel — it provides energy to work, play, think, and grow. Food also helps repair damaged cells and fight illness. Without food, we feel weak and cannot function. Different foods provide different things: energy, growth, and protection.",
        example = "After cricket practice, Amit feels hungry and weak — his fuel is empty. He eats two rotis and drinks milk. Within minutes he feels energetic. Food refuelled his body, just like petrol refuels a car.",
        keyPoints = listOf("Food gives energy for all activities — without it, we feel weak", "Food helps the body grow and repair itself", "Different foods give different nutrients — variety is important"),
        source = "authored",
    ),
    "Healthy and Unhealthy Food" to Lesson(
        explanation = "Healthy foods — fruits, vegetables, dal, rice, milk, roti — give the body good nutrients. Unhealthy/junk foods — chips, sweets, cold drinks, fried snacks — give little nutrition and can cause obesity, tooth decay, and illness if eaten too often. Mostly eat healthy; junk food is an occasional treat.",
        example = "Mohan eats chips and cold drinks daily. After months, he is tired easily, his teeth hurt, and he has gained weight. His friend Sunil, who eats dal, vegetables, and fruit daily, is energetic and healthy. Same age, very different diets → very different health.",
        keyPoints = listOf("Healthy: fruits, vegetables, dal, milk, whole grains", "Junk/unhealthy: chips, sweets, fried snacks, cold drinks", "Eat healthy most of the time; junk food only sometimes"),
        source = "authored",
    ),
    "Where Does Our Food Come From?" to Lesson(
        explanation = "Our food comes from two main sources: plants (rice, wheat, vegetables, fruits, dal) and animals (milk, eggs, meat, honey). Farmers grow most plant food and rear animals. Food travels from farms to markets to our homes — appreciating this helps us avoid waste.",
        example = "A plate of dosa: rice and lentils (plants grown by farmers), fermented into batter. Coconut chutney from a coconut tree (plant). Ghee on top from cow's milk (animal). One meal = many plants, one animal, and the work of many farmers.",
        keyPoints = listOf("Plants: rice, wheat, all vegetables, fruits, dal", "Animals: milk, eggs, meat, fish, honey", "Farmers grow and rear our food — their work feeds everyone"),
        source = "authored",
    ),
    "Uses of Water" to Lesson(
        explanation = "Water is essential for all life. We use it for drinking, cooking, bathing, washing, watering plants, and farming. Animals drink water. Industries use water. Electricity is generated using water (hydropower). Without water, no living thing can survive.",
        example = "In one morning, Kavya uses water to brush teeth, bathe, drink, cook porridge, and water the tulsi plant — 5 uses before 9 AM. And that does not count the water used to grow the food she ate or the electricity she used!",
        keyPoints = listOf("Uses: drinking, cooking, bathing, washing, farming, industry", "All living things — plants, animals, humans — need water", "Water is used far beyond the home: in farms, factories, and power stations"),
        source = "authored",
    ),
    "Sources of Water" to Lesson(
        explanation = "Water comes from natural sources (rain, rivers, lakes, ponds, underground wells) and man-made systems (taps, pipelines, hand pumps, water tanks). Rain is the original source of all fresh water — it fills rivers and underground stores. Tap water originates from rivers or underground water that is cleaned and piped to homes.",
        example = "City water: Rain → river → water treatment plant → pipes → your tap. Village water: Rain → seeps underground → well. In both cases, rain started the journey. All fresh water ultimately comes from rain.",
        keyPoints = listOf("Natural sources: rain, rivers, lakes, ponds, wells", "Man-made: taps, pipelines, hand pumps, tanks", "Rain is the primary source of ALL fresh water on Earth"),
        source = "authored",
    ),
    "Saving Water — Why and How" to Lesson(
        explanation = "Clean fresh water is limited — not all water on Earth is drinkable. Many people worldwide lack clean water. We must save water by turning off taps when not in use, taking short showers, fixing leaks, reusing water for plants, and not wasting it in play.",
        example = "A dripping tap wastes 20 litres per day — that is 7,300 litres per year, enough for one person to drink for 10 years! Fixing one tap = saving enormous amounts of water. Small habits, huge impact.",
        keyPoints = listOf("Turn off taps when not using — even 30 seconds saves litres", "Fix dripping/leaking taps immediately", "Reuse cooking or washing water for plants — zero extra cost"),
        source = "authored",
    ),
    "People in Our Neighbourhood" to Lesson(
        explanation = "A neighbourhood has many helpers who serve the community — doctor, teacher, shopkeeper, postman, police officer, garbage collector, and more. Each helper has a specific job that makes life safer, healthier, and easier for everyone in the area.",
        example = "In Tara's neighbourhood: the doctor treats illness, the shopkeeper provides groceries, the postman delivers letters, the police keep the area safe, and the garbage collector keeps streets clean. Remove any one of them and life becomes harder for everyone.",
        keyPoints = listOf("Every community helper is important — no role is 'less important'", "Doctor = health, Teacher = education, Postman = communication", "Police = safety, Garbage collector = cleanliness and hygiene"),
        source = "authored",
    ),
    "Places in Our Neighbourhood" to Lesson(
        explanation = "A neighbourhood has many important places: school (learning), hospital/clinic (health), market (shopping), park (recreation), post office (communication), police station (safety), library (books), and places of worship. Each place serves a different community need.",
        example = "Sahil's mother is sick → clinic. They need vegetables → market. Sahil wants to play → park. Father needs to send a parcel → post office. Different needs, different places — the neighbourhood has a place for every need.",
        keyPoints = listOf("School = learning, Hospital = health, Market = buying food", "Park = play and exercise, Library = books and learning", "Post office = communication, Police station = safety"),
        source = "authored",
    ),
    "Being a Good Neighbour" to Lesson(
        explanation = "A good neighbour is kind, respectful, and considerate. They greet others, keep shared spaces clean, avoid loud noise at night, help in times of need, and respect others' privacy. Good neighbours build safe, caring communities.",
        example = "When Anil's neighbour Mrs Sharma is ill, Anil's mother sends food. During a festival, families celebrate together. During a water shortage, families share their stored water. These small acts of care make the neighbourhood feel like an extended family.",
        keyPoints = listOf("Greet neighbours — a simple habit that builds community", "Keep shared spaces (stairs, parks, lifts) clean — everyone's responsibility", "Help neighbours in need — especially elderly or sick ones"),
        source = "authored",
    ),
    "What is Weather?" to Lesson(
        explanation = "Weather is what the outdoor air is like on any given day — sunny, cloudy, rainy, windy, hot, cold, or foggy. Weather changes day to day and even hour to hour. We observe weather by looking at the sky and feeling the air, and we adapt by choosing what to wear and what to do.",
        example = "Monday: cloudy and rainy → Priya takes an umbrella. Tuesday: sunny and hot → she wears cotton and drinks water. Wednesday: foggy and cold → she wears a sweater. Three days, three different weathers, three different responses.",
        keyPoints = listOf("Weather = daily outdoor conditions (sun, rain, wind, temperature)", "Weather changes every day and affects our clothing and activities", "Keep a weather diary to observe patterns"),
        source = "authored",
    ),
    "The Four Seasons" to Lesson(
        explanation = "India has three main seasons: Summer (hot, March–June), Monsoon/Rainy (wet, July–September), and Winter (cold, November–February). Each season brings different weather, different crops, and different activities. Seasons repeat in the same order every year.",
        example = "Summer: hot, mangoes ripen, wear cotton, drink cold water. Monsoon: rain, rivers fill, farmers plant rice, use umbrellas. Winter: cold, wear sweaters, eat warm food, oranges available. Three very different ways of living the same life!",
        keyPoints = listOf("Summer: hot (March–June) — mango season, wear light clothes", "Monsoon: rainy (July–September) — farmers plant crops", "Winter: cold (Nov–Feb) — wear sweaters, orange season"),
        source = "authored",
    ),
    "How Weather Affects Our Life" to Lesson(
        explanation = "Weather directly affects our clothing, food, travel, and activities every day. Extreme weather — floods (too much rain), droughts (too little rain), storms — can disrupt daily life seriously. Learning basic safety for each weather type protects us.",
        example = "Heavy rain flooded roads and closed Saurav's school for two days. His family ate stored vegetables because they could not reach the market. Even a few rainy days completely changed daily life — showing how powerful weather is.",
        keyPoints = listOf("Hot → light clothes, more water; Cold → warm clothes, warm food", "Heavy rain can flood roads and disrupt school and work", "Storm safety: stay indoors, away from trees and water"),
        source = "authored",
    ),
    "Means of Transport" to Lesson(
        explanation = "Means of transport are vehicles and methods used to travel from one place to another. They are classified by where they travel: land transport (car, bus, train, bicycle), water transport (boat, ship, ferry), and air transport (aeroplane, helicopter). We choose based on distance and destination.",
        example = "Ravi takes a bus to school (land). His uncle travels to Mumbai by train (land). His aunt flies to London by aeroplane (air). Fishermen use boats on the river (water). Each person chose the right transport for their journey.",
        keyPoints = listOf("Land: car, bus, train, bicycle, auto", "Water: boat, ship, ferry, steamboat", "Air: aeroplane, helicopter — fastest but expensive"),
        source = "authored",
    ),
    "Old and New Ways of Travelling" to Lesson(
        explanation = "People once travelled by walking, riding animals (horses, camels, elephants), or using bullock carts and simple boats. Modern transport — cars, trains, aeroplanes — is much faster and carries more people. However, modern engines burn fuel and cause air pollution. Old transport was slower but eco-friendly.",
        example = "Our grandparents walked or took bullock carts for journeys that now take minutes by car. Camels carried goods across deserts — today trucks do the same faster. Faster is not always better: aeroplanes are fastest but cause the most pollution per person.",
        keyPoints = listOf("Old transport: walking, animal carts, boats — slow but no pollution", "New transport: cars, trains, planes — fast but burn fossil fuels", "Air pollution from vehicles is a serious environmental problem"),
        source = "authored",
    ),
    "Road Safety Rules" to Lesson(
        explanation = "Roads are shared by pedestrians, cyclists, and vehicles. Traffic lights control vehicle flow: Red = stop, Yellow = get ready, Green = go. Pedestrians must use zebra crossings, walk on footpaths, and look both ways before crossing. Never play on roads — it is extremely dangerous.",
        example = "Raj and his mother approach a road. They walk to the zebra crossing, wait for the signal, look left-right-left, and cross quickly when it is safe. This 'look left-right-left' habit takes 5 seconds and could save your life.",
        keyPoints = listOf("Red = stop, Yellow = get ready, Green = go", "Always cross at a zebra crossing — never between cars", "Look LEFT, RIGHT, then LEFT again before crossing any road"),
        source = "authored",
    ),
    // ── Class 1 English lessons ───────────────────────────────
    "Looking at Pictures and Telling Stories" to Lesson(
        explanation = "Before we read words, we read pictures. A picture tells us a story — who is in it, what they are doing, and where they are. Looking carefully at pictures and describing them prepares us for reading and writing.",
        example = "Look at a picture of a girl playing with a ball in a garden. Ask: Who? A girl. What? Playing. Where? Garden. Now make a sentence: 'The girl is playing in the garden.' You just read the picture like a story!",
        keyPoints = listOf(
            "Pictures carry meaning — who, what, and where",
            "Describing a picture builds early reading skills",
            "Making a sentence about a picture is the first step to writing",
        ),
        source = "authored",
    ),
    "Recognising Letters — Big and Small" to Lesson(
        explanation = "Every letter has two forms — a capital (big) letter and a small (lowercase) letter. Capital and small letters make the same sound but look different. We use capital letters at the start of names and sentences.",
        example = "The letter A is written as 'A' (capital) and 'a' (small). Both say the same sound /a/. Your name starts with a capital letter — like 'Rani' starts with big R. The sentence 'She runs fast.' starts with capital S.",
        keyPoints = listOf(
            "Capital and small letters are pairs — same sound, different shape",
            "All 26 letters have a capital and a small form",
            "Names and the first word of a sentence begin with a capital letter",
        ),
        source = "authored",
    ),
    "Listening and Speaking — Sounds Around Us" to Lesson(
        explanation = "English is first a spoken language. Every letter makes a sound. Before we read and write, we listen and speak. We can count sounds in words by clapping — one clap per sound. This is called phoneme awareness.",
        example = "Say the word 'cat' slowly: /k/ - /a/ - /t/. Three sounds, three claps. Say 'bus': /b/ - /u/ - /s/. Three sounds again. Listening for sounds in words helps us read and spell them later.",
        keyPoints = listOf(
            "Words are made of separate sounds we can hear and count",
            "Clapping once per sound helps identify phonemes",
            "Listening carefully is the foundation of reading",
        ),
        source = "authored",
    ),
    "Letters and Their Sounds (Phonics)" to Lesson(
        explanation = "Every letter of the English alphabet makes at least one sound. Phonics is learning to match letters to sounds. When we know letter sounds, we can read new words by blending sounds together — like /m/ + /a/ + /p/ = 'map'.",
        example = "A says /a/ (ant), B says /b/ (ball), S says /s/ (snake), M says /m/ (mango). Now blend: /s/ + /a/ + /t/ = 'sat'. You just read a word by sounding it out — that is phonics in action.",
        keyPoints = listOf(
            "Each letter has its own sound — learn it, don't just know the letter name",
            "Blending sounds left to right makes words",
            "Phonics lets you read words you have never seen before",
        ),
        source = "authored",
    ),
    "Alphabet Order — A to Z" to Lesson(
        explanation = "The 26 English letters always go in a fixed order: A B C D E F G H I J K L M N O P Q R S T U V W X Y Z. This is called alphabetical order. Knowing it helps us use dictionaries and organise information.",
        example = "In a dictionary, 'apple' comes before 'ball' because A comes before B. In a class register, Aisha comes before Bhavna. Alphabetical order: every letter has a fixed place from A (1st) to Z (26th).",
        keyPoints = listOf(
            "The alphabet has 26 letters in one fixed order, A to Z",
            "Alphabetical order is used in dictionaries, registers, and lists",
            "Know which letter comes before and after any given letter",
        ),
        source = "authored",
    ),
    "Words Beginning with Each Letter" to Lesson(
        explanation = "Every letter starts many words. Learning one keyword for each letter (like A for Apple) helps us remember the letter and its sound. We can also play 'I spy' to find words that begin with different letter sounds in our environment.",
        example = "Look around: D for Door, W for Window, B for Board, F for Fan, C for Chair. The things in your classroom teach you letters! 'I spy something beginning with /d/ — Door!' This game links letters to real objects.",
        keyPoints = listOf(
            "Every letter starts hundreds of words — we learn one keyword per letter",
            "Real objects around us connect letter sounds to meaning",
            "'I spy' is a fun way to practise starting sounds",
        ),
        source = "authored",
    ),
    "What is a Rhyme?" to Lesson(
        explanation = "Rhyming words end with the same sound. When two words sound the same at the end, they rhyme. Rhymes are about sound, not spelling — 'bear' and 'there' rhyme even though they look different. Rhymes make poems fun and easy to remember.",
        example = "'Cat, bat, hat, mat, rat' — all rhyme because they end in /at/. 'Moon and spoon' rhyme (both end in /oon/). 'Star and car' rhyme (both end in /ar/). Listen for the ending sound to find rhymes.",
        keyPoints = listOf(
            "Rhyming words share the same ending sound",
            "Rhyme is about sound — not spelling",
            "Finding rhymes means listening carefully to word endings",
        ),
        source = "authored",
    ),
    "Reading a Simple Poem Aloud" to Lesson(
        explanation = "A poem is meant to be read aloud. When we read a poem, we use rhythm — a beat — and expression, making our voice rise and fall to match the feeling. Reading with rhythm means tapping the beat and not rushing.",
        example = "Tap your desk as you say: 'Jack and Jill WENT up the HILL.' The capital words get the beat — WENT and HILL. The pattern of beats is the rhythm. Poems like 'Twinkle Twinkle' have a strong, regular beat that makes them beautiful.",
        keyPoints = listOf(
            "Poems are written to be heard — read them aloud",
            "Rhythm is the beat pattern — tap it to feel it",
            "Expression means using your voice to show the poem's feeling",
        ),
        source = "authored",
    ),
    "Understanding a Poem — Its Meaning" to Lesson(
        explanation = "Poems use carefully chosen words to create pictures and feelings in our minds. To understand a poem, ask: What is it about? What picture does it create? How does it make me feel? Answering these three questions shows true comprehension.",
        example = "Poem: 'Little drops of water, little grains of sand, make the mighty ocean and the pleasant land.' Picture: tiny water drops and sand grains. Meaning: small things together make something big. Feeling: wonder and appreciation.",
        keyPoints = listOf(
            "Ask: What is the poem about? (topic)",
            "Ask: What picture does it paint? (imagery)",
            "Ask: How does it make me feel? (emotion)",
        ),
        source = "authored",
    ),
    "What is a Sentence?" to Lesson(
        explanation = "A sentence is a complete thought. It has two parts: the subject (who or what) and the predicate (what they do or are). Every sentence starts with a capital letter and ends with a full stop, question mark, or exclamation mark.",
        example = "'The cat drinks milk.' — Subject: The cat. Action: drinks milk. Complete thought: yes! Compare: 'A big cat' — this has no action, so it is NOT a sentence. It is just a phrase.",
        keyPoints = listOf(
            "A sentence expresses a complete thought — subject + action",
            "Starts with a capital letter",
            "Ends with a full stop (.), question mark (?), or exclamation mark (!)",
        ),
        source = "authored",
    ),
    "Naming Words — Nouns" to Lesson(
        explanation = "A noun is a naming word — the name of a person, place, animal, or thing. Every object, living creature, and place has a noun. Nouns are the building blocks of sentences — they tell us WHO or WHAT the sentence is about.",
        example = "In the sentence 'The girl ate a mango under the tree' — girl, mango, and tree are all nouns. Girl is a person, mango is a thing, tree is a thing. Look around: desk, book, fan, teacher, school — all nouns!",
        keyPoints = listOf(
            "Nouns name people, places, animals, and things",
            "Find nouns by asking WHO or WHAT",
            "Every object and person you can think of has a noun",
        ),
        source = "authored",
    ),
    "Action Words — Verbs" to Lesson(
        explanation = "A verb is an action word — it tells us what someone or something does. Without a verb, there is no sentence. Words like run, eat, sleep, jump, sing, and write are all verbs. Even thinking, loving, and being are verbs.",
        example = "'The frog jumps.' — jumps is the verb. 'She reads a book.' — reads is the verb. 'They are happy.' — are is the verb (a being verb). If you can act it out — stand, run, clap, eat — it is a verb.",
        keyPoints = listOf(
            "Verbs are action words — they tell us what happens",
            "Every sentence must have a verb",
            "Find the verb by asking WHAT does the subject do?",
        ),
        source = "authored",
    ),
    "Parts of a Story — Beginning, Middle, End" to Lesson(
        explanation = "Every story has three parts: beginning (introduces characters and setting), middle (the main events and problem), and end (how the problem is solved). Using 'first', 'then', and 'finally' helps us retell a story in the right order.",
        example = "Tortoise and Hare: Beginning — they decide to race. Middle — the hare sleeps; the tortoise keeps going. End — the tortoise wins! First → Then → Finally. Three parts, complete story.",
        keyPoints = listOf(
            "Beginning = who is in the story and where it happens",
            "Middle = the main action or problem",
            "End = how the problem is solved (use 'finally')",
        ),
        source = "authored",
    ),
    "Characters and Setting" to Lesson(
        explanation = "Characters are the people, animals, or creatures in a story. Setting is where and when the story happens — the place and the time. Together, characters and setting create the world of the story in our imagination.",
        example = "Goldilocks and the Three Bears: Characters = Goldilocks, Papa Bear, Mama Bear, Baby Bear. Setting = a forest cottage in the morning. Knowing the characters and setting helps us picture the whole story world.",
        keyPoints = listOf(
            "Characters = who is in the story",
            "Setting = where (place) and when (time) the story happens",
            "Describe a character using adjectives: brave, kind, curious",
        ),
        source = "authored",
    ),
    "Reading with Understanding — Answering Questions" to Lesson(
        explanation = "Reading comprehension means understanding what we read and showing it by answering questions. Some answers are directly in the text — just find them. Others need us to think and use clues. The FIND-THINK method: first FIND the answer in the text; if not there, THINK using clues.",
        example = "Text: 'Sonu found a puppy near the gate. He gave it water and biscuits.' Q: What did Sonu give? FIND — 'water and biscuits' (directly in the text). Q: Is Sonu kind? THINK — he helped the puppy, so yes, he seems kind.",
        keyPoints = listOf(
            "FIND: look for the answer directly in the passage",
            "THINK: use clues and your own reasoning when the answer isn't stated",
            "Always re-read the passage before answering",
        ),
        source = "authored",
    ),
    // ── Class 2 EVS authored lessons ─────────────────────────────
    "Types of Families — Nuclear and Joint" to Lesson(
        explanation = "A nuclear family has only parents and their children. A joint family has grandparents, parents, children, aunts, uncles, and cousins all living together. Father's brother = uncle. Father's sister = aunt. Mother's parents = nana/nani (maternal grandparents). Father's parents = dada/dadi (paternal grandparents).",
        example = "Priya's family: mother, father, brother (4 people) = nuclear. Ravi's family: grandparents, parents, 2 uncles, 2 aunts, 5 cousins (14 people) = joint. Both types are common across India.",
        keyPoints = listOf("Nuclear = parents + children only", "Joint = multiple generations, one home", "Both types have advantages — more support vs more privacy"),
        source = "authored",
    ),
    "Roles and Responsibilities in a Family" to Lesson(
        explanation = "Every family member has a role. Parents earn, cook, clean, and care. Grandparents share wisdom and stories. Children: go to school, help with small tasks, show respect. When all share responsibility, no one is overburdened. Children's age-appropriate tasks: keep room tidy, lay the table, water plants, put away toys.",
        example = "Arjun's family: Father → works, buys groceries. Mother → cooks, helps with homework. Grandmother → stories, watches Arjun. Grandfather → waters plants. Arjun → tidy room, lays table. Everyone contributes — nobody is unimportant.",
        keyPoints = listOf("All family members have responsibilities — including children", "Sharing tasks prevents anyone from being overburdened", "Children's tasks: tidy room, lay table, water plants, pack school bag"),
        source = "authored",
    ),
    "Friends — Choosing and Being a Good Friend" to Lesson(
        explanation = "Good friends are honest, kind, supportive, and fair. They share, take turns, help during difficulties, and tell the truth. A true friend disagrees with you when you are wrong — not just to please you. Resolving conflicts by talking, not abandoning the friendship, is a sign of maturity.",
        example = "Tara fell during recess. Divya stayed with her, helped her to the teacher, and waited — instead of playing. After school, both played happily. That is what being a good friend means — beyond just playing together.",
        keyPoints = listOf("Good friends: honest, kind, supportive in difficulty", "True friends tell hard truths — flattering friends are not always good friends", "Conflicts: talk and resolve, don't abandon the friendship"),
        source = "authored",
    ),
    "Parts of a Plant and Their Functions" to Lesson(
        explanation = "6 plant parts and their jobs: Roots — anchor plant + absorb water/minerals. Stem — transports water/food between roots and leaves. Leaves — photosynthesis (sunlight + water + CO₂ → food). Flowers — attract pollinators. Fruits — protect seeds. Seeds — grow into new plants. All parts are interdependent.",
        example = "Mango tree: roots underground (anchor + water), thick trunk/stem (transport), broad leaves (photosynthesis), white flowers (attract bees), green mango fruit (protects seed), large seed inside (future tree). Damage any one part → whole tree suffers.",
        keyPoints = listOf("Roots: anchor + absorb. Stem: transport. Leaves: make food (photosynthesis)", "Flowers: attract pollinators. Fruits: protect seeds. Seeds: new plants", "All 6 parts are interdependent — damage one, all suffer"),
        source = "authored",
    ),
    "Plants We Eat — Which Part Do We Eat?" to Lesson(
        explanation = "Root foods: carrot, radish, beetroot. Stem foods: sugarcane, potato (modified stem/tuber — NOT a root). Leaf foods: spinach, cabbage, curry leaves. Flower foods: cauliflower, broccoli. Fruit foods: mango, tomato, brinjal, cucumber (botanical fruits — developed from flowers, contain seeds). Seed foods: rice, wheat, dal, peas.",
        example = "One balanced meal hits all plant parts: Rice (seed) + Dal (seed) + Spinach (leaf) + Carrot salad (root) + Cauliflower curry (flower) + Mango dessert (fruit). A thali as a botany lesson!",
        keyPoints = listOf("Potato = modified stem (tuber), NOT a root — it has 'eyes' that are buds", "Tomato, brinjal, cucumber = botanical FRUITS (from flower, contain seeds)", "One Indian thali can contain root, stem, leaf, flower, fruit, and seed foods"),
        source = "authored",
    ),
    "Uses of Plants — Beyond Food" to Lesson(
        explanation = "Plants give us: (1) Oxygen to breathe — from photosynthesis. (2) Wood for furniture, houses, paper. (3) Cotton and jute for clothes. (4) Medicines: neem (antibacterial), tulsi (colds/coughs), aloe vera (skin). (5) Rubber from rubber trees. (6) Shade and cooling. (7) Roots prevent soil erosion.",
        example = "One morning uses plants without noticing: cotton mattress → cotton shirt → wooden chair → paper → neem toothpaste → breathing oxygen. Plants are in EVERYTHING.",
        keyPoints = listOf("Plants give oxygen, food, wood, cotton, medicine, rubber, paper, shade", "Medicinal plants: neem (antibacterial), tulsi (colds), aloe vera (burns/skin)", "Trees prevent flooding and soil erosion — cutting too many creates disasters"),
        source = "authored",
    ),
    "Domestic Animals and Their Uses" to Lesson(
        explanation = "Domestic animals live with and depend on humans. Key animals and their uses: Cow/Buffalo → milk. Bullock → plough fields. Horse/Donkey → carry loads. Dog → guard, search-rescue. Hen → eggs. Sheep → wool. Camel → desert transport. Silk worm → silk. In exchange for their service, we must provide food, shelter, water, and veterinary care.",
        example = "Ramesh's village: Cow gives 10L milk/day → drink + sell. Bullock ploughs 2 acres/day. Dog Bholu guards at night. Three animals, three completely different jobs — all essential.",
        keyPoints = listOf("Domestic animals depend on humans for food, shelter, water, and medical care", "Different animals serve different purposes — milk, ploughing, guarding, wool", "We have a duty of care to domestic animals in return for their service"),
        source = "authored",
    ),
    "Wild Animals and Their Habitats" to Lesson(
        explanation = "Wild animals live in natural habitats perfectly suited to them. Tiger (forest) → stripes for camouflage. Camel (desert) → hump stores FAT (not water), wide feet for sand. Polar bear (Arctic) → thick fur traps heat. Dolphin (ocean) → streamlined for speed. Penguin (Antarctica) → huddling, fat layers for cold. Each body feature is an adaptation.",
        example = "Camel common misconception: the hump stores FAT as energy reserve, not water. Camels conserve water through other mechanisms — they urinate less and sweat minimally. Wide feet = natural snowshoes for sand.",
        keyPoints = listOf("Adaptation = physical feature that helps survival in a specific habitat", "Tiger stripes = camouflage. Camel hump = fat store (NOT water). Polar bear fur = insulation", "Wild animals must NOT be kept as pets — they need natural habitats for psychological and physical health"),
        source = "authored",
    ),
    "Caring for Animals — Why and How" to Lesson(
        explanation = "Animals feel pain, fear, and distress — confirmed by science. Care for pets: food, fresh water, shelter, exercise, vet visits. Care for strays: leave water in summer, do not chase or harm. Wildlife protection: do not capture wild animals, report poaching. If you see animal cruelty, report it — it is illegal in India under the Prevention of Cruelty to Animals Act.",
        example = "Naina found a stray dog with a hurt paw. She told a teacher → called animal helpline → dog taken to vet → treated → adopted. One child's action changed one animal's life. Scale that by millions of children.",
        keyPoints = listOf("Animals feel pain and fear — they are not unfeeling objects", "Summer action: put a bowl of fresh water outside for stray animals", "Animal cruelty is illegal in India — report it to adults or call animal helplines"),
        source = "authored",
    ),
    "How Our Body Grows" to Lesson(
        explanation = "Growth is continuous from birth to adulthood. Supports healthy growth: (1) Nutritious food — provides building blocks. (2) Sleep 10–11 hours — growth hormones released during deep sleep. (3) Exercise — strengthens muscles and bones. (4) Cleanliness — prevents illness that slows growth. Height is largely genetic — variation between same-age children is completely normal.",
        example = "At birth: ~50 cm, ~3 kg. Class 2 age (7–8): ~120 cm, ~22 kg. By adulthood: ~165–175 cm. Your height has more than tripled since birth — and every centimetre was built from food, sleep, and healthy living.",
        keyPoints = listOf("Growth hormones released mainly during SLEEP — 10–11 hours is essential for school-age children", "Nutritious food + adequate sleep + 60 min exercise = three pillars of healthy growth", "Height differences between same-age children are NORMAL — mostly genetics"),
        source = "authored",
    ),
    "Internal Organs — Heart, Lungs, Brain, and Stomach" to Lesson(
        explanation = "4 key organs: Heart — pumps blood to every cell, beats ~90–100 times/min for children. Lungs — inhale oxygen, exhale CO₂ (~15–20 breaths/min). Brain — controls all thoughts, movements, memories, and feelings. Stomach — begins food digestion with acid and enzymes. All 4 work 24/7 without conscious control. Heart is slightly LEFT of centre (not entirely on the left side).",
        example = "Right now: your heart is pumping, lungs are exchanging gases, brain is reading these words, stomach is digesting your last meal — all simultaneously, all automatic. You will take ~25,000 breaths today without thinking about any of them.",
        keyPoints = listOf("Heart: ~90–100 beats/min for children, pumps blood to every cell", "Lungs: inhale O₂, exhale CO₂ — ~15–20 breaths/min, 25,000 breaths/day", "Brain: body's command centre — controls everything. Heart is slightly LEFT of centre, not fully on the left"),
        source = "authored",
    ),
    "Healthy Habits for a Growing Body" to Lesson(
        explanation = "Key healthy habits: (1) Eat balanced meals — all food groups. (2) Drink 6–8 glasses of water daily. (3) Sleep 10–11 hours. (4) Exercise 60+ minutes daily. (5) Brush teeth twice (morning + before bed). (6) Wash hands before eating and after toilet. (7) Keep nails trimmed. (8) Eat breakfast — the most important meal. Skipping breakfast → poor concentration and energy.",
        example = "Sunita vs Ritu (same class, same age): Sunita — sleeps 9 PM, eats dal-roti-veg, runs at recess, drinks water. Ritu — sleeps midnight, chips + cold drinks, avoids exercise. By Class 5: Sunita has better concentration, fewer sick days, more energy. Same genetics, different habits — habits won.",
        keyPoints = listOf("Breakfast breaks overnight fast — brain needs glucose for morning classes", "Brush twice: morning (remove overnight bacteria) + before bed (remove day's food)", "6–8 glasses water, 10–11 hours sleep, 60 min exercise — daily, not occasional"),
        source = "authored",
    ),
    "How Food Reaches Our Plate — The Food Chain" to Lesson(
        explanation = "Food journey: Farmer plants seeds → crops grow (months) → harvest → transport (truck/train) → mandi/wholesale market → processing/factory → retail shop → your home kitchen → your plate. Many invisible hands in this chain: farmers, truck drivers, traders, shopkeepers, cooks. Rice example: ~8 months from planting to your bowl, ~10 people involved.",
        example = "Your lunch bowl of rice: planted in Punjab June, harvested October, milled (husk removed), bagged, trucked to warehouse, distributed to local shop, bought by parent, cooked this morning. 8 months and 10 people for one bowl — wasting it wastes all of that.",
        keyPoints = listOf("Food involves months of farming + many people's labour before reaching your plate", "Steps: farm → harvest → transport → market → processing → shop → kitchen → plate", "Wasting food = wasting farmers' work, workers' effort, and your family's money"),
        source = "authored",
    ),
    "Food Groups and a Balanced Diet" to Lesson(
        explanation = "5 food groups: (1) Carbohydrates — energy (rice, wheat, potato). (2) Proteins — growth/repair (dal, eggs, meat, milk, nuts). (3) Fats — energy storage + vitamin absorption (ghee, oil, nuts). (4) Vitamins/Minerals — protection (fruits, vegetables). (5) Water/Fibre — digestion. A balanced diet includes ALL groups daily. No single food group is enough alone.",
        example = "Traditional Indian thali = perfect balance: Rice+roti (carbs) + dal (protein) + sabzi (vitamins/minerals) + ghee (healthy fat) + curd (protein+calcium) + salad (fibre). One simple meal, all food groups covered.",
        keyPoints = listOf("Carbs = energy fuel. Protein = building/repair. Fat = energy storage + vitamin absorption", "Vitamins/Minerals = protection/immunity. Water/Fibre = digestion", "A traditional dal-chawal-sabzi-roti-salad thali covers ALL food groups"),
        source = "authored",
    ),
    "Food Safety and Hygiene" to Lesson(
        explanation = "Safe food practices: Wash hands before handling food. Wash fruits and vegetables under running water. Store cooked food covered. Refrigerate perishables. Don't eat stale or expired food. Drink boiled or filtered water. Check expiry dates. Key fact: many dangerous bacteria (Salmonella, E. coli) don't change food's smell, taste, or appearance — you cannot detect them by looking.",
        example = "Mira ate uncovered cut fruit from a street stall in summer → food poisoning → 2 days in bed. Her brother ate home-cooked covered food → fine. One unsafe choice, one avoidable illness. Same meal, different hygiene standards.",
        keyPoints = listOf("DANGER: many food-poisoning bacteria are invisible, odourless, and tasteless — you cannot see them", "Always wash fruits/veg under running water before eating", "Check expiry dates — expired food may look fine but contain dangerous bacteria"),
        source = "authored",
    ),
    "The Water Cycle — How Water Moves" to Lesson(
        explanation = "4 stages: (1) Evaporation — Sun heats water → turns to invisible vapour. (2) Condensation — vapour rises, cools, forms clouds (tiny liquid droplets). (3) Precipitation — water falls as rain/snow. (4) Collection — fills rivers/lakes/groundwater → cycle repeats. The Sun drives the whole cycle. Water is never created or destroyed — it cycles endlessly. Clouds = liquid water droplets (NOT steam).",
        example = "The rain falling today may have evaporated from the Indian Ocean last week, or from a lake in Tibet a month ago. The water you drink today has been cycling for billions of years — possibly through dinosaurs, ancient oceans, and countless rain events.",
        keyPoints = listOf("Evaporation → Condensation → Precipitation → Collection (repeat)", "Clouds = billions of tiny LIQUID water droplets (not steam — steam is invisible vapour)", "The Sun is the energy source that drives the entire water cycle"),
        source = "authored",
    ),
    "Sources of Water — Natural and Man-made" to Lesson(
        explanation = "Natural sources: rivers, lakes, ponds, springs, groundwater, glaciers, rainfall. Man-made: dams, reservoirs, canals, water treatment plants, borewells. City water journey: river/reservoir → water treatment plant (filtered + disinfected + tested) → underground pipes → your tap. Rural access: wells, hand pumps, rainwater collection. Clean water is unevenly distributed in India.",
        example = "Mumbai's tap water comes from Tansa/Vihar lakes (dams). Treated at Bhandup plant. Piped across the city. In contrast, a village in Rajasthan may rely on a hand pump 5 km away. Same country, completely different water realities.",
        keyPoints = listOf("Natural: rivers, lakes, glaciers, groundwater. Man-made: dams, treatment plants, canals", "City water: river → treatment plant → pipes → tap. Rural: wells/handpumps", "Untreated water contains bacteria — causes cholera, typhoid, diarrhoea"),
        source = "authored",
    ),
    "Water Conservation — Why Fresh Water is Precious" to Lesson(
        explanation = "Earth: 71% water, but 97% is salty ocean. Of 3% freshwater, ~2% is in glaciers. Less than 1% is accessible to humans. India faces severe water stress — rivers polluted, groundwater being depleted faster than it recharges. Chennai nearly ran dry in 2019. Key conservation: fix leaks immediately (a dripping tap = ~10,000 litres/year wasted), rainwater harvesting, shorter showers, reuse greywater, turn off taps while brushing.",
        example = "One dripping tap: 30 litres/day = 10,000+ litres/year. Chennai's 2019 crisis: reservoirs ran dry, water delivered by tanker trucks to millions. Not a future warning — already happened in a major Indian city.",
        keyPoints = listOf("Less than 1% of Earth's water is accessible fresh water for human use", "A dripping tap wastes ~10,000 litres/year — fix leaks immediately", "Rainwater harvesting + reducing use + fixing leaks = three most impactful conservation actions"),
        source = "authored",
    ),
    "Community Helpers and Their Roles" to Lesson(
        explanation = "Community helpers are people whose jobs serve the whole community: doctors, nurses, teachers, police, firefighters, farmers, engineers, garbage collectors, postal workers, bus/auto drivers. All roles are essential. 2020 pandemic showed which workers were truly essential — many 'invisible' jobs (farming, sanitation, delivery) proved most critical. All work deserves equal respect.",
        example = "If garbage collectors stop for one week: streets overflow, flies/rats multiply, diseases spread — worse than most office workers stopping. This thought experiment reveals true essentialness vs visible prestige.",
        keyPoints = listOf("Community helpers: doctors, farmers, garbage collectors, teachers, police, drivers — ALL essential", "The 2020 pandemic revealed that 'invisible' workers (farmers, sanitation) were most critical to survival", "Salary ≠ importance. Garbage collectors and farmers are among society's most essential people"),
        source = "authored",
    ),
    "Public Places and Their Rules" to Lesson(
        explanation = "Public places: parks, hospitals, schools, libraries, markets, bus stops, roads — owned by everyone, used by all. Rules exist to protect everyone's rights: no littering, stand in queues, no smoking, silence in hospitals/libraries, follow traffic rules, do not damage public property. Civic responsibility = your duty as a citizen to behave in ways that protect shared spaces.",
        example = "Singapore: one of the world's cleanest public spaces — because people take cleanliness rules seriously (fines for littering). Indian railway stations improved dramatically when passenger behaviour changed — same infrastructure, different habits.",
        keyPoints = listOf("Public property belongs to everyone — you have the RIGHT to use it and the RESPONSIBILITY to protect it", "Queues ensure fairness — everyone gets served in turn, preventing pushing and conflict", "Littering, noise, and damage hurt the whole community — including you"),
        source = "authored",
    ),
    "Maps — Understanding Our Neighbourhood" to Lesson(
        explanation = "A map is a top-down (bird's-eye) view of a place using symbols. Maps show roads, buildings, rivers, landmarks. Cardinal directions: North (N), South (S), East (E), West (W). Map symbols: red cross = hospital, blue lines = river, parallel lines = road. A sketch map doesn't need exact scale — just correct relative positions and clear landmarks.",
        example = "When you tell someone 'turn left at the temple, go past the school, right at the market' — you are describing a mental map. Google Maps is a detailed digital version of the same idea. We use mental maps daily without realising it.",
        keyPoints = listOf("Map = bird's-eye (top-down) view. Symbols represent real features", "4 cardinal directions: N-S-E-W. A north arrow shows orientation", "Sketch maps: correct relative positions + clear landmarks = navigable, even without exact scale"),
        source = "authored",
    ),
    "Weather vs Climate — What is the Difference?" to Lesson(
        explanation = "Weather = atmospheric conditions TODAY (sunny, rainy, windy, hot, cold). Changes daily or hourly. Climate = average weather pattern of a region over DECADES. 'Climate is what you expect; weather is what you get.' Delhi's climate: hot summers, cold winters. But yesterday's unexpected storm was weather. Climate change = decades-long global shifts, not one unusual day.",
        example = "Farmer uses BOTH: plans crops based on climate (knows monsoon arrives June), watches weather daily to decide when to irrigate (today's forecast). A single cold winter day doesn't disprove climate change — just as one hot day doesn't prove it.",
        keyPoints = listOf("Weather = today/this week (variable). Climate = average over 30+ years (stable pattern)", "Famous saying: 'Climate is what you expect; weather is what you get'", "Climate CHANGE = decades of global average shifts — not one city's unusual weather event"),
        source = "authored",
    ),
    "Seasons in India and Their Effect on Life" to Lesson(
        explanation = "India's 3 main seasons: Summer (Mar–Jun) — hot, mangoes, less water. Monsoon (Jul–Oct) — heavy rain, rivers fill, kharif crops (rice, maize, cotton) planted. Winter (Nov–Feb) — cool to cold, fog in north, rabi crops (wheat, mustard) harvested. Indian festivals mark seasonal transitions: Holi (end winter), Teej (monsoon), Makar Sankranti (winter harvest), Diwali (post-harvest).",
        example = "Indian festivals = nature's calendar: Makar Sankranti (Jan) = winter harvest + sun moving north. Holi (Mar) = spring begins. Teej (Aug) = monsoon rains. Diwali (Oct/Nov) = harvest complete. Almost every major festival marks a seasonal transition.",
        keyPoints = listOf("Summer: Mar–Jun (hot, mangoes). Monsoon: Jul–Oct (rain, kharif crops). Winter: Nov–Feb (cool, rabi crops)", "Kharif crops (rice, cotton) = planted at monsoon start. Rabi crops (wheat) = planted in winter", "Most major Indian festivals mark seasonal/agricultural transitions"),
        source = "authored",
    ),
    "Clothes for Different Seasons and Occasions" to Lesson(
        explanation = "Fabric properties: Cotton — absorbs sweat, allows airflow → best for summer. Wool — traps air between fibres → insulation → best for winter. Waterproof nylon/PVC → rain. Dark colours absorb more heat (warmer in winter, hotter in summer). Light/white colours reflect heat (cooler in summer). Fabric type matters more than colour for comfort.",
        example = "Indian army soldiers at Siachen Glacier (−50°C) wear 7 specialised layers. A cotton shirt would be fatal there in minutes. But that same cotton shirt is perfect for 40°C Chennai summer. Same human body — opposite clothing needs — because of temperature and fabric science.",
        keyPoints = listOf("Cotton = absorbs sweat + airflow = summer. Wool = traps air = winter insulation", "Dark colours absorb heat (bad summer, good winter). Light colours reflect heat (good summer)", "Fabric type (cotton vs wool vs nylon) matters more than colour for thermal comfort"),
        source = "authored",
    ),
    "Means of Transport — Land, Water, and Air" to Lesson(
        explanation = "Land: car, bus, train, bicycle, truck. Water: boat, ferry, ship, submarine. Air: aeroplane (~900 km/h), helicopter, hot air balloon. Choice factors: distance (short = walk/bike, long = train/plane), cost (train = bulk cargo, plane = expensive), speed (urgency), cargo type (bulk = train/ship, lightweight/urgent = plane). Before Konkan Railway (1996): Mumbai–Mangalore = 2 days. Now: 10 hours.",
        example = "Rice transport dilemma: 10 tonnes, 500 km by train or aeroplane? Train — bulk, cost-effective, purpose-built for heavy cargo. Aeroplane — extremely expensive for bulk, designed for lightweight/urgent goods. Wrong tool for the job.",
        keyPoints = listOf("Land: car, bus, train. Water: boat, ship. Air: aeroplane (~900 km/h)", "Transport choice: distance + cost + speed + cargo type. Aeroplanes = NOT for bulk heavy cargo", "Transport technology has dramatically reduced journey times — Mumbai–UK: 3 weeks by ship → 9 hours by plane"),
        source = "authored",
    ),
    "Road Safety — Rules That Save Lives" to Lesson(
        explanation = "India: ~4 lakh road accidents/year, ~1.5 lakh deaths — most preventable. Traffic light: Red = Stop. Yellow = Slow down/prepare to stop. Green = Go. Helmet reduces fatal head injury by ~40%. Seatbelt reduces car death risk by ~50%. Pedestrian rules: use zebra crossings, walk on footpaths, don't cross between vehicles, no phone while crossing. Yellow light: SLOW DOWN, do not accelerate.",
        example = "Physics insight: In a crash at 60 km/h, the car stops suddenly but your body keeps moving at 60 km/h. Without a seatbelt, you hit the steering wheel or fly through the windscreen. A seatbelt transfers the stopping force to the strongest body parts (chest, pelvis). Speed does not matter — inertia does.",
        keyPoints = listOf("Helmet: reduces fatal head injury by ~40%. Seatbelt: reduces car death risk by ~50%", "Yellow light = SLOW DOWN and prepare to stop (not accelerate to beat the red)", "Pedestrians must also follow rules: zebra crossings, footpaths, no phone while crossing"),
        source = "authored",
    ),
    "Personal Safety — Strangers, Emergencies, and First Aid" to Lesson(
        explanation = "Memorise: home address, parent's phone number, school name. Emergency numbers: 100 (Police), 101 (Fire), 102 (Ambulance), 112 (All emergencies). Stranger danger: NEVER go with a stranger regardless of gifts or claims about your parents — go immediately to a teacher/security guard. If lost: approach a police officer, security guard, or shopkeeper. First aid: minor cut → rinse with clean water + bandage. Burns → cool water 10 min. Eye foreign object → do NOT rub, see a doctor.",
        example = "Kabir separated from mother in mall. Did NOT panic. Walked to security desk. Gave: his name, mother's name, her phone number (memorised). Guard called mother. Reunited in minutes. Three pieces of memorised information + calm action = safe resolution.",
        keyPoints = listOf("MEMORISE: home address + parent phone + emergency numbers (100, 101, 102, 112)", "Stranger offers gifts + claims parent sent them → go IMMEDIATELY to teacher/school office, do NOT leave", "First aid: cuts → rinse + bandage. Burns → cool water 10 min. Eyes → NO rubbing, see doctor"),
        source = "authored",
    ),
    "Our Earth — Land, Water, and Air" to Lesson(
        explanation = "Earth's 3 components: Land (lithosphere) — mountains, plains, deserts, forests (29% of surface). Water (hydrosphere) — oceans, rivers, lakes (71% of surface). Air (atmosphere) — gases surrounding Earth: ~78% nitrogen, ~21% oxygen, ~1% other. All three are interconnected — polluting one spreads to others. Acid rain: air pollution → chemical rain → damages land and water simultaneously.",
        example = "Factory smoke (air pollution) creates acid rain that falls on forests (land) and rivers (water) — killing trees and fish. The same smoke harms all three components at once. Pollution is never contained to one system.",
        keyPoints = listOf("Earth: 71% water, 29% land. Air = 78% nitrogen + 21% oxygen + 1% other gases", "Lithosphere (land), Hydrosphere (water), Atmosphere (air) — Earth's 3 main components", "Polluting one component spreads to others — they are interconnected, not separate systems"),
        source = "authored",
    ),
    "Pollution — Types, Causes, and Effects" to Lesson(
        explanation = "4 types: Air pollution (vehicles, factories, burning) → breathing disease, smog. Water pollution (plastic, sewage, chemicals) → fish death, disease. Soil pollution (plastic, chemicals, dumping) → infertile land. Noise pollution (traffic, construction) → stress, hearing damage. Delhi's winter AQI often exceeds 400 (safe < 50) — equivalent to smoking 20 cigarettes/day. Most pollution is human-caused and preventable.",
        example = "Plastic bag journey: thrown in dustbin → landfill → storm drain → river → ocean → fish eat microplastics → you eat the fish → microplastics in your blood. One bag's journey from your kitchen back to your body.",
        keyPoints = listOf("Air: vehicles/burning → smog/lung disease. Water: plastic/sewage → fish death/cholera. Soil: plastic/chemicals → infertile", "Delhi winter AQI >400 = 20 cigarettes/day equivalent — public health emergency", "Microplastics: plastic breaks into tiny particles, enters ocean → fish → human food chain → human blood"),
        source = "authored",
    ),
    "Protecting Our Environment — What Can We Do?" to Lesson(
        explanation = "3 Rs in priority order: REDUCE (best — prevent waste creation) → REUSE → RECYCLE (good but uses energy). Other actions: plant trees, cloth bags instead of plastic, compost kitchen waste (converts ~50% of household waste to fertiliser), walk/cycle for short trips, avoid burning garbage, report pollution. Only 9% of all plastic ever made has been recycled — reduction is far more important.",
        example = "Jadav Payeng planted trees alone for 37 years → created a forest larger than Central Park in Assam → brought back deer, elephants, tigers. Licypriya Kangujam: India's youngest climate activist at age 8. Age 7–8 is not too young to act — it is exactly the right age to start.",
        keyPoints = listOf("3 Rs: Reduce (most effective) → Reuse → Recycle. Reduction prevents waste; recycling only manages it", "Composting: converts kitchen waste to fertiliser — diverts ~50% of household waste from landfills", "Only 9% of all plastic ever produced has been recycled — reduce use, don't just recycle"),
        source = "authored",
    ),
    // ── End of Class 2 EVS authored lessons ───────────────────────
    // ── Class 2 English authored lessons ─────────────────────────
    "Nouns — People, Places, and Things" to Lesson(
        explanation = "A noun names a person, place, or thing. Common nouns (student, city) are not capitalised mid-sentence. Proper nouns (Rahul, Delhi, Diwali) are specific names — always capitalised. Every sentence has at least one noun.",
        example = "India's Constitution: 'India, that is Bharat, shall be a Union of States' — India, Bharat, Union are all proper nouns. 'Priya visited the Taj Mahal in Agra' — Priya, Taj Mahal, Agra are proper nouns; 'friend' would be common.",
        keyPoints = listOf("Proper nouns = specific names → always capitalised", "Common nouns = general categories → not capitalised mid-sentence", "Days of the week and months are also proper nouns"),
        source = "authored",
    ),
    "Sentences — Subject and Predicate" to Lesson(
        explanation = "A sentence is a complete thought with a subject (who/what) and predicate (what the subject does or is). Starts with capital letter; ends with full stop/question mark/exclamation mark. Without both subject and predicate, it is a fragment.",
        example = "'The birds sang sweetly.' Subject: The birds. Predicate: sang sweetly. Fragment: 'Running fast' — no subject. Fragment: 'The big red' — no verb.",
        keyPoints = listOf("Subject = who/what the sentence is about", "Predicate = what the subject does or is", "Complete thought = subject + predicate together"),
        source = "authored",
    ),
    "Reading Comprehension — Understanding a Story" to Lesson(
        explanation = "Comprehension = understanding what you read. Skills: main idea (what is the whole text about?), details (specific facts), inference (reading between the lines), sequence (what happened first/next/last?). Active reading beats passive reading.",
        example = "'Maya came home and saw her mother looking worried. The kitchen smelled of smoke.' Inference: something burned. Main idea ≠ just one detail. Stop-and-summarise after each paragraph dramatically improves comprehension.",
        keyPoints = listOf("Main idea = what the WHOLE text is about (not one detail)", "Inference = conclusion from clues not directly stated", "Stop-and-summarise strategy: close book, write 1 sentence, 2 details"),
        source = "authored",
    ),
    "Verbs — Action Words" to Lesson(
        explanation = "Verbs are action words (run, sing, rain) or state words (is, am, are). Every sentence needs a verb. Subject-verb agreement: singular subject → add -s/-es to verb (The bird sings). Plural subject → base form (The birds sing).",
        example = "Cricket commentary: 'Kohli drives, the ball races, the crowd roars.' All verbs. Precise verbs: 'sprinted' > 'went'. 'Whispered' > 'said'. Strong verbs create vivid images.",
        keyPoints = listOf("Singular subject (he/she/it) → verb + -s (she runs)", "Plural subject (they/we) → base form (they run)", "Precise verbs (sprinted, whispered) are more vivid than general ones (went, said)"),
        source = "authored",
    ),
    "Adjectives — Describing Words" to Lesson(
        explanation = "Adjectives describe nouns — what kind? (heavy rain), how many? (three drops), which one? (this umbrella). They come before nouns OR after linking verbs (The sky is clear). Adjectives make writing precise and vivid.",
        example = "IMD categories: light rain, moderate rain, heavy rain, extremely heavy rain — adjectives matter in weather forecasts. 'A small, frightened girl walked in the cold, heavy rain' vs 'A girl walked in rain' — adjectives create the picture.",
        keyPoints = listOf("Adjectives answer: what kind? how many? which one?", "Can come before noun OR after linking verb (The rain feels heavy)", "Precise adjectives (shimmering, muddy) create clearer images than vague ones (nice, good)"),
        source = "authored",
    ),
    "Poetry — Rhyme and Rhythm" to Lesson(
        explanation = "Poetry uses rhyme (words ending with same sound: rain/again) and rhythm (musical beat of stressed/unstressed syllables). AABB scheme: lines 1&2 rhyme, lines 3&4 rhyme. ABAB: lines 1&3 rhyme, 2&4 rhyme. Not all poetry rhymes.",
        example = "National anthem 'Jana Gana Mana' has rhythm making it singable. Rhyme makes language memorable — mantras, anthems, jingles all use it. 'Rain, rain, go away' = AABB rhyme.",
        keyPoints = listOf("Rhyme = same sound at end of lines", "AABB: lines 1+2 rhyme; 3+4 rhyme", "Rhythm = beat created by stressed syllables — clap along to feel it"),
        source = "authored",
    ),
    "Pronouns — Replacing Nouns" to Lesson(
        explanation = "Pronouns replace nouns to avoid repetition. I, you, he, she, it, we, they (subject). Me, him, her, us, them (object). My, your, his, her, its, our, their (possessive). Pronoun must agree with its antecedent: female noun → she/her, animal of unknown gender → it/its.",
        example = "'Rohit went to the zoo. He saw a tiger. He fed it. It looked at him.' — 4 pronouns replace 4 repeated nouns. Without pronouns: every sentence would repeat 'Rohit' and 'tiger'.",
        keyPoints = listOf("Pronoun must match the noun it replaces (female→she, plural→they)", "'It' for animals of unspecified gender", "First reference = noun; subsequent references = pronoun"),
        source = "authored",
    ),
    "Singular and Plural Nouns" to Lesson(
        explanation = "Plural rules: regular: add -s (book→books). Add -es for -s/-sh/-ch/-x/-o endings (bus→buses, fox→foxes, mango→mangoes). -y with consonant before → -ies (city→cities). Irregular: child→children, mouse→mice, tooth→teeth, foot→feet, man→men, woman→women, deer→deer.",
        example = "India's National Zoo: deer is its own plural. 'Children' (not childs), 'women' (not womans), 'mice' (not mouses) — must be memorised. Watch→watches (ch+es). Leaf→leaves (-f to -ves).",
        keyPoints = listOf("Regular: add -s; -es after s/sh/ch/x/o; -ies when consonant+y", "Irregular plurals must be memorised (no rules!)", "Deer, fish, sheep = same form singular and plural"),
        source = "authored",
    ),
    "Writing — Describing an Animal" to Lesson(
        explanation = "Description paragraph structure: (1) Opening sentence naming the animal. (2) Physical appearance (colour, size, texture). (3) Behaviour (what it does, how it moves). (4) Interesting fact. Use specific nouns, precise adjectives, vivid verbs. Every sentence stays on topic.",
        example = "Wildlife biologist: 'The Bengal tiger weighs 200–310 kg. It has orange fur with black transverse stripes. It stalks prey silently and can leap 8–10 metres.' Test: can a partner identify the animal from your description alone?",
        keyPoints = listOf("4-sentence structure: name → appearance → behaviour → fact", "Every sentence must describe the subject — no wandering off topic", "Test: partner should identify the animal without being told"),
        source = "authored",
    ),
    "Simple Present Tense" to Lesson(
        explanation = "Simple present: habits (She reads daily), general truths (Water boils at 100°C), schedules/facts. Rule: 3rd person singular (he/she/it/the cat) → add -s/-es to verb. I/you/we/they → base form. NOT for actions happening right now (that's present continuous).",
        example = "'She runs every morning' (habit, simple present). 'The Ganga flows from the Himalayas' (truth). 'School starts at 8 AM' (schedule). All these use simple present.",
        keyPoints = listOf("3rd person singular → +s/-es: she runs, he goes, it works", "I/you/we/they → base form: I run, they go, we work", "Simple present = habits/truths/facts — NOT 'happening right now'"),
        source = "authored",
    ),
    "Articles — a, an, the" to Lesson(
        explanation = "Articles: 'a'/'an' = indefinite (any one of many). 'the' = definite (specific, known). Rule: 'an' before VOWEL SOUNDS (an apple, an hour, an umbrella). 'a' before CONSONANT SOUNDS (a book, a university — 'yoo' sound). 'the' for unique/specific (the sun, the Taj Mahal, the second reference to a noun).",
        example = "'I saw AN eagle (first mention, any eagle). THE eagle (second mention, specific one) had an injured wing.' An hour (silent h, vowel sound). A university (u = 'yoo', consonant sound).",
        keyPoints = listOf("a/an = any one; the = specific/known", "an before VOWEL SOUNDS (not vowel letters): an hour, an apple", "First mention = a/an; second mention = the"),
        source = "authored",
    ),
    "Creative Writing — Making a Story" to Lesson(
        explanation = "Story structure: Beginning (characters + setting introduced), Middle (problem occurs), End (problem resolved). Every good story needs: a character, a setting (where/when), and a problem (without a problem, there is no story). Use past tense consistently.",
        example = "R.K. Narayan set all stories in Malgudi — specific setting shapes the story. Panchatantra (200 BCE): animal characters teaching human wisdom. Same 3 story cards (character/place/problem) produce 12 different stories in 12 different students' hands.",
        keyPoints = listOf("Beginning: introduce character + setting", "Middle: the problem happens", "End: problem resolved — past tense throughout"),
        source = "authored",
    ),
    "Simple Past Tense" to Lesson(
        explanation = "Simple past: completed actions. Regular: add -ed (walk→walked, play→played). Irregular (memorise): go→went, see→saw, eat→ate, break→broke, come→came, write→wrote, take→took, run→ran, sit→sat, give→gave. Past tense tells stories and history.",
        example = "'India became independent in 1947. Nehru spoke the Tryst with Destiny speech. Thousands gathered.' All past tense, all completed historical events. In stories: 'Mr. Nobody broke the cups, tore the books, took all the toys.'",
        keyPoints = listOf("Regular: add -ed (walked, played, jumped)", "Irregular: must memorise (go→went, see→saw, eat→ate)", "Past tense = completed events in the past"),
        source = "authored",
    ),
    "Prepositions — Words That Show Position and Relationship" to Lesson(
        explanation = "Prepositions show relationships between nouns. Place: in, on, under, above, behind, between, beside, near. Time: AT for clock times (at 8 AM), ON for days/dates (on Monday, on 26 Jan), IN for months/years/seasons (in March, in 2024).",
        example = "Treasure map uses prepositions: 'Walk under the bridge. Turn at the banyan tree. Dig between the two rocks.' Without prepositions, no location can be described. 'My birthday is IN March. School starts AT 8 AM. We rest ON Sunday.'",
        keyPoints = listOf("AT + clock times; ON + days/dates; IN + months/years/seasons", "Place prepositions: in (inside), on (surface), under (below), between (two things)", "Prepositions are the vocabulary of space and time"),
        source = "authored",
    ),
    "Responsibility — Understanding the Theme of a Poem" to Lesson(
        explanation = "Theme = the central message about life that a story or poem teaches. Different from plot (what happens). Theme is always a statement about human behaviour or values. 'Mr. Nobody': people avoid responsibility by blaming an imaginary 'nobody'. Theme: own your mistakes.",
        example = "Plot: things break in the house, nobody admits it. Theme: personal responsibility — not blaming others for your mistakes. India's Constitution: Panchayati Raj = communities take responsibility for their own decisions. Same principle.",
        keyPoints = listOf("Theme = message about life (not what happened)", "Plot = events; Theme = lesson from those events", "Theme is always a statement, not just a topic word"),
        source = "authored",
    ),
    "Comparative and Superlative Adjectives" to Lesson(
        explanation = "Compare TWO things: add -er (bigger, hotter) or 'more' (more beautiful). Compare THREE+ things: add -est (biggest, hottest) or 'most' (most beautiful). Short adjectives (1-2 syllables) → -er/-est. Long adjectives (3+ syllables) → more/most. Irregular: good→better→best; bad→worse→worst.",
        example = "Three bears: Papa's chair is the BIGGEST. Mama's is BIGGER than Baby's. Baby's is MOST COMFORTABLE for Curlylocks. India: Jaisalmer is the HOTTEST city (superlative, many cities). Chennai is HOTTER than Delhi in March (comparative, two cities).",
        keyPoints = listOf("TWO items → comparative (-er/more); THREE+ → superlative (-est/most)", "Short adjectives → -er/-est; Long → more/most", "Irregular: good/better/best; bad/worse/worst"),
        source = "authored",
    ),
    "Conjunctions — Joining Words (and, but, or, because)" to Lesson(
        explanation = "Conjunctions join sentences/ideas: AND = addition. BUT = contrast. OR = choice. BECAUSE = reason. Conjunctions show logical relationships between ideas — choosing the wrong one changes the meaning.",
        example = "India's Constitution: 'resolve to constitute India... AND to secure Justice, Liberty...' Legal: 'The defendant was present BUT had an alibi.' Doctor: 'Take medicine in the morning BECAUSE side effects are worse at night.'",
        keyPoints = listOf("AND = adds information", "BUT = shows contrast (unexpected opposite)", "BECAUSE = gives reason; OR = shows choice"),
        source = "authored",
    ),
    "Retelling a Story — Sequencing and Summarising" to Lesson(
        explanation = "Retelling = telling a story in your own words in the correct order. Use sequence words: first, then, next, after that, finally. Summary = only key events (not every detail). Retelling proves true comprehension — you can only retell what you genuinely understood.",
        example = "Lawyer: 'First, the defendant entered. Then the alarm sounded. Next, he ran.' Doctor: 'First fever, then rash, finally hospitalisation.' Curlylocks: Bears leave → Curlylocks enters → tries porridge → tries chairs → bears return → she runs.",
        keyPoints = listOf("Sequence words: first, then, next, finally", "Summary = key events only (not copying every detail)", "Retelling in own words proves genuine understanding"),
        source = "authored",
    ),
    "Contractions — Making Words Shorter" to Lesson(
        explanation = "Contractions combine two words using an apostrophe: I am→I'm, do not→don't, will not→won't (irregular!), they are→they're. Contractions signal INFORMAL register — use in texts/speech. Formal writing (letters to principals, essays) uses full forms.",
        example = "Text: 'I can't come, don't wait.' Formal letter: 'I cannot come. Please do not wait.' Same meaning, different register. 'It's' (with apostrophe) = it IS. 'Its' (no apostrophe) = belonging to it. Critical difference.",
        keyPoints = listOf("Apostrophe replaces removed letters", "Won't = will not (irregular contraction)", "Informal → contractions; Formal → full forms"),
        source = "authored",
    ),
    "Adverbs — Words That Describe Verbs" to Lesson(
        explanation = "Adverbs describe verbs: HOW (quickly, softly), WHEN (now, yesterday), WHERE (here, outside). Many formed by adding -ly to adjectives: slow→slowly, happy→happily (-y to -i). Not all adverbs end in -ly: fast, well, late, early, always, often.",
        example = "Recipe: 'mix GENTLY' vs 'mix VIGOROUSLY' — the adverb changes the result. Commentary: 'Kohli drove POWERFULLY and the ball raced SWIFTLY.' The dog barked FIERCELY (danger) vs EXCITEDLY (happy welcome) — same verb, different story.",
        keyPoints = listOf("Adverbs describe verbs: how/when/where", "Add -ly to adjective (-y becomes -i: happy→happily)", "Fast, well, late, early, always = adverbs NOT ending in -ly"),
        source = "authored",
    ),
    "Letter Writing — Informal Letter Format" to Lesson(
        explanation = "5-part format: (1) Your address (top right). (2) Date (below address). (3) Salutation: Dear [Name], (4) Body (3+ sentences). (5) Closing: Your friend / Yours lovingly + your name. Informal = conversational, may use contractions. Formal letters use 'Yours faithfully'.",
        example = "Pre-WhatsApp, Indian families used letters to stay in touch across cities. Gandhi wrote hundreds of letters. Job applications, school applications, complaints to authorities — all require letter format. Format serves a purpose: address (for reply), date (for record).",
        keyPoints = listOf("5 parts: address, date, salutation, body, closing", "Dear [Name], = salutation; Your friend = closing (informal)", "Missing any part loses format marks"),
        source = "authored",
    ),
    "Present Continuous Tense — Actions Happening Now" to Lesson(
        explanation = "Form: am/is/are + verb-ing. I am reading. She is running. They are playing. Use for: actions happening RIGHT NOW, or actions around this time. Key difference: 'She runs' (habit/simple present) vs 'She is running' (happening at this moment).",
        example = "Cricket commentary = all present continuous: 'Rohit IS batting. Bumrah IS bowling. The crowd IS cheering.' Weather: 'Rain IS approaching.' Describing a picture: every action in the picture is happening 'now'.",
        keyPoints = listOf("am/is/are + verb-ing = present continuous", "He is sleeping / They are playing / I am reading", "Present continuous = NOW; simple present = habit/always"),
        source = "authored",
    ),
    "Synonyms and Antonyms" to Lesson(
        explanation = "Synonyms = similar meaning (strong/powerful, start/begin). Antonyms = opposite meaning (hot/cold, brave/cowardly). Synonyms are NOT perfectly interchangeable — 'angry' and 'furious' are both synonyms but 'furious' is more intense. Synonyms improve writing variety; antonyms help with contrast.",
        example = "The Wind and the Sun: wind = strong/mighty/powerful; sun = gentle/warm/kind. These antonym pairs express the theme. Newspapers avoid repetition with synonyms: 'announced/stated/revealed.' Thesaurus = book of synonyms.",
        keyPoints = listOf("Synonyms = similar (not identical!) meaning", "Antonyms = opposite meaning", "Furious is a stronger synonym of angry — intensity differs"),
        source = "authored",
    ),
    "Fables — Moral Stories and Their Lessons" to Lesson(
        explanation = "Fable = short story with animal characters teaching a moral lesson. Features: animal characters, a conflict, a moral stated at end. India's Panchatantra (200 BCE) is one of the world's oldest fable collections. The Wind and the Sun (Aesop): gentleness > force.",
        example = "Panchatantra by Vishnu Sharma taught statecraft to princes via stories — so effective it was translated into 50+ languages. Jataka Tales = Buddha's past lives as fables. Writing a fable from the moral backwards forces purpose-driven storytelling.",
        keyPoints = listOf("3 fable elements: animal characters, conflict, moral lesson", "Moral = universal principle about life (not plot summary)", "Panchatantra = ancient Indian fable collection — influenced world literature"),
        source = "authored",
    ),
    "Question Words — Who, What, Where, When, Why, How" to Lesson(
        explanation = "Question words: Who (person), What (thing/idea), Where (place), When (time), Why (reason), How (manner/quantity). Five Ws + one H = journalist's complete information checklist. Every question needs a question mark at the end.",
        example = "News story checklist: WHO was involved? WHAT happened? WHERE did it happen? WHEN? WHY? HOW? Doctors use this to take patient history. Police use it to investigate. These 6 questions gather everything needed.",
        keyPoints = listOf("Who=person, What=thing, Where=place, When=time, Why=reason, How=manner", "Five Ws + one H = complete information checklist", "Questions end with ? (question mark)"),
        source = "authored",
    ),
    "Describing a Scene — Using All Senses" to Lesson(
        explanation = "Scene description uses all 5 senses: sight (see), sound (hear), smell, touch, taste. Most beginners only use sight — adding other senses creates immersive writing. Test: can someone identify the place from your description without being told what it is?",
        example = "Fair description: 'Bright lights blazing (sight). Dhol drums thumping (sound). Jalebis frying in oil (smell). Bodies pressing warm around you (touch). First bite of candyfloss — cotton sweetness (taste).' Five sentences, five senses, one vivid scene.",
        keyPoints = listOf("5 senses: sight, sound, smell, touch, taste", "Most beginners only use sight — adding more senses = immersion", "If reader can identify the place without being told, the description is vivid enough"),
        source = "authored",
    ),
    "Vocabulary Building — Contextual Meaning of Words" to Lesson(
        explanation = "Many words have multiple meanings. Context = surrounding words/sentences that reveal meaning. Context clue types: definition (the author explains), example (shows examples of the word), contrast (opposite is given), common sense (logic from situation). Use context before reaching for a dictionary.",
        example = "'The fair was full of rides, games, and food stalls.' — 'fair' = public event (context clues: rides, games, stalls). 'The bat flew from the cave' vs 'He gripped the bat to face the bowler' — same word, different context, different meaning.",
        keyPoints = listOf("Context = surrounding words that reveal meaning", "Types of context clues: definition, example, contrast, logic", "Same word, different context = different meaning"),
        source = "authored",
    ),
    "Direct and Reported Speech" to Lesson(
        explanation = "Direct speech: exact words in inverted commas — 'I am ready,' she said. Reported speech: paraphrase without quotes — She said that she was ready. Changes: pronouns shift (I→he/she), tenses shift back (am→was), 'that' added, inverted commas removed. Commands use 'told [person] to [verb]'.",
        example = "News: 'We will protect the environment,' said PM. → PM said that they would protect the environment. Court: witnesses give direct speech; judges write reported speech. We use reported speech constantly: 'Sir said to bring the project tomorrow.'",
        keyPoints = listOf("Direct speech = exact words in inverted commas", "Reported speech: remove commas, add 'that', shift pronoun and tense", "Command in reported speech: told [person] to [verb]"),
        source = "authored",
    ),
    "Punctuation — Full Stop, Question Mark, Exclamation Mark, Comma" to Lesson(
        explanation = "Full stop (.): ends a statement. Question mark (?): ends a question. Exclamation mark (!): ends strong feeling/command/exclamation. Comma (,): separates list items or clauses. Famous example: 'Let's eat, Grandma!' vs 'Let's eat Grandma!' — one comma changes everything.",
        example = "'I bought apples, oranges, and bananas.' (list commas). 'Where did you go?' (question). 'What a surprise!' (exclamation). India's Constitution is meticulously punctuated because a misplaced comma in law can cost crores of rupees.",
        keyPoints = listOf("Statement → .; Question → ?; Strong feeling/exclamation → !", "Commas separate list items AND clauses in compound sentences", "Punctuation changes meaning — not optional decoration"),
        source = "authored",
    ),
    "Listening and Speaking — Clear Expression" to Lesson(
        explanation = "Clear speaking: right speed, right volume, eye contact, pause at full stops/commas, complete sentences. Active listening: eye contact, no interrupting, ask questions after. Dr. APJ Abdul Kalam: spoke slowly, used simple words, looked at audience — a model communicator.",
        example = "A doctor who doesn't listen misdiagnoses. A teacher who speaks too fast loses students. Vivekananda, Ambedkar, Nehru — India's great orators were known for BOTH speaking clearly AND making audiences feel heard.",
        keyPoints = listOf("Speaking: speed + volume + eye contact + pause at punctuation", "Active listening: full attention, no interrupting, ask questions after", "Communication = equally speaking AND listening — both directions matter"),
        source = "authored",
    ),
    // ── End of Class 2 English authored lessons ───────────────────
    // ── Class 2 Hindi authored lessons ───────────────────────────
    "संज्ञा — नाम वाले शब्द" to Lesson(
        explanation = "संज्ञा = नाम वाले शब्द। तीन प्रकार: व्यक्तिवाचक (राम, दिल्ली — विशेष नाम), जातिवाचक (लड़का, नदी — सामान्य नाम), भाववाचक (खुशी, दर्द — भाव)।",
        example = "राजस्थान (व्यक्तिवाचक), ऊँट (जातिवाचक), सहनशक्ति (भाववाचक)। एक वाक्य में तीनों: 'रमेश ने राजस्थान में ऊँट की सवारी की और खुशी मिली।'",
        keyPoints = listOf("व्यक्तिवाचक = विशेष नाम (राम, दिल्ली)", "जातिवाचक = सामान्य नाम (लड़का, नदी)", "भाववाचक = दिखती नहीं, महसूस होती है (खुशी, दर्द)"),
        source = "authored",
    ),
    "अनुस्वार और चंद्रबिंदु — ं और ँ" to Lesson(
        explanation = "अनुस्वार (ं): जब नासिक ध्वनि के बाद व्यंजन आए — रंग, बंद, अंगूर। चंद्रबिंदु (ँ): जब स्वर पर नासिक ध्वनि हो — ऊँट, हँसना, आँख। गलत चिह्न से अर्थ बदल सकता है।",
        example = "'हंस' (पक्षी, ं) vs 'हँस' (हँसी, ँ)। रंग (ं — ग व्यंजन), चाँद (ँ — स्वर पर)। देवनागरी — दुनिया की सबसे वैज्ञानिक लिपियों में से एक।",
        keyPoints = listOf("ं (अनुस्वार): नासिक ध्वनि + बाद में व्यंजन — रंग, बंद", "ँ (चंद्रबिंदु): स्वर पर नासिक ध्वनि — ऊँट, हँसना", "गलत चिह्न = गलत अर्थ"),
        source = "authored",
    ),
    "कविता — लय और ताल" to Lesson(
        explanation = "कविता में लय (rhythm) और तुक (rhyme) होती है। लय = पढ़ते समय संगीत जैसी गति। तुक = पंक्तियों के अंत में एक जैसी ध्वनि। ज़ोर से पढ़ने से लय और भाव दोनों स्पष्ट होते हैं।",
        example = "ऋग्वेद (3500 साल पुराना) दुनिया का सबसे पुराना काव्य-संग्रह। कबीर, मीरा, तुलसीदास — सब कविता में। तुक: चला-मिला, रेत-चेत।",
        keyPoints = listOf("लय = कविता की संगीतात्मक गति", "तुक = पंक्तियों के अंत में एक जैसी ध्वनि", "ज़ोर से पढ़ने से लय और भाव स्पष्ट होते हैं"),
        source = "authored",
    ),
    "क्रिया — काम बताने वाले शब्द" to Lesson(
        explanation = "क्रिया = काम या अवस्था बताने वाले शब्द। हर वाक्य में क्रिया ज़रूरी। क्रिया कर्ता के लिंग-वचन के अनुसार बदलती है: बच्चे खेलते हैं (बहुवचन), भालू खेलता है (एकवचन पुलिंग)।",
        example = "फुटबॉल कमेंट्री: 'कोहली ने मारा, गेंद उड़ी, दर्शकों ने ताली बजाई।' सब क्रियाएँ। 'भालू ने फुटबॉल खेली' — खेली = क्रिया।",
        keyPoints = listOf("क्रिया = काम करना या अवस्था में होना", "एकवचन पुलिंग: खेलता है; बहुवचन: खेलते हैं", "हिंदी में क्रिया आमतौर पर अंत में"),
        source = "authored",
    ),
    "लिंग — पुलिंग और स्त्रीलिंग" to Lesson(
        explanation = "हर संज्ञा का लिंग होता है — पुलिंग (लड़का, शेर, घर) या स्त्रीलिंग (लड़की, शेरनी, नदी)। क्रिया भी लिंग के अनुसार बदलती है। निर्जीव वस्तुओं का भी लिंग होता है — पंखा (पुलिंग), कुर्सी (स्त्रीलिंग)।",
        example = "'नदी बहती है' (स्त्रीलिंग). 'पर्वत ऊँचा है' (पुलिंग). फुटबॉल स्त्रीलिंग → 'भालू ने फुटबॉल खेली'। शेर → शेरनी, राजा → रानी।",
        keyPoints = listOf("पुलिंग: लड़का, शेर, घर, पर्वत", "स्त्रीलिंग: लड़की, शेरनी, नदी, कुर्सी", "क्रिया लिंग के अनुसार बदलती है"),
        source = "authored",
    ),
    "वचन — एकवचन और बहुवचन" to Lesson(
        explanation = "एकवचन = एक; बहुवचन = अनेक। नियम: आकारांत पुलिंग: आ→ए (लड़का→लड़के)। स्त्रीलिंग: एँ जोड़ें (किताब→किताबें)। अपरिवर्तित: पेड़, भालू (दोनों वचनों में एक जैसे)।",
        example = "एक लड़का, बहुत से लड़के। एक किताब, कई किताबें। एक पेड़, कई पेड़ (अपरिवर्तित)। क्रिया भी बदलती है: खेलता है → खेलते हैं।",
        keyPoints = listOf("आकारांत पुलिंग: आ→ए (लड़का→लड़के)", "स्त्रीलिंग: +एँ (किताब→किताबें)", "कुछ अपरिवर्तित: पेड़, भालू"),
        source = "authored",
    ),
    "वर्णमाला — व्यंजन पहचान और उच्चारण" to Lesson(
        explanation = "36 व्यंजन, 5 वर्गों में: क वर्ग (गले से), च वर्ग (तालु से), ट वर्ग (मूर्धा से), त वर्ग (दाँतों से), प वर्ग (होठों से)। 'म' प वर्ग में है। देवनागरी वैज्ञानिक लिपि — उच्चारण स्थान के अनुसार क्रम।",
        example = "प वर्ग: प, फ, ब, भ, म — सब होठों से। क वर्ग: क, ख, ग, घ, ङ — गले से। पाणिनि के अष्टाध्यायी (2500 साल पहले) में यह व्यवस्था।",
        keyPoints = listOf("36 व्यंजन, 5 वर्ग", "'म' = प वर्ग (होठों से)", "देवनागरी = वैज्ञानिक लिपि, उच्चारण-स्थान के अनुसार क्रम"),
        source = "authored",
    ),
    "मात्राएँ — दीर्घ और ह्रस्व" to Lesson(
        explanation = "ह्रस्व मात्राएँ (छोटी): ि (इ), ु (उ)। दीर्घ मात्राएँ (बड़ी): ा (आ), ी (ई), ू (ऊ)। मात्रा बदलने से अर्थ बदल जाता है: दिन/दीन, मिल/मील, सुर/सूर।",
        example = "मिल (कारखाना, ि) vs मील (दूरी, ी). दिन (day) vs दीन (गरीब). पुल (bridge) vs पूल (pool). हमेशा ज़ोर से बोलकर सुनो — उच्चारण से सही मात्रा पता चलती है।",
        keyPoints = listOf("ह्रस्व: ि, ु (कम समय)", "दीर्घ: ी, ू, ा (अधिक समय)", "गलत मात्रा = गलत अर्थ (दिन≠दीन)"),
        source = "authored",
    ),
    "शब्द-भंडार — नए शब्द सीखना" to Lesson(
        explanation = "शब्द-भंडार बढ़ाने के तरीके: संदर्भ से अर्थ अनुमान लगाओ, शब्दकोश देखो, वाक्य में प्रयोग करो, शब्द-डायरी रखो। रोज़ 3 नए शब्द = एक साल में 1000+ नए शब्द।",
        example = "'निढाल' — 'खेलकर बिल्कुल निढाल हो गया' → संदर्भ से अर्थ: बहुत थका हुआ। पर्यायवाची: घर=मकान=गृह। शब्द = सोच का औज़ार — जितने शब्द, उतनी गहरी सोच।",
        keyPoints = listOf("संदर्भ से अर्थ निकालना सबसे तेज़ तरीका", "शब्द-डायरी: रोज़ 3 नए शब्द + वाक्य", "पर्यायवाची जानना = शब्द-भंडार दोगुना"),
        source = "authored",
    ),
    "विशेषण — गुण बताने वाले शब्द" to Lesson(
        explanation = "विशेषण संज्ञा की विशेषता बताता है — रंग (लाल), आकार (बड़ा), गुण (अच्छा), संख्या (पाँच)। संज्ञा के पहले या बाद में आ सकता है। IMD की भाषा: 'भारी बारिश', 'तेज़ हवाएँ' — विशेषण जानकारी बदलते हैं।",
        example = "'लाल गुलाब सुंदर है' — लाल और सुंदर दोनों विशेषण। मौसम: 'अत्यधिक भारी बारिश' (115.5+ mm) से सतर्क रहना पड़ता है।",
        keyPoints = listOf("गुणवाचक: लाल, बड़ा, अच्छा", "संख्यावाचक: पाँच, कई, थोड़े", "विशेषण संज्ञा के पहले या बाद में"),
        source = "authored",
    ),
    "विलोम शब्द — विपरीत अर्थ" to Lesson(
        explanation = "विलोम = विपरीत अर्थ। दिन↔रात, गरम↔ठंडा, ऊपर↔नीचे, सुख↔दुख, आना↔जाना। विलोम जानने से तुलना और भाषा की समझ गहरी होती है।",
        example = "गीता में: 'सुख और दुख में समान रहो।' न्यूज़पेपर: आयात↔निर्यात। 'सफेद' का विलोम = काला; 'खुशी' का = दुख/गम।",
        keyPoints = listOf("20 सामान्य विलोम जोड़े जानना ज़रूरी", "एक शब्द के कई विलोम हो सकते हैं", "विलोम से तुलनात्मक सोच विकसित होती है"),
        source = "authored",
    ),
    "कहानी की समझ — पात्र और घटनाक्रम" to Lesson(
        explanation = "कहानी के तत्व: पात्र (characters), स्थान (setting), समस्या (conflict), समाधान (resolution), मुख्य सीख (moral)। घटनाक्रम = सही क्रम में घटनाएँ। पंचतंत्र (200 BCE) — जानवर पात्र, नीति सीख।",
        example = "पंचतंत्र विश्व साहित्य में सबसे अधिक अनुवादित (50+ भाषाएँ)। 'अड़गड़ानंद' — पात्र → उसकी समस्या → समाधान → सीख। चित्र-पट्टी = 6 मुख्य घटनाएँ।",
        keyPoints = listOf("पात्र + समस्या + समाधान = कहानी का ढाँचा", "मुख्य सीख = moral (घटनाएँ नहीं)", "घटनाक्रम = chronological order"),
        source = "authored",
    ),
    "सर्वनाम — नाम की जगह इस्तेमाल होने वाले शब्द" to Lesson(
        explanation = "सर्वनाम संज्ञा की जगह आता है। प्रथम पुरुष: मैं/हम। द्वितीय पुरुष: तू/तुम/आप। तृतीय पुरुष: वह/वे/यह/ये। 'आप' = आदर; 'तुम' = बराबर; 'तू' = बहुत अपना।",
        example = "'राम ने राम की किताब उठाई' → 'उसने अपनी किताब उठाई।' राम+मोहन = दो लोग = 'वे'। भारत के संविधान में 'वे' नागरिकों के लिए।",
        keyPoints = listOf("आप (आदर), तुम (बराबर), तू (अपना)", "दो लोग → वे (बहुवचन)", "सर्वनाम भाषा को प्रवाहमान बनाते हैं"),
        source = "authored",
    ),
    "पर्यायवाची शब्द — समान अर्थ" to Lesson(
        explanation = "पर्यायवाची = समान या मिलते-जुलते अर्थ। पानी = जल = नीर = वारि। दोस्त = मित्र = सखा = यार। कमल = पद्म = पंकज = नलिन = सरोज — 6+ पर्यायवाची।",
        example = "हिंदी समृद्ध है पर्यायवाचियों से — संस्कृत + उर्दू + लोकभाषा से। 'यार' अनौपचारिक; 'मित्र' औपचारिक। न्यूज़पेपर: announced/stated/revealed = घोषित/कहा/बताया।",
        keyPoints = listOf("पर्यायवाची = similar but not identical meaning", "कमल के 6+ पर्यायवाची — हिंदी की संपदा", "संदर्भ के अनुसार सही पर्यायवाची चुनें"),
        source = "authored",
    ),
    "मित्रता का मूल्य — पाठ का भाव" to Lesson(
        explanation = "पाठ का भाव = theme = लेखक का मुख्य संदेश। 'दोस्त की मदद' का भाव: सच्चा मित्र मुश्किल में साथ देता है। भाव सीधे नहीं लिखा — कहानी की घटनाओं से निकलता है।",
        example = "कृष्ण-सुदामा: मुश्किल में साथ। मनोविज्ञान: अच्छे मित्र वाले बच्चे मानसिक रूप से अधिक स्वस्थ। 'दोस्त की मदद' को असल जीवन से जोड़ो।",
        keyPoints = listOf("भाव = theme = जीवन का संदेश", "घटनाएँ (plot) ≠ भाव (theme)", "मुश्किल में साथ = सच्ची मित्रता"),
        source = "authored",
    ),
    "क्रिया के काल — भूतकाल, वर्तमानकाल, भविष्यकाल" to Lesson(
        explanation = "काल = क्रिया का समय। भूत: हो चुका (गया, खाया)। वर्तमान: अभी (जाता है, जा रहा है)। भविष्य: होगा (जाएगा)। इतिहास = भूतकाल; विज्ञान-तथ्य = वर्तमान; कैलेंडर = भविष्य।",
        example = "'पानी 100°C पर उबलता है' (वर्तमान — सत्य)। 'गांधीजी ने आंदोलन चलाया' (भूत)। 'कल परीक्षा होगी' (भविष्य)।",
        keyPoints = listOf("भूत: -आ/-ई/-ए (गया, खाई)", "वर्तमान: -ता है/-ती है/-ते हैं", "भविष्य: -एगा/-एगी/-एंगे"),
        source = "authored",
    ),
    "अनेकार्थी शब्द — एक शब्द, अनेक अर्थ" to Lesson(
        explanation = "अनेकार्थी = एक से अधिक अर्थ। 'कल': बीता दिन, आने वाला दिन, मशीन का पुर्जा। 'हार': माला, पराजय। 'पत्र': चिट्ठी, पत्ता। सही अर्थ = संदर्भ से।",
        example = "'कल रात बारिश हुई' (भूत = बीता दिन). 'कल परीक्षा होगी' (भविष्य = आने वाला दिन). 'मशीन का कल टूटा' (पुर्जा). एक शब्द, तीन संदर्भ।",
        keyPoints = listOf("'कल' के 3 अर्थ (दिन/दिन/पुर्जा)", "'हार' के 2 अर्थ (माला/पराजय)", "संदर्भ = सही अर्थ का कुंजी"),
        source = "authored",
    ),
    "अनुच्छेद लेखन — सुसंगत लिखना" to Lesson(
        explanation = "अनुच्छेद = एक विचार, कई वाक्य। संरचना: मुख्य वाक्य (विषय) → विस्तार (3-4 वाक्य) → समापन। सभी वाक्य एक ही विषय पर — यही एकता है।",
        example = "समाचारपत्र हर खबर अनुच्छेदों में। NCERT सभी पाठ्यपुस्तकें अनुच्छेदों में। विधि: पहले 5 बिंदु सोचो → फिर वाक्य बनाओ।",
        keyPoints = listOf("मुख्य वाक्य → विस्तार → समापन", "सभी वाक्य एक विषय पर — एकता ज़रूरी", "पहले बिंदु, फिर वाक्य — सबसे अच्छी विधि"),
        source = "authored",
    ),
    "वाक्य के प्रकार — प्रश्नवाचक, विधानवाचक, आज्ञावाचक" to Lesson(
        explanation = "विधानवाचक = तथ्य बताता है (।). प्रश्नवाचक = प्रश्न पूछता है (?). आज्ञावाचक = आदेश/अनुरोध (।). अलग उद्देश्य, अलग चिह्न।",
        example = "डॉक्टर: 'बुखार है' (विधान), 'सिर दर्द है?' (प्रश्न), 'दवाई लो' (आज्ञा). 'वहाँ मत जाओ!' — निषेध आज्ञा।",
        keyPoints = listOf("विधान: तथ्य → ।", "प्रश्न: जिज्ञासा → ?", "आज्ञा: आदेश/अनुरोध → ।"),
        source = "authored",
    ),
    "मुहावरे — सामान्य प्रयोग" to Lesson(
        explanation = "मुहावरा = शाब्दिक नहीं, भावार्थ लेना। 'नौ-दो ग्यारह' = भागना। 'आँखें खुलना' = सच समझना। 'दाँतों तले उंगली' = आश्चर्य। हर भाषा में मुहावरे संस्कृति की अभिव्यक्ति हैं।",
        example = "अखबार: 'सरकार ने नाक रगड़ी' (माफी माँगी). 'हाथ-पाँव मारना' = बहुत कोशिश करना. मुहावरे न समझो तो भाषा अधूरी लगती है।",
        keyPoints = listOf("मुहावरे का शाब्दिक अर्थ मत लो", "नौ-दो ग्यारह = भागना", "दाँतों तले उंगली = आश्चर्य"),
        source = "authored",
    ),
    "कारक — ने, को, से, में, पर" to Lesson(
        explanation = "कारक = संज्ञा का क्रिया से संबंध। ने (कर्ता — काम करने वाला): राम ने खाया। को (कर्म): उसे दिया। से (करण/स्थान से): बाज़ार से। में/पर (स्थान): घर में, मेज़ पर।",
        example = "'रोहन ने दुकान से मिठाई खरीदी और थैले में रखी।' — ने, से, में तीनों एक वाक्य में। कारक बदलने से अर्थ बदलता है।",
        keyPoints = listOf("ने = कर्ता (काम करने वाला)", "से = करण (माध्यम) या अपादान (अलग होना)", "में/पर = स्थान"),
        source = "authored",
    ),
    "संधि-परिचय — शब्दों का मेल" to Lesson(
        explanation = "संधि = दो शब्दों/वर्णों का मेल → नया शब्द। विद्या + आलय = विद्यालय। पुस्तक + आलय = पुस्तकालय। उत्तर + खंड = उत्तराखंड। संधि जानने से नए शब्दों का अर्थ खुद समझ आता है।",
        example = "रेलगाड़ी = रेल + गाड़ी। महोत्सव = महा + उत्सव। सूर्योदय = सूर्य + उदय। शब्द तोड़ो → अर्थ निकालो।",
        keyPoints = listOf("आलय = घर/स्थान (विद्यालय, पुस्तकालय)", "शब्द तोड़ने से अर्थ निकलता है", "उत्तराखंड = उत्तर + खंड"),
        source = "authored",
    ),
    "प्रकृति का वर्णन — भाषा और पर्यावरण" to Lesson(
        explanation = "प्रकृति-वर्णन में पाँचों इंद्रियाँ: दिखने में, छूने में, सूँघने में, आवाज़, स्वाद। क्रिया-विशेषण भी ज़रूरी: 'तितली धीरे-धीरे उड़ती है।' भारत में 1300+ तितली-प्रजातियाँ।",
        example = "फूल वर्णन: 'लाल रंग का, मखमली स्पर्श, मीठी खुशबू, भौंरों की गुनगुन।' — 4 इंद्रियाँ। क्रिया-विशेषण: 'धीरे-धीरे' = HOW।",
        keyPoints = listOf("क्रिया-विशेषण = क्रिया का HOW बताता है", "5 इंद्रियों से वर्णन = पूर्ण वर्णन", "वर्णन का परीक्षण: पढ़कर पहचान हो?"),
        source = "authored",
    ),
    "उपसर्ग — शब्दों से पहले लगने वाले" to Lesson(
        explanation = "उपसर्ग = शब्द के आरंभ में जुड़कर अर्थ बदलता है। 'अ' = विपरीत (हिंसा→अहिंसा, धर्म→अधर्म). 'सु' = अच्छा (गंध→सुगंध). 'प्र' = आगे (गति→प्रगति). 'दुर्' = बुरा (भाग्य→दुर्भाग्य)।",
        example = "गांधीजी का अहिंसा (अ + हिंसा). प्रगति = प्र + गति. सरकारी भाषा: प्रशासन, प्रमुख, प्रधान — सब 'प्र' उपसर्ग।",
        keyPoints = listOf("उपसर्ग = शुरू में लगता है", "'अ' = विपरीत; 'सु' = अच्छा; 'प्र' = आगे", "उपसर्ग से नए शब्दों का अर्थ बिना शब्दकोश"),
        source = "authored",
    ),
    "प्रत्यय — शब्दों के अंत में लगने वाले" to Lesson(
        explanation = "प्रत्यय = शब्द के अंत में जुड़कर नया शब्द। 'ता' = भाव (सुंदर→सुंदरता). 'वाला' = व्यवसाय (दूध→दूधवाला). 'आई' = काम (लिख→लिखाई)। उपसर्ग ≠ प्रत्यय: उपसर्ग शुरू में, प्रत्यय अंत में।",
        example = "भारत में 'वाला' बहुत आम: चायवाला, रिक्शावाला, सब्ज़ीवाला — सब 'वाला' प्रत्यय। 'ता' से भाव: सुंदरता, अच्छाई, भलाई।",
        keyPoints = listOf("प्रत्यय = अंत में लगता है", "'वाला' = व्यवसाय-शब्द बनाता है", "'ता' = भाव-संज्ञा बनाता है (सुंदर→सुंदरता)"),
        source = "authored",
    ),
    "पक्षियों के नाम और विशेषताएँ — विज्ञान और भाषा" to Lesson(
        explanation = "राष्ट्रीय पक्षी: मोर (1963 से)। बुलबुल = मधुर आवाज़। नीलकंठ = नीला गला (नीला + कंठ)। भारत में 1300+ पक्षी-प्रजातियाँ। पक्षी-नाम अक्सर विशेषता से बने हैं।",
        example = "मोर के पंख — 'नेत्र' (आँख) के आकार। बुलबुल पर मिर्ज़ा ग़ालिब की शायरी। 'दर्ज़ी चिड़िया' = पत्ते सिलती है। शकुन परंपरा में पक्षियों का महत्व।",
        keyPoints = listOf("मोर = राष्ट्रीय पक्षी, 1963", "बुलबुल = मधुर आवाज़", "पक्षी-नाम विशेषता से: नीलकंठ = नीला गला"),
        source = "authored",
    ),
    "कविता-पाठ और कंठस्थ — याद करने की कला" to Lesson(
        explanation = "कंठस्थ = मुँह से याद करना। सबसे अच्छी विधि: अर्थ समझो + लय के साथ बोलो + बार-बार दोहराओ। एक बार में सब नहीं — एक-एक पंक्ति जोड़ो।",
        example = "वेद 5000+ साल बिना लिखे मौखिक परंपरा से जीवित। मनोवैज्ञानिक: कविता याद करने से स्मृति और भाषा-कौशल मज़बूत होता है। रटना ≠ कंठस्थ।",
        keyPoints = listOf("अर्थ + लय + दोहराना = टिकाऊ कंठस्थ", "भारत की मौखिक परंपरा — वेद, रामायण", "एक-एक पंक्ति जोड़ो — एकमुश्त नहीं"),
        source = "authored",
    ),
    "प्रश्न-उत्तर लेखन" to Lesson(
        explanation = "उत्तर हमेशा पूरे वाक्य में। प्रश्नवाचक शब्द: क्या, कौन, कब, कहाँ, क्यों, कैसे। पाठ-आधारित उत्तर में पाठ के शब्द और भाव का उपयोग।",
        example = "पत्रकार: Who, What, Where, When, Why, How — 5W+H। पाठ का उत्तर सीधे पाठ से लो। उत्तर लिखते समय: पूरा वाक्य + पाठ-आधारित।",
        keyPoints = listOf("उत्तर = पूरा वाक्य (एक शब्द काफी नहीं)", "क्या/कौन/कब/कहाँ/क्यों/कैसे = प्रश्नवाचक शब्द", "पाठ-आधारित उत्तर = सबसे सटीक"),
        source = "authored",
    ),
    "विराम चिह्न — पूर्ण विराम, प्रश्नवाचक, अल्पविराम" to Lesson(
        explanation = "। = पूर्ण विराम (वाक्य समाप्ति). ? = प्रश्नचिह्न (प्रश्न के बाद). ! = विस्मयादिबोधक (आश्चर्य/आवेग). , = अल्पविराम (सूची में)। विराम चिह्न अर्थ बदल देते हैं।",
        example = "अंग्रेजी उदाहरण (समझने के लिए): 'Let's eat, Grandma!' vs 'Let's eat Grandma!' — एक अल्पविराम से जीवन-मृत्यु का अंतर। संविधान में सटीक विराम चिह्न ज़रूरी।",
        keyPoints = listOf("। = वाक्य खत्म; ? = प्रश्न; ! = आश्चर्य/आवेग", ", = सूची में अलगाव", "विराम चिह्न अर्थ की रक्षा करते हैं"),
        source = "authored",
    ),
    "संख्यावाचक शब्द — एक से सौ" to Lesson(
        explanation = "हिंदी में 1-100 तक के शब्द: इक्कीस (21), पचास (50), सौ (100)। बाज़ार, यात्रा, रोज़मर्रा में ज़रूरी। संख्याएँ विशेषण की तरह काम करती हैं — पाँच किताबें।",
        example = "बाज़ार: 'पचास रुपए का आम।' ट्रेन: 'इक्कीस नंबर प्लेटफॉर्म।' स्कूल: 'इकतीस बच्चे।' हिंदी संख्याएँ = रोज़मर्रा की ज़रूरत।",
        keyPoints = listOf("21=इक्कीस, 50=पचास, 100=सौ", "संख्याएँ विशेषण की तरह काम करती हैं", "बाज़ार और जीवन में रोज़ काम आती हैं"),
        source = "authored",
    ),
    "लोक साहित्य और लोकगीत" to Lesson(
        explanation = "लोकगीत = folk songs = सामान्य जन की पीढ़ी-दर-पीढ़ी परंपरा। हर राज्य के अपने: पंजाब में भाँगड़ा, राजस्थान में मांड, केरल में ओणम गीत। मौखिक परंपरा — बिना लिखे जीवित।",
        example = "टेसू राजा = लोक-परंपरा। होली, दीवाली, तीज के गीत। भारत में 22 आधिकारिक भाषाएँ — हर भाषा में लोकगीत।",
        keyPoints = listOf("लोकगीत = पीढ़ी-दर-पीढ़ी मौखिक परंपरा", "हर राज्य में अलग — विविधता में एकता", "लोक-साहित्य संस्कृति की पहचान"),
        source = "authored",
    ),
    "समास-परिचय" to Lesson(
        explanation = "समास = दो या अधिक शब्दों का मेल → नया शब्द। राज + महल = राजमहल। पाठ + शाला = पाठशाला। समास तोड़ने को 'विग्रह' कहते हैं।",
        example = "रेलगाड़ी = रेल + गाड़ी। सूर्यास्त = सूर्य + अस्त। जलाशय = जल + आशय (water + home = lake). राजमहल = राजा का महल।",
        keyPoints = listOf("समास = दो शब्दों का मेल", "विग्रह = समास तोड़ना", "आलय = घर/स्थान — विद्यालय, पाठशाला"),
        source = "authored",
    ),
    "वर्तनी शुद्धि" to Lesson(
        explanation = "वर्तनी शुद्धि = spelling accuracy। गलत वर्तनी से अर्थ बदल सकता है। शुद्ध लिखने के लिए: ज़्यादा पढ़ो, शब्दकोश देखो, लिखते समय ध्यान दो।",
        example = "NCERT, समाचारपत्र — मात्रा की गलती गंभीर मानी जाती है। 'सुरज' गलत, 'सूरज' सही। 'किताप' गलत, 'किताब' सही। अभ्यास से वर्तनी मज़बूत होती है।",
        keyPoints = listOf("गलत वर्तनी = गलत संदेश", "ज़्यादा पढ़ना = बेहतर वर्तनी", "शब्दकोश = वर्तनी का विश्वसनीय संदर्भ"),
        source = "authored",
    ),
    "कल्पना और वास्तविकता" to Lesson(
        explanation = "कल्पना = imaginary; वास्तविकता = real। बच्चों की कल्पनाशीलता = भविष्य की creativity। 'बस के नीचे बाघ' = कल्पनाशील स्थिति। कल्पना + वास्तविकता की पहचान = आलोचनात्मक सोच।",
        example = "'बस के नीचे बाघ' असंभव लेकिन मज़ेदार। कल्पनाशीलता से नई खोजें होती हैं — इसरो के वैज्ञानिक भी पहले कल्पना करते हैं।",
        keyPoints = listOf("कल्पना = imaginary (possible but not real)", "वास्तविकता = actually true", "बच्चों की कल्पनाशीलता = creativity की नींव"),
        source = "authored",
    ),
    "वाक्य में शब्द-क्रम" to Lesson(
        explanation = "हिंदी में सामान्य क्रम: कर्ता + कर्म + क्रिया। 'राम ने सेब खाया।' कविता में लय/तुक के लिए क्रम बदल सकता है। अंग्रेजी क्रम (Subject + Verb + Object) से अलग है।",
        example = "हिंदी: 'राम ने सेब खाया' (कर्ता+कर्म+क्रिया). अंग्रेजी: 'Ram ate the apple' (S+V+O). कविता में: तुक के लिए 'खाया सेब राम ने' भी चल सकता है।",
        keyPoints = listOf("हिंदी: कर्ता + कर्म + क्रिया", "अंग्रेजी: Subject + Verb + Object (अलग!)", "कविता में लय के लिए क्रम बदल सकता है"),
        source = "authored",
    ),
    "श्रुतलेख — सुनकर लिखना" to Lesson(
        explanation = "श्रुतलेख = dictation = सुनकर लिखना। एक साथ सुनना + समझना + वर्तनी + लिखना — चारों कौशल। शुद्धता के लिए: ध्यान से सुनो, सोचकर लिखो।",
        example = "श्रुतलेख = सुनने और लिखने का सबसे अच्छा अभ्यास। शिक्षक पढ़ते हैं, छात्र लिखते हैं — concentration + spelling + listening एक साथ।",
        keyPoints = listOf("श्रुतलेख = सुनना + लिखना एक साथ", "ध्यान + शुद्धता = अच्छा श्रुतलेख", "चारों भाषा-कौशल एक साथ विकसित"),
        source = "authored",
    ),
    "प्रकृति का व्यक्तिकरण" to Lesson(
        explanation = "व्यक्तिकरण (personification) = निर्जीव को सजीव की तरह दिखाना। 'सूरज जल्दी आना जी' — सूरज को आमंत्रण। 'हवा ने कान में कहा' — हवा को बोलते दिखाना। भावनात्मक प्रभाव बढ़ाता है।",
        example = "'पेड़ों ने झुककर सलाम किया' = व्यक्तिकरण। कविता में बहुत आम। विज्ञान में नहीं — साहित्य में। भारतीय संस्कृति में प्रकृति-पूजा की परंपरा।",
        keyPoints = listOf("व्यक्तिकरण = निर्जीव को जीवंत की तरह", "साहित्य में — विज्ञान में नहीं", "भावनात्मक प्रभाव बढ़ाता है"),
        source = "authored",
    ),
    "संबंधवाचक शब्द — जब-तब" to Lesson(
        explanation = "संबंधवाचक जोड़े: जब-तब (time), जहाँ-वहाँ (place), जैसा-वैसा (manner), जो-वो (thing). दो घटनाओं/स्थानों को जोड़ते हैं।",
        example = "'जब मैं जाता हूँ, तब वह आता है।' 'जहाँ चाह, वहाँ राह।' 'जैसी करनी, वैसी भरनी।' लोकोक्तियों में खूब आते हैं।",
        keyPoints = listOf("जब-तब = time relationship", "जहाँ-वहाँ = place relationship", "जैसे-वैसे = manner relationship"),
        source = "authored",
    ),
    "मौखिक अभिव्यक्ति" to Lesson(
        explanation = "मौखिक अभिव्यक्ति = बोलकर संवाद। ज़रूरी: सही गति, सही आवाज़, श्रोता की तरफ देखना, पूरे वाक्यों में बोलना। APJ Abdul Kalam: धीमी, सरल, गर्मजोशी भरी भाषा — आदर्श।",
        example = "कलाम साहब: जटिल विज्ञान को सरल शब्दों में। वक्ता = श्रोता के लिए। डॉक्टर जो नहीं सुनता, गलत निदान करता है। बोलना AND सुनना — दोनों।",
        keyPoints = listOf("सही गति + आवाज़ + आँख-संपर्क", "पूरे वाक्यों में बोलना", "बोलना AND सुनना — दोनों ज़रूरी"),
        source = "authored",
    ),
    "हास्य-कथा और शब्द-खेल" to Lesson(
        explanation = "हास्य-कथा में मज़ा आता है अप्रत्याशित मोड़, अजीब परिस्थिति, या शब्दों के खेल से। 'नटखट' = mischievous. शब्द-खेल = wordplay = शब्दों के अर्थ/ध्वनि से मज़ा।",
        example = "नटखट चूहे की हरकतें — हास्यपूर्ण। 'चूहे-बिल्ली' की कहानियाँ — सबसे पुराना हास्य-विषय। भारत में लोककथाओं में हास्य-पात्र: तेनाली राम, बीरबल।",
        keyPoints = listOf("हास्य = अप्रत्याशित + अजीब + शब्द-खेल", "नटखट = mischievous", "शब्द-खेल = wordplay — अर्थ/ध्वनि से मज़ा"),
        source = "authored",
    ),
    "तुलनात्मक भाषा" to Lesson(
        explanation = "तुलना के लिए: 'से' (हाथी से बड़ा), 'सबसे' (सबसे बड़ा), 'जितना...उतना' (जितना लंबा...उतना). हिंदी में comparative: 'से' लगाते हैं। Superlative: 'सबसे'।",
        example = "हाथी बाघ से बड़ा है। (comparative). मोर सबसे सुंदर पक्षी है। (superlative). 'चूहा बिल्ली से छोटा है' — 'से' = तुलना।",
        keyPoints = listOf("'से' = comparative (दो चीज़ों की तुलना)", "'सबसे' = superlative (सर्वोच्च)", "जितना-उतना = proportional comparison"),
        source = "authored",
    ),
    "संवाद लेखन" to Lesson(
        explanation = "संवाद = dialogue = दो या अधिक लोगों की बातचीत। हर वक्ता का नाम लिखो, उद्धरण चिह्न (' ') में उसके शब्द। स्वाभाविक = असली बातचीत जैसा।",
        example = "रामायण, महाभारत — संवाद भरे हैं। नाटक पूरी तरह संवाद में होता है। 'नटखट चूहे' की कहानी में पात्रों के संवाद।",
        keyPoints = listOf("संवाद में हर वक्ता का नाम + उद्धरण चिह्न", "स्वाभाविक = पात्र के अनुसार भाषा", "संवाद = dialogue (नाटक का आधार)"),
        source = "authored",
    ),
    "लोककथा और संस्कृति" to Lesson(
        explanation = "लोककथा = folk tales = सामान्य जन की पारंपरिक कहानियाँ। बिना लेखक के, मौखिक रूप से जीवित। हर राज्य की अपनी: राजस्थान, बंगाल, केरल — सब अलग। 'एक्की-दोक्की' जैसे शब्द = लोक-खेल परंपरा।",
        example = "सिंदरेला जैसी कहानियाँ दुनिया के हर देश में अलग-अलग रूप में हैं — सार्वभौमिक मानवीय अनुभव। भारत में: पंचतंत्र, जातक कथाएँ, लोककथाएँ।",
        keyPoints = listOf("लोककथा = बिना लेखक, मौखिक परंपरा", "हर राज्य में अलग-अलग", "लोककथाएँ संस्कृति की पहचान"),
        source = "authored",
    ),
    "संख्या के शब्द-रूप" to Lesson(
        explanation = "एक्की-दोक्की जैसे खेल-शब्द बचपन में गिनती सिखाते हैं। हिंदी संख्याओं के शब्द-रूप रोज़ काम आते हैं। 1-100 तक याद करना ज़रूरी।",
        example = "बाज़ार: पचास (50) रुपए। ट्रेन: इक्कीसवाँ (21st) डिब्बा। लोक-खेल में गिनती: एक्की, दोक्की, तिक्की... इस परंपरा से संख्या-बोध विकसित होता है।",
        keyPoints = listOf("एक्की-दोक्की = लोक-खेल संख्या-परंपरा", "21=इक्कीस, 31=इकतीस, 50=पचास, 100=सौ", "संख्या-शब्द = रोज़मर्रा की ज़रूरत"),
        source = "authored",
    ),
    "वर्ष का सारांश — भाषा कौशल" to Lesson(
        explanation = "भाषा के 4 कौशल: सुनना, बोलना, पढ़ना, लिखना। Class 2 में सीखे: व्याकरण (संज्ञा, क्रिया, विशेषण, काल), पठन (कहानियाँ, कविताएँ), लेखन (अनुच्छेद, संवाद), शब्द-भंडार।",
        example = "भाषा-अभ्यास रोज़ करो — हर दिन की बातचीत में। NCERT Rimjhim 2 के 15 पाठों से भाषा के सभी पहलू कवर हुए।",
        keyPoints = listOf("4 कौशल: सुनना + बोलना + पढ़ना + लिखना", "अभ्यास से भाषा मज़बूत होती है", "भाषा = सोचने और संवाद करने का औज़ार"),
        source = "authored",
    ),
    // ── End of Class 2 Hindi authored lessons ─────────────────────
    // ── Class 2 Math authored lessons ────────────────────────────
    "Counting and Writing Numbers 1 to 100" to Lesson(
        explanation = "Numbers 1 to 100 follow a base-10 pattern. After 9 comes 10 (one new ten). After 19 comes 20, and so on. The tens digit tells how many groups of ten; the units digit tells the leftover ones. 100 = ten tens = one hundred.",
        example = "73 = 7 tens + 3 ones. Priya has 6 bags of 10 marbles each, plus 4 loose = 64 marbles.",
        keyPoints = listOf("Tens digit tells how many groups of 10", "Units digit tells the leftovers", "100 = 10 tens — it has THREE digits: 1, 0, 0"),
        source = "authored",
    ),
    "Comparing and Ordering Numbers" to Lesson(
        explanation = "To compare two numbers: first compare the tens digit. The number with the larger tens digit is greater. If tens are equal, compare the units digit. > means greater than, < means less than. Ascending = smallest to largest; Descending = largest to smallest.",
        example = "Compare 45 and 54: 4 tens < 5 tens, so 45 < 54. Order 37, 73, 33, 70 ascending: 33, 37, 70, 73.",
        keyPoints = listOf("Compare tens first, then ones", "63 < 67 because 3 < 7 (same tens)", "Ascending = steps going up; Descending = steps going down"),
        source = "authored",
    ),
    "Skip Counting — By 2s, 5s, and 10s" to Lesson(
        explanation = "Skip counting means jumping by equal steps. By 2s: 2, 4, 6, 8... (all even numbers). By 5s: 5, 10, 15, 20... By 10s: 10, 20, 30... It is the foundation for multiplication — 5 × 4 means skip-count by 5 four times.",
        example = "The 5-times table IS the clock: each number represents 5 minutes. The 10-times table counts ₹10 notes. 6 boxes of 5 pencils = skip by 5 six times: 5, 10, 15, 20, 25, 30.",
        keyPoints = listOf("By 2s → all even numbers", "By 5s → ends in 0 or 5", "By 10s → ends in 0; skip counting builds multiplication"),
        source = "authored",
    ),
    "Adding Two-Digit Numbers Without Carrying" to Lesson(
        explanation = "Column addition: write ones under ones, tens under tens. Add ones first, then tens. No carrying needed if ones sum is 9 or less. Example: 34 + 25 — Ones: 4+5=9. Tens: 3+2=5. Answer: 59.",
        example = "A shop sold 23 samosas in the morning and 35 in the afternoon. 23+35: ones 3+5=8, tens 2+3=5. Total: 58 samosas.",
        keyPoints = listOf("Add ones first, then tens", "No carry when ones sum ≤ 9", "Commutative: 35+24 = 24+35 = 59"),
        source = "authored",
    ),
    "Adding with Carrying (Regrouping)" to Lesson(
        explanation = "Carrying is needed when ones digits sum to 10 or more. Example: 47+35 — Ones: 7+5=12. Write 2, carry 1 ten. Tens: 4+3+1=8. Answer: 82. The carried '1' is one extra ten — 12 ones = 1 ten + 2 ones.",
        example = "Fruit seller: 48 oranges + 37 oranges. Ones: 8+7=15, write 5 carry 1. Tens: 4+3+1=8. Total: 85 oranges.",
        keyPoints = listOf("Carry when ones sum ≥ 10", "Carried 1 = one extra ten", "The carry goes to the tens column, not back to ones"),
        source = "authored",
    ),
    "Mental Addition Strategies" to Lesson(
        explanation = "Mental strategies: (1) Make-a-ten: 8+7 → give 2 to 8: 10+5=15. (2) Add tens first: 46+23 → 46+20=66, then +3=69. (3) Near-doubles: 7+8 = 7+7+1 = 15. Choose the fastest strategy for each problem.",
        example = "Make-a-ten: 9+6 → take 1 from 6, give to 9: 10+5=15. Near-doubles: 14+15 = 14+14+1 = 29.",
        keyPoints = listOf("Make-a-ten: move ones to reach 10", "Add tens first: round number trick", "Near-doubles: n + (n+1) = 2n + 1"),
        source = "authored",
    ),
    "Subtracting Two-Digit Numbers Without Borrowing" to Lesson(
        explanation = "Column subtraction: subtract ones first (top minus bottom), then tens. No borrowing needed when the ones digit on top is ≥ the ones digit on the bottom. Check: answer + subtracted number = original.",
        example = "Cook has 86 eggs, uses 42. 86−42: ones 6−2=4, tens 8−4=4. Remaining: 44. Check: 44+42=86. ✓",
        keyPoints = listOf("Subtract ones first, then tens", "Always subtract smaller from larger (top from bottom)", "Check by addition: answer + subtrahend = minuend"),
        source = "authored",
    ),
    "Subtraction with Borrowing (Regrouping)" to Lesson(
        explanation = "Borrow when top ones < bottom ones. Example: 63−28 — ones: 3<8, borrow. 6 tens → 5 tens, ones become 13. 13−8=5. Tens: 5−2=3. Answer: 35. Borrowing is breaking 1 ten into 10 ones.",
        example = "Tailor: 52m cloth, cuts 37m. 52−37: ones 2<7, borrow. 12−7=5. Tens: (5−1)−3=1. Remaining: 15m. Like breaking a ₹10 note to pay ₹7.",
        keyPoints = listOf("Borrow when top ones < bottom ones", "Borrowing: 1 ten becomes 10 ones", "Reduce tens digit by 1 after borrowing"),
        source = "authored",
    ),
    "Subtraction Word Problems and Relationships" to Lesson(
        explanation = "Subtraction answers: (1) How many left? (2) How many more? (3) What is missing? Addition and subtraction are inverse operations. If 34+48=82, then 82−48=34 and 82−34=48. A fact family uses 3 numbers to make 4 related equations.",
        example = "India vs opponent: India needs 67 runs, has 29. Runs needed: 67−29=38. This is 'find missing part' subtraction.",
        keyPoints = listOf("'How many more' = compare subtraction", "Fact family: 2 additions + 2 subtractions from 3 numbers", "Check subtraction by adding back"),
        source = "authored",
    ),
    "Multiplication as Repeated Addition" to Lesson(
        explanation = "Multiplication is faster repeated addition. 4×3 = 4 groups of 3 = 3+3+3+3 = 12. Arrays (rows × columns) represent multiplication. Commutative property: 4×3 = 3×4 = 12.",
        example = "An auto-rickshaw has 3 wheels. 6 autos: 3+3+3+3+3+3=18. Or: 6×3=18. For thousands of autos, multiplication is the only practical method.",
        keyPoints = listOf("Multiplication = repeated addition", "Factor × factor = product", "Commutative: order of factors does not change product"),
        source = "authored",
    ),
    "Times Tables — 2s, 5s, and 10s" to Lesson(
        explanation = "2-times table: all even numbers. 5-times table: ends in 0 or 5. 10-times table: ends in 0 (just add a zero). The 5-table is the clock's minute marks. The 10-table counts ₹10 notes. Knowing these three makes 4s, 20s, and 50s easy.",
        example = "Clock: minute hand at 7 = 7×5 = 35 minutes. Money: 8 notes of ₹10 = 8×10 = ₹80. Shortcut: 8×5 = half of 8×10 = 40.",
        keyPoints = listOf("2-table → even numbers", "5-table → ends 0 or 5; IS the clock face", "10-table → add a zero; counts ₹10 notes"),
        source = "authored",
    ),
    "Times Tables — 3s and 4s" to Lesson(
        explanation = "3-times table: digit sum of answers is always divisible by 3 (e.g., 27 → 2+7=9, 9÷3=3). 4-times table: double the 2-times table (4×7 = 2×(2×7) = 2×14 = 28). Knowing the 2-table makes the 4-table instant.",
        example = "8 classrooms × 4 fans = 32 fans. Double-2 method: 8×2=16, double=32. Is 96 a multiple of 3? 9+6=15, 1+5=6, 6÷3=2. Yes!",
        keyPoints = listOf("4-table = double the 2-table", "3-table: digit sum divisible by 3", "4×n = 2×(2×n) not 2+n"),
        source = "authored",
    ),
    "2D Shapes — Properties of Triangles, Rectangles, Squares, and Circles" to Lesson(
        explanation = "Triangle: 3 sides, 3 corners. Rectangle: 4 sides, 4 right angles, opposite sides equal. Square: 4 equal sides, 4 right angles (a special rectangle). Circle: no sides, no corners, perfectly round.",
        example = "Stop sign = octagon. Indian flag's Ashoka Chakra = circle. A samosa cross-section = triangle. A square IS a rectangle — it meets ALL rectangle requirements plus has all 4 sides equal.",
        keyPoints = listOf("Triangle: 3 sides, 3 corners", "Square is a special rectangle (all 4 sides equal)", "Circle has 0 corners, 0 straight sides"),
        source = "authored",
    ),
    "3D Shapes — Cube, Cuboid, Cylinder, Cone, and Sphere" to Lesson(
        explanation = "3D shapes have length, width, and height. Cube: 6 square faces, 12 edges, 8 corners. Cuboid: 6 rectangular faces. Cylinder: 2 circular faces, 1 curved surface. Cone: 1 circular face, 1 curved surface, 1 tip. Sphere: 1 curved surface, no flat face.",
        example = "Cricket ball = sphere. Paint tin = cylinder. Ice cream cone = cone. Brick = cuboid. Rubik's cube = cube. Trace a cube's faces on paper — you get 6 squares.",
        keyPoints = listOf("Cube: 6 faces, 12 edges, 8 corners", "Sphere: 0 flat faces, 0 edges, 0 corners", "Tracing 3D faces gives 2D shapes"),
        source = "authored",
    ),
    "Symmetry and Patterns" to Lesson(
        explanation = "A shape has symmetry if one half is the mirror image of the other. The dividing line is the line of symmetry. Square: 4 lines. Rectangle: 2 lines. Circle: infinite lines. Equilateral triangle: 3 lines.",
        example = "Taj Mahal is perfectly symmetrical — left and right mirror each other. Letter 'A' has 1 vertical line of symmetry. Letter 'H' has 2 lines. Letter 'F' has 0 lines.",
        keyPoints = listOf("Line of symmetry divides shape into 2 mirror halves", "Square: 4 lines; Rectangle: 2 lines; Circle: infinite", "Fold test: if halves match, it's a line of symmetry"),
        source = "authored",
    ),
    "Measuring Length — cm and m" to Lesson(
        explanation = "Centimetres (cm) for small objects; metres (m) for larger. 1 m = 100 cm. Always align from 0 on the ruler (not the edge). To convert: cm ÷ 100 = m. To convert m to cm: × 100.",
        example = "A Class 2 student is about 120 cm = 1 m 20 cm. A cricket pitch is 20.12 m = 2012 cm. Compare: 1m 18cm (=118cm) vs 94cm — 118>94, first is taller by 24cm.",
        keyPoints = listOf("1 m = 100 cm", "Measure from 0 on the ruler, not the edge", "Convert: 3m 45cm = 3×100+45 = 345 cm"),
        source = "authored",
    ),
    "Measuring Weight — kg and g" to Lesson(
        explanation = "Grams (g) for light objects; kilograms (kg) for heavier. 1 kg = 1000 g. A balance scale compares; a weighing scale gives exact weight. NCERT recommends Class 2 school bags weigh ≤ 2.5 kg.",
        example = "5-rupee coin ≈ 6g. Water bottle (500mL) ≈ 500g = 0.5 kg. 2kg 500g + 1kg 750g: g: 500+750=1250g=1kg250g carry; kg: 2+1+1=4 kg. Total: 4kg 250g.",
        keyPoints = listOf("1 kg = 1000 g", "3 kg 400 g = 3400 g", "2500 g = 2 kg 500 g"),
        source = "authored",
    ),
    "Measuring Capacity — L and mL" to Lesson(
        explanation = "Millilitres (mL) for small liquid amounts; litres (L) for larger. 1 L = 1000 mL. A standard glass ≈ 200–250 mL. A water bottle = 1 L. The body needs ≥ 2 L of water per day.",
        example = "Medicine: 5mL × 3 times/day = 15mL daily. 3 litres of milk/day × 7 days = 21L = 21,000 mL/week. Tall container ≠ more capacity — width matters too.",
        keyPoints = listOf("1 L = 1000 mL", "A teaspoon ≈ 5 mL", "Capacity depends on all dimensions, not just height"),
        source = "authored",
    ),
    "Reading the Clock — Hours and Half-Hours" to Lesson(
        explanation = "Short hand = hours. Long hand = minutes. Long hand at 12 = o'clock (0 min). Long hand at 6 = half past (30 min). A full clock revolution of the minute hand = 1 hour.",
        example = "Hour hand between 4 and 5, minute hand at 6 = 4:30. School: 8:00 to 12:30 = 4h 30min. Indian railways: 7:30 departure, 11:00 arrival = 3h 30min journey.",
        keyPoints = listOf("SHORT hand = hours; LONG hand = minutes", "Minute hand at 6 = 30 minutes = half past", "Count hours then count extra minutes"),
        source = "authored",
    ),
    "Reading the Clock — Quarter-Hours and 5-Minute Intervals" to Lesson(
        explanation = "Each number on the clock = 5 minutes (60 min ÷ 12 = 5). Minute hand at 3 = 15 min (quarter past). At 9 = 45 min (quarter to next hour). The 5-times table reads every clock in existence.",
        example = "Minute hand at 7 = 7×5 = 35 minutes. 6:45 = 'quarter to seven'. Bus timetable: 8:00, 8:15, 8:30, 8:45 — reading these requires 5-minute clock skill.",
        keyPoints = listOf("Each clock number = 5 minutes", "Quarter past = 15 min (hand at 3)", "Quarter to = 45 min (hand at 9) = 15 min before next hour"),
        source = "authored",
    ),
    "Days, Months, and Years — The Calendar" to Lesson(
        explanation = "1 week = 7 days. 1 year = 12 months = 365 days (366 in leap year). Knuckle trick for days: knuckle peaks = 31-day months; valleys = short months. Leap years every 4 years (Feb has 29 days).",
        example = "Indian school year: April to March. Republic Day: 26 Jan. Independence Day: 15 Aug. Exams 15th to 28th March = 28−15+1 = 14 days.",
        keyPoints = listOf("1 year = 12 months = 365 days", "Leap year: Feb has 29 days; occurs every 4 years", "Knuckle trick: peaks=31 days, valleys=30 or 28 days"),
        source = "authored",
    ),
    "Indian Coins and Notes — Identifying and Counting" to Lesson(
        explanation = "India uses Rupees (₹) and Paise. 100 paise = 1 rupee. Coins: ₹1, ₹2, ₹5, ₹10, ₹20. Notes: ₹10, ₹20, ₹50, ₹100, ₹200, ₹500, ₹2000. To count money: add largest denominations first. Change = amount paid − price.",
        example = "2 ₹10 notes + 3 ₹5 coins + 4 ₹1 coins = 20+15+4 = ₹39. Buy item ₹37 with ₹50: change = 50−37 = ₹13 (one ₹10 + three ₹1 coins).",
        keyPoints = listOf("100 paise = ₹1", "Count largest denominations first", "Change = amount paid − total cost"),
        source = "authored",
    ),
    "Adding and Subtracting Money" to Lesson(
        explanation = "Money uses the same column addition/subtraction. Keep the ₹ symbol. Add prices to get total cost. Subtract cost from amount paid to get change. For multi-item problems: add all prices first, then subtract from amount paid.",
        example = "Pen ₹12 + notebook ₹35 = ₹47. Kavya paid ₹100 for ₹68 groceries: change = 100−68 = ₹32. Aarav has ₹60, spends ₹25+₹28=₹53, remaining ₹7 — cannot buy ₹8 eraser.",
        keyPoints = listOf("Total cost = sum of all prices", "Change = paid − total cost", "Check if remaining money is enough before buying more"),
        source = "authored",
    ),
    "Simple Budgeting — Needs vs Wants" to Lesson(
        explanation = "Budget = plan for spending. Needs = essential (food, school supplies). Wants = desirable but not essential (toys, sweets). Good budget: needs first, then wants if money remains. Savings = income − total expenses.",
        example = "Pocket money ₹80. Needs ₹55, Wants ₹18. Savings = 80−55−18 = ₹7. India's Union Budget works the same way — allocate to needs (hospitals, schools) before wants.",
        keyPoints = listOf("Needs first, wants with what remains", "Savings = income − expenses", "Budget does NOT mean spending nothing on wants"),
        source = "authored",
    ),
    "Collecting and Organising Data" to Lesson(
        explanation = "Data = collected information. Tally marks record data: IIII (crossed) = 5. Organise into categories in a tally chart. Count tallies to find totals. Organised data reveals patterns invisible in raw lists.",
        example = "Class survey: favourite fruit. Mango IIII I=6, Banana IIII III=8, Apple III=3. Total=17. Most popular: Banana. India's census uses the same method on 1.4 billion people.",
        keyPoints = listOf("Tally marks: group in 5s for fast counting", "Tally chart = categories + tallies + count", "Most popular = highest count; least popular = lowest"),
        source = "authored",
    ),
    "Pictographs — Reading and Drawing" to Lesson(
        explanation = "A pictograph uses symbols to represent data. Each symbol = a fixed value (the key). To read: count symbols × key value. To draw: divide data value by key value to get number of symbols. Always check the key first.",
        example = "Each tree = 3 plants. Row B has 4 trees = 4×3 = 12 plants. To show 15 students with key (each smiley = 5): 15÷5 = 3 smileys. India's National Achievement Survey uses pictographs to show student performance.",
        keyPoints = listOf("Key tells the value of each symbol", "Reading: symbols × key value", "Drawing: data value ÷ key value = number of symbols"),
        source = "authored",
    ),
    "Bar Graphs — Reading and Interpreting" to Lesson(
        explanation = "Bar graph: rectangular bars show data. Bar height = value. X-axis = categories. Y-axis = numbers. Tallest bar = largest value. 'How many more' between two bars = difference (subtraction). Used everywhere from census reports to hospital records.",
        example = "Cricket preferred by 14, Football by 8. More students prefer cricket by 14−8=6. Week readings: Mon 5, Tue 8, Wed 3, Thu 7, Fri 6. Total = 29. Best day: Tuesday.",
        keyPoints = listOf("X-axis = categories; Y-axis = values", "Tallest bar = most; shortest = least", "'How many more' between bars = subtraction"),
        source = "authored",
    ),
    "Repeating Patterns — Identifying and Extending" to Lesson(
        explanation = "A repeating pattern has a core that repeats. Find the core (shortest repeating unit). To find any position: position ÷ core length → remainder tells position in core. Core length 3, position 14: 14÷3=4 r2 → 2nd element.",
        example = "Indian textiles (Madurai Sungudi sari) repeat a 4-thread colour unit thousands of times. Pattern AABB: core=(AABB), length=4. 24-tile border with (red, red, blue): 24÷3=8 groups. Red: 16, Blue: 8.",
        keyPoints = listOf("Core = shortest repeating unit", "Extend by continuing the core", "Predict position: remainder after dividing by core length"),
        source = "authored",
    ),
    "Growing Patterns — Number Sequences" to Lesson(
        explanation = "Growing patterns increase by a consistent rule. Add-n rule: 4, 8, 12, 16 (add 4). Multiply rule: 3, 6, 12, 24 (×2). Find rule by looking at differences or ratios between terms. Linear (add) grows slowly; exponential (multiply) grows rapidly.",
        example = "Plant: 3cm/week. Week 8 = 3×8 = 24cm. Bacteria doubling: 1, 2, 4, 8, 16... after 10 doublings = 1024. Trees grow 1 ring/year — a growing add-1 pattern. The rule determines the future.",
        keyPoints = listOf("Rule = operation connecting terms", "Add rule: differences are equal", "Multiply rule: ratios between terms are equal"),
        source = "authored",
    ),
    "Patterns in Shapes — Tessellations and Tiling" to Lesson(
        explanation = "Tessellation = shapes fitting together with no gaps, no overlaps. Squares, equilateral triangles, and regular hexagons tessellate. Circles do NOT. Hexagons use minimum material for maximum space — nature's optimal solution (honeycombs).",
        example = "Honeycomb = hexagonal tessellation. Formula 1 seat padding = hexagonal foam. Floor: 4 wide × 6 long = 24 square tiles. Switching to tiles covering 2 squares each: 24÷2 = 12 rectangular tiles.",
        keyPoints = listOf("Tessellate = no gaps, no overlaps", "Square, triangle, hexagon tessellate; circle does NOT", "Hexagonal tessellation = optimal packing — maximum area, minimum material"),
        source = "authored",
    ),
    // ── End of Class 2 Math authored lessons ─────────────────────
    // ── Class 3 Math authored lessons ────────────────────────────
    "Top View, Front View, and Side View" to Lesson(
        explanation = "Every 3D object can be drawn from different angles. The TOP VIEW (bird's-eye) is what you see looking straight down. The FRONT VIEW is what you see from the front. The SIDE VIEW is from the left or right. Architects and engineers use all three together to describe a building completely.",
        example = "A cylindrical water tank: Top view = circle. Front view = rectangle. Side view = rectangle. A cube: all three views are squares.",
        keyPoints = listOf("Top view = looking straight down", "Front and side views show height", "Three views together describe any 3D shape completely"),
        source = "authored",
    ),
    "Reading Maps and Simple Plans" to Lesson(
        explanation = "A map is a top view of a place drawn to scale. It uses symbols (shown in a legend/key) to represent real features — a blue line for a river, a green patch for a forest. A scale tells you how much real distance each centimetre on the map represents.",
        example = "On a school map: rectangle = classroom, triangle = library, circle = playground. The legend explains each symbol. If scale = 1 cm : 5 m, then a 3-cm corridor = 15 m long.",
        keyPoints = listOf("Map = top view drawn to scale", "Legend explains symbols", "Scale connects map distance to real distance"),
        source = "authored",
    ),
    "Directions — North, South, East, West" to Lesson(
        explanation = "The four cardinal directions are North (N), South (S), East (E), and West (W). The sun rises in the East and sets in the West — a natural compass. On most maps, North is at the top. Intermediate directions: North-East (NE), North-West (NW), South-East (SE), South-West (SW).",
        example = "You face North. Turn right → you face East. Turn right again → South. Turn right again → West. 'Never Eat Soggy Waffles' = N, E, S, W going clockwise.",
        keyPoints = listOf("Sun rises in East, sets in West", "On maps, North is usually at the top", "Turning right from North gives East"),
        source = "authored",
    ),
    "Numbers up to 999 — Place Value" to Lesson(
        explanation = "Every 3-digit number has hundreds, tens, and ones places. In 374: 3 is in the hundreds place (value 300), 7 is in the tens place (value 70), 4 is in the ones place (value 4). 300 + 70 + 4 = 374. This is expanded form.",
        example = "526 = 500 + 20 + 6. Place values: 5 hundreds = 500, 2 tens = 20, 6 ones = 6. The digit 5 in 526 has value 500, but the digit 5 in 052 would have value 50.",
        keyPoints = listOf("3-digit number: hundreds, tens, ones", "Expanded form: 374 = 300+70+4", "Same digit, different place = different value"),
        source = "authored",
    ),
    "Comparing and Ordering 3-Digit Numbers" to Lesson(
        explanation = "Compare hundreds first. If hundreds are equal, compare tens. If tens are also equal, compare ones. The number with the larger digit in the highest place is greater. Ascending order = smallest to largest. Descending order = largest to smallest.",
        example = "Compare 456 and 465: hundreds same (4), tens: 5 vs 6 → 465 > 456. Order 302, 230, 320 ascending: 230 < 302 < 320.",
        keyPoints = listOf("Compare from left: hundreds → tens → ones", "Ascending = smallest first", "Descending = largest first"),
        source = "authored",
    ),
    "Rounding and Estimation" to Lesson(
        explanation = "Rounding makes numbers easier to work with. To round to the nearest 10: look at the ones digit. If it is 5 or more, round up; if less than 5, round down. To round to the nearest 100: look at the tens digit. Estimation uses rounded numbers to quickly approximate answers.",
        example = "467 → nearest 10: ones digit is 7 (≥5), so 470. 467 → nearest 100: tens digit is 6 (≥5), so 500. Estimate 312 + 489: 300 + 500 = 800 (actual = 801 — very close!).",
        keyPoints = listOf("Ones digit ≥5 → round up tens", "Tens digit ≥5 → round up hundreds", "Estimation gives quick approximate answers"),
        source = "authored",
    ),
    "Addition of 3-Digit Numbers" to Lesson(
        explanation = "Add ones first, then tens, then hundreds. When any column gives 10 or more, carry 1 to the next column (regrouping). This is the same principle as 2-digit addition, just one more column.",
        example = "345 + 278: Ones: 5+8=13 → write 3, carry 1. Tens: 4+7+1=12 → write 2, carry 1. Hundreds: 3+2+1=6 → write 6. Answer: 623.",
        keyPoints = listOf("Always add right to left: ones → tens → hundreds", "Sum ≥10 → write units digit, carry 1", "Carrying is regrouping — 10 ones = 1 ten"),
        source = "authored",
    ),
    "Subtraction of 3-Digit Numbers" to Lesson(
        explanation = "Subtract ones first, then tens, then hundreds. When the top digit is smaller than the bottom digit, borrow 1 from the next column (regrouping). Borrowing from the tens gives 10 extra ones; borrowing from hundreds gives 10 extra tens.",
        example = "503 − 278: Ones: 3−8, can't do. Borrow from tens, but tens is 0, so borrow from hundreds: 503 becomes 4 hundreds, 10 tens, 3 ones. Then borrow 1 ten: 4 hundreds, 9 tens, 13 ones. 13−8=5, 9−7=2, 4−2=2. Answer: 225.",
        keyPoints = listOf("Subtract right to left: ones → tens → hundreds", "Top < bottom → borrow from next column", "Borrowing through zero requires borrowing twice"),
        source = "authored",
    ),
    "Word Problems — Addition and Subtraction" to Lesson(
        explanation = "Word problems tell a story and ask you to find a missing value. Steps: (1) Read carefully. (2) Identify what is given and what is asked. (3) Choose the right operation (add if combining, subtract if taking away or comparing). (4) Calculate. (5) Check if the answer makes sense.",
        example = "Priya had ₹450, spent ₹175, received ₹230. How much now? Step 1: 450−175=275 (after spending). Step 2: 275+230=505 (after receiving). Answer: ₹505.",
        keyPoints = listOf("Keywords: 'total/altogether' → add; 'left/remaining/difference' → subtract", "Always check if answer makes sense", "Multi-step: solve one operation at a time"),
        source = "authored",
    ),
    "Measuring Length — cm, m, and km" to Lesson(
        explanation = "Length units: millimetre (mm) for tiny things, centimetre (cm) for small items, metre (m) for room-sized things, kilometre (km) for long distances. 10 mm = 1 cm. 100 cm = 1 m. 1000 m = 1 km. Always choose the unit that gives a convenient number.",
        example = "Pencil = 15 cm. Classroom = 8 m. Delhi to Mumbai = 1400 km. Height of a person = 1.6 m = 160 cm.",
        keyPoints = listOf("100 cm = 1 m; 1000 m = 1 km", "Use cm for small objects, m for rooms, km for travel", "India's longest road (NH 44) is about 4000 km"),
        source = "authored",
    ),
    "Comparing Lengths and Distances" to Lesson(
        explanation = "To compare lengths, convert them to the same unit first. Then compare the numbers. 3 m vs 250 cm: convert 3 m to 300 cm; 300 > 250, so 3 m is longer.",
        example = "Order 85 cm, 1 m, 120 cm: convert all to cm → 85, 100, 120. Ascending: 85 cm < 1 m (100 cm) < 120 cm.",
        keyPoints = listOf("Always convert to the same unit before comparing", "1 m = 100 cm, 1 km = 1000 m", "Ascending = shortest first"),
        source = "authored",
    ),
    "Estimating Length in Real Life" to Lesson(
        explanation = "Estimation means making a reasonable guess without exact measurement. Use body parts as reference: your fingernail ≈ 1 cm, hand span ≈ 18 cm, arm span ≈ your height, one step ≈ 60–70 cm. Good estimators check their guesses with actual measurement.",
        example = "Estimate your desk width: 3–4 hand spans × 18 cm ≈ 55–70 cm. Measure to check. The Konkan Railway tunnel through the Western Ghats required precise measurement — estimation wasn't enough!",
        keyPoints = listOf("1 fingernail width ≈ 1 cm", "Use familiar objects as benchmarks", "Always verify estimates by measuring"),
        source = "authored",
    ),
    "2D Shapes — Sides, Corners, and Properties" to Lesson(
        explanation = "2D shapes are flat. Key properties: number of sides and corners (vertices), whether sides are equal, and whether angles are right angles (90°). Triangle: 3 sides, 3 corners. Square: 4 equal sides, 4 right angles. Rectangle: opposite sides equal, 4 right angles. Pentagon: 5 sides. Hexagon: 6 sides.",
        example = "A door = rectangle (opposite sides equal, 4 right angles). A yield sign = triangle (3 sides). A football patch = hexagon (6 sides). A stop sign = octagon (8 sides).",
        keyPoints = listOf("Square: all 4 sides equal, all angles 90°", "Rectangle: opposite sides equal, all angles 90°", "Number of sides = number of corners for polygons"),
        source = "authored",
    ),
    "Rangoli and Tile Patterns" to Lesson(
        explanation = "Tessellation means covering a surface with shapes that fit together with no gaps and no overlaps. Regular shapes that tessellate: equilateral triangles, squares, and regular hexagons. Rangoli uses symmetry — patterns repeat by rotating or reflecting a basic unit.",
        example = "Honeycomb = hexagons tessellating. Kitchen tiles = squares tessellating. A circle does NOT tessellate — it leaves gaps. Traditional Indian Rangoli uses repeating symmetrical motifs.",
        keyPoints = listOf("Tessellate = no gaps, no overlaps", "Triangles, squares, hexagons tessellate perfectly", "Rangoli uses rotation and reflection symmetry"),
        source = "authored",
    ),
    "Making Shapes — Tangrams and Grids" to Lesson(
        explanation = "A tangram is a 7-piece puzzle from China: 5 triangles (2 large, 1 medium, 2 small), 1 square, 1 parallelogram. All 7 pieces together make a large square. On a dot grid, you can find area by counting unit squares. Area = number of unit squares covered.",
        example = "Tangram: arrange 7 pieces to make a house shape (large triangle = roof, square = door). On a 5×4 dot grid, an L-shape covering 6 unit squares has area = 6 sq units.",
        keyPoints = listOf("Tangram: 7 pieces — 5 triangles + 1 square + 1 parallelogram", "Grid area = count of unit squares covered", "Tangrams build spatial reasoning"),
        source = "authored",
    ),
    "Multi-step Word Problems" to Lesson(
        explanation = "Multi-step problems require two or more operations. Strategy: read once for overall understanding, then identify each step separately. Solve step by step, writing intermediate results clearly. Check: does each intermediate answer make sense? Does the final answer answer the actual question?",
        example = "Bag has 24 mangoes. 8 eaten, then 12 more added. Step 1: 24−8=16 (after eating). Step 2: 16+12=28 (after adding). Final answer: 28 mangoes.",
        keyPoints = listOf("Break into individual steps", "Write intermediate answers clearly", "Check: does final answer match what was asked?"),
        source = "authored",
    ),
    "Mental Maths Strategies" to Lesson(
        explanation = "Mental maths uses number properties to calculate without writing. Key strategies: (1) Near-100: 99+47 = 100+47−1=146. (2) Doubles: 36×2=72. (3) Split method: 47+28 = 47+20+8=75. (4) Compensation: 68+29 = 68+30−1=97.",
        example = "99+47: add 100 then subtract 1 = 146. 25×4: think 25+25+25+25 = 100. 198+46: 200+46−2 = 244. India's cricket team scores: 48 runs in 5 overs = 48×5 → 50×5−2×5 = 250−10 = 240 runs.",
        keyPoints = listOf("Near-round-number: add/subtract small adjustment", "Doubles strategy for ×2", "Split large numbers into easy parts"),
        source = "authored",
    ),
    "Number Stories and Puzzles" to Lesson(
        explanation = "Number puzzles test reasoning alongside arithmetic. Magic squares: every row, column, and diagonal sums to the same 'magic number'. The 3×3 magic square uses digits 1–9, magic sum = 15. Riddles with hidden numbers require setting up a simple equation from the clues.",
        example = "Riddle: 'I am a 3-digit number. My tens digit is 3 more than my ones digit. My hundreds digit is 1. My ones digit is 4. What am I?' → ones=4, tens=4+3=7, hundreds=1 → 174.",
        keyPoints = listOf("Magic square: all rows, columns, diagonals sum equally", "3×3 magic square uses 1–9, sum=15", "Riddles: translate words into number relationships"),
        source = "authored",
    ),
    "Reading the Clock — Minutes and Hours" to Lesson(
        explanation = "The clock has two hands. The short hand (hour hand) shows hours. The long hand (minute hand) shows minutes — each number on the clock = 5 minutes; full circle = 60 minutes = 1 hour. Read time as HH:MM. 3:45 = 3 hours 45 minutes = 'quarter to 4'.",
        example = "Minute hand on 6 = 30 minutes (half past). Minute hand on 9 = 45 minutes (quarter to). 2:30 = half past two. 4:45 = quarter to five.",
        keyPoints = listOf("Each number on clock face = 5 minutes", "Short hand = hours, long hand = minutes", "30 min = half past; 45 min = quarter to"),
        source = "authored",
    ),
    "Calendar — Days, Weeks, Months" to Lesson(
        explanation = "1 week = 7 days. 1 year = 12 months = 52 weeks + 1 day = 365 days (366 in a leap year). Leap years occur every 4 years — February gets 29 days. Memory aid for month lengths: knuckle method — raised knuckle = 31 days, valley = 30 (or 28/29 for February).",
        example = "2024 is a leap year (divisible by 4). February 2024 = 29 days. Diwali falls in October or November — the exact date changes each year based on the Hindu lunar calendar.",
        keyPoints = listOf("1 year = 365 days; leap year = 366 days", "Leap year: February has 29 days (divisible by 4)", "12 months; months with 31 days: Jan, Mar, May, Jul, Aug, Oct, Dec"),
        source = "authored",
    ),
    "Elapsed Time — How Long Has Passed?" to Lesson(
        explanation = "Elapsed time = end time − start time. Method: count forward from start to end. First count hours, then minutes. Or convert both to minutes from midnight and subtract. Always check AM/PM carefully.",
        example = "School: 8:00 AM to 2:30 PM. Count: 8:00→2:00 PM = 6 hours. 2:00→2:30 = 30 min. Total = 6 h 30 min. Train departs 7:30, arrives 11:15: 7:30→11:30 = 4 h, minus 15 min = 3 h 45 min.",
        keyPoints = listOf("Elapsed time = end − start; count forward", "Count hours first, then remaining minutes", "Watch for AM/PM crossover — add 12 hours after noon"),
        source = "authored",
    ),
    "Measuring Weight — kg and g" to Lesson(
        explanation = "Weight units: gram (g) for light items, kilogram (kg) for heavier items. 1 kg = 1000 g. A balance scale compares two weights — it tips toward the heavier side and is level when both sides are equal. Digital scales show weight directly in kg and g.",
        example = "Feather ≈ 1 g. Apple ≈ 150 g. Bag of rice = 5 kg = 5000 g. Your body weight ≈ 25–40 kg for a Class 3 student. Olympic gold medal = 500 g of mostly silver!",
        keyPoints = listOf("1 kg = 1000 g", "Balance is level when both sides weigh the same", "Use g for light objects, kg for heavy ones"),
        source = "authored",
    ),
    "Comparing Weights Using a Balance" to Lesson(
        explanation = "On a balance scale, the heavier side tips down. To find an unknown weight: place the object on one side, add known weights to the other until the scale balances. The total of known weights = weight of the object. To compare: the heavier pan sinks.",
        example = "Mango on left pan. Add 100 g, 50 g, 20 g to right pan. Scale balances at 170 g total → mango weighs 170 g. Compare 1500 g vs 1 kg 400 g: 1400 g < 1500 g → 1500 g pan tips down.",
        keyPoints = listOf("Heavier side of balance tips down", "Add known weights until balanced = object's weight", "Convert to same unit before comparing"),
        source = "authored",
    ),
    "Estimating and Measuring in Daily Life" to Lesson(
        explanation = "Good estimation means choosing the right unit and using familiar references. 1 egg ≈ 60 g. 1 litre of water ≈ 1 kg. A Class 3 student's school bag ≈ 2–3 kg. Estimation helps in shopping ('Is this 1 kg of tomatoes?') and cooking ('About 200 g of flour').",
        example = "Weighing vegetables in a market: tomatoes 500 g, potatoes 1 kg 200 g, onions 750 g. Total = 500 + 1200 + 750 = 2450 g = 2 kg 450 g.",
        keyPoints = listOf("1 litre water ≈ 1 kg", "Always check estimate by measuring", "Market weighing: combine kg and g by converting to g first"),
        source = "authored",
    ),
    "Multiplication as Repeated Addition — 3-digit context" to Lesson(
        explanation = "Multiplication of larger numbers uses the same idea: 6 × 124 means 124 added 6 times. We calculate using expanded form: 6×100 + 6×20 + 6×4 = 600+120+24 = 744. This is the distributive property — multiply each part separately then add.",
        example = "A school has 8 classrooms, each with 35 desks: 8×35 = 8×30 + 8×5 = 240+40 = 280 desks. IPL match: 48 000 fans per game × 5 games = 48 000 × 5 = 240 000 fans total.",
        keyPoints = listOf("Distributive property: a×(b+c) = a×b + a×c", "Multiply hundreds, tens, ones separately then add", "Order doesn't matter: 6×8 = 8×6 (commutative)"),
        source = "authored",
    ),
    "Division — Equal Sharing and Grouping" to Lesson(
        explanation = "Division has two meanings: (1) Equal sharing — 24 sweets among 6 children = 4 each (24÷6=4). (2) Equal grouping — 24 sweets put into groups of 6 = 4 groups (24÷6=4). Both give the same calculation. Remainder = what's left over when equal division isn't possible.",
        example = "24÷6=4 (sharing). 36 students in rows of 9: 36÷9=4 rows. 25 books, 4 per shelf: 25÷4 = 6 shelves remainder 1 (one shelf has only 1 book).",
        keyPoints = listOf("Division: sharing OR grouping — same calculation", "Dividend ÷ divisor = quotient remainder r", "Check: quotient × divisor + remainder = dividend"),
        source = "authored",
    ),
    "Multiplication and Division Relationship" to Lesson(
        explanation = "Multiplication and division are inverse operations — they undo each other. If 7×8=56, then 56÷7=8 and 56÷8=7. This family of 4 related facts is called a fact family. Knowing your multiplication tables makes division fast.",
        example = "Fact family for 3, 9, 27: 3×9=27; 9×3=27; 27÷3=9; 27÷9=3. All four facts use the same three numbers.",
        keyPoints = listOf("Multiplication and division are inverse operations", "Fact family: a×b=c gives c÷a=b and c÷b=a", "Strong times tables → fast division"),
        source = "authored",
    ),
    "Number Patterns — Even, Odd, Multiples" to Lesson(
        explanation = "Even numbers end in 0,2,4,6,8 — they can be divided into 2 equal groups. Odd numbers end in 1,3,5,7,9. Multiples of a number are its times-table results. Multiples of 5: 5,10,15,20,25,30... Multiples of 10: 10,20,30... (all end in 0).",
        example = "Even: 2, 4, 84, 100. Odd: 3, 17, 99. Multiples of 3: 3,6,9,12... The 10th multiple of 4 = 40. Pattern: 3,6,9,12 — add 3 each time.",
        keyPoints = listOf("Even: ends in 0,2,4,6,8; Odd: ends in 1,3,5,7,9", "Multiples = skip counting results", "Every even number is a multiple of 2"),
        source = "authored",
    ),
    "Shape Patterns and Symmetry" to Lesson(
        explanation = "A line of symmetry divides a shape into two mirror-image halves. Square: 4 lines of symmetry. Rectangle: 2 lines. Equilateral triangle: 3 lines. Circle: infinite lines. In a repeating pattern, find the repeating unit (the 'core') — then extending the pattern means repeating that core.",
        example = "△○△○△○ — core is △○, repeat it. A butterfly has 1 line of symmetry. An Indian mandala has 8 or 16 lines of symmetry. The Taj Mahal is perfectly symmetrical across its central axis.",
        keyPoints = listOf("Line of symmetry: fold → two matching halves", "Square: 4 lines; rectangle: 2 lines; circle: infinite", "Pattern core: the smallest unit that repeats"),
        source = "authored",
    ),
    "Magic Squares and Number Puzzles" to Lesson(
        explanation = "A magic square has equal sums in every row, column, and diagonal. The 3×3 magic square uses numbers 1–9, magic sum = 15. Centre = 5. Building one: place 5 in centre, then arrange remaining numbers so each line sums to 15.",
        example = "Classic 3×3 magic square:\n2 7 6\n9 5 1\n4 3 8\nEach row, column, diagonal = 15. The Lo Shu magic square from ancient China uses the same arrangement — over 4000 years old!",
        keyPoints = listOf("Magic sum for 1–9 square = 15", "Centre must be 5", "Every row, column, and both diagonals sum to magic number"),
        source = "authored",
    ),
    "Measuring Capacity — L and mL" to Lesson(
        explanation = "Capacity is the amount a container can hold. Units: millilitre (mL) for small amounts, litre (L) for larger amounts. 1 L = 1000 mL. A teaspoon ≈ 5 mL. A cup ≈ 250 mL. A water bottle ≈ 500 mL to 1 L. An overhead water tank ≈ 500–1000 L.",
        example = "500 mL bottle × 4 = 2 L. Indian household uses about 135 L of water per person per day. ORS packet: dissolve in 1 L of water = 1000 mL.",
        keyPoints = listOf("1 L = 1000 mL", "Small volumes: mL (teaspoon, cup); large: L (bucket, tank)", "Capacity ≠ volume of liquid inside; it's the maximum the container holds"),
        source = "authored",
    ),
    "Comparing and Converting Volumes" to Lesson(
        explanation = "To compare volumes, convert to the same unit. To convert L to mL, multiply by 1000. To convert mL to L, divide by 1000. 2 L 500 mL = 2000+500 = 2500 mL. 3750 mL = 3 L 750 mL.",
        example = "Compare 1 L 200 mL vs 1500 mL: 1200 mL vs 1500 mL → 1500 mL is more. Cooking recipe: needs 2 L 750 mL = 2750 mL.",
        keyPoints = listOf("L → mL: multiply by 1000", "mL → L: divide by 1000 (quotient=L, remainder=mL)", "Always convert to same unit before comparing"),
        source = "authored",
    ),
    "Practical Problems with Liquids" to Lesson(
        explanation = "Practical liquid problems involve adding, subtracting, and sometimes multiplying volumes. Convert all values to mL, calculate, then convert back if needed. Common contexts: filling tanks, mixing drinks, medical dosages, rain gauges.",
        example = "Tank holds 10 L (10 000 mL). Already has 3 L 500 mL (3500 mL). Space left = 10 000 − 3500 = 6500 mL = 6 L 500 mL. Chennai water crisis 2019 — city tracked rainfall in mm and storage in million litres every day.",
        keyPoints = listOf("Convert all to mL, calculate, convert back", "Full − used = remaining; used + remaining = full", "Real context: water management, cooking, medicine"),
        source = "authored",
    ),
    "Introduction to Fractions — Halves and Quarters" to Lesson(
        explanation = "A fraction represents a part of a whole. The denominator (bottom) = number of equal parts the whole is divided into. The numerator (top) = number of parts we have. 1/2 = one half, 1/4 = one quarter, 3/4 = three quarters. The whole must be divided into EQUAL parts.",
        example = "Pizza cut into 4 equal slices: each slice = 1/4. You eat 3 slices = 3/4. 3/4 of ₹100 = ₹75. 1/2 of Class 3 students = 15 if total is 30.",
        keyPoints = listOf("Fraction = parts we have / total equal parts", "Denominator = total equal parts; numerator = parts taken", "The whole must be divided into EQUAL parts"),
        source = "authored",
    ),
    "Equal Sharing — Division as Fractions" to Lesson(
        explanation = "When you divide equally, the result is often a fraction. 3 rotis shared among 5 children = 3÷5 = 3/5 roti each. 1 orange shared among 4 people = 1/4 each. Division and fractions are connected: a÷b = a/b.",
        example = "1 litre of lemonade shared equally among 4 glasses = 1/4 litre = 250 mL each. 5 km route divided into 10 equal stages = 1/2 km = 500 m per stage.",
        keyPoints = listOf("a ÷ b = a/b (division gives a fraction)", "Sharing equally → each gets 1/n of the whole", "1 roti among 3 → 1/3 each"),
        source = "authored",
    ),
    "Fractions on a Number Line" to Lesson(
        explanation = "A number line from 0 to 1 can be divided into equal parts to show fractions. Divide 0–1 into 4 equal parts: marks at 1/4, 2/4 (=1/2), 3/4, 4/4 (=1). Fractions closer to 1 are larger. Fractions with larger denominators (same numerator) are smaller: 1/4 < 1/3 < 1/2.",
        example = "Number line 0 to 1, divided into 8 parts: marks at 1/8, 2/8, 3/8, 4/8(=1/2), 5/8, 6/8, 7/8, 1. 3/4 is between 1/2 and 1.",
        keyPoints = listOf("Larger denominator (same numerator) = smaller fraction", "1/2 is exactly halfway between 0 and 1", "Number line shows relative size of fractions"),
        source = "authored",
    ),
    "Tally Marks and Frequency Tables" to Lesson(
        explanation = "Tally marks count items in groups of 5: four vertical lines (||||) then a diagonal (||||). Groups of 5 are easy to count. A frequency table has two columns: category and frequency (how many times it occurs). It organises raw data neatly.",
        example = "Favourite sport survey — Cricket: |||| |||| = 10; Football: |||| | = 6; Badminton: |||| = 5. Frequency table: Sport | Tally | Frequency. Total = 10+6+5 = 21 students.",
        keyPoints = listOf("Tally: 4 lines + diagonal = 5; easy to count in 5s", "Frequency = number of times each item appears", "Total all frequencies = number of data points"),
        source = "authored",
    ),
    "Pictographs — Drawing and Reading" to Lesson(
        explanation = "A pictograph uses symbols/pictures to represent data. Each symbol represents a fixed number (given in the key). Half a symbol = half the value. To read: count symbols × value per symbol. To draw: divide actual number by value per symbol to find how many symbols to draw.",
        example = "Key: ☺ = 5 students. Monday row has 3 ☺ = 15 students. Tuesday has 2 ☺ = 10 students. Difference = 5 students. If 12 students chose mango and each ☺ = 4, draw 3 ☺.",
        keyPoints = listOf("Key tells value of each symbol", "Half symbol = half value", "Count symbols × key value = actual number"),
        source = "authored",
    ),
    "Bar Graphs — Making and Interpreting" to Lesson(
        explanation = "A bar graph uses rectangular bars. The height of each bar = value of that category. To read: read the height on the scale axis. To compare: taller bar = more. To find total: add all bar heights. Bar graphs work better than pictographs when numbers are not neat multiples.",
        example = "Bar graph of favourite sports: Cricket bar height = 12, Football = 8, Badminton = 10. Most popular: Cricket (tallest bar). Total students = 12+8+10 = 30.",
        keyPoints = listOf("Bar height = value of that category", "Tallest bar = most popular/frequent", "Easy to compare categories visually"),
        source = "authored",
    ),
    "Indian Currency — Notes and Coins" to Lesson(
        explanation = "India's currency is the Rupee (₹). 1 Rupee = 100 Paise. Coins: 50p, ₹1, ₹2, ₹5, ₹10, ₹20. Notes: ₹10, ₹20, ₹50, ₹100, ₹200, ₹500, ₹2000. The ₹ symbol was designed by D. Udaya Kumar in 2010. Gandhi's portrait is on all Indian currency notes.",
        example = "2 coins of ₹5 + 3 coins of ₹2 = ₹10 + ₹6 = ₹16. ₹100 note = 100 coins of ₹1. ₹200 note was introduced in 2017 to fill the gap between ₹100 and ₹500.",
        keyPoints = listOf("100 paise = ₹1", "Denominations: ₹1 to ₹2000", "₹ symbol: India, 2010 — designed by D. Udaya Kumar"),
        source = "authored",
    ),
    "Adding and Subtracting Money" to Lesson(
        explanation = "Adding and subtracting money is the same as adding/subtracting numbers. Keep paise and rupees separate (like decimals). ₹85 + ₹25 = ₹110. ₹50 − ₹37 = ₹13 (change). Shopping: add all items = total cost; total paid − total cost = change received.",
        example = "Book ₹85 + pen ₹25 = ₹110. Pay ₹200, get ₹90 change. Asha: ₹200 − ₹65 (vegetables) − ₹85 (fruits) = ₹200 − ₹150 = ₹50 left.",
        keyPoints = listOf("Change = amount paid − cost", "Total cost = sum of all items", "Work in rupees; convert paise if needed"),
        source = "authored",
    ),
    "Shopping Problems — Change and Budget" to Lesson(
        explanation = "A budget is a plan for spending money. Before buying: add up costs and check if it's within your budget. Compare value: which gives more for less money? Unit price = total price ÷ quantity. Lower unit price = better value.",
        example = "500 g sugar ₹20 → ₹40 per kg. 1 kg sugar ₹38 → ₹38 per kg. The 1 kg pack is better value. Raju's budget ₹100: notebook ₹35 + eraser ₹10 + pencil ₹8 = ₹53. He has ₹47 left — within budget.",
        keyPoints = listOf("Budget = spending plan — stay within it", "Unit price = cost per unit; lower is better value", "Change = amount given − total cost"),
        source = "authored",
    ),
    // ── End of Class 3 Math authored lessons ─────────────────────
    // ── Class 3 English authored lessons ─────────────────────────
    "Greetings and Introductions — Polite Language" to Lesson(
        explanation = "Polite language makes communication pleasant and respectful. Greetings change with the time of day: Good morning (until noon), Good afternoon (noon–6 PM), Good evening (after 6 PM), Good night (when leaving or sleeping). Introductions use 'This is…', 'My name is…', 'Nice to meet you.' Requests use 'Could I…?', 'May I…?', 'Please.'",
        example = "Morning at school: 'Good morning, sir!' 'Good morning, Riya. How are you?' 'I'm fine, thank you.' Meeting a new classmate: 'Hi, I'm Arjun. Nice to meet you.' 'Nice to meet you too. I'm Priya.'",
        keyPoints = listOf("Greeting depends on time of day", "Please / Thank you / Excuse me = polite basics", "Introductions: My name is… / Nice to meet you"),
        source = "authored",
    ),
    "Nouns — Common and Proper" to Lesson(
        explanation = "Nouns name people, places, things, and ideas. Common nouns are general names (city, river, dog). Proper nouns name specific people, places, or things and always start with a capital letter (Mumbai, Ganga, Riya). If you can put 'the' before it and it still makes sense as a general thing — it's common. If it names one specific thing — it's proper.",
        example = "Common: teacher, school, festival, mountain. Proper: Ms Sharma, Kendriya Vidyalaya, Diwali, Himalayas. Trick: proper nouns are like name tags — they identify exactly which one.",
        keyPoints = listOf("Common nouns = general names (no capital)", "Proper nouns = specific names (always capitalised)", "Proper nouns: people, places, days, months, festivals"),
        source = "authored",
    ),
    "Sentences — Statement and Question" to Lesson(
        explanation = "A statement (declarative sentence) gives information and ends with a full stop (.). A question (interrogative sentence) asks for information and ends with a question mark (?). Questions often begin with question words: Who, What, Where, When, Why, How — or with helping verbs (Is, Are, Do, Did, Can).",
        example = "Statement: 'The Ganga flows into the Bay of Bengal.' Question: 'Which ocean does the Ganga flow into?' Statement: 'Dogs are loyal animals.' Question: 'Are dogs loyal animals?'",
        keyPoints = listOf("Statement = gives info, ends with .", "Question = asks for info, ends with ?", "Questions often start with Wh- words or helping verbs"),
        source = "authored",
    ),
    "Adjectives — Describing Nouns" to Lesson(
        explanation = "Adjectives describe nouns — they answer the questions: What kind? How many? Which one? Adjectives make writing more specific and vivid. They usually come before the noun ('the tall tree') or after a linking verb ('the tree is tall'). Multiple adjectives are separated by commas.",
        example = "'The small, furry kitten slept on the soft blanket.' — small (size), furry (texture) describe kitten; soft (texture) describes blanket. India's national bird is the beautiful, large, colourful peacock.",
        keyPoints = listOf("Adjectives answer: What kind? How many? Which?", "Can come before noun OR after linking verb (is/was/seems)", "Multiple adjectives use commas: tall, dark, handsome"),
        source = "authored",
    ),
    "Simple Present Tense — Habitual Actions" to Lesson(
        explanation = "Simple present tense is used for: (1) habits and routines — 'She walks to school every day.' (2) general truths — 'Water boils at 100°C.' (3) facts — 'India has 28 states.' For he/she/it: add –s or –es to the verb (she runs, he watches). Signal words: every day, always, usually, often, sometimes, never.",
        example = "Habit: 'Raju plays cricket every evening.' General truth: 'The sun rises in the East.' Fact: 'Elephants eat plants.' He/she/it rule: 'She reads. He watches. It runs.' vs 'They read. We watch. I run.'",
        keyPoints = listOf("Simple present: habits, routines, facts, general truths", "He/she/it → add –s or –es", "Signal words: every day, always, usually, often"),
        source = "authored",
    ),
    "Creative Writing — Describing a Place" to Lesson(
        explanation = "Great place descriptions make readers feel they are there. Use all five senses: sight (colours, shapes), sound (noises, music), smell (scents, odours), touch (textures, temperature), taste (if food is present). Use specific adjectives and strong verbs. Organise: start with overall impression, then zoom in on details.",
        example = "Weak: 'The garden is nice.' Strong: 'Rows of scarlet roses and golden marigolds filled the garden with sweet fragrance. Bees hummed softly as a gentle breeze rustled the leaves. In the corner, a mango tree offered cool shade.' — 3 senses, 4 adjectives, vivid verbs.",
        keyPoints = listOf("Use all 5 senses — don't just describe what you see", "Specific adjectives > vague ones (scarlet > nice, fragrant > good)", "Strong verbs bring a place to life (rustled, hummed, swayed)"),
        source = "authored",
    ),
    "Verbs — Regular and Irregular Past Tense" to Lesson(
        explanation = "Regular verbs form past tense by adding –ed (walk→walked, jump→jumped, play→played). Irregular verbs change their form unpredictably — they must be memorised (go→went, eat→ate, come→came, see→saw, run→ran, write→wrote, take→took, give→gave).",
        example = "Regular: 'She helped her mother.' 'They walked to the market.' Irregular: 'He went to school.' 'She ate a mango.' 'We saw the sunset.' Mnemonic: Group irregular verbs by sound patterns — sing/sang/sung, ring/rang/rung, drink/drank/drunk.",
        keyPoints = listOf("Regular past tense: + –ed (walked, played)", "Irregular verbs must be memorised (go→went, see→saw)", "Common irregular verbs: go, come, eat, run, write, take, give, see"),
        source = "authored",
    ),
    "Compassion — Understanding the Theme" to Lesson(
        explanation = "A story's theme is its central message or lesson — bigger than the plot. The theme of Nina and the Baby Sparrows is compassion (caring for others in need) and responsibility. To find the theme: ask 'What lesson does the main character learn?' or 'What does the author want us to think about?' Themes are universal — they apply to real life, not just the story.",
        example = "Story: Nina sees baby sparrows in the rain and shelters them. Theme: Show kindness to all living beings. Universal application: We should care for animals and people who cannot protect themselves. APJ Abdul Kalam's life story has a theme of perseverance and service to the nation.",
        keyPoints = listOf("Theme = central message/lesson, not a plot summary", "Ask: what does the character learn? What is the author's message?", "Themes are universal: love, compassion, courage, honesty"),
        source = "authored",
    ),
    "Letter Writing — Friendly Letter Format" to Lesson(
        explanation = "A friendly letter has 5 parts: (1) Date and address (top right). (2) Greeting: 'Dear [Name],' (3) Body: the main message, usually 2–3 paragraphs. (4) Closing: 'Your friend,' / 'With love,' (5) Signature: your name. Indent each paragraph or leave a blank line between them. Friendly letters are informal — use conversational language.",
        example = "12 March 2025 / Dear Priya, / I hope you are well. I am writing to tell you about our school trip to the science museum last week… / We saw a model of the solar system and learned about India's ISRO missions. / I hope to see you soon! / Your friend, / Riya",
        keyPoints = listOf("5 parts: date+address, greeting, body, closing, signature", "Friendly letter = informal, conversational tone", "Closing options: Your friend, With love, Yours truly"),
        source = "authored",
    ),
    "Pronouns — Personal and Possessive" to Lesson(
        explanation = "Personal pronouns replace nouns to avoid repetition. Subject pronouns: I, you, he, she, it, we, they (used as subject of verb). Object pronouns: me, you, him, her, it, us, them (used as object). Possessive pronouns show ownership: mine, yours, his, hers, its, ours, theirs (stand alone). Possessive adjectives: my, your, his, her, its, our, their (come before a noun).",
        example = "'Arjun lost his bag.' (his = possessive adjective). 'That bag is his.' (his = possessive pronoun). 'Give the book to her.' (her = object pronoun). 'She gave me the book.' (she = subject, me = object).",
        keyPoints = listOf("Subject: I/you/he/she/it/we/they", "Object: me/you/him/her/it/us/them", "Possessive pronouns (mine/his/hers) stand alone; possessive adjectives (my/his/her) go before nouns"),
        source = "authored",
    ),
    "Conjunctions — and, but, so, because" to Lesson(
        explanation = "Conjunctions join words, phrases, or clauses. Four key ones: AND (adds information — 'She sang and danced'), BUT (shows contrast — 'tired but happy'), SO (shows result — 'It rained so we stayed home'), BECAUSE (gives a reason — 'She stayed home because she was sick'). Together they form the acronym FANBOYS (For, And, Nor, But, Or, Yet, So).",
        example = "'I was hungry AND thirsty.' 'He studied hard BUT failed.' 'She was sick SO she rested.' 'They won BECAUSE they practised daily.' Indian context: 'India has many languages BUT Hindi and English are used nationwide.'",
        keyPoints = listOf("AND = adds; BUT = contrasts; SO = result; BECAUSE = reason", "Conjunctions join two clauses into one sentence", "Comma before conjunction when joining two complete sentences"),
        source = "authored",
    ),
    "Comprehension — Inference and Prediction" to Lesson(
        explanation = "Inference = using clues in the text plus your own knowledge to understand something not directly stated — 'reading between the lines'. Prediction = using what you know so far to make a logical guess about what will happen next. Both require careful reading and active thinking. Evidence from the text should support every inference.",
        example = "Text: 'The little fish trembled as the big fish's shadow fell over it.' Inference: The little fish is afraid (trembling = fear). Prediction: The little fish might swim away or hide. We don't know for sure — but the clues point that way.",
        keyPoints = listOf("Inference: use text clues + background knowledge to find unstated meaning", "Prediction: logical guess about what comes next, based on evidence", "Always cite evidence: 'I think X because the text says Y'"),
        source = "authored",
    ),
    "Articles — a, an, the (Review and Extension)" to Lesson(
        explanation = "Articles: A and AN are indefinite (any one of a group). THE is definite (a specific one). Use AN before vowel SOUNDS (an apple, an hour — silent h, an honest man). Use A before consonant sounds (a university — 'yoo' sound, a European). THE: for unique things (the Sun), specific things both speaker and listener know about, superlatives (the best).",
        example = "'I saw a dog' (any dog). 'I saw the dog that bit you' (that specific dog). 'An apple a day keeps the doctor away.' 'The Ganges is the holiest river in India.' 'She is an honest person.' (h is silent → vowel sound).",
        keyPoints = listOf("A/AN = indefinite (any one); THE = definite (specific one)", "AN before vowel sounds (including silent h: an hour)", "A before consonant sounds (even if vowel letter: a university = 'yoo')"),
        source = "authored",
    ),
    "Prepositions — Place and Time" to Lesson(
        explanation = "Prepositions of PLACE: in (inside), on (on top), under (below), beside (next to), between (in the middle of two), behind, in front of, above, below, near. Prepositions of TIME: at (specific times — at 3 PM), on (days/dates — on Monday, on 15 August), in (months/years/longer periods — in March, in 2025), since (from a point in time), for (duration).",
        example = "Place: 'The book is on the table.' 'The cat is under the chair.' 'Delhi is between Haryana and Uttar Pradesh.' Time: 'Independence Day is on 15 August.' 'School starts at 8 AM.' 'We have summer holidays in May.'",
        keyPoints = listOf("AT = specific times (at 5 o'clock, at midnight)", "ON = days and dates (on Sunday, on 26 January)", "IN = months, years, seasons, longer periods (in April, in 2024)"),
        source = "authored",
    ),
    "Sequencing — Retelling a Story in Order" to Lesson(
        explanation = "Sequencing words help order events: First, Next, Then, After that, Finally, At the end. When retelling, include: who, what happened (in order), how it ended. A story has: beginning (characters and setting introduced), middle (problem/events), end (resolution). Retelling in order shows comprehension of cause and effect.",
        example = "The Enormous Turnip: First, the farmer planted a turnip. Then it grew enormous. Next, he tried to pull it out but couldn't. After that, his wife, then granddaughter, then dog, cat, mouse all helped. Finally, they all pulled together and out it came!",
        keyPoints = listOf("Sequence words: First, Then, Next, After that, Finally", "Story structure: beginning (setup) → middle (problem) → end (solution)", "Retelling shows understanding of cause and effect"),
        source = "authored",
    ),
    "Subject-Verb Agreement" to Lesson(
        explanation = "The verb must agree in number with its subject. Singular subject → singular verb (she runs, he plays). Plural subject → plural verb (they run, we play). Tricky cases: collective nouns (team, class, family) are usually singular in Indian English. Each/every/either/neither are singular. 'Neither…nor' and 'either…or' — verb agrees with the nearer subject.",
        example = "'The team IS ready.' (team = singular in meaning). 'Each student HAS a book.' 'Neither the teacher nor the students WERE ready.' (students = nearer, plural → were). 'The news IS surprising.' (news looks plural but is singular).",
        keyPoints = listOf("Singular subject → singular verb (–s); plural subject → plural verb (no –s)", "Each/every/either/neither → singular verb", "Neither…nor / either…or → verb agrees with nearer subject"),
        source = "authored",
    ),
    "Adverbs — How, When, Where" to Lesson(
        explanation = "Adverbs modify verbs, adjectives, or other adverbs. Types: MANNER (how) — quickly, softly, beautifully (often –ly). TIME (when) — yesterday, now, soon, always, already. PLACE (where) — here, there, outside, everywhere. FREQUENCY (how often) — always, never, often, sometimes. Adverbs can move in a sentence but usually go after the verb or at the start/end of the sentence.",
        example = "'She sang BEAUTIFULLY.' (how) 'He arrived YESTERDAY.' (when) 'The children played OUTSIDE.' (where) 'She ALWAYS wakes up early.' (how often). Indian context: 'ISRO successfully launched the satellite.' (successfully = adverb of manner).",
        keyPoints = listOf("Adverbs of manner: –ly words (quickly, gently)", "Adverbs of time: yesterday, now, soon, already", "Adverbs of place: here, there, outside, everywhere"),
        source = "authored",
    ),
    "Information Writing — Facts About an Animal" to Lesson(
        explanation = "Information writing (non-fiction) presents facts clearly and logically. Structure: (1) Topic sentence introducing the animal. (2) Physical description — size, colour, features. (3) Habitat — where it lives. (4) Diet — what it eats. (5) Interesting facts. Use precise vocabulary, third person (it/they), and present tense for facts. No opinions or invented details.",
        example = "The camel is called 'the ship of the desert'. It can grow up to 2 metres tall. Camels live in hot deserts across Africa and Asia. They eat dry grass, grains, and shrubs. A camel can survive without water for up to two weeks — it stores fat (not water) in its hump.",
        keyPoints = listOf("Information text: facts only, no opinions or fiction", "Structure: what is it → where → what it eats → interesting facts", "Use present tense for facts; third person (it/they)"),
        source = "authored",
    ),
    "Present Continuous vs Simple Present" to Lesson(
        explanation = "Simple present: habits, routines, facts (she reads every day). Present continuous: action happening RIGHT NOW (she is reading now). Form of present continuous: am/is/are + verb–ing. Stative verbs (know, like, love, believe, want, own) do NOT use continuous — 'I know' not 'I am knowing'. Signal words: now, at the moment, currently (continuous); every day, always, usually (simple present).",
        example = "'She reads every day.' (habit — simple present). 'She is reading right now.' (happening now — continuous). 'I know the answer.' NOT 'I am knowing.' Classroom context: 'The teacher writes on the board.' (routine) vs 'The teacher is writing on the board.' (this moment).",
        keyPoints = listOf("Simple present: habits/facts — she reads every day", "Present continuous: right now — she is reading now", "Stative verbs (know, like, want, own) don't use –ing form"),
        source = "authored",
    ),
    "Rhyming Words and Poetic Language" to Lesson(
        explanation = "Rhyme: words that share the same end sound (cat/hat, blue/flew, night/bright). Rhythm: the musical beat — pattern of stressed and unstressed syllables. Alliteration: repetition of the same initial consonant sound ('Peter Piper picked'). Simile: comparison using 'like' or 'as' ('as brave as a lion'). These devices make poetry musical and memorable.",
        example = "'Puppy and I' by A.A. Milne uses rhyme and rhythm. Indian folk songs (lullabies, folk rhymes) use all these devices. 'The Pied Piper of Hamelin' by Robert Browning is famous for its galloping rhythm. Alliteration in Hindi: 'काली कोयल, कूक तेरी'.",
        keyPoints = listOf("Rhyme: same end sound (cat/hat, blue/flew)", "Alliteration: same starting consonant sound ('Sally sells seashells')", "Rhythm: the beat/pulse of the poem"),
        source = "authored",
    ),
    "Dialogue Writing — Conversations" to Lesson(
        explanation = "Written dialogue: (1) Put spoken words inside quotation marks. (2) Each new speaker starts a new line/paragraph. (3) Dialogue tag (said, asked, shouted) sits outside the quotes. (4) Comma inside quotes before the tag if the sentence continues: \"Come in,\" she said. (5) Capital letter at start of speech. Vary dialogue tags to show emotion: whispered, exclaimed, demanded.",
        example = "\"Have you finished your homework?\" asked Mother. / \"Almost,\" replied Raju. / \"You said that an hour ago,\" she sighed. / \"I promise, just five more minutes!\" he exclaimed.",
        keyPoints = listOf("Speech goes inside quotation marks", "New speaker = new line", "Comma inside quotes before the tag; full stop inside if sentence ends"),
        source = "authored",
    ),
    "Future Tense — will and going to" to Lesson(
        explanation = "Two main ways to express future: WILL + verb (for predictions, promises, spontaneous decisions — 'It will rain tomorrow.' 'I'll help you.'). GOING TO + verb (for plans already decided or things you can see are about to happen — 'I'm going to visit grandma this Sunday.' 'Look at those clouds — it's going to rain!'). Both are correct — context determines which is more natural.",
        example = "Prediction: 'India will win the match.' Plan: 'We are going to visit the Taj Mahal next week.' Spontaneous: Phone rings → 'I'll answer it.' About to happen: Ball rolling toward vase → 'It's going to fall!'",
        keyPoints = listOf("WILL: predictions, promises, spontaneous decisions", "GOING TO: plans already decided, things about to happen", "Both can express future — context decides which is better"),
        source = "authored",
    ),
    "Punctuation — Comma, Apostrophe, Quotation Marks" to Lesson(
        explanation = "Comma: separates items in a list ('apples, mangoes, and bananas'), joins clauses with a conjunction, comes after introductory words. Apostrophe: shows possession (Riya's book = book of Riya; children's toys) OR shows a contraction (don't = do not; it's = it is). Quotation marks: enclose exact spoken words and titles of short works.",
        example = "List: 'She packed books, clothes, and snacks.' Possession: 'The teacher's pen.' Contraction: 'I can't come today.' (can't = cannot). Quotation: 'The teacher said, \"Open page 42.\"' Tricky: it's = it is; its = possessive (the dog wagged its tail).",
        keyPoints = listOf("Comma: list separator, clause connector, after introductory words", "Apostrophe: possession (Priya's) or contraction (don't)", "it's = it is; its = belonging to it"),
        source = "authored",
    ),
    "Reading Non-fiction — Letters and Messages" to Lesson(
        explanation = "Non-fiction text like letters, emails, notices, and messages have specific formats and purposes. Reading non-fiction requires: identifying the purpose (inform, request, invite, complain), the audience (formal/informal), and the key information. A formal letter has a formal tone and complete format. An informal/friendly letter is conversational. Postcards and messages are brief — every word counts.",
        example = "India Post delivers over 7 billion pieces of mail a year. The postcard was invented in 1869 — India adopted it in 1879. A postcard from a trip: 'Dear Grandma, We arrived safely in Ooty. The hills are beautiful. The tea gardens are enormous! Love, Meera.'",
        keyPoints = listOf("Non-fiction = real, factual text (letters, news, reports)", "Identify: purpose, audience, key information", "Format tells you formality: indented paragraphs + Dear Sir = formal"),
        source = "authored",
    ),
    // ── End of Class 3 English authored lessons ───────────────────
    // ── Class 3 Hindi authored lessons ───────────────────────────
    "शब्द-परिवार — एक जड़ से बने शब्द" to Lesson(
        explanation = "शब्द-परिवार में एक ही जड़ (root) से बने अनेक शब्द होते हैं। जैसे 'पढ़' से: पढ़ना, पढ़ाई, पढ़ाकू, पढ़ाना। 'लिख' से: लिखना, लिखाई, लेखक, लिखावट। एक जड़ जानने से पूरे परिवार का अर्थ समझ में आता है — शब्द-भंडार तेज़ी से बढ़ता है।",
        example = "'चल' परिवार: चलना, चाल, चलन, चालक, चलावा। 'खेल' परिवार: खेलना, खेल, खिलाड़ी, खेलकूद। IPL में 'खिलाड़ी' शब्द 'खेल' से बना है।",
        keyPoints = listOf("एक जड़ → अनेक शब्द", "प्रत्यय और उपसर्ग जोड़कर परिवार बनता है", "शब्द-परिवार जानने से नए शब्द अनुमान लगाना आसान"),
        source = "authored",
    ),
    "मात्राओं का अभ्यास" to Lesson(
        explanation = "हिंदी में स्वरों की मात्राएँ व्यंजनों के साथ लगती हैं। आ (ा), इ (ि), ई (ी), उ (ु), ऊ (ू), ए (े), ऐ (ै), ओ (ो), औ (ौ), अं (ं — अनुस्वार), अः (ः — विसर्ग)। मात्राएँ व्यंजन के ऊपर, नीचे, बाईं या दाईं ओर लगती हैं।",
        example = "क + ा = का। क + ि = कि। क + ी = की। क + ु = कु। क + ू = कू। 'कुकड़ू कूँ' में तीन मात्राएँ: उ, ऊ, ँ।",
        keyPoints = listOf("11 मात्राएँ — आ/इ/ई/उ/ऊ/ए/ऐ/ओ/औ/अं/अः", "मात्रा की स्थिति व्यंजन के चारों ओर", "अनुस्वार (ं) और चंद्रबिंदु (ँ) अलग हैं"),
        source = "authored",
    ),
    "कविता का भाव और सन्देश" to Lesson(
        explanation = "कविता का 'भाव' उसकी मूल भावना है — खुशी, दुख, विस्मय, शांति। 'सन्देश' वह विचार है जो कवि पाठक तक पहुँचाना चाहता है। भाव खोजने के लिए पूछो: यह कविता पढ़कर कैसा महसूस होता है? सन्देश खोजने के लिए: कवि क्या सिखाना चाहता है?",
        example = "'कक्कू' = बाल-मस्ती का भाव, सन्देश: बचपन खेल-भावना से भरा होना चाहिए। 'मन करता है' = स्वतंत्रता की इच्छा का भाव। APJ Kalam की कविताएँ: प्रेरणा का भाव।",
        keyPoints = listOf("भाव = emotion/feeling of the poem", "सन्देश = central message/lesson", "भाव पढ़कर महसूस होता है; सन्देश सोचकर समझ आता है"),
        source = "authored",
    ),
    "विशेषण — तुलनात्मक और अतिशयोक्ति" to Lesson(
        explanation = "तीन अवस्थाएँ: (1) सामान्य — राम अच्छा है। (2) तुलनात्मक (comparative) — राम श्याम से अच्छा है। (3) अतिशयोक्ति/उत्तमावस्था (superlative) — राम सबसे अच्छा है। तुलनात्मक में 'से' जोड़ते हैं; उत्तमावस्था में 'सबसे' जोड़ते हैं।",
        example = "लम्बा → उससे लम्बा → सबसे लम्बा। भारी → उससे भारी → सबसे भारी। Mt. Everest सबसे ऊँचा पर्वत है (superlative)। Ganga उत्तर भारत की सबसे लंबी नदी है।",
        keyPoints = listOf("सामान्य → तुलनात्मक (से/उससे) → उत्तमावस्था (सबसे)", "तुलना में 'से' = than; सबसे = most", "हिंदी में degree of comparison इसी तरह बनती है"),
        source = "authored",
    ),
    "मुहावरे और कहावतें" to Lesson(
        explanation = "मुहावरा = ऐसा वाक्यांश जिसका अर्थ शाब्दिक न होकर विशेष हो। कहावत (लोकोक्ति) = एक पूरा वाक्य जो जीवन का सार देता है। मुहावरे छोटे होते हैं (नौ-दो ग्यारह होना); कहावतें पूर्ण वाक्य हैं ('अकेला चना भाड़ नहीं फोड़ता')।",
        example = "मुहावरे: शेखी बघारना (घमंड करना), हाथ-पाँव मारना (कोशिश करना)। कहावतें: 'जैसी करनी वैसी भरनी।' 'नाच न जाने आँगन टेढ़ा।'",
        keyPoints = listOf("मुहावरा = phrase with idiomatic meaning", "कहावत = complete sentence with life lesson", "दोनों का शाब्दिक अर्थ न लें"),
        source = "authored",
    ),
    "कहानी — पात्र और नैतिक शिक्षा" to Lesson(
        explanation = "पात्र (characters) कहानी की जान हैं। मुख्य पात्र (protagonist) और विरोधी पात्र (antagonist)। नैतिक शिक्षा (moral) वह सीख है जो कहानी देती है। Panchatantra की हर कहानी एक moral देती है — इसीलिए 2000+ साल बाद भी प्रासंगिक है।",
        example = "'शेखीबाज़ मक्खी': पात्र = घमंडी मक्खी, बैल। Moral: अहंकार का नाश होता है। Panchatantra 'Crow and Snake': पात्र = कौआ, साँप, नेवला। Moral: बुद्धि से बड़ी कोई शक्ति नहीं।",
        keyPoints = listOf("पात्र के गुण-दोष कहानी को आगे बढ़ाते हैं", "नैतिक शिक्षा = universal lesson applicable to real life", "Panchatantra: विश्व की सबसे पुरानी moral story collection"),
        source = "authored",
    ),
    "संज्ञा के भेद — व्यक्तिवाचक, जातिवाचक, भाववाचक" to Lesson(
        explanation = "तीन मुख्य भेद: (1) व्यक्तिवाचक — एक विशेष व्यक्ति/स्थान/वस्तु का नाम (गंगा, दिल्ली, APJ Kalam)। (2) जातिवाचक — पूरी जाति/वर्ग का नाम (नदी, शहर, वैज्ञानिक)। (3) भाववाचक — भाव/गुण/अवस्था का नाम (बचपन, सुंदरता, थकान) — इन्हें देख/छू नहीं सकते।",
        example = "व्यक्तिवाचक: गंगा, भारत, दिवाली। जातिवाचक: नदी, देश, त्योहार। भाववाचक: प्रेम, साहस, बचपन, खुशी। APJ Kalam → व्यक्तिवाचक; वैज्ञानिक → जातिवाचक; प्रतिभा → भाववाचक।",
        keyPoints = listOf("व्यक्तिवाचक = specific name (capital in English)", "जातिवाचक = general/class name", "भाववाचक = abstract — भाव/गुण/अवस्था, छू नहीं सकते"),
        source = "authored",
    ),
    "रिश्तों के नाम और भाव" to Lesson(
        explanation = "हिंदी में रिश्तों के बहुत विस्तृत नाम हैं: माँ का भाई = मामा; पिता का बड़ा भाई = ताऊ; पिता का छोटा भाई = चाचा; माँ की माँ = नानी; पिता की माँ = दादी। ये नाम रिश्ते की विशिष्टता और सम्मान दर्शाते हैं।",
        example = "English में सब 'uncle/aunt' = एक शब्द। हिंदी में: मामा/चाचा/फूफा/मौसा — चारों 'uncle' लेकिन अलग-अलग रिश्ते। यह भाषा में परिवार की केंद्रीयता दर्शाता है।",
        keyPoints = listOf("मामा=माँ का भाई; चाचा=पिता का छोटा भाई; ताऊ=पिता का बड़ा भाई", "नाना/नानी=माँ के माता-पिता; दादा/दादी=पिता के माता-पिता", "रिश्तों के विस्तृत नाम भारतीय संस्कृति की विशेषता"),
        source = "authored",
    ),
    "वार्तालाप लेखन" to Lesson(
        explanation = "वार्तालाप (dialogue) लिखते समय: हर नए वक्ता की बात नई पंक्ति में। पात्र का नाम: 'बोली गई बात।' (colon/dash के बाद)। बोले गए शब्दों के पहले/बाद उद्धरण चिह्न (' '/' ')। भाव दर्शाने के लिए brackets में stage direction: (धीरे से), (हँसते हुए)।",
        example = "राम: 'तुम कहाँ जा रहे हो?' / श्याम: 'बाज़ार।' (मुस्कुराते हुए) / राम: 'क्या लाओगे?' / श्याम: 'मिठाई — दोनों के लिए!'",
        keyPoints = listOf("हर वक्ता = नई पंक्ति", "पात्र का नाम: (colon) फिर बात", "Stage directions brackets में — भाव दर्शाते हैं"),
        source = "authored",
    ),
    "इच्छावाचक वाक्य" to Lesson(
        explanation = "इच्छावाचक वाक्य में इच्छा, कामना, या आशा व्यक्त होती है। पहचान: 'काश!', 'भगवान करे', 'यदि/अगर...होता', 'कितना अच्छा हो यदि...।' इन वाक्यों में अक्सर अधूरेपन या असंभव इच्छा का भाव होता है।",
        example = "'काश! मेरे पंख होते!' (असंभव इच्छा)। 'भगवान करे सब ठीक हो।' (आशा)। 'यदि बारिश होती तो कितना अच्छा होता!' — 'मन करता है' कविता में बच्चे की उड़ने, तैरने की काश-भरी इच्छाएँ।",
        keyPoints = listOf("काश, भगवान करे, यदि/अगर...होता = इच्छावाचक signal words", "अक्सर अपूर्ण या असंभव इच्छा", "भावनात्मक भाषा — कविता में खूब मिलते हैं"),
        source = "authored",
    ),
    "क्रिया के भेद — सकर्मक और अकर्मक" to Lesson(
        explanation = "सकर्मक क्रिया (transitive) = जिसका कर्म हो — 'क्या/किसे' पूछने पर उत्तर मिले। 'राम ने आम खाया' — क्या खाया? आम = कर्म → सकर्मक। अकर्मक क्रिया (intransitive) = जिसका कोई कर्म न हो। 'पक्षी उड़ता है' — क्या उड़ता? (कोई उत्तर नहीं) → अकर्मक।",
        example = "सकर्मक: वह किताब पढ़ता है। मैंने गाना गाया। अकर्मक: बच्चा सोता है। वह हँसती है। मोर नाचता है। पहचान trick: verb के बाद 'क्या/किसे' पूछो।",
        keyPoints = listOf("सकर्मक = 'क्या/किसे' का उत्तर मिलता है (कर्म है)", "अकर्मक = 'क्या/किसे' का उत्तर नहीं (कर्म नहीं)", "कुछ क्रियाएँ दोनों तरह काम कर सकती हैं"),
        source = "authored",
    ),
    "साहस और निडरता — मूल्य-शिक्षा" to Lesson(
        explanation = "साहस (courage) का अर्थ है डर की अनुपस्थिति नहीं, बल्कि डर के बावजूद सही काम करना। निडरता = fearlessness — निर् + डर। Nelson Mandela ने कहा: 'Courage is not the absence of fear — it's doing right in spite of fear.'",
        example = "'बहादुर बित्तो' में बित्तो डरती है लेकिन सही काम करती है — सच्चा साहस। भारत की स्वतंत्रता सेनानी झाँसी की रानी लक्ष्मीबाई — साहस और निडरता की प्रतीक।",
        keyPoints = listOf("साहस = डर + सही काम करने का संकल्प", "निडरता = निर् + डर = fearless", "सच्चा साहस अंदर से आता है, शारीरिक ताकत से नहीं"),
        source = "authored",
    ),
    "विराम चिह्नों का प्रयोग" to Lesson(
        explanation = "मुख्य विराम चिह्न: पूर्ण विराम (।) = वाक्य के अंत में। अल्पविराम (,) = सूची, छोटा विराम। प्रश्नवाचक चिह्न (?) = प्रश्न के अंत में। विस्मयादिबोधक (!) = आश्चर्य/भाव के बाद। उद्धरण (' ') = बोले गए शब्दों के आसपास।",
        example = "सेब, आम, और केले मेरे पसंदीदा फल हैं। (अल्पविराम — सूची) / 'वाह! कितना सुंदर!' (विस्मय) / 'तुम कहाँ हो?' (प्रश्न) / 'ठीक है।' उसने कहा। (उद्धरण + पूर्ण विराम)",
        keyPoints = listOf("। = वाक्य समाप्त; , = सूची/छोटा विराम", "? = प्रश्न; ! = विस्मय/भाव", "उद्धरण ' ' = बोले गए शब्द"),
        source = "authored",
    ),
    "सारांश लेखन" to Lesson(
        explanation = "सारांश (summary) = मूल अंश की मुख्य बातें कम शब्दों में। सामान्यतः मूल का 1/3 भाग। नियम: (1) मुख्य विचार रखें, उदाहरण हटाएँ। (2) अपने शब्दों में लिखें। (3) क्रमबद्ध रखें। (4) कोई नई बात न जोड़ें।",
        example = "मूल (50 शब्द): 'बहादुर बित्तो एक छोटी लड़की थी जो गाँव में रहती थी। एक दिन उसने देखा...' सारांश (17 शब्द): 'बहादुर बित्तो ने साहस दिखाकर गाँव को संकट से बचाया।'",
        keyPoints = listOf("मूल का ~1/3 लम्बाई", "मुख्य घटनाएँ + निष्कर्ष; विवरण हटाएँ", "अपने शब्दों में — copy नहीं"),
        source = "authored",
    ),
    "आज्ञावाचक और निषेधात्मक वाक्य" to Lesson(
        explanation = "आज्ञावाचक वाक्य आदेश, निवेदन, या अनुरोध देता है: 'बैठो।', 'पढ़ो।', 'कृपया शांत रहें।' निषेधात्मक वाक्य मना करता है: 'मत जाओ।', 'यहाँ शोर मत करो।' पहचान: क्रिया imperative mood में होती है।",
        example = "आज्ञा: 'ध्यान से सुनो।' 'पानी पिओ।' निषेध: 'फर्श पर मत थूको।' (public notice) 'धूम्रपान मत करो।' (health warning) Traffic rules: 'बाईं ओर चलो।' 'लाल बत्ती पर रुको।'",
        keyPoints = listOf("आज्ञावाचक = imperative — order/request/instruction", "निषेध = मत + क्रिया (don't)", "विराम: आदेश के बाद । या !"),
        source = "authored",
    ),
    "घर और समाज के नियम" to Lesson(
        explanation = "नियम (rules) समाज को सुचारू रखते हैं। घर के नियम: समय पर खाना, बड़ों का सम्मान, घर की सफाई। स्कूल के नियम: समय पर आना, शांत रहना, अनुशासन। सामाजिक नियम: कानून, यातायात नियम, पर्यावरण नियम।",
        example = "India का Constitution भी नियमों का एक महान दस्तावेज़ है। Traffic rules: लाल बत्ती पर रुको — यह नियम न हो तो दुर्घटनाएँ बढ़ें। 'हमसे सब कहते' — बच्चों को मिलने वाली आज्ञाओं का मज़ेदार चित्रण।",
        keyPoints = listOf("नियम = सबकी भलाई के लिए", "घर/स्कूल/समाज — हर जगह नियम", "नियम-पालन = अनुशासन = सफलता की नींव"),
        source = "authored",
    ),
    "अनुच्छेद लेखन" to Lesson(
        explanation = "अनुच्छेद (paragraph) = एक विचार को समझाने वाले सुसंगत वाक्यों का समूह। ढाँचा: (1) विषय-वाक्य (topic sentence) — मुख्य विचार। (2) विस्तार वाक्य — उदाहरण और समझाना। (3) निष्कर्ष वाक्य — विचार को बंद करना।",
        example = "विषय: 'पेड़ हमारे सच्चे मित्र हैं।' विस्तार: 'वे हमें ऑक्सीजन, फल, छाया, और लकड़ी देते हैं। पक्षियों को घर देते हैं।' निष्कर्ष: 'इसलिए हमें पेड़ लगाने और बचाने का संकल्प लेना चाहिए।'",
        keyPoints = listOf("Topic sentence = पहला वाक्य (main idea)", "Supporting sentences = उदाहरण और विस्तार", "Concluding sentence = विचार को बंद करना"),
        source = "authored",
    ),
    "ध्वनि-अनुकरण शब्द — onomatopoeia" to Lesson(
        explanation = "ध्वनि-अनुकरण शब्द वे हैं जो ध्वनि की नकल करते हैं। हिंदी में इन्हें 'ध्वन्यात्मक शब्द' भी कहते हैं। टिपटिप (बारिश), खड़खड़ (खिड़की), धड़धड़ (ट्रेन), भनभन (मधुमक्खी), छपछप (पानी में), कड़कड़ (बिजली)।",
        example = "बारिश: टिपटिप, झमझम, बूँदाबाँदी। ट्रेन: धड़धड़, छुकछुक। मधुमक्खी: भनभन। कौआ: काँव-काँव। चिड़िया: चीं-चीं। ये शब्द कहानी और कविता को जीवंत बनाते हैं।",
        keyPoints = listOf("ध्वनि-अनुकरण = onomatopoeia — ध्वनि की नकल करने वाले शब्द", "टिपटिप/झमझम/धड़धड़ — भाषा को vivid बनाते हैं", "हिंदी कविता में खूब प्रयुक्त"),
        source = "authored",
    ),
    "डर और कल्पना — मनोभाव" to Lesson(
        explanation = "डर (fear) एक स्वाभाविक भावना है — खतरे से बचाती है। लेकिन काल्पनिक डर (imaginary fear) अफवाहों से फैलता है। 'टिपटिपवा' कहानी में एक काल्पनिक चीज़ से सब डर जाते हैं — बिना जाँचे। वास्तविकता जाँचना (reality check) ज़रूरी है।",
        example = "'टिपटिपवा': एक काल्पनिक भयावह नाम से सभी जंगली जानवर भाग जाते हैं। जब सच सामने आता है — वह एक छोटी सी चीज़ थी। सीख: अफवाह पर विश्वास करने से पहले सच जाँचो।",
        keyPoints = listOf("वास्तविक डर = खतरे का संकेत (useful)", "काल्पनिक डर = अफवाह से (harmful)", "'टिपटिपवा' = अफवाह पर अंधा विश्वास न करें"),
        source = "authored",
    ),
    "न्याय और बंटवारा — मूल्य-शिक्षा" to Lesson(
        explanation = "न्याय (justice) = सबको उचित हिस्सा मिले। 'बंदर बाँट' मुहावरा उस स्थिति के लिए है जब मध्यस्थ (mediator) खुद सबकुछ खा जाए। सीख: आपसी झगड़े में तीसरा फायदा उठाता है — मिलकर हल निकालना बेहतर है।",
        example = "'बंदर बाँट' कहानी: दो बिल्लियों की रोटी बाँटते-बाँटते बंदर सब खा जाता है। भारतीय न्यायपालिका का उद्देश्य: 'Justice delayed is justice denied' — न्याय देर से मिले तो भी अन्याय है।",
        keyPoints = listOf("न्याय = fairness — सबको उचित हिस्सा", "'बंदर बाँट' = तीसरा फायदा उठाता है", "मिलजुलकर बाँटना > बाहरी मध्यस्थ"),
        source = "authored",
    ),
    "भिन्न और समानुपात की भाषा" to Lesson(
        explanation = "हिंदी में fraction के शब्द: आधा (1/2), तिहाई (1/3), चौथाई (1/4), पाँचवाँ (1/5)। दो-तिहाई (2/3), तीन-चौथाई (3/4)। समानुपात: दोगुना (×2), तिगुना (×3), चौगुना (×4)।",
        example = "आधी रोटी = 1/2 roti. तीन-चौथाई घंटा = 45 minutes. दोगुना = double. बाज़ार में: 'आधा किलो' = 500 g. 'डेढ़ किलो' = 1.5 kg. 'ढाई किलो' = 2.5 kg।",
        keyPoints = listOf("आधा=1/2, तिहाई=1/3, चौथाई=1/4", "दोगुना=×2, तिगुना=×3, चौगुना=×4", "डेढ़=1.5, ढाई=2.5 — खास हिंदी शब्द"),
        source = "authored",
    ),
    "नाटक और संवाद" to Lesson(
        explanation = "नाटक (drama/play) संवाद-प्रधान होता है — पात्र बोलकर कहानी आगे बढ़ाते हैं। इसमें: पात्र-परिचय, दृश्य (scene), संवाद (dialogue), और मंच निर्देश (stage directions) होते हैं। नाटक पढ़ने और मंचित करने में अंतर होता है।",
        example = "दृश्य 1: (जंगल में) / बंदर: (चालाकी से) 'मैं तराजू लाता हूँ।' / बिल्ली 1: 'ठीक है, लेकिन जल्दी करो!' / मंच निर्देश: (बंदर एक तरफ से दूसरी तरफ दौड़ता है)",
        keyPoints = listOf("नाटक = संवाद आधारित; कहानी = वर्णन आधारित", "Stage directions brackets में — (धीरे से), (हँसते हुए)", "पात्र का नाम: 'संवाद' — यही नाटक format है"),
        source = "authored",
    ),
    "बुद्धि बनाम शक्ति — लोकोक्ति" to Lesson(
        explanation = "'अक्ल बड़ी या भैंस' — इस कहावत का अर्थ: बुद्धि (intelligence) शारीरिक बल (physical strength) से अधिक शक्तिशाली है। लोकोक्ति = कहावत = जीवन के अनुभव से बनी wisdom। 'Pen is mightier than the sword' = पेन तलवार से शक्तिशाली है — यही विचार।",
        example = "Chanakya (चाणक्य) ने बिना युद्ध के रणनीति से Chandragupta Maurya को राजा बनाया — बुद्धि की जीत। APJ Kalam — मिसाइल man, scientist — ज्ञान से देश बदला। Panchatantra: हर कहानी में बुद्धि जीतती है।",
        keyPoints = listOf("बुद्धि > शारीरिक बल — सार्वकालिक सत्य", "लोकोक्ति = complete sentence with wisdom", "अक्ल बड़ी या भैंस = practical wisdom"),
        source = "authored",
    ),
    "प्रश्नवाचक वाक्य और उत्तर" to Lesson(
        explanation = "हिंदी प्रश्नवाचक शब्द: क्या (what/whether), कौन (who), कहाँ (where), कब (when), क्यों (why), कैसे (how), कितना (how much/many)। प्रश्न के अंत में ? लगता है। हर प्रश्नवाचक शब्द एक खास जानकारी माँगता है।",
        example = "क्या = what: 'तुम क्या खाओगे?' कहाँ = where: 'वह कहाँ गया?' कब = when: 'परीक्षा कब है?' क्यों = why: 'पेड़ क्यों ज़रूरी हैं?' कैसे = how: 'यह कैसे होगा?'",
        keyPoints = listOf("क्या=what, कौन=who, कहाँ=where, कब=when", "क्यों=why, कैसे=how, कितना=how much", "हर प्रश्नवाचक शब्द → different type of information"),
        source = "authored",
    ),
    "तुलनात्मक भाषा" to Lesson(
        explanation = "हिंदी में तुलना के तीन स्तर: (1) सामान्य — गाय बड़ी है। (2) तुलनात्मक (comparative) — गाय भैंस से छोटी है। (from 'से'). (3) उत्तमावस्था (superlative) — हाथी सबसे बड़ा है। समानता: 'राम उतना ही तेज़ है जितना श्याम।'",
        example = "तुलनात्मक: दिल्ली मुंबई से बड़ी है। उत्तमावस्था: मुंबई भारत का सबसे बड़ा शहर है। समानता: गंगा और यमुना दोनों उतनी ही महत्त्वपूर्ण हैं।",
        keyPoints = listOf("'से' = than (comparative)", "'सबसे' = most (superlative)", "'उतना...जितना' = as much as (equality)"),
        source = "authored",
    ),
    "कारण-कारण संबंध — because, so" to Lesson(
        explanation = "कारण-परिणाम संबंध: 'क्योंकि' (because) = कारण देता है। 'इसलिए/तो' (so/therefore) = परिणाम देता है। 'चूँकि' (since) = कारण (formal)। कारण-परिणाम की पहचान: पहले क्या हुआ → उसकी वजह से क्या हुआ।",
        example = "कारण: 'वह बीमार था।' परिणाम: 'वह स्कूल नहीं आया।' एक साथ: 'वह बीमार था इसलिए नहीं आया।' या 'वह नहीं आया क्योंकि बीमार था।' पर्यावरण: 'पेड़ काटे जा रहे हैं इसलिए बाढ़ आती है।'",
        keyPoints = listOf("क्योंकि = because (कारण)", "इसलिए/तो = so/therefore (परिणाम)", "cause → effect = कारण → परिणाम"),
        source = "authored",
    ),
    "वाक्य विस्तार" to Lesson(
        explanation = "वाक्य विस्तार = छोटे वाक्य में विशेषण, क्रिया-विशेषण, और अन्य जानकारी जोड़कर उसे अधिक सूचनाप्रद बनाना। सरल: 'पक्षी उड़ता है।' विस्तृत: 'रंगीन पक्षी नीले आकाश में ऊँचा और स्वतंत्र उड़ता है।' — 4 विवरण जोड़े।",
        example = "सरल: 'बच्चे खेलते हैं।' → विस्तृत: 'उत्साहित बच्चे मैदान में शाम को हँसते-खेलते क्रिकेट खेलते हैं।' विशेषण (उत्साहित), स्थान (मैदान में), समय (शाम को), भाव (हँसते-खेलते) जोड़े।",
        keyPoints = listOf("विशेषण जोड़ें — कैसा/कैसी", "क्रिया-विशेषण जोड़ें — कहाँ/कब/कैसे", "एक बार में एक तत्व जोड़ें — अभ्यास के लिए"),
        source = "authored",
    ),
    "पर्यावरण का महत्व" to Lesson(
        explanation = "पर्यावरण = हमारा चारों ओर का संसार: हवा, पानी, मिट्टी, पेड़-पौधे, जीव-जंतु। मानव गतिविधियाँ पर्यावरण को नुकसान पहुँचाती हैं: वायु प्रदूषण, जल प्रदूषण, वनों की कटाई। पर्यावरण बचाने के उपाय: पेड़ लगाना, कचरा न फैलाना, बिजली-पानी बचाना।",
        example = "जादव पायेंग (Jadav Payeng) — 'Forest Man of India': 40+ साल में असम में 550 हेक्टेयर जंगल उगाया, अकेले। Chipko Movement (1973): पेड़ों को गले लगाकर बचाया। Delhi AQI crisis: वायु प्रदूषण का ज्वलंत उदाहरण।",
        keyPoints = listOf("पर्यावरण = air + water + soil + plants + animals", "मुख्य खतरे: pollution, deforestation, climate change", "हम सब कर सकते हैं: पेड़ लगाओ, प्लास्टिक न फेंको, बिजली बचाओ"),
        source = "authored",
    ),
    "संयुक्त वाक्य और मिश्रित वाक्य" to Lesson(
        explanation = "तीन प्रकार: (1) सरल वाक्य = एक उद्देश्य + एक विधेय। (2) संयुक्त वाक्य = दो+ सरल वाक्य और/या/लेकिन/परंतु से जुड़े। (3) मिश्रित वाक्य = एक प्रधान + एक/अधिक आश्रित उपवाक्य (जो...वह, जब...तब, यदि...तो)।",
        example = "सरल: 'वह आया।' संयुक्त: 'वह आया और बैठ गया।' मिश्रित: 'जो परिश्रम करता है वह सफल होता है।' / 'यदि तुम पढ़ोगे तो पास होगे।'",
        keyPoints = listOf("सरल = एक clause", "संयुक्त = दो+ clauses + और/या/लेकिन", "मिश्रित = main clause + subordinate clause (जो/जब/यदि)"),
        source = "authored",
    ),
    "साहसी महिलाएँ — प्रेरणा" to Lesson(
        explanation = "भारत में साहसी महिलाओं की गौरवशाली परंपरा है। झाँसी की रानी लक्ष्मीबाई — 1857 के स्वतंत्रता संग्राम की नायिका। किरण बेदी — भारत की पहली IPS (1972)। Kalpana Chawla — भारतीय मूल की पहली महिला अंतरिक्ष यात्री। मीरा बहन — गांधी की शिष्या।",
        example = "'मीरा बहन और बाघ' पाठ में साहस और प्रकृति-प्रेम का संगम। Sunita Williams — अंतरिक्ष में longest spacewalk record (भारतीय मूल)। Indira Gandhi — भारत की पहली और एकमात्र महिला प्रधानमंत्री।",
        keyPoints = listOf("भारत में साहसी महिलाओं की समृद्ध विरासत", "साहस = सही काम के लिए खड़े होना", "प्रेरणादायक जीवनियाँ पढ़ना = जीवन में साहस बढ़ाता है"),
        source = "authored",
    ),
    "विशेष शब्दावली — वन्यजीव" to Lesson(
        explanation = "वन्यजीव (wildlife) = जंगल/प्राकृतिक आवास में रहने वाले जीव। महत्त्वपूर्ण शब्द: अभयारण्य (sanctuary), राष्ट्रीय उद्यान (national park), लुप्तप्राय (endangered), शिकार (hunting/prey), संरक्षण (conservation)।",
        example = "बाघ = Panthera tigris = भारत का राष्ट्रीय पशु। Project Tiger (1973): बाघ संरक्षण। Kaziranga National Park: एक सींग वाला गैंडा। Jim Corbett National Park: भारत का पहला राष्ट्रीय उद्यान (1936)।",
        keyPoints = listOf("वन्यजीव = wildlife (जंगली जीव)", "अभयारण्य = sanctuary (शिकार-मुक्त क्षेत्र)", "लुप्तप्राय = endangered — बचाने की ज़रूरत"),
        source = "authored",
    ),
    "आपदा प्रबंधन की भाषा" to Lesson(
        explanation = "आपदा (disaster/emergency) के समय सही भाषा और जानकारी जीवन बचाती है। मुख्य शब्द: आपात स्थिति (emergency), प्राथमिक चिकित्सा (first aid), निकासी (evacuation), सहायता (assistance), बचाव (rescue)।",
        example = "साँप काटने पर: शांत रहो, काटी जगह स्थिर रखो, तुरंत अस्पताल जाओ — झाड़-फूँक से समय बर्बाद मत करो। भूकंप: Drop-Cover-Hold. बाढ़: ऊँची जगह जाओ। India NDRF (National Disaster Response Force) = आपदा प्रबंधन दल।",
        keyPoints = listOf("First aid = तुरंत प्रबंधन (emergency care)", "Evacuation = निकासी — खतरनाक जगह छोड़ना", "शांत रहना + सही जानकारी = जीवन-रक्षा"),
        source = "authored",
    ),
    "भूतकाल के विभिन्न रूप" to Lesson(
        explanation = "हिंदी में भूतकाल के 6 रूप: (1) सामान्य भूतकाल: वह आया। (2) आसन्न भूतकाल: वह अभी-अभी आया है। (3) पूर्ण भूतकाल: वह आया था (बहुत पहले)। (4) अपूर्ण भूतकाल: वह आ रहा था। (5) संदिग्ध भूतकाल: वह आया होगा। (6) हेतुहेतुमद भूतकाल: वह आता तो मैं मिलता।",
        example = "सामान्य: 'मैंने खाना खाया।' आसन्न: 'मैंने अभी-अभी खाना खाया है।' पूर्ण: 'मैंने पहले खाना खाया था।' अपूर्ण: 'मैं खाना खा रहा था।'",
        keyPoints = listOf("सामान्य भूतकाल: -आ/-ई/-ए", "आसन्न: -आ है (अभी हुआ)", "पूर्ण: -आ था (पहले हो चुका था)"),
        source = "authored",
    ),
    "व्यक्तिगत अनुभव लेखन" to Lesson(
        explanation = "व्यक्तिगत अनुभव (personal narrative) = 'मैं' से लिखी सच्ची घटना। ढाँचा: (1) प्रारंभ — घटना का संदर्भ (कब, कहाँ)। (2) मुख्य घटना — क्या हुआ, step by step। (3) भाव — कैसा लगा। (4) सीख — क्या सीखा।",
        example = "'जब मुझे साँप ने काटा' — सच्ची घटना, first person ('मैं'), भाव (डर, राहत), सीख (तुरंत अस्पताल जाना)। Diary writing भी इसी का एक रूप है।",
        keyPoints = listOf("पहले व्यक्ति 'मैं' से लिखें", "सच्ची घटना + भाव + सीख", "क्रमबद्ध (chronological) — पहले क्या, फिर क्या"),
        source = "authored",
    ),
    "हास्य और व्यंग्य" to Lesson(
        explanation = "हास्य (humour) = हँसाने वाला। व्यंग्य (satire) = हँसी के ज़रिए सामाजिक बुराई पर टिप्पणी। 'मिर्च का मज़ा' = हास्य-कथा। Birbal की कहानियाँ = हास्य + बुद्धि। Tenali Raman की कहानियाँ = हास्य + clever twist।",
        example = "Birbal की 'अकबर का सवाल' — हास्यपूर्ण और बुद्धिमत्तापूर्ण उत्तर। 'मिर्च का मज़ा': शेखीबाज़ पात्र बिना सोचे मिर्च खाता है और तकलीफ भोगता है — हँसते-हँसते सीख।",
        keyPoints = listOf("हास्य = humour (हँसाना)", "व्यंग्य = satire (हँसते हुए आलोचना)", "Birbal/Tenali Raman = भारत की हास्य-बुद्धि परंपरा"),
        source = "authored",
    ),
    "अनुभव और सीख" to Lesson(
        explanation = "अनुभव से सीखना (experiential learning) सबसे टिकाऊ ज्ञान देता है। गलती होने पर: (1) स्वीकार करो। (2) समझो क्यों हुई। (3) सुधारो। (4) आगे न दोहराओ। 'गलती करना बुरा नहीं — उससे न सीखना बुरा है।'",
        example = "'मिर्च का मज़ा' का पात्र बिना सोचे काम करता है → तकलीफ → सीख। Edison ने 10,000 बार कोशिश की बल्ब बनाने में — हर 'गलती' एक सीख थी। APJ Kalam: 'failure is the first step to success.'",
        keyPoints = listOf("गलती → समझो → सुधारो → आगे बढ़ो", "Experiential learning = सबसे टिकाऊ", "हर अनुभव में एक सीख छिपी होती है"),
        source = "authored",
    ),
    "संवाद लेखन — हास्यपूर्ण" to Lesson(
        explanation = "हास्यपूर्ण संवाद में: unexpected replies (अप्रत्याशित जवाब), wordplay (शब्दों का खेल), situation comedy (स्थिति से पैदा हास्य), और irony (विडंबना) काम करते हैं। भाषा हल्की-फुल्की, पात्र के character से मेल खाती।",
        example = "राम: 'तुम रो क्यों रहे हो?' / श्याम: 'प्याज़ काट रहा हूँ।' / राम: 'अरे, प्याज़ तो रसोई में है!' / श्याम: 'हाँ, लेकिन दर्द यहाँ है!' (situation comedy)",
        keyPoints = listOf("Unexpected reply = surprise element = हास्य", "Wordplay और पुन (pun) हास्य बढ़ाते हैं", "पात्र का character consistent रखें"),
        source = "authored",
    ),
    "पेड़-पौधों का महत्व" to Lesson(
        explanation = "पेड़ हमें देते हैं: ऑक्सीजन (जीवन के लिए), फल (भोजन), लकड़ी (घर/फर्नीचर), दवाइयाँ (Ayurveda), छाया (गर्मी से राहत), वर्षा (water cycle में भूमिका), जीव-जंतुओं का आश्रय। एक पेड़ जीवनकाल में ₹30 लाख मूल्य का पर्यावरणीय लाभ देता है।",
        example = "नीम = antibacterial, anti-inflammatory — दाँत, त्वचा, कृषि में उपयोगी। पीपल = सबसे अधिक ऑक्सीजन देता है। बरगद = India का national tree, 200+ साल जीता है। 'सबसे अच्छा पेड़' = हर पेड़ अपनी जगह सर्वश्रेष्ठ है।",
        keyPoints = listOf("पेड़ = ऑक्सीजन + फल + दवा + छाया + वर्षा + आश्रय", "हर पेड़ का अपना विशेष महत्त्व", "एक पेड़ लगाओ = पर्यावरण को उपहार"),
        source = "authored",
    ),
    "सुपरलेटिव — सबसे + विशेषण" to Lesson(
        explanation = "उत्तमावस्था (superlative degree) = 'सबसे + विशेषण' से बनती है। यह सबसे ऊँचा, सबसे लंबा, सबसे बड़ा जैसे शब्द बनाता है। English में: good → better → best :: अच्छा → अधिक अच्छा / उससे अच्छा → सबसे अच्छा।",
        example = "सबसे ऊँचा पर्वत = Everest (8849 m)। सबसे लंबी नदी = Nile (Africa)। भारत की सबसे लंबी नदी = Ganga। सबसे बड़ा रेगिस्तान = Sahara। सबसे छोटा देश = Vatican City।",
        keyPoints = listOf("सबसे + विशेषण = superlative", "अच्छा→उससे अच्छा→सबसे अच्छा", "Superlative: comparing one against ALL others"),
        source = "authored",
    ),
    "पर्यावरण चेतना लेखन" to Lesson(
        explanation = "पर्यावरण चेतना लेखन का उद्देश्य: लोगों को जागरूक करना। ढाँचा: (1) समस्या। (2) कारण। (3) प्रभाव। (4) समाधान। (5) अपील/नारा। नारा (slogan) = छोटा, तुकबंद, याद रहने वाला।",
        example = "नारे: 'पेड़ लगाओ, जीवन बचाओ।' 'जल है तो कल है।' 'पर्यावरण बचाओ, भविष्य सँवारो।' Chipko Movement slogan: 'क्या हैं जंगल के उपकार? मिट्टी, पानी, और बयार।' — छोटा, तुकबंद, powerful।",
        keyPoints = listOf("Structure: समस्या → कारण → प्रभाव → समाधान", "नारा: छोटा + तुकबंद + याद रहे", "Chipko, Jadav Payeng = real-world examples"),
        source = "authored",
    ),
    // ── End of Class 3 Hindi authored lessons ─────────────────────
    // ── Class 4 Hindi authored lessons (NCERT Rimjhim 4) ───────────────
    "बादलों का वर्णन — रूप, रंग, और आकार" to Lesson(
        explanation = "बादल (clouds) वायुमंडल में जलवाष्प के ठंडा होकर बूँदों में बदलने से बनते हैं। इनका रूप, रंग और आकार बदलता रहता है। सफ़ेद बादल — हल्के, ऊँचे। काले-घने बादल — वर्षा से भरे। बादल किसी को भी याद दिला सकते हैं — हाथी, घोड़ा, पहाड़। कवियों ने बादलों को मन की भावनाओं से जोड़ा है।",
        example = "'मन के भोले-भाले बादल' कविता में बादल मासूम, निश्छल बच्चों जैसे हैं — जो बिना किसी चालाकी के बरस जाते हैं। जैसे बच्चे खुलकर रोते और हँसते हैं, बादल भी खुलकर बरसते हैं।",
        keyPoints = listOf("बादल जलवाष्प से बनते हैं — वर्षा चक्र का हिस्सा।", "बादलों का रूप-रंग लगातार बदलता है।", "कविता में बादल मासूमियत और स्वतंत्रता के प्रतीक हैं।", "सफ़ेद = हल्के, काले-घने = वर्षा के बादल।"),
        source = "authored",
    ),
    "कविता की भाषा — उपमा और रूपक" to Lesson(
        explanation = "उपमा — दो चीज़ों की तुलना 'जैसे/सा/सी' से की जाती है। 'बादल रूई जैसे हैं' — उपमा। रूपक — एक को दूसरे में पूरी तरह मिला देते हैं, 'जैसे' नहीं होता। 'मन के बादल' — मन और बादल को एक कर दिया। ये अलंकार कविता को चित्रात्मक और भावपूर्ण बनाते हैं।",
        example = "उपमा: 'चाँद जैसा मुखड़ा।' रूपक: 'मुखड़ा चाँद है।' अंतर स्पष्ट है — उपमा तुलना करती है, रूपक पहचान देता है।",
        keyPoints = listOf("उपमा में 'जैसे, सा, सी, ज्यों' शब्द होते हैं।", "रूपक में 'जैसे' नहीं — दोनों को एक मान लिया जाता है।", "अलंकार कविता को जीवंत और चित्रात्मक बनाते हैं।", "Class 4 में मुख्यतः उपमा और रूपक पहचानना सीखते हैं।"),
        source = "authored",
    ),
    "मन और बादल — भावनात्मक जुड़ाव" to Lesson(
        explanation = "प्रकृति और मन का गहरा रिश्ता है। जब हम उदास होते हैं — आसमान बादलों से ढका लगता है। जब खुश होते हैं — धूप खिली लगती है। बादल स्वतंत्र हैं — जहाँ चाहें जाएँ, जब चाहें बरसें। कवि चाहता है मन भी ऐसा हो — निश्छल, स्वतंत्र, बिना लालच के।",
        example = "जब परीक्षा में अच्छे अंक आते हैं — मन बादल की तरह हल्का। जब दोस्त से झगड़ा हो — मन घने काले बादल जैसा भारी। यही प्रकृति और मन का जुड़ाव है।",
        keyPoints = listOf("प्रकृति से मन का भावनात्मक जुड़ाव साहित्य का मूल विषय है।", "बादल स्वतंत्रता और निश्छलता के प्रतीक।", "खुशी = हल्के बादल; दुःख = काले-घने बादल।", "कविता पढ़ते समय अपनी भावनाओं से जोड़ें।"),
        source = "authored",
    ),
    "प्रकृति कविता की विशेषताएँ" to Lesson(
        explanation = "प्रकृति कविता में पेड़, नदी, पहाड़, बादल, पक्षी जैसे तत्त्वों का सुंदर वर्णन होता है। इनमें भाषा सरल और चित्रात्मक होती है। संवेदनशीलता और सौंदर्य-बोध प्रमुख होता है। सुमित्रानंदन पंत को 'प्रकृति का कवि' कहा जाता है।",
        example = "पंत जी की पंक्ति: 'चारु चंद्र की चंचल किरणें, खेल रही थीं जल-थल में।' — इसमें चाँद की किरणों का सजीव चित्र खींचा है। यही प्रकृति कविता की शक्ति है।",
        keyPoints = listOf("प्रकृति के तत्त्व — पेड़, नदी, पहाड़, बादल, पक्षी।", "सुमित्रानंदन पंत — हिंदी के प्रमुख प्रकृति कवि।", "भाषा सरल, चित्रात्मक, संवेदनशील।", "प्रकृति कविता पढ़कर पर्यावरण-प्रेम जागता है।"),
        source = "authored",
    ),
    "शब्द-भंडार — प्रकृति से जुड़े शब्द" to Lesson(
        explanation = "हिंदी में प्रकृति के अनेक सुंदर शब्द हैं: आकाश = नभ, गगन, अम्बर। पानी = जल, नीर, वारि। पेड़ = वृक्ष, तरु, द्रुम। नदी = सरिता, तटिनी, नद। बादल = मेघ, घन, जलद। ये शब्द कविता में भाषा को समृद्ध बनाते हैं।",
        example = "एक ही वाक्य: 'आकाश में बादल हैं।' पर्यायवाची से: 'नभ में मेघ हैं।' — कविता में पर्यायवाची शब्द लय और सौंदर्य बढ़ाते हैं।",
        keyPoints = listOf("आकाश के पर्याय: नभ, गगन, अम्बर, व्योम।", "बादल के पर्याय: मेघ, घन, जलद, अभ्र।", "नदी के पर्याय: सरिता, तटिनी, नद।", "पेड़ के पर्याय: वृक्ष, तरु, पादप, द्रुम।"),
        source = "authored",
    ),
    "हास्य-व्यंग्य कहानी — विशेषताएँ" to Lesson(
        explanation = "हास्य-व्यंग्य साहित्य हँसाते हुए सुधारता है। हास्य = केवल मनोरंजन। व्यंग्य = हँसी में तीखी बात। अकबर-बीरबल, तेनालीराम, जातक कथाएँ — सभी इसी परंपरा में हैं। इनमें सरल, बोलचाल की भाषा होती है और अप्रत्याशित मोड़ (twist) आता है।",
        example = "अकबर: 'बीरबल, बताओ — अंधेरे में क्या दिखता है?' बीरबल: 'हुज़ूर, अँधेरे में तो अँधेरा ही दिखता है।' — सीधा, सटीक, हास्यपूर्ण उत्तर।",
        keyPoints = listOf("हास्य-व्यंग्य मनोरंजन + सुधार दोनों करता है।", "भाषा सरल, बोलचाल की, मज़ेदार।", "अप्रत्याशित मोड़ (twist) सबसे महत्त्वपूर्ण।", "अकबर-बीरबल भारत की सबसे प्रसिद्ध हास्य-बुद्धि परंपरा।"),
        source = "authored",
    ),
    "अकबर-बीरबल और चतुराई की परंपरा" to Lesson(
        explanation = "बीरबल (1528-1583) का असली नाम महेश दास था। अकबर के नवरत्नों में एकमात्र हिंदू। इनकी हाज़िरजवाबी और न्याय-बुद्धि के किस्से आज भी प्रसिद्ध हैं। बीरबल ने कठिन प्रश्नों के सरल उत्तर दिए — बुद्धि से नहीं, विवेक से।",
        example = "अकबर ने पूछा: 'ऐसी चीज़ बताओ जो गर्मी में ठंडी और ठंडी में गर्म हो।' बीरबल: 'मिट्टी, जहाँपनाह।' — इतना सरल, इतना सही।",
        keyPoints = listOf("बीरबल का असली नाम महेश दास था।", "अकबर के नवरत्नों में एकमात्र हिंदू।", "बीरबल की कहानियाँ: बुद्धि > बल।", "ये कहानियाँ मुगलकाल की सांप्रदायिक सद्भावना भी दर्शाती हैं।"),
        source = "authored",
    ),
    "सवाल और जवाब — तर्क और बुद्धि" to Lesson(
        explanation = "तार्किक सोच (logical thinking) का अर्थ है — कारण → परिणाम की श्रृंखला से सोचना। सवाल पूछना बुद्धि का संकेत है। अच्छे सवाल से बेहतर समझ आती है। जवाब देते समय: पहले समझो, फिर सोचो, फिर बोलो।",
        example = "Teacher: 'पानी ऊपर से नीचे क्यों गिरता है?' — सही जवाब: 'गुरुत्वाकर्षण (gravity) की वजह से।' यह तार्किक सोच है — अनुभव + ज्ञान = तर्क।",
        keyPoints = listOf("तर्क = कारण-परिणाम की सोच।", "पहले समझो, फिर जवाब दो — जल्दबाज़ी गलत जवाब देती है।", "प्रश्न पूछना बुद्धिमानी है, कमज़ोरी नहीं।", "'जैसा सवाल वैसा जवाब' — सवाल की गहराई से जवाब की गहराई तय होती है।"),
        source = "authored",
    ),
    "हास्य भाषा — शब्द-खेल और मुहावरे" to Lesson(
        explanation = "मुहावरे लाक्षणिक अर्थ वाले शब्द-समूह हैं। 'नाक में दम करना' = बहुत परेशान करना (नाक से कोई संबंध नहीं)। शब्द-खेल में एक शब्द के दो अर्थ या मिलती-जुलती ध्वनियाँ होती हैं। हास्य कहानियों में ये भाषा को जीवंत बनाते हैं।",
        example = "मुहावरा: 'आँखें खुलना' = सच्चाई समझ में आना। वाक्य: 'परीक्षा में फेल होने के बाद उसकी आँखें खुलीं।' — यहाँ आँखों से कुछ नहीं, समझ आने की बात है।",
        keyPoints = listOf("मुहावरे का अर्थ शाब्दिक नहीं, लाक्षणिक होता है।", "मुहावरे भाषा को रोचक और संक्षिप्त बनाते हैं।", "शब्द-खेल में एक शब्द के दो अर्थ प्रयुक्त होते हैं।", "हास्य साहित्य में मुहावरों का अधिक प्रयोग होता है।"),
        source = "authored",
    ),
    "मूल्य — चतुराई और विनम्रता" to Lesson(
        explanation = "चतुराई (cleverness) और विनम्रता (humility) साथ हों तो व्यक्ति सबका प्रिय बनता है। केवल चतुराई = घमंडी। केवल विनम्रता = कमज़ोर। दोनों का संतुलन = सफल और आदरणीय व्यक्ति। बीरबल इसी संतुलन के प्रतीक हैं।",
        example = "बीरबल ने अकबर को बिना अपमानित किए सच बताया — यही चतुराई + विनम्रता का मेल है। कभी-कभी सच कहने में साहस चाहिए, पर कहने का तरीका विनम्र होना चाहिए।",
        keyPoints = listOf("चतुराई + विनम्रता = आदर्श व्यक्तित्व।", "केवल चतुराई अहंकार बन सकती है।", "विनम्रता कमज़ोरी नहीं, शक्ति है।", "बीरबल: भारत की सांस्कृतिक स्मृति में चतुराई + विनम्रता का प्रतीक।"),
        source = "authored",
    ),
    "खेल और बचपन — भावनात्मक जुड़ाव" to Lesson(
        explanation = "बचपन में खेल सबसे स्वाभाविक गतिविधि है। खेलने से शरीर स्वस्थ, मन प्रसन्न, और दोस्ती मज़बूत होती है। NCERT की 'किरमिच की गेंद' कहानी एक साधारण गेंद की चाहत के ज़रिए बचपन के सपनों को जीवंत करती है।",
        example = "एक बच्चा खिड़की से दूसरे बच्चों को किरमिच की गेंद से खेलते देखता है। उसके मन में गेंद पाने की तीव्र इच्छा है — यह इच्छा बचपन की सबसे सच्ची भावना है।",
        keyPoints = listOf("खेल बच्चों का स्वाभाविक अधिकार और विकास का माध्यम।", "साधारण चीज़ों की चाहत बचपन का सबसे मासूम सत्य।", "खेल से टीम भावना, सहयोग, और नेतृत्व विकसित होते हैं।", "खेलने का समय पढ़ाई जितना ही ज़रूरी है।"),
        source = "authored",
    ),
    "संवाद लेखन — पात्रों की बातचीत" to Lesson(
        explanation = "संवाद (dialogue) लेखन में दो या अधिक पात्रों की बातचीत होती है। प्रत्येक पात्र के नाम के आगे कोलन (:) लगाकर उसकी बात लिखते हैं। संवाद स्वाभाविक, छोटे, और पात्र के स्वभाव के अनुसार होने चाहिए।",
        example = "राम: 'क्या तुम्हारे पास गेंद है?' श्याम: 'हाँ, है। खेलोगे?' राम: 'ज़रूर! चलो मैदान में।' — यह सरल, स्वाभाविक संवाद है।",
        keyPoints = listOf("पात्र का नाम: फिर उसकी बात — यही संवाद लेखन का ढाँचा।", "संवाद छोटे और स्वाभाविक हों।", "पात्र के स्वभाव के अनुसार भाषा बदलती है।", "संवाद से कहानी आगे बढ़ती है और पात्र जीवंत होते हैं।"),
        source = "authored",
    ),
    "इच्छा और वास्तविकता — भावना व्यक्त करना" to Lesson(
        explanation = "इच्छा (wish) और वास्तविकता (reality) में अंतर होता है। इच्छा हमारी चाहत है; वास्तविकता वह है जो उपलब्ध है। इस अंतर को स्वीकार करना परिपक्वता है। साहित्य इसी तनाव को सुंदर तरीके से व्यक्त करता है।",
        example = "'किरमिच की गेंद' में बच्चे की इच्छा — गेंद पाना। वास्तविकता — गेंद नहीं है। पर यह इच्छा उसे कल्पना में खेलने पर मजबूर करती है। कल्पना ही रचनात्मकता की माँ है।",
        keyPoints = listOf("इच्छा = हम क्या चाहते हैं। वास्तविकता = जो है।", "इस अंतर को समझना और स्वीकारना परिपक्वता।", "इच्छाएँ कल्पना और रचनात्मकता को जन्म देती हैं।", "साहित्य इच्छा और वास्तविकता के तनाव को सुंदर भाषा में व्यक्त करता है।"),
        source = "authored",
    ),
    "शब्द-भंडार — खेल और सामान से जुड़े शब्द" to Lesson(
        explanation = "खेल से जुड़े हिंदी शब्द: गेंद = बॉल। बल्ला = bat। मैदान = ground। दौड़ = race। कूद = jump। खिलाड़ी = player। जीत = victory। हार = defeat। अभ्यास = practice। प्रतियोगिता = competition।",
        example = "वाक्य: 'सुरेश एक अच्छा खिलाड़ी है। उसने प्रतियोगिता में जीत हासिल की।' — ये सभी खेल से जुड़े शब्द हैं।",
        keyPoints = listOf("खेल शब्द: गेंद, बल्ला, मैदान, दौड़, कूद।", "खिलाड़ी — जो खेलता है। दर्शक — जो देखता है।", "जीत का विलोम = हार।", "अभ्यास से ही खेल में निपुणता आती है।"),
        source = "authored",
    ),
    "मूल्य — खुशी छोटी चीज़ों में" to Lesson(
        explanation = "सच्ची खुशी बड़ी, महँगी चीज़ों में नहीं — छोटी-छोटी बातों में मिलती है। एक गेंद से खेलना, बारिश में भीगना, दोस्त का मुस्कुराना — ये छोटी चीज़ें जीवन को खूबसूरत बनाती हैं। संतोष (contentment) खुशी का असली स्रोत है।",
        example = "अमीर बच्चे के पास सैकड़ों खिलौने हैं पर वह अकेला है। गरीब बच्चे के पास एक गेंद है पर दोस्त हैं, खुशी है। खुशी वस्तुओं में नहीं, रिश्तों और अनुभवों में है।",
        keyPoints = listOf("खुशी = वस्तुओं की संख्या नहीं, अनुभव और रिश्ते।", "संतोष = जो है उसमें प्रसन्न रहना।", "साधारण चीज़ें असाधारण खुशी दे सकती हैं।", "कृतज्ञता (gratitude) सबसे बड़ी खुशी का रास्ता है।"),
        source = "authored",
    ),
    "संस्मरण — यादों की कहानी" to Lesson(
        explanation = "संस्मरण (memoir) हिंदी गद्य की एक विधा है जिसमें लेखक अपने या किसी प्रिय के जीवन के महत्त्वपूर्ण अनुभव लिखता है। भाषा आत्मीय और भावपूर्ण होती है। 'पापा जब बच्चे थे' इसी विधा में है।",
        example = "'पापा जब बच्चे थे' में लेखक बताता है — पापा भी कभी उसी की उम्र के थे, उनकी भी शरारतें थीं, सपने थे। यह जानकर पापा और क़रीब लगते हैं।",
        keyPoints = listOf("संस्मरण = यादें लिखना, आत्मकथा नहीं।", "भाषा सरल, आत्मीय, भावनाओं से भरी।", "संस्मरण पढ़कर हम दूसरों के अनुभव से सीखते हैं।", "यह विधा पीढ़ियों को जोड़ती है।"),
        source = "authored",
    ),
    "पीढ़ियों का फ़र्क — तब और अब" to Lesson(
        explanation = "हर पीढ़ी के बचपन में फ़र्क होता है। 30-40 साल पहले: मिट्टी में खेलना, ताँबे की गिल्ली-डंडा, रेडियो पर क्रिकेट सुनना। आज: मोबाइल गेम, इंटरनेट, OTT। पर भावनाएँ वही हैं — दोस्ती, सपने, डर, खुशी।",
        example = "पापा की पीढ़ी: स्कूल पैदल जाते थे, होमवर्क मोमबत्ती में करते थे। आज: स्कूल बस, लैपटॉप। तकनीक बदली, पर बचपन की मासूमियत नहीं।",
        keyPoints = listOf("तकनीक हर पीढ़ी में बदलती है — भावनाएँ नहीं।", "बड़ों के बचपन की कहानियाँ सुनना — पीढ़ियों का जुड़ाव।", "हर पीढ़ी की अपनी चुनौतियाँ और खुशियाँ।", "बदलाव स्वीकारना और परंपराएँ संजोना — दोनों ज़रूरी।"),
        source = "authored",
    ),
    "परिवार और रिश्ते — पापा से जुड़ाव" to Lesson(
        explanation = "परिवार के रिश्ते जीवन की नींव हैं। पिता — रक्षक, मार्गदर्शक, और मित्र। जब हम जानते हैं कि पापा भी बच्चे थे — वे हमारे और क़रीब आते हैं। पीढ़ियों के बीच बातचीत से रिश्ते गहरे होते हैं।",
        example = "जब पापा बताते हैं — 'मैं भी परीक्षा से डरता था, मैंने भी गलतियाँ कीं' — तो बच्चे को लगता है: मैं अकेला नहीं। यह साझापन रिश्ते को मज़बूत करता है।",
        keyPoints = listOf("पिता = रक्षक + मार्गदर्शक + मित्र।", "परिवार की यादें साझा करने से प्रेम बढ़ता है।", "बड़ों की गलतियाँ जानकर बच्चे सुरक्षित महसूस करते हैं।", "रिश्ते बातचीत से मज़बूत होते हैं — चुप्पी से नहीं।"),
        source = "authored",
    ),
    "हास्य और ममता — लेखन में भाव" to Lesson(
        explanation = "अच्छा लेखन एक साथ हँसाता भी है और दिल को छूता भी है। ममता (maternal affection) और हास्य एक साथ आएँ तो पाठक को गहरी अनुभूति होती है। 'पापा जब बच्चे थे' में पापा की शरारतें हँसाती हैं, पर उनकी माँ की ममता दिल छूती है।",
        example = "पापा ने दूध पीने से मना किया → दादी ने प्यार से डाँटा → दूध पिया — इसमें हास्य भी है और ममता भी। यही मिश्रण पाठ को यादगार बनाता है।",
        keyPoints = listOf("हास्य = हँसाना। ममता = दिल छूना। दोनों मिलकर श्रेष्ठ साहित्य बनाते हैं।", "भाव (emotion) लेखन की आत्मा है।", "हास्य + करुणा = हिंदी साहित्य की मुख्य धारा।", "पाठक जब हँसते-हँसते रुकता है — तब लेखन सफल।"),
        source = "authored",
    ),
    "शब्द-भंडार — बचपन और परिवार के शब्द" to Lesson(
        explanation = "परिवार के सदस्य: दादा-दादी (पिता के माता-पिता), नाना-नानी (माँ के माता-पिता), चाचा/चाची (पिता के भाई-भाभी), मामा/मामी (माँ के भाई-भाभी), बुआ/फूफा (पिता की बहन-जीजा), मौसी/मौसा (माँ की बहन-जीजा)।",
        example = "वाक्य: 'दादी के घर जाने पर नाना-नानी भी आए थे। चाचा ने खेलाया और मौसी ने खाना बनाया।' — इसमें सभी रिश्तों के नाम हैं।",
        keyPoints = listOf("दादा-दादी = पिता के माता-पिता।", "नाना-नानी = माँ के माता-पिता।", "चाचा = पिता का छोटा भाई। बुआ = पिता की बहन।", "मामा = माँ का भाई। मौसी = माँ की बहन।"),
        source = "authored",
    ),
    "मित्रता का महत्त्व — दोस्ती के गुण" to Lesson(
        explanation = "सच्ची मित्रता जीवन का सबसे क़ीमती उपहार है। सच्चे दोस्त की पहचान: मुश्किल में साथ देना, सच बोलना, भरोसा रखना। 'दोस्त की पोशाक' कहानी दिखाती है कि बाहरी दिखावा नहीं, स्वभाव से दोस्ती होती है।",
        example = "कहानी में एक जानवर दूसरे की पोशाक देखकर दोस्ती करना या न करना तय करता है — यह गलत है। सच्ची दोस्ती स्वभाव देखकर होती है।",
        keyPoints = listOf("सच्चा दोस्त: सुख-दुख दोनों में साथ।", "दोस्ती पोशाक या धन पर नहीं — स्वभाव पर।", "सच बोलने वाला दोस्त सबसे क़ीमती।", "दोस्ती में विश्वास सबसे ज़रूरी है।"),
        source = "authored",
    ),
    "ईसप की कहानियाँ — परंपरा और शैली" to Lesson(
        explanation = "ईसप (Aesop, ~620-560 BCE) प्राचीन यूनान के कथाकार थे। इनकी कहानियों में जानवर बोलते और इंसानों जैसा व्यवहार करते हैं। हर कहानी के अंत में नैतिक सीख (moral) होती है। ये कहानियाँ 2,500 साल बाद भी दुनिया भर में पढ़ी जाती हैं।",
        example = "ईसप की प्रसिद्ध कहानी: कछुआ और खरगोश। खरगोश तेज़ था पर घमंडी, कछुआ धीमा पर दृढ़। कछुआ जीता। सीख: 'धीरे और स्थिर चलने वाला दौड़ जीत जाता है।'",
        keyPoints = listOf("ईसप ~620-560 BCE, प्राचीन यूनान।", "जानवर = पात्र, नैतिक सीख = उद्देश्य।", "प्रसिद्ध: कछुआ-खरगोश, लोमड़ी-अंगूर, भेड़िया-मेमना।", "इनकी कहानियाँ पंचतंत्र जैसी भारतीय परंपरा से मिलती हैं।"),
        source = "authored",
    ),
    "उचित और अनुचित — नैतिक निर्णय" to Lesson(
        explanation = "नैतिकता (ethics/morality) का अर्थ है सही-गलत की समझ और उसके अनुसार कार्य करना। उचित = जो दूसरों को नुकसान न पहुँचाए और न्यायसंगत हो। अनुचित = जो धोखे, झूठ, या हानि पर आधारित हो।",
        example = "परीक्षा में नकल करना — अनुचित (यह धोखा है)। परीक्षा की मेहनत से तैयारी — उचित। नकल से नंबर मिल सकते हैं पर ज्ञान नहीं — यही नैतिक सत्य है।",
        keyPoints = listOf("नैतिक निर्णय: सही-गलत की कसौटी — दूसरों को नुकसान तो नहीं?", "उचित = न्यायसंगत, ईमानदार।", "अनुचित = धोखा, झूठ, या हानि पर आधारित।", "नैतिक साहस: सही बात कहना, भले ही मुश्किल हो।"),
        source = "authored",
    ),
    "पोशाक और पहचान — सामाजिक संदेश" to Lesson(
        explanation = "समाज में अक्सर पोशाक से व्यक्ति को जाँचा जाता है — यह सतही और गलत है। एक डॉक्टर अपनी वर्दी के बिना भी डॉक्टर है। एक किसान साधारण कपड़ों में भी समाज का आधार है। असली पहचान काम, स्वभाव, और गुणों से होती है।",
        example = "महात्मा गाँधी धोती पहनते थे, पर दुनिया के सबसे प्रभावशाली नेताओं में एक थे। कपड़े नहीं, चरित्र बोलता है।",
        keyPoints = listOf("पोशाक बाहरी आवरण है, असली पहचान नहीं।", "समाज में पोशाक-आधारित भेदभाव गलत है।", "असली पहचान: स्वभाव, ईमानदारी, कार्य, और गुण।", "गाँधीजी उदाहरण: साधारण वेश, असाधारण प्रभाव।"),
        source = "authored",
    ),
    "मूल्य — सच्ची दोस्ती परखने के तरीके" to Lesson(
        explanation = "दोस्ती तीन कसौटियों पर परखी जाती है: (1) मुश्किल में साथ — क्या दोस्त तब भी है जब फ़ायदा नहीं? (2) सच बोलना — क्या दोस्त गलती बताता है? (3) बिना शर्त प्रेम — क्या रिश्ता किसी चीज़ पर आधारित नहीं?",
        example = "परीक्षा में फेल होने पर जो दोस्त साथ रहे — वे सच्चे। सफलता में सब साथ होते हैं, मुश्किल में सच्चे दोस्त।",
        keyPoints = listOf("मुश्किल में साथ = सच्चे दोस्त की पहचान।", "गलती बताने वाला दोस्त सबसे क़ीमती।", "शर्त-आधारित दोस्ती — असली दोस्ती नहीं।", "दोस्ती बनाना आसान, निभाना कठिन — पर ज़रूरी।"),
        source = "authored",
    ),
    "कविता का लय और तुक — छंद-बोध" to Lesson(
        explanation = "छंद वह काव्य-रूप है जिसमें मात्राओं और वर्णों का नियम होता है। तुक (rhyme) — पंक्तियों के अंत में मिलते-जुलते शब्द। लय (rhythm) — पढ़ते समय संगीत जैसी गति। 'नाव बनाओ नाव बनाओ' में तुक और लय का सुंदर मेल है।",
        example = "नाव बनाओ नाव बनाओ / काग़ज़ की तुम नाव बनाओ। — यहाँ 'बनाओ' की तुक है और पढ़ते समय एक लय है जो याद करने में आसान बनाती है।",
        keyPoints = listOf("तुक = पंक्तियों के अंत के मिलते-जुलते शब्द।", "लय = कविता की संगीतात्मक गति।", "छंद = मात्राओं का नियम।", "तुकबंद कविताएँ जल्दी याद होती हैं।"),
        source = "authored",
    ),
    "बारिश और मौसम — प्रकृति का आनंद" to Lesson(
        explanation = "भारत में मानसून (जून-सितम्बर) वर्षा का मौसम है। बारिश पर पूरा जीवन निर्भर है — किसान, नदियाँ, जंगल। बच्चों के लिए बारिश = खेलना, कागज़ की नाव, कीचड़। यही प्रकृति के साथ जीवंत जुड़ाव है।",
        example = "पहली बारिश की ख़ुशबू (petrichor — पत्थर और मिट्टी की सुगंध) — दुनिया की सबसे पसंदीदा ख़ुशबुओं में से एक। बारिश सभी को एक साथ खुश कर देती है।",
        keyPoints = listOf("भारत में मानसून = जून से सितम्बर।", "बारिश से नदियाँ भरती हैं, फसल होती है।", "पहली बारिश की सुगंध को petrichor कहते हैं।", "बारिश में खेलना बचपन का सबसे आनंदमय अनुभव।"),
        source = "authored",
    ),
    "कागज़ और बचपन — रचनात्मकता" to Lesson(
        explanation = "कागज़ मोड़कर आकृतियाँ बनाना = ओरिगामी (जापानी कला)। पर भारत में कागज़ की नाव और हवाई जहाज़ बनाना सदियों पुरानी परंपरा है। रचनात्मकता का अर्थ है साधारण चीज़ों से असाधारण बनाना। एक कागज़ + कल्पना = नाव, जहाज़, फूल, तितली।",
        example = "एक A4 कागज़ से 5 मिनट में नाव बनती है — तकनीक जानने की ज़रूरत नहीं, बस मोड़ने की कला। यह गणित, कला, और कल्पना का मिश्रण है।",
        keyPoints = listOf("ओरिगामी = कागज़ मोड़ने की जापानी कला।", "कागज़ की नाव भारतीय बचपन का प्रतीक।", "रचनात्मकता = साधारण से असाधारण बनाना।", "रचनात्मक खेल: दिमाग, हाथ, और कल्पना तीनों का विकास।"),
        source = "authored",
    ),
    "क्रिया-शब्द — आदेश और अनुरोध की भाषा" to Lesson(
        explanation = "आज्ञार्थ क्रिया (imperative verb) से आदेश या अनुरोध किया जाता है। 'बनाओ, आओ, जाओ' = तुम से अनुरोध/आदेश। 'बनाइए, आइए, जाइए' = आप से विनम्र अनुरोध। आदेश में 'कृपया' जोड़ने से वह अनुरोध बन जाता है।",
        example = "आदेश: 'यहाँ बैठो।' अनुरोध: 'कृपया यहाँ बैठिए।' — 'कृपया' और 'इए' प्रत्यय से भाषा विनम्र बनती है।",
        keyPoints = listOf("आज्ञार्थ क्रिया = आदेश या अनुरोध।", "'ओ' = तुम के लिए। 'इए' = आप के लिए।", "'कृपया' जोड़ने से आदेश अनुरोध बनता है।", "स्कूल में: 'कृपया बैठिए' — विनम्र अनुरोध।"),
        source = "authored",
    ),
    "कविता को नाटक में बदलना — अभिव्यक्ति" to Lesson(
        explanation = "कविता का नाटकीय रूपांतरण (dramatization) भाव को जीवंत करता है। पात्र बनाओ, संवाद लिखो, हाव-भाव तय करो। इससे: कविता की समझ गहरी होती है, आत्मविश्वास बढ़ता है, टीम-वर्क सीखते हैं।",
        example = "'नाव बनाओ' कविता का नाटक: एक बच्चा नाव बनाता है, दूसरा बारिश में पानी बहाता है, तीसरा बाहर से देखकर खुश होता है। हर भूमिका कविता के एक भाव को जीवंत करती है।",
        keyPoints = listOf("नाटकीय रूपांतरण = कविता → भूमिकाएँ + संवाद + हाव-भाव।", "इससे कविता की गहरी समझ होती है।", "आत्मविश्वास, भाषा-कौशल, और सहयोग विकसित होते हैं।", "हर भूमिका कविता के एक भाव को जीवंत करती है।"),
        source = "authored",
    ),
    "दान और उदारता — मूल्य-शिक्षा" to Lesson(
        explanation = "दान भारतीय संस्कृति का मूल आधार है। दान केवल पैसे का नहीं — समय, ज्ञान, और प्रेम का भी। सच्चा दान = बिना अपेक्षा के। 'दान का हिसाब' पाठ सिखाता है — दान देते समय हिसाब मत रखो, पर ईमानदारी से दो।",
        example = "एक बच्चा अपने खाने का आधा हिस्सा भूखे दोस्त को देता है — यह सच्चा दान है। कोई राशि नहीं, कोई हिसाब नहीं, केवल करुणा।",
        keyPoints = listOf("दान = बिना अपेक्षा के देना।", "दान: पैसा, समय, ज्ञान, प्रेम — सभी प्रकार का।", "भारतीय परंपरा: 'अन्नदान, विद्यादान, जलदान' सर्वश्रेष्ठ।", "दिखावे के लिए दान — असली दान नहीं।"),
        source = "authored",
    ),
    "गणना और व्यावहारिक गणित — हिंदी में" to Lesson(
        explanation = "हिंदी में संख्याएँ: एक(1), दो(2), तीन(3)... दस(10), बीस(20), तीस(30), चालीस(40), पचास(50), साठ(60), सत्तर(70), अस्सी(80), नब्बे(90), सौ(100), हज़ार(1000), लाख(100000), करोड़(10000000)। व्यावहारिक गणित: बाज़ार, दान, हिसाब।",
        example = "दुकान पर: 'एक किलो आलू का दाम तीस रुपये। दो किलो का कितना?' — यह व्यावहारिक गणित है जो हिंदी में होता है।",
        keyPoints = listOf("हिंदी संख्याएँ: 1-100 याद करें।", "सौ = 100, हज़ार = 1000, लाख = 100,000।", "व्यावहारिक गणित: बाज़ार, बजट, हिसाब।", "हिंदी में गणना करना भाषा और गणित दोनों मज़बूत करता है।"),
        source = "authored",
    ),
    "कहानी की संरचना — आरंभ, मध्य, अंत" to Lesson(
        explanation = "हर कहानी के तीन भाग: आरंभ — पात्र और समस्या का परिचय। मध्य — घटनाएँ, संघर्ष, और विकास। अंत — समस्या का समाधान और नैतिक सीख। अच्छी कहानी में आरंभ जिज्ञासा जगाता है, मध्य रोचक है, अंत संतोषजनक।",
        example = "'दान का हिसाब': आरंभ — दान की ज़रूरत। मध्य — दान कैसे हो और कितना? अंत — ईमानदारी से सही दान और उसका फल।",
        keyPoints = listOf("आरंभ = पात्र + समस्या का परिचय।", "मध्य = घटनाएँ + संघर्ष।", "अंत = समाधान + नैतिक सीख।", "अच्छा अंत = संतोषजनक + यादगार।"),
        source = "authored",
    ),
    "पात्र-चरित्र — ईमानदारी बनाम लालच" to Lesson(
        explanation = "साहित्य में ईमानदार पात्र — सच बोलता है, नुकसान होने पर भी। लालची पात्र — झूठ बोलता है, फ़ायदे के लिए। पाठक हमेशा ईमानदार पात्र से प्रेरणा लेता है। ये पात्र जीवन के सच्चे मूल्य दर्शाते हैं।",
        example = "हरिश्चंद्र — ईमानदारी के लिए सब कुछ खोया, फिर भी सच का साथ दिया। यह भारत की सांस्कृतिक स्मृति में ईमानदारी का सबसे बड़ा उदाहरण है।",
        keyPoints = listOf("ईमानदार पात्र: सच + न्याय, चाहे नुकसान हो।", "लालची पात्र: झूठ + धोखा, फ़ायदे के लिए।", "साहित्य में ईमानदारी की हमेशा जीत होती है।", "हरिश्चंद्र — भारतीय साहित्य में ईमानदारी का प्रतीक।"),
        source = "authored",
    ),
    "शब्द-भंडार — धन और दान से जुड़े शब्द" to Lesson(
        explanation = "धन से जुड़े शब्द: धन = पैसा। दान = देना। दरिद्र = गरीब। धनवान = अमीर। कंजूस = न देने वाला। उदार = खुलकर देने वाला। सम्पत्ति = property। ऋण = कर्ज़। बचत = savings।",
        example = "वाक्य: 'सेठ जी धनवान थे पर कंजूस थे। वे कभी दान नहीं देते थे। पर एक दिन एक दरिद्र बच्चे को देखकर उनका मन उदार हो गया।'",
        keyPoints = listOf("धन के पर्याय: धन, अर्थ, सम्पत्ति, माल।", "कंजूस का विलोम = उदार।", "दरिद्र का विलोम = धनवान।", "ऋण = कर्ज़, बचत = savings।"),
        source = "authored",
    ),
    "पहेली-कविता — अनुमान और कल्पना" to Lesson(
        explanation = "पहेली-कविता एक विशेष विधा है जिसमें किसी चीज़ को बिना नाम लिए उसके गुणों से पहचानवाया जाता है। 'कौन?' कविता इसी प्रकार की है — प्रश्न पूछती है और पाठक को अनुमान लगाना पड़ता है। कल्पना (imagination) इसका मूल है। अनुमान (inference) = संकेतों से निष्कर्ष निकालना।",
        example = "कविता: 'छोटा हूँ मैं, काला हूँ / पर सबकी आँखों का तारा हूँ।' — अनुमान लगाओ: यह पुतली (आँख की पुतली) है। संकेत: काला, आँखों का तारा। यही पहेली-कविता का आनंद है।",
        keyPoints = listOf("पहेली-कविता: संकेतों से पहचानवाना।", "अनुमान = संकेत → सोचना → निष्कर्ष।", "कल्पनाशक्ति पहेलियाँ हल करने और बनाने में सहायक।", "'कौन?' — प्रश्नवाचक पहेली-कविता की उत्कृष्ट उदाहरण।"),
        source = "authored",
    ),
    "प्रश्नवाचक शब्द — कौन, क्या, कहाँ, कब, क्यों, कैसे" to Lesson(
        explanation = "प्रश्नवाचक शब्द (question words): कौन = person. क्या = thing/action. कहाँ = place. कब = time. क्यों = reason. कैसे = manner. ये छह शब्द मिलकर हर प्रकार का प्रश्न बना सकते हैं। पत्रकारिता में इन्हें '5W+1H' कहते हैं।",
        example = "एक कहानी: 'कौन गया?' — राम। 'क्या किया?' — दान दिया। 'कहाँ गया?' — मंदिर। 'कब गया?' — सुबह। 'क्यों गया?' — पूजा के लिए। 'कैसे गया?' — पैदल।",
        keyPoints = listOf("कौन = व्यक्ति। क्या = वस्तु/काम।", "कहाँ = स्थान। कब = समय।", "क्यों = कारण। कैसे = तरीका।", "5W+1H से हर प्रश्न का उत्तर खोजा जा सकता है।"),
        source = "authored",
    ),
    "प्रकृति की ध्वनियाँ — वर्णनात्मक भाषा" to Lesson(
        explanation = "प्रकृति में अनेक ध्वनियाँ हैं: बारिश = टिप-टिप, झमाझम। नदी = कलकल। पत्तियाँ = सरसर। बिजली = कड़कड़। पक्षी = चहचहाना। ये ध्वनि-अनुकरण शब्द भाषा को जीवंत और चित्रात्मक बनाते हैं।",
        example = "वर्णन: 'बाहर झमाझम बारिश हो रही थी, नदी कलकल बह रही थी, पत्तियाँ सरसर कर रही थीं।' — इस वाक्य में बिना चित्र के पूरा दृश्य दिखता है।",
        keyPoints = listOf("झमाझम = भारी बारिश। टिप-टिप = हल्की बारिश।", "कलकल = नदी का बहना। सरसर = पत्तियाँ।", "कड़कड़ = बिजली। चहचहाना = पक्षी।", "ध्वनि-अनुकरण शब्द वर्णन को जीवंत बनाते हैं।"),
        source = "authored",
    ),
    "छंद और लय — कविता का संगीत" to Lesson(
        explanation = "छंद = मात्राओं और वर्णों का नियम। चौपाई = 4 पंक्तियाँ, 16 मात्राएँ। दोहा = 2 पंक्तियाँ, 24 मात्राएँ। बालकविताओं में सरल छंद होते हैं। लय कविता को संगीत देती है — जैसे धड़कन शरीर को।",
        example = "रामचरितमानस चौपाई: 'मंगल भवन अमंगल हारी / द्रवहु सुदसरथ अजर बिहारी।' — यहाँ 16 मात्राओं का सुंदर छंद है।",
        keyPoints = listOf("छंद = मात्राओं का नियम।", "चौपाई = 4 पंक्तियाँ, 16 मात्राएँ।", "दोहा = 2 पंक्तियाँ, 24 मात्राएँ।", "लय = कविता की आत्मा — संगीत जैसी गति।"),
        source = "authored",
    ),
    "पहेलियाँ बनाना — रचनात्मक लेखन" to Lesson(
        explanation = "पहेली = किसी चीज़ का परोक्ष (indirect) वर्णन करके पहचानवाना। अच्छी पहेली: संकेत स्पष्ट हों पर सीधे न हों। पहेलियाँ बनाने से: रचनात्मक सोच, भाषा-कौशल, और चीज़ों की गहरी समझ विकसित होती है।",
        example = "पहेली: 'लाल घर में सफ़ेद दीवारें, अंदर पीला पानी।' — उत्तर: अंडा। संकेत: लाल = खोल, सफ़ेद = अंडे की सफ़ेदी, पीला = जर्दी।",
        keyPoints = listOf("पहेली = परोक्ष संकेतों से पहचानवाना।", "अच्छी पहेली: स्पष्ट संकेत, पर सीधे नहीं।", "पहेलियाँ बनाना = रचनात्मक सोच + भाषा-कौशल।", "पहेलियाँ भारतीय मौखिक साहित्य की प्राचीन परंपरा।"),
        source = "authored",
    ),
    "भारत का स्वतंत्रता संग्राम — संक्षिप्त परिचय" to Lesson(
        explanation = "भारत 1757 से ब्रिटिश शासन के अधीन था। 1857 का विद्रोह — पहली स्वतंत्रता की लड़ाई। 1885 — भारतीय राष्ट्रीय कांग्रेस की स्थापना। 1920-42 — गाँधीजी के नेतृत्व में असहयोग, सविनय अवज्ञा, भारत छोड़ो आंदोलन। 15 अगस्त 1947 — स्वतंत्रता।",
        example = "190 साल के संघर्ष में लाखों लोगों ने बलिदान दिया — भगत सिंह, चंद्रशेखर आज़ाद, सुभाष चंद्र बोस, रानी लक्ष्मीबाई। उनके बलिदान से हमारी स्वतंत्रता आई।",
        keyPoints = listOf("1857 — प्रथम स्वतंत्रता संग्राम।", "गाँधीजी के प्रमुख आंदोलन: असहयोग (1920), नमक (1930), भारत छोड़ो (1942)।", "15 अगस्त 1947 — स्वतंत्रता।", "26 जनवरी 1950 — गणतंत्र दिवस — संविधान लागू।"),
        source = "authored",
    ),
    "महात्मा गाँधी और अहिंसा" to Lesson(
        explanation = "महात्मा गाँधी (1869-1948) ने अहिंसा (non-violence) और सत्याग्रह (truth-force) को स्वतंत्रता संग्राम का हथियार बनाया। सत्याग्रह = सत्य + आग्रह = सत्य के लिए दृढ़ता। इससे दुनिया को यह सिद्ध हुआ कि बिना हथियार के भी बड़ी ताकत को हराया जा सकता है।",
        example = "दांडी मार्च (1930): गाँधीजी ने 241 मील (388 km) पैदल चलकर समुद्र के पानी से नमक बनाया। यह ब्रिटिश नमक कानून का अहिंसक विरोध था — पूरी दुनिया ने देखा।",
        keyPoints = listOf("गाँधीजी का जन्म: 2 अक्टूबर 1869, पोरबंदर।", "सत्याग्रह = सत्य के लिए शांतिपूर्ण दृढ़ता।", "दांडी मार्च (1930) — नमक सत्याग्रह।", "गाँधीजी को 'राष्ट्रपिता' कहते हैं।"),
        source = "authored",
    ),
    "स्वतंत्रता का अर्थ — बच्चों की दृष्टि से" to Lesson(
        explanation = "स्वतंत्रता (freedom/liberty) = अपनी मर्ज़ी से सोचने, बोलने, और जीने का अधिकार — दूसरों को नुकसान पहुँचाए बिना। बच्चों के लिए स्वतंत्रता: खेलने का अधिकार, सवाल पूछने का अधिकार, अपनी बात कहने का अधिकार।",
        example = "UNCRC (बाल अधिकार संधि 1989): बच्चों को खेलने, शिक्षा पाने, और अपनी बात कहने का अधिकार है। ये अधिकार स्वतंत्रता का हिस्सा हैं।",
        keyPoints = listOf("स्वतंत्रता = सोचने, बोलने, जीने का अधिकार।", "स्वतंत्रता + ज़िम्मेदारी साथ-साथ।", "बच्चों के अधिकार: खेल, शिक्षा, अभिव्यक्ति।", "दूसरों की स्वतंत्रता का सम्मान करना भी स्वतंत्रता का हिस्सा।"),
        source = "authored",
    ),
    "देशभक्ति की भावना — भाषा और साहित्य में" to Lesson(
        explanation = "देशभक्ति साहित्य में राष्ट्र के प्रति प्रेम, सेवा, और त्याग की भावना व्यक्त होती है। हिंदी साहित्य में: सुभद्राकुमारी चौहान — 'झाँसी की रानी'। बंकिमचंद्र — 'वंदे मातरम'। रवींद्रनाथ — 'जन गण मन'। ये रचनाएँ स्वतंत्रता संग्राम में जोश देती थीं।",
        example = "'खूब लड़ी मर्दानी वो तो झाँसी वाली रानी थी।' — सुभद्राकुमारी चौहान। यह कविता पढ़कर आज भी रोम-रोम खड़ा हो जाता है। यही देशभक्ति साहित्य की शक्ति है।",
        keyPoints = listOf("देशभक्ति साहित्य: प्रेम + सेवा + त्याग।", "सुभद्राकुमारी चौहान: 'झाँसी की रानी' — सबसे प्रसिद्ध देशभक्ति कविता।", "वंदे मातरम — बंकिमचंद्र। जन गण मन — टैगोर।", "स्वतंत्रता संग्राम में साहित्य ने जन-जागरण का काम किया।"),
        source = "authored",
    ),
    "मूल्य — स्वतंत्रता, सम्मान, और जिम्मेदारी" to Lesson(
        explanation = "स्वतंत्रता, सम्मान (dignity), और ज़िम्मेदारी (responsibility) — तीनों एक-दूसरे से जुड़े हैं। स्वतंत्रता बिना ज़िम्मेदारी के — अराजकता। सम्मान बिना स्वतंत्रता के — दासता। ज़िम्मेदारी से स्वतंत्रता का उपयोग = नागरिकता।",
        example = "स्वतंत्र देश में: वोट देना (ज़िम्मेदारी), सच बोलना (सम्मान), नियम मानना (ज़िम्मेदारी) — ये सब मिलकर एक अच्छा नागरिक बनाते हैं।",
        keyPoints = listOf("स्वतंत्रता + ज़िम्मेदारी = अच्छी नागरिकता।", "सम्मान हर इंसान का बुनियादी अधिकार।", "एक नागरिक की ज़िम्मेदारी: वोट, कानून, पर्यावरण।", "स्वतंत्रता का दुरुपयोग दूसरों की स्वतंत्रता छीनता है।"),
        source = "authored",
    ),
    "लोकगीत और लोक-संस्कृति — परिचय" to Lesson(
        explanation = "लोकगीत (folk songs) वे गीत हैं जो किसी विशेष कवि के नहीं — समाज ने मिलकर बनाए। ये पीढ़ी-दर-पीढ़ी मौखिक परंपरा से चले आते हैं। हर त्योहार, मौसम, और जीवन-संस्कार का अपना लोकगीत है।",
        example = "होली में: 'रंग बरसे भीगे चुनरवाली।' फसल पर: 'आओ सजनवा, आओ रे।' लोरी: 'निंदिया आ जा री आ।' — सब लोकगीत हैं जो किसी एक ने नहीं, समाज ने गाए।",
        keyPoints = listOf("लोकगीत = जनसाधारण के गीत, पीढ़ी-दर-पीढ़ी।", "हर मौसम, त्योहार, संस्कार का लोकगीत।", "भाषा: सरल, क्षेत्रीय, भावपूर्ण।", "लोकगीत भारत की जीवित सांस्कृतिक धरोहर।"),
        source = "authored",
    ),
    "खान-पान और भारतीय परंपरा" to Lesson(
        explanation = "भारत का खान-पान क्षेत्र से क्षेत्र बदलता है। उत्तर: रोटी-दाल-सब्ज़ी। दक्षिण: चावल-सांभर-डोसा। पूर्व: माछ-भात (मछली-चावल)। पश्चिम: ढोकला-थेपला। भोजन केवल पेट भरना नहीं — संस्कृति, धर्म, और मौसम से जुड़ा।",
        example = "'थप्प रोटी थप्प दाल' — यह लोकगीत रोटी बनाने की आवाज़ से शुरू होता है। रोटी थपकना, दाल उबलना — ये ध्वनियाँ भारतीय रसोई की आत्मा हैं।",
        keyPoints = listOf("भारत में हर क्षेत्र का अलग पारंपरिक भोजन।", "भोजन = संस्कृति + धर्म + मौसम का प्रतिबिंब।", "रोटी = उत्तर, चावल = दक्षिण और पूर्व का मुख्य अन्न।", "पारंपरिक भोजन स्वास्थ्य और पर्यावरण के अनुकूल होता है।"),
        source = "authored",
    ),
    "ध्वनि-अनुकरण शब्द — थप्प, चटर-पटर जैसे शब्द" to Lesson(
        explanation = "ध्वनि-अनुकरण शब्द (onomatopoeia) वे शब्द हैं जो आवाज़ की नकल करते हैं। थप्प = रोटी थपकने की आवाज़। चटर-पटर = बारिश की बूँदें। खटखट = दरवाज़ा। भों-भों = गाड़ी का हॉर्न। ये शब्द भाषा को जीवंत बनाते हैं।",
        example = "वाक्य: 'बाहर झमाझम बारिश थी। रसोई में थप्प-थप्प रोटी बन रही थी। दरवाज़े पर खटखट हुई।' — बिना चित्र के पूरा दृश्य जीवंत हो गया।",
        keyPoints = listOf("ध्वनि-अनुकरण = आवाज़ की नकल करने वाले शब्द।", "थप्प = रोटी। झमाझम = बारिश। खटखट = दरवाज़ा।", "ये शब्द लेखन को चित्रात्मक बनाते हैं।", "हिंदी में ध्वनि-अनुकरण शब्दों की समृद्ध परंपरा है।"),
        source = "authored",
    ),
    "कविता का नाटकीय पाठ — आवाज़ और हाव-भाव" to Lesson(
        explanation = "नाटकीय पाठ में कविता को केवल पढ़ा नहीं जाता — जीया जाता है। आवाज़ का उतार-चढ़ाव, गति, और भाव के अनुसार हाव-भाव। ऊँची आवाज़ = उत्साह। धीमी आवाज़ = दुःख या रहस्य। तेज़ = आपातकाल। धीमी = ध्यान।",
        example = "'थप्प रोटी थप्प दाल' — पढ़ते समय हाथ से थपकाने का हाव-भाव करें, आवाज़ में लय और ताल रखें। यह कविता को पूरी तरह जीवंत कर देता है।",
        keyPoints = listOf("नाटकीय पाठ = पढ़ना + जीना।", "आवाज़ भाव के अनुसार: ऊँची, धीमी, तेज़, धीमी।", "हाव-भाव: हाथ, चेहरा, शरीर सब बोलते हैं।", "अच्छा पाठ सुनने वाले को भी उसी अनुभव में ले जाता है।"),
        source = "authored",
    ),
    "क्षेत्रीय भोजन — भारत की विविधता" to Lesson(
        explanation = "भारत में 28 राज्य = 28 प्रकार के मुख्य व्यंजन। पंजाब: मक्के की रोटी + सरसों का साग। महाराष्ट्र: वड़ा-पाव। गुजरात: ढोकला + खिचड़ी। तमिलनाडु: इडली-सांभर। बंगाल: माछ-भात। केरल: पुट्टु + कढ़ी।",
        example = "एक ट्रेन यात्रा में हर स्टेशन पर अलग खाना मिलता है — यह भारत की खाद्य विविधता का जीवंत अनुभव है। हर व्यंजन उस क्षेत्र की मिट्टी, मौसम, और संस्कृति बोलता है।",
        keyPoints = listOf("हर राज्य का अपना पारंपरिक व्यंजन।", "भोजन = उस क्षेत्र की मिट्टी + मौसम + संस्कृति।", "भारत की खाद्य विविधता — 'Unity in Diversity' का उदाहरण।", "स्थानीय भोजन = स्थानीय किसानों की आजीविका।"),
        source = "authored",
    ),
    "समस्या-समाधान — बुद्धि और युक्ति" to Lesson(
        explanation = "समस्या-समाधान (problem solving) में: (1) समस्या समझो। (2) कारण खोजो। (3) संभावित उपाय सोचो। (4) सबसे अच्छा उपाय चुनो। (5) करके देखो। 'पढ़क्कू की सूझ' में पढ़क्कू ने पुस्तक की जानकारी को व्यावहारिक जीवन में लगाया।",
        example = "पढ़क्कू ने पढ़ा था कि आग पर पानी डालने से बुझती है। जब असली समस्या आई — उसने यही किया। ज्ञान का व्यावहारिक उपयोग = सूझ।",
        keyPoints = listOf("समस्या-समाधान: समझो → कारण → उपाय → चुनो → करो।", "ज्ञान का उपयोग असली जीवन में = बुद्धि।", "पढ़क्कू: पढ़ाई → व्यावहारिक सूझ।", "समस्या आने पर घबराओ नहीं — सोचो।"),
        source = "authored",
    ),
    "हास्य कहानी की भाषा-शैली" to Lesson(
        explanation = "हास्य कहानी में: सरल और बोलचाल की भाषा। अप्रत्याशित (unexpected) मोड़। अतिशयोक्ति (exaggeration) — थोड़ी बढ़ा-चढ़ाकर बात। पात्रों के मज़ेदार नाम या स्वभाव। 'पढ़क्कू' नाम ही हास्यपूर्ण है — सब समझ जाते हैं वह क्या करता है।",
        example = "हास्य कहानी की पंक्ति: 'पढ़क्कू ने सोचा — यह तो किताब में लिखा है! फिर क्यों नहीं होगा?' — यह भोलापन + ज्ञान का मज़ेदार मेल है।",
        keyPoints = listOf("हास्य: सरल भाषा + unexpected मोड़।", "अतिशयोक्ति हास्य बढ़ाती है।", "मज़ेदार नाम पात्र की विशेषता बताते हैं।", "'पढ़क्कू' — नाम में ही हास्य।"),
        source = "authored",
    ),
    "पढ़ने का महत्त्व — साक्षरता और ज्ञान" to Lesson(
        explanation = "साक्षरता (literacy) = पढ़ने और लिखने की क्षमता। यह जीवन बदलने वाली शक्ति है। भारत की साक्षरता दर 1947 में 12% थी, अब 77% है। पढ़ने से: ज्ञान, आत्मविश्वास, और सोचने की क्षमता बढ़ती है।",
        example = "डॉ. APJ अब्दुल कलाम — गरीब परिवार से, साइकिल पर अखबार बेचकर पढ़ाई की — भारत के राष्ट्रपति बने। पढ़ाई ने उनकी दुनिया बदली।",
        keyPoints = listOf("1947 में भारत की साक्षरता दर = 12%। अब = 77%।", "पढ़ने से: ज्ञान + आत्मविश्वास + सोचने की क्षमता।", "APJ Kalam — पढ़ाई से राष्ट्रपति तक।", "पुस्तक = सबसे सस्ता और श्रेष्ठ मित्र।"),
        source = "authored",
    ),
    "पात्र-विश्लेषण — पढ़क्कू की विशेषताएँ" to Lesson(
        explanation = "पढ़क्कू: बहुत पढ़ने वाला, लेकिन व्यावहारिक सूझ भी रखने वाला। वह केवल किताबी ज्ञान का नहीं — उसे असली जीवन में लगाता है। यही असली विद्या है। किताबी ज्ञान + व्यावहारिक सूझ = पूर्ण शिक्षा।",
        example = "पढ़क्कू ने पढ़ा था: 'अंधेरे में दीया जलाओ।' जब वास्तव में अंधेरा हुआ — उसने दीया जलाया। सरल, पर यही सच्ची पढ़ाई है।",
        keyPoints = listOf("पढ़क्कू = किताबी ज्ञान + व्यावहारिक सूझ।", "केवल याद करना पढ़ाई नहीं — समझकर उपयोग करना।", "अच्छा पाठक: जिज्ञासु + एकाग्र + सोचने वाला।", "सच्ची शिक्षा = ज्ञान को जीवन में लगाना।"),
        source = "authored",
    ),
    "मूल्य — बुद्धि और ज्ञान का सही उपयोग" to Lesson(
        explanation = "ज्ञान एक हथियार है — इसका उपयोग निर्माण के लिए हो, न विनाश के लिए। विद्या विनय देती है (Vidya gives humility)। ज्ञानी व्यक्ति जितना अधिक जानता है, उतना ही महसूस करता है कि और जानना है। अहंकार ज्ञान का सबसे बड़ा दुश्मन है।",
        example = "न्यूटन: 'मैं समुद्र के किनारे खेलने वाले बच्चे जैसा हूँ — जो कभी-कभी एक सुंदर कंकड़ पाता है, पर ज्ञान का विशाल समुद्र अभी अन्वेषित नहीं।' — यही ज्ञान की विनम्रता है।",
        keyPoints = listOf("ज्ञान का उपयोग = निर्माण, न विनाश।", "विद्या विनय देती है — ज्ञानी विनम्र होता है।", "अहंकार = ज्ञान का दुश्मन।", "न्यूटन का उदाहरण: जितना जानो, उतना महसूस करो — और जानना है।"),
        source = "authored",
    ),
    "दिव्यांगता और समावेश — सम्मान की दृष्टि" to Lesson(
        explanation = "दिव्यांग = दिव्य अंग वाला — यह सम्मानजनक शब्द है। हर व्यक्ति किसी न किसी क्षेत्र में सक्षम है। समावेशी (inclusive) समाज वह है जहाँ हर व्यक्ति को उसकी क्षमता के अनुसार अवसर मिले। 'सुनीता की पहिया कुर्सी' यही दिखाती है।",
        example = "Stephen Hawking — सारे शरीर की गति खो दी, पर दिमाग से ब्रह्मांड के सबसे जटिल सिद्धांत दिए। Helen Keller — न देख सकती थीं, न सुन सकती थीं — फिर भी लेखिका, वक्ता, और प्रेरणास्रोत बनीं।",
        keyPoints = listOf("दिव्यांग = दिव्य अंग वाला — सम्मानजनक शब्द।", "हर व्यक्ति किसी न किसी में सक्षम।", "समावेशी समाज: हर किसी के लिए समान अवसर।", "Hawking, Keller — दिव्यांगता से बड़ी उपलब्धियाँ।"),
        source = "authored",
    ),
    "सुनीता का साहस और आत्मविश्वास" to Lesson(
        explanation = "आत्मविश्वास (self-confidence) = अपनी क्षमताओं पर भरोसा। साहस (courage) = बाधाओं के बावजूद आगे बढ़ना। सुनीता पहिया कुर्सी पर है — पर वह स्कूल जाती है, दोस्त बनाती है, खेलती है। उसकी सीमा उसकी गतिशीलता है, सोचने और महसूस करने की नहीं।",
        example = "असली जीवन में: Arunima Sinha — एक पैर खोने के बाद Mount Everest फतह किया। पहिया कुर्सी पर रहने वाले एथलीट पैरालंपिक में स्वर्ण जीतते हैं।",
        keyPoints = listOf("आत्मविश्वास = अपनी क्षमताओं पर भरोसा।", "साहस = बाधाओं के बावजूद आगे।", "सुनीता: शरीर की सीमा ≠ मन की सीमा।", "Arunima Sinha — एक पैर खोकर Everest।"),
        source = "authored",
    ),
    "समाज की ज़िम्मेदारी — सबके लिए सुविधा" to Lesson(
        explanation = "Universal Design — सभी के लिए काम करने वाले डिज़ाइन। रैंप: पहिया कुर्सी + घुमक्कड़ + बुज़ुर्ग — सभी के लिए। Braille: नेत्रहीनों के लिए लिपि। Sign language: बधिरों की भाषा। Audio books: नेत्रहीनों के लिए। समाज तब मज़बूत होता है जब हर सदस्य शामिल हो।",
        example = "दिल्ली मेट्रो में: रैंप, लिफ्ट, Braille संकेत, विशेष सीटें — यह Universal Design का उदाहरण है। हर व्यक्ति मेट्रो का उपयोग कर सकता है।",
        keyPoints = listOf("Universal Design = सभी के लिए समान पहुँच।", "रैंप, Braille, sign language — समावेशी सुविधाएँ।", "RTE 2009 = सभी बच्चों को निःशुल्क शिक्षा।", "समाज तब मज़बूत जब सभी शामिल हों।"),
        source = "authored",
    ),
    "संवेदनशील भाषा — सम्मानजनक शब्द" to Lesson(
        explanation = "भाषा सोच बनाती है — और सोच भाषा। 'लंगड़ा, अंधा, गूँगा' — ये शब्द व्यक्ति को उसकी कमज़ोरी से पहचानते हैं। 'दिव्यांग, नेत्रहीन, वाक्-बाधित' — ये सम्मानजनक शब्द हैं जो व्यक्ति की गरिमा बनाए रखते हैं।",
        example = "Person-first language: 'वह बच्चा जो पहिया कुर्सी पर है' — न कि 'पहिया कुर्सी वाला बच्चा।' इससे पहले व्यक्ति है, बाद में स्थिति।",
        keyPoints = listOf("संवेदनशील भाषा = व्यक्ति की गरिमा बनाए रखना।", "Person-first language: पहले व्यक्ति, फिर स्थिति।", "दिव्यांग, नेत्रहीन, वाक्-बाधित — सम्मानजनक शब्द।", "भाषा से सोच बनती है — सावधान रहें।"),
        source = "authored",
    ),
    "मूल्य — हिम्मत, दोस्ती, और समानता" to Lesson(
        explanation = "हिम्मत, दोस्ती, और समानता — तीन मूल्य जो 'सुनीता की पहिया कुर्सी' का सार हैं। हिम्मत: बाधाओं को पार करना। दोस्ती: बिना भेदभाव के साथ देना। समानता: हर व्यक्ति को समान अवसर। ये तीनों मिलकर एक न्यायपूर्ण समाज बनाते हैं।",
        example = "सुनीता की दोस्त उसे wheelchair push नहीं करती — उसे खुद करने देती है। यही सच्ची मदद है: स्वतंत्रता देना, न निर्भरता बढ़ाना।",
        keyPoints = listOf("हिम्मत = बाधाओं के बावजूद आगे।", "सच्ची दोस्ती = स्वतंत्रता देना, निर्भरता नहीं।", "समानता = समान अवसर, न समान परिणाम।", "इन तीन मूल्यों से न्यायपूर्ण समाज बनता है।"),
        source = "authored",
    ),
    "पक्षियों का संसार — हुदहुद की विशेषताएँ" to Lesson(
        explanation = "हुदहुद (Hoopoe, Upupa epops) एक सुंदर पक्षी है। पहचान: नारंगी-भूरा रंग, काली-सफ़ेद धारियाँ, सिर पर सुंदर कलगी। आवाज़: 'हूप-हूप-हूप' (इसीलिए नाम हुदहुद)। भारत, यूरोप, एशिया, अफ्रीका में पाया जाता है।",
        example = "हुदहुद की कलगी इसे अन्य सभी पक्षियों से अलग बनाती है। जब यह अपनी कलगी फैलाता है — यह एक मुकुट (crown) जैसी दिखती है। इसीलिए इसे 'राजा पक्षी' भी कहते हैं।",
        keyPoints = listOf("हुदहुद: नारंगी-भूरा रंग, काली-सफ़ेद धारियाँ, कलगी।", "आवाज़: 'हूप-हूप' — इसीलिए नाम हुदहुद।", "इज़राइल का राष्ट्रीय पक्षी।", "भारत, यूरोप, एशिया, अफ्रीका में पाया जाता है।"),
        source = "authored",
    ),
    "सुलेमान और हुदहुद — लोककथा का संदर्भ" to Lesson(
        explanation = "कुरान में हुदहुद (Hoopoe) का उल्लेख है — सुलेमान (Prophet Solomon) के दूत के रूप में। सुलेमान को पक्षियों की भाषा समझने का वरदान था। हुदहुद सबा की रानी बिलकीस का संदेश लाया। यह कथा हुदहुद को बुद्धिमान और विश्वसनीय दूत के रूप में स्थापित करती है।",
        example = "साहित्य में हुदहुद: फ़रीदुद्दीन अत्तार की 'मंतिक-उत-तैर' (पक्षियों की सभा) में हुदहुद पथ-प्रदर्शक है। यह अरबी-फ़ारसी साहित्य की सबसे प्रसिद्ध रचनाओं में एक है।",
        keyPoints = listOf("कुरान में हुदहुद = सुलेमान का दूत।", "सुलेमान = पक्षियों की भाषा जानने वाले पैगंबर।", "अत्तार की 'मंतिक-उत-तैर' में हुदहुद = पथ-प्रदर्शक।", "साहित्य में हुदहुद = बुद्धि, संदेश, और मार्गदर्शन का प्रतीक।"),
        source = "authored",
    ),
    "पक्षी-संरक्षण — महत्त्व और उपाय" to Lesson(
        explanation = "पक्षी पारिस्थितिकी तंत्र के आधार हैं। वे: परागण करते हैं, कीट खाते हैं, बीज फैलाते हैं। भारत में 1300+ प्रजातियाँ — दुनिया के 13%। ख़तरे: जंगल कटाई, कीटनाशक, शहरीकरण, अवैध शिकार।",
        example = "Salim Ali — भारत के 'Bird Man' — पूरे जीवन पक्षियों का अध्ययन किया। उनकी 'Book of Indian Birds' आज भी मानक संदर्भ है। उनके कारण कई पक्षी प्रजातियाँ बचाई गईं।",
        keyPoints = listOf("भारत में 1300+ पक्षी प्रजातियाँ।", "पक्षी: परागण + कीट-नियंत्रण + बीज-प्रसार।", "Salim Ali — भारत के Bird Man।", "पक्षी बचाने के लिए: पेड़ लगाएँ, कीटनाशक कम करें।"),
        source = "authored",
    ),
    "वर्णनात्मक कविता — भाषा-सौंदर्य" to Lesson(
        explanation = "वर्णनात्मक कविता में किसी विषय का विस्तृत, चित्रात्मक वर्णन होता है। भाषा-सौंदर्य = शब्दों का ऐसा चयन जो चित्र खींचे। उपमा, रूपक, अनुप्रास (alliteration) — ये अलंकार भाषा को सुंदर बनाते हैं।",
        example = "हुदहुद कविता: 'नारंगी पंख, काली धारियाँ / सिर पर मुकुट कलगी की।' — इन दो पंक्तियों में पक्षी का पूरा चित्र खिंच गया। यही भाषा-सौंदर्य है।",
        keyPoints = listOf("वर्णनात्मक कविता = चित्रात्मक भाषा में वर्णन।", "भाषा-सौंदर्य: उपमा, रूपक, अनुप्रास।", "अनुप्रास = एक ही व्यंजन की पुनरावृत्ति: 'चारु चंद्र की चंचल किरणें।'", "अच्छे शब्द-चयन से बिना चित्र के दृश्य दिखता है।"),
        source = "authored",
    ),
    "शब्द-भंडार — पक्षियों और प्रकृति के शब्द" to Lesson(
        explanation = "पक्षी के हिंदी पर्याय: पक्षी = खग, विहग, पखेरू, पंछी। घोंसला = नीड़, नीड। पंख = पर, डैना। चोंच = चंचु। कलरव = पक्षियों की मधुर बोली। उड़ान = पर्यटन, उड्डयन। प्रकृति शब्द: वन = जंगल, अरण्य। पर्वत = गिरि, शैल।",
        example = "कविता में: 'नभ में खग उड़े, वन में नीड़ बनाए।' यह 'आसमान में पक्षी उड़े, जंगल में घोंसला बनाया' से अधिक काव्यात्मक है।",
        keyPoints = listOf("पक्षी के पर्याय: खग, विहग, पखेरू।", "घोंसला के पर्याय: नीड़, नीड।", "पंख के पर्याय: पर, डैना, पक्ष।", "कलरव = पक्षियों की मधुर बोली।"),
        source = "authored",
    ),
    "हास्य कविता — शब्द-खेल और व्यंग्य" to Lesson(
        explanation = "'मुफ़्त ही मुफ़्त' कविता लालच पर हास्यपूर्ण व्यंग्य है। हास्य कविता में: हल्की भाषा, अतिशयोक्ति, और व्यंग्य होता है। जब कोई 'मुफ़्त' सुनता है — उसकी आँखें चमकती हैं, पर अक्सर ठगाई होती है।",
        example = "'मुफ़्त ही मुफ़्त' — एक के साथ एक मुफ़्त, फिर दो मुफ़्त, फिर सब मुफ़्त... पर अंत में? — सब ठगी। यह आज के विज्ञापनों पर भी उतना ही लागू होता है।",
        keyPoints = listOf("हास्य कविता: हल्की भाषा + अतिशयोक्ति + व्यंग्य।", "'मुफ़्त' शब्द लालच का प्रतीक।", "कविता आज भी प्रासंगिक: ऑनलाइन ऑफर, विज्ञापन।", "हास्य से गंभीर बात कहना — व्यंग्य की शक्ति।"),
        source = "authored",
    ),
    "लालच और उसके परिणाम — नैतिक पाठ" to Lesson(
        explanation = "लालच (greed) एक अतृप्त इच्छा है — जितना मिले उतना कम। लालच के परिणाम: धोखे में पड़ना, जो है वह भी खोना, विश्वास खोना। भारतीय साहित्य में लालच का हमेशा नकारात्मक परिणाम दिखाया गया है।",
        example = "सोने का अंडा देने वाली मुर्गी: किसान को एक-एक अंडा मिलता था — लालच में मुर्गी काट दी — एक भी नहीं मिला। यही लालच का परिणाम है।",
        keyPoints = listOf("लालच = अतृप्त, बढ़ती इच्छा।", "लालच का परिणाम: धोखा, हानि, अकेलापन।", "सोने की मुर्गी की कहानी = लालच का क्लासिक उदाहरण।", "संतोष = खुशी का सबसे छोटा रास्ता।"),
        source = "authored",
    ),
    "विज्ञापन और भ्रामक दावे — समझदारी" to Lesson(
        explanation = "विज्ञापन (advertisement) हमें कुछ खरीदने के लिए प्रेरित करते हैं। भ्रामक दावे: '100% मुफ़्त', 'जादुई असर', 'गारंटीड परिणाम'। स्मार्ट उपभोक्ता (consumer) बनने के लिए: ज़रूरत जाँचो, गुणवत्ता देखो, मूल्य तुलना करो।",
        example = "'Buy 1 Get 1 Free' — पर क्या उस चीज़ की ज़रूरत है? अगर नहीं, तो 1 खरीदकर 1 मुफ़्त — पैसे बर्बाद। स्मार्ट उपभोक्ता पहले सोचता है।",
        keyPoints = listOf("भ्रामक विज्ञापन: '100% मुफ़्त', 'जादुई असर' — सावधान।", "स्मार्ट उपभोक्ता: ज़रूरत → गुणवत्ता → मूल्य।", "FOMO (fear of missing out) — विज्ञापन यही करते हैं।", "BIS hallmark, FSSAI — गुणवत्ता की जाँच के मानक।"),
        source = "authored",
    ),
    "कविता में संख्या और गणना — मज़ेदार गणित" to Lesson(
        explanation = "कविता में संख्याएँ हास्य और अतिशयोक्ति के लिए आती हैं। 'मुफ़्त ही मुफ़्त' में बढ़ती संख्याएँ — एक, दो, दस, सौ, हज़ार — लालच की असीमित प्रकृति दर्शाती हैं। गणित और साहित्य मिलकर अच्छी कविता बनाते हैं।",
        example = "कविता में गणना: 'एक मुफ़्त, दो मुफ़्त, दस मुफ़्त, सौ मुफ़्त... सब मुफ़्त!' — यह बढ़ती गणना हास्यास्पद और व्यंग्यात्मक दोनों है।",
        keyPoints = listOf("कविता में संख्याएँ: हास्य + अतिशयोक्ति।", "बढ़ती संख्या = लालच की बढ़ती प्रकृति।", "हिंदी गिनती: एक, दो...दस...सौ...हज़ार...लाख।", "गणित + साहित्य = रोचक और यादगार पाठ।"),
        source = "authored",
    ),
    "मूल्य — लालच बुरी बला" to Lesson(
        explanation = "'लालच बुरी बला है' — यह भारत की सबसे प्रसिद्ध कहावतों में एक। बला = बुरी चीज़। लालच हमेशा असंतोष, धोखे, और अंततः हानि की ओर ले जाता है। संतोष की दवा सबसे सस्ती और सबसे प्रभावी है।",
        example = "'मुफ़्त ही मुफ़्त' कविता का संदेश: जो मुफ़्त मिल रहा है वह असल में मुफ़्त नहीं — कहीं न कहीं उसकी क़ीमत चुकानी पड़ती है।",
        keyPoints = listOf("'लालच बुरी बला है' — सबसे प्रसिद्ध हिंदी कहावत।", "लालच → असंतोष → धोखा → हानि।", "संतोष = सबसे छोटी, सबसे सुखी जीवन-दृष्टि।", "'मुफ़्त' कभी सच में मुफ़्त नहीं होता।"),
        source = "authored",
    ),
    // ── End of Class 4 Hindi authored lessons ────────────────────────
    // ── Class 4 EVS authored lessons (NCERT Looking Around Class 4) ──
    "How Children Get to School — Different Means of Transport" to Lesson(
        explanation = "How children get to school reveals everything about their geography and community. In big cities, children travel by school bus, auto-rickshaw, metro, or are dropped by parents in cars. In villages near rivers, children cross in small boats — some paddling themselves from age 6. In the hills of Uttarakhand and Himachal Pradesh, children walk 5–10 km on steep mountain paths, sometimes crossing rope bridges suspended over gorges. In the Sundarbans, children board boats through mangrove channels. In the flatlands of UP and Bihar, the most common mode is walking or cycling on dirt tracks. Each journey reflects the child's environment and the resources of the community.",
        example = "The NCERT chapter 'Going to School' shows children from different parts of India: Aditya from Jammu crosses a log bridge; Gilte from Meghalaya uses a root bridge; Kali from Maharashtra crosses a river in a basket-boat; Ankita uses a train. Same destination, completely different journeys. This diversity is India's reality.",
        keyPoints = listOf("Children's school commute reflects their local geography and community resources.", "Hilly areas: long walks, rope bridges; river areas: boats; cities: buses, autos, metro.", "India has extraordinary diversity in how children reach school.", "Every journey — however difficult — reflects a child's determination to learn."),
        source = "authored",
    ),
    "Roads and Paths — City, Village, Hill, and River Crossings" to Lesson(
        explanation = "Roads and paths connect communities to the world. CITY ROADS: wide, paved, with footpaths, traffic signals, and lane markings — designed for high volumes of vehicles and pedestrians. VILLAGE ROADS: often unpaved (kutcha), narrow, and flood seasonally in monsoon. HILL ROADS: narrow, winding, built by cutting into mountain sides — one landslide can isolate a community for days. JUNGLE PATHS: narrow trails through forest used by tribal communities and forest dwellers. RIVER CROSSINGS: where no bridge exists, people wade (if shallow), use boats, bamboo rafts, or rope-and-pulley contraptions. The quality of roads directly determines access to schools, hospitals, and markets — road connectivity is a development indicator.",
        example = "Before a bridge was built over the Narmada in a remote MP district, children had to swim across with their bags on their heads during dry season. In monsoon they couldn't go at all. When the bridge opened, school attendance in surrounding villages rose by 40%. A simple road or bridge can transform lives — it is not just infrastructure, it is opportunity.",
        keyPoints = listOf("City roads: paved, wide, signalled; village roads: unpaved, narrow, flood-prone.", "Hill roads wind around mountains; jungle paths serve tribal communities.", "River crossings without bridges use boats, rafts, or rope-pulley systems.", "Road quality determines access to education, health, and markets — it is a development indicator."),
        source = "authored",
    ),
    "Bridges — Why We Need Them and How They Are Built" to Lesson(
        explanation = "A BRIDGE is a structure that spans a gap — over a river, valley, road, or railway — to allow safe passage. TYPES: BEAM BRIDGE: simplest type — a horizontal beam supported at two ends (used for small spans). ARCH BRIDGE: curved arch carries load to two abutments — ancient Romans built these; many still stand. SUSPENSION BRIDGE: road deck hangs from thick steel cables draped over tall towers — can span very long distances (e.g., Mumbai's Bandra-Worli Sea Link). CABLE-STAYED BRIDGE: deck is supported by cables attached directly to towers (simpler than suspension). TRUSS BRIDGE: triangular framework of beams — very strong, used in railway bridges. ROOT BRIDGES: natural living bridges grown from tree roots over centuries, found in Meghalaya.",
        example = "Meghalaya's living root bridges are biological engineering masterpieces. The Khasi people guide the aerial roots of rubber fig trees across streams using bamboo scaffolding. After 10–15 years the roots fuse and form a natural bridge strong enough for 50 people. These bridges last hundreds of years, get stronger with age, and require no concrete or steel — they are a sustainable infrastructure solution rooted in indigenous knowledge.",
        keyPoints = listOf("Bridges span rivers, valleys, and roads to connect communities.", "Types: beam (simple), arch (ancient), suspension (long-span cables), truss (railway).", "Meghalaya's living root bridges are grown from tree roots — sustainable and centuries old.", "Bridges are critical infrastructure — they determine whether a community is connected or isolated."),
        source = "authored",
    ),
    "Road Safety Rules for Children" to Lesson(
        explanation = "India has one of the world's highest road accident rates — road safety is literally a life-saving skill. PEDESTRIAN RULES: always use the footpath; cross only at zebra crossings or pedestrian signals; look RIGHT, LEFT, then RIGHT again before crossing; never use a phone while crossing. CYCLING RULES: ride on the left side of the road; use hand signals when turning; wear a helmet; use reflectors at night. PASSENGER RULES: always wear a seatbelt in a car; don't put hands or head out of windows; wear a helmet when on a motorcycle. AT A TRAFFIC LIGHT: Red = STOP; Yellow = READY (do not proceed yet); Green = GO. The HIGHWAY CODE and Motor Vehicles Act make many of these rules legally mandatory.",
        example = "Zebra crossings exist at most city intersections — white stripes painted on the road. When the pedestrian light turns green, walk briskly across (don't run, but don't dawdle). If there is no traffic light, make eye contact with drivers before stepping off the curb. Never assume a vehicle has seen you — assume it has not, and act accordingly. This one attitude — defensive pedestrianism — prevents most pedestrian accidents.",
        keyPoints = listOf("Always use footpaths; cross only at zebra crossings or pedestrian signals.", "Traffic signals: Red = stop; Yellow = wait; Green = go.", "Wear seatbelts in cars; helmets on bicycles and motorcycles.", "Look RIGHT, LEFT, RIGHT before crossing a road without a signal."),
        source = "authored",
    ),
    "Our School — Rules, Rights, and Responsibilities" to Lesson(
        explanation = "Every child in India has a FUNDAMENTAL RIGHT to free and compulsory education from age 6 to 14, guaranteed by the RIGHT TO EDUCATION ACT (2009) and Article 21A of the Constitution. Schools have RULES that protect this right for everyone: be on time, complete assignments, respect classmates and teachers, maintain cleanliness, no bullying. But rights come with RESPONSIBILITIES: just as you have the right to learn without disruption, every classmate has the same right — your responsibility is to ensure your behaviour doesn't deny someone else their right to learn. Schools also have CHILD RIGHTS: to safety, to be heard, to freedom from corporal punishment, and to a non-discriminatory environment.",
        example = "A simple classroom scenario: a student monopolises the teacher's time with unnecessary questions, leaving others without help. The student has the right to ask questions, but the responsibility is to ask during appropriate times so all students get attention. Rights and responsibilities are two sides of the same coin — understanding this is the foundation of good citizenship.",
        keyPoints = listOf("Right to Education Act (2009): free and compulsory education for ages 6–14.", "School rules protect every student's right to learn in a safe, orderly environment.", "Rights come with responsibilities — your right ends where another's begins.", "Schools must be free of bullying, discrimination, and corporal punishment."),
        source = "authored",
    ),
    "How Animals Hear — Ears of Different Animals" to Lesson(
        explanation = "Hearing is a crucial survival sense for animals — to detect predators, prey, mates, and communicate. Different animals have evolved dramatically different hearing organs. MAMMALS (dogs, deer, bats): have external ear pinnae that can swivel independently to locate sound direction. ELEPHANTS: can hear infrasound (very low frequency rumbles) over tens of kilometres through the ground, using their feet as receptors. BATS: emit ultrasonic pulses and interpret the echoes to map surroundings in total darkness — echolocation. SNAKES: have no external ears; they detect vibrations through their jawbone pressed to the ground. FISH: sense pressure waves in water through a lateral line system along their body. INSECTS (crickets): have ears on their legs! The cricket's tympanic membrane is on its forelegs.",
        example = "Bat echolocation is so precise that bats can catch a flying moth in complete darkness, detect a wire 1mm thick, and avoid obstacles while flying at 60 km/h. They emit 20–200 ultrasonic pulses per second and interpret the returning echoes — an organic sonar system. Human-made submarine sonar is modelled on the same principle. Nature invented it 50 million years before we did.",
        keyPoints = listOf("Mammals have external ear pinnae that swivel to locate sound direction.", "Bats use echolocation — ultrasonic pulses + echo interpretation.", "Snakes detect ground vibrations through their jawbone (no external ears).", "Insects like crickets have ears on their forelegs; fish use the lateral line system."),
        source = "authored",
    ),
    "How We Use Our Ears — Listening and Communication" to Lesson(
        explanation = "Ears do two crucial things: HEAR (the physical detection of sound waves) and LISTEN (the cognitive processing and understanding of those sounds). HEARING is involuntary — it happens automatically. LISTENING is active — it requires attention, focus, and effort. Good listening is one of the most important life skills: understanding instructions, learning from teachers, empathising with others, and avoiding misunderstandings all require active listening. Ears also contribute to BALANCE — the semicircular canals in the inner ear detect head movement and help maintain balance. When this system is disturbed (e.g., by illness or spinning), we feel dizzy.",
        example = "Doctors say 'listening' is the most undervalued diagnostic skill. By listening to a patient's heart through a stethoscope, doctors can detect irregular heartbeats, leaky valves, or fluid in the lungs without any technology other than the amplified sound. Similarly, a good farmer 'listens' to the wind, animals, and rain for weather cues — active listening to nature is a survival skill.",
        keyPoints = listOf("Hearing = physical detection; Listening = active, cognitive processing.", "Active listening requires focus, attention, and the desire to understand.", "Inner ear's semicircular canals detect head movement — vital for balance.", "Good listening is a life skill: essential for learning, empathy, and communication."),
        source = "authored",
    ),
    "Sounds in Our Environment — Natural and Man-made" to Lesson(
        explanation = "Our sonic environment is a mix of NATURAL SOUNDS (birdsong, rain, thunder, river flow, wind in trees, animal calls) and MAN-MADE SOUNDS (traffic, music, construction, machinery, fireworks). Natural sounds are part of the soundscape ecosystems depend on — animals use sounds to communicate, attract mates, warn of predators, and navigate. MAN-MADE NOISE disrupts these natural signals: city noise pollution causes birds to change their singing frequency, bats struggle to echolocate, and marine mammals suffer from shipping noise. For humans, exposure to a variety of natural sounds is psychologically restorative — studies show that listening to birdsong or a flowing river reduces stress hormones. The quality of our sonic environment deeply affects our health and wellbeing.",
        example = "A village soundscape at dawn: roosters, wind in paddy fields, temple bells, birdsong. A city soundscape at dawn: traffic, construction, horns, announcements. Studies show that people waking to natural sounds report lower stress levels and better mood than those waking to urban noise. This is why parks, forests, and quiet spaces in cities are so valuable — they provide acoustic relief.",
        keyPoints = listOf("Natural sounds: birdsong, rain, river, thunder — part of ecosystems' communication systems.", "Man-made noise disrupts animal communication — birds change song frequency, marine mammals disoriented.", "Natural soundscapes reduce stress and improve wellbeing for humans.", "Protecting quiet spaces in cities is an environmental and public health priority."),
        source = "authored",
    ),
    "Protecting Our Ears — Noise Pollution and Deafness" to Lesson(
        explanation = "Sound is measured in DECIBELS (dB). Safe level: 0–70 dB. Prolonged exposure above 85 dB causes damage; above 120 dB can cause immediate harm. Common levels: whisper = 30 dB, conversation = 60 dB, city traffic = 85 dB, motorcycle = 100 dB, firecracker (close range) = 140 dB. How noise damages hearing: tiny hair cells in the cochlea (inner ear) convert sound vibrations to nerve signals. Very loud sounds physically break these hair cells — they do not regenerate. The result is permanent, progressive hearing loss. PREVENTION: use earplugs/earmuffs in noisy environments; keep headphone volume below 60% and take breaks; avoid prolonged exposure to traffic or construction noise; use noise-cancelling headphones instead of raising volume.",
        example = "Many young people today develop hearing loss earlier than previous generations because of earphones. The '60-60 rule' recommended by audiologists: never exceed 60% volume, and use earphones for no more than 60 minutes without a break. A simple habit change that prevents irreversible hearing damage.",
        keyPoints = listOf("Decibels (dB) measure sound — prolonged exposure above 85 dB damages hearing.", "Cochlear hair cells (broken by loud sounds) do not regenerate — damage is permanent.", "Prevention: earplugs in noisy settings; 60-60 rule for headphones (60% volume, 60-min breaks).", "Fireworks at close range (140 dB) can cause immediate hearing damage."),
        source = "authored",
    ),
    "Sign Language and Communication Without Sound" to Lesson(
        explanation = "Language is not only spoken — humans communicate through signs, symbols, writing, gestures, and touch. SIGN LANGUAGE is a complete, natural language using hand shapes, movement, location, and facial expressions — it has grammar, vocabulary, and the ability to express any concept. INDIAN SIGN LANGUAGE (ISL) is used by approximately 63 lakh (6.3 million) Deaf people in India. BRAILLE was invented by Louis Braille (who was blind from age 3) in 1824 — a system of raised dots read by touch, enabling blind people to read independently. In addition, many forms of non-verbal communication are universal: a smile, a frown, waving, pointing, nodding — these cross language barriers. Recognising that communication has many modes is the first step towards an inclusive society.",
        example = "ISL has regional variations — like spoken languages in India. A sign used in Mumbai may differ from the same concept signed in Chennai. The government of India officially recognised ISL in 2017 and established the Indian Sign Language Research and Training Centre (ISLRTC) to document and promote it. Many Indian TV channels now provide ISL interpretation. This is inclusion in action.",
        keyPoints = listOf("Sign languages are complete natural languages with grammar, vocabulary, and nuance.", "ISL is used by ~63 lakh Deaf Indians; it has regional dialects just like spoken languages.", "Braille (raised dot patterns) enables blind people to read and write.", "Non-verbal communication (gestures, expressions) is universal — it crosses language barriers."),
        source = "authored",
    ),
    "Elephants — Social Animals and Their Family Structure" to Lesson(
        explanation = "Elephants (African and Asian) are among the most socially complex animals on Earth. They live in tight family groups of 10–20 individuals, all female and their offspring, led by the MATRIARCH — the oldest, most experienced female. The matriarch makes critical decisions: where to find water in drought, which route avoids predators, when to stop and rest. Her life experience — stored as memory over 60–70 years — is the herd's survival manual. ADULT MALES (bulls) leave the herd at adolescence (12–15 years) and live alone or in loose bachelor groups, rejoining herds only to mate. Elephant calves are born after a 22-month pregnancy — the longest of any land animal — and are cared for by the entire herd, not just the mother.",
        example = "In drought years in Kenya, elephant herds have been observed walking dozens of kilometres to waterholes that younger elephants had never visited — led by the matriarch who remembered those waterholes from a drought 30 years earlier. When the matriarch dies (often to poachers), the herd loses that irreplaceable memory bank. Studies show herds without matriarchs make worse navigation decisions, suggesting her role is genuinely irreplaceable.",
        keyPoints = listOf("Elephant herds are family groups of females and calves, led by the oldest female matriarch.", "The matriarch's memory of food, water, and danger routes is the herd's survival knowledge.", "Male elephants leave the herd at adolescence; live alone or in bachelor groups.", "Calves born after 22-month pregnancy are raised by the whole herd — cooperative parenting."),
        source = "authored",
    ),
    "Elephant Behaviour — How Elephants Communicate and Play" to Lesson(
        explanation = "Elephants communicate in remarkably complex ways. VOCALLY: they rumble, trumpet, roar, and chirp — each with distinct meaning. INFRASOUND: rumbles at frequencies below 20 Hz (inaudible to humans) travel 10+ km through ground and air, allowing herds separated by forest to communicate. CHEMICAL: elephants use scent glands (near the eye, between ear and eye in musth males) and detect chemical signals through touch and smell with their trunk. TOUCH: elephant greeting involves touching faces and putting trunks in each other's mouths — a sign of deep trust. PLAY: young elephants wrestle, chase, splash in mud and water, and play with objects — play builds social bonds and physical skills. Elephant play closely resembles human children's play in its social and developmental function.",
        example = "Researchers played a recorded call of a deceased matriarch to her herd years after her death. The herd immediately stopped, became alert, and searched — they recognised her voice and responded with distress calls. This extraordinary experiment showed elephants have both long-term voice memory and a grieving process for lost family members.",
        keyPoints = listOf("Elephants communicate via rumbles, trumpets, and infrasound (travels 10+ km).", "Chemical signals (scent glands) and touch (trunk to mouth) are deep trust signals.", "Play in young elephants develops social bonds and physical coordination.", "Elephants have long-term memory of family members' voices — and demonstrate mourning behaviours."),
        source = "authored",
    ),
    "What Elephants Eat and How Much — Diet and Feeding" to Lesson(
        explanation = "Asian elephants are MEGA-HERBIVORES — they eat up to 150 kg of vegetation per day. Diet includes: grasses, leaves, bark, roots, fruits, and crops. They spend 16–18 hours per day feeding. WATER: drink 150–200 litres per day; use their trunk to suck water and spray it into their mouth. Elephants are ECOSYSTEM ENGINEERS: their feeding habits shape their entire habitat. By uprooting small trees, they create clearings that allow grasslands to flourish; by dispersing seeds in their dung (up to 50 km from the source), they are the primary dispersers of large tropical seeds; by digging for water with their tusks in dry riverbeds, they create water holes used by dozens of other species.",
        example = "When an elephant dies in a forest, its decomposing body becomes a habitat — insects, scavengers, vultures, and eventually bacteria break it down over months. The nutrients release into the soil, creating a 'nutrient hot-spot' that promotes plant growth. Even in death, an elephant engineers its ecosystem. This is why conservationists say 'if you save the elephant, you save the forest.'",
        keyPoints = listOf("Elephants eat up to 150 kg of vegetation and drink 150–200 litres of water daily.", "They spend 16–18 hours per day foraging — eating is their primary activity.", "Ecosystem engineers: create clearings, disperse seeds in dung, dig water holes for other animals.", "Their massive appetite and movement patterns shape the entire ecology of their habitat."),
        source = "authored",
    ),
    "Elephants in the Wild vs. in Captivity" to Lesson(
        explanation = "Wild elephants roam home ranges of 2,000–10,000 km², walking up to 50+ km per day. They have complex social lives, make daily decisions, and express the full range of their intelligence and emotion. CAPTIVE ELEPHANTS (temples, zoos, logging camps): live in dramatically reduced spaces, are often chained, isolated from normal social structure, controlled through pain-based training (the ankus hook), and fed a fraction of their natural diet. Consequences of captivity: stereotypic behaviours (repetitive swaying, head-bobbing) — signs of psychological distress; foot and joint problems from standing on hard surfaces; reduced lifespan (captive Asian elephants live ~35–40 years vs. 60–70 in the wild). India has ~3,500 captive elephants — their welfare is governed by the Wildlife (Protection) Act, but enforcement is uneven.",
        example = "Kerala temple festivals use elaborately decorated captive elephants in processions — a centuries-old tradition. However, footage of these elephants swaying rhythmically or showing sudden aggression has raised serious welfare questions. In 2021, the Kerala government began a health registry for temple elephants and mandated veterinary checks. This is the tension between cultural tradition and animal welfare — a complex ethical question without easy answers.",
        keyPoints = listOf("Wild elephants roam up to 50+ km daily across thousands of km² home ranges.", "Captive elephants suffer: restricted space, chain tethering, social isolation, psychological distress.", "Stereotypic behaviours (swaying, head-bobbing) in captive elephants indicate severe stress.", "India has ~3,500 captive elephants; their welfare is an ongoing ethical and legal concern."),
        source = "authored",
    ),
    "Protecting Elephants — Threats and Conservation" to Lesson(
        explanation = "The Asian elephant is ENDANGERED — about 50,000 remain globally, with 27,000–30,000 in India. THREATS: HABITAT LOSS — forests converted to farmland, plantations, roads, and railways fragment elephant ranges; HUMAN-ELEPHANT CONFLICT — elephants raiding crops cause farmer deaths, and retaliatory killings occur; POACHING — tusked males targeted for ivory; RAILWAY AND ROAD DEATHS. CONSERVATION: PROJECT ELEPHANT (1992) protects 30 elephant reserves across India; ELEPHANT CORRIDORS — strips of forest connecting reserves allow migration; COMMUNITY CO-EXISTENCE PROGRAMMES — early warning systems (alert farmers of approaching herds via SMS), crop protection methods, and compensation for losses reduce retaliatory killing. India hosts 60% of the world's Asian elephants — its conservation efforts are globally critical.",
        example = "The Nilgiri Biosphere Reserve in South India is home to the world's largest contiguous population of Asian elephants (~8,000). A network of forest corridors connects the elephant ranges across Tamil Nadu, Karnataka, and Kerala. When a new highway was built through the corridor, conservationists fought for underpasses — tunnels beneath the road — allowing elephants to cross safely. These underpasses have been used by hundreds of elephants annually, preventing road deaths.",
        keyPoints = listOf("Asian elephants: ~50,000 worldwide, ~27,000–30,000 in India — classified Endangered.", "Threats: habitat fragmentation, human-elephant conflict, ivory poaching, railway deaths.", "Project Elephant (1992) protects 30 reserves; elephant corridors connect fragmented habitats.", "India hosts 60% of Asia's elephants — its conservation choices affect the entire species."),
        source = "authored",
    ),
    "Amrita Devi and the Chipko of Khejri Trees" to Lesson(
        explanation = "In September 1730, in Khejarli village of Rajasthan, Maharaja Abhay Singh's men came to cut Khejri trees for lime to burn for a new palace. Amrita Devi Bishnoi, a devout woman of the Bishnoi community, hugged the trees to stop them being cut. The soldiers cut her down with the trees. Three of her daughters followed. Word spread — within hours, 363 Bishnoi men and women from 84 surrounding villages arrived to hug trees, and 363 of them were killed. When the Maharaja learned of the massacre, he stopped the cutting, apologised, and made all Bishnoi lands protected by royal decree. This event — 243 years before the modern Chipko movement of the 1970s — was the world's first recorded instance of non-violent environmental activism. Amrita Devi's sacrifice is commemorated by India's Amrita Devi Bishnoi National Award for Wildlife Conservation.",
        example = "The Bishnoi community around Jodhpur today still protects wildlife and trees with extraordinary dedication. They have rescued and nursed thousands of injured wild animals including black bucks, chinkara gazelles, and peacocks. When Bollywood actor Salman Khan was convicted of poaching blackbucks in Bishnoi community lands, the community's sustained legal fight over 20 years led to his conviction — justice for 290-year-old values.",
        keyPoints = listOf("1730: Amrita Devi and 363 Bishnois gave their lives protecting Khejri trees — world's first environmental martyrdom.", "The Bishnoi faith (est. 1485 by Guru Jambheshwar) forbids harming trees and animals as religious duty.", "Khejri (Prosopis cineraria) is the State Tree of Rajasthan — a desert lifeline for humans and livestock.", "Amrita Devi Bishnoi National Award (Government of India) honours wildlife conservation bravery."),
        source = "authored",
    ),
    "Why Trees Are Important — Environmental and Cultural Value" to Lesson(
        explanation = "Trees are the foundation of terrestrial life. ENVIRONMENTAL VALUE: produce oxygen and absorb CO₂ (a mature tree absorbs ~21 kg CO₂/year); prevent soil erosion by binding soil with roots; regulate the water cycle through transpiration (forests create their own rainfall); moderate temperature (cities with trees are 5–8°C cooler); provide habitat for thousands of species; prevent floods and landslides. ECONOMIC VALUE: timber, fruits, medicines, resins, rubber, and fuel are billion-dollar industries. CULTURAL VALUE in India: peepal tree is sacred to Hindus and Buddhists (the Bodhi tree under which the Buddha attained enlightenment is a peepal); banyan is India's national tree — a living hall; tulsi is worshipped in Hindu homes; neem is the 'village pharmacy.' Trees are not just resources — they are cultural and spiritual anchors.",
        example = "The Royal Botanical Gardens at Kew (UK) holds seeds of 40,000+ plant species in the Millennium Seed Bank — insurance against extinction. India's Navdanya movement by Vandana Shiva conserves traditional crop seed varieties on community seed banks. Both recognise the same truth: trees and plants hold irreplaceable biological and cultural heritage that once lost cannot be recovered.",
        keyPoints = listOf("Trees produce oxygen, absorb CO₂, prevent soil erosion, regulate water cycle, and cool cities.", "India's sacred trees: peepal (Hindu/Buddhist), banyan (national tree), tulsi (holy basil), neem (medicine).", "A mature tree absorbs ~21 kg of CO₂ per year and can provide habitat for 300+ species.", "Trees are cultural, spiritual, and economic assets — their loss is irreversible."),
        source = "authored",
    ),
    "Deforestation — Causes and Effects on Communities" to Lesson(
        explanation = "India has lost about 40% of its original forest cover since Independence. Causes: AGRICULTURE (converting forests to farmland); LOGGING (commercial timber — legal and illegal); MINING (coal, bauxite, iron ore often found under forests); INFRASTRUCTURE (roads, railways, dams, cities); FUELWOOD COLLECTION by the poorest communities who have no alternative. EFFECTS on communities: tribal and forest-dependent people lose their entire livelihood and culture when forests disappear; water springs dry up as tree roots no longer channel rainwater into aquifers; floods worsen; temperatures rise; medicinal plants are lost. The Adivasi (tribal) communities of central and northeastern India — estimated 100 million people — depend directly on forests for 50–90% of their daily needs.",
        example = "When the Narmada dam submerged forests in Madhya Pradesh, the Bhil tribal communities did not just lose homes — they lost the forest that was their pharmacy, grocery store, and cultural homeland. The Medha Patkar-led Narmada Bachao Andolan documented 30 years of struggle for rights and rehabilitation. The case shows that deforestation's human cost falls disproportionately on the poorest and most marginalised communities.",
        keyPoints = listOf("India has lost ~40% of original forest cover since Independence.", "Causes: agriculture, logging, mining, infrastructure, fuelwood collection.", "Forest-dependent Adivasi communities (100 million+) lose livelihood, water, and culture when forests go.", "Effects: springs dry up, floods worsen, temperature rises, medicinal plant knowledge is lost."),
        source = "authored",
    ),
    "How Communities Protect Forests — Traditional Conservation" to Lesson(
        explanation = "Long before government forest departments existed, communities across India had their own systems of forest conservation. SACRED GROVES (Dev Van, Orans, Kovils, Sarna): patches of forest never cut, considered the abode of deities. India has an estimated 100,000–150,000 sacred groves — many harbour rare and endangered species found nowhere else nearby. VAN PANCHAYATS (Uttarakhand): community forest councils that manage and protect local forests — have existed for over a century. JOHADS (Rajasthan): traditional earthen check dams built and maintained by communities to harvest rainwater. BISHNOI CONSERVATION: protecting blackbucks, peacocks, and khejri trees as religious practice. These systems work because communities depend on the forest and have direct incentive and authority to protect it — unlike distant government agencies.",
        example = "Mendha-Lekha village in Gadchiroli (Maharashtra) is a Gondi tribal community that successfully resisted commercial logging and forced government forest managers to recognise community forest rights under the Forest Rights Act 2006. They now manage their 1,800 hectare forest — and it is one of the healthiest in the district. Their bamboo harvest is sold at fair prices, income shared equally. Local ownership + local knowledge = effective conservation.",
        keyPoints = listOf("Sacred groves: forest patches protected for generations as religious tradition — house rare species.", "Van Panchayats give communities authority to manage local forests — older than government departments.", "Johads: Rajasthan's traditional rainwater harvesting earthen dams — community managed.", "Community-managed forests often outperform government-managed ones in biodiversity and health."),
        source = "authored",
    ),
    "Our Responsibility Towards Trees and Nature" to Lesson(
        explanation = "Environmental responsibility means recognising that we are PART of nature, not separate from it — and that our actions have consequences. Individual actions: plant trees and care for them until established; do not litter; use paper on both sides; buy local and seasonal food (reducing transport emissions); choose products with minimal packaging; say no to single-use plastics; report illegal tree cutting to the Forest Department. CITIZEN SCIENCE: individuals can contribute to conservation by recording bird sightings (eBird app), tree data (iNaturalist), or joining local conservation groups. The ENVIRONMENT PROTECTION ACT (1986) and FOREST CONSERVATION ACT (1980) are India's main laws protecting nature — citizens can file cases through the NATIONAL GREEN TRIBUNAL (NGT).",
        example = "The 'Isha Cauvery Calling' project aims to plant 242 crore (2.42 billion) trees in the Cauvery river basin to restore the river's water flow. Millions of ordinary citizens participated by paying ₹42 per sapling — collectively funding a massive ecological restoration. This project shows that environmental action is not only for governments and scientists — ordinary people's participation is both necessary and powerful.",
        keyPoints = listOf("Individual actions: plant trees, reduce waste, use less plastic, report illegal cutting.", "Citizen science (eBird, iNaturalist) allows everyone to contribute to scientific biodiversity data.", "Environment Protection Act (1986), Forest Conservation Act (1980), NGT are India's main environmental safeguards.", "Environmental responsibility stems from understanding our dependence on and belonging to nature."),
        source = "authored",
    ),
    "Life in a Beehive — Queen, Workers, and Drones" to Lesson(
        explanation = "A honey bee colony is a superorganism — 20,000–80,000 individual bees functioning as one coordinated unit. THE QUEEN: the only egg-layer; can live 3–5 years; lays up to 2,000 eggs per day; produces pheromones that regulate colony behaviour. WORKER BEES: all infertile females; comprise 99% of the hive; their role changes with age — first 3 weeks: nurse, builder, guard; after 3 weeks: forager. A worker bee lives only 6 weeks in summer (worn out from flying). DRONES: males; exist only to mate with a new queen from another colony; have no stinger; expelled by workers before winter. The hive is maintained at exactly 35°C (human body temperature) year-round — workers fan with wings in summer and huddle in winter. Communication: the famous WAGGLE DANCE — a forager bee performs a figure-eight dance that communicates the direction and distance of a food source relative to the sun.",
        example = "Karl von Frisch won the 1973 Nobel Prize for decoding the waggle dance. The angle of the dance relative to vertical indicates direction (the sun as reference point); the duration of the waggle run indicates distance (1 second = ~1 km). It is a symbolic communication system — essentially a language — in an insect with a brain the size of a sesame seed. This discovery fundamentally changed our understanding of animal cognition.",
        keyPoints = listOf("A hive has one queen (egg-layer), thousands of workers (all roles), and hundreds of drones (mate only).", "Worker bees change jobs with age: nurse → builder → guard → forager.", "Hive temperature maintained at exactly 35°C by fanning or clustering.", "Waggle dance communicates food direction and distance to hivemates — a true symbolic language."),
        source = "authored",
    ),
    "How Bees Make Honey — Nectar to Honey Process" to Lesson(
        explanation = "Honey production is a multi-stage biological process. NECTAR COLLECTION: forager bees visit flowers and suck nectar into a special organ called the honey stomach (separate from the digestive stomach). ENZYME ADDITION: in the honey stomach, enzymes (especially invertase) begin breaking down sucrose into simpler sugars (glucose and fructose). REGURGITATION AND PASSING: back at the hive, foragers pass nectar mouth-to-mouth to house bees, adding more enzymes with each transfer. EVAPORATION: bees fan the nectar with their wings in the open cells, evaporating moisture from ~80% to ~17%. CAPPING: when water content falls below 20%, bees seal the cell with a wax cap — preservation is complete. The entire process takes 1–3 weeks. One hive produces 10–60 kg of honey per year; a forager bee visits 50–100 flowers per foraging trip and makes only 1/12 teaspoon of honey in its entire lifetime.",
        example = "To make 1 kg of honey, bees fly approximately 150,000 km (nearly 4 trips around the Earth) and visit 2 million flowers. The next time you see a jar of honey, consider: every gram represents extraordinary collective effort. Honey is 80% natural sugars (glucose and fructose), 17% water, and 3% enzymes, vitamins, minerals, and organic acids — an extraordinarily concentrated natural food.",
        keyPoints = listOf("Nectar → enzyme addition in honey stomach → regurgitation → evaporation by fanning → wax capping.", "Moisture reduced from ~80% to ~17% — this low water content makes honey shelf-stable.", "1 kg of honey requires ~150,000 km of flying and visits to 2 million flowers.", "One worker bee produces only 1/12 teaspoon of honey in its entire 6-week lifetime."),
        source = "authored",
    ),
    "Pollination — Bees' Role in Plant Reproduction" to Lesson(
        explanation = "POLLINATION is the transfer of pollen from a flower's stamen (male organ) to the pistil (female organ) of another flower of the same species — enabling fertilisation and seed production. Bees are the world's most important pollinators because: (1) their fuzzy bodies trap pollen; (2) they deliberately visit the same flower species repeatedly (floral constancy), ensuring pollen reaches the right plant; (3) their large populations mean millions of flower visits daily. In India, bees pollinate mangoes, jamun, litchi, watermelon, cucumber, sunflower, coriander, and dozens of crop species. The economic VALUE of bee pollination to Indian agriculture is estimated at ₹1–1.5 lakh crore annually. 80% of wild flowering plant species depend on animal pollination — mostly bees.",
        example = "Almond farmers in California import millions of honey bee hives every February — the only time almond trees flower. Without bees, there would be no California almond crop. In India, the litchi orchards of Bihar depend heavily on native bees. A 2019 study found that where pesticide use reduced bee populations, litchi yields dropped 30–40%. This direct economic evidence has driven a movement toward bee-friendly farming practices.",
        keyPoints = listOf("Bees carry pollen on fuzzy bodies and transfer it between flowers — enabling fertilisation and seed production.", "Bees practice floral constancy — visiting the same species repeatedly (more efficient pollination).", "Pollination services worth ₹1–1.5 lakh crore annually to Indian agriculture.", "80% of wild flowering plants depend on animal (mainly bee) pollination."),
        source = "authored",
    ),
    "Products from Bees — Honey, Beeswax, and Royal Jelly" to Lesson(
        explanation = "Bees produce several valuable products beyond honey. BEESWAX: secreted by glands on worker bees' abdomens, used to build the hexagonal honeycomb. Uses: candles, furniture polish, lip balm, cosmetics, batik cloth making, and in traditional Ayurvedic medicine. ROYAL JELLY: a protein-rich secretion from worker bees' glands, fed to all larvae for 3 days and to the queen exclusively throughout her life. The queen, fed only royal jelly, develops differently from worker bees despite identical genetics — becoming twice as large and living 40 times longer. PROPOLIS: a resinous mixture collected from tree buds, used by bees to seal cracks and sterilise the hive. Has potent antibacterial and antifungal properties — used in folk medicine and increasingly in modern pharmaceuticals. POLLEN: collected as protein source for larvae; also harvested by humans as a nutritional supplement.",
        example = "The same egg can become either a worker bee or a queen bee — depending entirely on whether it is fed royal jelly only for 3 days (worker) or continuously (queen). The queen lives 3–5 years; workers live 6 weeks. The queen lays up to 2,000 eggs per day; workers lay none. One diet, completely different life outcomes. This is the most dramatic example of diet determining developmental fate in the animal kingdom — a profound biological lesson.",
        keyPoints = listOf("Beeswax: from abdominal glands; used in candles, cosmetics, batik, Ayurveda.", "Royal jelly: fed exclusively to the queen — same genetics, different diet = completely different bee.", "Propolis: bee-collected tree resin seals and sterilises the hive; used in medicine.", "Pollen: protein source for larvae; harvested by humans as a nutritional supplement."),
        source = "authored",
    ),
    "Importance of Bees for Agriculture and Ecosystems" to Lesson(
        explanation = "Global bee populations are in serious decline — a phenomenon called COLONY COLLAPSE DISORDER (CCD), where worker bees mysteriously disappear, leaving the queen and food but no one to maintain the hive. Causes: NEONICOTINOID PESTICIDES (impair bee navigation and learning); VARROA MITE (a parasitic mite that weakens bee immune systems); HABITAT LOSS (wildflowers replaced by monocultures); CLIMATE CHANGE (disrupts flower timing). Impact: if bees disappear, approximately 1/3 of global food would disappear. Albert Einstein is often (incorrectly) attributed the quote: 'If bees disappeared from the surface of the Earth, man would have no more than four years to live.' Whether or not he said it, the sentiment captures a profound ecological truth. India has 700+ species of native wild bees — protecting them alongside honey bees is critical.",
        example = "The dramatic decline of bees in China's Maoxian valley (due to excessive pesticide use) forced fruit farmers to pollinate apple and pear trees BY HAND using cotton swabs — paying thousands of workers to do what bees do for free. Farmers pay more for labour than the crop is worth in some cases. This is the economic reality of losing pollinators — and a glimpse of what a bee-less world would look like.",
        keyPoints = listOf("Colony Collapse Disorder (CCD) is a global crisis — bee populations declining due to pesticides, mites, habitat loss.", "Neonicotinoid pesticides impair bee navigation and are a primary cause of decline.", "Without bees, ~1/3 of global food (and most wild plant biodiversity) would collapse.", "India has 700+ native wild bee species — protecting them alongside honey bees is essential."),
        source = "authored",
    ),
    "Travelling by Train — Observing India Through the Window" to Lesson(
        explanation = "A long-distance train journey in India is an education in itself. In 24 hours on a train from Delhi to Chennai, you pass: the Gangetic Plain (flat, intensely farmed, dense population); the Vindhya hills (forested, less populated); the Deccan Plateau (flat, black cotton soil, different crops); the Eastern Ghats (forested hills); the coastal plains of Andhra (rice fields, coconut palms). The landscape, vegetation, crops, house styles, skin tone, clothing, and language at each station window tells you which region you are in. Train travel reveals India's staggering physical, cultural, and linguistic diversity in a way no textbook can. India's railways also function as social equaliser — the unreserved compartment is a cross-section of all of India packed into one carriage.",
        example = "Passengers on a Mumbai-Kolkata Express pass: Mumbai's industrial suburbs → the cotton fields of Vidarbha → the dense forests of Chhattisgarh → the coal mining landscape of Jharkhand → Kolkata's riverside jute mills. Each zone is economically and ecologically distinct. The same train carries textile workers, farmers, students, business people, and government employees — a microcosm of India's economic diversity.",
        keyPoints = listOf("A 24-hour train journey reveals India's geographic diversity: plains, hills, plateaus, coasts.", "Vegetation, crops, house styles, and language all change dramatically between regions.", "Train travel is the single best way to grasp India's physical and cultural diversity.", "The unreserved carriage is a democratic cross-section of Indian society."),
        source = "authored",
    ),
    "India's Geographical Diversity — Landscapes Seen from a Train" to Lesson(
        explanation = "India encompasses an extraordinary range of landscapes within its borders — a diversity few countries match. THE HIMALAYAS (north): world's highest mountain range, glaciers, alpine meadows, coniferous forests. GANGETIC PLAIN (north-central): one of the world's most fertile flatlands, formed by alluvial soil deposited by Himalayan rivers — the rice bowl of India. THAR DESERT (northwest): sand dunes, sparse scrub, extreme heat. DECCAN PLATEAU (central): ancient volcanic rock (basalt), moderate rainfall, major rivers (Godavari, Krishna). EASTERN AND WESTERN GHATS: forested hills parallel to coasts. COASTAL PLAINS: fertile, densely populated, rice and coconut dominant. NORTHEAST: dense rainforests, high rainfall (Cherrapunji gets up to 12,000 mm/year), biodiversity hotspot. This diversity gives India its extraordinary agricultural, ecological, and cultural variety.",
        example = "India's rainfall ranges from <100 mm/year in the Thar Desert (Jaisalmer) to 12,000+ mm/year in Cherrapunji, Meghalaya — within the same country! This range is wider than the difference between the Sahara Desert and the Amazon Rainforest. Understanding this diversity is key to understanding why farming, housing, clothing, and lifestyle differ so dramatically across India.",
        keyPoints = listOf("Himalayas: glaciers and alpine forests. Gangetic Plain: most fertile flatland, formed by river alluvium.", "Thar Desert: <100mm rain/year; Cherrapunji: 12,000mm/year — within the same country.", "Deccan Plateau: ancient volcanic basalt; Western/Eastern Ghats: forested biodiversity hotspots.", "India's geographic diversity is the foundation of its agricultural, biological, and cultural wealth."),
        source = "authored",
    ),
    "Food and Culture Along a Railway Journey" to Lesson(
        explanation = "Food changes at every station along a long Indian train journey — a gastronomic map of the country. In Punjab: samosas and chole; Agra: petha (white pumpkin candy); Mathura: peda (milk sweet); Allahabad: litti chokha; Kolkata: mishti doi (sweet yoghurt) and rasgulla. In the south, platform food shifts to idli-vada-sambhar, murukku, and banana chips. Food reveals culture — what is cooked, how it is seasoned, which grains and vegetables dominate, and what is considered festive all reflect history, climate, religion, and community identity. RAILWAY PANTRY CARS and IRCTC on-board catering provide standard meals, but platform food from local vendors is where regional culture is most vividly expressed.",
        example = "Every train station in India has its own 'signature' food item. Agra = petha, Mathura = peda, Kanpur = samosa, Ratlam = sev (thin fried chickpea noodles). Local people can taste a sweet and tell you which town it came from. Food carries geographic and cultural identity as precisely as an address — and far more deliciously.",
        keyPoints = listOf("Food changes at every station on a long Indian train journey — a living map of regional cuisine.", "Platform vendors represent local food culture: petha (Agra), mishti doi (Kolkata), idli-vada (South India).", "Food reflects climate, history, religion, and local agriculture — it is cultural identity on a plate.", "Supporting local platform vendors preserves culinary diversity and local livelihoods."),
        source = "authored",
    ),
    "The Indian Railway System — Largest in Asia" to Lesson(
        explanation = "Indian Railways (IR) is one of the world's largest and most complex transport networks. SCALE: 67,000 km of track; 7,300+ stations; 13,000+ trains daily; 23 million passengers per day (more than the population of many countries). HISTORY: founded in 1853 (first train: Mumbai to Thane, 34 km). IMPORTANCE: carries freight (coal, grain, fertiliser) critical to national food security and industry; provides affordable long-distance travel to the poor; employs 1.2 million people directly. ZONES: divided into 18 zones (Central, Northern, Southern, Eastern Railway etc.) for administrative management. KEY TRAINS: Rajdhani (fastest, capital city links), Duronto (non-stop), Shatabdi (day-trip intercity), and the iconic toy trains of Darjeeling, Ooty, and Kalka-Shimla.",
        example = "The Darjeeling Himalayan Railway (DHR), a UNESCO World Heritage Site, runs steam locomotives up steep Himalayan tracks since 1881. The train uses a 'loop' and 'Z-reverse' engineering marvel to climb 2,000 metres in 88 km — a testament to Victorian engineering. Today it carries both passengers and tourists and remains an important connection for hill communities.",
        keyPoints = listOf("Indian Railways: 67,000 km track, 7,300+ stations, 23 million passengers/day — 4th largest in world.", "Founded 1853 (Mumbai-Thane); employs 1.2 million people.", "Carries coal, grain, and fertiliser — critical for national food security and industry.", "Darjeeling Himalayan Railway (1881) is a UNESCO World Heritage narrow-gauge line."),
        source = "authored",
    ),
    "Responsible Travel — Keeping Trains and Stations Clean" to Lesson(
        explanation = "India's railway stations and trains serve 23 million people daily — keeping them clean requires the effort of every passenger, not just cleaning staff. THE PROBLEM: littering from trains pollutes tracks, rivers (where trains cross), and station surroundings; biological waste from train toilets used to go directly onto tracks (bio-toilets now being installed); food packaging, plastic bottles, and food waste are the main sources of litter. OUR RESPONSIBILITY: use dustbins (available in most coaches and stations); carry waste back home if no bin is available; avoid polythene carry bags on trains; report overflowing bins. The SWACHH BHARAT ABHIYAN (Clean India Mission, 2014) targeted railway stations as a priority — hundreds of stations have been transformed. IRCTC also has a feedback mechanism where passengers can report dirty coaches.",
        example = "New Delhi Railway Station handles 500,000 passengers daily — more than many airport hubs. Keeping it clean requires 3,000+ cleaning staff working in shifts. Despite this, surveys show passenger littering is the main challenge. When Indore railway station was named India's cleanest, it was because station management combined cleaning staff with behavioural change: signs, fines, and frequent staff presence near passengers created a social norm against littering.",
        keyPoints = listOf("23 million passengers daily make railways India's biggest public space — collective cleanliness is essential.", "Use dustbins; carry waste until a bin is found; avoid single-use plastics on journeys.", "Swachh Bharat Abhiyan (2014) prioritised railway station cleanliness — major improvements nationwide.", "Behavioural change (social norms against littering) is more effective than cleaning alone."),
        source = "authored",
    ),
    "Different Types of Homes — Mud, Brick, Bamboo, Stilt, and Igloo" to Lesson(
        explanation = "Human ingenuity has produced radically different types of homes adapted to local environments. MUD (ADOBE) HOUSES: made from sun-dried mud bricks — excellent insulation, cheap, eco-friendly; common in Rajasthan, Kutch, and UP villages. BRICK AND CEMENT HOUSES: durable, fire-resistant, widespread in urban India. BAMBOO HOUSES: lightweight, flexible (earthquake-resistant), fast-growing material; common in Northeast India and Southeast Asia. STILT HOUSES: raised on wooden or concrete poles — used in flood-prone areas (Assam, Kerala backwaters, and Amazon basin) to stay above water. IGLOO: dome of compacted snow/ice blocks; built by Arctic Inuit; snow's air pockets insulate, keeping interior at 0°C even when outside is -40°C. TREE HOUSES: used by some tribal communities in PNG and Africa for predator protection. Each home type is a solution to a specific environmental challenge.",
        example = "Traditional Rajasthani mud homes (havelis) in Jaisalmer have survived 700 years. Their thick sandstone walls absorb daytime heat slowly, releasing it at night — keeping interiors cool during 48°C summer days without any electricity. Modern concrete buildings in Jaisalmer require air conditioning to achieve the same comfort — consuming enormous energy. The traditional solution is superior: zero energy, zero emissions, and completely biodegradable.",
        keyPoints = listOf("Mud houses: excellent natural insulation, eco-friendly, cheap — ideal for dry/hot climates.", "Stilt houses: elevated above flood level — used in Assam, Kerala, and coastal regions.", "Bamboo houses: lightweight, flexible, earthquake-resistant — ideal in Northeast India.", "Igloo: snow's trapped air insulates effectively — interior stays 0°C even in -40°C outside."),
        source = "authored",
    ),
    "Why Houses Are Built Differently in Different Regions" to Lesson(
        explanation = "House design is fundamentally shaped by CLIMATE and LOCAL MATERIALS. COLD REGIONS (Himalayas): small windows (retain heat), sloping roofs (shed snow), stone walls (durable, available locally). HOT DRY DESERT (Rajasthan): thick mud/stone walls (slow heat absorption), inner courtyards (create shade and air circulation), flat roofs (used as sleeping area in hot nights). HOT WET COASTAL (Kerala): high roofs (hot air rises away), sloping tiled roofs (shed heavy rain), verandahs (shade from intense sun), open lattice walls (ventilation). FLOOD-PRONE (Assam, Bangladesh): stilt construction (above water), bamboo (flexible in floods and earthquakes), easily repaired. Traditional architecture in every region is the result of centuries of refinement — local people solving local problems with local materials. Modern concrete housing often ignores these lessons, resulting in uncomfortable and energy-hungry buildings.",
        example = "The traditional Kerala 'nalukettu' (four-sided house with inner courtyard) is an architectural masterpiece of passive cooling. The central courtyard draws hot air upward and brings in rain (a natural cooling mechanism). The deep overhanging eaves protect walls from heavy monsoon rain. In 30°C+ heat with 90% humidity, these houses stay remarkably comfortable — with zero electricity for cooling. Modern concrete boxes in the same climate require constant air conditioning.",
        keyPoints = listOf("Cold climates: small windows, thick walls, sloping roofs (shed snow), local stone.", "Hot dry desert: thick walls, courtyards, flat roofs — thermal mass and passive cooling.", "Hot wet coastal (Kerala): high roofs, sloping tiles, verandahs, lattice walls for ventilation.", "Traditional architecture is centuries of climate-adapted engineering — often superior to modern concrete."),
        source = "authored",
    ),
    "Types of Families — Nuclear and Joint Families" to Lesson(
        explanation = "A FAMILY is a group of people related by blood, marriage, or adoption who share emotional bonds and often a household. NUCLEAR FAMILY: two parents and their children — the smallest family unit. Common in urban areas, promotes individual privacy and decision-making. JOINT (EXTENDED) FAMILY: multiple generations (grandparents, parents, children, aunts, uncles, cousins) living together. Provides built-in childcare, elder care, financial sharing, and emotional support. Historically dominant in India but declining with urbanisation. SINGLE-PARENT FAMILY: one parent raising children — due to death, divorce, or choice. ADOPTIVE FAMILY: children joined through legal adoption. In Indian law, the HINDU ADOPTION AND MAINTENANCE ACT (1956) governs adoption for Hindus; others are governed by CARA (Central Adoption Resource Authority). All family types deserve equal respect — family is defined by love and care, not structure.",
        example = "A grandmother in a joint family in Varanasi cooks traditional food, tells stories, and takes grandchildren to the temple while parents work — an intergenerational bond that simultaneously preserves culture and provides child care. The same household in a nuclear family would require paid childcare and a paid cook — the joint family provides both through love and shared living. This is the economic logic of joint families beyond their emotional dimension.",
        keyPoints = listOf("Nuclear family: parents + children; most common in cities; privacy and independence.", "Joint family: multiple generations together; provides built-in childcare, elder care, shared costs.", "Single-parent, adoptive, and blended families all deserve equal dignity and legal protection.", "Family is defined by love, care, and commitment — not by a fixed structure."),
        source = "authored",
    ),
    "Changes in Families — Birth, Marriage, Death, and Migration" to Lesson(
        explanation = "Families are not static — they grow, shrink, and transform constantly. BIRTH: adds a new member, shifts roles (parents become parents; older children become siblings), brings new responsibilities and joys. MARRIAGE: joins two families and creates new relationships (in-laws, new extended family). DEATH: causes grief and requires adjustment — roles redistribute, family structure changes. MIGRATION: when a family member leaves for work or education in another city or country, it changes family dynamics — communication becomes mediated by technology, children may miss a parent, remittances change household economics. DIVORCE and SEPARATION: increasingly common; creates restructured families (step-parents, half-siblings). All these changes require families to adapt — the strength of a family lies in its ability to support each member through transitions.",
        example = "When a father from a small Odisha village migrates to a construction site in Mumbai, the family changes: mother takes on more decisions; children see father only during Diwali; grandmother steps into a more active role. This is India's urbanisation story replicated 50 million times — the migrant economy that builds India's cities is built on families managing change and separation with extraordinary resilience.",
        keyPoints = listOf("Families change with births, marriages, deaths, migration, and separations.", "Migration (moving for work) is the most common cause of family change in modern India.", "Each change shifts roles — adaptation and mutual support are what make families strong.", "All family structures (after divorce, migration, death) deserve societal support, not judgment."),
        source = "authored",
    ),
    "Traditional Games and Sports of India — Kabaddi, Kho-kho, Gilli-danda" to Lesson(
        explanation = "India has a rich tradition of indigenous sports and games that predate written history. KABADDI: mentioned in ancient Indian texts; a contact sport where a raider holds breath (chanting 'kabaddi') while tagging opponents and returning to base; requires extraordinary breath control, agility, and strength. Now an international sport with a World Cup (dominated by India). KHO-KHO: a pursuit-and-dodge team game on a rectangular field; players must dodge and outmanoeuvre opponents; requires explosive speed and agility. GILLI-DANDA: ancient Indian bat-and-stick game (small stick = gilli, larger stick = danda); considered ancestor of cricket and baseball; played across rural India. LAGORI (7 stones): stacking and toppling a tower of flat stones; KANCHA (marbles); PITTHU: all traditional games requiring skill, strategy, and community participation. These games require no expensive equipment — just skill, physical fitness, and friends.",
        example = "Kabaddi's transformation from a village game to an international sport is remarkable. The Pro Kabaddi League (launched 2014) made kabaddi India's second most watched sport after cricket, with players earning professional salaries. What was once played barefoot in mud has become a televised spectacle. This journey shows that India's traditional sports have world-class athletic value — they were simply never marketed until recently.",
        keyPoints = listOf("Kabaddi: ancient breath-control contact sport; India dominates international competition.", "Kho-kho: pursuit-and-dodge team sport requiring speed and agility.", "Gilli-danda: ancient stick game considered ancestor of cricket and baseball.", "Traditional games require minimal equipment but develop significant physical and strategic skills."),
        source = "authored",
    ),
    "Importance of Play — Physical, Social, and Mental Benefits" to Lesson(
        explanation = "Play is not a luxury — it is a biological necessity for children's development. PHYSICAL BENEFITS: develops gross motor skills (running, jumping, throwing), builds cardiovascular fitness, strengthens muscles and bones, improves coordination and balance, provides Vitamin D from sunlight exposure. SOCIAL BENEFITS: children learn to negotiate (making rules), cooperate (team games), resolve conflict, take turns, empathise (understanding teammates' feelings), and experience both winning and losing gracefully. MENTAL/COGNITIVE BENEFITS: play reduces stress (lowers cortisol), improves mood (releases endorphins), stimulates creativity (free play especially), develops problem-solving (strategy games), and improves attention span. SCREEN TIME vs PLAY: research consistently shows children who play outdoors have better mental health, lower obesity rates, better social skills, and better academic performance than sedentary screen users.",
        example = "A 2019 UNICEF study found that children in cities who played outdoors for 60+ minutes per day had 30% lower rates of anxiety and depression, 20% better academic performance, and significantly better social skills compared to children who spent equivalent time on screens. The play was unstructured — no classes, no coaching, just children deciding what to do. The freedom of unstructured play is itself developmentally important.",
        keyPoints = listOf("Physical play: builds fitness, motor skills, coordination; Vitamin D from sunlight.", "Social play: teaches cooperation, conflict resolution, empathy, and sportsmanship.", "Mental benefits: reduces stress, improves mood, stimulates creativity, develops problem-solving.", "60 minutes of outdoor play daily improves children's mental health, social skills, and academics."),
        source = "authored",
    ),
    "Physical Fitness — Exercise, Endurance, and Teamwork" to Lesson(
        explanation = "PHYSICAL FITNESS has multiple components: CARDIOVASCULAR ENDURANCE (heart and lung fitness for sustained activity — running, swimming, cycling); MUSCULAR STRENGTH (force muscles can exert — push-ups, pull-ups); MUSCULAR ENDURANCE (muscles sustaining effort over time); FLEXIBILITY (range of motion — yoga, stretching); COORDINATION AND BALANCE (complex movement skills). For children 9–10 years old, the WHO recommends 60 minutes of moderate-to-vigorous physical activity daily. ENDURANCE improves with regular aerobic exercise — the heart becomes more efficient (lower resting heart rate), lungs develop greater capacity, and muscles use oxygen more efficiently. TEAMWORK in sports teaches: communication (calling for the ball, signalling), role acceptance (playing your position), trust (depending on teammates), and collective goal-setting — skills that transfer directly to adult professional and personal life.",
        example = "A cross-country school running team: at the first practice, students can run 1 km before stopping. After 3 months of daily training, they complete 5 km without stopping. Their resting heart rate dropped from 80 bpm to 65 bpm. Their exam scores also improved — exercise increases blood flow to the brain, improving concentration and memory. The same training that built their bodies also built their minds.",
        keyPoints = listOf("Physical fitness includes cardiovascular endurance, strength, flexibility, and coordination.", "WHO recommends 60 min of moderate-vigorous activity daily for children.", "Cardiovascular endurance improves with regular aerobic exercise — heart becomes more efficient.", "Teamwork skills from sports (communication, trust, role acceptance) transfer to all areas of life."),
        source = "authored",
    ),
    "Playing Safely — Rules, Fair Play, and Sportsmanship" to Lesson(
        explanation = "RULES in sports serve two purposes: SAFETY (prevent injuries — wearing helmets, no dangerous tackles) and FAIRNESS (ensure equal conditions for all competitors). Games without rules deteriorate into chaos or domination by the strongest. FAIR PLAY means: following rules even when no one is watching; not taking unfair advantage; respecting opponents and officials; not using performance-enhancing drugs or cheating. SPORTSMANSHIP extends beyond fair play: congratulating the winner genuinely, accepting defeat without excuses, encouraging teammates after mistakes, and appreciating good play by opponents. ANTI-BULLYING in sports: sports environments can breed bullying (stronger athletes dominating weaker ones) — inclusive, safe environments require active intervention from coaches and peers. The best athletes in the world — Roger Federer, Mary Kom, Saina Nehwal — are celebrated for both their performance AND their sportsmanship.",
        example = "In the 1936 Berlin Olympics, American Jesse Owens was struggling in the long jump qualification. His German competitor, Luz Long, walked over and suggested a starting point that would help Owens qualify safely. Owens qualified, won gold (4 golds total), and credited Long. The two became lifelong friends. In front of Adolf Hitler, a German athlete chose sportsmanship over nationalism. 'You could melt down all the medals I have won and they wouldn't be a plating on the 24-carat friendship I felt for Luz Long.' — Jesse Owens.",
        keyPoints = listOf("Rules in sports ensure safety and fairness — without them, games become dangerous or unfair.", "Fair play: follow rules honestly, respect opponents, no cheating — even when unwatched.", "Sportsmanship: congratulate winners sincerely; accept losses graciously; encourage struggling teammates.", "The best athletes are known for both excellence and character — performance AND sportsmanship."),
        source = "authored",
    ),
    // ── End of Class 4 EVS authored lessons ───────────────────────────
    // ── Class 4 Science authored lessons (NCERT-aligned, EVS Looking Around Class 4) ─
    "Parts of a Plant and Their Functions" to Lesson(
        explanation = "Every plant has four main parts, each with a specific job. ROOTS grow underground, anchoring the plant and absorbing water and minerals from the soil. Some roots (like carrot, radish) also store food. The STEM is like a plant's backbone — it supports the plant upright and contains tiny tubes (xylem and phloem) that carry water upward and food downward. LEAVES are the food-making factories: their green colour comes from chlorophyll, which captures sunlight. FLOWERS are the reproductive organs — they attract pollinators and eventually produce fruits and seeds.",
        example = "Look at a potted plant. Pull it gently to see the root system spreading through soil. Cut a stem and see the water-conducting channels inside. Examine a leaf against light to see its veins — those are the transport tubes. Mango: root holds the tree, stem and branches support it, leaves make food, flower → fruit → seed.",
        keyPoints = listOf("Roots anchor the plant and absorb water and minerals.", "Stems support the plant and transport water and food.", "Leaves make food through photosynthesis using sunlight, water, and CO₂.", "Flowers are for reproduction — they lead to fruit and seed formation."),
        source = "authored",
    ),
    "Photosynthesis — How Plants Make Food" to Lesson(
        explanation = "Photosynthesis is the process by which plants make their own food using sunlight. The equation is: Carbon dioxide + Water + Sunlight → Glucose (food) + Oxygen. Leaves have tiny pores called STOMATA that let CO₂ in and oxygen out. Chlorophyll in the leaf cells captures solar energy to power the reaction. The glucose made is used for the plant's growth and stored as starch. The oxygen released is what all living things breathe — every breath you take was made by a plant! This is why plants are called PRODUCERS.",
        example = "Put a water plant (like Hydrilla) in a beaker of water and place it in sunlight. Bubbles appear on the leaves — that is oxygen being released during photosynthesis. Leave a plant in a dark room for 3 days — its leaves turn yellow because without sunlight, it cannot make food.",
        keyPoints = listOf("Photosynthesis uses sunlight, CO₂, and water to make glucose and oxygen.", "Chlorophyll in leaves captures sunlight energy.", "Stomata are tiny pores in leaves for gas exchange.", "Plants are producers — they make food that feeds all other living things."),
        source = "authored",
    ),
    "Types of Plants — Trees, Shrubs, Herbs, and Climbers" to Lesson(
        explanation = "We classify plants by their size, stem type, and lifespan. TREES have thick, hard, woody stems, are very tall (mango, banyan, teak), and live for many years or centuries. SHRUBS are medium-sized with many woody branches close to the ground (rose, hibiscus, tulsi). HERBS are small plants with soft, green stems — they live for one or two seasons (coriander, wheat, mint). CLIMBERS have weak stems and cannot stand alone — they use a support like walls, fences, or other plants to climb (money plant, cucumber, bitter gourd). CREEPERS crawl along the ground (pumpkin, watermelon).",
        example = "In a school garden: Neem tree = tree (tall, woody, lives decades). Hibiscus = shrub (shorter, many branches). Coriander in pots = herb (soft stem, harvested in weeks). Bougainvillea on the compound wall = climber. Pumpkin in the kitchen garden = creeper.",
        keyPoints = listOf("Trees: tall, hard woody stem, live many years. Examples: mango, banyan.", "Shrubs: medium, woody, many branches. Examples: rose, hibiscus.", "Herbs: small, soft stem, short life. Examples: coriander, mint.", "Climbers: weak stem, need support. Creepers: crawl along ground."),
        source = "authored",
    ),
    "Reproduction in Plants — Seeds and Germination" to Lesson(
        explanation = "Plants reproduce mainly through seeds. A flower has STAMENS (male parts making pollen) and PISTIL (female part). Pollen from stamens is carried to the pistil by wind, insects, or water — this is POLLINATION. Fertilisation follows, and the ovule develops into a seed inside a fruit. When a seed finds the right conditions — adequate water, suitable temperature, and air (oxygen) — it begins to GERMINATE. The seed coat splits open, a tiny root (radicle) grows downward, and a shoot (plumule) grows upward toward light. Seeds are dispersed by wind (dandelion), water (coconut), animals (berries), and explosive bursting (peas).",
        example = "Germination experiment: Soak a bean seed overnight. Plant it in moist soil. In 3–5 days the seed coat splits, the root appears first (going down), then the shoot appears (going up toward light). The seed uses stored food until the first leaves open and photosynthesis begins.",
        keyPoints = listOf("Pollination transfers pollen to the pistil; fertilisation forms the seed.", "Seeds need water, warmth, and air to germinate.", "The radicle (root) emerges first, then the plumule (shoot).", "Seeds are dispersed by wind, water, animals, and explosive fruits."),
        source = "authored",
    ),
    "Plants and Their Adaptations to Different Habitats" to Lesson(
        explanation = "Plants have evolved remarkable features to survive in challenging environments. DESERT plants (cactus): thick, fleshy stems store water; leaves modified into spines to reduce water loss; deep roots reach underground water. AQUATIC plants (lotus, hydrilla): hollow, spongy stems trap air for buoyancy; large floating leaves with waxy coats; roots loosely attached. MOUNTAIN plants (pine, fir): needle-like leaves prevent water loss and shed snow; conical shape helps snow slide off. MANGROVE plants: grow in salty coastal mud with special prop roots that absorb oxygen from the air.",
        example = "Compare a cactus and a lotus. Cactus leaf = spine (prevents water loss in desert). Lotus leaf = broad and waxy (floats and repels water). A pine tree looks like a triangle — this shape lets snow slide off instead of breaking branches. These are all adaptations shaped by each plant's environment over thousands of years.",
        keyPoints = listOf("Desert plants store water and reduce leaf area to prevent water loss.", "Aquatic plants have hollow stems and broad floating leaves.", "Mountain plants have needle-like leaves and conical shapes to shed snow.", "Adaptations help plants survive in their specific habitat."),
        source = "authored",
    ),
    "What Is a Habitat?" to Lesson(
        explanation = "A HABITAT is the natural environment where an organism lives, grows, breeds, and finds food and shelter. Every habitat has unique features — temperature, rainfall, soil type, and available food — that determine which plants and animals can survive there. Earth has many types of habitats: forests, deserts, grasslands, wetlands, oceans, rivers, and mountains. Each organism has specific adaptations that make it suited to its habitat. If a habitat is destroyed (by deforestation, pollution, climate change), the organisms living in it cannot survive elsewhere easily — making habitat protection critical for biodiversity.",
        example = "A fish needs a water habitat — take it out and it dies. A polar bear needs a cold Arctic habitat — in a tropical zoo it struggles. The same applies to plants: a cactus thrives in a desert but dies in a swamp. This shows how closely organisms are tied to their specific habitat.",
        keyPoints = listOf("A habitat is the natural home of an organism providing food, water, shelter, and space.", "Every habitat has unique physical conditions (temperature, rainfall, soil).", "Organisms have adaptations suited to their specific habitat.", "Habitat destruction is the biggest threat to wildlife."),
        source = "authored",
    ),
    "Adaptations for Survival — Desert, Forest, Water, and Arctic" to Lesson(
        explanation = "Adaptation is a feature that helps an organism survive in its environment. DESERT adaptations: camel stores fat in hump (not water) for energy; broad padded feet prevent sinking in sand; can close nostrils during sandstorms. FOREST adaptations: tiger's stripes provide camouflage among tall grasses; monkeys have prehensile (grasping) tails and hands for tree life. AQUATIC adaptations: fish have streamlined bodies, fins for swimming, gills for breathing underwater. ARCTIC adaptations: polar bear's thick fur and fat layer for warmth; white colour for camouflage in snow; small rounded ears to reduce heat loss.",
        example = "A duck has webbed feet (aquatic adaptation), a waterproof coat of feathers, and a flat bill for filtering water. These features together make it perfectly suited for life in ponds. Contrast with an eagle: hooked beak for tearing meat, sharp talons for catching prey, excellent eyesight — adapted for hunting from the sky.",
        keyPoints = listOf("Adaptations are features that help an organism survive in its habitat.", "Camels store fat in humps; padded feet help walk on desert sand.", "Fish have gills, streamlined bodies, and fins for aquatic life.", "Polar bears have thick fur, fat insulation, and white fur for Arctic survival."),
        source = "authored",
    ),
    "Animal Classification — Mammals, Birds, Reptiles, Amphibians, Fish, Insects" to Lesson(
        explanation = "Scientists classify animals into groups based on shared features. MAMMALS: warm-blooded, have hair/fur, give birth to live young (usually), feed young with milk (human, whale, bat, dolphin). BIRDS: warm-blooded, have feathers and wings, lay eggs, have beaks (eagle, sparrow, penguin). REPTILES: cold-blooded, have dry scaly skin, lay eggs on land (snake, lizard, crocodile). AMPHIBIANS: cold-blooded, spend life in both water and land, have moist skin, lay eggs in water (frog, toad, salamander). FISH: cold-blooded, live in water, breathe through gills, have scales and fins (rohu, shark, sea horse). INSECTS: have 6 legs, 3 body parts (head, thorax, abdomen), most have wings (butterfly, ant, bee).",
        example = "Quick check: Is a bat a bird? No — it has fur and feeds young with milk, so it is a mammal. Is a whale a fish? No — it breathes air with lungs, gives birth, and feeds young with milk, so it is a mammal. Is a frog a reptile? No — it lays eggs in water and has moist skin, so it is an amphibian.",
        keyPoints = listOf("Mammals are warm-blooded, hairy, and feed young with milk.", "Birds have feathers, beaks, and lay eggs.", "Reptiles have scales and are cold-blooded; amphibians live in water and land.", "Insects have 6 legs and 3 body segments; fish have gills and fins."),
        source = "authored",
    ),
    "Food Chains — Who Eats Whom?" to Lesson(
        explanation = "A FOOD CHAIN shows the flow of energy from one organism to another through eating. It always starts with a PRODUCER (plant) that makes food using sunlight. Then comes a PRIMARY CONSUMER (herbivore) that eats the plant. Next is a SECONDARY CONSUMER (carnivore) that eats the herbivore. The chain ends with a TOP PREDATOR. Example: Grass → Grasshopper → Frog → Snake → Eagle. Energy is transferred at each link, but about 90% is lost as heat — so food chains rarely have more than 4–5 links. DECOMPOSERS (bacteria, fungi) break down dead organisms and return nutrients to the soil, completing the cycle.",
        example = "Paddy field food chain: Rice plant → Rat → Snake → Eagle. In the sea: Algae → Small fish → Big fish → Shark. Remove any link and the whole chain is disrupted: if all snakes are killed, rats multiply and destroy crops. This is why every organism matters in a food chain.",
        keyPoints = listOf("Food chains always start with a producer (plant).", "Energy flows from producer → primary consumer → secondary consumer → top predator.", "About 90% of energy is lost at each step.", "Decomposers recycle nutrients back into the soil."),
        source = "authored",
    ),
    "Endangered Animals and Wildlife Conservation" to Lesson(
        explanation = "An ENDANGERED species is one whose population has fallen so low it risks extinction. The main causes are: (1) HABITAT DESTRUCTION — forests cut for farms, cities, and roads; (2) POACHING — illegal hunting for skin, bones, and tusks; (3) POLLUTION — chemicals in water and soil harming wildlife; (4) CLIMATE CHANGE — altering habitats and food sources. India's endangered species include the Bengal Tiger, one-horned Rhinoceros, Asiatic Lion, and Gangetic Dolphin. CONSERVATION efforts include: Project Tiger (1973), wildlife sanctuaries, national parks, and captive breeding programmes. India has 54 Tiger Reserves that have helped tiger numbers recover from under 2,000 in 1970 to over 3,000 today.",
        example = "The one-horned rhinoceros was once hunted almost to extinction for its horn (falsely believed medicinal). Kaziranga National Park in Assam was created to protect it. Today Kaziranga has over 2,000 rhinos — about two-thirds of the world's total. This shows conservation works when humans commit to protecting wildlife.",
        keyPoints = listOf("Endangered species face extinction due to habitat loss, poaching, and pollution.", "Project Tiger (1973) helped India's tiger population recover significantly.", "National parks and wildlife sanctuaries protect endangered animals.", "Every extinction is permanent — conservation is a responsibility."),
        source = "authored",
    ),
    "Sources of Food — Plants and Animals" to Lesson(
        explanation = "All food we eat comes from two sources: plants and animals. PLANT SOURCES provide: cereals (rice, wheat, maize) for energy; pulses (dal, lentils, chickpeas) for protein; fruits and vegetables for vitamins and minerals; oils (groundnut, mustard, coconut). ANIMAL SOURCES provide: milk and dairy products (rich in protein and calcium); eggs (protein and vitamins); meat and fish (protein and iron); honey (natural sugar and antioxidants). VEGETARIANS eat only plant products and dairy/honey. VEGANS avoid all animal products. A balanced diet ideally combines both plant and animal sources to ensure all nutrients are met.",
        example = "A typical Indian meal: Dal (pulses = plant protein), rice (cereal = plant carbohydrate), sabzi (vegetables = plant vitamins), curd (dairy = animal protein + calcium). Even vegetarian food provides nearly all nutrients when planned well.",
        keyPoints = listOf("Food comes from plants (cereals, pulses, fruits, vegetables, oils) and animals (milk, eggs, meat, honey).", "Plants provide most carbohydrates, vitamins, and minerals.", "Animal foods are rich in protein, calcium, and certain vitamins (B12).", "A balanced meal combines both sources for complete nutrition."),
        source = "authored",
    ),
    "Nutrients in Food — Carbohydrates, Proteins, Fats, Vitamins, Minerals" to Lesson(
        explanation = "Food contains six major nutrients: CARBOHYDRATES give us energy — found in rice, wheat, potatoes, sugar. PROTEINS build and repair our body — found in dal, eggs, milk, fish, meat. FATS provide long-term energy and protect organs — found in butter, oil, nuts. VITAMINS regulate body processes and protect from disease — Vitamin A (carrots, eyes), C (citrus, immunity), D (sunlight, bones). MINERALS are needed in small amounts for specific functions — Iron (blood, found in spinach), Calcium (bones, found in milk). WATER and FIBRE are also essential but not counted as nutrients — water regulates body temperature and transports nutrients; fibre aids digestion.",
        example = "Why does a doctor recommend spinach to an anaemic patient? Spinach is rich in iron — iron is essential for making haemoglobin in red blood cells, which carries oxygen. Why do children need milk? Milk is rich in calcium and Vitamin D, both needed for strong bone growth.",
        keyPoints = listOf("Carbohydrates: energy (rice, bread, potato).", "Proteins: growth and repair (dal, egg, milk, meat).", "Fats: long-term energy, warmth, and organ protection (oil, butter, nuts).", "Vitamins and minerals: regulate body functions and prevent disease (fruits, vegetables, dairy)."),
        source = "authored",
    ),
    "Balanced Diet and Malnutrition" to Lesson(
        explanation = "A BALANCED DIET contains all nutrients in the right amounts. No single food provides everything — variety is key. The Indian food pyramid recommends: a large base of cereals, followed by pulses and dairy, then fruits and vegetables, with fats and sugars at the very top (eat least). MALNUTRITION means the body doesn't get the right nutrition — this includes UNDERNUTRITION (not enough food) and OVERNUTRITION (too much junk food causing obesity). Deficiency diseases: Night blindness (Vitamin A deficiency), Scurvy (Vitamin C), Rickets (Vitamin D), Anaemia (Iron), Goitre (Iodine). The government's Mid-Day Meal scheme in schools aims to ensure children eat one balanced meal a day.",
        example = "A child who eats only rice and no dal or vegetables may have protein deficiency (called kwashiorkor) or vitamin deficiency. A child eating too much fried food and sugar may have excess fat and develop obesity and diabetes. Both are forms of malnutrition — the key is balance and variety.",
        keyPoints = listOf("A balanced diet includes all nutrients in right proportions.", "Malnutrition includes both undernutrition and overnutrition.", "Vitamin deficiency diseases: Night blindness (A), Scurvy (C), Rickets (D).", "Mineral deficiency: Anaemia (Iron), Goitre (Iodine)."),
        source = "authored",
    ),
    "The Human Digestive System" to Lesson(
        explanation = "Digestion breaks food into tiny molecules the blood can absorb. It starts in the MOUTH — teeth chew food mechanically; saliva contains amylase enzyme that begins breaking down starch. The OESOPHAGUS is a muscular tube that pushes food down to the stomach by wave-like contractions (peristalsis). The STOMACH churns food with gastric acid and enzymes — proteins are partially broken down here. The SMALL INTESTINE is where most digestion is completed (with juices from liver and pancreas) and nutrients are absorbed into the blood through tiny finger-like villi. The LARGE INTESTINE absorbs water from the remaining waste. The RECTUM and ANUS expel solid waste (faeces).",
        example = "Chew a plain cracker for 2 minutes without swallowing — it starts to taste sweet! That is salivary amylase breaking starch into sugar in your mouth. This shows digestion begins the moment food enters your mouth, long before it reaches the stomach.",
        keyPoints = listOf("Digestion begins in the mouth with chewing and saliva (amylase enzyme).", "Stomach uses acid and enzymes to partially digest food.", "Small intestine completes digestion and absorbs nutrients into the blood.", "Large intestine absorbs water; waste is excreted through the rectum."),
        source = "authored",
    ),
    "Food Preservation and Hygiene" to Lesson(
        explanation = "Food spoils when bacteria, fungi, and other microorganisms grow in it. PRESERVATION slows or stops microbial growth. Methods include: DRYING (dehydration) — removing moisture (dried fish, sun-dried tomatoes, raisins); REFRIGERATION/FREEZING — cold slows microbial growth; PICKLING — using salt, vinegar, or oil creates an acidic/hostile environment for microbes; BOILING/PASTEURISATION — kills microbes (milk is pasteurised); ADDING PRESERVATIVES — salt and sugar in large amounts (jam, pickle); CANNING/VACUUM SEALING — removes oxygen. FOOD HYGIENE rules: wash hands before handling food; cook food thoroughly; store food covered; keep raw and cooked food separate; check expiry dates.",
        example = "Why does pickle stay for months without refrigeration? The combination of salt, vinegar, and oil creates an environment where bacteria cannot multiply. Why does milk need refrigerating but UHT milk (tetra pack) does not? UHT milk is heated to very high temperature killing all bacteria, then sealed in an airtight container — it can last months unopened.",
        keyPoints = listOf("Drying, refrigerating, pickling, boiling, and canning are food preservation methods.", "Preservation prevents microbial growth that causes food to spoil.", "Food hygiene: wash hands, cook thoroughly, store properly, check expiry dates.", "Pasteurisation kills harmful bacteria in milk without affecting nutrition significantly."),
        source = "authored",
    ),
    "Natural and Man-made Materials" to Lesson(
        explanation = "Materials are what things are made of. NATURAL materials come directly from nature: wood (from trees), cotton (from cotton plant), silk (from silkworm), wool (from sheep), leather (from animal skin), stone, clay, rubber (from rubber tree). MAN-MADE (SYNTHETIC) materials are manufactured by humans from natural raw materials through chemical processes: plastic (from petroleum), glass (from sand + chemicals), nylon and polyester (from petroleum), concrete (cement + sand + gravel). Man-made materials can be produced in large quantities and designed for specific properties. However, many (especially plastics) cause pollution because they do not decompose easily (non-biodegradable).",
        example = "A school bag might have: canvas/cotton straps (natural), polyester/nylon main body (man-made from petroleum), rubber zipper strip (natural rubber or synthetic). A clay pot (natural material) keeps water cool through evaporation, while a plastic bottle (man-made) does not. Natural materials are often more eco-friendly.",
        keyPoints = listOf("Natural materials come from nature: wood, cotton, wool, clay, rubber, stone.", "Man-made (synthetic) materials are manufactured: plastic, glass, nylon, concrete.", "Man-made materials are customisable but often non-biodegradable.", "Choosing natural materials reduces environmental pollution."),
        source = "authored",
    ),
    "Properties of Materials — Hard, Soft, Rough, Smooth, Transparent, Opaque" to Lesson(
        explanation = "We choose materials based on their properties. HARDNESS: Diamond is the hardest natural material; rubber is soft. TEXTURE: Sandpaper is rough (used for smoothing wood); a mirror surface is smooth. TRANSPARENCY: Clear glass and water are transparent (you can see through them); frosted glass is translucent (some light, blurry image); wood and metal are opaque (no light passes through). SOLUBILITY: Sugar and salt dissolve in water; sand does not. CONDUCTIVITY: Metals conduct electricity and heat; plastic and rubber do not (insulators). STRENGTH: Steel is used in buildings; foam is soft and springy. Understanding properties helps us choose the right material for the right job.",
        example = "Why is a window made of glass and not wood? Glass is transparent — it lets in light while keeping out wind and rain. Why is a frying pan handle made of plastic/wood and not metal? Wood and plastic are poor conductors of heat (insulators) so the handle stays cool while the metal pan heats up.",
        keyPoints = listOf("Hardness, texture, transparency, solubility, and conductivity are material properties.", "Transparent: all light passes (clear glass). Translucent: some light (frosted glass). Opaque: no light (wood).", "Metals conduct heat and electricity; wood and plastic are insulators.", "We choose materials based on the properties needed for the job."),
        source = "authored",
    ),
    "Metals and Non-metals in Daily Life" to Lesson(
        explanation = "Metals have special properties that make them very useful. Properties of metals: (1) LUSTRE — shiny appearance when polished (gold jewellery, silver cutlery); (2) CONDUCTIVITY — conduct heat (cooking pans) and electricity (copper wires); (3) MALLEABILITY — can be beaten into thin sheets (aluminium foil); (4) DUCTILITY — can be drawn into thin wires (electric cables); (5) STRENGTH — steel used in buildings, bridges, vehicles. Common metals: Iron (in tools and buildings), Copper (electric wiring), Aluminium (aircraft, cooking foil), Gold and Silver (jewellery). NON-METALS: sulphur, carbon, phosphorus — generally poor conductors, brittle. The exception: graphite (a form of carbon) conducts electricity and is used in pencil cells and electrodes.",
        example = "A coin, a spoon, a wire — all metal. Touch each: they feel cool (metal conducts heat away from your warm hand). Touch a wooden ruler — it feels warm (wood is an insulator). This simple test shows the difference in thermal conductivity between metals and non-metals.",
        keyPoints = listOf("Metals are lustrous, conduct heat and electricity, are malleable and ductile.", "Iron (structures), copper (wiring), aluminium (foil, aircraft) are common metals.", "Non-metals (sulphur, carbon) are poor conductors and brittle.", "Graphite is an exception — it is a non-metal that conducts electricity."),
        source = "authored",
    ),
    "Solids, Liquids, and Gases" to Lesson(
        explanation = "All matter exists in three states. SOLIDS: particles are closely and tightly packed — they vibrate but cannot move freely. Solids have a DEFINITE SHAPE and DEFINITE VOLUME (a stone stays a stone shape). LIQUIDS: particles are close but can flow past each other. Liquids have a DEFINITE VOLUME but NO FIXED SHAPE — they take the shape of their container (water in a glass vs. in a bowl). GASES: particles are very far apart and move very fast. Gases have NEITHER fixed shape NOR fixed volume — they expand to fill any container (air in a balloon expands when heated). Temperature changes can convert one state to another: solid → liquid (melting), liquid → gas (evaporation), gas → liquid (condensation), liquid → solid (freezing).",
        example = "Ice (solid) → Water (liquid) → Steam (gas): all the same substance (H₂O) in three different states. The state changes with temperature. A gas like air can be compressed into a smaller container (a tyre) — this is why gas has no fixed volume. You cannot compress water in the same way.",
        keyPoints = listOf("Solids: definite shape and volume; tightly packed particles.", "Liquids: definite volume, no fixed shape; particles flow past each other.", "Gases: no fixed shape or volume; particles spread to fill any space.", "States change with temperature: melting, evaporation, condensation, freezing."),
        source = "authored",
    ),
    "Changes in Materials — Reversible and Irreversible" to Lesson(
        explanation = "Changes in materials are of two types. REVERSIBLE CHANGES: the original material can be recovered. Examples: melting ice → water (freeze it back to ice); dissolving sugar in water (evaporate water → get sugar back); stretching a rubber band (release → it returns). IRREVERSIBLE CHANGES: the original material CANNOT be recovered. Examples: burning paper → ash (you cannot get paper back); baking bread (you cannot un-bake dough); rusting of iron; breaking a glass; cooking an egg. Chemical reactions usually cause irreversible changes because new substances are formed. Physical changes (change in size/shape/state) are usually reversible.",
        example = "Experiment: Mix baking soda and vinegar — bubbles appear and the mixture gets warm. This is an irreversible chemical change (new gas CO₂ is produced). Now dissolve salt in water — this is reversible (let the water evaporate and you get salt crystals back). Both look similar at first, but the outcomes are very different.",
        keyPoints = listOf("Reversible changes: original substance can be recovered (melting, dissolving).", "Irreversible changes: new substance forms and cannot be undone (burning, cooking, rusting).", "Physical changes (state, size, shape) are usually reversible.", "Chemical changes (new substance formed) are usually irreversible."),
        source = "authored",
    ),
    "States of Water — Solid, Liquid, Gas" to Lesson(
        explanation = "Water is the only substance we regularly see in all three states in everyday life. ICE (solid): water at 0°C or below — particles are locked in a fixed arrangement; ice is less dense than liquid water (so it floats). WATER (liquid): between 0°C and 100°C — the form we drink, bathe in, and that fills oceans. STEAM/WATER VAPOUR (gas): above 100°C at standard pressure — water vapour is invisible; steam we see is actually tiny water droplets just above boiling point. Interesting fact: the ice at the poles, the water in the ocean, the clouds in the sky, and the humidity in the air are ALL the same substance — water — in different states.",
        example = "Watch a kettle boil: Water (liquid) at 100°C → Steam (gas). The white cloud near the spout = tiny water droplets (condensed steam), NOT the steam itself. Leave ice in a glass — it slowly melts to water. Put that water in the freezer — it becomes ice again. This is a fully reversible cycle.",
        keyPoints = listOf("Ice: solid water at 0°C or below (definite shape and volume).", "Liquid water: between 0°C and 100°C (flows, takes shape of container).", "Steam/water vapour: above 100°C or in the atmosphere as an invisible gas.", "Ice floats on water — water is unusual in that its solid form is less dense than its liquid form."),
        source = "authored",
    ),
    "Evaporation and Condensation" to Lesson(
        explanation = "EVAPORATION is the process by which liquid water changes to water vapour (gas). It happens at all temperatures, not just at boiling point — water left in an open bowl disappears slowly through evaporation. Factors that INCREASE evaporation: high temperature, low humidity, strong wind, large exposed surface area. This is why wet clothes dry faster on a hot, windy day spread wide rather than bunched up. CONDENSATION is the reverse — water vapour cools and turns back into liquid water. Examples: dew on grass in the morning (cool night air → condensation), water drops on the outside of a cold glass, clouds forming high in the atmosphere, fog and mist.",
        example = "Wet the blackboard with water. Fan it vigorously — it dries faster (more airflow speeds evaporation). Now wet two cloths — spread one out flat, fold the other into a bundle. The flat one dries much faster (greater surface area exposed to air). These simple observations explain why cooking pots are wide, flat pans rather than narrow cylinders.",
        keyPoints = listOf("Evaporation: liquid → gas; happens at all temperatures.", "Higher temperature, more wind, lower humidity, and larger surface area speed evaporation.", "Condensation: gas → liquid; happens when water vapour cools.", "Dew, fog, clouds, and water on cold glasses are all results of condensation."),
        source = "authored",
    ),
    "The Water Cycle" to Lesson(
        explanation = "The water cycle (hydrological cycle) is the continuous movement of water between the Earth's surface and atmosphere. EVAPORATION: the sun heats water in oceans, rivers, and lakes → water evaporates into the air. TRANSPIRATION: plants also release water vapour through stomata (together with evaporation = EVAPOTRANSPIRATION). CONDENSATION: water vapour rises, cools at higher altitude, and condenses around dust particles to form clouds. PRECIPITATION: when water droplets in clouds become too heavy, they fall as rain, snow, sleet, or hail. RUNOFF: water flows over the land into rivers and back to the ocean; some PERCOLATES into the ground (groundwater). The cycle has no start or end — it is continuous and ensures freshwater keeps renewing itself.",
        example = "The water in your glass today may have been in the ocean last month, in a cloud last week, and fallen as rain on a Himalayan mountain yesterday. The water cycle connects all water on Earth. This is why the total amount of water on Earth does not decrease — it just keeps moving.",
        keyPoints = listOf("Evaporation → Condensation → Precipitation → Runoff/Percolation → Evaporation (continuous cycle).", "The sun's energy drives evaporation; gravity drives precipitation and runoff.", "The water cycle ensures freshwater is constantly renewed.", "Deforestation disrupts the water cycle by reducing transpiration and increasing runoff."),
        source = "authored",
    ),
    "Sources of Water — Rainwater, Rivers, Wells, and Ponds" to Lesson(
        explanation = "Water is available from many sources: RAINWATER is the primary source — it fills all other freshwater sources. RIVERS flow from mountains (fed by glaciers and rain) to the sea — the Ganga, Brahmaputra, and Krishna provide water to millions. LAKES AND PONDS are standing water bodies — natural and man-made (reservoirs behind dams). WELLS AND BOREWELLS access GROUNDWATER stored in underground aquifers; rural India depends heavily on wells. SPRINGS are natural outflows of groundwater. OCEANS cover 71% of the Earth but are salty and unsuitable for direct drinking. India has 18% of the world's population but only 4% of its fresh water — making water management critically important.",
        example = "The source of water for a typical Indian village: rain falls → fills a pond or percolates into the ground → villagers draw from the well → use for drinking, cooking, farming. After a good monsoon the well is full; in a drought year it may dry up. This is why rainwater harvesting and well recharge are so important in rural India.",
        keyPoints = listOf("Rainwater is the ultimate source of all freshwater.", "Rivers (surface water), wells and borewells (groundwater) are primary water sources in India.", "Oceans are salty — not directly usable for drinking or irrigation.", "India has 4% of world's freshwater but 18% of world's population — conservation is crucial."),
        source = "authored",
    ),
    "Water Conservation — Why We Must Save Water" to Lesson(
        explanation = "Only about 3% of Earth's water is freshwater; most of that is locked in glaciers and ice caps — less than 1% is available for human use. India's population growth, urbanisation, and agriculture together consume enormous amounts of water. CONSERVATION methods: RAINWATER HARVESTING — collecting rain from rooftops into tanks or allowing it to seep into the ground to recharge aquifers. DRIP IRRIGATION — pipes deliver water directly to plant roots, reducing wastage by up to 70% compared to flood irrigation. FIXING LEAKS — a dripping tap can waste 15–20 litres/hour. WATERSHED MANAGEMENT — restoring degraded catchment areas. REUSING greywater (from baths, washing) for gardening. Forests play a key role: tree roots hold the soil and allow rainwater to percolate, recharging groundwater.",
        example = "Chennai water crisis (2019): reservoirs went dry, tankers had to supply water, and businesses shut. The crisis was caused by several dry monsoons + rapid urbanisation destroying lakes and blocking groundwater recharge. The lesson: cities must harvest rainwater and protect water bodies, or face shortages even in a rainy country.",
        keyPoints = listOf("Less than 1% of Earth's water is available freshwater for human use.", "Rainwater harvesting replenishes groundwater and provides water storage.", "Drip irrigation reduces agricultural water use by up to 70%.", "Forests, wetlands, and lakes are natural water reservoirs — protecting them conserves water."),
        source = "authored",
    ),
    "What Is Air? — Composition and Properties" to Lesson(
        explanation = "Air is an invisible mixture of gases surrounding the Earth — the atmosphere. Composition: NITROGEN (~78%): inert, does not support burning or breathing directly; essential for making proteins in plants (via nitrogen fixation). OXYGEN (~21%): essential for breathing (respiration) and burning (combustion). CARBON DIOXIDE (~0.04%): used by plants in photosynthesis; regulates Earth's temperature (greenhouse effect). WATER VAPOUR (variable): causes humidity; responsible for clouds and rain. ARGON and other noble gases: inert, very small amounts. Properties of air: it has mass (a balloon filled with air weighs more than an empty balloon), it exerts pressure, it is compressible, and it can be felt as wind.",
        example = "Proof that air has mass: blow up two identical balloons to the same size, tie them at both ends of a ruler balanced like a scale. Prick one — it deflates and that side rises. The inflated balloon (with air) is heavier — proving air has mass. Proof of air pressure: invert a glass of water with a card on top — the card stays in place because air pressure from below holds it up.",
        keyPoints = listOf("Air is a mixture: ~78% nitrogen, ~21% oxygen, ~0.04% CO₂, rest water vapour and noble gases.", "Oxygen supports breathing and burning; CO₂ is used by plants for photosynthesis.", "Air has mass, exerts pressure, and is compressible.", "Water vapour in air causes humidity, clouds, and rainfall."),
        source = "authored",
    ),
    "Air Pressure and Wind" to Lesson(
        explanation = "AIR PRESSURE is the force exerted by the weight of air on every surface it touches. At sea level, air pressure is highest (~1013 millibars) because there is more air above pressing down. As altitude increases, air pressure decreases (less air above) — that is why mountaineers carry oxygen cylinders and aeroplane cabins are pressurised. WIND is the horizontal movement of air from areas of HIGH pressure to areas of LOW pressure, caused by unequal heating of the Earth's surface. The sun heats land faster than the sea — warm air over land rises (creating low pressure) and cooler sea air flows in to replace it, creating a SEA BREEZE by day. At night it reverses — LAND BREEZE.",
        example = "In summer, the Rajasthan desert heats up much faster than the Bay of Bengal. Hot air over the desert rises, creating low pressure. Moist, cool air from the Bay of Bengal rushes in to fill the low pressure — this is the Indian Monsoon! The monsoon is essentially a giant seasonal wind system caused by pressure differences.",
        keyPoints = listOf("Air pressure decreases with altitude — highest at sea level.", "Wind blows from high pressure to low pressure areas.", "Unequal heating of land and sea creates pressure differences and winds.", "Sea breeze (day: sea to land) and land breeze (night: land to sea) are caused by pressure differences."),
        source = "authored",
    ),
    "Importance of Air — Breathing, Combustion, and Weather" to Lesson(
        explanation = "Air is essential for life in multiple ways. BREATHING (RESPIRATION): every living organism (animal, plant, fungus) needs oxygen for cellular respiration to release energy. Without oxygen a human loses consciousness in minutes and dies in about 4 minutes. COMBUSTION: fire needs oxygen — remove oxygen and fire goes out (smothering a fire with a wet cloth works this way). WEATHER AND CLIMATE: air movement (wind) distributes heat and moisture around the globe, creating all weather patterns. Monsoons, cyclones, and breezes are all driven by air movement. SEED DISPERSAL: wind carries seeds of dandelion, maple, and grass. POLLINATION: wind pollinates wheat, maize, and most grasses. SOUND TRANSMISSION: sound needs air to travel — there is silence in space because there is no air.",
        example = "Candle in a jar experiment: light a candle, cover it with a jar. The candle goes out in seconds — it used all the oxygen in the jar and could not burn without more. This demonstrates that combustion needs oxygen from air. It also shows that carbon dioxide produced by burning cannot support combustion.",
        keyPoints = listOf("All organisms need oxygen from air for respiration.", "Combustion requires oxygen — remove oxygen and fire stops.", "Air movement creates weather: winds, monsoons, cyclones, sea breezes.", "Air also enables seed dispersal, pollination, and sound transmission."),
        source = "authored",
    ),
    "Air Pollution — Causes and Effects" to Lesson(
        explanation = "AIR POLLUTION occurs when harmful substances enter the air in concentrations that are damaging to living things. SOURCES: vehicle exhaust (carbon monoxide, nitrogen oxides, particulate matter); factory emissions (sulphur dioxide, smoke); burning of crop stubble; open garbage burning; firecrackers (heavy metals, smoke). EFFECTS on health: respiratory diseases (asthma, bronchitis, lung cancer); irritation of eyes, nose, and throat; reduced visibility (smog). EFFECTS on environment: ACID RAIN (SO₂ + NO₂ dissolve in rain → sulphuric acid → damages buildings, statues, kills plants and fish); GLOBAL WARMING (CO₂ and other greenhouse gases trap heat); OZONE LAYER DEPLETION (CFCs from refrigerants and aerosols destroy ozone that protects Earth from UV radiation).",
        example = "The Taj Mahal in Agra has turned yellow from white marble because of air pollution from nearby factories and vehicles. The sulphur dioxide in the air reacts with the marble (calcium carbonate) forming calcium sulphate, which is yellow and flaky. This is acid rain acting on stone — a permanent, irreversible change to one of the world's most precious monuments.",
        keyPoints = listOf("Major air pollutants: vehicle exhaust, factory smoke, crop burning, firecrackers.", "Health effects: respiratory diseases, eye irritation, reduced immunity.", "Environmental effects: acid rain, global warming, ozone layer depletion.", "AQI (Air Quality Index) measures pollution levels — above 300 is hazardous."),
        source = "authored",
    ),
    "How to Keep the Air Clean" to Lesson(
        explanation = "Reducing air pollution requires action at individual, community, and government levels. INDIVIDUAL: use public transport or carpool; switch off engines when stationary; avoid burning garbage; use cleaner fuels (LPG instead of wood/cow dung). COMMUNITY: plant trees along roads (trees filter particulate matter and absorb CO₂); switch to solar and wind energy; no open burning during stubble season. GOVERNMENT: enforce vehicle emission standards (BS6 norms in India); cap factory emissions; ban on old polluting vehicles; promote electric vehicles. GREEN TECHNOLOGY: solar panels, wind turbines, electric vehicles, CNG buses — all generate energy without burning fossil fuels. Healthy forests are the best natural air purifiers.",
        example = "Delhi's odd-even vehicle rule during severe smog: on odd dates, only vehicles with odd number plates may run; on even dates, only even plates. This reduces vehicle emissions by ~50% on any given day. Combined with increased metro usage and work-from-home, it shows that collective action can measurably improve air quality.",
        keyPoints = listOf("Use public transport, avoid garbage burning, switch to cleaner fuels.", "Plant trees — they absorb CO₂ and filter pollutants.", "Renewable energy (solar, wind) eliminates combustion-based pollution.", "Government policies (emission standards, EV promotion) needed for systemic change."),
        source = "authored",
    ),
    "Sources of Light — Natural and Artificial" to Lesson(
        explanation = "LIGHT is a form of energy that makes things visible and enables photosynthesis. NATURAL SOURCES: the SUN is the primary source of all light and energy on Earth — nuclear fusion in its core releases enormous energy. STARS are distant suns. FIREFLIES produce light through a chemical reaction (bioluminescence). Fire (burning candle, campfire) is also natural. ARTIFICIAL SOURCES: humans have created many light sources — incandescent bulbs (heating a wire until it glows), fluorescent tubes (UV light converted to visible light), LED bulbs (most efficient — use 80% less electricity than incandescent), lasers, neon signs. The MOON is NOT a source of light — it reflects sunlight. A light source that produces its own light is called a LUMINOUS body; objects that only reflect light are NON-LUMINOUS.",
        example = "On a full moon night, can you read by moonlight? Perhaps barely — the moon reflects only about 12% of the sunlight that hits it. Now compare to the sun's direct light at noon — millions of times brighter. This difference shows the moon is a very weak reflector of light, not a generator like the sun.",
        keyPoints = listOf("Natural light sources: Sun (primary), stars, fireflies, fire.", "Artificial light sources: LED bulbs, incandescent bulbs, fluorescent tubes, lasers.", "Moon is NOT a light source — it reflects sunlight (non-luminous).", "Luminous bodies produce light; non-luminous bodies only reflect it."),
        source = "authored",
    ),
    "Transparent, Translucent, and Opaque Objects" to Lesson(
        explanation = "The ability of an object to let light pass through it depends on its material. TRANSPARENT objects allow all light to pass through clearly — you can see objects on the other side sharply. Examples: clear glass, clean water, clear plastic, air. TRANSLUCENT objects allow SOME light through but scatter it — you can tell there is light on the other side but cannot see clearly. Examples: frosted glass (bathroom windows), tracing paper, thin cloth, oiled paper, some plastics. OPAQUE objects do not allow any light to pass through — they form sharp shadows. Examples: wood, metal, brick, thick cardboard, most rocks. This classification is used in choosing materials: transparent for windows, opaque for walls, translucent for privacy glass.",
        example = "Bathroom windows use frosted (translucent) glass — light enters the room (keeping it bright) but people outside cannot see inside (privacy). This is a perfect real-life application of translucency. Clear glass windows in a living room use transparency to bring in maximum light and outside views.",
        keyPoints = listOf("Transparent: all light passes clearly (clear glass, clean water).", "Translucent: some light passes but is scattered (frosted glass, tracing paper).", "Opaque: no light passes, sharp shadows form (wood, brick, metal).", "Material choice for windows, walls, and privacy screens uses these properties."),
        source = "authored",
    ),
    "Formation of Shadows" to Lesson(
        explanation = "A SHADOW forms when an OPAQUE object blocks light rays, creating a dark area behind the object. For a shadow to form, three things are needed: (1) a source of light; (2) an opaque object; (3) a screen to show the shadow. Shadow SIZE depends on the distance between the object and the light source: closer to the source → bigger shadow; farther from source → smaller shadow. Shadow SHAPE is the silhouette (outline) of the object that faces the light. Shadow LENGTH depends on the ANGLE of the light: when the sun is low on the horizon (morning/evening), shadows are very long; when the sun is directly overhead at noon, shadows are very short. Sundials use shadow length and direction to tell time.",
        example = "Hold your hand in front of a torch in a dark room. Move your hand closer to the torch — the shadow of your hand on the wall grows larger. Move it farther — the shadow shrinks. Angle your hand to see how the shape changes. Sundials work on this principle — the shadow pointer (gnomon) casts a shadow on a calibrated face to indicate the time of day.",
        keyPoints = listOf("Shadows form when opaque objects block light, requiring: light source + opaque object + screen.", "Closer to the light source → larger shadow; farther → smaller shadow.", "Shadow length: longest at sunrise/sunset (sun low), shortest at noon (sun overhead).", "Sundials use shadow length and position to measure time."),
        source = "authored",
    ),
    "Reflection of Light — Mirrors and Shiny Surfaces" to Lesson(
        explanation = "REFLECTION is the bouncing back of light rays when they strike a surface. The LAW OF REFLECTION states: the angle of incidence equals the angle of reflection (both measured from a line perpendicular to the surface, called the normal). REGULAR REFLECTION: smooth, polished surfaces (mirrors, still water) reflect light in one direction, forming a clear image. DIFFUSE REFLECTION: rough surfaces (paper, road) scatter reflected light in many directions — no clear image. A PLANE MIRROR forms a VIRTUAL, ERECT (upright), LATERALLY INVERTED (left-right reversed) image of the same size as the object, at the same distance behind the mirror as the object is in front. Uses of mirrors: rear-view mirrors in vehicles, periscopes (submarines, tanks), kaleidoscopes, security mirrors in shops.",
        example = "Write your name on paper and hold it in front of a mirror — it appears reversed (left becomes right). This lateral inversion is why ambulances have AMBULANCE written backwards on the bonnet — it reads correctly in your rear-view mirror! Also notice: a mirror image is NOT upside down — only left-right reversed.",
        keyPoints = listOf("Reflection: light bounces off a surface (angle of incidence = angle of reflection).", "Smooth/shiny surfaces cause regular reflection (clear image); rough surfaces cause diffuse reflection.", "Plane mirror image: virtual, erect, same size, laterally inverted (left-right reversed).", "Ambulance bonnet writing, periscopes, and kaleidoscopes use mirror reflection."),
        source = "authored",
    ),
    "The Rainbow — Light and Colours" to Lesson(
        explanation = "White light (sunlight) is actually a mixture of seven colours — this was first demonstrated by Isaac Newton using a glass prism. When white light enters a prism, each colour bends by a different amount (REFRACTION) and they separate to form a SPECTRUM: Red, Orange, Yellow, Green, Blue, Indigo, Violet (ROYGBIV / VIBGYOR). A RAINBOW is nature's spectrum: formed when sunlight enters water droplets in the air after rain, each droplet acts like a tiny prism — white light splits into 7 colours and we see a curved arc of colours. Red is always at the top, violet at the bottom. We need the sun BEHIND us and rain AHEAD of us to see a rainbow.",
        example = "Hold a glass prism in sunlight — a rainbow appears on the wall! Or let sunlight hit a CD — you'll see rainbow colours. The CD surface has tiny grooves that diffract and split light into its colours, just like a prism. To see a rainbow outside: stand with your back to the sun, face the rain — the rainbow appears in the water-drop-filled air ahead of you.",
        keyPoints = listOf("White light is a mixture of 7 colours: VIBGYOR (Violet, Indigo, Blue, Green, Yellow, Orange, Red).", "Prisms and water droplets split white light into its colours (dispersion).", "Rainbow: sunlight + water droplets in air → spectrum of 7 colours in an arc.", "Red is always at the top of a rainbow; violet at the bottom."),
        source = "authored",
    ),
    "What Is Force? — Push and Pull" to Lesson(
        explanation = "A FORCE is a push or pull that acts on an object. Forces can: (1) make a stationary object move (pushing a ball); (2) stop a moving object (catching a ball); (3) change the speed of a moving object (kicking a slow ball harder); (4) change the direction of motion (turning a steering wheel); (5) change the shape of an object (squeezing clay, stretching a spring). Forces are measured in NEWTONS (N) using a spring balance. Force has both MAGNITUDE (how strong) and DIRECTION. Forces can be CONTACT forces (friction, normal force, applied force) or NON-CONTACT forces (gravity, magnetism, electrostatic force — they act without touching the object).",
        example = "Pull a rubber band and feel it pulling back — this is elastic force. Release it and it flies — force has caused motion. Throw a ball up — gravity (non-contact force) pulls it back down. A magnet attracts an iron nail without touching it — magnetic force is a non-contact force. All these are everyday examples of forces.",
        keyPoints = listOf("Force is a push or pull that can change an object's state, speed, direction, or shape.", "Forces are measured in Newtons (N).", "Contact forces: friction, push, pull. Non-contact forces: gravity, magnetism.", "Every force has magnitude (amount) and direction."),
        source = "authored",
    ),
    "Types of Motion — Linear, Circular, Oscillatory" to Lesson(
        explanation = "MOTION is the change in an object's position with time. TYPES of motion: LINEAR (RECTILINEAR): movement in a straight line (a car on a straight road, a ball rolled on a flat floor). CIRCULAR: movement along a circular path (merry-go-round, ceiling fan blades, Earth orbiting the Sun, clock hands). OSCILLATORY: to-and-fro repeated motion about a fixed central position (swing, pendulum of a clock, guitar string, heartbeat). RANDOM: movement in no predictable direction (dust particles, Brownian motion, insects flying). An object can have more than one type of motion simultaneously — the wheel of a moving cycle rotates (circular) and the cycle moves forward (linear) at the same time.",
        example = "A spinning top: it rotates (circular motion) and wobbles (oscillatory). An athlete running on a circular track shows circular motion. When the same athlete runs along the straight sections, it is linear. A tuning fork vibrates with oscillatory motion producing sound. Identifying the type of motion helps engineers design machines.",
        keyPoints = listOf("Linear: straight-line motion (car on a straight road).", "Circular: motion along a circle (fan blade, clock hand, Earth orbiting sun).", "Oscillatory: to-and-fro motion (swing, pendulum, guitar string).", "Random: unpredictable motion (dust particles, flying insects)."),
        source = "authored",
    ),
    "Friction — Friend and Enemy" to Lesson(
        explanation = "FRICTION is a force that opposes the relative motion of two surfaces in contact. It acts in the OPPOSITE direction to motion. CAUSES of friction: surface roughness — microscopic bumps and irregularities on surfaces interlock when they touch. TYPES: STATIC FRICTION (prevents a stationary object from moving); SLIDING FRICTION (opposes sliding motion); ROLLING FRICTION (opposes rolling; less than sliding friction — why wheels were invented). FRICTION IS USEFUL: we walk without slipping, we write on paper (pen tip on rough paper), brakes stop vehicles, we can grip and hold objects. FRICTION IS HARMFUL: machines heat up and wear out, fuel is wasted. To REDUCE friction: lubricants (oil, grease), streamlining (cars, aircraft), ball bearings, smooth surfaces.",
        example = "Try to slide a book across a smooth tabletop, then across a rough carpet — it's much harder on carpet (more friction). Apply oil to the carpet and try again — still hard because oil doesn't help on a very rough surface. Now ball bearings (tiny metal balls): place a book on marbles on the floor — it slides very easily. This is exactly how ball bearings in a wheel reduce friction to almost nil.",
        keyPoints = listOf("Friction opposes relative motion between surfaces in contact.", "Rough surfaces have more friction; smooth surfaces have less.", "Friction is useful: walking, writing, brakes. Harmful: machine wear, energy loss.", "Friction reduced by: lubricants (oil, grease), smooth surfaces, ball bearings."),
        source = "authored",
    ),
    "Simple Machines — Lever, Wheel, Inclined Plane, Pulley" to Lesson(
        explanation = "SIMPLE MACHINES are devices that make work easier by reducing the force needed or changing its direction. There are six classical simple machines. LEVER: a rigid bar that pivots on a FULCRUM — examples: seesaw, scissors, crowbar, forceps. Three classes based on fulcrum, effort, and load position. WHEEL AND AXLE: a large wheel attached to a smaller axle — doorknob, steering wheel, bicycle gear. PULLEY: a wheel with a rope over it — changes direction of force (flagpole), or reduces effort (compound pulley/block and tackle). INCLINED PLANE (RAMP): a sloping surface — reduces force needed to lift an object by increasing distance (wheelchair ramp, screw threads, wedge). WEDGE: two inclined planes back to back — axe, nail, knife. SCREW: inclined plane wrapped around a cylinder.",
        example = "Opening a screw cap: it is a screw (inclined plane wrapped around a cylinder). You rotate (turn) the cap through a large circular distance to move it a tiny vertical distance. This trade-off (more distance, less force) is the fundamental principle of all simple machines. Cutting vegetables with a knife: the knife blade is a wedge — a thin tapered edge that concentrates force into a tiny area.",
        keyPoints = listOf("Lever: rigid bar + fulcrum (seesaw, scissors, crowbar).", "Pulley: changes direction of force or reduces effort (flagpole, crane).", "Inclined plane: reduces effort by increasing distance (ramp, screw, wedge).", "All simple machines trade more distance for less force."),
        source = "authored",
    ),
    "How Machines Make Work Easier" to Lesson(
        explanation = "WORK (in physics) = Force × Distance. Simple machines do NOT reduce the total work done — they redistribute it. By using a machine, you can apply a SMALLER FORCE over a LARGER DISTANCE to do the same work. The MECHANICAL ADVANTAGE (MA) of a machine = Output Force ÷ Input Force. A lever with MA = 3 means: push with 10 N → lift 30 N load. Machines also change the DIRECTION of force (a pulley lets you pull down to lift an object up). COMPOUNDING machines: combining simple machines multiplies their advantage (bicycle uses wheel-axle + lever + chain-and-sprocket). Modern complex machines (cars, cranes, computers) are all combinations of simple machines.",
        example = "A flagpole uses a single fixed pulley: pull the rope DOWN → the flag goes UP. The force needed is the same as the flag's weight, but the direction is changed — it is more convenient to pull down than to climb the pole. A compound pulley (block and tackle) used by a construction crane: each additional pulley halves the force needed (but doubles the distance of rope pulled).",
        keyPoints = listOf("Machines don't reduce total work — they allow less force over more distance.", "Mechanical advantage = output force ÷ input force.", "Machines also change the direction of force for convenience.", "Complex machines are combinations of simple machines working together."),
        source = "authored",
    ),
    "What Is an Ecosystem?" to Lesson(
        explanation = "An ECOSYSTEM is a community of living organisms (plants, animals, microorganisms) interacting with each other and with their non-living environment (air, water, soil, sunlight, temperature) in a specific area. COMPONENTS: (1) BIOTIC (living) — producers (plants), consumers (animals: herbivores, carnivores, omnivores), and decomposers (bacteria, fungi). (2) ABIOTIC (non-living) — sunlight, water, air, temperature, soil, minerals. NUTRIENT CYCLING: decomposers break dead organisms into nutrients that return to the soil and are used by plants again — completing the cycle. ENERGY FLOW: solar energy enters through producers, flows through consumers, and is ultimately lost as heat. Ecosystems can be natural (forest, ocean) or artificial (farm, aquarium).",
        example = "A pond ecosystem: Water (abiotic) + sunlight (abiotic) + algae and aquatic plants (producers) + small fish, insects, and frogs (consumers) + bacteria in mud (decomposers). Remove the decomposers and dead organisms pile up — nutrients stop cycling and the ecosystem collapses. Every component matters.",
        keyPoints = listOf("Ecosystem: living (biotic) + non-living (abiotic) components interacting in a specific area.", "Biotic: producers (plants), consumers (animals), decomposers (bacteria/fungi).", "Abiotic: sunlight, water, air, soil, temperature.", "Decomposers cycle nutrients; solar energy flows through producers to consumers."),
        source = "authored",
    ),
    "Types of Ecosystems — Forest, Grassland, Desert, Aquatic" to Lesson(
        explanation = "Major ecosystem types: TROPICAL RAINFOREST: high rainfall (>2500 mm/year), dense trees, highest biodiversity — Amazon, Western Ghats of India. DECIDUOUS FOREST (monsoon forest): seasonal rainfall, trees shed leaves in dry season — most of India's forests. GRASSLAND: moderate rainfall, dominated by grasses, supports large herbivores (African savanna, Indian grasslands with tigers). DESERT: very low rainfall (<250 mm/year), extreme temperatures, specialised plants and animals (Thar Desert, Arabia). TUNDRA: cold, treeless, very short growing season (Arctic, Himalayas above tree line). AQUATIC — MARINE (oceans, coral reefs, mangroves: highest productivity, coral reefs are 'rainforests of the sea') and FRESHWATER (rivers, lakes, wetlands). Each ecosystem has unique food webs and adaptations.",
        example = "Sundarbans (West Bengal and Bangladesh): a mangrove ecosystem where land meets sea. Trees have prop roots (breathing roots for oxygen in waterlogged soil), tigers swim between islands hunting deer and fish, migratory birds nest in trees. This single ecosystem provides: timber, fish, protection from cyclones, and habitats for Bengal tigers — all ecosystem services from one area.",
        keyPoints = listOf("Tropical rainforest: highest biodiversity, dense trees, high rainfall.", "Desert: low rainfall, extreme temperatures, highly specialised organisms.", "Aquatic ecosystems: marine (oceans, coral reefs) and freshwater (rivers, lakes).", "Each ecosystem has unique food webs, species adaptations, and ecosystem services."),
        source = "authored",
    ),
    "Pollution — Types, Causes, and Effects on Living Things" to Lesson(
        explanation = "POLLUTION is the introduction of harmful substances or energy into the environment, disrupting natural systems. TYPES and their main causes and effects: AIR POLLUTION (vehicle exhaust, factories, burning) → respiratory disease, acid rain, global warming. WATER POLLUTION (untreated sewage, industrial waste, chemical runoff, plastic) → disease (cholera, typhoid), death of aquatic life, loss of drinking water. SOIL POLLUTION (pesticides, chemical fertilisers, plastic waste, industrial waste) → reduced soil fertility, loss of soil organisms, contamination of food crops. NOISE POLLUTION (traffic, construction, loudspeakers, firecrackers) → hearing loss, stress, sleep disruption, disrupted animal communication. LIGHT POLLUTION (excessive artificial light at night) → disrupts sleep cycles of humans and animals, confuses migratory birds.",
        example = "The Yamuna river in Delhi: upstream clean, then enters Delhi and receives untreated sewage, industrial effluents, and garbage — turns black and foamy (a sign of heavy pollution). Aquatic life cannot survive. Downstream, people who depend on the river for drinking water and bathing face health hazards. This is severe water pollution and its multiple effects on living beings.",
        keyPoints = listOf("Air pollution: vehicles, factories → respiratory disease, acid rain, climate change.", "Water pollution: sewage, industrial waste → disease, aquatic life death.", "Soil pollution: pesticides, plastics → reduced fertility, contaminated food.", "Noise and light pollution: stress, hearing loss, disruption of animal behaviour."),
        source = "authored",
    ),
    "The Three R's — Reduce, Reuse, Recycle" to Lesson(
        explanation = "The THREE R's are a hierarchy of waste management strategies: REDUCE (most important): use less in the first place — choose products with minimal packaging, turn off lights and taps, use both sides of paper. REUSE: find new uses for items before discarding — old jars as storage, worn shirts as cleaning rags, glass bottles refilled. RECYCLE: convert waste into new raw material — paper is pulped and reprocessed, glass is melted and remoulded, aluminium cans are melted and recast (recycling aluminium uses only 5% of the energy needed to make new aluminium from ore). REFUSE (sometimes added as the 4th R): say no to single-use plastics, unnecessary packaging. REPAIR: fix things instead of replacing them. The order matters — Reduce and Reuse are better than Recycling because recycling itself uses energy.",
        example = "An aluminium can is 100% recyclable and can be recycled indefinitely. In India, most aluminium waste (pots, foil) is collected by kabadi-wallahs (scrap dealers) and recycled — this is an effective informal recycling system. Contrast with plastic: most plastics can only be recycled once or twice before quality degrades, and many types are not recyclable at all — another reason to Reduce plastic use.",
        keyPoints = listOf("Reduce > Reuse > Recycle — in that order of priority.", "Reduce: use less, choose minimal packaging, save energy and water.", "Reuse: find new purposes for items; Recycle: convert waste into new materials.", "Recycling uses energy — reducing and reusing are more environmentally friendly."),
        source = "authored",
    ),
    "How We Can Protect Our Environment" to Lesson(
        explanation = "Environmental protection requires action at every level. AS INDIVIDUALS: carry cloth bags, avoid single-use plastic, save electricity and water, compost organic waste, choose local and seasonal food. AS A COMMUNITY: organise clean-up drives, plant trees, report illegal dumping, set up waste segregation. AS A COUNTRY (laws and policies): the Environment Protection Act (India, 1986) gives the government power to set pollution standards; National Green Tribunal (NGT) hears environment cases; Wildlife Protection Act (1972) protects endangered species; Forest Conservation Act (1980) controls deforestation. GLOBAL: Paris Climate Agreement (2015) — countries commit to reducing greenhouse gas emissions to limit global temperature rise to 1.5°C. The natural environment took billions of years to evolve — it is our responsibility to protect it.",
        example = "Chipko Movement (1973, Uttarakhand): women villagers hugged trees ('chipko' = to hug) to prevent them from being cut by logging contractors. This grassroots movement led to a ban on commercial felling in Himalayan forests and inspired the global tree-hugging environmental symbol. It shows ordinary people can protect the environment through non-violent collective action.",
        keyPoints = listOf("Individual actions: cloth bags, saving water/electricity, composting, local food.", "Community actions: tree planting, clean-up drives, waste segregation.", "Laws: Environment Protection Act, Wildlife Protection Act, Forest Conservation Act.", "Global: Paris Agreement limits temperature rise; every nation has a role to play."),
        source = "authored",
    ),
    "The Skeletal System — Bones and Their Functions" to Lesson(
        explanation = "The human skeleton has 206 bones in an adult (babies have ~270, which fuse as they grow). Functions of the skeleton: (1) SUPPORT: gives the body its shape and holds organs in place; (2) PROTECTION: skull protects brain, ribcage protects heart and lungs, vertebrae protect the spinal cord; (3) MOVEMENT: bones act as levers, moved by muscles attached via tendons; (4) BLOOD CELL PRODUCTION: red and white blood cells are made in bone marrow; (5) MINERAL STORAGE: bones store calcium and phosphorus. JOINTS are where two bones meet — MOVABLE JOINTS (ball-and-socket: shoulder, hip; hinge: knee, elbow; pivot: neck rotation) and FIXED JOINTS (skull bones, fused sacral vertebrae). CARTILAGE at joint surfaces acts as a cushion, preventing bone-to-bone rubbing.",
        example = "Feel your elbow — it bends in only one direction (hinge joint), like a door hinge. Now move your shoulder — it rotates in all directions (ball-and-socket joint). Feel your spine — individual vertebrae separated by cartilage discs, allowing flexible movement. These different joint types give different ranges of movement depending on what is needed for that body part.",
        keyPoints = listOf("206 bones in an adult; support, protect, enable movement, produce blood cells, store minerals.", "Skull: brain. Ribcage: heart/lungs. Vertebral column: spinal cord.", "Ball-and-socket joints: shoulder, hip (full rotation). Hinge joints: knee, elbow (one direction).", "Cartilage cushions joints; ligaments connect bone to bone; tendons connect muscle to bone."),
        source = "authored",
    ),
    "The Muscular System — Muscles and Movement" to Lesson(
        explanation = "The human body has over 600 muscles. Types: (1) SKELETAL (VOLUNTARY) MUSCLES: attached to bones via tendons; we control them consciously — moving limbs, facial expressions. They work in pairs (ANTAGONISTIC PAIRS): when the BICEP contracts (shortens) to lift the forearm, the TRICEP relaxes; to straighten the arm, the tricep contracts and bicep relaxes. (2) SMOOTH (INVOLUNTARY) MUSCLES: line the walls of internal organs (stomach, intestine, blood vessels); we cannot consciously control them — they work automatically for digestion and blood flow. (3) CARDIAC MUSCLE: only in the heart; works involuntarily, never tires, contracts rhythmically ~100,000 times per day throughout life. Muscles can only PULL (contract) — they cannot push, which is why they work in opposing pairs.",
        example = "Feel your upper arm while bending your elbow: the front (bicep) hardens (contracts/shortens). Now straighten your arm — feel the back (tricep) harden. These muscles take turns pulling in opposite directions. This antagonistic pair system is how all limb movement works. Now feel your stomach while it digests food — you cannot control those smooth muscle contractions.",
        keyPoints = listOf("Skeletal muscles: voluntary, attached to bones by tendons, work in antagonistic pairs.", "Smooth muscles: involuntary, line organs (stomach, intestines); control digestion and blood flow.", "Cardiac muscle: involuntary, only in heart, never tires, contracts ~100,000 times/day.", "Muscles can only pull (contract) — never push, hence antagonistic pairs."),
        source = "authored",
    ),
    "The Respiratory System — How We Breathe" to Lesson(
        explanation = "The respiratory system brings oxygen into the body and removes carbon dioxide. INHALATION: the DIAPHRAGM (dome-shaped muscle below the lungs) contracts and moves down; ribcage expands → lungs expand → air rushes in. EXHALATION: diaphragm relaxes and moves up; ribcage contracts → lungs compress → air is pushed out. Air passes through: nose (filters, warms, and moistens air) → pharynx/larynx (throat) → trachea (windpipe) → bronchi → bronchioles → ALVEOLI (tiny air sacs). The ALVEOLI are where gas exchange occurs: oxygen crosses the thin wall into blood capillaries; carbon dioxide crosses from blood into the alveolus. The lungs have about 300 million alveoli, providing a total surface area of ~70 square metres (size of a tennis court!) for efficient gas exchange.",
        example = "Hold your hand in front of your mouth and breathe out — you feel warmth and moisture. The air you exhaled is warm (body temperature) and humid (your lungs added moisture), and has more CO₂ than the air you inhaled. Blow onto a cold mirror — condensation appears immediately, showing the water vapour in your exhaled breath.",
        keyPoints = listOf("Inhalation: diaphragm contracts (moves down) → lungs expand → air drawn in.", "Exhalation: diaphragm relaxes → lungs compress → CO₂-rich air pushed out.", "Gas exchange in alveoli: O₂ enters blood; CO₂ enters alveolus.", "Alveoli provide ~70 m² surface area in the lungs for maximum gas exchange."),
        source = "authored",
    ),
    "The Circulatory System — Heart, Blood, and Blood Vessels" to Lesson(
        explanation = "The circulatory system transports oxygen, nutrients, hormones, and waste products throughout the body. The HEART is a fist-sized muscular pump with four chambers: two ATRIA (receive blood) and two VENTRICLES (pump blood out). The LEFT SIDE pumps oxygenated blood to all body parts (systemic circulation). The RIGHT SIDE receives deoxygenated blood from the body and pumps it to the LUNGS to pick up oxygen (pulmonary circulation). BLOOD VESSELS: ARTERIES carry blood AWAY from the heart (thick, muscular walls to withstand high pressure); VEINS carry blood TOWARDS the heart (thinner walls, have valves to prevent backflow); CAPILLARIES are microscopic (1 cell thick) and exchange nutrients and gases with body cells. BLOOD consists of: RED BLOOD CELLS (carry oxygen via haemoglobin), WHITE BLOOD CELLS (fight infection), PLATELETS (clotting), PLASMA (liquid base carrying dissolved substances).",
        example = "Feel your PULSE at your wrist (radial artery) — each beat = one heartbeat. Average: 60–100 beats/minute at rest; 150–200 during intense exercise. Each beat pumps blood through the body. Calculate: at 70 beats/min × 60 min × 24 hours = 100,800 beats/day! Your heart does this every day for your entire life without a break — it is the hardest-working muscle in your body.",
        keyPoints = listOf("Heart: 4 chambers (2 atria + 2 ventricles); left side: systemic; right side: pulmonary circulation.", "Arteries: away from heart (high pressure); veins: to heart (valves); capillaries: gas/nutrient exchange.", "Red blood cells carry O₂; white blood cells fight infection; platelets clot blood; plasma transports.", "Pulse rate = heartbeats per minute; rises during exercise as muscles need more oxygen."),
        source = "authored",
    ),
    "Keeping Our Body Healthy — Exercise, Sleep, and Hygiene" to Lesson(
        explanation = "Health is not just the absence of disease — it is complete physical, mental, and social wellbeing (WHO definition). EXERCISE: regular physical activity strengthens the heart, builds muscles and bones, improves lung capacity, regulates weight, boosts mood (releases endorphins), and reduces risk of diabetes and heart disease. Children need 60 minutes of moderate-vigorous activity daily. SLEEP: during sleep, the brain consolidates memories, the body repairs tissues, and growth hormone is released — critical for development. Sleep-deprived children have poor concentration, weaker immunity, and slower growth. 9–11 hours nightly for school-age children. HYGIENE: handwashing (before eating, after toilet) prevents spread of infectious diseases; oral hygiene prevents tooth decay and gum disease; clean water and sanitation prevent diarrhoea and cholera. BALANCED DIET + ADEQUATE WATER are equally essential.",
        example = "Research shows that students who sleep 9+ hours score better on tests than those sleeping 6 hours — even if the well-slept students studied less. This is because the sleeping brain consolidates learning, moving information from short-term to long-term memory. Sports + sleep + good food = best conditions for a child's brain and body development.",
        keyPoints = listOf("Exercise: 60 min/day for children; strengthens heart, muscles, bones; boosts mood.", "Sleep: 9–11 hours/night for children; brain consolidates memory; growth hormone released.", "Hygiene: handwashing, brushing teeth, clean water prevent most infectious diseases.", "Health = physical + mental + social wellbeing, maintained by exercise, sleep, hygiene, and diet."),
        source = "authored",
    ),
    // ── End of Class 4 Science authored lessons ───────────────────────
    // ── Class 4 SST authored lessons ─────────────────────────────
    "Major Landforms — Mountains, Plateaus, and Plains" to Lesson(
        explanation = "Earth's surface has three major landforms. MOUNTAINS are high, steep landforms with narrow peaks — the Himalayas in north India are the world's highest range, formed by the collision of the Indian and Eurasian tectonic plates 50 million years ago. PLATEAUS are elevated flat-topped landforms with steep sides — the Deccan Plateau covers most of peninsular India, an ancient lava-formed tableland. PLAINS are flat, low-lying areas formed by river sediment — the Indo-Gangetic Plain is one of the world's most fertile and densely populated regions.",
        example = "Travel across India and you cross all three: the flat fertile Punjab plains (great for wheat farming), the Deccan Plateau in Maharashtra (cotton, sugarcane), and the Himalayan foothills of Uttarakhand (apple orchards, tea). Each landform shapes the lifestyle, crops, and economy of people living there.",
        keyPoints = listOf("Mountains: high, steep, narrow peaks — Himalayas formed by plate collision", "Plateaus: elevated flat-top with steep sides — Deccan Plateau (lava-formed)", "Plains: flat, fertile, river-deposited — Indo-Gangetic Plain (most fertile)", "Landforms shape farming, climate, transport, and human settlement"),
        source = "authored",
    ),
    "Water Bodies — Rivers, Lakes, Seas, and Oceans" to Lesson(
        explanation = "Water covers about 71% of Earth's surface. OCEANS are the largest — the Pacific, Atlantic, Indian, Southern, and Arctic oceans. SEAS are smaller saltwater bodies partially enclosed by land — India is flanked by the Arabian Sea (west), Bay of Bengal (east), and Indian Ocean (south). RIVERS are flowing freshwater bodies — the Ganga, Brahmaputra, Yamuna, and Godavari are India's major rivers. LAKES are inland water bodies enclosed by land — Dal Lake (Kashmir), Chilika Lake (Odisha).",
        example = "India's river systems define its geography and history: the Ganga plain is India's most densely populated region; the Brahmaputra floods Assam annually but also makes it fertile; the Godavari and Krishna rivers are the lifelines of Telangana and Andhra Pradesh. The sea coast gave India trade with Rome, Arabia, and Southeast Asia for 2000+ years.",
        keyPoints = listOf("Oceans: 5 — Pacific (largest), Atlantic, Indian, Southern, Arctic", "Seas: smaller salt-water (Arabian Sea, Bay of Bengal)", "Rivers: flowing freshwater — Ganga, Brahmaputra, Yamuna, Godavari", "Lakes: enclosed inland water — Dal, Chilika, Wular, Lonar"),
        source = "authored",
    ),
    "India's Physical Features" to Lesson(
        explanation = "India's geography can be divided into distinct physical regions: (1) THE HIMALAYAS — young fold mountains in the north; (2) THE NORTHERN PLAINS — flat, fertile alluvial plains (Ganga-Yamuna-Brahmaputra); (3) THE PENINSULAR PLATEAU — the Deccan Plateau, an ancient rocky tableland; (4) THE COASTAL PLAINS — narrow strips along the east and west coasts; (5) THE THAR DESERT — arid region in Rajasthan; (6) THE ISLAND GROUPS — Andaman & Nicobar (Bay of Bengal) and Lakshadweep (Arabian Sea).",
        example = "Each region has a distinct character: Himalayas give India its northern rivers and weather patterns; the northern plains grow most of India's food; the Deccan Plateau holds mineral wealth (iron, coal, manganese); coastal plains support fishing and port cities; Thar Desert has adapted desert communities; island territories are vital for maritime security.",
        keyPoints = listOf("Himalayas: young fold mountains, highest peaks, source of northern rivers", "Northern Plains: fertile alluvial, densely populated, major food bowl", "Deccan Plateau: ancient lava rock, rich in minerals, cotton and sugarcane", "Thar Desert (Rajasthan): arid, low rainfall, adapted communities"),
        source = "authored",
    ),
    "How Landforms Affect Human Life" to Lesson(
        explanation = "Landforms directly determine how people live. MOUNTAIN communities: terrace farming on slopes; animal herding (sheep, yak, cattle); collection of forest produce; dependence on rivers for water; thick wool clothing; stone houses for insulation. PLAIN communities: intensive farming; large settlements and cities; trade and industry; cotton and light clothing. COASTAL communities: fishing; sea trade; rice and coconut farming; boats and harbours. DESERT communities: nomadic herding; water conservation (baolis, kunds); camel transport; heat-resistant mud houses.",
        example = "Compare a family in Ladakh (mountain) vs. a family in Punjab (plains) vs. a family in Kerala (coastal): Ladakh family herds yak, grows barley, wears heavy woollen goba robes, lives in thick stone houses. Punjab family grows wheat on tractors, lives in brick houses, wears cotton kurtas. Kerala family fishes in backwaters, grows coconuts and rice, lives in tiled-roof houses with verandas. Same country, three completely different lifestyles — all shaped by landforms.",
        keyPoints = listOf("Mountains: terrace farming, herding, thick clothing, stone houses", "Plains: intensive farming, dense cities, industry, cotton clothing", "Coastal: fishing, sea trade, rice and coconut, harbours", "Desert: camel herding, water conservation, mud houses, minimal vegetation"),
        source = "authored",
    ),
    "Maps — Showing Landforms and Water Bodies" to Lesson(
        explanation = "PHYSICAL MAPS show the natural features of Earth's surface — landforms and water bodies — using colours and contour lines. Colour convention: deep blue = deep ocean; light blue = shallow water and rivers; green = low plains; yellow = higher plains and plateaus; light brown = highlands; dark brown/grey = mountains and high peaks; white = snow and glaciers. CONTOUR LINES connect points of equal elevation — closely spaced lines mean steep slopes; widely spaced lines mean gentle slopes.",
        example = "Reading a physical map of India: the north shows white/dark brown (Himalayas), transitioning to green (Ganga plain), then light brown (Deccan Plateau), and blue strips on three sides (Arabian Sea, Bay of Bengal, Indian Ocean). The Thar Desert shows up as yellow-brown on the northwest. Rivers appear as blue lines threading through the land.",
        keyPoints = listOf("Physical maps: show natural features using colour elevation scale", "Green = low plains; yellow/brown = plateaus; dark brown = mountains; blue = water", "Contour lines: equal elevation; close spacing = steep; wide spacing = gentle", "Always check the map legend/key before reading any map"),
        source = "authored",
    ),
    "Globe — Model of the Earth" to Lesson(
        explanation = "A GLOBE is a spherical model of the Earth — the only truly accurate representation of our planet's shape, size, and the relative positions of continents and oceans. Unlike flat maps, a globe has no distortion. Key features: the NORTH POLE (top) and SOUTH POLE (bottom) are the axis endpoints; the EQUATOR is the imaginary line around the middle; MERIDIANS (longitude lines) run from pole to pole; PARALLELS (latitude lines) run horizontally. The Earth rotates on its axis (tilted at 23.5°) once every 24 hours, giving us day and night.",
        example = "Hold a globe and spin it — you are simulating the Earth's 24-hour rotation. Tilt it 23.5° — that tilt is why we have seasons. Find India — it is in the northern, eastern part of the globe, between the Equator and the Tropic of Cancer. Now find Australia — it is in the southern hemisphere, directly below India across the Indian Ocean.",
        keyPoints = listOf("Globe: only accurate model of Earth (no distortion)", "North Pole (top) and South Pole (bottom) = axis endpoints", "Equator: imaginary middle circle dividing Northern and Southern hemispheres", "Earth's 23.5° tilt causes seasons; 24-hour rotation causes day and night"),
        source = "authored",
    ),
    "Hemispheres — Northern, Southern, Eastern, Western" to Lesson(
        explanation = "The EQUATOR (0° latitude) divides Earth into NORTHERN HEMISPHERE (above) and SOUTHERN HEMISPHERE (below). The PRIME MERIDIAN (0° longitude, through Greenwich, London) divides Earth into EASTERN HEMISPHERE (0°–180° East) and WESTERN HEMISPHERE (0°–180° West). India lies in the NORTHERN and EASTERN hemispheres. Australia is in the Southern and Eastern hemispheres — its seasons are opposite to India's (December = summer in Australia). The Americas are in the Western Hemisphere.",
        example = "Because India is in the Northern Hemisphere, its summer is June–September (when the sun is overhead in the north). Australia, in the Southern Hemisphere, has its summer in December–February (when the sun is overhead in the south). This is why Australians play cricket in December sunshine while Indians have winter fog.",
        keyPoints = listOf("Equator (0°lat): divides N and S hemispheres", "Prime Meridian (0°lon): divides E and W hemispheres", "India: Northern + Eastern hemispheres (8°N–37°N, 68°E–97°E)", "Southern hemisphere: seasons opposite to northern (Australia's Christmas is summer)"),
        source = "authored",
    ),
    "Latitudes and Longitudes — Introduction" to Lesson(
        explanation = "LATITUDE lines (parallels) run horizontally — they measure distance north or south of the Equator (0° to 90°N or 90°S). Important parallels: Equator (0°), Tropic of Cancer (23.5°N — passes through India), Tropic of Capricorn (23.5°S), Arctic Circle (66.5°N), Antarctic Circle (66.5°S). LONGITUDE lines (meridians) run vertically from pole to pole — they measure distance east or west of the Prime Meridian (0° to 180°E or 180°W). Together, latitude and longitude form a grid that locates any point on Earth precisely.",
        example = "The Tropic of Cancer (23.5°N) passes through India — through Gujarat, Rajasthan, MP, Chhattisgarh, Jharkhand, West Bengal, Tripura, Mizoram. Places on the Tropic of Cancer get the sun directly overhead on June 21 (summer solstice) — the longest day of the year. India Standard Time is based on 82.5°E longitude (passing through Mirzapur, UP).",
        keyPoints = listOf("Latitude: horizontal lines, 0°(Equator) to 90°N/S — measure N-S position", "Longitude: vertical lines, 0°(Prime Meridian) to 180°E/W — measure E-W position", "Tropic of Cancer (23.5°N): passes through 8 Indian states", "Grid: latitude + longitude together locate any point on Earth"),
        source = "authored",
    ),
    "Scale and Symbols on a Map" to Lesson(
        explanation = "MAP SCALE is the ratio between distance on a map and actual distance on Earth. If scale = 1:1,000,000, then 1 cm on the map = 1,000,000 cm = 10 km on the ground. A LARGE SCALE map (e.g., 1:10,000) shows a small area in great detail — like a city map. A SMALL SCALE map (e.g., 1:10,000,000) shows a large area in less detail — like a map of India. MAP SYMBOLS are standardised representations of real features — agreed upon so that any person with the legend can read the map.",
        example = "Survey of India topographic maps use standardised symbols: a blue line = river; dotted blue = seasonal river; parallel red lines = national highway; crossed black lines = railway; a small flag = school; a cross = hospital; a crescent = mosque; a trident = temple. The map legend explains every symbol. Without reading the legend first, a map is confusing.",
        keyPoints = listOf("Scale: ratio of map distance to real distance (1 cm = X km)", "Large scale (1:10,000): small area, lots of detail; Small scale (1:10,000,000): large area, less detail", "Symbols: standardised representations of real features", "Always read the legend/key before using a map"),
        source = "authored",
    ),
    "Types of Maps — Physical, Political, and Thematic" to Lesson(
        explanation = "Maps come in many types, each serving a different purpose. PHYSICAL MAPS show natural features — landforms, rivers, mountains — using colour and contour lines. POLITICAL MAPS show human-made divisions — countries, states, capitals, cities, and boundaries. THEMATIC MAPS show one specific theme: rainfall map (precipitation distribution); population map (density); mineral map (resource locations); soil map; vegetation map. Most atlases contain all three types. Choosing the right map type is crucial — asking the wrong map for the wrong information gives no answer.",
        example = "Question: 'What is the capital of Maharashtra?' → Political map. Question: 'Does Maharashtra get heavy or light rainfall?' → Rainfall thematic map. Question: 'How high is the Sahyadri range?' → Physical map with contours. Same state, three different maps answering three different questions — each map type has its purpose.",
        keyPoints = listOf("Physical: landforms, rivers, mountains — natural features", "Political: countries, states, capitals, boundaries — human divisions", "Thematic: one specific topic (rainfall, population, minerals, vegetation)", "Match the map type to your question — wrong map type = wrong answer"),
        source = "authored",
    ),
    "Weather vs Climate — What Is the Difference?" to Lesson(
        explanation = "WEATHER is the day-to-day state of the atmosphere at a specific place — temperature, humidity, precipitation, wind speed, and cloud cover. It changes rapidly and is short-term. CLIMATE is the average weather pattern of a region over a long period (typically 30+ years) — it is predictable and relatively stable. Climatologists study climate; meteorologists forecast weather. India's climate is called 'monsoon climate' — characterised by distinct wet (June–September) and dry seasons. Climate shapes architecture, agriculture, clothing, and culture.",
        example = "Delhi's weather today: 38°C, partly cloudy, southwesterly winds — this is TODAY's weather. Delhi's climate: hot summers (40–45°C), mild winters (5–15°C), most rain in July–August from monsoon, dry October–May. Climate is what you expect; weather is what you get. The saying: 'Climate is what you plan for, weather is what you get.'",
        keyPoints = listOf("Weather: day-to-day, short-term, variable atmospheric conditions", "Climate: long-term average (30+ years), predictable pattern of a region", "India's climate: tropical monsoon — hot summers, rainy monsoon, mild winter", "Climate shapes: farming calendar, house design, clothing, festivals, economy"),
        source = "authored",
    ),
    "Factors Affecting Climate — Latitude, Altitude, Distance from Sea" to Lesson(
        explanation = "Three main factors determine a region's climate: (1) LATITUDE: areas near the Equator (low latitude) receive more direct sunlight → hotter. Areas near the poles (high latitude) receive less direct sunlight → colder. (2) ALTITUDE: temperature decreases ~6.5°C for every 1000 m rise. Shimla (2200 m) is cooler than nearby Chandigarh (321 m) despite similar latitude. (3) DISTANCE FROM SEA: coastal areas have moderate temperatures (sea moderates heat and cold). Inland areas have extreme temperatures (very hot summers, very cold winters).",
        example = "Compare: Chennai (coastal, low latitude, hot and humid), Shimla (high altitude, cool), Jodhpur (inland, semi-arid, extreme temperatures). Explain why Darjeeling tea grows in Darjeeling (altitude + frequent mist + heavy rainfall) but not in Kolkata (low altitude, hot). Altitude, latitude, and proximity to the sea together explain nearly every climate difference across India.",
        keyPoints = listOf("Latitude: lower (nearer Equator) = hotter; higher (nearer poles) = colder", "Altitude: higher = colder (−6.5°C per 1000 m rise)", "Distance from sea: coastal = moderate; inland = extreme temperatures", "All three factors interact — e.g., Mumbai: low latitude + coastal = hot and humid"),
        source = "authored",
    ),
    "India's Seasons — Summer, Monsoon, Winter" to Lesson(
        explanation = "India has four main seasons: (1) SUMMER (March–May): hot, dry; temperatures reach 45–50°C in northwest; loo winds in Punjab/Rajasthan. (2) SOUTHWEST MONSOON (June–September): brings 70–80% of India's annual rainfall; arrives in Kerala around June 1. (3) RETREATING MONSOON / NORTHEAST MONSOON (October–December): monsoon withdraws; Tamil Nadu and southeast coast get rainfall from northeast monsoon. (4) WINTER (December–February): cool to cold in north India; mild in south; snowfall in the Himalayas and Kashmir.",
        example = "India's agricultural calendar is tied to seasons: kharif crops (rice, cotton) sown with monsoon onset (June), harvested October; rabi crops (wheat, mustard) sown post-monsoon (October), harvested March–April. Festivals align with seasons too: Makar Sankranti (harvest, January), Holi (spring, March), Onam (harvest, September), Diwali (autumn, October–November).",
        keyPoints = listOf("Summer (Mar–May): hot and dry, loo winds, highest temperatures in northwest", "Monsoon (Jun–Sep): 70–80% annual rainfall, arrives Kerala ~June 1", "Retreating monsoon (Oct–Dec): Tamil Nadu coast gets rain from NE monsoon", "Winter (Dec–Feb): cold in north, mild in south, snow in Himalayas"),
        source = "authored",
    ),
    "The Indian Monsoon — Importance and Impact" to Lesson(
        explanation = "The SOUTHWEST MONSOON is India's lifeline — it brings 70–80% of the country's annual rainfall between June and September. Mechanism: in summer, the land heats faster than the sea, creating low pressure over land; moisture-laden winds from the Indian Ocean rush inland, cool as they rise over the Ghats and Himalayas, and release rain. A GOOD MONSOON means full rivers, good crops, full reservoirs — prosperity. A FAILED MONSOON means drought, crop failure, water shortage, and hardship. The monsoon is often called 'the real finance minister of India.'",
        example = "When the monsoon fails (like in 2002 — only 81% of normal rainfall): farmers in Maharashtra and Rajasthan face crop failure; reservoirs in cities like Chennai fall dangerously low; government declares drought relief. When monsoon is excess (like floods in Assam 2020): rivers overflow, villages submerge, crops destroyed, people displaced. India's economy and food security are deeply tied to this annual weather event.",
        keyPoints = listOf("Southwest Monsoon (Jun–Sep): 70–80% of India's annual rainfall", "Mechanism: differential heating → low pressure over land → ocean winds rush in → rise and cool → rain", "Good monsoon: full rivers, good crops, prosperity; Failed monsoon: drought, scarcity", "'The real Finance Minister of India' — its performance shapes the economy"),
        source = "authored",
    ),
    "Extreme Weather Events — Cyclones, Droughts, and Floods" to Lesson(
        explanation = "CYCLONES are intense low-pressure systems forming over warm tropical oceans, with very strong winds (150–250 km/h) and heavy rain. India's east coast (Bay of Bengal) faces more cyclones than the west coast. DROUGHTS occur when rainfall is significantly below normal for an extended period — crop failure, water shortage, and famine risk follow. Rajasthan, Maharashtra, and Bundelkhand are drought-prone. FLOODS result from excess rainfall overwhelming rivers' capacity — Assam (Brahmaputra), Bihar (Kosi), and coastal areas during cyclones regularly flood.",
        example = "Cyclone Amphan (2020): struck West Bengal and Odisha with 185 km/h winds — caused massive damage, millions displaced. Cyclone warning systems (INCOIS) gave 72-hour advance warning, allowing evacuation and saving thousands of lives. Compare: 1999 Odisha super cyclone killed 10,000+; 2019 Cyclone Fani (similar intensity) killed fewer than 100 due to better early warning and evacuation.",
        keyPoints = listOf("Cyclones: over Bay of Bengal, strong winds + heavy rain, east coast most vulnerable", "Droughts: insufficient rainfall, crop failure, water scarcity — Rajasthan/Maharashtra vulnerable", "Floods: excess rain or rivers overflow — Brahmaputra (Assam), Kosi (Bihar)", "Early warning systems and evacuation planning save lives from extreme events"),
        source = "authored",
    ),
    "What Are Natural Resources?" to Lesson(
        explanation = "NATURAL RESOURCES are materials and energy provided by nature that humans use. They fall into two types: RENEWABLE resources replenish naturally — sunlight, wind, water (through the water cycle), forests (if not over-harvested), and soil (if well managed). NON-RENEWABLE resources took millions of years to form and cannot be replenished in human timescales — coal, petroleum, natural gas, and minerals like iron ore and copper. Some resources (like fresh water) can be renewable but are becoming scarce because we use them faster than they replenish.",
        example = "India's renewable resources: the Thar Desert receives 300+ sunny days per year (solar energy potential — now the world's largest solar park is there at Bhadla). Western Ghats and northeast India have heavy rainfall for hydropower. Non-renewable: Jharkhand has coal; Odisha has iron ore; Rajasthan has zinc. The shift from coal to solar is India's effort to move from non-renewable to renewable energy.",
        keyPoints = listOf("Renewable: replenish naturally (sunlight, wind, water, forests, soil)", "Non-renewable: finite, millions of years to form (coal, oil, minerals)", "Some resources can be over-used until effectively non-renewable (fresh water)", "Conservation: using resources at rates that allow replenishment"),
        source = "authored",
    ),
    "Land as a Resource — Soil Types and Uses" to Lesson(
        explanation = "India has six major soil types: (1) ALLUVIAL SOIL — most widespread, formed by river deposits in the northern plains; very fertile; grows wheat, rice, sugarcane. (2) BLACK SOIL (Regur) — retains moisture, rich in iron; Deccan and central India; best for cotton. (3) RED AND YELLOW SOIL — less fertile, found in eastern and southern India. (4) LATERITE SOIL — formed in high rainfall areas, leached of nutrients; Kerala, Karnataka, northeast. (5) ARID/DESERT SOIL — sandy, low organic matter; Rajasthan. (6) FOREST SOIL — nutrient-rich where forest cover is thick.",
        example = "Match crops to soils: Punjab and UP (alluvial) → wheat and rice; Maharashtra (black) → cotton and soybean; Tamil Nadu (red laterite) → groundnut and millet; Kerala (laterite) → tea, coffee, rubber. Farmers choose crops based on what their soil supports — this is why India's agricultural map looks so different from region to region.",
        keyPoints = listOf("Alluvial: northern plains, most fertile, wheat-rice-sugarcane", "Black (Regur): Deccan plateau, retains moisture, best for cotton", "Laterite: high-rainfall areas, leached, tea/coffee/rubber", "Soil type determines which crops grow best — farmers adapt to their soil"),
        source = "authored",
    ),
    "Water — A Precious Resource and the Water Cycle" to Lesson(
        explanation = "The WATER CYCLE continuously moves water through Earth's systems: (1) EVAPORATION — solar energy converts liquid water from oceans, lakes, and rivers into water vapour; (2) TRANSPIRATION — plants release water vapour through leaves; (3) CONDENSATION — water vapour rises, cools, and forms clouds (tiny droplets around dust particles); (4) PRECIPITATION — water falls as rain, hail, or snow; (5) COLLECTION — water flows to rivers, soaks into the ground (groundwater), or collects in lakes and oceans. The cycle then repeats. Only ~2.5% of Earth's water is fresh, and only ~0.3% of that is accessible — making fresh water extremely precious.",
        example = "India's fresh water challenge: India has 16% of the world's population but only 4% of the world's fresh water. Bengaluru (once called India's 'Garden City') now faces severe water scarcity — groundwater depleted, lakes built over. Solutions being implemented: rainwater harvesting (mandatory in new buildings), lake restoration, and inter-basin water transfer projects.",
        keyPoints = listOf("Water cycle: evaporation → condensation → precipitation → collection → evaporation", "Only ~0.3% of Earth's water is accessible fresh water", "India: 16% world population, 4% world fresh water — extreme scarcity risk", "Conservation: rainwater harvesting, fixing leaks, reuse, efficient irrigation"),
        source = "authored",
    ),
    "Forests — Products, Wildlife, and Carbon Storage" to Lesson(
        explanation = "Forests are Earth's most biodiverse land ecosystems and provide critical services: PRODUCTS — timber, fuelwood, medicinal plants, fruits, honey, latex, resins. WILDLIFE HABITAT — home to thousands of species; India's forests shelter tigers, elephants, leopards, rhinoceroses, lions (Gir), and millions of bird and insect species. ECOSYSTEM SERVICES — absorbing CO₂ (carbon storage), releasing oxygen, maintaining rainfall patterns, preventing soil erosion, and recharging groundwater. India has about 21.7% forest and tree cover (Forest Survey of India 2021). India's tiger population has recovered from ~1800 (1970s) to 3000+ (2022) — a conservation success.",
        example = "The Sundarbans mangrove forest (West Bengal/Bangladesh): the world's largest mangrove — home to the Royal Bengal Tiger and protected by UNESCO. These forests protect the coast from cyclones and storm surges (they reduced damage from Cyclone Amphan in 2020). Destroying them for shrimp farms would remove this natural protection — and release massive stored carbon.",
        keyPoints = listOf("Forests provide: timber, medicines, food, oxygen, carbon storage, water cycle support", "Wildlife: India's forests shelter 80% of its biodiversity", "Deforestation causes: soil erosion, irregular rainfall, carbon release, species loss", "Conservation: Project Tiger, national parks, social forestry, JFM"),
        source = "authored",
    ),
    "Conservation — Why and How We Protect Natural Resources" to Lesson(
        explanation = "CONSERVATION means using natural resources wisely so they last for future generations. The THREE Rs: REDUCE (use less — turn off lights, use less plastic, avoid waste), REUSE (use items again — cloth bags, refill bottles), RECYCLE (turn old materials into new products — paper, glass, metal). SUSTAINABLE DEVELOPMENT means meeting today's needs without compromising future generations' ability to meet theirs — India's National Action Plan on Climate Change targets 50% renewable energy and massive tree planting. Individual actions matter: a family reducing water waste, refusing single-use plastic, or composting food waste contributes to conservation.",
        example = "India's conservation successes: Project Tiger (tiger population tripled); Project Elephant; Solar Energy push (world's 4th largest solar capacity); Swachh Bharat (sanitation); National River Conservation Plan (cleaning rivers). School actions: turning off taps, refusing plastic straws, planting trees on birthdays (instead of buying gifts), starting a school garden — all are real conservation actions.",
        keyPoints = listOf("Conservation: wise, sustainable use of resources for present AND future", "Three Rs: Reduce → Reuse → Recycle (in priority order)", "Sustainable development: present needs met without harming future availability", "India: Project Tiger, solar energy, rainwater harvesting — national conservation examples"),
        source = "authored",
    ),
    "What Is Agriculture and Who Are Farmers?" to Lesson(
        explanation = "AGRICULTURE is the cultivation of land, growing of crops, and rearing of animals for food and other products. It is humanity's oldest and most important economic activity. About 50% of India's workforce depends on agriculture. Types: SUBSISTENCE FARMING (growing mainly for the family's own consumption — common in tribal and hill areas); COMMERCIAL FARMING (growing for sale — Punjab's wheat, Andhra's rice); PLANTATION FARMING (large estates — Assam's tea, Kerala's rubber). India is among the world's top producers of milk, rice, wheat, sugarcane, cotton, and spices.",
        example = "Meet a farmer's year in Punjab: October — sow wheat seeds; November–February — tend the crop (irrigation, fertiliser, weed control); March–April — harvest wheat with combines; May–June — sell at the mandi (market); June — sow paddy rice with the monsoon rains; October — harvest rice. Two crops a year (double-cropping) in the fertile Punjab plains — made possible by canal and tube-well irrigation.",
        keyPoints = listOf("Agriculture: cultivating soil, growing crops, rearing animals", "Subsistence: grow for own consumption; Commercial: grow for sale", "India: 50% workforce in agriculture; top producer of milk, rice, wheat, sugarcane", "Punjab/Haryana: double-cropping (wheat + rice) with irrigation — India's food bowl"),
        source = "authored",
    ),
    "Types of Crops — Food, Cash, and Plantation" to Lesson(
        explanation = "FOOD CROPS are grown directly for human consumption — they are staple foods. India's major food crops: rice (east and south India), wheat (north India), maize, jowar, bajra (millets), and pulses (dal — chickpea, lentil, urad). CASH CROPS are grown for sale — they earn money for the farmer: cotton (Maharashtra, Gujarat), sugarcane (UP, Maharashtra), jute (West Bengal), tobacco (Andhra), oilseeds (groundnut, mustard). PLANTATION CROPS are grown on large estates in specific climate zones: tea (Assam, Darjeeling, Nilgiris), coffee (Karnataka, Kerala), rubber (Kerala), spices (Kerala — pepper, cardamom).",
        example = "Kerala is India's 'Spice Garden' — the reason Europeans came to India in the 1400s. Black pepper, cardamom, ginger, turmeric, and cloves grow in Kerala's humid hills. These spices were once more valuable than gold — driving the Age of Exploration. Today, Kerala earns significant foreign exchange from spice exports. This shows how cash and plantation crops can shape a region's entire history and economy.",
        keyPoints = listOf("Food crops: staple foods for eating (rice, wheat, pulses, millets)", "Cash crops: grown for sale (cotton, sugarcane, jute, tobacco, oilseeds)", "Plantation crops: large estates, specific climate zones (tea, coffee, rubber, spices)", "Kerala: 'Spice Garden of India'; Punjab: wheat bowl; UP: sugarcane leader"),
        source = "authored",
    ),
    "Kharif and Rabi Seasons" to Lesson(
        explanation = "India's agricultural year has two main crop seasons: KHARIF (summer/monsoon crops): sown at the beginning of the monsoon (June–July), harvested in October–November. They need warm temperatures and heavy rainfall. Major kharif crops: rice, maize, cotton, sugarcane, groundnut, soybean, bajra. RABI (winter crops): sown after the monsoon ends (October–November), harvested in March–April. They grow in cooler temperatures with less water. Major rabi crops: wheat, barley, mustard, peas, gram (chickpea). A third season, ZAID, falls between rabi and kharif (March–June) — watermelon, cucumber, and other fast-growing crops.",
        example = "The same field in Punjab in two seasons: April (after rabi harvest) — golden wheat fields being cut and threshed; May–June — fields ploughed and levelled; June (with monsoon) — rice seedlings transplanted into flooded paddies; October — green rice fields turning gold, ready for harvest. This double-cropping cycle feeds India — Punjab and Haryana supply most of India's rice and wheat to the central food reserve.",
        keyPoints = listOf("Kharif: monsoon crops (Jun–Jul sown, Oct–Nov harvested) — rice, cotton, sugarcane", "Rabi: winter crops (Oct–Nov sown, Mar–Apr harvested) — wheat, mustard, gram", "Zaid: short summer crops (Mar–Jun) — cucumber, watermelon", "Double-cropping (kharif + rabi in same field) maximises land use"),
        source = "authored",
    ),
    "Tools and Modern Technology in Farming" to Lesson(
        explanation = "Indian farming uses both traditional and modern tools. TRADITIONAL: wooden plough (hala) pulled by bullocks — still used in small farms and hilly areas; sickle (daranti) for hand-harvesting; wooden thresher. MODERN: tractor (replaces bullocks for ploughing and transport); seed drill (sows seeds in rows at correct depth); combine harvester (cuts, threshes, and cleans grain in one pass); drip and sprinkler irrigation (efficient water use); soil testing kits (check nutrient levels). The GREEN REVOLUTION (1960s–70s) introduced high-yielding variety (HYV) seeds, chemical fertilisers, and irrigation — transforming India from food scarcity to self-sufficiency.",
        example = "Before Green Revolution (1960): India faced food shortages, imported wheat from the US ('ship to mouth' situation). After Green Revolution: Punjab and Haryana adopted HYV wheat seeds developed by Norman Borlaug and M.S. Swaminathan — wheat production tripled within a decade. India became food-grain self-sufficient by 1970s. The challenge now: continuing to increase yield while reducing chemical input and water use (Evergreen Revolution).",
        keyPoints = listOf("Traditional tools: hala (plough), sickle, manual thresher — still used in small/hilly farms", "Modern: tractor, seed drill, combine harvester, drip irrigation", "Green Revolution (1960s–70s): HYV seeds + fertiliser + irrigation = food self-sufficiency", "Challenge today: sustainable farming — high yield with less water and fewer chemicals"),
        source = "authored",
    ),
    "Challenges Faced by Indian Farmers" to Lesson(
        explanation = "Indian farmers face multiple challenges: (1) MONSOON DEPENDENCE — 70% of farmland is rain-fed; drought = crop failure. (2) SMALL LAND HOLDINGS — average farm size ~1 hectare (very small); difficult to use large machines or get credit. (3) DEBT — borrowing for seeds, fertiliser, and equipment; if crops fail, debt spirals. (4) LOW PRICES — when too much crop is harvested, prices fall; farmers may sell below cost. (5) POST-HARVEST LOSSES — poor storage, cold chain infrastructure, and transport leads to 30–40% of produce rotting. (6) CLIMATE CHANGE — erratic rainfall, heat waves, and new pests threaten yields.",
        example = "The MGNREGA scheme (guaranteed 100 days of work) helps farmers during lean seasons. PM-KISAN gives ₹6000/year directly to small farmers. Crop insurance (PM Fasal Bima) compensates for crop loss. E-NAM (online market) lets farmers sell directly across states — avoiding middlemen. FPOs (Farmer Producer Organisations) aggregate small farmers to negotiate better prices. These are real government responses to real farmer challenges.",
        keyPoints = listOf("Monsoon dependence: 70% rain-fed; drought = crop failure", "Small holdings (~1 ha average): difficult to mechanise or get credit", "Debt cycle: borrow for inputs → crop failure → can't repay", "Solutions: MSP, crop insurance, e-markets, FPOs, irrigation expansion"),
        source = "authored",
    ),
    "What Is a Civilisation?" to Lesson(
        explanation = "A CIVILISATION is a complex, organised human society characterised by: (1) CITIES — large permanent settlements with specialised buildings; (2) WRITING — a system for recording language; (3) SPECIALISED OCCUPATIONS — beyond everyone farming, some are artisans, traders, priests, rulers; (4) GOVERNMENT — organised authority that makes rules and decisions; (5) ART AND ARCHITECTURE — reflecting the culture's values and beliefs; (6) TRADE — exchange of goods between communities. Civilisations typically develop near rivers because rivers provide water, fertile soil from annual floods, fish for food, and routes for trade.",
        example = "Compare: a hunting-gathering band of 30 people living in a forest (pre-civilisation) vs. Mohenjo-daro with 40,000 people — planned streets, brick buildings, a covered drainage system, potters, weavers, merchants, priests, and rulers. The complexity of social organisation, economy, and infrastructure distinguishes a civilisation from simpler societies.",
        keyPoints = listOf("Civilisation: cities, writing, specialised occupations, government, art, trade", "Why rivers: water + fertile soil + food + trade routes = ideal conditions", "World's first civilisations: Indus Valley, Mesopotamia (Tigris/Euphrates), Egypt (Nile), China (Yellow River)", "Specialisation: not everyone farms — some make pots, trade, rule, worship"),
        source = "authored",
    ),
    "Indus Valley Civilisation — Location and Major Cities" to Lesson(
        explanation = "The INDUS VALLEY CIVILISATION (also called the HARAPPAN CIVILISATION) flourished from approximately 2500 to 1700 BCE — making it one of the world's first urban civilisations, contemporaneous with ancient Egypt and Mesopotamia. It stretched across a vast area: present-day Pakistan (Sindh, Punjab) and northwest India (Gujarat, Rajasthan, Haryana). Key cities: HARAPPA (Punjab, Pakistan), MOHENJO-DARO (Sindh, Pakistan — the largest city), LOTHAL (Gujarat — a major port), DHOLAVIRA (Gujarat — UNESCO World Heritage Site), KALIBANGAN (Rajasthan), RAKHIGARHI (Haryana — possibly the largest site).",
        example = "At its height, Mohenjo-daro had an estimated population of 35,000–40,000 — larger than many modern Indian district towns. Its streets were planned in a grid, it had a massive public bath, a granary, and homes with private bathrooms connected to a covered drainage system. This level of urban sophistication in 2500 BCE is extraordinary — suggesting a highly organised society and capable central administration.",
        keyPoints = listOf("Harappan Civilisation: 2500–1700 BCE, across Pakistan and northwest India", "Major cities: Harappa, Mohenjo-daro (largest), Lothal (port), Dholavira", "Geographic spread: Indus River system + Saraswati River (now dry)", "Contemporaneous with Egypt and Mesopotamia — one of 3 great ancient civilisations"),
        source = "authored",
    ),
    "Town Planning — Drainage, Roads, and Buildings" to Lesson(
        explanation = "Harappan cities showed remarkable TOWN PLANNING: GRID LAYOUT — streets running north-south and east-west at right angles, creating neat rectangular blocks. CITADEL — a raised fortified area in the west with public buildings (granary, Great Bath, assembly halls). LOWER CITY — the residential area to the east with planned streets and homes. DRAINAGE — the most impressive feature: an underground brick-lined drainage system connecting every house to covered street drains with manholes for cleaning — more advanced than many 19th-century European cities. STANDARDISED BRICKS — bricks in a ratio 1:2:4 were used uniformly across the civilisation — indicating a central authority or shared standards.",
        example = "The GREAT BATH of Mohenjo-daro: 12 m × 7 m × 3 m deep, lined with precisely fitted bricks made watertight with bitumen (tar), with steps at each end, surrounded by changing rooms and galleries. The scale and craftsmanship suggest it was used for communal religious bathing — purification before worship. This is one of the earliest examples of a public building designed for a civic/religious purpose.",
        keyPoints = listOf("Grid layout: streets at right angles, north-south and east-west", "Citadel (west): public buildings — Great Bath, granary, assembly halls", "Drainage: covered underground brick drains, manholes — revolutionary sanitation", "Standardised bricks (1:2:4 ratio): evidence of central authority or shared standards"),
        source = "authored",
    ),
    "Trade, Crafts, and Daily Life in Indus Valley" to Lesson(
        explanation = "The Harappans were skilled CRAFTSPEOPLE: bronze tools and sculptures (the famous 'Dancing Girl'); carved steatite seals (with undeciphered script and animal motifs — used in trade); terracotta figurines and toys (a bullock cart, a bird whistle); shell bangles and beaded necklaces of carnelian, lapis lazuli, and gold; finely thrown pottery. TRADE: Harappan seals found in Mesopotamia prove long-distance trade — they likely exported cotton textiles, beads, shells, and ivory; imported metals and semi-precious stones. DAILY LIFE: they ate wheat, barley, rice (in some areas), fish, meat, and vegetables; played games (board games found); had indoor plumbing.",
        example = "The 'Dancing Girl' bronze statue (11 cm tall) found at Mohenjo-daro: a young woman standing confidently, one hand on her hip, wearing bangles from shoulder to wrist. Cast using the lost-wax technique — an advanced metallurgical method. This small statue tells us the Harappans valued artistic expression, had skilled bronze casters, and that women wore jewellery and danced. A single object reveals a civilisation.",
        keyPoints = listOf("Crafts: bronze tools/statues, carved seals, terracotta toys, beaded jewellery, pottery", "Trade: with Mesopotamia (seals found there); exported cotton, beads; imported metals", "Daily life: wheat/barley diet, indoor plumbing, board games, jewellery", "The undeciphered Indus Script: 400+ signs, written right-to-left, used on seals"),
        source = "authored",
    ),
    "Decline and Legacy of the Indus Valley Civilisation" to Lesson(
        explanation = "The Harappan Civilisation declined gradually between 1900–1700 BCE. Multiple theories: ENVIRONMENTAL CHANGE — the Saraswati River (which supported many cities) dried up due to tectonic shifts, reducing agriculture; FLOODING — evidence of repeated flooding at Mohenjo-daro; CLIMATE CHANGE — reduced monsoon rainfall leading to drought; EPIDEMIC — evidence of unburied bodies in Mohenjo-daro's final layers. LEGACY: the Harappans left foundational contributions — the concept of urban planning, standardised weights and measures, cotton textile production (the first civilisation to cultivate and weave cotton), and possibly early roots of practices seen in later Indian culture (e.g., the Pashupati seal may foreshadow Shiva worship).",
        example = "What happened to the Harappan people? They didn't disappear — they migrated. Archaeological evidence shows population movement to Gujarat, the Ganga plains, and south India after 1700 BCE. Their crafts, agricultural practices, and possibly their languages influenced later cultures. Some scholars connect the Dravidian languages (Tamil, Telugu, Kannada) to the Harappans — though this remains debated.",
        keyPoints = listOf("Decline: 1900–1700 BCE, multiple causes (river drying, flooding, climate, disease)", "The Harappans didn't vanish — they migrated and blended into later cultures", "Legacy: urban planning, standardised weights, cotton textiles, religious symbols", "Rediscovery: 1921–22 by R.D. Banerji (Mohenjo-daro) and D.R. Sahni (Harappa)"),
        source = "authored",
    ),
    "What Is a Constitution?" to Lesson(
        explanation = "A CONSTITUTION is the supreme fundamental law of a country — it establishes the framework for government, defines the rights of citizens, and sets limits on governmental power. It is the document that all other laws must conform to — if a law contradicts the Constitution, courts can strike it down. India's Constitution was drafted by a 299-member Constituent Assembly (1946–49), chaired by Dr B.R. Ambedkar as Chairman of the Drafting Committee. It was adopted on 26 November 1949 (Constitution Day) and came into force on 26 January 1950 (Republic Day). It is the world's longest written constitution with 395 articles, 8 schedules (now 12), and 22 parts.",
        example = "Why India needed a Constitution in 1950: after 200 years of British rule, India needed to establish: how the government would be structured (who has what power); what rights citizens would have (preventing the abuse of power that occurred under colonial rule); how India's extraordinary diversity (languages, religions, castes, regions) would be managed democratically. The Constitution was the answer to all these questions simultaneously.",
        keyPoints = listOf("Constitution: supreme law, all other laws must conform to it", "India's Constitution: adopted 26 Nov 1949, in force 26 Jan 1950 (Republic Day)", "Dr B.R. Ambedkar: Chairman of Drafting Committee — 'Father of Indian Constitution'", "World's longest written constitution: 395 articles, 12 schedules, 22 parts"),
        source = "authored",
    ),
    "Fundamental Rights of Indian Citizens" to Lesson(
        explanation = "FUNDAMENTAL RIGHTS (Part III, Articles 12–35) are the most important rights guaranteed to every Indian citizen by the Constitution — they cannot be taken away by ordinary law and are enforceable in courts. The six Fundamental Rights: (1) RIGHT TO EQUALITY (Articles 14–18): equality before law, no discrimination, abolition of untouchability; (2) RIGHT TO FREEDOM (Articles 19–22): speech, expression, assembly, movement, occupation; (3) RIGHT AGAINST EXPLOITATION (Articles 23–24): no forced labour, no child labour in hazardous industries; (4) RIGHT TO FREEDOM OF RELIGION (Articles 25–28); (5) CULTURAL AND EDUCATIONAL RIGHTS (Articles 29–30): minorities may protect culture and establish institutions; (6) RIGHT TO CONSTITUTIONAL REMEDIES (Article 32): right to go to court if other rights are violated.",
        example = "How Fundamental Rights protect you in daily life: A teacher cannot be discriminated against for their caste (Right to Equality). You can write an article criticising the government (Right to Freedom of Speech). A child cannot be made to work in a factory (Right Against Exploitation). You can pray in any religion (Freedom of Religion). If any of these rights is violated, you can go directly to the Supreme Court (Article 32) — the 'heart and soul of the Constitution' according to Ambedkar.",
        keyPoints = listOf("6 Fundamental Rights guaranteed to every citizen, enforceable in courts", "Right to Equality: equal before law, no discrimination, untouchability abolished", "Right to Freedom: speech, assembly, movement, occupation, privacy", "Right to Constitutional Remedies (Art.32): go to Supreme Court if rights violated"),
        source = "authored",
    ),
    "Fundamental Duties" to Lesson(
        explanation = "FUNDAMENTAL DUTIES (Article 51A, Part IVA) were added by the 42nd Constitutional Amendment in 1976, on the recommendations of the Swaran Singh Committee. There are now 11 Fundamental Duties. Key duties: respect the Constitution, National Flag, and National Anthem; uphold India's sovereignty and integrity; defend the country; promote harmony among all sections; protect the natural environment; develop scientific temper; safeguard public property; provide education to children aged 6–14 (added in 2002). Duties are moral obligations — unlike Rights, they are generally not directly enforceable in courts, though they inform the interpretation of laws.",
        example = "Fundamental Duties in everyday life: picking up litter (protecting the environment); standing for the National Anthem (respecting national symbols); voting in elections (participating in democracy); paying taxes honestly (supporting public services); ensuring your children go to school (education duty). These are not legally enforced for most, but they define the responsible citizen India's Constitution envisions.",
        keyPoints = listOf("11 Fundamental Duties, added 1976 (42nd Amendment)", "Duties: respect Constitution/Flag/Anthem; defend country; promote harmony; protect environment", "Moral obligations — guide citizen behaviour, generally not directly enforceable", "Complement Rights: Rights without Duties are incomplete citizenship"),
        source = "authored",
    ),
    "Democracy — How India Is Governed" to Lesson(
        explanation = "DEMOCRACY comes from Greek: demos (people) + kratos (rule) — rule by the people. India is a REPRESENTATIVE DEMOCRACY — citizens elect representatives who govern on their behalf. India's democracy is also: CONSTITUTIONAL (governed by the Constitution, not by the will of one person); PARLIAMENTARY (the executive — PM and Cabinet — is drawn from and accountable to the legislature); FEDERAL (powers divided between Centre and States); SECULAR (no official state religion); SOCIALIST (the state works for equitable distribution of resources). India holds elections every 5 years — with 950+ million eligible voters, it is the world's largest democratic exercise.",
        example = "India's 2024 General Election: ~970 million eligible voters; ~650 million votes cast; 543 Lok Sabha seats contested; 8000+ candidates. The Election Commission of India — an independent constitutional body — conducts the election. This massive democratic exercise runs over 6 weeks, with different states voting on different days. The scale is unmatched anywhere in the world.",
        keyPoints = listOf("Democracy: rule by the people through elected representatives", "India's democracy: Constitutional, Parliamentary, Federal, Secular, Socialist", "Lok Sabha elections: every 5 years, 543 seats, 950+ million eligible voters", "Election Commission: independent body ensuring free and fair elections"),
        source = "authored",
    ),
    "The Three Branches of Government — Legislature, Executive, Judiciary" to Lesson(
        explanation = "India's government is divided into three independent branches to prevent any one branch from having too much power (SEPARATION OF POWERS with CHECKS AND BALANCES): (1) LEGISLATURE (Parliament = Lok Sabha + Rajya Sabha): makes laws. Lok Sabha — 543 directly elected members; Rajya Sabha — 245 indirectly elected members. (2) EXECUTIVE (President + PM + Cabinet): implements laws and runs the government. President is constitutional head; PM leads the real executive. (3) JUDICIARY (Supreme Court + High Courts + District Courts): interprets laws, resolves disputes, and can strike down laws that violate the Constitution. Each branch checks the others — Parliament can question the Executive; the Judiciary can overrule both.",
        example = "Example of checks and balances: Parliament passes a law banning a religion (hypothetical). → Supreme Court strikes it down as unconstitutional (violates Right to Freedom of Religion). Parliament is checked by the Judiciary. Real example: the Supreme Court struck down Section 66A of the IT Act (2015) as it violated free speech — the judiciary checking the legislature.",
        keyPoints = listOf("Legislature (Parliament): makes laws — Lok Sabha + Rajya Sabha", "Executive (President + PM + Cabinet): implements laws, runs government", "Judiciary (Supreme Court + High Courts): interprets laws, checks constitutionality", "Separation of powers + checks and balances: prevents abuse of power"),
        source = "authored",
    ),
    "Why Do We Need Local Government?" to Lesson(
        explanation = "LOCAL GOVERNMENT is the tier of government closest to the people — it manages local day-to-day issues that the State and Central governments are too distant and too busy to handle directly. Local government responsibilities: local roads and pavements; street lighting; water supply and drainage; sanitation and garbage collection; local markets; birth and death registration; maintenance of parks and public spaces; implementation of welfare schemes. The 73rd (1992) and 74th (1992) Constitutional Amendments gave local governments constitutional status — making them the 'third tier' of India's federal structure.",
        example = "Why local government matters: if a streetlight is broken in your neighbourhood, writing to the Prime Minister is impractical. Your ward councillor (Urban) or Panchayat member (Rural) is the right person — they know your neighbourhood, can visit the site, and can order repairs within days. Local government is democracy at its most immediate and practical level.",
        keyPoints = listOf("Local government: manages day-to-day local issues (roads, water, sanitation, lights)", "73rd Amendment: constitutional status for Panchayati Raj (rural)", "74th Amendment: constitutional status for Urban Local Bodies", "Third tier: local → state → central (three-tier federal structure)"),
        source = "authored",
    ),
    "Gram Panchayat — Village Level Governance" to Lesson(
        explanation = "A GRAM PANCHAYAT is the local government for one or a group of villages — the most grassroots level of India's democratic system. Structure: GRAM SABHA (all adult voters of the village — the primary democratic body); GRAM PANCHAYAT (elected council of 5–31 ward members + Sarpanch as head). Elections every 5 years. Responsibilities: local roads and paths, village water supply (handpumps, taps), sanitation (toilets, drains), maintenance of ponds and common land, street lighting, school buildings, implementing MGNREGA (guaranteed rural employment), PM Awas Yojana (housing), and collecting local taxes. The Gram Panchayat receives funds from the State Finance Commission and Central Finance Commission.",
        example = "A functioning Gram Panchayat in action: Anita Devi, a Dalit woman elected Sarpanch in Bihar, calls a Gram Sabha meeting. 200 villagers attend. They vote to use MGNREGA funds to build a concrete road connecting the village to the main road (previously impassable in monsoon). The Panchayat prepares the plan, hires local workers (including women), pays wages directly to bank accounts. The road is built. This is democracy working at the most local level.",
        keyPoints = listOf("Gram Panchayat: elected village council; Sarpanch = elected head", "Gram Sabha: all adult voters — primary democratic body of the village", "Responsibilities: roads, water, sanitation, MGNREGA, PM Awas Yojana implementation", "Elections every 5 years; reservation for SC, ST, OBC, women"),
        source = "authored",
    ),
    "Panchayati Raj — Three-Tier Structure" to Lesson(
        explanation = "PANCHAYATI RAJ INSTITUTIONS (PRIs) form a three-tier democratic structure in rural India, mandated by the 73rd Constitutional Amendment (1992): (1) GRAM PANCHAYAT — village level (population: a few hundred to a few thousand); (2) PANCHAYAT SAMITI / TALUKA PANCHAYAT / MANDAL PARISHAD — block level (group of villages, population: 50,000–1,00,000); (3) ZILA PARISHAD — district level (governing the rural areas of an entire district). The Constitution mandates reservation of seats for Scheduled Castes, Scheduled Tribes, OBCs, and at least one-third for women (many states now have 50% women's reservation). Panchayati Raj manages 29 subjects listed in the 11th Schedule.",
        example = "The three tiers working together: a district in Rajasthan wants to improve girls' school attendance. Zila Parishad (district) allocates funds. Panchayat Samiti (block) identifies which villages have poor attendance. Gram Panchayats (village) launch local awareness campaigns, ensure girl-friendly toilets are built in schools, and monitor attendance. Three tiers, one goal, different roles.",
        keyPoints = listOf("Three tiers: Gram Panchayat → Block Panchayat → Zila Parishad", "73rd Amendment (1992): constitutional status, mandatory reservations", "29 subjects in 11th Schedule: local development, agriculture, primary education, health", "Women's reservation (min. 1/3, many states 50%): millions of women in governance"),
        source = "authored",
    ),
    "Urban Local Bodies — Municipality and Corporation" to Lesson(
        explanation = "Urban Local Bodies (ULBs) are local governments for towns and cities — mandated by the 74th Constitutional Amendment (1992). Three types by population: (1) NAGAR PANCHAYAT — transitional areas (rural becoming urban, smaller towns); (2) MUNICIPAL COUNCIL (Nagar Palika) — smaller cities (population ~1–10 lakh); (3) MUNICIPAL CORPORATION (Mahanagar Palika) — large cities (1 million+). WARD — the smallest unit of urban local government; each ward has an elected COUNCILLOR (Corporator). The Mayor is the head of a Municipal Corporation (directly elected in some states). ULBs manage 18 subjects listed in the 12th Schedule including: water supply, drainage, roads, public health, parks, slaughterhouses, and public amenities.",
        example = "BMC (Brihanmumbai Municipal Corporation): Mumbai's civic body, one of Asia's wealthiest municipalities. It manages: 1,200+ km of roads, water supply for 12+ million people, 13 hospitals, 1,200+ schools, solid waste management (9,000+ tonnes/day), and maintains Mumbai's flooding response system. Annual budget: ~₹50,000 crore. This shows the scale of urban governance in India's largest cities.",
        keyPoints = listOf("Nagar Panchayat: transitional areas; Municipal Council: mid-size cities; Municipal Corporation: large cities (1M+)", "Ward: smallest unit; Councillor/Corporator elected by ward residents", "12th Schedule: 18 subjects including water, drainage, roads, public health, parks", "Famous corporations: BMC (Mumbai), NDMC (Delhi), BBMP (Bengaluru)"),
        source = "authored",
    ),
    "Local Government Services — Water, Roads, Sanitation" to Lesson(
        explanation = "Local governments provide three essential daily services: WATER SUPPLY — Gram Panchayats manage village hand-pumps, overhead tanks, and piped water (Jal Jeevan Mission aims for tap water to every rural household by 2024); cities have water treatment plants, reservoir management, and distribution networks managed by municipalities. ROADS — Gram Panchayats build and maintain village roads; municipalities maintain city roads; PMGSY (Pradhan Mantri Gram Sadak Yojana) has connected 97%+ of unconnected villages with all-weather roads. SANITATION — Swachh Bharat Mission (rural: household toilets; urban: scientific waste disposal) is implemented through Panchayats and municipalities.",
        example = "Jal Jeevan Mission progress: in 2019, only 17% of rural households had piped water. By 2023, 65%+ have tap connections. This transformation happened through Gram Panchayats managing water supply committees (Paani Samitis), maintaining pipes, and collecting user fees. Local ownership of water supply is the key to sustainability.",
        keyPoints = listOf("Water: Jal Jeevan Mission — tap water to every rural household through Panchayats", "Roads: PMGSY — 97%+ villages connected; municipalities maintain city roads", "Sanitation: Swachh Bharat Mission — household toilets + scientific waste disposal", "Local government = the bridge between national policies and local lives"),
        source = "authored",
    ),
    "Types of Transport — Land, Water, Air" to Lesson(
        explanation = "Transport moves people and goods. Three types: LAND TRANSPORT — roads (cars, buses, trucks, cycles, autorickshaws) and railways (trains). India has 63 million+ registered vehicles and the world's 4th largest rail network. WATER TRANSPORT — coastal shipping (ports), inland waterways (rivers, canals), and ocean shipping. India has 12 major ports and 200+ minor ports. AIR TRANSPORT — domestic airlines (IndiGo, Air India, Vistara) and international airports. India has 140+ airports; aviation is the fastest-growing sector. Each mode has its trade-off: roads are flexible but congested; rail is cheap for bulk goods; air is fast but expensive; water is cheapest for very heavy goods but slow.",
        example = "Moving a tonne of coal from Jharkhand to Mumbai: by road — expensive, slow, polluting, damages roads. By rail — cheap, reliable, high capacity — India Railways moves 1+ billion tonnes of freight per year. By sea from a coastal port — cheapest for large volumes. The right choice depends on distance, speed, cost, and type of goods.",
        keyPoints = listOf("Land: roads (flexible, congested) and railways (cheap bulk freight, high capacity)", "Water: coastal shipping + inland waterways — cheapest for heavy bulk goods", "Air: fastest, most expensive — for perishables, passengers, urgent cargo", "India: 4th largest rail network; 12 major ports; 140+ airports"),
        source = "authored",
    ),
    "India's Road and Railway Network" to Lesson(
        explanation = "ROADS: India has 6.37 million km of roads — 2nd largest in the world. Classified as: National Highways (NH — connecting major cities, ~1,40,000 km, maintained by NHAI); State Highways (SH — within states); District Roads; Village Roads. The GOLDEN QUADRILATERAL (GQ) is a 6-lane expressway connecting Delhi, Mumbai, Chennai, and Kolkata — ~5846 km, handling 40% of road traffic. The NORTH-SOUTH and EAST-WEST CORRIDOR connects Srinagar to Kanyakumari and Porbandar to Silchar. RAILWAYS: Indian Railways — 13 zones, 68,000+ km of track, 7,000+ stations, 13,000+ trains daily, 8+ billion passengers/year, 1 billion+ tonnes of freight. Fastest trains: Vande Bharat Express.",
        example = "The Konkan Railway (760 km, Mumbai to Mangaluru): built through the challenging Western Ghats terrain with 91 tunnels (including the 6.5 km Karbude Tunnel) and 2000 bridges. Completed in 1998 — engineering marvel that connected coastal Karnataka and Goa to Mumbai by rail for the first time, transforming these regions economically.",
        keyPoints = listOf("India: 6.37 million km roads (2nd world); 68,000+ km rail track (4th world)", "National Highways: ~1,40,000 km, maintained by NHAI, connect major cities", "Golden Quadrilateral: Delhi-Mumbai-Chennai-Kolkata, 5846 km, 40% of road traffic", "Indian Railways: 8 billion+ passengers/year, 1 billion+ tonnes freight/year"),
        source = "authored",
    ),
    "Mass Media — Newspapers, Radio, Television" to Lesson(
        explanation = "MASS MEDIA are channels that communicate to large audiences simultaneously. PRINT MEDIA: India has ~1 lakh registered newspapers and magazines in 100+ languages — the largest in the world by number of publications. RADIO: All India Radio (AIR/Akashvani) — broadcasts in 23 languages and 146 dialects; reaches 99% of India's geographic area; critical for remote and tribal areas. FM radio has grown in cities. TELEVISION: Doordarshan (public broadcaster) + 900+ private channels. India has 200 million+ TV households. Role in democracy: media inform citizens, expose corruption, enable public debate, and hold government accountable — the 'Fourth Estate' (fourth pillar of democracy after legislature, executive, judiciary).",
        example = "How All India Radio saved lives during the 2004 tsunami: within hours, AIR broadcast warnings in Tamil, Telugu, and Malayalam to coastal communities — helping many evacuate. Commercial radio stations in cities couldn't reach these remote coastal villages. This shows why public broadcasting in local languages remains essential even in the digital age.",
        keyPoints = listOf("Print: India has 1 lakh+ registered publications in 100+ languages (world's largest)", "Radio: AIR/Akashvani — 23 languages, 146 dialects, reaches 99% geographic area", "Television: Doordarshan + 900+ private channels, 200 million+ households", "Media = Fourth Estate: inform citizens, expose corruption, enable democratic debate"),
        source = "authored",
    ),
    "Digital Communication — Internet and Mobile Phones" to Lesson(
        explanation = "DIGITAL COMMUNICATION uses electronic devices and the internet to transmit information instantly. India's digital story: in 2010, India had 100 million internet users; by 2024, 900 million+. The Jio revolution (2016) — ultra-cheap 4G data — made India the world's largest data consumer. KEY DIGITAL SERVICES in India: UPI (Unified Payments Interface) — digital payments (5 billion+ transactions/month); Aadhaar — biometric identity for 1.3 billion people; DigiLocker — digital documents; CoWIN — vaccine registration; eNAM — online agricultural market; ONDC — digital commerce. India leads the world in UPI adoption and digital public infrastructure.",
        example = "How digital transformed a farmer's life: Ramesh, a farmer in Madhya Pradesh, now: checks wheat prices on eNAM before selling (was cheated by middlemen before); receives MGNREGA wages directly to his Jan Dhan bank account via DBT (no middleman); uses PM Kisan app to check subsidy status; consults Kisan Call Centre for crop disease advice; pays school fees via UPI. Five transformations — all from one smartphone.",
        keyPoints = listOf("India: 900 million+ internet users; world's largest data consumer (post-Jio 2016)", "UPI: 5 billion+ transactions/month — world-leading digital payments", "Aadhaar: biometric identity for 1.3 billion, enables direct benefit transfer", "Digital India: eNAM, DigiLocker, CoWIN, ONDC — transforming governance and commerce"),
        source = "authored",
    ),
    "How Transport and Communication Connect India" to Lesson(
        explanation = "Transport and communication are the circulatory system of a nation — they connect people, markets, ideas, and opportunities. Effects of improved transport: farmers access distant markets (better prices); workers migrate to cities for jobs; tourists visit remote areas (local economy grows); emergency services reach disaster areas faster; military can defend borders. Effects of improved communication: students access online education from remote areas; patients receive telemedicine consultations; citizens access government services digitally; news reaches everyone instantly; cultural exchange connects different regions.",
        example = "Before and after: Before the Konkan Railway, coastal Karnataka to Mumbai took 24+ hours by road (if passable in monsoon). After: 8 hours by train — fish from Mangaluru reach Mumbai fresh; students from Udupi can study in Mumbai and return on weekends; tourism to Gokarna and Karwar boomed. One railway line transformed an entire region's economy and connections.",
        keyPoints = listOf("Transport: connects farmers to markets, patients to hospitals, tourists to destinations", "Communication: enables remote education, telemedicine, e-governance, news access", "India's goal: connect every village by road (PMGSY) and broadband (BharatNet)", "National integration: transport and communication help Indians feel ONE nation"),
        source = "authored",
    ),
    "Unity in Diversity — Languages, Religions, and Festivals" to Lesson(
        explanation = "India is home to: 1,600+ mother tongues (22 scheduled languages); 6 major religions (Hinduism, Islam, Christianity, Sikhism, Buddhism, Jainism) + hundreds of tribal faiths; 4 major racial groups; hundreds of castes and communities; dozens of distinct regional cuisines, dress styles, and art forms. Yet Indians share: one Constitution, one democracy, one national anthem ('Jana Gana Mana'), common national festivals (Independence Day, Republic Day), shared history, and a common aspiration of being Indian. This is UNITY IN DIVERSITY — the principle that national unity is strengthened, not weakened, by celebrating diversity.",
        example = "A single Indian street tells the story: a Sikh dhabawala serves food next to a Muslim fruit seller; a Hindu temple and a mosque stand on the same block; children in school uniforms — Hindu, Christian, Muslim — play together; on Diwali, all light diyas; on Eid, sweets are shared with everyone; on Christmas, carols play in the marketplace. This street is India's Constitution in daily action.",
        keyPoints = listOf("India: 1600+ languages, 6 major religions, hundreds of cultures — extraordinary diversity", "22 scheduled languages in the Constitution's 8th Schedule", "Shared: Constitution, democracy, national symbols, Independence Day, Republic Day", "Unity in diversity: celebrating difference while sharing a national identity"),
        source = "authored",
    ),
    "Classical Dance and Music Forms of India" to Lesson(
        explanation = "India has 8 CLASSICAL DANCE FORMS recognised by the Sangeet Natak Akademi, each rooted in a regional tradition, classical texts (especially Natya Shastra by Bharata Muni), and temple heritage: BHARATANATYAM (Tamil Nadu), KATHAK (North India — Lucknow and Jaipur gharanas), ODISSI (Odisha), KUCHIPUDI (Andhra Pradesh), KATHAKALI (Kerala — known for elaborate costumes and makeup), MANIPURI (Manipur), MOHINIYATTAM (Kerala), SATTRIYA (Assam — from Vaishnavite monasteries). CLASSICAL MUSIC has two traditions: HINDUSTANI (North India — influenced by Persian-Mughal traditions; ragas, gharanas, instruments: sitar, tabla, sarod, santoor) and CARNATIC (South India — ancient, less influenced by outside traditions; veena, mridangam, ghatam).",
        example = "Kathak: North India's classical dance, developed in Mughal courts — it blends Hindu devotional tradition (gopika/Krishna stories) with Persian-influenced footwork, spins (chakkar), and expressive storytelling. A Kathak dancer in full performance combines 200 ankle bells, intricate footwork, facial expressions (abhinaya), and spinning sequences — all telling a story from mythology. One art form, centuries of history.",
        keyPoints = listOf("8 classical dances: Bharatanatyam (TN), Kathak (N.India), Odissi (Odisha), Kuchipudi (AP), Kathakali (Kerala), Manipuri (Manipur), Mohiniyattam (Kerala), Sattriya (Assam)", "Hindustani music: North India, Persian influence, sitar/tabla/sarod", "Carnatic music: South India, ancient tradition, veena/mridangam", "Natya Shastra (Bharata Muni): ancient treatise on performing arts, basis of classical traditions"),
        source = "authored",
    ),
    "Monuments and World Heritage Sites" to Lesson(
        explanation = "India has 42 UNESCO WORLD HERITAGE SITES (as of 2023) — 34 cultural and 8 natural. Major cultural sites: TAJ MAHAL (Agra — Mughal mausoleum built by Shah Jahan, 1653); QUTUB MINAR (Delhi — 72.5 m, world's tallest brick minaret, 12th century); HAMPI (Karnataka — ruins of the Vijayanagara Empire, 14th–16th century); AJANTA AND ELLORA CAVES (Maharashtra — Buddhist, Hindu, and Jain cave art, 2nd BCE–7th CE); RED FORT (Delhi — Mughal palace, UNESCO 2007); MAHABODHI TEMPLE (Bihar — where Buddha attained enlightenment). Natural sites: KAZIRANGA (Assam — one-horned rhino), SUNDARBANS (West Bengal — Royal Bengal Tiger), WESTERN GHATS (biodiversity hotspot).",
        example = "The significance of Hampi: in the 14th–16th centuries, the Vijayanagara Empire's capital Hampi was one of the world's largest cities — contemporary travellers from Arabia and Portugal described it as grander than Rome. Its ruins today — the Vittala Temple with its musical pillars, the Lotus Mahal, the royal enclosures — tell the story of a great Indian civilisation that flourished before the Mughal period.",
        keyPoints = listOf("India: 42 UNESCO World Heritage Sites (34 cultural + 8 natural)", "Taj Mahal: Shah Jahan's mausoleum for Mumtaz Mahal, completed 1653, Agra", "Ajanta Caves: Buddhist paintings 2nd BCE–6th CE, Maharashtra", "Natural sites: Kaziranga (rhino), Sundarbans (tiger), Western Ghats (biodiversity)"),
        source = "authored",
    ),
    "Traditional Crafts and Art Forms" to Lesson(
        explanation = "India's traditional crafts are living heritage — skills passed from generation to generation. Major craft traditions: MADHUBANI PAINTING (Bihar — bright geometric patterns, mythology, on paper/fabric); WARLI PAINTING (Maharashtra — tribal art, white geometric shapes on terracotta/red background); PATTACHITRA (Odisha — cloth paintings depicting Jagannath stories); GOND ART (Madhya Pradesh — tribal dot-and-line paintings); KALAMKARI (Andhra Pradesh — hand-painted/printed fabric depicting mythology); PHULKARI (Punjab — embroidery on silk/cotton). GEOGRAPHICAL INDICATION (GI) TAGS protect craft names — only actual producers in the designated area can use the name: Darjeeling Tea, Kanchipuram Silk, Banarasi Saree, Mysore Silk, Kolhapuri Chappal.",
        example = "Madhubani painting story: traditionally painted by women of the Mithila region (Bihar) on freshly plastered walls and floors during festivals and weddings using natural colours (turmeric, indigo, flowers). After the 1934 Bihar earthquake, the government encouraged women to paint on paper to preserve the tradition and generate income. Today, Madhubani paintings sell worldwide — a tradition saved by documentation and commercialisation.",
        keyPoints = listOf("Madhubani (Bihar), Warli (Maharashtra), Pattachitra (Odisha), Gond (MP), Kalamkari (AP)", "GI Tags: legally protect traditional crafts from imitation — Darjeeling Tea, Banarasi Silk", "Crafts = livelihood for millions of artisan communities across India", "Preservation: government craft boards, fairs (Crafts Mela), design institutes support craftspeople"),
        source = "authored",
    ),
    "Preserving Culture — Museums, Festivals, and Education" to Lesson(
        explanation = "CULTURE PRESERVATION keeps traditions, art, languages, and knowledge alive for future generations. Three main institutions: MUSEUMS — collect, conserve, research, and display cultural artefacts. Major Indian museums: National Museum (New Delhi), Indian Museum (Kolkata — Asia's oldest, 1814), CSMVS (Mumbai), Government Museum (Chennai). FESTIVALS — living culture: Kumbh Mela (world's largest human gathering, UNESCO Intangible Heritage), Diwali, Eid, Christmas, Holi, Baisakhi, Bihu, Pongal, Onam — each carries stories, rituals, and community bonds. EDUCATION — school curricula include history, art, languages; National Book Trust, Sahitya Akademi, and Sangeet Natak Akademi support literature, performing arts, and culture.",
        example = "The Kumbh Mela: held every 12 years at Prayagraj (confluence of Ganga, Yamuna, and mythical Saraswati), 6 years at Haridwar. The 2019 Kumbh attracted 240 million visitors over 50 days — the largest peaceful human gathering in history. It is simultaneously a religious event, a cultural fair, a marketplace, and a social gathering — multiple layers of living culture in one event.",
        keyPoints = listOf("Museums: collect, conserve, display — National Museum (Delhi), Indian Museum (Kolkata)", "Festivals: living culture — Kumbh Mela (UNESCO), Diwali, Eid, Holi, Onam, Bihu", "Education: NCERT curriculum, Sahitya Akademi, Sangeet Natak Akademi support culture", "Intangible heritage: oral traditions, dance, music, festivals — equally important as monuments"),
        source = "authored",
    ),
    // ── End of Class 4 SST authored lessons ───────────────────────
    // ── Class 4 English authored lessons (NCERT Marigold 4) ──────
    // Unit 1
    "Poem — Wake Up! (Rhyme, Rhythm, and Nature)" to Lesson(
        explanation = "The poem 'Wake Up!' by C.E. Mudie invites children to leave their beds and experience the fresh morning world. RHYME is when the ending sounds of lines match (e.g., 'day' and 'play'). RHYTHM is the musical beat of a poem — created by the pattern of stressed and unstressed syllables. Nature imagery — birdsong, sunlight, dewdrops — fills the poem with sensory detail. Reading poetry aloud helps you feel the rhythm and appreciate the rhyme scheme. In Class 4, you are expected to read, recite, and discuss what the poem makes you feel.",
        example = "Clap your hands while saying a nursery rhyme — each clap falls on a stressed syllable. That beat is RHYTHM. Now notice which words at line endings sound alike — those are the RHYMES. In 'Wake Up!': the morning is personified as calling to you — a technique that makes the poem feel alive and personal.",
        keyPoints = listOf("Rhyme: matching end sounds (day/play, light/bright)", "Rhythm: the beat of a poem — felt when read aloud", "Nature imagery: sensory words that describe the morning world", "Theme: awakening, nature's beauty, starting a new day"),
        source = "authored",
    ),
    "Story — Neha's Alarm Clock (Reading Comprehension)" to Lesson(
        explanation = "Reading comprehension means fully understanding a text — its main idea, details, characters, and message. When reading a story like 'Neha's Alarm Clock', use the FIVE Ws strategy: Who is it about? What happens? Where does it take place? When does it happen? Why do things happen as they do? Good readers also INFER — they read between the lines and figure out things the author doesn't state directly. After reading, summarise the story in 2–3 sentences to check your understanding.",
        example = "After reading 'Neha's Alarm Clock', ask: Who is the main character? (Neha) What is the problem? (She struggles to wake up on time) How does she solve it? (Sets an alarm) What is the lesson? (Responsibility and time management). Answering these proves comprehension — not just that you read the words, but that you understood the story.",
        keyPoints = listOf("Use Five Ws: Who, What, Where, When, Why", "Infer: figure out what the author implies but doesn't state", "Summarise: retell the main points in 2–3 sentences", "Main idea vs. details: the main idea is what the WHOLE story is about"),
        source = "authored",
    ),
    "Nouns — Common, Proper, and Collective" to Lesson(
        explanation = "A NOUN is a naming word. There are three types you study in Class 4: (1) COMMON NOUNS name general people, places, and things (city, dog, book). (2) PROPER NOUNS name specific people, places, and things — always capitalised (Mumbai, Riya, Ganga). (3) COLLECTIVE NOUNS name a group of things treated as one unit (a flock of birds, a bunch of grapes, a team of players). In India, you encounter collective nouns often: a parliament of owls, a pride of lions, a school of fish.",
        example = "Proper nouns in India: Sachin Tendulkar (person), Bengaluru (city), Taj Mahal (monument), Diwali (festival). Each is specific and unique — always write them with a capital letter. Collective nouns: a class of students, a herd of cattle, a bunch of bananas, a gaggle of geese — each names a group as a single unit.",
        keyPoints = listOf("Common: general (city, dog, book)", "Proper: specific + always CAPITALISED (Mumbai, Riya)", "Collective: group as one unit (flock, herd, team, bunch)", "Test: can you put 'the' before a specific name? If it needs a capital → proper noun"),
        source = "authored",
    ),
    "Sentence Types — Statements and Questions" to Lesson(
        explanation = "English sentences serve different purposes. A STATEMENT (declarative sentence) gives information and ends with a full stop: 'The sun rises in the east.' A QUESTION (interrogative sentence) asks for information and ends with a question mark: 'Where does the sun rise?' To convert a statement to a question in English: move the helping verb to the front, or add 'do/does/did'. Questions can also start with question words (Who, What, Where, When, Why, How). Exclamatory sentences express strong emotion and end with '!'.",
        example = "Statement: 'India is a beautiful country.' → Question: 'Is India a beautiful country?' Or: 'What kind of country is India?' Statement: 'She goes to school every day.' → Question: 'Does she go to school every day?' The verb 'does' is added at the front, and 'goes' changes back to 'go' (base form).",
        keyPoints = listOf("Statement: gives information, ends with full stop (.)", "Question: asks for information, ends with question mark (?)", "Exclamation: strong emotion, ends with exclamation mark (!)", "Converting statement → question: move helping verb to front, or add do/does/did"),
        source = "authored",
    ),
    "Writing — Describing Your Morning Routine" to Lesson(
        explanation = "A ROUTINE DESCRIPTION describes regular activities in sequence. Key features: (1) Use SEQUENCE WORDS to show order: first, then, next, after that, finally. (2) Use PRESENT SIMPLE TENSE for habitual actions: 'I wake up at 6 AM every day.' (3) Include specific SENSORY DETAILS to make it vivid. (4) Organise as a paragraph with a topic sentence, middle details, and a concluding sentence. A well-written routine description is clear, specific, and logically ordered.",
        example = "Topic sentence: 'My morning begins before the rest of the house wakes up.' Supporting sentences: 'First, I wash my face with cold water. Then I drink a glass of warm turmeric milk. Next, I sit by the window and listen to birds before packing my school bag. Finally, I eat a breakfast of idli and chutney with my mother.' Concluding sentence: 'By 7:30 AM, I am ready and energised for the school day ahead.'",
        keyPoints = listOf("Sequence words: first, then, next, after that, finally", "Present simple tense for regular/habitual actions", "Topic sentence → supporting details → concluding sentence", "Sensory details make descriptions vivid and engaging"),
        source = "authored",
    ),
    // Unit 2
    "Poem — Noses (Sensory Language and Descriptive Words)" to Lesson(
        explanation = "The poem 'Noses' explores our sense of smell through playful, descriptive language. SENSORY LANGUAGE uses words that trigger the five senses — sight, sound, smell, taste, and touch — helping readers experience a poem or story rather than just read it. DESCRIPTIVE WORDS (adjectives and adverbs) paint pictures in the mind: instead of 'a flower', write 'a delicate, pink jasmine smelling of moonlight'. In Class 4, learning to use sensory language is a key writing skill.",
        example = "Smell words: fragrant, pungent, musty, fresh, putrid, sweet, acrid. Practise describing familiar Indian smells: 'the sharp, golden smell of fresh halwa frying in ghee', 'the clean, petrichor smell of rain on hot Delhi roads', 'the smoky sweetness of incense at a temple'. These specific sensory phrases are far more powerful than 'it smelled nice'.",
        keyPoints = listOf("Sensory language: words that appeal to all five senses", "Smell words: fragrant, pungent, musty, fresh, acrid", "Descriptive words (adjectives): make nouns specific and vivid", "Replace vague words ('nice', 'good') with specific sensory language"),
        source = "authored",
    ),
    "Story — The Little Fir Tree (Plot and Characters)" to Lesson(
        explanation = "Every story has a PLOT (the sequence of events) and CHARACTERS (the people or animals the story is about). The standard plot structure: (1) EXPOSITION — introduce characters and setting; (2) RISING ACTION — problem develops; (3) CLIMAX — the most dramatic/tense moment; (4) FALLING ACTION — consequences; (5) RESOLUTION — how it ends. In 'The Little Fir Tree', the fir tree is the main character who goes through a series of wishes, each bringing unexpected consequences — this rising action builds the story's lesson.",
        example = "Plot of The Little Fir Tree: Exposition — a small fir tree is unhappy with its needle leaves. Rising action — it wishes for gold leaves (stolen), glass leaves (shattered), lettuce leaves (eaten by goat). Climax — bare in winter, it finally appreciates its own needles. Resolution — the tree learns contentment. Each wish = a new complication in the rising action.",
        keyPoints = listOf("Plot: exposition → rising action → climax → falling action → resolution", "Character: revealed through actions, thoughts, dialogue", "The Little Fir Tree's moral: contentment — be grateful for what you have", "Rising action = the series of complications before the climax"),
        source = "authored",
    ),
    "Adjectives — Describing Nouns" to Lesson(
        explanation = "ADJECTIVES give more information about nouns by describing their quality, size, colour, number, or origin. They answer: What kind? How many? Which one? Adjectives come before the noun they describe ('a tall tree') or after a linking verb ('the tree is tall'). In English, when multiple adjectives are used, there is a natural order: Opinion → Size → Age → Shape → Colour → Origin → Material → Purpose + NOUN. (e.g., 'a beautiful large old round green Indian wooden writing desk'). You don't need to memorise all positions — just note that English speakers naturally follow this order.",
        example = "Practise with Indian examples: 'a fragrant yellow marigold garland', 'a heavy iron temple bell', 'three small mischievous brown squirrels'. Notice how naturally the adjectives flow. Replacing adjectives changes the image completely: 'a wilted brown garland' vs. 'a fragrant yellow garland' — completely different pictures from the same noun.",
        keyPoints = listOf("Adjectives describe: quality, size, colour, number, shape, origin", "Position: before noun OR after linking verb (is, am, are)", "Multiple adjectives: natural order (opinion → size → age → colour → material)", "Good writing uses specific, vivid adjectives — not vague ones like 'nice' or 'good'"),
        source = "authored",
    ),
    "Comparison of Adjectives — Positive, Comparative, Superlative" to Lesson(
        explanation = "Adjectives have three degrees: (1) POSITIVE: the basic form ('tall', 'beautiful') — no comparison. (2) COMPARATIVE: comparing TWO things ('taller', 'more beautiful') — add -er for short adjectives; use 'more' for longer ones. (3) SUPERLATIVE: comparing THREE OR MORE things ('tallest', 'most beautiful') — add -est for short; use 'most' for longer. Irregular forms: good → better → best; bad → worse → worst; little → less → least; many → more → most.",
        example = "Indian context: 'The Ganga is long. The Godavari is longer than the Kaveri. The Ganga is the longest river in India.' Or: 'This mango is sweet. That mango is sweeter. But the Alphonso is the sweetest mango of all.' Using all three degrees together shows comparison clearly.",
        keyPoints = listOf("Positive: basic form (tall, happy, beautiful)", "Comparative: two things (-er or more) — taller, more beautiful", "Superlative: three or more (-est or most) — tallest, most beautiful", "Irregular: good/better/best; bad/worse/worst; many/more/most"),
        source = "authored",
    ),
    "Writing — Describing a Tree in Different Seasons" to Lesson(
        explanation = "A SEASONAL DESCRIPTION shows how the SAME object looks, feels, and sounds differently across seasons. Key skills: (1) Use SENSORY LANGUAGE for each season — what do you see, hear, smell, feel? (2) Use appropriate ADJECTIVES — 'bare and skeletal' for winter, 'lush and canopied' for monsoon. (3) Show the MOOD each season creates — spring is hopeful, summer is abundant, autumn is wistful, winter is stark. (4) Use consistent STRUCTURE — describe each season in a short paragraph for clear organisation.",
        example = "A neem tree across Indian seasons: Summer — 'The neem stands like a giant green umbrella, its bitter leaves a refuge from the scorching sun.' Monsoon — 'Washed clean by rain, its leaves shine like thousands of emeralds.' Winter — 'In December, the neem shivers in the morning fog, its leaves paler and fewer.' Spring — 'Tiny fragrant neem blossoms appear, filling the air with a cool, medicinal sweetness.'",
        keyPoints = listOf("Each season changes: appearance, colours, sounds, smells, mood", "Use specific sensory language for each season", "Consistent structure: one paragraph per season", "Show seasonal CHANGE in the same tree — that is the core of this writing task"),
        source = "authored",
    ),
    // Unit 3
    "Poem — Run! (Action Verbs and Energy in Poetry)" to Lesson(
        explanation = "ACTION VERBS are the engine of energetic poetry — they drive movement, excitement, and life into a poem. Strong, specific action verbs are more powerful than weak ones combined with adverbs: 'sprinted' beats 'ran fast'; 'bellowed' beats 'said loudly'. A poem filled with action verbs creates a sense of pace and excitement. In Class 4, you learn to identify action verbs and practise replacing weak verbs with strong ones to energise your own writing.",
        example = "Weak verbs → strong verb upgrades: 'walked quickly' → strode; 'moved fast' → darted; 'fell down' → crashed; 'ate greedily' → devoured; 'talked loudly' → bellowed. Rewrite: 'The boy ran across the field and got to the tree.' → 'The boy sprinted across the field and leaped onto the tree.' Same event — completely different energy.",
        keyPoints = listOf("Action verbs create energy and movement in writing", "Strong specific verbs > weak verb + adverb (sprinted > ran fast)", "Energetic verbs: dash, sprint, leap, soar, crash, devour", "Poets choose verbs deliberately to create mood and pace"),
        source = "authored",
    ),
    "Story — Nasruddin's Aim (Humour and Moral)" to Lesson(
        explanation = "Nasruddin (Mullah Nasruddin / Hodja) is a folkloric wise-fool character whose stories are told across Central Asia, the Middle East, India, and beyond. His tales use HUMOUR — often through unexpected logic, comic misunderstandings, or clever wordplay — to teach a moral. The MORAL is the lesson the story conveys. Nasruddin's stories show that: (1) wisdom can come from unexpected people; (2) cleverness matters more than formal learning; (3) humour can teach what lectures cannot.",
        example = "In 'Nasruddin's Aim': Nasruddin shoots arrows, all missing the target wildly. Each time he calls it a different technique — 'That was the overhand shot', 'That was the left-hand technique'. His students think he's a master until someone points out he never hits the target. The humour comes from Nasruddin's absurd confidence, and the moral: don't pretend expertise you don't have.",
        keyPoints = listOf("Nasruddin: folkloric wise-fool, shared across many cultures", "Humour techniques: unexpected logic, comic confidence, absurd situations", "Moral: the lesson or message the story teaches", "Humour can teach effectively — comedy makes lessons memorable"),
        source = "authored",
    ),
    "Verbs — Action and Linking Verbs" to Lesson(
        explanation = "All verbs belong to one of two main types: (1) ACTION VERBS describe physical or mental actions — run, think, write, dream, calculate. (2) LINKING VERBS connect the subject to a word that describes it — they don't describe action. Common linking verbs: is, am, are, was, were, seems, appears, feels, looks, becomes, smells, tastes. Test: if you can replace the verb with 'is/are' and the sentence still makes sense, it is likely a linking verb. Example: 'The flowers smell wonderful' → 'The flowers ARE wonderful' ✓ → 'smell' is a linking verb here.",
        example = "'The elephant RUNS across the savanna.' → runs = action verb (physical action). 'The elephant IS enormous.' → is = linking verb (connects elephant to its description 'enormous'). 'The curry SMELLS delicious.' → smells = linking verb (connects curry to 'delicious'). 'She SMELLS the curry.' → smells = action verb (she is doing the action of smelling).",
        keyPoints = listOf("Action verbs: physical or mental actions (run, think, eat, dream)", "Linking verbs: connect subject to description (is, am, are, seems, feels, looks)", "Same word can be action or linking depending on context ('smell')", "Test: can you replace with 'is/are'? Then it's probably a linking verb"),
        source = "authored",
    ),
    "Simple Present and Simple Past Tense" to Lesson(
        explanation = "TENSE tells us WHEN an action happens. SIMPLE PRESENT tense: (1) habits/routines ('I walk to school every day'); (2) facts/truths ('India is in Asia'); (3) things that are generally true ('The sun rises in the east'). Form: base verb (+ s/es for he/she/it). SIMPLE PAST tense: completed actions at a specific time in the past ('She ate mangoes yesterday'). Form: base verb + -ed for regular verbs; irregular verbs have special past forms (go → went; eat → ate; run → ran; write → wrote).",
        example = "Simple Present: 'Priya goes to school by bus. She studies hard. The school opens at 8 AM.' Simple Past: 'Yesterday, Priya went to school by bus. She studied all night. The school opened late because of rain.' Notice: goes → went (irregular); studies → studied (regular, -ied); opens → opened (regular, -ed).",
        keyPoints = listOf("Simple present: habits, facts, general truths (+ s/es for he/she/it)", "Simple past: completed actions (+ -ed for regular; irregular forms for irregular)", "Common irregular verbs: go/went, eat/ate, run/ran, write/wrote, see/saw", "Time signals: present: every day, always, usually; past: yesterday, last week, in 2020"),
        source = "authored",
    ),
    "Writing — A Funny Short Story" to Lesson(
        explanation = "A FUNNY SHORT STORY needs three things: (1) a CHARACTER with a distinct personality — quirky, overconfident, or oblivious characters are funnier; (2) a SITUATION that leads to comic misunderstanding, unexpected outcome, or exaggeration; (3) a PUNCHLINE or funny resolution. Techniques of comedy in writing: EXAGGERATION (making things much bigger/smaller than reality), IRONY (the opposite of what's expected happens), WORDPLAY (puns and funny word choices), and TIMING (comedy depends on when the funny reveal comes).",
        example = "Setup: Rohan boasts he can eat the spiciest food in the market. He confidently orders the 'Ghost Pepper Challenge'. Comic complication: His eyes water, his face turns red, he fans his mouth frantically. Punchline: He finishes the bowl and says, 'That was… interesting,' before drinking an entire jug of lassi. The humour comes from the gap between his boast and his reaction.",
        keyPoints = listOf("Funny character: quirky, overconfident, or oblivious", "Comic situation: misunderstanding, exaggeration, or unexpected outcome", "Techniques: exaggeration, irony, wordplay, timing", "Punchline: the funny reveal — save the funniest detail for last"),
        source = "authored",
    ),
    // Unit 4
    "Poem — Why (Curiosity and Questioning)" to Lesson(
        explanation = "A poem that repeatedly asks 'Why?' celebrates CURIOSITY — one of the most important human qualities. The poem validates questions that might seem silly or unanswerable — why is the sky blue? Why do birds sing? Why do we dream? In literature, REPETITION of a word or phrase creates EMPHASIS and RHYTHM. The poem teaches that asking questions is a sign of an active, thinking mind. Albert Einstein said, 'I have no special talent, I am only passionately curious' — curiosity is the foundation of all discovery.",
        example = "The WHY questions in nature that connect to Indian children's experience: Why does the peacock dance in rain? Why do fireflies light up at night? Why does a lotus grow in mud but stay clean? These are real curiosity questions with fascinating scientific answers — but the habit of asking 'Why?' is more valuable than any single answer.",
        keyPoints = listOf("Curiosity: the drive to ask questions and seek understanding", "Repetition in poetry: emphasises the idea and creates rhythm", "Questioning is a STRENGTH — Einstein, Newton, and Gandhi were all great questioners", "Some 'Why' questions have scientific answers; others open philosophical reflection"),
        source = "authored",
    ),
    "Story — Alice in Wonderland (Fantasy and Imagination)" to Lesson(
        explanation = "FANTASY is a genre of literature featuring impossible events, imaginary worlds, and magical elements. 'Alice in Wonderland' by Lewis Carroll (1865) is a classic — Alice falls down a rabbit hole into a topsy-turvy world where logic is turned upside down, animals talk, and playing cards act as soldiers. What makes it brilliant: Carroll uses WORDPLAY, LOGIC PUZZLES, and sharp SATIRE (making fun of adult rules and Victorian society) beneath the fantasy surface. Fantasy reveals truths about the real world through an imaginary lens.",
        example = "The Mad Hatter's tea party: the Hatter says 'I have a very important date' and refuses to move around the table, stopping time at tea time forever. This is both funny and philosophically interesting — a comment on being stuck in routine. Fantasy allows absurdity that feels deeply true. Indian parallel: the trickster tales of Tenali Rama use similar humour to expose pomposity.",
        keyPoints = listOf("Fantasy: imaginary worlds, magic, impossible events", "Alice in Wonderland: logic reversed, animals talk, dreamlike adventure", "Lewis Carroll used wordplay and logic puzzles — author was a mathematics professor", "Fantasy often comments on real life through an impossible setting"),
        source = "authored",
    ),
    "Adverbs — How, When, Where" to Lesson(
        explanation = "ADVERBS modify verbs, adjectives, or other adverbs — they give more information. Types you study in Class 4: (1) ADVERB OF MANNER (How?): describes HOW an action is done — quickly, carefully, loudly, gently. Usually formed by adding -ly to adjectives. (2) ADVERB OF TIME (When?): tells WHEN — yesterday, soon, always, never, daily. (3) ADVERB OF PLACE (Where?): tells WHERE — here, there, inside, outside, everywhere. Adverbs add precision to writing — 'She sang' is fine; 'She sang softly, here, at midnight' is a complete picture.",
        example = "'The tiger crept SILENTLY (manner) through the tall grass.' 'She will arrive SOON (time).' 'The children played OUTSIDE (place).' Three different adverbs, each answering a different question about the action. Good writers use strong adverbs and even better verbs (sometimes replacing both: 'crept silently' → 'slunk', which carries the meaning of both).",
        keyPoints = listOf("Adverb of manner (HOW): quickly, carefully, loudly — often ends in -ly", "Adverb of time (WHEN): yesterday, soon, always, daily, never", "Adverb of place (WHERE): here, there, outside, inside, everywhere", "Adverbs can also modify adjectives (very tall) and other adverbs (quite quickly)"),
        source = "authored",
    ),
    "Question Words — Who, What, Where, When, Why, How" to Lesson(
        explanation = "The SIX QUESTION WORDS (5 Ws + 1 H) are fundamental to communication, reading comprehension, journalism, and research. WHO asks about a person. WHAT asks about a thing, idea, or event. WHERE asks about a place. WHEN asks about a time. WHY asks about a reason or cause. HOW asks about a method, manner, or process. Journalists use all six to report a complete story. In reading comprehension, answering these six questions proves full understanding of a text.",
        example = "Applying to an Indian news story: 'Yesterday, Prime Minister Modi inaugurated the new metro line in Mumbai.' WHO: PM Modi. WHAT: Inaugurated a metro line. WHERE: Mumbai. WHEN: Yesterday. WHY: To improve public transport. HOW: Inaugural ceremony. The same six questions can be asked about any story, event, or text you read.",
        keyPoints = listOf("WHO: person or people", "WHAT: thing, event, or idea", "WHERE: place or location", "WHEN: time; WHY: reason/cause; HOW: method or manner"),
        source = "authored",
    ),
    "Writing — Imagining a Fantasy World" to Lesson(
        explanation = "WORLD-BUILDING is the process of creating an imaginary setting in detail. A believable fantasy world needs: (1) a unique SETTING — where and when; (2) internal RULES — what can and can't happen (magic system, physical laws); (3) CHARACTERS who belong to this world and have goals; (4) a CONFLICT or quest. Your fantasy world should feel consistent — even impossible worlds have their own logic. Indian mythology offers rich material: the many worlds of Hindu cosmology, the magical kingdoms of folk tales, and the mythological beings of regional stories.",
        example = "Indian fantasy world prompt: A kingdom beneath the ocean, ruled by a girl who can speak to coral. The coral trees whisper the secrets of sunken ships. Magic rule: she can breathe underwater but loses her voice on land. Problem: a storm threatens to destroy the coral kingdom, and she must go to the surface to find help — but she cannot speak there. A complete fantasy premise with setting, magic rule, and conflict.",
        keyPoints = listOf("World-building: setting, rules/magic system, characters, conflict", "Internal consistency: even fantasy worlds need their own logic", "Draw on Indian mythology, folk tales, and regional legends for inspiration", "Start with one 'what if?' question and build outward from there"),
        source = "authored",
    ),
    // Unit 5
    "Poem — Don't be Afraid of the Dark (Overcoming Fear)" to Lesson(
        explanation = "This poem uses gentle, reassuring language to transform the way a child sees darkness. Literary techniques: PERSONIFICATION (darkness becomes something friendly rather than threatening), POSITIVE IMAGERY (stars, moonlight, cosy warmth), and REPETITION (the repeated refrain 'don't be afraid' builds reassurance). The poem teaches that courage is not the ABSENCE of fear — it is choosing to look for the beauty and safety in what frightens you. This is an emotionally intelligent message for children.",
        example = "Reframing darkness: instead of 'the dark is scary and full of monsters', the poem says 'the dark is full of stars and the sound of crickets, a warm blanket, and the peace of the sleeping house'. This reframing is a real psychological technique — shifting focus from threat to safety. Indian children might think of: fireflies in the monsoon night, the sound of a ceiling fan, the smell of night-blooming jasmine (raat ki rani).",
        keyPoints = listOf("Personification: giving human qualities to darkness (making it friendly)", "Positive imagery: reframes fear by focusing on beauty and safety", "Repetition: the reassuring refrain builds emotional security", "Courage = acting despite fear — not the absence of fear"),
        source = "authored",
    ),
    "Biography — Helen Keller (Perseverance and Inspiration)" to Lesson(
        explanation = "HELEN KELLER (1880–1968) became deafblind at 19 months due to illness. Teacher ANNE SULLIVAN painstakingly taught her to communicate — spelling words into Helen's hand. Helen went on to graduate from Radcliffe College (Harvard affiliated), write 14 books, and travel the world advocating for people with disabilities. A BIOGRAPHY tells the story of a real person's life, written by someone else. When reading a biography: identify the person's CHALLENGES, TURNING POINTS, ACHIEVEMENTS, and the QUALITIES that explain their success.",
        example = "Helen Keller's turning point: Anne Sullivan spelled W-A-T-E-R into young Helen's hand as water flowed over it. Helen made the connection — everything had a name. She later wrote: 'That living word awakened my soul, gave it light, hope, joy, set it free!' This moment shows the power of language and the value of a great teacher. Indian parallel: the importance of teachers — 'gurukul' tradition and the guru-shishya relationship.",
        keyPoints = listOf("Helen Keller: deafblind from age 19 months; became author, activist, graduate", "Teacher Anne Sullivan: spelled words into Helen's hand to teach language", "Biography: account of a real person's life written by another person", "Perseverance: continuing despite enormous obstacles — key theme of Helen's story"),
        source = "authored",
    ),
    "Prepositions — Place and Direction" to Lesson(
        explanation = "A PREPOSITION shows the relationship between a noun/pronoun and other words in a sentence — usually indicating position, direction, time, or manner. PREPOSITIONS OF PLACE tell WHERE something is: in, on, at, under, above, below, beside, between, behind, in front of, near. PREPOSITIONS OF DIRECTION tell WHERE something moves: to, towards, into, through, across, past, along, up, down, over. The same word can function differently in context: 'The cat is ON the table' (place) vs. 'She climbed ON the table' (direction).",
        example = "Indian contexts for prepositions: 'The temple is BETWEEN the school and the market.' (place). 'The train went THROUGH the tunnel.' (direction). 'The kite flew OVER the rooftops.' (direction). 'Sit BESIDE me on the mat.' (place). 'She walked TOWARDS the river.' (direction). Practise by describing locations in your classroom, school, or neighbourhood.",
        keyPoints = listOf("Prepositions of place (WHERE): in, on, at, under, above, beside, between, behind", "Prepositions of direction (WHICH WAY): to, towards, into, through, across, past, up, down", "Same word can be place or direction depending on context", "Practise: describe where things are in your classroom using prepositions"),
        source = "authored",
    ),
    "Conjunctions — and, but, or, because, so" to Lesson(
        explanation = "CONJUNCTIONS are joining words — they connect words, phrases, or clauses. Types: (1) CO-ORDINATING conjunctions join equal parts: for, and, nor, but, or, yet, so (FANBOYS). (2) SUBORDINATING conjunctions join a main clause with a dependent clause: because, although, when, while, since, unless, if. In Class 4, you focus on: AND (addition), BUT (contrast), OR (choice), BECAUSE (reason/cause), SO (result/effect). Using conjunctions correctly shows mature writing — it connects ideas rather than writing choppy short sentences.",
        example = "Without conjunctions: 'It was hot. I was thirsty. I drank water. It helped.' With conjunctions: 'It was hot AND I was thirsty, SO I drank water BECAUSE I needed to cool down.' The second is smoother and shows the relationships between ideas. Practise combining short sentences into longer, connected ones using conjunctions.",
        keyPoints = listOf("And: adds ideas (I ate AND I slept)", "But: shows contrast (I was tired BUT I kept going)", "Or: gives a choice (Tea OR coffee?)", "Because: gives a reason (I was late BECAUSE of traffic); So: shows result (It rained, SO I used an umbrella)"),
        source = "authored",
    ),
    "Writing — A Paragraph About Someone Inspiring" to Lesson(
        explanation = "A PARAGRAPH is a group of sentences about ONE main idea. Structure: (1) TOPIC SENTENCE — states the main idea; (2) SUPPORTING SENTENCES — give evidence, examples, and details; (3) CONCLUDING SENTENCE — wraps up or connects back to the main idea. When writing about an inspiring person: choose specific EXAMPLES of what makes them inspiring; use ADJECTIVES to describe their qualities; explain WHY they inspire YOU personally. This makes the paragraph both informative and personal.",
        example = "Topic sentence: 'APJ Abdul Kalam inspired millions of Indians with his humble origins and extraordinary achievements.' Supporting: 'Born in a small fishing village in Rameswaram, he became India's President and the chief architect of India's missile and space programme. Despite his great fame, he was known for his simplicity, teaching children directly, and his dream for a developed India.' Concluding: 'He showed that curiosity, hard work, and kindness are more powerful than privilege or wealth.'",
        keyPoints = listOf("Paragraph structure: topic sentence → supporting sentences → concluding sentence", "Choose specific examples — vague praise is less convincing than evidence", "Include: who they are, what they did, why they inspire you", "Personal connection: why does THIS person specifically inspire YOU?"),
        source = "authored",
    ),
    // Unit 6
    "Poem — The Donkey (Character and Humour)" to Lesson(
        explanation = "When poets give animals human-like thoughts, feelings, and speech, they use PERSONIFICATION. Animal characters in poetry and fables often represent human qualities — the donkey might represent stubbornness, steadiness, or unrecognised hard work. HUMOUR in poetry can come from: (1) the gap between the animal's behaviour and human expectations; (2) unexpected rhymes that create a comic surprise; (3) exaggerated descriptions of animal quirks. The donkey is a beloved figure in Indian folk culture — patient, hard-working, and underestimated.",
        example = "Writing a humorous poem about an animal: choose an animal with a distinctive trait (a peacock's vanity, a crow's cleverness, a donkey's stubbornness). Exaggerate that trait comically. Add a surprising rhyme. Example: 'The donkey said, with great pride, / My bray is the finest sound nationwide. / The birds went quiet, the children ran, / The donkey smiled and took a bow — grand.' Exaggeration + unexpected resolution = humour.",
        keyPoints = listOf("Personification: giving animals human thoughts, feelings, speech", "Animal characters often symbolise human qualities", "Comedy in animal poetry: unexpected behaviour, exaggeration, surprising rhymes", "Indian tradition: Panchatantra and Jataka tales use animal characters to teach lessons"),
        source = "authored",
    ),
    "Story — The Milkman's Cow (Lesson and Consequence)" to Lesson(
        explanation = "CAUSE AND EFFECT is the structural backbone of moral stories — every action (cause) leads to a consequence (effect), which teaches the lesson. In 'The Milkman's Cow', the milkman's choices lead directly to consequences that teach him (and the reader) a lesson. Reading such stories, ask: What did the character DO? What HAPPENED as a result? What did they LEARN? Did they CHANGE? Stories teach lessons more effectively than direct advice because they engage emotion and imagination — we experience the lesson through the character.",
        example = "Cause-effect chain in a moral story: 'The milkman adds water to the milk' (cause) → 'He earns more money short-term' (effect/new cause) → 'His cow falls ill from poor care' (effect/new cause) → 'He loses his income and reputation' (consequence) → 'He regrets his dishonesty' (lesson: honesty pays better than cheating in the long run). Each cause creates a new effect.",
        keyPoints = listOf("Cause: the action or decision a character makes", "Effect: what happens as a result of the cause", "Moral stories: cause → consequence → lesson → change in character", "Reading strategy: trace the cause-effect chain to find the moral"),
        source = "authored",
    ),
    "Pronouns — Personal, Possessive" to Lesson(
        explanation = "PRONOUNS replace nouns to avoid repetition. PERSONAL PRONOUNS replace people or things: I, you, he, she, it, we, they (subject forms); me, you, him, her, it, us, them (object forms). POSSESSIVE ADJECTIVES show ownership before a noun: my, your, his, her, its, our, their (e.g., 'my book'). POSSESSIVE PRONOUNS replace both the possessor and the object: mine, yours, his, hers, its, ours, theirs (e.g., 'That book is mine' — no noun follows). Common error: 'its' (possessive) vs. 'it's' (it is) — the apostrophe matters enormously.",
        example = "'Priya loves cricket. SHE plays every evening. HER bat is new. The new bat is HERS.' He → refers back to Priya (avoids repeating 'Priya'); Her bat = possessive adjective (before noun 'bat'); Hers = possessive pronoun (replaces 'her bat' entirely). Indian names often need pronoun practice — using she/her for female names, he/him for male names, they/them for groups.",
        keyPoints = listOf("Personal pronouns: I/me, you, he/him, she/her, it, we/us, they/them", "Possessive adjectives (before noun): my, your, his, her, its, our, their", "Possessive pronouns (stand alone): mine, yours, his, hers, ours, theirs", "Key error: 'its' (possession) vs. 'it's' (= it is) — memorise this distinction"),
        source = "authored",
    ),
    "Present Continuous Tense — Actions Happening Now" to Lesson(
        explanation = "PRESENT CONTINUOUS (also called present progressive) describes: (1) actions happening RIGHT NOW ('She is reading a book'); (2) TEMPORARY actions around now ('He is staying in Mumbai this week'); (3) PLANNED future events ('We are going to Delhi tomorrow'). Form: am/is/are + base verb + -ing. Rules for adding -ing: most verbs + -ing (walk → walking); verbs ending in -e: drop e + -ing (write → writing); one syllable verbs ending in consonant-vowel-consonant: double the final consonant (run → running, sit → sitting).",
        example = "'Right now, Asha IS WRITING her homework. Her brother IS WATCHING cricket on TV. Their mother IS COOKING dinner in the kitchen. Outside, it IS RAINING.' All actions happening at this very moment — all in present continuous. Notice the signal word 'right now' — it confirms the tense.",
        keyPoints = listOf("Form: am/is/are + verb-ing", "Use for: actions NOW; temporary actions; planned future events", "Spelling: drop -e before -ing (write→writing); double final consonant (run→running)", "Signal words: now, right now, at this moment, currently, today, this week"),
        source = "authored",
    ),
    "Writing — Retelling a Story in Your Own Words" to Lesson(
        explanation = "RETELLING (paraphrasing) a story in your own words is proof of true comprehension. If you can retell it clearly, you understood it. Method: (1) Read the full story; (2) Note the KEY EVENTS in order; (3) Put the book aside; (4) Write the retelling using YOUR words — same plot, same characters, same lesson, but different sentences. Include: beginning (who, where, situation), middle (problem and events), end (how it resolved and what was learned). Avoid copying sentences from the original.",
        example = "After reading 'The Milkman's Cow', a retelling might begin: 'This story is about a milkman who thought he could make more money by adding water to his milk. At first, his plan seemed to work...' Compare this to the original's wording — same facts, different expression. This is paraphrasing. It shows real understanding, not just memorisation.",
        keyPoints = listOf("Retelling = paraphrasing: same story, your own words", "Steps: read → note key events → put book aside → write from memory", "Include: beginning (who/where/situation), middle (problem/events), end (resolution/lesson)", "Avoid copying: if you use the author's words, it's copying, not retelling"),
        source = "authored",
    ),
    // Unit 7
    "Poem — Hiawatha (Indigenous Culture and Nature)" to Lesson(
        explanation = "Henry Wadsworth Longfellow's 'The Song of Hiawatha' (1855) draws from Ojibwe (Native American) oral tradition. INDIGENOUS cultures have rich oral traditions — stories, songs, and poems passed down through generations that preserve values, history, and knowledge. Nature is central to this poetry: the forest, animals, water, seasons are not just backgrounds but active participants in the story. This poem teaches respect for nature as a living, interconnected community — a value shared by many Indian tribal and indigenous traditions.",
        example = "Indian parallel to Hiawatha: the oral traditions of the Santhali, Gond, or Bhil people — tribal communities who have preserved songs and stories for centuries. Their stories also centre on the forest, animals, rivers, and seasons as sacred. Just as Hiawatha's world is the forests of North America, these traditions place nature at the heart of community life.",
        keyPoints = listOf("Hiawatha: based on Ojibwe (Native American) oral tradition", "Oral tradition: stories and poems passed down without writing — equally valuable to written literature", "Indigenous nature connection: forest, animals, water as active community members", "Indian parallel: tribal oral traditions (Santhal, Gond) share similar themes"),
        source = "authored",
    ),
    "Story — The Scholar's Mother Tongue (Languages and Learning)" to Lesson(
        explanation = "India's Constitution recognises 22 SCHEDULED LANGUAGES, and hundreds more are spoken across the country. Every language carries a unique culture, literature, and way of seeing the world. A MOTHER TONGUE is the first language learned at home — it shapes how we think and feel most deeply. The story of 'The Scholar's Mother Tongue' typically argues that no language is superior to another — a scholar who looks down on local languages misses the wisdom embedded in them. MULTILINGUALISM (knowing multiple languages) is a gift, not a burden.",
        example = "India's linguistic wealth: Tamil literature dates back over 2,000 years; Kannada has a 1,500-year-old literary tradition; Sanskrit is one of the oldest languages in the world; Hindi is spoken by more than 500 million people; Bengali has produced Nobel laureate Rabindranath Tagore. Each language is a treasure. A child who speaks their mother tongue fluently AND learns other languages is doubly enriched.",
        keyPoints = listOf("Mother tongue: first language learned at home — deepest connection", "India: 22 scheduled languages + hundreds more — extraordinary diversity", "All languages are equally valuable — no language is superior", "Multilingualism: an advantage, not a problem — more languages = more connections"),
        source = "authored",
    ),
    "Future Tense — Will and Going to" to Lesson(
        explanation = "English has two main ways to talk about the future: (1) WILL + base verb: for spontaneous decisions made at the moment of speaking ('I'll get the door!'), predictions without evidence ('It will rain tomorrow'), promises ('I will be there'), and offers ('I'll help you'). (2) AM/IS/ARE GOING TO + base verb: for plans decided before speaking ('I am going to visit my grandmother this Sunday'), and predictions based on present evidence ('Look at those clouds — it's going to rain!'). Learning to choose correctly between 'will' and 'going to' shows advanced English understanding.",
        example = "Spontaneous (will): Phone rings. 'Don't worry, I'LL answer it.' (decided just now). Plan (going to): 'I AM GOING TO study for two hours tonight' (decided earlier today). Evidence-based prediction (going to): 'She's been practising for months — she IS GOING TO win.' Prediction without evidence (will): 'I think India will win the next World Cup.' The distinction is subtle but important.",
        keyPoints = listOf("Will: spontaneous decisions, promises, predictions without evidence, offers", "Going to: prior plans, evidence-based predictions", "Form: will + base verb (no -ing, no -s); going to + base verb", "Signal words: will — I think, probably, maybe; going to — I plan to, I intend to"),
        source = "authored",
    ),
    "Direct and Indirect Speech (Introduction)" to Lesson(
        explanation = "DIRECT SPEECH reports the EXACT words someone said, using quotation marks: She said, \"I love mangoes.\" INDIRECT (REPORTED) SPEECH reports what was said without quoting exactly: She said that she loved mangoes. Changes in indirect speech: (1) Quotation marks removed; (2) 'That' often added after the reporting verb; (3) TENSE shifts back one step (present → past; past → past perfect); (4) PRONOUNS change (I → she/he; we → they); (5) TIME expressions may change (today → that day; yesterday → the day before). This is an introduction in Class 4 — full mastery comes later.",
        example = "Direct: 'Rahul said, \"I am going to the market tomorrow.\"' Indirect: 'Rahul said that he was going to the market the next day.' Changes: 'I' → 'he'; 'am going' → 'was going' (tense shifts back); 'tomorrow' → 'the next day' (time expression changes). Direct: 'She asked, \"Where do you live?\"' Indirect: 'She asked where he lived.' (question becomes statement order).",
        keyPoints = listOf("Direct speech: exact words in quotation marks ('She said, \"I am happy.\"')", "Indirect speech: reported without quotes, tense shifts back, pronouns change", "Tense shift: present → past; past → past perfect", "Pronoun change: I → he/she; we → they; you → he/she/they (depends on context)"),
        source = "authored",
    ),
    "Writing — A Dialogue Between Two Characters" to Lesson(
        explanation = "DIALOGUE is the recorded conversation between characters. It reveals personality, moves the plot forward, creates tension, and makes writing feel immediate and real. Rules for writing dialogue: (1) Start a new line for each new speaker; (2) Put spoken words inside quotation marks; (3) Use a REPORTING VERB (said, asked, replied, shouted, whispered) followed by a comma before the quote; (4) Punctuation goes INSIDE the closing quotation marks; (5) Vary your reporting verbs — 'said' is fine but 'whispered', 'exclaimed', 'demanded', 'muttered' add character and mood.",
        example = "'I cannot find my pencil box!' Arjun cried, searching frantically under his desk. 'Have you checked your bag?' Meera asked, looking up from her book. 'Three times already!' he groaned. 'Here,' she said, sliding her spare pencil across the desk, 'you can borrow this.' Each exchange on a new line; varied reporting verbs; punctuation inside quotes — this is correctly written dialogue.",
        keyPoints = listOf("New speaker = new paragraph/line", "Spoken words inside quotation marks", "Reporting verb + comma before the quote: She said, \"...\"", "Vary reporting verbs: whispered, shouted, replied, asked, exclaimed, muttered"),
        source = "authored",
    ),
    // Unit 8
    "Poem — A Watering Rhyme (Nature and Responsibility)" to Lesson(
        explanation = "The poem 'A Watering Rhyme' by P.A. Ropes connects the simple act of watering plants to themes of responsibility, care, and the relationship between humans and nature. A RHYME SCHEME is the pattern of rhymes at the end of each line, labelled with letters: ABAB means lines 1 and 3 rhyme (A), lines 2 and 4 rhyme (B). AABB means consecutive pairs rhyme. Identifying rhyme scheme is a Class 4 poetry analysis skill. The deeper theme: caring for plants (and nature) is a responsibility, not just a chore.",
        example = "Indian context for watering responsibility: the 'Chipko Movement' (1973) in Uttarakhand — villagers (led by women) hugged trees to prevent logging. Or: the ancient Indian practice of planting trees as a religious duty — in many traditions, planting a peepal, banyan, or neem tree is considered a sacred act. Small acts of care (daily watering) connect to the larger ethic of environmental responsibility.",
        keyPoints = listOf("Rhyme scheme: pattern of rhymes, labelled A B C (ABAB, AABB, ABCB etc.)", "Analyse by looking at the last word of each line — which ones rhyme?", "Theme: responsibility and care for living things", "Indian environmental ethic: tree planting as sacred duty; Chipko Movement"),
        source = "authored",
    ),
    "Story — The Giving Tree (Theme of Selflessness)" to Lesson(
        explanation = "SHEL SILVERSTEIN's 'The Giving Tree' (1964) is a picture book that works on multiple levels. On the surface: a tree gives everything to a boy who grows into a man — apples, branches, trunk — until only a stump remains. The tree is happy to give. The THEME is selfless love — giving without expectation. But the story also raises complex questions: Is the boy selfish? Is the tree's happiness in giving healthy? Should love always give without limit? This ambiguity makes it a rich discussion text. The tree is often read as a symbol of parental love, nature's generosity, or unconditional friendship.",
        example = "Discussion questions: 'Is the boy grateful? Should he be more appreciative?' 'Is the tree's constant giving wise or is it enabling?' 'What would the story be like if the tree ever said no?' 'Is giving without receiving sustainable?' These open questions have no single right answer — they develop moral reasoning and critical thinking, both important skills beyond Class 4.",
        keyPoints = listOf("Theme: selfless love, generosity, the nature of giving and taking", "Shel Silverstein (1964): a picture book for all ages with layered meaning", "Symbol: the tree can represent a parent, nature, a teacher, a country", "Ambiguity: the story raises questions — is the boy grateful? Is endless giving wise?"),
        source = "authored",
    ),
    "Articles — a, an, the (Advanced Usage)" to Lesson(
        explanation = "Articles are small but crucial words. A/AN = indefinite articles (introducing something unknown or non-specific). THE = definite article (for something specific and known). Advanced rules: (1) 'A' before consonant SOUNDS; 'AN' before vowel SOUNDS (not letters): 'an hour' (silent h), 'a university' (starts with 'yoo' sound). (2) 'THE' with: superlatives ('the best'), unique things ('the Sun'), known references ('Pass the salt'), and second mentions. (3) NO ARTICLE with: plural generalisations ('Dogs are loyal'), abstract nouns ('Love is kind'), and proper nouns in most cases ('India is beautiful' — not 'The India').",
        example = "Tricky cases: 'AN MBA degree' (M is pronounced 'em' — vowel sound). 'A European country' (E is pronounced 'yoo' — consonant sound). 'THE Himalayas' (mountain ranges use 'the'). 'THE Ganges' (rivers use 'the'). 'THE Taj Mahal' (famous buildings use 'the'). 'Mumbai is beautiful' (city names: no article). These patterns help you use articles correctly in context.",
        keyPoints = listOf("A/AN: before unknown/non-specific noun. Use based on SOUND: AN before vowel sounds", "THE: before specific, known noun; superlatives; unique things; second mentions", "No article: with plural generalisations, abstract nouns, most proper nouns", "Tricky: 'an hour' (silent h); 'a university' (sounds like yoo); 'the Ganges' (rivers)"),
        source = "authored",
    ),
    "Punctuation — Apostrophes and Commas" to Lesson(
        explanation = "APOSTROPHES have two uses: (1) CONTRACTION — showing missing letters: I am → I'm; it is → it's; do not → don't; will not → won't. (2) POSSESSION — showing ownership: Riya's book (book belonging to Riya); the dog's tail; children's toys (irregular plural, apostrophe before s). For plural nouns ending in -s: add apostrophe after s — the boys' team (team of boys). COMMAS: (1) separate items in a list (mangoes, bananas, and papayas); (2) join clauses with conjunctions (It rained, but we went out); (3) after introductory phrases (After school, she played cricket); (4) before/after a person's name when addressing them (Riya, come here).",
        example = "Apostrophe practice: 'It's a beautiful day' (it is); 'The cat licked its paw' (possession, NO apostrophe for 'its'); 'Priya's bag' (Priya's = belonging to Priya); 'The students' books' (books belonging to multiple students). Comma practice: 'I bought apples, mangoes, bananas, and oranges.' 'I was tired, but I kept going.' 'After eating, she rested.' Each comma serves a specific, justified purpose.",
        keyPoints = listOf("Apostrophe for contraction: it's = it is; don't = do not; won't = will not", "Apostrophe for possession: Riya's book; dog's tail; children's toys", "KEY: 'its' (possession, no apostrophe) vs 'it's' (it is, apostrophe)", "Commas: lists; before conjunctions; after introductory phrases; when addressing someone"),
        source = "authored",
    ),
    "Writing — A Thank-You Letter to Nature" to Lesson(
        explanation = "A LETTER TO NATURE is a creative writing exercise that combines letter-writing skills with environmental awareness. Letter format: (1) Sender's address (top right); (2) Date; (3) Salutation: 'Dear Nature,'; (4) Body paragraphs; (5) Closing: 'Yours gratefully,'; (6) Signature. Content for a thank-you letter to nature: what specific gifts has nature given you? (clean air, food, rain, beauty, animals, rivers). Be SPECIFIC — 'thank you for the monsoon rain that fills the tanks and cools the burning earth' is stronger than 'thank you for water'. End with a PROMISE — what you will do to protect nature in return.",
        example = "Opening: 'Dear Nature, / I am writing to thank you for all that you give without asking for anything in return.' Body: 'Thank you for the mango tree in our courtyard that gives shade in summer and golden fruit in June. Thank you for the sparrows that wake me with their song every morning. Thank you for the monsoon that turns everything green and fills the ponds where frogs sing at night.' Closing promise: 'In return, I promise to water plants, never litter, and plant a tree on my birthday. Yours gratefully, Priya.'",
        keyPoints = listOf("Letter format: address, date, salutation, body, closing, signature", "Personification: addressing Nature as a person ('Dear Nature')", "Be specific: name particular gifts nature gives (not just 'trees' but 'the neem tree by the road')", "Include a promise: what will YOU do for nature in return?"),
        source = "authored",
    ),
    // ── End of Class 4 English authored lessons ───────────────────
    // ── Class 4 Math authored lessons (NCERT Maths Magic Class 4) ─
    // Ch 1: Building with Bricks
    "Shapes of Bricks — Faces, Edges, and Vertices" to Lesson(
        explanation = "A brick is a CUBOID — a 3D box shape. Every cuboid has exactly 6 FACES (flat surfaces), 12 EDGES (where two faces meet), and 8 VERTICES (corners where three edges meet). A face is rectangular. When you look at a brick from different sides, you see rectangles of different sizes. Understanding 3D shapes starts with naming and counting their parts. In NCERT Maths Magic Class 4, Chapter 1, you observe real objects — erasers, chalk boxes, matchboxes — and identify their faces, edges, and vertices.",
        example = "Hold a matchbox: count 6 faces (top, bottom, front, back, left, right). Run your finger along an edge — that is one of 12 edges. Touch a corner — one of 8 vertices. In Jaipur's famous buildings, bricks of the same cuboid shape have been used for centuries.",
        keyPoints = listOf("Cuboid: 6 faces, 12 edges, 8 vertices", "All faces are rectangles (squares are special rectangles)", "Edges are where two faces meet", "Vertices are the 8 corners"),
        source = "authored",
    ),
    "Patterns in Brick Walls — Rows and Columns" to Lesson(
        explanation = "Bricks in a wall are arranged in ROWS (horizontal) and COLUMNS (vertical). Counting bricks in an array uses multiplication: rows × columns = total. A key observation in this chapter is that bricks are staggered — each row is shifted by half a brick. This staggering prevents the wall from splitting apart because vertical joints never line up. Mathematically, an array of objects is a direct visual model of multiplication.",
        example = "Imagine a class noticeboard with drawings pinned in 4 rows and 6 columns. Total drawings = 4 × 6 = 24. The same logic applies to bricks: a small garden wall with 8 rows and 12 columns holds 96 bricks.",
        keyPoints = listOf("Rows × columns = total (multiplication array)", "Staggered rows make walls stronger — joints don't align", "Arrays model multiplication visually", "Estimation: use multiplication for quick counts"),
        source = "authored",
    ),
    "Estimation — How Many Bricks?" to Lesson(
        explanation = "ESTIMATION means finding a rough, reasonable answer without exact counting. To estimate bricks in a wall: guess the number of rows and columns, then multiply. Estimation is a life skill — builders estimate before ordering materials, shopkeepers estimate before stocking shelves. A good estimate is 'close enough to be useful'. In this chapter, you learn to look at a wall and quickly judge quantities — rounding rows and columns to easy numbers, then multiplying.",
        example = "A boundary wall looks like it has about 20 rows and 30 columns of bricks. Estimate: 20 × 30 = 600 bricks. When ordering bricks, a builder adds 10% extra — so orders about 660. This saves money and avoids running short mid-construction.",
        keyPoints = listOf("Estimation = quick approximate answer, not exact", "Round numbers to make mental multiplication easy", "Real use: material ordering, budgeting, planning", "A good estimate is close enough to make decisions"),
        source = "authored",
    ),
    "Multiplication to Count Objects in Arrays" to Lesson(
        explanation = "An ARRAY is a set of objects arranged in equal rows and equal columns. Any array can be described by two multiplication facts. For example, 3 rows × 5 columns = 15 objects, AND 5 rows × 3 columns = 15 objects. This shows the commutative property of multiplication: order does not change the product. Arrays make multiplication visual and concrete — you can see why 3 × 5 = 5 × 3.",
        example = "An egg tray has 2 rows and 6 columns = 12 eggs. A classmate turns it sideways: now 6 rows and 2 columns — still 12 eggs. The same tray, same eggs, same total. This is the commutative property in action.",
        keyPoints = listOf("Array = equal rows × equal columns", "Commutative: a × b = b × a (order doesn't matter)", "Arrays model multiplication and area", "Any rectangular arrangement of objects is an array"),
        source = "authored",
    ),
    // Ch 2: Long and Short
    "Measuring Length Using a Ruler" to Lesson(
        explanation = "A RULER is marked in centimetres (cm) and millimetres (mm). When measuring, always align the LEFT END of the object with the ZERO mark on the ruler — not the physical edge. Read the scale where the right end of the object reaches. 1 cm = 10 mm. A thumbnail is approximately 1 cm wide. In Class 4, you measure real objects — a pencil, a book, the classroom door — and record precise measurements.",
        example = "Riya measures her pencil. She places the pencil tip at the 0 mark of her ruler. The eraser end reaches the 14 cm mark. Pencil length = 14 cm. Her friend mistakenly aligns at the 1 cm mark and reads 15 — that is wrong. Always start at zero.",
        keyPoints = listOf("Always align to the 0 mark, not the ruler's edge", "1 cm = 10 mm", "Read where the object's end falls on the scale", "Estimate first, then measure to check"),
        source = "authored",
    ),
    "Comparing and Ordering Lengths" to Lesson(
        explanation = "To COMPARE lengths, convert them to the same unit first. For example: 35 cm vs 500 mm — convert 500 mm to cm: 500 ÷ 10 = 50 cm. Now compare: 35 cm < 50 cm. ORDERING means arranging from shortest to longest or longest to shortest. Developing a sense of measurement — knowing that a door is about 2 m, a cricket pitch is 22 yards ≈ 20 m, and India is about 3000 km from north to south — helps in estimating without measuring.",
        example = "Arjun has three jump ropes: 1 m 20 cm, 95 cm, and 1 m 5 cm. Convert to cm: 120 cm, 95 cm, 105 cm. Shortest to longest: 95 cm, 105 cm, 120 cm. So the order is: second rope, third rope, first rope.",
        keyPoints = listOf("Always convert to same unit before comparing", "Ordering: shortest → longest or longest → shortest", "Build a sense of measurement: 1 cm ≈ fingernail, 1 m ≈ door width", "Useful in sports, tailoring, construction, and daily life"),
        source = "authored",
    ),
    "Units of Length — mm, cm, m, km" to Lesson(
        explanation = "The metric system uses powers of 10. From smallest to largest: MILLIMETRE (mm) — thickness of a coin; CENTIMETRE (cm) — width of a fingernail; METRE (m) — height of a door; KILOMETRE (km) — distance between cities. 10 mm = 1 cm; 100 cm = 1 m; 1000 m = 1 km. Choose the unit that fits the object: use mm for small objects, cm for school objects, m for rooms and heights, km for distances between places.",
        example = "A tailor uses mm for seam allowances (3 mm), cm for cloth lengths (150 cm of fabric), and m for curtain lengths (2.5 m). A truck driver thinks in km (Delhi to Agra = 230 km). Each unit fits its scale of measurement.",
        keyPoints = listOf("10 mm = 1 cm; 100 cm = 1 m; 1000 m = 1 km", "Choose the unit that fits the size of what you measure", "Metric system is decimal — multiply or divide by 10, 100, 1000", "India uses metric system in schools, science, and trade"),
        source = "authored",
    ),
    "Converting Between Units" to Lesson(
        explanation = "CONVERTING units means changing from one unit to another without changing the actual length. To convert from a LARGER unit to a SMALLER unit, MULTIPLY. To convert from a SMALLER unit to a LARGER unit, DIVIDE. Examples: 3 km to m → multiply: 3 × 1000 = 3000 m. 750 cm to m → divide: 750 ÷ 100 = 7.5 m = 7 m 50 cm. In problems with mixed units (like 2 m 35 cm), convert everything to the smaller unit first before adding or subtracting.",
        example = "A fence is 1 km 400 m long. In metres: 1000 + 400 = 1400 m. Fence posts are placed every 50 m. Number of gaps = 1400 ÷ 50 = 28 gaps → 29 posts (including both ends).",
        keyPoints = listOf("Larger → smaller unit: multiply (km→m: ×1000, m→cm: ×100)", "Smaller → larger unit: divide", "Mixed units: convert to smaller unit before calculating", "Always write the unit with your answer"),
        source = "authored",
    ),
    "Estimating Distances in Real Life" to Lesson(
        explanation = "DISTANCE estimation is a practical skill. Use reference distances you know: a classroom is about 8 m long; a cricket pitch is 20 m; 500 steps ≈ 400 m; Delhi to Mumbai ≈ 1400 km by air. To estimate walking time: a child walks about 4 km/h. So 2 km takes about 30 minutes. Distance = speed × time is a key formula. Estimation helps in travel planning, sports, and everyday decision-making.",
        example = "Your school is 1.2 km from home. Walking at 3 km/h, you take 1.2 ÷ 3 = 0.4 hours = 24 minutes. So leave home 25 minutes before school starts — a useful real-life estimation.",
        keyPoints = listOf("Estimate using known reference lengths", "Walking speed ≈ 3–5 km/h for children", "Distance = speed × time", "Estimation saves time and helps in planning"),
        source = "authored",
    ),
    // Ch 3: A Trip to Bhopal
    "Reading Tables and Charts" to Lesson(
        explanation = "A TABLE organises data in ROWS and COLUMNS. The row heading tells you the category, the column heading tells you the attribute, and the CELL at their intersection gives the value. When reading a table: (1) read the title to understand what the table is about; (2) identify row and column labels; (3) find the cell at the intersection of the row and column you need. Tables are everywhere — railway timetables, price lists, result cards, cricket scorecards.",
        example = "The class trip table: Destination | Distance | Entry Fee. Bhopal Fort | 5 km | ₹20. Bhimbetka | 45 km | ₹30. Sanchi Stupa | 46 km | ₹25. To find entry to Bhimbetka: go to 'Bhimbetka' row, 'Entry Fee' column → ₹30.",
        keyPoints = listOf("Tables organise data in rows and columns", "Read title, then row and column labels", "Find values at row-column intersections", "Used in timetables, price lists, score cards, reports"),
        source = "authored",
    ),
    "Addition and Subtraction of Money" to Lesson(
        explanation = "Indian currency uses RUPEES (₹) and PAISE (p). 100 paise = 1 rupee. When adding or subtracting money: line up the decimal points, add/subtract rupees and paise separately, and carry/borrow across the decimal point just like in regular addition/subtraction. In word problems, identify what you start with, what you spend/receive, and what you end up with. Always label your answer with ₹ or paise.",
        example = "Pooja has ₹150. She buys a notebook for ₹45 and a pen for ₹18. Spent: 45 + 18 = ₹63. Remaining: 150 − 63 = ₹87. She needs another ₹30 book — can she afford it? 87 > 30 ✓ Yes.",
        keyPoints = listOf("100 paise = 1 rupee", "Line up decimal points when adding/subtracting money", "Identify: starting amount, spent/received, remaining", "Check if you have enough before buying"),
        source = "authored",
    ),
    "Planning a Budget — Expenses and Totals" to Lesson(
        explanation = "A BUDGET is a plan for spending money. Steps: (1) note total money available; (2) list all planned expenses; (3) add expenses to get total spending; (4) subtract from available to check if enough remains. In the Class 4 chapter 'A Trip to Bhopal', students plan a class trip — calculating transport, food, and entry ticket costs, then checking if the budget covers everything. Budgeting is a fundamental life skill for households, businesses, and governments.",
        example = "Class trip budget: ₹5000 total. Transport: ₹1800. Entry fees: ₹600. Food: ₹1200. Total spent: 1800+600+1200 = ₹3600. Remaining: 5000−3600 = ₹1400 for souvenirs and emergencies.",
        keyPoints = listOf("Budget = plan for spending", "Total expenses must not exceed available money", "List all items, add, then subtract from total", "Keep a 'reserve' for unexpected expenses"),
        source = "authored",
    ),
    "Distance, Time, and Speed — Basic Concepts" to Lesson(
        explanation = "Three connected quantities: DISTANCE (how far), TIME (how long), SPEED (how fast). Key formula: Distance = Speed × Time. If you know any two, you can find the third: Speed = Distance ÷ Time; Time = Distance ÷ Speed. In Class 4, this is introduced informally through trip planning — 'The bus travels 90 km in 3 hours — how far per hour?' Real-life applications: travel planning, athletics (100 m sprint timing), and comparing vehicles.",
        example = "The class trip bus travels from Bhopal to Sanchi (46 km) in 1 hour. Speed = 46 ÷ 1 = 46 km/h. Return journey at 60 km/h takes 46 ÷ 60 ≈ 0.77 hours ≈ 46 minutes. Faster speed → less time for same distance.",
        keyPoints = listOf("Distance = Speed × Time", "Speed = Distance ÷ Time; Time = Distance ÷ Speed", "Faster speed → less time for same distance", "Applied in travel, sports, science, and daily planning"),
        source = "authored",
    ),
    // Ch 4: Tick-Tick-Tick
    "Reading the Clock — Hours, Minutes, and Seconds" to Lesson(
        explanation = "A clock has three hands: HOUR hand (short, moves slowest), MINUTE hand (long, moves faster), SECOND hand (thinnest, moves fastest). The clock face is divided into 12 hours and 60 minutes. Each number represents 5 minutes for the minute hand. The hour hand takes 12 hours to complete one round; the minute hand takes 1 hour (60 minutes); the second hand takes 1 minute (60 seconds). Reading a clock: first read the hour (which number has the hour hand just passed?), then count minutes from 12.",
        example = "The clock shows: hour hand between 3 and 4, minute hand on 7. Hour = 3; minutes = 7 × 5 = 35. Time = 3:35. In a cricket match, the tea break starts at exactly 1:30 PM — the minute hand must be on 6 and hour hand halfway between 1 and 2.",
        keyPoints = listOf("Hour hand: short, moves once every 12 hours", "Minute hand: long, one full round per hour", "Each number on clock face = 5 minutes", "Second hand: one full round per minute"),
        source = "authored",
    ),
    "AM and PM — 12-Hour Format" to Lesson(
        explanation = "AM (Ante Meridiem = before midday) covers midnight (12:00 AM) to just before noon (11:59 AM). PM (Post Meridiem = after midday) covers noon (12:00 PM) to just before midnight (11:59 PM). A full day has 24 hours — the 12-hour format repeats twice. Common confusion: 12:00 noon = 12:00 PM (NOT AM); 12:00 midnight = 12:00 AM. Many Indian activities follow this system: school at 8:00 AM, lunch at 1:00 PM, homework at 5:00 PM.",
        example = "Priya's schedule: Wake up 6:00 AM, school starts 8:30 AM, school ends 2:30 PM, evening walk 6:00 PM, dinner 8:00 PM, sleep 9:30 PM. Each time is unambiguous because of AM/PM labels — 6:00 AM and 6:00 PM are 12 hours apart.",
        keyPoints = listOf("AM = midnight to noon; PM = noon to midnight", "12:00 noon = 12:00 PM; midnight = 12:00 AM", "24 hours = 2 rounds of 12-hour clock", "Always write AM or PM to avoid confusion"),
        source = "authored",
    ),
    "Reading a Train / Bus Timetable" to Lesson(
        explanation = "A TIMETABLE shows departure and arrival times for transport services. To use it: (1) find your departure station row; (2) find your destination column (or row); (3) read the time from the table. Calculate JOURNEY TIME by subtracting departure from arrival. If they cross midnight, add 12 or 24 hours. Indian Railways timetables use 24-hour format to avoid AM/PM confusion — 14:00 = 2:00 PM, 22:30 = 10:30 PM.",
        example = "Bhopal–Delhi Shatabdi: departs 06:00, arrives 13:30. Journey time = 13:30 − 06:00 = 7 hours 30 minutes. The next train is at 14:45, arriving 22:15 — journey: 22:15 − 14:45 = 7:30 hours. Both trains take the same time.",
        keyPoints = listOf("Timetable: find departure station and destination", "Journey time = arrival time − departure time", "Indian Railways uses 24-hour format", "Plan to arrive at the station 15–30 minutes early"),
        source = "authored",
    ),
    "Elapsed Time — Calculating Duration" to Lesson(
        explanation = "ELAPSED TIME = the time that has passed between a start time and an end time. Method: (1) count hours from start to end; (2) then count remaining minutes. Or convert both times to minutes after midnight and subtract. For times spanning AM/PM: be careful about the 12-hour boundary. In everyday life, elapsed time is used for cooking, sports timekeeping, exam duration, and travel planning.",
        example = "IPL match: starts at 7:30 PM, ends at 10:45 PM. Elapsed time: from 7:30 to 10:30 = 3 hours; then 10:30 to 10:45 = 15 minutes. Total = 3 hours 15 minutes. A typical T20 match lasts about 3–3.5 hours including strategic timeouts and innings break.",
        keyPoints = listOf("Elapsed time = end time − start time", "Count full hours first, then remaining minutes", "For AM/PM cross-overs, be careful about the 12-hour boundary", "Real applications: cooking, exams, sports, travel"),
        source = "authored",
    ),
    "24-Hour Clock (Introduction)" to Lesson(
        explanation = "The 24-HOUR CLOCK runs from 00:00 (midnight) to 23:59. It avoids AM/PM confusion. Conversion: AM times — same as 12-hour (except midnight = 00:00). PM times — ADD 12 to the hour: 3:00 PM = 15:00; 8:45 PM = 20:45. To convert 24-hour to 12-hour: if hour > 12, subtract 12 and add PM. The 24-hour clock is used by armed forces, aviation, railways, hospitals, and shipping worldwide because ambiguity can have serious consequences.",
        example = "India Gate parade: 09:00 (9 AM); ISRO rocket launch: 13:32 (1:32 PM); Night train: 22:45 (10:45 PM); Midnight flight: 00:30 (12:30 AM). A doctor prescribing medicine 'every 8 hours starting at 08:00' means: 08:00, 16:00, 00:00 — clear in 24-hour format.",
        keyPoints = listOf("24-hour clock: 00:00 to 23:59, no AM/PM needed", "PM conversion: add 12 (e.g., 6 PM = 18:00)", "AM conversion: same (e.g., 9 AM = 09:00); midnight = 00:00", "Used by railways, aviation, hospitals, military"),
        source = "authored",
    ),
    // Ch 5: The Way the World Looks
    "Top View, Side View, and Front View of Objects" to Lesson(
        explanation = "We can look at a 3D object from different directions: TOP VIEW (bird's eye — looking straight down), FRONT VIEW (looking from the front), SIDE VIEW (looking from the side). The same object looks very different from each angle. A cone looks like a circle from the top and a triangle from the side. This chapter develops SPATIAL REASONING — the ability to visualize 3D objects from different perspectives. Architects draw top/front/side views of buildings before construction.",
        example = "A water bottle: Top view = circle; Front view = rectangle with a narrow top (neck); Side view = same rectangle but narrower. A sleeping dog: Top view = a dog-shaped silhouette; Front view = dog's face; Side view = the dog's profile. Our brain combines these views to understand 3D shapes.",
        keyPoints = listOf("Top view = looking from above (bird's eye)", "Front view = looking from the front", "Side view = looking from the side", "Architects and engineers use multiple views to design objects"),
        source = "authored",
    ),
    "Maps — Symbols, Directions, and Scale" to Lesson(
        explanation = "A MAP is a flat representation of a 3D place, viewed from above (top view). Maps use SYMBOLS (agreed pictures representing real features), a LEGEND/KEY (explaining the symbols), DIRECTIONS (usually North at the top), and a SCALE (the ratio of map distance to real distance). Maps are essential tools — road maps, political maps, physical maps, weather maps, floor plans. Reading a map is a skill that combines mathematical proportional thinking with spatial understanding.",
        example = "India's road map: blue lines = rivers; red lines = highways; yellow areas = deserts. Scale: 1 cm = 200 km. Cities marked with dots. The legend tells you what each colour and symbol means — without it, the map is unreadable.",
        keyPoints = listOf("Map = top view of a place with agreed symbols", "Legend/key explains all symbols and colours", "Scale: map distance = real distance (e.g., 1 cm = 10 km)", "North usually at the top; compass rose shows all directions"),
        source = "authored",
    ),
    "Reading a Simple Map" to Lesson(
        explanation = "Steps to read a map: (1) read the title; (2) study the legend; (3) identify the scale; (4) find the compass rose for directions; (5) locate places using landmarks, grid references, or directions. Practice tracing routes from one place to another, naming the direction of travel and estimating distance using the scale. In this chapter, students read classroom and neighbourhood maps, developing real navigation skills.",
        example = "School map: Park (●) is 3 cm East of the Library (★). Scale 1 cm = 50 m. Real distance: 3 × 50 = 150 m. To walk from Library to Park: face East and walk 150 m. Identify landmarks along the way: water tank, bicycle stand, school gate.",
        keyPoints = listOf("Read title, legend, scale, and compass rose first", "Use scale to convert map distance to real distance", "Use direction words: North, South, East, West to describe routes", "Landmarks help navigate: post office, hospital, big tree"),
        source = "authored",
    ),
    "Grid References — Locating Points on a Map" to Lesson(
        explanation = "A GRID is a network of horizontal and vertical lines overlaid on a map. Each column is labelled with a LETTER (A, B, C…) and each row with a NUMBER (1, 2, 3…). A GRID REFERENCE like 'C3' means: go to column C, then row 3 — the cell at their intersection. Convention: ACROSS first (column/letter), then UP (row/number) — like how you read: left-to-right, then top-to-bottom. Grid references are used in geography, orienteering, emergency services, and Battleship-type games.",
        example = "A classroom seating grid: columns A–E (left to right), rows 1–5 (front to back). 'Riya sits at D2': column D (4th from left), row 2 (2nd from front). 'The teacher's desk is at C1': column C, front row. Clearly locating anyone in the room with just two characters.",
        keyPoints = listOf("Grid reference: letter (column) then number (row)", "Remember: ACROSS first, then UP — 'along the corridor, then up the stairs'", "Used in geography, treasure maps, emergency services", "Battleship game uses the same grid reference system"),
        source = "authored",
    ),
    // Ch 6: The Junk Seller
    "Addition and Subtraction of 4-Digit Numbers" to Lesson(
        explanation = "Adding and subtracting 4-digit numbers uses the same column method as smaller numbers but now includes the THOUSANDS column. Always start from the ONES column (rightmost) and work LEFT. In ADDITION, carry any tens over to the next column. In SUBTRACTION, borrow from the next column when the top digit is smaller than the bottom. Zeros in a number (like 5003) require careful borrowing — you may need to borrow across multiple columns. In this chapter, the junk seller collects old newspapers, bottles, and metal — keeping track of weights and money using 4-digit arithmetic.",
        example = "Junk seller collected: Monday 1456 kg, Tuesday 2389 kg. Total = 1456 + 2389 = 3845 kg. He then sells 1758 kg to a recycler: 3845 − 1758 = 2087 kg remaining. The recycler pays ₹8 per kg: 2087 × 8 = ₹16,696 earned.",
        keyPoints = listOf("4-digit addition: ones → tens → hundreds → thousands", "Subtraction: borrow from the next column when needed", "Zeros need careful borrowing (e.g., 5001 − 789)", "Estimate first to check if your answer is reasonable"),
        source = "authored",
    ),
    "Estimation and Rounding" to Lesson(
        explanation = "ROUNDING means replacing a number with a nearby 'round' number that is easier to work with. Round to the nearest 10, 100, or 1000 by looking at the digit just to the right of the rounding place: if it is 5 or more, round UP; if it is 4 or less, round DOWN. ESTIMATION uses rounded numbers for quick calculations. It is NOT about getting the exact answer — it is about getting a reasonable, quick answer to check if detailed calculations are sensible or to plan ahead.",
        example = "A junk seller's week: Mon 1247 kg, Tue 983 kg, Wed 1612 kg. Estimate total: 1200 + 1000 + 1600 = 3800 kg. Exact: 1247 + 983 + 1612 = 3842 kg. Estimation (3800) is close to exact (3842) — confirms the calculation is correct. If exact answer were 5800, you'd know something went wrong.",
        keyPoints = listOf("Round: ≥5 in rounding digit's right → round up; ≤4 → round down", "Estimate: use rounded numbers for quick mental arithmetic", "Estimation checks if exact answers are 'in the right ballpark'", "Useful for shopping: 'Do I have enough?' before reaching the counter"),
        source = "authored",
    ),
    "Multiplication of 2-Digit and 3-Digit Numbers" to Lesson(
        explanation = "MULTIPLYING 2-digit or 3-digit numbers by a 1-digit number: use the column method — multiply units digit first, carry the tens, then multiply tens digit and add carry. MULTIPLYING by a 2-digit number: multiply by units first, then multiply by tens (write result one place to the left, because you're multiplying by a tens digit), then add both products. In the junk seller chapter, multiplication calculates earnings — e.g., 35 kg of paper at ₹12/kg.",
        example = "Metal cans: 124 kg collected. Metal sells at ₹25 per kg. Earnings = 124 × 25. Method: 124 × 5 = 620; 124 × 20 = 2480. Total: 620 + 2480 = ₹3100. This is the standard long multiplication method used in NCERT.",
        keyPoints = listOf("Column method: start from ones, carry to tens, hundreds", "Multiply by 2-digit number: split into units and tens place", "Add partial products to get final answer", "Always verify with estimation: 124 × 25 ≈ 120 × 25 = 3000 ✓"),
        source = "authored",
    ),
    "Word Problems Involving Money" to Lesson(
        explanation = "Money word problems require reading carefully, identifying the operation (add/subtract/multiply/divide), calculating, and writing the answer with ₹ or paise. Key words: 'total' → add; 'left' → subtract; 'each' → multiply or divide; 'per kg' or 'per item' → multiply to find total, divide to find per-unit price. In this chapter, you solve real scenarios a junk seller faces — calculating total earnings, splitting money with a partner, and paying expenses.",
        example = "Junk seller earns: newspapers ₹450 (45 kg × ₹10), plastic ₹280 (35 kg × ₹8), metal ₹960 (24 kg × ₹40). Total = 450 + 280 + 960 = ₹1690. He spends ₹120 on transport. Profit = 1690 − 120 = ₹1570. Shared equally with his helper: 1570 ÷ 2 = ₹785 each.",
        keyPoints = listOf("Read the problem twice — underline numbers and the question", "Key words: total(+), left(−), each(×), per unit(×)", "Show all steps: formula → calculation → answer with unit", "Estimate first to check if final answer is reasonable"),
        source = "authored",
    ),
    // Ch 7: Jugs and Mugs
    "Units of Volume — Litre and Millilitre" to Lesson(
        explanation = "VOLUME is the amount of space a liquid occupies. The main units are LITRE (L) and MILLILITRE (mL). 1 litre = 1000 millilitres. 'Milli' = one-thousandth. A standard 1-litre water bottle, a carton of milk, or a bottle of oil = about 1 litre. Small amounts — a medicine dose, a flavouring — are measured in mL. In this chapter, students pour and compare volumes using jugs and mugs, developing intuition for liquid measurement.",
        example = "Common volumes in Indian kitchens: a teaspoon ≈ 5 mL; a glass of water ≈ 250 mL; a chai cup ≈ 150 mL; a pressure cooker ≈ 5 L. Oil bottle = 1 L = 1000 mL. A child needs about 1.5–2 litres of water per day = 1500–2000 mL.",
        keyPoints = listOf("1 L = 1000 mL", "Millilitre: for small amounts (medicines, flavourings)", "Litre: for larger volumes (water bottles, buckets, tanks)", "Developing intuition: 1 glass ≈ 250 mL, 1 bucket ≈ 15 L"),
        source = "authored",
    ),
    "Converting Between L and mL" to Lesson(
        explanation = "Larger to smaller (L → mL): MULTIPLY by 1000. Smaller to larger (mL → L): DIVIDE by 1000. For MIXED measurements (like 2 L 400 mL): convert the litre part (2 × 1000 = 2000 mL) and add the millilitres (2000 + 400 = 2400 mL). To go from mL to L and mL: divide by 1000 — the quotient is litres, the remainder is millilitres.",
        example = "A doctor prescribes 250 mL of syrup daily for 1 week. Total needed: 250 × 7 = 1750 mL = 1 L 750 mL. The pharmacist has 2-litre bottles — one bottle is enough with 250 mL left over.",
        keyPoints = listOf("L → mL: multiply by 1000 (e.g., 3 L = 3000 mL)", "mL → L: divide by 1000 (e.g., 2500 mL = 2 L 500 mL)", "Mixed: convert L part, then add mL part", "Always include the unit in your answer"),
        source = "authored",
    ),
    "Adding and Subtracting Volumes" to Lesson(
        explanation = "When adding or subtracting volumes in mixed units (L and mL): (1) add/subtract the mL parts separately; (2) if mL total ≥ 1000, carry 1 L; (3) add/subtract the L parts including any carry/borrow. This is similar to adding hours and minutes — you carry at 60 for time and carry at 1000 for volume. Real applications include a cook managing liquid ingredients, a nurse tracking IV fluid, or an engineer monitoring water storage.",
        example = "Tank A has 6 L 750 mL of water. Tank B has 4 L 500 mL. Combined: mL = 750 + 500 = 1250 mL → write 250 mL, carry 1 L. L = 6 + 4 + 1 = 11 L. Total = 11 L 250 mL.",
        keyPoints = listOf("Add/subtract mL parts first", "If mL total ≥ 1000, carry 1 litre", "For subtraction, borrow 1 L (= 1000 mL) if needed", "Check: answer should be reasonable compared to inputs"),
        source = "authored",
    ),
    "Estimating and Measuring Capacity" to Lesson(
        explanation = "CAPACITY is the maximum amount a container can hold. VOLUME is the amount currently inside it. We ESTIMATE capacity by comparing to known references: a mug ≈ 250–300 mL, a bucket ≈ 15 L, a water tank (overhead) ≈ 1000–2000 L. To measure: fill a calibrated container and read the scale at eye level (avoid parallax error — looking from the side). Estimation skills help in cooking, shopping (is this bottle enough?), and planning.",
        example = "A cook needs to estimate if a vessel holds enough water for 20 cups of rice. One cup of rice needs about 2 cups of water. 20 cups rice → 40 cups water ≈ 40 × 250 mL = 10 L. The vessel must hold at least 10 litres.",
        keyPoints = listOf("Capacity = maximum a container can hold", "Estimate: compare to known containers (mug, bucket, tank)", "Measure: fill calibrated container, read at eye level", "Practical uses: cooking, shopping, water management"),
        source = "authored",
    ),
    // Ch 8: Carts and Wheels
    "Circles — Centre, Radius, and Diameter" to Lesson(
        explanation = "A CIRCLE is a set of all points equidistant from a fixed point called the CENTRE. The fixed distance from centre to boundary is the RADIUS (plural: radii). The DIAMETER is a chord (line across the circle) that passes through the centre — it is the longest possible chord. Key relationship: Diameter = 2 × Radius (or D = 2r; R = D/2). Every point on the circle is exactly one radius away from the centre — this is what makes it perfectly round.",
        example = "A bicycle wheel: the axle (centre bolt) is the centre. The spoke length = radius. The outer rim diameter = 2 × spoke length. If a spoke is 35 cm long, wheel diameter = 70 cm. The tyre fits perfectly because all spokes are equal — the definition of a circle in action.",
        keyPoints = listOf("Circle: all points equidistant from the centre", "Radius: centre to boundary (all radii equal)", "Diameter: longest chord through the centre = 2 × radius", "Centre, radius, and diameter: three defining features of a circle"),
        source = "authored",
    ),
    "Relationship Between Radius and Diameter" to Lesson(
        explanation = "DIAMETER = 2 × RADIUS (D = 2r). RADIUS = DIAMETER ÷ 2 (r = D/2). These two formulas let you find one if you know the other. This relationship appears everywhere: the diameter of a coin, the radius of a round table, the span of a wheel. In engineering, bridges and tunnels are designed with precise circular dimensions where knowing either radius or diameter instantly gives the other.",
        example = "A round dining table in a Chennai home has a diameter of 1.2 m. Radius = 1.2 ÷ 2 = 0.6 m. A person sitting at the edge reaches 0.6 m from the centre — perfect for passing dishes without standing. Another table has radius 80 cm; diameter = 2 × 80 = 160 cm — useful for calculating tablecloth size.",
        keyPoints = listOf("D = 2r → diameter is always twice the radius", "r = D/2 → radius is always half the diameter", "If radius = 7 cm, diameter = 14 cm", "Applied: wheels, coins, pipes, circular fields, roundabouts"),
        source = "authored",
    ),
    "Drawing Circles with a Compass" to Lesson(
        explanation = "A COMPASS is the tool used to draw perfect circles. Steps: (1) open the compass to the desired RADIUS; (2) place the POINTED end firmly at the CENTRE mark; (3) hold the pencil end and rotate it around while keeping the point stationary; (4) make a complete rotation. The pointed arm stays fixed at the centre while the pencil traces all points exactly one radius away — this is the physical definition of a circle. Practice is key: keeping the compass upright and not letting the centre point slip.",
        example = "Drawing a rangoli circle of radius 5 cm: place compass point at the centre dot, open to 5 cm (check against ruler), rotate slowly — the pencil traces a perfect circle. To add a smaller circle inside (radius 3 cm), keep the same centre and reset the compass to 3 cm. Concentric circles (same centre) are used in targets, rangolis, and wheel designs.",
        keyPoints = listOf("Set compass opening = radius (not diameter)", "Point stays fixed at centre; pencil rotates around it", "Keep compass upright; apply steady light pressure", "Concentric circles share the same centre but different radii"),
        source = "authored",
    ),
    "Circumference — Concept and Estimation" to Lesson(
        explanation = "CIRCUMFERENCE is the perimeter of a circle — the distance all the way around its boundary. The key discovery (used since ancient times): circumference ÷ diameter is always the same number for ANY circle. That number is π (pi) ≈ 3.14 ≈ 22/7. So: Circumference = π × Diameter = 2 × π × Radius. Ancient Indian mathematicians (Aryabhata, ~499 CE) calculated π to 3.1416 — remarkably accurate. In Class 4, you explore this concept by measuring round objects with a string.",
        example = "Wrap a thread around a rupee coin (diameter ≈ 2.5 cm). Unwind and measure — about 7.85 cm. Ratio: 7.85 ÷ 2.5 ≈ 3.14 = π. Try with a bowl, a wheel, a bangle — the ratio is always about 3.14. This constant ratio is one of mathematics's great discoveries.",
        keyPoints = listOf("Circumference = total boundary length of a circle", "C = π × d = 2 × π × r, where π ≈ 3.14 ≈ 22/7", "π is constant — same for any circle, any size", "Aryabhata (Indian mathematician) calculated π ≈ 3.1416 in 499 CE"),
        source = "authored",
    ),
    // Ch 9: Halves and Quarters
    "Fractions — Halves, Quarters, and Thirds" to Lesson(
        explanation = "A FRACTION represents a part of a whole. It is written as numerator/denominator where numerator = number of parts taken and denominator = total equal parts the whole is divided into. HALF = 1/2 (divide into 2 equal parts, take 1). QUARTER = 1/4 (divide into 4 equal parts, take 1). THIRD = 1/3 (divide into 3 equal parts, take 1). The whole must be divided into EQUAL parts — unequal parts don't give proper fractions. In Class 4, fractions are explored through sharing rotis, dividing land, and reading recipes.",
        example = "A roti divided into 4 equal pieces: each piece = 1/4 (one quarter). Two pieces = 2/4 = 1/2 (one half). Three pieces = 3/4 (three quarters). In a recipe: 3/4 cup sugar means take 3 out of 4 equal portions of a cup.",
        keyPoints = listOf("Fraction = part of a whole (equal parts only)", "Numerator = parts taken; Denominator = total equal parts", "1/2, 1/4, 1/3, 3/4 — common fractions in everyday life", "Whole divided into EQUAL parts: unequal parts ≠ fractions"),
        source = "authored",
    ),
    "Equivalent Fractions" to Lesson(
        explanation = "EQUIVALENT FRACTIONS look different but represent the SAME VALUE. Example: 1/2 = 2/4 = 3/6 = 4/8 — all are the same amount. To make equivalent fractions: multiply (or divide) BOTH numerator and denominator by the SAME number. Think of it as cutting the same piece of pizza into more (or fewer) equal slices — the amount of pizza stays the same. Equivalent fractions are essential for comparing fractions and for adding/subtracting fractions with different denominators.",
        example = "A water tank is 3/4 full. Is this the same as 6/8? 3/4: multiply by 2 → 6/8. Yes, they are equivalent — same amount of water. In cooking: 2/4 cup of flour = 1/2 cup = same amount, just described differently.",
        keyPoints = listOf("Equivalent fractions: same value, different numerator/denominator", "To find equivalent: multiply or divide both by same number", "1/2 = 2/4 = 3/6 = 4/8 = 5/10…", "Simplest form: when numerator and denominator share no common factor except 1"),
        source = "authored",
    ),
    "Comparing Fractions — Same and Different Denominators" to Lesson(
        explanation = "SAME DENOMINATOR: compare numerators directly (3/7 > 2/7 because 3 > 2). SAME NUMERATOR: larger denominator = smaller fraction (1/3 > 1/4 — cutting into 3 pieces gives bigger pieces than cutting into 4). DIFFERENT numerators AND denominators: find a common denominator (LCM) or use cross-multiplication. Cross-multiply: a/b vs c/d → compare a×d with b×c. The fraction whose cross-product is larger is the greater fraction.",
        example = "Which is more: 3/5 of a pizza or 2/3? Cross-multiply: 3×3=9 vs 2×5=10. Since 10 > 9, 2/3 > 3/5. You get more pizza with 2/3. Alternatively: 3/5 = 9/15, 2/3 = 10/15 → same denominator confirms 10/15 > 9/15.",
        keyPoints = listOf("Same denominator: compare numerators", "Same numerator: larger denominator = SMALLER fraction", "Cross-multiply: a/b vs c/d → compare ad vs bc", "Finding common denominator is another valid comparison method"),
        source = "authored",
    ),
    "Fractions of a Whole and of a Group" to Lesson(
        explanation = "Fractions apply both to a SINGLE WHOLE (half a roti) and to a GROUP (half the class). For a group: fraction of a group = fraction × total. Example: 3/4 of 24 students = (24 ÷ 4) × 3 = 6 × 3 = 18 students. Method: always DIVIDE first by the denominator, then MULTIPLY by the numerator. This gives the unit fraction of the group first, then scales up. In this chapter, students distribute mangoes, biscuits, and other items in fractional shares.",
        example = "40 children in a class. 3/8 of them walk to school. How many walk? 40 ÷ 8 = 5 (one-eighth). 5 × 3 = 15 (three-eighths). 15 children walk. Check: 15/40 = 3/8 ✓",
        keyPoints = listOf("Fraction of a group: ÷ denominator first, then × numerator", "1/4 of 20 = 20÷4 = 5; 3/4 of 20 = 5×3 = 15", "Applies to: students, money, weight, time, area", "Always check: answer should be less than the whole group"),
        source = "authored",
    ),
    "Mixed Numbers — Introduction" to Lesson(
        explanation = "A MIXED NUMBER combines a whole number and a proper fraction — like 2½ (two and a half). They appear naturally when you have 'more than a whole'. An IMPROPER FRACTION has numerator ≥ denominator (e.g., 5/2 = 2½). Converting: mixed → improper: multiply whole by denominator, add numerator (2½ → 2×2+1=5, so 5/2). Improper → mixed: divide numerator by denominator — quotient is whole, remainder is new numerator (7/3 → 7÷3=2 r1 → 2⅓). Mixed numbers make quantities concrete and understandable.",
        example = "A recipe uses 2½ cups of flour. As improper fraction: 2½ = (2×2+1)/2 = 5/2. If you double the recipe: 5/2 × 2 = 5 cups = 5 whole cups. In cricket commentary: 'India scored 312 in 47½ overs' — 47½ overs = 47 overs and 3 balls (50-over cricket).",
        keyPoints = listOf("Mixed number: whole part + proper fraction (e.g., 3¼)", "Improper fraction: numerator ≥ denominator (e.g., 13/4)", "Mixed → improper: (whole × denominator + numerator) / denominator", "Improper → mixed: divide, quotient = whole, remainder = numerator"),
        source = "authored",
    ),
    // Ch 10: Play with Patterns
    "Number Patterns — Sequences and Rules" to Lesson(
        explanation = "A NUMBER PATTERN (sequence) is a list of numbers where each term follows a RULE. To find the rule: look at the differences or ratios between consecutive terms. Common patterns: adding a fixed number (arithmetic), multiplying by a fixed number (geometric), alternating rules. Once you find the rule, you can predict any term in the sequence. In this chapter, students explore patterns in nature, calendars, number charts, and mathematical puzzles.",
        example = "Sequence: 1, 4, 9, 16, 25, ___ Rule: 1², 2², 3², 4², 5² → next is 6² = 36. These are perfect squares — a pattern seen in areas of squares (1×1, 2×2, 3×3…). Another: 2, 6, 18, 54 → rule: ×3 each time → next is 162.",
        keyPoints = listOf("Find the rule: look at differences or ratios between terms", "Arithmetic: add/subtract fixed amount; Geometric: multiply/divide", "Sequences predict future values — used in finance, science, nature", "Fibonacci (1,1,2,3,5,8…) appears in flowers, shells, galaxies"),
        source = "authored",
    ),
    "Patterns on a Number Chart" to Lesson(
        explanation = "A 100-CHART (numbers 1 to 100 in a 10×10 grid) reveals beautiful patterns: multiples of 2 colour every alternate number; multiples of 5 form two columns (ending 0 and 5); multiples of 3 form a diagonal stripe; multiples of 10 form a column on the right. COLOUR PATTERNS on the chart help students see multiplication tables visually. The Greek mathematician Eratosthenes used a similar chart (Sieve of Eratosthenes) to identify prime numbers.",
        example = "Colour all multiples of 4 on a 100-chart: 4, 8, 12, 16, 20… They fall in a checkerboard diagonal pattern. Every column has exactly 2 or 3 coloured cells. Noticing that 4's multiples end in 0, 4, 8, 2, 6 (repeating) — a digit pattern useful for divisibility.",
        keyPoints = listOf("100-chart reveals visual patterns of multiples", "Multiples of 5: end in 0 or 5 (two columns)", "Multiples of 2: every alternate number (even numbers)", "Diagonal patterns emerge for multiples of 9, 11, and others"),
        source = "authored",
    ),
    "Shapes Patterns and Symmetry" to Lesson(
        explanation = "A LINE OF SYMMETRY divides a shape into two mirror-image halves. If you fold along it, both halves overlap perfectly. SYMMETRY is everywhere in nature (butterfly wings, leaves, flowers) and in Indian art (rangoli, mandalas, architecture). A shape can have multiple lines of symmetry: equilateral triangle = 3; square = 4; circle = infinite. TESSELLATION is a pattern of shapes that tiles a surface with no gaps or overlaps — like hexagonal honeycomb cells, floor tiles, or brick walls.",
        example = "Indian rangoli: typically have 4-fold or 8-fold symmetry — four or eight lines of symmetry meeting at the centre. The Taj Mahal's plan is perfectly symmetric — fold it east-west or north-south and both halves match. A tessellation of equilateral triangles covers a floor with no gaps — used in thousands of Indian temples for flooring.",
        keyPoints = listOf("Line of symmetry: fold gives matching halves", "Square: 4 lines; equilateral triangle: 3; circle: infinite", "Symmetry in nature: butterflies, flowers, snowflakes", "Tessellation: shapes tiling with no gaps — honeycomb, tiles"),
        source = "authored",
    ),
    "Odd and Even Patterns" to Lesson(
        explanation = "EVEN numbers are divisible by 2 (end in 0, 2, 4, 6, 8). ODD numbers are not divisible by 2 (end in 1, 3, 5, 7, 9). Key rules: Even + Even = Even; Odd + Odd = Even; Odd + Even = Odd; Even × Any = Even; Odd × Odd = Odd. These rules work without doing the actual calculation — useful for checking answers. In this chapter, students explore odd/even patterns in arrays, number charts, and sequences.",
        example = "In a class of 30 (even): if students pair up, no one is left alone. In a class of 31 (odd): one student is always without a pair. 'Odd one out' literally comes from odd numbers not pairing evenly. Cricket team: 11 players (odd) — if teams shake hands in pairs, one is always waiting.",
        keyPoints = listOf("Even: divisible by 2 (ends 0,2,4,6,8); Odd: not divisible by 2 (ends 1,3,5,7,9)", "Even+Even=Even; Odd+Odd=Even; Odd+Even=Odd", "Even×Any=Even; Odd×Odd=Odd", "Rules help check answers without calculating fully"),
        source = "authored",
    ),
    // Ch 11: Tables and Shares
    "Multiplication Tables — Review and Extension" to Lesson(
        explanation = "Knowing multiplication tables (times tables) fluently is fundamental — it makes all higher mathematics faster and more accurate. In Class 4, you solidify tables up to 10×10 and extend to 12×12 and beyond. STRATEGIES: use patterns (9's table: digits sum to 9; 11's: mirror digits); use derived facts (8×7 = (8×10)−(8×3) = 80−24 = 56); practice skip-counting; use the commutative property (7×8 = 8×7). Daily practice matters more than any single long session.",
        example = "Remembering 7 × 8 = 56: 'Seven ate nine' (7, 8, 9) — a memory trick. Or: 7 × 8 = 7 × (4+4) = 28+28 = 56. Or: 8 × 7 = 8 × 5 + 8 × 2 = 40+16 = 56. Multiple routes to the same answer build number sense and fluency.",
        keyPoints = listOf("Times tables to 12×12: essential for all maths", "Commutativity: 7×8 = 8×7 (learn both from one fact)", "Patterns: 9's table (digit sum = 9); 11's (mirror pattern)", "Derived facts: use known facts to find unknown ones"),
        source = "authored",
    ),
    "Division as Equal Sharing and Grouping" to Lesson(
        explanation = "DIVISION has two meanings: (1) SHARING — 24 sweets among 6 friends = 4 each; (2) GROUPING — 24 sweets packed in groups of 6 = 4 groups. Both give the same answer (24 ÷ 6 = 4) but mean different things. DIVIDEND ÷ DIVISOR = QUOTIENT (remainder R). When the divisor doesn't divide exactly, there is a REMAINDER. Important: the remainder is always LESS THAN the divisor. Division undoes multiplication: if 6 × 4 = 24, then 24 ÷ 6 = 4.",
        example = "Rs 156 shared equally among 12 students: 156 ÷ 12 = 13. Check: 12 × 13 = 156 ✓. 157 ÷ 12: 12 × 13 = 156, remainder 1. So each gets ₹13 and ₹1 is left over — that leftover rupee is the remainder.",
        keyPoints = listOf("Sharing: total ÷ number of sharers = amount each", "Grouping: total ÷ group size = number of groups", "Remainder: always less than the divisor", "Division and multiplication are inverse operations"),
        source = "authored",
    ),
    "Relationship Between Multiplication and Division" to Lesson(
        explanation = "Multiplication and division are INVERSE OPERATIONS — they undo each other. A FACT FAMILY uses three numbers and shows four related facts. Example: 6, 8, 48 → 6×8=48; 8×6=48; 48÷6=8; 48÷8=6. Knowing one fact gives you three more for free. This relationship is used to CHECK division answers (multiply quotient × divisor and add remainder = dividend) and to find missing numbers in equations (? × 7 = 63 → 63 ÷ 7 = 9).",
        example = "Fact family of 7, 9, 63: (a) 7 × 9 = 63; (b) 9 × 7 = 63; (c) 63 ÷ 7 = 9; (d) 63 ÷ 9 = 7. Missing number: ___ ÷ 8 = 6. Think: 8 × 6 = 48 → answer is 48. Using the fact family instantly.",
        keyPoints = listOf("Fact family: 3 numbers → 4 related multiplication/division facts", "Division undoes multiplication and vice versa", "Use multiplication to CHECK division: quotient × divisor + remainder = dividend", "Missing number problems: use inverse operation"),
        source = "authored",
    ),
    "Long Division — 2-Digit Divisors (Introduction)" to Lesson(
        explanation = "LONG DIVISION with 2-digit divisors follows the same DMSB pattern: Divide, Multiply, Subtract, Bring down. The challenge is estimating how many times the divisor fits — trial and error is normal. Steps for 156 ÷ 12: (1) Does 12 go into 1? No. Into 15? Yes, once (1×12=12). Subtract: 15−12=3. (2) Bring down 6 → 36. 12 goes into 36 three times (3×12=36). Subtract: 36−36=0. Answer: 13. Check: 13 × 12 = 156 ✓",
        example = "275 ÷ 25: 25 into 27? Once (25). 27−25=2. Bring down 5 → 25. 25 into 25? Once (25). 25−25=0. Quotient = 11, remainder = 0. Check: 11 × 25 = 275 ✓. So 275 biscuits in packs of 25 = 11 full packs.",
        keyPoints = listOf("DMSB: Divide, Multiply, Subtract, Bring down", "Estimate how many times divisor goes into current digits", "Remainder must be less than the divisor", "Always check: quotient × divisor + remainder = dividend"),
        source = "authored",
    ),
    "Division Word Problems" to Lesson(
        explanation = "Division word problems often have two forms: (1) EQUAL SHARING: 'How much does each person get?'; (2) GROUPING: 'How many groups can be made?'. Read carefully — 'How many complete boxes?' requires only the quotient; 'How many boxes AT LEAST?' requires quotient + 1 if there is a remainder. Multi-step problems may require a combination of operations. Always write your working clearly, identify what the quotient represents, and check if the remainder affects the answer.",
        example = "252 sweets distributed equally to 18 children and the rest given to the teacher: 252 ÷ 18 = 14 each, remainder 0 → teacher gets 0 leftover. New problem: 253 sweets, 18 children → 253 ÷ 18 = 14 r 1 → each child gets 14, teacher gets 1. Identify: quotient = per child, remainder = leftover.",
        keyPoints = listOf("Sharing: quotient is 'how many each gets'", "Grouping: quotient is 'how many groups'", "Remainder context: leftover items, or round up if question asks 'at least how many'", "Write units with answers: sweets, boxes, children"),
        source = "authored",
    ),
    // Ch 12: How Heavy? How Light?
    "Units of Weight — Gram and Kilogram" to Lesson(
        explanation = "WEIGHT (or mass) is measured in GRAMS (g) and KILOGRAMS (kg). 1 kg = 1000 g. 'Kilo' = 1000. Small things (a coin, a chocolate, a letter) weigh a few grams. Heavier things (bag of flour, a child, a watermelon) are measured in kilograms. Very heavy things (a truck load, a person's body weight) may be in hundreds of kilograms or tonnes (1 tonne = 1000 kg). In this chapter, students weigh classroom objects and packaged foods, reading weight labels.",
        example = "Reading food labels in an Indian kitchen: Atta (wheat flour) packet = 5 kg; Oil bottle = 1 kg (1 litre of oil ≈ 0.92 kg); Spice pouch = 50 g; A Dairy Milk chocolate bar = 35 g. A school bag loaded with books ≈ 3–5 kg — more than NCERT recommends (should be ≤10% of child's weight).",
        keyPoints = listOf("1 kg = 1000 g", "Grams: small light objects; Kilograms: heavier everyday objects", "Tonnes: very heavy loads (1 tonne = 1000 kg)", "Read food package labels to see grams and kilograms in real use"),
        source = "authored",
    ),
    "Converting Between g and kg" to Lesson(
        explanation = "kg → g: MULTIPLY by 1000. g → kg: DIVIDE by 1000. Mixed units (kg and g): convert kg to g first (×1000), then add the remaining g. To go from g to kg and g: divide by 1000 — quotient is kg, remainder is g. When solving problems with mixed units, convert everything to grams first, calculate, then convert back if needed.",
        example = "A fruit seller has: mangoes 3 kg 250 g + guavas 1 kg 750 g = ? Total mango = 3250 g; guava = 1750 g. Sum = 5000 g = 5 kg exactly. Another problem: 4 kg 100 g − 1 kg 500 g: convert to g: 4100 − 1500 = 2600 g = 2 kg 600 g.",
        keyPoints = listOf("kg → g: multiply by 1000", "g → kg + g: divide by 1000 (quotient = kg, remainder = g)", "Convert to grams before adding/subtracting mixed units", "Re-convert answer to kg and g for clarity"),
        source = "authored",
    ),
    "Weighing Objects — Using a Balance" to Lesson(
        explanation = "A BALANCE SCALE compares the weight of two objects or measures an object against known weights (weights of 1 g, 2 g, 5 g, 10 g, 20 g, 50 g, 100 g, 200 g, 500 g, 1 kg). To measure: place object on one pan, add standard weights to the other pan until both pans are level. Total of standard weights = mass of object. A balance is unaffected by gravity — it compares masses directly. This is why a balance gives the same reading on Earth and the Moon (unlike a spring scale, which would show different readings).",
        example = "Measuring a mango: place on left pan. Add 100 g weight — left still lower. Add another 100 g — left still lower. Add 50 g — pans balance. Mango mass = 100 + 100 + 50 = 250 g. Strategy: always start with the largest available weight and work down.",
        keyPoints = listOf("Balance scale: compares mass by levelling two pans", "Standard weights: 1g, 2g, 5g, 10g, 50g, 100g, 500g, 1kg", "Start with the largest weight; add/remove until balanced", "Balance measures mass (unaffected by gravity)"),
        source = "authored",
    ),
    "Adding and Subtracting Weights" to Lesson(
        explanation = "Adding/subtracting weights in kg and g: same method as volumes in L and mL — handle the smaller unit (g) first, carry/borrow 1 kg (= 1000 g) when needed. Word problems: identify what you know (initial weight, added/removed weight) and what you need to find. Multi-step problems may require addition then subtraction or vice versa. Always check: does your answer make sense? (You can't have a negative weight; total after adding should be more than you started with.)",
        example = "A shopkeeper has 8 kg 200 g of dal. She sells 3 kg 750 g. Remaining: Convert: 8200 g − 3750 g = 4450 g = 4 kg 450 g. Then she buys 2 kg 500 g more: 4450 + 2500 = 6950 g = 6 kg 950 g. Final stock = 6 kg 950 g.",
        keyPoints = listOf("Add/subtract grams first; carry/borrow 1 kg = 1000 g", "Word problems: draw what you know, what changes, what you find", "Check reasonableness: does the answer make sense?", "Real use: grocery shopping, cooking, postal charges"),
        source = "authored",
    ),
    "Estimating Weight in Daily Life" to Lesson(
        explanation = "WEIGHT ESTIMATION is knowing approximately how heavy something is without measuring. Build your reference points: 1 g ≈ a paper clip; 5 g ≈ a rupee coin; 100 g ≈ a small orange; 500 g ≈ a large mango; 1 kg ≈ a bag of small apples; 5 kg ≈ a bucket of water; 10 kg ≈ a large school bag (too heavy!). Estimation prevents overloading (luggage, school bag), helps when buying loose produce, and develops mathematical intuition.",
        example = "At a market, you pick up a papaya. You estimate it's about 1 kg based on comparison with known objects. The scale shows 950 g — close! Estimation helps you pick the right size papaya for a specific recipe without waiting for the seller to weigh each one.",
        keyPoints = listOf("Reference weights: coin ≈ 5g; orange ≈ 100g; 1L water = 1 kg", "Estimation prevents overloading — luggage, school bags, vehicles", "Useful at markets: estimating cost before weighing", "Refine estimates with experience and comparison"),
        source = "authored",
    ),
    // Ch 13: Fields and Fences
    "Perimeter — Measuring the Boundary" to Lesson(
        explanation = "PERIMETER is the total distance around the boundary of a 2D shape. To find perimeter: add the lengths of all sides. For a RECTANGLE: P = 2 × (length + breadth) or P = 2l + 2b. For a SQUARE: P = 4 × side. For other shapes: add all sides. The word 'perimeter' comes from Greek: 'peri' = around, 'metron' = measure. Real applications: fencing a field, putting a border on a frame, walking around a park, laying a decorative strip around a carpet.",
        example = "A rectangular field in Punjab is 120 m long and 80 m wide. Fencing needed = 2(120+80) = 2×200 = 400 m of fencing. If fencing costs ₹85 per metre: total cost = 400 × ₹85 = ₹34,000. Farmers calculate this before purchasing fencing materials.",
        keyPoints = listOf("Perimeter = total boundary length (add all sides)", "Rectangle: P = 2(l+b); Square: P = 4s", "Unit of perimeter: same as the unit of length (m, cm, km)", "Real uses: fencing, framing pictures, running tracks, borders"),
        source = "authored",
    ),
    "Area — Counting Square Units" to Lesson(
        explanation = "AREA is the amount of flat space inside a 2D shape, measured in SQUARE UNITS (cm², m², km²). The simplest method: count the unit squares that fill the shape. For a RECTANGLE: A = length × breadth. For a SQUARE: A = side × side = side². One square centimetre (1 cm²) is a square with each side 1 cm. One square metre (1 m²) = 10,000 cm². Area tells you: how much paint for a wall, how much carpet for a floor, how much land in a farm.",
        example = "A classroom floor is 8 m × 6 m. Area = 8 × 6 = 48 m². A tile is 0.5 m × 0.5 m = 0.25 m². Number of tiles = 48 ÷ 0.25 = 192 tiles needed. Alternatively: convert to 50 cm × 50 cm tiles on an 800 cm × 600 cm floor: 16 × 12 = 192 tiles.",
        keyPoints = listOf("Area = space inside a 2D shape, measured in square units", "Rectangle: A = l × b; Square: A = s²", "1 m² = 100 cm × 100 cm = 10,000 cm²", "Real uses: flooring, painting, farming, land purchase"),
        source = "authored",
    ),
    "Perimeter of Rectangles and Squares" to Lesson(
        explanation = "For a RECTANGLE with length l and breadth b: Perimeter = 2(l + b). If you know the perimeter and one side, you can find the other: b = (P÷2) − l. For a SQUARE with side s: P = 4s; s = P÷4. A key insight: two shapes can have the same perimeter but different areas, or the same area but different perimeters. A square has the maximum area for a given perimeter among all rectangles — that's why squares appear efficient in nature and design.",
        example = "A square garden has perimeter 48 m: side = 48 ÷ 4 = 12 m. Area = 12 × 12 = 144 m². A rectangular garden with same perimeter 48 m but dimensions 10 m × 14 m: Area = 10 × 14 = 140 m². The square encloses more area with the same fencing — mathematical efficiency!",
        keyPoints = listOf("Rectangle P = 2(l+b); find missing side if P and one side known", "Square P = 4s; side s = P÷4", "Same perimeter ≠ same area (and vice versa)", "Square maximises area for a given perimeter"),
        source = "authored",
    ),
    "Area of Rectangles and Squares" to Lesson(
        explanation = "Area of a RECTANGLE: A = length × breadth. Area of a SQUARE: A = side² (side squared). Units of area are SQUARE units — always write m², cm², km² not just m or cm. When given area and one dimension, find the missing dimension: breadth = Area ÷ length. For composite shapes, split into rectangles and add areas. Area calculations are used everywhere — construction, agriculture, interior design, and even digital screens (pixel count = width × height).",
        example = "An 'L'-shaped verandah: split into Rectangle A (4 m × 2 m = 8 m²) and Rectangle B (3 m × 1 m = 3 m²). Total area = 8 + 3 = 11 m². Flooring cost at ₹400/m² = 11 × 400 = ₹4400. Composite shapes are solved by division into simpler shapes.",
        keyPoints = listOf("Rectangle: A = l × b; Square: A = s²", "Missing dimension: l = A ÷ b", "Composite shapes: split into rectangles, add areas", "Always write square units: m², cm² — never just m or cm"),
        source = "authored",
    ),
    "Real-Life Problems — Fencing and Flooring" to Lesson(
        explanation = "FENCING problems use PERIMETER (boundary): cost = perimeter × rate per metre. FLOORING/PAINTING problems use AREA: cost = area × rate per m². The key is identifying which measure to use: boundary → perimeter; surface → area. Multi-step problems combine both: find area for tiles AND perimeter for skirting boards. In agriculture: perimeter for fencing a field, area for calculating seed requirement or yield.",
        example = "A farmer's rectangular field: 50 m × 30 m. Fencing cost: Perimeter = 2(50+30) = 160 m at ₹60/m = ₹9600. Irrigation cost: Area = 50×30 = 1500 m². Water needed: 2 litres per m² = 3000 litres per watering. Two different calculations from the same field dimensions — one uses perimeter, one uses area.",
        keyPoints = listOf("Fencing → perimeter; flooring/painting → area", "Cost = measure × rate per unit", "Identify the correct measure before calculating", "Agriculture: fencing = perimeter; seed/fertiliser = area"),
        source = "authored",
    ),
    // Ch 14: Smart Charts
    "Tally Marks and Frequency Tables" to Lesson(
        explanation = "TALLY MARKS are a counting system using vertical lines grouped in fives (four lines + one diagonal = 5). They make it easy to record and count data as it is collected. A FREQUENCY TABLE organises tallied data: one column for categories, one for tallies, one for frequency (count). Steps: (1) decide categories; (2) tally as you observe/count; (3) total each tally to get frequency; (4) add all frequencies to get total. Tally marks are used in surveys, sports score-keeping, and quality control.",
        example = "Class survey — favourite fruit: Apple: |||| | (6), Mango: |||| |||| (9), Banana: |||| (4), Orange: ||| (3). Total = 6+9+4+3 = 22 students. Mango is most popular (mode = 9 votes). Frequency table makes this instantly clear.",
        keyPoints = listOf("Tally marks: groups of 5 (four vertical + one diagonal)", "Frequency table: category | tally | count (frequency)", "Total all frequencies to check against number surveyed", "Tallying is done during data collection; frequency counted after"),
        source = "authored",
    ),
    "Bar Graphs — Reading and Drawing" to Lesson(
        explanation = "A BAR GRAPH uses rectangular bars to represent data. Height (or length) of bar = value. All bars have the same width and are usually equally spaced. To DRAW: (1) title; (2) label x-axis (categories) and y-axis (values); (3) choose a scale for y-axis; (4) draw bars to correct heights; (5) label bar values if needed. To READ: find the bar, look across to the y-axis to read its height. Bar graphs make it easy to compare categories visually.",
        example = "Class 4 test scores: Maths 45, Science 38, English 42, Hindi 40. Scale: y-axis 0 to 50, each division = 5. Maths bar height = 45 (9 divisions), Science = 38 (7.6 divisions, round to 8), English = 42 (8.4 divisions). Maths bar is tallest → highest scores in Maths.",
        keyPoints = listOf("Bar height = value; all bars same width", "Title, labelled axes, and a uniform scale are essential", "Compare heights to compare categories", "Used in: test results, weather data, population, sports statistics"),
        source = "authored",
    ),
    "Pictographs — Drawing and Interpreting" to Lesson(
        explanation = "A PICTOGRAPH uses pictures/symbols to represent data. Each symbol = a fixed quantity (stated in the KEY/LEGEND). To find value: count symbols × quantity per symbol. Half-symbols represent half the quantity. Pictographs are visually appealing and easy to read, especially for young learners. They are used in newspapers, infographics, and NCERT textbooks. Limitation: hard to show exact values (especially if data doesn't divide evenly by the key value).",
        example = "Books read last month: Class A: 🌟🌟🌟 (3 stars), Class B: 🌟🌟🌟🌟🌟 (5 stars), Key: each star = 10 books. Class A = 30 books, Class B = 50 books. If Class C read 45 books: draw 4 full stars and 1 half-star (4.5 × 10 = 45).",
        keyPoints = listOf("Pictograph: symbols represent data (each symbol = fixed amount)", "Key/legend: tells what one symbol represents", "Half-symbol = half the key value", "Clear, visual, but limited accuracy for non-round numbers"),
        source = "authored",
    ),
    "Collecting Data and Making Charts" to Lesson(
        explanation = "DATA COLLECTION is the systematic gathering of information. Steps: (1) define the QUESTION (what do you want to know?); (2) decide WHO to ask or WHAT to observe; (3) COLLECT data (survey, observation, experiment); (4) ORGANISE (tally, table); (5) REPRESENT (graph); (6) INTERPRET (draw conclusions). In this chapter, students conduct mini-surveys in class and represent results. This is the foundation of statistics — used in government, science, business, and medicine.",
        example = "Student project: 'What is the most popular sport in our class?' (1) Question defined. (2) Survey all 35 classmates. (3) Tally responses: Cricket 15, Kabaddi 8, Football 7, Chess 5. (4) Frequency table. (5) Bar graph — Cricket bar tallest. (6) Conclusion: Cricket is most popular, Kabaddi second. Recommend cricket equipment purchase for school.",
        keyPoints = listOf("Data collection steps: question → collect → organise → represent → interpret", "Survey: asking people; Observation: watching events", "Choose the right graph: bar for comparison, pictograph for visual appeal", "Conclusions must come from data, not assumptions"),
        source = "authored",
    ),
    // ── End of Class 4 Math authored lessons ──────────────────────
    // ── Class 3 Science authored lessons ─────────────────────────
    "Roots, Stems, and Leaves — Structure and Function" to Lesson(
        explanation = "Every plant has three main vegetative parts — roots, stem, and leaves — each with a distinct job. ROOTS grow underground, anchor the plant, and absorb water and minerals from soil through root hair cells. Some roots store food (carrot = taproot storing starch). STEMS grow above ground and act as highways — xylem vessels carry water upward, phloem vessels carry food downward. The stem also holds leaves up toward sunlight. LEAVES are the food factories. They are flat and thin to catch maximum sunlight, and have tiny pores called stomata on their underside to let CO₂ in and O₂ out. Chlorophyll in leaf cells gives them their green colour and captures light energy.",
        example = "The mango tree: fibrous adventitious roots grip the soil firmly during storms. The thick trunk (stem) carries water from roots to every leaf — up to 40 litres a day in summer. The broad leaves trap sunlight to make sugar that feeds the whole tree and its fruit.",
        keyPoints = listOf("Roots anchor, absorb water and minerals", "Stems transport (xylem = water up; phloem = food down)", "Leaves make food using sunlight via photosynthesis", "Stomata on leaves regulate gas exchange"),
        source = "authored",
    ),
    "Flowers and Fruits — Reproduction" to Lesson(
        explanation = "Flowers are the reproductive organs of plants. Inside a flower: STAMEN (male part) produces pollen grains; PISTIL (female part) contains the ovary with eggs. POLLINATION is the transfer of pollen from stamen to pistil — done by bees, butterflies, wind, or water. After pollination, FERTILISATION occurs — pollen joins the egg cell to form a seed. The ovary then swells and develops into a FRUIT. The fruit protects the seed and helps in dispersal — animals eat fruits and scatter seeds, wind carries light seeds, water floats coconuts.",
        example = "Sunflower (Helianthus): hundreds of tiny flowers in one head attract bees. The bees carry pollen to other sunflowers. Each fertilised ovule becomes a sunflower seed — pressed to make edible sunflower oil. India is a major sunflower-growing country.",
        keyPoints = listOf("Stamen = male (pollen); Pistil = female (egg)", "Pollination transfers pollen to pistil", "Fertilisation → seed formation; ovary → fruit", "Fruits aid seed dispersal by animals, wind, water"),
        source = "authored",
    ),
    "Photosynthesis — How Plants Make Food" to Lesson(
        explanation = "Photosynthesis is the process by which green plants make their own food using sunlight. The simple equation: Carbon dioxide + Water → Glucose + Oxygen (in the presence of sunlight and chlorophyll). Plants absorb CO₂ through stomata (leaf pores) and water through roots. Chlorophyll in leaf cells captures sunlight. This energy converts CO₂ and water into glucose (sugar) — the plant's food. Oxygen is released as a by-product — this is the oxygen we breathe! Without photosynthesis, there would be no food and no oxygen on Earth.",
        example = "A single large tree photosynthesises enough to produce oxygen for about 4 people for a year. The forests of the Amazon and India's Western Ghats are called 'green lungs' because they produce vast amounts of oxygen through photosynthesis.",
        keyPoints = listOf("CO₂ + Water + Sunlight → Glucose + Oxygen", "Chlorophyll in leaves captures light energy", "Stomata = tiny pores for gas exchange", "Photosynthesis produces ALL food on Earth (directly or indirectly)"),
        source = "authored",
    ),
    "Major Habitats — Forest, Desert, Water, Arctic" to Lesson(
        explanation = "A HABITAT is the natural environment where an organism lives and gets everything it needs — food, water, shelter, and suitable temperature. Major habitats: FORESTS — dense trees, high rainfall, rich biodiversity (Western Ghats, Amazon). DESERTS — extreme heat by day, cold nights, very low rainfall (Thar Desert in Rajasthan). AQUATIC (Water) — freshwater (ponds, rivers) or saltwater (oceans). ARCTIC/POLAR — extreme cold, snow, ice. Each habitat has organisms uniquely adapted to its conditions. India is mega-diverse — it has forests, deserts, mountains, coasts, and wetlands all in one country.",
        example = "The Thar Desert (Rajasthan, India) — one of the most populated deserts in the world. Spiny-tailed lizards, desert foxes, and sand snakes survive the 50°C heat. Camels carry loads for 8 hours with minimal water — key to Rajasthani desert life.",
        keyPoints = listOf("Habitat = home providing food, water, shelter", "Forest, Desert, Aquatic, Polar are major habitats", "Each habitat's conditions shape the organisms living there", "India has nearly all major habitat types"),
        source = "authored",
    ),
    "Animal Adaptations for Survival" to Lesson(
        explanation = "An ADAPTATION is a feature (physical or behavioural) that helps an organism survive in its habitat. Physical adaptations: camel's hump (fat store), polar bear's thick white fur (insulation + camouflage), fish's streamlined body (water movement), frog's webbed feet (swimming). Behavioural adaptations: migration (seasonal movement to better climate), hibernation (winter sleep). CAMOUFLAGE is a special adaptation where an organism's colour/pattern matches its background — the leaf insect looks exactly like a green leaf; tigers' stripes blend with tall grass.",
        example = "The snow leopard of the Himalayas — thick spotted fur for warmth and camouflage in snow, large padded paws for walking on snow, long tail for balance on rocky slopes. Every feature is an adaptation to the high-altitude cold habitat.",
        keyPoints = listOf("Adaptations help organisms survive in their specific habitat", "Physical: body shape, colour, covering", "Camouflage = colour matching background", "Behavioural: migration, hibernation, nocturnal activity"),
        source = "authored",
    ),
    "Migration and Hibernation" to Lesson(
        explanation = "Some animals cannot adapt to extreme seasonal changes, so they have evolved two strategies. MIGRATION: seasonal movement from one place to another. Animals migrate to find food, warmth, or breeding grounds. Siberian cranes fly thousands of km from Russia to Bharatpur, Rajasthan every winter. Arctic terns travel from the Arctic to the Antarctic and back — the longest migration on Earth. HIBERNATION: a deep sleep state during winter when food is scarce. Bears, hedgehogs, and some bats hibernate — their body temperature drops, heart rate slows, and they live on stored fat. This conserves energy when food is not available.",
        example = "The Chilika Lake in Odisha and Keoladeo National Park (Bharatpur) in Rajasthan are famous wintering grounds for migratory birds from Central Asia, Europe, and Siberia — over 100 species visit India every winter.",
        keyPoints = listOf("Migration = seasonal movement to another region", "Birds migrate for food/warmth — Siberian cranes to India", "Hibernation = deep winter sleep conserving energy", "Both are behavioural adaptations to seasonal change"),
        source = "authored",
    ),
    "Nutrients — Carbohydrates, Proteins, Fats, Vitamins, Minerals" to Lesson(
        explanation = "Our body needs six types of nutrients: (1) CARBOHYDRATES — main energy source; in rice, wheat, potato, sugar. (2) PROTEINS — growth and repair; in dal, paneer, eggs, fish, milk. (3) FATS — energy store and warmth; in ghee, butter, nuts, oils. (4) VITAMINS — protect from diseases; Vitamin A (carrots, eyes), C (amla, immunity), D (sunlight, bones). (5) MINERALS — strengthen bones and blood; calcium (milk, bones), iron (spinach, blood), iodine (salt, thyroid). (6) WATER — about 60–70% of our body; needed for all chemical reactions.",
        example = "Amla (Indian gooseberry) has 20× more Vitamin C than an orange — used in chyawanprash. Spinach (palak) is rich in iron — Popeye was right! A steel glass of milk gives calcium for bones and Vitamin D. A simple Indian thali with dal, rice, sabzi, and dahi covers most nutrients.",
        keyPoints = listOf("Carbohydrates = energy (rice, wheat)", "Proteins = growth & repair (dal, eggs)", "Vitamins = disease protection (fruits, vegetables)", "Minerals = bones & blood (milk, spinach, iodised salt)"),
        source = "authored",
    ),
    "Balanced Diet and Malnutrition" to Lesson(
        explanation = "A BALANCED DIET provides all 6 nutrients in the right amounts and proportions. No single food is 'complete' — variety is essential. Using the MyPlate model: half the plate = fruits and vegetables; one-quarter = grains; one-quarter = proteins; plus dairy. MALNUTRITION occurs when diet is unbalanced: undernutrition (too little food/nutrients) causes stunting, anaemia, rickets; overnutrition (too much unhealthy food) causes obesity and diabetes. India's PM Poshan scheme (formerly Mid-Day Meal Scheme) provides free balanced meals to 120 million school children — improving both nutrition and school attendance.",
        example = "Night blindness — inability to see in dim light — is caused by Vitamin A deficiency. It is common in parts of India where diets lack green leafy vegetables, carrots, and milk. Simply adding spinach (saag) and carrots to the diet can prevent it.",
        keyPoints = listOf("Balanced diet = all nutrients in correct proportions", "No single food is complete — eat variety", "Undernutrition: too little food/nutrients", "Overnutrition: too much unhealthy food → obesity"),
        source = "authored",
    ),
    "Digestion — What Happens to Food" to Lesson(
        explanation = "Digestion is the process of breaking down large food molecules into small, absorbable nutrients. The journey: MOUTH — teeth chew food (mechanical) and saliva starts starch digestion (chemical). OESOPHAGUS — muscular tube pushes food to stomach. STOMACH — gastric acid and enzymes digest proteins; food becomes liquid paste. SMALL INTESTINE — bile (from liver) digests fats; enzymes digest carbs and proteins fully. Villi on the inner wall absorb nutrients into blood. LARGE INTESTINE — absorbs water; remaining waste forms faeces. RECTUM/ANUS — waste is expelled.",
        example = "When you eat a roti with dal: starch in roti starts breaking down from the mouth (salivary amylase). Proteins in dal are digested in the stomach. In the small intestine, glucose and amino acids are absorbed into blood and carried to every cell for energy and growth.",
        keyPoints = listOf("Digestion starts in the mouth (teeth + saliva)", "Stomach: acid breaks down proteins", "Small intestine: absorbs nutrients into blood via villi", "Large intestine: absorbs water; waste expelled"),
        source = "authored",
    ),
    "Properties of Water" to Lesson(
        explanation = "Water is essential for all life. Key properties: (1) No colour, no taste, no smell in pure form. (2) Freezes at 0°C, boils at 100°C — these define the Celsius temperature scale. (3) Exists in three states: solid (ice), liquid (water), gas (water vapour/steam). (4) Universal solvent — dissolves more substances than any other liquid. (5) High surface tension — lets insects walk on water. (6) Water expands when it freezes — ice floats on water (unusual! most solids sink in their liquid). India's GANGA-BRAHMAPUTRA river system and many traditional step-wells (baoris) show how central water management has been to Indian civilisation.",
        example = "The Stepwells of Gujarat (Rani ki Vav, Patan) — thousands of years old — are engineering marvels built to store water using its properties. The water in them stays cool (evaporation) and clean (natural filtration through stone) even in summer.",
        keyPoints = listOf("Pure water: colourless, tasteless, odourless", "Freezes at 0°C, boils at 100°C", "Three states: solid, liquid, gas", "Universal solvent — dissolves many substances"),
        source = "authored",
    ),
    "Water in Living Organisms" to Lesson(
        explanation = "Water is the most abundant substance in all living organisms. In humans: 60–70% of body mass is water — it is in blood (plasma), cells, tears, sweat, and digestive juices. Water transports nutrients in blood, regulates body temperature (sweating cools the body), lubricates joints, and enables all chemical reactions inside cells. In plants: water absorbed by roots is carried up through xylem to all cells. Plants lose water through leaves by transpiration — creating a pull that draws more water up. A large tree can release 100+ litres of water vapour into the air daily through transpiration.",
        example = "Dehydration (too little water) slows brain function — students studying for exams perform worse when mildly dehydrated. Doctors recommend 6–8 glasses of water daily. During Indian summers, drinking enough water prevents heat stroke (lू).",
        keyPoints = listOf("60–70% of human body is water", "Water = transports nutrients, regulates temperature, enables reactions", "Plants absorb water through roots, lose it through leaves (transpiration)", "Dehydration impairs body and brain function"),
        source = "authored",
    ),
    "Water Purification Methods" to Lesson(
        explanation = "Clean water is essential — contaminated water causes cholera, typhoid, and diarrhoea. Purification methods: (1) BOILING — kills all microorganisms; simplest home method. (2) FILTRATION — removes suspended particles (mud, sand) using cloth, sand, or membrane filters. (3) CHLORINATION — adding chlorine kills bacteria; used in municipal water supply. (4) UV PURIFICATION — UV light kills viruses and bacteria without chemicals. (5) DISTILLATION — evaporation + condensation removes dissolved salts; used for seawater. (6) REVERSE OSMOSIS (RO) — high pressure forces water through fine membrane removing salts, bacteria — common in Indian homes. Traditional methods: alum (फिटकरी) is added to muddy water — it causes mud to settle (sedimentation).",
        example = "The Jal Jeevan Mission (launched 2019) aims to provide clean tap water to every rural household in India by 2024 — benefitting over 190 million families who previously relied on unclean sources. Understanding water purification helps students value this resource.",
        keyPoints = listOf("Boiling kills microorganisms (simplest)", "Filtration removes suspended particles", "Chlorination used in municipal water supply", "RO / UV filters common in modern Indian homes"),
        source = "authored",
    ),
    "Composition of Air" to Lesson(
        explanation = "Air is a mixture of gases. Composition of clean, dry air: Nitrogen (N₂) ≈ 78%, Oxygen (O₂) ≈ 21%, Argon ≈ 0.9%, Carbon Dioxide (CO₂) ≈ 0.04%, and trace amounts of other gases. Plus water vapour (variable). Nitrogen does not support combustion or respiration but is vital for plant growth (fertilisers). Oxygen supports combustion and is essential for respiration in all aerobic organisms. CO₂ is used in photosynthesis but is also a greenhouse gas — its increase due to burning fossil fuels causes climate change. Air also contains dust, pollen, and microorganisms that affect health.",
        example = "Astronauts in the International Space Station (ISS) carry oxygen from Earth or electrolyse water to produce O₂ — proving that without air, life is impossible even in space. ISRO's Chandrayaan missions mapped gases near the Moon's surface, confirming there is no atmosphere.",
        keyPoints = listOf("Air = 78% N₂ + 21% O₂ + 0.04% CO₂ + traces", "Oxygen supports burning and breathing", "CO₂ used in photosynthesis; excess causes climate change", "Nitrogen = most abundant but non-reactive for most life"),
        source = "authored",
    ),
    "Air Pressure and Wind" to Lesson(
        explanation = "AIR PRESSURE is the weight of air pressing down on a surface. Measured in pascals (Pa) using a barometer. At sea level, standard pressure is about 101,325 Pa. Air moves from HIGH-PRESSURE regions to LOW-PRESSURE regions — this movement is called WIND. Unequal heating of Earth's surface creates pressure differences: hot areas have rising warm air (low pressure); cool areas have sinking cool air (high pressure). The greater the pressure difference, the stronger the wind. India's MONSOON is caused by differential heating: in summer, land heats up faster than sea → low pressure over land → moist sea winds blow inland → rainfall.",
        example = "The SW Monsoon brings 70–80% of India's annual rainfall between June–September. It enters Kerala first (around June 1) and advances northward. Farmers, dam managers, and the entire economy depend on these pressure-driven winds — India is truly 'a hostage to the monsoon'.",
        keyPoints = listOf("Air pressure = weight of air on a surface", "Wind = air moving from high pressure to low pressure", "Barometer measures air pressure", "Monsoon = pressure difference between land and sea driving moist winds"),
        source = "authored",
    ),
    "Air Pollution — Causes and Effects" to Lesson(
        explanation = "AIR POLLUTION is the presence of harmful substances in air in concentrations that harm living organisms. CAUSES: vehicle exhaust (CO, NO₂, PM2.5), factory emissions, burning crop stubble (parali), construction dust, fireworks. EFFECTS on health: asthma, bronchitis, lung cancer, eye irritation, heart disease. EFFECTS on environment: acid rain (SO₂ dissolves in rain water → sulfuric acid → harms crops and buildings), greenhouse effect (CO₂, methane trap heat → climate change), ozone hole (CFCs destroy ozone layer → more UV radiation). SOLUTIONS: plant trees, use electric vehicles, reduce stubble burning, use renewable energy.",
        example = "Delhi's air quality — AQI often crosses 400 (very hazardous) in November due to crop stubble burning in Punjab+Haryana, cold weather trapping pollutants, and vehicle exhaust. Schools close, hospitals fill up. India's Pradhan Mantri Ujjwala Yojana provides clean LPG cylinders to rural women, reducing indoor air pollution from wood fires.",
        keyPoints = listOf("Major sources: vehicles, factories, burning stubble, construction", "Health effects: respiratory diseases, heart disease", "Acid rain, greenhouse effect, ozone hole = environmental effects", "Solutions: trees, EVs, clean fuels, renewable energy"),
        source = "authored",
    ),
    "Sources of Light — Natural and Artificial" to Lesson(
        explanation = "LIGHT enables us to see — without it, we see nothing. LUMINOUS objects produce their own light: Natural luminous sources — the Sun (our nearest star), stars, lightning, fireflies. Artificial luminous sources — electric bulbs, LEDs, tube lights, candles, torches. NON-LUMINOUS objects do not make their own light but can REFLECT light — the Moon, a mirror, or this page. The Sun provides about 1000 watts of light energy per square metre on Earth's surface — solar panels convert this into electricity. India's ambitious solar energy program (targeting 500 GW by 2030) harnesses this natural light source.",
        example = "The bioluminescence of fireflies (jugnu) in Indian villages — a chemical reaction (luciferin + oxygen) produces light without heat. Scientists are studying this 'cold light' to develop more efficient lighting. In deep oceans, anglerfish and lanternfish use bioluminescence to attract prey in total darkness.",
        keyPoints = listOf("Luminous = produces own light (Sun, bulb, candle, firefly)", "Non-luminous = reflects light (Moon, mirror)", "Natural vs Artificial light sources", "Solar energy harnesses sunlight — India targeting 500 GW solar"),
        source = "authored",
    ),
    "How Shadows Form" to Lesson(
        explanation = "A SHADOW forms when an OPAQUE object blocks light from passing through. Light travels in straight lines — when an opaque object is placed in the path of light, it blocks some rays, creating a dark region (shadow) behind it. Shadow characteristics: shadow forms on the side OPPOSITE to the light source. Shadow SIZE changes with the angle of light and distance: light source close → larger shadow; light source far → smaller shadow. Early morning/late evening → long shadows (sun near horizon); noon → shortest shadow (sun directly overhead). This is why farmers and sailors used shadow lengths to tell the time before clocks existed.",
        example = "A sundial (सूर्य घड़ी) uses shadows to tell time — as the Earth rotates, the Sun's angle changes, making the shadow rotate. Ancient Indian astronomers built giant sundials at Jantar Mantar observatories in Jaipur, Delhi, Ujjain, Varanasi, and Mathura — still accurate today.",
        keyPoints = listOf("Shadow forms when opaque object blocks light", "Light travels in straight lines", "Shadow opposite to light source", "Sun near horizon → long shadow; sun overhead (noon) → shortest shadow"),
        source = "authored",
    ),
    "Reflection and Mirrors" to Lesson(
        explanation = "REFLECTION is the bouncing of light off a surface. The law of reflection: angle of incidence = angle of reflection. SMOOTH, SHINY surfaces (mirrors) reflect light regularly → clear image. ROUGH surfaces reflect light in all directions (diffuse reflection) — that's why we can see non-shiny objects. Types of mirrors: PLANE MIRROR — flat; image same size, virtual, erect, laterally inverted (left-right swapped). CONCAVE MIRROR — curved inward; converges light; used in torches, solar cookers, doctor's head mirror. CONVEX MIRROR — curved outward; diverges light; wider field of view; used in rear-view mirrors on vehicles.",
        example = "The rear-view mirror of a car is convex — it shows a wider view of traffic behind, helping prevent accidents. Solar cookers used in Indian villages use concave mirrors — they focus sunlight onto a pot, reaching temperatures of 200°C without any fuel. ISRO's satellite dishes also use concave reflectors.",
        keyPoints = listOf("Reflection = bouncing of light; angle in = angle out", "Smooth surfaces → regular reflection (mirror); rough → diffuse", "Concave = converges light (torch, solar cooker)", "Convex = diverges, wider view (rear-view mirrors)"),
        source = "authored",
    ),
    "How Sound is Produced and Travels" to Lesson(
        explanation = "SOUND is produced by VIBRATION of objects. When an object vibrates, it creates compressions and rarefactions (pressure waves) in the surrounding medium — these waves carry energy to our ears. Sound needs a MEDIUM (solid, liquid, or gas) to travel — it CANNOT travel through vacuum. Speed of sound: in air ≈ 343 m/s (at 20°C); in water ≈ 1480 m/s; in iron ≈ 5100 m/s — sound travels faster in denser/more elastic materials. Sound travels faster in solids than in gases. ECHO occurs when sound reflects off a distant surface and returns to the listener.",
        example = "Traditional Indian musicians know acoustics intuitively — a sitar's hollow gourd amplifies vibrations. The tabla player's hand position changes the pitch by changing vibration pattern. Physicians use a stethoscope — sound from your heart travels through a solid/liquid medium to the doctor's ears much more clearly than through air alone.",
        keyPoints = listOf("Sound produced by vibration", "Needs medium to travel (cannot travel in vacuum)", "Travels faster in solids > liquids > gases", "Echo = reflection of sound from a surface"),
        source = "authored",
    ),
    "Pitch and Volume" to Lesson(
        explanation = "PITCH is how high or low a sound is. Pitch depends on FREQUENCY (vibrations per second, measured in Hertz, Hz). High frequency → high pitch (flute, child's voice); low frequency → low pitch (bass drum, thunder). VOLUME (LOUDNESS) depends on AMPLITUDE (height of sound wave). Large amplitude → loud sound; small amplitude → soft sound. Volume is measured in DECIBELS (dB). Normal conversation ≈ 60 dB; loud music ≈ 100 dB; jet engine ≈ 140 dB. Indian classical music uses 22 shrutiS (micro-tonal pitch divisions) — far more than Western music's 12 semitones, showing sophisticated understanding of pitch.",
        example = "A veena and a dhol playing the same note (same pitch) sound different — this difference is called TIMBRE or tone quality, caused by different overtones. A young child's voice is higher pitch than an adult man's because children's vocal cords are shorter and vibrate faster.",
        keyPoints = listOf("Pitch = highness/lowness of sound (depends on frequency)", "High frequency → high pitch", "Volume/Loudness depends on amplitude", "Measured in decibels (dB); loud sounds cause hearing damage"),
        source = "authored",
    ),
    "Noise Pollution" to Lesson(
        explanation = "NOISE POLLUTION is unwanted, excessive sound that harms health and well-being. Sources: traffic (horns, engines), industrial machinery, construction, aircraft, loudspeakers, fireworks. Health effects: sounds above 85 dB cause hearing damage over time; above 120 dB causes immediate pain; chronic noise causes stress, sleep disturbance, high blood pressure, and concentration loss. Environmental effects: harms animals — whales and dolphins lose navigational ability due to ocean noise pollution. SOLUTIONS: use electric vehicles (quieter), plant green belts (trees absorb sound), noise barriers on highways, regulate loud speakers, use earplugs near machinery.",
        example = "Diwali firecrackers can reach 140–160 dB (louder than a jet engine!). India's Supreme Court has set rules limiting firecracker sound levels. Many Indian cities have adopted 'green Diwali' campaigns — eco-friendly sound-reduced crackers or lighting diyas only.",
        keyPoints = listOf("Noise pollution = harmful unwanted sound (>85 dB)", "Sources: traffic, industry, construction, loudspeakers", "Health effects: hearing loss, stress, sleep disturbance", "Solutions: green belts, EVs, noise regulations"),
        source = "authored",
    ),
    "Types of Soil — Sandy, Clayey, Loamy" to Lesson(
        explanation = "SOIL is a mixture of rock particles, organic matter (humus), water, air, and living organisms. THREE MAIN TYPES: (1) SANDY SOIL — large particles, rough texture, drains quickly, poor water retention, low fertility. Good for cacti, not most crops. Found in Rajasthan's Thar Desert. (2) CLAYEY SOIL — very fine particles, sticky when wet, hard when dry, poor drainage, holds water and nutrients well. Used for pottery, bricks. Found in river deltas. (3) LOAMY SOIL — mixture of sand, silt, and clay in balanced proportions, moderate drainage, retains moisture, rich in nutrients — BEST for growing most crops. Most productive farmland has loamy soil.",
        example = "The Indo-Gangetic Plain (from Punjab to West Bengal) has rich alluvial loamy soil — deposited by Himalayan rivers over millions of years. This is why India's 'wheat bowl' (Punjab, Haryana) and 'rice bowl' (Bengal, Andhra Pradesh) are in this region. The Black Cotton Soil (regur) of Maharashtra retains moisture and is excellent for growing cotton.",
        keyPoints = listOf("Sandy = large particles, fast drainage, low fertility", "Clayey = fine particles, sticky, slow drainage, used in pots/bricks", "Loamy = balanced mix, best for farming", "Humus = decayed organic matter that improves soil fertility"),
        source = "authored",
    ),
    "Soil and Plant Growth" to Lesson(
        explanation = "Plants need soil for three things: (1) ANCHORAGE — roots grip soil to hold plants upright. (2) WATER AND MINERALS — soil holds water and dissolved mineral salts absorbed by root hairs. (3) AIR — air spaces in soil allow root respiration. What makes soil fertile? HUMUS — decayed plant/animal matter that releases nutrients and improves soil texture. EARTHWORMS — dig tunnels that aerate soil, mix humus, and improve drainage; Charles Darwin called them 'nature's ploughmen'. MICROORGANISMS — bacteria and fungi decompose dead matter, releasing nutrients into soil. Farmers add COMPOST (organic waste), MANURE (animal dung), or FERTILISERS to improve fertility.",
        example = "Jadav Payeng (India's 'Forest Man') planted trees on a barren sandbar in the Brahmaputra river for 30+ years. Initially the sandy soil was infertile — but as trees grew, leaves fell, earthworms arrived, and gradually humus built up, transforming it into the thriving 550-hectare Molai Forest.",
        keyPoints = listOf("Soil provides: anchorage, water+minerals, air to roots", "Humus improves fertility and water retention", "Earthworms aerate and fertilise soil", "Compost, manure, fertilisers improve soil for farming"),
        source = "authored",
    ),
    "Soil Erosion and Conservation" to Lesson(
        explanation = "SOIL EROSION is the removal of the top, fertile layer of soil by wind, rain, or flowing water. Causes: deforestation (no roots to hold soil), overgrazing (animals eat all vegetation), farming on steep slopes, heavy rainfall. Effects: loss of fertile farmland, river silting (floods), desertification, reduced crop yields. CONSERVATION methods: (1) Afforestation — planting trees to hold soil. (2) Contour farming — plowing along slope contours to slow water flow. (3) Terrace farming — building steps on hillsides (used in Himachal Pradesh, Nagaland). (4) Checking overgrazing — rotational grazing. (5) Grassing slopes with grass or bamboo.",
        example = "The Uttarakhand floods and Chamoli disaster were worsened by deforestation that left hillsides bare — rain ran off rapidly, causing landslides and erosion. The Chipko Movement (1973) arose in Uttarakhand when villagers hugged trees to prevent logging — directly addressing soil conservation. Terrace farming visible in the Himalayan foothills prevents runoff on steep slopes.",
        keyPoints = listOf("Soil erosion = removal of topsoil by wind/water", "Causes: deforestation, overgrazing, heavy rain on bare slopes", "Terrace farming, afforestation, contour plowing conserve soil", "Chipko Movement — Indian example of grassroots soil/forest conservation"),
        source = "authored",
    ),
    "Properties of Materials — Hard, Soft, Transparent, Opaque" to Lesson(
        explanation = "Materials have properties that determine their uses. HARDNESS: hard materials resist scratching (diamond is hardest, used in drills; iron, stone); soft materials are easily scratched (clay, chalk). TEXTURE: smooth (glass, marble) or rough (sandpaper, tree bark). FLEXIBILITY: flexible materials bend without breaking (rubber, plastic sheets); rigid materials do not bend (glass, iron). TRANSPARENCY: transparent (light passes fully — clear glass, clean water); translucent (light passes partially — frosted glass, tracing paper); opaque (no light passes — wood, metal, stone). Understanding material properties helps engineers choose the right material for each application.",
        example = "A ship's hull uses steel (hard, opaque, strong) to resist water pressure. A greenhouse uses glass (transparent) to let sunlight in. An X-ray machine's table uses carbon fibre (hard but X-ray transparent). Traditional Indian pots are terracotta clay (opaque, porous, keeps water cool) — showing ancient understanding of material properties.",
        keyPoints = listOf("Hard vs Soft, Smooth vs Rough, Flexible vs Rigid", "Transparent: all light passes; Translucent: partial; Opaque: none", "Material properties determine their uses in construction, tools, containers", "Choosing right material for right job = engineering"),
        source = "authored",
    ),
    "Mixtures and Solutions" to Lesson(
        explanation = "A MIXTURE is two or more substances combined without chemical change — each keeps its own properties. HOMOGENEOUS mixture (SOLUTION): components mixed uniformly; cannot see separate parts. Salt in water → salt water solution. HETEROGENEOUS mixture: components not uniformly mixed; can see separate parts. Sand in water = suspension (settles). Smoke = colloid. SOLUTE = substance dissolved (salt). SOLVENT = substance doing dissolving (water). SOLUBILITY = how much solute dissolves in a solvent. Temperature affects solubility — hot water dissolves more sugar. Separation methods: filtration (insoluble solids), evaporation (dissolved solids from solution).",
        example = "Sea water is a solution of salts in water. Traditional Indian salt production at Rann of Kutch: sea water is allowed to evaporate in large pans — as water evaporates, salt crystals are left behind. India is the world's 3rd largest salt producer. Lassi = a heterogeneous mixture of dahi, water, sugar/salt, and spices.",
        keyPoints = listOf("Mixture = substances combined without chemical change", "Solution = homogeneous mixture (salt water)", "Suspension = heterogeneous, particles settle (sand in water)", "Separation: filtration for insoluble, evaporation for dissolved salts"),
        source = "authored",
    ),
    "Changes in Materials — Physical and Chemical" to Lesson(
        explanation = "PHYSICAL CHANGES: only form, size, or state changes — NO new substance forms. Reversible in most cases. Examples: melting (ice → water), boiling (water → steam), cutting paper, dissolving sugar in water. CHEMICAL CHANGES: new substances with different properties are formed. Usually irreversible. Examples: burning (paper → ash + CO₂), rusting (iron + oxygen → iron oxide/rust), cooking (raw egg → cooked egg), curd formation (milk + bacteria → curd/lactic acid). SIGNS of chemical change: change in colour, evolution of gas, heat produced/absorbed, formation of precipitate, change in smell. Everyday chemical changes in India: making chai (milk + tea + heat), fermentation (idli/dosa batter → CO₂ gas), making lime pickle.",
        example = "Making dahi (curd) from milk: bacteria (Lactobacillus) in the starter culture convert lactose (milk sugar) to lactic acid — a chemical change. The milk proteins coagulate forming solid curd with a completely different taste, texture, and nutritional profile. This process — fermentation — is a chemical change that cannot be reversed.",
        keyPoints = listOf("Physical change: no new substance, often reversible (melting, cutting)", "Chemical change: new substance formed, usually irreversible (burning, rusting)", "Signs of chemical change: colour change, gas, heat, precipitate", "Everyday Indian examples: making chai, curd, idli fermentation"),
        source = "authored",
    ),
    "Skeletal and Muscular System" to Lesson(
        explanation = "The SKELETAL SYSTEM: 206 bones in the adult human body. Functions: (1) Gives shape and support. (2) Protects organs — skull protects brain, ribs protect heart/lungs. (3) Enables movement (with muscles). (4) Produces blood cells (in bone marrow). (5) Stores calcium. Bones are connected at JOINTS: ball-and-socket joint (shoulder, hip — 360° movement); hinge joint (elbow, knee — like a door hinge); fixed joint (skull bones — no movement). CARTILAGE cushions joints. MUSCULAR SYSTEM: over 600 muscles. Muscles work in pairs (antagonistic) — bicep contracts to bend arm, tricep contracts to straighten it. Tendons attach muscles to bones; ligaments connect bone to bone.",
        example = "Olympic gymnasts from India (like Dipa Karmakar) need extraordinary muscle strength and skeletal flexibility. The femur (thigh bone) can bear 4× your body weight — yet in osteoporosis (calcium deficiency), bones become brittle and fracture easily. Drinking milk and getting sunlight (for Vitamin D to absorb calcium) is essential for strong bones.",
        keyPoints = listOf("206 bones — shape, support, protection, blood cell production", "Joints: ball-and-socket, hinge, fixed", "Muscles work in antagonistic pairs (bicep-tricep)", "Tendons attach muscle to bone; ligaments connect bone to bone"),
        source = "authored",
    ),
    "Digestive and Respiratory System" to Lesson(
        explanation = "DIGESTIVE SYSTEM: mouth → oesophagus → stomach → small intestine → large intestine → rectum → anus. Each organ has a specific role (see earlier lesson on Digestion). Key glands: salivary glands, liver (bile), pancreas (enzymes). RESPIRATORY SYSTEM: nose → trachea (windpipe) → bronchi → lungs → alveoli. Breathing is controlled by the DIAPHRAGM (dome-shaped muscle below lungs) and ribcage muscles. Inhalation: diaphragm contracts, chest expands, air flows in. Exhalation: diaphragm relaxes, chest compresses, air flows out. Gas exchange at ALVEOLI: O₂ diffuses from air into blood; CO₂ diffuses from blood into air. Both systems work 24/7 without conscious effort.",
        example = "A yoga practitioner doing pranayama (breathing exercises) controls the diaphragm consciously. Swami Vivekananda's teachings on yoga mentioned the breath as the link between body and mind. Kapalbhati and anulom-vilom pranayama improve lung capacity — backed by modern respiratory research.",
        keyPoints = listOf("Digestion: mouth → stomach → small intestine (absorption) → large intestine (water) → anus", "Respiration: nose → trachea → bronchi → alveoli (gas exchange)", "Diaphragm controls breathing", "Alveoli: O₂ in, CO₂ out via diffusion"),
        source = "authored",
    ),
    "Nervous System and Senses" to Lesson(
        explanation = "The NERVOUS SYSTEM is the body's communication and control network. Three parts: (1) BRAIN — control centre; processes information, controls thinking, emotions, memory, movement. The cerebrum (largest part) handles thought; cerebellum controls balance; brainstem controls heartbeat and breathing. (2) SPINAL CORD — long bundle of nerves inside the backbone; connects brain to rest of body; controls reflex actions. (3) NERVES — carry electrical signals to and from the brain. FIVE SENSE ORGANS: Eyes (sight), Ears (hearing), Nose (smell), Tongue (taste), Skin (touch, temperature, pain). REFLEX ACTIONS are automatic fast responses (pulling hand from fire, blinking) controlled by the spinal cord without waiting for the brain — protective speed responses.",
        example = "APJ Abdul Kalam described how the nervous system inspired him: 'The brain is the most magnificent creation in the universe.' Indian neuroscientist Venki Ramakrishnan (Nobel Prize 2009) studied molecular mechanisms of brain cell signalling. Simple activity: close your eyes and touch objects — your sense of touch (skin receptors → nerves → brain) identifies texture, temperature, and shape.",
        keyPoints = listOf("Brain: control centre (cerebrum, cerebellum, brainstem)", "Spinal cord: relays signals, controls reflexes", "Five sense organs: eyes, ears, nose, tongue, skin", "Reflex action: automatic response via spinal cord (protective, fast)"),
        source = "authored",
    ),
    // ── End of Class 3 Science authored lessons ───────────────────
    // ── Class 3 SST authored lessons ─────────────────────────────
    "Nuclear and Joint Families" to Lesson(
        explanation = "Indian families come in two main types. A NUCLEAR FAMILY (एकल परिवार) consists of parents and their children only — common in cities where jobs take people away from their hometowns. A JOINT FAMILY (संयुक्त परिवार) includes grandparents, parents, children, uncles, aunts, and cousins all living together — traditional and still common in rural India. Joint families offer emotional support, shared childcare (grandparents look after grandchildren), shared household expenses, and wisdom of elders. Nuclear families offer more privacy and independence. Both have their strengths. India's cultural ideal — 'Vasudhaiva Kutumbakam' (the world is one family) — reflects the deep value placed on family bonds.",
        example = "Amitabh Bachchan's family — the Bachchans — is a famous joint family where generations have lived together in Pratiksha bungalow, Mumbai. In rural Punjab, joint families farm together — pooling labour and resources. Today many urban families are nuclear but maintain strong ties with the extended family through WhatsApp groups and festival gatherings!",
        keyPoints = listOf("Nuclear family: parents + children only", "Joint family: multiple generations under one roof", "Joint family advantages: support, shared costs, elder wisdom", "Both types are valid and common in India"),
        source = "authored",
    ),
    "Roles and Responsibilities of Family Members" to Lesson(
        explanation = "Every family member has roles (what they do) and responsibilities (what they should do). GRANDPARENTS: share experience, tell stories, guide with wisdom, look after grandchildren. PARENTS: earn money, manage the home, provide education, give love and discipline. OLDER SIBLINGS: help younger ones with studies, share chores. CHILDREN: study, help at home, respect elders, care for younger siblings. These roles are not fixed — in modern India, both parents work, fathers cook, children help with shopping. What matters is that everyone contributes according to their ability. The Gita's concept of 'Dharma' — doing your duty — applies to family roles too.",
        example = "Kalpana Chawla's family: her father Banarasi Lal Chawla worked hard, her mother Sanjyothi Chawla managed the home, and Kalpana — inspired by her family's support — became India's first woman in space. Family support enabled her extraordinary achievement.",
        keyPoints = listOf("Grandparents: wisdom, storytelling, childcare", "Parents: earning, managing home, education", "Children: studying, helping, respecting elders", "Roles can be shared — everyone contributes"),
        source = "authored",
    ),
    "Family Rules and Values" to Lesson(
        explanation = "Every family has RULES (specific behaviours expected — do homework before TV, no phones at dinner, bedtime at 9 PM) and VALUES (deep beliefs that guide behaviour — honesty, respect, kindness, responsibility). Rules change; values endure. Core Indian family values: Ahimsa (non-violence), Satya (truth), Seva (service), Shraddha (respect for elders), Karuna (compassion). These are passed from generation to generation. Family rituals — morning prayers, eating together, celebrating festivals — reinforce values. The saying 'Charity begins at home' means the values we learn at home shape how we treat the wider world.",
        example = "Gandhi's family instilled values of truth and simplicity in him from childhood — his mother Putlibai's fasting and devotion influenced his philosophy. Gandhi then applied these family values to transform a nation. Values learned at home truly change the world.",
        keyPoints = listOf("Rules: specific behaviours (bedtime, homework before TV)", "Values: deep beliefs (honesty, respect, kindness) — endure across generations", "Rituals reinforce values — eating together, festivals, prayers", "Family values shape how we treat the wider world"),
        source = "authored",
    ),
    "How Families Change Over Time" to Lesson(
        explanation = "Families are not static — they change through births, deaths, marriages, and migration. A new baby adds a member; a child growing up and marrying creates a new family branch; grandparents passing away changes the family. Historically, Indian families were large joint families farming together. Industrialisation and urbanisation pulled people to cities — breaking up joint families into nuclear ones. Today, technology reconnects scattered families — video calls let grandparents in villages watch grandchildren grow up in cities. In 100 years, the typical Indian family has transformed completely — yet the love and bonds remain.",
        example = "Consider a family tree over 4 generations: Great-grandparents (farmers in a village, 10 children) → Grandparents (some stayed in village, some moved to cities) → Parents (nuclear family in Mumbai, 2 children) → Children (you, connected to all of them via WhatsApp!). Each generation adapted to the world they lived in.",
        keyPoints = listOf("Births, deaths, marriages, migration all change families", "Historical shift: large joint → small nuclear (urbanisation)", "Technology reconnects scattered family members", "Love and bonds persist despite structural changes"),
        source = "authored",
    ),
    "Making a Family Tree" to Lesson(
        explanation = "A FAMILY TREE is a diagram showing family relationships across generations. It looks like an upside-down tree: roots at the top (oldest ancestors), branches spreading downward (younger generations). HOW TO MAKE ONE: Start with yourself at the bottom. Add your parents one level up. Add your grandparents above them. Add siblings beside yourself. Add aunts, uncles, and cousins on side branches. Use circles for females, squares for males (traditional notation) or just names in boxes. In India, family trees help trace lineage (वंशावली — vanshavali) — important in many communities for marriage matching and inheritance. In Sanskrit, 'Gotra' traces lineage through a common ancestor.",
        example = "Genealogy has become a hobby — websites like Ancestry.com help people trace their family trees back centuries. Indian families keep 'kul devata' (family deity) records and purohits (priests) often maintain handwritten family trees (vanshavali) going back 10–15 generations, especially in Rajasthan and Maharashtra.",
        keyPoints = listOf("Family tree = diagram of family relationships across generations", "Oldest generation at top; youngest at bottom", "Circles = females, squares = males (traditional notation)", "Indian tradition: vanshavali traces lineage; gotra = ancestral lineage"),
        source = "authored",
    ),
    "Who Are Our Neighbours?" to Lesson(
        explanation = "NEIGHBOURS are people who live near us — in the same building, on the same street, or in the same colony or village. Together, neighbours form a COMMUNITY — people sharing a common space and often common resources (park, water supply, roads). Good neighbours create a safe, supportive environment. In Indian culture, 'Atithi Devo Bhava' (the guest is god) reflects a tradition of warmth toward others — neighbours are treated like extended family. In villages, the entire village is the neighbourhood — everyone knows everyone. In cities, people may not know neighbours even in the same building — this social isolation is a modern challenge.",
        example = "During the 2015 Chennai floods and 2013 Uttarakhand floods, neighbours helped each other — sharing food, boats, and shelter before any government relief arrived. Community bonds saved lives. This shows why knowing and caring for your neighbours matters.",
        keyPoints = listOf("Neighbours = people living near us in the same area", "Community = neighbours sharing common space and resources", "Good neighbours create safe, supportive environments", "Indian culture values warmth toward neighbours — 'Atithi Devo Bhava'"),
        source = "authored",
    ),
    "Public Places in the Neighbourhood" to Lesson(
        explanation = "PUBLIC PLACES are spaces open to everyone — belonging to the community, not any individual. Types: GREEN SPACES — parks, gardens, playgrounds (mental and physical health). COMMERCIAL — markets, shops, bazaars (economic activity). CIVIC — post office, bank, municipal office. RELIGIOUS — temple, masjid, church, gurudwara (spiritual and community life). TRANSPORT — bus stops, railway stations, auto stands. EDUCATIONAL — school, library. Rules for public places: keep them clean, do not damage them, share them respectfully. The Swachh Bharat Abhiyan (Clean India Mission) focuses on keeping public places — especially roads, parks, and railway stations — clean.",
        example = "India's railway stations are some of the busiest public places on Earth — Mumbai's CST (Chhatrapati Shivaji Maharaj Terminus) handles 3 million passengers daily. It is also a UNESCO World Heritage Site — a beautiful Victorian Gothic building. Keeping it clean and functional is everyone's responsibility.",
        keyPoints = listOf("Public places = open to everyone, belong to the community", "Types: parks, markets, post offices, places of worship, transport hubs", "Rules: keep clean, share respectfully, do not damage", "Swachh Bharat Abhiyan promotes clean public spaces"),
        source = "authored",
    ),
    "Public Services — Hospital, Post Office, Police, Bank" to Lesson(
        explanation = "Public services are provided by the government or regulated bodies for the benefit of all citizens. KEY SERVICES: HOSPITAL — medical care (Primary Health Centres in villages, district hospitals, AIIMS for specialised care). POST OFFICE (Dak Ghar) — delivers letters, parcels, money orders; India Post has 1.5 lakh+ offices — world's largest postal network. POLICE — maintains law and order, investigates crimes, helps in emergencies (Dial 100). BANK — saves money, provides loans, enables transactions (Jan Dhan Yojana opened 500 million bank accounts for poor Indians). FIRE STATION — extinguishes fires (Dial 101). These services are funded by taxes citizens pay.",
        example = "Post offices in India do much more than deliver letters — they run savings accounts (Post Office Savings Bank), sell insurance (Postal Life Insurance), and in remote areas are the only financial institution. A grandmother in a Himalayan village can receive her pension through the nearest post office — India's lifeline for the unbanked.",
        keyPoints = listOf("Hospital: healthcare (PHC in villages → AIIMS for specialised)", "Post Office: letters, parcels, savings — 1.5 lakh offices (world's largest)", "Police: law and order — Dial 100", "Bank: savings, loans — Jan Dhan Yojana for financial inclusion"),
        source = "authored",
    ),
    "Being a Good Neighbour and Citizen" to Lesson(
        explanation = "CITIZENSHIP is both RIGHTS (what the government gives you — education, healthcare, vote, equality) and DUTIES (what you owe the country — obey laws, pay taxes, vote, keep public places clean, respect others). Being a good NEIGHBOUR means: greet and know your neighbours, help in emergencies, keep common areas clean, reduce noise at night, be respectful of differences. Being a good CITIZEN means: follow traffic rules, not litter, report wrongdoing, participate in elections when grown, conserve water and electricity. India's constitution Article 51A lists 11 Fundamental Duties — including protecting the environment, respecting the national anthem, and promoting harmony.",
        example = "Dr. Bindeshwar Pathak — founder of Sulabh International — saw dirty public toilets as a citizenship problem and built affordable toilet systems across India, transforming public health. One person's good citizenship changed millions of lives. Every small act — not littering, saving water, helping an elderly person cross the road — adds up.",
        keyPoints = listOf("Citizenship = rights + duties (both matter)", "Good neighbour: help, greet, keep common areas clean, reduce noise", "Good citizen: follow laws, vote, conserve resources, protect environment", "Article 51A: 11 Fundamental Duties in India's Constitution"),
        source = "authored",
    ),
    "Life in a Village" to Lesson(
        explanation = "India is primarily a rural country — about 65% of Indians live in villages. A typical Indian village has: PANCHAYAT — elected local government managing roads, water, schools. FARMLAND — the main livelihood; fields of wheat, rice, vegetables. WELLS, PONDS, or RIVERS — traditional water sources. MANDIR or MASJID — centre of community life. HATBAZAR — weekly market. Life in a village is closely connected to nature and seasons — farmers follow the agricultural calendar. Villages have lower costs of living but fewer amenities. Under PM Modi's Rurban Mission and Smart Villages initiative, many villages now have broadband internet, solar power, and paved roads.",
        example = "Hiware Bazar (Maharashtra) — a village transformed by collective action. In the 1990s it was drought-hit and poor. Under sarpanch Popatrao Pawar, villagers planted trees, built check dams, banned liquor, and promoted education. Today it has zero poverty, 100% literacy, and is called a 'model village'. One village shows what's possible.",
        keyPoints = listOf("~65% of Indians live in villages", "Panchayat = local self-government of the village", "Village economy mainly based on farming and agriculture", "Rurban Mission modernising villages with broadband, solar, roads"),
        source = "authored",
    ),
    "Life in a City" to Lesson(
        explanation = "Cities are large, densely populated settlements with diverse economic activities. CHARACTERISTICS of Indian cities: high-rise buildings, industries and offices, universities and hospitals, airports and metros, shopping malls and cinemas. India has 5 mega-cities (10 million+ population): Mumbai, Delhi, Kolkata, Chennai, Bengaluru. Cities offer OPPORTUNITIES: jobs in IT, manufacturing, services, education, healthcare. CHALLENGES: congestion, air pollution, slums (30% of Mumbai's population lives in slums), water scarcity, high cost of living. Smart Cities Mission (100 cities selected) is modernising urban infrastructure with technology.",
        example = "Bengaluru (Bangalore) — India's Silicon Valley. Once a quiet garden city, it transformed into a global IT hub with 10,000+ IT companies, employing 2 million tech workers. The Infosys campus and ISRO headquarters are here. Yet Bengaluru also struggles with traffic jams, flooding, and water crisis — showing both the promise and problems of rapid urban growth.",
        keyPoints = listOf("Cities: high density, diverse jobs, advanced infrastructure", "India's mega-cities: Mumbai, Delhi, Kolkata, Chennai, Bengaluru", "Opportunities: jobs, education, healthcare", "Challenges: pollution, congestion, slums — Smart Cities Mission addressing these"),
        source = "authored",
    ),
    "Comparing Village and City — Similarities and Differences" to Lesson(
        explanation = "SIMILARITIES: Both have families, communities, schools, markets, places of worship, and governance. Both have problems to solve and opportunities to seize. DIFFERENCES: POPULATION — villages are sparse; cities are dense. ECONOMY — villages: farming; cities: industry and services. AMENITIES — cities have more hospitals, colleges, airports. ENVIRONMENT — villages have cleaner air and more greenery. PACE OF LIFE — villages are slower; cities faster. COST OF LIVING — villages cheaper. SOCIAL BONDS — villages know everyone; cities can be anonymous. Neither is 'better' — each has advantages. India's development goal: bring city-level amenities to villages (broadband, healthcare, roads) while maintaining village's clean environment and community bonds.",
        example = "Arjun lives in a Delhi apartment — 5-minute walk to a supermarket, 10-minute metro to school, sees a specialist doctor same day. His cousin Priya in a Rajasthan village — wakes to birdsong, helps milk the cow, walks 2 km to school, but the air is clean, the community is warm, and food costs a fraction. Both are valid, rich lives.",
        keyPoints = listOf("Similar: families, schools, markets, governance, community", "Village: sparse, farming, clean air, cheaper, close-knit", "City: dense, diverse jobs, advanced amenities, higher cost", "Goal: bring amenities to villages without losing their strengths"),
        source = "authored",
    ),
    "Basic Amenities — Water, Electricity, Roads" to Lesson(
        explanation = "AMENITIES are basic facilities needed for comfortable, healthy living. WATER: drinking water is a fundamental right. India's Jal Jeevan Mission aims to provide piped tap water to every rural home — historically many villages depended on wells and ponds (risk of contamination). ELECTRICITY: powers homes, schools, hospitals, and irrigation pumps. Saubhagya Scheme (2017) achieved near-universal household electrification. ROADS: Pradhan Mantri Gram Sadak Yojana (PMGSY) has built all-weather roads to 97%+ of villages — connecting farmers to markets, students to schools, patients to hospitals. These three — water, electricity, roads — are the foundation of development.",
        example = "Before PMGSY, Sona Devi in a Jharkhand village spent 4 hours daily fetching water from a river. A road was built, then a water tanker could reach the village, then a pipeline was laid. She now uses those 4 hours to run a small dairy business. Infrastructure = opportunity.",
        keyPoints = listOf("Water: Jal Jeevan Mission — piped tap water to every rural home", "Electricity: Saubhagya Scheme — near-universal household electrification", "Roads: PMGSY — all-weather roads to 97%+ villages", "These three amenities are the foundation of development"),
        source = "authored",
    ),
    "Why People Migrate — Village to City" to Lesson(
        explanation = "MIGRATION is the movement of people from one place to another. RURAL-URBAN MIGRATION (village to city) is driven by PUSH FACTORS (reasons to leave the village): drought, crop failure, lack of jobs, poor schools and hospitals, caste discrimination. And PULL FACTORS (attractions of the city): better-paying jobs, schools and colleges, hospitals, excitement. India has the world's largest internal migration — an estimated 450 million internal migrants. Seasonal migration is common — farmers migrate to construction sites in winter (off-season) and return for sowing. Migration has BENEFITS (remittances to villages, economic growth) and CHALLENGES (urban slums, loss of village labour, cultural dislocation).",
        example = "Every year, thousands of workers from Bihar and UP migrate to cities like Delhi, Mumbai, and Surat to work in construction, factories, and households. They send money home (remittances) — critical income for rural families. COVID-19 reverse migration (2020) showed how precarious city life can be — millions walked hundreds of kilometres home when cities shut down.",
        keyPoints = listOf("Migration = movement from one place to another", "Push factors: drought, lack of jobs, poor services in villages", "Pull factors: city jobs, education, healthcare", "India: 450 million internal migrants — largest in the world"),
        source = "authored",
    ),
    "What is a Map — Symbols and Legend" to Lesson(
        explanation = "A MAP is a scaled, symbolic, top-view representation of an area. Key features: SYMBOLS — simple shapes/icons representing real features (blue line = river, green patch = forest, black dot = city). LEGEND (KEY) — the guide that explains what each symbol means — without it, a map is unreadable. TITLE — tells you what the map shows. SCALE — relates map distance to real distance. NORTH ARROW — shows direction. Maps are made by CARTOGRAPHERS. India's Survey of India (SOI) — established 1767, the oldest scientific department in India — makes official maps of India. Today, digital maps (Google Maps, ISRO's Bhuvan) are widely used.",
        example = "ISRO's Bhuvan is India's own Google Maps equivalent — using CARTOSAT satellite images. It maps forests, rivers, crop patterns, and disaster zones. During the Kerala floods (2018), Bhuvan's maps helped disaster management teams identify flooded areas and plan rescue routes. Maps save lives.",
        keyPoints = listOf("Map = scaled, symbolic top-view representation of an area", "Symbols represent real features; Legend explains them", "Title, scale, north arrow are essential map elements", "Survey of India (1767): India's official mapmaking agency"),
        source = "authored",
    ),
    "Scale on a Map" to Lesson(
        explanation = "SCALE is the relationship between distance on the map and the actual distance on the ground. It is expressed as a RATIO (1:50,000 means 1 cm on map = 50,000 cm = 500 m on ground) or a STATEMENT (1 cm = 10 km) or a LINE SCALE (a drawn bar divided into real distances). LARGE SCALE maps: small ratio (1:1000) — cover small area with great detail (a school plan). SMALL SCALE maps: large ratio (1:1,000,000) — cover large area with little detail (a map of India). To calculate real distance: real distance = map distance × scale factor.",
        example = "A school map at scale 1:500 (1 cm = 5 m): if the library is 10 cm from the gate on the map, the real distance is 10 × 5 = 50 metres. India's National Atlas (SOI) uses 1:1,000,000 scale — 1 cm represents 10 km of real India. Choose the right scale for the right purpose.",
        keyPoints = listOf("Scale = map distance : real distance", "Ratio (1:50,000), statement (1 cm = 500 m), or line scale", "Large scale = small area, more detail", "Small scale = large area, less detail"),
        source = "authored",
    ),
    "Four Cardinal Directions — N, S, E, W" to Lesson(
        explanation = "The FOUR CARDINAL DIRECTIONS are North (N), South (S), East (E), and West (W). The sun RISES in the EAST and SETS in the WEST — the easiest natural compass. If you face the rising sun (East): your back = West, left hand = North, right hand = South. A COMPASS uses a magnetised needle that always points North (Earth's magnetic north pole). On most maps, North is at the top. India's geography using directions: the Himalayas are to the NORTH; the Indian Ocean is to the SOUTH; Pakistan is to the WEST; Bangladesh and Myanmar are to the EAST. The North Star (Dhruv Tara / Polaris) always stays in the North — used by sailors for millennia.",
        example = "Indian Railways train names often reference directions: Rajdhani Express goes from Delhi (North) to Mumbai (West) = North-West journey. The East Coast Express connects Visakhapatnam (East coast) to Chennai. Understanding directions helps read railway maps and plan journeys.",
        keyPoints = listOf("N, S, E, W — four cardinal directions", "Sun rises East, sets West — natural compass", "Compass needle always points North", "North Star (Dhruv Tara) = reliable North indicator at night"),
        source = "authored",
    ),
    "Intermediate Directions — NE, NW, SE, SW" to Lesson(
        explanation = "Between the four cardinal directions are four INTERMEDIATE (or intercardinal) directions: NORTH-EAST (NE) — between N and E; NORTH-WEST (NW) — between N and W; SOUTH-EAST (SE) — between S and E; SOUTH-WEST (SW) — between S and W. Together with the 4 cardinal directions, these make 8 compass points. USING THEM: if Kolkata is to the East and Chennai is to the South of a central point, a train from Kolkata to Chennai travels South-West. India's SW Monsoon gets its name because the rain-bearing winds blow from the South-West (from the Arabian Sea and Bay of Bengal into the Indian subcontinent).",
        example = "The SW Monsoon enters India from the South-West (Kerala coast) in June and travels North-East across the country. The NE Monsoon (October–December) brings rain to South India, especially Tamil Nadu. Understanding directions explains India's weather patterns.",
        keyPoints = listOf("4 intermediate: NE, NW, SE, SW", "Together with cardinal = 8 compass points", "SW Monsoon: winds blow from South-West carrying rain", "Used for navigation, weather, and map reading"),
        source = "authored",
    ),
    "Reading a Simple Map" to Lesson(
        explanation = "To READ A MAP: (1) Find the TITLE — what area does this map show? (2) Check the LEGEND — what do the symbols mean? (3) Find the NORTH ARROW — orient the map. (4) Check the SCALE — how far apart are things really? (5) Use DIRECTIONS — if you're at A and B is to the East, walk East. Practice: school maps, neighbourhood maps, India's political map (states), physical map (rivers, mountains). ROUTE PLANNING: find start point → find destination → identify the direction to travel → note landmarks along the way. India's NCERT atlases and Survey of India maps are excellent resources for map reading practice.",
        example = "Imagine using a map of your school: you're at the main gate (South). The library is at the NE corner. You need to walk North (through the building) then turn East to reach the library. Simple map reading is the same skill used by pilots, sailors, Army officers, and hikers — just at different scales.",
        keyPoints = listOf("Steps: Title → Legend → North arrow → Scale → Directions", "Orient map to match real landscape", "Route planning: start → direction → landmarks → destination", "Same skill used from school maps to Army navigation — scale differs"),
        source = "authored",
    ),
    "Land Transport — Road and Rail" to Lesson(
        explanation = "LAND TRANSPORT: moving people and goods on land. ROAD TRANSPORT: oldest form; includes bullock carts (still used in villages), cycles, auto-rickshaws, buses, trucks, cars. India has the world's 2nd largest road network (6.3 million km). National Highways connect major cities; State Highways connect districts; rural roads connect villages. RAIL TRANSPORT: Indian Railways — 4th largest network in the world (67,000+ km of track). Carries 23 million passengers daily. Types of trains: local (suburban), express, Rajdhani (fastest to metro cities), Shatabdi (intercity), Vande Bharat (semi-high-speed, up to 160 km/h). Bullet Train (Mumbai–Ahmedabad, 350 km/h) under construction.",
        example = "The Mumbai Suburban Railway (local trains) carries 7.5 million passengers daily — more than the population of many countries. Called the 'lifeline of Mumbai', it runs every 2–3 minutes during rush hour. Without it, Mumbai would stop functioning. India's railways are one of the greatest feats of engineering and organisation in human history.",
        keyPoints = listOf("Road: bullock carts to highways — India's 2nd largest road network", "Rail: Indian Railways — 4th largest, 67,000 km, 23 million passengers daily", "Rajdhani, Shatabdi, Vande Bharat — key express train types", "Bullet Train (350 km/h) under construction: Mumbai–Ahmedabad"),
        source = "authored",
    ),
    "Water and Air Transport" to Lesson(
        explanation = "WATER TRANSPORT: boats, ferries, ships. INLAND water transport: rivers and canals (Kerala's backwater boats, Brahmaputra ferries in Assam). SEA TRANSPORT: cargo ships carry 90% of world trade by volume. India has 12 major ports (Mumbai, JNPT, Chennai, Kolkata, Visakhapatnam). Cheapest for heavy goods over long distances. AIR TRANSPORT: aeroplanes. Fastest. India has 136 operational airports. Busiest: IGI Delhi, CSIA Mumbai, Kempegowda Bengaluru. Air India, IndiGo, SpiceJet are major airlines. UDAN scheme (Ude Desh ka Aam Nagrik) connects small cities with affordable flights — making air travel accessible to common people.",
        example = "Kerala's backwater boat cruises on 900 km of interconnected waterways — a unique inland water transport system. Houseboats (Kettuvallam) carry tourists through the backwaters. The Alappuzha–Kottayam ferry has run for 150+ years — still the easiest way to cross the backwaters.",
        keyPoints = listOf("Water: cheapest for heavy cargo — ships carry 90% of world trade", "India: 12 major ports — Mumbai, JNPT, Chennai among largest", "Air: fastest — IGI Delhi is India's busiest airport", "UDAN scheme: affordable flights to small cities"),
        source = "authored",
    ),
    "Communication in the Past — Letters and Drums" to Lesson(
        explanation = "Before modern technology, communication was slow and creative. WRITTEN MESSAGES: letters (chithi) carried by runners, horse messengers (dak runners), and later the organised postal system. Mughal Emperor Sher Shah Suri established the first organised dak (postal) system in India — with horses stationed every few km. VISUAL SIGNALS: fire/smoke signals from hilltops (used by military); mirror flashes (heliograph). SOUND SIGNALS: drums in tribal communities — different rhythms conveyed different messages (danger, celebration, assembly). TOWN CRIER: a person who walked through the village announcing news loudly. These methods required creativity and were deeply unreliable — a letter from Delhi to Chennai took weeks.",
        example = "India Post traces its origins to 1766 — Warren Hastings established the postal system. By 1854, India had a postage stamp (Scinde Dawk was 1852). Before email, during India's freedom struggle, revolutionaries communicated through coded letters, secret messengers, and underground newspapers — outfoxing British censors.",
        keyPoints = listOf("Letters: slow but reliable — Mughal dak system with horse runners", "Drum signals: tribal long-distance communication", "Fire/smoke signals: military communication over hills", "Town crier: village-level announcement — walking newspaper"),
        source = "authored",
    ),
    "Modern Communication — Phone, Internet, Television" to Lesson(
        explanation = "Modern communication is instant and global. TELEPHONE (1876 — Alexander Graham Bell): voice over wire. MOBILE PHONE: wireless, portable — India has 1.1 billion mobile subscribers. INTERNET (1990s): connects the world; enables email, video calls, social media, online learning. India has 900 million internet users (2024) — 2nd largest in the world. TELEVISION: visual mass communication — news, entertainment, education (DD National, Swayam Prabha educational channels). RADIO: All India Radio reaches even the remotest villages. SOCIAL MEDIA: WhatsApp, YouTube — transform how Indians communicate. India's UPI (Unified Payments Interface) uses mobile internet for instant money transfers — 10 billion transactions/month.",
        example = "Chandrayaan-3's successful Moon landing (2023) was watched live by millions of Indians on YouTube and TV — instantaneous global communication that would have been impossible even 30 years ago. ISRO scientists communicated with the lander from Bengaluru across 384,000 km via radio waves at the speed of light.",
        keyPoints = listOf("Mobile phones: 1.1 billion subscribers in India", "Internet: 900 million users — instant global communication", "TV and Radio: mass communication reaching villages", "UPI: mobile payment — 10 billion transactions/month"),
        source = "authored",
    ),
    "How Transport and Communication Changed Our Lives" to Lesson(
        explanation = "Transport and communication improvements have fundamentally transformed Indian life. BEFORE: a farmer 50 km from a city couldn't sell fresh produce — it would spoil. A sick person in a remote village couldn't reach a doctor in time. A student in Bihar couldn't access quality education. AFTER: refrigerated trucks and highways mean fresh produce reaches cities daily. Telemedicine (e-Sanjeevani) connects village patients to city doctors via video call. Online education (BYJU'S, Khan Academy, this app!) brings quality learning to every student with a phone. Digital payments (UPI) mean a vegetable vendor in a small town can accept payments without a bank account. Every advance in transport and communication expands opportunity and reduces inequality.",
        example = "e-Sanjeevani telemedicine: a woman in a remote Himachal Pradesh village with no nearby hospital consults a specialist doctor in AIIMS Delhi via video call on her phone. Over 200 million teleconsultations have happened through e-Sanjeevani since 2020 — transport and communication eliminating geographical barriers to healthcare.",
        keyPoints = listOf("Better transport: farmers reach markets, patients reach hospitals", "Telemedicine: doctors reach patients via video call", "Online education: quality learning for any student with a phone", "UPI: digital payments reach the unbanked"),
        source = "authored",
    ),
    "Farming and the Role of Farmers" to Lesson(
        explanation = "India is primarily an agricultural country — about 42% of the workforce is engaged in farming. Farmers (Kisan / Annadata — provider of food) feed 1.4 billion people. The FARMING CYCLE: prepare soil (plough, add manure) → sow seeds → irrigate (rain or canals/tube wells) → apply fertilisers/pesticides → harvest → store/sell. TYPES OF FARMERS: subsistence farmers (grow for own family), commercial farmers (sell crops for profit). CHALLENGES: dependence on monsoon rains, small landholdings, debt, low market prices, climate change. GREEN REVOLUTION (1960s–70s) — led by M.S. Swaminathan — transformed India from food importer to self-sufficient using HYV seeds, fertilisers, and irrigation.",
        example = "P.R. Bhargava, a Maharashtra farmer, grows pomegranates (Bhagwa variety) using drip irrigation — saving 60% water. He earns ₹8 lakh/acre, far more than traditional crops. Modern farming with technology, water management, and the right crops can make farming profitable and sustainable.",
        keyPoints = listOf("42% of India's workforce is in farming", "Farming cycle: plough → sow → irrigate → harvest → sell", "Challenges: monsoon dependence, small holdings, debt", "Green Revolution made India self-sufficient in food grains"),
        source = "authored",
    ),
    "Kharif and Rabi Crops" to Lesson(
        explanation = "Indian agriculture follows two main seasons. KHARIF CROPS (खरीफ — monsoon/summer crops): sown at the START of monsoon (June–July), harvested in autumn (October–November). Need heavy rainfall. Examples: rice (paddy), maize, cotton, groundnut, jute, soybean, sugarcane. RABI CROPS (रबी — winter crops): sown after the monsoon ends (October–November), harvested in spring (March–April). Need cool, dry weather. Examples: wheat, mustard, gram (chickpea), peas, barley, linseed. ZAID CROPS: between Rabi and Kharif (summer, March–June): watermelon, cucumber, muskmelon. India is one of the world's largest producers of rice, wheat, sugarcane, cotton, and pulses — feeding both India and the world.",
        example = "Punjab (Kharif): fields of green paddy in July, golden wheat in March — the 'grain basket of India'. Andhra Pradesh's Kharif rice paddies and Maharashtra's Kharif cotton fields are iconic. The same land grows Kharif rice and Rabi wheat in rotation — maximising yield from India's fertile plains.",
        keyPoints = listOf("Kharif: monsoon crops (June–Nov) — rice, maize, cotton, sugarcane", "Rabi: winter crops (Oct–April) — wheat, mustard, gram, peas", "Zaid: summer crops (March–June) — watermelon, cucumber", "India: top global producer of rice, wheat, sugarcane, cotton"),
        source = "authored",
    ),
    "From Farm to Market — Storage, Transport, and Trade" to Lesson(
        explanation = "The journey from FARM to PLATE involves many steps: HARVEST → STORAGE (FCI godowns, cold storage for perishables) → TRANSPORT (trucks on roads, trains for bulk grain) → WHOLESALE MARKET (APMC mandi — farmer sells to trader at auction; government sets Minimum Support Price/MSP) → PROCESSING (rice mill, flour mill, oil press) → RETAIL SHOP (kirana store, supermarket) → CONSUMER. Post-harvest LOSSES in India are 15–30% (food rots before reaching consumers) — cold storage and better roads reduce this. E-NAM (Electronic National Agriculture Market) — an online platform where farmers can sell produce directly, getting better prices without middlemen.",
        example = "A potato farmer in Agra: harvests potatoes → stores in cold storage (Agra has India's largest potato cold storage clusters) → sells via e-NAM to a buyer in Delhi → buyer sends to a processing unit making chips → chips reach your local store. Each step adds value — and each step needs good infrastructure.",
        keyPoints = listOf("Chain: Farm → Storage → Transport → Mandi → Processing → Retail → Consumer", "FCI godowns: national grain storage; cold storage for perishables", "MSP: government-guaranteed minimum price protects farmers", "e-NAM: online market — farmers sell directly, cut out middlemen"),
        source = "authored",
    ),
    "Food Processing and Preservation" to Lesson(
        explanation = "Food preservation prevents spoilage and extends shelf life. TRADITIONAL METHODS: sun-drying (aamchur/dry mango powder, fish, papad), salting (fish, vegetables), pickling/achar (oil, salt, spices prevent bacteria), fermentation (idli, dosa, dhokla, curd — bacteria produce lactic acid, preserving food). MODERN METHODS: refrigeration and freezing (slow bacterial growth), pasteurisation (milk heated to 72°C — kills pathogens), canning (food sealed in airtight cans, sterilised), vacuum packing (removes air — prevents oxidation and bacterial growth). FOOD PROCESSING INDUSTRY: India is the world's 5th largest food processing industry. Amul (dairy), ITC, Nestle India are major players. Processing adds value to farm produce — a farmer earns more per kilo of processed mango than raw mango.",
        example = "Amul — the farmers' cooperative of Gujarat. Dairy farmers sell milk to the cooperative → Amul pasteurises, processes, and makes butter, cheese, ice cream, chocolate → sold across India. 3.6 million milk-producing farmers own Amul — the world's largest farmer-owned dairy. Food processing transformed their lives.",
        keyPoints = listOf("Traditional preservation: sun-drying, salting, pickling, fermentation", "Modern: refrigeration, pasteurisation, canning, vacuum packing", "Pasteurisation: 72°C kills pathogens, keeps nutrients", "Amul model: farmer-owned cooperative adds value to milk"),
        source = "authored",
    ),
    "India's Food Diversity — Regional Foods" to Lesson(
        explanation = "India's food diversity reflects its geography, climate, history, and culture. NORTH INDIA (Punjab, UP): wheat-based — roti, paratha, naan, dal makhani, sarson da saag. SOUTH INDIA (Tamil Nadu, Kerala, Karnataka): rice-based — idli, dosa, sambar, appam, fish curry. EAST INDIA (Bengal, Odisha): rice + fish — machher jhol, rasgulla, sandesh. WEST INDIA (Gujarat, Rajasthan): vegetarian — dhokla, thepla, dal baati churma, bajra roti. NORTHEAST (Assam, Nagaland): rice, bamboo shoots, pork, fermented foods. WHY SO DIVERSE? Local crops (rice in wet areas, wheat in dry), climate, religion (Hindu vegetarianism, Muslim halal, Jain strict vegetarianism), and centuries of cultural evolution.",
        example = "A school lunch box from across India: Amrita (Tamil Nadu) has rice, sambar, and papad; Sukhwinder (Punjab) has aloo paratha with butter; Fatima (Lucknow) has biryani; Priya (Bengal) has luchi with aloor dom; Kavya (Gujarat) has dhokla and thepla. Same school, same lunch break — five different food worlds. That is India!",
        keyPoints = listOf("North: wheat-based — roti, dal, sarson da saag", "South: rice-based — idli, dosa, sambar, fish curry", "East: rice + fish — machher jhol, rasgulla", "West: often vegetarian — dhokla, dal baati, bajra roti"),
        source = "authored",
    ),
    "Sources of Fabric — Natural and Synthetic" to Lesson(
        explanation = "Fabrics come from two sources. NATURAL FIBRES: from plants or animals. PLANT-BASED: Cotton — from kapas (cotton plant) bolls; India is a leading producer. Jute — from jute plant stems; grown in West Bengal and Bangladesh; used for gunny bags and rope. Linen — from flax plant. ANIMAL-BASED: Silk — from silkworm cocoons (bombyx mori); Karnataka's Mysuru and Andhra's Dharmavaram are silk centres. Wool — from sheep fleece; Rajasthan, J&K, and Himachal Pradesh. Pashmina (cashmere) — from Changthangi goats in Ladakh — world's finest wool. SYNTHETIC FIBRES: man-made from petroleum chemicals. Nylon, polyester, acrylic, rayon. Cheaper, more durable, but less breathable and not biodegradable.",
        example = "A Kanchipuram silk saree from Tamil Nadu: silkworms fed mulberry leaves for 35 days → spin cocoons → cocoons boiled → 1 km of thread from each cocoon → thread dyed with natural colours → woven on handloom for weeks → one saree emerges. This 2000-year-old craft, now a GI tag product, involves an entire village ecosystem.",
        keyPoints = listOf("Natural plant: cotton (kapas), jute, linen", "Natural animal: silk (silkworms), wool (sheep), Pashmina (Ladakh goats)", "Synthetic: nylon, polyester — petroleum-based, durable, non-biodegradable", "Kanchipuram silk: centuries-old craft with GI tag"),
        source = "authored",
    ),
    "Traditional Costumes of India" to Lesson(
        explanation = "India's regional costumes are a living museum of culture. NORTH INDIA: salwar kameez + dupatta (women), kurta-pyjama (men); Kashmiri phiran (long woollen gown). SOUTH INDIA: saree with different draping styles (Kanjivaram in TN, Nivi draping); men wear dhoti/mundu; Kerala women: kasavu saree. WEST INDIA: Rajasthani ghagra-choli with heavy mirror work; Gujarati chaniya choli (navratri). EAST INDIA: Bengali tant saree (white with red border); Assam's mekhela chador. NORTHEAST: Each tribal community has unique handwoven textiles — Naga shawls, Mizo puan, Manipuri moirang. PUNJAB: Phulkari embroidered dupatta is iconic. All these are forms of expression — culture, identity, and art in cloth.",
        example = "The Pochampally ikat sarees of Telangana: a weaving technique where threads are resist-dyed before weaving — creating geometric patterns. This ancient craft (GI tagged) was featured in Time magazine's '50 Reasons to Love India'. Traditional textiles are not just clothing — they are heritage.",
        keyPoints = listOf("Each region has distinct traditional costume reflecting climate and culture", "Saree: worn across India with 80+ draping styles", "Rajasthani ghagra-choli: heavy mirror work; Assam: mekhela chador", "Northeast tribal textiles: Naga shawls, Mizo puan — unique heritage"),
        source = "authored",
    ),
    "Climate and Clothing — Why We Wear What We Wear" to Lesson(
        explanation = "Climate — the typical weather of a region — directly determines traditional clothing. COLD CLIMATES (Himalayas, Ladakh): thick wool, fur-lined coats, Pashmina shawls — insulation against −30°C winters. HOT, HUMID COASTS (Kerala, Bengal, coastal Andhra): light cotton, loose weaves that allow air circulation and absorb sweat. HOT, DRY DESERTS (Rajasthan): light-coloured (reflects heat), loose, full-body coverage (protection from sun, sand, and sandstorms). TROPICAL PLAINS (most of India): cotton is king — breathable, absorbent. HIGHER ALTITUDES: layering — light cotton at base, woollen layer on top. The genius of traditional Indian clothing is that it evolved over centuries to perfectly suit each local climate — before modern synthetic materials existed.",
        example = "A Ladakhi woman's traditional 'goncha' (long woollen robe): wool traps air, insulating against extreme cold. The dark colours absorb heat. Worn year-round, it covers the whole body against wind and cold. Compare to a Kerala fisherman in a light cotton mundu — perfectly adapted to humid tropical heat. Same country, opposite climates, opposite clothing strategies.",
        keyPoints = listOf("Cold (Himalayas): thick wool, fur lining — insulation", "Hot humid (coasts): light cotton — breathable, sweat-absorbing", "Hot dry (Rajasthan): light colour (reflects heat), loose full-body cover", "Traditional clothing evolved over centuries to suit local climate"),
        source = "authored",
    ),
    "How Clothing Has Changed Over Time" to Lesson(
        explanation = "EARLY HUMANS: used animal skins, bark, and leaves for protection — no spinning or weaving. ANCIENT INDIA: cotton cultivation began in Indus Valley Civilisation (2500 BCE) — among the world's earliest cotton weavers. Muslin from Dhaka (Woven Air — so fine 10 metres weighed only 900 grams!) was prized worldwide. MEDIEVAL INDIA: Mughal courts introduced rich brocades, zardozi (gold thread embroidery), and velvet. COLONIAL ERA: British textile mills flooded India with cheap machine-made cloth, destroying Indian handloom industries — Gandhi's Swadeshi movement revived khadi (hand-spun cloth) as resistance. POST-INDEPENDENCE: traditional textiles coexist with modern fashion. Today: fast fashion (cheap, quick-change clothes) vs sustainable fashion (reviving handlooms, natural dyes). India's handloom sector employs 43 lakh weavers.",
        example = "Gandhi's charkha (spinning wheel): symbol of Swadeshi. He spun khadi himself every day and urged Indians to wear only khadi — destroying British textile imports' market. The spinning wheel appears on the original Congress flag. An 8-year-old's choice of clothing can be an act of political and environmental consciousness.",
        keyPoints = listOf("Early humans: animal skins and leaves", "Indus Valley (2500 BCE): earliest cotton weavers — Dhaka muslin world-famous", "Gandhi's Swadeshi: khadi as political resistance to British mills", "Today: fast fashion vs sustainable handloom revival"),
        source = "authored",
    ),
    "National Festivals — Independence Day, Republic Day, Gandhi Jayanti" to Lesson(
        explanation = "India's three national festivals are celebrated by ALL citizens regardless of religion, caste, or language. INDEPENDENCE DAY (15 August): marks freedom from British rule on 15 August 1947 after 200 years. PM hoists the Tricolour at Red Fort, Delhi. Celebrated with flag hoisting, parades, cultural programmes in every school and office. REPUBLIC DAY (26 January): India's Constitution came into effect on 26 January 1950 — India became a Republic. The President hoists the flag. Grand parade on Kartavya Path (formerly Rajpath), Delhi — showcases India's military strength, cultural diversity through state tableaux. GANDHI JAYANTI (2 October): birthday of Mohandas Karamchand Gandhi — Father of the Nation. UN observes it as International Day of Non-Violence. Schools observe prayer meetings and cleanliness drives (Swachh Bharat).",
        example = "15 August 1947, midnight: Jawaharlal Nehru gave the 'Tryst with Destiny' speech — 'At the stroke of the midnight hour, when the world sleeps, India will awake to life and freedom.' 75 years of freedom (Azadi Ka Amrit Mahotsav, 2022) was celebrated with Har Ghar Tiranga — 200 million flags hoisted across India.",
        keyPoints = listOf("Independence Day: 15 August 1947 — freedom from British rule", "Republic Day: 26 January 1950 — Constitution enacted; Republic formed", "Gandhi Jayanti: 2 October — Gandhi's birthday; UN International Non-Violence Day", "All three celebrated nationally regardless of religion or community"),
        source = "authored",
    ),
    "Hindu and Muslim Festivals" to Lesson(
        explanation = "India's two largest communities — Hindus and Muslims — have rich festival traditions that often overlap in celebration. HINDU FESTIVALS: Diwali (festival of lights — Rama's return; Lakshmi puja; lamps and fireworks); Holi (festival of colours — spring, triumph of good/Holika Dahan); Dussehra/Vijayadasami (Rama's victory over Ravana; burning of Ravana effigies); Navratri (9 nights of Durga worship; Garba/Dandiya in Gujarat; Durga Puja in Bengal); Janmashtami (Krishna's birth). MUSLIM FESTIVALS: Eid ul-Fitr (end of Ramadan; prayers, feasting, charity, new clothes); Eid ul-Adha/Bakrid (Ibrahim's sacrifice; sacrifice of animal, sharing meat with poor); Muharram (first month of Islamic calendar; Shia Muslims commemorate Karbala); Milad-un-Nabi (Prophet Muhammad's birthday).",
        example = "In Lucknow — a city known for its Ganga-Jamuni tehzeeb (Hindu-Muslim composite culture) — Hindus and Muslims celebrate each other's festivals together. Muslims attend Diwali melas; Hindu neighbours share Eid biryani. This is India's greatest strength — diversity experienced as richness, not division.",
        keyPoints = listOf("Diwali: lights, Lakshmi puja, Rama's return — Hindus nationwide", "Holi: colours, spring, Holika Dahan — triumph of good over evil", "Eid ul-Fitr: end of Ramadan fast — prayer, feast, charity", "India's festivals are shared across communities — cultural exchange"),
        source = "authored",
    ),
    "Christian, Sikh, and Buddhist Festivals" to Lesson(
        explanation = "CHRISTIAN FESTIVALS: Christmas (25 December — birth of Jesus Christ; carols, gifts, midnight mass; Goa and Kerala celebrate most elaborately); Good Friday (Jesus's crucifixion — day of fasting and prayer); Easter (Jesus's resurrection — eggs, flowers). SIKH FESTIVALS: Gurpurabs (Guru Nanak Jayanti — Guru Nanak's birth; langar/free meals, kirtan, prabhat pheris); Baisakhi (13 April — harvest + founding of Khalsa by Guru Gobind Singh, 1699); Hola Mohalla (mock battles and martial arts displays at Anandpur Sahib). BUDDHIST FESTIVALS: Buddha Purnima / Vesak (full moon in May — birth, enlightenment, and death of Gautama Buddha; celebrated in Bodh Gaya, Bihar — the place of his enlightenment); Losar (Tibetan Buddhist New Year in Ladakh).",
        example = "Bodh Gaya (Bihar) on Buddha Purnima: tens of thousands of Buddhists from across Asia — Sri Lanka, Japan, Thailand, Tibet, Myanmar — gather at the Mahabodhi Temple where Buddha attained enlightenment 2500 years ago. India — the birthplace of Buddhism — is a global pilgrimage destination.",
        keyPoints = listOf("Christmas: 25 Dec — Jesus's birth; Goa and Kerala celebrate grandly", "Guru Nanak Jayanti: Sikh Gurpurab — langar, kirtan, prabhat pheri", "Baisakhi: 13 April — Sikh harvest + Khalsa founding (1699)", "Buddha Purnima: Buddha's birth, enlightenment, death — Bodh Gaya pilgrimage"),
        source = "authored",
    ),
    "Regional Festivals — Pongal, Onam, Baisakhi, Bihu" to Lesson(
        explanation = "India's regional harvest festivals celebrate the land and gratitude for food. PONGAL (Tamil Nadu, January): 4-day festival thanking the sun (Surya), rain (Indra), and cattle. Pongal dish — sweet rice boiled with new harvest — symbolises abundance. ONAM (Kerala, August–September): 10-day festival marking King Mahabali's return. Famous for Pookalam (flower carpets), Vallamkali (snake boat races), and Onam Sadya (26-dish feast on banana leaf). BAISAKHI (Punjab, April 13): wheat harvest + Khalsa founding — bhangra dances, processions, langar. BIHU (Assam, April/October/January): three Bihus celebrate different seasons — Rongali Bihu (spring harvest) is most festive with traditional bihu dance and music. These festivals connect people to the land and each other.",
        example = "The Nehru Trophy Boat Race (Onam, Kerala) on Punnamada Lake: 100+ rowers in 35-metre snake boats race to a drum beat — a spectacular sight. Teams train for months. The race dates to 1952 (Nehru visited and awarded a trophy). 200,000 spectators watch. Regional festivals build community identity and pride.",
        keyPoints = listOf("Pongal: Tamil Nadu harvest — thanking sun, rain, cattle; sweet rice dish", "Onam: Kerala — Mahabali's return; Pookalam, boat races, 26-dish sadya", "Baisakhi: Punjab — wheat harvest + Khalsa founding; bhangra", "Bihu: Assam — seasonal harvest festival; bihu dance and music"),
        source = "authored",
    ),
    "Why We Celebrate — Unity in Diversity" to Lesson(
        explanation = "India celebrates hundreds of festivals because it is home to dozens of religions, hundreds of ethnic groups, and thousands of years of civilisation. Each festival serves a purpose: AGRICULTURAL — celebrating harvest and thanking nature (Pongal, Onam, Baisakhi). RELIGIOUS — expressing faith and devotion (Diwali, Eid, Christmas, Buddha Purnima). NATIONAL — celebrating freedom and citizenship (Independence Day, Republic Day). SEASONAL — marking change of seasons (Holi for spring, Lohri for winter end). The concept of UNITY IN DIVERSITY (Anekta mein Ekta) — India's greatest strength — is lived through festivals: Hindus eat Eid biryani with neighbours; Muslims light Diwali diyas; Christians celebrate Holi; all attend Republic Day parades together. Celebrations build bonds that transcend division.",
        example = "During Diwali in Varanasi: Hindus perform Lakshmi puja while Muslim artisans make the earthen diyas (clay lamps) — a centuries-old collaboration. The diya-maker's craft depends on Diwali; Diwali's beauty depends on the diya-maker. Unity in diversity is not a slogan — it is the economic and social fabric of India.",
        keyPoints = listOf("Festivals celebrate agriculture, religion, nationhood, and seasons", "Each community's festival enriched by participation of others", "Unity in Diversity: Anekta mein Ekta — India's strength", "Shared celebrations build bonds across communities"),
        source = "authored",
    ),
    "India's Physical Geography — Mountains, Plains, Plateaus, Coasts" to Lesson(
        explanation = "India's geography is extraordinarily diverse — from the world's highest mountains to tropical coasts. MOUNTAINS: Himalayas (north) — world's highest range; includes K2 (disputed), Kanchenjunga (India's highest at 8586m), and 14 peaks above 8000m. Also: Aravallis (Rajasthan, world's oldest), Western Ghats, Eastern Ghats. PLAINS: Indo-Gangetic Plain — most fertile agricultural land; flat alluvial plains from Punjab to Bengal. PLATEAUS: Deccan Plateau — volcanic basalt; majority of peninsular India. Chota Nagpur Plateau — rich in minerals (Jharkhand). COASTS: 7517 km of coastline — Arabian Sea (west), Bay of Bengal (east), Indian Ocean (south). Goa, Kerala, Tamil Nadu, Andhra Pradesh, Odisha, West Bengal on coasts. ISLANDS: Andaman & Nicobar (Bay of Bengal), Lakshadweep (Arabian Sea).",
        example = "Standing in Ladakh (4000m altitude), you're among glaciers and cold desert. Drive to Kerala (0m, sea level) — lush tropics, backwaters, coconut palms. Same country, less than 4000 km apart — the most geographically diverse nation on Earth. This diversity of landscape creates diversity of climate, crops, culture, and people.",
        keyPoints = listOf("Himalayas: world's highest mountains — north border", "Indo-Gangetic Plain: most fertile land — Punjab to Bengal", "Deccan Plateau: peninsular India — volcanic basalt", "7517 km coastline: Arabian Sea (west) + Bay of Bengal (east)"),
        source = "authored",
    ),
    "Major Rivers of India" to Lesson(
        explanation = "Rivers are the lifeblood of Indian civilisation — all major cities and ancient empires grew on river banks. HIMALAYAN RIVERS (snow-fed, perennial): Ganga (2525 km — longest), Yamuna, Brahmaputra (3848 km — one of world's longest), Indus (now mostly in Pakistan). PENINSULAR RIVERS (rain-fed, seasonal): Godavari (2nd longest), Krishna, Cauvery, Mahanadi, Narmada, Tapti. SIGNIFICANCE: drinking water for 1.4 billion, irrigation, hydroelectric power, transport, culture (Ganga is sacred — Kumbh Mela on its banks). THREATS: pollution (Ganga Action Plan), dams (displacement), overextraction. Namami Gange programme (₹20,000 crore) aims to clean and rejuvenate the Ganga.",
        example = "The Ganga rises at Gangotri glacier (Uttarakhand) at 3892m, flows 2525 km through Haridwar, Allahabad (Prayagraj), Varanasi, Patna, Kolkata to the Bay of Bengal. It supports 500 million people — the most densely populated river basin on Earth. The Kumbh Mela at Prayagraj every 12 years draws 100+ million pilgrims — Earth's largest human gathering.",
        keyPoints = listOf("Himalayan rivers: snow-fed, perennial — Ganga, Yamuna, Brahmaputra", "Peninsular rivers: rain-fed, seasonal — Godavari, Krishna, Cauvery", "Ganga: 2525 km — longest; sacred; 500 million dependent", "Namami Gange: ₹20,000 crore programme to clean the Ganga"),
        source = "authored",
    ),
    "States, Union Territories, and Capitals" to Lesson(
        explanation = "India is a FEDERAL REPUBLIC — power is divided between the central government and 28 STATES + 8 UNION TERRITORIES (UTs). States have their own elected governments (CM + state legislature). UTs are directly governed by the central government (with some having partial self-governance like Delhi and Puducherry). LARGEST STATES by area: Rajasthan, Madhya Pradesh, Maharashtra, Uttar Pradesh. MOST POPULOUS: Uttar Pradesh (200+ million). SMALLEST STATE: Goa. IMPORTANT CAPITALS: New Delhi (national capital), Mumbai (Maharashtra), Chennai (Tamil Nadu), Kolkata (West Bengal), Bengaluru (Karnataka), Hyderabad (Telangana), Jaipur (Rajasthan). TWO CAPITALS: Himachal Pradesh (Shimla summer, Dharamsala proposed), J&K (Srinagar summer, Jammu winter).",
        example = "India's states were reorganised in 1956 along linguistic lines (States Reorganisation Act) — Andhra Pradesh formed for Telugu speakers, Maharashtra for Marathi, Gujarat for Gujarati, etc. Most recently: Telangana carved out of Andhra Pradesh in 2014. India's internal boundaries have changed significantly since independence — democracy allows such peaceful reorganisation.",
        keyPoints = listOf("28 States + 8 Union Territories in India's federal system", "States: own elected government; UTs: central government control", "Largest by area: Rajasthan; Most populous: Uttar Pradesh", "States reorganised in 1956 on linguistic lines — still evolving"),
        source = "authored",
    ),
    "India's National Symbols" to Lesson(
        explanation = "National symbols represent a nation's identity, values, and aspirations. INDIA'S NATIONAL SYMBOLS: National Flag (Tricolour — saffron/white/green + Ashoka Chakra with 24 spokes); National Emblem (four lions of Sarnath Ashoka Pillar — 'Satyamev Jayate' below); National Anthem ('Jana Gana Mana' by Rabindranath Tagore — 52 seconds); National Song ('Vande Mataram' by Bankim Chandra Chattopadhyay); National Animal (Bengal Tiger — Project Tiger, 1973); National Bird (Peacock); National Flower (Lotus); National Tree (Banyan — Ficus benghalensis); National Fruit (Mango — Alphonso and others); National River (Ganga); National Game (Field Hockey, though cricket is most popular).",
        example = "The Ashoka Chakra on India's flag: 24 spokes represent 24 hours of the day — symbolising that India is always moving forward, the dharma chakra (wheel of law). It comes from the Ashoka Pillar at Sarnath where Buddha gave his first sermon. Ancient symbol on a modern flag — India's continuity of civilisation.",
        keyPoints = listOf("Flag: saffron, white, green + Ashoka Chakra (24 spokes)", "Emblem: four lions of Sarnath — 'Satyamev Jayate'", "Anthem: Jana Gana Mana (Tagore); Song: Vande Mataram (Bankim Chandra)", "Animal: Bengal Tiger; Bird: Peacock; Flower: Lotus; Tree: Banyan"),
        source = "authored",
    ),
    "India's Diversity — Languages, Religions, and Cultures" to Lesson(
        explanation = "India is the world's most diverse nation. LANGUAGES: 1600+ mother tongues; 22 languages in the 8th Schedule of the Constitution; Hindi is spoken by ~44% of Indians; English is an associate official language. Each state has its own official language. RELIGIONS: Hinduism (~80%), Islam (~14%), Christianity (~2.3%), Sikhism (~1.7%), Buddhism, Jainism, Zoroastrianism, Judaism. India is the birthplace of Hinduism, Buddhism, Jainism, and Sikhism. ETHNIC GROUPS: Indo-Aryan (north), Dravidian (south), Mongoloid (northeast), tribal communities (Adivasi — 8.6% of population). CULTURES: classical dance (Bharatanatyam, Kathak, Odissi, Manipuri), classical music (Hindustani and Carnatic), architecture, cuisine — all unique per region.",
        example = "The Indian Constitution was debated in 17 languages, hand-calligraphed in Hindi and English, and illustrated with 22 miniature paintings from different Indian art traditions (Mughal, Rajput, Odisha, South Indian) — itself a masterpiece of Indian diversity. The document that unites 1.4 billion diverse people was created through the diversity it celebrates.",
        keyPoints = listOf("1600+ languages; 22 in Constitution's 8th Schedule", "Religions: Hinduism 80%, Islam 14%, Christianity 2.3%, Sikhism 1.7%", "India: birthplace of Hinduism, Buddhism, Jainism, Sikhism", "Classical arts: Bharatanatyam, Kathak, Hindustani + Carnatic music"),
        source = "authored",
    ),
    "Countries Sharing Borders with India" to Lesson(
        explanation = "India shares LAND BORDERS with 7 countries: Pakistan (NW), China (N), Nepal (N), Bhutan (NE), Bangladesh (E), Myanmar (NE), and Afghanistan (very short disputed border through PoK). MARITIME BORDERS (sea): Sri Lanka (Palk Strait, 50 km), Maldives (Indian Ocean), Indonesia (Andaman Sea). TOTAL LAND BORDER: ~15,200 km — guarded by BSF (Pakistan, Bangladesh borders), ITBP (China, Nepal borders), SSB (Nepal, Bhutan borders). India's STRATEGIC LOCATION — at the centre of the Indian Ocean — makes it crucial for trade routes connecting Europe, Middle East, East Africa, and East Asia. India's 'Neighbourhood First' policy prioritises relations with all neighbours.",
        example = "India's 'chicken neck' — the Siliguri Corridor (22 km wide strip in West Bengal) — connects mainland India to the seven northeastern states. It is flanked by Nepal, Bangladesh, and Bhutan. This narrow corridor is of immense strategic importance — showing how geography shapes politics.",
        keyPoints = listOf("7 land neighbours: Pakistan, China, Nepal, Bhutan, Bangladesh, Myanmar, Afghanistan", "Total land border: 15,200 km; BSF, ITBP, SSB guard it", "Maritime: Sri Lanka (Palk Strait), Maldives, Indonesia", "Chicken neck: 22-km Siliguri Corridor connects Northeast India to mainland"),
        source = "authored",
    ),
    "Pakistan and China" to Lesson(
        explanation = "PAKISTAN: India's western neighbour, formed during the 1947 Partition of British India. Capital: Islamabad. Largest city: Karachi. The Line of Control (LoC) divides Kashmir between India (J&K, Ladakh) and Pakistan (AJK). India and Pakistan have fought three major wars (1947, 1965, 1971). Despite tensions, the two countries trade (via Wagah border) and have cultural ties (shared language, Bollywood popular in Pakistan). CHINA: India's northern neighbour. World's most populous country (until 2023 when India overtook). The Himalayas and Tibetan Plateau form the border. The McMahon Line (1914) is India's claimed border with China; the Line of Actual Control (LAC) is the de facto border. Key disputed areas: Aksai Chin (Chinese-held, Indian claim), Arunachal Pradesh (Indian-held, Chinese claim). Both are nuclear states and rising powers — cooperation and competition coexist.",
        example = "The Wagah-Attari border ceremony between India and Pakistan: every evening, BSF (India) and Pakistani Rangers perform the Beating Retreat — flags lowered, gates shut, aggressive military display. Then a handshake. Thousands of spectators watch on both sides. This daily ceremony captures the India-Pakistan relationship: rivalry and proximity.",
        keyPoints = listOf("Pakistan: western neighbour; formed 1947 Partition; LoC divides Kashmir", "Three wars with Pakistan: 1947, 1965, 1971", "China: northern neighbour; Himalayas as border; LAC is de facto boundary", "Aksai Chin (India claims, China controls) and Arunachal Pradesh (China claims, India controls) are disputed"),
        source = "authored",
    ),
    "Nepal, Bhutan, and Bangladesh" to Lesson(
        explanation = "NEPAL: landlocked country between India and China. Capital: Kathmandu. Shares open border with India (no visa needed) — Nepali and Indian citizens can live and work in each other's country freely. Mount Everest (8849m — world's highest) is in Nepal. BHUTAN: landlocked, between India and China. Capital: Thimphu. Measures Gross National Happiness (GNH) instead of GDP. India is Bhutan's largest trading partner and provides military security under the 1949 Treaty. Bhutan is carbon-negative — it absorbs more CO₂ than it emits. BANGLADESH: eastern neighbour. Capital: Dhaka. Formed in 1971 with India's support. Shares the world's largest river delta (Ganges-Brahmaputra-Meghna). 4th most densely populated country. Major textile exporter. Teesta River water-sharing is an ongoing issue.",
        example = "India-Nepal open border: thousands of Nepalis live and work in Indian cities — as security guards (Gurkhas), in the Army (Gorkha Regiment), and in service sectors. Similarly, Indian traders operate in Nepal. This open-border friendship, unique in the world, shows the depth of India-Nepal ties.",
        keyPoints = listOf("Nepal: open border with India; Mount Everest (8849m); free movement of citizens", "Bhutan: GNH not GDP; carbon-negative; India provides security", "Bangladesh: formed 1971 with India's support; Ganges-Brahmaputra delta", "Teesta River water-sharing: ongoing India-Bangladesh issue"),
        source = "authored",
    ),
    "Sri Lanka and Myanmar" to Lesson(
        explanation = "SRI LANKA: island nation 50 km south of Tamil Nadu across the Palk Strait. Capital: Sri Jayawardenepura Kotte; commercial capital: Colombo. Population: 22 million. Major exports: tea (Ceylon tea), rubber, gems, spices. Buddhism is the majority religion. Tamil minority (13%) has cultural ties with Tamil Nadu. India and Sri Lanka have close cultural, religious (Buddhism came from India), and linguistic ties. MYANMAR (Burma): eastern neighbour sharing 1643 km border with Arunachal Pradesh, Nagaland, Manipur, Mizoram. Capital: Naypyidaw. Many cross-border ethnic communities. The Kaladan Multi-Modal project gives Northeast India access to the sea through Myanmar's Sittwe port. Myanmar has faced military rule since the 2021 coup — causing refugee flows to India's northeastern states.",
        example = "The legendary Tamils of Sri Lanka descend from Indian Tamil workers brought by British colonists to work on tea plantations in the 19th century. Ceylon tea is world-famous — the same Sri Lankan hills that produce world-class tea also have colonial-era bungalows where Tamil tea pluckers live. History, geography, and economy interwoven.",
        keyPoints = listOf("Sri Lanka: island, 50 km via Palk Strait; tea, gems, spices", "Buddhist majority; Tamil minority has India ties", "Myanmar: 1643 km border; northeast India shares ethnic communities", "Kaladan project: sea access for Northeast India through Myanmar"),
        source = "authored",
    ),
    "SAARC — South Asian Cooperation" to Lesson(
        explanation = "SAARC (South Asian Association for Regional Cooperation) is a regional organisation of 8 South Asian countries. FOUNDED: 1985 in Dhaka (Bangladesh). MEMBERS: India, Pakistan, Bangladesh, Nepal, Bhutan, Sri Lanka, Maldives, Afghanistan. HEADQUARTERS: Kathmandu, Nepal. AIMS: promote economic growth, social progress, cultural development, and collective self-reliance. ACHIEVEMENTS: SAARC Development Fund, SAFTA (South Asian Free Trade Agreement), SAARC Disaster Management Centre. CHALLENGES: India-Pakistan tensions have blocked many initiatives; SAARC summits have been stalled since 2016. India promotes alternative BIMSTEC (Bay of Bengal Initiative) as a supplement — includes Bangladesh, India, Myanmar, Sri Lanka, Thailand, Nepal, Bhutan. South Asia is home to 1.9 billion people — 25% of humanity — but trade within the region is only 5% of total trade (one of lowest in world).",
        example = "During COVID-19, India's PM Modi convened an emergency SAARC video summit (March 2020) — India pledged ₹150 crore COVID Emergency Fund and shared vaccines under Vaccine Maitri. India supplied vaccines to Nepal, Bhutan, Sri Lanka, Bangladesh, Myanmar — regional leadership in a health crisis.",
        keyPoints = listOf("SAARC: 8 members, founded 1985 in Dhaka, HQ in Kathmandu", "Aims: economic growth, social development, regional cooperation", "Challenged by India-Pakistan tensions — summits stalled since 2016", "BIMSTEC: India's alternative Bay of Bengal regional grouping"),
        source = "authored",
    ),
    // ── End of Class 3 SST authored lessons ──────────────────────
    // ── Class 3 EVS authored lessons (part 1: ch 1–6) ────────────
    "Animals in the Wild — Behaviour and Habitat" to Lesson(
        explanation = "Wild animals live in specific habitats that provide food, shelter, water, and suitable climate. CARNIVORES eat only meat (lions, tigers, eagles). HERBIVORES eat only plants (deer, elephants, cows). OMNIVORES eat both (bears, crows, humans). Each habitat — forest, desert, grassland, wetland, ocean — has a unique community of animals adapted to its conditions. Animal behaviour includes foraging, mating, territory marking, migration, and communication. India's biodiversity is remarkable — it has 4 UNESCO World Heritage wildlife sites and is one of 17 mega-diverse countries.",
        example = "The one-horned rhinoceros of Kaziranga (Assam): perfectly adapted to the Brahmaputra floodplain — thick skin protects against insects and thorns; excellent swimmers cross flood waters; poor eyesight compensated by acute hearing and smell. Kaziranga has 2600+ rhinos — 70% of the world's population.",
        keyPoints = listOf("Carnivores: meat only; Herbivores: plants only; Omnivores: both", "Habitat provides food, shelter, water, climate", "India: 17 mega-diverse countries, 4 UNESCO wildlife heritage sites", "Animal behaviour: foraging, mating, migration, communication"),
        source = "authored",
    ),
    "Food Chains — Who Eats Whom" to Lesson(
        explanation = "A FOOD CHAIN shows the feeding relationships between organisms — who eats whom. It always starts with a PRODUCER (green plant that makes food via photosynthesis). Then PRIMARY CONSUMERS (herbivores eat the plant). Then SECONDARY CONSUMERS (carnivores eat the herbivore). Then TERTIARY CONSUMERS (apex predators). Example: Grass → Deer → Tiger. DECOMPOSERS (fungi, bacteria) break down dead organisms, returning nutrients to soil. A FOOD WEB is multiple interconnected food chains — more realistic as most animals eat several things. Remove any link and the whole web is disrupted.",
        example = "Grass → Grasshopper → Frog → Snake → Eagle → (decomposers). This food chain in an Indian grassland shows energy flowing upward. Remove frogs (by pesticide use) → snakes starve → eagles decline → grasshoppers explode → crops destroyed. Everything is connected.",
        keyPoints = listOf("Producer → Primary consumer → Secondary → Tertiary consumer", "Decomposers recycle nutrients — essential link", "Food web = multiple chains — more realistic", "Removing one species disrupts the entire web"),
        source = "authored",
    ),
    "Forests and Biodiversity" to Lesson(
        explanation = "BIODIVERSITY means the variety of all living organisms in an area — plants, animals, fungi, bacteria. Forests are the most biodiverse ecosystems on land. India's BIODIVERSITY HOTSPOTS — regions with exceptional species richness and high threat: Western Ghats and Eastern Himalayas are two of the world's 36 hotspots. WHY BIODIVERSITY MATTERS: each species plays a role (bees pollinate crops, earthworms aerate soil, trees clean air); losing species can collapse ecosystems. India has 45,000 plant species and 91,000 animal species — among the richest in the world.",
        example = "Western Ghats: 2 million sq km strip of mountains from Gujarat to Kerala. Home to 5000+ plant species (1700 endemic — found nowhere else), 139 mammal species, 508 bird species, 179 amphibian species. The purple frog (Nasikabatrachus sahyadrensis) was discovered here in 2003 — it had been underground for 100 million years!",
        keyPoints = listOf("Biodiversity = variety of all life in an area", "India: 45,000 plant + 91,000 animal species — mega-diverse", "Western Ghats + Eastern Himalayas: 2 global biodiversity hotspots in India", "Every species has a role — biodiversity loss destabilises ecosystems"),
        source = "authored",
    ),
    "Human Impact on Wildlife" to Lesson(
        explanation = "Human activities are the leading cause of wildlife loss. THREATS: deforestation (habitat loss — the #1 threat), poaching (illegal hunting for tusks, horns, skins, traditional medicine), pollution (water, air, soil), climate change, human-wildlife conflict (tigers kill livestock; elephants raid crops). CONSERVATION RESPONSES: national parks and sanctuaries (700+ in India), Project Tiger (1973 — tiger population recovered from 1800 to 3167 by 2022), Project Elephant, wildlife corridors (connecting fragmented forests), anti-poaching laws (Wildlife Protection Act, 1972).",
        example = "Project Tiger: India had ~40,000 tigers in 1900; dropped to 1827 by 1973 due to hunting and habitat loss. PM Indira Gandhi launched Project Tiger — banning hunting, creating 53 tiger reserves. By 2022: 3167 tigers — 75% of world's wild tigers are in India. One of conservation's greatest success stories.",
        keyPoints = listOf("Main threats: deforestation, poaching, pollution, climate change", "Wildlife Protection Act (1972): bans hunting protected species", "Project Tiger: 1827 (1973) → 3167 (2022) tigers — conservation success", "India has 700+ protected areas — national parks and sanctuaries"),
        source = "authored",
    ),
    "Parts of a Plant and Their Functions" to Lesson(
        explanation = "Plants have 5 main parts. ROOT: grows underground; anchors plant; absorbs water and minerals; some store food (carrot, radish = edible roots). STEM: supports plant; transports water up (xylem) and food down (phloem); some store water (cactus) or food (potato = modified stem). LEAF: flat, green; contains chlorophyll; performs photosynthesis; has stomata for gas exchange. FLOWER: reproductive organ; attracts pollinators; produces pollen and eggs. FRUIT: develops from fertilised flower; protects seeds; aids dispersal (eaten by animals). All parts work together — the plant is a system.",
        example = "The coconut tree uses every part: roots grip sandy beach soil; the tall stem (trunk) resists cyclone winds; leaves provide shade and thatch for roofs; flower produces coconut; the fruit provides food (kernel), drink (water), oil, husk (coir rope), shell (fuel, charcoal). Called 'kalpavriksha' — the tree that fulfils all wishes.",
        keyPoints = listOf("Root: anchor + absorb water/minerals; some store food", "Stem: support + transport (xylem up, phloem down)", "Leaf: photosynthesis + gas exchange via stomata", "Flower → pollination → fruit → seed dispersal"),
        source = "authored",
    ),
    "Seed Dispersal — How Seeds Travel" to Lesson(
        explanation = "Seeds must travel away from the parent plant to avoid competing for water, light, and nutrients. DISPERSAL AGENTS: WIND — light seeds with wings (maple, dandelion parachute), or in pods that rattle; WATER — buoyant seeds (coconut floats across oceans); ANIMALS — edible fruits (birds eat berries, deposit seeds in droppings), or hooked seeds that cling to fur (Velcro was inspired by the burdock burr!); SELF-DISPERSAL — explosive pods that catapult seeds (touch-me-not/Impatiens, beans). Dispersal = survival strategy for colonising new ground.",
        example = "Dandelion clock: each seed has a tiny parachute of fine white hairs — a single dandelion plant can produce 2000 seeds that drift up to 100 km on the wind. The coconut's husk is a waterproof float — coconuts drift thousands of km across oceans, landing on new tropical beaches and germinating.",
        keyPoints = listOf("Dispersal avoids competition between parent and offspring", "Wind: light seeds with wings/parachutes (dandelion, maple)", "Water: buoyant seeds (coconut)", "Animals: edible fruits (berries) or hooked seeds (burdock, Velcro inspiration)"),
        source = "authored",
    ),
    "Plants and People — Food, Medicine, Shelter" to Lesson(
        explanation = "Plants are the foundation of human civilisation. FOOD: we eat roots (carrot), stems (potato, ginger), leaves (spinach), flowers (broccoli, cauliflower), fruits (mango, tomato), seeds (wheat, rice, dal). MEDICINE: neem (antibacterial), tulsi (immunity), turmeric (anti-inflammatory — curcumin studied by modern science), ashwagandha (stress relief), aloe vera (skin healing). SHELTER: wood for houses and furniture; bamboo for construction; coconut palm for thatching. CLOTHING: cotton, jute, linen from plants. OXYGEN: all the oxygen we breathe is produced by plants through photosynthesis.",
        example = "Turmeric (haldi): used in Indian cooking for 4000 years — the curcumin compound is now being studied by scientists worldwide for anti-cancer, anti-inflammatory, and neuroprotective properties. A spice in every Indian kitchen is simultaneously ancient medicine and cutting-edge pharmaceutical research.",
        keyPoints = listOf("We eat all 5 parts of plants — roots, stems, leaves, flowers, fruits, seeds", "Neem, tulsi, turmeric, ashwagandha: Ayurvedic medicines backed by modern science", "Wood, bamboo, thatch: plant-based shelter materials", "ALL oxygen comes from plants — our most essential service"),
        source = "authored",
    ),
    "Plants in Danger — Conservation" to Lesson(
        explanation = "Many plant species are endangered due to deforestation, over-collection, agriculture expansion, and climate change. ENDEMIC species (found only in one place) are especially vulnerable — lose the habitat, lose the species forever. CONSERVATION methods: PROTECTED FORESTS — reserved forests and national parks prohibit clearing. BOTANICAL GARDENS — living collections of rare plants (Acharya Jagadish Chandra Bose Indian Botanic Garden, Kolkata has 12,000+ species). SEED BANKS — the National Bureau of Plant Genetic Resources (Delhi) stores seeds of thousands of Indian varieties at −20°C. COMMUNITY conservation — tribal communities as guardians of sacred groves (devvans).",
        example = "Sacred Groves (Devvan/Orans): ancient Indian tradition where village communities protect a patch of forest as sacred — no cutting allowed. India has 100,000+ sacred groves, particularly in Kerala, Maharashtra, Rajasthan. These unprotected by law yet preserved by culture often contain species not found in government reserves — community conservation at its oldest.",
        keyPoints = listOf("Deforestation, over-collection, climate change threaten plants", "Endemic species: found only in one place — extinction is permanent", "Seed banks: NBPGR Delhi stores thousands of varieties at −20°C", "Sacred Groves: 100,000+ community-protected forest patches in India"),
        source = "authored",
    ),
    "Properties of Water and Its States" to Lesson(
        explanation = "Water is the only natural substance that exists in all three states at temperatures common on Earth. SOLID (ICE): below 0°C; molecules locked in rigid crystal lattice; ice floats (unusual — most solids sink in their liquid). LIQUID (WATER): 0–100°C; molecules flow freely; transparent, colourless, odourless, tasteless in pure form; universal solvent. GAS (WATER VAPOUR/STEAM): above 100°C; molecules spread freely. Water EXPANDS when it freezes (unique property) — this is why ice floats, why pipes burst in freezing temperatures, and why rocks split as water in cracks freezes.",
        example = "The Himalayan glaciers — frozen water from thousands of years of snowfall — feed India's major rivers year-round. Even when monsoon fails, glacial meltwater keeps the Ganga, Brahmaputra, and Indus flowing. These 'water towers of Asia' are now melting rapidly due to climate change — threatening water security for a billion people.",
        keyPoints = listOf("3 states: solid (ice, <0°C), liquid (water, 0–100°C), gas (vapour, >100°C)", "Ice floats — water expands when freezing (unique property)", "Pure water: colourless, tasteless, odourless", "Universal solvent — dissolves more substances than any other liquid"),
        source = "authored",
    ),
    "The Water Cycle" to Lesson(
        explanation = "The WATER CYCLE (hydrological cycle) is Earth's continuous recycling of water — the same water has been on Earth for 4 billion years. Steps: EVAPORATION — Sun heats water in oceans/lakes/rivers → water vapour rises. TRANSPIRATION — plants release water vapour through stomata (together = evapotranspiration). CONDENSATION — rising vapour cools → tiny water droplets form → clouds. PRECIPITATION — droplets join, grow heavy → fall as rain, snow, sleet. COLLECTION — water collects in oceans, lakes, rivers. INFILTRATION — some soaks into ground → groundwater. The cycle then repeats endlessly. The Sun's energy drives the entire cycle.",
        example = "The water in your body has been through this cycle billions of times — the water molecule you drink today may have been in a dinosaur, an ancient ocean, a Himalayan glacier, and a raindrop in the Amazon, all before reaching you. Water is eternal and recycled.",
        keyPoints = listOf("Evaporation → Condensation → Precipitation → Collection → repeat", "Sun drives the entire cycle — energy source", "Transpiration: plants add water vapour (evapotranspiration)", "Infiltration: groundwater recharge — critical for wells and aquifers"),
        source = "authored",
    ),
    "Sources of Water — Rivers, Wells, Rain" to Lesson(
        explanation = "India has diverse water sources. SURFACE WATER: rivers (Ganga, Brahmaputra, Godavari — fed by monsoon and glaciers), lakes (Dal, Chilika, Wular), ponds and tanks (traditional village storage). GROUNDWATER: wells (kuan), tube wells (boring) — tapping underground aquifers; 60% of India's irrigation and 85% of drinking water comes from groundwater. RAINWATER: collected from rooftops (harvesting) or in community ponds. GLACIERS: Himalayan glaciers feed north India's rivers year-round. OCEAN: saltwater (97% of Earth's water) — needs desalination. India's water challenge: uneven distribution — Cherrapunji gets 11,000mm/year; Jaisalmer gets 100mm/year.",
        example = "Rajasthan's Thar Desert receives 100mm of rain per year — one of India's most arid regions. Yet traditional communities built a sophisticated water management system: kund (underground cisterns), baoli (stepwells), and johad (earthen ponds) to collect every drop of rain. Traditional engineering solving modern problems.",
        keyPoints = listOf("Surface: rivers, lakes, ponds — seasonal, visible", "Groundwater: 85% of India's drinking water — wells and tube wells", "India's challenge: uneven rainfall — 100mm (Jaisalmer) to 11,000mm (Cherrapunji)", "Glaciers: perennial source for north India's rivers"),
        source = "authored",
    ),
    "Water Conservation — Why Every Drop Counts" to Lesson(
        explanation = "Only 3% of Earth's water is fresh — and most of that is frozen. Less than 1% is accessible for human use. India faces severe water stress — NITI Aayog predicts 21 major cities will run out of groundwater by 2030. CONSERVATION methods: REDUCE use (shorter showers, fix leaks, turn off taps); REUSE (use rice-washing water to water plants); RECYCLE (treated wastewater for gardens); RAINWATER HARVESTING (collect roof runoff); DRIP IRRIGATION (30–50% less water than flood irrigation); CHECK DAMS (slow runoff, recharge groundwater). The mantra: 'Catch water where it falls.'",
        example = "Rajendra Singh ('Waterman of India', Stockholm Water Prize 2015): in 1985 he went to Alwar district (Rajasthan) — a drought-hit area. Over 30 years, working with villagers, he rebuilt 11,000 johads (traditional ponds). Result: 5 rivers that had dried up started flowing again; groundwater rose 6 metres; agriculture revived. Traditional knowledge + community action = water miracle.",
        keyPoints = listOf("Only ~0.3% of Earth's water is accessible freshwater", "21 Indian cities face groundwater crisis by 2030 (NITI Aayog)", "Conservation: reduce, reuse, recycle, harvest, drip irrigate", "Rajendra Singh: revived 5 rivers by rebuilding traditional johads — community conservation"),
        source = "authored",
    ),
    // ── End of Class 3 EVS authored lessons part 1 ───────────────
    // ── Class 3 EVS authored lessons (part 2: ch 7–14) ───────────
    "Body Language and Gestures" to Lesson(
        explanation = "COMMUNICATION is sharing information or feelings. BODY LANGUAGE is non-verbal communication using facial expressions, gestures, posture, and eye contact — it conveys 55–65% of our communication (more than words!). Common gestures: nod = yes; shake head = no; thumbs up = good; folded hands (Namaste) = respectful greeting. Facial expressions of basic emotions (happiness, sadness, anger, fear, surprise, disgust) are UNIVERSAL — recognised across all cultures. However, some gestures are CULTURE-SPECIFIC — the head wobble in South India means yes; the same movement in the West means 'I'm not sure'.",
        example = "Kathakali — Kerala's classical dance-drama — communicates entire stories through hand gestures (mudras), eye movements, and facial expressions without a single word. Over 500 gestures (hastas) each with specific meaning. This ancient art shows how complete a language body can be — no words needed.",
        keyPoints = listOf("Body language: facial expression, gesture, posture — 55–65% of communication", "Namaste: respectful Indian greeting — palms together", "Basic emotions are universal; specific gestures are cultural", "Kathakali: storytelling entirely through body language"),
        source = "authored",
    ),
    "Sign Language and Braille — Communication for All" to Lesson(
        explanation = "INCLUSIVE COMMUNICATION ensures everyone can communicate regardless of ability. INDIAN SIGN LANGUAGE (ISL): uses hand shapes, facial expressions, and body movements — primary language of India's ~18 million deaf citizens. ISL was recognised as an official language of instruction for the deaf in 2022. BRAILLE: Louis Braille (blind from age 3) invented a system of raised dots in 1824 — 6 dots in different arrangements represent letters, numbers, and punctuation. Read by fingertip. Used by visually impaired people worldwide. India's braille books are produced by NIVH (National Institute for the Visually Handicapped), Dehradun.",
        example = "Helen Keller — blind and deaf from 19 months — learned to read, write, and speak through Anne Sullivan's patient teaching using tactile sign language. She graduated from Harvard (first deaf-blind person), wrote 12 books, and lectured worldwide. Communication unlocks human potential — no disability should silence anyone.",
        keyPoints = listOf("ISL: Indian Sign Language — hand shapes + facial expressions; 18 million deaf users", "ISL recognised as official instruction language (2022)", "Braille: raised dots read by fingertip — invented 1824 by Louis Braille", "NIVH Dehradun: India's centre for braille and visual impairment education"),
        source = "authored",
    ),
    "Animal Communication — Sound, Colour, Dance" to Lesson(
        explanation = "Animals communicate to find mates, warn of danger, establish territory, and coordinate group activities. SOUND: birdsong (territory and mating), whale songs (travel thousands of km underwater), elephant infrasound (too low for human ears — communicates across forests), cricket chirping (temperature indicator). COLOUR: cuttlefish change colour in milliseconds (camouflage and communication), peacock feathers (mate attraction), poison dart frogs' bright colours (warning: I am toxic). MOVEMENT/DANCE: honeybee waggle dance (direction and distance of food), firefly flashing patterns (species-specific mating signal). CHEMICAL: ants and bees use pheromones to communicate trail, alarm, and identity.",
        example = "The Indian peacock's courtship dance: spreads iridescent tail feathers (200+ with eye-spots), shakes them to create a rustling sound, and dances before the peahen. The feather pattern is genetically linked to health — the peahen chooses the healthiest mate by assessing the tail. Nature's most spectacular communication.",
        keyPoints = listOf("Sound: birdsong, whale songs, elephant infrasound, cricket chirping", "Colour: warning (poison frogs), attraction (peacock), camouflage (cuttlefish)", "Dance: honeybee waggle dance encodes direction and distance to food", "Chemical: pheromones in ants and bees — trail, alarm, identity"),
        source = "authored",
    ),
    "Signals and Signs in Daily Life" to Lesson(
        explanation = "SIGNS AND SIGNALS communicate information quickly and universally — often without words. TRAFFIC SIGNALS: Red = stop; Amber = slow; Green = go — standardised worldwide since 1868. ROAD SIGNS: warning triangles (danger ahead), prohibition circles (no entry, speed limit), information rectangles (directions, facilities). HAZARD SYMBOLS: skull and crossbones (poison), flame (flammable), corrosive drops (acid). WEATHER SYMBOLS: on maps and apps — sun, cloud, lightning bolt. MARITIME: lighthouses guide ships; signal flags communicate between vessels. All of these are VISUAL LANGUAGES — instantly understood across barriers of language.",
        example = "The Red Cross symbol: created 1863 by Henri Dunant. A red cross on white background (reverse of Swiss flag — tribute to Dunant's nationality) universally signals medical aid and humanitarian protection. Even in war zones, Red Cross vehicles and hospitals are legally protected from attack under international law. One symbol changed warfare.",
        keyPoints = listOf("Traffic signals: Red=stop, Amber=slow, Green=go — global standard since 1868", "Hazard symbols: skull/crossbones=poison, flame=flammable — no words needed", "Red Cross: universal medical/humanitarian symbol — legally protected in war", "Signs are visual languages — transcend spoken language barriers"),
        source = "authored",
    ),
    "Birds — Body Parts Adapted for Flight" to Lesson(
        explanation = "Birds are uniquely adapted for flight. KEY ADAPTATIONS: HOLLOW BONES — lightweight, air-filled (some connected to respiratory system); weight ~15% of body mass vs 30% in mammals. WINGS — modified forelimbs; asymmetric flight feathers create lift and thrust. FEATHERS — three types: flight feathers (asymmetric, rigid — lift/thrust), contour feathers (streamline body), down feathers (insulation). KEEL BONE — enlarged sternum where powerful flight muscles attach. AIR SACS — 9 air sacs connected to lungs; birds extract oxygen on BOTH inhalation AND exhalation — more efficient than mammals. BEAK — replaces heavy teeth and jaw (weight saving).",
        example = "The Peregrine Falcon — world's fastest bird (386 km/h in dive). Its teardrop body shape, swept-back wings, and special nostril baffles (prevent air pressure from bursting lungs at speed) are all flight adaptations. It also has a third eyelid (nictitating membrane) that clears debris at high speed — like built-in goggles.",
        keyPoints = listOf("Hollow bones: lightweight — only 15% of body mass", "Feathers: flight (asymmetric), contour (streamlining), down (insulation)", "Air sacs: extract oxygen on both inhale and exhale — more efficient than mammals", "Beak replaces heavy teeth — weight saving for flight"),
        source = "authored",
    ),
    "Different Types of Birds and Their Beaks" to Lesson(
        explanation = "A bird's beak is its primary tool — shaped by evolution to match its food. HOOKED BEAK (eagles, owls): tear meat from prey. LONG, POINTED BEAK (kingfisher, herons): spear fish. FLAT, BROAD BEAK (ducks): filter food from water. CURVED BEAK (flamingo): upside-down filter feeding. SHORT, STRONG BEAK (finches, sparrows): crack hard seeds. LONG, CURVED BEAK (sunbirds, hummingbirds): reach deep into flowers for nectar. CHISEL BEAK (woodpeckers): drill into wood for insects. SIEVE-LIKE BEAK (pelicans): scoop fish. Each beak type is a perfect tool — Charles Darwin's study of Galápagos finches' different beaks was a key insight leading to his theory of evolution.",
        example = "The Indian Flamingo at Nal Sarovar (Gujarat): its beak is designed upside-down for filter-feeding — the hooked beak is held inverted in water, the fleshy tongue pumps water in and out like a piston, and comb-like lamellae strain out algae and brine shrimps. A completely unique beak for a completely unique feeding method.",
        keyPoints = listOf("Hooked: raptors (eagles, owls) — tear meat", "Long pointed: kingfisher, heron — spear fish", "Short strong: finches — crack seeds", "Curved/filter: flamingo — filter algae from water upside-down"),
        source = "authored",
    ),
    "How Humans Learnt to Fly — History of Aviation" to Lesson(
        explanation = "Humans dreamed of flight for millennia — from Icarus myths to Leonardo da Vinci's ornithopter designs. KEY MILESTONES: 1783 — Montgolfier brothers' hot air balloon (first human flight, Paris). 1903 — Wright Brothers' first powered flight (12 seconds, 37 metres, Kitty Hawk). 1909 — Louis Blériot crossed the English Channel. 1947 — Chuck Yeager broke the sound barrier (1125 km/h). 1969 — Apollo 11 landed on the Moon (powered by rocket aviation). India's aviation history: 1911 — first airmail flight in India (Allahabad to Naini, 13 km). Air India founded 1932 by JRD Tata — India's pioneering aviator who himself flew the first Air India flight.",
        example = "JRD Tata — India's aviation pioneer. In 1932 he flew from Karachi to Mumbai carrying India's first airmail. He founded Tata Airlines (later Air India). A passionate aviator himself, he held India's first commercial pilot's licence. Today India is the 3rd largest aviation market in the world — from 13 km in 1911 to 150 million passengers annually.",
        keyPoints = listOf("1783: Montgolfier hot air balloon — first human flight", "1903: Wright Brothers — first powered aeroplane (12 sec, 37 m)", "India 1911: first airmail Allahabad-Naini", "JRD Tata: India's aviation pioneer, founded Tata Airlines (Air India)"),
        source = "authored",
    ),
    "Air — Properties and Uses" to Lesson(
        explanation = "AIR is a mixture of gases surrounding Earth. PROPERTIES: air has MASS (an inflated balloon weighs more than deflated — air adds weight); air has PRESSURE (pushes in all directions — 101,325 Pa at sea level); air is COMPRESSIBLE (can be squeezed into smaller volume); air is ELASTIC (springs back when pressure released); moving air has FORCE (wind). USES OF AIR: we breathe it (oxygen for respiration); plants use CO₂ for photosynthesis; nitrogen in fertilisers; wind energy (windmills, sailing); compressed air in tyres, brakes, air tools; aeroplanes use air for lift and combustion.",
        example = "India's wind energy: Tamil Nadu, Rajasthan, and Gujarat harness wind power — India is the 4th largest wind energy producer globally (42 GW installed, 2023). The Muppandal Wind Farm in Tamil Nadu (Asia's largest onshore wind farm) has thousands of turbines — converting moving air into clean electricity for millions of homes.",
        keyPoints = listOf("Air has mass, pressure, and is compressible and elastic", "Composition: 78% N₂, 21% O₂, 0.04% CO₂, rest traces", "Uses: respiration, photosynthesis, wind energy, tyres, aviation", "India: 4th largest wind energy producer — Tamil Nadu, Rajasthan, Gujarat"),
        source = "authored",
    ),
    "The Water Cycle and How Rain Forms" to Lesson(
        explanation = "Rain forms through the water cycle. EVAPORATION: sunlight heats oceans and water bodies → water molecules escape as vapour (invisible gas). RISING: warm, moist air rises — it is less dense. COOLING: at higher altitude, air cools → water vapour CONDENSES around tiny dust/pollen particles (condensation nuclei) forming tiny droplets. CLOUD FORMATION: billions of tiny droplets together = cloud. DROPLET GROWTH: droplets collide and merge, growing heavier. PRECIPITATION: when large enough, they fall as RAIN (warm = liquid drops), SNOW (cold = ice crystals), SLEET (mixture), HAIL (thunderstorm = layers of ice). India receives 1170 mm average rainfall — almost entirely from the SW Monsoon.",
        example = "How a thunderstorm forms over the Western Ghats: moist Arabian Sea air hits the Western Ghats hills and is forced upward (orographic lift). Rising rapidly, it cools, condenses → massive cumulonimbus clouds form → heavy rain on the Ghats (Coorg gets 2500 mm/year). The leeward (eastern) side is a 'rain shadow' — much drier.",
        keyPoints = listOf("Evaporation → Rising → Cooling → Condensation → Cloud → Precipitation", "Condensation needs nuclei: dust/pollen particles for droplets to form around", "Rain, snow, sleet, hail = different precipitation types (temperature-dependent)", "Orographic rain: moist air forced up hills → rapid cooling → heavy rain"),
        source = "authored",
    ),
    "Monsoon — India's Lifeline" to Lesson(
        explanation = "The MONSOON is India's defining weather phenomenon — delivering 70–80% of annual rainfall in 4 months (June–September). MECHANISM: in summer, land heats faster than sea → low pressure over India → moist SW winds blow from Arabian Sea and Bay of Bengal → warm, moist air rises over India → condenses → heavy rainfall. ONSET: Kerala, June 1 (approximately) → advances NE across the country by July. RETREAT: beginning in NW India in September, complete by November. The NE (winter) monsoon brings rain to Tamil Nadu and South India in Oct–Dec. SIGNIFICANCE: feeds 140 crore people; fills reservoirs, rivers, and groundwater; drives agriculture; floods rivers; can cause droughts if delayed.",
        example = "The arrival of the monsoon in Kerala is treated like a celebration — the 'Mango Showers' (pre-monsoon rains in May) ripen mangoes; then the burst of the monsoon drenches Kerala with 300–400 mm in the first few days. Farmers across India watch TV weather reports anxiously — the monsoon's timing and intensity determine whether there is prosperity or hardship.",
        keyPoints = listOf("SW Monsoon: June–September — 70–80% of India's annual rainfall", "Mechanism: land-sea pressure difference draws moist ocean winds inland", "Enters Kerala ~June 1; covers all India by July", "NE Monsoon: Oct–Dec — brings rain to Tamil Nadu and SE India"),
        source = "authored",
    ),
    "Effects of Rain — Floods and Droughts" to Lesson(
        explanation = "Rain brings life but extremes cause disasters. FLOODS: excessive rain causes rivers to overflow, inundating land. Causes: heavy rainfall, deforestation (soil can't absorb water), dam releases, cyclones. Effects: crop loss, disease (malaria, leptospirosis), displacement, infrastructure damage. DROUGHTS: insufficient rainfall for extended period. Causes: monsoon failure, El Niño, deforestation. Effects: crop failure, famine, water scarcity, migration. India experiences BOTH extremes often simultaneously — floods in Northeast, drought in Rajasthan in the same year. Climate change is making both more frequent and severe. NDMA (National Disaster Management Authority) coordinates flood and drought response.",
        example = "2023 Himachal Pradesh: unprecedented cloudbursts caused flash floods — 428 dead, 12,000 displaced, ₹10,000 crore damage. Same year: Karnataka districts had drought, farmers lost crops. One country, one monsoon, two completely opposite catastrophes simultaneously — India's water challenge in one year.",
        keyPoints = listOf("Floods: excess rain → river overflow; worsened by deforestation and urbanisation", "Droughts: monsoon failure → crop loss, famine, migration", "India faces both extremes often in the same year", "NDMA: India's disaster management authority — flood and drought response"),
        source = "authored",
    ),
    "Rainwater Harvesting — Collecting Every Drop" to Lesson(
        explanation = "RAINWATER HARVESTING (RWH) collects and stores rain before it runs off. Methods: ROOFTOP RWH — gutters collect rain from roofs → filtered → stored in underground tank or used to recharge groundwater through a recharge pit. SURFACE RUNOFF HARVESTING — contour bunds, check dams, johads slow runoff and allow it to percolate into ground. UNDERGROUND CISTERNS — kund, tanka in Rajasthan. BENEFITS: reduces dependence on municipal water; recharges groundwater; reduces flooding; saves money. Chennai mandates RWH for all buildings — after 2001 implementation, groundwater levels rose significantly. National Water Policy encourages RWH as a priority.",
        example = "Chennai's rooftop rainwater harvesting revolution: after severe water crisis in 2001, Tamil Nadu made rooftop RWH compulsory for all buildings. Within 5 years, groundwater levels in Chennai rose by 2–5 metres in many areas. A policy decision turned crisis into solution — rooftop RWH is now mandatory in many Indian cities.",
        keyPoints = listOf("Rooftop RWH: gutters → filter → underground tank or recharge pit", "Johad, kund, tanka: traditional Rajasthani RWH structures", "Chennai made RWH compulsory (2001) → groundwater rose 2–5 metres", "RWH reduces flooding, recharges groundwater, reduces water bills"),
        source = "authored",
    ),
    "Why We Cook Food" to Lesson(
        explanation = "Cooking transforms raw ingredients into safe, nutritious, digestible, and flavourful food. WHY COOK? SAFETY: heat kills harmful bacteria, viruses, and parasites (Salmonella in chicken, E. coli in vegetables). DIGESTIBILITY: cooking breaks down plant cell walls and protein structures — easier for our digestive system. NUTRITION RELEASE: cooking releases carotenoids (lycopene in tomatoes) and other nutrients that are locked in raw cells. PALATABILITY: cooking creates flavour compounds (Maillard reaction — brown crust on roti), softens textures. PRESERVATION: pickling, smoking, and drying preserve food longer. However, some nutrients (Vitamin C, folate) are destroyed by heat — balance raw and cooked foods.",
        example = "The Maillard reaction — why bread crust, roasted dal, and grilled paneer taste so good: when proteins and sugars are heated above 140°C, they react to form hundreds of new flavour compounds. This chemical reaction (discovered by Louis-Camille Maillard, 1912) is responsible for the distinctive taste of all roasted, toasted, and baked Indian foods.",
        keyPoints = listOf("Cooking kills pathogens: bacteria, viruses, parasites", "Cooking improves digestibility — breaks down tough plant cell walls", "Maillard reaction: browning creates complex flavours (roti crust, roasted dal)", "Vitamin C and folate are destroyed by heat — balance raw and cooked"),
        source = "authored",
    ),
    "Methods of Cooking — Boiling, Roasting, Frying, Steaming" to Lesson(
        explanation = "Different cooking methods suit different foods and create different textures and flavours. BOILING (100°C, water): dal, rice, pasta, vegetables — gentle, uniform heat, nutrients leach into water. STEAMING (100°C, steam): idli, dhokla, momos — no water contact, retains most nutrients, no added fat. ROASTING/BAKING (dry heat, 150–250°C): roti on tawa, bhutta (corn), tandoori — browning and flavour development via Maillard reaction. FRYING (fat, 160–200°C): deep fry (samosa, puri), shallow fry (dosa, paratha) — fast cooking, crispy texture, higher calorie. PRESSURE COOKING: steam at higher pressure (120°C) — faster cooking, retains nutrients. SLOW COOKING (dum): sealed vessel, low heat — dal makhani, biryani — deep flavours.",
        example = "The Indian idli — a masterpiece of food science: fermented batter (lactic acid bacteria + yeast produce CO₂ and lactic acid overnight) → poured into mould → steamed at 100°C. Result: light, fluffy, perfectly cooked, probiotic, easily digestible, low-fat, protein-rich. South India's perfect food — the result of centuries of culinary science.",
        keyPoints = listOf("Steaming: healthiest — no fat, retains nutrients (idli, dhokla)", "Boiling: uniform cooking; some nutrients leach into water (drink the water!)", "Roasting/Baking: dry heat, browning, complex flavours (roti, tandoori)", "Pressure cooking: faster, higher temperature, nutrient retention"),
        source = "authored",
    ),
    "Changes During Cooking — Physical and Chemical" to Lesson(
        explanation = "Cooking involves both physical and chemical changes. PHYSICAL CHANGES: no new substance forms; reversible. Chopping (changes shape), dissolving sugar in water (sugar can be recovered), freezing water to ice (melt it back). CHEMICAL CHANGES: new substances with different properties form; irreversible. Cooking an egg (proteins denature permanently — cannot 'uncook'), baking bread (yeast produces CO₂ — dough rises, cannot reverse), burning food (carbon + gases form), making curd (bacteria convert milk sugar to lactic acid — cannot reverse). SIGNS of chemical change: new smell, colour change, gas production, irreversible change in texture.",
        example = "Making dosa: grind rice and urad dal → add water → leave overnight (CHEMICAL: fermentation — bacteria produce CO₂ and lactic acid, batter becomes tangy and aerated) → pour on hot tawa → spreading is PHYSICAL → cooking is CHEMICAL (proteins set, starches gelatinise, browning occurs). One dish, multiple changes.",
        keyPoints = listOf("Physical: shape/state changes, reversible — chopping, dissolving, freezing", "Chemical: new substance, irreversible — cooking egg, burning, fermentation", "Signs of chemical change: new smell, colour, gas, irreversible texture", "Cooking involves BOTH types — physical (cutting) + chemical (heat transforms)"),
        source = "authored",
    ),
    "Fuels for Cooking — Old and New" to Lesson(
        explanation = "The fuel we use for cooking affects health, environment, and economy. TRADITIONAL/BIOMASS: wood, dried cow dung (upla), agricultural waste — used by ~650 million Indians. Problem: incomplete combustion produces smoke (particulate matter, CO) — WHO links indoor air pollution to 500,000+ Indian deaths/year, mainly women who cook. LPG: Liquefied Petroleum Gas — clean-burning, convenient. PM Ujjwala Yojana (2016) provided free LPG connections to 90 million BPL (below poverty line) women. PIPED NATURAL GAS (PNG): in city homes — cleaner, no cylinder storage. BIOGAS: animal dung + water in sealed tank → bacteria produce methane → clean fuel. SOLAR COOKERS: parabolic mirror focuses sunlight → 200°C. ELECTRIC/INDUCTION: cleanest, efficient — depends on electricity grid cleanliness.",
        example = "Before Ujjwala Yojana, Kamla Devi in rural Bihar cooked on a chulha (open wood fire) — spending 3 hours daily collecting wood, breathing toxic smoke for years. After getting a free LPG cylinder under Ujjwala, she cooks in 20 minutes, her home air is clean, and she uses the 3 hours for income-generating work. One policy change, multiple life improvements.",
        keyPoints = listOf("Biomass: 650 million Indians still use wood/dung — indoor air pollution kills 500,000+/year", "LPG: clean burning — Ujjwala Yojana: 90 million free connections to poor women", "Biogas: cow dung → methane — clean fuel from waste", "Solar cooker: free fuel, no pollution — parabolic mirror reaches 200°C"),
        source = "authored",
    ),
    // ── End of Class 3 EVS authored lessons part 2 ───────────────
    // ── Class 3 EVS authored lessons (part 3: ch 15–22) ──────────
    "Means of Transport — Land" to Lesson(
        explanation = "Land transport moves people and goods over ground. ROAD TRANSPORT: the most flexible — door-to-door delivery. Vehicles range from bicycles and auto-rickshaws to buses, trucks, and cars. India has 6.3 million km of roads — 2nd largest network globally. RAIL TRANSPORT: Indian Railways — world's 4th largest network (67,956 km track), carries 23 million passengers daily, 3 million tonnes of freight. Types: local trains, express, Rajdhani, Shatabdi, Vande Bharat (160 km/h), Jan Shatabdi (affordable). ROAD vs RAIL: roads are flexible (any destination), rail is faster for long distances and more fuel-efficient for heavy cargo. India's DEDICATED FREIGHT CORRIDORS (Eastern and Western DFC) will separate cargo from passenger trains — revolutionising logistics.",
        example = "The Mumbai local train network — 465 km of track, 6200 trains daily, 7.5 million passengers — the most intensively used railway in the world. Runs every 2–3 minutes during peak hours. Without it, Mumbai's economy stops. It carries more people in a day than the entire population of many countries.",
        keyPoints = listOf("Road: flexible, door-to-door — India has 6.3 million km (2nd largest)", "Rail: Indian Railways — 67,956 km, 23 million passengers daily (4th largest)", "Vande Bharat: 160 km/h — India's fastest train", "Dedicated Freight Corridors: separating cargo from passenger trains"),
        source = "authored",
    ),
    "Means of Transport — Water and Air" to Lesson(
        explanation = "WATER TRANSPORT: INLAND — ferries and boats on rivers (Brahmaputra, Ganga, Kerala backwaters), canals. National Waterways: India has 111 national waterways — NW1 (Ganga, Allahabad to Haldia, 1620 km) is busiest. SEA — cargo ships carry 90% of world trade volume; India has 12 major ports (JNPT Mumbai handles most containers). Kerala's ferry system: 30 million passengers/year on backwater ferries. AIR TRANSPORT: fastest mode. India has 148 operational airports (2024). Busiest: IGI Delhi (72 million passengers/year). Airlines: Air India, IndiGo (largest), SpiceJet. UDAN scheme: connects 50+ small cities with subsidised flights. India is the 3rd largest aviation market — projected to be 1st by 2040.",
        example = "The Inland Waterways Authority of India is developing NW1 (Ganga) for cargo transport — reducing truck traffic on roads, saving fuel, and cutting emissions. A cargo vessel on the river burns 5× less fuel per tonne-km than a truck. Ancient water route being revived for modern logistics.",
        keyPoints = listOf("Inland water: ferries on Ganga, Brahmaputra, Kerala backwaters; 111 national waterways", "Sea: 12 major ports; JNPT Mumbai = busiest container port", "Air: 148 airports; IndiGo = largest airline; India = 3rd largest market", "UDAN: affordable regional flights — 50+ small cities connected"),
        source = "authored",
    ),
    "How Transport Has Changed Over Time" to Lesson(
        explanation = "Transport has transformed from slow, animal-powered movement to fast, mechanised, and now electrified travel. ANCIENT: bullock carts, horses, palanquins (doli), boats — journeys of hundreds of km took weeks. COLONIAL ERA: railways (1853) revolutionised India — 34 km in hours vs weeks by cart. INDEPENDENCE ERA: roads expanded; trucks replaced bullock carts for goods. MODERN: motorways, metro rail, aeroplanes, container ships. FUTURE: electric vehicles (no emissions), hyperloop (1000 km/h), urban air mobility (air taxis), autonomous vehicles. India's ELECTRIC VEHICLE MISSION aims for 30% EV sales by 2030. Transport evolution = human civilisation evolution.",
        example = "India's first railway (April 16, 1853): the steam locomotive 'Sahib' pulled 14 carriages from Bombay (Bori Bunder) to Thane — 34 km in 75 minutes at 45 km/h. Crowds lined the route. Today, Vande Bharat covers the same distance in 15 minutes at 160 km/h. 170 years, 3.5× speed increase — but the journey of transformation continues with electric trains and bullet trains on the horizon.",
        keyPoints = listOf("Ancient: bullock carts, horses, boats — weeks for long journeys", "1853: India's first railway — Bombay to Thane, 34 km", "Today: Vande Bharat (160 km/h); Mumbai Metro; Air India", "Future: EVs, hyperloop, air taxis — India targeting 30% EV by 2030"),
        source = "authored",
    ),
    "Importance of Transport in Daily Life" to Lesson(
        explanation = "Transport is the circulatory system of the economy — without it, everything stops. AGRICULTURE: PMGSY all-weather roads connect farms to mandis → farmers sell fresh produce → less spoilage → better income. HEALTHCARE: ambulances on good roads reach patients faster → saves lives. E-Sanjeevani telemedicine + drone medicine delivery (Telangana, Meghalaya) extending healthcare reach. EDUCATION: school buses, bicycles (Saraswati Cycle Yojana) help girls attend school. ECONOMY: efficient transport reduces cost of goods — lower transport cost = lower food prices for consumers. DISASTER RESPONSE: roads and helicopters enable relief to flood/earthquake-hit areas. India's Logistics Policy (2022) aims to reduce logistics cost from 13–14% of GDP to <8% (global benchmark).",
        example = "Drone delivery of medicines to remote villages: Telangana's 'Medicine from the Sky' project delivers blood products and vaccines by drone to 16 Primary Health Centres — each drone covers 10 km in 12 minutes vs 45 minutes by road. Transport innovation directly saves lives in India's remote areas.",
        keyPoints = listOf("Roads connect farms to markets → reduce post-harvest loss → better farmer income", "Ambulances need good roads — transport response time = lives saved", "Drones: medicine delivery to remote areas — Telangana's 'Medicine from the Sky'", "India logistics cost: 13-14% of GDP — target < 8% (global benchmark)"),
        source = "authored",
    ),
    "Types of Jobs and Occupations" to Lesson(
        explanation = "India's workforce has hundreds of occupations across three sectors. PRIMARY SECTOR: directly uses natural resources — farming (42% of workforce), fishing, mining, forestry. SECONDARY SECTOR: transforms raw materials — factory workers, construction workers, artisans. TERTIARY SECTOR (services): provides services — teachers, doctors, software engineers, shopkeepers, transport workers. PROFESSIONAL occupations require degrees and licences (doctor, lawyer, engineer). SKILLED TRADES require vocational training (electrician, plumber, carpenter). UNSKILLED LABOUR requires physical work (porter, construction labourer). ENTREPRENEURSHIP: starting one's own business — India has the world's 3rd largest startup ecosystem. All occupations contribute to society's functioning.",
        example = "The Delivery Gig Economy: Swiggy, Zomato, Amazon, and Dunzo have created millions of 'gig worker' delivery jobs — flexible, app-based, no fixed employer. India has 15 million gig workers. A new occupation type that didn't exist 10 years ago. Technology creates new categories of work every decade.",
        keyPoints = listOf("Primary: farming, fishing, mining (42% of India's workforce)", "Secondary: factories, construction, artisans", "Tertiary (services): teachers, doctors, IT, transport, shops", "India: 3rd largest startup ecosystem; gig economy: 15 million workers"),
        source = "authored",
    ),
    "Tools and Equipment Used at Work" to Lesson(
        explanation = "Every occupation uses specific tools that extend human ability. FARMER: plough/tractor (till soil), sickle/harvester (cut crops), thresher (separate grain), pump (irrigation). DOCTOR: stethoscope (listen to body), thermometer (temperature), syringe (inject medicine), X-ray machine (see inside body). CARPENTER: saw (cut wood), hammer (drive nails), chisel (shape wood), plane (smooth surfaces). POTTER: potter's wheel (shape clay), kiln (fire clay). TAILOR: sewing machine, scissors, measuring tape, needle and thread. ICT WORKER: computer, keyboard, internet. Tools evolve with technology — the farmer's plough → tractor; the accountant's abacus → computer. Choosing and using the right tool correctly = skill.",
        example = "The Indian traditional carpenter (sutradhar/badhai): uses only hand tools — chisel, adze, hand saw, wooden mallet. Creates intricate temple carvings and furniture using techniques passed down for centuries, with precision matching modern machines. Traditional tools in skilled hands produce irreplaceable artistry.",
        keyPoints = listOf("Each occupation has specific tools extending human ability", "Farmer: plough→tractor, sickle→harvester, pump for irrigation", "Doctor: stethoscope, thermometer, syringe, X-ray", "Tools evolve: abacus→calculator→computer; plough→tractor"),
        source = "authored",
    ),
    "Dignity of Labour — All Work is Honourable" to Lesson(
        explanation = "DIGNITY OF LABOUR means recognising that all honest work has value and deserves respect — no job is superior or inferior based on type. Every occupation contributes to society's functioning: the farmer grows food, the sweeper keeps streets clean, the teacher educates children, the nurse heals the sick. Without any one of these, society breaks down. India's Constitution (Article 17) abolished untouchability — the caste-based practice of treating certain occupations as 'impure'. MAHATMA GANDHI practised dignity of labour: he cleaned toilets at his ashram, spun khadi himself, and cooked — demonstrating that no work is below anyone. DR. B.R. AMBEDKAR: fought against caste discrimination that assigned degrading work to lower castes.",
        example = "Laxmi Sargara — India's first woman auto-rickshaw driver (Jaipur, 1988). Faced ridicule and harassment. Today India has 50,000+ women auto-drivers. She said: 'No work is shameful if it keeps your family fed and children in school.' Dignity of labour is lived, not just preached — and it changes society.",
        keyPoints = listOf("All honest work has equal value and deserves respect", "Article 17: Constitution abolished untouchability (caste-based work discrimination)", "Gandhi: cleaned toilets, spun khadi himself — dignity through action", "Every occupation contributes — society needs all of them"),
        source = "authored",
    ),
    "Challenges Workers Face" to Lesson(
        explanation = "Workers in India face diverse challenges depending on their occupation and status. INFORMAL WORKERS (90% of India's workforce): no written contracts, no guaranteed wages, no social security, no paid leave. MIGRANT WORKERS: away from family, unsafe housing, risk of exploitation. FARM WORKERS: weather uncertainty, low prices, high debt — India's agrarian distress has caused 300,000+ farmer suicides in 20 years. HAZARDOUS WORK: construction workers (falls, no helmets), sanitation workers (manual scavenging — banned but persists), child labour (illegal but 4.35 million child workers per 2011 census). GOVERNMENT RESPONSE: MNREGA (100 days guaranteed work), ESI (health insurance), EPF (pension), Shramik cards. 'Shram Yogi Maandhan' — pension for informal workers.",
        example = "The construction worker: builds the buildings where others live and work, yet has no home security themselves. No hard hat, no safety harness, no formal contract — injured workers often receive no compensation. The Building and Other Construction Workers Act (1996) provides welfare funds — but implementation remains weak. 50 million construction workers deserve better.",
        keyPoints = listOf("90% of India's workforce is informal — no contracts or social security", "MNREGA: 100 days guaranteed rural work — safety net for poor", "Farmer distress: 300,000+ farmer suicides in 20 years — debt, low prices", "Child labour: illegal, but 4.35 million child workers (2011 census)"),
        source = "authored",
    ),
    "Emotions — Identifying and Understanding Feelings" to Lesson(
        explanation = "EMOTIONS are feelings that arise in response to situations — they influence our thoughts, behaviour, and relationships. PRIMARY EMOTIONS (universal): joy, sadness, anger, fear, surprise, disgust — recognised across all cultures (Paul Ekman's research). SECONDARY EMOTIONS (learned): pride, shame, guilt, jealousy, embarrassment, love. Emotions are INFORMATION — they tell us about our inner state and needs. Fear signals danger; anger signals a boundary crossed; sadness signals loss; joy signals something good. Emotions are VALID — all feelings are acceptable; not all BEHAVIOURS are. 'I feel angry' is valid; hitting someone is not. EMOTIONAL INTELLIGENCE (EQ) — the ability to understand and manage emotions — predicts life success as much as IQ.",
        example = "Ancient Indian wisdom on emotions: the Navarasa (nine emotions/rasas) in classical Indian arts — Shringara (love), Hasya (joy), Karuna (compassion), Raudra (anger), Vira (courage), Bhayanaka (fear), Bibhatsa (disgust), Adbhuta (wonder), Shanta (peace). Indian classical dance (Bharatanatyam, Kathak) expresses all nine — thousands of years of emotional intelligence in art form.",
        keyPoints = listOf("6 primary emotions: joy, sadness, anger, fear, surprise, disgust (universal)", "Secondary emotions: pride, guilt, shame, love, jealousy", "All emotions are valid information; not all behaviours are acceptable", "EQ (emotional intelligence) predicts life success alongside IQ"),
        source = "authored",
    ),
    "Expressing Feelings Appropriately" to Lesson(
        explanation = "Expressing feelings helps others understand us and prevents emotional build-up. HEALTHY EXPRESSION: 'I feel sad because…' (using 'I statements' — not 'you made me sad'); talking to a trusted person; journaling; physical exercise; creative expression (art, music, dance). UNHEALTHY EXPRESSION: bottling up (leads to depression/physical illness); exploding in anger (damages relationships, trust); transferring feelings onto innocent people. India's tradition of catharsis through arts and festivals: Holi's wild colours release inhibitions; Navratri's garba dancing is communal joy; theatre and folk performances process community grief. School-based Social-Emotional Learning (SEL) programmes improve academic outcomes AND mental health.",
        example = "Bamboo bends in a storm but doesn't break — it is a metaphor for emotional resilience. In yoga, pranayama (breath control) is used to regulate emotions — slow breathing activates the parasympathetic nervous system, reducing anger and anxiety. Ancient Indian knowledge, modern neuroscience confirmation.",
        keyPoints = listOf("Use 'I feel…' statements — not blame ('you made me…')", "Healthy outlets: talking, journaling, exercise, creative arts", "Bottling up = depression; explosive anger = damaged relationships", "Pranayama: breathwork regulates emotions — ancient knowledge, modern neuroscience"),
        source = "authored",
    ),
    "Empathy — Understanding Others' Feelings" to Lesson(
        explanation = "EMPATHY is the ability to understand and share the feelings of another person — 'seeing the world through their eyes.' It differs from SYMPATHY (feeling sorry for someone) — empathy is feeling WITH them. TYPES: COGNITIVE empathy — understanding what someone thinks/feels intellectually; AFFECTIVE empathy — actually feeling their emotions; COMPASSIONATE empathy — feeling + being moved to help. Empathy is a skill — it can be developed through perspective-taking exercises, reading fiction, listening without judgment, and observing others. Empathetic societies have less conflict, more cooperation, and better mental health outcomes. India's Vasudhaiva Kutumbakam ('the world is one family') is an ancient empathy ideal.",
        example = "The Buddha's teaching: 'Sabbe satta sukhi hontu' — 'May all beings be happy.' This meditation practice (Metta — loving-kindness) systematically extends empathy from self → loved ones → neutral people → difficult people → all beings. Used in modern psychology as an evidence-based practice reducing depression, increasing compassion.",
        keyPoints = listOf("Empathy = feeling WITH others (vs sympathy = feeling sorry FOR others)", "Cognitive empathy: understanding; Affective: feeling; Compassionate: feeling + helping", "Empathy is a learnable skill — fiction reading, perspective-taking, active listening", "Vasudhaiva Kutumbakam: India's ancient ideal of universal empathy"),
        source = "authored",
    ),
    "Conflict Resolution and Kindness" to Lesson(
        explanation = "CONFLICT is a disagreement between people with different needs, values, or perspectives — it is normal and inevitable. UNHEALTHY resolution: aggression, avoidance, surrender. HEALTHY resolution steps: (1) Cool down — don't resolve when angry. (2) Listen to understand the other person's perspective. (3) Use 'I statements' to express your feelings. (4) Brainstorm solutions together. (5) Choose a fair solution. (6) Shake hands/forgive. MEDIATION: a neutral third person helps resolve conflict. RANDOM ACTS OF KINDNESS: spontaneous acts of generosity (helping a stranger, complimenting a classmate) improve mood for giver, receiver, AND witnesses — a triple positive effect.",
        example = "Gandhi's satyagraha — 'holding to truth' — was a method of conflict resolution: refusing to cooperate with injustice but without violence. He resolved India's conflict with British rule through non-violent resistance, negotiation, and moral pressure. The same principles work in a classroom dispute — truth + firmness + non-aggression = powerful conflict resolution.",
        keyPoints = listOf("Conflict is normal — how we handle it matters", "Steps: cool down → listen → I statements → brainstorm → fair solution → forgive", "Mediation: neutral third party helps find a solution", "Random kindness: benefits giver, receiver, AND witnesses — triple positive effect"),
        source = "authored",
    ),
    "From Seed to Field — Farming and Agriculture" to Lesson(
        explanation = "Agriculture is India's oldest and most important economic activity. THE FARMING CYCLE: (1) LAND PREPARATION: ploughing (breaks soil, adds air), levelling, adding compost/manure. (2) SOWING: selecting good seeds, planting at right depth and spacing. (3) IRRIGATION: providing water when rain insufficient — canals, tube wells, drip. (4) FERTILISING: adding nutrients — natural (compost, manure) or chemical (NPK fertilisers). (5) WEEDING: removing competitor plants. (6) PEST CONTROL: pesticides or biological control. (7) HARVESTING: cutting and collecting the crop. (8) THRESHING: separating grain from stalks. (9) STORAGE: godowns, silos, cold storage. Then marketing. India's Agriculture GDP = ~17% of total GDP; 58% of rural households depend on agriculture.",
        example = "The paddy farmer of Andhra Pradesh: June — ploughs flooded field by tractor; transplants rice seedlings by hand (10 people, 3 days for 1 acre); waters with canal water for 90 days; October — harvests by machine; sells at APMC mandi. Each stage requires skill, labour, water, and capital. The ₹30 plate of rice at a restaurant hides months of this farmer's work.",
        keyPoints = listOf("8-step farming cycle: prepare → sow → irrigate → fertilise → weed → protect → harvest → store", "India: agriculture = 17% of GDP; 58% of rural households dependent", "Green Revolution: HYV seeds + fertilisers + irrigation → self-sufficient in food grains", "Modern challenge: make farming profitable while being sustainable"),
        source = "authored",
    ),
    "Kharif and Rabi — Seasonal Crops" to Lesson(
        explanation = "India's agriculture follows two main seasons. KHARIF (खरीफ, from Arabic for 'autumn'): sown at monsoon start (June–July), harvested in autumn (Oct–Nov). Needs heavy rainfall and warm temperatures. Crops: rice (paddy), maize, cotton, groundnut, jute, sugarcane, soybean, jowar, bajra. RABI (रबी, from Arabic for 'spring'): sown after monsoon (Oct–Nov), harvested in spring (March–April). Needs cool, dry weather and morning dew. Crops: wheat, mustard, gram (chickpea), peas, barley, linseed. ZAID: between seasons (March–June) — watermelon, cucumber, muskmelon, bitter gourd. CROP ROTATION: alternating kharif and rabi on the same field replenishes soil nutrients and breaks pest cycles — traditional practice now supported by modern agronomy.",
        example = "Punjab's kharif-rabi cycle: June — transplant paddy; October — harvest paddy and burn stubble (parali burning causes Delhi's November air crisis); November — sow wheat; April — harvest wheat. Same field, two crops per year. Punjab produces 50% of India's centrally procured wheat — the heart of India's food security.",
        keyPoints = listOf("Kharif: monsoon crops (June–Nov) — rice, cotton, sugarcane, maize, jute", "Rabi: winter crops (Oct–Apr) — wheat, mustard, gram, peas, barley", "Zaid: summer crops (March–June) — watermelon, cucumber", "Crop rotation: kharif + rabi alternation replenishes soil, breaks pest cycles"),
        source = "authored",
    ),
    "Processing and Storing Food" to Lesson(
        explanation = "Between farm and plate, food is processed and stored to maintain quality and safety. PROCESSING: Rice milling (remove husk → white rice); flour milling (wheat → atta); oil extraction (groundnut, mustard → oil); sugar refining (sugarcane → sugar). PRESERVATION: traditional (sun-drying, pickling, fermentation) and modern (pasteurisation, canning, vacuum packing, freezing). STORAGE: grain in FCI godowns (maintained at controlled temperature and humidity); fruits and vegetables in cold storage (0–4°C); processed foods in sealed packaging. POST-HARVEST LOSSES: India loses 15–30% of produce between farm and consumer — worth ₹92,000 crore annually. Improving cold chain infrastructure is a national priority. FSSAI (Food Safety and Standards Authority of India) regulates food safety.",
        example = "Amul's cold chain: milk collected from 3.6 million farmers → chilled at village collection centre → transported in refrigerated tankers → pasteurised at dairy → packed → refrigerated distribution → your doorstep within 48 hours of collection. 3.5 crore litres/day, across 28 states, maintaining 4°C throughout. India's largest cold chain system.",
        keyPoints = listOf("Processing: milling, refining, extracting — transforms raw crops to usable food", "Preservation: pickling, fermentation, pasteurisation, freezing", "Post-harvest loss: 15–30% of produce wasted — ₹92,000 crore annually", "FSSAI: regulates food safety standards across India"),
        source = "authored",
    ),
    "Food Travels to Our Plate — The Supply Chain" to Lesson(
        explanation = "The journey from FARM to PLATE involves multiple links. FARMER grows crop → MANDI (APMC wholesale market) — farmer or trader sells at auction → TRADER/MIDDLEMAN buys and sells to → PROCESSOR (mill, factory) → WHOLESALER → RETAILER (kirana store, supermarket) → CONSUMER. Each step adds cost. MSP (Minimum Support Price): government-guaranteed floor price to protect farmers from market crashes — set for 23 crops. CHALLENGES: too many middlemen (each takes margin, reducing farmer share — farmer gets only 15–30% of consumer price); infrastructure gaps (poor roads, lack of cold storage); information asymmetry (farmer doesn't know market price). SOLUTIONS: e-NAM (online trading platform — farmers access national markets), FPOs (Farmer Producer Organisations — collective bargaining power).",
        example = "A kilo of tomatoes: Farmer sells at ₹5/kg at mandi; middleman sells to wholesaler at ₹10; wholesaler to retailer at ₹20; consumer pays ₹40. Farmer gets 12.5% of consumer price while doing 100% of growing. e-NAM and direct farmer-to-consumer linkages (like Amazon Fresh's tie-ups with farmers) aim to fix this inequality.",
        keyPoints = listOf("Chain: Farmer → Mandi → Trader → Processor → Retailer → Consumer", "MSP: government floor price — protects farmers from market crash", "Farmer gets 15–30% of consumer price; middlemen capture rest", "e-NAM + FPOs: technology and collectivisation improve farmer bargaining power"),
        source = "authored",
    ),
    "Clay — Properties and Uses" to Lesson(
        explanation = "CLAY is a naturally occurring fine-grained soil material consisting of hydrous aluminium silicate minerals. PROPERTIES: plastic when wet (can be moulded); shrinks when drying; becomes hard and permanent when fired in a kiln. TYPES: earthenware clay (red, low firing temp), stoneware, porcelain (white, high temp, translucent). USES: pottery, bricks, tiles, terracotta sculptures, industrial ceramics, medicines (kaolin). SPECIAL PROPERTIES: terracotta pots keep water cool (evaporative cooling through porous walls); clay walls insulate (traditional mud houses are cool in summer, warm in winter). India's pottery tradition is 5000+ years old — evidence of clay pots from Indus Valley Civilisation (Mohenjo-daro, Harappa).",
        example = "Khurja pottery (UP): a GI-tagged craft where artisans make blue pottery, tableware, and decorative items from local clay. The Mughal emperors patronised Khurja potters — their blue glazed pottery is still made using 500-year-old techniques. The craft employs 50,000+ people and exports to 50+ countries.",
        keyPoints = listOf("Clay: fine mineral particles — plastic when wet, hard when fired", "Terracotta pots: porous walls allow evaporative cooling — natural refrigeration", "Clay bricks: 5000+ year history — from Indus Valley to modern construction", "India: GI-tagged pottery traditions — Khurja (UP), Longpi (Manipur), Kutch (Gujarat)"),
        source = "authored",
    ),
    "The Potter's Craft — Traditional Kumhar Pottery" to Lesson(
        explanation = "The KUMHAR (कुम्हार) community are India's traditional potters — their craft is one of humanity's oldest. THE PROCESS: dig clay → knead (remove air bubbles, add water) → centre on potter's wheel (chakka) → shape using hands while wheel spins → let dry to 'leather hard' → trim and smooth → decorate → dry completely → fire in wood kiln (900–1100°C) → cool → sell. POTTER'S WHEEL: spinning platform, usually kicked or spun by hand. Traditional: wooden or stone wheel. Modern: electric wheel. KILN: the firing transforms clay irreversibly — molecules bond, becoming ceramic. Kumhars make diyas, matkas (water pots), kulhads (clay cups), toys, idols, and building tiles. Kulhad chai at railway stations — 100% biodegradable alternative to plastic cups.",
        example = "Diwali diya making: October every year, kumhars across India work 18-hour days making millions of clay diyas — families who buy these diyas directly support the kumhar's livelihood. Choose clay diyas over plastic ones — it is a small purchase that preserves a 5000-year-old craft and a family's income.",
        keyPoints = listOf("Process: knead clay → wheel → shape → dry → kiln fire (900–1100°C) → sell", "Potter's wheel (chakka): allows precise, rapid shaping", "Kiln firing: irreversible chemical change — clay becomes hard ceramic", "Kulhad: clay cup at railway stations — biodegradable, supports potters"),
        source = "authored",
    ),
    "Other Materials for Containers — Metal, Wood, Plastic" to Lesson(
        explanation = "Different materials suit different container needs. METAL containers: steel (tiffin, pressure cooker — durable, food-safe, recyclable, no chemical leaching); copper (water storage — antimicrobial, used in India for millennia); aluminium (lightweight, good conductor — but reacts with acidic foods). WOOD containers: traditionally used for dry storage — rice, spices, pickles. Lacquered wooden boxes (Kashmiri khatamband, Rajasthani lacquerware). PLASTIC containers: lightweight, cheap, shatterproof — BUT: single-use plastics pollute oceans; BPA in some plastics is a hormone disruptor; not biodegradable. GLASS: inert, transparent, recyclable — best for food storage (no leaching) but heavy and breakable. India banned single-use plastic (plates, cups, straws, bags) from July 2022.",
        example = "The steel tiffin dabbawala system of Mumbai: 5000 dabbawalas collect 200,000 home-cooked tiffin dabbas (steel lunch boxes) daily, deliver to offices across Mumbai, and return empty by afternoon — using only bicycles, trains, and handcarts. 99.99% accuracy, 125 years of operation. Steel tiffins are reused thousands of times — zero waste.",
        keyPoints = listOf("Steel: durable, food-safe, recyclable — India's iconic tiffin culture", "Copper: antimicrobial — traditional Indian water storage vessel", "Plastic: cheap but polluting — India banned single-use plastic (July 2022)", "Steel tiffin dabbawala: 200,000 tiffins daily, 99.99% accuracy — zero waste"),
        source = "authored",
    ),
    "Craft Traditions of India" to Lesson(
        explanation = "India's craft traditions are living heritage — thousands of years of accumulated skill, design, and cultural meaning. MAJOR CRAFT TRADITIONS: Madhubani painting (Bihar — geometric, mythology-based, natural colours); Warli painting (Maharashtra tribal — white geometric on dark background); Pattachitra (Odisha — mythological scrolls on cloth); Phulkari embroidery (Punjab — flower work on dupattas); Pashmina shawls (Kashmir — finest wool in the world); Dhokra metalwork (Chhattisgarh/West Bengal — ancient lost-wax casting); Thanjavur paintings (Tamil Nadu — gold-leaf on wood); Kalamkari (Andhra — hand-painted cotton using natural dyes). GEOGRAPHICAL INDICATION (GI) TAGS protect these crafts — ensuring authenticity and supporting craftspeople. India has 450+ GI-tagged products.",
        example = "Kalamkari of Andhra Pradesh: cotton cloth treated with myrobalan (tannic acid) → hand-drawn or block-printed with natural dyes (indigo, madder, pomegranate) → mordanted to fix colours → washed repeatedly. Each saree takes 2–3 weeks to make. A 3000-year-old craft still practiced by the same families in Srikalahasti and Machilipatnam — living history you can wear.",
        keyPoints = listOf("India: 450+ GI-tagged craft products — world's richest craft heritage", "Madhubani: Bihar geometric painting; Warli: Maharashtra tribal art", "Phulkari: Punjab flower embroidery; Pashmina: Kashmir finest wool", "GI tags protect authenticity and support craftspeople's livelihoods"),
        source = "authored",
    ),
    "Traditional Indian Games — Gilli-Danda, Kabaddi, Hopscotch" to Lesson(
        explanation = "India has a rich tradition of indigenous games — many requiring no equipment, just skill and play. KABADDI: team tag game; one 'raider' enters opponent's half, tags players, and returns — all in one breath. Now an Olympic sport candidate; Pro Kabaddi League has 200 million viewers. KHO-KHO: chasing game with strategic substitution. GILLI-DANDA: hit a small stick (gilli) with a large one (danda) — predecessor of cricket. PALLANGUZHI: Tamil Nadu strategy board game — counting and moving seeds in bowls. SATOLIYA: stacking stones then hitting them — team cooperation. LAGORI: similar to Satoliya. MARBLES (kancha), TOPS (lattu), HOPSCOTCH (stapu/kunte bille). These games develop physical fitness, strategy, cooperation, and cultural identity — being revived through Fit India Movement and Khelo India programme.",
        example = "Pro Kabaddi League (PKL, 2014): transformed a village game played in mud pits into a prime-time TV sport with 200 million viewers, international franchises, and players earning crores. Indian kabaddi team has won every World Cup (2016, 2020, 2022). From the village akharas of Haryana to global sport — the power of indigenous games.",
        keyPoints = listOf("Kabaddi: one breath, tag opponents, return — World Cup winners every time", "Kho-Kho, Gilli-Danda, Pallanguzhi, Lagori: diverse indigenous game traditions", "No equipment needed — just bodies, space, and imagination", "Khelo India + PKL reviving indigenous sports — Fit India Movement"),
        source = "authored",
    ),
    "Games and Physical Fitness" to Lesson(
        explanation = "Physical activity is essential for children's development — WHO recommends 60 minutes of moderate-to-vigorous activity daily. BENEFITS: cardiovascular fitness (strong heart and lungs), muscular strength and endurance, flexibility and coordination, healthy weight, stronger bones, mental health (reduces anxiety and depression, improves sleep), social skills (teamwork, communication), academic performance (physical activity improves concentration and memory). India's CHILDHOOD OBESITY is rising — sedentary lifestyles (screens, reduced outdoor play) combined with unhealthy eating. Fit India Movement (2019) promotes physical activity in schools. Sport scholarships and Khelo India Games create pathways for talented children.",
        example = "P.V. Sindhu's journey: started playing badminton at age 8 under Pullela Gopichand's Gopichand Academy in Hyderabad. Olympic Silver (2016 Rio), Bronze (2020 Tokyo), two World Championship medals. Her daily training: 5 AM wake-up, 5 hours of practice, strength training, match analysis. Physical fitness + discipline + coaching = world champion.",
        keyPoints = listOf("WHO: 60 minutes moderate-vigorous activity daily for children", "Benefits: heart, muscles, bones, mental health, academic performance", "India: childhood obesity rising — screens replacing outdoor play", "Fit India Movement + Khelo India: national physical activity promotion"),
        source = "authored",
    ),
    "Team Spirit, Rules, and Fair Play" to Lesson(
        explanation = "TEAM SPIRIT is the willingness to subordinate personal glory for collective success — each member plays their role, supports others, and celebrates team wins together. RULES ensure fairness — without them, play becomes chaos. Rules protect weaker players, create predictability, and enable genuine competition of skill. FAIR PLAY (सच्चा खेल भावना): following rules even when not watched; respecting opponents as human beings, not enemies; accepting results graciously; never cheating. The Olympics' motto: 'The most important thing is not to win but to take part, just as the most important thing in life is not the triumph but the struggle.' Spirit of sport = life lessons compressed into play.",
        example = "Milkha Singh ('Flying Sikh') — lost his entire family in Partition, fled to India as a refugee. Through discipline, fair play, and extraordinary effort became India's first Commonwealth Games gold medallist (440m, 1958). He narrowly missed the 1960 Olympics medal, but his sporting life inspired generations. 'Run Milkha Run' — his autobiography became a film seen by millions.",
        keyPoints = listOf("Team spirit: individual subordinates personal glory to collective success", "Rules: ensure fairness, protect players, create genuine competition", "Fair play: follow rules even unobserved; respect opponents; accept results", "Olympic motto: participation and struggle > winning — sport as life teacher"),
        source = "authored",
    ),
    "Games from Different Regions of India" to Lesson(
        explanation = "India's regional games reflect local geography, culture, and climate. NORTH: wrestling (kushti, Haryana and Punjab — Sushil Kumar, Bajrang Punia are Olympic wrestlers), kite flying (Makar Sankranti festivals). SOUTH: Jallikattu (Tamil Nadu — bull-taming during Pongal), Kalaripayattu (Kerala — India's oldest martial art, influences kung fu and yoga). EAST: Dhopkhel (Assam — ball game), Inbuan wrestling (Mizoram). WEST: Mallakhamb (Maharashtra — pole gymnastics, a national sport), Lagori (Gujarat). NORTHEAST: Thang-ta (Manipur sword fighting); Sagol Kangjei (Manipur polo — birthplace of polo). This diversity shows that play is a universal human need expressed differently in every culture.",
        example = "Kalaripayattu of Kerala: 3000-year-old martial art combining combat techniques, yoga-like flexibility, and ayurvedic medicine. Uses swords, shields, spears, and bare hands. Masters can defeat opponents armed with weapons using only their hands. Jackie Chan and Bruce Lee's kung fu has roots in Indian martial arts like Kalaripayattu — brought to China by Bodhidharma (a Buddhist monk from Kerala) in the 5th century CE.",
        keyPoints = listOf("North: kushti wrestling (Olympic medalists), kite flying", "South: Jallikattu (bull-taming, Tamil Nadu), Kalaripayattu (Kerala martial art)", "West: Mallakhamb (Maharashtra pole gymnastics — national sport)", "Polo originated in Manipur (Sagol Kangjei) — spread globally by British"),
        source = "authored",
    ),
    "The Journey of a Letter — From Writer to Reader" to Lesson(
        explanation = "Sending a letter involves a remarkable organised system. THE JOURNEY: (1) Writer addresses envelope clearly with PIN code, affixes stamp. (2) Letter posted in letterbox. (3) Postman collects from letterbox, takes to local post office. (4) Local post office sorts by PIN code, sends to Head Post Office (HPO). (5) HPO sorts by city/state, dispatches by train, bus, or air. (6) Destination city's HPO receives, sorts to local post office. (7) Local postman (Delivery Agent) delivers door-to-door. Normal speed: 3–7 days (India). Speed Post: 1–3 days guaranteed. Courier services: 24–48 hours. International: 7–21 days. Despite WhatsApp, India Post handles 6.5 billion mail articles annually.",
        example = "A letter from Leh (Ladakh) to Lakshadweep islands — crossing the length of India: from Leh post office → Jammu → Delhi airport → Kochi → Agatti Island (by boat or small plane, as there's no road). 4000+ km, 5–7 days. India Post reaches where no other service does — islands, mountain villages, desert settlements.",
        keyPoints = listOf("Journey: writer → letterbox → local PO → HPO → destination HPO → postman → reader", "PIN code: 6 digits — first 3 = sorting district; last 3 = delivery post office", "Speed Post: 1–3 days guaranteed; Normal: 3–7 days", "India Post: 6.5 billion mail items/year — reaches every corner of India"),
        source = "authored",
    ),
    "India Post — World's Largest Postal Network" to Lesson(
        explanation = "India Post (Department of Posts) is one of India's oldest and most extraordinary institutions. SCALE: 1,55,015 post offices (2023) — world's largest postal network; 90% in rural areas. HISTORY: organised postal system from Sher Shah Suri (16th century, horse dak runners); British formalised it (1766); first postage stamp (Scinde Dawk, 1852); modern India Post (1947). SERVICES: letters, parcels, speed post, money orders (mobile MO), Postal Life Insurance, Post Office Savings Bank (world's largest savings bank by depositors — 250 million accounts), India Post Payments Bank (IPPB — banking for the unbanked). REACH: post offices in islands, high Himalayan villages, remote Northeast — no other institution reaches this far into India.",
        example = "The Hikkim Post Office (Spiti Valley, Himachal Pradesh) at 4440m altitude — world's highest post office. Open year-round. Postmaster Rinchen Chhering delivers mail by foot, horse, or whatever transport works. Letters sent from here take 2–3 weeks to reach cities. Thousands of tourists send postcards from here as a unique experience.",
        keyPoints = listOf("1,55,015 post offices — world's largest; 90% in rural areas", "History: Sher Shah Suri (horse dak) → 1766 British system → 1852 first stamp", "Services: mail, money orders, PLI, POSB (250 million accounts), IPPB banking", "Hikkim (4440m): world's highest post office — India Post reaches everywhere"),
        source = "authored",
    ),
    "Modern Communication — Phone, Email, Internet" to Lesson(
        explanation = "Digital communication has transformed human connection. TELEPHONE (invented 1876, Alexander Graham Bell): enabled voice over wire. MOBILE PHONE (1973, Martin Cooper): wireless, portable voice. SMARTPHONE: voice + text + internet + camera + GPS + apps in one device. INTERNET (developed 1960s–90s): global network enabling email (instant letters), video calls (see and hear anyone globally), social media (share with millions), cloud storage (access data anywhere), e-commerce (buy anything online). INDIA'S DIGITAL REVOLUTION: 900 million internet users; India built the world's largest digital public infrastructure — Aadhaar (digital ID), UPI (digital payments), DigiLocker (digital documents), CoWIN (vaccination). INDIA STACK: the world's most advanced digital public infrastructure platform.",
        example = "UPI (Unified Payments Interface): India invented a system that allows instant money transfer between any bank accounts using a phone — free, 24/7, needs only a smartphone and a bank account. 10 billion UPI transactions/month (2024). Countries like France, UAE, Singapore, and Australia are adopting India's UPI model. India exported a payment revolution.",
        keyPoints = listOf("Telephone (1876) → Mobile (1973) → Smartphone → all-in-one device", "Internet: email, video calls, social media, e-commerce, cloud", "India: 900 million internet users; UPI = 10 billion transactions/month", "India Stack: Aadhaar + UPI + DigiLocker — world's most advanced digital public infrastructure"),
        source = "authored",
    ),
    "Why Writing Still Matters" to Lesson(
        explanation = "In an age of voice messages and video calls, writing remains irreplaceable. WHY WRITING MATTERS: PERMANENCE — written records last (India's oldest written texts are 3500 years old — Vedas); legal documents, contracts, academic certificates require writing. CLARITY — writing forces organised, precise thinking; you can't ramble in writing the way you can in speech. HISTORY — without writing, civilisations leave no record; the Indus Valley Civilisation's script is still undeciphered — we know almost nothing about their ideas. LITERATURE — India's literary heritage (Ramayana, Mahabharata, Kabir's dohas, Tagore's Gitanjali, R.K. Narayan's Malgudi Days) can only exist through writing. PERSONAL — diary writing develops self-reflection, emotional processing, and writing skill.",
        example = "Jawaharlal Nehru wrote 'Letters to Indira' — 196 letters to his 10-year-old daughter Indira Gandhi (who later became PM) from prison during India's freedom struggle. About history, science, philosophy. These letters became the book 'Glimpses of World History' — still read today. A father's love + writing = a classic of world literature.",
        keyPoints = listOf("Permanence: written records last millennia (Vedas: 3500+ years old)", "Clarity: writing forces organised, precise thinking", "History: without writing, civilisations leave no record", "India's written heritage: Vedas, Epics, Kabir, Tagore — across 3500 years"),
        source = "authored",
    ),
    "Unusual and Special Houses Around the World" to Lesson(
        explanation = "Houses reflect creativity, geography, and culture. UNUSUAL TYPES: FLOATING HOUSES — on water (Kerala houseboats/Kettuvallam; Amsterdam's canal houses; Vietnam's Ha Long Bay fishing villages). CAVE/ROCK-CUT HOUSES — carved into rock (Cappadocia, Turkey; Badami caves, Karnataka; ancient Indian rock-cut architecture). TREEHOUSE VILLAGES — elevated in forest canopies (Korowai tribe, Indonesia; Kerala eco-resorts). UNDERGROUND HOUSES — partly subterranean for insulation (Coober Pedy, Australia — underground because surface temperatures reach 50°C). TENT/YURTs — portable circular structures of nomads (Mongolia, Central Asia). ICE/SNOW — igloo (Inuit, Arctic). Each design solves the specific challenge of its environment — climate, resources, culture, terrain.",
        example = "The Trulli of Alberobello, Italy: conical stone houses built without mortar — so they can be quickly dismantled when tax collectors arrived (taxes were levied on permanent houses!). This clever design became a UNESCO World Heritage Site. Architecture shaped by tax policy — truth stranger than fiction.",
        keyPoints = listOf("Floating houses: Kerala houseboats, Amsterdam canals, Ha Long Bay", "Cave houses: insulating, earthquake-resistant — Badami, Cappadocia", "Igloo: compressed snow insulates — stays at −7°C inside when −45°C outside", "All unusual houses are creative solutions to specific environmental challenges"),
        source = "authored",
    ),
    "Houses on Water, Trees, and Ice" to Lesson(
        explanation = "HOUSES ON WATER: built on stilts over water (Inle Lake, Myanmar), on floating platforms (Dal Lake, Kashmir), or as houseboats (Kerala backwaters). Advantages: access to fishing and transport; flooding avoidance; traditional way of life. Challenges: maintenance (wood rots), pollution of the water body, vulnerability to storms. HOUSES IN TREES: elevated platforms supported by living trees. Indigenous cultures in Papua New Guinea, Indonesia, and Kerala (eco-resorts). Advantages: protection from ground-level threats (floods, predators). HOUSES IN ICE: the Inuit igloo — dome of compressed snow blocks with a low entrance (cold air sinks, warm air stays at top). Insulates remarkably — inside temperature can reach +16°C while outside is −45°C. All three types demonstrate human ingenuity in extreme environments.",
        example = "Kashmir's Dal Lake houseboats (Shikara): Victorian-style wooden houseboats have been on Dal Lake since the 19th century when the British, forbidden from owning land in Kashmir, built floating homes instead. Each 'Doonga' (houseboat) has dining room, bedrooms, and kitchen — moored to the lake shore. A floating 5-star hotel with 100 years of history.",
        keyPoints = listOf("Water houses: stilts over water (Inle Lake), floating platforms (Dal Lake), houseboats (Kerala)", "Tree houses: elevated on living trees — indigenous tradition + modern eco-tourism", "Igloo: snow dome — +16°C inside when −45°C outside — engineering marvel", "All three adapt human shelter to extreme environments using local materials"),
        source = "authored",
    ),
    "Architecture Adapted to Climate and Geography" to Lesson(
        explanation = "Traditional architecture is climate-responsive — buildings evolved over centuries to be comfortable without electricity. HOT, DRY DESERTS (Rajasthan): thick walls (thermal mass — absorbs heat slowly), small windows (reduce hot air entry), central courtyard (cool microclimate), underground cellars (natural cooling), light colours (reflect heat). HOT, HUMID COASTS (Kerala, Goa): sloped roofs (drain monsoon rain), wide verandas (shade, cross-ventilation), high ceilings (hot air rises, cool below), large windows for breeze. COLD MOUNTAINS (Himalayas): thick stone/wood walls (insulation), flat roofs (dry crops, outdoor living), south-facing windows (solar gain), low doorways (reduce heat loss). MODERN PROBLEM: glass skyscrapers ignore climate → need air conditioning → high energy use → carbon emissions. 'Green building' movement rediscovering traditional wisdom.",
        example = "The Rajasthani haveli of Jaisalmer: built from local sandstone (natural insulator), intricate jali (latticed screens) allow air flow while blocking direct sunlight, central courtyard creates cool air circulation — the traditional building stays 10–15°C cooler than outside even in 45°C desert heat. Zero air conditioning, zero electricity — perfect passive cooling.",
        keyPoints = listOf("Desert (Rajasthan): thick walls, small windows, courtyard — passive cooling", "Coastal (Kerala/Goa): sloped roofs, wide verandas, high ceilings — monsoon + heat adaptation", "Mountain (Himalayas): thick insulating walls, south-facing solar gain, flat roofs for crops", "Traditional architecture = climate-adapted wisdom; modern green building is rediscovering it"),
        source = "authored",
    ),
    "Nomadic Life — People Without Fixed Homes" to Lesson(
        explanation = "NOMADS are people who move from place to place, following resources — food (hunting-gathering), pasture (pastoralists), or trade routes. TYPES IN INDIA: PASTORALISTS — Gaddi shepherds (Himachal Pradesh) move flocks to high Himalayan meadows in summer, return to valleys in winter (transhumance). Dhangars (Maharashtra) with sheep; Bakkarwal (J&K) with goats. TRADING NOMADS — Banjaras (throughout India) historically transported goods by caravan. HUNTER-GATHERERS — Onge and Jarawa tribes of Andaman Islands (protected, isolated). SETTLED vs NOMADIC: most of history, humans were nomadic — settled agriculture began ~10,000 BCE. Today, 30–40 million nomadic/semi-nomadic people in India. Government settlement policies have uprooted many — loss of culture and livelihood.",
        example = "The Rabari of Rajasthan and Gujarat: camel and cattle herders who have roamed the desert for 1000 years. Women wear elaborate embroidered black clothing and heavy silver jewellery — identity markers that travel with them. They are expert trackers of water, weather, and animal health. A 1000-year-old way of life now threatened by fenced farmland and national parks blocking traditional migration routes.",
        keyPoints = listOf("Nomads move seasonally following resources — food, pasture, trade", "India's nomads: Gaddi (Himachal shepherds), Bakkarwal (J&K goatherds), Rabari (Rajasthan)", "Transhumance: seasonal altitude migration — high meadows (summer), valleys (winter)", "30–40 million nomadic/semi-nomadic people in India — a largely invisible population"),
        source = "authored",
    ),
    "Domestic Animals and Their Uses" to Lesson(
        explanation = "DOMESTIC ANIMALS are animals bred and kept by humans for specific purposes. COW/BUFFALO: milk (India is the world's largest milk producer — 230 million tonnes/year), ploughing fields, dung (fuel, fertiliser, biogas), leather (after death). DOG: oldest domestic animal (15,000–40,000 years) — guard, herd, hunt, companion, police/army service. CAT: pest control (mice), companion. GOAT/SHEEP: milk, meat, wool, leather. HEN/POULTRY: eggs, meat — largest animal protein source. HORSE: transport, sport (polo, racing). CAMEL: desert transport, milk. ELEPHANT: historically in war, temples, logging — now protected. HONEYBEE: honey, wax, and POLLINATION (essential for agriculture). India's relationship with animals is culturally profound — cows are sacred, elephants are revered, peacocks are the national bird.",
        example = "India's dairy revolution: Operation Flood (1970–1996) by Dr. Verghese Kurien ('Milkman of India') created Amul and the cooperative dairy model — transforming India from a milk-deficient country to the world's largest producer. 3.6 million dairy farmers in Gujarat's Amul cooperative, earning fair prices. One man's vision changed 140 crore people's nutrition.",
        keyPoints = listOf("Cow/Buffalo: milk, ploughing, dung — India: world's largest milk producer (230 million tonnes)", "Dog: oldest domestic animal — guard, herd, police service", "Honeybee: honey + wax + POLLINATION (1/3 of food crops depend on bee pollination)", "India's dairy revolution: Operation Flood, Amul — Dr. Verghese Kurien"),
        source = "authored",
    ),
    "Wild Animals and Their Habitats" to Lesson(
        explanation = "Wild animals live in specific HABITATS that provide all their needs — food, water, shelter, and space. MAJOR HABITATS IN INDIA: TROPICAL FORESTS (Western Ghats, Northeast) — tigers, elephants, leopards, hornbills. MANGROVES (Sundarbans) — Bengal Tiger, Irrawaddy dolphins, crocodiles — the only tigers that regularly swim in salt water. GRASSLANDS (Kaziranga, Kanha) — one-horned rhinos, wild buffalo, swamp deer. HIGH ALTITUDE (Himalayas, Ladakh) — snow leopard, ibex, Himalayan wolf, bar-headed goose (flies over Everest during migration). WETLANDS (Chilika, Bharatpur) — migratory birds (Siberian cranes, flamingoes). India's 56 Tiger Reserves protect multiple habitats simultaneously — 'keystone species' like tigers maintain ecosystem health.",
        example = "The Bengal Tiger of Sundarbans: the only tiger population that regularly swims in saltwater. They have adapted to tidal mangrove forests — swimming between islands, hunting fish and crabs (not just deer), and tolerating brackish water. Their striped pattern is camouflage in the dappled light of mangrove roots. Perfectly adapted — and severely endangered (500 left in Sundarbans).",
        keyPoints = listOf("India's major wild habitats: tropical forest, mangrove, grassland, high altitude, wetland", "Kaziranga: world's largest one-horned rhino population (2600+)", "Sundarbans: only saltwater-swimming tigers — mangrove-adapted", "India's 56 Tiger Reserves protect biodiversity beyond just tigers"),
        source = "authored",
    ),
    "Animal Behaviour and Intelligence" to Lesson(
        explanation = "Animal intelligence is far more complex than once thought. TOOL USE: crows drop nuts on roads for cars to crack; sea otters use rocks to open shellfish; chimpanzees use sticks to extract termites. COMMUNICATION: elephants use infrasound (too low for human ears) to communicate across 10 km of forest; dolphins have signature whistles (like names); honeybees dance to share GPS coordinates. PROBLEM-SOLVING: octopuses open jars; ravens solve multi-step puzzles; elephants console each other (touch foreheads, rumble). MEMORY: elephants remember water sources from 40 years ago; crows recognise individual human faces. EMOTION: elephants mourn their dead (stay with carcass for days); dogs show attachment; rats show empathy (free a trapped rat before eating chocolate). Intelligence is not unique to humans.",
        example = "New Caledonian crows can solve an 8-step tool problem (like using a short stick to retrieve a long stick to retrieve food) — a multi-step planning task. Kept in captivity and tested by scientists, these crows demonstrated planning ahead — a 'cognitive future' — previously thought unique to humans and primates.",
        keyPoints = listOf("Tool use: crows, otters, chimps use objects to solve problems", "Elephants: infrasound communication 10 km; 40-year memory of water sources", "Dolphins: signature whistles (names); honeybees: dance = precise GPS directions", "Animal emotions: elephants mourn, dogs attach, rats show empathy"),
        source = "authored",
    ),
    "Our Responsibility to Animals — Care and Protection" to Lesson(
        explanation = "Humans have a responsibility to animals — as fellow living beings, as essential parts of our ecosystem, and as creatures capable of suffering. LEGAL PROTECTION: Wildlife Protection Act (1972) — bans hunting of 1800+ species. Prevention of Cruelty to Animals Act (1960). Project Tiger, Project Elephant, Project Dolphin. PRACTICAL CARE: sterilise and vaccinate stray dogs (ABC-ARV programme) rather than kill; adopt pets rather than buy from breeders; avoid products that test on animals; report animal abuse to SPCA or police; support wildlife sanctuaries. ECOSYSTEM REASON: every species plays a role — removing one disrupts the whole system. CULTURAL REASON: India's culture celebrates animals — Ganesha (elephant head), Hanuman (monkey), Garuda (eagle), Nandi (bull) — reverence for animals is ancient.",
        example = "Gaj Yatra: a citizen-science wildlife conservation programme that maps elephant corridors across India — identifying where elephants move so these paths can be protected from infrastructure development. Citizen volunteers track elephant movement, report conflicts, and advocate for corridor protection. Conservation begins when ordinary people care.",
        keyPoints = listOf("Wildlife Protection Act (1972): bans hunting 1800+ species", "ABC-ARV: sterilise + vaccinate stray dogs — humane population management", "Every species plays an ecological role — extinction disrupts entire systems", "India's culture: Ganesha, Hanuman, Garuda, Nandi — ancient reverence for animals"),
        source = "authored",
    ),
    "Sources of Water — Rivers, Lakes, Ponds, Wells, Rain" to Lesson(
        explanation = "Water exists in many sources with different characteristics. RIVERS: flowing water, replenished by monsoon and glaciers — Ganga, Brahmaputra, Godavari. LAKES: still water bodies — Dal (Kashmir), Chilika (Odisha, Asia's largest brackish lagoon), Wular, Lonar (meteorite crater lake). PONDS/TANKS: small still water bodies — village eri (Tamil Nadu), temple tank (pushkarani). WELLS: access groundwater through dug wells (shallow, traditional) or tube wells (deep, modern motorised). RAIN: direct rainfall collected in cisterns. SPRINGS: groundwater emerges naturally — often sacred in India (Gangotri, source of Ganga). GLACIERS: 9575 Himalayan glaciers store 3% of world's fresh water — feed India's perennial rivers. Each source has distinct quantity, quality, and seasonal availability characteristics.",
        example = "Chilika Lake (Odisha): Asia's largest coastal lagoon (1100 sq km). Every winter 10 lakh migratory birds arrive from Central Asia and Siberia — flamingoes, Siberian cranes, bar-headed geese. 150,000 fisherfolk depend on it for livelihood. Famous for Irrawaddy dolphins. One water body = migratory bird highway + fishing economy + dolphin sanctuary.",
        keyPoints = listOf("Rivers: flowing, glacier+monsoon fed — Ganga (2525 km), Brahmaputra, Godavari", "Lakes: still water — Chilika (Asia's largest brackish lagoon), Dal, Lonar", "Groundwater: 85% of India's drinking water — wells and tube wells", "9575 Himalayan glaciers: 3% of world's freshwater — Asia's water tower"),
        source = "authored",
    ),
    "Water Scarcity — Why Water is Running Out" to Lesson(
        explanation = "Despite having the world's largest river system and annual monsoon, India faces severe water scarcity. CAUSES: OVEREXTRACTION of groundwater (India extracts more groundwater than any country — 25% of world total); POPULATION GROWTH (more people competing for same water); POLLUTION (untreated sewage and industrial waste contaminate rivers and groundwater); INEFFICIENT USE (flood irrigation wastes 60% of water); CLIMATE CHANGE (changing monsoon patterns, faster glacier melt). SCALE: 600 million Indians face high to extreme water stress; 200,000 die annually from contaminated water; 21 major cities projected to run out of groundwater by 2030 (NITI Aayog). SOLUTIONS: demand management, water pricing, drip irrigation, wastewater recycling, aquifer recharge.",
        example = "Chennai 'Day Zero' (2019): all 4 major reservoirs emptied simultaneously. Hundreds of water tankers queued daily, hotels closed, businesses slowed. The city imported water by train from 300 km away. A megacity of 10 million people nearly out of water — not in a desert, but in a coastal city with 1200 mm of annual rainfall. Infrastructure failure + groundwater overextraction = crisis.",
        keyPoints = listOf("India extracts 25% of world's groundwater — more than any country", "600 million Indians face high water stress; 200,000 die from contaminated water annually", "21 cities projected to run out of groundwater by 2030 (NITI Aayog)", "Solutions: drip irrigation, aquifer recharge, wastewater recycling, water pricing"),
        source = "authored",
    ),
    "Traditional Water Management in India" to Lesson(
        explanation = "Before modern dams and tube wells, Indian communities developed sophisticated water management systems adapted to local conditions. STEPWELLS (BAOLI/VAV): Gujarat and Rajasthan — underground cisterns accessed by steps; Rani ki Vav (UNESCO Heritage, Patan) has 800+ sculptures. JOHAD: Rajasthan earthen dams — Rajendra Singh rebuilt 11,000 johads and revived 5 rivers. KUND/TANKA: Rajasthan underground cisterns collecting rooftop/courtyard rain. ERI SYSTEM: Tamil Nadu — interconnected tanks (ponds) storing monsoon water for irrigation; 40,000+ eris built over 2000 years. PHAD IRRIGATION: Maharashtra — communal water sharing from weirs. ZABO SYSTEM: Nagaland — integrated forest-water-agriculture management by Chakhesang tribe. SURANGAM: Kerala — horizontal tunnels into hillsides tapping underground water without pumps.",
        example = "Rani ki Vav (Queen's Stepwell), Patan, Gujarat — built 1063 CE by Queen Udayamati as a memorial. 7 levels of stairs, 800+ sculptures, 64 metres long. Designed to collect and store monsoon water. UNESCO World Heritage Site (2014). For 800+ years it served as water source AND as a gathering place for the community — utility and beauty combined.",
        keyPoints = listOf("Stepwells (Baoli/Vav): Gujarat/Rajasthan — Rani ki Vav (1063 CE, UNESCO Heritage)", "Johad: Rajasthan earthen dams — Rajendra Singh rebuilt 11,000, revived 5 rivers", "Eri system: Tamil Nadu — 40,000+ interconnected tanks over 2000 years", "Surangam: Kerala horizontal tunnels tapping groundwater without pumps"),
        source = "authored",
    ),
    "Modern Water Conservation Methods" to Lesson(
        explanation = "Modern water conservation combines technology, policy, and behaviour change. DRIP IRRIGATION: deliver water directly to roots via pipes and emitters — 30–50% less water than flood irrigation. Used on 10 million hectares in India. SPRINKLER IRRIGATION: overhead spray — better than flood, less precise than drip. WASTEWATER RECYCLING: treat sewage to tertiary level → use for irrigation or industry. AQUIFER RECHARGE: inject or percolate treated water back into groundwater. WATER METERING: measure and price water → users conserve more. RAINWATER HARVESTING: mandatory in many Indian cities. DESALINATION: remove salt from seawater — Chennai's Nemmeli plant (100 MLD). WATER AUDITS: measure where water is lost → fix leaks (India's cities lose 30–50% of piped water to leaks).",
        example = "Israel's drip irrigation revolution: Israel — a desert country (200mm rainfall/year) — became a water technology superpower by inventing drip irrigation (Simcha Blass, 1959) and recycling 87% of wastewater for agriculture. India is the 2nd largest user of Israeli drip irrigation technology. A country with almost no water became an agricultural exporter — technology + will = transformation.",
        keyPoints = listOf("Drip irrigation: 30–50% water saving vs flood; 10 million hectares in India", "Wastewater recycling: treat sewage → reuse for irrigation/industry", "Aquifer recharge: inject water back into groundwater — compensate overextraction", "Indian cities leak 30–50% of piped water — fixing leaks = conservation"),
        source = "authored",
    ),
    "Types of Families — Nuclear, Joint, Single-parent" to Lesson(
        explanation = "Families come in many forms — all equally valid and capable of love and care. NUCLEAR FAMILY: parents and their children only. Most common in Indian cities (smaller homes, both parents working, migration for jobs). JOINT FAMILY: multiple generations and relatives living together. Common in rural areas; provides built-in support system. SINGLE-PARENT FAMILY: one parent raising children — due to death of a spouse, divorce, or choice. EXTENDED FAMILY: nuclear family maintaining close ties with grandparents and relatives even if not living together (common Indian pattern). ADOPTIVE FAMILY: children legally adopted — full family in every sense. FOSTER FAMILY: temporary care of children in need. India's Constitution protects all family types equally — Article 14 (equality) and Article 21 (dignity) apply to all.",
        example = "India has 14+ million single mothers (2019 NSSO data). Many are widows, abandoned women, or divorcees who raise children alone while managing financial pressures. Self Help Groups (SHGs) — microfinance groups of 10–15 women — have been transformative: shared savings, loans for small businesses, emotional support. Community compensating for family structure gaps.",
        keyPoints = listOf("Nuclear: parents + children — most common in Indian cities", "Joint: multiple generations — support system, shared costs", "Single-parent: one parent raising children — 14+ million in India", "All family types equally protected under India's Constitution"),
        source = "authored",
    ),
    "Roles and Relationships in a Family" to Lesson(
        explanation = "Family relationships form our first and most formative social bonds. VERTICAL RELATIONSHIPS: between generations — parent-child, grandparent-grandchild. These involve nurturing, guidance, learning, and care. HORIZONTAL RELATIONSHIPS: within a generation — siblings, cousins. These involve companionship, cooperation, conflict (learning to resolve it!), and lifelong friendship. INDIA'S RELATIONSHIP VOCABULARY is the world's most precise — unique terms for maternal uncle (mama), paternal uncle (chacha/tau), maternal grandfather (nana), paternal grandfather (dada), etc. This precision reflects how deeply India values family relationships. CHANGING ROLES: traditional gender roles in Indian families are evolving — fathers cooking, mothers working, children more involved in decisions — reflecting broader social change.",
        example = "The 'sandwich generation' in modern India: adults in their 40s simultaneously caring for their own children AND their ageing parents. Managing two generations of dependents while working full-time is India's new middle-class reality — 60+ million people in this situation. It shows why family relationships, their roles, and responsibilities matter practically.",
        keyPoints = listOf("Vertical: parent-child, grandparent-grandchild — nurturing, learning, care", "Horizontal: siblings, cousins — companionship, cooperation, conflict resolution", "India's relationship vocabulary: most precise in the world (mama, chacha, nana, dada)", "Changing roles: gender norms evolving; 'sandwich generation' caring for two generations"),
        source = "authored",
    ),
    "How Families Celebrate Together" to Lesson(
        explanation = "Family celebrations are rituals that strengthen bonds, transmit culture, and create shared memories. FESTIVALS: Diwali with diyas and sweets; Eid with seviyan and new clothes; Christmas with cake and carols; Baisakhi with bhangra. LIFE CYCLE EVENTS: births (naming ceremony/naamkaran), birthdays, coming-of-age ceremonies (thread ceremony/upanayana, mundan), weddings (the biggest Indian celebration — often 3–7 days), anniversaries, deaths (antim samskara — last rites). DAILY RITUALS: eating together (research shows families who eat together regularly communicate better and children have better academic outcomes), morning prayers, storytelling at bedtime. These celebrations are not just fun — they are the glue of family identity, cultural continuity, and emotional health.",
        example = "The Indian wedding: a 3–7 day event with multiple ceremonies — tilak, mehendi, haldi, sangeet, wedding ceremony (saptapadi/nikah/anand karaj depending on religion), reception. Each ceremony has deep symbolic meaning AND practically brings extended family together, reinforcing bonds. The average Indian wedding: 300–500 guests, elaborate rituals, decades of planning. A family's biggest collective celebration.",
        keyPoints = listOf("Festivals unite family and community — transmit culture across generations", "Life cycle: naming, mundan, upanayana, wedding, death rites — mark transitions", "Shared meals: families who eat together communicate better, children perform better academically", "Celebrations = family glue — emotional health + cultural continuity"),
        source = "authored",
    ),
    "Respecting Different Kinds of Families" to Lesson(
        explanation = "Every family is unique — in structure, size, culture, religion, and tradition. RESPECT means recognising that difference is not deficiency. A child with two working parents is not deprived; a single-parent family is not incomplete; a joint family is not old-fashioned; a small nuclear family is not isolated. INCLUSION means treating all classmates equally regardless of their family background. INDIA'S CONSTITUTIONAL VALUES: equality (Article 14), non-discrimination (Article 15), dignity (Article 21) — these values apply to families too. MEDIA REPRESENTATION: Indian TV and film still predominantly show one family type — children who don't see their reality represented can feel invisible. Teachers, schools, and communities must actively include diverse family realities.",
        example = "Mahatma Gandhi's inclusive family: his extended family included people of different religions, backgrounds, and beliefs in his Sevagram Ashram community — he called it his family. Kasturba managed this community household. Tagore's Santiniketan was a school-community-family — children from all backgrounds living and learning together. Great Indians created family beyond blood.",
        keyPoints = listOf("All family types are valid — structure does not determine love or capability", "Respect: difference is not deficiency", "Article 14, 15, 21: equality, non-discrimination, dignity — apply to all families", "Inclusion: treat all classmates equally regardless of family background"),
        source = "authored",
    ),
    "Left and Right — Directions in Our Body and Space" to Lesson(
        explanation = "LEFT and RIGHT are the most fundamental spatial directions — relative to our own body. Most people are RIGHT-HANDED (85% of humans); some are LEFT-HANDED (15%). India's tradition: right hand for eating and giving; left for cleaning — deep cultural significance of handedness. LEFT-RIGHT IN SPACE: depends on which way you are facing — your right changes when you turn around. This relativity makes left-right the hardest directions to communicate consistently. LATERAL INVERSION: mirrors reverse left and right — the image's right is your left. PRACTICAL USES: giving directions ('turn left at the temple'), traffic rules (drive on the left in India), sports (left-hand drive vs right-hand drive cricketer), surgery (marking 'left knee' before operation).",
        example = "Why do ambulances have 'AMBULANCE' written in reverse? So when a driver sees the ambulance in their rear-view mirror (which reverses left-right), the text reads normally — making it immediately readable. Left-right understanding saves lives. India made this a legal requirement for emergency vehicles.",
        keyPoints = listOf("Left and right are body-relative directions — change when you turn around", "85% right-handed; 15% left-handed — both normal", "Mirror lateral inversion: image's right = your left", "AMBULANCE written reversed so rear-view mirror shows it correctly"),
        source = "authored",
    ),
    "The Four Directions — N, S, E, W" to Lesson(
        explanation = "The four CARDINAL DIRECTIONS provide absolute orientation in space — independent of which way you are facing. NORTH: toward Earth's geographic North Pole; Polaris (North Star) points North at night. SOUTH: opposite to North. EAST: direction of sunrise. WEST: direction of sunset. USING DIRECTIONS: if you know one direction, you know all four — face East (sunrise) and: behind = West, left = North, right = South. COMPASS: magnetic needle aligns with Earth's magnetic field (close to but not exactly geographic North). COMPASS ROSE: diagram showing all 4 cardinal + 4 intermediate directions. INDIA USING DIRECTIONS: Himalayas to the North, Indian Ocean to the South, Pakistan-Afghanistan to the West, Bangladesh-Myanmar to the East — directions define India's geopolitical geography.",
        example = "The Konark Sun Temple (Odisha): built as a giant chariot of the Sun God Surya — the temple is perfectly oriented so the Sun's rays fall directly on the main idol at specific times. Ancient Indian architects used precise astronomical knowledge of directions to orient temples — Vastu Shastra (traditional Indian architecture) is based on directions, space, and cosmic geometry.",
        keyPoints = listOf("Cardinal directions: fixed in space — North (pole star), East (sunrise), West (sunset)", "Face East: behind=West, left=North, right=South", "Compass: magnetic needle points (roughly) North", "Konark Sun Temple: perfectly directionally oriented to sunrise — ancient astronomical precision"),
        source = "authored",
    ),
    "Reading a Simple Map" to Lesson(
        explanation = "MAP READING is a fundamental skill — used in travel, hiking, disaster response, urban planning, and education. STEPS: (1) Read the TITLE — what is this a map of? (2) Find the NORTH ARROW — orient yourself. (3) Read the LEGEND — what do symbols mean? (4) Use the SCALE — how far is it really? (5) Identify your LOCATION on the map. (6) Find your DESTINATION. (7) Plan the ROUTE using directions and landmarks. TYPES OF MAPS: political (shows countries/states/cities), physical (terrain, rivers, mountains), road (routes and distances), weather (temperature, rainfall), historical, topographic. India's SURVEY OF INDIA (1767) produces official maps. ISRO's BHUVAN is India's satellite-based digital map — shows crop patterns, forests, floods, urban growth.",
        example = "During the 2018 Kerala floods, ISRO's Bhuvan satellite maps showed exactly which roads were submerged and which were passable. Rescue teams used these real-time maps to plan routes, identify stranded people, and deploy relief. Digital map reading directly saved lives — technology serving humanity at its most useful.",
        keyPoints = listOf("Map reading steps: Title → North arrow → Legend → Scale → Location → Route", "Political maps: countries/states; Physical: terrain/rivers; Road: routes", "Survey of India (1767): oldest Indian scientific department — official maps", "ISRO Bhuvan: satellite digital map used in disaster relief and urban planning"),
        source = "authored",
    ),
    "Giving and Following Directions" to Lesson(
        explanation = "GIVING DIRECTIONS requires knowing your location, the destination, and the route. GOOD DIRECTIONS include: starting point (where you are), landmarks ('turn left at the red temple'), compass directions ('walk North'), distances ('about 200 metres'), confirmation ('you'll see the school on your right'). FOLLOWING DIRECTIONS requires: attention, spatial awareness, knowing left from right, recognising landmarks. CHALLENGES: 'right' and 'left' are giver-relative (if you face me and say 'your right', it's my left!); landmarks change over time; poor directions cause frustration. DIGITAL NAVIGATION: GPS apps (Google Maps, ISRO Bhuvan) have changed direction-giving — but GPS fails in remote areas, battery dies, signals drop. Traditional map reading and direction-giving remain essential survival skills.",
        example = "Mountain rescue in Himalayas: a trekker lost near Roopkund Lake calls for help. Without GPS signal and with low battery, they must describe their location using landmarks, direction of sun, visible peaks (direction), and terrain type. Rescue teams navigate using topographic maps. Traditional direction skills = survival skills when technology fails.",
        keyPoints = listOf("Good directions: start point → landmarks → compass direction → distance → confirmation", "Left/right are giver-relative — use compass directions to avoid confusion", "GPS is powerful but fails (no signal, dead battery) — traditional skills remain essential", "Mountain rescue: traditional map + direction skills save lives when GPS fails"),
        source = "authored",
    ),
    // ── End of Class 3 EVS authored lessons part 3 ───────────────
    // ── Class 1 Hindi authored lessons ───────────────────────────
    "स्वर — अ से अः" to Lesson(
        explanation = "हिंदी में 11 स्वर होते हैं — अ, आ, इ, ई, उ, ऊ, ए, ऐ, ओ, औ, अं, अः। स्वर वे ध्वनियाँ हैं जो बिना किसी व्यंजन की सहायता के बोली जा सकती हैं। हर स्वर से एक शब्द याद करो — जैसे अ से अनार, आ से आम।",
        example = "अ से अनार 🍎 | आ से आम 🥭 | इ से इमली | ई से ईख | उ से उल्लू | ऊ से ऊँट",
        keyPoints = listOf(
            "हिंदी में 11 स्वर होते हैं",
            "स्वर अकेले बोले जा सकते हैं — उन्हें किसी व्यंजन की मदद नहीं चाहिए",
            "हर स्वर से एक शब्द जोड़कर याद करो",
        ),
        source = "authored",
    ),
    "व्यंजन — क से ज्ञ" to Lesson(
        explanation = "हिंदी में 33 व्यंजन होते हैं — क, ख, ग, घ से शुरू होकर ज्ञ तक। व्यंजन बोलने के लिए स्वर की मदद चाहिए। हर व्यंजन से एक शब्द याद करो — क से कमल, ख से खरगोश, ग से गाय।",
        example = "क से कमल | ख से खरगोश | ग से गाय | घ से घर | च से चाँद | छ से छाता",
        keyPoints = listOf(
            "हिंदी में 33 व्यंजन होते हैं",
            "व्यंजन को बोलने के लिए स्वर की ज़रूरत होती है",
            "व्यंजन और स्वर मिलकर शब्द बनाते हैं",
        ),
        source = "authored",
    ),
    "अक्षर पहचानना और लिखना" to Lesson(
        explanation = "हिंदी अक्षरों की अपनी खास आकृति होती है। हर अक्षर के ऊपर शिरोरेखा (सीधी रेखा) होती है। अक्षर लिखने के लिए पेंसिल को हल्के से पकड़ो और धीरे-धीरे अभ्यास करो।",
        example = "क + म + ल = कमल। हर अक्षर को बनाओ, फिर जोड़ो। रोज़ 5 अक्षरों का अभ्यास करो।",
        keyPoints = listOf(
            "हर अक्षर के ऊपर शिरोरेखा होती है",
            "पेंसिल को तीन उँगलियों से हल्के से पकड़ो",
            "रोज़ थोड़ा-थोड़ा अभ्यास करने से अक्षर अच्छे होते हैं",
        ),
        source = "authored",
    ),
    "आ, इ, ई की मात्राएँ" to Lesson(
        explanation = "मात्रा स्वर का वह चिह्न है जो व्यंजन के साथ जुड़ता है। आ की मात्रा (ा) — जैसे का, मा, ना। इ की मात्रा (ि) — जैसे कि, मि। ई की मात्रा (ी) — जैसे की, मी।",
        example = "क + ा = का (आ मात्रा) | क + ि = कि (इ मात्रा) | क + ी = की (ई मात्रा) | माला = म+ा+ल+ा",
        keyPoints = listOf(
            "आ की मात्रा (ा) अक्षर के दाईं तरफ लगती है",
            "इ की मात्रा (ि) अक्षर के बाईं तरफ लिखी जाती है पर बाद में बोली जाती है",
            "ई की मात्रा (ी) अक्षर के दाईं तरफ लगती है — आ से थोड़ी अलग",
        ),
        source = "authored",
    ),
    "उ, ऊ, ए, ऐ की मात्राएँ" to Lesson(
        explanation = "उ की मात्रा (ु) अक्षर के नीचे लगती है — जैसे कु (कुत्ता)। ऊ की मात्रा (ू) भी नीचे, पर बड़ी — जैसे कू (कूड़ा)। ए की मात्रा (े) ऊपर — जैसे के (केला)। ऐ की मात्रा (ै) ऊपर दो बिंदु — जैसे कै (कैसे)।",
        example = "कु = कुत्ता | कू = कूड़ा | के = केला | कै = कैसे | फूल (ू मात्रा) | देश (े मात्रा)",
        keyPoints = listOf(
            "उ (ु) और ऊ (ू) — दोनों नीचे लगती हैं, पर उ छोटी और ऊ बड़ी है",
            "ए (े) और ऐ (ै) — दोनों ऊपर लगती हैं",
            "मात्रा बदलने से शब्द का अर्थ बदल जाता है",
        ),
        source = "authored",
    ),
    "मात्राओं से शब्द बनाना" to Lesson(
        explanation = "व्यंजनों में मात्राएँ जोड़कर शब्द बनते हैं। जैसे — म + ा + ल + ा = माला, र + ा + म = राम, न + ी + ल + ा = नीला। शब्द बनाना सीखने के लिए पहले अक्षर जोड़ो, फिर मात्रा लगाओ।",
        example = "राम = र + ा + म | सीता = स + ी + त + ा | नीला = न + ी + ल + ा | माला = म + ा + ल + ा",
        keyPoints = listOf(
            "अक्षर + मात्रा = अर्थपूर्ण शब्द",
            "शब्द को तोड़कर फिर जोड़ने से लिखना-पढ़ना आसान होता है",
            "2-3 अक्षरों के शब्दों से शुरू करो",
        ),
        source = "authored",
    ),
    "कविता क्या होती है?" to Lesson(
        explanation = "कविता शब्दों से बनी सुंदर रचना है जिसमें लय और तुक होती है। लय मतलब शब्दों का संगीतमय बहाव, तुक मतलब पंक्तियों के अंत में एक जैसी आवाज़। Rimjhim में झूला, आम की टोकरी जैसी सुंदर कविताएँ हैं।",
        example = "झूला झूलें, मस्ती करें — यहाँ 'झूलें' और 'करें' में तुक है। ताली बजाते हुए कविता पढ़ो — लय महसूस होगी!",
        keyPoints = listOf(
            "कविता में लय (rhythm) होती है — ताली बजाकर महसूस करो",
            "तुक (rhyme) मतलब पंक्तियों के अंत में एक जैसी आवाज़",
            "कविता को भाव के साथ ज़ोर से पढ़ो",
        ),
        source = "authored",
    ),
    "कविता का भाव समझना" to Lesson(
        explanation = "'आम की टोकरी' में एक छोटी लड़की आम बेचती है। 'पत्ते ही पत्ते' में पेड़-पौधों के पत्तों का वर्णन है। कविता पढ़कर उसका भाव — यानी उसमें क्या दिख रहा है और कैसा लग रहा है — समझना ज़रूरी है।",
        example = "'आम की टोकरी — छोटी-सी लड़की, टोकरी भरी, आम लेलो आम!' — इस कविता को पढ़कर आँखों में एक मेहनती बच्ची की तस्वीर आती है।",
        keyPoints = listOf(
            "कविता पढ़कर उसमें क्या हो रहा है — यह सोचो",
            "कविता से कैसा महसूस हुआ — खुशी, हैरानी, उदासी?",
            "कविता में वर्णित चीज़ों का चित्र बनाओ",
        ),
        source = "authored",
    ),
    "कविता याद करना और सुनाना" to Lesson(
        explanation = "कविता याद करने के लिए बार-बार पढ़ो और ज़ोर से बोलो। लय की वजह से कविता जल्दी याद होती है। सुनाते समय आवाज़ में उतार-चढ़ाव रखो और आत्मविश्वास से सुनाओ।",
        example = "पहले 3 बार पढ़ो → फिर किताब बंद करो → धीरे-धीरे बोलो → आईने के सामने सुनाओ → परिवार को सुनाओ!",
        keyPoints = listOf(
            "बार-बार ज़ोर से पढ़ने से कविता याद होती है",
            "लय की मदद लो — एक पंक्ति भूलो तो लय से अगली याद आएगी",
            "आत्मविश्वास से सुनाओ — भूलना ठीक है, रुको और आगे बढ़ो",
        ),
        source = "authored",
    ),
    "कहानी के हिस्से — शुरुआत, बीच, अंत" to Lesson(
        explanation = "हर कहानी के तीन हिस्से होते हैं — शुरुआत (पात्र और जगह का परिचय), बीच (कोई समस्या या घटना), अंत (समाधान और सीख)। 'बंदर और गिलहरी' की कहानी इसी ढाँचे पर बनी है।",
        example = "कछुआ-खरगोश: शुरुआत — दोनों दौड़ लगाते हैं। बीच — खरगोश सो जाता है। अंत — कछुआ जीतता है। सीख — मेहनत करते रहो!",
        keyPoints = listOf(
            "शुरुआत: कौन है? कहाँ है?",
            "बीच: क्या हुआ? क्या मुश्किल आई?",
            "अंत: कैसे सुलझा? क्या सीख मिली?",
        ),
        source = "authored",
    ),
    "पात्र और उनके गुण" to Lesson(
        explanation = "कहानी में पात्र के गुण उसके व्यवहार से पता चलते हैं। अच्छे गुण — दयालु, ईमानदार, मेहनती, बहादुर। बुरे गुण — लालची, आलसी, झूठा। पात्रों के गुणों से हम सीखते हैं कि हमें कैसा बनना चाहिए।",
        example = "'सिंह और चूहा' में: चूहा — कृतज्ञ, बहादुर। सिंह — दयालु (पहले चूहे को छोड़ा)। दोनों ने एक-दूसरे की मदद की।",
        keyPoints = listOf(
            "पात्र के काम देखो — उससे उसके गुण पता चलते हैं",
            "अच्छे गुण वाले पात्र से सीखो कि वैसा बनो",
            "कहानी के पात्र काल्पनिक हो सकते हैं पर उनकी सीख असली होती है",
        ),
        source = "authored",
    ),
    "कहानी सुनाना और समझाना" to Lesson(
        explanation = "कहानी को अपने शब्दों में सुनाना एक महत्वपूर्ण कौशल है। सुनाते समय आवाज़ में भाव लाओ, पात्रों की नकल करो, और घटनाओं को सही क्रम में बताओ।",
        example = "'चींटी और टिड्डा' 3 वाक्यों में: गर्मियों में चींटी काम करती रही। सर्दी में टिड्डे के पास खाना नहीं था। चींटी ने मदद की — सीख: मेहनत ज़रूरी है।",
        keyPoints = listOf(
            "शुरुआत-बीच-अंत के क्रम में सुनाओ",
            "आवाज़ में उतार-चढ़ाव से कहानी जीवंत होती है",
            "अपने शब्दों में सुनाना — यह असली समझ की पहचान है",
        ),
        source = "authored",
    ),
    "वाक्य क्या होता है?" to Lesson(
        explanation = "वाक्य शब्दों का वह समूह है जो पूरी बात कहता है। वाक्य में कर्ता (काम करने वाला) और क्रिया (काम) ज़रूर होते हैं। हिंदी वाक्य के अंत में पूर्ण विराम (।) लगाते हैं।",
        example = "राम आम खाता है। (राम = कर्ता, खाता है = क्रिया) | 'नीला आकाश' — यह वाक्य नहीं, अधूरी बात है।",
        keyPoints = listOf(
            "वाक्य में कर्ता और क्रिया दोनों ज़रूरी हैं",
            "हिंदी वाक्य के अंत में पूर्ण विराम (।) लगता है",
            "हिंदी में क्रम: कर्ता + कर्म + क्रिया (जैसे राम आम खाता है)",
        ),
        source = "authored",
    ),
    "संज्ञा — नाम वाले शब्द" to Lesson(
        explanation = "संज्ञा वे शब्द हैं जो किसी व्यक्ति, जगह, चीज़ या जानवर का नाम बताते हैं। जैसे — राम (व्यक्ति), दिल्ली (जगह), किताब (चीज़), शेर (जानवर)। जिस चीज़ का नाम है — वह संज्ञा है।",
        example = "कमरे में देखो — मेज़, कुर्सी, किताब, पंखा — ये सब संज्ञाएँ हैं! हर चीज़ जिसका नाम है वह संज्ञा है।",
        keyPoints = listOf(
            "संज्ञा = नाम (व्यक्ति, जगह, चीज़, जानवर)",
            "वाक्य में संज्ञा ढूँढो — वह बताएगी किसके बारे में बात हो रही है",
            "खास नाम (राम, दिल्ली) = व्यक्तिवाचक संज्ञा",
        ),
        source = "authored",
    ),
    "क्रिया — काम वाले शब्द" to Lesson(
        explanation = "क्रिया वे शब्द हैं जो किसी काम को बताते हैं। जैसे — खाना, पीना, सोना, दौड़ना, हँसना। हिंदी में क्रिया आमतौर पर वाक्य के अंत में आती है।",
        example = "बच्चे उद्यान में खेलते हैं। (खेलते हैं = क्रिया) | एक दिन में: उठना, नहाना, खाना, पढ़ना, सोना — सब क्रियाएँ!",
        keyPoints = listOf(
            "क्रिया = काम (खाना, पीना, दौड़ना, सोना)",
            "हिंदी वाक्य में क्रिया अक्सर अंत में आती है",
            "क्रिया के बिना वाक्य अधूरा होता है",
        ),
        source = "authored",
    ),
    "खाने-पीने से जुड़े शब्द" to Lesson(
        explanation = "'पकौड़ी' कविता में खाने-पीने के मज़ेदार शब्द हैं। खाने से जुड़े हिंदी शब्द — पकौड़ी, चाय, रोटी, सब्ज़ी, मिठाई, नाश्ता, रसोई। इन शब्दों से रोज़ की बातचीत में काम आता है।",
        example = "बारिश में पकौड़ी और चाय — भारत का पसंदीदा नाश्ता! पकौड़ी = बेसन + सब्ज़ी + तेल। मीठा, नमकीन, तीखा — खाने के स्वाद।",
        keyPoints = listOf(
            "खाने के 8+ हिंदी नाम याद करो",
            "मीठा, नमकीन, तीखा, खट्टा — स्वाद के शब्द",
            "रसोई में बनने वाली चीज़ों के नाम — रोज़ की शब्दावली",
        ),
        source = "authored",
    ),
    "गाड़ी और यातायात के शब्द" to Lesson(
        explanation = "'छुक-छुक गाड़ी' कविता रेलगाड़ी के बारे में है। यातायात के हिंदी शब्द — रेलगाड़ी, बस, कार, साइकिल, हवाई जहाज़, नाव, ऑटो। रेलगाड़ी लोहे की पटरियों पर 'छुक-छुक' आवाज़ करते हुए चलती है।",
        example = "छुक-छुक! रेलगाड़ी पटरी पर चलती है। बस सड़क पर। नाव पानी पर। हवाई जहाज़ आकाश में।",
        keyPoints = listOf(
            "रेलगाड़ी पटरी पर, बस सड़क पर, नाव पानी पर चलती है",
            "'छुक-छुक' रेलगाड़ी की आवाज़ का अनुकरण है",
            "5+ यातायात साधनों के हिंदी नाम याद करो",
        ),
        source = "authored",
    ),
    "ध्वनि अनुकरण — आवाज़ों के शब्द" to Lesson(
        explanation = "ध्वनि अनुकरण शब्द किसी आवाज़ की नकल करते हैं। जैसे — छुक-छुक (गाड़ी), भौं-भौं (कुत्ता), म्याऊँ (बिल्ली), टर्र-टर्र (मेंढक), कूक (कोयल), दहाड़ (शेर)।",
        example = "जंगल में: शेर 'दहाड़'! कुत्ता 'भौं-भौं'! बिल्ली 'म्याऊँ'! मेंढक 'टर्र-टर्र'! ये शब्द आवाज़ की नकल करते हैं।",
        keyPoints = listOf(
            "ध्वनि अनुकरण = आवाज़ की नकल करने वाले शब्द",
            "5+ जानवरों की आवाज़ हिंदी में याद करो",
            "इन शब्दों से कहानी और कविता जीवंत होती है",
        ),
        source = "authored",
    ),
    "पेड़-पौधों से जुड़े हिंदी शब्द" to Lesson(
        explanation = "पेड़ के हिस्सों के हिंदी नाम — जड़ (roots), तना (trunk), डाल (branch), पत्ती (leaf), फूल (flower), फल (fruit)। पेड़ हमें छाया, फल, ऑक्सीजन, और लकड़ी देते हैं।",
        example = "आम के पेड़ में: जड़ें ज़मीन में, तना मज़बूत, डालियाँ फैली, हरी पत्तियाँ, पीले फूल, और मीठे आम!",
        keyPoints = listOf(
            "पेड़ के 6 हिस्से: जड़, तना, डाल, पत्ती, फूल, फल",
            "पेड़ हमें छाया, फल, ऑक्सीजन देते हैं",
            "पेड़ लगाओ — पर्यावरण बचाओ",
        ),
        source = "authored",
    ),
    "मौसम और ऋतुओं के हिंदी शब्द" to Lesson(
        explanation = "भारत में तीन मुख्य ऋतुएँ — गर्मी (ग्रीष्म), बारिश (वर्षा), सर्दी (शीत)। मौसम के शब्द — धूप, बादल, बारिश, कोहरा, ओस, ठंड। इन शब्दों से मौसम का वर्णन करते हैं।",
        example = "गर्मी: तेज़ धूप, पसीना, आम, पानी पियो। बारिश: बादल, छाता, मेंढक, हरे खेत। सर्दी: कोहरा, स्वेटर, गर्म चाय।",
        keyPoints = listOf(
            "भारत में 3 मुख्य ऋतुएँ: गर्मी, बारिश, सर्दी",
            "हर मौसम के 3-4 खास शब्द याद करो",
            "आज का मौसम हिंदी में 2-3 वाक्यों में बताओ",
        ),
        source = "authored",
    ),
    "पानी के महत्व से जुड़े हिंदी शब्द" to Lesson(
        explanation = "पानी के स्रोत — नदी, तालाब, कुआँ, झरना, बारिश। पानी के उपयोग — पीना, नहाना, खाना बनाना, खेत सींचना। पानी बचाना हमारी ज़िम्मेदारी है।",
        example = "नदी से खेतों को पानी, कुएँ से पीने का पानी, बारिश से तालाब भरते हैं। ब्रश करते समय नल बंद करो — पानी बचाओ!",
        keyPoints = listOf(
            "पानी के 5 स्रोत: नदी, तालाब, कुआँ, झरना, बारिश",
            "पानी के 4 उपयोग: पीना, नहाना, खाना, खेती",
            "पानी सीमित है — बर्बाद मत करो",
        ),
        source = "authored",
    ),
    "परिवार के सदस्य — हिंदी नाम" to Lesson(
        explanation = "परिवार के सदस्यों के हिंदी नाम — माँ, पिताजी, दादा, दादी, नाना, नानी, भाई, बहन, चाचा, चाची, मामा, मामी। दादी पिताजी की माँ है; नानी माँ की माँ है।",
        example = "'दो भाई' कहानी: बड़ा भाई सोचता था 'छोटे को ज़्यादा दो', छोटा सोचता था 'बड़े को ज़्यादा दो' — यही परिवार का प्यार है!",
        keyPoints = listOf(
            "दादी = पिताजी की माँ | नानी = माँ की माँ",
            "परिवार में एक-दूसरे का ख्याल रखना ज़रूरी है",
            "8+ परिवार के सदस्यों के नाम याद करो",
        ),
        source = "authored",
    ),
    "दोस्ती और मदद — मूल्य और भाषा" to Lesson(
        explanation = "दोस्ती में साझा करना, समझना, और माफ़ करना ज़रूरी है। दोस्ती के हिंदी शब्द — सहायता, मदद, साथ देना, बाँटना, माफ़ करना। सच्चा दोस्त मुश्किल में काम आता है।",
        example = "'बंदर और गिलहरी': बंदर ने गलती मानी, गिलहरी ने माफ़ किया, दोनों ने मिलकर खाया — यही दोस्ती!",
        keyPoints = listOf(
            "दोस्त मुश्किल में साथ देता है",
            "बाँटना, माफ़ करना, समझना — दोस्ती के तीन स्तंभ",
            "दोस्त के बारे में हिंदी में 3 वाक्य लिखो",
        ),
        source = "authored",
    ),
    "आदर और विनम्रता के शब्द" to Lesson(
        explanation = "आदर के हिंदी शब्द — नमस्ते, धन्यवाद, कृपया, माफ़ कीजिए, आप। बड़ों को 'आप' कहते हैं। ये शब्द रिश्तों को मधुर और मज़बूत बनाते हैं।",
        example = "मिलने पर: नमस्ते! | मदद मिले तो: धन्यवाद! | कुछ माँगना हो: कृपया... | गलती हो: माफ़ कीजिए!",
        keyPoints = listOf(
            "नमस्ते = अभिवादन | धन्यवाद = आभार | माफ़ कीजिए = क्षमा",
            "बड़ों को 'आप' कहो — यह आदर का प्रतीक है",
            "ये छोटे शब्द बड़ा फ़र्क डालते हैं",
        ),
        source = "authored",
    ),
    // ── End of Class 1 Hindi authored lessons ─────────────────────
)

private fun lessonFor(topic: String): Lesson =
    AUTHORED_LESSONS[topic] ?: Lesson(null, null, listOf(null, null, null), "generated")

private val OPTION_LETTERS = listOf("A", "B", "C", "D")

// ── phase enum ────────────────────────────────────────────────

private enum class Phase { LEARN, CHECK, DONE }

// ── entry point ───────────────────────────────────────────────

@Composable
fun StudySessionScreen(
    subjectId: String,
    chapter: String,
    topic: String,
    onBack: () -> Unit,
    onCheckYourself: (subjectId: String, chapter: String, topic: String) -> Unit,
    onAskAboutThis: (question: String) -> Unit,
) {
    val subject = SUBJECTS.find { it.id == subjectId } ?: SUBJECTS[0]
    val allTopics = remember(chapter) { topicsOf(chapter) }

    var phase by rememberSaveable { mutableStateOf(Phase.LEARN) }
    var score by rememberSaveable { mutableIntStateOf(0) }
    val totalQs = remember(topic) { questionsFor(topic).size }

    when (phase) {
        Phase.LEARN -> LearnPhase(
            subject = subject,
            chapter = chapter,
            topic = topic,
            onBack = onBack,
            onCheckYourself = { phase = Phase.CHECK },
            onAskAboutThis = { onAskAboutThis("Tell me more about $topic") },
        )
        Phase.CHECK -> CheckPhase(
            subject = subject,
            chapter = chapter,
            topic = topic,
            onExit = { phase = Phase.LEARN },
            onFinish = { finalScore ->
                score = finalScore
                phase = Phase.DONE
            },
        )
        Phase.DONE -> DonePhase(
            subject = subject,
            chapter = chapter,
            topic = topic,
            score = score,
            total = totalQs,
            allTopics = allTopics,
            onBack = onBack,
            onNextTopic = { nextTopic ->
                onCheckYourself(subjectId, chapter, nextTopic)
            },
        )
    }
}

// ══ LEARN ═════════════════════════════════════════════════════

@Composable
private fun LearnPhase(
    subject: com.google.ai.edge.gallery.ui.tutai.Subject,
    chapter: String,
    topic: String,
    onBack: () -> Unit,
    onCheckYourself: () -> Unit,
    onAskAboutThis: () -> Unit,
) {
    val lesson = remember(topic) { lessonFor(topic) }
    val generated = lesson.source == "generated"

    var full by remember { mutableStateOf(false) }
    var thinking by remember { mutableStateOf(generated) }
    var nonce by remember { mutableIntStateOf(0) }

    LaunchedEffect(generated, nonce) {
        if (generated) { thinking = true; delay(900); thinking = false }
        else thinking = false
    }

    Surface(modifier = Modifier.fillMaxSize(), color = SSPaper) {
        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 8.dp),
            ) {
                IconButton(onClick = onBack, modifier = Modifier.size(36.dp)) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = SSInk)
                }
                Text("${subject.label} › $chapter", fontSize = 13.sp, color = SSInk60, modifier = Modifier.weight(1f))
            }

            Text(topic, fontSize = 22.sp, fontWeight = FontWeight.SemiBold, color = SSInk, lineHeight = 28.sp)
            Spacer(Modifier.height(10.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                LevelChip("Simple", !full) { full = false }
                LevelChip("Full",   full)  { full = true  }
            }
            Spacer(Modifier.height(14.dp))

            Column(
                modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                SourceTag(generated)

                if (thinking) {
                    ThinkingPlaceholder(4)
                }
                AnimatedVisibility(visible = !thinking, enter = fadeIn(), exit = fadeOut()) {
                    if (lesson.explanation != null) {
                        Text(lesson.explanation, fontSize = 16.sp, lineHeight = 24.sp, color = SSInk)
                    } else {
                        SkeletonBars(listOf(1f, 0.94f, 0.88f, 0.62f), 10)
                    }
                }

                if (full) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(SSAccentSoft)
                            .border(1.5.dp, SSInk25, RoundedCornerShape(14.dp))
                            .padding(13.dp),
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Worked example", fontSize = 13.sp, color = SSInk60)
                            if (thinking || lesson.example == null) {
                                SkeletonBars(listOf(1f, 0.82f), 9)
                            } else {
                                Text(lesson.example, fontSize = 14.sp, lineHeight = 21.sp, color = SSInk)
                            }
                        }
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Key points", fontSize = 13.sp, color = SSInk60)
                    if (thinking) {
                        listOf(0.90f, 0.78f, 0.84f).forEach { w ->
                            Box(Modifier.fillMaxWidth(w).height(9.dp).clip(RoundedCornerShape(5.dp)).background(SSInk25))
                        }
                    } else {
                        lesson.keyPoints.forEachIndexed { i, kp ->
                            Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                Box(
                                    modifier = Modifier.size(20.dp).clip(CircleShape).background(SSAccent),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text("${i + 1}", fontSize = 11.sp, color = Color.White, fontWeight = FontWeight.Bold)
                                }
                                if (kp != null) {
                                    Text(kp, fontSize = 14.sp, lineHeight = 20.sp, color = SSInk, modifier = Modifier.weight(1f))
                                } else {
                                    Box(Modifier.weight(1f).height(9.dp).clip(RoundedCornerShape(5.dp)).background(SSInk25))
                                }
                            }
                        }
                    }
                }

                if (generated && !thinking) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                        OutlineButton("↻  Try another", Modifier.weight(1f)) { nonce++ }
                        OutlineButton("Ask about this", Modifier.weight(1f)) { onAskAboutThis() }
                    }
                }
                Spacer(Modifier.height(4.dp))
            }

            Button(
                onClick = onCheckYourself,
                modifier = Modifier.fillMaxWidth().height(56.dp).padding(top = 8.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = if (thinking) SSInk25 else SSAccent),
                enabled = !thinking,
            ) {
                Text("Check what you learned →", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
            }
        }
    }
}

// ══ CHECK ═════════════════════════════════════════════════════

@Composable
private fun CheckPhase(
    subject: com.google.ai.edge.gallery.ui.tutai.Subject,
    chapter: String,
    topic: String,
    onExit: () -> Unit,
    onFinish: (score: Int) -> Unit,
) {
    val questions = remember(topic) { questionsFor(topic) }
    var qIndex by rememberSaveable { mutableIntStateOf(0) }
    var selected by rememberSaveable { mutableStateOf<Int?>(null) }
    var checked by rememberSaveable { mutableStateOf(false) }
    var score by rememberSaveable { mutableIntStateOf(0) }

    val item = questions[qIndex]
    val isRight = checked && selected == item.correct

    fun advance() {
        if (qIndex + 1 >= questions.size) {
            onFinish(score)
        } else {
            qIndex++; selected = null; checked = false
        }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = SSPaper) {
        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp)) {

            // ── header: close + progress bars + counter ───────────
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.padding(bottom = 8.dp),
            ) {
                Text("✕", fontSize = 20.sp, color = SSInk, modifier = Modifier.clickable { onExit() })
                Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    questions.forEachIndexed { i, _ ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(7.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    when {
                                        i < qIndex -> SSAccent
                                        i == qIndex -> SSInk60
                                        else -> SSInk25
                                    }
                                ),
                        )
                    }
                }
                Text("${qIndex + 1}/${questions.size}", fontSize = 13.sp, color = SSInk60)
            }

            Text("Quick check · $topic", fontSize = 13.sp, color = SSInk60, modifier = Modifier.padding(bottom = 14.dp))

            // ── question bubble ───────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(SSPaper2)
                    .border(1.5.dp, SSInk25, RoundedCornerShape(14.dp))
                    .padding(16.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(item.question, fontSize = 17.sp, color = SSInk, textAlign = TextAlign.Center, lineHeight = 24.sp)
            }

            Spacer(Modifier.height(14.dp))

            // ── options ───────────────────────────────────────────
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item.options.forEachIndexed { idx, opt ->
                    val isCorrect = checked && idx == item.correct
                    val isWrong   = checked && selected == idx && idx != item.correct
                    val isSelected = selected == idx

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                when {
                                    isCorrect  -> SSAccentSoft
                                    isWrong    -> SSWrong
                                    isSelected -> SSAccentSoft
                                    else       -> SSPaper
                                }
                            )
                            .border(
                                1.5.dp,
                                when {
                                    isCorrect  -> SSAccent
                                    isWrong    -> SSAccent
                                    isSelected -> SSAccent
                                    else       -> SSInk25
                                },
                                RoundedCornerShape(12.dp),
                            )
                            .clickable(enabled = !checked) { selected = idx }
                            .padding(horizontal = 13.dp, vertical = 13.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(26.dp)
                                .clip(CircleShape)
                                .border(2.dp, if (isSelected || isCorrect) SSAccent else SSInk25, CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(OPTION_LETTERS[idx], fontSize = 12.sp, color = SSInk, fontWeight = FontWeight.Medium)
                        }
                        Text(opt, fontSize = 15.sp, color = SSInk, modifier = Modifier.weight(1f), lineHeight = 20.sp)
                        if (isCorrect) Text("✓", fontSize = 16.sp, color = SSAccent, fontWeight = FontWeight.Bold)
                        if (isWrong)   Text("✕", fontSize = 16.sp, color = SSInk60)
                    }
                }
            }

            // ── feedback box (shown after check) ─────────────────
            if (checked) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(SSPaper2)
                        .border(1.5.dp, SSInk25, RoundedCornerShape(12.dp))
                        .padding(12.dp),
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(if (isRight) "✓" else "ℹ", fontSize = 15.sp, color = SSAccent)
                        Text(item.explanation, fontSize = 13.sp, color = SSInk, lineHeight = 19.sp, modifier = Modifier.weight(1f))
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // ── action button ─────────────────────────────────────
            if (!checked) {
                Button(
                    onClick = {
                        if (selected != null) {
                            checked = true
                            if (selected == item.correct) score++
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SSAccent),
                    enabled = selected != null,
                ) {
                    Text("Check answer", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                }
            } else {
                Button(
                    onClick = { advance() },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SSAccent),
                ) {
                    Text(
                        if (qIndex + 1 >= questions.size) "Finish" else "Next →",
                        fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color.White,
                    )
                }
            }
        }
    }
}

// ══ DONE ══════════════════════════════════════════════════════

@Composable
private fun DonePhase(
    subject: com.google.ai.edge.gallery.ui.tutai.Subject,
    chapter: String,
    topic: String,
    score: Int,
    total: Int,
    allTopics: List<String>,
    onBack: () -> Unit,
    onNextTopic: (topic: String) -> Unit,
) {
    val pct = if (total > 0) (score * 100) / total else 0
    val idx = allTopics.indexOf(topic)
    val nextTopic = if (idx in 0 until allTopics.size - 1) allTopics[idx + 1] else null

    Surface(modifier = Modifier.fillMaxSize(), color = SSPaper) {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp),
        ) {
            Row(modifier = Modifier.padding(bottom = 8.dp)) {
                Text("✕", fontSize = 20.sp, color = SSInk, modifier = Modifier.clickable { onBack() })
            }

            // ── centred result ────────────────────────────────────
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                ScoreRing(pct = pct, score = score, total = total, sizeDp = 120)
                Spacer(Modifier.height(20.dp))
                Text(topic, fontSize = 20.sp, fontWeight = FontWeight.SemiBold, color = SSInk, textAlign = TextAlign.Center, lineHeight = 26.sp)
                Spacer(Modifier.height(8.dp))
                Text(
                    when {
                        pct == 100 -> "Perfect! Topic fully mastered."
                        pct >= 67  -> "Great job — topic marked done."
                        else       -> "Learned and checked. Keep practising!"
                    },
                    fontSize = 14.sp,
                    color = SSInk60,
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp,
                )
            }

            // ── next topic CTA ────────────────────────────────────
            if (nextTopic != null) {
                Button(
                    onClick = { onNextTopic(nextTopic) },
                    modifier = Modifier.fillMaxWidth().height(54.dp).padding(bottom = 8.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SSAccent),
                ) {
                    Text("Next topic: $nextTopic →", fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                }
            }

            Button(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SSPaper2),
            ) {
                Text("Back to chapter", fontSize = 15.sp, color = SSInk)
            }
        }
    }
}

// ── ScoreRing ─────────────────────────────────────────────────

@Composable
private fun ScoreRing(pct: Int, score: Int, total: Int, sizeDp: Int) {
    val accent = SSAccent
    val track  = SSInk25
    Box(
        modifier = Modifier
            .size(sizeDp.dp)
            .drawBehind {
                val stroke = 8.dp.toPx()
                val inset  = stroke / 2f
                val arcSize = Size(this.size.width - stroke, this.size.height - stroke)
                val topLeft = Offset(inset, inset)
                drawArc(track, 0f, 360f, false, topLeft, arcSize, style = Stroke(stroke, cap = StrokeCap.Round))
                if (pct > 0) {
                    drawArc(accent, -90f, 360f * pct / 100f, false, topLeft, arcSize, style = Stroke(stroke, cap = StrokeCap.Round))
                }
            },
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("$score/$total", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = SSInk)
            Text("$pct%", fontSize = 13.sp, color = SSInk60)
        }
    }
}

// ── shared sub-composables ────────────────────────────────────

@Composable
private fun SourceTag(generated: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(7.dp)) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(if (generated) Color.Transparent else SSAccent)
                .border(2.dp, SSAccent, CircleShape),
        )
        Text(
            if (generated) "AI HELPER · CHECK YOUR BOOK" else "FROM YOUR TEXTBOOK",
            fontSize = 10.sp, fontFamily = FontFamily.Monospace,
            letterSpacing = 0.8.sp, color = SSAccent, fontWeight = FontWeight.Medium,
        )
    }
}

@Composable
private fun ThinkingPlaceholder(lines: Int) {
    Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
        Text("thinking...", fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = SSInk25, fontStyle = FontStyle.Italic)
        val widths = listOf(1f, 0.92f, 0.70f, 0.85f, 0.60f)
        repeat(lines) { i ->
            Box(Modifier.fillMaxWidth(widths[i % widths.size]).height(9.dp).clip(RoundedCornerShape(5.dp)).background(SSInk25))
        }
    }
}

@Composable
private fun SkeletonBars(widths: List<Float>, height: Int) {
    Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
        widths.forEach { w ->
            Box(Modifier.fillMaxWidth(w).height(height.dp).clip(RoundedCornerShape(5.dp)).background(SSInk25))
        }
    }
}


@Composable
private fun LevelChip(label: String, active: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (active) SSAccentSoft else Color.Transparent)
            .border(1.5.dp, if (active) SSInk else SSInk25, RoundedCornerShape(20.dp))
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 6.dp),
    ) {
        Text(label, fontSize = 13.sp, color = SSInk, fontWeight = if (active) FontWeight.Medium else FontWeight.Normal)
    }
}

@Composable
private fun OutlineButton(label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(SSPaper)
            .border(1.5.dp, SSInk25, RoundedCornerShape(10.dp))
            .clickable { onClick() }
            .padding(vertical = 11.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(label, fontSize = 13.sp, color = SSInk)
    }
}
