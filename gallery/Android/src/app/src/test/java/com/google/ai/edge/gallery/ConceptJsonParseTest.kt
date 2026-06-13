package com.google.ai.edge.gallery

import com.google.gson.Gson
import com.google.gson.JsonObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/**
 * JVM unit test that verifies the Class 1 Chapter 1 concept JSON can be parsed correctly.
 * No Android runtime needed — runs on the local JVM with `./gradlew test`.
 */
class ConceptJsonParseTest {

  private val gson = Gson()

  private fun loadAsset(relativePath: String): String {
    // In JVM unit tests assets aren't on the classpath, so we read from the source tree directly.
    val assetFile = File("src/main/assets/$relativePath")
    assertTrue("Asset file not found: ${assetFile.absolutePath}", assetFile.exists())
    return assetFile.readText()
  }

  @Test
  fun `chapter 1 shapes and space JSON is valid and complete`() {
    val json = loadAsset("concepts/class1/math/Class_1_Shapes_and_Space.json")

    // Must parse without throwing
    val root = gson.fromJson(json, JsonObject::class.java)
    assertNotNull("Root object is null", root)

    // --- metadata ---
    val metadata = root.getAsJsonObject("metadata")
    assertNotNull("metadata missing", metadata)
    assertEquals("Math", metadata.get("subject").asString)
    assertEquals(1, metadata.get("class").asInt)
    assertEquals("Shapes and Space", metadata.get("chapter").asString)
    assertEquals(1, metadata.get("chapter_number").asInt)

    // --- concepts array ---
    val concepts = root.getAsJsonArray("concepts")
    assertNotNull("concepts array missing", concepts)
    assertEquals("Expected 3 concepts", 3, concepts.size())

    concepts.forEach { elem ->
      val concept = elem.asJsonObject

      // Required fields on each concept
      assertFalse("id is blank", concept.get("id").asString.isBlank())
      assertFalse("title is blank", concept.get("title").asString.isBlank())
      assertFalse("explanation is blank", concept.get("explanation").asString.isBlank())
      assertFalse("difficulty is blank", concept.get("difficulty").asString.isBlank())

      // Each concept must have at least 1 example
      val examples = concept.getAsJsonArray("examples")
      assertNotNull("examples missing in concept ${concept.get("id")}", examples)
      assertTrue("examples empty in concept ${concept.get("id")}", examples.size() > 0)

      // Each concept must have at least 2 practice exercises
      val exercises = concept.getAsJsonArray("practice_exercises")
      assertNotNull("practice_exercises missing", exercises)
      assertTrue("need ≥2 exercises, got ${exercises.size()}", exercises.size() >= 2)

      exercises.forEach { exElem ->
        val ex = exElem.asJsonObject
        assertFalse("exercise type blank", ex.get("type").asString.isBlank())
        assertFalse("exercise question blank", ex.get("question").asString.isBlank())
        assertFalse("exercise answer blank", ex.get("answer").asString.isBlank())
      }

      // Vocabulary must be present
      val vocab = concept.getAsJsonArray("vocabulary")
      assertNotNull("vocabulary missing", vocab)
      assertTrue("vocabulary empty", vocab.size() > 0)

      // Misconceptions must be present
      val misconceptions = concept.getAsJsonArray("common_misconceptions")
      assertNotNull("common_misconceptions missing", misconceptions)
      assertTrue("common_misconceptions empty", misconceptions.size() > 0)
    }

    // --- assessment ---
    val assessment = root.getAsJsonObject("assessment")
    assertNotNull("assessment missing", assessment)
    assertFalse("prerequisites blank", assessment.get("prerequisites").asString.isBlank())
    assertFalse("next_topic blank", assessment.get("next_topic").asString.isBlank())
  }
}
