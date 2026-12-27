// default package

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zf3 implements zx3 {
    public final List a;
    public final bd4 b;
    public final sa7 c;
    public final g4a d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final u13 h;
    public final yhg i;
    public final ex8 j;
    public final mq4 k;
    public final UUID l;
    public final Looper m;
    public final c1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public xf3 s;
    public p05 t;
    public yx3 u;
    public byte[] v;
    public byte[] w;
    public zc4 x;
    public zo4 y;
    public ad4 z;

    public zf3(UUID uuid, bd4 bd4Var, sa7 sa7Var, g4a g4aVar, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, mq4 mq4Var, Looper looper, yhg yhgVar, ex8 ex8Var) {
        this.l = uuid;
        this.c = sa7Var;
        this.d = g4aVar;
        this.b = bd4Var;
        this.e = z;
        this.f = z2;
        if (bArr != null) {
            this.w = bArr;
            this.a = null;
        } else {
            list.getClass();
            this.a = DesugarCollections.unmodifiableList(list);
        }
        this.g = hashMap;
        this.k = mq4Var;
        this.h = new u13();
        this.i = yhgVar;
        this.j = ex8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new c1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override // zx3
    public final UUID a() {
        p();
        return this.l;
    }

    @Override // zx3
    public final boolean b() {
        p();
        return this.e;
    }

    @Override // zx3
    public final void c(cy3 cy3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            rmf.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            c1 c1Var = this.n;
            String str = ghe.a;
            c1Var.removeCallbacksAndMessages(null);
            this.s.b();
            this.s = null;
            this.r.quit();
            this.r = null;
            this.t = null;
            this.u = null;
            this.x = null;
            synchronized (this.o) {
                this.y = null;
            }
            this.z = null;
            byte[] bArr = this.v;
            if (bArr != null) {
                this.b.p(bArr);
                this.v = null;
            }
        }
        if (cy3Var != null) {
            this.h.g(cy3Var);
            if (this.h.c(cy3Var) == 0) {
                cy3Var.e();
            }
        }
        g4a g4aVar = this.d;
        int i3 = this.q;
        dg3 dg3Var = (dg3) g4aVar.b;
        if (i3 == 1 && dg3Var.I > 0 && dg3Var.w != -9223372036854775807L) {
            dg3Var.H.add(this);
            Handler handler = dg3Var.N;
            handler.getClass();
            handler.postAtTime(new bg3(this, (byte) 1), this, SystemClock.uptimeMillis() + dg3Var.w);
        } else if (i3 == 0) {
            dg3Var.x.remove(this);
            if (dg3Var.K == this) {
                dg3Var.K = null;
            }
            if (dg3Var.L == this) {
                dg3Var.L = null;
            }
            sa7 sa7Var = dg3Var.n;
            HashSet hashSet = (HashSet) sa7Var.b;
            hashSet.remove(this);
            if (((zf3) sa7Var.c) == this) {
                sa7Var.c = null;
                if (!hashSet.isEmpty()) {
                    zf3 zf3Var = (zf3) hashSet.iterator().next();
                    sa7Var.c = zf3Var;
                    ad4 c = zf3Var.b.c();
                    zf3Var.z = c;
                    xf3 xf3Var = zf3Var.s;
                    String str2 = ghe.a;
                    c.getClass();
                    xf3Var.getClass();
                    xf3Var.obtainMessage(1, new yf3(kn6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), c)).sendToTarget();
                }
            }
            if (dg3Var.w != -9223372036854775807L) {
                Handler handler2 = dg3Var.N;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                dg3Var.H.remove(this);
            }
        }
        dg3Var.i();
    }

    @Override // zx3
    public final void d(cy3 cy3Var) {
        p();
        if (this.q < 0) {
            rmf.d("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (cy3Var != null) {
            u13 u13Var = this.h;
            synchronized (u13Var.a) {
                ArrayList arrayList = new ArrayList(u13Var.d);
                arrayList.add(cy3Var);
                u13Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) u13Var.b.get(cy3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(u13Var.c);
                    hashSet.add(cy3Var);
                    u13Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                u13Var.b.put(cy3Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            i4h.q(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new xf3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (cy3Var != null && k() && this.h.c(cy3Var) == 1) {
            cy3Var.c(this.p);
        }
        dg3 dg3Var = (dg3) this.d.b;
        if (dg3Var.w != -9223372036854775807L) {
            dg3Var.H.remove(this);
            Handler handler = dg3Var.N;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // zx3
    public final int e() {
        p();
        return this.p;
    }

    @Override // zx3
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.D(str, bArr);
    }

    @Override // zx3
    public final yx3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // zx3
    public final p05 h() {
        p();
        return this.t;
    }

    public final void i(fy2 fy2Var) {
        Set set;
        u13 u13Var = this.h;
        synchronized (u13Var.a) {
            set = u13Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            fy2Var.accept((cy3) it.next());
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:40|41|42|(6:44|45|46|47|(1:49)|51)|54|45|46|47|(0)|51) */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0070 A[Catch: NumberFormatException -> 0x0074, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x0074, blocks: (B:47:0x0068, B:49:0x0070), top: B:46:0x0068 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(boolean z) {
        long min;
        long j;
        String str;
        String str2;
        Set set;
        if (this.f) {
            return;
        }
        byte[] bArr = this.v;
        String str3 = ghe.a;
        boolean z2 = true;
        if (this.w == null) {
            o(1, z, bArr);
            return;
        }
        if (this.p != 4) {
            try {
                this.b.k(this.v, this.w);
            } catch (Exception | NoSuchMethodError e) {
                l(1, e);
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        if (l81.e.equals(this.l)) {
            p();
            byte[] bArr2 = this.v;
            Pair pair = null;
            Map a = bArr2 == null ? null : this.b.a(bArr2);
            if (a != null) {
                long j2 = -9223372036854775807L;
                try {
                    str2 = (String) a.get("LicenseDurationRemaining");
                } catch (NumberFormatException unused) {
                }
                if (str2 != null) {
                    j = Long.parseLong(str2);
                    Long valueOf = Long.valueOf(j);
                    str = (String) a.get("PlaybackDurationRemaining");
                    if (str != null) {
                        j2 = Long.parseLong(str);
                    }
                    pair = new Pair(valueOf, Long.valueOf(j2));
                }
                j = -9223372036854775807L;
                Long valueOf2 = Long.valueOf(j);
                str = (String) a.get("PlaybackDurationRemaining");
                if (str != null) {
                }
                pair = new Pair(valueOf2, Long.valueOf(j2));
            }
            pair.getClass();
            min = Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
        } else {
            min = Long.MAX_VALUE;
        }
        if (min <= 60) {
            rmf.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(2, z, bArr);
            return;
        }
        if (min <= 0) {
            l(2, new na6());
            return;
        }
        this.p = (byte) 4;
        u13 u13Var = this.h;
        synchronized (u13Var.a) {
            set = u13Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((cy3) it.next()).b();
        }
    }

    public final boolean k() {
        byte b = this.p;
        return b == 3 || b == 4;
    }

    public final void l(int i, Throwable th) {
        int i2;
        Set set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = ghe.C(ghe.D(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !org.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof vee) {
                        i2 = 6001;
                    } else if (th instanceof ag3) {
                        i2 = 6003;
                    } else if (th instanceof na6) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            lf8.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new yx3(i2, th);
        rmf.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            u13 u13Var = this.h;
            synchronized (u13Var.a) {
                set = u13Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((cy3) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            bv3.e("Unexpected Throwable subclass", th);
            return;
        } else if (!org.c(th) && !org.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || org.b(th)) {
            this.c.E(this);
        } else {
            l(z ? 1 : 2, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n() {
        Set set;
        if (k()) {
            return true;
        }
        try {
            byte[] g = this.b.g();
            this.v = g;
            this.b.C(g, this.j);
            this.t = this.b.f(this.v);
            this.p = (byte) 3;
            u13 u13Var = this.h;
            synchronized (u13Var.a) {
                set = u13Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((cy3) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.E(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (org.b(e)) {
                l(1, e);
                return false;
            }
            this.c.E(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (org.b(e)) {
            }
        }
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new zo4((byte) 12);
                List list = this.a;
                if (list != null) {
                    t06.q(list);
                }
            }
            zc4 y = this.b.y(bArr, this.a, i, this.g);
            this.x = y;
            xf3 xf3Var = this.s;
            String str = ghe.a;
            y.getClass();
            xf3Var.getClass();
            xf3Var.obtainMessage(2, new yf3(kn6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), y)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            rmf.h("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
