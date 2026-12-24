// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class y83 extends bi0 {
    public final HashMap A;
    public lv5 B;
    public ej6 C;
    public final Uri D;
    public x93 E;
    public b57 F;
    public ufc G;
    public IOException H;
    public Handler I;
    public p83 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public p07 R;
    public j07 S;
    public final boolean i;
    public final v93 j;
    public final a57 k;
    public final mo7 l;
    public final qu3 m;
    public final llf n;
    public final yja o;
    public final short p;
    public final int q;
    public final kq r;
    public final q88 s;
    public final cq6 t;
    public final Object u;
    public final SparseArray v;
    public final u83 w;
    public final u83 x;
    public final d65 y;
    public final yh6 z;

    static {
        q07.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [u83] */
    /* JADX WARN: Type inference failed for: r2v9, types: [u83] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public y83(p07 p07Var, v93 v93Var, q88 q88Var, a57 a57Var, mo7 mo7Var, qu3 qu3Var, llf llfVar, long j, long j2) {
        this.R = p07Var;
        this.S = p07Var.c;
        Uri uri = p07Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = v93Var;
        this.s = q88Var;
        this.k = a57Var;
        this.m = qu3Var;
        this.n = llfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = mo7Var;
        this.o = new yja((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = lv5.u(new ej6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new d65(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new cq6(this, (byte) 21);
        this.z = new mnd(this, (byte) 24);
        this.w = new Runnable(this) { // from class: u83
            public final /* synthetic */ y83 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                y83 y83Var = this.b;
                switch (b2) {
                    case 0:
                        y83Var.D();
                        break;
                    default:
                        try {
                            y83Var.z(false);
                            break;
                        } catch (Exception e) {
                            y83Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: u83
            public final /* synthetic */ y83 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                y83 y83Var = this.b;
                switch (b22) {
                    case 0:
                        y83Var.D();
                        break;
                    default:
                        try {
                            y83Var.z(false);
                            break;
                        } catch (Exception e) {
                            y83Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(ch8 ch8Var) {
        List list = ch8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(oh3 oh3Var, q88 q88Var) {
        x93 x93Var = this.E;
        Uri parse = Uri.parse(oh3Var.c);
        Map map = Collections.EMPTY_MAP;
        vaf.l(parse, "The uri must be set.");
        this.F.x0(new r88(x93Var, new da3(parse, 1, null, map, 0L, -1L, null, 1), 5, q88Var), new v83(this), 1);
    }

    public final ej6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        ej6 ej6Var = this.C;
        if (ej6Var != null && !hashMap.containsKey(ej6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                ej6 ej6Var2 = (ej6) this.B.get(i);
                if (ej6Var2.b.equals(this.C.b)) {
                    this.C = ej6Var2;
                    return ej6Var2;
                }
            }
        }
        ej6 ej6Var3 = (ej6) this.B.get(0);
        ej6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            ej6 ej6Var4 = (ej6) this.B.get(i2);
            Long l = (Long) hashMap.get(ej6Var4.b);
            if (l == null) {
                this.C = ej6Var4;
                return ej6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                ej6Var3 = ej6Var4;
            }
        }
        this.C = ej6Var3;
        return ej6Var3;
    }

    public final synchronized void C(j07 j07Var) {
        this.S = j07Var;
    }

    public final void D() {
        ej6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.W()) {
            return;
        }
        if (this.F.a0()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        vaf.l(uri, "The uri must be set.");
        r88 r88Var = new r88(this.E, new da3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        cq6 cq6Var = this.t;
        this.n.getClass();
        this.F.x0(r88Var, cq6Var, 3);
    }

    @Override // bi0
    public final boolean a(p07 p07Var) {
        k07 k07Var = i().b;
        k07Var.getClass();
        k07 k07Var2 = p07Var.b;
        return k07Var2 != null && k07Var2.a.equals(k07Var.a) && k07Var2.e.equals(k07Var.e) && Objects.equals(k07Var2.c, k07Var.c);
    }

    @Override // bi0
    public final h17 c(f77 f77Var, ue3 ue3Var, long j) {
        int intValue = ((Integer) f77Var.a).intValue() - this.Q;
        kq b = b(f77Var);
        nu3 nu3Var = new nu3(this.d.c, 0, f77Var);
        int i = this.Q + intValue;
        p83 p83Var = this.J;
        ufc ufcVar = this.G;
        long j2 = this.N;
        vq8 vq8Var = this.g;
        vq8Var.getClass();
        t83 t83Var = new t83(i, p83Var, this.o, intValue, this.k, ufcVar, this.m, nu3Var, this.n, b, j2, this.z, ue3Var, this.l, this.y, vq8Var);
        this.v.put(i, t83Var);
        return t83Var;
    }

    @Override // bi0
    public final synchronized p07 i() {
        return this.R;
    }

    @Override // bi0
    public final void k() {
        this.z.f();
    }

    @Override // bi0
    public final void m(ufc ufcVar) {
        this.G = ufcVar;
        Looper myLooper = Looper.myLooper();
        vq8 vq8Var = this.g;
        vq8Var.getClass();
        qu3 qu3Var = this.m;
        qu3Var.q(myLooper, vq8Var);
        qu3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new b57("DashMediaSource");
        this.I = spc.q(null);
        D();
    }

    @Override // bi0
    public final void o(h17 h17Var) {
        t83 t83Var = (t83) h17Var;
        tq8 tq8Var = t83Var.y;
        tq8Var.r = true;
        tq8Var.d.removeCallbacksAndMessages(null);
        for (gk2 gk2Var : t83Var.I) {
            gk2Var.E(t83Var);
        }
        t83Var.H = null;
        this.v.remove(t83Var.a);
    }

    @Override // bi0
    public final void q() {
        this.K = false;
        this.E = null;
        b57 b57Var = this.F;
        if (b57Var != null) {
            b57Var.g0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = lv5.u(new ej6(this.D));
            this.A.clear();
            this.C = null;
        }
        this.H = null;
        Handler handler = this.I;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.I = null;
        }
        this.N = -9223372036854775807L;
        this.O = 0;
        this.P = -9223372036854775807L;
        this.v.clear();
        yja yjaVar = this.o;
        ((HashMap) yjaVar.b).clear();
        ((HashMap) yjaVar.c).clear();
        ((HashMap) yjaVar.d).clear();
        this.m.release();
    }

    @Override // bi0
    public final synchronized void t(p07 p07Var) {
        this.R = p07Var;
        this.S = p07Var.c;
    }

    public final synchronized j07 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        b57 b57Var = this.F;
        v83 v83Var = new v83(this);
        synchronized (gwd.b) {
            z = gwd.c;
        }
        if (z) {
            v83Var.a();
            return;
        }
        if (b57Var == null) {
            b57Var = new b57("SntpClient");
        }
        b57Var.x0(new nm5((byte) 26), new k59(v83Var, (byte) 13), 1);
    }

    public final void x(r88 r88Var, long j, long j2) {
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        udb udbVar = r88Var.d;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        this.n.getClass();
        this.r.p(qh6Var, r88Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        rtd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0191, code lost:
    
        r14 = r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:253:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(boolean z) {
        ch8 ch8Var;
        long j;
        long j2;
        y83 y83Var;
        long j3;
        boolean z2;
        long j4;
        p83 p83Var;
        boolean z3;
        long j5;
        long j6;
        ch8 ch8Var2;
        long j7;
        int i;
        long j8;
        j07 j07Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        gk2[] gk2VarArr;
        u83 u83Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                t83 t83Var = (t83) sparseArray3.valueAt(i3);
                p83 p83Var2 = this.J;
                int i4 = keyAt - this.Q;
                t83Var.L = p83Var2;
                t83Var.M = i4;
                tq8 tq8Var = t83Var.y;
                tq8Var.n = z5;
                tq8Var.f = p83Var2;
                Iterator it = tq8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < tq8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                gk2[] gk2VarArr2 = t83Var.I;
                if (gk2VarArr2 != null) {
                    int length = gk2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        fd3 fd3Var = gk2VarArr2[i6].e;
                        dd3[] dd3VarArr = fd3Var.h;
                        try {
                            fd3Var.j = p83Var2;
                            fd3Var.k = i4;
                            long d = p83Var2.d(i4);
                            ArrayList a = fd3Var.a();
                            sparseArray2 = sparseArray3;
                            gk2VarArr = gk2VarArr2;
                            int i7 = 0;
                            while (i7 < dd3VarArr.length) {
                                try {
                                    dd3[] dd3VarArr2 = dd3VarArr;
                                    dd3VarArr2[i7] = dd3VarArr2[i7].a(d, (tm9) a.get(fd3Var.i.j(i7)));
                                    i7++;
                                    dd3VarArr = dd3VarArr2;
                                } catch (ti0 e) {
                                    e = e;
                                    fd3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    gk2VarArr2 = gk2VarArr;
                                }
                            }
                        } catch (ti0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            gk2VarArr = gk2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        gk2VarArr2 = gk2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    t83Var.H.f(t83Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                t83Var.N = p83Var2.b(i4).d;
                for (d84 d84Var : t83Var.J) {
                    Iterator it2 = t83Var.N.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            e84 e84Var = (e84) it2.next();
                            if (e84Var.a().equals(d84Var.e.a())) {
                                d84Var.b(e84Var, (p83Var2.d && i4 == p83Var2.l.size() + (-1)) ? z4 : false);
                            }
                        }
                    }
                }
            } else {
                sparseArray = sparseArray3;
                i2 = i3;
            }
            i3 = i2 + 1;
            sparseArray3 = sparseArray;
            z5 = false;
        }
        int i8 = 1;
        ch8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        ch8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long T = spc.T(spc.E(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long T2 = spc.T(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            ch8Var = b;
            if (i9 >= list.size()) {
                j = 0;
                break;
            }
            ia iaVar = (ia) list.get(i9);
            j = 0;
            List list2 = iaVar.c;
            int i10 = iaVar.b;
            boolean z6 = (i10 == i8 || i10 == 2) ? false : true;
            if ((!v || !z6) && !list2.isEmpty()) {
                z83 c = ((tm9) list2.get(0)).c();
                if (c == null || c.n2(d3, T) == 0) {
                    break;
                } else {
                    T2 = Math.max(T2, c.a(c.I(d3, T)) + T2);
                }
            }
            i9++;
            i8 = 1;
            b = ch8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long T3 = spc.T(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = T2;
                y83Var = this;
                j3 = j14;
                break;
            }
            ia iaVar2 = (ia) list3.get(i11);
            long j15 = T3;
            List list4 = iaVar2.c;
            int i12 = iaVar2.b;
            boolean z7 = (i12 == 1 || i12 == 2) ? false : true;
            if ((v2 && z7) || list4.isEmpty()) {
                j10 = T2;
            } else {
                z83 c2 = ((tm9) list4.get(0)).c();
                if (c2 == null) {
                    j3 = j15 + d2;
                    y83Var = this;
                    j2 = T2;
                    break;
                }
                long n2 = c2.n2(d2, T);
                if (n2 == j) {
                    y83Var = this;
                    j2 = T2;
                    j3 = j15;
                    break;
                } else {
                    j10 = T2;
                    long I = (c2.I(d2, T) + n2) - 1;
                    j14 = Math.min(j14, c2.x(I, d2) + c2.a(I) + j15);
                }
            }
            i11++;
            T3 = j15;
            T2 = j10;
        }
        if (y83Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                z83 c3 = ((tm9) ((ia) list3.get(i13)).c.get(0)).c();
                if (c3 != null && !c3.I1()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = y83Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - spc.T(j16));
                    long j17 = j3 - j4;
                    p83Var = y83Var.J;
                    if (p83Var.d) {
                        vaf.p(p83Var.a != -9223372036854775807L);
                        long T4 = (T - spc.T(y83Var.J.a)) - j4;
                        j07 j07Var2 = y83Var.i().c;
                        long i0 = spc.i0(T4);
                        j5 = -9223372036854775807L;
                        long j18 = j07Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(i0, j18);
                        } else {
                            i07 i07Var = y83Var.J.j;
                            if (i07Var != null) {
                                long j19 = i07Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(i0, j19);
                                }
                            }
                            j8 = i0;
                        }
                        long i02 = spc.i0(T4 - j17);
                        if (i02 < j && j8 > j) {
                            i02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = y83Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            i02 = Math.min(i02 + j20, i0);
                        }
                        long j21 = i02;
                        long j22 = j07Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = spc.j(j22, j21, i0);
                        } else {
                            i07 i07Var2 = y83Var.J.j;
                            if (i07Var2 != null) {
                                long j23 = i07Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = spc.j(j23, j21, i0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            j07Var = y83Var.S;
                        }
                        long j26 = j07Var.a;
                        if (j26 == -9223372036854775807L) {
                            p83 p83Var3 = y83Var.J;
                            i07 i07Var3 = p83Var3.j;
                            if (i07Var3 != null) {
                                long j27 = i07Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = p83Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = y83Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = spc.j(spc.i0(T4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = j07Var2.d;
                        if (f3 == -3.4028235E38f) {
                            i07 i07Var4 = y83Var.J.j;
                            f3 = i07Var4 != null ? i07Var4.d : -3.4028235E38f;
                        }
                        float f4 = j07Var2.e;
                        if (f4 == -3.4028235E38f) {
                            i07 i07Var5 = y83Var.J.j;
                            f4 = i07Var5 != null ? i07Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            i07 i07Var6 = y83Var.J.j;
                            j9 = T4;
                            z3 = z8;
                            if (i07Var6 == null || i07Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                i07 i07Var7 = new i07();
                                i07Var7.a = j26;
                                i07Var7.b = j24;
                                i07Var7.c = j28;
                                i07Var7.d = f3;
                                i07Var7.e = f2;
                                y83Var.C(new j07(i07Var7));
                                long i03 = spc.i0(j4) + y83Var.J.a;
                                long T5 = j9 - spc.T(y83Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = T5 >= min ? min : T5;
                                j6 = i03;
                                ch8Var2 = ch8Var;
                            }
                        } else {
                            f = f4;
                            j9 = T4;
                            z3 = z8;
                        }
                        f2 = f;
                        i07 i07Var72 = new i07();
                        i07Var72.a = j26;
                        i07Var72.b = j24;
                        i07Var72.c = j28;
                        i07Var72.d = f3;
                        i07Var72.e = f2;
                        y83Var.C(new j07(i07Var72));
                        long i032 = spc.i0(j4) + y83Var.J.a;
                        long T52 = j9 - spc.T(y83Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (T52 >= min2) {
                        }
                        j6 = i032;
                        ch8Var2 = ch8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        ch8Var2 = ch8Var;
                        j7 = j;
                    }
                    long T6 = j4 - spc.T(ch8Var2.b);
                    p83 p83Var4 = y83Var.J;
                    y83Var.n(new w83(p83Var4.a, j6, y83Var.N, y83Var.Q, T6, j17, j7, p83Var4, y83Var.i(), y83Var.J.d ? y83Var.u() : null));
                    if (y83Var.i) {
                        return;
                    }
                    y83Var.I.removeCallbacks(u83Var);
                    if (z3) {
                        Handler handler = y83Var.I;
                        p83 p83Var5 = y83Var.J;
                        long E = spc.E(y83Var.N);
                        int size2 = p83Var5.l.size() - 1;
                        ch8 b3 = p83Var5.b(size2);
                        long j29 = b3.b;
                        List list5 = b3.c;
                        long T7 = spc.T(j29);
                        long d4 = p83Var5.d(size2);
                        long T8 = spc.T(E);
                        long T9 = spc.T(p83Var5.a);
                        long T10 = spc.T(p83Var5.e);
                        if (T10 == j5 || T10 >= 5000000) {
                            T10 = 5000000;
                        }
                        int i14 = 0;
                        while (i14 < list5.size()) {
                            List list6 = ((ia) list5.get(i14)).c;
                            if (list6.isEmpty()) {
                                i = i14;
                            } else {
                                i = i14;
                                z83 c4 = ((tm9) list6.get(0)).c();
                                if (c4 != null) {
                                    long R = (c4.R(d4, T8) + (T9 + T7)) - T8;
                                    if (R > j && (R < T10 - 100000 || (R > T10 && R < T10 + 100000))) {
                                        T10 = R;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(u83Var, l7f.b(T10, 1000L, RoundingMode.CEILING));
                    }
                    if (y83Var.K) {
                        y83Var.D();
                        return;
                    }
                    if (z) {
                        p83 p83Var6 = y83Var.J;
                        if (p83Var6.d) {
                            long j30 = p83Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                y83Var.I.postDelayed(y83Var.w, Math.max(j, (y83Var.L + j30) - SystemClock.elapsedRealtime()));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            j4 = j2;
            long j172 = j3 - j4;
            p83Var = y83Var.J;
            if (p83Var.d) {
            }
            long T62 = j4 - spc.T(ch8Var2.b);
            p83 p83Var42 = y83Var.J;
            y83Var.n(new w83(p83Var42.a, j6, y83Var.N, y83Var.Q, T62, j172, j7, p83Var42, y83Var.i(), y83Var.J.d ? y83Var.u() : null));
            if (y83Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        p83Var = y83Var.J;
        if (p83Var.d) {
        }
        long T622 = j4 - spc.T(ch8Var2.b);
        p83 p83Var422 = y83Var.J;
        y83Var.n(new w83(p83Var422.a, j6, y83Var.N, y83Var.Q, T622, j1722, j7, p83Var422, y83Var.i(), y83Var.J.d ? y83Var.u() : null));
        if (y83Var.i) {
        }
    }
}
