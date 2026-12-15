// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xd4 implements ds4 {
    @Override // ds4
    public final void a() {
        be4.b = SystemClock.elapsedRealtime();
    }

    @Override // ds4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = be4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            be4.c = elapsedRealtime;
        }
        be4.b = 0L;
    }
}
