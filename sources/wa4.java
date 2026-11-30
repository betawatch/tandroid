// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wa4 implements gp4 {
    @Override // gp4
    public final void a() {
        ab4.b = SystemClock.elapsedRealtime();
    }

    @Override // gp4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = ab4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            ab4.c = elapsedRealtime;
        }
        ab4.b = 0L;
    }
}
