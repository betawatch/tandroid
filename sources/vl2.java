// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vl2 implements c07, b07 {
    public final c07 a;
    public b07 b;
    public ul2[] c = new ul2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public xl2 s;

    public vl2(c07 c07Var, boolean z, long j, long j2, int i) {
        this.a = c07Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // b07
    public final void a(c07 c07Var) {
        if (this.s != null) {
            return;
        }
        b07 b07Var = this.b;
        b07Var.getClass();
        b07Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    @Override // hha
    public final void c(iha ihaVar) {
        b07 b07Var = this.b;
        b07Var.getClass();
        b07Var.c(this);
    }

    @Override // iha
    public final boolean d() {
        return this.a.d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // c07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(ca4[] ca4VarArr, boolean[] zArr, x1a[] x1aVarArr, boolean[] zArr2, long j) {
        boolean z;
        ca4 ca4Var;
        this.c = new ul2[x1aVarArr.length];
        x1a[] x1aVarArr2 = new x1a[x1aVarArr.length];
        int i = 0;
        while (true) {
            x1a x1aVar = null;
            if (i >= x1aVarArr.length) {
                break;
            }
            ul2[] ul2VarArr = this.c;
            ul2 ul2Var = (ul2) x1aVarArr[i];
            ul2VarArr[i] = ul2Var;
            if (ul2Var != null) {
                x1aVar = ul2Var.a;
            }
            x1aVarArr2[i] = x1aVar;
            i++;
        }
        long e = this.a.e(ca4VarArr, zArr, x1aVarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(e, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= x1aVarArr.length) {
                break;
            }
            x1a x1aVar2 = x1aVarArr2[i2];
            ul2[] ul2VarArr2 = this.c;
            if (x1aVar2 == null) {
                ul2VarArr2[i2] = null;
            } else {
                ul2 ul2Var2 = ul2VarArr2[i2];
                if (ul2Var2 == null || ul2Var2.a != x1aVar2) {
                    if (b()) {
                        if (e < j) {
                            z = true;
                        } else if (e == 0 || (ca4Var = ca4VarArr[i2]) == null) {
                            z = false;
                        } else {
                            hs4 n = ca4Var.n();
                            z = !tm7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    ul2[] ul2VarArr3 = this.c;
                    x1a x1aVar3 = x1aVarArr2[i2];
                    x1aVar3.getClass();
                    ul2VarArr3[i2] = new ul2(this, x1aVar3, z3);
                    z2 |= z3;
                }
            }
            x1aVarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // c07
    public final void f() {
        this.f = true;
        this.a.f();
    }

    @Override // iha
    public final long g() {
        long g = this.a.g();
        if (g != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || g < j) {
                return g;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // c07
    public final long h(long j, y7a y7aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = nmc.j(y7aVar.a, 0L, j - j2);
        long j4 = y7aVar.b;
        long j5 = this.r;
        long j6 = nmc.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != y7aVar.a || j6 != y7aVar.b) {
            y7aVar = new y7a(j3, j6);
        }
        return this.a.h(j, y7aVar);
    }

    @Override // c07
    public final void k() {
        xl2 xl2Var = this.s;
        if (xl2Var != null) {
            throw xl2Var;
        }
        this.a.k();
    }

    @Override // c07
    public final long m(long j) {
        this.d = -9223372036854775807L;
        for (ul2 ul2Var : this.c) {
            if (ul2Var != null) {
                ul2Var.c = false;
            }
        }
        long m = this.a.m(j);
        long j2 = this.n;
        long j3 = this.r;
        long max = Math.max(m, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // c07
    public final void n(long j) {
        this.a.n(j);
    }

    @Override // c07
    public final long p() {
        if (b()) {
            this.e = true;
            long j = this.d;
            this.d = -9223372036854775807L;
            this.h = j;
            long p = p();
            return p != -9223372036854775807L ? p : j;
        }
        long p2 = this.a.p();
        if (p2 != -9223372036854775807L) {
            long j2 = this.n;
            long j3 = this.r;
            long max = Math.max(p2, j2);
            if (j3 != Long.MIN_VALUE) {
                max = Math.min(max, j3);
            }
            if (max != this.h) {
                this.h = max;
                return max;
            }
        }
        return -9223372036854775807L;
    }

    @Override // c07
    public final void q(b07 b07Var, long j) {
        this.b = b07Var;
        this.a.q(this, j);
    }

    @Override // c07
    public final acc s() {
        return this.a.s();
    }

    @Override // iha
    public final boolean u(ph6 ph6Var) {
        return this.a.u(ph6Var);
    }

    @Override // iha
    public final long v() {
        long v = this.a.v();
        if (v != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || v < j) {
                return v;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // iha
    public final void w(long j) {
        this.a.w(j);
    }
}
