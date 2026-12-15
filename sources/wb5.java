// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class wb5 {
    public final jr7 a;
    public final ub5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public f33 h;

    public wb5(jr7 jr7Var, ub5 ub5Var) {
        this.a = jr7Var;
        this.b = ub5Var;
    }

    public final boolean a() {
        return SystemClock.uptimeMillis() - this.c < 700;
    }
}
