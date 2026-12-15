// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yl2 extends zdd {
    public final ArrayList l;
    public final z1c m;
    public final wy6 n;
    public wl2 o;
    public xl2 p;
    public long q;
    public long r;

    public yl2(oy oyVar) {
        super((bi0) oyVar.c);
        this.n = new wy6((vy6) oyVar.d);
        this.l = new ArrayList();
        this.m = new z1c();
    }

    @Override // zdd
    public final void A(a2c a2cVar) {
        if (this.p != null) {
            return;
        }
        C(a2cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056 A[LOOP:1: B:33:0x0054->B:34:0x0056, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(a2c a2cVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        z1c z1cVar = this.m;
        a2cVar.n(0, z1cVar);
        long j4 = z1cVar.o;
        ArrayList arrayList = this.l;
        boolean isEmpty = arrayList.isEmpty();
        wy6 wy6Var = this.n;
        long j5 = Long.MIN_VALUE;
        if (isEmpty || this.o == null || wy6Var.e) {
            j = wy6Var.b;
            long j6 = wy6Var.d;
            if (wy6Var.f) {
                long j7 = z1cVar.k;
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
            wl2 wl2Var = new wl2(a2cVar, j, j5, wy6Var.h);
            this.o = wl2Var;
            n(wl2Var);
        } catch (xl2 e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((vl2) arrayList.get(i2)).s = this.p;
            }
        }
    }

    @Override // zdd, bi0
    public final boolean a(hz6 hz6Var) {
        bi0 bi0Var = this.k;
        return bi0Var.a(hz6Var) && bi0Var.i().e.equals(hz6Var.e);
    }

    @Override // bi0
    public final zz6 c(w57 w57Var, s37 s37Var, long j) {
        vl2 vl2Var = new vl2(this.k.c(w57Var, s37Var, j), !this.n.g, this.q, this.r, 0);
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
    public final void o(zz6 zz6Var) {
        ArrayList arrayList = this.l;
        a7f.p(arrayList.remove(zz6Var));
        this.k.o(((vl2) zz6Var).a);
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
