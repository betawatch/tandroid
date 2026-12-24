// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class vp {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, bq bqVar) {
        Objects.requireNonNull(bqVar);
        up upVar = new up(bqVar, (byte) 0);
        vg.a(obj).registerOnBackInvokedCallback(1000000, upVar);
        return upVar;
    }

    public static void c(Object obj, Object obj2) {
        vg.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
