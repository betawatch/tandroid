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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zb3 implements rs3 {
    public final List a;
    public final k74 b;
    public final ni2 c;
    public final tr9 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final iy2 h;
    public final qcf i;
    public final wk8 j;
    public final wj4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public xb3 s;
    public nt4 t;
    public qs3 u;
    public byte[] v;
    public byte[] w;
    public i74 x;
    public mi4 y;
    public j74 z;

    public zb3(UUID uuid, k74 k74Var, ni2 ni2Var, tr9 tr9Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, wj4 wj4Var, Looper looper, qcf qcfVar, wk8 wk8Var) {
        this.l = uuid;
        this.c = ni2Var;
        this.d = tr9Var;
        this.b = k74Var;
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
        this.k = wj4Var;
        this.h = new iy2();
        this.i = qcfVar;
        this.j = wk8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new d1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override // rs3
    public final UUID a() {
        p();
        return this.l;
    }

    @Override // rs3
    public final boolean b() {
        p();
        return this.e;
    }

    @Override // rs3
    public final void c(us3 us3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            ald.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = jhc.a;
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
                this.b.l(bArr);
                this.v = null;
            }
        }
        if (us3Var != null) {
            this.h.i(us3Var);
            if (this.h.h(us3Var) == 0) {
                us3Var.e();
            }
        }
        tr9 tr9Var = this.d;
        int i3 = this.q;
        cc3 cc3Var = (cc3) tr9Var.b;
        if (i3 == 1 && cc3Var.F > 0 && cc3Var.w != -9223372036854775807L) {
            cc3Var.E.add(this);
            Handler handler = cc3Var.K;
            handler.getClass();
            handler.postAtTime(new od2(this, (byte) 29), this, SystemClock.uptimeMillis() + cc3Var.w);
        } else if (i3 == 0) {
            cc3Var.x.remove(this);
            if (cc3Var.H == this) {
                cc3Var.H = null;
            }
            if (cc3Var.I == this) {
                cc3Var.I = null;
            }
            ni2 ni2Var = cc3Var.n;
            HashSet hashSet = (HashSet) ni2Var.b;
            hashSet.remove(this);
            if (((zb3) ni2Var.c) == this) {
                ni2Var.c = null;
                if (!hashSet.isEmpty()) {
                    zb3 zb3Var = (zb3) hashSet.iterator().next();
                    ni2Var.c = zb3Var;
                    j74 d = zb3Var.b.d();
                    zb3Var.z = d;
                    xb3 xb3Var = zb3Var.s;
                    String str2 = jhc.a;
                    d.getClass();
                    xb3Var.getClass();
                    xb3Var.obtainMessage(1, new yb3(pd6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d)).sendToTarget();
                }
            }
            if (cc3Var.w != -9223372036854775807L) {
                Handler handler2 = cc3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                cc3Var.E.remove(this);
            }
        }
        cc3Var.i();
    }

    @Override // rs3
    public final void d(us3 us3Var) {
        p();
        if (this.q < 0) {
            ald.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (us3Var != null) {
            iy2 iy2Var = this.h;
            synchronized (iy2Var.a) {
                ArrayList arrayList = new ArrayList(iy2Var.d);
                arrayList.add(us3Var);
                iy2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) iy2Var.b.get(us3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(iy2Var.c);
                    hashSet.add(us3Var);
                    iy2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                iy2Var.b.put(us3Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            x1f.p(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new xb3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (us3Var != null && k() && this.h.h(us3Var) == 1) {
            us3Var.c(this.p);
        }
        cc3 cc3Var = (cc3) this.d.b;
        if (cc3Var.w != -9223372036854775807L) {
            cc3Var.E.remove(this);
            Handler handler = cc3Var.K;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // rs3
    public final int e() {
        p();
        return this.p;
    }

    @Override // rs3
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.z(str, bArr);
    }

    @Override // rs3
    public final qs3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // rs3
    public final nt4 h() {
        p();
        return this.t;
    }

    public final void i(ru2 ru2Var) {
        Set set;
        iy2 iy2Var = this.h;
        synchronized (iy2Var.a) {
            set = iy2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ru2Var.accept((us3) it.next());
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
        String str3 = jhc.a;
        boolean z2 = true;
        if (this.w == null) {
            o(1, z, bArr);
            return;
        }
        if (this.p != 4) {
            try {
                this.b.j(this.v, this.w);
            } catch (Exception | NoSuchMethodError e) {
                l(1, e);
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        if (a61.e.equals(this.l)) {
            p();
            byte[] bArr2 = this.v;
            Pair pair = null;
            Map b = bArr2 == null ? null : this.b.b(bArr2);
            if (b != null) {
                long j2 = -9223372036854775807L;
                try {
                    str2 = (String) b.get("LicenseDurationRemaining");
                } catch (NumberFormatException unused) {
                }
                if (str2 != null) {
                    j = Long.parseLong(str2);
                    Long valueOf = Long.valueOf(j);
                    str = (String) b.get("PlaybackDurationRemaining");
                    if (str != null) {
                        j2 = Long.parseLong(str);
                    }
                    pair = new Pair(valueOf, Long.valueOf(j2));
                }
                j = -9223372036854775807L;
                Long valueOf2 = Long.valueOf(j);
                str = (String) b.get("PlaybackDurationRemaining");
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
            ald.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(2, z, bArr);
            return;
        }
        if (min <= 0) {
            l(2, new w06());
            return;
        }
        this.p = (byte) 4;
        iy2 iy2Var = this.h;
        synchronized (iy2Var.a) {
            set = iy2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((us3) it.next()).b();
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
            i2 = jhc.A(jhc.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !ipe.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof jfc) {
                        i2 = 6001;
                    } else if (th instanceof ac3) {
                        i2 = 6003;
                    } else if (th instanceof w06) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            ze8.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new qs3(i2, th);
        ald.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            iy2 iy2Var = this.h;
            synchronized (iy2Var.a) {
                set = iy2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((us3) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            et3.f("Unexpected Throwable subclass", th);
            return;
        } else if (!ipe.c(th) && !ipe.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || ipe.b(th)) {
            this.c.M(this);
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
            byte[] h = this.b.h();
            this.v = h;
            this.b.y(h, this.j);
            this.t = this.b.g(this.v);
            this.p = (byte) 3;
            iy2 iy2Var = this.h;
            synchronized (iy2Var.a) {
                set = iy2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((us3) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.M(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (ipe.b(e)) {
                l(1, e);
                return false;
            }
            this.c.M(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (ipe.b(e)) {
            }
        }
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new mi4((byte) 10);
                List list = this.a;
                if (list != null) {
                    pr5.q(list);
                }
            }
            i74 u = this.b.u(bArr, this.a, i, this.g);
            this.x = u;
            xb3 xb3Var = this.s;
            String str = jhc.a;
            u.getClass();
            xb3Var.getClass();
            xb3Var.obtainMessage(2, new yb3(pd6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), u)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            ald.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
