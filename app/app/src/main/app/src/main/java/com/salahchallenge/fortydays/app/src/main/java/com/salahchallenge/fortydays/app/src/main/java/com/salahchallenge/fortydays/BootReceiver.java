
package com.salahchallenge.fortydays;

import android.app.*;
import android.content.*;

public class BootReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        String[] names = {
            "Fajr", "Dhuhr", "Asr", "Maghrib", "Isha"
        };

        int[] ids = {101, 102, 103, 104, 105};

        android.content.SharedPreferences prefs =
            context.getSharedPreferences(
                "reminders", Context.MODE_PRIVATE
            );

        for (int n = 0; n < names.length; n++) {

            String time = prefs.getString(names[n], null);

            if (time == null) continue;

            try {
                String[] p = time.split(":");

                java.util.Calendar cal =
                    java.util.Calendar.getInstance();

                cal.set(java.util.Calendar.HOUR_OF_DAY,
                    Integer.parseInt(p[0]));

                cal.set(java.util.Calendar.MINUTE,
                    Integer.parseInt(p[1]));

                cal.set(java.util.Calendar.SECOND, 0);

                if (cal.getTimeInMillis() <=
                    System.currentTimeMillis()) {
                    cal.add(java.util.Calendar.DAY_OF_YEAR, 1);
                }

                Intent reminder = new Intent(
                    context, ReminderReceiver.class
                );

                reminder.putExtra("prayer", names[n]);

                PendingIntent pi = PendingIntent.getBroadcast(
                    context,
                    ids[n],
                    reminder,
                    PendingIntent.FLAG_UPDATE_CURRENT |
                    PendingIntent.FLAG_IMMUTABLE
                );

                AlarmManager am = (AlarmManager)
                    context.getSystemService(Context.ALARM_SERVICE);

                am.setInexactRepeating(
                    AlarmManager.RTC_WAKEUP,
                    cal.getTimeInMillis(),
                    AlarmManager.INTERVAL_DAY,
                    pi
                );

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
