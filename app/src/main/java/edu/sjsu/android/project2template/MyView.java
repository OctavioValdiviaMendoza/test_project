package edu.sjsu.android.project2template;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.hardware.SensorEvent;
import android.view.Display;
import android.view.View;

public class MyView extends View implements ListenerAdapter {
    private final int BALL_SIZE = 300; // Update the ball size as needed
    private Particle particle;
    private Bitmap ball;
    private float x, y;
    private long timestamp;
    private float horizontalBound, verticalBound;
    private Display display; // for getting the current rotation
    private Paint paint; // may need to "draw" your name

    /**
     * Construct a my view object that displays a basketball field
     * and a ball moving based on accelerometer data.
     *
     * @param context the context that hold the view.
     */
    public MyView(Context context) {
        super(context);
        /* TODO 1:
            1) Set the field drawable resource as the background.
            2) Initialize the ball Bitmap object.
            3) Scale the ball Bitmap to the ball size
            4) Initialize all other given variables (display, particle, etc.)
        */
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        /* TODO 2:
         1) Set x, y, and timestamp values based on the sensor data.
         Remember to interpret the data based on different orientations (0, 90, 180, 270) of the screen.
         Lesson 8 page 17 gives the pseudocode for rotation 0 and 90 as examples.
         2) Call the invalidate method to redraw the view.
        */
    }
    /* TODO 3: Override the superclass (View) method to calculate horizontalBound & verticalBound.
        The bounds are the distances between the edges of the ball
        (assuming the ball is at the center of the screen) and the edges of the screen.
     */

    /* TODO 4: Override the superclass (View) method to draw the view.
    1) Use the methods in the Particle class and appropriate variables
    to update the Particle object’s mPosX and mPosY.
    2) Draw the ball Bitmap object so it will originally from the center of the screen
    and move based on the Particle object's mPosX/mPoxY (always moves "down")
    3) Draw your name somewhere on the screen (be sure it's easy to see).
     */
}