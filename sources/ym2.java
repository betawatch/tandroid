// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ym2 implements x57, w57 {
    public final x57 a;
    public final boolean b;
    public w57 c;
    public xm2[] d = new xm2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public an2 w;
    public boolean x;

    public ym2(x57 x57Var, boolean z, long j, long j2, boolean z2) {
        this.a = x57Var;
        this.e = z ? j : -9223372036854775807L;
        this.n = -9223372036854775807L;
        this.b = z2;
        b(j, j2);
    }

    public static void d(bb4 bb4Var, long j, long j2) {
        ew4 ew4Var = (ew4) bb4Var.c;
        ew4Var.getClass();
        int i = ew4Var.S;
        int i2 = ew4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        dw4 a = ew4Var.a();
        a.Q = i2;
        a.R = i;
        bb4Var.c = new ew4(a);
    }

    @Override // hpa
    public final void V(ipa ipaVar) {
        w57 w57Var = this.c;
        w57Var.getClass();
        w57Var.V(this);
    }

    public final boolean a() {
        return (this.e == -9223372036854775807L || this.f) ? false : true;
    }

    public final void b(long j, long j2) {
        this.r = j;
        this.s = j2;
        if (this.b) {
            long c = this.a.c(j2);
            nif.r(c == Long.MIN_VALUE || c == j2, "Period updating end positions not supported, %s!=%s", c, j2);
            this.x = c == j2;
        }
    }

    @Override // x57
    public final long c(long j) {
        return Long.MIN_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // x57
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(id4[] id4VarArr, boolean[] zArr, o9a[] o9aVarArr, boolean[] zArr2, long j) {
        boolean z;
        id4 id4Var;
        this.d = new xm2[o9aVarArr.length];
        o9a[] o9aVarArr2 = new o9a[o9aVarArr.length];
        int i = 0;
        while (true) {
            o9a o9aVar = null;
            if (i >= o9aVarArr.length) {
                break;
            }
            xm2[] xm2VarArr = this.d;
            xm2 xm2Var = (xm2) o9aVarArr[i];
            xm2VarArr[i] = xm2Var;
            if (xm2Var != null) {
                o9aVar = xm2Var.a;
            }
            o9aVarArr2[i] = o9aVar;
            i++;
        }
        long e = this.a.e(id4VarArr, zArr, o9aVarArr2, zArr2, j);
        long j2 = this.s;
        long max = Math.max(e, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= o9aVarArr.length) {
                break;
            }
            o9a o9aVar2 = o9aVarArr2[i2];
            xm2[] xm2VarArr2 = this.d;
            if (o9aVar2 == null) {
                xm2VarArr2[i2] = null;
            } else {
                xm2 xm2Var2 = xm2VarArr2[i2];
                if (xm2Var2 == null || xm2Var2.a != o9aVar2) {
                    if (a()) {
                        if (e < j) {
                            z = true;
                        } else if (e == 0 || (id4Var = id4VarArr[i2]) == null) {
                            z = false;
                        } else {
                            ew4 n = id4Var.n();
                            z = !ns7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    xm2[] xm2VarArr3 = this.d;
                    o9a o9aVar3 = o9aVarArr2[i2];
                    o9aVar3.getClass();
                    xm2VarArr3[i2] = new xm2(this, o9aVar3, z3);
                    z2 |= z3;
                }
            }
            o9aVarArr[i2] = this.d[i2];
            i2++;
        }
        this.e = z2 ? max : -9223372036854775807L;
        if (this.h) {
            this.f = true;
        }
        return max;
    }

    @Override // ipa
    public final boolean f() {
        return this.a.f();
    }

    @Override // x57
    public final void h() {
        this.h = true;
        this.a.h();
    }

    @Override // ipa
    public final long i() {
        long i = this.a.i();
        if (!this.x) {
            if (i != Long.MIN_VALUE) {
                long j = this.s;
                if (j == Long.MIN_VALUE || i < j) {
                }
            }
            return Long.MIN_VALUE;
        }
        long j2 = this.s;
        if (j2 != Long.MIN_VALUE && i != Long.MIN_VALUE) {
            return Math.min(j2, i);
        }
        return i;
    }

    @Override // x57
    public final long j(long j, tfa tfaVar) {
        long j2 = this.r;
        if (j == j2) {
            return j2;
        }
        long k = ovc.k(tfaVar.a, 0L, j - j2);
        long j3 = tfaVar.b;
        long j4 = this.s;
        long k2 = ovc.k(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (k != tfaVar.a || k2 != tfaVar.b) {
            tfaVar = new tfa(k, k2);
        }
        return this.a.j(j, tfaVar);
    }

    @Override // x57
    public final void l() {
        an2 an2Var = this.w;
        if (an2Var != null) {
            throw an2Var;
        }
        this.a.l();
    }

    @Override // x57
    public final long m(long j) {
        this.e = -9223372036854775807L;
        for (xm2 xm2Var : this.d) {
            if (xm2Var != null) {
                xm2Var.c = false;
            }
        }
        long m = this.a.m(j);
        long j2 = this.r;
        long j3 = this.s;
        long max = Math.max(m, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // x57
    public final void n(long j) {
        this.a.n(j);
    }

    @Override // x57
    public final long q() {
        if (a()) {
            this.f = true;
            long j = this.e;
            this.e = -9223372036854775807L;
            this.n = j;
            long q = q();
            return q != -9223372036854775807L ? q : j;
        }
        long q2 = this.a.q();
        if (q2 != -9223372036854775807L) {
            long j2 = this.r;
            long j3 = this.s;
            long max = Math.max(q2, j2);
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

    @Override // w57
    public final void r(x57 x57Var) {
        if (this.w != null) {
            return;
        }
        w57 w57Var = this.c;
        w57Var.getClass();
        w57Var.r(this);
    }

    @Override // x57
    public final void s(w57 w57Var, long j) {
        this.c = w57Var;
        this.a.s(this, j);
    }

    @Override // x57
    public final okc t() {
        return this.a.t();
    }

    @Override // ipa
    public final boolean u(wm6 wm6Var) {
        return this.a.u(wm6Var);
    }

    @Override // ipa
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

    @Override // ipa
    public final void w(long j) {
        this.a.w(j);
    }
}
