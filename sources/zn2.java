// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zn2 implements u67, t67 {
    public final u67 a;
    public final boolean b;
    public t67 c;
    public yn2[] d = new yn2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public bo2 w;
    public boolean x;

    public zn2(u67 u67Var, boolean z, long j, long j2, boolean z2) {
        this.a = u67Var;
        this.e = z ? j : -9223372036854775807L;
        this.n = -9223372036854775807L;
        this.b = z2;
        c(j, j2);
    }

    public static void g(yi4 yi4Var, long j, long j2) {
        gx4 gx4Var = (gx4) yi4Var.c;
        gx4Var.getClass();
        int i = gx4Var.S;
        int i2 = gx4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        fx4 a = gx4Var.a();
        a.Q = i2;
        a.R = i;
        yi4Var.c = new gx4(a);
    }

    @Override // ypa
    public final void R(zpa zpaVar) {
        t67 t67Var = this.c;
        t67Var.getClass();
        t67Var.R(this);
    }

    public final boolean a() {
        return (this.e == -9223372036854775807L || this.f) ? false : true;
    }

    @Override // u67
    public final long b(long j) {
        return Long.MIN_VALUE;
    }

    public final void c(long j, long j2) {
        this.r = j;
        this.s = j2;
        if (this.b) {
            long b = this.a.b(j2);
            tjf.r(b == Long.MIN_VALUE || b == j2, "Period updating end positions not supported, %s!=%s", b, j2);
            this.x = b == j2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // u67
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long d(le4[] le4VarArr, boolean[] zArr, caa[] caaVarArr, boolean[] zArr2, long j) {
        boolean z;
        le4 le4Var;
        this.d = new yn2[caaVarArr.length];
        caa[] caaVarArr2 = new caa[caaVarArr.length];
        int i = 0;
        while (true) {
            caa caaVar = null;
            if (i >= caaVarArr.length) {
                break;
            }
            yn2[] yn2VarArr = this.d;
            yn2 yn2Var = (yn2) caaVarArr[i];
            yn2VarArr[i] = yn2Var;
            if (yn2Var != null) {
                caaVar = yn2Var.a;
            }
            caaVarArr2[i] = caaVar;
            i++;
        }
        long d = this.a.d(le4VarArr, zArr, caaVarArr2, zArr2, j);
        long j2 = this.s;
        long max = Math.max(d, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= caaVarArr.length) {
                break;
            }
            caa caaVar2 = caaVarArr2[i2];
            yn2[] yn2VarArr2 = this.d;
            if (caaVar2 == null) {
                yn2VarArr2[i2] = null;
            } else {
                yn2 yn2Var2 = yn2VarArr2[i2];
                if (yn2Var2 == null || yn2Var2.a != caaVar2) {
                    if (a()) {
                        if (d < j) {
                            z = true;
                        } else if (d == 0 || (le4Var = le4VarArr[i2]) == null) {
                            z = false;
                        } else {
                            gx4 n = le4Var.n();
                            z = !lt7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    yn2[] yn2VarArr3 = this.d;
                    caa caaVar3 = caaVarArr2[i2];
                    caaVar3.getClass();
                    yn2VarArr3[i2] = new yn2(this, caaVar3, z3);
                    z2 |= z3;
                }
            }
            caaVarArr[i2] = this.d[i2];
            i2++;
        }
        this.e = z2 ? max : -9223372036854775807L;
        if (this.h) {
            this.f = true;
        }
        return max;
    }

    @Override // u67
    public final void e() {
        this.h = true;
        this.a.e();
    }

    @Override // zpa
    public final boolean f() {
        return this.a.f();
    }

    @Override // zpa
    public final long h() {
        long h = this.a.h();
        if (!this.x) {
            if (h != Long.MIN_VALUE) {
                long j = this.s;
                if (j == Long.MIN_VALUE || h < j) {
                }
            }
            return Long.MIN_VALUE;
        }
        long j2 = this.s;
        if (j2 != Long.MIN_VALUE && h != Long.MIN_VALUE) {
            return Math.min(j2, h);
        }
        return h;
    }

    @Override // u67
    public final long i(long j, jga jgaVar) {
        long j2 = this.r;
        if (j == j2) {
            return j2;
        }
        long k = swc.k(jgaVar.a, 0L, j - j2);
        long j3 = jgaVar.b;
        long j4 = this.s;
        long k2 = swc.k(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (k != jgaVar.a || k2 != jgaVar.b) {
            jgaVar = new jga(k, k2);
        }
        return this.a.i(j, jgaVar);
    }

    @Override // u67
    public final void k() {
        bo2 bo2Var = this.w;
        if (bo2Var != null) {
            throw bo2Var;
        }
        this.a.k();
    }

    @Override // u67
    public final long m(long j) {
        this.e = -9223372036854775807L;
        for (yn2 yn2Var : this.d) {
            if (yn2Var != null) {
                yn2Var.c = false;
            }
        }
        long m = this.a.m(j);
        long j2 = this.r;
        long j3 = this.s;
        long max = Math.max(m, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // u67
    public final void n(long j) {
        this.a.n(j);
    }

    @Override // u67
    public final long p() {
        if (a()) {
            this.f = true;
            long j = this.e;
            this.e = -9223372036854775807L;
            this.n = j;
            long p = p();
            return p != -9223372036854775807L ? p : j;
        }
        long p2 = this.a.p();
        if (p2 != -9223372036854775807L) {
            long j2 = this.r;
            long j3 = this.s;
            long max = Math.max(p2, j2);
            if (j3 != Long.MIN_VALUE) {
                max = Math.min(max, j3);
            }
            if (max != this.n) {
                this.n = max;
                return max;
            }
        }
        return -9223372036854775807L;
    }

    @Override // u67
    public final void q(t67 t67Var, long j) {
        this.c = t67Var;
        this.a.q(this, j);
    }

    @Override // t67
    public final void r(u67 u67Var) {
        if (this.w != null) {
            return;
        }
        t67 t67Var = this.c;
        t67Var.getClass();
        t67Var.r(this);
    }

    @Override // u67
    public final ilc s() {
        return this.a.s();
    }

    @Override // zpa
    public final boolean t(co6 co6Var) {
        return this.a.t(co6Var);
    }

    @Override // zpa
    public final long v() {
        long v = this.a.v();
        if (!this.x) {
            if (v != Long.MIN_VALUE) {
                long j = this.s;
                if (j == Long.MIN_VALUE || v < j) {
                }
            }
            return Long.MIN_VALUE;
        }
        long j2 = this.s;
        if (j2 != Long.MIN_VALUE && v != Long.MIN_VALUE) {
            return Math.min(j2, v);
        }
        return v;
    }

    @Override // zpa
    public final void w(long j) {
        this.a.w(j);
    }
}
