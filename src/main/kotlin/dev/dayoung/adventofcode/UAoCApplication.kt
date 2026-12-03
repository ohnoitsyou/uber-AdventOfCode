package dev.dayoung.adventofcode

import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.core.main
import com.github.ajalt.clikt.parameters.options.flag
import com.github.ajalt.clikt.parameters.options.option
import com.github.ajalt.clikt.parameters.types.int
import com.github.ajalt.clikt.parameters.options.pair
import io.github.classgraph.ClassGraph
import io.github.oshai.kotlinlogging.KLogger
import io.github.oshai.kotlinlogging.KotlinLogging
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import kotlin.time.measureTime

class UAoCApplication(val solutions: List<PuzzleSolution>): CliktCommand(){
    val sampleMode by option("--sample", help = "What mode should be used").flag(default = false)
    val oneshot by option("--oneshot", "--single", help = "Run one-shot mode").int().pair()

    companion object {
        val log = KotlinLogging.logger {  }
    }

    // CliKt's run method
    override fun run() {
        println("""
            |   _       _                 _               ___  __             ___          _
            |  /_\   __| |_   _____ _ __ | |_            /___\/ _|           / __\___   __| | ___
            | //_\\ / _` \ \ / / _ \ '_ \| __|  _____   //  // |_   _____   / /  / _ \ / _` |/ _ \
            |/  _  \ (_| |\ V /  __/ | | | |_  |_____| / \_//|  _| |_____| / /__| (_) | (_| |  __/
            |\_/ \_/\__,_| \_/ \___|_| |_|\__|         \___/ |_|           \____/\___/ \__,_|\___|
        """.trimMargin())

        val sortedSolutions = solutions.sortedWith(compareBy<PuzzleSolution> { it.year }.thenBy { it.day })
        println("Number of solutions found: ${sortedSolutions.size}")

        val skipList = setOf(2015 to 4)

        val sampleMode = this.sampleMode

        val targetSolutions = oneshot?.let { (year, day) ->
            sortedSolutions.filter { it.year == year && it.day == day }
        } ?: sortedSolutions
            .filterNot { Pair(it.year, it.day) in skipList }
            .filter { !sampleMode || it.hasSample }

        runBlocking {
            targetSolutions.forEach {
                launch {
                    measureTime {
                        it.main(sampleMode)
//                        it.solve(sampleMode)
                    }.inWholeMicroseconds.let {
                        println("$it μ sec")
                    }
                }
            }
        }
    }
}

fun discoverSolutions(basePackage: String = "dev.dayoung.adventofcode"): List<PuzzleSolution> {
    ClassGraph()
        .enableClassInfo()
        .enableClasspath()
        .acceptPackages(basePackage)
        .scan()
        .use { scanResult ->
            return scanResult
                .getAllSubclasses(PuzzleSolution::class.java.name)
                .filter { !it.isAbstract && !it.isInterface }
                .map { classInfo ->
                    val clazz: Class<*> = classInfo.javaClass.classLoader.loadClass(classInfo.name)
                    val instance = clazz.kotlin.objectInstance
                        ?: clazz.getDeclaredConstructor().newInstance()
                    instance as PuzzleSolution
                }
        }
}

abstract class PuzzleSolution(val year: Int, val day: Int, val hasSample: Boolean = false) {
    open val log: KLogger by logger()
    abstract fun solve(sampleMode: Boolean = false)

    open fun main(sampleMode: Boolean = false) {
        this.solve(sampleMode)
    }

    fun <T> T.logit(message: String = ""): T {
        log.info { if(message.isEmpty()) this else "$message: $this" }
        return this
    }
}

fun <R: Any> R.logger(): Lazy<KLogger> {
    return lazy { KotlinLogging.logger(getClassName(this.javaClass))}
}

fun <T : Any> getClassName(clazz: Class<T>): String {
    return clazz.name.removeSuffix($$"$Companion")
}

fun main(args: Array<String>) {
    val solutions = discoverSolutions()
    UAoCApplication(solutions).main(args)
}
