package com.example.customshapes

import android.graphics.*
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.ShapeDrawable
import android.graphics.drawable.shapes.OvalShape
import android.graphics.drawable.shapes.RectShape
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bitmap:Bitmap=Bitmap.createBitmap(
            600,
            1000,
            Bitmap.Config.ARGB_8888
        )
        val canvas= Canvas(bitmap)

        val rectangleShape=ShapeDrawable(RectShape())
        rectangleShape.setBounds(100, 100, 300, 300)
        rectangleShape.paint.color = Color.RED
        rectangleShape.draw(canvas)

        val circleShape=ShapeDrawable(OvalShape())
        circleShape.setBounds(200, 400, 400, 600)
        circleShape.paint.color = Color.GREEN
        circleShape.draw(canvas)
        // Triangle
        val trianglePaint = Paint()
        trianglePaint.color = Color.BLUE
        trianglePaint.style = Paint.Style.FILL

        val trianglePath = Path()
        trianglePath.moveTo(300f, 700f)
        trianglePath.lineTo(150f, 950f)
        trianglePath.lineTo(450f, 950f)
        trianglePath.close()

        canvas.drawPath(trianglePath, trianglePaint)

        val iv = findViewById<ImageView>(R.id.imageV)
        iv.background = BitmapDrawable(resources, bitmap)
    }
}