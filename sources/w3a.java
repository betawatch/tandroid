// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class w3a implements d85 {
    public volatile z5a a;
    public volatile long b;
    public final boolean c;

    public w3a(z5a z5aVar, long j, boolean z) {
        this.a = z5aVar;
        this.b = j;
        this.c = z;
    }

    public static w3a h(ug7 ug7Var, File file) {
        long j;
        long j2;
        if (ug7Var == null || !ug7Var.l4() || ug7Var.F0() == null) {
            return null;
        }
        long j3 = ug7Var.F0().id;
        z5a R1 = ug7Var.R1(y5a.a(j3));
        if (R1 == null) {
            return null;
        }
        long[] jArr = (long[]) y5a.a.get(Long.valueOf(j3));
        if (jArr != null) {
            j = jArr[1];
            j2 = 0;
        } else {
            j = 0;
            j2 = 0;
        }
        if (j <= j2) {
            j = (long) (ug7Var.M0() * 1000.0d);
        }
        w3a w3aVar = new w3a(R1, j, false);
        if (y5a.a(j3) <= 0) {
            y5a.b(j3, file, new xn6((Object) w3aVar, (Object) ug7Var, j3, (byte) 26));
        }
        return w3aVar;
    }

    @Override // d85
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override // d85
    public final k85 f(Context context, boolean z) {
        return new v3a(this);
    }

    @Override // p04
    public final long g(long j) {
        return j;
    }
}
