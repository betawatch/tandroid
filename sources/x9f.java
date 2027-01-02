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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class x9f {
    public int A;
    public boolean B;
    public final Context a;
    public final vq2 b;
    public final boolean c;
    public final yy6 d;
    public final ya3 e;
    public final reb f;
    public final long g;
    public final HandlerThread h;
    public final reb i;
    public final ArrayList j;
    public final Object k;
    public final m7g l;
    public final ArrayList m;
    public final el7 n;
    public final fr2 o;
    public final Object p;
    public final Object q;
    public final c50 r;
    public final Object s;
    public final da9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public x9f(Context context, vq2 vq2Var, o9f o9fVar, asi asiVar, ae3 ae3Var, va3 va3Var, da9 da9Var, el7 el7Var, ya3 ya3Var, ll2 ll2Var, reb rebVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = vq2Var;
        this.d = new yy6((Object) va3Var, (byte) 18);
        this.t = da9Var;
        this.e = ya3Var;
        this.f = rebVar;
        this.g = j;
        this.n = el7Var;
        this.u = z;
        StringBuilder p = qm8.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(ojf.a);
        p.append("]");
        dog.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        m7g m7gVar = new m7g(vq2Var);
        xp5 xp5Var = vq2Var.b;
        this.l = m7gVar;
        LogSessionId logSessionId2 = logSessionId;
        q93 q93Var = new q93(context, new m13(new xy6(context, (byte) 25)), logSessionId2);
        int i = 0;
        while (i < xp5Var.size()) {
            w9f w9fVar = new w9f(this, i, vq2Var, o9fVar, asiVar, ae3Var, ll2Var, logSessionId2);
            jv3 jv3Var = (jv3) xp5Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = o9fVar.d;
            boolean z2 = vq2Var.f;
            py pyVar = new py();
            pyVar.a = i2;
            pyVar.b = z2;
            q93 q93Var2 = q93Var;
            arrayList.add(new l7a(jv3Var, q93Var2, pyVar, w9fVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            q93Var = q93Var2;
        }
        this.c = this.x != xp5Var.size();
        this.p = new Object();
        this.o = new fr2();
        this.q = new Object();
        this.r = new c50();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new reb(new Handler(looper, new hp3(this, (byte) 3)));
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
                ns9 ns9Var = (ns9) this.m.get(i4);
                if (!ns9Var.d) {
                    wo4 l = ns9Var.l();
                    if (l != null) {
                        if (ns9Var.c != null) {
                            vo4 a = l.a();
                            a.l = ns9Var.c;
                            l = new wo4(a);
                        }
                        if (!ns9Var.a.d(l.t)) {
                            String c = vo6.c(l);
                            if (ns9Var.a.d(c)) {
                                vo4 a2 = l.a();
                                a2.s = ch7.n(c);
                                l = new wo4(a2);
                            }
                        }
                        try {
                            ns9Var.a.a(l);
                            ns9Var.d = true;
                        } catch (bl7 e) {
                            throw new j74("Muxer error", e, 7001, i3);
                        } catch (cl7 e2) {
                            throw new j74("Muxer error", e2, 7003, i3);
                        }
                    }
                    i = i4;
                    if (ns9Var.m() && ns9Var.n()) {
                        i4 = i;
                        i3 = 0;
                    }
                }
                if (ns9Var.m()) {
                    el7 el7Var = ns9Var.a;
                    int i5 = ns9Var.b;
                    if (el7Var.f && el7Var.d.indexOfKey(i5) >= 0) {
                        dl7 dl7Var = (dl7) el7Var.d.get(i5);
                        el7Var.j = Math.max(0L, Math.min(el7Var.j, dl7Var.c));
                        el7Var.k = Math.max(el7Var.k, dl7Var.f);
                        ya3 ya3Var = el7Var.c;
                        wo4 wo4Var = dl7Var.a;
                        long j = dl7Var.f;
                        if (j > 0) {
                            long j2 = dl7Var.d;
                            if (j2 > 0) {
                                i = i4;
                                long j3 = dl7Var.c;
                                if (j != j3) {
                                    i2 = (int) ojf.g0(j2, 8000000L, j - j3, RoundingMode.DOWN);
                                    int i6 = dl7Var.e;
                                    k74 k74Var = ((za3) ya3Var.b).o;
                                    String str = wo4Var.t;
                                    if (i5 == 1) {
                                        k74Var.h = str;
                                        int i7 = wo4Var.N;
                                        d7i.f(i7 > 0 || i7 == -1);
                                        k74Var.e = i7;
                                        int i8 = wo4Var.P;
                                        d7i.f(i8 > 0 || i8 == -2147483647);
                                        k74Var.f = i8;
                                        d7i.f(i2 > 0 || i2 == -2147483647);
                                        k74Var.d = i2;
                                    } else if (i5 == 2) {
                                        k74Var.o = str;
                                        int i9 = wo4Var.A;
                                        d7i.f(i9 > 0 || i9 == -1);
                                        k74Var.l = i9;
                                        int i10 = wo4Var.B;
                                        d7i.f(i10 > 0 || i10 == -1);
                                        k74Var.k = i10;
                                        k74Var.j = wo4Var.L;
                                        d7i.f(i2 > 0 || i2 == -2147483647);
                                        k74Var.i = i2;
                                        d7i.f(i6 >= 0);
                                        k74Var.m = i6;
                                    }
                                    ojf.M(i5);
                                    LinkedHashMap linkedHashMap = t83.a;
                                    synchronized (t83.class) {
                                    }
                                    if (el7Var.m != 1) {
                                        el7Var.d.delete(i5);
                                        if (el7Var.d.size() == 0) {
                                            el7Var.g = true;
                                            t83.c();
                                        }
                                    } else if (i5 == 2) {
                                        el7Var.n = true;
                                    } else if (i5 == 1) {
                                        el7Var.o = true;
                                    }
                                    long n0 = ojf.n0(el7Var.k - el7Var.j);
                                    if (el7Var.m == 1 && el7Var.n && (el7Var.o || el7Var.s == 1)) {
                                        el7Var.c.M(n0);
                                    } else if (el7Var.g) {
                                        el7Var.c.M(n0);
                                    }
                                }
                                i2 = -2147483647;
                                int i62 = dl7Var.e;
                                k74 k74Var2 = ((za3) ya3Var.b).o;
                                String str2 = wo4Var.t;
                                if (i5 == 1) {
                                }
                                ojf.M(i5);
                                LinkedHashMap linkedHashMap2 = t83.a;
                                synchronized (t83.class) {
                                }
                            }
                        }
                        i = i4;
                        i2 = -2147483647;
                        int i622 = dl7Var.e;
                        k74 k74Var22 = ((za3) ya3Var.b).o;
                        String str22 = wo4Var.t;
                        if (i5 == 1) {
                        }
                        ojf.M(i5);
                        LinkedHashMap linkedHashMap22 = t83.a;
                        synchronized (t83.class) {
                        }
                    }
                    i = i4;
                } else {
                    i = i4;
                    d93 k = ns9Var.k();
                    if (k != null) {
                        try {
                            el7 el7Var2 = ns9Var.a;
                            int i11 = ns9Var.b;
                            ByteBuffer byteBuffer = k.c;
                            byteBuffer.getClass();
                            if (el7Var2.e(i11, byteBuffer, k.isKeyFrame(), k.e)) {
                                ns9Var.p();
                                i4 = i;
                                i3 = 0;
                            }
                        } catch (bl7 e3) {
                            throw new j74("Muxer error", e3, 7001, 0);
                        }
                    }
                }
                if (ns9Var.m()) {
                }
            }
            i4 = i + 1;
            i3 = 0;
        }
        d();
        el7 el7Var3 = this.n;
        if (el7Var3.g) {
            return;
        }
        if (el7Var3.m == 1 && el7Var3.n && (el7Var3.o || el7Var3.s == 1)) {
            return;
        }
        this.i.k(3, 10);
    }

    public final void b(int i, j74 j74Var) {
        el7 el7Var;
        vp5 vp5Var = new vp5(4);
        byte b = 0;
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            l7a l7aVar = (l7a) this.j.get(i2);
            l7aVar.h();
            vp5Var.d(l7aVar.i.g());
        }
        int i3 = 1;
        boolean z = i == 1;
        boolean z2 = this.B;
        j74 j74Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            dog.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ojf.a + "] [" + qu6.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((ns9) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (j74Var2 == null) {
                        j74Var2 = j74.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((l7a) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (j74Var2 == null) {
                        j74Var2 = j74.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                el7Var = this.n;
            } catch (bl7 e3) {
                if (j74Var2 == null) {
                    j74Var2 = new j74("Muxer error", e3, 7001, 0);
                }
            } catch (RuntimeException e4) {
                if (j74Var2 == null) {
                    j74 d = j74.d(e4);
                    this.y = e4;
                    j74Var2 = d;
                }
            }
            if (i != 0) {
                if (i != 1) {
                    i3 = 2;
                    if (i != 2) {
                        fce.b(dja.j(i, "Unexpected end reason "));
                    }
                }
                el7Var.b(i3);
                reb rebVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                rebVar.f(new t9f(handlerThread, b));
            }
            i3 = 0;
            el7Var.b(i3);
            reb rebVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            rebVar2.f(new t9f(handlerThread2, b));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (j74Var == null) {
            j74Var = j74Var2;
        }
        if (j74Var == null) {
            if (z2) {
                return;
            }
            d7i.q(this.f.a.post(new qwe((Object) this, (Object) vp5Var, (byte) 15)));
            return;
        }
        if (z2) {
            dog.h("TransformerInternal", "Export error after export ended", j74Var);
        } else {
            d7i.q(this.f.a.post(new r2b((Object) this, (Object) vp5Var, (Object) j74Var, (byte) 21)));
        }
    }

    public final void c(j74 j74Var) {
        synchronized (this.s) {
            if (this.B) {
                dog.h("TransformerInternal", "Export error after export ended", j74Var);
            } else {
                e();
                this.i.d(j74Var, 4, 2, 0).b();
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
            ((jv3) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((l7a) this.j.get(i3)).b(this.r);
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
        d7i.p("Internal thread is dead.", this.h.isAlive());
    }
}
