// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vq5 implements qy9 {
    public final pe a;
    public final pe b;
    public long c;

    public vq5(long j, long[] jArr, long[] jArr2) {
        pe peVar;
        pe peVar2;
        d7i.f(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            peVar = new pe(length, (byte) 11);
            this.a = peVar;
            peVar2 = new pe(length, (byte) 11);
            this.b = peVar2;
        } else {
            int i = length + 1;
            peVar = new pe(i, (byte) 11);
            this.a = peVar;
            peVar2 = new pe(i, (byte) 11);
            this.b = peVar2;
            peVar.k(0L);
            peVar2.k(0L);
        }
        peVar.q(jArr);
        peVar2.q(jArr2);
        this.c = j;
    }

    @Override // qy9
    public final boolean d() {
        return this.b.b > 0;
    }

    @Override // qy9
    public final boolean e() {
        return false;
    }

    @Override // qy9
    public final py9 f(long j) {
        pe peVar = this.b;
        if (peVar.b == 0) {
            sy9 sy9Var = sy9.c;
            return new py9(sy9Var, sy9Var);
        }
        int c = ojf.c(peVar, j);
        long s0 = peVar.s0(c);
        pe peVar2 = this.a;
        sy9 sy9Var2 = new sy9(s0, peVar2.s0(c));
        if (s0 == j || c == peVar.b - 1) {
            return new py9(sy9Var2, sy9Var2);
        }
        int i = c + 1;
        return new py9(sy9Var2, new sy9(peVar.s0(i), peVar2.s0(i)));
    }

    @Override // qy9
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        pe peVar = this.b;
        int i = peVar.b;
        pe peVar2 = this.a;
        if (i == 0 && j > 0) {
            peVar2.k(0L);
            peVar.k(0L);
        }
        peVar2.k(j2);
        peVar.k(j);
    }
}
