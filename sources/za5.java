// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class za5 {
    public final uq7 a;
    public final xa5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public v23 h;

    public za5(uq7 uq7Var, xa5 xa5Var) {
        this.a = uq7Var;
        this.b = xa5Var;
    }

    public final boolean a() {
        return SystemClock.uptimeMillis() - this.c < 700;
    }
}
