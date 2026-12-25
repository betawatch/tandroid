// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x67 {
    public final lf3 c;
    public final a0c d;
    public final yx3 e;
    public long f;
    public int g;
    public boolean h;
    public v67 i;
    public final v67[] j;
    public final v67[] k;
    public v67 l;
    public v67 m;
    public int n;
    public Object o;
    public long p;
    public final ibc a = new ibc();
    public final kbc b = new kbc();
    public ArrayList q = new ArrayList();

    public x67(lf3 lf3Var, a0c a0cVar, yx3 yx3Var, int i) {
        this.c = lf3Var;
        this.d = a0cVar;
        this.e = yx3Var;
        this.j = new v67[i];
        this.k = new v67[i];
    }

    public static boolean m(v67[] v67VarArr, long[] jArr, v67 v67Var, long j) {
        for (int i = 0; i < v67VarArr.length; i++) {
            v67 v67Var2 = v67VarArr[i];
            if (v67Var2 != null) {
                v67 v67Var3 = v67Var;
                do {
                    v67Var3 = v67Var3.m;
                    if (v67Var3 == null) {
                        if (v67Var2 == v67Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (v67Var3 != v67Var2);
                return true;
            }
        }
        return false;
    }

    public static qc7 t(lbc lbcVar, Object obj, long j, long j2, kbc kbcVar, ibc ibcVar) {
        lbcVar.g(obj, ibcVar);
        lbcVar.n(ibcVar.c, kbcVar);
        lbcVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                ibcVar.f(0);
            }
            ibcVar.g(0);
        }
        lbcVar.g(obj, ibcVar);
        int c = ibcVar.c(j);
        return c == -1 ? new qc7(obj, j2, ibcVar.b(j)) : new qc7(obj, c, ibcVar.e(c), j2, -1);
    }

    public final v67 a() {
        v67 v67Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            v67[] v67VarArr = this.j;
            if (i2 >= v67VarArr.length) {
                break;
            }
            if (this.i.equals(v67VarArr[i2])) {
                v67VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            v67[] v67VarArr2 = this.k;
            int length = v67VarArr2.length;
            v67Var = this.i;
            if (i >= length) {
                break;
            }
            if (v67Var.equals(v67VarArr2[i])) {
                v67VarArr2[i] = this.i.m;
            }
            i++;
        }
        v67Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            v67 v67Var2 = this.i;
            this.o = v67Var2.b;
            this.p = v67Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        v67 v67Var = this.i;
        v67Var.getClass();
        this.o = v67Var.b;
        this.p = v67Var.g.a.d;
        while (v67Var != null) {
            v67Var.i();
            v67Var = v67Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final v67 c() {
        v67 v67Var = this.i;
        while (v67Var != null) {
            for (v67 v67Var2 : this.k) {
                if (v67Var == v67Var2) {
                    return v67Var;
                }
            }
            v67Var = v67Var.m;
        }
        return v67Var;
    }

    public final v67 d() {
        v67 v67Var = this.i;
        while (v67Var != null) {
            for (v67 v67Var2 : this.j) {
                if (v67Var == v67Var2) {
                    return v67Var;
                }
            }
            v67Var = v67Var.m;
        }
        return v67Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final w67 e(lbc lbcVar, v67 v67Var, long j) {
        lbc lbcVar2;
        ha haVar;
        w67 w67Var;
        qc7 qc7Var;
        lbc lbcVar3;
        Object obj;
        ibc ibcVar;
        long j2;
        long j3;
        kbc kbcVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        w67 w67Var2 = v67Var.g;
        long j7 = (v67Var.p + w67Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!w67Var2.g) {
            qc7 qc7Var2 = w67Var2.a;
            Object obj2 = qc7Var2.a;
            int i = qc7Var2.e;
            ibc ibcVar2 = this.a;
            lbcVar.g(obj2, ibcVar2);
            if (!qc7Var2.c()) {
                if (i != -1) {
                    ibcVar2.f(i);
                }
                int e = ibcVar2.e(i);
                ibcVar2.g(i);
                ha haVar2 = ha.c;
                if (e != haVar2.a(i).a) {
                    return i(lbcVar, qc7Var2.a, qc7Var2.e, e, w67Var2.e, qc7Var2.d);
                }
                lbcVar.g(obj2, ibcVar2);
                ibcVar2.d(i);
                haVar2.a(i).getClass();
                return j(lbcVar, qc7Var2.a, 0L, -9223372036854775807L, w67Var2.e, qc7Var2.d);
            }
            int i2 = qc7Var2.b;
            ha haVar3 = ha.c;
            int i3 = haVar3.a(i2).a;
            if (i3 != -1) {
                int a = haVar3.a(i2).a(qc7Var2.c);
                if (a < i3) {
                    return i(lbcVar, qc7Var2.a, i2, a, w67Var2.d, qc7Var2.d);
                }
                long j10 = w67Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = ibcVar2.c;
                    long j11 = ibcVar2.d;
                    kbc kbcVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        lbcVar.n(i4, kbcVar2);
                        if (kbcVar2.h && !kbcVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    lbcVar2 = lbcVar;
                    haVar = haVar3;
                    long j12 = j9;
                    Pair j13 = lbcVar2.j(kbcVar2, ibcVar2, ibcVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    lbcVar2 = lbcVar;
                    haVar = haVar3;
                }
                int i5 = qc7Var2.b;
                lbcVar2.g(obj2, ibcVar2);
                ibcVar2.d(i5);
                haVar.a(i5).getClass();
                return j(lbcVar2, qc7Var2.a, Math.max(0L, j10), j9, w67Var2.d, qc7Var2.d);
            }
            return null;
        }
        w67 w67Var3 = v67Var.g;
        qc7 qc7Var3 = w67Var3.a;
        long j14 = w67Var3.d;
        int b = lbcVar.b(qc7Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        ibc ibcVar3 = this.a;
        kbc kbcVar3 = this.b;
        int d = lbcVar.d(b, ibcVar3, kbcVar3, i6, z);
        if (d != -1) {
            int i7 = lbcVar.f(d, ibcVar3, true).c;
            Object obj3 = ibcVar3.b;
            obj3.getClass();
            long j15 = qc7Var3.d;
            w67Var = null;
            if (lbcVar.m(i7, kbcVar3, 0L).m == d) {
                int i8 = ibcVar3.c;
                if (ibcVar3.d == -9223372036854775807L) {
                    lbcVar.n(i8, kbcVar3);
                    if (kbcVar3.h && !kbcVar3.j) {
                        j5 = Math.max(0L, j7);
                        qc7Var = qc7Var3;
                        long j16 = j5;
                        j6 = lbcVar.j(kbcVar3, ibcVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            v67 v67Var2 = v67Var.m;
                            if (v67Var2 == null || !v67Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = v67Var2.g.a.d;
                            }
                            lbcVar3 = lbcVar;
                            j3 = j16;
                            kbcVar = kbcVar3;
                            ibcVar = ibcVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                qc7Var = qc7Var3;
                long j162 = j5;
                j6 = lbcVar.j(kbcVar3, ibcVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                qc7Var = qc7Var3;
                lbcVar3 = lbcVar;
                obj = obj3;
                ibcVar = ibcVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                kbcVar = kbcVar3;
                j4 = 0;
            }
            qc7 t = t(lbcVar3, obj, j4, j2, kbcVar, ibcVar);
            long j17 = j4;
            ibc ibcVar4 = ibcVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                lbcVar3.g(qc7Var.a, ibcVar4).getClass();
                if (ha.c.a > 0) {
                    ibcVar4.g(0);
                }
            }
            return h(lbcVar3, t, j8, j17, j3);
        }
        w67Var = null;
        return w67Var;
    }

    public final v67 f() {
        v67[] v67VarArr = this.j;
        if (v67VarArr.length == 0) {
            return null;
        }
        v67 v67Var = v67VarArr[0];
        for (v67 v67Var2 = this.i; v67Var2 != null; v67Var2 = v67Var2.m) {
            int length = v67VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (v67Var2 == v67VarArr[i]) {
                    v67Var = v67Var2;
                    break;
                }
                i++;
            }
        }
        return v67Var;
    }

    public final long g(lbc lbcVar, qc7 qc7Var) {
        Object obj = qc7Var.a;
        ibc ibcVar = this.a;
        lbcVar.g(obj, ibcVar);
        if (qc7Var.c()) {
            return ibcVar.a(qc7Var.b, qc7Var.c);
        }
        int i = qc7Var.e;
        if (i == -1) {
            return ibcVar.d;
        }
        ibcVar.d(i);
        return 0L;
    }

    public final w67 h(lbc lbcVar, qc7 qc7Var, long j, long j2, long j3) {
        lbcVar.g(qc7Var.a, this.a);
        boolean c = qc7Var.c();
        Object obj = qc7Var.a;
        return c ? i(lbcVar, obj, qc7Var.b, qc7Var.c, j, qc7Var.d) : j(lbcVar, obj, j2, j3, j, qc7Var.d);
    }

    public final w67 i(lbc lbcVar, Object obj, int i, int i2, long j, long j2) {
        qc7 qc7Var = new qc7(obj, i, i2, j2, -1);
        ibc ibcVar = this.a;
        long a = lbcVar.g(obj, ibcVar).a(i, i2);
        if (i2 == ibcVar.e(i)) {
            ha haVar = ha.c;
        }
        ibcVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new w67(qc7Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final w67 j(lbc lbcVar, Object obj, long j, long j2, long j3, long j4) {
        ibc ibcVar = this.a;
        lbcVar.g(obj, ibcVar);
        int b = ibcVar.b(j);
        if (b != -1) {
            ibcVar.g(b);
            ibcVar.g(b);
        }
        qc7 qc7Var = new qc7(obj, j4, b);
        boolean z = !qc7Var.c() && b == -1;
        boolean o = o(lbcVar, qc7Var);
        boolean n = n(lbcVar, qc7Var, z);
        long g = g(lbcVar, qc7Var);
        return new w67(qc7Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final v67 k(int i) {
        return this.k[i];
    }

    public final w67 l(lbc lbcVar, w67 w67Var) {
        qc7 qc7Var = w67Var.a;
        int i = qc7Var.e;
        boolean z = !qc7Var.c() && i == -1;
        boolean o = o(lbcVar, qc7Var);
        boolean n = n(lbcVar, qc7Var, z);
        long g = g(lbcVar, qc7Var);
        Object obj = qc7Var.a;
        ibc ibcVar = this.a;
        lbcVar.g(obj, ibcVar);
        if (qc7Var.c()) {
            ibcVar.g(qc7Var.b);
        } else if (i != -1) {
            ibcVar.g(i);
        }
        return new w67(qc7Var, w67Var.b, w67Var.c, w67Var.d, g, false, z, o, n);
    }

    public final boolean n(lbc lbcVar, qc7 qc7Var, boolean z) {
        int b = lbcVar.b(qc7Var.a);
        ibc ibcVar = this.a;
        int i = lbcVar.f(b, ibcVar, false).c;
        kbc kbcVar = this.b;
        return !lbcVar.m(i, kbcVar, 0L).h && lbcVar.d(b, ibcVar, kbcVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(lbc lbcVar, qc7 qc7Var) {
        boolean z = !qc7Var.c() && qc7Var.e == -1;
        Object obj = qc7Var.a;
        if (z) {
            if (lbcVar.m(lbcVar.g(obj, this.a).c, this.b, 0L).n == lbcVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        v67 v67Var = this.m;
        if (v67Var == null || v67Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                v67 v67Var2 = (v67) this.q.get(i);
                if (!v67Var2.h()) {
                    this.m = v67Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        v67 v67Var;
        v06 p = x06.p();
        for (v67 v67Var2 = this.i; v67Var2 != null; v67Var2 = v67Var2.m) {
            p.c(v67Var2.g.a);
        }
        v67[] v67VarArr = this.j;
        this.d.f(new vt6((Object) this, (Object) p, (Object) ((v67VarArr.length == 0 || (v67Var = v67VarArr[0]) == null) ? null : v67Var.g.a), (byte) 14));
    }

    public final void r(long j) {
        v67 v67Var = this.l;
        if (v67Var != null) {
            tjf.q(v67Var.m == null);
            if (v67Var.e) {
                v67Var.a.w(j - v67Var.p);
            }
        }
    }

    public final int s(v67 v67Var) {
        v67[] v67VarArr;
        v67[] v67VarArr2;
        v67Var.getClass();
        if (v67Var == this.l) {
            return 0;
        }
        this.l = v67Var;
        int i = 0;
        while (true) {
            v67Var = v67Var.m;
            if (v67Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                v67VarArr = this.j;
                int length = v67VarArr.length;
                v67VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (v67Var == v67VarArr[i2]) {
                    v67 v67Var2 = this.i;
                    v67VarArr[i2] = v67Var2;
                    v67VarArr2[i2] = v67Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < v67VarArr2.length; i3++) {
                if (v67Var == v67VarArr2[i3]) {
                    v67VarArr2[i3] = v67VarArr[i3];
                    i |= 2;
                }
            }
            v67Var.i();
            this.n--;
        }
        v67 v67Var3 = this.l;
        v67Var3.getClass();
        if (v67Var3.m != null) {
            v67Var3.b();
            v67Var3.m = null;
            v67Var3.c();
        }
        q();
        return i;
    }

    public final qc7 u(nv8 nv8Var, lbc lbcVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        ibc ibcVar = this.a;
        int i = lbcVar.g(obj, ibcVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = lbcVar.b(obj2)) == -1 || lbcVar.f(b, ibcVar, false).c != i) {
            v67 v67Var = this.i;
            while (true) {
                if (v67Var == null) {
                    v67 v67Var2 = this.i;
                    while (true) {
                        if (v67Var2 != null) {
                            int b2 = lbcVar.b(v67Var2.b);
                            if (b2 != -1 && lbcVar.f(b2, ibcVar, false).c == i) {
                                v = v67Var2.g.a.d;
                                break;
                            }
                            v67Var2 = v67Var2.m;
                        } else {
                            v = v(obj);
                            if (v == -1) {
                                v = this.f;
                                this.f = 1 + v;
                                if (this.i == null) {
                                    this.o = obj;
                                    this.p = v;
                                }
                            }
                        }
                    }
                } else {
                    if (v67Var.b.equals(obj)) {
                        v = v67Var.g.a.d;
                        break;
                    }
                    v67Var = v67Var.m;
                }
            }
        } else {
            v = this.p;
        }
        kbc kbcVar = this.b;
        if (!z && !z2) {
            qc7 qc7Var = nv8Var.b;
            long j2 = v;
            qc7 t = t(lbcVar, obj, j, j2, kbcVar, ibcVar);
            if (qc7Var.c() && qc7Var.equals(t)) {
                return qc7Var;
            }
            lbcVar.g(obj, ibcVar);
            return new qc7(obj, j2, ibcVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        lbcVar.g(obj3, ibcVar);
        lbcVar.n(ibcVar.c, kbcVar);
        int b3 = lbcVar.b(obj);
        boolean z4 = false;
        while (b3 >= kbcVar.m) {
            lbcVar.f(b3, ibcVar, true);
            boolean z5 = ha.c.a <= 0 ? z3 : true;
            z4 |= z5;
            kbc kbcVar2 = kbcVar;
            if (ibcVar.c(ibcVar.d) != -1) {
                obj3 = ibcVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || ibcVar.d != 0)) {
                kbcVar = kbcVar2;
                break;
            }
            b3--;
            z3 = false;
            kbcVar = kbcVar2;
        }
        qc7 t2 = t(lbcVar, obj3, j, j3, kbcVar, ibcVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            lbcVar.g(obj4, ibcVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new qc7(obj4, t2.d, ibcVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            v67 v67Var = (v67) this.q.get(i);
            if (v67Var.b.equals(obj)) {
                return v67Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(lbc lbcVar) {
        lbc lbcVar2;
        v67 v67Var;
        v67 v67Var2 = this.i;
        if (v67Var2 == null) {
            return 0;
        }
        int b = lbcVar.b(v67Var2.b);
        while (true) {
            lbcVar2 = lbcVar;
            b = lbcVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                v67Var = v67Var2.m;
                if (v67Var == null || v67Var2.g.g) {
                    break;
                }
                v67Var2 = v67Var;
            }
            if (b == -1 || v67Var == null || lbcVar2.b(v67Var.b) != b) {
                break;
            }
            v67Var2 = v67Var;
            lbcVar = lbcVar2;
        }
        int s = s(v67Var2);
        v67Var2.g = l(lbcVar2, v67Var2.g);
        return s;
    }

    public final int x(lbc lbcVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        w67 b;
        v67 v67Var = null;
        for (v67 v67Var2 = this.i; v67Var2 != null; v67Var2 = v67Var2.m) {
            w67 w67Var = v67Var2.g;
            qc7 qc7Var = w67Var.a;
            if (v67Var != null) {
                w67 e = e(lbcVar, v67Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = w67Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = w67Var.b;
                    i = 0;
                    if (qc7Var.equals(e.a)) {
                        if (j5 == j3) {
                            b = e;
                        } else if (j4 != -9223372036854775807L) {
                            long j6 = e.c;
                            if (j6 != -9223372036854775807L) {
                                if (Math.abs((j3 - j6) - (j5 - j4)) < 5000000) {
                                    b = e.b(j5, j4);
                                }
                            }
                        }
                    }
                }
                return s(v67Var);
            }
            b = l(lbcVar, w67Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = w67Var.d;
            long j8 = w67Var.e;
            w67 a = b.a(j7);
            v67Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + v67Var2.p;
                int i2 = (a.f || !m(this.j, jArr, v67Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, v67Var2, j10);
                int s = s(v67Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && qc7Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            v67Var = v67Var2;
        }
        return 0;
    }
}
