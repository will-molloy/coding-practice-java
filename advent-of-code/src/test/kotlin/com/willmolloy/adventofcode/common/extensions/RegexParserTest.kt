package com.willmolloy.adventofcode.common.extensions

import com.google.common.truth.Truth.assertThat
import com.willmolloy.adventofcode.common.grid.BoundedPoint
import com.willmolloy.adventofcode.common.grid.Point
import kotlin.reflect.KClass
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource

class RegexParserTest {

  @ParameterizedTest
  @MethodSource
  fun test_parse(regex: Regex, input: String, type: KClass<*>, expected: Any) {
    assertThat(regex.parse(type, input)).isEqualTo(expected)
  }

  @ParameterizedTest
  @MethodSource
  fun test_parse_failure(regex: Regex, input: String, type: KClass<*>, expectedMessage: String) {
    val thrown = assertThrows<IllegalArgumentException> { regex.parse(type, input) }
    assertThat(thrown).hasMessageThat().isEqualTo(expectedMessage)
  }

  companion object {
    @JvmStatic
    fun test_parse(): List<Arguments> {
      return listOf(
        // single values
        arguments(Regex("""(\w+)"""), "abc", String::class, "abc"),
        arguments(Regex("""(\w)"""), "a", Char::class, 'a'),
        arguments(Regex("""(-?\d+)"""), "-1", Int::class, -1),
        arguments(Regex("""(\d+)"""), "100000000000000", Long::class, 100_000_000_000_000),
        arguments(Regex("""(.+)"""), "1.5", Float::class, 1.5F),
        arguments(Regex("""(.+)"""), "1.5", Double::class, 1.5),
        // flat objects
        arguments(Regex("""X=(\d+), Y=(\d+)"""), "X=1, Y=2", Point::class, Point(1, 2)),
        // nested objects
        arguments(
          Regex("""(\d+),(\d+) -> (\d+),(\d+)"""),
          "1,2 -> 3,4",
          Location::class,
          Location(Point(1, 2), Point(3, 4)),
        ),
        // default params are left unfilled
        arguments(
          Regex("""X=(\d+),Y=(\d+),MaxX=(\d+),MaxY=(\d+)"""),
          "X=1,Y=2,MaxX=3,MaxY=4",
          Bounded::class,
          Bounded(BoundedPoint(1, 2), 3, 4),
        ),
        // data object
        arguments(Regex("object"), "object", Object::class, Object),
      )
    }

    @JvmStatic
    fun test_parse_failure(): List<Arguments> {
      return listOf(
        arguments(Regex("""(\d+)"""), "abc", Int::class, """abc doesn't match (\d+)"""),
        arguments(Regex("""X=(\d+)"""), "X=1", Point::class, "Not enough regex groups"),
        arguments(
          Regex("""(\d+),(\d+),(\d+)"""),
          "1,2,3",
          Point::class,
          "Not all the regex groups were used",
        ),
        arguments(Regex("""(\w+)"""), "abc", List::class, "List has no primary constructor"),
      )
    }
  }

  data class Location(val from: Point, val to: Point)

  data class Bounded(val p: BoundedPoint, val maxX: Long, val maxY: Long)

  data object Object
}
