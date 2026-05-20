package com.example.myapplication;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

import android.opengl.GLSurfaceView;

public class SquareRenderer implements GLSurfaceView.Renderer {

    private Square square;

    private float t = 0;

    public SquareRenderer() {
        square = new Square();
    }

    @Override
    public void onSurfaceCreated(GL10 gl, EGLConfig config) {

        gl.glClearColor(0f, 0f, 0f, 1f);

        // ❗ IMPORTANT
        gl.glDisable(GL10.GL_DEPTH_TEST);

        gl.glEnable(GL10.GL_BLEND);

        // blending corect pentru alpha
        gl.glBlendFunc(GL10.GL_SRC_ALPHA, GL10.GL_ONE_MINUS_SRC_ALPHA);
    }

    @Override
    public void onSurfaceChanged(GL10 gl, int w, int h) {

        gl.glViewport(0, 0, w, h);

        gl.glMatrixMode(GL10.GL_PROJECTION);
        gl.glLoadIdentity();

        float ratio = (float) w / h;
        gl.glFrustumf(-ratio, ratio, -1, 1, 3, 10);

        gl.glMatrixMode(GL10.GL_MODELVIEW);
    }

    @Override
    public void onDrawFrame(GL10 gl) {

        gl.glClear(GL10.GL_COLOR_BUFFER_BIT);

        // 🔵 BLUE (background square)
        gl.glLoadIdentity();
        gl.glTranslatef(0f, (float)Math.sin(t), -4f);
        gl.glColor4f(0f, 0f, 1f, 1f);
        square.draw(gl);

        // 🔴 RED (front square with alpha)
        gl.glLoadIdentity();
        gl.glTranslatef(0.3f, 0f, -3.8f);
        gl.glColor4f(1f, 0f, 0f, 0.5f);

        square.draw(gl);

        t += 0.05f;
    }
}