// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wj2 extends f6d {
    public final ArrayList l;
    public final pub m;
    public final yt6 n;
    public uj2 o;
    public vj2 p;
    public long q;
    public long r;

    public wj2(qx qxVar) {
        super((rg0) qxVar.c);
        this.n = new yt6((xt6) qxVar.d);
        this.l = new ArrayList();
        this.m = new pub();
    }

    @Override // f6d
    public final void A(qub qubVar) {
        if (this.p != null) {
            return;
        }
        C(qubVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056 A[LOOP:1: B:33:0x0054->B:34:0x0056, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(qub qubVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        pub pubVar = this.m;
        qubVar.n(0, pubVar);
        long j4 = pubVar.o;
        ArrayList arrayList = this.l;
        boolean isEmpty = arrayList.isEmpty();
        yt6 yt6Var = this.n;
        long j5 = Long.MIN_VALUE;
        if (isEmpty || this.o == null || yt6Var.e) {
            j = yt6Var.b;
            long j6 = yt6Var.d;
            if (yt6Var.f) {
                long j7 = pubVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.q = j4 + j;
                    this.r = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        tj2 tj2Var = (tj2) arrayList.get(i);
                        long j8 = this.q;
                        long j9 = this.r;
                        tj2Var.n = j8;
                        tj2Var.r = j9;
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
            uj2 uj2Var = new uj2(qubVar, j, j5, yt6Var.h);
            this.o = uj2Var;
            n(uj2Var);
        } catch (vj2 e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((tj2) arrayList.get(i2)).s = this.p;
            }
        }
    }

    @Override // f6d, rg0
    public final boolean a(ju6 ju6Var) {
        rg0 rg0Var = this.k;
        return rg0Var.a(ju6Var) && rg0Var.i().e.equals(ju6Var.e);
    }

    @Override // rg0
    public final bv6 c(z07 z07Var, vy6 vy6Var, long j) {
        tj2 tj2Var = new tj2(this.k.c(z07Var, vy6Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(tj2Var);
        return tj2Var;
    }

    @Override // lr2, rg0
    public final void k() {
        vj2 vj2Var = this.p;
        if (vj2Var != null) {
            throw vj2Var;
        }
        super.k();
    }

    @Override // rg0
    public final void o(bv6 bv6Var) {
        ArrayList arrayList = this.l;
        yye.p(arrayList.remove(bv6Var));
        this.k.o(((tj2) bv6Var).a);
        if (!arrayList.isEmpty() || this.n.e) {
            return;
        }
        uj2 uj2Var = this.o;
        uj2Var.getClass();
        C(uj2Var.e);
    }

    @Override // lr2, rg0
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
