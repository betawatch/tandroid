// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class vl2 implements h17, g17 {
    public final h17 a;
    public g17 b;
    public ul2[] c = new ul2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public xl2 s;

    public vl2(h17 h17Var, boolean z, long j, long j2, int i) {
        this.a = h17Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // g17
    public final void a(h17 h17Var) {
        if (this.s != null) {
            return;
        }
        g17 g17Var = this.b;
        g17Var.getClass();
        g17Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // h17
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(aa4[] aa4VarArr, boolean[] zArr, t3a[] t3aVarArr, boolean[] zArr2, long j) {
        boolean z;
        aa4 aa4Var;
        this.c = new ul2[t3aVarArr.length];
        t3a[] t3aVarArr2 = new t3a[t3aVarArr.length];
        int i = 0;
        while (true) {
            t3a t3aVar = null;
            if (i >= t3aVarArr.length) {
                break;
            }
            ul2[] ul2VarArr = this.c;
            ul2 ul2Var = (ul2) t3aVarArr[i];
            ul2VarArr[i] = ul2Var;
            if (ul2Var != null) {
                t3aVar = ul2Var.a;
            }
            t3aVarArr2[i] = t3aVar;
            i++;
        }
        long c = this.a.c(aa4VarArr, zArr, t3aVarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(c, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= t3aVarArr.length) {
                break;
            }
            t3a t3aVar2 = t3aVarArr2[i2];
            ul2[] ul2VarArr2 = this.c;
            if (t3aVar2 == null) {
                ul2VarArr2[i2] = null;
            } else {
                ul2 ul2Var2 = ul2VarArr2[i2];
                if (ul2Var2 == null || ul2Var2.a != t3aVar2) {
                    if (b()) {
                        if (c < j) {
                            z = true;
                        } else if (c == 0 || (aa4Var = aa4VarArr[i2]) == null) {
                            z = false;
                        } else {
                            is4 n = aa4Var.n();
                            z = !yn7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    ul2[] ul2VarArr3 = this.c;
                    t3a t3aVar3 = t3aVarArr2[i2];
                    t3aVar3.getClass();
                    ul2VarArr3[i2] = new ul2(this, t3aVar3, z3);
                    z2 |= z3;
                }
            }
            t3aVarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // h17
    public final void e() {
        this.f = true;
        this.a.e();
    }

    @Override // gja
    public final void f(hja hjaVar) {
        g17 g17Var = this.b;
        g17Var.getClass();
        g17Var.f(this);
    }

    @Override // hja
    public final boolean g() {
        return this.a.g();
    }

    @Override // hja
    public final long h() {
        long h = this.a.h();
        if (h != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || h < j) {
                return h;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // h17
    public final long i(long j, w9a w9aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = spc.j(w9aVar.a, 0L, j - j2);
        long j4 = w9aVar.b;
        long j5 = this.r;
        long j6 = spc.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != w9aVar.a || j6 != w9aVar.b) {
            w9aVar = new w9a(j3, j6);
        }
        return this.a.i(j, w9aVar);
    }

    @Override // h17
    public final void k() {
        xl2 xl2Var = this.s;
        if (xl2Var != null) {
            throw xl2Var;
        }
        this.a.k();
    }

    @Override // h17
    public final long l(long j) {
        this.d = -9223372036854775807L;
        for (ul2 ul2Var : this.c) {
            if (ul2Var != null) {
                ul2Var.c = false;
            }
        }
        long l = this.a.l(j);
        long j2 = this.n;
        long j3 = this.r;
        long max = Math.max(l, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // h17
    public final void n(long j) {
        this.a.n(j);
    }

    @Override // h17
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

    @Override // h17
    public final void q(g17 g17Var, long j) {
        this.b = g17Var;
        this.a.q(this, j);
    }

    @Override // h17
    public final tec s() {
        return this.a.s();
    }

    @Override // hja
    public final boolean t(ei6 ei6Var) {
        return this.a.t(ei6Var);
    }

    @Override // hja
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

    @Override // hja
    public final void w(long j) {
        this.a.w(j);
    }
}
