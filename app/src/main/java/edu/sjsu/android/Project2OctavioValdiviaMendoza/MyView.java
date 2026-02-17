package edu.sjsu.android.Project2OctavioValdiviaMendoza;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.SensorEvent;
import android.view.Display;
import android.view.View;

public class MyView extends View implements ListenerAdapter {
    private final int BALL_SIZE = 300; // Update the ball size as needed
    private Particle particle;
    private Bitmap ball;
    private float horizontalBound, verticalBound;
    private Display display; // for getting the current rotation

    /**
     * Construct a my view object that displays a basketball field
     * and a ball moving based on accelerometer data.
     *
     * @param context the context that hold the view.
     */
    public MyView(Context context) {
        super(context);
        /* TODO 1.1 - Sensor related
            Initialize display object using the context object
         */

        /* TODO 1.2 - Custom view related:
            1) Set the field drawable resource as the background.
            2) Initialize the ball Bitmap object.
            3) Scale the ball Bitmap to the ball size
            4) Initialize the particle object
        */
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        // Get sensor data
        float x = event.values[0];
        float y = event.values[1];
        long timestamp = event.timestamp;

        /* TODO 2:
             Update x and y based on other orientations (90, 180, 270) of the screen
              8 page 17 gives the pseudocode for rotation 0 and 90 as examples.
        */

        // update ball position
        particle.updatePosition(x, y, timestamp);
        particle.resolveCollisionWithBounds(horizontalBound, verticalBound);
        invalidate();
    }
    /* TODO 3: Override the superclass (View) method to calculate horizontalBound & verticalBound.
        The bounds are the distances between the edges of the ball
        (assuming the ball is at the center of the screen) and the edges of the screen.
     */

    /* TODO 4: Override the superclass (View) method to draw the view.
        Draw the ball Bitmap object so it will originally from the center of the screen
        and move based on the Particle object's mPosX/mPoxY (always moves "down")
     */
}