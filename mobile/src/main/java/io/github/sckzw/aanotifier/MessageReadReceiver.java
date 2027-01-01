package io.github.sckzw.aanotifier;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;

public class MessageReadReceiver extends BroadcastReceiver {
    private static final String TAG = MessageReadReceiver.class.getSimpleName();

    @Override
    public void onReceive( Context context, Intent intent ) {
        if ( !MessagingService.INTENT_ACTION_READ_MESSAGE.equals( intent.getAction() ) ) {
            return;
        }

        Uri data = intent.getData();
        if ( data == null ) {
            return;
        }

        String key = data.getPath();
        Log.d( TAG, "Notification key of read action: " + key );
    }
}
