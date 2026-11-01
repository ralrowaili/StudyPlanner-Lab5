
package sa.edu.iau.cshj.studyplanner.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import sa.edu.iau.cshj.studyplanner.ui.PlannerHomeRoute
import sa.edu.iau.cshj.studyplanner.ui.TaskDetailRoute

@Composable
fun StudyPlannerApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = PlannerHome
    ) {
        composable<PlannerHome> {
            PlannerHomeRoute(
                onTaskClick = { id ->
                    navController.navigate(TaskDetail(id))
                }
            )
        }

        composable<TaskDetail> { backStackEntry ->
            val task = backStackEntry.toRoute<TaskDetail>()

            val taskTitle = when (task.id) {
                1 -> "Study for Mobile Development"
                2 -> "Complete Lab 5 Report"
                3 -> "Review Kotlin Navigation"
                4 -> "Study Image Processing"
                5 -> "Prepare HCI Assignment"
                else -> "Unknown Task"
            }

            TaskDetailRoute(
                title = taskTitle,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
