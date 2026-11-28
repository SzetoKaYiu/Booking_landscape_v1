package com.example.booking_landscape;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class RoomActionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room_action);
        BottomNavHelper.setup(this);
    }
}