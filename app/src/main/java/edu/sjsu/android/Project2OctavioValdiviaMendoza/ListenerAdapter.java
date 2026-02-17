package edu.sjsu.android.Project2OctavioValdiviaMendoza;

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