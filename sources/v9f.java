// default package

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import j$.util.Objects;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class v9f {
    public int A;
    public boolean B;
    public final Context a;
    public final rr2 b;
    public final boolean c;
    public final f17 d;
    public final dig e;
    public final zjb f;
    public final long g;
    public final HandlerThread h;
    public final zjb i;
    public final ArrayList j;
    public final Object k;
    public final sca l;
    public final ArrayList m;
    public final tn7 n;
    public final bs2 o;
    public final Object p;
    public final Object q;
    public final d50 r;
    public final Object s;
    public final wd9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public v9f(Context context, rr2 rr2Var, n9f n9fVar, hsi hsiVar, ef3 ef3Var, ac3 ac3Var, wd9 wd9Var, tn7 tn7Var, dig digVar, hm2 hm2Var, zjb zjbVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = rr2Var;
        this.d = new f17((Object) ac3Var, (byte) 18);
        this.t = wd9Var;
        this.e = digVar;
        this.f = zjbVar;
        this.g = j;
        this.n = tn7Var;
        this.u = z;
        StringBuilder p = qp8.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(pjf.a);
        p.append("]");
        log.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        sca scaVar = new sca(rr2Var);
        vr5 vr5Var = rr2Var.b;
        this.l = scaVar;
        LogSessionId logSessionId2 = logSessionId;
        va3 va3Var = new va3(context, new wk0(new uh2(context)), logSessionId2);
        int i = 0;
        while (i < vr5Var.size()) {
            u9f u9fVar = new u9f(this, i, rr2Var, n9fVar, hsiVar, ef3Var, hm2Var, logSessionId2);
            uw3 uw3Var = (uw3) vr5Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = n9fVar.d;
            boolean z2 = rr2Var.f;
            qy qyVar = new qy();
            qyVar.a = i2;
            qyVar.b = z2;
            va3 va3Var2 = va3Var;
            arrayList.add(new yba(uw3Var, va3Var2, qyVar, u9fVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            va3Var = va3Var2;
        }
        this.c = this.x != vr5Var.size();
        this.p = new Object();
        this.o = new bs2();
        this.q = new Object();
        this.r = new d50();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new zjb(new Handler(looper, new qq3(this, (byte) 3)));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0157 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.m.size()) {
            while (true) {
                vw9 vw9Var = (vw9) this.m.get(i4);
                if (!vw9Var.d) {
                    qq4 l = vw9Var.l();
                    if (l != null) {
                        if (vw9Var.c != null) {
                            pq4 a = l.a();
                            a.l = vw9Var.c;
                            l = new qq4(a);
                        }
                        if (!vw9Var.a.d(l.t)) {
                            String c = br6.c(l);
                            if (vw9Var.a.d(c)) {
                                pq4 a2 = l.a();
                                a2.s = rj7.n(c);
                                l = new qq4(a2);
                            }
                        }
                        try {
                            vw9Var.a.a(l);
                            vw9Var.d = true;
                        } catch (qn7 e) {
                            throw new b94("Muxer error", e, 7001, i3);
                        } catch (rn7 e2) {
                            throw new b94("Muxer error", e2, 7003, i3);
                        }
                    }
                    i = i4;
                    if (vw9Var.m() && vw9Var.n()) {
                        i4 = i;
                        i3 = 0;
                    }
                }
                if (vw9Var.m()) {
                    tn7 tn7Var = vw9Var.a;
                    int i5 = vw9Var.b;
                    if (tn7Var.f && tn7Var.d.indexOfKey(i5) >= 0) {
                        sn7 sn7Var = (sn7) tn7Var.d.get(i5);
                        tn7Var.j = Math.max(0L, Math.min(tn7Var.j, sn7Var.c));
                        tn7Var.k = Math.max(tn7Var.k, sn7Var.f);
                        dig digVar = tn7Var.c;
                        qq4 qq4Var = sn7Var.a;
                        long j = sn7Var.f;
                        if (j > 0) {
                            long j2 = sn7Var.d;
                            if (j2 > 0) {
                                i = i4;
                                long j3 = sn7Var.c;
                                if (j != j3) {
                                    i2 = (int) pjf.g0(j2, 8000000L, j - j3, RoundingMode.DOWN);
                                    int i6 = sn7Var.e;
                                    c94 c94Var = ((dc3) digVar.a).o;
                                    String str = qq4Var.t;
                                    if (i5 == 1) {
                                        c94Var.h = str;
                                        int i7 = qq4Var.N;
                                        a7i.f(i7 > 0 || i7 == -1);
                                        c94Var.e = i7;
                                        int i8 = qq4Var.P;
                                        a7i.f(i8 > 0 || i8 == -2147483647);
                                        c94Var.f = i8;
                                        a7i.f(i2 > 0 || i2 == -2147483647);
                                        c94Var.d = i2;
                                    } else if (i5 == 2) {
                                        c94Var.o = str;
                                        int i9 = qq4Var.A;
                                        a7i.f(i9 > 0 || i9 == -1);
                                        c94Var.l = i9;
                                        int i10 = qq4Var.B;
                                        a7i.f(i10 > 0 || i10 == -1);
                                        c94Var.k = i10;
                                        c94Var.j = qq4Var.L;
                                        a7i.f(i2 > 0 || i2 == -2147483647);
                                        c94Var.i = i2;
                                        a7i.f(i6 >= 0);
                                        c94Var.m = i6;
                                    }
                                    pjf.M(i5);
                                    LinkedHashMap linkedHashMap = y93.a;
                                    synchronized (y93.class) {
                                    }
                                    if (tn7Var.m != 1) {
                                        tn7Var.d.delete(i5);
                                        if (tn7Var.d.size() == 0) {
                                            tn7Var.g = true;
                                            y93.c();
                                        }
                                    } else if (i5 == 2) {
                                        tn7Var.n = true;
                                    } else if (i5 == 1) {
                                        tn7Var.o = true;
                                    }
                                    long n0 = pjf.n0(tn7Var.k - tn7Var.j);
                                    if (tn7Var.m == 1 && tn7Var.n && (tn7Var.o || tn7Var.s == 1)) {
                                        tn7Var.c.n2(n0);
                                    } else if (tn7Var.g) {
                                        tn7Var.c.n2(n0);
                                    }
                                }
                                i2 = -2147483647;
                                int i62 = sn7Var.e;
                                c94 c94Var2 = ((dc3) digVar.a).o;
                                String str2 = qq4Var.t;
                                if (i5 == 1) {
                                }
                                pjf.M(i5);
                                LinkedHashMap linkedHashMap2 = y93.a;
                                synchronized (y93.class) {
                                }
                            }
                        }
                        i = i4;
                        i2 = -2147483647;
                        int i622 = sn7Var.e;
                        c94 c94Var22 = ((dc3) digVar.a).o;
                        String str22 = qq4Var.t;
                        if (i5 == 1) {
                        }
                        pjf.M(i5);
                        LinkedHashMap linkedHashMap22 = y93.a;
                        synchronized (y93.class) {
                        }
                    }
                    i = i4;
                } else {
                    i = i4;
                    ia3 k = vw9Var.k();
                    if (k != null) {
                        try {
                            tn7 tn7Var2 = vw9Var.a;
                            int i11 = vw9Var.b;
                            ByteBuffer byteBuffer = k.c;
                            byteBuffer.getClass();
                            if (tn7Var2.e(i11, byteBuffer, k.isKeyFrame(), k.e)) {
                                vw9Var.p();
                                i4 = i;
                                i3 = 0;
                            }
                        } catch (qn7 e3) {
                            throw new b94("Muxer error", e3, 7001, 0);
                        }
                    }
                }
                if (vw9Var.m()) {
                }
            }
            i4 = i + 1;
            i3 = 0;
        }
        d();
        tn7 tn7Var3 = this.n;
        if (tn7Var3.g) {
            return;
        }
        if (tn7Var3.m == 1 && tn7Var3.n && (tn7Var3.o || tn7Var3.s == 1)) {
            return;
        }
        this.i.k(3, 10);
    }

    public final void b(int i, b94 b94Var) {
        tn7 tn7Var;
        int i2;
        tr5 tr5Var = new tr5(4);
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            yba ybaVar = (yba) this.j.get(i3);
            ybaVar.h();
            tr5Var.d(ybaVar.i.g());
        }
        byte b = 1;
        boolean z = i == 1;
        boolean z2 = this.B;
        b94 b94Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            log.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + pjf.a + "] [" + xw6.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((vw9) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (b94Var2 == null) {
                        b94Var2 = b94.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((yba) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (b94Var2 == null) {
                        b94Var2 = b94.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                tn7Var = this.n;
            } catch (RuntimeException e3) {
                if (b94Var2 == null) {
                    b94 d = b94.d(e3);
                    this.y = e3;
                    b94Var2 = d;
                }
            } catch (qn7 e4) {
                if (b94Var2 == null) {
                    b94Var2 = new b94("Muxer error", e4, 7001, 0);
                }
            }
            if (i != 0) {
                if (i == 1) {
                    i2 = 1;
                } else {
                    i2 = 2;
                    if (i != 2) {
                        une.b(loa.k(i, "Unexpected end reason "));
                    }
                }
                tn7Var.b(i2);
                zjb zjbVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                zjbVar.f(new u8f(handlerThread, b));
            }
            i2 = 0;
            tn7Var.b(i2);
            zjb zjbVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            zjbVar2.f(new u8f(handlerThread2, b));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (b94Var == null) {
            b94Var = b94Var2;
        }
        if (b94Var == null) {
            if (z2) {
                return;
            }
            a7i.q(this.f.a.post(new mwe((Object) this, (Object) tr5Var, (byte) 15)));
            return;
        }
        if (z2) {
            log.h("TransformerInternal", "Export error after export ended", b94Var);
        } else {
            a7i.q(this.f.a.post(new w7b((Object) this, (Object) tr5Var, (Object) b94Var, (byte) 21)));
        }
    }

    public final void c(b94 b94Var) {
        synchronized (this.s) {
            if (this.B) {
                log.h("TransformerInternal", "Export error after export ended", b94Var);
            } else {
                e();
                this.i.d(b94Var, 4, 2, 0).b();
            }
        }
    }

    public final void d() {
        if (this.B) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            ((uw3) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((yba) this.j.get(i3)).b(this.r);
            if (b != 2) {
                synchronized (this.q) {
                    this.z = b;
                    this.A = 0;
                }
                return;
            }
            i += this.r.a;
            i2++;
        }
        synchronized (this.q) {
            this.z = 2;
            this.A = i / i2;
        }
    }

    public final void e() {
        a7i.p("Internal thread is dead.", this.h.isAlive());
    }
}
