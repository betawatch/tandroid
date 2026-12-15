// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class y1c implements c07, b07 {
    public final c07 a;
    public final long b;
    public b07 c;

    public y1c(c07 c07Var, long j) {
        this.a = c07Var;
        this.b = j;
    }

    @Override // b07
    public final void a(c07 c07Var) {
        b07 b07Var = this.c;
        b07Var.getClass();
        b07Var.a(this);
    }

    @Override // hha
    public final void c(iha ihaVar) {
        b07 b07Var = this.c;
        b07Var.getClass();
        b07Var.c(this);
    }

    @Override // iha
    public final boolean d() {
        return this.a.d();
    }

    @Override // c07
    public final long e(ca4[] ca4VarArr, boolean[] zArr, x1a[] x1aVarArr, boolean[] zArr2, long j) {
        x1a[] x1aVarArr2 = new x1a[x1aVarArr.length];
        int i = 0;
        while (true) {
            x1a x1aVar = null;
            if (i >= x1aVarArr.length) {
                break;
            }
            x1c x1cVar = (x1c) x1aVarArr[i];
            if (x1cVar != null) {
                x1aVar = x1cVar.a;
            }
            x1aVarArr2[i] = x1aVar;
            i++;
        }
        c07 c07Var = this.a;
        long j2 = this.b;
        long e = c07Var.e(ca4VarArr, zArr, x1aVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < x1aVarArr.length; i2++) {
            x1a x1aVar2 = x1aVarArr2[i2];
            if (x1aVar2 == null) {
                x1aVarArr[i2] = null;
            } else {
                x1a x1aVar3 = x1aVarArr[i2];
                if (x1aVar3 == null || ((x1c) x1aVar3).a != x1aVar2) {
                    x1aVarArr[i2] = new x1c(x1aVar2, j2);
                }
            }
        }
        return e + j2;
    }

    @Override // c07
    public final void f() {
        String str = nmc.a;
        this.a.f();
    }

    @Override // iha
    public final long g() {
        long g = this.a.g();
        if (g == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return g + this.b;
    }

    @Override // c07
    public final long h(long j, y7a y7aVar) {
        long j2 = this.b;
        return this.a.h(j - j2, y7aVar) + j2;
    }

    @Override // c07
    public final void k() {
        this.a.k();
    }

    @Override // c07
    public final long m(long j) {
        long j2 = this.b;
        return this.a.m(j - j2) + j2;
    }

    @Override // c07
    public final void n(long j) {
        this.a.n(j - this.b);
    }

    @Override // c07
    public final long p() {
        long p = this.a.p();
        if (p == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return p + this.b;
    }

    @Override // c07
    public final void q(b07 b07Var, long j) {
        this.c = b07Var;
        this.a.q(this, j - this.b);
    }

    @Override // c07
    public final acc s() {
        return this.a.s();
    }

    @Override // iha
    public final boolean u(ph6 ph6Var) {
        oh6 oh6Var = new oh6();
        long j = ph6Var.a;
        oh6Var.b = ph6Var.b;
        oh6Var.c = ph6Var.c;
        oh6Var.a = j - this.b;
        return this.a.u(new ph6(oh6Var));
    }

    @Override // iha
    public final long v() {
        long v = this.a.v();
        if (v == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return v + this.b;
    }

    @Override // iha
    public final void w(long j) {
        this.a.w(j - this.b);
    }
}
