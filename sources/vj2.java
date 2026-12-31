// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vj2 extends lcg {
    public final boolean l;
    public final ArrayList m;
    public final yye n;
    public mw6 o;
    public tj2 p;
    public uj2 q;
    public long r;
    public long s;

    public vj2(k44 k44Var) {
        super((li0) k44Var.d);
        this.o = new mw6((lw6) k44Var.e);
        this.l = k44Var.b;
        this.m = new ArrayList();
        this.n = new yye();
    }

    @Override // lcg
    public final void A(zye zyeVar) {
        if (this.q != null) {
            return;
        }
        C(zyeVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058 A[LOOP:1: B:33:0x0056->B:34:0x0058, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(zye zyeVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        yye yyeVar = this.n;
        zyeVar.n(0, yyeVar);
        long j4 = yyeVar.o;
        ArrayList arrayList = this.m;
        long j5 = Long.MIN_VALUE;
        if (arrayList.isEmpty() || this.p == null || this.o.e) {
            mw6 mw6Var = this.o;
            j = mw6Var.b;
            long j6 = mw6Var.d;
            if (mw6Var.f) {
                long j7 = yyeVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.r = j4 + j;
                    this.s = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        ((sj2) arrayList.get(i)).c(this.r, this.s);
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
            tj2 tj2Var = new tj2(zyeVar, j, j5, this.o.h);
            this.p = tj2Var;
            n(tj2Var);
        } catch (uj2 e) {
            this.q = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((sj2) arrayList.get(i2)).w = this.q;
            }
        }
    }

    @Override // lcg, li0
    public final boolean a(ww6 ww6Var) {
        li0 li0Var = this.k;
        if (li0Var.a(ww6Var)) {
            return this.l || li0Var.i().e.equals(ww6Var.e);
        }
        return false;
    }

    @Override // li0
    public final px6 c(k37 k37Var, oh2 oh2Var, long j) {
        sj2 sj2Var = new sj2(this.k.c(k37Var, oh2Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(sj2Var);
        return sj2Var;
    }

    @Override // or2, li0
    public final void k() {
        uj2 uj2Var = this.q;
        if (uj2Var != null) {
            throw uj2Var;
        }
        super.k();
    }

    @Override // li0
    public final void o(px6 px6Var) {
        ArrayList arrayList = this.m;
        a7i.q(arrayList.remove(px6Var));
        this.k.o(((sj2) px6Var).a);
        if (!arrayList.isEmpty() || this.o.e) {
            return;
        }
        tj2 tj2Var = this.p;
        tj2Var.getClass();
        C(tj2Var.e);
    }

    @Override // or2, li0
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override // lcg, li0
    public final void t(ww6 ww6Var) {
        tj2 tj2Var;
        tj2 tj2Var2;
        boolean z = this.l;
        if (z) {
            mw6 mw6Var = this.o;
            this.o = ww6Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (tj2Var2 = this.p) != null && !this.o.e) {
                    long j = tj2Var2.e.m(0, this.n, 0L).k;
                    long j2 = mw6Var.f ? -j : 0L;
                    mw6 mw6Var2 = this.o;
                    long j3 = mw6Var2.f ? j : 0L;
                    long j4 = this.r;
                    long j5 = mw6Var2.b;
                    long j6 = (((j2 + j3) + j5) - mw6Var.b) + j4;
                    this.r = j6;
                    long j7 = mw6Var2.d;
                    this.s = j7 != Long.MIN_VALUE ? (j6 + j7) - j5 : Long.MIN_VALUE;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((sj2) arrayList.get(i)).c(this.r, this.s);
                    }
                }
            }
        }
        tj2 tj2Var3 = this.p;
        super.t(ww6Var);
        if (z && (tj2Var = this.p) != null && tj2Var == tj2Var3) {
            C(tj2Var.e);
        }
    }
}
