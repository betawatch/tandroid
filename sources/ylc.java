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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ylc {
    public int A;
    public boolean B;
    public final Context a;
    public final av2 b;
    public final boolean c;
    public final p97 d;
    public final y2a e;
    public final fzb f;
    public final long g;
    public final HandlerThread h;
    public final fzb i;
    public final ArrayList j;
    public final Object k;
    public final zpa l;
    public final ArrayList m;
    public final qw7 n;
    public final kv2 o;
    public final Object p;
    public final Object q;
    public final z40 r;
    public final Object s;
    public final hp9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public ylc(Context context, av2 av2Var, qlc qlcVar, pvf pvfVar, ui3 ui3Var, pf3 pf3Var, hp9 hp9Var, qw7 qw7Var, y2a y2aVar, pp2 pp2Var, fzb fzbVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = av2Var;
        this.d = new p97((Object) pf3Var, (byte) 16);
        this.t = hp9Var;
        this.e = y2aVar;
        this.f = fzbVar;
        this.g = j;
        this.n = qw7Var;
        this.u = z;
        StringBuilder p = wz8.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(ovc.a);
        p.append("]");
        v0e.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        zpa zpaVar = new zpa(av2Var);
        uz5 uz5Var = av2Var.b;
        this.l = zpaVar;
        LogSessionId logSessionId2 = logSessionId;
        ke3 ke3Var = new ke3(context, new f63(new o97(context, (byte) 19)), logSessionId2);
        int i = 0;
        while (i < uz5Var.size()) {
            xlc xlcVar = new xlc(this, i, av2Var, qlcVar, pvfVar, ui3Var, pp2Var, logSessionId2);
            k04 k04Var = (k04) uz5Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = qlcVar.d;
            boolean z2 = av2Var.f;
            ly lyVar = new ly();
            lyVar.a = i2;
            lyVar.b = z2;
            ke3 ke3Var2 = ke3Var;
            arrayList.add(new fpa(k04Var, ke3Var2, lyVar, xlcVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            ke3Var = ke3Var2;
        }
        this.c = this.x != uz5Var.size();
        this.p = new Object();
        this.o = new kv2();
        this.q = new Object();
        this.r = new z40();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new fzb(new Handler(looper, new fu3(this, (byte) 3)));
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
                j9a j9aVar = (j9a) this.m.get(i4);
                if (!j9aVar.d) {
                    ew4 l = j9aVar.l();
                    if (l != null) {
                        if (j9aVar.c != null) {
                            dw4 a = l.a();
                            a.l = j9aVar.c;
                            l = new ew4(a);
                        }
                        if (!j9aVar.a.d(l.t)) {
                            String c = mz6.c(l);
                            if (j9aVar.a.d(c)) {
                                dw4 a2 = l.a();
                                a2.s = ns7.n(c);
                                l = new ew4(a2);
                            }
                        }
                        try {
                            j9aVar.a.a(l);
                            j9aVar.d = true;
                        } catch (nw7 e) {
                            throw new td4("Muxer error", e, 7001, i3);
                        } catch (ow7 e2) {
                            throw new td4("Muxer error", e2, 7003, i3);
                        }
                    }
                    i = i4;
                    if (j9aVar.m() && j9aVar.n()) {
                        i4 = i;
                        i3 = 0;
                    }
                }
                if (j9aVar.m()) {
                    qw7 qw7Var = j9aVar.a;
                    int i5 = j9aVar.b;
                    if (qw7Var.f && qw7Var.d.indexOfKey(i5) >= 0) {
                        pw7 pw7Var = (pw7) qw7Var.d.get(i5);
                        qw7Var.j = Math.max(0L, Math.min(qw7Var.j, pw7Var.c));
                        qw7Var.k = Math.max(qw7Var.k, pw7Var.f);
                        y2a y2aVar = qw7Var.c;
                        ew4 ew4Var = pw7Var.a;
                        long j = pw7Var.f;
                        if (j > 0) {
                            long j2 = pw7Var.d;
                            if (j2 > 0) {
                                i = i4;
                                long j3 = pw7Var.c;
                                if (j != j3) {
                                    i2 = (int) ovc.g0(j2, 8000000L, j - j3, RoundingMode.DOWN);
                                    int i6 = pw7Var.e;
                                    ud4 ud4Var = ((sf3) y2aVar.b).o;
                                    String str = ew4Var.t;
                                    if (i5 == 1) {
                                        ud4Var.h = str;
                                        int i7 = ew4Var.N;
                                        nif.f(i7 > 0 || i7 == -1);
                                        ud4Var.e = i7;
                                        int i8 = ew4Var.P;
                                        nif.f(i8 > 0 || i8 == -2147483647);
                                        ud4Var.f = i8;
                                        nif.f(i2 > 0 || i2 == -2147483647);
                                        ud4Var.d = i2;
                                    } else if (i5 == 2) {
                                        ud4Var.o = str;
                                        int i9 = ew4Var.A;
                                        nif.f(i9 > 0 || i9 == -1);
                                        ud4Var.l = i9;
                                        int i10 = ew4Var.B;
                                        nif.f(i10 > 0 || i10 == -1);
                                        ud4Var.k = i10;
                                        ud4Var.j = ew4Var.L;
                                        nif.f(i2 > 0 || i2 == -2147483647);
                                        ud4Var.i = i2;
                                        nif.f(i6 >= 0);
                                        ud4Var.m = i6;
                                    }
                                    ovc.M(i5);
                                    LinkedHashMap linkedHashMap = nd3.a;
                                    synchronized (nd3.class) {
                                    }
                                    if (qw7Var.m != 1) {
                                        qw7Var.d.delete(i5);
                                        if (qw7Var.d.size() == 0) {
                                            qw7Var.g = true;
                                            nd3.c();
                                        }
                                    } else if (i5 == 2) {
                                        qw7Var.n = true;
                                    } else if (i5 == 1) {
                                        qw7Var.o = true;
                                    }
                                    long n0 = ovc.n0(qw7Var.k - qw7Var.j);
                                    if (qw7Var.m == 1 && qw7Var.n && (qw7Var.o || qw7Var.s == 1)) {
                                        qw7Var.c.Y(n0);
                                    } else if (qw7Var.g) {
                                        qw7Var.c.Y(n0);
                                    }
                                }
                                i2 = -2147483647;
                                int i62 = pw7Var.e;
                                ud4 ud4Var2 = ((sf3) y2aVar.b).o;
                                String str2 = ew4Var.t;
                                if (i5 == 1) {
                                }
                                ovc.M(i5);
                                LinkedHashMap linkedHashMap2 = nd3.a;
                                synchronized (nd3.class) {
                                }
                            }
                        }
                        i = i4;
                        i2 = -2147483647;
                        int i622 = pw7Var.e;
                        ud4 ud4Var22 = ((sf3) y2aVar.b).o;
                        String str22 = ew4Var.t;
                        if (i5 == 1) {
                        }
                        ovc.M(i5);
                        LinkedHashMap linkedHashMap22 = nd3.a;
                        synchronized (nd3.class) {
                        }
                    }
                    i = i4;
                } else {
                    i = i4;
                    xd3 k = j9aVar.k();
                    if (k != null) {
                        try {
                            qw7 qw7Var2 = j9aVar.a;
                            int i11 = j9aVar.b;
                            ByteBuffer byteBuffer = k.c;
                            byteBuffer.getClass();
                            if (qw7Var2.e(i11, byteBuffer, k.isKeyFrame(), k.e)) {
                                j9aVar.p();
                                i4 = i;
                                i3 = 0;
                            }
                        } catch (nw7 e3) {
                            throw new td4("Muxer error", e3, 7001, 0);
                        }
                    }
                }
                if (j9aVar.m()) {
                }
            }
            i4 = i + 1;
            i3 = 0;
        }
        d();
        qw7 qw7Var3 = this.n;
        if (qw7Var3.g) {
            return;
        }
        if (qw7Var3.m == 1 && qw7Var3.n && (qw7Var3.o || qw7Var3.s == 1)) {
            return;
        }
        this.i.k(3, 10);
    }

    public final void b(int i, td4 td4Var) {
        qw7 qw7Var;
        sz5 sz5Var = new sz5(4);
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            fpa fpaVar = (fpa) this.j.get(i2);
            fpaVar.h();
            sz5Var.d(fpaVar.i.g());
        }
        int i3 = 1;
        boolean z = i == 1;
        boolean z2 = this.B;
        td4 td4Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            v0e.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ovc.a + "] [" + h57.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((j9a) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (td4Var2 == null) {
                        td4Var2 = td4.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((fpa) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (td4Var2 == null) {
                        td4Var2 = td4.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                qw7Var = this.n;
            } catch (RuntimeException e3) {
                if (td4Var2 == null) {
                    td4 d = td4.d(e3);
                    this.y = e3;
                    td4Var2 = d;
                }
            } catch (nw7 e4) {
                if (td4Var2 == null) {
                    td4Var2 = new td4("Muxer error", e4, 7001, 0);
                }
            }
            if (i != 0) {
                if (i != 1) {
                    i3 = 2;
                    if (i != 2) {
                        wzb.b(le9.l(i, "Unexpected end reason "));
                    }
                }
                qw7Var.b(i3);
                fzb fzbVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                fzbVar.f(new stb(handlerThread, (byte) 26));
            }
            i3 = 0;
            qw7Var.b(i3);
            fzb fzbVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            fzbVar2.f(new stb(handlerThread2, (byte) 26));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (td4Var == null) {
            td4Var = td4Var2;
        }
        if (td4Var == null) {
            if (z2) {
                return;
            }
            nif.q(this.f.a.post(new nic((Object) this, (Object) sz5Var, (byte) 5)));
            return;
        }
        if (z2) {
            v0e.h("TransformerInternal", "Export error after export ended", td4Var);
        } else {
            nif.q(this.f.a.post(new hsb(this, sz5Var, td4Var, (byte) 13)));
        }
    }

    public final void c(td4 td4Var) {
        synchronized (this.s) {
            if (this.B) {
                v0e.h("TransformerInternal", "Export error after export ended", td4Var);
            } else {
                e();
                this.i.d(td4Var, 4, 2, 0).b();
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
            ((k04) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((fpa) this.j.get(i3)).b(this.r);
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
        nif.p("Internal thread is dead.", this.h.isAlive());
    }
}
