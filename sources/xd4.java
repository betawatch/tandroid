// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xd4 implements gs4 {
    @Override // gs4
    public final void a() {
        be4.b = SystemClock.elapsedRealtime();
    }

    @Override // gs4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = be4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            be4.c = elapsedRealtime;
        }
        be4.b = 0L;
    }
}
