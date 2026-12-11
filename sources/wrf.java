// default package

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wrf {
    public static WeakReference b;
    public final zd4 a;

    public wrf(Context context) {
        this.a = new zd4(context, s6e.a, wo.g, new rrf((byte) 19));
    }

    public static synchronized wrf a(LaunchActivity launchActivity) {
        wrf wrfVar;
        synchronized (wrf.class) {
            WeakReference weakReference = b;
            wrfVar = weakReference == null ? null : (wrf) weakReference.get();
            if (wrfVar == null) {
                wrfVar = new wrf(launchActivity.getApplicationContext());
                b = new WeakReference(wrfVar);
            }
        }
        return wrfVar;
    }
}
