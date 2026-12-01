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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class yi2 implements ux9, gda, qd6, ud6 {
    public final sx9[] E;
    public final ni2 F;
    public ti2 G;
    public jq4 H;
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
    public final jq4[] c;
    public final boolean[] d;
    public final vb3 e;
    public final j73 f;
    public final jp h;
    public final rcf n;
    public final u07 r;
    public final z31 s;
    public final ArrayList w;
    public final List x;
    public final sx9 y;

    public yi2(int i, int[] iArr, jq4[] jq4VarArr, vb3 vb3Var, j73 j73Var, u07 u07Var, long j, ws3 ws3Var, ts3 ts3Var, rcf rcfVar, jp jpVar, boolean z, long j2, le9 le9Var) {
        this.a = i;
        this.b = iArr;
        this.c = jq4VarArr;
        this.e = vb3Var;
        this.f = j73Var;
        this.h = jpVar;
        this.n = rcfVar;
        this.r = le9Var != null ? new u07((Object) le9Var, (byte) 5) : new u07("ChunkSampleStream");
        this.s = new z31((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new sx9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        sx9[] sx9VarArr = new sx9[i2];
        ws3Var.getClass();
        sx9 sx9Var = new sx9(u07Var, ws3Var, ts3Var);
        this.y = sx9Var;
        iArr2[0] = i;
        sx9VarArr[0] = sx9Var;
        int i3 = 0;
        while (i3 < length) {
            sx9 sx9Var2 = new sx9(u07Var, null, null);
            this.E[i3] = sx9Var2;
            int i4 = i3 + 1;
            sx9VarArr[i4] = sx9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new ni2((Object) iArr2, (Object) sx9VarArr, (byte) 8);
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
            jq4 jq4Var = ah0Var.d;
            if (!jq4Var.equals(this.H)) {
                this.h.i(this.a, jq4Var, ah0Var.e, ah0Var.f, ah0Var.h);
            }
            this.H = jq4Var;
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
        sx9 sx9Var = this.y;
        sx9Var.l();
        qs3 qs3Var = sx9Var.h;
        if (qs3Var != null) {
            qs3Var.c(sx9Var.e);
            sx9Var.h = null;
            sx9Var.g = null;
        }
        for (sx9 sx9Var2 : this.E) {
            sx9Var2.l();
            qs3 qs3Var2 = sx9Var2.h;
            if (qs3Var2 != null) {
                qs3Var2.c(sx9Var2.e);
                sx9Var2.h = null;
                sx9Var2.g = null;
            }
        }
        this.r.g0(this);
    }

    @Override // qd6
    public final void W0(td6 td6Var, long j, long j2, int i) {
        ti2 ti2Var = (ti2) td6Var;
        nd6 nd6Var = new nd6(ti2Var.a, ti2Var.b, j);
        if (i != 0) {
            b7b b7bVar = ti2Var.r;
            nd6Var.d = b7bVar.c;
            nd6Var.e = b7bVar.d;
            nd6Var.f = j2;
            nd6Var.g = b7bVar.b;
        }
        this.h.u(new od6(nd6Var), ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, i);
    }

    @Override // ux9
    public final int a() {
        if (this.N) {
            return 2;
        }
        return this.O ? 4 : 0;
    }

    @Override // ud6
    public final void b() {
        sx9 sx9Var = this.y;
        sx9Var.G(true);
        qs3 qs3Var = sx9Var.h;
        if (qs3Var != null) {
            qs3Var.c(sx9Var.e);
            sx9Var.h = null;
            sx9Var.g = null;
        }
        for (sx9 sx9Var2 : this.E) {
            sx9Var2.G(true);
            qs3 qs3Var2 = sx9Var2.h;
            if (qs3Var2 != null) {
                qs3Var2.c(sx9Var2.e);
                sx9Var2.h = null;
                sx9Var2.g = null;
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
                vk8 vk8Var = (vk8) j73Var.E.remove(this);
                if (vk8Var != null) {
                    sx9 sx9Var3 = vk8Var.a;
                    sx9Var3.G(true);
                    qs3 qs3Var3 = sx9Var3.h;
                    if (qs3Var3 != null) {
                        qs3Var3.c(null);
                        sx9Var3.h = null;
                        sx9Var3.g = null;
                    }
                }
            }
        }
    }

    @Override // gda
    public final long e() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return v().n;
    }

    @Override // gda
    public final boolean f() {
        return this.r.Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // qd6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rd6 f2(td6 td6Var, long j, long j2, IOException iOException, int i) {
        rcf rcfVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        rd6 rd6Var;
        boolean a;
        ti2 ti2Var = (ti2) td6Var;
        b7b b7bVar = ti2Var.r;
        jq4 jq4Var = ti2Var.d;
        long j4 = ti2Var.h;
        long j5 = b7bVar.b;
        boolean z5 = ti2Var instanceof ah0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && x(size)) ? false : true;
        nd6 nd6Var = new nd6(ti2Var.a, ti2Var.b, j);
        b7b b7bVar2 = ti2Var.r;
        nd6Var.d = b7bVar2.c;
        nd6Var.e = b7bVar2.d;
        nd6Var.f = j2;
        nd6Var.g = j5;
        od6 od6Var = new od6(nd6Var);
        mhc.i0(j4);
        mhc.i0(ti2Var.n);
        dd ddVar = new dd(iOException, i, (byte) 8);
        vb3 vb3Var = this.e;
        tb3[] tb3VarArr = vb3Var.h;
        sda sdaVar = vb3Var.b;
        rcf rcfVar2 = this.n;
        if (z6) {
            vk8 vk8Var = vb3Var.g;
            if (vk8Var != null) {
                long j6 = vk8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                wk8 wk8Var = vk8Var.e;
                if (wk8Var.f.d) {
                    if (!wk8Var.n) {
                        if (z7) {
                            if (wk8Var.h) {
                                wk8Var.n = true;
                                wk8Var.h = false;
                                o73 o73Var = (o73) wk8Var.b.a;
                                o73Var.I.removeCallbacks(o73Var.x);
                                o73Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    rcfVar = rcfVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            rd6Var = u07.y;
                            if (z2) {
                                y1f.p(u(size) == ti2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.J = this.K;
                                }
                            }
                            if (rd6Var == null) {
                                rcfVar.getClass();
                                long w3 = rcf.w3(ddVar);
                                rd6Var = w3 != -9223372036854775807L ? new rd6(0, w3) : u07.E;
                            }
                            rd6 rd6Var2 = rd6Var;
                            a = rd6Var2.a();
                            this.h.r(od6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a);
                            if (!a) {
                                this.G = null;
                                rcfVar.getClass();
                                this.f.z(this);
                            }
                            return rd6Var2;
                        }
                        bld.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    rd6Var = null;
                    if (rd6Var == null) {
                    }
                    rd6 rd6Var22 = rd6Var;
                    a = rd6Var22.a();
                    this.h.r(od6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return rd6Var22;
                }
            }
            if (!vb3Var.j.d && (ti2Var instanceof kp6) && (iOException instanceof nl5) && ((nl5) iOException).c == 404) {
                tb3 tb3Var = tb3VarArr[vb3Var.i.e(ti2Var.d)];
                long c = tb3Var.c();
                if (c != -1 && c != 0) {
                    p73 p73Var = tb3Var.d;
                    p73Var.getClass();
                    if (((kp6) ti2Var).b() > ((p73Var.Z() + tb3Var.f) + c) - 1) {
                        vb3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        rcfVar = rcfVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        rd6Var = null;
                        if (rd6Var == null) {
                        }
                        rd6 rd6Var222 = rd6Var;
                        a = rd6Var222.a();
                        this.h.r(od6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return rd6Var222;
                    }
                }
            }
            tb3 tb3Var2 = tb3VarArr[vb3Var.i.e(jq4Var)];
            pg9 pg9Var = tb3Var2.b;
            hh0 hh0Var = tb3Var2.c;
            hh0 F = sdaVar.F(pg9Var.b);
            if (F == null || hh0Var.equals(F)) {
                k84 k84Var = vb3Var.i;
                or5 or5Var = tb3Var2.b.b;
                rcfVar = rcfVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = k84Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (k84Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < or5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((hh0) or5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList f = sdaVar.f(or5Var);
                for (int i5 = 0; i5 < f.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((hh0) f.get(i5)).c));
                }
                ld6 ld6Var = new ld6(false, size2, size2 - hashSet2.size(), length, i2);
                if (ld6Var.a(2) || ld6Var.a(1)) {
                    rcfVar.getClass();
                    md6 u3 = rcf.u3(ld6Var, ddVar);
                    if (u3 != null) {
                        long j7 = u3.b;
                        byte b = u3.a;
                        if (ld6Var.a(b)) {
                            if (b == 2) {
                                k84 k84Var2 = vb3Var.i;
                                z4 = k84Var2.p(k84Var2.e(jq4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = hh0Var.b;
                                    HashMap hashMap = (HashMap) sdaVar.a;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = mhc.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = hh0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) sdaVar.b;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = mhc.a;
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
                            rd6Var = null;
                            if (rd6Var == null) {
                            }
                            rd6 rd6Var2222 = rd6Var;
                            a = rd6Var2222.a();
                            this.h.r(od6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return rd6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            rcfVar = rcfVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            rd6Var = null;
            if (rd6Var == null) {
            }
            rd6 rd6Var22222 = rd6Var;
            a = rd6Var22222.a();
            this.h.r(od6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a);
            if (!a) {
            }
            return rd6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        rcfVar = rcfVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        rd6Var = null;
        if (rd6Var == null) {
        }
        rd6 rd6Var222222 = rd6Var;
        a = rd6Var222222.a();
        this.h.r(od6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a);
        if (!a) {
        }
        return rd6Var222222;
    }

    @Override // ux9
    public final void g() {
        u07 u07Var = this.r;
        u07Var.g();
        this.y.C();
        if (u07Var.Z()) {
            return;
        }
        vb3 vb3Var = this.e;
        uh0 uh0Var = vb3Var.l;
        if (uh0Var != null) {
            throw uh0Var;
        }
        vb3Var.a.g();
    }

    @Override // qd6
    public final void g0(td6 td6Var, long j, long j2) {
        ti2 ti2Var = (ti2) td6Var;
        this.G = null;
        vb3 vb3Var = this.e;
        tb3[] tb3VarArr = vb3Var.h;
        if (ti2Var instanceof qs5) {
            int e = vb3Var.i.e(((qs5) ti2Var).d);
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
        vk8 vk8Var = vb3Var.g;
        if (vk8Var != null) {
            long j3 = vk8Var.d;
            if (j3 == -9223372036854775807L || ti2Var.n > j3) {
                vk8Var.d = ti2Var.n;
            }
            vk8Var.e.h = true;
        }
        nd6 nd6Var = new nd6(ti2Var.a, ti2Var.b, j);
        b7b b7bVar = ti2Var.r;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        this.n.getClass();
        this.h.q(od6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n);
        this.f.z(this);
    }

    @Override // ux9
    public final boolean i() {
        return !y() && this.y.A(this.S);
    }

    @Override // ux9
    public final int m(long j) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        sx9 sx9Var = this.y;
        int x = sx9Var.x(j, z2);
        ah0 ah0Var = this.M;
        if (ah0Var != null) {
            x = Math.min(x, ah0Var.d(0) - sx9Var.v());
        }
        sx9Var.L(x);
        A();
        return x;
    }

    @Override // ux9
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return -3;
        }
        ah0 ah0Var = this.M;
        sx9 sx9Var = this.y;
        if (ah0Var != null && ah0Var.d(0) <= sx9Var.v()) {
            return -3;
        }
        A();
        return sx9Var.F(jl4Var, ya3Var, i, this.S);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // gda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(ce6 ce6Var) {
        long j;
        List list;
        z31 z31Var;
        long j2;
        boolean z;
        tb3[] tb3VarArr;
        long j3;
        u07 u07Var;
        z31 z31Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object vw2Var;
        f79 f79Var;
        long j7;
        boolean z3;
        boolean z4;
        ti2 ti2Var;
        boolean z5;
        long j8;
        if (this.S) {
            return false;
        }
        u07 u07Var2 = this.r;
        if (u07Var2.Z() || u07Var2.V()) {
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
            long j9 = ce6Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = y;
            long T = mhc.T(vb3Var.j.b(vb3Var.k).b) + mhc.T(vb3Var.j.a) + j;
            vk8 vk8Var = vb3Var.g;
            if (vk8Var != null) {
                wk8 wk8Var = vk8Var.e;
                f73 f73Var = wk8Var.f;
                sed sedVar = wk8Var.b;
                if (!f73Var.d) {
                    z3 = false;
                } else if (wk8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = wk8Var.e.ceilingEntry(Long.valueOf(f73Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        o73 o73Var = (o73) sedVar.a;
                        long j11 = o73Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            o73Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && wk8Var.h) {
                        wk8Var.n = true;
                        wk8Var.h = false;
                        o73 o73Var2 = (o73) sedVar.a;
                        o73Var2.I.removeCallbacks(o73Var2.x);
                        o73Var2.D();
                    }
                }
            }
            long T2 = mhc.T(mhc.E(vb3Var.f));
            f73 f73Var2 = vb3Var.j;
            long j12 = f73Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - mhc.T(j12 + f73Var2.b(vb3Var.k).b);
            kp6 kp6Var = list3.isEmpty() ? null : (kp6) pp1.m(1, list3);
            int length = vb3Var.i.length();
            lp6[] lp6VarArr = new lp6[length];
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
                rcf rcfVar = lp6.z;
                if (p73Var == null) {
                    lp6VarArr[i] = rcfVar;
                } else {
                    p73Var.getClass();
                    long l = p73Var.l(j15, T2) + j14;
                    long b = tb3Var.b(T2);
                    if (kp6Var != null) {
                        j7 = kp6Var.b();
                    } else {
                        p73 p73Var2 = tb3Var.d;
                        p73Var2.getClass();
                        j7 = mhc.j(p73Var2.K(j, j15) + j14, l, b);
                    }
                    long j16 = j7;
                    if (j16 < l) {
                        lp6VarArr[i] = rcfVar;
                    } else {
                        lp6VarArr[i] = new ub3(vb3Var.b(i), j16, b);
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
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - mhc.T(j19 + f73Var3.b(vb3Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            u07Var = u07Var2;
            z31Var2 = z31Var;
            long j20 = j18;
            vb3Var.i.b(j9, j10, j3, list3, lp6VarArr);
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
                f79 f79Var2 = a41Var.r == null ? pg9Var.e : null;
                if (p73Var3 == null) {
                    list2 = list3;
                    f79Var = pg9Var.c();
                } else {
                    list2 = list3;
                    f79Var = null;
                }
                if (f79Var2 != null || f79Var != null) {
                    n83 n83Var = vb3Var.e;
                    jq4 n = vb3Var.i.n();
                    int o = vb3Var.i.o();
                    Object r = vb3Var.i.r();
                    if (f79Var2 != null) {
                        f79 a = f79Var2.a(f79Var, hh0Var.a);
                        if (a != null) {
                            f79Var2 = a;
                        }
                    } else {
                        f79Var.getClass();
                        f79Var2 = f79Var;
                    }
                    z31Var2.c = new qs5(n83Var, wme.a(pg9Var, hh0Var.a, f79Var2, 0), n, o, r, b2.a);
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
                                                for (sx9 sx9Var : this.E) {
                                                    sx9Var.t = this.J;
                                                }
                                                this.O = this.N;
                                            }
                                            this.N = false;
                                            this.J = j2;
                                        }
                                        ah0Var.y = ni2Var;
                                        sx9[] sx9VarArr = (sx9[]) ni2Var.c;
                                        int[] iArr = new int[sx9VarArr.length];
                                        for (int i2 = 0; i2 < sx9VarArr.length; i2++) {
                                            iArr[i2] = sx9VarArr[i2].z();
                                        }
                                        ah0Var.E = iArr;
                                        this.w.add(ah0Var);
                                    } else if (ti2Var instanceof qs5) {
                                        ((qs5) ti2Var).w = ni2Var;
                                    }
                                    u07Var.x0(ti2Var, this, this.n.v3(ti2Var.c));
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
                if (kp6Var != null) {
                    j5 = kp6Var.b();
                    j4 = b3;
                } else {
                    p73Var3.getClass();
                    j4 = b3;
                    j5 = mhc.j(p73Var3.K(j, j21) + j22, l2, j4);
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
                                jq4 n2 = vb3Var.i.n();
                                int o2 = vb3Var.i.o();
                                Object r2 = vb3Var.i.r();
                                long e = b2.e(j26);
                                p73Var3.getClass();
                                f79 A = p73Var3.A(j26 - j22);
                                if (a41Var == null) {
                                    vw2Var = new mra(n83Var2, wme.a(pg9Var, hh0Var.a, A, b2.f(j26, j17) ? 0 : 8), n2, o2, r2, e, b2.d(j26), j26, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        p73Var3.getClass();
                                        f79 a2 = A.a(p73Var3.A((j26 + i4) - j22), hh0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        A = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    vw2Var = new vw2(n83Var2, wme.a(pg9Var, hh0Var.a, A, b2.f(j30, j17) ? 0 : 8), n2, o2, r2, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, pj7.k(n2.t) ? e : -pg9Var.c, b2.a);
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
        u07Var = u07Var2;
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

    @Override // gda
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

    @Override // gda
    public final void t(long j) {
        boolean z;
        u07 u07Var = this.r;
        if (u07Var.V() || y()) {
            return;
        }
        boolean Z = u07Var.Z();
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
            u07Var.w();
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
            y1f.p(!u07Var.Z());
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
        mhc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(ah0Var.d(0));
        while (true) {
            sx9[] sx9VarArr = this.E;
            if (i2 >= sx9VarArr.length) {
                return ah0Var;
            }
            sx9 sx9Var = sx9VarArr[i2];
            i2++;
            sx9Var.o(ah0Var.d(i2));
        }
    }

    public final ah0 v() {
        return (ah0) m00.g(1, this.w);
    }

    @Override // qd6
    public final void w(td6 td6Var, long j, long j2, boolean z) {
        ti2 ti2Var = (ti2) td6Var;
        this.G = null;
        this.M = null;
        nd6 nd6Var = new nd6(ti2Var.a, ti2Var.b, j);
        b7b b7bVar = ti2Var.r;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        this.n.getClass();
        this.h.o(od6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n);
        if (z) {
            return;
        }
        if (y()) {
            this.y.G(false);
            for (sx9 sx9Var : this.E) {
                sx9Var.G(false);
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
            sx9[] sx9VarArr = this.E;
            if (i2 >= sx9VarArr.length) {
                return false;
            }
            v = sx9VarArr[i2].v();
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
