package com.example.database;

import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.room.Insert;
import androidx.room.Room;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    EditText editText;
    Button button;
    TextView textView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        editText = findViewById(R.id.editTextText);
        button = findViewById(R.id.button);
        textView = findViewById(R.id.textView2);
        DB db =DB.getDatabase(this);
        UserDao userDao = db.userDao();
        LiveData<List<User>> users = userDao.getAll();
        users.observe(this, new Observer<List<User>>() {
            @Override
            public void onChanged(List<User> users) {
                textView.setText(users.toString());
            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                db.dataBaseWriteExecutor.execute(new Runnable() {
                    @Override
                    public void run() {
                        User user = new User(editText.getText().toString());
                        userDao.Insert(user);

                    }
                });





            }
        });


    }
}