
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
import cl.mpazpro.viewmodel.UserRole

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

        // Pantalla principal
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

        // Acceso y registro
        composable(Routes.LOGIN) {
            AccessScreen(
                vm = accessVm,
                onBack = {
                    nav.popBackStack()
                },
                onContinue = {

                    accessVm.registerUser(
                        onSuccess = {

                            // Identificar el rol seleccionado
                            val destination = when (accessVm.state.value.role) {

                                UserRole.STUDENT -> Routes.RESULTS

                                UserRole.TEACHER -> "teacher_dashboard"

                                UserRole.UTP -> "utp_dashboard"
                            }

                            // Navegar según el rol
                            nav.navigate(destination) {
                                popUpTo(Routes.LOGIN) {
                                    inclusive = true
                                }
                            }
                        }
                    )
                }
            )
        }

        // Panel Docente
        composable("teacher_dashboard") {
            TeacherDashboardScreen(
                onBack = {
                    nav.navigate(Routes.HOME) {
                        popUpTo("teacher_dashboard") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        // Panel UTP
        composable("utp_dashboard") {
            UtpDashboardScreen(
                onBack = {
                    nav.navigate(Routes.HOME) {
                        popUpTo("utp_dashboard") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        // Asignaturas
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

        // Actividades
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

        // Resultados del estudiante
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
