// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vfc implements p1a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public vfc(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = zwe.a(j3 - j2, j);
    }

    @Override // p1a
    public final long a() {
        return this.e;
    }

    @Override // p1a
    public final long b() {
        return this.d;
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
        long[] jArr = this.a;
        int f = xec.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        m1a m1aVar = new m1a(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new j1a(m1aVar, m1aVar);
        }
        int i = f + 1;
        return new j1a(m1aVar, new m1a(jArr[i], jArr2[i]));
    }

    @Override // p1a
    public final long f(long j) {
        return this.a[xec.f(this.b, j, true)];
    }

    @Override // p1a
    public final int g() {
        return this.f;
    }

    @Override // k1a
    public final long h() {
        return this.c;
    }
}
