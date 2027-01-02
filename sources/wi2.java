// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wi2 implements hv6, gv6 {
    public final hv6 a;
    public final boolean b;
    public gv6 c;
    public vi2[] d = new vi2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public yi2 w;
    public boolean x;

    public wi2(hv6 hv6Var, boolean z, long j, long j2, boolean z2) {
        this.a = hv6Var;
        this.e = z ? j : -9223372036854775807L;
        this.n = -9223372036854775807L;
        this.b = z2;
        e(j, j2);
    }

    public static void j(nf3 nf3Var, long j, long j2) {
        wo4 wo4Var = (wo4) nf3Var.c;
        wo4Var.getClass();
        int i = wo4Var.S;
        int i2 = wo4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        vo4 a = wo4Var.a();
        a.Q = i2;
        a.R = i;
        nf3Var.c = new wo4(a);
    }

    @Override // gv6
    public final void a(hv6 hv6Var) {
        if (this.w != null) {
            return;
        }
        gv6 gv6Var = this.c;
        gv6Var.getClass();
        gv6Var.a(this);
    }

    @Override // hv6
    public final long b(long j) {
        return Long.MIN_VALUE;
    }

    public final boolean c() {
        return (this.e == -9223372036854775807L || this.f) ? false : true;
    }

    @Override // o7a
    public final boolean d() {
        return this.a.d();
    }

    public final void e(long j, long j2) {
        this.r = j;
        this.s = j2;
        if (this.b) {
            long b = this.a.b(j2);
            d7i.r(b == Long.MIN_VALUE || b == j2, "Period updating end positions not supported, %s!=%s", b, j2);
            this.x = b == j2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // hv6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long f(z64[] z64VarArr, boolean[] zArr, ss9[] ss9VarArr, boolean[] zArr2, long j) {
        boolean z;
        z64 z64Var;
        this.d = new vi2[ss9VarArr.length];
        ss9[] ss9VarArr2 = new ss9[ss9VarArr.length];
        int i = 0;
        while (true) {
            ss9 ss9Var = null;
            if (i >= ss9VarArr.length) {
                break;
            }
            vi2[] vi2VarArr = this.d;
            vi2 vi2Var = (vi2) ss9VarArr[i];
            vi2VarArr[i] = vi2Var;
            if (vi2Var != null) {
                ss9Var = vi2Var.a;
            }
            ss9VarArr2[i] = ss9Var;
            i++;
        }
        long f = this.a.f(z64VarArr, zArr, ss9VarArr2, zArr2, j);
        long j2 = this.s;
        long max = Math.max(f, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= ss9VarArr.length) {
                break;
            }
            ss9 ss9Var2 = ss9VarArr2[i2];
            vi2[] vi2VarArr2 = this.d;
            if (ss9Var2 == null) {
                vi2VarArr2[i2] = null;
            } else {
                vi2 vi2Var2 = vi2VarArr2[i2];
                if (vi2Var2 == null || vi2Var2.a != ss9Var2) {
                    if (c()) {
                        if (f < j) {
                            z = true;
                        } else if (f == 0 || (z64Var = z64VarArr[i2]) == null) {
                            z = false;
                        } else {
                            wo4 n = z64Var.n();
                            z = !ch7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    vi2[] vi2VarArr3 = this.d;
                    ss9 ss9Var3 = ss9VarArr2[i2];
                    ss9Var3.getClass();
                    vi2VarArr3[i2] = new vi2(this, ss9Var3, z3);
                    z2 |= z3;
                }
            }
            ss9VarArr[i2] = this.d[i2];
            i2++;
        }
        this.e = z2 ? max : -9223372036854775807L;
        if (this.h) {
            this.f = true;
        }
        return max;
    }

    @Override // hv6
    public final void g() {
        this.h = true;
        this.a.g();
    }

    @Override // o7a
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

    @Override // hv6
    public final long i(long j, ry9 ry9Var) {
        long j2 = this.r;
        if (j == j2) {
            return j2;
        }
        long k = ojf.k(ry9Var.a, 0L, j - j2);
        long j3 = ry9Var.b;
        long j4 = this.s;
        long k2 = ojf.k(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (k != ry9Var.a || k2 != ry9Var.b) {
            ry9Var = new ry9(k, k2);
        }
        return this.a.i(j, ry9Var);
    }

    @Override // hv6
    public final void k() {
        yi2 yi2Var = this.w;
        if (yi2Var != null) {
            throw yi2Var;
        }
        this.a.k();
    }

    @Override // hv6
    public final long l(long j) {
        this.e = -9223372036854775807L;
        for (vi2 vi2Var : this.d) {
            if (vi2Var != null) {
                vi2Var.c = false;
            }
        }
        long l = this.a.l(j);
        long j2 = this.r;
        long j3 = this.s;
        long max = Math.max(l, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // hv6
    public final void m(long j) {
        this.a.m(j);
    }

    @Override // n7a
    public final void n(o7a o7aVar) {
        gv6 gv6Var = this.c;
        gv6Var.getClass();
        gv6Var.n(this);
    }

    @Override // hv6
    public final long p() {
        if (c()) {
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

    @Override // hv6
    public final void q(gv6 gv6Var, long j) {
        this.c = gv6Var;
        this.a.q(this, j);
    }

    @Override // hv6
    public final m8f r() {
        return this.a.r();
    }

    @Override // o7a
    public final boolean s(gc6 gc6Var) {
        return this.a.s(gc6Var);
    }

    @Override // o7a
    public final long t() {
        long t = this.a.t();
        if (!this.x) {
            if (t != Long.MIN_VALUE) {
                long j = this.s;
                if (j == Long.MIN_VALUE || t < j) {
                }
            }
            return Long.MIN_VALUE;
        }
        long j2 = this.s;
        if (j2 != Long.MIN_VALUE && t != Long.MIN_VALUE) {
            return Math.min(j2, t);
        }
        return t;
    }

    @Override // o7a
    public final void u(long j) {
        this.a.u(j);
    }
}
