// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ym5 extends fi0 {
    public int h;

    @Override // aa4
    public final void b(long j, long j2, long j3, List list, ws6[] ws6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            irb.a();
        }
    }

    @Override // aa4
    public final int d() {
        return this.h;
    }

    @Override // aa4
    public final int o() {
        return 0;
    }

    @Override // aa4
    public final Object r() {
        return null;
    }
}
