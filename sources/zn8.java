// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zn8 {
    public static final zn8 c;
    public final String a;
    public final yn8 b;

    static {
        new zn8("");
        c = new zn8("preload");
    }

    public zn8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new yn8() : null;
    }

    public final synchronized LogSessionId a() {
        yn8 yn8Var;
        yn8Var = this.b;
        yn8Var.getClass();
        return yn8Var.a;
    }
}
