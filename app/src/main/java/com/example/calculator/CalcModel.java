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

        // ± sign
        if (input.equals("±")) {
            if (displayValue.equals(0)) {
                return;
            }

            if (displayValue.startsWith("-")) {
                displayValue = displayValue.substring(1);
            } else {
                displayValue = "-" + displayValue;
            }
            return;
        }

        // Percent
        if (input.equals("%")) {
            double currentValue = Double.parseDouble(displayValue);

            if (!operator.isEmpty()) {
                if (operator.equals("+") || operator.equals("-")) {
                    currentValue = (firstOp * currentValue) / 100;
                }
                else if (operator.equals("×") || operator.equals("÷")) {
                    currentValue = currentValue / 100;
                }
            } else {
                currentValue = currentValue / 100;
            }

            if (currentValue == (long) currentValue) {
                displayValue = String.valueOf((long) currentValue);
            } else {
                displayValue = String.valueOf(currentValue);
            }

            waitForSecOp = false;

            return;
        }

        // Square Root
        if (input.equals("√")) {
            double value = Double.parseDouble(displayValue);

            if (value < 0) {
                displayValue = "Error";
                operator = "";
                waitForSecOp = false;
                return;
            }

            double result = Math.sqrt(value);

            if (result == (long) result) {
                displayValue = String.valueOf((long) result);
            } else {
                displayValue = String.valueOf(result);
            }

            waitForSecOp = false;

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

            firstOp = result;

            operator = "";
            waitForSecOp = false;
        }
    }
}
