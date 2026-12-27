// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xy5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ nz5 b;

    public xy5(nz5 nz5Var, int i) {
        this.b = nz5Var;
        this.a = i;
    }

    public final void a(am4 am4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = am4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            am4Var.S = elapsedRealtime;
            final int i = this.a;
            an.h3(new Runnable() { // from class: vy5
                @Override // java.lang.Runnable
                public final void run() {
                    e38.f(i).k(e38.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
