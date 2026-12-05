// default package

import android.util.Pair;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wp6 extends pbd {
    public final boolean l;
    public final mzb m;
    public final kzb n;
    public up6 o;
    public tp6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public wp6(qh0 qh0Var, boolean z) {
        super(qh0Var);
        this.l = z && qh0Var.j();
        this.m = new mzb();
        this.n = new kzb();
        nzb h = qh0Var.h();
        if (h == null) {
            this.o = new up6(new vp6(qh0Var.i()), mzb.p, up6.h);
        } else {
            this.o = new up6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // pbd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(nzb nzbVar) {
        long j;
        up6 up6Var;
        tp6 tp6Var;
        Object obj;
        d47 a;
        up6 up6Var2;
        if (this.r) {
            up6 up6Var3 = this.o;
            this.o = new up6(nzbVar, up6Var3.f, up6Var3.g);
            tp6 tp6Var2 = this.p;
            if (tp6Var2 != null) {
                D(tp6Var2.h);
            }
        } else if (nzbVar.p()) {
            if (this.s) {
                up6 up6Var4 = this.o;
                up6Var2 = new up6(nzbVar, up6Var4.f, up6Var4.g);
            } else {
                up6Var2 = new up6(nzbVar, mzb.p, up6.h);
            }
            this.o = up6Var2;
        } else {
            mzb mzbVar = this.m;
            nzbVar.n(0, mzbVar);
            long j2 = mzbVar.k;
            Object obj2 = mzbVar.a;
            tp6 tp6Var3 = this.p;
            kzb kzbVar = this.n;
            if (tp6Var3 != null) {
                long j3 = tp6Var3.b;
                this.o.g(tp6Var3.a.a, kzbVar);
                long j4 = kzbVar.e + j3;
                this.o.m(0, mzbVar, 0L);
                if (j4 != mzbVar.k) {
                    j = j4;
                    Pair i = nzbVar.i(mzbVar, kzbVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        up6Var = new up6(nzbVar, obj2, obj3);
                    } else {
                        up6 up6Var5 = this.o;
                        up6Var = new up6(nzbVar, up6Var5.f, up6Var5.g);
                    }
                    this.o = up6Var;
                    tp6Var = this.p;
                    if (tp6Var != null && D(longValue)) {
                        d47 d47Var = tp6Var.a;
                        obj = d47Var.a;
                        if (this.o.g != null && obj.equals(up6.h)) {
                            obj = this.o.g;
                        }
                        a = d47Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            tp6 tp6Var4 = this.p;
                            tp6Var4.getClass();
                            tp6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = nzbVar.i(mzbVar, kzbVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = up6Var;
            tp6Var = this.p;
            if (tp6Var != null) {
                d47 d47Var2 = tp6Var.a;
                obj = d47Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = d47Var2.a(obj);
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

    @Override // pbd
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // qh0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final tp6 c(d47 d47Var, z17 z17Var, long j) {
        tp6 tp6Var = new tp6(d47Var, z17Var, j);
        q4f.p(tp6Var.d == null);
        qh0 qh0Var = this.k;
        tp6Var.d = qh0Var;
        if (!this.r) {
            this.p = tp6Var;
            if (!this.q) {
                this.q = true;
                y(null, qh0Var);
            }
            return tp6Var;
        }
        Object obj = d47Var.a;
        if (this.o.g != null && obj.equals(up6.h)) {
            obj = this.o.g;
        }
        tp6Var.b(d47Var.a(obj));
        return tp6Var;
    }

    public final boolean D(long j) {
        tp6 tp6Var = this.p;
        int b = this.o.b(tp6Var.a.a);
        if (b == -1) {
            return false;
        }
        up6 up6Var = this.o;
        kzb kzbVar = this.n;
        up6Var.f(b, kzbVar, false);
        long j2 = kzbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        tp6Var.h = j;
        return true;
    }

    @Override // pbd, qh0
    public final boolean a(nx6 nx6Var) {
        return this.k.a(nx6Var);
    }

    @Override // qh0
    public final void o(gy6 gy6Var) {
        tp6 tp6Var = (tp6) gy6Var;
        if (tp6Var.e != null) {
            qh0 qh0Var = tp6Var.d;
            qh0Var.getClass();
            qh0Var.o(tp6Var.e);
        }
        if (gy6Var == this.p) {
            this.p = null;
        }
    }

    @Override // ys2, qh0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // pbd, qh0
    public final void t(nx6 nx6Var) {
        if (this.s) {
            up6 up6Var = this.o;
            nzb nzbVar = up6Var.e;
            this.o = new up6(nzbVar instanceof yzb ? new yzb(((yzb) nzbVar).e, nx6Var) : new yzb(nzbVar, nx6Var), up6Var.f, up6Var.g);
        } else {
            this.o = new up6(new vp6(nx6Var), mzb.p, up6.h);
        }
        this.k.t(nx6Var);
    }

    @Override // pbd
    public final d47 z(d47 d47Var) {
        Object obj = d47Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = up6.h;
        }
        return d47Var.a(obj);
    }
}
