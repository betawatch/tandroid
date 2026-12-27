// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vn2 extends c9f {
    public final boolean l;
    public final ArrayList m;
    public final mud n;
    public m57 o;
    public tn2 p;
    public un2 q;
    public long r;
    public long s;

    public vn2(w94 w94Var) {
        super((kj0) w94Var.d);
        this.o = new m57((l57) w94Var.e);
        this.l = w94Var.b;
        this.m = new ArrayList();
        this.n = new mud();
    }

    @Override // c9f
    public final void A(nud nudVar) {
        if (this.q != null) {
            return;
        }
        C(nudVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058 A[LOOP:1: B:33:0x0056->B:34:0x0058, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(nud nudVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        mud mudVar = this.n;
        nudVar.n(0, mudVar);
        long j4 = mudVar.o;
        ArrayList arrayList = this.m;
        long j5 = Long.MIN_VALUE;
        if (arrayList.isEmpty() || this.p == null || this.o.e) {
            m57 m57Var = this.o;
            j = m57Var.b;
            long j6 = m57Var.d;
            if (m57Var.f) {
                long j7 = mudVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.r = j4 + j;
                    this.s = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        ((sn2) arrayList.get(i)).b(this.r, this.s);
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
            tn2 tn2Var = new tn2(nudVar, j, j5, this.o.h);
            this.p = tn2Var;
            n(tn2Var);
        } catch (un2 e) {
            this.q = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((sn2) arrayList.get(i2)).w = this.q;
            }
        }
    }

    @Override // c9f, kj0
    public final boolean a(x57 x57Var) {
        kj0 kj0Var = this.k;
        if (kj0Var.a(x57Var)) {
            return this.l || kj0Var.i().e.equals(x57Var.e);
        }
        return false;
    }

    @Override // kj0
    public final o67 c(jc7 jc7Var, s63 s63Var, long j) {
        sn2 sn2Var = new sn2(this.k.c(jc7Var, s63Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(sn2Var);
        return sn2Var;
    }

    @Override // rv2, kj0
    public final void k() {
        un2 un2Var = this.q;
        if (un2Var != null) {
            throw un2Var;
        }
        super.k();
    }

    @Override // kj0
    public final void o(o67 o67Var) {
        ArrayList arrayList = this.m;
        v2h.q(arrayList.remove(o67Var));
        this.k.o(((sn2) o67Var).a);
        if (!arrayList.isEmpty() || this.o.e) {
            return;
        }
        tn2 tn2Var = this.p;
        tn2Var.getClass();
        C(tn2Var.e);
    }

    @Override // rv2, kj0
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override // c9f, kj0
    public final void t(x57 x57Var) {
        tn2 tn2Var;
        tn2 tn2Var2;
        boolean z = this.l;
        if (z) {
            m57 m57Var = this.o;
            this.o = x57Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (tn2Var2 = this.p) != null && !this.o.e) {
                    long j = tn2Var2.e.m(0, this.n, 0L).k;
                    long j2 = m57Var.f ? -j : 0L;
                    m57 m57Var2 = this.o;
                    long j3 = m57Var2.f ? j : 0L;
                    long j4 = this.r;
                    long j5 = m57Var2.b;
                    long j6 = (((j2 + j3) + j5) - m57Var.b) + j4;
                    this.r = j6;
                    long j7 = m57Var2.d;
                    this.s = j7 != Long.MIN_VALUE ? (j6 + j7) - j5 : Long.MIN_VALUE;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((sn2) arrayList.get(i)).b(this.r, this.s);
                    }
                }
            }
        }
        tn2 tn2Var3 = this.p;
        super.t(x57Var);
        if (z && (tn2Var = this.p) != null && tn2Var == tn2Var3) {
            C(tn2Var.e);
        }
    }
}
