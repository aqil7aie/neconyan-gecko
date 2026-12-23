package iq.aqeel.neconyangecko;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        boolean boot = Intent.ACTION_BOOT_COMPLETED.equals(action)
                || Intent.ACTION_MY_PACKAGE_REPLACED.equals(action);
        boolean appOff = context.getSharedPreferences(
                PollService.PREFS, Context.MODE_PRIVATE)
                .getBoolean(PollService.KEY_APP_OFF, false);
        if (boot && PollService.isEnabled(context) && !appOff) {
            PollService.start(context);
        }
    }
}
