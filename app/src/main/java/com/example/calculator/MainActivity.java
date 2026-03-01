package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.view.Gravity;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;

import com.example.calculator.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private CalcModel model;

    private static final int KEYS_HEIGHT = 4;
    private static final int KEYS_WIDTH = 5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        model = new CalcModel();

        initLayout();

    }

    private void initLayout() {
        ConstraintLayout layout = binding.main;
        CalculatorClickHandler click = new CalculatorClickHandler();

        TextView display = new TextView(this);
        display.setId(View.generateViewId());

        ConstraintLayout.LayoutParams params = new ConstraintLayout.LayoutParams(ConstraintLayout.LayoutParams.MATCH_CONSTRAINT, ConstraintLayout.LayoutParams.WRAP_CONTENT);

        display.setLayoutParams(params);

        display.setText("0");
        display.setTextSize(32f);
        display.setGravity(Gravity.END);
        display.setPadding(16, 16, 16, 16);

        layout.addView(display);

        ConstraintSet set = new ConstraintSet();
        set.clone(layout);

        set.connect(display.getId(), ConstraintSet.TOP, R.id.guideNorth, ConstraintSet.BOTTOM);
        set.connect(display.getId(), ConstraintSet.START, R.id.guideWest, ConstraintSet.START);
        set.connect(display.getId(), ConstraintSet.END, R.id.guideEast, ConstraintSet.END);

        set.setMargin(display.getId(), ConstraintSet.TOP, 16);

        int[][] horizontals = new int[KEYS_HEIGHT][KEYS_WIDTH];
        int[][] verticals = new int[KEYS_WIDTH][KEYS_HEIGHT];

        String[] buttonText = getResources().getStringArray(R.array.button_text);

        int index = 0;

        for (int row = 0; row < KEYS_HEIGHT; row++) {
            for (int column = 0; column < KEYS_WIDTH; column++) {

                Button button = new Button(this);
                int id = View.generateViewId();
                button.setId(id);

                params = new ConstraintLayout.LayoutParams(0, 0);

                button.setLayoutParams(params);

                button.setText(buttonText[index]);

                button.setTag(buttonText[index]);
                button.setOnClickListener(click);

                layout.addView(button);

                horizontals[row][column] = id;
                verticals[column][row] = id;

                index++;
            }
        }

        for(int column = 0; column < KEYS_WIDTH; column++) {
            set.connect(horizontals[0][column], ConstraintSet.TOP, display.getId(), ConstraintSet.BOTTOM);
        }

        for (int row = 1; row < KEYS_HEIGHT; row++) {
            for (int column = 0; column < KEYS_WIDTH; column++) {
                set.connect(horizontals[row][column], ConstraintSet.TOP, horizontals[row - 1][column], ConstraintSet.BOTTOM);
            }
        }

        // Horizontal Chains
        for (int row = 0; row < KEYS_HEIGHT; row++) {
            set.createHorizontalChain(R.id.guideWest, ConstraintSet.LEFT, R.id.guideEast, ConstraintSet.RIGHT, horizontals[row], null, ConstraintSet.CHAIN_SPREAD);
        }

        // Vertical Chains
        for (int column = 0; column < KEYS_WIDTH; column++) {
            set.createVerticalChain(display.getId(), ConstraintSet.BOTTOM, R.id.guideSouth, ConstraintSet.TOP, verticals[column], null, ConstraintSet.CHAIN_SPREAD);
        }

        set.applyTo(layout);
    }

    class CalculatorClickHandler implements View.OnClickListener {
        @Override
        public void onClick(View view) {
            String tag = view.getTag().toString();

            model.getInput(tag);
            updateDisplay();


        }
    }

    private void updateDisplay() {
        for (int i = 0; i < binding.main.getChildCount(); i++) {
            View child = binding.main.getChildAt(i);
            if (child instanceof TextView && !(child instanceof Button)) {
                ((TextView) child).setText(model.getDisplayValue());
                break;
            }
        }
    }
}