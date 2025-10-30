package com.example.ac_sensoresmapas;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class SensorFragment extends Fragment {

    private TextView xCoor, yCoor, zCoor, estado, precision;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sensor, container, false);

        xCoor = view.findViewById(R.id.xcoor);
        yCoor = view.findViewById(R.id.ycoor);
        zCoor = view.findViewById(R.id.zcoor);
        estado = view.findViewById(R.id.estado);
        precision = view.findViewById(R.id.precision);

        return view;
    }

    public void updateSensorData(float x, float y, float z) {
        if (xCoor != null) {
            xCoor.setText(String.format("X: %.2f", x));
            yCoor.setText(String.format("Y: %.2f", y));
            zCoor.setText(String.format("Z: %.2f", z));
        }
    }

    public void updateEstado(String text) {
        if (estado != null) {
            estado.setText(text);
        }
    }

    public void updatePrecision(String text) {
        if (precision != null) {
            precision.setText(text);
        }
    }
}