package com.example.booking_landscape;

import android.app.Activity;
import android.content.Intent;
import android.widget.Button;

public class BottomNavHelper {

    public static void setup(Activity activity) {
        Button btnBookingList = activity.findViewById(R.id.btnNavBookingList);
        Button btnRequest = activity.findViewById(R.id.btnNavRequest);
        Button btnLogout = activity.findViewById(R.id.btnNavLogout);
        Button btnTopBack = activity.findViewById(R.id.btnTopBack);

        // Bottom navigation buttons
        if (btnBookingList != null) {
            btnBookingList.setOnClickListener(v -> {
                if (!(activity instanceof BookingListActivity)) {
                    activity.startActivity(new Intent(activity, BookingListActivity.class));
                }
            });
        }

        if (btnRequest != null) {
            btnRequest.setOnClickListener(v -> {
                if (!(activity instanceof RequestActivity)) {
                    activity.startActivity(new Intent(activity, RequestActivity.class));
                }
            });
        }

        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> {
                Intent intent = new Intent(activity, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                activity.startActivity(intent);
            });
        }

        // Top back button goes back to ManagerHomeActivity
        if (btnTopBack != null) {
            btnTopBack.setOnClickListener(v -> {
                if (!(activity instanceof ManagerHomeActivity)) {
                    Intent intent = new Intent(activity, ManagerHomeActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    activity.startActivity(intent);
                    activity.finish();
                }
            });
        }
    }
}