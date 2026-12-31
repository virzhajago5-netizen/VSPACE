package com.cart3r.gamespace;

import android.app.Activity;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;

public class RecordAsk extends Activity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (state == null)
            startActivityForResult(getSystemService(MediaProjectionManager.class).createScreenCaptureIntent(), 7);
    }

    @Override protected void onActivityResult(int request, int result, Intent data) {
        if (result == RESULT_OK && data != null)
            startForegroundService(new Intent(this, RecordService.class)
                    .putExtra("code", result).putExtra("data", data));
        finish();
    }
}
