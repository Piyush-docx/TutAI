/*
 * Copyright 2025 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.google.ai.edge.gallery.ui.navigation

import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.EaseOutExpo
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.google.ai.edge.gallery.GalleryEvent
import com.google.ai.edge.gallery.customtasks.common.CustomTaskData
import com.google.ai.edge.gallery.customtasks.common.CustomTaskDataForBuiltinTask
import com.google.ai.edge.gallery.data.ModelDownloadStatusType
import com.google.ai.edge.gallery.data.Task
import com.google.ai.edge.gallery.data.isLegacyTasks
import com.google.ai.edge.gallery.firebaseAnalytics
import com.google.ai.edge.gallery.ui.benchmark.BenchmarkScreen
import com.google.ai.edge.gallery.ui.common.ErrorDialog
import com.google.ai.edge.gallery.ui.common.ModelPageAppBar
import com.google.ai.edge.gallery.ui.common.chat.ModelDownloadStatusInfoPanel
import com.google.ai.edge.gallery.ui.modelmanager.GlobalModelManager
import com.google.ai.edge.gallery.ui.modelmanager.ModelInitializationStatusType
import com.google.ai.edge.gallery.ui.modelmanager.ModelManager
import com.google.ai.edge.gallery.ui.modelmanager.ModelManagerViewModel
import com.google.ai.edge.gallery.data.UserProfile
import com.google.ai.edge.gallery.data.UserProfileStore
import com.google.ai.edge.gallery.ui.notifications.NotificationsScreen
import com.google.ai.edge.gallery.ui.onboarding.OnboardingScreen
import com.google.ai.edge.gallery.ui.tutai.AnswerMode
import com.google.ai.edge.gallery.ui.tutai.AnswerScreen
import com.google.ai.edge.gallery.ui.tutai.TUTAI_MODEL_NAME
import com.google.ai.edge.gallery.ui.tutai.AskScreen
import com.google.ai.edge.gallery.ui.tutai.ChapterScreen
import com.google.ai.edge.gallery.ui.tutai.ExamScreen
import com.google.ai.edge.gallery.ui.tutai.MockReportScreen
import com.google.ai.edge.gallery.ui.tutai.MockSetupScreen
import com.google.ai.edge.gallery.ui.tutai.MockTestScreen
import com.google.ai.edge.gallery.ui.tutai.TopicQScreen
import com.google.ai.edge.gallery.ui.tutai.FlashcardScreen
import com.google.ai.edge.gallery.ui.tutai.topicsOf
import com.google.ai.edge.gallery.ui.tutai.RevSelectScreen
import com.google.ai.edge.gallery.ui.tutai.RevisionScreen
import com.google.ai.edge.gallery.ui.tutai.SettingsScreen
import com.google.ai.edge.gallery.ui.tutai.PracticeQuestionsScreen
import com.google.ai.edge.gallery.ui.tutai.ProgressScreen
import com.google.ai.edge.gallery.ui.tutai.StudySessionScreen
import com.google.ai.edge.gallery.ui.tutai.SubjectScreen
import com.google.ai.edge.gallery.ui.tutai.TopicScreen
import com.google.ai.edge.gallery.ui.tutai.TutAIHomeScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private const val TAG = "AGGalleryNavGraph"
private const val ROUTE_ONBOARDING = "onboarding"
private const val ROUTE_HOMESCREEN = "homepage"
private const val ROUTE_SUBJECT = "subject"
private const val ROUTE_CHAPTER = "chapter"
private const val ROUTE_TOPIC   = "topic"
private const val ROUTE_ANSWER    = "answer"
private const val ROUTE_ASK       = "ask"
private const val ROUTE_SETTINGS  = "settings"
private const val ROUTE_REVSELECT   = "revselect"
private const val ROUTE_FLASHCARDS  = "flashcards"
private const val ROUTE_REVISION    = "revision"
private const val ROUTE_EXAM      = "exam"
private const val ROUTE_SESSION   = "session"
private const val ROUTE_PROGRESS   = "progress"
private const val ROUTE_PRACTICE_Q  = "practiceq"
private const val ROUTE_TOPIC_Q     = "topicq"
private const val ROUTE_MOCK_SETUP  = "mocksetup"
private const val ROUTE_MOCK_TEST   = "mocktest"
private const val ROUTE_MOCK_REPORT = "mockreport"
private const val ROUTE_MODEL_LIST = "model_list"
private const val ROUTE_MODEL = "route_model"
private const val ROUTE_BENCHMARK = "benchmark"
private const val ROUTE_MODEL_MANAGER = "model_manager"
private const val ROUTE_NOTIFICATIONS = "notifications"
private const val ENTER_ANIMATION_DURATION_MS = 500
private val ENTER_ANIMATION_EASING = EaseOutExpo
private const val ENTER_ANIMATION_DELAY_MS = 100

private const val EXIT_ANIMATION_DURATION_MS = 500
private val EXIT_ANIMATION_EASING = EaseOutExpo

private fun enterTween(): FiniteAnimationSpec<IntOffset> {
  return tween(
    ENTER_ANIMATION_DURATION_MS,
    easing = ENTER_ANIMATION_EASING,
    delayMillis = ENTER_ANIMATION_DELAY_MS,
  )
}

private fun exitTween(): FiniteAnimationSpec<IntOffset> {
  return tween(EXIT_ANIMATION_DURATION_MS, easing = EXIT_ANIMATION_EASING)
}

private fun AnimatedContentTransitionScope<*>.slideEnter(): EnterTransition {
  return slideIntoContainer(
    animationSpec = enterTween(),
    towards = AnimatedContentTransitionScope.SlideDirection.Left,
  )
}

private fun AnimatedContentTransitionScope<*>.slideExit(): ExitTransition {
  return slideOutOfContainer(
    animationSpec = exitTween(),
    towards = AnimatedContentTransitionScope.SlideDirection.Right,
  )
}

private fun AnimatedContentTransitionScope<*>.slideUpEnter(): EnterTransition {
  return slideIntoContainer(
    animationSpec = enterTween(),
    towards = AnimatedContentTransitionScope.SlideDirection.Up,
  )
}

private fun AnimatedContentTransitionScope<*>.slideDownExit(): ExitTransition {
  return slideOutOfContainer(
    animationSpec = exitTween(),
    towards = AnimatedContentTransitionScope.SlideDirection.Down,
  )
}

/** Navigation routes. */
@Composable
fun GalleryNavHost(
  navController: NavHostController,
  modifier: Modifier = Modifier,
  modelManagerViewModel: ModelManagerViewModel,
) {
  val context = LocalContext.current
  val lifecycleOwner = LocalLifecycleOwner.current
  var showModelManager by remember { mutableStateOf(false) }
  var pickedTask by remember { mutableStateOf<Task?>(null) }
  var enableHomeScreenAnimation by remember { mutableStateOf(true) }
  var enableModelListAnimation by remember { mutableStateOf(true) }
  var lastNavigatedModelName = remember { "" }
  val modelManagerUiState by modelManagerViewModel.uiState.collectAsState()

  val startDestination = if (UserProfileStore.exists(context)) ROUTE_HOMESCREEN else ROUTE_ONBOARDING

  // Track whether app is in foreground.
  DisposableEffect(lifecycleOwner) {
    val observer = LifecycleEventObserver { _, event ->
      when (event) {
        Lifecycle.Event.ON_START,
        Lifecycle.Event.ON_RESUME -> {
          modelManagerViewModel.setAppInForeground(foreground = true)
        }
        Lifecycle.Event.ON_STOP,
        Lifecycle.Event.ON_PAUSE -> {
          modelManagerViewModel.setAppInForeground(foreground = false)
        }
        else -> {
          /* Do nothing for other events */
        }
      }
    }

    lifecycleOwner.lifecycle.addObserver(observer)

    onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
  }

  NavHost(
    navController = navController,
    startDestination = startDestination,
    enterTransition = { EnterTransition.None },
    exitTransition = { ExitTransition.None },
  ) {
    // Onboarding screen.
    composable(route = ROUTE_ONBOARDING) {
      OnboardingScreen(
        onFinish = { name, cls, language ->
          UserProfileStore.save(context, UserProfile(name = name, cls = cls, language = language))
          navController.navigate(ROUTE_HOMESCREEN) {
            popUpTo(ROUTE_ONBOARDING) { inclusive = true }
          }
        }
      )
    }

    // Home screen.
    composable(route = ROUTE_HOMESCREEN) {
      val profile = UserProfileStore.load(context)
      if (profile != null) {
        TutAIHomeScreen(
          profile = profile,
          onAskQuestion = { navController.navigate(ROUTE_ASK) },
          onSubjectClick = { subject ->
            navController.navigate("$ROUTE_SUBJECT/${subject.id}")
          },
          onDailyPractice = { navController.navigate("$ROUTE_PRACTICE_Q/math") },
          onAvatarClick = { navController.navigate(ROUTE_SETTINGS) },
          onProgressClick = { navController.navigate(ROUTE_PROGRESS) },
        )
      }
    }

    // Subject screen.
    composable(
      route = "$ROUTE_SUBJECT/{subjectId}",
      arguments = listOf(navArgument("subjectId") { type = NavType.StringType }),
    ) { backStackEntry ->
      val subjectId = backStackEntry.arguments?.getString("subjectId") ?: "math"
      val profile = UserProfileStore.load(context)
      SubjectScreen(
        subjectId = subjectId,
        cls = profile?.cls ?: 4,
        onBack = { navController.popBackStack() },
        onChapterClick = { sid, chapter ->
          navController.navigate("$ROUTE_CHAPTER/$sid/${Uri.encode(chapter)}")
        },
        onStartLearning = { sid, ch, topic ->
          navController.navigate("$ROUTE_TOPIC/$sid/${Uri.encode(ch)}/${Uri.encode(topic)}")
        },
        onRevise = { sid ->
          navController.navigate("$ROUTE_REVSELECT/$sid")
        },
        onExam = { sid ->
          navController.navigate("$ROUTE_EXAM/$sid")
        },
      )
    }

    // Chapter screen.
    composable(
      route = "$ROUTE_CHAPTER/{subjectId}/{chapter}",
      arguments = listOf(
        navArgument("subjectId") { type = NavType.StringType },
        navArgument("chapter")   { type = NavType.StringType },
      ),
    ) { backStackEntry ->
      val subjectId = backStackEntry.arguments?.getString("subjectId") ?: "math"
      val chapter   = backStackEntry.arguments?.getString("chapter") ?: "Fractions"
      ChapterScreen(
        subjectId = subjectId,
        chapter = chapter,
        onBack = { navController.popBackStack() },
        onTopicClick = { sid, ch, topic ->
          navController.navigate("$ROUTE_TOPIC/$sid/${Uri.encode(ch)}/${Uri.encode(topic)}")
        },
        onPractice   = { sid, ch -> navController.navigate("$ROUTE_PRACTICE_Q/$sid") },
      )
    }

    // Topic screen.
    composable(
      route = "$ROUTE_TOPIC/{subjectId}/{chapter}/{topic}",
      arguments = listOf(
        navArgument("subjectId") { type = NavType.StringType },
        navArgument("chapter")   { type = NavType.StringType },
        navArgument("topic")     { type = NavType.StringType },
      ),
    ) { backStackEntry ->
      val subjectId = backStackEntry.arguments?.getString("subjectId") ?: "math"
      val chapter   = backStackEntry.arguments?.getString("chapter")   ?: "Fractions"
      val topic     = backStackEntry.arguments?.getString("topic")     ?: "Introduction"
      val profile   = UserProfileStore.load(context)
      TopicScreen(
        subjectId  = subjectId,
        chapter    = chapter,
        topic      = topic,
        cls        = profile?.cls ?: 4,
        onBack     = { navController.popBackStack() },
        onLearn    = { sid, ch, t ->
          navController.navigate("$ROUTE_SESSION/$sid/${Uri.encode(ch)}/${Uri.encode(t)}")
        },
        onSimplify = { q ->
          navController.navigate(
            "$ROUTE_ANSWER/${Uri.encode(q)}/${AnswerMode.SIMPLIFY.name}" +
            "?subject=${Uri.encode(subjectId)}&chapter=${Uri.encode(chapter)}&topic=${Uri.encode(topic)}"
          )
        },
        onKeyPoints = { sid, ch, t ->
          navController.navigate("$ROUTE_REVISION/$sid/${Uri.encode(ch)}/${Uri.encode(t)}")
        },
        onPractice  = { sid, ch, t ->
          navController.navigate("$ROUTE_TOPIC_Q/$sid/${Uri.encode(ch)}/${Uri.encode(t)}")
        },
      )
    }

    // Exam prep screen.
    composable(
      route = "$ROUTE_EXAM/{subjectId}",
      arguments = listOf(navArgument("subjectId") { type = NavType.StringType }),
    ) { backStackEntry ->
      val subjectId = backStackEntry.arguments?.getString("subjectId") ?: "math"
      val profile   = UserProfileStore.load(context)
      ExamScreen(
        subjectId            = subjectId,
        cls                  = profile?.cls ?: 4,
        onBack               = { navController.popBackStack() },
        onMockTest           = { sid ->
          navController.navigate("$ROUTE_MOCK_SETUP/$sid")
        },
        onPracticeQuestions  = { sid ->
          navController.navigate("$ROUTE_PRACTICE_Q/$sid")
        },
        onWeakChapter        = { sid, chapter ->
          navController.navigate(
            "$ROUTE_REVISION/$sid/${Uri.encode(chapter)}/${Uri.encode("")}"
          )
        },
      )
    }

    // Mock test setup.
    composable(
      route = "$ROUTE_MOCK_SETUP/{subjectId}",
      arguments = listOf(navArgument("subjectId") { type = NavType.StringType }),
    ) { backStackEntry ->
      val subjectId = backStackEntry.arguments?.getString("subjectId") ?: "math"
      MockSetupScreen(
        subjectId   = subjectId,
        onBack      = { navController.popBackStack() },
        onStartTest = { count, timed ->
          navController.navigate("$ROUTE_MOCK_TEST/$subjectId/$count/${if (timed) 1 else 0}")
        },
      )
    }

    // Mock test runner.
    composable(
      route = "$ROUTE_MOCK_TEST/{subjectId}/{count}/{timed}",
      arguments = listOf(
        navArgument("subjectId") { type = NavType.StringType },
        navArgument("count")     { type = NavType.IntType },
        navArgument("timed")     { type = NavType.IntType },
      ),
    ) { backStackEntry ->
      val subjectId = backStackEntry.arguments?.getString("subjectId") ?: "math"
      val count     = backStackEntry.arguments?.getInt("count") ?: 15
      val timed     = (backStackEntry.arguments?.getInt("timed") ?: 1) == 1
      MockTestScreen(
        subjectId     = subjectId,
        questionCount = count,
        timed         = timed,
        onBack        = { navController.popBackStack() },
        onSubmit      = { score, total, timeUsed, chapterScores ->
          navController.navigate(
            "$ROUTE_MOCK_REPORT/$subjectId/$score/$total/$timeUsed/${if (timed) 1 else 0}/${Uri.encode(chapterScores)}"
          ) { popUpTo("$ROUTE_MOCK_TEST/$subjectId/$count/${if (timed) 1 else 0}") { inclusive = true } }
        },
      )
    }

    // Mock test report.
    composable(
      route = "$ROUTE_MOCK_REPORT/{subjectId}/{score}/{total}/{timeUsed}/{timed}/{chapterScores}",
      arguments = listOf(
        navArgument("subjectId")     { type = NavType.StringType },
        navArgument("score")         { type = NavType.IntType },
        navArgument("total")         { type = NavType.IntType },
        navArgument("timeUsed")      { type = NavType.IntType },
        navArgument("timed")         { type = NavType.IntType },
        navArgument("chapterScores") { type = NavType.StringType },
      ),
    ) { backStackEntry ->
      val subjectId     = backStackEntry.arguments?.getString("subjectId") ?: "math"
      val score         = backStackEntry.arguments?.getInt("score") ?: 0
      val total         = backStackEntry.arguments?.getInt("total") ?: 1
      val timeUsed      = backStackEntry.arguments?.getInt("timeUsed") ?: 0
      val timed         = (backStackEntry.arguments?.getInt("timed") ?: 1) == 1
      val chapterScores = backStackEntry.arguments?.getString("chapterScores") ?: ""
      MockReportScreen(
        subjectId     = subjectId,
        score         = score,
        total         = total,
        timeUsedSecs  = timeUsed,
        timed         = timed,
        chapterScores = chapterScores,
        onBack        = { navController.popBackStack() },
        onTryAgain    = {
          navController.navigate("$ROUTE_MOCK_SETUP/$subjectId") {
            popUpTo("$ROUTE_MOCK_REPORT/$subjectId/$score/$total/$timeUsed/${if (timed) 1 else 0}/${Uri.encode(chapterScores)}") { inclusive = true }
          }
        },
        onReviseChapter = { chapter ->
          navController.navigate(
            "$ROUTE_REVISION/$subjectId/${Uri.encode(chapter)}/${Uri.encode("")}"
          )
        },
      )
    }

    // RevSelect screen — pick chapter + topics to revise.
    composable(
      route = "$ROUTE_REVSELECT/{subjectId}",
      arguments = listOf(navArgument("subjectId") { type = NavType.StringType }),
    ) { backStackEntry ->
      val subjectId = backStackEntry.arguments?.getString("subjectId") ?: "math"
      val profile   = UserProfileStore.load(context)
      RevSelectScreen(
        subjectId = subjectId,
        cls       = profile?.cls ?: 4,
        onBack    = { navController.popBackStack() },
        onRevise  = { sid, chapter, topics ->
          navController.navigate(
            "$ROUTE_FLASHCARDS/$sid/${Uri.encode(chapter)}/${Uri.encode(topics.joinToString(","))}"
          )
        },
      )
    }

    // Flashcard screen — flip cards, swipe gestures, active recall.
    composable(
      route = "$ROUTE_FLASHCARDS/{subjectId}/{chapter}/{topics}",
      arguments = listOf(
        navArgument("subjectId") { type = NavType.StringType },
        navArgument("chapter")   { type = NavType.StringType },
        navArgument("topics")    { type = NavType.StringType },
      ),
    ) { backStackEntry ->
      val subjectId = backStackEntry.arguments?.getString("subjectId") ?: "math"
      val chapter   = backStackEntry.arguments?.getString("chapter")   ?: ""
      val topics    = backStackEntry.arguments?.getString("topics")
          ?.split(",")?.filter { it.isNotBlank() }
          ?: topicsOf(chapter)
      FlashcardScreen(
        subjectId = subjectId,
        chapter   = chapter,
        topics    = topics,
        onBack    = { navController.popBackStack() },
      )
    }

    // Revision screen — key points + remember this.
    composable(
      route = "$ROUTE_REVISION/{subjectId}/{chapter}/{topics}",
      arguments = listOf(
        navArgument("subjectId") { type = NavType.StringType },
        navArgument("chapter")   { type = NavType.StringType },
        navArgument("topics")    { type = NavType.StringType },
      ),
    ) { backStackEntry ->
      val subjectId = backStackEntry.arguments?.getString("subjectId") ?: "math"
      val chapter   = backStackEntry.arguments?.getString("chapter")   ?: ""
      val topics    = backStackEntry.arguments?.getString("topics")
          ?.split(",")?.filter { it.isNotBlank() } ?: emptyList()
      RevisionScreen(
        subjectId     = subjectId,
        chapter       = chapter,
        topics        = topics,
        onBack        = { navController.popBackStack() },
        onTestYourself = { sid, ch ->
          navController.navigate("$ROUTE_PRACTICE_Q/$sid")
        },
      )
    }

    // Settings screen.
    composable(route = ROUTE_SETTINGS) {
      val profile = UserProfileStore.load(context)
      if (profile != null) {
        SettingsScreen(
          profile       = profile,
          onBack        = { navController.popBackStack() },
          onEditProfile = {
            navController.navigate(ROUTE_ONBOARDING) {
              popUpTo(ROUTE_HOMESCREEN) { inclusive = false }
            }
          },
        )
      }
    }

    // Progress screen.
    composable(route = ROUTE_PROGRESS) {
      ProgressScreen(
        onBack = { navController.popBackStack() },
        onReviseWeakSpot = { sid, chapter ->
          navController.navigate(
            "$ROUTE_REVISION/$sid/${Uri.encode(chapter)}/${Uri.encode("")}"
          )
        },
      )
    }

    // Practice Questions screen — topic-by-topic question runner (from Exam Prep).
    composable(
      route = "$ROUTE_PRACTICE_Q/{subjectId}",
      arguments = listOf(navArgument("subjectId") { type = NavType.StringType }),
    ) { backStackEntry ->
      val subjectId = backStackEntry.arguments?.getString("subjectId") ?: "math"
      val profile   = UserProfileStore.load(context)
      PracticeQuestionsScreen(
        subjectId   = subjectId,
        cls         = profile?.cls ?: 4,
        onBack      = { navController.popBackStack() },
        onTopicClick = { sid, ch, topic ->
          navController.navigate("$ROUTE_TOPIC_Q/$sid/${Uri.encode(ch)}/${Uri.encode(topic)}")
        },
      )
    }

    // Topic Q screen — MCQ-only runner from Practice Questions (no LEARN phase).
    composable(
      route = "$ROUTE_TOPIC_Q/{subjectId}/{chapter}/{topic}",
      arguments = listOf(
        navArgument("subjectId") { type = NavType.StringType },
        navArgument("chapter")   { type = NavType.StringType },
        navArgument("topic")     { type = NavType.StringType },
      ),
    ) { backStackEntry ->
      val subjectId = backStackEntry.arguments?.getString("subjectId") ?: "math"
      val chapter   = backStackEntry.arguments?.getString("chapter")   ?: ""
      val topic     = backStackEntry.arguments?.getString("topic")     ?: ""
      val allTopics = com.google.ai.edge.gallery.ui.tutai.topicsOf(chapter)
      val nextTopic = allTopics.getOrNull(allTopics.indexOf(topic) + 1)
      TopicQScreen(
        subjectId   = subjectId,
        chapter     = chapter,
        topic       = topic,
        onBack      = { navController.popBackStack() },
        onDone      = { com.google.ai.edge.gallery.ui.tutai.PracticeMastery.mark(subjectId, chapter, topic) },
        onNextTopic = if (nextTopic != null) {
          {
            com.google.ai.edge.gallery.ui.tutai.PracticeMastery.mark(subjectId, chapter, nextTopic)
            navController.navigate("$ROUTE_TOPIC_Q/$subjectId/${Uri.encode(chapter)}/${Uri.encode(nextTopic)}") {
              popUpTo("$ROUTE_TOPIC_Q/$subjectId/${Uri.encode(chapter)}/${Uri.encode(topic)}") { inclusive = true }
            }
          }
        } else null,
      )
    }

    // Ask screen (text + photo input).
    composable(route = ROUTE_ASK) {
      AskScreen(
        onBack = { navController.popBackStack() },
        onAsk  = { question ->
          navController.navigate("$ROUTE_ANSWER/${Uri.encode(question)}/${AnswerMode.ASK.name}")
        },
      )
    }

    // Study session screen — LEARN phase.
    composable(
      route = "$ROUTE_SESSION/{subjectId}/{chapter}/{topic}",
      arguments = listOf(
        navArgument("subjectId") { type = NavType.StringType },
        navArgument("chapter")   { type = NavType.StringType },
        navArgument("topic")     { type = NavType.StringType },
      ),
    ) { backStackEntry ->
      val subjectId = backStackEntry.arguments?.getString("subjectId") ?: "math"
      val chapter   = backStackEntry.arguments?.getString("chapter")   ?: "Fractions"
      val topic     = backStackEntry.arguments?.getString("topic")     ?: "Introduction"
      StudySessionScreen(
        subjectId       = subjectId,
        chapter         = chapter,
        topic           = topic,
        onBack          = { navController.popBackStack() },
        onCheckYourself = { sid, ch, t ->
          navController.navigate("$ROUTE_SESSION/$sid/${Uri.encode(ch)}/${Uri.encode(t)}")
        },
        onAskAboutThis  = { question ->
          navController.navigate(
            "$ROUTE_ANSWER/${Uri.encode(question)}/${AnswerMode.ASK.name}" +
            "?subject=${Uri.encode(subjectId)}&chapter=${Uri.encode(chapter)}&topic=${Uri.encode(topic)}"
          )
        },
      )
    }

    // Answer / session screen.
    composable(
      route = "$ROUTE_ANSWER/{question}/{mode}?subject={subject}&chapter={chapter}&topic={topic}",
      arguments = listOf(
        navArgument("question") { type = NavType.StringType },
        navArgument("mode")     { type = NavType.StringType },
        navArgument("subject")  { type = NavType.StringType; defaultValue = "" },
        navArgument("chapter")  { type = NavType.StringType; defaultValue = "" },
        navArgument("topic")    { type = NavType.StringType; defaultValue = "" },
      ),
    ) { backStackEntry ->
      val question = backStackEntry.arguments?.getString("question") ?: ""
      val modeName = backStackEntry.arguments?.getString("mode") ?: AnswerMode.ASK.name
      val mode     = runCatching { AnswerMode.valueOf(modeName) }.getOrDefault(AnswerMode.ASK)
      val subject  = backStackEntry.arguments?.getString("subject")  ?: ""
      val chapter  = backStackEntry.arguments?.getString("chapter")  ?: ""
      val topic    = backStackEntry.arguments?.getString("topic")    ?: ""
      val tutAiModel = modelManagerViewModel.getModelByName(TUTAI_MODEL_NAME)
      if (tutAiModel != null) {
        AnswerScreen(
          initialQuestion = question,
          resolvedModel   = tutAiModel,
          initialMode     = mode,
          subject         = subject,
          chapter         = chapter,
          topic           = topic,
          onBack          = { navController.popBackStack() },
        )
      }
    }

    // Model list.
    composable(
      route = ROUTE_MODEL_LIST,
      enterTransition = {
        if (initialState.destination.route == ROUTE_HOMESCREEN) {
          slideEnter()
        } else {
          EnterTransition.None
        }
      },
      exitTransition = {
        if (targetState.destination.route == ROUTE_HOMESCREEN) {
          slideExit()
        } else {
          ExitTransition.None
        }
      },
    ) {
      pickedTask?.let {
        ModelManager(
          viewModel = modelManagerViewModel,
          task = it,
          enableAnimation = enableModelListAnimation,
          onModelClicked = { model ->
            navController.navigate("$ROUTE_MODEL/${it.id}/${model.name}")
          },
          onBenchmarkClicked = { model ->
            firebaseAnalytics?.logEvent(
              GalleryEvent.CAPABILITY_SELECT.id,
              Bundle().apply { putString("capability_name", "benchmark_${model.name}") },
            )
            navController.navigate("$ROUTE_BENCHMARK/${model.name}")
          },
          navigateUp = {
            enableHomeScreenAnimation = false
            navController.navigateUp()
          },
        )
      }
    }

    // Model page.
    composable(
      route = "$ROUTE_MODEL/{taskId}/{modelName}?query={query}",
      arguments =
        listOf(
          navArgument("taskId") { type = NavType.StringType },
          navArgument("modelName") { type = NavType.StringType },
          navArgument("query") {
            type = NavType.StringType
            nullable = true
            defaultValue = null
          },
        ),
      enterTransition = { slideEnter() },
      exitTransition = { slideExit() },
    ) { backStackEntry ->
      val modelName = backStackEntry.arguments?.getString("modelName") ?: ""
      val taskId = backStackEntry.arguments?.getString("taskId") ?: ""
      val queryParam = backStackEntry.arguments?.getString("query")
      val scope = rememberCoroutineScope()
      val context = LocalContext.current

      modelManagerViewModel.getModelByName(name = modelName)?.let { initialModel ->
        if (lastNavigatedModelName != modelName) {
          modelManagerViewModel.selectModel(initialModel)
          lastNavigatedModelName = modelName
        }

        val customTask = modelManagerViewModel.getCustomTaskByTaskId(id = taskId)
        if (customTask != null) {
          if (isLegacyTasks(customTask.task.id)) {
            customTask.MainScreen(
              data =
                CustomTaskDataForBuiltinTask(
                  modelManagerViewModel = modelManagerViewModel,
                  onNavUp = {
                    enableModelListAnimation = false
                    lastNavigatedModelName = ""
                    navController.navigateUp()
                  },
                  initialQuery = queryParam,
                )
            )
          } else {
            var disableAppBarControls by remember { mutableStateOf(false) }
            var hideTopBar by remember { mutableStateOf(false) }
            var customNavigateUpCallback by remember { mutableStateOf<(() -> Unit)?>(null) }
            CustomTaskScreen(
              task = customTask.task,
              modelManagerViewModel = modelManagerViewModel,
              onNavigateUp = {
                if (customNavigateUpCallback != null) {
                  customNavigateUpCallback?.invoke()
                } else {
                  enableModelListAnimation = false
                  lastNavigatedModelName = ""
                  navController.navigateUp()

                  // clean up all models.
                  for (curModel in customTask.task.models) {
                    val instanceToCleanUp = curModel.instance
                    scope.launch(Dispatchers.Default) {
                      modelManagerViewModel.cleanupModel(
                        context = context,
                        task = customTask.task,
                        model = curModel,
                        instanceToCleanUp = instanceToCleanUp,
                      )
                    }
                  }
                }
              },
              disableAppBarControls = disableAppBarControls,
              hideTopBar = hideTopBar,
              useThemeColor = customTask.task.useThemeColor,
            ) { bottomPadding ->
              customTask.MainScreen(
                data =
                  CustomTaskData(
                    modelManagerViewModel = modelManagerViewModel,
                    bottomPadding = bottomPadding,
                    setAppBarControlsDisabled = { disableAppBarControls = it },
                    setTopBarVisible = { hideTopBar = !it },
                    setCustomNavigateUpCallback = { customNavigateUpCallback = it },
                  )
              )
            }
          }
        }
      }
    }

    // Global model manager page.
    composable(
      route = ROUTE_MODEL_MANAGER,
      enterTransition = {
        if (
          initialState.destination.route?.startsWith(ROUTE_BENCHMARK) == true ||
            initialState.destination.route?.startsWith(ROUTE_MODEL) == true
        ) {
          null
        } else {
          slideUpEnter()
        }
      },
      exitTransition = {
        if (
          targetState.destination.route?.startsWith(ROUTE_BENCHMARK) == true ||
            targetState.destination.route?.startsWith(ROUTE_MODEL) == true
        ) {
          null
        } else {
          slideDownExit()
        }
      },
    ) { backStackEntry ->
      GlobalModelManager(
        viewModel = modelManagerViewModel,
        navigateUp = {
          enableHomeScreenAnimation = false
          navController.navigateUp()
        },
        onModelSelected = { task, model ->
          navController.navigate("$ROUTE_MODEL/${task.id}/${model.name}")
        },
        onBenchmarkClicked = { model ->
          firebaseAnalytics?.logEvent(
            GalleryEvent.CAPABILITY_SELECT.id,
            Bundle().apply { putString("capability_name", "benchmark_${model.name}") },
          )
          navController.navigate("$ROUTE_BENCHMARK/${model.name}")
        },
      )
    }

    // Notifications page.
    composable(
      route = ROUTE_NOTIFICATIONS,
      enterTransition = { slideUpEnter() },
      exitTransition = { slideDownExit() },
    ) {
      NotificationsScreen(navigateUp = { navController.navigateUp() })
    }

    // Benchmark creation page.
    composable(
      route = "$ROUTE_BENCHMARK/{modelName}",
      arguments = listOf(navArgument("modelName") { type = NavType.StringType }),
      enterTransition = { slideEnter() },
      exitTransition = { slideExit() },
    ) { backStackEntry ->
      val modelName = backStackEntry.arguments?.getString("modelName") ?: ""

      modelManagerViewModel.getModelByName(name = modelName)?.let { model ->
        BenchmarkScreen(
          initialModel = model,
          modelManagerViewModel = modelManagerViewModel,
          onBackClicked = {
            enableModelListAnimation = false
            navController.navigateUp()
          },
        )
      }
    }
  }

  // Handle incoming intents for deep links
  val intent = androidx.activity.compose.LocalActivity.current?.intent
  val data = intent?.data
  // Wait until the model manager has been initialized and the tasks are available.
  if (data != null && modelManagerUiState.tasks.isNotEmpty()) {
    intent.data = null
    val uriStr = data.toString()
    Log.d(TAG, "navigation link clicked: $data")
    // 1. Precise model deep links: com.google.ai.edge.gallery://model/<taskId>/<modelName>
    if (uriStr.startsWith("com.google.ai.edge.gallery://model/")) {
      if (data.pathSegments.size >= 2) {
        val taskId = data.pathSegments.get(data.pathSegments.size - 2)
        val modelName = data.pathSegments.last()
        val queryStr = data.getQueryParameter("query")
        modelManagerViewModel.getModelByName(name = modelName)?.let { model ->
          val route =
            if (!queryStr.isNullOrEmpty()) {
              "$ROUTE_MODEL/${taskId}/${model.name}?query=${Uri.encode(queryStr)}"
            } else {
              "$ROUTE_MODEL/${taskId}/${model.name}"
            }
          navController.navigate(route)
        }
      } else {
        Log.e(TAG, "Malformed deep link URI received: $data")
      }
    } else if (uriStr == "com.google.ai.edge.gallery://global_model_manager") {
      navController.navigate(ROUTE_MODEL_MANAGER)
    } else {
      // 2. Dynamic task-level deep links: com.google.ai.edge.gallery://<taskId>
      val host = data.host
      if (host != null) {
        val queryStr = data.getQueryParameter("query")
        val task = modelManagerUiState.tasks.find { it.id == host }
        if (task != null) {
          // Pick the first successfully downloaded model or the default active model for this task
          val defaultModel =
            task.models.firstOrNull { model ->
              modelManagerUiState.modelDownloadStatus[model.name]?.status ==
                ModelDownloadStatusType.SUCCEEDED
            } ?: task.models.firstOrNull()

          if (defaultModel != null) {
            val route =
              if (!queryStr.isNullOrEmpty()) {
                "$ROUTE_MODEL/${task.id}/${defaultModel.name}?query=${Uri.encode(queryStr)}"
              } else {
                "$ROUTE_MODEL/${task.id}/${defaultModel.name}"
              }
            navController.navigate(route)
          } else {
            Log.e(TAG, "No available model found for task: $host")
          }
        }
      }
    }
  }
}

@Composable
private fun CustomTaskScreen(
  task: Task,
  modelManagerViewModel: ModelManagerViewModel,
  disableAppBarControls: Boolean,
  hideTopBar: Boolean,
  useThemeColor: Boolean,
  onNavigateUp: () -> Unit,
  content: @Composable (bottomPadding: Dp) -> Unit,
) {
  val modelManagerUiState by modelManagerViewModel.uiState.collectAsState()
  val selectedModel = modelManagerUiState.selectedModel
  val scope = rememberCoroutineScope()
  val context = LocalContext.current
  var navigatingUp by remember { mutableStateOf(false) }
  var showErrorDialog by remember { mutableStateOf(false) }
  var appBarHeight by remember { mutableIntStateOf(0) }

  val handleNavigateUp = {
    navigatingUp = true
    onNavigateUp()
  }

  // Handle system's edge swipe.
  BackHandler { handleNavigateUp() }

  // Initialize model when model/download state changes.
  val curDownloadStatus = modelManagerUiState.modelDownloadStatus[selectedModel.name]
  LaunchedEffect(curDownloadStatus, selectedModel.name) {
    if (!navigatingUp) {
      if (curDownloadStatus?.status == ModelDownloadStatusType.SUCCEEDED) {
        Log.d(
          TAG,
          "Initializing model '${selectedModel.name}' from CustomTaskScreen launched effect",
        )
        modelManagerViewModel.initializeModel(context, task = task, model = selectedModel)
      }
    }
  }

  val modelInitializationStatus = modelManagerUiState.modelInitializationStatus[selectedModel.name]
  LaunchedEffect(modelInitializationStatus) {
    showErrorDialog = modelInitializationStatus?.status == ModelInitializationStatusType.ERROR
  }

  Scaffold(
    topBar = {
      AnimatedVisibility(
        !hideTopBar,
        enter = slideInVertically { -it },
        exit = slideOutVertically { -it },
      ) {
        ModelPageAppBar(
          task = task,
          model = selectedModel,
          modelManagerViewModel = modelManagerViewModel,
          inProgress = disableAppBarControls,
          modelPreparing = disableAppBarControls,
          shouldShowHistoryButton = false,
          useThemeColor = useThemeColor,
          modifier =
            Modifier.onGloballyPositioned { coordinates -> appBarHeight = coordinates.size.height },
          hideModelSelector = task.models.size <= 1,
          onConfigChanged = { _, _ -> },
          onBackClicked = { handleNavigateUp() },
          onModelSelected = { prevModel, newSelectedModel ->
            val instanceToCleanUp = prevModel.instance
            scope.launch(Dispatchers.Default) {
              // Clean up prev model.
              if (prevModel.name != newSelectedModel.name) {
                modelManagerViewModel.cleanupModel(
                  context = context,
                  task = task,
                  model = prevModel,
                  instanceToCleanUp = instanceToCleanUp,
                )
              }

              // Update selected model.
              Log.d(TAG, "from model picker. new: ${newSelectedModel.name}")
              modelManagerViewModel.selectModel(model = newSelectedModel)
            }
          },
        )
      }
    }
  ) { innerPadding ->
    // Calculate the target height in Dp for the content's top padding.
    val targetPaddingDp =
      if (!hideTopBar && appBarHeight > 0) {
        // Convert measured pixel height to Dp
        with(LocalDensity.current) { appBarHeight.toDp() }
      } else {
        WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
      }

    // Animate the actual top padding value.
    val animatedTopPadding by
      animateDpAsState(
        targetValue = targetPaddingDp,
        animationSpec = tween(durationMillis = 220, easing = FastOutSlowInEasing),
        label = "TopPaddingAnimation",
      )

    Box(
      modifier =
        Modifier.padding(
          top = if (!hideTopBar) innerPadding.calculateTopPadding() else animatedTopPadding,
          start = innerPadding.calculateStartPadding(LocalLayoutDirection.current),
          end = innerPadding.calculateStartPadding(LocalLayoutDirection.current),
        )
    ) {
      val curModelDownloadStatus = modelManagerUiState.modelDownloadStatus[selectedModel.name]
      AnimatedContent(
        targetState = curModelDownloadStatus?.status == ModelDownloadStatusType.SUCCEEDED
      ) { targetState ->
        when (targetState) {
          // Main UI when model is downloaded.
          true -> content(innerPadding.calculateBottomPadding())
          // Model download
          false ->
            ModelDownloadStatusInfoPanel(
              model = selectedModel,
              task = task,
              modelManagerViewModel = modelManagerViewModel,
            )
        }
      }
    }
  }

  if (showErrorDialog) {
    ErrorDialog(
      error = modelInitializationStatus?.error ?: "",
      onDismiss = {
        showErrorDialog = false
        onNavigateUp()
      },
    )
  }
}
