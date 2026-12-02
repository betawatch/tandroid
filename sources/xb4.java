// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
