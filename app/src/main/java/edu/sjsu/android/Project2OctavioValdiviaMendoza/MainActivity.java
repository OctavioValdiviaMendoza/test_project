package edu.sjsu.android.Project2OctavioValdiviaMendoza;

import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;

import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import edu.sjsu.android.Project2OctavioValdiviaMendoza.R;

public class MainActivity extends AppCompatActivity {

    private Sensor sensor;
    private SensorManager manager;
    private MyView myView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        /* TODO 1:
            Initialize the SensorManager object and the Sensor object (type is accelerometer).
            If the accelerometer doesn’t exist, toast a message and stop the method.
            DONEEEEEEE
         */
        manager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        sensor = manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        if (sensor == null){
            Toast.makeText(this,"No accelerometer found!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Setup UI in MainActivity instead of in activity_main.xml
        FrameLayout root = new FrameLayout(this);
        /* TODO 3:
            Initialize the MyView object by passing in “this” as Activity is a subclass of Context.
            Call addView from root to add myView to the root.
         */
        myView = new MyView(this);  //before adding button add myview as background
        root.addView(myView);
        root.addView(getButton());
        setContentView(root);
    }

    /* TODO 2:
        Register and unregister the listener
        in appropriate Activity lifecycle methods
        DONEEEE
     */

    @Override
    protected void onStart(){
        super.onStart();
        if(sensor != null) {
            manager.registerListener(myView, sensor, SensorManager.SENSOR_DELAY_GAME);
        }
    }
    @Override
    protected void onStop(){
        super.onStop();
        if(sensor != null){
            manager.unregisterListener(myView);
        }
    }
    private Button getButton() {
        Button button = new Button(this);
        // By default, the size will be match_parent,
        // so need to set it to wrap_content when needed
        LayoutParams buttonParams = new LayoutParams(WRAP_CONTENT, WRAP_CONTENT);
        button.setLayoutParams(buttonParams);

         //TODO 4:
       // 1) Set the button text as your name

        //2) Attach uninstall method to the button.


        button.setText(R.string.my_name);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                uninstall();
            }
        });


        return button;
    }

    private void uninstall() {
        Intent delete = new Intent(Intent.ACTION_DELETE,
                Uri.parse("package:" + getPackageName()));
        startActivity(delete);
    }


}