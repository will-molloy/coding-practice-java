package com.willmolloy.adventofcode.common.extensions

import kotlin.reflect.KClass
import kotlin.reflect.full.cast
import kotlin.reflect.full.primaryConstructor
import kotlin.reflect.jvm.isAccessible

/** Matches [input] and constructs [T] from the group values. */
inline fun <reified T : Any> Regex.parse(input: String): T = parse(T::class, input)

/** Matches [input] and constructs [T] from the group values. */
fun <T : Any> Regex.parse(type: KClass<T>, input: String): T {
  val match = requireNotNull(matchEntire(input)) { """"$input" doesn't match /$pattern/""" }
  val values = match.groupValues.drop(1).iterator()
  val t = construct(type, values)
  require(!values.hasNext()) { "Not all the regex groups were used" }
  return t
}

/** Constructs [T] from the [Regex] matching [input]. */
fun <T : Any> Map<Regex, KClass<out T>>.parse(input: String): T {
  val matches = entries.filter { it.key.matches(input) }
  require(matches.isNotEmpty()) { """No regex matches "$input"""" }
  require(matches.size == 1) { """Multiple regexes match "$input"""" }
  val [regex, type] = matches.single()
  return regex.parse(type, input)
}

private fun Iterator<String>.nextGroup(): String {
  require(hasNext()) { "Not enough regex groups" }
  return next()
}

/** Recursively constructs [type] from [values]. */
private fun <T : Any> construct(type: KClass<T>, values: Iterator<String>): T =
  when (type) {
    String::class -> values.nextGroup()
    Char::class -> values.nextGroup().single()
    Int::class -> values.nextGroup().toInt()
    Long::class -> values.nextGroup().toLong()
    Float::class -> values.nextGroup().toFloat()
    Double::class -> values.nextGroup().toDouble()
    else -> {
      val instance = type.objectInstance
      if (instance != null) {
        instance
      } else {
        val constructor =
          requireNotNull(type.primaryConstructor) {
            "${type.simpleName} has no primary constructor"
          }
        val args =
          constructor.parameters
            // don't fill default params (e.g. BoundedPoint)
            .filterNot { it.isOptional }
            .associateWith { construct(it.type.classifier as KClass<*>, values) }
        constructor.isAccessible = true
        constructor.callBy(args)
      }
    }
  }.let(type::cast)
