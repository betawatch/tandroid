// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class yb4 extends qi0 {
    public long N;
    public g9a O;
    public we3 P;
    public boolean Q;
    public ew4 R;
    public ew4 S;
    public final mk2 T;
    public final my U;
    public final xd3 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public yb4(int i, mk2 mk2Var, my myVar) {
        super(i);
        this.T = mk2Var;
        this.U = myVar;
        this.V = new xd3(0, 0);
    }

    @Override // qi0
    public final void B(long j, long j2) {
        boolean z;
        boolean L;
        boolean z2;
        try {
            if (this.W && !this.Q && S()) {
                if (this.P != null) {
                    do {
                        L = K() ? L() : false;
                        we3 we3Var = this.P;
                        xd3 xd3Var = this.V;
                        if (we3Var.f(xd3Var) && R(xd3Var)) {
                            if (!T(xd3Var)) {
                                N(xd3Var);
                                this.P.h(xd3Var);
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
                        xd3 b = this.O.b();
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
        } catch (td4 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override // qi0
    public final int G(ew4 ew4Var) {
        return le9.c(ns7.h(ew4Var.t) == this.b ? 4 : 0, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        ew4 ew4Var = this.S;
        if (ew4Var == null) {
            if (this.P != null && xnf.b(this.R.t) == 1) {
                we3 we3Var = this.P;
                we3Var.g(false);
                ew4 ew4Var2 = we3Var.j;
                if (ew4Var2 != null) {
                    ew4Var = Q(ew4Var2);
                    this.S = ew4Var;
                }
                return false;
            }
            ew4Var = Q(this.R);
            this.S = ew4Var;
        }
        g9a d = this.U.d(ew4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(ew4 ew4Var);

    public final boolean R(xd3 xd3Var) {
        bb4 bb4Var = this.c;
        bb4Var.b();
        int A = A(bb4Var, xd3Var, 0);
        if (A == -5) {
            wzb.b("Format changes are not supported.");
            return false;
        }
        if (A != -4) {
            return false;
        }
        xd3Var.e();
        if (xd3Var.isEndOfStream()) {
            return true;
        }
        this.T.K(this.b, xd3Var.e);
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
            bb4 bb4Var = this.c;
            bb4Var.b();
            xd3 xd3Var = this.V;
            int A = A(bb4Var, xd3Var, 2);
            if (A == -4 && xd3Var.isEndOfStream()) {
                ew4[] ew4VarArr = this.s;
                ew4VarArr.getClass();
                bb4Var.c = ew4VarArr[0];
            }
            ew4 ew4Var = (ew4) bb4Var.c;
            ew4Var.getClass();
            ew4 P = P(ew4Var);
            this.R = P;
            O(P);
            ew4 ew4Var2 = this.R;
            if (ew4Var2 != null) {
                z = this.U.g(3, ew4Var2) && !U(this.R);
                this.X = z;
            }
            return false;
        }
        z = this.X;
        if (z) {
            if (xnf.b(this.R.t) != 2 || K()) {
                M(this.R);
                this.X = false;
            }
            return false;
        }
        return true;
    }

    public boolean T(xd3 xd3Var) {
        if (xd3Var.isEndOfStream()) {
            return false;
        }
        long j = xd3Var.e - this.N;
        xd3Var.e = j;
        if (this.P == null || j >= 0) {
            return false;
        }
        xd3Var.clear();
        return true;
    }

    public boolean U(ew4 ew4Var) {
        return false;
    }

    @Override // qi0
    public final xy6 h() {
        return this.T;
    }

    @Override // qi0
    public final boolean l() {
        return this.Q;
    }

    @Override // qi0
    public final boolean m() {
        return true;
    }

    @Override // qi0
    public final void q(boolean z, boolean z2) {
        this.T.K(this.b, 0L);
    }

    @Override // qi0
    public final void v() {
        we3 we3Var = this.P;
        if (we3Var != null) {
            we3Var.i();
        }
    }

    @Override // qi0
    public final void w() {
        this.W = true;
    }

    @Override // qi0
    public final void x() {
        this.W = false;
    }

    @Override // qi0
    public final void y(ew4[] ew4VarArr, long j, long j2, sb7 sb7Var) {
        this.N = j;
    }

    public void N(xd3 xd3Var) {
    }

    public void O(ew4 ew4Var) {
    }

    public ew4 P(ew4 ew4Var) {
        return ew4Var;
    }

    public ew4 Q(ew4 ew4Var) {
        return ew4Var;
    }
}
