package com.hanvika.utils;

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.Calendar;
import java.util.Map;
import java.util.LinkedHashMap;

public class StringUtilsTest {

    @Test
    public void testS3LengthAndDeterminism() {
        String s3 = StringUtils.generateTimestampCode(2026, 10, 16, 12, 35, 34);
        assertNotNull(s3);
        assertEquals("s3 must be exactly 6 characters", 6, s3.length());
        assertFalse("s3 must not contain #", s3.contains("#"));

        // Decode and verify
        Map<String, Integer> decoded = StringUtils.decodeTimestampCode(s3);
        assertNotNull(decoded);
        assertEquals(Integer.valueOf(2026), decoded.get("year"));
        assertEquals(Integer.valueOf(10), decoded.get("month"));
        assertEquals(Integer.valueOf(16), decoded.get("date"));
        assertEquals(Integer.valueOf(12), decoded.get("hour"));
        assertEquals(Integer.valueOf(35), decoded.get("minute"));
        assertEquals(Integer.valueOf(34), decoded.get("second"));
    }

    @Test
    public void testYear2020Through2100Coverage() {
        for (int yr = 2020; yr <= 2100; yr++) {
            String s3 = StringUtils.generateTimestampCode(yr, 1, 1, 0, 0, 0);
            assertEquals(6, s3.length());
            assertFalse(s3.contains("#"));
            Map<String, Integer> decoded = StringUtils.decodeTimestampCode(s3);
            assertNotNull("Failed to decode year " + yr, decoded);
            assertEquals("Year mismatch for " + yr, Integer.valueOf(yr), decoded.get("year"));
        }
    }

    @Test
    public void testMonthAndDateCoverage() {
        for (int m = 1; m <= 12; m++) {
            for (int d = 1; d <= 31; d++) {
                String s3 = StringUtils.generateTimestampCode(2026, m, d, 10, 20, 30);
                assertEquals(6, s3.length());
                assertFalse(s3.contains("#"));
                Map<String, Integer> decoded = StringUtils.decodeTimestampCode(s3);
                assertNotNull(decoded);
                assertEquals(Integer.valueOf(m), decoded.get("month"));
                assertEquals(Integer.valueOf(d), decoded.get("date"));
            }
        }
    }

    @Test
    public void testTimeCoverage() {
        for (int h = 0; h < 24; h++) {
            for (int min = 0; min < 60; min += 15) {
                for (int sec = 0; sec < 60; sec += 15) {
                    String s3 = StringUtils.generateTimestampCode(2026, 5, 20, h, min, sec);
                    assertEquals(6, s3.length());
                    assertFalse(s3.contains("#"));
                    Map<String, Integer> decoded = StringUtils.decodeTimestampCode(s3);
                    assertNotNull(decoded);
                    assertEquals(Integer.valueOf(h), decoded.get("hour"));
                    assertEquals(Integer.valueOf(min), decoded.get("minute"));
                    assertEquals(Integer.valueOf(sec), decoded.get("second"));
                }
            }
        }
    }

    @Test
    public void testUidGeneration30Chars() {
        String gen = "d";
        String vn = "a";
        String vc = "1";
        String s1 = "abSzFn"; // 6 chars
        String s2 = "31A110qDVNBoRe"; // 14 chars
        String s3 = StringUtils.generateTimestampCode(2026, 10, 16, 12, 35, 34); // 6 chars

        String uid30 = StringUtils.getUIDWithDynamicKeyIndex(gen, vn, vc, s1, s2, s3);
        assertNotNull(uid30);
        assertEquals("UID must be exactly 30 characters", 30, uid30.length());
        assertFalse("UID must not contain #", uid30.contains("#"));

        // Prefix check (first 3 chars are gen + vn + vc)
        assertEquals("da1", uid30.substring(0, 3));

        // s1 extraction check
        String extractedS1 = StringUtils.extractS1FromUID(uid30);
        assertEquals("s1 must match original 6 characters", s1, extractedS1);

        // s3 extraction check
        String extractedS3 = StringUtils.extractS3FromUID(uid30);
        assertEquals("s3 must match appended 6 characters", s3, extractedS3);

        // Validation check
        assertTrue("30-char UID should be valid", StringUtils.isValidUID(uid30));
    }

    @Test
    public void testLegacyUid24CharsCompatibility() {
        String gen = "d";
        String vn = "a";
        String vc = "1";
        String s1 = "abSzFn"; // 6 chars
        String s2 = "31A110qDVNBoRe"; // 14 chars

        String uid24 = StringUtils.getUIDWithDynamicKeyIndex24(gen, vn, vc, s1, s2);
        assertNotNull(uid24);
        assertEquals("Legacy UID must be exactly 24 characters", 24, uid24.length());
        assertFalse("UID must not contain #", uid24.contains("#"));

        // Extraction of s1 from 24-char legacy UID
        String extractedS1 = StringUtils.extractS1FromUID(uid24);
        assertEquals(s1, extractedS1);

        // Validation check for 24-char UID
        assertTrue("Legacy 24-char UID should be valid", StringUtils.isValidUID(uid24));
    }

    @Test
    public void test14CharUidStructureAndLength() {
        String uid = StringUtils.generate14CharacterUid(1, "P1", "L1", 2026, 10, 16, 12, 35, 34);
        assertNotNull(uid);
        assertEquals("UID must be exactly 14 characters", 14, uid.length());
        assertFalse("UID must never contain #", uid.contains("#"));
        assertFalse("UID must not contain whitespace", uid.contains(" ") || uid.contains("\t"));

        // Position 1: Version = '1'
        assertEquals('1', uid.charAt(0));
        // Position 2: Plant P1 = 'A'
        assertEquals('A', uid.charAt(1));
        // Position 3: Line L1 = 'A'
        assertEquals('A', uid.charAt(2));
        // Position 4: Year 2026 = 'A'
        assertEquals('A', uid.charAt(3));
        // Position 5: Month 10 = 'J'
        assertEquals('J', uid.charAt(4));
        // Position 6: Date 16 = 'P'
        assertEquals('P', uid.charAt(5));

        // Time code 3 chars
        String timeCode = uid.substring(6, 9);
        assertEquals(3, timeCode.length());
        Map<String, Integer> timeDecoded = StringUtils.decodeTimeCode3(timeCode);
        assertNotNull(timeDecoded);
        assertEquals(Integer.valueOf(12), timeDecoded.get("hour"));
        assertEquals(Integer.valueOf(35), timeDecoded.get("minute"));
        assertEquals(Integer.valueOf(34), timeDecoded.get("second"));

        // Random code 5 chars
        String randomCode = uid.substring(9, 14);
        assertEquals(5, randomCode.length());

        // Validate
        assertTrue("Generated 14-char UID must pass isValidUID", StringUtils.isValidUID(uid));
        assertTrue("Generated 14-char UID must pass isValid14CharacterUid", StringUtils.isValid14CharacterUid(uid));
    }

    @Test
    public void testPlantP1ThroughP50CoverageAndReversibility() {
        for (int p = 1; p <= 50; p++) {
            String plantId = "P" + p;
            char code = StringUtils.encodePlantCode14(plantId);
            assertNotEquals("Plant code must not be #", '#', code);
            assertTrue("Plant code must be alphanumeric", Character.isLetterOrDigit(code));

            String decoded = StringUtils.decodePlantCode14(code);
            assertEquals("Plant reversibility mismatch for " + plantId, plantId, decoded);
            assertEquals(p, StringUtils.decodePlantNumber14(code));
        }

        // Test out-of-range plant
        try {
            StringUtils.encodePlantCode14(0);
            fail("Plant 0 should throw IllegalArgumentException");
        } catch (IllegalArgumentException expected) {}

        try {
            StringUtils.encodePlantCode14(51);
            fail("Plant 51 should throw IllegalArgumentException");
        } catch (IllegalArgumentException expected) {}
    }

    @Test
    public void testLineL1ThroughL50CoverageAndReversibility() {
        for (int l = 1; l <= 50; l++) {
            String lineId = "L" + l;
            char code = StringUtils.encodeLineCode14(lineId);
            assertNotEquals("Line code must not be #", '#', code);
            assertTrue("Line code must be alphanumeric", Character.isLetterOrDigit(code));

            String decoded = StringUtils.decodeLineCode14(code);
            assertEquals("Line reversibility mismatch for " + lineId, lineId, decoded);
            assertEquals(l, StringUtils.decodeLineNumber14(code));
        }

        // Test out-of-range line
        try {
            StringUtils.encodeLineCode14(0);
            fail("Line 0 should throw IllegalArgumentException");
        } catch (IllegalArgumentException expected) {}

        try {
            StringUtils.encodeLineCode14(51);
            fail("Line 51 should throw IllegalArgumentException");
        } catch (IllegalArgumentException expected) {}
    }

    @Test
    public void testYear2026Through2100CoverageAndReversibility() {
        for (int yr = 2026; yr <= 2100; yr++) {
            char code = StringUtils.encodeYearCode14(yr);
            assertNotEquals("Year code must not be #", '#', code);
            assertFalse("Year code must not be whitespace", Character.isWhitespace(code));

            int decoded = StringUtils.decodeYearCode14(code);
            assertEquals("Year mismatch for " + yr, yr, decoded);
        }

        // Validation error for out of range years
        try {
            StringUtils.encodeYearCode14(2025);
            fail("Year 2025 should throw IllegalArgumentException");
        } catch (IllegalArgumentException expected) {}

        try {
            StringUtils.encodeYearCode14(2101);
            fail("Year 2101 should throw IllegalArgumentException");
        } catch (IllegalArgumentException expected) {}
    }

    @Test
    public void testMonth1Through12CoverageAndReversibility() {
        for (int m = 1; m <= 12; m++) {
            char code = StringUtils.encodeMonthCode14(m);
            assertNotEquals('#', code);
            assertTrue(Character.isLetterOrDigit(code));
            assertEquals(m, StringUtils.decodeMonthCode14(code));
        }

        try {
            StringUtils.encodeMonthCode14(0);
            fail("Month 0 should throw IllegalArgumentException");
        } catch (IllegalArgumentException expected) {}

        try {
            StringUtils.encodeMonthCode14(13);
            fail("Month 13 should throw IllegalArgumentException");
        } catch (IllegalArgumentException expected) {}
    }

    @Test
    public void testDate1Through31CoverageAndReversibility() {
        for (int d = 1; d <= 31; d++) {
            char code = StringUtils.encodeDateCode14(d);
            assertNotEquals('#', code);
            assertTrue(Character.isLetterOrDigit(code));
            assertEquals(d, StringUtils.decodeDateCode14(code));
        }

        try {
            StringUtils.encodeDateCode14(0);
            fail("Date 0 should throw IllegalArgumentException");
        } catch (IllegalArgumentException expected) {}

        try {
            StringUtils.encodeDateCode14(32);
            fail("Date 32 should throw IllegalArgumentException");
        } catch (IllegalArgumentException expected) {}
    }

    @Test
    public void testTimeCode3MathematicalPrecisionAndReversibility() {
        // Test edge cases: 00:00:00 and 23:59:59
        String tcMin = StringUtils.generateTimeCode3(0, 0, 0);
        assertEquals(3, tcMin.length());
        assertEquals("000", tcMin);
        Map<String, Integer> decMin = StringUtils.decodeTimeCode3(tcMin);
        assertEquals(Integer.valueOf(0), decMin.get("hour"));
        assertEquals(Integer.valueOf(0), decMin.get("minute"));
        assertEquals(Integer.valueOf(0), decMin.get("second"));

        String tcMax = StringUtils.generateTimeCode3(23, 59, 59);
        assertEquals(3, tcMax.length());
        Map<String, Integer> decMax = StringUtils.decodeTimeCode3(tcMax);
        assertEquals(Integer.valueOf(23), decMax.get("hour"));
        assertEquals(Integer.valueOf(59), decMax.get("minute"));
        assertEquals(Integer.valueOf(59), decMax.get("second"));

        // Test sample across hours, minutes, seconds
        for (int h = 0; h < 24; h += 3) {
            for (int min = 0; min < 60; min += 15) {
                for (int sec = 0; sec < 60; sec += 15) {
                    String tc = StringUtils.generateTimeCode3(h, min, sec);
                    assertEquals(3, tc.length());
                    assertFalse(tc.contains("#"));
                    Map<String, Integer> dec = StringUtils.decodeTimeCode3(tc);
                    assertNotNull(dec);
                    assertEquals(Integer.valueOf(h), dec.get("hour"));
                    assertEquals(Integer.valueOf(min), dec.get("minute"));
                    assertEquals(Integer.valueOf(sec), dec.get("second"));
                }
            }
        }
    }

    @Test
    public void testFull14CharUidDecodeAndValidation() {
        String uid = StringUtils.generate14CharacterUid(1, "P25", "L40", 2030, 8, 25, 14, 45, 10);
        assertEquals(14, uid.length());
        assertFalse(uid.contains("#"));

        Map<String, Object> decoded = StringUtils.decode14CharacterUid(uid);
        assertNotNull(decoded);
        assertEquals(1, decoded.get("version"));
        assertEquals("P25", decoded.get("plant"));
        assertEquals("L40", decoded.get("line"));
        assertEquals(2030, decoded.get("year"));
        assertEquals(8, decoded.get("month"));
        assertEquals(25, decoded.get("date"));
        assertEquals(14, decoded.get("hour"));
        assertEquals(45, decoded.get("minute"));
        assertEquals(10, decoded.get("second"));
        assertEquals(5, ((String) decoded.get("random")).length());

        assertTrue(StringUtils.isValidUID(uid));
    }

    @Test
    public void testInvalidUidRejection() {
        assertFalse(StringUtils.isValidUID(null));
        assertFalse(StringUtils.isValidUID(""));
        assertFalse(StringUtils.isValidUID("123")); // wrong length
        assertFalse(StringUtils.isValidUID("1ABQJFK#A92XYZ")); // contains '#'
        assertFalse(StringUtils.isValidUID("1ABQJFK A92XYZ")); // contains space
    }
}
