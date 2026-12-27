// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wn2 extends raf {
    public final boolean l;
    public final ArrayList m;
    public final zvd n;
    public a67 o;
    public un2 p;
    public vn2 q;
    public long r;
    public long s;

    public wn2(x94 x94Var) {
        super((kj0) x94Var.d);
        this.o = new a67((z57) x94Var.e);
        this.l = x94Var.b;
        this.m = new ArrayList();
        this.n = new zvd();
    }

    @Override // raf
    public final void A(awd awdVar) {
        if (this.q != null) {
            return;
        }
        C(awdVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058 A[LOOP:1: B:33:0x0056->B:34:0x0058, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(awd awdVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        zvd zvdVar = this.n;
        awdVar.n(0, zvdVar);
        long j4 = zvdVar.o;
        ArrayList arrayList = this.m;
        long j5 = Long.MIN_VALUE;
        if (arrayList.isEmpty() || this.p == null || this.o.e) {
            a67 a67Var = this.o;
            j = a67Var.b;
            long j6 = a67Var.d;
            if (a67Var.f) {
                long j7 = zvdVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.r = j4 + j;
                    this.s = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        ((tn2) arrayList.get(i)).b(this.r, this.s);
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
            un2 un2Var = new un2(awdVar, j, j5, this.o.h);
            this.p = un2Var;
            n(un2Var);
        } catch (vn2 e) {
            this.q = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((tn2) arrayList.get(i2)).w = this.q;
            }
        }
    }

    @Override // raf, kj0
    public final boolean a(l67 l67Var) {
        kj0 kj0Var = this.k;
        if (kj0Var.a(l67Var)) {
            return this.l || kj0Var.i().e.equals(l67Var.e);
        }
        return false;
    }

    @Override // kj0
    public final c77 c(xc7 xc7Var, t63 t63Var, long j) {
        tn2 tn2Var = new tn2(this.k.c(xc7Var, t63Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(tn2Var);
        return tn2Var;
    }

    @Override // sv2, kj0
    public final void k() {
        vn2 vn2Var = this.q;
        if (vn2Var != null) {
            throw vn2Var;
        }
        super.k();
    }

    @Override // kj0
    public final void o(c77 c77Var) {
        ArrayList arrayList = this.m;
        i4h.q(arrayList.remove(c77Var));
        this.k.o(((tn2) c77Var).a);
        if (!arrayList.isEmpty() || this.o.e) {
            return;
        }
        un2 un2Var = this.p;
        un2Var.getClass();
        C(un2Var.e);
    }

    @Override // sv2, kj0
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override // raf, kj0
    public final void t(l67 l67Var) {
        un2 un2Var;
        un2 un2Var2;
        boolean z = this.l;
        if (z) {
            a67 a67Var = this.o;
            this.o = l67Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (un2Var2 = this.p) != null && !this.o.e) {
                    long j = un2Var2.e.m(0, this.n, 0L).k;
                    long j2 = a67Var.f ? -j : 0L;
                    a67 a67Var2 = this.o;
                    long j3 = a67Var2.f ? j : 0L;
                    long j4 = this.r;
                    long j5 = a67Var2.b;
                    long j6 = (((j2 + j3) + j5) - a67Var.b) + j4;
                    this.r = j6;
                    long j7 = a67Var2.d;
                    this.s = j7 != Long.MIN_VALUE ? (j6 + j7) - j5 : Long.MIN_VALUE;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((tn2) arrayList.get(i)).b(this.r, this.s);
                    }
                }
            }
        }
        un2 un2Var3 = this.p;
        super.t(l67Var);
        if (z && (un2Var = this.p) != null && un2Var == un2Var3) {
            C(un2Var.e);
        }
    }
}
