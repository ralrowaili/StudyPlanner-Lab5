package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

data class PlannerUiState(
    val greeting: String = "Hello, Student!",
    val totalTasks: Int = 7,
    val completedTasks: Int = 0,
    val tasks: List<String> = emptyList()
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onMarkTaskDone: () -> Unit,
    onTaskClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Study Planner",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = uiState.greeting,
            style = MaterialTheme.typography.titleLarge
        )

        Text("Today's Progress")

        Text(
            "${uiState.completedTasks} of ${uiState.totalTasks} done"
        )

        LinearProgressIndicator(
            progress = {
                if (uiState.totalTasks > 0) {
                    uiState.completedTasks.toFloat() / uiState.totalTasks
                } else {
                    0f
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = onMarkTaskDone,
            enabled = uiState.completedTasks < uiState.totalTasks
        ) {
            Text("Mark Task as Done")
        }

        Text(
            text = "My Study Tasks",
            style = MaterialTheme.typography.titleLarge
        )

        uiState.tasks.forEach { task ->
            Button(
                onClick = { onTaskClick(task) }
            ) {
                Text(task)
            }
        }
    }
}

@Preview(showBackground = true, name = "Nothing Done")
@Composable
private fun NothingDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                completedTasks = 0,
                tasks = listOf(
                    "Study for Mobile Development",
                    "Complete Lab 5 Report",
                    "Review Kotlin Navigation"
                )
            ),
            onMarkTaskDone = {},
            onTaskClick = {}
        )
    }
}

@Preview(showBackground = true, name = "All Done")
@Composable
private fun AllDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                completedTasks = 7,
                tasks = listOf(
                    "Study for Mobile Development",
                    "Complete Lab 5 Report",
                    "Review Kotlin Navigation"
                )
            ),
            onMarkTaskDone = {},
            onTaskClick = {}
        )
    }
}

@Composable
fun PlannerHomeRoute(
    onTaskClick: (String) -> Unit
) {
    var uiState by remember {
        mutableStateOf(
            PlannerUiState(
                tasks = listOf(
                    "Study for Mobile Development",
                    "Complete Lab 5 Report",
                    "Review Kotlin Navigation"
                )
            )
        )
    }

    PlannerHomeScreen(
        uiState = uiState,
        onMarkTaskDone = {
            if (uiState.completedTasks < uiState.totalTasks) {
                uiState = uiState.copy(
                    completedTasks = uiState.completedTasks + 1
                )
            }
        },
        onTaskClick = onTaskClick
    )
}
