// default package

import android.util.Pair;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xy6 extends dqd {
    public final boolean l;
    public final kbc m;
    public final ibc n;
    public vy6 o;
    public uy6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public xy6(nj0 nj0Var, boolean z) {
        super(nj0Var);
        this.l = z && nj0Var.j();
        this.m = new kbc();
        this.n = new ibc();
        lbc h = nj0Var.h();
        if (h == null) {
            this.o = new vy6(new wy6(nj0Var.i()), kbc.p, vy6.h);
        } else {
            this.o = new vy6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // dqd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(lbc lbcVar) {
        long j;
        vy6 vy6Var;
        uy6 uy6Var;
        Object obj;
        qc7 a;
        vy6 vy6Var2;
        if (this.r) {
            vy6 vy6Var3 = this.o;
            this.o = new vy6(lbcVar, vy6Var3.f, vy6Var3.g);
            uy6 uy6Var2 = this.p;
            if (uy6Var2 != null) {
                D(uy6Var2.h);
            }
        } else if (lbcVar.p()) {
            if (this.s) {
                vy6 vy6Var4 = this.o;
                vy6Var2 = new vy6(lbcVar, vy6Var4.f, vy6Var4.g);
            } else {
                vy6Var2 = new vy6(lbcVar, kbc.p, vy6.h);
            }
            this.o = vy6Var2;
        } else {
            kbc kbcVar = this.m;
            lbcVar.n(0, kbcVar);
            long j2 = kbcVar.k;
            Object obj2 = kbcVar.a;
            uy6 uy6Var3 = this.p;
            ibc ibcVar = this.n;
            if (uy6Var3 != null) {
                long j3 = uy6Var3.b;
                this.o.g(uy6Var3.a.a, ibcVar);
                long j4 = ibcVar.e + j3;
                this.o.m(0, kbcVar, 0L);
                if (j4 != kbcVar.k) {
                    j = j4;
                    Pair i = lbcVar.i(kbcVar, ibcVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        vy6Var = new vy6(lbcVar, obj2, obj3);
                    } else {
                        vy6 vy6Var5 = this.o;
                        vy6Var = new vy6(lbcVar, vy6Var5.f, vy6Var5.g);
                    }
                    this.o = vy6Var;
                    uy6Var = this.p;
                    if (uy6Var != null && D(longValue)) {
                        qc7 qc7Var = uy6Var.a;
                        obj = qc7Var.a;
                        if (this.o.g != null && obj.equals(vy6.h)) {
                            obj = this.o.g;
                        }
                        a = qc7Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            uy6 uy6Var4 = this.p;
                            uy6Var4.getClass();
                            uy6Var4.a(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = lbcVar.i(kbcVar, ibcVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = vy6Var;
            uy6Var = this.p;
            if (uy6Var != null) {
                qc7 qc7Var2 = uy6Var.a;
                obj = qc7Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = qc7Var2.a(obj);
                this.s = true;
                this.r = true;
                n(this.o);
                if (a != null) {
                }
            }
        }
        a = null;
        this.s = true;
        this.r = true;
        n(this.o);
        if (a != null) {
        }
    }

    @Override // dqd
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // nj0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final uy6 c(qc7 qc7Var, z63 z63Var, long j) {
        uy6 uy6Var = new uy6(qc7Var, z63Var, j);
        tjf.q(uy6Var.d == null);
        nj0 nj0Var = this.k;
        uy6Var.d = nj0Var;
        if (!this.r) {
            this.p = uy6Var;
            if (!this.q) {
                this.q = true;
                y(null, nj0Var);
            }
            return uy6Var;
        }
        Object obj = qc7Var.a;
        if (this.o.g != null && obj.equals(vy6.h)) {
            obj = this.o.g;
        }
        uy6Var.a(qc7Var.a(obj));
        return uy6Var;
    }

    public final boolean D(long j) {
        uy6 uy6Var = this.p;
        int b = this.o.b(uy6Var.a.a);
        if (b == -1) {
            return false;
        }
        vy6 vy6Var = this.o;
        ibc ibcVar = this.n;
        vy6Var.f(b, ibcVar, false);
        long j2 = ibcVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        uy6Var.h = j;
        return true;
    }

    @Override // dqd, nj0
    public final boolean a(d67 d67Var) {
        return this.k.a(d67Var);
    }

    @Override // nj0
    public final void o(u67 u67Var) {
        uy6 uy6Var = (uy6) u67Var;
        if (uy6Var.e != null) {
            nj0 nj0Var = uy6Var.d;
            nj0Var.getClass();
            nj0Var.o(uy6Var.e);
        }
        if (u67Var == this.p) {
            this.p = null;
        }
    }

    @Override // yv2, nj0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // dqd, nj0
    public final void t(d67 d67Var) {
        if (this.s) {
            vy6 vy6Var = this.o;
            lbc lbcVar = vy6Var.e;
            this.o = new vy6(lbcVar instanceof bcc ? new bcc(((bcc) lbcVar).e, d67Var) : new bcc(lbcVar, d67Var), vy6Var.f, vy6Var.g);
        } else {
            this.o = new vy6(new wy6(d67Var), kbc.p, vy6.h);
        }
        this.k.t(d67Var);
    }

    @Override // dqd
    public final qc7 z(qc7 qc7Var) {
        Object obj = qc7Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = vy6.h;
        }
        return qc7Var.a(obj);
    }
}
