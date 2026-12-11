// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ya5 {
    public final hq7 a;
    public final wa5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public t23 h;

    public ya5(hq7 hq7Var, wa5 wa5Var) {
        this.a = hq7Var;
        this.b = wa5Var;
    }

    public final boolean a() {
        return SystemClock.uptimeMillis() - this.c < 700;
    }
}
