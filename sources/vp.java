// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class vp {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, bq bqVar) {
        Objects.requireNonNull(bqVar);
        up upVar = new up(bqVar, (byte) 0);
        bh.a(obj).registerOnBackInvokedCallback(1000000, upVar);
        return upVar;
    }

    public static void c(Object obj, Object obj2) {
        bh.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
