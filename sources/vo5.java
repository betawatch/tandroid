// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vo5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ lp5 b;

    public vo5(lp5 lp5Var, int i) {
        this.b = lp5Var;
        this.a = i;
    }

    public final void a(pe4 pe4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = pe4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            pe4Var.S = elapsedRealtime;
            final int i = this.a;
            hl.d3(new Runnable() { // from class: to5
                @Override // java.lang.Runnable
                public final void run() {
                    lq7.f(i).k(lq7.W1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
