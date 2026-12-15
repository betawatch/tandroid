// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zd4 implements fs4 {
    @Override // fs4
    public final void a() {
        de4.b = SystemClock.elapsedRealtime();
    }

    @Override // fs4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = de4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            de4.c = elapsedRealtime;
        }
        de4.b = 0L;
    }
}
