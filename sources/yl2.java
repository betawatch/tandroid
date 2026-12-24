// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class yl2 extends whd {
    public final ArrayList l;
    public final x4c m;
    public final e07 n;
    public wl2 o;
    public xl2 p;
    public long q;
    public long r;

    public yl2(oy oyVar) {
        super((bi0) oyVar.c);
        this.n = new e07((d07) oyVar.d);
        this.l = new ArrayList();
        this.m = new x4c();
    }

    @Override // whd
    public final void A(y4c y4cVar) {
        if (this.p != null) {
            return;
        }
        C(y4cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056 A[LOOP:1: B:33:0x0054->B:34:0x0056, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(y4c y4cVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        x4c x4cVar = this.m;
        y4cVar.n(0, x4cVar);
        long j4 = x4cVar.o;
        ArrayList arrayList = this.l;
        boolean isEmpty = arrayList.isEmpty();
        e07 e07Var = this.n;
        long j5 = Long.MIN_VALUE;
        if (isEmpty || this.o == null || e07Var.e) {
            j = e07Var.b;
            long j6 = e07Var.d;
            if (e07Var.f) {
                long j7 = x4cVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.q = j4 + j;
                    this.r = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        vl2 vl2Var = (vl2) arrayList.get(i);
                        long j8 = this.q;
                        long j9 = this.r;
                        vl2Var.n = j8;
                        vl2Var.r = j9;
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
            wl2 wl2Var = new wl2(y4cVar, j, j5, e07Var.h);
            this.o = wl2Var;
            n(wl2Var);
        } catch (xl2 e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((vl2) arrayList.get(i2)).s = this.p;
            }
        }
    }

    @Override // whd, bi0
    public final boolean a(p07 p07Var) {
        bi0 bi0Var = this.k;
        return bi0Var.a(p07Var) && bi0Var.i().e.equals(p07Var.e);
    }

    @Override // bi0
    public final h17 c(f77 f77Var, ue3 ue3Var, long j) {
        vl2 vl2Var = new vl2(this.k.c(f77Var, ue3Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(vl2Var);
        return vl2Var;
    }

    @Override // qt2, bi0
    public final void k() {
        xl2 xl2Var = this.p;
        if (xl2Var != null) {
            throw xl2Var;
        }
        super.k();
    }

    @Override // bi0
    public final void o(h17 h17Var) {
        ArrayList arrayList = this.l;
        vaf.p(arrayList.remove(h17Var));
        this.k.o(((vl2) h17Var).a);
        if (!arrayList.isEmpty() || this.n.e) {
            return;
        }
        wl2 wl2Var = this.o;
        wl2Var.getClass();
        C(wl2Var.e);
    }

    @Override // qt2, bi0
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
