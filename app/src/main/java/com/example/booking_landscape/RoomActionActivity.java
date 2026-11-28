package com.example.booking_landscape;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class RoomActionActivity extends AppCompatActivity {

    private String roomName;
    private String roomStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room_action);
// Set up bottom navigation bar
        BottomNavHelper.setup(this);
// Get room info passed from ManagerHomeActivity
        roomName = getIntent().getStringExtra("room_name");
        roomStatus = getIntent().getStringExtra("room_status");

        bindActionButton(R.id.btnBookForSelf, "Book For Self");
        bindActionButton(R.id.btnBookForEmployee, "Book For Employee");
        bindActionButton(R.id.btnUrgentOverride, "Urgent Override");
    }

    private void bindActionButton(int buttonId, String bookingMode) {
        Button button = findViewById(buttonId);
        if (button != null) {
            button.setOnClickListener(v -> {
                Intent intent = new Intent(this, BookDetailActivity.class);
                intent.putExtra("room_name", roomName);
                intent.putExtra("room_status", roomStatus);
                intent.putExtra("booking_mode", bookingMode);
                startActivity(intent);
            });
        }
    }
}