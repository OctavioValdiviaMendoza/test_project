package edu.sjsu.android.Project2OctavioValdiviaMendoza;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.hardware.SensorEvent;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.Surface;
import android.view.View;

import androidx.annotation.NonNull;

import edu.sjsu.android.Project2OctavioValdiviaMendoza.R;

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
        display = ((DisplayManager)context.getSystemService(Context.DISPLAY_SERVICE))
                .getDisplay(Display.DEFAULT_DISPLAY);


        /* TODO 1.2 - Custom view related:
            1) Set the field drawable resource as the background.
            2) Initialize the ball Bitmap object.
            3) Scale the ball Bitmap to the ball size
            4) Initialize the particle object

        */
        setBackgroundResource(R.drawable.basketball_court);
        ball = BitmapFactory.decodeResource(getResources(), R.drawable.ball);
        ball = Bitmap.createScaledBitmap(ball, BALL_SIZE, BALL_SIZE,false);
        particle = new Particle();
        // Initialize the bounds so that all variables are intialized
        horizontalBound = 0f;
        verticalBound = 0f;


    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        // Get sensor data
        float x = -event.values[0];
        float y = event.values[1];
        long timestamp = event.timestamp;

        /* TODO 2:
             Update x and y based on other orientations (90, 180, 270) of the screen
              8 page 17 gives the pseudocode for rotation 0 and 90 as examples.
        */
        int rotation = display.getRotation();
        if (rotation == Surface.ROTATION_90){
            x = -event.values[1];
            y = event.values[0];
        }
        else if (rotation == Surface.ROTATION_180){
            x= -event.values[0];
            y= -event.values[1];
        }
        else if (rotation == Surface.ROTATION_270){
            x= event.values[1];
            y = -event.values[0];
        }
        //FIGURE OUT x and y for 270 it is the exact opposite than 90 just negate x and y


        // update ball position
        particle.updatePosition(x, y, timestamp);
        particle.resolveCollisionWithBounds(horizontalBound, verticalBound);
        invalidate();
    }
    /* TODO 3: Override the superclass (View) method to calculate horizontalBound & verticalBound.
        The bounds are the distances between the edges of the ball
        (assuming the ball is at the center of the screen) and the edges of the screen.
     */
    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh){
        super.onSizeChanged(w, h, oldw,oldh);
        //Assuming ball is at center
        //bounds are between edges of the ball and edges of the screen
        horizontalBound =(w- BALL_SIZE) / 2f;
        // TODO: similarly calucalte Vertical Bound
        verticalBound = (h-BALL_SIZE)/2f;

    }

    /* TODO 4: Override the superclass (View) method to draw the view.
        Draw the ball Bitmap object so it will originally from the center of the screen
        and move based on the Particle object's mPosX/mPoxY (always moves "down")
     */
    @Override
    protected void onDraw(@NonNull Canvas canvas){
        super.onDraw(canvas);
        canvas.drawBitmap(ball, horizontalBound + particle.mPosX, verticalBound - particle.mPosY, null);


    }

}