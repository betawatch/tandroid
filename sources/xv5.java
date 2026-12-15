// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xv5 implements a8a {
    public final qd a;
    public final qd b;
    public long c;

    public xv5(long j, long[] jArr, long[] jArr2) {
        qd qdVar;
        qd qdVar2;
        o7f.f(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            qdVar = new qd(length, (byte) 9);
            this.a = qdVar;
            qdVar2 = new qd(length, (byte) 9);
            this.b = qdVar2;
        } else {
            int i = length + 1;
            qdVar = new qd(i, (byte) 9);
            this.a = qdVar;
            qdVar2 = new qd(i, (byte) 9);
            this.b = qdVar2;
            qdVar.W(0L);
            qdVar2.W(0L);
        }
        qdVar.X(jArr);
        qdVar2.X(jArr2);
        this.c = j;
    }

    @Override // a8a
    public final boolean d() {
        return this.b.b > 0;
    }

    @Override // a8a
    public final boolean e() {
        return false;
    }

    @Override // a8a
    public final z7a f(long j) {
        qd qdVar = this.b;
        if (qdVar.b == 0) {
            c8a c8aVar = c8a.c;
            return new z7a(c8aVar, c8aVar);
        }
        int c = smc.c(qdVar, j);
        long g0 = qdVar.g0(c);
        qd qdVar2 = this.a;
        c8a c8aVar2 = new c8a(g0, qdVar2.g0(c));
        if (g0 == j || c == qdVar.b - 1) {
            return new z7a(c8aVar2, c8aVar2);
        }
        int i = c + 1;
        return new z7a(c8aVar2, new c8a(qdVar.g0(i), qdVar2.g0(i)));
    }

    @Override // a8a
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        qd qdVar = this.b;
        int i = qdVar.b;
        qd qdVar2 = this.a;
        if (i == 0 && j > 0) {
            qdVar2.W(0L);
            qdVar.W(0L);
        }
        qdVar2.W(j2);
        qdVar.W(j);
    }
}
