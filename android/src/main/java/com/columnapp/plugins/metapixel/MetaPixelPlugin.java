package com.columnapp.plugins.metapixel;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "MetaPixel")
public class MetaPixelPlugin extends Plugin {

    private MetaPixel implementation;

    @Override
    public void load() {
        implementation = new MetaPixel(getContext());
    }

    @PluginMethod
    public void getAnonymousID(PluginCall call) {
        JSObject ret = new JSObject();
        ret.put("value", implementation.getAnonymousID());
        call.resolve(ret);
    }
}
