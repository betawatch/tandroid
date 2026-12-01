// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class xb4 implements hq4 {
    @Override // hq4
    public final void a() {
        bc4.b = SystemClock.elapsedRealtime();
    }

    @Override // hq4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = bc4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            bc4.c = elapsedRealtime;
        }
        bc4.b = 0L;
    }
}
