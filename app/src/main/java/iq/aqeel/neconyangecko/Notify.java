package iq.aqeel.neconyangecko;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;

final class Notify {
    static final String CHANNEL_MESSAGES = "messages";
    static final String CHANNEL_SERVICE = "service";

    static void ensureChannels(Context ctx) {
        NotificationManager nm = ctx.getSystemService(NotificationManager.class);
        if (nm == null) return;
        NotificationChannel messages = new NotificationChannel(
                CHANNEL_MESSAGES, "رسائل نيكونيان", NotificationManager.IMPORTANCE_HIGH);
        messages.setDescription("رسائل الشخصيات الجديدة");
        nm.createNotificationChannel(messages);
        NotificationChannel service = new NotificationChannel(
                CHANNEL_SERVICE, "خدمة الإشعارات", NotificationManager.IMPORTANCE_MIN);
        service.setDescription("فحص رسائل نيكونيان المحلي");
        nm.createNotificationChannel(service);
    }

    static PendingIntent openApp(Context ctx) {
        Intent intent = new Intent(ctx, MainActivity.class)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        return PendingIntent.getActivity(ctx, 7, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    static void show(Context ctx, int id, String title, String body) {
        ensureChannels(ctx);
        Notification n = new Notification.Builder(ctx, CHANNEL_MESSAGES)
                .setSmallIcon(R.drawable.ic_notification)
                .setLargeIcon(BitmapFactory.decodeResource(ctx.getResources(), R.drawable.ic_notification_large))
                .setContentTitle(title == null || title.isEmpty() ? "Neconyan" : title)
                .setContentText(body == null ? "" : body)
                .setStyle(new Notification.BigTextStyle().bigText(body == null ? "" : body))
                .setContentIntent(openApp(ctx))
                .setAutoCancel(true)
                .build();
        NotificationManager nm = ctx.getSystemService(NotificationManager.class);
        if (nm != null) nm.notify(id, n);
    }
}
