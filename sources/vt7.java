// default package

import android.util.Pair;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vt7 implements nga {
    public final long[] a;
    public final long[] b;
    public final long c;

    public vt7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? swc.X(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = swc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // nga
    public final long a() {
        return -1L;
    }

    @Override // nga
    public final long b() {
        return 0L;
    }

    @Override // iga
    public final boolean c() {
        return true;
    }

    @Override // nga
    public final long d(long j) {
        return swc.X(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // iga
    public final boolean e() {
        return false;
    }

    @Override // iga
    public final hga f(long j) {
        Pair i = i(swc.n0(swc.k(j, 0L, this.c)), this.b, this.a);
        kga kgaVar = new kga(swc.X(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new hga(kgaVar, kgaVar);
    }

    @Override // nga
    public final int g() {
        return -2147483647;
    }

    @Override // iga
    public final long h() {
        return this.c;
    }
}
