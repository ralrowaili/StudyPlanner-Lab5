
package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TaskItem(
    task: StudyTask,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onTaskClick(task.id) }
            .padding(8.dp)
    ) {
        Checkbox(
            checked = task.isDone,
            onCheckedChange = { checked ->
                onDoneChange(task.id, checked)
            }
        )

        Column(
            modifier = Modifier.padding(start = 8.dp)
        ) {
            Text(text = task.title)
            Text(text = task.course)
        }
    }
}
@androidx.compose.ui.tooling.preview.Preview(
    showBackground = true,
    name = "Task Not Done"
)
@Composable
private fun TaskNotDonePreview() {
    TaskItem(
        task = StudyTask(1, "Study for Mobile Development", "CSC402"),
        onTaskClick = {},
        onDoneChange = { _, _ -> }
    )
}

@androidx.compose.ui.tooling.preview.Preview(
    showBackground = true,
    name = "Task Done"
)
@Composable
private fun TaskDonePreview() {
    TaskItem(
        task = StudyTask(
            2,
            "Complete Lab 5 Report",
            "CSC402",
            isDone = true
        ),
        onTaskClick = {},
        onDoneChange = { _, _ -> }
    )
}

