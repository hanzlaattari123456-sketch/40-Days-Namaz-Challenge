package com.salahchallenge.fortydays;
import android.app.*;
import android.content.*;
import android.os.Build;

public class ReminderReceiver extends BroadcastReceiver {
 @Override public void onReceive(Context context, Intent intent) {
    String prayer=intent.getStringExtra("prayer"); if(prayer==null) prayer="Prayer";
    Notification.Builder b = Build.VERSION.SDK_INT>=26 ? new Notification.Builder(context,"salah_reminders") : new Notification.Builder(context);
    b.setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
     .setContentTitle("It's time for "+prayer)
     .setContentText("Pause and prepare for your salah. Your 40-day journey continues.")
     .setAutoCancel(true);
    ((NotificationManager)context.getSystemService(Context.NOTIFICATION_SERVICE)).notify(prayer.hashCode(),b.build());
 }
}
