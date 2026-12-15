// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
