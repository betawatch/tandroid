// default package

import android.util.Pair;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yi7 implements w2a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public yi7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? egc.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = egc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // w2a
    public final long a() {
        return -1L;
    }

    @Override // w2a
    public final long b() {
        return 0L;
    }

    @Override // r2a
    public final boolean c() {
        return true;
    }

    @Override // r2a
    public final boolean d() {
        return false;
    }

    @Override // r2a
    public final q2a e(long j) {
        Pair i = i(egc.i0(egc.j(j, 0L, this.c)), this.b, this.a);
        t2a t2aVar = new t2a(egc.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new q2a(t2aVar, t2aVar);
    }

    @Override // w2a
    public final long f(long j) {
        return egc.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // w2a
    public final int g() {
        return -2147483647;
    }

    @Override // r2a
    public final long h() {
        return this.c;
    }
}
