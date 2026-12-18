// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class wp {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, cq cqVar) {
        Objects.requireNonNull(cqVar);
        vp vpVar = new vp(cqVar, (byte) 0);
        wg.a(obj).registerOnBackInvokedCallback(1000000, vpVar);
        return vpVar;
    }

    public static void c(Object obj, Object obj2) {
        wg.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
