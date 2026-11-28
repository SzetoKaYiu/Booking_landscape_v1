package com.example.booking_landscape;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ManagerHomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manager_home);

        BottomNavHelper.setup(this);

        bindRoomButton(R.id.btnRoom1, "Room 1", "Occupied");
        bindRoomButton(R.id.btnRoom2, "Room 2", "Available");
        bindRoomButton(R.id.btnRoom3, "Room 3", "Available");
        bindRoomButton(R.id.btnRoom4, "Room 4", "Available");
        bindRoomButton(R.id.btnRoom5, "Room 5", "Available");
        bindRoomButton(R.id.btnSeminar1, "Seminar 1", "Occupied");
        bindRoomButton(R.id.btnSeminar2, "Seminar 2", "Occupied");
    }

    private void bindRoomButton(int buttonId, String roomName, String status) {
        Button button = findViewById(buttonId);
        if (button != null) {
            button.setOnClickListener(v -> {
                Intent intent = new Intent(this, RoomActionActivity.class);
                intent.putExtra("room_name", roomName);
                intent.putExtra("room_status", status);
                startActivity(intent);
            });
        }
    }
}