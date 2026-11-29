// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class y11 implements rrc {
    public Object a = b21.p;
    public xb1 b;
    public final /* synthetic */ z11 c;

    public y11(z11 z11Var) {
        this.c = z11Var;
    }

    @Override // rrc
    public final void a(a2a a2aVar, int i) {
        xb1 xb1Var = this.b;
        if (xb1Var != null) {
            xb1Var.a(a2aVar, i);
        }
    }

    public final Object b(rn4 rn4Var) {
        qk1 qk1Var;
        qk1 qk1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == b21.p || obj == b21.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = z11.f;
            z11 z11Var = this.c;
            qk1 qk1Var3 = (qk1) atomicReferenceFieldUpdater.get(z11Var);
            while (true) {
                if (z11Var.s()) {
                    this.a = b21.l;
                    Throwable k = z11Var.k();
                    if (k != null) {
                        int i = gta.a;
                        throw k;
                    }
                    z = false;
                } else {
                    long andIncrement = z11.c.getAndIncrement(z11Var);
                    long j = b21.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (qk1Var3.d != j2) {
                        qk1 h = z11Var.h(j2, qk1Var3);
                        if (h != null) {
                            qk1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        qk1Var = qk1Var3;
                    }
                    Object C = z11Var.C(qk1Var, i2, andIncrement, null);
                    ky5 ky5Var = b21.m;
                    if (C == ky5Var) {
                        okb.g("unreachable");
                        return null;
                    }
                    ky5 ky5Var2 = b21.o;
                    if (C == ky5Var2) {
                        if (andIncrement < z11Var.o()) {
                            qk1Var.b();
                        }
                        qk1Var3 = qk1Var;
                    } else {
                        if (C == b21.n) {
                            xb1 a = lyd.a(hte.a(rn4Var));
                            try {
                                this.b = a;
                                Object C2 = z11Var.C(qk1Var, i2, andIncrement, this);
                                if (C2 == ky5Var) {
                                    a(qk1Var, i2);
                                } else {
                                    if (C2 == ky5Var2) {
                                        if (andIncrement < z11Var.o()) {
                                            qk1Var.b();
                                        }
                                        qk1 qk1Var4 = (qk1) z11.f.get(z11Var);
                                        while (true) {
                                            if (z11Var.s()) {
                                                xb1 xb1Var = this.b;
                                                xb1Var.getClass();
                                                this.b = null;
                                                this.a = b21.l;
                                                Throwable k2 = z11Var.k();
                                                if (k2 == null) {
                                                    xb1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    xb1Var.resumeWith(new ah9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = z11.c.getAndIncrement(z11Var);
                                                long j3 = b21.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (qk1Var4.d != j4) {
                                                    qk1 h2 = z11Var.h(j4, qk1Var4);
                                                    if (h2 != null) {
                                                        qk1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    qk1Var2 = qk1Var4;
                                                }
                                                C2 = z11Var.C(qk1Var2, i3, andIncrement2, this);
                                                qk1 qk1Var5 = qk1Var2;
                                                if (C2 == b21.m) {
                                                    a(qk1Var5, i3);
                                                    break;
                                                }
                                                if (C2 == b21.o) {
                                                    if (andIncrement2 < z11Var.o()) {
                                                        qk1Var5.b();
                                                    }
                                                    qk1Var4 = qk1Var5;
                                                } else {
                                                    if (C2 == b21.n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    qk1Var5.b();
                                                }
                                            }
                                        }
                                    } else {
                                        qk1Var.b();
                                    }
                                    this.a = C2;
                                    this.b = null;
                                    a.A(Boolean.TRUE, null);
                                }
                                return a.q();
                            } catch (Throwable th) {
                                a.z();
                                throw th;
                            }
                        }
                        qk1Var.b();
                        this.a = C;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
