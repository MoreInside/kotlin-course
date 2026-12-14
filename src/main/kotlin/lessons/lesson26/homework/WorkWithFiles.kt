package lessons.lesson26.homework

import java.io.File

fun main() {
    chapter1()
    chapter2()
    chapter3()
    chapter4()
    chapter5()
    chapter6()
    chapter7()
    chapter8()
}

//====Задача 1====
//Создайте текстовый файл workspace/task1/example.txt.
// Запишите в него строку "Hello, Kotlin!", а затем проверьте, существует ли файл.
// Реши задачу с использованием scope функции без создания переменной.
fun chapter1() {
    File("workspace/task1/example.txt").apply {
        parentFile.mkdirs()
        writeText("Hello, Kotlin!")
        if (exists()) {
            println("Файл существует")
        } else {
            println("Файл не найден")
        }
    }
}

//====Задача 2====
//Создайте директорию workspace/task2/testDir.
//Проверьте, является ли она директорией, и выведите её абсолютный путь.
fun chapter2() {
    File("workspace/task2/testDir").apply {
        mkdirs()
        if (isDirectory) {
            println("Директория была создана")
        } else {
            println("Не удалось создать директорию")
        }
        println(absolutePath)
    }
}

//====Задача 3====
//Создайте директорию workspace/task3/structure.
// Внутри директории structure создайте папку myDir с двумя вложенными поддиректориями subDir1 и subDir2.
// Проверьте, что myDir действительно содержит эти поддиректории.
// Используй scope функции для минимизации создания переменных а так же метод file.resolve("myDir")
// для создания нового объекта File путём добавления к существующему пути ещё одной секции.
// И так же для других директорий.

fun chapter3() {
    File("workspace/task3/structure").apply {
        mkdirs() // Создаём всю цепочку до structure

        resolve("myDir").apply {
            mkdir() // Создаём myDir

            resolve("subDir1").mkdir() // Создаём subDir1
            resolve("subDir2").mkdir() // Создаём subDir2

            if (resolve("subDir1").isDirectory &&
                resolve("subDir2").isDirectory
            ) {
                println("Директории были созданы, целых 2 штуки")
            } else {
                println("Не удалось создать директории")
            }
        }
    }
}

//====Задача 4====
//Создайте директорию workspace/task4/temp.
// Внутри директории temp создайте несколько вложенных файлов и директорий.
// Удалите директорию workspace/task4 со всем содержимым
fun chapter4() {
    File("workspace/task4/temp").apply {
        mkdirs()

        resolve("file1.txt").writeText("Первый файл")
        resolve("file2.txt").writeText("Второй файл")

        resolve("dir1").apply {
            mkdirs()
            resolve("file3.txt").writeText("Третий файл")

            resolve("subDir").apply {
                mkdirs()
                resolve("file4.txt").writeText("Четвёртый файл")
            }
        }

        resolve("dir2").apply {
            mkdirs()
            resolve("file5.txt").writeText("Пятый файл")
        }
    }

    File("workspace/task4").deleteRecursively()
}

//====Задача 5====
//Создайте файл workspace/task5/config/config.txt. запишите в него список параметров (в формате ключ=значение),
// а затем прочитайте файл и выведите только значения.
fun chapter5() {
    val configFile = File("workspace/task5/config/config.txt")

    configFile.apply {
        parentFile.mkdirs()

        writeText(
            """
            host=localhost
            port=8080
            username=admin
            password=12345
            """.trimIndent()
        )

        readLines().forEach { line ->
            println(line.substringAfter("="))
        }
    }
}

//====Задача 6====
//Пройди по всем вложенным директориям workspace и выведи в консоль сначала пути директорий,
// а потом пути файлов
fun chapter6() {
    val workspace = File("workspace")

    val allFiles = workspace.walk().toList()

    println("Директории:")
    allFiles.filter { it.isDirectory }.forEach { println(it.path) }

    println("Файлы:")
    allFiles.filter { it.isFile }.forEach { println(it.path) }
}

//====Задача 7====
//Создайте директорию workspace/task7/docs.
// Проверь, есть ли файл с именем readme.md.
// Если файла нет, создайте его и запишите текст "This is a README file.". Проверьте текст в файле.
fun chapter7() {
    val docsDir = File("workspace/task7/docs")
    docsDir.mkdirs()

    val readmeFile = docsDir.resolve("readme.md")

    if (!readmeFile.exists()) {
        readmeFile.writeText("This is a README file.")
    }

    println(readmeFile.readText())
}

//====Задача 8====
//Создайте файлы
//workspace/task8/data/1/4/prod/data14.mysql
//workspace/task8/data/2/3/prod/data23.mysql
//workspace/task8/data/5/2/prod/data52.mysql

//Создайте директорию workspace/task8/backup и скопируйте туда файлы из workspace/task8/data,
// сохраняя структуру директорий. Для копирования используй метод copyTo.
// Для получения относительного пути начиная от data используй relativeTo от пути до файла,
// передавая в него путь до базовой директории (то-есть data).
// Полученный relative фрагмент можно присоединить к пути бэкапа через resolve и таким образом получить
// путь назначения копирования, например workspace/task8/backup/1/4/prod/data14.mysql сохраняя весь относительный путь.

fun chapter8() {
    val dataDir = File("workspace/task8/data")

    // Создаём файлы и необходимые директории
    listOf(
        "1/4/prod/data14.mysql",
        "2/3/prod/data23.mysql",
        "5/2/prod/data52.mysql"
    ).forEach { path ->
        dataDir.resolve(path).apply {
            parentFile.mkdirs()
            writeText("Test data: $name")
        }
    }

    // Создаём директорию backup
    val backupDir = File("workspace/task8/backup")
    backupDir.mkdirs()

    // Копируем файлы с сохранением структуры директорий
    dataDir.walk()
        .filter { it.isFile }
        .forEach { file ->
            val relativePath = file.relativeTo(dataDir)
            val destination = backupDir.resolve(relativePath)

            destination.parentFile.mkdirs()
            file.copyTo(destination, overwrite = true)
        }
}