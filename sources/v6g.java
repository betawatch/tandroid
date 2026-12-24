// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class v6g {
    public static WeakReference b;
    public final hj4 a;

    public v6g(Context context) {
        this.a = new hj4(context, ule.a, yp.g, new cyf((byte) 20));
    }

    public static synchronized v6g a(LaunchActivity launchActivity) {
        v6g v6gVar;
        synchronized (v6g.class) {
            WeakReference weakReference = b;
            v6gVar = weakReference == null ? null : (v6g) weakReference.get();
            if (v6gVar == null) {
                v6gVar = new v6g(launchActivity.getApplicationContext());
                b = new WeakReference(v6gVar);
            }
        }
        return v6gVar;
    }
}
