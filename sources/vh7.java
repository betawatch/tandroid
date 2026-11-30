// default package

import android.util.Pair;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vh7 implements p1a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public vh7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? xec.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = xec.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // p1a
    public final long a() {
        return -1L;
    }

    @Override // p1a
    public final long b() {
        return 0L;
    }

    @Override // k1a
    public final boolean c() {
        return true;
    }

    @Override // k1a
    public final boolean d() {
        return false;
    }

    @Override // k1a
    public final j1a e(long j) {
        Pair i = i(xec.i0(xec.j(j, 0L, this.c)), this.b, this.a);
        m1a m1aVar = new m1a(xec.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new j1a(m1aVar, m1aVar);
    }

    @Override // p1a
    public final long f(long j) {
        return xec.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // p1a
    public final int g() {
        return -2147483647;
    }

    @Override // k1a
    public final long h() {
        return this.c;
    }
}
