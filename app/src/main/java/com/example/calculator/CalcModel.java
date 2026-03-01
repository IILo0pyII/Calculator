package com.example.calculator;

public class CalcModel {
    private String displayValue = "0";

    private double firstOp = 0;
    private String operator = "";
    private boolean waitForSecOp = false;

    public String getDisplayValue() {
        return displayValue;
    }

    public void getInput(String input) {
        // Error state
        if (displayValue.equals("Error")) {
            if (input.equals("C")) {
                displayValue = "0";
            } else {
                displayValue = "0";
                getInput(input);
            }
            return;
        }

        // Clear
        if (input.equals("C")) {
            displayValue = "0";
            firstOp = 0;
            operator = "";
            waitForSecOp = false;
            return;
        }

        // Digits
        if (input.matches("[0-9]")) {
            if (waitForSecOp) {
                displayValue = input;
                waitForSecOp = false;
            } else if (displayValue.equals("0")) {
                displayValue = input;
            } else {
                displayValue += input;
            }
            return;
        }

        // Decimal
        if (input.equals(".")) {
            if (!displayValue.contains(".")) {
                displayValue += ".";
            }
            return;
        }

        // Operators
        if (input.equals("+") || input.equals("-") || input.equals("×") || input.equals("÷")) {
            double inputValue = Double.parseDouble(displayValue);

            if (!operator.isEmpty() && !waitForSecOp) {
                switch (operator) {
                    case "+":
                        firstOp += inputValue;
                        break;
                    case "-":
                        firstOp -= inputValue;
                        break;
                    case "×":
                        firstOp *= inputValue;
                        break;
                    case "÷":
                        if (inputValue == 0) {
                            displayValue = "Error";
                            operator = "";
                            return;
                        }
                        firstOp /= inputValue;
                        break;
                }

                if (firstOp == (long) firstOp) {
                    displayValue = String.valueOf((long) firstOp);
                } else {
                    displayValue = String.valueOf(firstOp);
                }
            } else {
                firstOp = inputValue;
            }

            operator = input;
            waitForSecOp = true;
            return;
        }

        // Equals
        if (input.equals("=")) {
            double secondOp = Double.parseDouble(displayValue);
            double result = 0;

            switch (operator) {
                case "+":
                    result = firstOp + secondOp;
                    break;
                case "-":
                    result = firstOp - secondOp;
                    break;
                case "×":
                    result = firstOp * secondOp;
                    break;
                case "÷":
                    if (secondOp == 0) {
                        displayValue = "Error";
                        operator = "";
                        waitForSecOp = false;
                        return;
                    }
                    result = firstOp / secondOp;
                    break;
            }

            if (result == (long) result) {
                displayValue = String.valueOf((long) result);
            } else {
                displayValue = String.valueOf(result);
            }

            operator = "";
            waitForSecOp = false;
        }
    }
}
