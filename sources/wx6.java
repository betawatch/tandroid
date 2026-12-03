// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wx6 {
    public final dc3 c;
    public final smb d;
    public final iw3 e;
    public long f;
    public int g;
    public boolean h;
    public ux6 i;
    public final ux6[] j;
    public final ux6[] k;
    public ux6 l;
    public ux6 m;
    public int n;
    public Object o;
    public long p;
    public final txb a = new txb();
    public final vxb b = new vxb();
    public ArrayList q = new ArrayList();

    public wx6(dc3 dc3Var, smb smbVar, iw3 iw3Var, int i) {
        this.c = dc3Var;
        this.d = smbVar;
        this.e = iw3Var;
        this.j = new ux6[i];
        this.k = new ux6[i];
    }

    public static boolean m(ux6[] ux6VarArr, long[] jArr, ux6 ux6Var, long j) {
        for (int i = 0; i < ux6VarArr.length; i++) {
            ux6 ux6Var2 = ux6VarArr[i];
            if (ux6Var2 != null) {
                ux6 ux6Var3 = ux6Var;
                do {
                    ux6Var3 = ux6Var3.m;
                    if (ux6Var3 == null) {
                        if (ux6Var2 == ux6Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (ux6Var3 != ux6Var2);
                return true;
            }
        }
        return false;
    }

    public static r37 t(wxb wxbVar, Object obj, long j, long j2, vxb vxbVar, txb txbVar) {
        wxbVar.g(obj, txbVar);
        wxbVar.n(txbVar.c, vxbVar);
        wxbVar.b(obj);
        int i = ea.c.a;
        if (i != 0) {
            if (i == 1) {
                txbVar.f(0);
            }
            txbVar.g(0);
        }
        wxbVar.g(obj, txbVar);
        int c = txbVar.c(j);
        return c == -1 ? new r37(obj, j2, txbVar.b(j)) : new r37(obj, c, txbVar.e(c), j2, -1);
    }

    public final ux6 a() {
        ux6 ux6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            ux6[] ux6VarArr = this.j;
            if (i2 >= ux6VarArr.length) {
                break;
            }
            if (this.i.equals(ux6VarArr[i2])) {
                ux6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            ux6[] ux6VarArr2 = this.k;
            int length = ux6VarArr2.length;
            ux6Var = this.i;
            if (i >= length) {
                break;
            }
            if (ux6Var.equals(ux6VarArr2[i])) {
                ux6VarArr2[i] = this.i.m;
            }
            i++;
        }
        ux6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            ux6 ux6Var2 = this.i;
            this.o = ux6Var2.b;
            this.p = ux6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        ux6 ux6Var = this.i;
        ux6Var.getClass();
        this.o = ux6Var.b;
        this.p = ux6Var.g.a.d;
        while (ux6Var != null) {
            ux6Var.i();
            ux6Var = ux6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final ux6 c() {
        ux6 ux6Var = this.i;
        while (ux6Var != null) {
            for (ux6 ux6Var2 : this.k) {
                if (ux6Var == ux6Var2) {
                    return ux6Var;
                }
            }
            ux6Var = ux6Var.m;
        }
        return ux6Var;
    }

    public final ux6 d() {
        ux6 ux6Var = this.i;
        while (ux6Var != null) {
            for (ux6 ux6Var2 : this.j) {
                if (ux6Var == ux6Var2) {
                    return ux6Var;
                }
            }
            ux6Var = ux6Var.m;
        }
        return ux6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vx6 e(wxb wxbVar, ux6 ux6Var, long j) {
        wxb wxbVar2;
        ea eaVar;
        vx6 vx6Var;
        r37 r37Var;
        wxb wxbVar3;
        Object obj;
        txb txbVar;
        long j2;
        long j3;
        vxb vxbVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        vx6 vx6Var2 = ux6Var.g;
        long j7 = (ux6Var.p + vx6Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!vx6Var2.g) {
            r37 r37Var2 = vx6Var2.a;
            Object obj2 = r37Var2.a;
            int i = r37Var2.e;
            txb txbVar2 = this.a;
            wxbVar.g(obj2, txbVar2);
            if (!r37Var2.c()) {
                if (i != -1) {
                    txbVar2.f(i);
                }
                int e = txbVar2.e(i);
                txbVar2.g(i);
                ea eaVar2 = ea.c;
                if (e != eaVar2.a(i).a) {
                    return i(wxbVar, r37Var2.a, r37Var2.e, e, vx6Var2.e, r37Var2.d);
                }
                wxbVar.g(obj2, txbVar2);
                txbVar2.d(i);
                eaVar2.a(i).getClass();
                return j(wxbVar, r37Var2.a, 0L, -9223372036854775807L, vx6Var2.e, r37Var2.d);
            }
            int i2 = r37Var2.b;
            ea eaVar3 = ea.c;
            int i3 = eaVar3.a(i2).a;
            if (i3 != -1) {
                int a = eaVar3.a(i2).a(r37Var2.c);
                if (a < i3) {
                    return i(wxbVar, r37Var2.a, i2, a, vx6Var2.d, r37Var2.d);
                }
                long j10 = vx6Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = txbVar2.c;
                    long j11 = txbVar2.d;
                    vxb vxbVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        wxbVar.n(i4, vxbVar2);
                        if (vxbVar2.h && !vxbVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    wxbVar2 = wxbVar;
                    eaVar = eaVar3;
                    long j12 = j9;
                    Pair j13 = wxbVar2.j(vxbVar2, txbVar2, txbVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    wxbVar2 = wxbVar;
                    eaVar = eaVar3;
                }
                int i5 = r37Var2.b;
                wxbVar2.g(obj2, txbVar2);
                txbVar2.d(i5);
                eaVar.a(i5).getClass();
                return j(wxbVar2, r37Var2.a, Math.max(0L, j10), j9, vx6Var2.d, r37Var2.d);
            }
            return null;
        }
        vx6 vx6Var3 = ux6Var.g;
        r37 r37Var3 = vx6Var3.a;
        long j14 = vx6Var3.d;
        int b = wxbVar.b(r37Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        txb txbVar3 = this.a;
        vxb vxbVar3 = this.b;
        int d = wxbVar.d(b, txbVar3, vxbVar3, i6, z);
        if (d != -1) {
            int i7 = wxbVar.f(d, txbVar3, true).c;
            Object obj3 = txbVar3.b;
            obj3.getClass();
            long j15 = r37Var3.d;
            vx6Var = null;
            if (wxbVar.m(i7, vxbVar3, 0L).m == d) {
                int i8 = txbVar3.c;
                if (txbVar3.d == -9223372036854775807L) {
                    wxbVar.n(i8, vxbVar3);
                    if (vxbVar3.h && !vxbVar3.j) {
                        j5 = Math.max(0L, j7);
                        r37Var = r37Var3;
                        long j16 = j5;
                        j6 = wxbVar.j(vxbVar3, txbVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            ux6 ux6Var2 = ux6Var.m;
                            if (ux6Var2 == null || !ux6Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = ux6Var2.g.a.d;
                            }
                            wxbVar3 = wxbVar;
                            j3 = j16;
                            vxbVar = vxbVar3;
                            txbVar = txbVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                r37Var = r37Var3;
                long j162 = j5;
                j6 = wxbVar.j(vxbVar3, txbVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                r37Var = r37Var3;
                wxbVar3 = wxbVar;
                obj = obj3;
                txbVar = txbVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                vxbVar = vxbVar3;
                j4 = 0;
            }
            r37 t = t(wxbVar3, obj, j4, j2, vxbVar, txbVar);
            long j17 = j4;
            txb txbVar4 = txbVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                wxbVar3.g(r37Var.a, txbVar4).getClass();
                if (ea.c.a > 0) {
                    txbVar4.g(0);
                }
            }
            return h(wxbVar3, t, j8, j17, j3);
        }
        vx6Var = null;
        return vx6Var;
    }

    public final ux6 f() {
        ux6[] ux6VarArr = this.j;
        if (ux6VarArr.length == 0) {
            return null;
        }
        ux6 ux6Var = ux6VarArr[0];
        for (ux6 ux6Var2 = this.i; ux6Var2 != null; ux6Var2 = ux6Var2.m) {
            int length = ux6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (ux6Var2 == ux6VarArr[i]) {
                    ux6Var = ux6Var2;
                    break;
                }
                i++;
            }
        }
        return ux6Var;
    }

    public final long g(wxb wxbVar, r37 r37Var) {
        Object obj = r37Var.a;
        txb txbVar = this.a;
        wxbVar.g(obj, txbVar);
        if (r37Var.c()) {
            return txbVar.a(r37Var.b, r37Var.c);
        }
        int i = r37Var.e;
        if (i == -1) {
            return txbVar.d;
        }
        txbVar.d(i);
        return 0L;
    }

    public final vx6 h(wxb wxbVar, r37 r37Var, long j, long j2, long j3) {
        wxbVar.g(r37Var.a, this.a);
        boolean c = r37Var.c();
        Object obj = r37Var.a;
        return c ? i(wxbVar, obj, r37Var.b, r37Var.c, j, r37Var.d) : j(wxbVar, obj, j2, j3, j, r37Var.d);
    }

    public final vx6 i(wxb wxbVar, Object obj, int i, int i2, long j, long j2) {
        r37 r37Var = new r37(obj, i, i2, j2, -1);
        txb txbVar = this.a;
        long a = wxbVar.g(obj, txbVar).a(i, i2);
        if (i2 == txbVar.e(i)) {
            ea eaVar = ea.c;
        }
        txbVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new vx6(r37Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final vx6 j(wxb wxbVar, Object obj, long j, long j2, long j3, long j4) {
        txb txbVar = this.a;
        wxbVar.g(obj, txbVar);
        int b = txbVar.b(j);
        if (b != -1) {
            txbVar.g(b);
            txbVar.g(b);
        }
        r37 r37Var = new r37(obj, j4, b);
        boolean z = !r37Var.c() && b == -1;
        boolean o = o(wxbVar, r37Var);
        boolean n = n(wxbVar, r37Var, z);
        long g = g(wxbVar, r37Var);
        return new vx6(r37Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final ux6 k(int i) {
        return this.k[i];
    }

    public final vx6 l(wxb wxbVar, vx6 vx6Var) {
        r37 r37Var = vx6Var.a;
        int i = r37Var.e;
        boolean z = !r37Var.c() && i == -1;
        boolean o = o(wxbVar, r37Var);
        boolean n = n(wxbVar, r37Var, z);
        long g = g(wxbVar, r37Var);
        Object obj = r37Var.a;
        txb txbVar = this.a;
        wxbVar.g(obj, txbVar);
        if (r37Var.c()) {
            txbVar.g(r37Var.b);
        } else if (i != -1) {
            txbVar.g(i);
        }
        return new vx6(r37Var, vx6Var.b, vx6Var.c, vx6Var.d, g, false, z, o, n);
    }

    public final boolean n(wxb wxbVar, r37 r37Var, boolean z) {
        int b = wxbVar.b(r37Var.a);
        txb txbVar = this.a;
        int i = wxbVar.f(b, txbVar, false).c;
        vxb vxbVar = this.b;
        return !wxbVar.m(i, vxbVar, 0L).h && wxbVar.d(b, txbVar, vxbVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(wxb wxbVar, r37 r37Var) {
        boolean z = !r37Var.c() && r37Var.e == -1;
        Object obj = r37Var.a;
        if (z) {
            if (wxbVar.m(wxbVar.g(obj, this.a).c, this.b, 0L).n == wxbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        ux6 ux6Var = this.m;
        if (ux6Var == null || ux6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                ux6 ux6Var2 = (ux6) this.q.get(i);
                if (!ux6Var2.h()) {
                    this.m = ux6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        ux6 ux6Var;
        fs5 p = is5.p();
        for (ux6 ux6Var2 = this.i; ux6Var2 != null; ux6Var2 = ux6Var2.m) {
            p.c(ux6Var2.g.a);
        }
        ux6[] ux6VarArr = this.j;
        this.d.e(new il6((Object) this, (Object) p, (Object) ((ux6VarArr.length == 0 || (ux6Var = ux6VarArr[0]) == null) ? null : ux6Var.g.a), (byte) 8));
    }

    public final void r(long j) {
        ux6 ux6Var = this.l;
        if (ux6Var != null) {
            v2f.p(ux6Var.m == null);
            if (ux6Var.e) {
                ux6Var.a.u(j - ux6Var.p);
            }
        }
    }

    public final int s(ux6 ux6Var) {
        ux6[] ux6VarArr;
        ux6[] ux6VarArr2;
        ux6Var.getClass();
        if (ux6Var == this.l) {
            return 0;
        }
        this.l = ux6Var;
        int i = 0;
        while (true) {
            ux6Var = ux6Var.m;
            if (ux6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                ux6VarArr = this.j;
                int length = ux6VarArr.length;
                ux6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (ux6Var == ux6VarArr[i2]) {
                    ux6 ux6Var2 = this.i;
                    ux6VarArr[i2] = ux6Var2;
                    ux6VarArr2[i2] = ux6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < ux6VarArr2.length; i3++) {
                if (ux6Var == ux6VarArr2[i3]) {
                    ux6VarArr2[i3] = ux6VarArr[i3];
                    i |= 2;
                }
            }
            ux6Var.i();
            this.n--;
        }
        ux6 ux6Var3 = this.l;
        ux6Var3.getClass();
        if (ux6Var3.m != null) {
            ux6Var3.b();
            ux6Var3.m = null;
            ux6Var3.c();
        }
        q();
        return i;
    }

    public final r37 u(sk8 sk8Var, wxb wxbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        txb txbVar = this.a;
        int i = wxbVar.g(obj, txbVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = wxbVar.b(obj2)) == -1 || wxbVar.f(b, txbVar, false).c != i) {
            ux6 ux6Var = this.i;
            while (true) {
                if (ux6Var == null) {
                    ux6 ux6Var2 = this.i;
                    while (true) {
                        if (ux6Var2 != null) {
                            int b2 = wxbVar.b(ux6Var2.b);
                            if (b2 != -1 && wxbVar.f(b2, txbVar, false).c == i) {
                                v = ux6Var2.g.a.d;
                                break;
                            }
                            ux6Var2 = ux6Var2.m;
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
                    if (ux6Var.b.equals(obj)) {
                        v = ux6Var.g.a.d;
                        break;
                    }
                    ux6Var = ux6Var.m;
                }
            }
        } else {
            v = this.p;
        }
        vxb vxbVar = this.b;
        if (!z && !z2) {
            r37 r37Var = sk8Var.b;
            long j2 = v;
            r37 t = t(wxbVar, obj, j, j2, vxbVar, txbVar);
            if (r37Var.c() && r37Var.equals(t)) {
                return r37Var;
            }
            wxbVar.g(obj, txbVar);
            return new r37(obj, j2, txbVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        wxbVar.g(obj3, txbVar);
        wxbVar.n(txbVar.c, vxbVar);
        int b3 = wxbVar.b(obj);
        boolean z4 = false;
        while (b3 >= vxbVar.m) {
            wxbVar.f(b3, txbVar, true);
            boolean z5 = ea.c.a <= 0 ? z3 : true;
            z4 |= z5;
            vxb vxbVar2 = vxbVar;
            if (txbVar.c(txbVar.d) != -1) {
                obj3 = txbVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || txbVar.d != 0)) {
                vxbVar = vxbVar2;
                break;
            }
            b3--;
            z3 = false;
            vxbVar = vxbVar2;
        }
        r37 t2 = t(wxbVar, obj3, j, j3, vxbVar, txbVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            wxbVar.g(obj4, txbVar);
            ea.c.a(i2).getClass();
            if (0 != j) {
                return new r37(obj4, t2.d, txbVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            ux6 ux6Var = (ux6) this.q.get(i);
            if (ux6Var.b.equals(obj)) {
                return ux6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(wxb wxbVar) {
        wxb wxbVar2;
        ux6 ux6Var;
        ux6 ux6Var2 = this.i;
        if (ux6Var2 == null) {
            return 0;
        }
        int b = wxbVar.b(ux6Var2.b);
        while (true) {
            wxbVar2 = wxbVar;
            b = wxbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                ux6Var = ux6Var2.m;
                if (ux6Var == null || ux6Var2.g.g) {
                    break;
                }
                ux6Var2 = ux6Var;
            }
            if (b == -1 || ux6Var == null || wxbVar2.b(ux6Var.b) != b) {
                break;
            }
            ux6Var2 = ux6Var;
            wxbVar = wxbVar2;
        }
        int s = s(ux6Var2);
        ux6Var2.g = l(wxbVar2, ux6Var2.g);
        return s;
    }

    public final int x(wxb wxbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        vx6 b;
        ux6 ux6Var = null;
        for (ux6 ux6Var2 = this.i; ux6Var2 != null; ux6Var2 = ux6Var2.m) {
            vx6 vx6Var = ux6Var2.g;
            r37 r37Var = vx6Var.a;
            if (ux6Var != null) {
                vx6 e = e(wxbVar, ux6Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = vx6Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = vx6Var.b;
                    i = 0;
                    if (r37Var.equals(e.a)) {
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
                return s(ux6Var);
            }
            b = l(wxbVar, vx6Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = vx6Var.d;
            long j8 = vx6Var.e;
            vx6 a = b.a(j7);
            ux6Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + ux6Var2.p;
                int i2 = (a.f || !m(this.j, jArr, ux6Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, ux6Var2, j10);
                int s = s(ux6Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && r37Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            ux6Var = ux6Var2;
        }
        return 0;
    }
}
