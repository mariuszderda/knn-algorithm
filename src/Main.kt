import kotlinx.coroutines.*
import kotlin.math.pow
import kotlin.math.sqrt
import kotlin.random.Random

data class Point(val x: Double, val y: Double)

data class LabeledPoint(val point: Point, val label: String)

fun Point.distanceTo(other: Point): Double {
    return sqrt((this.x - other.x).pow(2) + (this.y - other.y).pow(2))
}

data class DistanceResult(val labeledPoint: LabeledPoint, val distance: Double)

suspend fun predictKnnParallel(
    trainingData: List<LabeledPoint>,
    queryPoint: Point,
    k: Int,
    chunkSize: Int = 5000
): String = coroutineScope {

    val chunks = trainingData.chunked(chunkSize)

    val differedResult = chunks.map { chunk ->
        async (Dispatchers.Default) {
            chunk.map{ labeledPoint ->
                DistanceResult(labeledPoint, labeledPoint.point.distanceTo(queryPoint))
            }
                .sortedBy { it.distance }
                .take(k)
        }
    }

    val partialResults = differedResult.awaitAll().flatten()
    val kNearestNeighbours = partialResults.sortedBy { it.distance }.take(k)

    val prediction = kNearestNeighbours
        .groupingBy { it.labeledPoint.label }
        .eachCount()
        .maxByOrNull { it.value } ?.key ?: "Nieznana"



    return@coroutineScope prediction
}



fun main() = runBlocking{
    val trainingData = generateDummyData(1_000_000)

    val k = 5
    val queryPoint = Point(55.0, 55.0)

    println("Rozpoczynam klasyfikację KNN dla punktu: $queryPoint...")
    val time = kotlin.system.measureTimeMillis {
        val resultClass = predictKnnParallel(trainingData, queryPoint, k)

        println("Wynik klasyfikacji: $resultClass")
    }

    println("Czas obliczeń: ${time}ms dla 1mln punktów.")
}

fun generateDummyData(count: Int): List<LabeledPoint> {
    return List(count) {
        if(Random.nextBoolean()){
            LabeledPoint(
                Point(Random.nextDouble(0.0, 60.00), Random.nextDouble(0.00, 60.00)),
                "Red"
            )
        }else {
            LabeledPoint(
                Point(Random.nextDouble(40.0, 100.00), Random.nextDouble(40.00, 100.00)),
                "Blue"
            )
        }
    }
}