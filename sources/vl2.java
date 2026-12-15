// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vl2 implements d07, c07 {
    public final d07 a;
    public c07 b;
    public ul2[] c = new ul2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public xl2 s;

    public vl2(d07 d07Var, boolean z, long j, long j2, int i) {
        this.a = d07Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // c07
    public final void a(d07 d07Var) {
        if (this.s != null) {
            return;
        }
        c07 c07Var = this.b;
        c07Var.getClass();
        c07Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    @Override // iha
    public final void c(jha jhaVar) {
        c07 c07Var = this.b;
        c07Var.getClass();
        c07Var.c(this);
    }

    @Override // jha
    public final boolean d() {
        return this.a.d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // d07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(da4[] da4VarArr, boolean[] zArr, y1a[] y1aVarArr, boolean[] zArr2, long j) {
        boolean z;
        da4 da4Var;
        this.c = new ul2[y1aVarArr.length];
        y1a[] y1aVarArr2 = new y1a[y1aVarArr.length];
        int i = 0;
        while (true) {
            y1a y1aVar = null;
            if (i >= y1aVarArr.length) {
                break;
            }
            ul2[] ul2VarArr = this.c;
            ul2 ul2Var = (ul2) y1aVarArr[i];
            ul2VarArr[i] = ul2Var;
            if (ul2Var != null) {
                y1aVar = ul2Var.a;
            }
            y1aVarArr2[i] = y1aVar;
            i++;
        }
        long e = this.a.e(da4VarArr, zArr, y1aVarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(e, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= y1aVarArr.length) {
                break;
            }
            y1a y1aVar2 = y1aVarArr2[i2];
            ul2[] ul2VarArr2 = this.c;
            if (y1aVar2 == null) {
                ul2VarArr2[i2] = null;
            } else {
                ul2 ul2Var2 = ul2VarArr2[i2];
                if (ul2Var2 == null || ul2Var2.a != y1aVar2) {
                    if (b()) {
                        if (e < j) {
                            z = true;
                        } else if (e == 0 || (da4Var = da4VarArr[i2]) == null) {
                            z = false;
                        } else {
                            is4 n = da4Var.n();
                            z = !um7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    ul2[] ul2VarArr3 = this.c;
                    y1a y1aVar3 = y1aVarArr2[i2];
                    y1aVar3.getClass();
                    ul2VarArr3[i2] = new ul2(this, y1aVar3, z3);
                    z2 |= z3;
                }
            }
            y1aVarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // d07
    public final void f() {
        this.f = true;
        this.a.f();
    }

    @Override // jha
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

    @Override // d07
    public final long h(long j, z7a z7aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = pmc.j(z7aVar.a, 0L, j - j2);
        long j4 = z7aVar.b;
        long j5 = this.r;
        long j6 = pmc.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != z7aVar.a || j6 != z7aVar.b) {
            z7aVar = new z7a(j3, j6);
        }
        return this.a.h(j, z7aVar);
    }

    @Override // d07
    public final void k() {
        xl2 xl2Var = this.s;
        if (xl2Var != null) {
            throw xl2Var;
        }
        this.a.k();
    }

    @Override // d07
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

    @Override // d07
    public final void n(long j) {
        this.a.n(j);
    }

    @Override // d07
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

    @Override // d07
    public final void q(c07 c07Var, long j) {
        this.b = c07Var;
        this.a.q(this, j);
    }

    @Override // d07
    public final ccc s() {
        return this.a.s();
    }

    @Override // jha
    public final boolean u(qh6 qh6Var) {
        return this.a.u(qh6Var);
    }

    @Override // jha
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

    @Override // jha
    public final void w(long j) {
        this.a.w(j);
    }
}
