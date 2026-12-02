// default package

import android.util.Pair;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class zj7 implements z3a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public zj7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? mhc.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = mhc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // z3a
    public final long a() {
        return -1L;
    }

    @Override // z3a
    public final long b() {
        return 0L;
    }

    @Override // u3a
    public final boolean c() {
        return true;
    }

    @Override // u3a
    public final boolean d() {
        return false;
    }

    @Override // u3a
    public final t3a e(long j) {
        Pair i = i(mhc.i0(mhc.j(j, 0L, this.c)), this.b, this.a);
        w3a w3aVar = new w3a(mhc.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new t3a(w3aVar, w3aVar);
    }

    @Override // z3a
    public final long f(long j) {
        return mhc.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // z3a
    public final int g() {
        return -2147483647;
    }

    @Override // u3a
    public final long h() {
        return this.c;
    }
}
