// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class xx6 {
    public final dc3 c;
    public final tmb d;
    public final iw3 e;
    public long f;
    public int g;
    public boolean h;
    public vx6 i;
    public final vx6[] j;
    public final vx6[] k;
    public vx6 l;
    public vx6 m;
    public int n;
    public Object o;
    public long p;
    public final uxb a = new uxb();
    public final wxb b = new wxb();
    public ArrayList q = new ArrayList();

    public xx6(dc3 dc3Var, tmb tmbVar, iw3 iw3Var, int i) {
        this.c = dc3Var;
        this.d = tmbVar;
        this.e = iw3Var;
        this.j = new vx6[i];
        this.k = new vx6[i];
    }

    public static boolean m(vx6[] vx6VarArr, long[] jArr, vx6 vx6Var, long j) {
        for (int i = 0; i < vx6VarArr.length; i++) {
            vx6 vx6Var2 = vx6VarArr[i];
            if (vx6Var2 != null) {
                vx6 vx6Var3 = vx6Var;
                do {
                    vx6Var3 = vx6Var3.m;
                    if (vx6Var3 == null) {
                        if (vx6Var2 == vx6Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (vx6Var3 != vx6Var2);
                return true;
            }
        }
        return false;
    }

    public static s37 t(xxb xxbVar, Object obj, long j, long j2, wxb wxbVar, uxb uxbVar) {
        xxbVar.g(obj, uxbVar);
        xxbVar.n(uxbVar.c, wxbVar);
        xxbVar.b(obj);
        int i = ea.c.a;
        if (i != 0) {
            if (i == 1) {
                uxbVar.f(0);
            }
            uxbVar.g(0);
        }
        xxbVar.g(obj, uxbVar);
        int c = uxbVar.c(j);
        return c == -1 ? new s37(obj, j2, uxbVar.b(j)) : new s37(obj, c, uxbVar.e(c), j2, -1);
    }

    public final vx6 a() {
        vx6 vx6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            vx6[] vx6VarArr = this.j;
            if (i2 >= vx6VarArr.length) {
                break;
            }
            if (this.i.equals(vx6VarArr[i2])) {
                vx6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            vx6[] vx6VarArr2 = this.k;
            int length = vx6VarArr2.length;
            vx6Var = this.i;
            if (i >= length) {
                break;
            }
            if (vx6Var.equals(vx6VarArr2[i])) {
                vx6VarArr2[i] = this.i.m;
            }
            i++;
        }
        vx6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            vx6 vx6Var2 = this.i;
            this.o = vx6Var2.b;
            this.p = vx6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        vx6 vx6Var = this.i;
        vx6Var.getClass();
        this.o = vx6Var.b;
        this.p = vx6Var.g.a.d;
        while (vx6Var != null) {
            vx6Var.i();
            vx6Var = vx6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final vx6 c() {
        vx6 vx6Var = this.i;
        while (vx6Var != null) {
            for (vx6 vx6Var2 : this.k) {
                if (vx6Var == vx6Var2) {
                    return vx6Var;
                }
            }
            vx6Var = vx6Var.m;
        }
        return vx6Var;
    }

    public final vx6 d() {
        vx6 vx6Var = this.i;
        while (vx6Var != null) {
            for (vx6 vx6Var2 : this.j) {
                if (vx6Var == vx6Var2) {
                    return vx6Var;
                }
            }
            vx6Var = vx6Var.m;
        }
        return vx6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wx6 e(xxb xxbVar, vx6 vx6Var, long j) {
        xxb xxbVar2;
        ea eaVar;
        wx6 wx6Var;
        s37 s37Var;
        xxb xxbVar3;
        Object obj;
        uxb uxbVar;
        long j2;
        long j3;
        wxb wxbVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        wx6 wx6Var2 = vx6Var.g;
        long j7 = (vx6Var.p + wx6Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!wx6Var2.g) {
            s37 s37Var2 = wx6Var2.a;
            Object obj2 = s37Var2.a;
            int i = s37Var2.e;
            uxb uxbVar2 = this.a;
            xxbVar.g(obj2, uxbVar2);
            if (!s37Var2.c()) {
                if (i != -1) {
                    uxbVar2.f(i);
                }
                int e = uxbVar2.e(i);
                uxbVar2.g(i);
                ea eaVar2 = ea.c;
                if (e != eaVar2.a(i).a) {
                    return i(xxbVar, s37Var2.a, s37Var2.e, e, wx6Var2.e, s37Var2.d);
                }
                xxbVar.g(obj2, uxbVar2);
                uxbVar2.d(i);
                eaVar2.a(i).getClass();
                return j(xxbVar, s37Var2.a, 0L, -9223372036854775807L, wx6Var2.e, s37Var2.d);
            }
            int i2 = s37Var2.b;
            ea eaVar3 = ea.c;
            int i3 = eaVar3.a(i2).a;
            if (i3 != -1) {
                int a = eaVar3.a(i2).a(s37Var2.c);
                if (a < i3) {
                    return i(xxbVar, s37Var2.a, i2, a, wx6Var2.d, s37Var2.d);
                }
                long j10 = wx6Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = uxbVar2.c;
                    long j11 = uxbVar2.d;
                    wxb wxbVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        xxbVar.n(i4, wxbVar2);
                        if (wxbVar2.h && !wxbVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    xxbVar2 = xxbVar;
                    eaVar = eaVar3;
                    long j12 = j9;
                    Pair j13 = xxbVar2.j(wxbVar2, uxbVar2, uxbVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    xxbVar2 = xxbVar;
                    eaVar = eaVar3;
                }
                int i5 = s37Var2.b;
                xxbVar2.g(obj2, uxbVar2);
                uxbVar2.d(i5);
                eaVar.a(i5).getClass();
                return j(xxbVar2, s37Var2.a, Math.max(0L, j10), j9, wx6Var2.d, s37Var2.d);
            }
            return null;
        }
        wx6 wx6Var3 = vx6Var.g;
        s37 s37Var3 = wx6Var3.a;
        long j14 = wx6Var3.d;
        int b = xxbVar.b(s37Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        uxb uxbVar3 = this.a;
        wxb wxbVar3 = this.b;
        int d = xxbVar.d(b, uxbVar3, wxbVar3, i6, z);
        if (d != -1) {
            int i7 = xxbVar.f(d, uxbVar3, true).c;
            Object obj3 = uxbVar3.b;
            obj3.getClass();
            long j15 = s37Var3.d;
            wx6Var = null;
            if (xxbVar.m(i7, wxbVar3, 0L).m == d) {
                int i8 = uxbVar3.c;
                if (uxbVar3.d == -9223372036854775807L) {
                    xxbVar.n(i8, wxbVar3);
                    if (wxbVar3.h && !wxbVar3.j) {
                        j5 = Math.max(0L, j7);
                        s37Var = s37Var3;
                        long j16 = j5;
                        j6 = xxbVar.j(wxbVar3, uxbVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            vx6 vx6Var2 = vx6Var.m;
                            if (vx6Var2 == null || !vx6Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = vx6Var2.g.a.d;
                            }
                            xxbVar3 = xxbVar;
                            j3 = j16;
                            wxbVar = wxbVar3;
                            uxbVar = uxbVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                s37Var = s37Var3;
                long j162 = j5;
                j6 = xxbVar.j(wxbVar3, uxbVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                s37Var = s37Var3;
                xxbVar3 = xxbVar;
                obj = obj3;
                uxbVar = uxbVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                wxbVar = wxbVar3;
                j4 = 0;
            }
            s37 t = t(xxbVar3, obj, j4, j2, wxbVar, uxbVar);
            long j17 = j4;
            uxb uxbVar4 = uxbVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                xxbVar3.g(s37Var.a, uxbVar4).getClass();
                if (ea.c.a > 0) {
                    uxbVar4.g(0);
                }
            }
            return h(xxbVar3, t, j8, j17, j3);
        }
        wx6Var = null;
        return wx6Var;
    }

    public final vx6 f() {
        vx6[] vx6VarArr = this.j;
        if (vx6VarArr.length == 0) {
            return null;
        }
        vx6 vx6Var = vx6VarArr[0];
        for (vx6 vx6Var2 = this.i; vx6Var2 != null; vx6Var2 = vx6Var2.m) {
            int length = vx6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (vx6Var2 == vx6VarArr[i]) {
                    vx6Var = vx6Var2;
                    break;
                }
                i++;
            }
        }
        return vx6Var;
    }

    public final long g(xxb xxbVar, s37 s37Var) {
        Object obj = s37Var.a;
        uxb uxbVar = this.a;
        xxbVar.g(obj, uxbVar);
        if (s37Var.c()) {
            return uxbVar.a(s37Var.b, s37Var.c);
        }
        int i = s37Var.e;
        if (i == -1) {
            return uxbVar.d;
        }
        uxbVar.d(i);
        return 0L;
    }

    public final wx6 h(xxb xxbVar, s37 s37Var, long j, long j2, long j3) {
        xxbVar.g(s37Var.a, this.a);
        boolean c = s37Var.c();
        Object obj = s37Var.a;
        return c ? i(xxbVar, obj, s37Var.b, s37Var.c, j, s37Var.d) : j(xxbVar, obj, j2, j3, j, s37Var.d);
    }

    public final wx6 i(xxb xxbVar, Object obj, int i, int i2, long j, long j2) {
        s37 s37Var = new s37(obj, i, i2, j2, -1);
        uxb uxbVar = this.a;
        long a = xxbVar.g(obj, uxbVar).a(i, i2);
        if (i2 == uxbVar.e(i)) {
            ea eaVar = ea.c;
        }
        uxbVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new wx6(s37Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final wx6 j(xxb xxbVar, Object obj, long j, long j2, long j3, long j4) {
        uxb uxbVar = this.a;
        xxbVar.g(obj, uxbVar);
        int b = uxbVar.b(j);
        if (b != -1) {
            uxbVar.g(b);
            uxbVar.g(b);
        }
        s37 s37Var = new s37(obj, j4, b);
        boolean z = !s37Var.c() && b == -1;
        boolean o = o(xxbVar, s37Var);
        boolean n = n(xxbVar, s37Var, z);
        long g = g(xxbVar, s37Var);
        return new wx6(s37Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final vx6 k(int i) {
        return this.k[i];
    }

    public final wx6 l(xxb xxbVar, wx6 wx6Var) {
        s37 s37Var = wx6Var.a;
        int i = s37Var.e;
        boolean z = !s37Var.c() && i == -1;
        boolean o = o(xxbVar, s37Var);
        boolean n = n(xxbVar, s37Var, z);
        long g = g(xxbVar, s37Var);
        Object obj = s37Var.a;
        uxb uxbVar = this.a;
        xxbVar.g(obj, uxbVar);
        if (s37Var.c()) {
            uxbVar.g(s37Var.b);
        } else if (i != -1) {
            uxbVar.g(i);
        }
        return new wx6(s37Var, wx6Var.b, wx6Var.c, wx6Var.d, g, false, z, o, n);
    }

    public final boolean n(xxb xxbVar, s37 s37Var, boolean z) {
        int b = xxbVar.b(s37Var.a);
        uxb uxbVar = this.a;
        int i = xxbVar.f(b, uxbVar, false).c;
        wxb wxbVar = this.b;
        return !xxbVar.m(i, wxbVar, 0L).h && xxbVar.d(b, uxbVar, wxbVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(xxb xxbVar, s37 s37Var) {
        boolean z = !s37Var.c() && s37Var.e == -1;
        Object obj = s37Var.a;
        if (z) {
            if (xxbVar.m(xxbVar.g(obj, this.a).c, this.b, 0L).n == xxbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        vx6 vx6Var = this.m;
        if (vx6Var == null || vx6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                vx6 vx6Var2 = (vx6) this.q.get(i);
                if (!vx6Var2.h()) {
                    this.m = vx6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        vx6 vx6Var;
        gs5 p = js5.p();
        for (vx6 vx6Var2 = this.i; vx6Var2 != null; vx6Var2 = vx6Var2.m) {
            p.c(vx6Var2.g.a);
        }
        vx6[] vx6VarArr = this.j;
        this.d.e(new jl6((Object) this, (Object) p, (Object) ((vx6VarArr.length == 0 || (vx6Var = vx6VarArr[0]) == null) ? null : vx6Var.g.a), (byte) 8));
    }

    public final void r(long j) {
        vx6 vx6Var = this.l;
        if (vx6Var != null) {
            w2f.p(vx6Var.m == null);
            if (vx6Var.e) {
                vx6Var.a.u(j - vx6Var.p);
            }
        }
    }

    public final int s(vx6 vx6Var) {
        vx6[] vx6VarArr;
        vx6[] vx6VarArr2;
        vx6Var.getClass();
        if (vx6Var == this.l) {
            return 0;
        }
        this.l = vx6Var;
        int i = 0;
        while (true) {
            vx6Var = vx6Var.m;
            if (vx6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                vx6VarArr = this.j;
                int length = vx6VarArr.length;
                vx6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (vx6Var == vx6VarArr[i2]) {
                    vx6 vx6Var2 = this.i;
                    vx6VarArr[i2] = vx6Var2;
                    vx6VarArr2[i2] = vx6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < vx6VarArr2.length; i3++) {
                if (vx6Var == vx6VarArr2[i3]) {
                    vx6VarArr2[i3] = vx6VarArr[i3];
                    i |= 2;
                }
            }
            vx6Var.i();
            this.n--;
        }
        vx6 vx6Var3 = this.l;
        vx6Var3.getClass();
        if (vx6Var3.m != null) {
            vx6Var3.b();
            vx6Var3.m = null;
            vx6Var3.c();
        }
        q();
        return i;
    }

    public final s37 u(tk8 tk8Var, xxb xxbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        uxb uxbVar = this.a;
        int i = xxbVar.g(obj, uxbVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = xxbVar.b(obj2)) == -1 || xxbVar.f(b, uxbVar, false).c != i) {
            vx6 vx6Var = this.i;
            while (true) {
                if (vx6Var == null) {
                    vx6 vx6Var2 = this.i;
                    while (true) {
                        if (vx6Var2 != null) {
                            int b2 = xxbVar.b(vx6Var2.b);
                            if (b2 != -1 && xxbVar.f(b2, uxbVar, false).c == i) {
                                v = vx6Var2.g.a.d;
                                break;
                            }
                            vx6Var2 = vx6Var2.m;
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
                    if (vx6Var.b.equals(obj)) {
                        v = vx6Var.g.a.d;
                        break;
                    }
                    vx6Var = vx6Var.m;
                }
            }
        } else {
            v = this.p;
        }
        wxb wxbVar = this.b;
        if (!z && !z2) {
            s37 s37Var = tk8Var.b;
            long j2 = v;
            s37 t = t(xxbVar, obj, j, j2, wxbVar, uxbVar);
            if (s37Var.c() && s37Var.equals(t)) {
                return s37Var;
            }
            xxbVar.g(obj, uxbVar);
            return new s37(obj, j2, uxbVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        xxbVar.g(obj3, uxbVar);
        xxbVar.n(uxbVar.c, wxbVar);
        int b3 = xxbVar.b(obj);
        boolean z4 = false;
        while (b3 >= wxbVar.m) {
            xxbVar.f(b3, uxbVar, true);
            boolean z5 = ea.c.a <= 0 ? z3 : true;
            z4 |= z5;
            wxb wxbVar2 = wxbVar;
            if (uxbVar.c(uxbVar.d) != -1) {
                obj3 = uxbVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || uxbVar.d != 0)) {
                wxbVar = wxbVar2;
                break;
            }
            b3--;
            z3 = false;
            wxbVar = wxbVar2;
        }
        s37 t2 = t(xxbVar, obj3, j, j3, wxbVar, uxbVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            xxbVar.g(obj4, uxbVar);
            ea.c.a(i2).getClass();
            if (0 != j) {
                return new s37(obj4, t2.d, uxbVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            vx6 vx6Var = (vx6) this.q.get(i);
            if (vx6Var.b.equals(obj)) {
                return vx6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(xxb xxbVar) {
        xxb xxbVar2;
        vx6 vx6Var;
        vx6 vx6Var2 = this.i;
        if (vx6Var2 == null) {
            return 0;
        }
        int b = xxbVar.b(vx6Var2.b);
        while (true) {
            xxbVar2 = xxbVar;
            b = xxbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                vx6Var = vx6Var2.m;
                if (vx6Var == null || vx6Var2.g.g) {
                    break;
                }
                vx6Var2 = vx6Var;
            }
            if (b == -1 || vx6Var == null || xxbVar2.b(vx6Var.b) != b) {
                break;
            }
            vx6Var2 = vx6Var;
            xxbVar = xxbVar2;
        }
        int s = s(vx6Var2);
        vx6Var2.g = l(xxbVar2, vx6Var2.g);
        return s;
    }

    public final int x(xxb xxbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        wx6 b;
        vx6 vx6Var = null;
        for (vx6 vx6Var2 = this.i; vx6Var2 != null; vx6Var2 = vx6Var2.m) {
            wx6 wx6Var = vx6Var2.g;
            s37 s37Var = wx6Var.a;
            if (vx6Var != null) {
                wx6 e = e(xxbVar, vx6Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = wx6Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = wx6Var.b;
                    i = 0;
                    if (s37Var.equals(e.a)) {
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
                return s(vx6Var);
            }
            b = l(xxbVar, wx6Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = wx6Var.d;
            long j8 = wx6Var.e;
            wx6 a = b.a(j7);
            vx6Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + vx6Var2.p;
                int i2 = (a.f || !m(this.j, jArr, vx6Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, vx6Var2, j10);
                int s = s(vx6Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && s37Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            vx6Var = vx6Var2;
        }
        return 0;
    }
}
