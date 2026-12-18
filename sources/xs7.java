// default package

import android.util.Pair;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xs7 implements xfa {
    public final long[] a;
    public final long[] b;
    public final long c;

    public xs7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? ovc.X(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = ovc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // xfa
    public final long a() {
        return -1L;
    }

    @Override // xfa
    public final long b() {
        return 0L;
    }

    @Override // sfa
    public final boolean c() {
        return true;
    }

    @Override // xfa
    public final long d(long j) {
        return ovc.X(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // sfa
    public final boolean e() {
        return false;
    }

    @Override // sfa
    public final rfa f(long j) {
        Pair i = i(ovc.n0(ovc.k(j, 0L, this.c)), this.b, this.a);
        ufa ufaVar = new ufa(ovc.X(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new rfa(ufaVar, ufaVar);
    }

    @Override // xfa
    public final int g() {
        return -2147483647;
    }

    @Override // sfa
    public final long h() {
        return this.c;
    }
}
