// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zs5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pt5 b;

    public zs5(pt5 pt5Var, int i) {
        this.b = pt5Var;
        this.a = i;
    }

    public final void a(lh4 lh4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = lh4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            lh4Var.S = elapsedRealtime;
            final int i = this.a;
            bm.f3(new Runnable() { // from class: xs5
                @Override // java.lang.Runnable
                public final void run() {
                    ov7.f(i).k(ov7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
