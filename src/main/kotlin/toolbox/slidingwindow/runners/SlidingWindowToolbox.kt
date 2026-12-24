package toolbox.slidingwindow.runners

import toolbox.slidingwindow.anagramStarts
import toolbox.slidingwindow.countAtLeastKDistinct
import toolbox.slidingwindow.countAtMostKDistinct
import toolbox.slidingwindow.countExactlyKDistinct
import toolbox.slidingwindow.longestAtMostKDistinct
import toolbox.slidingwindow.longestRun
import toolbox.slidingwindow.maxCountWithinRange
import toolbox.slidingwindow.maxSubarraySum
import toolbox.slidingwindow.maxWindowSum
import toolbox.slidingwindow.shortestAtLeastKDistinct

// prints "label = result", or "not implemented yet" while the snippet still has its TODO
private fun demo(label: String, result: () -> Any) {
    val shown = try {
        result().toString()
    } catch (e: NotImplementedError) {
        "not implemented yet"
    }
    println("  $label = $shown")
}

fun main() {
    println("Fixed length window")
    demo("maxWindowSum([1, 4, 2, 10, 23, 3, 1, 0, 20], 4)") {
        maxWindowSum(intArrayOf(1, 4, 2, 10, 23, 3, 1, 0, 20), 4)
    }
    demo("anagramStarts(\"cbaebabacd\", \"abc\")") {
        anagramStarts("cbaebabacd", "abc")
    }
    println()

    println("Resetting window")
    demo("longestRun([1, 1, 0, 1, 1, 1]) { it == 1 }") {
        longestRun(intArrayOf(1, 1, 0, 1, 1, 1)) { it == 1 }
    }
    demo("maxSubarraySum([-2, 1, -3, 4, -1, 2, 1, -5, 4])") {
        maxSubarraySum(intArrayOf(-2, 1, -3, 4, -1, 2, 1, -5, 4))
    }
    println()

    println("Maximum window")
    demo("longestAtMostKDistinct([1, 2, 1, 2, 3], 2)") {
        longestAtMostKDistinct(intArrayOf(1, 2, 1, 2, 3), 2)
    }
    demo("maxCountWithinRange([1, 10, 2, 3, 12, 11], 2)") {
        maxCountWithinRange(intArrayOf(1, 10, 2, 3, 12, 11), 2)
    }
    println()

    println("Minimum window")
    demo("shortestAtLeastKDistinct([1, 2, 1, 3, 4], 3)") {
        shortestAtLeastKDistinct(intArrayOf(1, 2, 1, 3, 4), 3)
    }
    demo("shortestAtLeastKDistinct([1, 1, 1], 2)") {
        shortestAtLeastKDistinct(intArrayOf(1, 1, 1), 2)
    }
    println()

    println("Counting windows")
    demo("countAtMostKDistinct([1, 2, 1, 2, 3], 2)") {
        countAtMostKDistinct(intArrayOf(1, 2, 1, 2, 3), 2)
    }
    demo("countAtLeastKDistinct([1, 2, 1, 2, 3], 2)") {
        countAtLeastKDistinct(intArrayOf(1, 2, 1, 2, 3), 2)
    }
    demo("countExactlyKDistinct([1, 2, 1, 2, 3], 2)") {
        countExactlyKDistinct(intArrayOf(1, 2, 1, 2, 3), 2)
    }
}
