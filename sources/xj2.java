// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xj2 extends y7d {
    public final ArrayList l;
    public final wvb m;
    public final av6 n;
    public vj2 o;
    public wj2 p;
    public long q;
    public long r;

    public xj2(qx qxVar) {
        super((rg0) qxVar.c);
        this.n = new av6((zu6) qxVar.d);
        this.l = new ArrayList();
        this.m = new wvb();
    }

    @Override // y7d
    public final void A(xvb xvbVar) {
        if (this.p != null) {
            return;
        }
        C(xvbVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056 A[LOOP:1: B:33:0x0054->B:34:0x0056, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(xvb xvbVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        wvb wvbVar = this.m;
        xvbVar.n(0, wvbVar);
        long j4 = wvbVar.o;
        ArrayList arrayList = this.l;
        boolean isEmpty = arrayList.isEmpty();
        av6 av6Var = this.n;
        long j5 = Long.MIN_VALUE;
        if (isEmpty || this.o == null || av6Var.e) {
            j = av6Var.b;
            long j6 = av6Var.d;
            if (av6Var.f) {
                long j7 = wvbVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.q = j4 + j;
                    this.r = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        uj2 uj2Var = (uj2) arrayList.get(i);
                        long j8 = this.q;
                        long j9 = this.r;
                        uj2Var.n = j8;
                        uj2Var.r = j9;
                    }
                    j5 = j3;
                }
            }
            j2 = Long.MIN_VALUE;
            j3 = j6;
            this.q = j4 + j;
            this.r = j6 != j2 ? j2 : j4 + j3;
            size = arrayList.size();
            while (i < size) {
            }
            j5 = j3;
        } else {
            j = this.q - j4;
            long j10 = this.r;
            if (j10 != Long.MIN_VALUE) {
                j5 = j10 - j4;
            }
        }
        try {
            vj2 vj2Var = new vj2(xvbVar, j, j5, av6Var.h);
            this.o = vj2Var;
            n(vj2Var);
        } catch (wj2 e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((uj2) arrayList.get(i2)).s = this.p;
            }
        }
    }

    @Override // y7d, rg0
    public final boolean a(lv6 lv6Var) {
        rg0 rg0Var = this.k;
        return rg0Var.a(lv6Var) && rg0Var.i().e.equals(lv6Var.e);
    }

    @Override // rg0
    public final ew6 c(a27 a27Var, wz6 wz6Var, long j) {
        uj2 uj2Var = new uj2(this.k.c(a27Var, wz6Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(uj2Var);
        return uj2Var;
    }

    @Override // mr2, rg0
    public final void k() {
        wj2 wj2Var = this.p;
        if (wj2Var != null) {
            throw wj2Var;
        }
        super.k();
    }

    @Override // rg0
    public final void o(ew6 ew6Var) {
        ArrayList arrayList = this.l;
        u0f.p(arrayList.remove(ew6Var));
        this.k.o(((uj2) ew6Var).a);
        if (!arrayList.isEmpty() || this.n.e) {
            return;
        }
        vj2 vj2Var = this.o;
        vj2Var.getClass();
        C(vj2Var.e);
    }

    @Override // mr2, rg0
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
