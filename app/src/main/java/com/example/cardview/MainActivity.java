package com.example.cardview;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.sharedpreferences.R;

public class MainActivity extends AppCompatActivity {

    EditText editTextName;
    EditText editTextMultiLine;
    Button counter;
    CheckBox checkBox;

    int count = 0;
    String name,message;
    boolean checked;
    SharedPreferences sharedPreferences;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            editTextName = findViewById(R.id.editName);
            editTextMultiLine = findViewById(R.id.editTextMultiLine);
            counter = findViewById(R.id.btn);
            checkBox = findViewById(R.id.chkBox);

            counter.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    count += 1;
                    counter.setText(String.valueOf(count));
                }
            });

            retrieveData();
            return insets;
        });
    }

    private void retrieveData() {
        sharedPreferences = getSharedPreferences("saveData",Context.MODE_PRIVATE);
        name = sharedPreferences.getString("name",null );
        message = sharedPreferences.getString("message",null );
        count = sharedPreferences.getInt("count",0 );
        checked = sharedPreferences.getBoolean("bool",false );
        editTextName.setText(name);
        editTextMultiLine.setText(message);
        counter.setText("" + count);
        if(checked){
            checkBox.setChecked(true);
        }else{
            checkBox.setChecked(false);
        }
    }

    @Override
    protected void onPause() {
        //when we switch from onCreate to onPause data should be stored in the local memory.
        saveData();
        super.onPause();
    }

    public void saveData(){
        //creating the object of the shared Preference class and mode should be private to that application's local memory so that no other app can access it.
        sharedPreferences = getSharedPreferences("saveData", Context.MODE_PRIVATE);
        name = editTextName.getText().toString();
        message = editTextMultiLine.getText().toString();
        if (checkBox.isChecked()){
//            mohsin how are you and i hope yu are going well in yur life and having an awesome life and everything is going well in your life.
            checked = true;
        }else{
            checked = false;
        }

        //saving in the local memory in the form of key values pairs.
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("name",name);
        editor.putString("message",message);
        editor.putInt("count",count);
        editor.putBoolean("bool",checked);
        //essential to commit, if not data will not be saved in local memory
        editor.commit();
        Toast.makeText(getApplicationContext(),"Data is saved",Toast.LENGTH_LONG).show();
    }
}