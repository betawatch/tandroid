// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wlf {
    public static WeakReference b;
    public final mb4 a;

    public wlf(Context context) {
        this.a = new mb4(context, q0e.a, vn.g, new rlf((byte) 19));
    }

    public static synchronized wlf a(LaunchActivity launchActivity) {
        wlf wlfVar;
        synchronized (wlf.class) {
            WeakReference weakReference = b;
            wlfVar = weakReference == null ? null : (wlf) weakReference.get();
            if (wlfVar == null) {
                wlfVar = new wlf(launchActivity.getApplicationContext());
                b = new WeakReference(wlfVar);
            }
        }
        return wlfVar;
    }
}
