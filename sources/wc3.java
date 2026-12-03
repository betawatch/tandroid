// default package

import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class wc3 implements rt3 {
    public final Set E;
    public int F;
    public f84 G;
    public tc3 H;
    public tc3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public ol8 M;
    public volatile d1 N;
    public final UUID a;
    public final el4 b;
    public final qk4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final bj2 n;
    public final qdf r;
    public final ls9 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public wc3(UUID uuid, qk4 qk4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, qdf qdfVar) {
        uuid.getClass();
        v2f.e("Use C.CLEARKEY_UUID instead", !n61.c.equals(uuid));
        this.a = uuid;
        this.b = ju4.d;
        this.c = qk4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = qdfVar;
        this.n = new bj2((byte) 21);
        this.s = new ls9((Object) this, (byte) 27);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(tc3 tc3Var) {
        tc3Var.p();
        if (tc3Var.p != 1) {
            return false;
        }
        kt3 g = tc3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || hqe.c(cause);
    }

    public static ArrayList h(jt3 jt3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(jt3Var.d);
        for (int i = 0; i < jt3Var.d; i++) {
            it3 it3Var = jt3Var.a[i];
            if ((it3Var.a(uuid) || (n61.d.equals(uuid) && it3Var.a(n61.c))) && (it3Var.e != null || z)) {
                arrayList.add(it3Var);
            }
        }
        return arrayList;
    }

    @Override // rt3
    public final void a() {
        f84 jqfVar;
        j(true);
        int i = this.F;
        this.F = i + 1;
        if (i != 0) {
            return;
        }
        if (this.G == null) {
            UUID uuid = this.a;
            this.b.getClass();
            try {
                try {
                    jqfVar = new ju4(uuid);
                } catch (ggc unused) {
                    amd.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    jqfVar = new jqf((byte) 18);
                }
                this.G = jqfVar;
                jqfVar.l(new rfd(this));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new ggc(e);
            } catch (Exception e2) {
                throw new ggc(e2);
            }
        }
        if (this.w == -9223372036854775807L) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.x;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((tc3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (hu4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lt3 b(Looper looper, ot3 ot3Var, er4 er4Var, boolean z) {
        ArrayList arrayList;
        if (this.N == null) {
            this.N = new d1(this, looper, (byte) 3);
        }
        jt3 jt3Var = er4Var.x;
        int i = 0;
        tc3 tc3Var = null;
        if (jt3Var == null) {
            int h = jk7.h(er4Var.t);
            f84 f84Var = this.G;
            f84Var.getClass();
            if (f84Var.u() == 2) {
                HashSet hashSet = ex6.a;
            }
            int[] iArr = this.f;
            while (true) {
                if (i >= iArr.length) {
                    i = -1;
                    break;
                }
                if (iArr[i] == h) {
                    break;
                }
                i++;
            }
            if (i != -1 && f84Var.u() != 1) {
                tc3 tc3Var2 = this.H;
                if (tc3Var2 == null) {
                    is5 is5Var = ks5.b;
                    tc3 g = g(te9.e, true, null, z);
                    this.x.add(g);
                    this.H = g;
                } else {
                    tc3Var2.d(null);
                }
                return this.H;
            }
            return null;
        }
        if (this.L == null) {
            arrayList = h(jt3Var, this.a, false);
            if (arrayList.isEmpty()) {
                uc3 uc3Var = new uc3("Media does not support uuid: " + this.a);
                amd.d("DefaultDrmSessionMgr", "DRM error", uc3Var);
                if (ot3Var != null) {
                    ot3Var.d(uc3Var);
                }
                return new w64(new kt3(6003, uc3Var));
            }
        } else {
            arrayList = null;
        }
        if (this.e) {
            ArrayList arrayList2 = this.x;
            int size = arrayList2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayList2.get(i2);
                i2++;
                tc3 tc3Var3 = (tc3) obj;
                if (Objects.equals(tc3Var3.a, arrayList)) {
                    tc3Var = tc3Var3;
                    break;
                }
            }
        } else {
            tc3Var = this.I;
        }
        if (tc3Var != null) {
            tc3Var.d(ot3Var);
            return tc3Var;
        }
        tc3 g2 = g(arrayList, false, ot3Var, z);
        if (!this.e) {
            this.I = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // rt3
    public final lt3 c(ot3 ot3Var, er4 er4Var) {
        j(false);
        v2f.p(this.F > 0);
        this.J.getClass();
        return b(this.J, ot3Var, er4Var, true);
    }

    public final tc3 e(List list, boolean z, ot3 ot3Var) {
        this.G.getClass();
        boolean z2 = this.h | z;
        f84 f84Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        ol8 ol8Var = this.M;
        ol8Var.getClass();
        tc3 tc3Var = new tc3(this.a, f84Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, ol8Var);
        tc3Var.d(ot3Var);
        if (this.w != -9223372036854775807L) {
            tc3Var.d(null);
        }
        return tc3Var;
    }

    @Override // rt3
    public final qt3 f(ot3 ot3Var, er4 er4Var) {
        v2f.p(this.F > 0);
        this.J.getClass();
        vc3 vc3Var = new vc3(this, ot3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new zw2(vc3Var, er4Var, (byte) 25));
        return vc3Var;
    }

    public final tc3 g(List list, boolean z, ot3 ot3Var, boolean z2) {
        tc3 e = e(list, z, ot3Var);
        boolean d = d(e);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            vfc it = ws5.q(set).iterator();
            while (it.hasNext()) {
                ((lt3) it.next()).c(null);
            }
            e.c(ot3Var);
            if (i != -9223372036854775807L) {
                e.c(null);
            }
            e = e(list, z, ot3Var);
        }
        if (d(e) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                vfc it2 = ws5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((vc3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    vfc it3 = ws5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((lt3) it3.next()).c(null);
                    }
                }
                e.c(ot3Var);
                if (i != -9223372036854775807L) {
                    e.c(null);
                }
                return e(list, z, ot3Var);
            }
        }
        return e;
    }

    public final void i() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            f84 f84Var = this.G;
            f84Var.getClass();
            f84Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            amd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            amd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // rt3
    public final void release() {
        j(true);
        int i = this.F - 1;
        this.F = i;
        if (i != 0) {
            return;
        }
        if (this.w != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.x);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((tc3) arrayList.get(i2)).c(null);
            }
        }
        vfc it = ws5.q(this.y).iterator();
        while (it.hasNext()) {
            ((vc3) it.next()).release();
        }
        i();
    }

    @Override // rt3
    public final void s(Looper looper, ol8 ol8Var) {
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                v2f.p(looper2 == looper);
                this.K.getClass();
            }
        }
        this.M = ol8Var;
    }

    @Override // rt3
    public final int x(er4 er4Var) {
        j(false);
        f84 f84Var = this.G;
        f84Var.getClass();
        int u = f84Var.u();
        jt3 jt3Var = er4Var.x;
        if (jt3Var == null) {
            int h = jk7.h(er4Var.t);
            int i = 0;
            while (true) {
                int[] iArr = this.f;
                if (i >= iArr.length) {
                    i = -1;
                    break;
                }
                if (iArr[i] == h) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                return 0;
            }
        } else if (this.L == null) {
            UUID uuid = this.a;
            if (h(jt3Var, uuid, true).isEmpty()) {
                if (jt3Var.d == 1 && jt3Var.a[0].a(n61.c)) {
                    amd.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = jt3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return u;
    }
}
