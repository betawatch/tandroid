// default package

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class vo {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, bp bpVar) {
        Objects.requireNonNull(bpVar);
        uo uoVar = new uo(bpVar, (byte) 0);
        bg.a(obj).registerOnBackInvokedCallback(1000000, uoVar);
        return uoVar;
    }

    public static void c(Object obj, Object obj2) {
        bg.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
