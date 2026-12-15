package oop

open class Person(
    var name: String,
    var address: String
) {
    override fun toString(): String {
        return "$name($address)"
    }
}

class Student(
    name: String,
    address: String
) : Person(name, address) {

    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()
    val grades: MutableList<Int> = mutableListOf()

    override fun toString(): String {
        return "Student: ${super.toString()}"
    }

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades() {
        println("Grades for $name:")
        for (i in courses.indices) {
            println("  ${courses[i]}: ${grades[i]}")
        }
    }

    fun getAverageGrades(): Double {
        if (grades.isEmpty()) return 0.0
        return grades.average()
    }
}

class Teacher(
    name: String,
    address: String
) : Person(name, address) {

    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()

    override fun toString(): String {
        return "Teacher: ${super.toString()}"
    }

    fun addCourse(course: String): Boolean {
        if (course in courses) {
            return false
        }
        courses.add(course)
        numCourses++
        return true
    }

    fun removeCourse(course: String): Boolean {
        if (course !in courses) {
            return false
        }
        courses.remove(course)
        numCourses--
        return true
    }
}

fun main() {
    val student = Student(name = "Ali", address = "Cairo")
    println(student.toString())
    student.addCourseGrade("Kotlin", 95)
    student.addCourseGrade("OOP", 90)
    student.printGrades()
    println("Average Grade: ${student.getAverageGrades()}")

    println()

    val teacher = Teacher(name = "Ahmed", address = "Giza")
    println(teacher.toString())
    println("Add Kotlin: ${teacher.addCourse("Kotlin")}")
    println("Add Kotlin again: ${teacher.addCourse("Kotlin")}")
    println("Add Android: ${teacher.addCourse("Android")}")
    println("Remove Kotlin: ${teacher.removeCourse("Kotlin")}")
    println("Remove iOS: ${teacher.removeCourse("iOS")}")
    println("Teacher courses ($teacher): ${teacher.courses}, count = ${teacher.numCourses}")
}
