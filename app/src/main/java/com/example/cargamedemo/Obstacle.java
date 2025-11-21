package com.example.cargamedemo;

import android.graphics.Bitmap;

public class Obstacle {
    Bitmap bitmap;
    int x,y;

    public Obstacle(Bitmap bitmap,int x,int y){
        this.bitmap=bitmap;
        this.x=x;
        this.y=y;
    }
}
