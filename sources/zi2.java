// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zi2 extends icg {
    public final boolean l;
    public final ArrayList m;
    public final cze n;
    public eu6 o;
    public xi2 p;
    public yi2 q;
    public long r;
    public long s;

    public zi2(s24 s24Var) {
        super((ki0) s24Var.d);
        this.o = new eu6((du6) s24Var.e);
        this.l = s24Var.b;
        this.m = new ArrayList();
        this.n = new cze();
    }

    @Override // icg
    public final void A(dze dzeVar) {
        if (this.q != null) {
            return;
        }
        C(dzeVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058 A[LOOP:1: B:33:0x0056->B:34:0x0058, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(dze dzeVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        cze czeVar = this.n;
        dzeVar.n(0, czeVar);
        long j4 = czeVar.o;
        ArrayList arrayList = this.m;
        long j5 = Long.MIN_VALUE;
        if (arrayList.isEmpty() || this.p == null || this.o.e) {
            eu6 eu6Var = this.o;
            j = eu6Var.b;
            long j6 = eu6Var.d;
            if (eu6Var.f) {
                long j7 = czeVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.r = j4 + j;
                    this.s = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        ((wi2) arrayList.get(i)).e(this.r, this.s);
                    }
                    j5 = j3;
                }
            }
            j2 = Long.MIN_VALUE;
            j3 = j6;
            this.r = j4 + j;
            this.s = j6 != j2 ? j2 : j4 + j3;
            size = arrayList.size();
            while (i < size) {
            }
            j5 = j3;
        } else {
            j = this.r - j4;
            long j8 = this.s;
            if (j8 != Long.MIN_VALUE) {
                j5 = j8 - j4;
            }
        }
        try {
            xi2 xi2Var = new xi2(dzeVar, j, j5, this.o.h);
            this.p = xi2Var;
            n(xi2Var);
        } catch (yi2 e) {
            this.q = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((wi2) arrayList.get(i2)).w = this.q;
            }
        }
    }

    @Override // icg, ki0
    public final boolean a(pu6 pu6Var) {
        ki0 ki0Var = this.k;
        if (ki0Var.a(pu6Var)) {
            return this.l || ki0Var.i().e.equals(pu6Var.e);
        }
        return false;
    }

    @Override // ki0
    public final hv6 c(c17 c17Var, qg2 qg2Var, long j) {
        wi2 wi2Var = new wi2(this.k.c(c17Var, qg2Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(wi2Var);
        return wi2Var;
    }

    @Override // sq2, ki0
    public final void k() {
        yi2 yi2Var = this.q;
        if (yi2Var != null) {
            throw yi2Var;
        }
        super.k();
    }

    @Override // ki0
    public final void o(hv6 hv6Var) {
        ArrayList arrayList = this.m;
        d7i.q(arrayList.remove(hv6Var));
        this.k.o(((wi2) hv6Var).a);
        if (!arrayList.isEmpty() || this.o.e) {
            return;
        }
        xi2 xi2Var = this.p;
        xi2Var.getClass();
        C(xi2Var.e);
    }

    @Override // sq2, ki0
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override // icg, ki0
    public final void t(pu6 pu6Var) {
        xi2 xi2Var;
        xi2 xi2Var2;
        boolean z = this.l;
        if (z) {
            eu6 eu6Var = this.o;
            this.o = pu6Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (xi2Var2 = this.p) != null && !this.o.e) {
                    long j = xi2Var2.e.m(0, this.n, 0L).k;
                    long j2 = eu6Var.f ? -j : 0L;
                    eu6 eu6Var2 = this.o;
                    long j3 = eu6Var2.f ? j : 0L;
                    long j4 = this.r;
                    long j5 = eu6Var2.b;
                    long j6 = (((j2 + j3) + j5) - eu6Var.b) + j4;
                    this.r = j6;
                    long j7 = eu6Var2.d;
                    this.s = j7 != Long.MIN_VALUE ? (j6 + j7) - j5 : Long.MIN_VALUE;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((wi2) arrayList.get(i)).e(this.r, this.s);
                    }
                }
            }
        }
        xi2 xi2Var3 = this.p;
        super.t(pu6Var);
        if (z && (xi2Var = this.p) != null && xi2Var == xi2Var3) {
            C(xi2Var.e);
        }
    }
}
