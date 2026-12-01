// default package

import android.os.SystemClock;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yi2 implements tx9, fda, rd6, vd6 {
    public final rx9[] E;
    public final ni2 F;
    public ti2 G;
    public kq4 H;
    public j73 I;
    public long J;
    public long K;
    public int L;
    public ah0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final kq4[] c;
    public final boolean[] d;
    public final vb3 e;
    public final j73 f;
    public final jp h;
    public final qcf n;
    public final v07 r;
    public final z31 s;
    public final ArrayList w;
    public final List x;
    public final rx9 y;

    public yi2(int i, int[] iArr, kq4[] kq4VarArr, vb3 vb3Var, j73 j73Var, v07 v07Var, long j, xs3 xs3Var, us3 us3Var, qcf qcfVar, jp jpVar, boolean z, long j2, ke9 ke9Var) {
        this.a = i;
        this.b = iArr;
        this.c = kq4VarArr;
        this.e = vb3Var;
        this.f = j73Var;
        this.h = jpVar;
        this.n = qcfVar;
        this.r = ke9Var != null ? new v07((Object) ke9Var, (byte) 5) : new v07("ChunkSampleStream");
        this.s = new z31((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new rx9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        rx9[] rx9VarArr = new rx9[i2];
        xs3Var.getClass();
        rx9 rx9Var = new rx9(v07Var, xs3Var, us3Var);
        this.y = rx9Var;
        iArr2[0] = i;
        rx9VarArr[0] = rx9Var;
        int i3 = 0;
        while (i3 < length) {
            rx9 rx9Var2 = new rx9(v07Var, null, null);
            this.E[i3] = rx9Var2;
            int i4 = i3 + 1;
            rx9VarArr[i4] = rx9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new ni2((Object) iArr2, (Object) rx9VarArr, (byte) 8);
        this.J = j;
        this.K = j;
        this.R = Long.MIN_VALUE;
        this.N = z;
        if (!z || j2 == -9223372036854775807L) {
            return;
        }
        this.N = false;
        this.O = j2 < j;
    }

    public final void A() {
        int B = B(this.y.v(), this.L - 1);
        while (true) {
            int i = this.L;
            if (i > B) {
                return;
            }
            this.L = i + 1;
            ah0 ah0Var = (ah0) this.w.get(i);
            kq4 kq4Var = ah0Var.d;
            if (!kq4Var.equals(this.H)) {
                this.h.i(this.a, kq4Var, ah0Var.e, ah0Var.f, ah0Var.h);
            }
            this.H = kq4Var;
        }
    }

    public final int B(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.w;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((ah0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void C(j73 j73Var) {
        this.I = j73Var;
        rx9 rx9Var = this.y;
        rx9Var.l();
        rs3 rs3Var = rx9Var.h;
        if (rs3Var != null) {
            rs3Var.c(rx9Var.e);
            rx9Var.h = null;
            rx9Var.g = null;
        }
        for (rx9 rx9Var2 : this.E) {
            rx9Var2.l();
            rs3 rs3Var2 = rx9Var2.h;
            if (rs3Var2 != null) {
                rs3Var2.c(rx9Var2.e);
                rx9Var2.h = null;
                rx9Var2.g = null;
            }
        }
        this.r.g0(this);
    }

    @Override // rd6
    public final void W0(ud6 ud6Var, long j, long j2, int i) {
        ti2 ti2Var = (ti2) ud6Var;
        od6 od6Var = new od6(ti2Var.a, ti2Var.b, j);
        if (i != 0) {
            a7b a7bVar = ti2Var.r;
            od6Var.d = a7bVar.c;
            od6Var.e = a7bVar.d;
            od6Var.f = j2;
            od6Var.g = a7bVar.b;
        }
        this.h.u(new pd6(od6Var), ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, i);
    }

    @Override // tx9
    public final int a() {
        if (this.N) {
            return 2;
        }
        return this.O ? 4 : 0;
    }

    @Override // vd6
    public final void b() {
        rx9 rx9Var = this.y;
        rx9Var.G(true);
        rs3 rs3Var = rx9Var.h;
        if (rs3Var != null) {
            rs3Var.c(rx9Var.e);
            rx9Var.h = null;
            rx9Var.g = null;
        }
        for (rx9 rx9Var2 : this.E) {
            rx9Var2.G(true);
            rs3 rs3Var2 = rx9Var2.h;
            if (rs3Var2 != null) {
                rs3Var2.c(rx9Var2.e);
                rx9Var2.h = null;
                rx9Var2.g = null;
            }
        }
        for (tb3 tb3Var : this.e.h) {
            a41 a41Var = tb3Var.a;
            if (a41Var != null) {
                a41Var.a.release();
            }
        }
        j73 j73Var = this.I;
        if (j73Var != null) {
            synchronized (j73Var) {
                tk8 tk8Var = (tk8) j73Var.E.remove(this);
                if (tk8Var != null) {
                    rx9 rx9Var3 = tk8Var.a;
                    rx9Var3.G(true);
                    rs3 rs3Var3 = rx9Var3.h;
                    if (rs3Var3 != null) {
                        rs3Var3.c(null);
                        rx9Var3.h = null;
                        rx9Var3.g = null;
                    }
                }
            }
        }
    }

    @Override // fda
    public final long e() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return v().n;
    }

    @Override // fda
    public final boolean f() {
        return this.r.Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // rd6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sd6 f2(ud6 ud6Var, long j, long j2, IOException iOException, int i) {
        qcf qcfVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        sd6 sd6Var;
        boolean a;
        ti2 ti2Var = (ti2) ud6Var;
        a7b a7bVar = ti2Var.r;
        kq4 kq4Var = ti2Var.d;
        long j4 = ti2Var.h;
        long j5 = a7bVar.b;
        boolean z5 = ti2Var instanceof ah0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && x(size)) ? false : true;
        od6 od6Var = new od6(ti2Var.a, ti2Var.b, j);
        a7b a7bVar2 = ti2Var.r;
        od6Var.d = a7bVar2.c;
        od6Var.e = a7bVar2.d;
        od6Var.f = j2;
        od6Var.g = j5;
        pd6 pd6Var = new pd6(od6Var);
        jhc.i0(j4);
        jhc.i0(ti2Var.n);
        dd ddVar = new dd(iOException, i, (byte) 8);
        vb3 vb3Var = this.e;
        tb3[] tb3VarArr = vb3Var.h;
        rda rdaVar = vb3Var.b;
        qcf qcfVar2 = this.n;
        if (z6) {
            tk8 tk8Var = vb3Var.g;
            if (tk8Var != null) {
                long j6 = tk8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                uk8 uk8Var = tk8Var.e;
                if (uk8Var.f.d) {
                    if (!uk8Var.n) {
                        if (z7) {
                            if (uk8Var.h) {
                                uk8Var.n = true;
                                uk8Var.h = false;
                                o73 o73Var = (o73) uk8Var.b.a;
                                o73Var.I.removeCallbacks(o73Var.x);
                                o73Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    qcfVar = qcfVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            sd6Var = v07.y;
                            if (z2) {
                                x1f.p(u(size) == ti2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.J = this.K;
                                }
                            }
                            if (sd6Var == null) {
                                qcfVar.getClass();
                                long w3 = qcf.w3(ddVar);
                                sd6Var = w3 != -9223372036854775807L ? new sd6(0, w3) : v07.E;
                            }
                            sd6 sd6Var2 = sd6Var;
                            a = sd6Var2.a();
                            this.h.r(pd6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a);
                            if (!a) {
                                this.G = null;
                                qcfVar.getClass();
                                this.f.z(this);
                            }
                            return sd6Var2;
                        }
                        ald.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    sd6Var = null;
                    if (sd6Var == null) {
                    }
                    sd6 sd6Var22 = sd6Var;
                    a = sd6Var22.a();
                    this.h.r(pd6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return sd6Var22;
                }
            }
            if (!vb3Var.j.d && (ti2Var instanceof lp6) && (iOException instanceof ol5) && ((ol5) iOException).c == 404) {
                tb3 tb3Var = tb3VarArr[vb3Var.i.e(ti2Var.d)];
                long c = tb3Var.c();
                if (c != -1 && c != 0) {
                    p73 p73Var = tb3Var.d;
                    p73Var.getClass();
                    if (((lp6) ti2Var).b() > ((p73Var.Z() + tb3Var.f) + c) - 1) {
                        vb3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        qcfVar = qcfVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        sd6Var = null;
                        if (sd6Var == null) {
                        }
                        sd6 sd6Var222 = sd6Var;
                        a = sd6Var222.a();
                        this.h.r(pd6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return sd6Var222;
                    }
                }
            }
            tb3 tb3Var2 = tb3VarArr[vb3Var.i.e(kq4Var)];
            pg9 pg9Var = tb3Var2.b;
            hh0 hh0Var = tb3Var2.c;
            hh0 F = rdaVar.F(pg9Var.b);
            if (F == null || hh0Var.equals(F)) {
                l84 l84Var = vb3Var.i;
                pr5 pr5Var = tb3Var2.b.b;
                qcfVar = qcfVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = l84Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (l84Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < pr5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((hh0) pr5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList f = rdaVar.f(pr5Var);
                for (int i5 = 0; i5 < f.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((hh0) f.get(i5)).c));
                }
                md6 md6Var = new md6(false, size2, size2 - hashSet2.size(), length, i2);
                if (md6Var.a(2) || md6Var.a(1)) {
                    qcfVar.getClass();
                    nd6 u3 = qcf.u3(md6Var, ddVar);
                    if (u3 != null) {
                        long j7 = u3.b;
                        byte b = u3.a;
                        if (md6Var.a(b)) {
                            if (b == 2) {
                                l84 l84Var2 = vb3Var.i;
                                z4 = l84Var2.p(l84Var2.e(kq4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = hh0Var.b;
                                    HashMap hashMap = (HashMap) rdaVar.a;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = jhc.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = hh0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) rdaVar.b;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = jhc.a;
                                            elapsedRealtime2 = Math.max(elapsedRealtime2, l2.longValue());
                                        }
                                        hashMap2.put(valueOf, Long.valueOf(elapsedRealtime2));
                                    }
                                    z4 = true;
                                }
                                z4 = false;
                            }
                            if (z4) {
                            }
                            sd6Var = null;
                            if (sd6Var == null) {
                            }
                            sd6 sd6Var2222 = sd6Var;
                            a = sd6Var2222.a();
                            this.h.r(pd6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return sd6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            qcfVar = qcfVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            sd6Var = null;
            if (sd6Var == null) {
            }
            sd6 sd6Var22222 = sd6Var;
            a = sd6Var22222.a();
            this.h.r(pd6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a);
            if (!a) {
            }
            return sd6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        qcfVar = qcfVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        sd6Var = null;
        if (sd6Var == null) {
        }
        sd6 sd6Var222222 = sd6Var;
        a = sd6Var222222.a();
        this.h.r(pd6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a);
        if (!a) {
        }
        return sd6Var222222;
    }

    @Override // tx9
    public final void g() {
        v07 v07Var = this.r;
        v07Var.g();
        this.y.C();
        if (v07Var.Z()) {
            return;
        }
        vb3 vb3Var = this.e;
        uh0 uh0Var = vb3Var.l;
        if (uh0Var != null) {
            throw uh0Var;
        }
        vb3Var.a.g();
    }

    @Override // rd6
    public final void g0(ud6 ud6Var, long j, long j2) {
        ti2 ti2Var = (ti2) ud6Var;
        this.G = null;
        vb3 vb3Var = this.e;
        tb3[] tb3VarArr = vb3Var.h;
        if (ti2Var instanceof rs5) {
            int e = vb3Var.i.e(((rs5) ti2Var).d);
            tb3 tb3Var = tb3VarArr[e];
            if (tb3Var.d == null) {
                a41 a41Var = tb3Var.a;
                a41Var.getClass();
                ui2 a = a41Var.a();
                if (a != null) {
                    pg9 pg9Var = tb3Var.b;
                    tb3VarArr[e] = new tb3(tb3Var.e, pg9Var, tb3Var.c, tb3Var.a, tb3Var.f, new bi2(a, pg9Var.c, (byte) 1));
                }
            }
        }
        tk8 tk8Var = vb3Var.g;
        if (tk8Var != null) {
            long j3 = tk8Var.d;
            if (j3 == -9223372036854775807L || ti2Var.n > j3) {
                tk8Var.d = ti2Var.n;
            }
            tk8Var.e.h = true;
        }
        od6 od6Var = new od6(ti2Var.a, ti2Var.b, j);
        a7b a7bVar = ti2Var.r;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        this.n.getClass();
        this.h.q(pd6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n);
        this.f.z(this);
    }

    @Override // tx9
    public final boolean i() {
        return !y() && this.y.A(this.S);
    }

    @Override // tx9
    public final int m(long j) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        rx9 rx9Var = this.y;
        int x = rx9Var.x(j, z2);
        ah0 ah0Var = this.M;
        if (ah0Var != null) {
            x = Math.min(x, ah0Var.d(0) - rx9Var.v());
        }
        rx9Var.L(x);
        A();
        return x;
    }

    @Override // tx9
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return -3;
        }
        ah0 ah0Var = this.M;
        rx9 rx9Var = this.y;
        if (ah0Var != null && ah0Var.d(0) <= rx9Var.v()) {
            return -3;
        }
        A();
        return rx9Var.F(jl4Var, ya3Var, i, this.S);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // fda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(de6 de6Var) {
        long j;
        List list;
        z31 z31Var;
        long j2;
        boolean z;
        tb3[] tb3VarArr;
        long j3;
        v07 v07Var;
        z31 z31Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object vw2Var;
        d79 d79Var;
        long j7;
        boolean z3;
        boolean z4;
        ti2 ti2Var;
        boolean z5;
        long j8;
        if (this.S) {
            return false;
        }
        v07 v07Var2 = this.r;
        if (v07Var2.Z() || v07Var2.V()) {
            return false;
        }
        boolean y = y();
        if (y) {
            list = Collections.EMPTY_LIST;
            j = this.J;
        } else {
            j = v().n;
            list = this.x;
        }
        List list3 = list;
        vb3 vb3Var = this.e;
        uh0 uh0Var = vb3Var.l;
        z31 z31Var3 = this.s;
        if (uh0Var == null) {
            z31Var = z31Var3;
            long j9 = de6Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = y;
            long T = jhc.T(vb3Var.j.b(vb3Var.k).b) + jhc.T(vb3Var.j.a) + j;
            tk8 tk8Var = vb3Var.g;
            if (tk8Var != null) {
                uk8 uk8Var = tk8Var.e;
                f73 f73Var = uk8Var.f;
                red redVar = uk8Var.b;
                if (!f73Var.d) {
                    z3 = false;
                } else if (uk8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = uk8Var.e.ceilingEntry(Long.valueOf(f73Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        o73 o73Var = (o73) redVar.a;
                        long j11 = o73Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            o73Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && uk8Var.h) {
                        uk8Var.n = true;
                        uk8Var.h = false;
                        o73 o73Var2 = (o73) redVar.a;
                        o73Var2.I.removeCallbacks(o73Var2.x);
                        o73Var2.D();
                    }
                }
            }
            long T2 = jhc.T(jhc.E(vb3Var.f));
            f73 f73Var2 = vb3Var.j;
            long j12 = f73Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - jhc.T(j12 + f73Var2.b(vb3Var.k).b);
            lp6 lp6Var = list3.isEmpty() ? null : (lp6) pp1.m(1, list3);
            int length = vb3Var.i.length();
            mp6[] mp6VarArr = new mp6[length];
            int i = 0;
            while (true) {
                tb3VarArr = vb3Var.h;
                if (i >= length) {
                    break;
                }
                tb3 tb3Var = tb3VarArr[i];
                p73 p73Var = tb3Var.d;
                long j13 = T3;
                long j14 = tb3Var.f;
                long j15 = tb3Var.e;
                qcf qcfVar = mp6.z;
                if (p73Var == null) {
                    mp6VarArr[i] = qcfVar;
                } else {
                    p73Var.getClass();
                    long l = p73Var.l(j15, T2) + j14;
                    long b = tb3Var.b(T2);
                    if (lp6Var != null) {
                        j7 = lp6Var.b();
                    } else {
                        p73 p73Var2 = tb3Var.d;
                        p73Var2.getClass();
                        j7 = jhc.j(p73Var2.K(j, j15) + j14, l, b);
                    }
                    long j16 = j7;
                    if (j16 < l) {
                        mp6VarArr[i] = qcfVar;
                    } else {
                        mp6VarArr[i] = new ub3(vb3Var.b(i), j16, b);
                    }
                }
                i++;
                T3 = j13;
            }
            long j17 = T3;
            long j18 = 0;
            if (!vb3Var.j.d || tb3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = tb3VarArr[0].d(tb3VarArr[0].b(T2));
                f73 f73Var3 = vb3Var.j;
                long j19 = f73Var3.a;
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - jhc.T(j19 + f73Var3.b(vb3Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            v07Var = v07Var2;
            z31Var2 = z31Var;
            long j20 = j18;
            vb3Var.i.b(j9, j10, j3, list3, mp6VarArr);
            int d2 = vb3Var.i.d();
            SystemClock.elapsedRealtime();
            tb3 b2 = vb3Var.b(d2);
            long j21 = b2.e;
            long j22 = b2.f;
            p73 p73Var3 = b2.d;
            hh0 hh0Var = b2.c;
            a41 a41Var = b2.a;
            pg9 pg9Var = b2.b;
            if (a41Var != null) {
                d79 d79Var2 = a41Var.r == null ? pg9Var.e : null;
                if (p73Var3 == null) {
                    list2 = list3;
                    d79Var = pg9Var.c();
                } else {
                    list2 = list3;
                    d79Var = null;
                }
                if (d79Var2 != null || d79Var != null) {
                    n83 n83Var = vb3Var.e;
                    kq4 n = vb3Var.i.n();
                    int o = vb3Var.i.o();
                    Object r = vb3Var.i.r();
                    if (d79Var2 != null) {
                        d79 a = d79Var2.a(d79Var, hh0Var.a);
                        if (a != null) {
                            d79Var2 = a;
                        }
                    } else {
                        d79Var.getClass();
                        d79Var2 = d79Var;
                    }
                    z31Var2.c = new rs5(n83Var, vme.a(pg9Var, hh0Var.a, d79Var2, 0), n, o, r, b2.a);
                    z4 = z31Var2.b;
                    ti2Var = (ti2) z31Var2.c;
                    z31Var2.c = null;
                    z31Var2.b = false;
                    if (ti2Var != null) {
                        long j23 = this.R;
                        if (j23 != Long.MIN_VALUE && ti2Var.h >= j23) {
                            z5 = true;
                            if (!z4) {
                                j8 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (ti2Var == null) {
                                        return false;
                                    }
                                    this.G = ti2Var;
                                    boolean z6 = ti2Var instanceof ah0;
                                    ni2 ni2Var = this.F;
                                    if (z6) {
                                        ah0 ah0Var = (ah0) ti2Var;
                                        if (z) {
                                            long j24 = ah0Var.h;
                                            long j25 = this.J;
                                            if (j24 < j25) {
                                                this.y.t = j25;
                                                for (rx9 rx9Var : this.E) {
                                                    rx9Var.t = this.J;
                                                }
                                                this.O = this.N;
                                            }
                                            this.N = false;
                                            this.J = j2;
                                        }
                                        ah0Var.y = ni2Var;
                                        rx9[] rx9VarArr = (rx9[]) ni2Var.c;
                                        int[] iArr = new int[rx9VarArr.length];
                                        for (int i2 = 0; i2 < rx9VarArr.length; i2++) {
                                            iArr[i2] = rx9VarArr[i2].z();
                                        }
                                        ah0Var.E = iArr;
                                        this.w.add(ah0Var);
                                    } else if (ti2Var instanceof rs5) {
                                        ((rs5) ti2Var).w = ni2Var;
                                    }
                                    v07Var.x0(ti2Var, this, this.n.v3(ti2Var.c));
                                    return true;
                                }
                                j8 = j2;
                            }
                            this.J = j8;
                            this.S = true;
                            return true;
                        }
                    }
                    z5 = false;
                    if (!z4) {
                    }
                    this.J = j8;
                    this.S = true;
                    return true;
                }
            } else {
                list2 = list3;
            }
            f73 f73Var4 = vb3Var.j;
            boolean z7 = f73Var4.d && vb3Var.k == f73Var4.l.size() + (-1);
            boolean z8 = (z7 && j21 == -9223372036854775807L) ? false : true;
            if (b2.c() == j20) {
                z31Var2.b = z8;
            } else {
                p73Var3.getClass();
                boolean z9 = z8;
                long l2 = p73Var3.l(j21, T2) + j22;
                long b3 = b2.b(T2);
                if (z7) {
                    long d3 = b2.d(b3);
                    z2 = z9 & ((d3 - b2.e(b3)) + d3 >= j21);
                } else {
                    z2 = z9;
                }
                if (lp6Var != null) {
                    j5 = lp6Var.b();
                    j4 = b3;
                } else {
                    p73Var3.getClass();
                    j4 = b3;
                    j5 = jhc.j(p73Var3.K(j, j21) + j22, l2, j4);
                }
                long j26 = j5;
                if (j26 < l2) {
                    vb3Var.l = new uh0();
                } else {
                    if (j26 <= j4) {
                        long j27 = j;
                        if (!vb3Var.m || j26 < j4) {
                            if (!z2 || b2.e(j26) < j21) {
                                long j28 = 1;
                                int min2 = (int) Math.min(1L, (j4 - j26) + 1);
                                if (j21 != -9223372036854775807L) {
                                    while (min2 > 1) {
                                        j6 = j28;
                                        if (b2.e((min2 + j26) - j6) < j21) {
                                            break;
                                        }
                                        min2--;
                                        j28 = j6;
                                    }
                                }
                                j6 = j28;
                                long j29 = list2.isEmpty() ? j27 : -9223372036854775807L;
                                n83 n83Var2 = vb3Var.e;
                                int i3 = vb3Var.d;
                                kq4 n2 = vb3Var.i.n();
                                int o2 = vb3Var.i.o();
                                Object r2 = vb3Var.i.r();
                                long e = b2.e(j26);
                                p73Var3.getClass();
                                d79 A = p73Var3.A(j26 - j22);
                                if (a41Var == null) {
                                    vw2Var = new lra(n83Var2, vme.a(pg9Var, hh0Var.a, A, b2.f(j26, j17) ? 0 : 8), n2, o2, r2, e, b2.d(j26), j26, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        p73Var3.getClass();
                                        d79 a2 = A.a(p73Var3.A((j26 + i4) - j22), hh0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        A = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    vw2Var = new vw2(n83Var2, vme.a(pg9Var, hh0Var.a, A, b2.f(j30, j17) ? 0 : 8), n2, o2, r2, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, pj7.k(n2.t) ? e : -pg9Var.c, b2.a);
                                }
                                z31Var2.c = vw2Var;
                            } else {
                                z31Var2.b = true;
                            }
                        }
                    }
                    z31Var2.b = z2;
                }
            }
            z4 = z31Var2.b;
            ti2Var = (ti2) z31Var2.c;
            z31Var2.c = null;
            z31Var2.b = false;
            if (ti2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.J = j8;
            this.S = true;
            return true;
        }
        z = y;
        z31Var = z31Var3;
        j2 = -9223372036854775807L;
        v07Var = v07Var2;
        z31Var2 = z31Var;
        z4 = z31Var2.b;
        ti2Var = (ti2) z31Var2.c;
        z31Var2.c = null;
        z31Var2.b = false;
        if (ti2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.J = j8;
        this.S = true;
        return true;
    }

    @Override // fda
    public final long s() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.J;
        }
        long j = this.K;
        ah0 v = v();
        if (!v.c()) {
            ArrayList arrayList = this.w;
            v = arrayList.size() > 1 ? (ah0) m00.g(2, arrayList) : null;
        }
        if (v != null) {
            j = Math.max(j, v.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // fda
    public final void t(long j) {
        boolean z;
        v07 v07Var = this.r;
        if (v07Var.V() || y()) {
            return;
        }
        boolean Z = v07Var.Z();
        List list = this.x;
        vb3 vb3Var = this.e;
        ArrayList arrayList = this.w;
        if (Z) {
            ti2 ti2Var = this.G;
            ti2Var.getClass();
            boolean z2 = ti2Var instanceof ah0;
            if (z2 && x(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.R;
            if (j2 == Long.MIN_VALUE || ti2Var.h < j2) {
                if (!(vb3Var.l == null ? vb3Var.i.g(j, ti2Var, list) : false)) {
                    return;
                }
            }
            v07Var.w();
            if (z2) {
                this.M = (ah0) ti2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (vb3Var.l != null || vb3Var.i.length() < 2) ? list.size() : vb3Var.i.k(j, list));
        if (this.R != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((ah0) arrayList.get(min - 1)).h >= this.R) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            x1f.p(!v07Var.Z());
            int size = arrayList.size();
            while (true) {
                if (min >= size) {
                    min = -1;
                    break;
                } else if (!x(min)) {
                    break;
                } else {
                    min++;
                }
            }
            if (min != -1) {
                long j3 = v().n;
                ah0 u = u(min);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
                this.S = false;
                this.h.B(u.h, this.a, j3);
            }
        }
        if (z) {
            this.J = -9223372036854775807L;
            this.S = true;
        }
    }

    public final ah0 u(int i) {
        ArrayList arrayList = this.w;
        ah0 ah0Var = (ah0) arrayList.get(i);
        jhc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(ah0Var.d(0));
        while (true) {
            rx9[] rx9VarArr = this.E;
            if (i2 >= rx9VarArr.length) {
                return ah0Var;
            }
            rx9 rx9Var = rx9VarArr[i2];
            i2++;
            rx9Var.o(ah0Var.d(i2));
        }
    }

    public final ah0 v() {
        return (ah0) m00.g(1, this.w);
    }

    @Override // rd6
    public final void w(ud6 ud6Var, long j, long j2, boolean z) {
        ti2 ti2Var = (ti2) ud6Var;
        this.G = null;
        this.M = null;
        od6 od6Var = new od6(ti2Var.a, ti2Var.b, j);
        a7b a7bVar = ti2Var.r;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        this.n.getClass();
        this.h.o(pd6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n);
        if (z) {
            return;
        }
        if (y()) {
            this.y.G(false);
            for (rx9 rx9Var : this.E) {
                rx9Var.G(false);
            }
        } else if (ti2Var instanceof ah0) {
            ArrayList arrayList = this.w;
            u(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.J = this.K;
            }
        }
        this.f.z(this);
    }

    public final boolean x(int i) {
        int v;
        ah0 ah0Var = (ah0) this.w.get(i);
        if (this.y.v() > ah0Var.d(0)) {
            return true;
        }
        int i2 = 0;
        do {
            rx9[] rx9VarArr = this.E;
            if (i2 >= rx9VarArr.length) {
                return false;
            }
            v = rx9VarArr[i2].v();
            i2++;
        } while (v <= ah0Var.d(i2));
        return true;
    }

    public final boolean y() {
        return this.J != -9223372036854775807L;
    }

    public final boolean z() {
        return ((!this.N && !this.O) || this.S || this.r.V()) ? false : true;
    }
}
