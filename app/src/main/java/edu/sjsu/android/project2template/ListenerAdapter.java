package edu.sjsu.android.project2template;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;

/**
 * An adapter of the SensorEventListener interface
 * to provides a default (empty) implementation for onAccuracyChanged.
 */
public interface ListenerAdapter extends SensorEventListener {
    @Override
    default void onAccuracyChanged(Sensor sensor, int accuracy) {

    }
}