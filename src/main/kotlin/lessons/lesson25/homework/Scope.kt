package lessons.lesson25.homework

fun main() {

    // Для проверки результата можно выполнить в ней, например,
    // такой ресурсоёмкий код:
    val myFunction = {
        val list = List(10000000) { (0..10000).random() }
        list.sorted()
    }

    val result = timeTracker(myFunction)
    println("Время выполнения: $result мс")


    //==== Задание 2. Использование apply для инициализации объекта Employee ====
    // Создайте объект Employee и используйте apply
    // для инициализации его полей email и department.

    val employee = Employee("Анна", 25, "QA")
    employee.apply {
        email = "anna@mail.com"
        department = "IT_DEP"
    }


    //==== Задание 3. Использование also для логирования ====
    // Создайте функцию, принимающую объект Person и выводящую
    // информацию об объекте в консоль в красивом, отформатированном виде.
    // Используй with для создания контекста Person и возможности
    // использовать поля объекта напрямую без обращения к переменной.
    //
    // Создайте объект Person и используйте also для добавления почты
    // и печати данных в консоль с помощью метода, который только что создали.

    val person = Person("Anna", 26).also {
        it.email = "anna@gm.com"
        printPerson(it)
    }

    //==== Задание 4. Использование with для преобразования Person в Employee ====
    // Создайте объект класса Person.
    // Используйте функцию with, чтобы создать из этого объекта Employee,
    // указав дополнительно должность.
    // Возвращаемым значением должен быть новый объект Employee.

    val persona = Person("John Doe", 32).apply {
        email = "JD@gm.com"
    }

    val employees = with(persona) {
        Employee(name, age, "iOS dev").also {
            it.email = email
            it.department = "FRONT_DEV"
        }
    }


    //==== Задание 5. Использование run для преобразования и инициализации Employee ====
    // Перепиши предыдущую задачу на использование run вместо with.
    persona.run {
        Employee(name, age, "iOS dev").also {
            it.email = email
            it.department = "FRONT_DEV"
        }
    }
}

//==== Задание 1. Функция высшего порядка ====
// Создайте функцию timeTracker, которая принимает другую функцию
// в качестве аргумента и измеряет время её выполнения.
// Функция timeTracker должна возвращать затраченное время в миллисекундах.
// Для измерения времени используйте System.currentTimeMillis()
// до и после выполнения переданной функции.

fun <T> timeTracker(func: () -> T): Long {
    val start = System.currentTimeMillis()
    func()
    return System.currentTimeMillis() - start
}


//==== Задания для работы со scope-функциями ====
// Давайте создадим два класса, которые будут использоваться в заданиях
// для демонстрации работы scope-функций с преобразованием объектов
// и инициализацией или обновлением полей.
// Классы будут представлять собой Person и Employee,
// где Employee может быть создан на основе данных класса Person.


//==== Классы для выполнения заданий ====

class Person(val name: String, val age: Int) {
    var email: String = ""
}

class Employee(val name: String, val age: Int, val position: String) {
    var email: String = ""
    var department: String = "General"
}


//==== Функция для задания 3 ====

fun printPerson(person: Person) {
    with(person) {
        println(
            """
            Name: $name
            Age: $age
            Email: $email
            """.trimIndent()
        )
    }
}

//==== Задание 6. Использование let для безопасного преобразования Person в Employee ====
// Создайте функцию toEmployee, которая расширяет класс Person,
// который может быть null.
// В функции используйте функцию let для создания Employee,
// только если объект Person не null.
// В противном случае возвращается null.

fun Person?.toEmployee(position: String, depart: String): Employee? {
    return this?.let {
        Employee(it.name, it.age, position).apply {
            email = it.email
            department = depart
        }
    }
}