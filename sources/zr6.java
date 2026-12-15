// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zr6 implements zz6, yz6 {
    public final w57 a;
    public final long b;
    public final s37 c;
    public bi0 d;
    public zz6 e;
    public yz6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public zr6(w57 w57Var, s37 s37Var, long j) {
        this.a = w57Var;
        this.c = s37Var;
        this.b = j;
    }

    @Override // yz6
    public final void a(zz6 zz6Var) {
        yz6 yz6Var = this.f;
        String str = gmc.a;
        yz6Var.a(this);
    }

    public final void b(w57 w57Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        bi0 bi0Var = this.d;
        bi0Var.getClass();
        zz6 c = bi0Var.c(w57Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.f();
        }
        if (this.f != null) {
            this.e.q(this, j);
        }
    }

    @Override // eha
    public final void c(fha fhaVar) {
        yz6 yz6Var = this.f;
        String str = gmc.a;
        yz6Var.c(this);
    }

    @Override // fha
    public final boolean d() {
        zz6 zz6Var = this.e;
        return zz6Var != null && zz6Var.d();
    }

    @Override // zz6
    public final long e(aa4[] aa4VarArr, boolean[] zArr, u1a[] u1aVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        zz6 zz6Var = this.e;
        String str = gmc.a;
        return zz6Var.e(aa4VarArr, zArr, u1aVarArr, zArr2, j);
    }

    @Override // zz6
    public final void f() {
        this.n = true;
        zz6 zz6Var = this.e;
        if (zz6Var != null) {
            zz6Var.f();
        }
    }

    @Override // fha
    public final long g() {
        zz6 zz6Var = this.e;
        String str = gmc.a;
        return zz6Var.g();
    }

    @Override // zz6
    public final long h(long j, v7a v7aVar) {
        zz6 zz6Var = this.e;
        String str = gmc.a;
        return zz6Var.h(j, v7aVar);
    }

    @Override // zz6
    public final void k() {
        zz6 zz6Var = this.e;
        if (zz6Var != null) {
            zz6Var.k();
            return;
        }
        bi0 bi0Var = this.d;
        if (bi0Var != null) {
            bi0Var.k();
        }
    }

    @Override // zz6
    public final long m(long j) {
        zz6 zz6Var = this.e;
        String str = gmc.a;
        return zz6Var.m(j);
    }

    @Override // zz6
    public final void n(long j) {
        zz6 zz6Var = this.e;
        String str = gmc.a;
        zz6Var.n(j);
    }

    @Override // zz6
    public final long p() {
        zz6 zz6Var = this.e;
        String str = gmc.a;
        return zz6Var.p();
    }

    @Override // zz6
    public final void q(yz6 yz6Var, long j) {
        this.f = yz6Var;
        zz6 zz6Var = this.e;
        if (zz6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            zz6Var.q(this, j2);
        }
    }

    @Override // zz6
    public final tbc s() {
        zz6 zz6Var = this.e;
        String str = gmc.a;
        return zz6Var.s();
    }

    @Override // fha
    public final boolean u(nh6 nh6Var) {
        zz6 zz6Var = this.e;
        return zz6Var != null && zz6Var.u(nh6Var);
    }

    @Override // fha
    public final long v() {
        zz6 zz6Var = this.e;
        String str = gmc.a;
        return zz6Var.v();
    }

    @Override // fha
    public final void w(long j) {
        zz6 zz6Var = this.e;
        String str = gmc.a;
        zz6Var.w(j);
    }
}
