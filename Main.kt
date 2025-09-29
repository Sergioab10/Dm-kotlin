import java.time.LocalDate
import java.time.format.DateTimeParseException

fun main() {
    val controller = TaskController()

    while (true) {
        println("\n===== GESTOR DE TAREAS =====")
        println("1. Agregar tarea")
        println("2. Listar tareas")
        println("3. Marcar tarea como completada")
        println("4. Filtrar tareas")
        println("5. Salir")
        print("Elige una opción: ")

        when (readLine()?.trim()) {
            "1" -> {
                print("Título: ")
                val title = readLine()?.trim().orEmpty()
                if (title.isEmpty()) {
                    println("El título no puede estar vacío")
                    continue
                }

                print("Descripción: ")
                val description = readLine().orEmpty()

                print("Fecha límite (YYYY-MM-DD): ")
                val dueDateInput = readLine().orEmpty()
                val dueDate = try {
                    LocalDate.parse(dueDateInput)
                } catch (e: DateTimeParseException) {
                    println("❌ Fecha inválida")
                    continue
                }

                println("Categoría: ${Category.values().joinToString()}")
                print("Elige categoría: ")
                val categoryInput = readLine()?.uppercase()
                val category = try {
                    Category.valueOf(categoryInput ?: "")
                } catch (e: IllegalArgumentException) {
                    println("Categoría inválida, se usará OTHER")
                    Category.OTHER
                }

                controller.addTask(title, description, dueDate, category)
            }

            "2" -> {
                val tasks = controller.getAllTasks()
                if (tasks.isEmpty()) println("No hay tareas registradas")
                else tasks.forEach { task ->
                    val status = if (task.isDone) "Hecha" else "Pendiente"
                    println("ID: ${task.id} | ${task.title} | ${task.dueDate.formatToMonthDay()} | ${task.category} | $status")
                }
            }

            "3" -> {
                print("Introduce el ID de la tarea a marcar: ")
                val id = readLine()?.toIntOrNull()
                if (id != null) controller.markTaskDone(id)
                else println("ID inválido")
            }

            "4" -> {
                print("¿Mostrar completadas? (s/n): ")
                val input = readLine()?.lowercase()
                val completed = when (input) {
                    "s" -> true
                    "n" -> false
                    else -> {
                        println("Opción inválida")
                        continue
                    }
                }
                val filtered = controller.filterTasks(completed)
                if (filtered.isEmpty()) println("No hay tareas para mostrar")
                else filtered.forEach { task ->
                    val status = if (task.isDone) "Hecha" else "Pendiente"
                    println("ID: ${task.id} | ${task.title} | ${task.dueDate.formatToMonthDay()} | ${task.category} | $status")
                }
            }

            "5" -> {
                println("Saliendo del programa...")
                break
            }

            else -> println("Opción inválida, intenta de nuevo")
        }
    }
}
