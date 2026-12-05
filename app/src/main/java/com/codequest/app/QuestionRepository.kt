package com.codequest.app

import kotlin.random.Random

object QuestionRepository {

    val questions = listOf(
        Question(1, "Fundamentals", "Which Kotlin keyword declares a read-only variable?", listOf("var", "val", "fun", "class"), 1, "val prevents reassignment."),
        Question(2, "Fundamentals", "Which data type stores true or false?", listOf("Int", "String", "Double", "Boolean"), 3, "Boolean represents logical values."),
        Question(3, "Fundamentals", "Which loop is commonly used to iterate over a collection?", listOf("for", "if", "when", "return"), 0, "A for loop iterates over elements."),
        Question(4, "Fundamentals", "Which operator checks equality in Kotlin?", listOf("=", "+", "==", "!="), 2, "The equality operator compares values."),
        Question(5, "Fundamentals", "What does a function help achieve?", listOf("Delete files", "Reuse logic", "Increase screen size", "Install software"), 1, "Functions group reusable instructions."),
        Question(6, "Fundamentals", "Which data type stores text?", listOf("Boolean", "Int", "Float", "String"), 3, "String represents textual data."),
        Question(7, "Fundamentals", "What is debugging?", listOf("Finding and fixing errors", "Designing icons", "Deleting programs", "Installing hardware"), 0, "Debugging identifies and resolves software defects."),
        Question(8, "Fundamentals", "Which statement makes a conditional decision?", listOf("import", "package", "if", "class"), 2, "An if statement executes code conditionally."),
        Question(9, "Fundamentals", "What does null represent?", listOf("Zero", "Absence of a value", "False", "An empty list"), 1, "Null represents an absent value."),
        Question(10, "Fundamentals", "Which operator returns the remainder?", listOf("+", "/", "*", "%"), 3, "The remainder operator is %."),

        Question(11, "OOP", "What is an object?", listOf("An instance of a class", "A loop", "A compiler", "A comment"), 0, "An object is an instance of a class."),
        Question(12, "OOP", "What is encapsulation?", listOf("Sorting data", "Repeating code", "Controlling access to internal state", "Deleting classes"), 2, "Encapsulation protects internal implementation details."),
        Question(13, "OOP", "What allows a subclass to acquire parent behaviour?", listOf("Iteration", "Inheritance", "Compilation", "Recursion"), 1, "Inheritance allows reuse and specialization."),
        Question(14, "OOP", "What is polymorphism?", listOf("Deleting objects", "Storing text", "Creating loops", "Different implementations through a common type"), 3, "Polymorphism allows different behaviours through a shared type."),
        Question(15, "OOP", "What is a constructor used for?", listOf("Initializing objects", "Sorting arrays", "Closing applications", "Creating comments"), 0, "Constructors initialize class instances."),
        Question(16, "OOP", "Which modifier restricts access to a class member?", listOf("public", "open", "private", "override"), 2, "Private members are not publicly accessible."),
        Question(17, "OOP", "What is abstraction?", listOf("Duplicating code", "Focusing on essential behaviour", "Deleting variables", "Installing libraries"), 1, "Abstraction hides unnecessary implementation details."),
        Question(18, "OOP", "What is an interface used to define?", listOf("Screen brightness", "File size", "Battery level", "A contract for behaviour"), 3, "Interfaces define contracts that implementations follow."),
        Question(19, "OOP", "What describes an object's state?", listOf("Its property values", "Its file name", "Its compiler", "Its screen position only"), 0, "Properties represent the state of an object."),
        Question(20, "OOP", "Which Kotlin keyword replaces inherited behaviour?", listOf("package", "import", "override", "return"), 2, "Override supplies a new implementation of an inherited member."),

        Question(21, "Algorithms", "Which structure follows FIFO?", listOf("Stack", "Queue", "Set", "Tree"), 1, "A queue processes items in first-in-first-out order."),
        Question(22, "Algorithms", "Which structure follows LIFO?", listOf("Queue", "Array", "Map", "Stack"), 3, "A stack processes items in last-in-first-out order."),
        Question(23, "Algorithms", "What is required for standard binary search?", listOf("Sorted data", "Internet access", "Duplicate values", "Random order"), 0, "Binary search requires ordered data."),
        Question(24, "Algorithms", "What does an algorithm describe?", listOf("A device", "A screen", "A sequence of problem-solving steps", "A password"), 2, "An algorithm defines steps for solving a problem."),
        Question(25, "Algorithms", "What is the first index of a Kotlin list?", listOf("1", "0", "2", "-1"), 1, "Kotlin list indexing begins at zero."),
        Question(26, "Algorithms", "Which collection stores unique elements?", listOf("List", "Queue", "Array", "Set"), 3, "A set contains distinct elements."),
        Question(27, "Algorithms", "What does recursion involve?", listOf("A function calling itself", "Installing software", "Changing colours", "Creating files"), 0, "Recursive functions call themselves with a termination condition."),
        Question(28, "Algorithms", "What does sorting accomplish?", listOf("Deletes data", "Encrypts data", "Arranges elements in order", "Compiles code"), 2, "Sorting organizes elements according to a chosen order."),
        Question(29, "Algorithms", "Which structure stores key-value pairs?", listOf("Stack", "Map", "Queue", "Set"), 1, "Maps associate keys with values."),
        Question(30, "Algorithms", "What is the worst-case time complexity of linear search?", listOf("O(1)", "O(log n)", "O(n squared)", "O(n)"), 3, "Linear search may inspect every element.")
    )

    fun newQuiz(random: Random = Random.Default): List<Question> {
        return questions.shuffled(random).take(10)
    }
}
