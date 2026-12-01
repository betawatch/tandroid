// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yb4 implements iq4 {
    @Override // iq4
    public final void a() {
        cc4.b = SystemClock.elapsedRealtime();
    }

    @Override // iq4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = cc4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            cc4.c = elapsedRealtime;
        }
        cc4.b = 0L;
    }
}
