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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xc3 implements qt3 {
    public final List a;
    public final i84 b;
    public final fj2 c;
    public final ad3 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final gz2 h;
    public final lff i;
    public final cn8 j;
    public final dl4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public vc3 s;
    public tu4 t;
    public pt3 u;
    public byte[] v;
    public byte[] w;
    public g84 x;
    public xu4 y;
    public h84 z;

    public xc3(UUID uuid, i84 i84Var, fj2 fj2Var, ad3 ad3Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, dl4 dl4Var, Looper looper, lff lffVar, cn8 cn8Var) {
        this.l = uuid;
        this.c = fj2Var;
        this.d = ad3Var;
        this.b = i84Var;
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
        this.k = dl4Var;
        this.h = new gz2();
        this.i = lffVar;
        this.j = cn8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new d1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override // qt3
    public final UUID a() {
        p();
        return this.l;
    }

    @Override // qt3
    public final boolean b() {
        p();
        return this.e;
    }

    @Override // qt3
    public final void c(tt3 tt3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            vnd.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = dkc.a;
            d1Var.removeCallbacksAndMessages(null);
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
                this.b.m(bArr);
                this.v = null;
            }
        }
        if (tt3Var != null) {
            this.h.i(tt3Var);
            if (this.h.h(tt3Var) == 0) {
                tt3Var.e();
            }
        }
        ad3 ad3Var = this.d;
        int i3 = this.q;
        bd3 bd3Var = (bd3) ad3Var.b;
        if (i3 == 1 && bd3Var.F > 0 && bd3Var.w != -9223372036854775807L) {
            bd3Var.E.add(this);
            Handler handler = bd3Var.K;
            handler.getClass();
            handler.postAtTime(new ge2(this, (byte) 29), this, SystemClock.uptimeMillis() + bd3Var.w);
        } else if (i3 == 0) {
            bd3Var.x.remove(this);
            if (bd3Var.H == this) {
                bd3Var.H = null;
            }
            if (bd3Var.I == this) {
                bd3Var.I = null;
            }
            fj2 fj2Var = bd3Var.n;
            HashSet hashSet = (HashSet) fj2Var.b;
            hashSet.remove(this);
            if (((xc3) fj2Var.c) == this) {
                fj2Var.c = null;
                if (!hashSet.isEmpty()) {
                    xc3 xc3Var = (xc3) hashSet.iterator().next();
                    fj2Var.c = xc3Var;
                    h84 e = xc3Var.b.e();
                    xc3Var.z = e;
                    vc3 vc3Var = xc3Var.s;
                    String str2 = dkc.a;
                    e.getClass();
                    vc3Var.getClass();
                    vc3Var.obtainMessage(1, new wc3(ze6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), e)).sendToTarget();
                }
            }
            if (bd3Var.w != -9223372036854775807L) {
                Handler handler2 = bd3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                bd3Var.E.remove(this);
            }
        }
        bd3Var.i();
    }

    @Override // qt3
    public final void d(tt3 tt3Var) {
        p();
        if (this.q < 0) {
            vnd.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (tt3Var != null) {
            gz2 gz2Var = this.h;
            synchronized (gz2Var.a) {
                ArrayList arrayList = new ArrayList(gz2Var.d);
                arrayList.add(tt3Var);
                gz2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) gz2Var.b.get(tt3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(gz2Var.c);
                    hashSet.add(tt3Var);
                    gz2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                gz2Var.b.put(tt3Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            u4f.p(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new vc3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (tt3Var != null && k() && this.h.h(tt3Var) == 1) {
            tt3Var.c(this.p);
        }
        bd3 bd3Var = (bd3) this.d.b;
        if (bd3Var.w != -9223372036854775807L) {
            bd3Var.E.remove(this);
            Handler handler = bd3Var.K;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // qt3
    public final int e() {
        p();
        return this.p;
    }

    @Override // qt3
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.z(str, bArr);
    }

    @Override // qt3
    public final pt3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // qt3
    public final tu4 h() {
        p();
        return this.t;
    }

    public final void i(ov2 ov2Var) {
        Set set;
        gz2 gz2Var = this.h;
        synchronized (gz2Var.a) {
            set = gz2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ov2Var.accept((tt3) it.next());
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
        String str3 = dkc.a;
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
        if (s61.e.equals(this.l)) {
            p();
            byte[] bArr2 = this.v;
            Pair pair = null;
            Map c = bArr2 == null ? null : this.b.c(bArr2);
            if (c != null) {
                long j2 = -9223372036854775807L;
                try {
                    str2 = (String) c.get("LicenseDurationRemaining");
                } catch (NumberFormatException unused) {
                }
                if (str2 != null) {
                    j = Long.parseLong(str2);
                    Long valueOf = Long.valueOf(j);
                    str = (String) c.get("PlaybackDurationRemaining");
                    if (str != null) {
                        j2 = Long.parseLong(str);
                    }
                    pair = new Pair(valueOf, Long.valueOf(j2));
                }
                j = -9223372036854775807L;
                Long valueOf2 = Long.valueOf(j);
                str = (String) c.get("PlaybackDurationRemaining");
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
            vnd.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(2, z, bArr);
            return;
        }
        if (min <= 0) {
            l(2, new f26());
            return;
        }
        this.p = (byte) 4;
        gz2 gz2Var = this.h;
        synchronized (gz2Var.a) {
            set = gz2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((tt3) it.next()).b();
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
            i2 = dkc.A(dkc.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !cse.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof cic) {
                        i2 = 6001;
                    } else if (th instanceof yc3) {
                        i2 = 6003;
                    } else if (th instanceof f26) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            hb8.i();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new pt3(i2, th);
        vnd.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            gz2 gz2Var = this.h;
            synchronized (gz2Var.a) {
                set = gz2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((tt3) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            du3.e("Unexpected Throwable subclass", th);
            return;
        } else if (!cse.c(th) && !cse.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || cse.b(th)) {
            this.c.K(this);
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
            byte[] i = this.b.i();
            this.v = i;
            this.b.u(i, this.j);
            this.t = this.b.g(this.v);
            this.p = (byte) 3;
            gz2 gz2Var = this.h;
            synchronized (gz2Var.a) {
                set = gz2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((tt3) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.K(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (cse.b(e)) {
                l(1, e);
                return false;
            }
            this.c.K(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (cse.b(e)) {
            }
        }
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new xu4((byte) 7);
                List list = this.a;
                if (list != null) {
                    ys5.q(list);
                }
            }
            g84 s = this.b.s(bArr, this.a, i, this.g);
            this.x = s;
            vc3 vc3Var = this.s;
            String str = dkc.a;
            s.getClass();
            vc3Var.getClass();
            vc3Var.obtainMessage(2, new wc3(ze6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), s)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            vnd.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
