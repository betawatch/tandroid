// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class w11 implements ruc {
    public Object a = z11.p;
    public vb1 b;
    public final /* synthetic */ x11 c;

    public w11(x11 x11Var) {
        this.c = x11Var;
    }

    @Override // ruc
    public final void a(s4a s4aVar, int i) {
        vb1 vb1Var = this.b;
        if (vb1Var != null) {
            vb1Var.a(s4aVar, i);
        }
    }

    public final Object b(hp4 hp4Var) {
        rk1 rk1Var;
        rk1 rk1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == z11.p || obj == z11.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x11.f;
            x11 x11Var = this.c;
            rk1 rk1Var3 = (rk1) atomicReferenceFieldUpdater.get(x11Var);
            while (true) {
                if (x11Var.s()) {
                    this.a = z11.l;
                    Throwable k = x11Var.k();
                    if (k != null) {
                        int i = dwa.a;
                        throw k;
                    }
                    z = false;
                } else {
                    long andIncrement = x11.c.getAndIncrement(x11Var);
                    long j = z11.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (rk1Var3.d != j2) {
                        rk1 h = x11Var.h(j2, rk1Var3);
                        if (h != null) {
                            rk1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        rk1Var = rk1Var3;
                    }
                    Object C = x11Var.C(rk1Var, i2, andIncrement, null);
                    iu5 iu5Var = z11.m;
                    if (C == iu5Var) {
                        knb.g("unreachable");
                        return null;
                    }
                    iu5 iu5Var2 = z11.o;
                    if (C == iu5Var2) {
                        if (andIncrement < x11Var.o()) {
                            rk1Var.b();
                        }
                        rk1Var3 = rk1Var;
                    } else {
                        if (C == z11.n) {
                            vb1 a = b2e.a(rwe.a(hp4Var));
                            try {
                                this.b = a;
                                Object C2 = x11Var.C(rk1Var, i2, andIncrement, this);
                                if (C2 == iu5Var) {
                                    a(rk1Var, i2);
                                } else {
                                    if (C2 == iu5Var2) {
                                        if (andIncrement < x11Var.o()) {
                                            rk1Var.b();
                                        }
                                        rk1 rk1Var4 = (rk1) x11.f.get(x11Var);
                                        while (true) {
                                            if (x11Var.s()) {
                                                vb1 vb1Var = this.b;
                                                vb1Var.getClass();
                                                this.b = null;
                                                this.a = z11.l;
                                                Throwable k2 = x11Var.k();
                                                if (k2 == null) {
                                                    vb1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    vb1Var.resumeWith(new rj9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = x11.c.getAndIncrement(x11Var);
                                                long j3 = z11.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (rk1Var4.d != j4) {
                                                    rk1 h2 = x11Var.h(j4, rk1Var4);
                                                    if (h2 != null) {
                                                        rk1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    rk1Var2 = rk1Var4;
                                                }
                                                C2 = x11Var.C(rk1Var2, i3, andIncrement2, this);
                                                rk1 rk1Var5 = rk1Var2;
                                                if (C2 == z11.m) {
                                                    a(rk1Var5, i3);
                                                    break;
                                                }
                                                if (C2 == z11.o) {
                                                    if (andIncrement2 < x11Var.o()) {
                                                        rk1Var5.b();
                                                    }
                                                    rk1Var4 = rk1Var5;
                                                } else {
                                                    if (C2 == z11.n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    rk1Var5.b();
                                                }
                                            }
                                        }
                                    } else {
                                        rk1Var.b();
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
                        rk1Var.b();
                        this.a = C;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
