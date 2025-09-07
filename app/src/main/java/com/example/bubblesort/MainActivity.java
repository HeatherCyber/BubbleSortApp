package com.example.bubblesort;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText inputField;
    private TextView inputArrayView;
    private TextView sortStepsView;
    private Button sortButton;
    private Button quitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI elements
        inputField = findViewById(R.id.inputField);
        inputArrayView = findViewById(R.id.inputArrayView);
        sortStepsView = findViewById(R.id.sortStepsView);
        sortButton = findViewById(R.id.sortButton);
        quitButton = findViewById(R.id.quitButton);

        // Sort button click event
        sortButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String inputText = inputField.getText().toString().trim();
                List<Integer> inputList = parseInput(inputText);  // Parse and validate input

                if (inputList != null) {
                    displayInputArray(inputList);  // Display the input array
                    List<String> sortingSteps = customSortWithSteps(inputList);  // Sort and capture intermediate steps
                    displaySortingSteps(sortingSteps);  // Display all sorting steps
                } else {
                    displayInvalidInput();  // Display "Invalid Input" and prompt for re-entry
                }
            }
        });

        // Quit button click event
        quitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Close the app
                finish();
                System.exit(0);
            }
        });
    }

    // Parse the input string into a list of integers
    List<Integer> parseInput(String input) {
        String[] inputArray = input.split("\\s+");
        if (inputArray.length < 3 || inputArray.length > 8) {
            return null; // Invalid length
        }
        List<Integer> intList = new ArrayList<>();
        for (String item : inputArray) {
            try {
                int number = Integer.parseInt(item);
                if (number < 0 || number > 9) {
                    return null;  // Invalid number
                }
                intList.add(number);
            } catch (NumberFormatException e) {
                return null;  // Invalid format
            }
        }
        return intList;
    }

    // Display the input array at the top
    private void displayInputArray(List<Integer> inputList) {
        StringBuilder inputArrayText = new StringBuilder("Input Array: ");
        for (int num : inputList) {
            inputArrayText.append(num).append(" ");
        }
        inputArrayView.setText(inputArrayText.toString().trim());
    }

    // Custom sorting algorithm with HTML-formatted steps and continuous underline
    List<String> customSortWithSteps(List<Integer> list) {
        List<String> steps = new ArrayList<>();
        int n = list.size();

        // Add the unsorted portion of the initial array
        steps.add(underlineList(list, 0, n - 1) + " [underlined: unsorted array under sorting]");


        // Start sorting from the last element moving towards the front
        for (int i = 0; i < n - 1; i++) {

            for (int j = n - 1; j > i; j--) {
                // Bold and underline the two numbers being compared
                steps.add(underlineTwoElements(list, j, j - 1));
                if (list.get(j) < list.get(j - 1)) {
                    // Swap elements
                    int temp = list.get(j);
                    list.set(j, list.get(j - 1));
                    list.set(j - 1, temp);
                }
            }
            // Mark the smallest element at the front with red bold
            steps.add(redBoldElement(list, i));
            steps.add("The " + (i + 1) + "th sorting iteration is ended.<br/><br/>");  // Line break between iterations

            if (i < n - 2) {
                steps.add(underlineList(list, i + 1, n - 1) + " [underlined: unsorted array under sorting]");
            }
        }

        // Final sorted array
        steps.add(redBoldElement(list, n - 1) + " [sorted array]");
        return steps;
    }

    // Display sorting steps with HTML rendering support
    private void displaySortingSteps(List<String> sortingSteps) {
        // Reset the text color to default before displaying valid input sorting steps
        sortStepsView.setTextColor(ContextCompat.getColor(this, R.color.black));  // Reset to default color
        StringBuilder sortingProcess = new StringBuilder();
        for (String step : sortingSteps) {
            sortingProcess.append(step).append("<br/>"); // Add HTML line break
        }
        sortStepsView.setText(Html.fromHtml(sortingProcess.toString(), Html.FROM_HTML_MODE_LEGACY));
    }

    // Helper method to underline only the unsorted portion of the array
    private String underlineList(List<Integer> list, int start, int end) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < list.size(); i++) {
            if (i >= start && i <= end) {
                // Underline the unsorted portion
                result.append("<u>").append(list.get(i));
                if (i < end) {
                    result.append("&nbsp;");  // Add a thin space for readability
                }
                result.append("</u>");
            } else {
                // Leave the sorted portion without underline
                result.append(list.get(i)).append(" ");
            }
        }

        return result.toString().trim();
    }

    // Helper method to underline, bold, and color the two elements being compared in black
    private String underlineTwoElements(List<Integer> list, int index1, int index2) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            if (i == index1 || i == index2) {
                // Bold, underline, and color the compared elements in black
                result.append("<u><b><font color='black'>").append(list.get(i)).append("</font></b></u> ");
            } else {
                result.append(list.get(i)).append(" ");
            }
        }
        return result.toString().trim();  // Return the formatted string
    }

    // Helper method to mark the element at the front in red and bold after each iteration
    private String redBoldElement(List<Integer> list, int boldIndex) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            if (i <= boldIndex) {
                result.append("<font color='red'><b>").append(list.get(i)).append("</b></font> ");
            } else {
                result.append(list.get(i)).append(" ");
            }
        }
        return result.toString().trim();
    }

    // Display "Invalid Input" in TextView and prompt user to try again
    private void displayInvalidInput() {
        sortStepsView.setTextColor(ContextCompat.getColor(this, R.color.red));
        sortStepsView.setText("Invalid Input. Please re-enter numbers between 0 and 9 (3 to 8 digits).");
        inputField.setText("");  // Clear the input field for re-entry
    }
}
