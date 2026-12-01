// default package

import android.util.Pair;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zj7 implements y3a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public zj7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? jhc.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = jhc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // y3a
    public final long a() {
        return -1L;
    }

    @Override // y3a
    public final long b() {
        return 0L;
    }

    @Override // t3a
    public final boolean c() {
        return true;
    }

    @Override // t3a
    public final boolean d() {
        return false;
    }

    @Override // t3a
    public final s3a e(long j) {
        Pair i = i(jhc.i0(jhc.j(j, 0L, this.c)), this.b, this.a);
        v3a v3aVar = new v3a(jhc.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new s3a(v3aVar, v3aVar);
    }

    @Override // y3a
    public final long f(long j) {
        return jhc.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // y3a
    public final int g() {
        return -2147483647;
    }

    @Override // t3a
    public final long h() {
        return this.c;
    }
}
