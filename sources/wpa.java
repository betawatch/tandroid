// default package

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wpa implements nz, mz {
    public static final gx4 A;
    public static final gx4 B;
    public final zp9 a;
    public final j16 b;
    public final at4 c;
    public final lz d;
    public final tmc e;
    public final a0c f;
    public final HashMap g;
    public final HashMap h;
    public final v06 i;
    public final AtomicInteger j;
    public final AtomicInteger k;
    public boolean l;
    public int m;
    public nz n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public gx4 t;
    public gx4 u;
    public volatile boolean v;
    public volatile long w;
    public volatile long x;
    public volatile boolean y;
    public volatile boolean z;

    static {
        fx4 fx4Var = new fx4();
        fx4Var.s = lt7.n("audio/mp4a-latm");
        fx4Var.O = 44100;
        fx4Var.M = 2;
        A = new gx4(fx4Var);
        fx4 fx4Var2 = new fx4();
        fx4Var2.z = 16;
        fx4Var2.A = 16;
        fx4Var2.s = lt7.n("image/raw");
        fx4Var2.K = rq2.i;
        B = new gx4(fx4Var2);
    }

    public wpa(p14 p14Var, mf3 mf3Var, lz lzVar, tmc tmcVar, Looper looper) {
        j16 j16Var = p14Var.b;
        this.b = j16Var;
        zp9 zp9Var = p14Var.a;
        boolean z = false;
        if (!j16Var.contains(-2)) {
            v06 v06Var = new v06(4);
            zv4 listIterator = zp9Var.listIterator(0);
            while (listIterator.hasNext()) {
                o14 o14Var = (o14) listIterator.next();
                if (o14.d(o14Var.a)) {
                    v06Var.c(o14Var);
                } else {
                    n14 a = o14Var.a();
                    a.b = o14Var.b || !j16Var.contains(1);
                    a.c = o14Var.c || !j16Var.contains(2);
                    v06Var.c(new o14(a));
                }
            }
            zp9Var = v06Var.g();
        }
        this.a = zp9Var;
        at4 at4Var = new at4(this, mf3Var, z, (byte) 28);
        this.c = at4Var;
        this.d = lzVar;
        this.e = tmcVar;
        this.f = new a0c(new Handler(looper, null));
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new v06(4);
        this.j = new AtomicInteger();
        this.k = new AtomicInteger();
        this.l = true;
        this.n = at4Var.q((o14) zp9Var.get(0), looper, this, lzVar);
    }

    @Override // mz
    public final void a(ve4 ve4Var) {
        this.e.a(ve4Var);
    }

    @Override // nz
    public final int b(z50 z50Var) {
        int b = this.n.b(z50Var);
        int i = this.a.d;
        if (i == 1 || b == 0) {
            return b;
        }
        int b0 = swc.b0(this.m, i);
        if (b == 2) {
            b0 += z50Var.a / i;
        }
        z50Var.a = b0;
        return 2;
    }

    @Override // mz
    public final void c(int i) {
        this.j.set(i);
        this.k.set(i);
    }

    @Override // nz
    public final b16 e() {
        return this.n.e();
    }

    @Override // mz
    public final void f(long j) {
        tjf.c(this.m, "Could not retrieve required duration for EditedMediaItem %s", j != -9223372036854775807L || j());
        this.x = ((o14) this.a.get(this.m)).b(j);
        this.w = j;
        if (this.a.d == 1) {
            this.e.getClass();
        }
    }

    @Override // mz
    public final boolean g(int i, gx4 gx4Var) {
        boolean z;
        boolean z2;
        boolean z3 = cpf.b(gx4Var.t) == 1;
        LinkedHashMap linkedHashMap = pe3.a;
        synchronized (pe3.class) {
        }
        if (z3) {
            this.t = gx4Var;
        } else {
            this.u = gx4Var;
        }
        if (!this.l) {
            boolean z4 = z3 ? this.p : this.q;
            if (z4) {
                return z4;
            }
            tjf.f((i & 1) != 0);
            return z4;
        }
        if (this.j.get() == 1) {
            boolean z5 = this.b.contains(1) && !z3;
            if (this.b.contains(2) && z3) {
                z2 = true;
                z = z5;
            } else {
                z2 = false;
                z = z5;
            }
        } else {
            z = false;
            z2 = false;
        }
        if (!this.o) {
            this.e.c(this.j.get() + ((z || z2) ? 1 : 0));
            this.o = true;
        }
        boolean g = this.e.g(i, gx4Var);
        if (z3) {
            this.p = g;
        } else {
            this.q = g;
        }
        if (z) {
            this.e.g(2, A);
            this.p = true;
        }
        if (z2) {
            this.e.g(2, B);
            this.q = true;
        }
        return g;
    }

    public final void h() {
        int i = this.r;
        zp9 zp9Var = this.a;
        int i2 = zp9Var.d * i;
        int i3 = this.m;
        if (i2 + i3 >= this.s) {
            b16 e = this.n.e();
            this.i.c(new xe4(this.w, this.t, this.u, (String) e.get(1), (String) e.get(2)));
            this.s++;
        }
    }

    public final void i(Bitmap bitmap) {
        vpa vpaVar = (vpa) this.g.get(2);
        vpaVar.getClass();
        if (vpaVar.a.e(bitmap, new hy2(30.0f, 0, this.w).a()) != 1) {
            this.f.g(new yka((Object) this, (Object) bitmap, (byte) 7), 10L);
        } else {
            vpaVar.f();
        }
    }

    public final boolean j() {
        return this.m == this.a.d - 1;
    }

    public final void k(int i, gx4 gx4Var) {
        s78 s78Var = (s78) this.h.get(Integer.valueOf(i));
        if (s78Var == null) {
            return;
        }
        o14 o14Var = (o14) this.a.get(this.m);
        long j = this.w;
        if (o14.d(o14Var.a) && i == 1) {
            gx4Var = null;
        }
        s78Var.c(o14Var, j, gx4Var, j());
    }

    @Override // mz
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final vpa d(gx4 gx4Var) {
        vpa vpaVar;
        int b = cpf.b(gx4Var.t);
        swc.M(b);
        LinkedHashMap linkedHashMap = pe3.a;
        synchronized (pe3.class) {
        }
        if (this.l) {
            if (b == 2) {
                this.z = true;
            } else {
                this.y = true;
            }
            u9a d = this.e.d(gx4Var);
            if (d == null) {
                return null;
            }
            vpaVar = new vpa(this, d, b);
            this.g.put(Integer.valueOf(b), vpaVar);
            if (this.j.get() == 1) {
                if (this.b.contains(1) && b == 2) {
                    tmc tmcVar = this.e;
                    fx4 a = A.a();
                    a.s = lt7.n("audio/raw");
                    a.P = 2;
                    u9a d2 = tmcVar.d(new gx4(a));
                    d2.getClass();
                    this.g.put(1, new vpa(this, d2, 1));
                } else if (this.b.contains(2) && b == 1) {
                    u9a d3 = this.e.d(B);
                    d3.getClass();
                    this.g.put(2, new vpa(this, d3, 2));
                }
            }
        } else {
            String str = b == 1 ? "The preceding MediaItem does not contain any audio track. If the sequence starts with an item without audio track (like images), followed by items with audio tracks, then EditedMediaItemSequence.Builder.experimentalSetForceAudioTrack() needs to be set to true." : "The preceding MediaItem does not contain any video track. If the sequence starts with an item without video track (audio only), followed by items with video tracks, then EditedMediaItemSequence.Builder.experimentalSetForceVideoTrack() needs to be set to true.";
            vpaVar = (vpa) this.g.get(Integer.valueOf(b));
            tjf.l(vpaVar, str);
        }
        k(b, gx4Var);
        if (this.j.get() == 1 && this.g.size() == 2) {
            if (b == 1) {
                k(2, B);
                this.k.incrementAndGet();
                this.f.f(new kia(this, (byte) 11));
                return vpaVar;
            }
            k(1, null);
        }
        return vpaVar;
    }

    @Override // nz
    public final void release() {
        this.n.release();
        this.v = true;
    }

    @Override // nz
    public final void start() {
        this.n.start();
        if (this.a.d <= 1) {
            return;
        }
        this.e.getClass();
    }
}
