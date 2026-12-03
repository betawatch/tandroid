// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class yx6 {
    public final ec3 c;
    public final tmb d;
    public final jw3 e;
    public long f;
    public int g;
    public boolean h;
    public wx6 i;
    public final wx6[] j;
    public final wx6[] k;
    public wx6 l;
    public wx6 m;
    public int n;
    public Object o;
    public long p;
    public final txb a = new txb();
    public final vxb b = new vxb();
    public ArrayList q = new ArrayList();

    public yx6(ec3 ec3Var, tmb tmbVar, jw3 jw3Var, int i) {
        this.c = ec3Var;
        this.d = tmbVar;
        this.e = jw3Var;
        this.j = new wx6[i];
        this.k = new wx6[i];
    }

    public static boolean m(wx6[] wx6VarArr, long[] jArr, wx6 wx6Var, long j) {
        for (int i = 0; i < wx6VarArr.length; i++) {
            wx6 wx6Var2 = wx6VarArr[i];
            if (wx6Var2 != null) {
                wx6 wx6Var3 = wx6Var;
                do {
                    wx6Var3 = wx6Var3.m;
                    if (wx6Var3 == null) {
                        if (wx6Var2 == wx6Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (wx6Var3 != wx6Var2);
                return true;
            }
        }
        return false;
    }

    public static t37 t(wxb wxbVar, Object obj, long j, long j2, vxb vxbVar, txb txbVar) {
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
        return c == -1 ? new t37(obj, j2, txbVar.b(j)) : new t37(obj, c, txbVar.e(c), j2, -1);
    }

    public final wx6 a() {
        wx6 wx6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            wx6[] wx6VarArr = this.j;
            if (i2 >= wx6VarArr.length) {
                break;
            }
            if (this.i.equals(wx6VarArr[i2])) {
                wx6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            wx6[] wx6VarArr2 = this.k;
            int length = wx6VarArr2.length;
            wx6Var = this.i;
            if (i >= length) {
                break;
            }
            if (wx6Var.equals(wx6VarArr2[i])) {
                wx6VarArr2[i] = this.i.m;
            }
            i++;
        }
        wx6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            wx6 wx6Var2 = this.i;
            this.o = wx6Var2.b;
            this.p = wx6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        wx6 wx6Var = this.i;
        wx6Var.getClass();
        this.o = wx6Var.b;
        this.p = wx6Var.g.a.d;
        while (wx6Var != null) {
            wx6Var.i();
            wx6Var = wx6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final wx6 c() {
        wx6 wx6Var = this.i;
        while (wx6Var != null) {
            for (wx6 wx6Var2 : this.k) {
                if (wx6Var == wx6Var2) {
                    return wx6Var;
                }
            }
            wx6Var = wx6Var.m;
        }
        return wx6Var;
    }

    public final wx6 d() {
        wx6 wx6Var = this.i;
        while (wx6Var != null) {
            for (wx6 wx6Var2 : this.j) {
                if (wx6Var == wx6Var2) {
                    return wx6Var;
                }
            }
            wx6Var = wx6Var.m;
        }
        return wx6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xx6 e(wxb wxbVar, wx6 wx6Var, long j) {
        wxb wxbVar2;
        ea eaVar;
        xx6 xx6Var;
        t37 t37Var;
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
        xx6 xx6Var2 = wx6Var.g;
        long j7 = (wx6Var.p + xx6Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!xx6Var2.g) {
            t37 t37Var2 = xx6Var2.a;
            Object obj2 = t37Var2.a;
            int i = t37Var2.e;
            txb txbVar2 = this.a;
            wxbVar.g(obj2, txbVar2);
            if (!t37Var2.c()) {
                if (i != -1) {
                    txbVar2.f(i);
                }
                int e = txbVar2.e(i);
                txbVar2.g(i);
                ea eaVar2 = ea.c;
                if (e != eaVar2.a(i).a) {
                    return i(wxbVar, t37Var2.a, t37Var2.e, e, xx6Var2.e, t37Var2.d);
                }
                wxbVar.g(obj2, txbVar2);
                txbVar2.d(i);
                eaVar2.a(i).getClass();
                return j(wxbVar, t37Var2.a, 0L, -9223372036854775807L, xx6Var2.e, t37Var2.d);
            }
            int i2 = t37Var2.b;
            ea eaVar3 = ea.c;
            int i3 = eaVar3.a(i2).a;
            if (i3 != -1) {
                int a = eaVar3.a(i2).a(t37Var2.c);
                if (a < i3) {
                    return i(wxbVar, t37Var2.a, i2, a, xx6Var2.d, t37Var2.d);
                }
                long j10 = xx6Var2.d;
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
                int i5 = t37Var2.b;
                wxbVar2.g(obj2, txbVar2);
                txbVar2.d(i5);
                eaVar.a(i5).getClass();
                return j(wxbVar2, t37Var2.a, Math.max(0L, j10), j9, xx6Var2.d, t37Var2.d);
            }
            return null;
        }
        xx6 xx6Var3 = wx6Var.g;
        t37 t37Var3 = xx6Var3.a;
        long j14 = xx6Var3.d;
        int b = wxbVar.b(t37Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        txb txbVar3 = this.a;
        vxb vxbVar3 = this.b;
        int d = wxbVar.d(b, txbVar3, vxbVar3, i6, z);
        if (d != -1) {
            int i7 = wxbVar.f(d, txbVar3, true).c;
            Object obj3 = txbVar3.b;
            obj3.getClass();
            long j15 = t37Var3.d;
            xx6Var = null;
            if (wxbVar.m(i7, vxbVar3, 0L).m == d) {
                int i8 = txbVar3.c;
                if (txbVar3.d == -9223372036854775807L) {
                    wxbVar.n(i8, vxbVar3);
                    if (vxbVar3.h && !vxbVar3.j) {
                        j5 = Math.max(0L, j7);
                        t37Var = t37Var3;
                        long j16 = j5;
                        j6 = wxbVar.j(vxbVar3, txbVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            wx6 wx6Var2 = wx6Var.m;
                            if (wx6Var2 == null || !wx6Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = wx6Var2.g.a.d;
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
                t37Var = t37Var3;
                long j162 = j5;
                j6 = wxbVar.j(vxbVar3, txbVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                t37Var = t37Var3;
                wxbVar3 = wxbVar;
                obj = obj3;
                txbVar = txbVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                vxbVar = vxbVar3;
                j4 = 0;
            }
            t37 t = t(wxbVar3, obj, j4, j2, vxbVar, txbVar);
            long j17 = j4;
            txb txbVar4 = txbVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                wxbVar3.g(t37Var.a, txbVar4).getClass();
                if (ea.c.a > 0) {
                    txbVar4.g(0);
                }
            }
            return h(wxbVar3, t, j8, j17, j3);
        }
        xx6Var = null;
        return xx6Var;
    }

    public final wx6 f() {
        wx6[] wx6VarArr = this.j;
        if (wx6VarArr.length == 0) {
            return null;
        }
        wx6 wx6Var = wx6VarArr[0];
        for (wx6 wx6Var2 = this.i; wx6Var2 != null; wx6Var2 = wx6Var2.m) {
            int length = wx6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (wx6Var2 == wx6VarArr[i]) {
                    wx6Var = wx6Var2;
                    break;
                }
                i++;
            }
        }
        return wx6Var;
    }

    public final long g(wxb wxbVar, t37 t37Var) {
        Object obj = t37Var.a;
        txb txbVar = this.a;
        wxbVar.g(obj, txbVar);
        if (t37Var.c()) {
            return txbVar.a(t37Var.b, t37Var.c);
        }
        int i = t37Var.e;
        if (i == -1) {
            return txbVar.d;
        }
        txbVar.d(i);
        return 0L;
    }

    public final xx6 h(wxb wxbVar, t37 t37Var, long j, long j2, long j3) {
        wxbVar.g(t37Var.a, this.a);
        boolean c = t37Var.c();
        Object obj = t37Var.a;
        return c ? i(wxbVar, obj, t37Var.b, t37Var.c, j, t37Var.d) : j(wxbVar, obj, j2, j3, j, t37Var.d);
    }

    public final xx6 i(wxb wxbVar, Object obj, int i, int i2, long j, long j2) {
        t37 t37Var = new t37(obj, i, i2, j2, -1);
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
        return new xx6(t37Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final xx6 j(wxb wxbVar, Object obj, long j, long j2, long j3, long j4) {
        txb txbVar = this.a;
        wxbVar.g(obj, txbVar);
        int b = txbVar.b(j);
        if (b != -1) {
            txbVar.g(b);
            txbVar.g(b);
        }
        t37 t37Var = new t37(obj, j4, b);
        boolean z = !t37Var.c() && b == -1;
        boolean o = o(wxbVar, t37Var);
        boolean n = n(wxbVar, t37Var, z);
        long g = g(wxbVar, t37Var);
        return new xx6(t37Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final wx6 k(int i) {
        return this.k[i];
    }

    public final xx6 l(wxb wxbVar, xx6 xx6Var) {
        t37 t37Var = xx6Var.a;
        int i = t37Var.e;
        boolean z = !t37Var.c() && i == -1;
        boolean o = o(wxbVar, t37Var);
        boolean n = n(wxbVar, t37Var, z);
        long g = g(wxbVar, t37Var);
        Object obj = t37Var.a;
        txb txbVar = this.a;
        wxbVar.g(obj, txbVar);
        if (t37Var.c()) {
            txbVar.g(t37Var.b);
        } else if (i != -1) {
            txbVar.g(i);
        }
        return new xx6(t37Var, xx6Var.b, xx6Var.c, xx6Var.d, g, false, z, o, n);
    }

    public final boolean n(wxb wxbVar, t37 t37Var, boolean z) {
        int b = wxbVar.b(t37Var.a);
        txb txbVar = this.a;
        int i = wxbVar.f(b, txbVar, false).c;
        vxb vxbVar = this.b;
        return !wxbVar.m(i, vxbVar, 0L).h && wxbVar.d(b, txbVar, vxbVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(wxb wxbVar, t37 t37Var) {
        boolean z = !t37Var.c() && t37Var.e == -1;
        Object obj = t37Var.a;
        if (z) {
            if (wxbVar.m(wxbVar.g(obj, this.a).c, this.b, 0L).n == wxbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        wx6 wx6Var = this.m;
        if (wx6Var == null || wx6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                wx6 wx6Var2 = (wx6) this.q.get(i);
                if (!wx6Var2.h()) {
                    this.m = wx6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        wx6 wx6Var;
        hs5 p = ks5.p();
        for (wx6 wx6Var2 = this.i; wx6Var2 != null; wx6Var2 = wx6Var2.m) {
            p.c(wx6Var2.g.a);
        }
        wx6[] wx6VarArr = this.j;
        this.d.e(new kl6((Object) this, (Object) p, (Object) ((wx6VarArr.length == 0 || (wx6Var = wx6VarArr[0]) == null) ? null : wx6Var.g.a), (byte) 8));
    }

    public final void r(long j) {
        wx6 wx6Var = this.l;
        if (wx6Var != null) {
            v2f.p(wx6Var.m == null);
            if (wx6Var.e) {
                wx6Var.a.u(j - wx6Var.p);
            }
        }
    }

    public final int s(wx6 wx6Var) {
        wx6[] wx6VarArr;
        wx6[] wx6VarArr2;
        wx6Var.getClass();
        if (wx6Var == this.l) {
            return 0;
        }
        this.l = wx6Var;
        int i = 0;
        while (true) {
            wx6Var = wx6Var.m;
            if (wx6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                wx6VarArr = this.j;
                int length = wx6VarArr.length;
                wx6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (wx6Var == wx6VarArr[i2]) {
                    wx6 wx6Var2 = this.i;
                    wx6VarArr[i2] = wx6Var2;
                    wx6VarArr2[i2] = wx6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < wx6VarArr2.length; i3++) {
                if (wx6Var == wx6VarArr2[i3]) {
                    wx6VarArr2[i3] = wx6VarArr[i3];
                    i |= 2;
                }
            }
            wx6Var.i();
            this.n--;
        }
        wx6 wx6Var3 = this.l;
        wx6Var3.getClass();
        if (wx6Var3.m != null) {
            wx6Var3.b();
            wx6Var3.m = null;
            wx6Var3.c();
        }
        q();
        return i;
    }

    public final t37 u(tk8 tk8Var, wxb wxbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        txb txbVar = this.a;
        int i = wxbVar.g(obj, txbVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = wxbVar.b(obj2)) == -1 || wxbVar.f(b, txbVar, false).c != i) {
            wx6 wx6Var = this.i;
            while (true) {
                if (wx6Var == null) {
                    wx6 wx6Var2 = this.i;
                    while (true) {
                        if (wx6Var2 != null) {
                            int b2 = wxbVar.b(wx6Var2.b);
                            if (b2 != -1 && wxbVar.f(b2, txbVar, false).c == i) {
                                v = wx6Var2.g.a.d;
                                break;
                            }
                            wx6Var2 = wx6Var2.m;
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
                    if (wx6Var.b.equals(obj)) {
                        v = wx6Var.g.a.d;
                        break;
                    }
                    wx6Var = wx6Var.m;
                }
            }
        } else {
            v = this.p;
        }
        vxb vxbVar = this.b;
        if (!z && !z2) {
            t37 t37Var = tk8Var.b;
            long j2 = v;
            t37 t = t(wxbVar, obj, j, j2, vxbVar, txbVar);
            if (t37Var.c() && t37Var.equals(t)) {
                return t37Var;
            }
            wxbVar.g(obj, txbVar);
            return new t37(obj, j2, txbVar.b(j));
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
        t37 t2 = t(wxbVar, obj3, j, j3, vxbVar, txbVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            wxbVar.g(obj4, txbVar);
            ea.c.a(i2).getClass();
            if (0 != j) {
                return new t37(obj4, t2.d, txbVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            wx6 wx6Var = (wx6) this.q.get(i);
            if (wx6Var.b.equals(obj)) {
                return wx6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(wxb wxbVar) {
        wxb wxbVar2;
        wx6 wx6Var;
        wx6 wx6Var2 = this.i;
        if (wx6Var2 == null) {
            return 0;
        }
        int b = wxbVar.b(wx6Var2.b);
        while (true) {
            wxbVar2 = wxbVar;
            b = wxbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                wx6Var = wx6Var2.m;
                if (wx6Var == null || wx6Var2.g.g) {
                    break;
                }
                wx6Var2 = wx6Var;
            }
            if (b == -1 || wx6Var == null || wxbVar2.b(wx6Var.b) != b) {
                break;
            }
            wx6Var2 = wx6Var;
            wxbVar = wxbVar2;
        }
        int s = s(wx6Var2);
        wx6Var2.g = l(wxbVar2, wx6Var2.g);
        return s;
    }

    public final int x(wxb wxbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        xx6 b;
        wx6 wx6Var = null;
        for (wx6 wx6Var2 = this.i; wx6Var2 != null; wx6Var2 = wx6Var2.m) {
            xx6 xx6Var = wx6Var2.g;
            t37 t37Var = xx6Var.a;
            if (wx6Var != null) {
                xx6 e = e(wxbVar, wx6Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = xx6Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = xx6Var.b;
                    i = 0;
                    if (t37Var.equals(e.a)) {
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
                return s(wx6Var);
            }
            b = l(wxbVar, xx6Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = xx6Var.d;
            long j8 = xx6Var.e;
            xx6 a = b.a(j7);
            wx6Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + wx6Var2.p;
                int i2 = (a.f || !m(this.j, jArr, wx6Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, wx6Var2, j10);
                int s = s(wx6Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && t37Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            wx6Var = wx6Var2;
        }
        return 0;
    }
}
