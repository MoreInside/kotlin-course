package lessons.lesson29.homework

import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

fun main() {
    serializeEmployee()
    deserializeEmployee()
}
//Задание 1
//Создай дата класс сотрудника компании Employee, содержащий:
//имя
//статус трудоустройства (булево)
//дата рождения (строка)
//должность CharacterTypes
//список подчинённых с типом Employee

@Serializable
data class Employee(
    val name: String,
    val isEmployed: Boolean,
    val birthDate: String,
    val position: CharacterTypes,
    val subordinates: List<Employee> = emptyList()
)

@Serializable
enum class CharacterTypes {
    CTO,
    UX_UI,
    CRM, // Customer Relationship Manager
    FRONTEND_DEV,
    TEAM_LEAD,
    BACKEND_DEV,
    PM,
    SYSADMIN,
    QA
}

//Задание 2
//Создай объекты рабочей группы так, чтобы у CTO был PM и CRM, у PM было два тим-лида (на фронт и бэк)
// и у каждого было по группе сотрудников подходящего для его стека профиля.
val frontendTeamLead = Employee(
    name = "Maria",
    isEmployed = true,
    birthDate = "1978-01-01",
    position = CharacterTypes.TEAM_LEAD,
    subordinates = listOf(
        Employee(
            name = "Katya",
            isEmployed = true,
            birthDate = "1990-01-01",
            position = CharacterTypes.UX_UI
        ),
        Employee(
            name = "Georgy",
            isEmployed = true,
            birthDate = "1977-01-01",
            position = CharacterTypes.FRONTEND_DEV
        ),
        Employee(
            name = "Alex",
            isEmployed = true,
            birthDate = "1965-01-01",
            position = CharacterTypes.QA
        )
    )
)
val backendTeamLead = Employee(
    name = "Polina",
    isEmployed = true,
    birthDate = "1999-01-01",
    position = CharacterTypes.TEAM_LEAD,
    subordinates = listOf(
        Employee(
            name = "Marfa",
            isEmployed = true,
            birthDate = "1954-01-01",
            position = CharacterTypes.BACKEND_DEV
        ),
        Employee(
            name = "Feofan",
            isEmployed = true,
            birthDate = "1997-01-01",
            position = CharacterTypes.BACKEND_DEV
        ),
        Employee(
            name = "Maria",
            isEmployed = true,
            birthDate = "2000-01-01",
            position = CharacterTypes.QA
        ),
        Employee(
            name = "Ivan",
            isEmployed = true,
            birthDate = "1991-01-01",
            position = CharacterTypes.SYSADMIN
        )
    )
)
val crm = Employee(
    name = "David",
    isEmployed = true,
    birthDate = "1991-01-01",
    position = CharacterTypes.CRM
)
val pm = Employee(
    name = "Nikolay",
    isEmployed = true,
    birthDate = "1988-01-01",
    position = CharacterTypes.PM,
    subordinates = listOf(frontendTeamLead, backendTeamLead)
)
val cto = Employee(
    name = "Danila",
    isEmployed = true,
    birthDate = "1900-01-01",
    position = CharacterTypes.CTO,
    subordinates = listOf(pm, crm)
)

//Задание 3
//Создай функцию в которой:
//сериализуй CTO в текст с настройкой prettyPrinting
//текст запиши в файл в корне проекта.
fun serializeEmployee() {
    val json = Json {
        prettyPrint = true
    } // настроить форматирование JSON
    val jsonText = json.encodeToString(cto) //сериализовать объект CTO в JSON-строку
    File("cto.json").writeText(jsonText) //записать строку в файл
}

//Задание 4
//Создай функцию в которой:
//прочитай текст из файла
//десериализуй его в объект класса Employee
//распечатай в консоль
fun deserializeEmployee() {
    val jsonText = File("cto.json").readText()
    val employee = Json.decodeFromString<Employee>(jsonText)
    println(employee)
}

//Задание 5
//Для любителей алгоритмов. Не обязательное для выполнения.
//Прочитай текст из файла и десериализуй в объект класса Employee.
//Сгруппируй всех сотрудников по их должности.
//Выведи в консоль в виде секций: должность и имена сотрудников через запятую.
//Получение всех сотрудников выполняется через рекурсивную функцию, которая принимает объект
//Employee а возвращает список всех Employee без вложений.