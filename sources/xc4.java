// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class xc4 extends nj0 {
    public long N;
    public maa O;
    public rf3 P;
    public boolean Q;
    public cx4 R;
    public cx4 S;
    public final gl2 T;
    public final kz U;
    public final te3 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public xc4(int i, gl2 gl2Var, kz kzVar) {
        super(i);
        this.T = gl2Var;
        this.U = kzVar;
        this.V = new te3(0, 0);
    }

    @Override // nj0
    public final void B(long j, long j2) {
        boolean z;
        boolean L;
        boolean z2;
        try {
            if (this.W && !this.Q && S()) {
                if (this.P != null) {
                    do {
                        L = K() ? L() : false;
                        rf3 rf3Var = this.P;
                        te3 te3Var = this.V;
                        if (rf3Var.f(te3Var) && R(te3Var)) {
                            if (!T(te3Var)) {
                                N(te3Var);
                                this.P.h(te3Var);
                            }
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } while (L | z2);
                    return;
                }
                if (K()) {
                    do {
                        te3 b = this.O.b();
                        if (b != null) {
                            if (!this.Y) {
                                if (R(b)) {
                                    if (T(b)) {
                                        z = true;
                                    } else {
                                        this.Y = true;
                                    }
                                }
                            }
                            boolean isEndOfStream = b.isEndOfStream();
                            if (this.O.g()) {
                                this.Y = false;
                                this.Q = isEndOfStream;
                                z = !isEndOfStream;
                            }
                        }
                        z = false;
                    } while (z);
                }
            }
        } catch (qe4 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override // nj0
    public final int G(cx4 cx4Var) {
        return de9.b(vt7.h(cx4Var.t) == this.b ? 4 : 0, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        cx4 cx4Var = this.S;
        if (cx4Var == null) {
            if (this.P != null && x9h.b(this.R.t) == 1) {
                rf3 rf3Var = this.P;
                rf3Var.g(false);
                cx4 cx4Var2 = rf3Var.j;
                if (cx4Var2 != null) {
                    cx4Var = Q(cx4Var2);
                    this.S = cx4Var;
                }
                return false;
            }
            cx4Var = Q(this.R);
            this.S = cx4Var;
        }
        maa d = this.U.d(cx4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(cx4 cx4Var);

    public final boolean R(te3 te3Var) {
        ti4 ti4Var = this.c;
        ti4Var.k();
        int A = A(ti4Var, te3Var, 0);
        if (A == -5) {
            dld.b("Format changes are not supported.");
            return false;
        }
        if (A != -4) {
            return false;
        }
        te3Var.c();
        if (te3Var.isEndOfStream()) {
            return true;
        }
        this.T.L(this.b, te3Var.e);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x002b, code lost:
    
        if (r5 == (-5)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0009, code lost:
    
        if (r0 == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean S() {
        boolean z;
        if (this.R == null) {
            ti4 ti4Var = this.c;
            ti4Var.k();
            te3 te3Var = this.V;
            int A = A(ti4Var, te3Var, 2);
            if (A == -4 && te3Var.isEndOfStream()) {
                cx4[] cx4VarArr = this.s;
                cx4VarArr.getClass();
                ti4Var.c = cx4VarArr[0];
            }
            cx4 cx4Var = (cx4) ti4Var.c;
            cx4Var.getClass();
            cx4 P = P(cx4Var);
            this.R = P;
            O(P);
            cx4 cx4Var2 = this.R;
            if (cx4Var2 != null) {
                z = this.U.g(3, cx4Var2) && !U(this.R);
                this.X = z;
            }
            return false;
        }
        z = this.X;
        if (z) {
            if (x9h.b(this.R.t) != 2 || K()) {
                M(this.R);
                this.X = false;
            }
            return false;
        }
        return true;
    }

    public boolean T(te3 te3Var) {
        if (te3Var.isEndOfStream()) {
            return false;
        }
        long j = te3Var.e - this.N;
        te3Var.e = j;
        if (this.P == null || j >= 0) {
            return false;
        }
        te3Var.clear();
        return true;
    }

    public boolean U(cx4 cx4Var) {
        return false;
    }

    @Override // nj0
    public final a07 h() {
        return this.T;
    }

    @Override // nj0
    public final boolean l() {
        return this.Q;
    }

    @Override // nj0
    public final boolean m() {
        return true;
    }

    @Override // nj0
    public final void r(boolean z, boolean z2) {
        this.T.L(this.b, 0L);
    }

    @Override // nj0
    public final void v() {
        rf3 rf3Var = this.P;
        if (rf3Var != null) {
            rf3Var.i();
        }
    }

    @Override // nj0
    public final void w() {
        this.W = true;
    }

    @Override // nj0
    public final void x() {
        this.W = false;
    }

    @Override // nj0
    public final void y(cx4[] cx4VarArr, long j, long j2, xc7 xc7Var) {
        this.N = j;
    }

    public void N(te3 te3Var) {
    }

    public void O(cx4 cx4Var) {
    }

    public cx4 P(cx4 cx4Var) {
        return cx4Var;
    }

    public cx4 Q(cx4 cx4Var) {
        return cx4Var;
    }
}
