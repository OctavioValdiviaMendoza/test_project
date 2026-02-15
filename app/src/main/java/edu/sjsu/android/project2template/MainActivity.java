package edu.sjsu.android.project2template;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Sensor sensor;
    private SensorManager manager;
    private MyView myView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        /* TODO 1:
        1) Initialize the SensorManager object and the Sensor object (type is accelerometer).
        If the accelerometer doesn’t exist, toast a message and stop the method.
        2) Initialize the MyView object by passing in “this” as Activity is a subclass of Context.
        3) Set the content view to the MyView object.
         */
    }

    // TODO 2: Register and unregister the listener in appropriate Activity lifecycle methods
}