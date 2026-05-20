package com.example.myapplication;

import android.content.Context;
import android.opengl.GLSurfaceView;

public class MyGLSurfaceView extends GLSurfaceView {

    private SquareRenderer renderer;

    public MyGLSurfaceView(Context context) {
        super(context);

        setEGLContextClientVersion(1);

        renderer = new SquareRenderer();
        setRenderer(renderer);

        setRenderMode(RENDERMODE_CONTINUOUSLY);
    }
}