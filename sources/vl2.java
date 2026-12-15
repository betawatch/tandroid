// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vl2 implements f07, e07 {
    public final f07 a;
    public e07 b;
    public ul2[] c = new ul2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public xl2 s;

    public vl2(f07 f07Var, boolean z, long j, long j2, int i) {
        this.a = f07Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // e07
    public final void a(f07 f07Var) {
        if (this.s != null) {
            return;
        }
        e07 e07Var = this.b;
        e07Var.getClass();
        e07Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    @Override // kha
    public final void c(lha lhaVar) {
        e07 e07Var = this.b;
        e07Var.getClass();
        e07Var.c(this);
    }

    @Override // lha
    public final boolean d() {
        return this.a.d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // f07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(da4[] da4VarArr, boolean[] zArr, a2a[] a2aVarArr, boolean[] zArr2, long j) {
        boolean z;
        da4 da4Var;
        this.c = new ul2[a2aVarArr.length];
        a2a[] a2aVarArr2 = new a2a[a2aVarArr.length];
        int i = 0;
        while (true) {
            a2a a2aVar = null;
            if (i >= a2aVarArr.length) {
                break;
            }
            ul2[] ul2VarArr = this.c;
            ul2 ul2Var = (ul2) a2aVarArr[i];
            ul2VarArr[i] = ul2Var;
            if (ul2Var != null) {
                a2aVar = ul2Var.a;
            }
            a2aVarArr2[i] = a2aVar;
            i++;
        }
        long e = this.a.e(da4VarArr, zArr, a2aVarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(e, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= a2aVarArr.length) {
                break;
            }
            a2a a2aVar2 = a2aVarArr2[i2];
            ul2[] ul2VarArr2 = this.c;
            if (a2aVar2 == null) {
                ul2VarArr2[i2] = null;
            } else {
                ul2 ul2Var2 = ul2VarArr2[i2];
                if (ul2Var2 == null || ul2Var2.a != a2aVar2) {
                    if (b()) {
                        if (e < j) {
                            z = true;
                        } else if (e == 0 || (da4Var = da4VarArr[i2]) == null) {
                            z = false;
                        } else {
                            is4 n = da4Var.n();
                            z = !wm7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    ul2[] ul2VarArr3 = this.c;
                    a2a a2aVar3 = a2aVarArr2[i2];
                    a2aVar3.getClass();
                    ul2VarArr3[i2] = new ul2(this, a2aVar3, z3);
                    z2 |= z3;
                }
            }
            a2aVarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // f07
    public final void f() {
        this.f = true;
        this.a.f();
    }

    @Override // lha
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

    @Override // f07
    public final long h(long j, b8a b8aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = smc.j(b8aVar.a, 0L, j - j2);
        long j4 = b8aVar.b;
        long j5 = this.r;
        long j6 = smc.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != b8aVar.a || j6 != b8aVar.b) {
            b8aVar = new b8a(j3, j6);
        }
        return this.a.h(j, b8aVar);
    }

    @Override // f07
    public final void k() {
        xl2 xl2Var = this.s;
        if (xl2Var != null) {
            throw xl2Var;
        }
        this.a.k();
    }

    @Override // f07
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

    @Override // f07
    public final void n(long j) {
        this.a.n(j);
    }

    @Override // f07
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

    @Override // f07
    public final void q(e07 e07Var, long j) {
        this.b = e07Var;
        this.a.q(this, j);
    }

    @Override // f07
    public final ecc s() {
        return this.a.s();
    }

    @Override // lha
    public final boolean u(sh6 sh6Var) {
        return this.a.u(sh6Var);
    }

    @Override // lha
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

    @Override // lha
    public final void w(long j) {
        this.a.w(j);
    }
}
