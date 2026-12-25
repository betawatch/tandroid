// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ys5 extends rj0 {
    public int h;

    @Override // le4
    public final void b(long j, long j2, long j3, List list, sz6[] sz6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            qac.e();
        }
    }

    @Override // le4
    public final int d() {
        return this.h;
    }

    @Override // le4
    public final int o() {
        return 0;
    }

    @Override // le4
    public final Object r() {
        return null;
    }
}
