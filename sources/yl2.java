// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yl2 extends ied {
    public final ArrayList l;
    public final g2c m;
    public final zy6 n;
    public wl2 o;
    public xl2 p;
    public long q;
    public long r;

    public yl2(oy oyVar) {
        super((bi0) oyVar.c);
        this.n = new zy6((yy6) oyVar.d);
        this.l = new ArrayList();
        this.m = new g2c();
    }

    @Override // ied
    public final void A(h2c h2cVar) {
        if (this.p != null) {
            return;
        }
        C(h2cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056 A[LOOP:1: B:33:0x0054->B:34:0x0056, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(h2c h2cVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        g2c g2cVar = this.m;
        h2cVar.n(0, g2cVar);
        long j4 = g2cVar.o;
        ArrayList arrayList = this.l;
        boolean isEmpty = arrayList.isEmpty();
        zy6 zy6Var = this.n;
        long j5 = Long.MIN_VALUE;
        if (isEmpty || this.o == null || zy6Var.e) {
            j = zy6Var.b;
            long j6 = zy6Var.d;
            if (zy6Var.f) {
                long j7 = g2cVar.k;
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
            wl2 wl2Var = new wl2(h2cVar, j, j5, zy6Var.h);
            this.o = wl2Var;
            n(wl2Var);
        } catch (xl2 e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((vl2) arrayList.get(i2)).s = this.p;
            }
        }
    }

    @Override // ied, bi0
    public final boolean a(kz6 kz6Var) {
        bi0 bi0Var = this.k;
        return bi0Var.a(kz6Var) && bi0Var.i().e.equals(kz6Var.e);
    }

    @Override // bi0
    public final c07 c(z57 z57Var, v37 v37Var, long j) {
        vl2 vl2Var = new vl2(this.k.c(z57Var, v37Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(vl2Var);
        return vl2Var;
    }

    @Override // st2, bi0
    public final void k() {
        xl2 xl2Var = this.p;
        if (xl2Var != null) {
            throw xl2Var;
        }
        super.k();
    }

    @Override // bi0
    public final void o(c07 c07Var) {
        ArrayList arrayList = this.l;
        k7f.p(arrayList.remove(c07Var));
        this.k.o(((vl2) c07Var).a);
        if (!arrayList.isEmpty() || this.n.e) {
            return;
        }
        wl2 wl2Var = this.o;
        wl2Var.getClass();
        C(wl2Var.e);
    }

    @Override // st2, bi0
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
