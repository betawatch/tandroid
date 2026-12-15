// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
