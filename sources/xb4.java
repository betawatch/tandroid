// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
