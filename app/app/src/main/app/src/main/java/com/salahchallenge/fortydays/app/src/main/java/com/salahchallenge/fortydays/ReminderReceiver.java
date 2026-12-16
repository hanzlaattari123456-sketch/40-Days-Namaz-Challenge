
package com.salahchallenge.fortydays;

import android.app.*;
import android.content.*;
import android.os.Build;

public class ReminderReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        String prayer = intent.getStringExtra("prayer");

        if (prayer == null) {
            prayer = "Prayer";
        }

        Notification.Builder builder;

        if (Build.VERSION.SDK_INT >= 26) {
            builder = new Notification.Builder(
                context,
                "salah_reminders"
            );
        } else {
            builder = new Notification.Builder(context);
        }

        builder.setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle("It's time for " + prayer)
            .setContentText(
                "Pause and prepare for your salah. Your 40-day journey continues."
            )
            .setAutoCancel(true);

        NotificationManager manager =
            (NotificationManager) context.getSystemService(
                Context.NOTIFICATION_SERVICE
            );

        manager.notify(prayer.hashCode(), builder.build());
    }
}
