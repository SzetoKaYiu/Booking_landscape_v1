package com.example.booking_landscape;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class BookingListActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_list);
        BottomNavHelper.setup(this);
    }
}