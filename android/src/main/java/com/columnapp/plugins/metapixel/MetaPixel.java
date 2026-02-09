package com.columnapp.plugins.metapixel;

import android.content.Context;
import com.facebook.appevents.AppEventsLogger;

public class MetaPixel {
    private final Context context;

    public MetaPixel(Context context) {
        this.context = context.getApplicationContext();
    }

    public String getAnonymousID() {
        return AppEventsLogger.getAnonymousAppDeviceGUID(context);
    }
}
