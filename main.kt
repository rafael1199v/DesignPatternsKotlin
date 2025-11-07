abstract class ObjectiveComponent(
    val id: Int,
    val title: String,
    val description: String
) {
    abstract fun complete()
    abstract fun uncomplete()
    abstract fun getComplexity(): Int
}


class Task(
	id: Int,
    title: String,
    description: String
): ObjectiveComponent(
    id,
    title, 
    description
) {

    override fun complete() {
        println("Task $id completed")
    }
    
    override fun uncomplete() {
        println("Task $id uncompleted")
    }
    
    override fun getComplexity(): Int {
     	return 1
    }
}


class UserStory(
	id: Int,
    title: String,
    description: String
): ObjectiveComponent(
    id,
    title, 
    description
) {

    val objectives: MutableList<ObjectiveComponent> = mutableListOf()
    
    fun addObjective(newObjective: ObjectiveComponent) {
        objectives.add(newObjective)
    }
    
    override fun complete() {
        println("User story $id completed")
        println("The next objectives are also completed:")
        
        for(objective in objectives) {
            objective.complete()
        }
    }
    
    override fun uncomplete() {
        println("User story $id uncompleted")
        println("The next objectives are also uncompleted:")
        
        for(objective in objectives) {
            objective.uncomplete()
        }
    }
    
    override fun getComplexity(): Int {
     	var complexity: Int = 1
        
        for(objective in objectives) {
            complexity += objective.getComplexity()
        }
        
        return complexity
    }
}

class Epic(
	id: Int,
    title: String,
    description: String
): ObjectiveComponent(
	id,
    title,
    description
) {
    
    val objectives: MutableList<ObjectiveComponent> = mutableListOf()
    
    
    fun addObjective(newObjective: ObjectiveComponent) {
        objectives.add(newObjective)
    }
    
    override fun complete() {
        println("Epic $id is completed")
        println("The next objectives are also completed:")
        
        for(objective in objectives) {
            objective.complete()
        }
    }
    
    override fun uncomplete() {
        println("Epic $id is uncompleted")
        println("The next objectives are also uncompleted:")
        
        for(objective in objectives) {
            objective.uncomplete()
        }
    }
    
    override fun getComplexity(): Int {
        var complexity: Int = 1
        
        for(objective in objectives) {
            complexity += objective.getComplexity()
        }
        
        return complexity
    }
}

fun main() {
    
    val loginEpic = Epic(id = 1, "Login Epic", "This is the login epic")
   
    val HUAuth = UserStory(id = 1, "Authetication task", "This is the auth task")
    val HUForm = UserStory(id = 2, "Login Form", "Create a beautiful login form")
    val HURecoveryPassword = UserStory(id = 3, "Password Recovery", "Create a password recovery functionality")
    
    val createInputDesignTask = Task(id = 1, "Design input field", "Input field concept designed in Figma")
    val changeBackgroundColor = Task(id = 2, "Change background color", "Change login background color to red")
    val supabaseConfigurationTask = Task(id = 3, "Finish supabase configuration", "Configure supabase to implement the login HU")
    
    loginEpic.addObjective(HUAuth)
    loginEpic.addObjective(HUForm)
    loginEpic.addObjective(HURecoveryPassword)
    
    HUForm.addObjective(createInputDesignTask)
    HUForm.addObjective(changeBackgroundColor)
    HURecoveryPassword.addObjective(supabaseConfigurationTask)
    
    loginEpic.complete()
    loginEpic.uncomplete()
    
    println("Complexity: ${loginEpic.getComplexity()}")
}