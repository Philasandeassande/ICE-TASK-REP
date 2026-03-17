package com.example.myapplication

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            in

        // GET UI COMPONENTS
        VAL ClickMeButton = FindViewById<Button>(R.id.calculateButton)
        val welcomeTextView =findViewById<Text>(R.id.resultTextView)
        val nameEditText = findViewById<EditText>(R.id.nameEditText)
        val ageEditText = findViewById<EditText>(R.id.ageEditText)

        //Button click event
        clickMeButton.setOnClickListener {
        }

        // Input from user
        welcomeTextView.text = "welcome $name! you were born in $yearOfBirth"

        <?xml version="1.0" encoding="utf-8"?>
        <LinearLayout
           Xmlns:android="http://schemas.android.com/apk/res/android"
           android:

        <EditText
            android:id="@+id/ageEditText"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="enter your age"
            android:inputType="number"/>

         <Button
            android:id="@+id/checkButton"
            android:layout_width="match_parent"
            android:layout_height+"wrap_content"
            android:text=|"check age"/>

          <Textview
            android:id="@+id/resultTextView"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:textsize="18sp"
            android:paddingTop="20dp"/>


            

































        }

