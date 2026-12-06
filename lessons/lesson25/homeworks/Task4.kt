package org.example.lessons.lesson25.homeworks

fun main() {
    val person = Person("Andrew", 32).apply {
        email = "andrew@gm.com"
    }

    val employee = with(person) {
        Employee(name, age, "Front dev").also {
            it.email = email
            it.department = "dep2"
        }
    }
}

class Person(val name: String, val age: Int) {
    var email: String = ""
}

class Employee(val name: String, val age: Int, val position: String) {
    var email: String = ""
    var department: String = "General"
}