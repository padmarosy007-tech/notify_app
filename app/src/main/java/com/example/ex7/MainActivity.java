package com.example.ex7;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button b;
    EditText e;
    String CHANNEL_ID = "msg_channel";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            b = (Button) findViewById(R.id.button);
            e = (EditText) findViewById(R.id.editTextText);
            createNotificationChannel();
            b.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String message = e.getText().toString();
                    showNotification(message);
                }
            });
            return insets;
        });
    }

    private void showNotification(String msg) {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

            if (ActivityCompat.checkSelfPermission(this,

                    Manifest.permission.POST_NOTIFICATIONS)

                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(this,

                        new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1);

                return;

            }

        }

        NotificationCompat.Builder builder =

                new NotificationCompat.Builder(this, CHANNEL_ID)

                        .setSmallIcon(R.mipmap.ic_launcher)

                        .setContentTitle("New Message")

                        .setContentText(msg)

                        .setPriority(NotificationCompat.PRIORITY_HIGH)

                        .setAutoCancel(true);

        NotificationManagerCompat manager =

                NotificationManagerCompat.from(this);

        manager.notify(1, builder.build());

    }

    private void createNotificationChannel() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel =

                    new NotificationChannel(

                            CHANNEL_ID,

                            "Message Notification",

                            NotificationManager.IMPORTANCE_HIGH);

            NotificationManager manager =

                    getSystemService(NotificationManager.class);

            manager.createNotificationChannel(channel);


        }
    }
}
