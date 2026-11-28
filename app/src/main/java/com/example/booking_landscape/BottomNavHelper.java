package com.example.booking_landscape;

import android.app.Activity;
import android.content.Intent;
import android.widget.Button;

public class BottomNavHelper {

    public static void setup(Activity currentActivity) {
        Button btnBookingList = currentActivity.findViewById(R.id.btnNavBookingList);
        Button btnRequest = currentActivity.findViewById(R.id.btnNavRequest);
        Button btnLogout = currentActivity.findViewById(R.id.btnNavLogout);

        if (btnBookingList != null) {
            btnBookingList.setOnClickListener(v -> {
                if (!(currentActivity instanceof BookingListActivity)) {
                    currentActivity.startActivity(new Intent(currentActivity, BookingListActivity.class));
                }
            });
        }

        if (btnRequest != null) {
            btnRequest.setOnClickListener(v -> {
                if (!(currentActivity instanceof RequestActivity)) {
                    currentActivity.startActivity(new Intent(currentActivity, RequestActivity.class));
                }
            });
        }

        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> {
                Intent intent = new Intent(currentActivity, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                currentActivity.startActivity(intent);
            });
        }

        setupTopBackButton(currentActivity);
    }

    public static void setupTopBackButton(Activity currentActivity) {
        Button btnTopBack = currentActivity.findViewById(R.id.btnTopBack);
        if (btnTopBack != null) {
            btnTopBack.setOnClickListener(v -> {
                if (!(currentActivity instanceof ManagerHomeActivity)) {
                    Intent intent = new Intent(currentActivity, ManagerHomeActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    currentActivity.startActivity(intent);
                    currentActivity.finish();
                }
            });
        }
    }
}