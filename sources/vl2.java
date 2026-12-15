// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vl2 implements zz6, yz6 {
    public final zz6 a;
    public yz6 b;
    public ul2[] c = new ul2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public xl2 s;

    public vl2(zz6 zz6Var, boolean z, long j, long j2, int i) {
        this.a = zz6Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // yz6
    public final void a(zz6 zz6Var) {
        if (this.s != null) {
            return;
        }
        yz6 yz6Var = this.b;
        yz6Var.getClass();
        yz6Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    @Override // eha
    public final void c(fha fhaVar) {
        yz6 yz6Var = this.b;
        yz6Var.getClass();
        yz6Var.c(this);
    }

    @Override // fha
    public final boolean d() {
        return this.a.d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // zz6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(aa4[] aa4VarArr, boolean[] zArr, u1a[] u1aVarArr, boolean[] zArr2, long j) {
        boolean z;
        aa4 aa4Var;
        this.c = new ul2[u1aVarArr.length];
        u1a[] u1aVarArr2 = new u1a[u1aVarArr.length];
        int i = 0;
        while (true) {
            u1a u1aVar = null;
            if (i >= u1aVarArr.length) {
                break;
            }
            ul2[] ul2VarArr = this.c;
            ul2 ul2Var = (ul2) u1aVarArr[i];
            ul2VarArr[i] = ul2Var;
            if (ul2Var != null) {
                u1aVar = ul2Var.a;
            }
            u1aVarArr2[i] = u1aVar;
            i++;
        }
        long e = this.a.e(aa4VarArr, zArr, u1aVarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(e, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= u1aVarArr.length) {
                break;
            }
            u1a u1aVar2 = u1aVarArr2[i2];
            ul2[] ul2VarArr2 = this.c;
            if (u1aVar2 == null) {
                ul2VarArr2[i2] = null;
            } else {
                ul2 ul2Var2 = ul2VarArr2[i2];
                if (ul2Var2 == null || ul2Var2.a != u1aVar2) {
                    if (b()) {
                        if (e < j) {
                            z = true;
                        } else if (e == 0 || (aa4Var = aa4VarArr[i2]) == null) {
                            z = false;
                        } else {
                            fs4 n = aa4Var.n();
                            z = !qm7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    ul2[] ul2VarArr3 = this.c;
                    u1a u1aVar3 = u1aVarArr2[i2];
                    u1aVar3.getClass();
                    ul2VarArr3[i2] = new ul2(this, u1aVar3, z3);
                    z2 |= z3;
                }
            }
            u1aVarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // zz6
    public final void f() {
        this.f = true;
        this.a.f();
    }

    @Override // fha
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

    @Override // zz6
    public final long h(long j, v7a v7aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = gmc.j(v7aVar.a, 0L, j - j2);
        long j4 = v7aVar.b;
        long j5 = this.r;
        long j6 = gmc.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != v7aVar.a || j6 != v7aVar.b) {
            v7aVar = new v7a(j3, j6);
        }
        return this.a.h(j, v7aVar);
    }

    @Override // zz6
    public final void k() {
        xl2 xl2Var = this.s;
        if (xl2Var != null) {
            throw xl2Var;
        }
        this.a.k();
    }

    @Override // zz6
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

    @Override // zz6
    public final void n(long j) {
        this.a.n(j);
    }

    @Override // zz6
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

    @Override // zz6
    public final void q(yz6 yz6Var, long j) {
        this.b = yz6Var;
        this.a.q(this, j);
    }

    @Override // zz6
    public final tbc s() {
        return this.a.s();
    }

    @Override // fha
    public final boolean u(nh6 nh6Var) {
        return this.a.u(nh6Var);
    }

    @Override // fha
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

    @Override // fha
    public final void w(long j) {
        this.a.w(j);
    }
}
