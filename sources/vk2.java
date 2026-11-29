// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vk2 extends s6d {
    public final ArrayList l;
    public final bvb m;
    public final su6 n;
    public tk2 o;
    public uk2 p;
    public long q;
    public long r;

    public vk2(ry ryVar) {
        super((sh0) ryVar.c);
        this.n = new su6((ru6) ryVar.d);
        this.l = new ArrayList();
        this.m = new bvb();
    }

    @Override // s6d
    public final void A(cvb cvbVar) {
        if (this.p != null) {
            return;
        }
        C(cvbVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056 A[LOOP:1: B:33:0x0054->B:34:0x0056, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(cvb cvbVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        bvb bvbVar = this.m;
        cvbVar.n(0, bvbVar);
        long j4 = bvbVar.o;
        ArrayList arrayList = this.l;
        boolean isEmpty = arrayList.isEmpty();
        su6 su6Var = this.n;
        long j5 = Long.MIN_VALUE;
        if (isEmpty || this.o == null || su6Var.e) {
            j = su6Var.b;
            long j6 = su6Var.d;
            if (su6Var.f) {
                long j7 = bvbVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.q = j4 + j;
                    this.r = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        sk2 sk2Var = (sk2) arrayList.get(i);
                        long j8 = this.q;
                        long j9 = this.r;
                        sk2Var.n = j8;
                        sk2Var.r = j9;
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
            tk2 tk2Var = new tk2(cvbVar, j, j5, su6Var.h);
            this.o = tk2Var;
            n(tk2Var);
        } catch (uk2 e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((sk2) arrayList.get(i2)).s = this.p;
            }
        }
    }

    @Override // s6d, sh0
    public final boolean a(dv6 dv6Var) {
        sh0 sh0Var = this.k;
        return sh0Var.a(dv6Var) && sh0Var.i().e.equals(dv6Var.e);
    }

    @Override // sh0
    public final vv6 c(s17 s17Var, oz6 oz6Var, long j) {
        sk2 sk2Var = new sk2(this.k.c(s17Var, oz6Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(sk2Var);
        return sk2Var;
    }

    @Override // is2, sh0
    public final void k() {
        uk2 uk2Var = this.p;
        if (uk2Var != null) {
            throw uk2Var;
        }
        super.k();
    }

    @Override // sh0
    public final void o(vv6 vv6Var) {
        ArrayList arrayList = this.l;
        kze.p(arrayList.remove(vv6Var));
        this.k.o(((sk2) vv6Var).a);
        if (!arrayList.isEmpty() || this.n.e) {
            return;
        }
        tk2 tk2Var = this.o;
        tk2Var.getClass();
        C(tk2Var.e);
    }

    @Override // is2, sh0
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
