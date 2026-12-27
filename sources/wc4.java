// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class wc4 extends nj0 {
    public long N;
    public n9a O;
    public qf3 P;
    public boolean Q;
    public bx4 R;
    public bx4 S;
    public final fl2 T;
    public final kz U;
    public final se3 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public wc4(int i, fl2 fl2Var, kz kzVar) {
        super(i);
        this.T = fl2Var;
        this.U = kzVar;
        this.V = new se3(0, 0);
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
                        qf3 qf3Var = this.P;
                        se3 se3Var = this.V;
                        if (qf3Var.f(se3Var) && R(se3Var)) {
                            if (!T(se3Var)) {
                                N(se3Var);
                                this.P.h(se3Var);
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
                        se3 b = this.O.b();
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
        } catch (pe4 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override // nj0
    public final int G(bx4 bx4Var) {
        return dd9.b(ht7.h(bx4Var.t) == this.b ? 4 : 0, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        bx4 bx4Var = this.S;
        if (bx4Var == null) {
            if (this.P != null && j8h.b(this.R.t) == 1) {
                qf3 qf3Var = this.P;
                qf3Var.g(false);
                bx4 bx4Var2 = qf3Var.j;
                if (bx4Var2 != null) {
                    bx4Var = Q(bx4Var2);
                    this.S = bx4Var;
                }
                return false;
            }
            bx4Var = Q(this.R);
            this.S = bx4Var;
        }
        n9a d = this.U.d(bx4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(bx4 bx4Var);

    public final boolean R(se3 se3Var) {
        si4 si4Var = this.c;
        si4Var.k();
        int A = A(si4Var, se3Var, 0);
        if (A == -5) {
            ujd.b("Format changes are not supported.");
            return false;
        }
        if (A != -4) {
            return false;
        }
        se3Var.c();
        if (se3Var.isEndOfStream()) {
            return true;
        }
        this.T.L(this.b, se3Var.e);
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
            si4 si4Var = this.c;
            si4Var.k();
            se3 se3Var = this.V;
            int A = A(si4Var, se3Var, 2);
            if (A == -4 && se3Var.isEndOfStream()) {
                bx4[] bx4VarArr = this.s;
                bx4VarArr.getClass();
                si4Var.c = bx4VarArr[0];
            }
            bx4 bx4Var = (bx4) si4Var.c;
            bx4Var.getClass();
            bx4 P = P(bx4Var);
            this.R = P;
            O(P);
            bx4 bx4Var2 = this.R;
            if (bx4Var2 != null) {
                z = this.U.g(3, bx4Var2) && !U(this.R);
                this.X = z;
            }
            return false;
        }
        z = this.X;
        if (z) {
            if (j8h.b(this.R.t) != 2 || K()) {
                M(this.R);
                this.X = false;
            }
            return false;
        }
        return true;
    }

    public boolean T(se3 se3Var) {
        if (se3Var.isEndOfStream()) {
            return false;
        }
        long j = se3Var.e - this.N;
        se3Var.e = j;
        if (this.P == null || j >= 0) {
            return false;
        }
        se3Var.clear();
        return true;
    }

    public boolean U(bx4 bx4Var) {
        return false;
    }

    @Override // nj0
    public final mz6 h() {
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
        qf3 qf3Var = this.P;
        if (qf3Var != null) {
            qf3Var.i();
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
    public final void y(bx4[] bx4VarArr, long j, long j2, jc7 jc7Var) {
        this.N = j;
    }

    public void N(se3 se3Var) {
    }

    public void O(bx4 bx4Var) {
    }

    public bx4 P(bx4 bx4Var) {
        return bx4Var;
    }

    public bx4 Q(bx4 bx4Var) {
        return bx4Var;
    }
}
