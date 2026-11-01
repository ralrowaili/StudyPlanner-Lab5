
package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

data class PlannerUiState(
    val greeting: String = "Hello, Student!",
    val tasks: List<StudyTask> = emptyList()
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val total = uiState.tasks.size
    val completed = uiState.tasks.count { it.isDone }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            "Study Planner",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            uiState.greeting,
            style = MaterialTheme.typography.titleLarge
        )

        Text("Today's Progress")
        Text("$completed of $total done")

        LinearProgressIndicator(
            progress = {
                if (total > 0) completed.toFloat() / total else 0f
            },
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            "My Study Tasks",
            style = MaterialTheme.typography.titleLarge
        )

        LazyColumn {
            items(uiState.tasks, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onTaskClick = onTaskClick,
                    onDoneChange = onDoneChange
                )
            }
        }
    }
}

private val sampleTasks = listOf(
    StudyTask(1, "Study for Mobile Development", "CSC402"),
    StudyTask(2, "Complete Lab 5 Report", "CSC402"),
    StudyTask(3, "Review Kotlin Navigation", "CSC402"),
    StudyTask(4, "Study Image Processing", "Image Processing"),
    StudyTask(5, "Prepare HCI Assignment", "HCI")
)

@Composable
fun PlannerHomeRoute(
    onTaskClick: (Int) -> Unit
) {
    var uiState by remember {
        mutableStateOf(PlannerUiState(tasks = sampleTasks))
    }

    PlannerHomeScreen(
        uiState = uiState,
        onTaskClick = onTaskClick,
        onDoneChange = { id, checked ->
            uiState = uiState.copy(
                tasks = uiState.tasks.map { task ->
                    if (task.id == id) {
                        task.copy(isDone = checked)
                    } else {
                        task
                    }
                }
            )
        }
    )
}

@Preview(showBackground = true)
@Composable
private fun PlannerHomePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(tasks = sampleTasks),
            onTaskClick = {},
            onDoneChange = { _, _ -> }
        )
    }
}
