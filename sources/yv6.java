// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yv6 {
    public final mb3 c;
    public final xjb d;
    public final ks3 e;
    public long f;
    public int g;
    public boolean h;
    public wv6 i;
    public final wv6[] j;
    public final wv6[] k;
    public wv6 l;
    public wv6 m;
    public int n;
    public Object o;
    public long p;
    public final zub a = new zub();
    public final bvb b = new bvb();
    public ArrayList q = new ArrayList();

    public yv6(mb3 mb3Var, xjb xjbVar, ks3 ks3Var, int i) {
        this.c = mb3Var;
        this.d = xjbVar;
        this.e = ks3Var;
        this.j = new wv6[i];
        this.k = new wv6[i];
    }

    public static boolean m(wv6[] wv6VarArr, long[] jArr, wv6 wv6Var, long j) {
        for (int i = 0; i < wv6VarArr.length; i++) {
            wv6 wv6Var2 = wv6VarArr[i];
            if (wv6Var2 != null) {
                wv6 wv6Var3 = wv6Var;
                do {
                    wv6Var3 = wv6Var3.m;
                    if (wv6Var3 == null) {
                        if (wv6Var2 == wv6Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (wv6Var3 != wv6Var2);
                return true;
            }
        }
        return false;
    }

    public static s17 t(cvb cvbVar, Object obj, long j, long j2, bvb bvbVar, zub zubVar) {
        cvbVar.g(obj, zubVar);
        cvbVar.n(zubVar.c, bvbVar);
        cvbVar.b(obj);
        int i = ea.c.a;
        if (i != 0) {
            if (i == 1) {
                zubVar.f(0);
            }
            zubVar.g(0);
        }
        cvbVar.g(obj, zubVar);
        int c = zubVar.c(j);
        return c == -1 ? new s17(obj, j2, zubVar.b(j)) : new s17(obj, c, zubVar.e(c), j2, -1);
    }

    public final wv6 a() {
        wv6 wv6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            wv6[] wv6VarArr = this.j;
            if (i2 >= wv6VarArr.length) {
                break;
            }
            if (this.i.equals(wv6VarArr[i2])) {
                wv6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            wv6[] wv6VarArr2 = this.k;
            int length = wv6VarArr2.length;
            wv6Var = this.i;
            if (i >= length) {
                break;
            }
            if (wv6Var.equals(wv6VarArr2[i])) {
                wv6VarArr2[i] = this.i.m;
            }
            i++;
        }
        wv6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            wv6 wv6Var2 = this.i;
            this.o = wv6Var2.b;
            this.p = wv6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        wv6 wv6Var = this.i;
        wv6Var.getClass();
        this.o = wv6Var.b;
        this.p = wv6Var.g.a.d;
        while (wv6Var != null) {
            wv6Var.i();
            wv6Var = wv6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final wv6 c() {
        wv6 wv6Var = this.i;
        while (wv6Var != null) {
            for (wv6 wv6Var2 : this.k) {
                if (wv6Var == wv6Var2) {
                    return wv6Var;
                }
            }
            wv6Var = wv6Var.m;
        }
        return wv6Var;
    }

    public final wv6 d() {
        wv6 wv6Var = this.i;
        while (wv6Var != null) {
            for (wv6 wv6Var2 : this.j) {
                if (wv6Var == wv6Var2) {
                    return wv6Var;
                }
            }
            wv6Var = wv6Var.m;
        }
        return wv6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xv6 e(cvb cvbVar, wv6 wv6Var, long j) {
        cvb cvbVar2;
        ea eaVar;
        xv6 xv6Var;
        s17 s17Var;
        cvb cvbVar3;
        Object obj;
        zub zubVar;
        long j2;
        long j3;
        bvb bvbVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        xv6 xv6Var2 = wv6Var.g;
        long j7 = (wv6Var.p + xv6Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!xv6Var2.g) {
            s17 s17Var2 = xv6Var2.a;
            Object obj2 = s17Var2.a;
            int i = s17Var2.e;
            zub zubVar2 = this.a;
            cvbVar.g(obj2, zubVar2);
            if (!s17Var2.c()) {
                if (i != -1) {
                    zubVar2.f(i);
                }
                int e = zubVar2.e(i);
                zubVar2.g(i);
                ea eaVar2 = ea.c;
                if (e != eaVar2.a(i).a) {
                    return i(cvbVar, s17Var2.a, s17Var2.e, e, xv6Var2.e, s17Var2.d);
                }
                cvbVar.g(obj2, zubVar2);
                zubVar2.d(i);
                eaVar2.a(i).getClass();
                return j(cvbVar, s17Var2.a, 0L, -9223372036854775807L, xv6Var2.e, s17Var2.d);
            }
            int i2 = s17Var2.b;
            ea eaVar3 = ea.c;
            int i3 = eaVar3.a(i2).a;
            if (i3 != -1) {
                int a = eaVar3.a(i2).a(s17Var2.c);
                if (a < i3) {
                    return i(cvbVar, s17Var2.a, i2, a, xv6Var2.d, s17Var2.d);
                }
                long j10 = xv6Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = zubVar2.c;
                    long j11 = zubVar2.d;
                    bvb bvbVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        cvbVar.n(i4, bvbVar2);
                        if (bvbVar2.h && !bvbVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    cvbVar2 = cvbVar;
                    eaVar = eaVar3;
                    long j12 = j9;
                    Pair j13 = cvbVar2.j(bvbVar2, zubVar2, zubVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    cvbVar2 = cvbVar;
                    eaVar = eaVar3;
                }
                int i5 = s17Var2.b;
                cvbVar2.g(obj2, zubVar2);
                zubVar2.d(i5);
                eaVar.a(i5).getClass();
                return j(cvbVar2, s17Var2.a, Math.max(0L, j10), j9, xv6Var2.d, s17Var2.d);
            }
            return null;
        }
        xv6 xv6Var3 = wv6Var.g;
        s17 s17Var3 = xv6Var3.a;
        long j14 = xv6Var3.d;
        int b = cvbVar.b(s17Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        zub zubVar3 = this.a;
        bvb bvbVar3 = this.b;
        int d = cvbVar.d(b, zubVar3, bvbVar3, i6, z);
        if (d != -1) {
            int i7 = cvbVar.f(d, zubVar3, true).c;
            Object obj3 = zubVar3.b;
            obj3.getClass();
            long j15 = s17Var3.d;
            xv6Var = null;
            if (cvbVar.m(i7, bvbVar3, 0L).m == d) {
                int i8 = zubVar3.c;
                if (zubVar3.d == -9223372036854775807L) {
                    cvbVar.n(i8, bvbVar3);
                    if (bvbVar3.h && !bvbVar3.j) {
                        j5 = Math.max(0L, j7);
                        s17Var = s17Var3;
                        long j16 = j5;
                        j6 = cvbVar.j(bvbVar3, zubVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            wv6 wv6Var2 = wv6Var.m;
                            if (wv6Var2 == null || !wv6Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = wv6Var2.g.a.d;
                            }
                            cvbVar3 = cvbVar;
                            j3 = j16;
                            bvbVar = bvbVar3;
                            zubVar = zubVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                s17Var = s17Var3;
                long j162 = j5;
                j6 = cvbVar.j(bvbVar3, zubVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                s17Var = s17Var3;
                cvbVar3 = cvbVar;
                obj = obj3;
                zubVar = zubVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                bvbVar = bvbVar3;
                j4 = 0;
            }
            s17 t = t(cvbVar3, obj, j4, j2, bvbVar, zubVar);
            long j17 = j4;
            zub zubVar4 = zubVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                cvbVar3.g(s17Var.a, zubVar4).getClass();
                if (ea.c.a > 0) {
                    zubVar4.g(0);
                }
            }
            return h(cvbVar3, t, j8, j17, j3);
        }
        xv6Var = null;
        return xv6Var;
    }

    public final wv6 f() {
        wv6[] wv6VarArr = this.j;
        if (wv6VarArr.length == 0) {
            return null;
        }
        wv6 wv6Var = wv6VarArr[0];
        for (wv6 wv6Var2 = this.i; wv6Var2 != null; wv6Var2 = wv6Var2.m) {
            int length = wv6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (wv6Var2 == wv6VarArr[i]) {
                    wv6Var = wv6Var2;
                    break;
                }
                i++;
            }
        }
        return wv6Var;
    }

    public final long g(cvb cvbVar, s17 s17Var) {
        Object obj = s17Var.a;
        zub zubVar = this.a;
        cvbVar.g(obj, zubVar);
        if (s17Var.c()) {
            return zubVar.a(s17Var.b, s17Var.c);
        }
        int i = s17Var.e;
        if (i == -1) {
            return zubVar.d;
        }
        zubVar.d(i);
        return 0L;
    }

    public final xv6 h(cvb cvbVar, s17 s17Var, long j, long j2, long j3) {
        cvbVar.g(s17Var.a, this.a);
        boolean c = s17Var.c();
        Object obj = s17Var.a;
        return c ? i(cvbVar, obj, s17Var.b, s17Var.c, j, s17Var.d) : j(cvbVar, obj, j2, j3, j, s17Var.d);
    }

    public final xv6 i(cvb cvbVar, Object obj, int i, int i2, long j, long j2) {
        s17 s17Var = new s17(obj, i, i2, j2, -1);
        zub zubVar = this.a;
        long a = cvbVar.g(obj, zubVar).a(i, i2);
        if (i2 == zubVar.e(i)) {
            ea eaVar = ea.c;
        }
        zubVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new xv6(s17Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final xv6 j(cvb cvbVar, Object obj, long j, long j2, long j3, long j4) {
        zub zubVar = this.a;
        cvbVar.g(obj, zubVar);
        int b = zubVar.b(j);
        if (b != -1) {
            zubVar.g(b);
            zubVar.g(b);
        }
        s17 s17Var = new s17(obj, j4, b);
        boolean z = !s17Var.c() && b == -1;
        boolean o = o(cvbVar, s17Var);
        boolean n = n(cvbVar, s17Var, z);
        long g = g(cvbVar, s17Var);
        return new xv6(s17Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final wv6 k(int i) {
        return this.k[i];
    }

    public final xv6 l(cvb cvbVar, xv6 xv6Var) {
        s17 s17Var = xv6Var.a;
        int i = s17Var.e;
        boolean z = !s17Var.c() && i == -1;
        boolean o = o(cvbVar, s17Var);
        boolean n = n(cvbVar, s17Var, z);
        long g = g(cvbVar, s17Var);
        Object obj = s17Var.a;
        zub zubVar = this.a;
        cvbVar.g(obj, zubVar);
        if (s17Var.c()) {
            zubVar.g(s17Var.b);
        } else if (i != -1) {
            zubVar.g(i);
        }
        return new xv6(s17Var, xv6Var.b, xv6Var.c, xv6Var.d, g, false, z, o, n);
    }

    public final boolean n(cvb cvbVar, s17 s17Var, boolean z) {
        int b = cvbVar.b(s17Var.a);
        zub zubVar = this.a;
        int i = cvbVar.f(b, zubVar, false).c;
        bvb bvbVar = this.b;
        return !cvbVar.m(i, bvbVar, 0L).h && cvbVar.d(b, zubVar, bvbVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(cvb cvbVar, s17 s17Var) {
        boolean z = !s17Var.c() && s17Var.e == -1;
        Object obj = s17Var.a;
        if (z) {
            if (cvbVar.m(cvbVar.g(obj, this.a).c, this.b, 0L).n == cvbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        wv6 wv6Var = this.m;
        if (wv6Var == null || wv6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                wv6 wv6Var2 = (wv6) this.q.get(i);
                if (!wv6Var2.h()) {
                    this.m = wv6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        wv6 wv6Var;
        hq5 p = kq5.p();
        for (wv6 wv6Var2 = this.i; wv6Var2 != null; wv6Var2 = wv6Var2.m) {
            p.c(wv6Var2.g.a);
        }
        wv6[] wv6VarArr = this.j;
        this.d.e(new aj6(this, p, (wv6VarArr.length == 0 || (wv6Var = wv6VarArr[0]) == null) ? null : wv6Var.g.a, (byte) 9));
    }

    public final void r(long j) {
        wv6 wv6Var = this.l;
        if (wv6Var != null) {
            kze.p(wv6Var.m == null);
            if (wv6Var.e) {
                wv6Var.a.u(j - wv6Var.p);
            }
        }
    }

    public final int s(wv6 wv6Var) {
        wv6[] wv6VarArr;
        wv6[] wv6VarArr2;
        wv6Var.getClass();
        if (wv6Var == this.l) {
            return 0;
        }
        this.l = wv6Var;
        int i = 0;
        while (true) {
            wv6Var = wv6Var.m;
            if (wv6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                wv6VarArr = this.j;
                int length = wv6VarArr.length;
                wv6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (wv6Var == wv6VarArr[i2]) {
                    wv6 wv6Var2 = this.i;
                    wv6VarArr[i2] = wv6Var2;
                    wv6VarArr2[i2] = wv6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < wv6VarArr2.length; i3++) {
                if (wv6Var == wv6VarArr2[i3]) {
                    wv6VarArr2[i3] = wv6VarArr[i3];
                    i |= 2;
                }
            }
            wv6Var.i();
            this.n--;
        }
        wv6 wv6Var3 = this.l;
        wv6Var3.getClass();
        if (wv6Var3.m != null) {
            wv6Var3.b();
            wv6Var3.m = null;
            wv6Var3.c();
        }
        q();
        return i;
    }

    public final s17 u(yh8 yh8Var, cvb cvbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        zub zubVar = this.a;
        int i = cvbVar.g(obj, zubVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = cvbVar.b(obj2)) == -1 || cvbVar.f(b, zubVar, false).c != i) {
            wv6 wv6Var = this.i;
            while (true) {
                if (wv6Var == null) {
                    wv6 wv6Var2 = this.i;
                    while (true) {
                        if (wv6Var2 != null) {
                            int b2 = cvbVar.b(wv6Var2.b);
                            if (b2 != -1 && cvbVar.f(b2, zubVar, false).c == i) {
                                v = wv6Var2.g.a.d;
                                break;
                            }
                            wv6Var2 = wv6Var2.m;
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
                    if (wv6Var.b.equals(obj)) {
                        v = wv6Var.g.a.d;
                        break;
                    }
                    wv6Var = wv6Var.m;
                }
            }
        } else {
            v = this.p;
        }
        bvb bvbVar = this.b;
        if (!z && !z2) {
            s17 s17Var = yh8Var.b;
            long j2 = v;
            s17 t = t(cvbVar, obj, j, j2, bvbVar, zubVar);
            if (s17Var.c() && s17Var.equals(t)) {
                return s17Var;
            }
            cvbVar.g(obj, zubVar);
            return new s17(obj, j2, zubVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        cvbVar.g(obj3, zubVar);
        cvbVar.n(zubVar.c, bvbVar);
        int b3 = cvbVar.b(obj);
        boolean z4 = false;
        while (b3 >= bvbVar.m) {
            cvbVar.f(b3, zubVar, true);
            boolean z5 = ea.c.a <= 0 ? z3 : true;
            z4 |= z5;
            bvb bvbVar2 = bvbVar;
            if (zubVar.c(zubVar.d) != -1) {
                obj3 = zubVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || zubVar.d != 0)) {
                bvbVar = bvbVar2;
                break;
            }
            b3--;
            z3 = false;
            bvbVar = bvbVar2;
        }
        s17 t2 = t(cvbVar, obj3, j, j3, bvbVar, zubVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            cvbVar.g(obj4, zubVar);
            ea.c.a(i2).getClass();
            if (0 != j) {
                return new s17(obj4, t2.d, zubVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            wv6 wv6Var = (wv6) this.q.get(i);
            if (wv6Var.b.equals(obj)) {
                return wv6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(cvb cvbVar) {
        cvb cvbVar2;
        wv6 wv6Var;
        wv6 wv6Var2 = this.i;
        if (wv6Var2 == null) {
            return 0;
        }
        int b = cvbVar.b(wv6Var2.b);
        while (true) {
            cvbVar2 = cvbVar;
            b = cvbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                wv6Var = wv6Var2.m;
                if (wv6Var == null || wv6Var2.g.g) {
                    break;
                }
                wv6Var2 = wv6Var;
            }
            if (b == -1 || wv6Var == null || cvbVar2.b(wv6Var.b) != b) {
                break;
            }
            wv6Var2 = wv6Var;
            cvbVar = cvbVar2;
        }
        int s = s(wv6Var2);
        wv6Var2.g = l(cvbVar2, wv6Var2.g);
        return s;
    }

    public final int x(cvb cvbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        xv6 b;
        wv6 wv6Var = null;
        for (wv6 wv6Var2 = this.i; wv6Var2 != null; wv6Var2 = wv6Var2.m) {
            xv6 xv6Var = wv6Var2.g;
            s17 s17Var = xv6Var.a;
            if (wv6Var != null) {
                xv6 e = e(cvbVar, wv6Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = xv6Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = xv6Var.b;
                    i = 0;
                    if (s17Var.equals(e.a)) {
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
                return s(wv6Var);
            }
            b = l(cvbVar, xv6Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = xv6Var.d;
            long j8 = xv6Var.e;
            xv6 a = b.a(j7);
            wv6Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + wv6Var2.p;
                int i2 = (a.f || !m(this.j, jArr, wv6Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, wv6Var2, j10);
                int s = s(wv6Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && s17Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            wv6Var = wv6Var2;
        }
        return 0;
    }
}
