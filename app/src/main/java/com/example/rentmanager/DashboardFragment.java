package com.example.rentmanager;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import java.util.ArrayList;
import java.util.List;

public class DashboardFragment extends Fragment {

    private LineChart chart;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        chart = view.findViewById(R.id.lineChart);
        setupChart();
        loadDummyData();


        com.google.android.material.floatingactionbutton.FloatingActionButton fabAdd = view.findViewById(R.id.fabAdd);

        fabAdd.setOnClickListener(v -> {
            AddTransactionBottomSheet modal = new AddTransactionBottomSheet();
            modal.show(getParentFragmentManager(), "AddTransaction");
        });
    }

    private void setupChart() {
        chart.getDescription().setEnabled(false);
        chart.getAxisRight().setEnabled(false);
        chart.getAxisLeft().setTextColor(Color.parseColor("#94a3b8"));
        chart.getAxisLeft().setGridColor(Color.parseColor("#1AFFFFFF"));
        chart.getAxisLeft().setAxisLineColor(Color.TRANSPARENT);

        XAxis xAxis = chart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setTextColor(Color.parseColor("#94a3b8"));
        xAxis.setGridColor(Color.TRANSPARENT);
        xAxis.setAxisLineColor(Color.TRANSPARENT);
        chart.getLegend().setTextColor(Color.WHITE);
    }

    private void loadDummyData() {
        List<Entry> entries = new ArrayList<>();
        entries.add(new Entry(1, 12000f));
        entries.add(new Entry(2, 14500f));
        entries.add(new Entry(3, 11000f));
        entries.add(new Entry(4, 18000f));
        entries.add(new Entry(5, 16500f));
        entries.add(new Entry(6, 24500f));

        LineDataSet dataSet = new LineDataSet(entries, "Cash Flow");
        dataSet.setColor(Color.parseColor("#6366f1"));
        dataSet.setLineWidth(3f);
        dataSet.setDrawCircles(false);
        dataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
        dataSet.setDrawFilled(true);
        dataSet.setFillColor(Color.parseColor("#6366f1"));
        dataSet.setFillAlpha(50);
        dataSet.setDrawValues(false);

        chart.setData(new LineData(dataSet));
        chart.invalidate();
    }
}