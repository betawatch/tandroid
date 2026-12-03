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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vc3 implements qt3 {
    public final Set E;
    public int F;
    public e84 G;
    public sc3 H;
    public sc3 I;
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
    public final aj2 n;
    public final rdf r;
    public final ls9 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public vc3(UUID uuid, qk4 qk4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, rdf rdfVar) {
        uuid.getClass();
        w2f.e("Use C.CLEARKEY_UUID instead", !m61.c.equals(uuid));
        this.a = uuid;
        this.b = iu4.d;
        this.c = qk4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = rdfVar;
        this.n = new aj2((byte) 21);
        this.s = new ls9((Object) this, (byte) 27);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(sc3 sc3Var) {
        sc3Var.p();
        if (sc3Var.p != 1) {
            return false;
        }
        jt3 g = sc3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || iqe.c(cause);
    }

    public static ArrayList h(it3 it3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(it3Var.d);
        for (int i = 0; i < it3Var.d; i++) {
            ht3 ht3Var = it3Var.a[i];
            if ((ht3Var.a(uuid) || (m61.d.equals(uuid) && ht3Var.a(m61.c))) && (ht3Var.e != null || z)) {
                arrayList.add(ht3Var);
            }
        }
        return arrayList;
    }

    @Override // qt3
    public final void a() {
        e84 kqfVar;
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
                    kqfVar = new iu4(uuid);
                } catch (ggc unused) {
                    bmd.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    kqfVar = new kqf((byte) 18);
                }
                this.G = kqfVar;
                kqfVar.l(new sfd(this));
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
            ((sc3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (gu4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kt3 b(Looper looper, nt3 nt3Var, dr4 dr4Var, boolean z) {
        ArrayList arrayList;
        if (this.N == null) {
            this.N = new d1(this, looper, (byte) 3);
        }
        it3 it3Var = dr4Var.x;
        int i = 0;
        sc3 sc3Var = null;
        if (it3Var == null) {
            int h = jk7.h(dr4Var.t);
            e84 e84Var = this.G;
            e84Var.getClass();
            if (e84Var.u() == 2) {
                HashSet hashSet = dx6.a;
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
            if (i != -1 && e84Var.u() != 1) {
                sc3 sc3Var2 = this.H;
                if (sc3Var2 == null) {
                    hs5 hs5Var = js5.b;
                    sc3 g = g(te9.e, true, null, z);
                    this.x.add(g);
                    this.H = g;
                } else {
                    sc3Var2.d(null);
                }
                return this.H;
            }
            return null;
        }
        if (this.L == null) {
            arrayList = h(it3Var, this.a, false);
            if (arrayList.isEmpty()) {
                tc3 tc3Var = new tc3("Media does not support uuid: " + this.a);
                bmd.d("DefaultDrmSessionMgr", "DRM error", tc3Var);
                if (nt3Var != null) {
                    nt3Var.d(tc3Var);
                }
                return new v64(new jt3(6003, tc3Var));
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
                sc3 sc3Var3 = (sc3) obj;
                if (Objects.equals(sc3Var3.a, arrayList)) {
                    sc3Var = sc3Var3;
                    break;
                }
            }
        } else {
            sc3Var = this.I;
        }
        if (sc3Var != null) {
            sc3Var.d(nt3Var);
            return sc3Var;
        }
        sc3 g2 = g(arrayList, false, nt3Var, z);
        if (!this.e) {
            this.I = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // qt3
    public final kt3 c(nt3 nt3Var, dr4 dr4Var) {
        j(false);
        w2f.p(this.F > 0);
        this.J.getClass();
        return b(this.J, nt3Var, dr4Var, true);
    }

    public final sc3 e(List list, boolean z, nt3 nt3Var) {
        this.G.getClass();
        boolean z2 = this.h | z;
        e84 e84Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        ol8 ol8Var = this.M;
        ol8Var.getClass();
        sc3 sc3Var = new sc3(this.a, e84Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, ol8Var);
        sc3Var.d(nt3Var);
        if (this.w != -9223372036854775807L) {
            sc3Var.d(null);
        }
        return sc3Var;
    }

    @Override // qt3
    public final pt3 f(nt3 nt3Var, dr4 dr4Var) {
        w2f.p(this.F > 0);
        this.J.getClass();
        uc3 uc3Var = new uc3(this, nt3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new yw2(uc3Var, dr4Var, (byte) 25));
        return uc3Var;
    }

    public final sc3 g(List list, boolean z, nt3 nt3Var, boolean z2) {
        sc3 e = e(list, z, nt3Var);
        boolean d = d(e);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            vfc it = vs5.q(set).iterator();
            while (it.hasNext()) {
                ((kt3) it.next()).c(null);
            }
            e.c(nt3Var);
            if (i != -9223372036854775807L) {
                e.c(null);
            }
            e = e(list, z, nt3Var);
        }
        if (d(e) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                vfc it2 = vs5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((uc3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    vfc it3 = vs5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((kt3) it3.next()).c(null);
                    }
                }
                e.c(nt3Var);
                if (i != -9223372036854775807L) {
                    e.c(null);
                }
                return e(list, z, nt3Var);
            }
        }
        return e;
    }

    public final void i() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            e84 e84Var = this.G;
            e84Var.getClass();
            e84Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            bmd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            bmd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // qt3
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
                ((sc3) arrayList.get(i2)).c(null);
            }
        }
        vfc it = vs5.q(this.y).iterator();
        while (it.hasNext()) {
            ((uc3) it.next()).release();
        }
        i();
    }

    @Override // qt3
    public final void s(Looper looper, ol8 ol8Var) {
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                w2f.p(looper2 == looper);
                this.K.getClass();
            }
        }
        this.M = ol8Var;
    }

    @Override // qt3
    public final int x(dr4 dr4Var) {
        j(false);
        e84 e84Var = this.G;
        e84Var.getClass();
        int u = e84Var.u();
        it3 it3Var = dr4Var.x;
        if (it3Var == null) {
            int h = jk7.h(dr4Var.t);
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
            if (h(it3Var, uuid, true).isEmpty()) {
                if (it3Var.d == 1 && it3Var.a[0].a(m61.c)) {
                    bmd.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = it3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return u;
    }
}
