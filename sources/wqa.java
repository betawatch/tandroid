// default package

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wqa implements nz, mz {
    public static final ix4 A;
    public static final ix4 B;
    public final zq9 a;
    public final n16 b;
    public final ct4 c;
    public final lz d;
    public final boc e;
    public final h1c f;
    public final HashMap g;
    public final HashMap h;
    public final z06 i;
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
    public ix4 t;
    public ix4 u;
    public volatile boolean v;
    public volatile long w;
    public volatile long x;
    public volatile boolean y;
    public volatile boolean z;

    static {
        hx4 hx4Var = new hx4();
        hx4Var.s = zt7.n("audio/mp4a-latm");
        hx4Var.O = 44100;
        hx4Var.M = 2;
        A = new ix4(hx4Var);
        hx4 hx4Var2 = new hx4();
        hx4Var2.z = 16;
        hx4Var2.A = 16;
        hx4Var2.s = zt7.n("image/raw");
        hx4Var2.K = tq2.i;
        B = new ix4(hx4Var2);
    }

    public wqa(r14 r14Var, of3 of3Var, lz lzVar, boc bocVar, Looper looper) {
        n16 n16Var = r14Var.b;
        this.b = n16Var;
        zq9 zq9Var = r14Var.a;
        boolean z = false;
        if (!n16Var.contains(-2)) {
            z06 z06Var = new z06(4);
            bw4 listIterator = zq9Var.listIterator(0);
            while (listIterator.hasNext()) {
                q14 q14Var = (q14) listIterator.next();
                if (q14.d(q14Var.a)) {
                    z06Var.c(q14Var);
                } else {
                    p14 a = q14Var.a();
                    a.b = q14Var.b || !n16Var.contains(1);
                    a.c = q14Var.c || !n16Var.contains(2);
                    z06Var.c(new q14(a));
                }
            }
            zq9Var = z06Var.g();
        }
        this.a = zq9Var;
        ct4 ct4Var = new ct4(this, of3Var, z, (byte) 28);
        this.c = ct4Var;
        this.d = lzVar;
        this.e = bocVar;
        this.f = new h1c(new Handler(looper, null));
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new z06(4);
        this.j = new AtomicInteger();
        this.k = new AtomicInteger();
        this.l = true;
        this.n = ct4Var.q((q14) zq9Var.get(0), looper, this, lzVar);
    }

    @Override // mz
    public final void a(xe4 xe4Var) {
        this.e.a(xe4Var);
    }

    @Override // nz
    public final int b(z50 z50Var) {
        int b = this.n.b(z50Var);
        int i = this.a.d;
        if (i == 1 || b == 0) {
            return b;
        }
        int b0 = ayc.b0(this.m, i);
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
    public final f16 e() {
        return this.n.e();
    }

    @Override // mz
    public final void f(long j) {
        alf.c(this.m, "Could not retrieve required duration for EditedMediaItem %s", j != -9223372036854775807L || j());
        this.x = ((q14) this.a.get(this.m)).b(j);
        this.w = j;
        if (this.a.d == 1) {
            this.e.getClass();
        }
    }

    @Override // mz
    public final boolean g(int i, ix4 ix4Var) {
        boolean z;
        boolean z2;
        boolean z3 = kqf.b(ix4Var.t) == 1;
        LinkedHashMap linkedHashMap = re3.a;
        synchronized (re3.class) {
        }
        if (z3) {
            this.t = ix4Var;
        } else {
            this.u = ix4Var;
        }
        if (!this.l) {
            boolean z4 = z3 ? this.p : this.q;
            if (z4) {
                return z4;
            }
            alf.f((i & 1) != 0);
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
        boolean g = this.e.g(i, ix4Var);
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
        zq9 zq9Var = this.a;
        int i2 = zq9Var.d * i;
        int i3 = this.m;
        if (i2 + i3 >= this.s) {
            f16 e = this.n.e();
            this.i.c(new ze4(this.w, this.t, this.u, (String) e.get(1), (String) e.get(2)));
            this.s++;
        }
    }

    public final void i(Bitmap bitmap) {
        vqa vqaVar = (vqa) this.g.get(2);
        vqaVar.getClass();
        if (vqaVar.a.e(bitmap, new jy2(30.0f, 0, this.w).a()) != 1) {
            this.f.g(new aha((Object) this, (Object) bitmap, (byte) 11), 10L);
        } else {
            vqaVar.f();
        }
    }

    public final boolean j() {
        return this.m == this.a.d - 1;
    }

    public final void k(int i, ix4 ix4Var) {
        p88 p88Var = (p88) this.h.get(Integer.valueOf(i));
        if (p88Var == null) {
            return;
        }
        q14 q14Var = (q14) this.a.get(this.m);
        long j = this.w;
        if (q14.d(q14Var.a) && i == 1) {
            ix4Var = null;
        }
        p88Var.c(q14Var, j, ix4Var, j());
    }

    @Override // mz
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final vqa d(ix4 ix4Var) {
        vqa vqaVar;
        int b = kqf.b(ix4Var.t);
        ayc.M(b);
        LinkedHashMap linkedHashMap = re3.a;
        synchronized (re3.class) {
        }
        if (this.l) {
            if (b == 2) {
                this.z = true;
            } else {
                this.y = true;
            }
            uaa d = this.e.d(ix4Var);
            if (d == null) {
                return null;
            }
            vqaVar = new vqa(this, d, b);
            this.g.put(Integer.valueOf(b), vqaVar);
            if (this.j.get() == 1) {
                if (this.b.contains(1) && b == 2) {
                    boc bocVar = this.e;
                    hx4 a = A.a();
                    a.s = zt7.n("audio/raw");
                    a.P = 2;
                    uaa d2 = bocVar.d(new ix4(a));
                    d2.getClass();
                    this.g.put(1, new vqa(this, d2, 1));
                } else if (this.b.contains(2) && b == 1) {
                    uaa d3 = this.e.d(B);
                    d3.getClass();
                    this.g.put(2, new vqa(this, d3, 2));
                }
            }
        } else {
            String str = b == 1 ? "The preceding MediaItem does not contain any audio track. If the sequence starts with an item without audio track (like images), followed by items with audio tracks, then EditedMediaItemSequence.Builder.experimentalSetForceAudioTrack() needs to be set to true." : "The preceding MediaItem does not contain any video track. If the sequence starts with an item without video track (audio only), followed by items with video tracks, then EditedMediaItemSequence.Builder.experimentalSetForceVideoTrack() needs to be set to true.";
            vqaVar = (vqa) this.g.get(Integer.valueOf(b));
            alf.l(vqaVar, str);
        }
        k(b, ix4Var);
        if (this.j.get() == 1 && this.g.size() == 2) {
            if (b == 1) {
                k(2, B);
                this.k.incrementAndGet();
                this.f.f(new fka(this, (byte) 9));
                return vqaVar;
            }
            k(1, null);
        }
        return vqaVar;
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
