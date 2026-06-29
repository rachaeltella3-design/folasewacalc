package com.example.calculator;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import org.mariuszgromada.math.mxparser.Expression;

public class ScientificFragment extends Fragment {

    private String expression = "";

    interface MathFunc { double apply(double x); }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_scientific, container, false);

        TextView display = view.findViewById(R.id.tvDisplay);
        TextView exprView = view.findViewById(R.id.tvExpression);

        // Number buttons
        int[] numIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};
        for (int i = 0; i < numIds.length; i++) {
            final String num = String.valueOf(i);
            view.findViewById(numIds[i]).setOnClickListener(v -> {
                expression += num;
                display.setText(expression);
            });
        }
        view.findViewById(R.id.btnAdd).setOnClickListener(v -> { expression += "+"; display.setText(expression); });
        view.findViewById(R.id.btnSub).setOnClickListener(v -> { expression += "-"; display.setText(expression); });
        view.findViewById(R.id.btnMul).setOnClickListener(v -> { expression += "*"; display.setText(expression); });
        view.findViewById(R.id.btnDiv).setOnClickListener(v -> { expression += "/"; display.setText(expression); });
        view.findViewById(R.id.btnDot).setOnClickListener(v -> { expression += "."; display.setText(expression); });
        view.findViewById(R.id.btnLParen).setOnClickListener(v -> { expression += "("; display.setText(expression); });
        view.findViewById(R.id.btnRParen).setOnClickListener(v -> { expression += ")"; display.setText(expression); });

        // Power button - appends ^ for expressions like 2^3
        view.findViewById(R.id.btnPow).setOnClickListener(v -> {
            expression += "^";
            display.setText(expression);
        });

        // Constants
        view.findViewById(R.id.btnPi).setOnClickListener(v -> {
            expression += String.valueOf(Math.PI);
            display.setText(expression);
        });
        view.findViewById(R.id.btnE).setOnClickListener(v -> {
            expression += String.valueOf(Math.E);
            display.setText(expression);
        });

        // Scientific functions - calculate immediately on current value
        view.findViewById(R.id.btnSin).setOnClickListener(v ->
                applyFunc(display, exprView, "sin", x -> Math.sin(Math.toRadians(x))));
        view.findViewById(R.id.btnCos).setOnClickListener(v ->
                applyFunc(display, exprView, "cos", x -> Math.cos(Math.toRadians(x))));
        view.findViewById(R.id.btnTan).setOnClickListener(v ->
                applyFunc(display, exprView, "tan", x -> Math.tan(Math.toRadians(x))));
        view.findViewById(R.id.btnLog).setOnClickListener(v ->
                applyFunc(display, exprView, "log", x -> Math.log10(x)));
        view.findViewById(R.id.btnLn).setOnClickListener(v ->
                applyFunc(display, exprView, "ln", x -> Math.log(x)));
        view.findViewById(R.id.btnSqrt).setOnClickListener(v ->
                applyFunc(display, exprView, "√", x -> Math.sqrt(x)));
        view.findViewById(R.id.btnSquare).setOnClickListener(v ->
                applyFunc(display, exprView, "x²", x -> x * x));
        view.findViewById(R.id.btnInv).setOnClickListener(v ->
                applyFunc(display, exprView, "1/x", x -> 1.0 / x));
        view.findViewById(R.id.btnAbs).setOnClickListener(v ->
                applyFunc(display, exprView, "|x|", x -> Math.abs(x)));

        // Factorial
        view.findViewById(R.id.btnFact).setOnClickListener(v -> {
            try {
                int n = Integer.parseInt(expression.trim());
                long result = 1;
                for (int i = 1; i <= n; i++) result *= i;
                exprView.setText(expression + "!");
                expression = String.valueOf(result);
                display.setText(expression);
            } catch (Exception e) {
                display.setText("Error");
            }
        });
        // Clear
        view.findViewById(R.id.btnAC).setOnClickListener(v -> {
            expression = "";
            display.setText("0");
            exprView.setText("");
        });

        // Delete last character
        view.findViewById(R.id.btnDel).setOnClickListener(v -> {
            if (expression.length() > 0) {
                expression = expression.substring(0, expression.length() - 1);
                display.setText(expression.isEmpty() ? "0" : expression);
            }
        });

        // Equals - evaluate full expression
        view.findViewById(R.id.btnEqual).setOnClickListener(v -> {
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

        return view;
    }

    private void applyFunc(TextView display, TextView exprView, String name, MathFunc fn) {
        try {
            // First evaluate expression if it's a full expression, then apply function
            double input;
            if (expression.contains("+") || expression.contains("*")
                    || expression.contains("/") || expression.contains("^")) {
                Expression e = new Expression(expression);
                input = e.calculate();
            } else {
                input = Double.parseDouble(expression.trim());
            }
            double result = fn.apply(input);
            exprView.setText(name + "(" + expression + ")");
            expression = String.valueOf(result);
            display.setText(expression);
        } catch (Exception e) {
            display.setText("Error");
        }
    }
}

