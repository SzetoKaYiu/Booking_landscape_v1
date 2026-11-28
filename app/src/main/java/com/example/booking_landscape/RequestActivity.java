package com.example.booking_landscape;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class RequestActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request);

// Set up bottom navigation bar
        BottomNavHelper.setup(this);
// Set up approve and reject buttons for each request
        bindActionButton(R.id.btnApprove1, "Ada", "Approved");
        bindActionButton(R.id.btnReject1, "Ada", "Rejected");

        bindActionButton(R.id.btnApprove2, "Jacky", "Approved");
        bindActionButton(R.id.btnReject2, "Jacky", "Rejected");

        bindActionButton(R.id.btnApprove3, "Zoe", "Approved");
        bindActionButton(R.id.btnReject3, "Zoe", "Rejected");
    }

    private void bindActionButton(int buttonId, String requester, String action) {
        Button button = findViewById(buttonId);
        if (button != null) {
            button.setOnClickListener(v -> {
                Intent intent = new Intent(this, BookingListActivity.class);
                intent.putExtra("request_requester", requester);
                intent.putExtra("request_action", action);
                startActivity(intent);
            });
        }
    }
}