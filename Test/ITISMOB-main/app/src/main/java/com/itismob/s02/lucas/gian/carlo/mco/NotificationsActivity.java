package com.itismob.s02.lucas.gian.carlo.mco;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;

public class NotificationsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);
        UiUtils.applySystemBarPadding(findViewById(R.id.root));

        findViewById(R.id.tvBack).setOnClickListener(v -> finish());

        RecyclerView rvNotifications = findViewById(R.id.rvNotifications);
        rvNotifications.setLayoutManager(new LinearLayoutManager(this));

        List<Notification> mockNotifications = Arrays.asList(
                new Notification("Application Accepted!", "Congratulations! You have been accepted to Animo Coders Guild.", "10 mins ago", true),
                new Notification("Interview Invite", "Data & Analytics Circle wants to schedule an interview with you. Tap to select a time slot.", "2 hours ago", false),
                new Notification("Application Submitted", "Your application to Lasallian Robotics Society is currently under review.", "1 day ago", false)
        );

        rvNotifications.setAdapter(new NotificationAdapter(mockNotifications));
    }
}