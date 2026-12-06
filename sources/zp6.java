// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zp6 implements ly6, ky6 {
    public final j47 a;
    public final long b;
    public final f27 c;
    public uh0 d;
    public ly6 e;
    public ky6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public zp6(j47 j47Var, f27 f27Var, long j) {
        this.a = j47Var;
        this.c = f27Var;
        this.b = j;
    }

    @Override // ky6
    public final void a(ly6 ly6Var) {
        ky6 ky6Var = this.f;
        String str = dkc.a;
        ky6Var.a(this);
    }

    public final void b(j47 j47Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        uh0 uh0Var = this.d;
        uh0Var.getClass();
        ly6 c = uh0Var.c(j47Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.d();
        }
        if (this.f != null) {
            this.e.o(this, j);
        }
    }

    @Override // ly6
    public final long c(j94[] j94VarArr, boolean[] zArr, c0a[] c0aVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        ly6 ly6Var = this.e;
        String str = dkc.a;
        return ly6Var.c(j94VarArr, zArr, c0aVarArr, zArr2, j);
    }

    @Override // ly6
    public final void d() {
        this.n = true;
        ly6 ly6Var = this.e;
        if (ly6Var != null) {
            ly6Var.d();
        }
    }

    @Override // nfa
    public final boolean e() {
        ly6 ly6Var = this.e;
        return ly6Var != null && ly6Var.e();
    }

    @Override // nfa
    public final long g() {
        ly6 ly6Var = this.e;
        String str = dkc.a;
        return ly6Var.g();
    }

    @Override // ly6
    public final long h(long j, d6a d6aVar) {
        ly6 ly6Var = this.e;
        String str = dkc.a;
        return ly6Var.h(j, d6aVar);
    }

    @Override // ly6
    public final void j() {
        ly6 ly6Var = this.e;
        if (ly6Var != null) {
            ly6Var.j();
            return;
        }
        uh0 uh0Var = this.d;
        if (uh0Var != null) {
            uh0Var.k();
        }
    }

    @Override // ly6
    public final long k(long j) {
        ly6 ly6Var = this.e;
        String str = dkc.a;
        return ly6Var.k(j);
    }

    @Override // ly6
    public final void l(long j) {
        ly6 ly6Var = this.e;
        String str = dkc.a;
        ly6Var.l(j);
    }

    @Override // ly6
    public final long n() {
        ly6 ly6Var = this.e;
        String str = dkc.a;
        return ly6Var.n();
    }

    @Override // ly6
    public final void o(ky6 ky6Var, long j) {
        this.f = ky6Var;
        ly6 ly6Var = this.e;
        if (ly6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            ly6Var.o(this, j2);
        }
    }

    @Override // ly6
    public final m9c p() {
        ly6 ly6Var = this.e;
        String str = dkc.a;
        return ly6Var.p();
    }

    @Override // mfa
    public final void q(nfa nfaVar) {
        ky6 ky6Var = this.f;
        String str = dkc.a;
        ky6Var.q(this);
    }

    @Override // nfa
    public final boolean r(nf6 nf6Var) {
        ly6 ly6Var = this.e;
        return ly6Var != null && ly6Var.r(nf6Var);
    }

    @Override // nfa
    public final long s() {
        ly6 ly6Var = this.e;
        String str = dkc.a;
        return ly6Var.s();
    }

    @Override // nfa
    public final void t(long j) {
        ly6 ly6Var = this.e;
        String str = dkc.a;
        ly6Var.t(j);
    }
}
