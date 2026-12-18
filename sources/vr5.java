// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vr5 extends ri0 {
    public int h;

    @Override // id4
    public final void b(long j, long j2, long j3, List list, wy6[] wy6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            wzb.a();
        }
    }

    @Override // id4
    public final int d() {
        return this.h;
    }

    @Override // id4
    public final int o() {
        return 0;
    }

    @Override // id4
    public final Object r() {
        return null;
    }
}
