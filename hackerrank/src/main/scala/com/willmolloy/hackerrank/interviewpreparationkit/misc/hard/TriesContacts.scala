package com.willmolloy.hackerrank.interviewpreparationkit.misc.hard

import scala.collection.mutable

/**
 * [[https://www.hackerrank.com/challenges/ctci-contacts/problem]].
 */
object TriesContacts {

  def apply(in: Array[String]): Array[Int] = {
    val out = new mutable.ArrayBuffer[Int]()
    val trie = new TriesContacts
    in foreach (s => {
      val opContact = s.split(" ")
      val op = opContact(0)
      val contact = opContact(1)
      op match {
        case "add"  => trie.add(contact)
        case "find" => out += trie.find(contact)
      }
    })
    out.toArray
  }
}

/** Trie implementation. */
final class TriesContacts {
  private val children = new Array[TriesContacts](26)
  var size = 0

  def add(contact: String): Unit = add(contact, 0)

  def find(contact: String): Int = find(contact, 0)

  private def add(contact: String, index: Int): Unit = {
    size += 1
    if (index != contact.length) {
      val current = contact.charAt(index)
      var child = nodeAt(current)
      if (child == null) {
        child = new TriesContacts
        setNode(current, child)
      }
      child.add(contact, index + 1)
    }
  }

  private def nodeAt(c: Char): TriesContacts = children(charIndex(c))

  private def charIndex(c: Char): Int = c - 'a'

  private def setNode(c: Char, node: TriesContacts): Unit = children(charIndex(c)) = node

  private def find(contact: String, index: Int): Int = {
    if (index == contact.length) {
      size
    } else {
      val current = contact.charAt(index)
      val child = nodeAt(current)
      if (child == null) {
        0
      } else {
        child.find(contact, index + 1)
      }
    }
  }
}
