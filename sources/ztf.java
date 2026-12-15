// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ztf {
    public static WeakReference b;
    public final pe4 a;

    public ztf(Context context) {
        this.a = new pe4(context, u8e.a, xo.g, new utf((byte) 19));
    }

    public static synchronized ztf a(LaunchActivity launchActivity) {
        ztf ztfVar;
        synchronized (ztf.class) {
            WeakReference weakReference = b;
            ztfVar = weakReference == null ? null : (ztf) weakReference.get();
            if (ztfVar == null) {
                ztfVar = new ztf(launchActivity.getApplicationContext());
                b = new WeakReference(ztfVar);
            }
        }
        return ztfVar;
    }
}
