// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zyc implements nha {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public zyc(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = qif.a(j3 - j2, j);
    }

    @Override // nha
    public final long a() {
        return this.e;
    }

    @Override // nha
    public final long b() {
        return this.d;
    }

    @Override // iha
    public final boolean c() {
        return true;
    }

    @Override // nha
    public final long d(long j) {
        return this.a[ayc.f(this.b, j, true)];
    }

    @Override // iha
    public final boolean e() {
        return false;
    }

    @Override // iha
    public final hha f(long j) {
        long[] jArr = this.a;
        int f = ayc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        kha khaVar = new kha(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new hha(khaVar, khaVar);
        }
        int i = f + 1;
        return new hha(khaVar, new kha(jArr[i], jArr2[i]));
    }

    @Override // nha
    public final int g() {
        return this.f;
    }

    @Override // iha
    public final long h() {
        return this.c;
    }
}
