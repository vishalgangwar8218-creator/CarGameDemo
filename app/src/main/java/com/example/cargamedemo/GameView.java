package com.example.cargamedemo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

import java.util.Random;

public class GameView extends SurfaceView implements Runnable
{
    private Thread thread;
    private boolean isPlaying, isGameOver=false;
    private int screenX,screenY,score = 0;
    private Paint paint;
    private Car playerCar;
    private Obstacle[] obstacles;
    private Random random;
    private SurfaceHolder holder;

    public GameView(Context context) {
        super(context);
        init();
    }

    public GameView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(); // same setup method call
    }

    private void init() {
        holder = getHolder();
        paint = new Paint();
        random = new Random();

        playerCar = new Car(
                Bitmap.createScaledBitmap(
                        BitmapFactory.decodeResource(getResources(), R.drawable.car),
                        200, 300,
                        false
                ),
                500,
                1600
        );

        obstacles = new Obstacle[3];

        for (int i = 0; i < obstacles.length; i++) {
            obstacles[i] = new Obstacle(
                    Bitmap.createScaledBitmap(
                            BitmapFactory.decodeResource(getResources(), R.drawable.obstacle),
                            150, 250,
                            false
                    ),
                    random.nextInt(800),
                    -random.nextInt(1000)
            );
        }

    }

    @Override
    public void run() {
        while (isPlaying){
            update();
            draw();
            control();
        }
    }
    private void update(){
        for (Obstacle ob : obstacles){
            ob.y +=10;
            if (ob.y>getHeight()){
                ob.y=-200;
                ob.x=random.nextInt(getWidth() - ob.bitmap.getWidth());
                score++;
            }
            if (playerCar.x < ob.x + ob.bitmap.getWidth() && playerCar.x + playerCar.bitmap.getWidth() > ob.x &&
                playerCar.y < ob.y + ob.bitmap.getHeight() && playerCar.y + playerCar.bitmap.getHeight() > ob.y){
                isGameOver=true;
                isPlaying=false;
            }
        }
    }
    private void draw(){
        if (holder.getSurface().isValid()){
            Canvas canvas=holder.lockCanvas();
            canvas.drawColor(0xFF000000);
            paint.setTextSize(50);
            paint.setColor(0xFFFFFFFF);
            canvas.drawText("Score" + score, 50, 80 ,paint);

            canvas.drawBitmap(playerCar.bitmap,playerCar.x,playerCar.y,paint);

            for (Obstacle ob : obstacles){
                canvas.drawBitmap(ob.bitmap,ob.x,ob.y,paint);
            }
            if (isGameOver){
                paint.setTextSize(100);
                paint.setColor(0xFFFF4444);
                canvas.drawText("Game Over:",getWidth()/4,getHeight()/2,paint);
            }
            holder.unlockCanvasAndPost(canvas);
        }
    }
    private void control(){
        try {
            Thread.sleep(30);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    public void pause(){
        isPlaying=false;
        if (thread != null) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    public void resume(){
        isPlaying=true;
        thread= new Thread(this);
        thread.start();
    }
    public boolean onTouchEvent(MotionEvent event){
        if (!isGameOver){
            if (event.getX() < getWidth()/2)
                playerCar.x -=50;
            else
                playerCar.x +=50;

            if (playerCar.x < 0)
                playerCar.x = 0;

            if (playerCar.x > getWidth() - playerCar.bitmap.getWidth())
                playerCar.x = getWidth() - playerCar.bitmap.getWidth();
        }
        return true;
    }
}
