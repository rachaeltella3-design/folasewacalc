package com.example.calculator;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import org.mariuszgromada.math.mxparser.Expression;

public class NormalFragment extends Fragment {

    private String expression = "";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_normal, container, false);

        TextView display = view.findViewById(R.id.tvDisplay);
        TextView exprView = view.findViewById(R.id.tvExpression);

        int[] numIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};

        for (int i = 0; i < numIds.length; i++) {
            final String num = String.valueOf(i);
            View btn = view.findViewById(numIds[i]);
            if (btn != null) {
                btn.setOnClickListener(v -> {
                    expression += num;
                    display.setText(expression);
                });
            }
        }

        setupBtn(view, R.id.btnDot, ".", display);
        setupBtn(view, R.id.btnAdd, "+", display);
        setupBtn(view, R.id.btnSub, "-", display);
        setupBtn(view, R.id.btnMul, "*", display);
        setupBtn(view, R.id.btnDiv, "/", display);

        View btnAC = view.findViewById(R.id.btnAC);
        if (btnAC != null) {
            btnAC.setOnClickListener(v -> {
                expression = "";
                display.setText("0");
                exprView.setText("");
            });
        }

        View btnPercent = view.findViewById(R.id.btnPercent);
        if (btnPercent != null) {
            btnPercent.setOnClickListener(v -> {
                try {
                    Expression e = new Expression(expression + "/100");
                    double result = e.calculate();
                    expression = String.valueOf(result);
                    display.setText(expression);
                } catch (Exception e) {
                    display.setText("Error");
                }
            });
        }

        View btnNeg = view.findViewById(R.id.btnNeg);
        if (btnNeg != null) {
            btnNeg.setOnClickListener(v -> {
                try {
                    double val = Double.parseDouble(expression);
                    expression = String.valueOf(val * -1);
                    display.setText(expression);
                } catch (Exception e) {
                    display.setText("Error");
                }
            });
        }

        View btnEqual = view.findViewById(R.id.btnEqual);
        if (btnEqual != null) {
            btnEqual.setOnClickListener(v -> {
                try {
                    Expression e = new Expression(expression);
                    double result = e.calculate();
                    exprView.setText(expression);
                    expression = String.valueOf(result);
                    display.setText(expression);
                } catch (Exception e) {
                    display.setText("Error");
                }
            });
        }

        return view;
    }

    private void setupBtn(View view, int id, String val, TextView display) {
        View btn = view.findViewById(id);
        if (btn != null) {
            btn.setOnClickListener(v -> {
                expression += val;
                display.setText(expression);
            });
        }
    }
}
