// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vy5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ lz5 b;

    public vy5(lz5 lz5Var, int i) {
        this.b = lz5Var;
        this.a = i;
    }

    public final void a(zl4 zl4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = zl4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            zl4Var.S = elapsedRealtime;
            final int i = this.a;
            an.h3(new Runnable() { // from class: ty5
                @Override // java.lang.Runnable
                public final void run() {
                    q28.f(i).k(q28.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
