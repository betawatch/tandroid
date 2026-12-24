// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class z16 implements iha {
    public final re a;
    public final re b;
    public long c;

    public z16(long j, long[] jArr, long[] jArr2) {
        re reVar;
        re reVar2;
        alf.f(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            reVar = new re(length, (byte) 7);
            this.a = reVar;
            reVar2 = new re(length, (byte) 7);
            this.b = reVar2;
        } else {
            int i = length + 1;
            reVar = new re(i, (byte) 7);
            this.a = reVar;
            reVar2 = new re(i, (byte) 7);
            this.b = reVar2;
            reVar.c0(0L);
            reVar2.c0(0L);
        }
        reVar.d0(jArr);
        reVar2.d0(jArr2);
        this.c = j;
    }

    @Override // iha
    public final boolean c() {
        return this.b.b > 0;
    }

    @Override // iha
    public final boolean e() {
        return false;
    }

    @Override // iha
    public final hha f(long j) {
        re reVar = this.b;
        if (reVar.b == 0) {
            kha khaVar = kha.c;
            return new hha(khaVar, khaVar);
        }
        int c = ayc.c(reVar, j);
        long n0 = reVar.n0(c);
        re reVar2 = this.a;
        kha khaVar2 = new kha(n0, reVar2.n0(c));
        if (n0 == j || c == reVar.b - 1) {
            return new hha(khaVar2, khaVar2);
        }
        int i = c + 1;
        return new hha(khaVar2, new kha(reVar.n0(i), reVar2.n0(i)));
    }

    @Override // iha
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        re reVar = this.b;
        int i = reVar.b;
        re reVar2 = this.a;
        if (i == 0 && j > 0) {
            reVar2.c0(0L);
            reVar.c0(0L);
        }
        reVar2.c0(j2);
        reVar.c0(j);
    }
}
