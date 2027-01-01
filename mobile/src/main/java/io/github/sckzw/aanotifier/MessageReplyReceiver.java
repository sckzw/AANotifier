package io.github.sckzw.aanotifier;

import android.app.RemoteInput;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

public class MessageReplyReceiver extends BroadcastReceiver {
    private static final String TAG = MessageReplyReceiver.class.getSimpleName();

    @Override
    public void onReceive( Context context, Intent intent ) {
        if ( !MessagingService.INTENT_ACTION_REPLY_MESSAGE.equals( intent.getAction() ) ) {
            return;
        }

        Bundle results = RemoteInput.getResultsFromIntent( intent );
        if ( results == null ) {
            return;
        }

        CharSequence message = results.getCharSequence( MessagingService.EXTRA_VOICE_REPLY );
        if ( message == null ) {
            return;
        }

        Uri data = intent.getData();
        if ( data == null ) {
            return;
        }

        String key = data.getPath();

        Log.d( TAG, "Notification key of replay action: " + key );
        MessagingService.replyMessage( context, key, message.toString() );
    }
}
