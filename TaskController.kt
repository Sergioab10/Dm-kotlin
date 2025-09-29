import java.time.LocalDate

class TaskController {
    private val tasks = mutableListOf<Task>()
    private var nextId = 1

    fun addTask(title: String, description: String, dueDate: LocalDate, category: Category) {
        val task = Task(nextId++, title, description, dueDate, category)
        tasks.add(task)
        println("Tarea agregada con ID ${task.id}")
    }

    fun markTaskDone(id: Int): Boolean {
        val task = tasks.find { it.id == id }
        return if (task != null) {
            task.isDone = true
            println("Tarea ${id} marcada como completada")
            true
        } else {
            println("No se encontró tarea con ID $id")
            false
        }
    }

    fun getAllTasks(): List<Task> = tasks

    fun filterTasks(completed: Boolean): List<Task> {
        return tasks.filter { it.isDone == completed }
    }
}
