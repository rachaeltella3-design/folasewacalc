package com.example.calculator;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import java.util.*;

public class StatsMatrixFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_stats_matrix, container, false);

        EditText input = view.findViewById(R.id.etNumbers);
        TextView result = view.findViewById(R.id.tvStatsResult);
        TextView matResult = view.findViewById(R.id.tvMatrixResult);

        view.findViewById(R.id.btnMean).setOnClickListener(v -> {
            try {
                double[] nums = getNumbers(input);
                result.setText("Mean: " + average(nums));
            } catch (Exception e) { result.setText("Invalid input"); }
        });

        view.findViewById(R.id.btnMedian).setOnClickListener(v -> {
            try {
                double[] nums = getNumbers(input);
                Arrays.sort(nums);
                int mid = nums.length / 2;
                double median = nums.length % 2 == 0
                        ? (nums[mid-1] + nums[mid]) / 2.0 : nums[mid];
                result.setText("Median: " + median);
            } catch (Exception e) { result.setText("Invalid input"); }
        });

        view.findViewById(R.id.btnMode).setOnClickListener(v -> {
            try {
                double[] nums = getNumbers(input);
                Map<Double, Integer> freq = new HashMap<>();
                for (double n : nums) freq.put(n, freq.getOrDefault(n, 0) + 1);
                int max = Collections.max(freq.values());
                List<Double> modes = new ArrayList<>();
                for (Map.Entry<Double, Integer> entry : freq.entrySet())
                    if (entry.getValue() == max) modes.add(entry.getKey());
                result.setText("Mode: " + modes);
            } catch (Exception e) { result.setText("Invalid input"); }
        });

        view.findViewById(R.id.btnStdDev).setOnClickListener(v -> {
            try {
                double[] nums = getNumbers(input);
                double avg = average(nums);
                double variance = 0;
                for (double n : nums) variance += Math.pow(n - avg, 2);
                result.setText("Variance: " + (variance / nums.length));
            } catch (Exception e) { result.setText("Invalid input"); }
        });

        view.findViewById(R.id.btnRange).setOnClickListener(v -> {
            try {
                double[] nums = getNumbers(input);
                Arrays.sort(nums);
                result.setText("Range: " + (nums[nums.length-1] - nums[0]));
            } catch (Exception e) { result.setText("Invalid input"); }
        });

        view.findViewById(R.id.btnMin).setOnClickListener(v -> {
            try {
                double[] nums = getNumbers(input);
                Arrays.sort(nums);
                result.setText("Min: " + nums[0]);
            } catch (Exception e) { result.setText("Invalid input"); }
        });

        view.findViewById(R.id.btnMax).setOnClickListener(v -> {
            try {
                double[] nums = getNumbers(input);
                Arrays.sort(nums);
                result.setText("Max: " + nums[nums.length-1]);
            } catch (Exception e) { result.setText("Invalid input"); }
        });

        view.findViewById(R.id.btnSum).setOnClickListener(v -> {
            try {
                double[] nums = getNumbers(input);
                double sum = 0;
                for (double n : nums) sum += n;
                result.setText("Sum: " + sum);
            } catch (Exception e) { result.setText("Invalid input"); }
        });

        // MATRIX
        view.findViewById(R.id.btnMatAdd).setOnClickListener(v -> {
            try {
                double[][] a = getMatrix(view, true);
                double[][] b = getMatrix(view, false);
                double[][] r = new double[2][2];
                for (int i=0;i<2;i++) for (int j=0;j<2;j++) r[i][j]=a[i][j]+b[i][j];
                matResult.setText("A + B =\n" + matToString(r));
            } catch (Exception e) { matResult.setText("Invalid input"); }
        });

        view.findViewById(R.id.btnMatSub).setOnClickListener(v -> {
            try {
                double[][] a = getMatrix(view, true);
                double[][] b = getMatrix(view, false);
                double[][] r = new double[2][2];
                for (int i=0;i<2;i++) for (int j=0;j<2;j++) r[i][j]=a[i][j]-b[i][j];
                matResult.setText("A - B =\n" + matToString(r));
            } catch (Exception e) { matResult.setText("Invalid input"); }
        });

        view.findViewById(R.id.btnMatMul).setOnClickListener(v -> {
            try {
                double[][] a = getMatrix(view, true);
                double[][] b = getMatrix(view, false);
                double[][] r = new double[2][2];
                for (int i=0;i<2;i++) for (int j=0;j<2;j++)
                    r[i][j] = a[i][0]*b[0][j] + a[i][1]*b[1][j];
                matResult.setText("A × B =\n" + matToString(r));
            } catch (Exception e) { matResult.setText("Invalid input"); }
        });

        view.findViewById(R.id.btnDetA).setOnClickListener(v -> {
            try {
                matResult.setText("det(A) = " + det(getMatrix(view, true)));
            } catch (Exception e) { matResult.setText("Invalid input"); }
        });

        view.findViewById(R.id.btnDetB).setOnClickListener(v -> {
            try {
                matResult.setText("det(B) = " + det(getMatrix(view, false)));
            } catch (Exception e) { matResult.setText("Invalid input"); }
        });

        view.findViewById(R.id.btnTransA).setOnClickListener(v -> {
            try {
                double[][] a = getMatrix(view, true);
                double[][] r = new double[2][2];
                for (int i=0;i<2;i++) for (int j=0;j<2;j++) r[i][j]=a[j][i];
                matResult.setText("Transpose A =\n" + matToString(r));
            } catch (Exception e) { matResult.setText("Invalid input"); }
        });
        return view;
    }

    private double[] getNumbers(EditText input) {
        String[] parts = input.getText().toString().split(",");
        double[] nums = new double[parts.length];
        for (int i = 0; i < parts.length; i++)
            nums[i] = Double.parseDouble(parts[i].trim());
        return nums;
    }

    private double average(double[] nums) {
        double sum = 0;
        for (double n : nums) sum += n;
        return sum / nums.length;
    }

    private double[][] getMatrix(View view, boolean isA) {
        int[][] ids = isA
                ? new int[][]{{R.id.a11, R.id.a12}, {R.id.a21, R.id.a22}}
                : new int[][]{{R.id.b11, R.id.b12}, {R.id.b21, R.id.b22}};
        double[][] m = new double[2][2];
        for (int i=0;i<2;i++) for (int j=0;j<2;j++) {
            String val = ((EditText) view.findViewById(ids[i][j])).getText().toString();
            m[i][j] = val.isEmpty() ? 0 : Double.parseDouble(val);
        }
        return m;
    }

    private double det(double[][] m) {
        return m[0][0]*m[1][1] - m[0][1]*m[1][0];
    }

    private String matToString(double[][] m) {
        return "[ " + m[0][0] + "  " + m[0][1] + " ]\n"
                + "[ " + m[1][0] + "  " + m[1][1] + " ]";
    }
}