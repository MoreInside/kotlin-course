package lessons.lesson28.homework

import java.time.Instant
import java.time.LocalDate
import java.time.Period
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

//Создай текущую метку времени.
fun main() {
    val currentTimeStamp = Instant.now()
    println(currentTimeStamp)

//Создай метку времени из Long значения
    val timestamp = Instant.ofEpochMilli(17000000000000)
    println(timestamp)

//Создай дату дня знаний в 2024 году
    val knowledgeDay = LocalDate.of(2024, 9, 1)
    println(knowledgeDay)

//Создай дату последнего дня весны 2025 года
    val lastSpringDay = LocalDate.of(2025, 5, 31)
    println(lastSpringDay)

//Вычисли период между датами и выведи её в неделях
    val weeks = Period.between(knowledgeDay, lastSpringDay)
    println(weeks.get(ChronoUnit.YEARS))

//Создай период из 2 лет, 3 месяцев и 24 дней
    val period = Period.of(2, 3, 24)
    println(period)

//Добавь этот период к дате последнего дня весны, выведи в формате год-месяц-день
    val resultDate = lastSpringDay + period
    val dateFormatter = DateTimeFormatter.ISO_DATE
    println(resultDate.format(dateFormatter))

//Создай запись для календаря (дату и время) - планирование спринта на ближайший понедельник, 10 утра московского времени
    val sprintStart = ZonedDateTime.of(2026, 12, 21, 10, 0, 0, 0, ZoneId.of("Europe/Moscow"))
    println(sprintStart)

//Прибавь к дате планирования 11 дней и пять часов, выведи дату закрытия спринта в отформатированном виде.
    val sprintEnd = sprintStart.plusDays(11).plusHours(5)
    println(sprintEnd)

//Умножь период из пункта 6 на 2 методом multipliedBy(), распечатай результат и объясни его.
    val doublePeriod = period.multipliedBy(2)
    println(period)
    println(doublePeriod)

}