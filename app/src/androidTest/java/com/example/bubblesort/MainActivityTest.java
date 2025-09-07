package com.example.bubblesort;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;
import java.util.Arrays;
import java.util.List;

@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityScenarioRule = new ActivityScenarioRule<>(MainActivity.class);

    // Test: Valid input with 3-8 numbers in range 0-9
    @Test
    public void testValidInput() {
        activityScenarioRule.getScenario().onActivity(activity -> {
            List<Integer> expected = Arrays.asList(3, 6, 1, 8, 7);
            List<Integer> result = activity.parseInput("3 6 1 8 7");
            assertNotNull(result);
            assertEquals(expected, result);
        });
    }

    // Test: Invalid input (out-of-range number)
    @Test
    public void testInvalidInput_OutOfRange() {
        activityScenarioRule.getScenario().onActivity(activity -> {
            List<Integer> result = activity.parseInput("3 10 1 8 7");  // 10 is out of range
            assertNull(result);  // Expect null because the input contains an invalid number
        });
    }

    // Test: Invalid input (non-numeric values)
    @Test
    public void testInvalidInput_NonNumeric() {
        activityScenarioRule.getScenario().onActivity(activity -> {
            List<Integer> result = activity.parseInput("3 a 1 8 7");  // "a" is invalid
            assertNull(result);  // Expect null because the input contains a non-numeric value
        });
    }

    // Test: Empty input (no values provided)
    @Test
    public void testEmptyInput() {
        activityScenarioRule.getScenario().onActivity(activity -> {
            List<Integer> result = activity.parseInput("");
            assertNull(result);  // Expect null because input is empty
        });
    }

    // Test: Input too short (less than 3 digits)
    @Test
    public void testInputTooShort() {
        activityScenarioRule.getScenario().onActivity(activity -> {
            List<Integer> result = activity.parseInput("3 6");  // Less than 3 digits
            assertNull(result);  // Expect null because input is too short
        });
    }

    // Test: Input too long (more than 8 digits)
    @Test
    public void testInputTooLong() {
        activityScenarioRule.getScenario().onActivity(activity -> {
            List<Integer> result = activity.parseInput("3 6 1 8 7 5 4 2 9");  // More than 8 digits
            assertNull(result);  // Expect null because input is too long
        });
    }

    // Test: Valid input with duplicate numbers
    @Test
    public void testValidInputWithDuplicates() {
        activityScenarioRule.getScenario().onActivity(activity -> {
            List<Integer> expected = Arrays.asList(3, 6, 1, 3, 6);
            List<Integer> result = activity.parseInput("3 6 1 3 6");  // Duplicates are allowed
            assertNotNull(result);
            assertEquals(expected, result);
        });
    }

    // Test: Boundary case (3 digits, minimum valid length)
    @Test
    public void testBoundaryCase_MinLength() {
        activityScenarioRule.getScenario().onActivity(activity -> {
            List<Integer> expected = Arrays.asList(3, 6, 1);
            List<Integer> result = activity.parseInput("3 6 1");  // Minimum valid length (3 digits)
            assertNotNull(result);
            assertEquals(expected, result);
        });
    }

    // Test: Boundary case (8 digits, maximum valid length)
    @Test
    public void testBoundaryCase_MaxLength() {
        activityScenarioRule.getScenario().onActivity(activity -> {
            List<Integer> expected = Arrays.asList(3, 6, 1, 8, 7, 5, 4, 2);
            List<Integer> result = activity.parseInput("3 6 1 8 7 5 4 2");  // Maximum valid length (8 digits)
            assertNotNull(result);
            assertEquals(expected, result);
        });
    }

    // Test: Sorting valid input (check intermediate steps for valid sorting)
    @Test
    public void testSortingValidInput() {
        activityScenarioRule.getScenario().onActivity(activity -> {
            List<Integer> inputList = Arrays.asList(3, 6, 1, 8, 7);
            List<String> sortingSteps = activity.customSortWithSteps(inputList);
            assertNotNull(sortingSteps);
            assertFalse(sortingSteps.isEmpty());  // Ensure steps are captured
        });
    }
}
