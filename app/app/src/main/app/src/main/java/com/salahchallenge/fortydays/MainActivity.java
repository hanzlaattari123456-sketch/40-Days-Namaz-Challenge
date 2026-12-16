
package com.salahchallenge.fortydays;

import android.app.*;
import android.os.*;
import android.webkit.*;
import android.Manifest;
import android.content.*;
import android.content.pm.PackageManager;

public class MainActivity extends Activity {

    WebView web;

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        getWindow().setStatusBarColor(0xFF103D32);
        getWindow().setNavigationBarColor(0xFF103D32);

        createChannel();

        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED) {

            requestPermissions(
                new String[]{Manifest.permission.POST_NOTIFICATIONS},
                44
            );
        }

        web = new WebView(this);
        web.setBackgroundColor(0xFFF4F7F2);

        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);

        web.addJavascriptInterface(new Bridge(), "SalahNative");

        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }

    void createChannel() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel c = new NotificationChannel(
                "salah_reminders",
                "Prayer reminders",
                NotificationManager.IMPORTANCE_HIGH
            );

            c.setDescription("Daily prayer reminders");

            ((NotificationManager)getSystemService(
                NOTIFICATION_SERVICE
            )).createNotificationChannel(c);
        }
    }

    public class Bridge {

        @JavascriptInterface
        public void schedule(String prayer, String time, int id) {
            try {
                String[] p = time.split(":");

                int h = Integer.parseInt(p[0]);
                int m = Integer.parseInt(p[1]);

                Intent i = new Intent(
                    MainActivity.this,
                    ReminderReceiver.class
                );

                i.putExtra("prayer", prayer);

                PendingIntent pi = PendingIntent.getBroadcast(
                    MainActivity.this,
                    id,
                    i,
                    PendingIntent.FLAG_UPDATE_CURRENT |
                    PendingIntent.FLAG_IMMUTABLE
                );

                java.util.Calendar c =
                    java.util.Calendar.getInstance();

                c.set(java.util.Calendar.HOUR_OF_DAY, h);
                c.set(java.util.Calendar.MINUTE, m);
                c.set(java.util.Calendar.SECOND, 0);

                if (c.getTimeInMillis() <= System.currentTimeMillis()) {
                    c.add(java.util.Calendar.DAY_OF_YEAR, 1);
                }

                getSharedPreferences("reminders", MODE_PRIVATE)
                    .edit().putString(prayer, time).apply();

                AlarmManager am = (AlarmManager)
                    getSystemService(ALARM_SERVICE);

                am.setInexactRepeating(
                    AlarmManager.RTC_WAKEUP,
                    c.getTimeInMillis(),
                    AlarmManager.INTERVAL_DAY,
                    pi
                );

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void onBackPressed() {
        if (web != null && web.canGoBack()) {
            web.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
