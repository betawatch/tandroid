// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yl2 extends ked {
    public final ArrayList l;
    public final i2c m;
    public final az6 n;
    public wl2 o;
    public xl2 p;
    public long q;
    public long r;

    public yl2(oy oyVar) {
        super((bi0) oyVar.c);
        this.n = new az6((zy6) oyVar.d);
        this.l = new ArrayList();
        this.m = new i2c();
    }

    @Override // ked
    public final void A(j2c j2cVar) {
        if (this.p != null) {
            return;
        }
        C(j2cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056 A[LOOP:1: B:33:0x0054->B:34:0x0056, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(j2c j2cVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        i2c i2cVar = this.m;
        j2cVar.n(0, i2cVar);
        long j4 = i2cVar.o;
        ArrayList arrayList = this.l;
        boolean isEmpty = arrayList.isEmpty();
        az6 az6Var = this.n;
        long j5 = Long.MIN_VALUE;
        if (isEmpty || this.o == null || az6Var.e) {
            j = az6Var.b;
            long j6 = az6Var.d;
            if (az6Var.f) {
                long j7 = i2cVar.k;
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
            wl2 wl2Var = new wl2(j2cVar, j, j5, az6Var.h);
            this.o = wl2Var;
            n(wl2Var);
        } catch (xl2 e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((vl2) arrayList.get(i2)).s = this.p;
            }
        }
    }

    @Override // ked, bi0
    public final boolean a(lz6 lz6Var) {
        bi0 bi0Var = this.k;
        return bi0Var.a(lz6Var) && bi0Var.i().e.equals(lz6Var.e);
    }

    @Override // bi0
    public final d07 c(a67 a67Var, w37 w37Var, long j) {
        vl2 vl2Var = new vl2(this.k.c(a67Var, w37Var, j), !this.n.g, this.q, this.r, 0);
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
    public final void o(d07 d07Var) {
        ArrayList arrayList = this.l;
        m7f.p(arrayList.remove(d07Var));
        this.k.o(((vl2) d07Var).a);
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
