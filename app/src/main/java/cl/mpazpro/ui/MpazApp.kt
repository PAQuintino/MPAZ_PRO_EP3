
package cl.mpazpro.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import cl.mpazpro.data.local.MpazDatabase
import cl.mpazpro.data.repository.ResultRepository
import cl.mpazpro.model.DemoContent
import cl.mpazpro.ui.navigation.Routes
import cl.mpazpro.ui.screens.AccessScreen
import cl.mpazpro.ui.screens.HomeScreen
import cl.mpazpro.ui.screens.LessonScreen
import cl.mpazpro.ui.screens.ResultsScreen
import cl.mpazpro.ui.screens.SubjectScreen
import cl.mpazpro.viewmodel.AccessViewModel
import cl.mpazpro.viewmodel.LearningViewModel
import cl.mpazpro.viewmodel.LearningViewModelFactory

@Composable
fun MpazApp() {

    val nav = rememberNavController()
    val context = LocalContext.current

    val repository = remember {
        ResultRepository(
            MpazDatabase.getInstance(context).resultDao()
        )
    }

    val accessVm: AccessViewModel = viewModel()

    val learningVm: LearningViewModel = viewModel(
        factory = LearningViewModelFactory(repository)
    )

    NavHost(
        navController = nav,
        startDestination = Routes.HOME
    ) {

        composable(Routes.HOME) {
            HomeScreen(
                onSubject = { subject ->
                    nav.navigate("subject/${subject.id}")
                },
                onAccess = {
                    nav.navigate(Routes.LOGIN)
                }
            )
        }

        composable(Routes.LOGIN) {
            AccessScreen(
                vm = accessVm,
                onBack = {
                    nav.popBackStack()
                },
                onContinue = {
                    accessVm.registerUser(
                        onSuccess = {
                            nav.navigate(Routes.RESULTS) {
                                popUpTo(Routes.LOGIN) {
                                    inclusive = true
                                }
                            }
                        }
                    )
                }
            )
        }

        composable(
            Routes.SUBJECT,
            arguments = listOf(
                navArgument("subjectId") {
                    type = NavType.StringType
                }
            )
        ) { entry ->

            val id = entry.arguments?.getString("subjectId")

            val subject = DemoContent.subjects.firstOrNull {
                it.id == id
            }

            if (subject != null) {
                SubjectScreen(
                    subject = subject,
                    onBack = {
                        nav.popBackStack()
                    },
                    onLesson = { lesson ->
                        nav.navigate("lesson/${subject.id}/${lesson.id}")
                    }
                )
            }
        }

        composable(
            Routes.LESSON,
            arguments = listOf(
                navArgument("subjectId") {
                    type = NavType.StringType
                },
                navArgument("lessonId") {
                    type = NavType.StringType
                }
            )
        ) { entry ->

            val subject = DemoContent.subjects.firstOrNull {
                it.id == entry.arguments?.getString("subjectId")
            }

            val lesson = subject?.lessons?.firstOrNull {
                it.id == entry.arguments?.getString("lessonId")
            }

            if (subject != null && lesson != null) {
                LessonScreen(
                    subject = subject,
                    lesson = lesson,
                    vm = learningVm,
                    onBack = {
                        nav.popBackStack()
                    }
                )
            }
        }

        composable(Routes.RESULTS) {
            ResultsScreen(
                repository = repository,
                onBack = {
                    nav.popBackStack()
                }
            )
        }
    }
}
