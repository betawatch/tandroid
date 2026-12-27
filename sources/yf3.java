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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yf3 implements yx3 {
    public final List a;
    public final ad4 b;
    public final ea7 c;
    public final h3a d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final t13 h;
    public final jgg i;
    public final ew8 j;
    public final lq4 k;
    public final UUID l;
    public final Looper m;
    public final c1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public wf3 s;
    public o05 t;
    public xx3 u;
    public byte[] v;
    public byte[] w;
    public yc4 x;
    public yo4 y;
    public zc4 z;

    public yf3(UUID uuid, ad4 ad4Var, ea7 ea7Var, h3a h3aVar, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, lq4 lq4Var, Looper looper, jgg jggVar, ew8 ew8Var) {
        this.l = uuid;
        this.c = ea7Var;
        this.d = h3aVar;
        this.b = ad4Var;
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
        this.k = lq4Var;
        this.h = new t13();
        this.i = jggVar;
        this.j = ew8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new c1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override // yx3
    public final UUID a() {
        p();
        return this.l;
    }

    @Override // yx3
    public final boolean b() {
        p();
        return this.e;
    }

    @Override // yx3
    public final void c(by3 by3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            flf.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            c1 c1Var = this.n;
            String str = ufe.a;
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
        if (by3Var != null) {
            this.h.g(by3Var);
            if (this.h.c(by3Var) == 0) {
                by3Var.e();
            }
        }
        h3a h3aVar = this.d;
        int i3 = this.q;
        cg3 cg3Var = (cg3) h3aVar.b;
        if (i3 == 1 && cg3Var.I > 0 && cg3Var.w != -9223372036854775807L) {
            cg3Var.H.add(this);
            Handler handler = cg3Var.N;
            handler.getClass();
            handler.postAtTime(new ag3(this, (byte) 1), this, SystemClock.uptimeMillis() + cg3Var.w);
        } else if (i3 == 0) {
            cg3Var.x.remove(this);
            if (cg3Var.K == this) {
                cg3Var.K = null;
            }
            if (cg3Var.L == this) {
                cg3Var.L = null;
            }
            ea7 ea7Var = cg3Var.n;
            HashSet hashSet = (HashSet) ea7Var.b;
            hashSet.remove(this);
            if (((yf3) ea7Var.c) == this) {
                ea7Var.c = null;
                if (!hashSet.isEmpty()) {
                    yf3 yf3Var = (yf3) hashSet.iterator().next();
                    ea7Var.c = yf3Var;
                    zc4 c = yf3Var.b.c();
                    yf3Var.z = c;
                    wf3 wf3Var = yf3Var.s;
                    String str2 = ufe.a;
                    c.getClass();
                    wf3Var.getClass();
                    wf3Var.obtainMessage(1, new xf3(in6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), c)).sendToTarget();
                }
            }
            if (cg3Var.w != -9223372036854775807L) {
                Handler handler2 = cg3Var.N;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                cg3Var.H.remove(this);
            }
        }
        cg3Var.i();
    }

    @Override // yx3
    public final void d(by3 by3Var) {
        p();
        if (this.q < 0) {
            flf.d("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (by3Var != null) {
            t13 t13Var = this.h;
            synchronized (t13Var.a) {
                ArrayList arrayList = new ArrayList(t13Var.d);
                arrayList.add(by3Var);
                t13Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) t13Var.b.get(by3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(t13Var.c);
                    hashSet.add(by3Var);
                    t13Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                t13Var.b.put(by3Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            v2h.q(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new wf3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (by3Var != null && k() && this.h.c(by3Var) == 1) {
            by3Var.c(this.p);
        }
        cg3 cg3Var = (cg3) this.d.b;
        if (cg3Var.w != -9223372036854775807L) {
            cg3Var.H.remove(this);
            Handler handler = cg3Var.N;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // yx3
    public final int e() {
        p();
        return this.p;
    }

    @Override // yx3
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.D(str, bArr);
    }

    @Override // yx3
    public final xx3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // yx3
    public final o05 h() {
        p();
        return this.t;
    }

    public final void i(ey2 ey2Var) {
        Set set;
        t13 t13Var = this.h;
        synchronized (t13Var.a) {
            set = t13Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ey2Var.accept((by3) it.next());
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
        String str3 = ufe.a;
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
        if (k81.e.equals(this.l)) {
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
            flf.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(2, z, bArr);
            return;
        }
        if (min <= 0) {
            l(2, new la6());
            return;
        }
        this.p = (byte) 4;
        t13 t13Var = this.h;
        synchronized (t13Var.a) {
            set = t13Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((by3) it.next()).b();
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
            i2 = ufe.C(ufe.D(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !dqg.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof jde) {
                        i2 = 6001;
                    } else if (th instanceof zf3) {
                        i2 = 6003;
                    } else if (th instanceof la6) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            le8.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new xx3(i2, th);
        flf.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            t13 t13Var = this.h;
            synchronized (t13Var.a) {
                set = t13Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((by3) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            av3.e("Unexpected Throwable subclass", th);
            return;
        } else if (!dqg.c(th) && !dqg.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || dqg.b(th)) {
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
            t13 t13Var = this.h;
            synchronized (t13Var.a) {
                set = t13Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((by3) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.E(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (dqg.b(e)) {
                l(1, e);
                return false;
            }
            this.c.E(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (dqg.b(e)) {
            }
        }
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new yo4((byte) 12);
                List list = this.a;
                if (list != null) {
                    r06.q(list);
                }
            }
            yc4 y = this.b.y(bArr, this.a, i, this.g);
            this.x = y;
            wf3 wf3Var = this.s;
            String str = ufe.a;
            y.getClass();
            wf3Var.getClass();
            wf3Var.obtainMessage(2, new xf3(in6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), y)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            flf.h("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
