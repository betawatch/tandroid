// default package

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wb3 implements tc6 {
    public final Uri a;
    public final HashSet b;
    public final wz6 c;
    public final t73 d;
    public ij5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ yb3 y;

    public wb3(yb3 yb3Var, Uri uri, String str) {
        this.y = yb3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new wz6("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((r73) yb3Var.a.b).createDataSource();
    }

    @Override // tc6
    public final void R0(wc6 wc6Var, long j, long j2, int i) {
        n18 n18Var = (n18) wc6Var;
        qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
        if (i != 0) {
            v5b v5bVar = n18Var.d;
            qc6Var.d = v5bVar.c;
            qc6Var.e = v5bVar.d;
            qc6Var.f = j2;
            qc6Var.g = v5bVar.b;
        }
        this.y.f.v(new rc6(qc6Var), n18Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        ij5 ij5Var = this.e;
        Uri uri = this.a;
        if (ij5Var != null) {
            hj5 hj5Var = ij5Var.v;
            if (hj5Var.a != -9223372036854775807L || hj5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                ij5 ij5Var2 = this.e;
                if (ij5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ij5Var2.k + ij5Var2.r.size()));
                    ij5 ij5Var3 = this.e;
                    if (ij5Var3.n != -9223372036854775807L) {
                        sq5 sq5Var = ij5Var3.s;
                        int size = sq5Var.size();
                        if (!sq5Var.isEmpty() && ((dj5) wue.b(sq5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                hj5 hj5Var2 = this.e.v;
                if (hj5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", hj5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        yb3 yb3Var = this.y;
        m18 a = yb3Var.b.a(yb3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        u0f.l(uri, "The uri must be set.");
        a3d a3dVar = new a3d(this.d, new z73(uri, 1, null, map, 0L, -1L, null, 1), a);
        xi5 xi5Var = yb3Var.y;
        String str = null;
        if (xi5Var != null && xi5Var.k) {
            xb3 xb3Var = (xb3) yb3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (xb3Var != null) {
                String str2 = xb3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) wue.a(hashSet, null);
        }
        a3dVar.e = str;
        n18 n18Var = new n18(a3dVar);
        this.c.t0(n18Var, this, yb3Var.c.v3(n18Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        wz6 wz6Var = this.c;
        if (wz6Var.X() || wz6Var.T()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new mv2((Object) this, (Object) uri, (byte) 27), j - elapsedRealtime);
        }
    }

    @Override // tc6
    public final uc6 c2(wc6 wc6Var, long j, long j2, IOException iOException, int i) {
        n18 n18Var = (n18) wc6Var;
        uc6 uc6Var = wz6.y;
        long j3 = n18Var.a;
        byte b = n18Var.c;
        qc6 qc6Var = new qc6(j3, n18Var.b, j);
        v5b v5bVar = n18Var.d;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        boolean z = v5bVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof oj5;
        Uri uri = this.a;
        yb3 yb3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof qk5 ? ((qk5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                kp kpVar = yb3Var.f;
                String str = egc.a;
                kpVar.s(rc6Var, b, iOException, true);
                return uc6Var;
            }
        }
        ed edVar = new ed((Object) iOException, i, (byte) 8);
        Iterator it = yb3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((rj5) it.next()).b(uri, edVar, false);
        }
        obf obfVar = yb3Var.c;
        if (z3) {
            obfVar.getClass();
            long w3 = obf.w3(edVar);
            uc6Var = w3 != -9223372036854775807L ? new uc6(0, w3) : wz6.E;
        }
        boolean a = uc6Var.a();
        yb3Var.f.s(rc6Var, b, iOException, !a);
        if (!a) {
            obfVar.getClass();
        }
        return uc6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0123  */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.net.Uri, java.io.IOException] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ij5 ij5Var, rc6 rc6Var) {
        boolean z;
        boolean z2;
        long j;
        sq5 sq5Var;
        long j2;
        long j3;
        int i;
        ij5 ij5Var2;
        ?? r1;
        gl2 gl2Var;
        boolean z3;
        hj5 hj5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = ij5Var.o;
        sq5 sq5Var2 = ij5Var.r;
        long j4 = ij5Var.k;
        ij5 ij5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        yb3 yb3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = yb3Var.e;
        if (ij5Var3 != null) {
            long j5 = ij5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = sq5Var2.size() - ij5Var3.r.size()) == 0 ? !((size2 = ij5Var.s.size()) > (size3 = ij5Var3.s.size()) || (size2 == size3 && z4 && !ij5Var3.o)) : size <= 0))) {
                z = false;
                sq5 sq5Var3 = ij5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (ij5Var.p) {
                        j = ij5Var.h;
                        sq5Var = sq5Var2;
                    } else {
                        ij5 ij5Var4 = yb3Var.J;
                        j = ij5Var4 != null ? ij5Var4.h : 0L;
                        sq5Var = sq5Var2;
                        if (ij5Var3 != null) {
                            long j7 = ij5Var3.h;
                            long j8 = ij5Var3.k;
                            sq5 sq5Var4 = ij5Var3.r;
                            int size4 = sq5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            fj5 fj5Var = i2 < sq5Var4.size() ? (fj5) sq5Var4.get(i2) : null;
                            if (fj5Var != null) {
                                j3 = fj5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = ij5Var3.u;
                                }
                                long j9 = j;
                                if (ij5Var.i) {
                                    i = ij5Var.j;
                                } else {
                                    ij5 ij5Var5 = yb3Var.J;
                                    i = ij5Var5 != null ? ij5Var5.j : 0;
                                    if (ij5Var3 != null) {
                                        int i3 = (int) (j2 - ij5Var3.k);
                                        sq5 sq5Var5 = ij5Var3.r;
                                        fj5 fj5Var2 = i3 < sq5Var5.size() ? (fj5) sq5Var5.get(i3) : null;
                                        if (fj5Var2 != null) {
                                            i = (ij5Var3.j + fj5Var2.d) - ((fj5) sq5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                ij5Var2 = new ij5(ij5Var.d, ij5Var.a, ij5Var.b, ij5Var.e, ij5Var.g, j9, true, i, ij5Var.k, ij5Var.l, ij5Var.m, ij5Var.n, ij5Var.c, ij5Var.o, ij5Var.p, ij5Var.q, sq5Var3, ij5Var.s, ij5Var.v, ij5Var.t, ij5Var.w, ij5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (ij5Var.i) {
                            }
                            r1 = 0;
                            ij5Var2 = new ij5(ij5Var.d, ij5Var.a, ij5Var.b, ij5Var.e, ij5Var.g, j92, true, i, ij5Var.k, ij5Var.l, ij5Var.m, ij5Var.n, ij5Var.c, ij5Var.o, ij5Var.p, ij5Var.q, sq5Var3, ij5Var.s, ij5Var.v, ij5Var.t, ij5Var.w, ij5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (ij5Var.i) {
                    }
                    r1 = 0;
                    ij5Var2 = new ij5(ij5Var.d, ij5Var.a, ij5Var.b, ij5Var.e, ij5Var.g, j922, true, i, ij5Var.k, ij5Var.l, ij5Var.m, ij5Var.n, ij5Var.c, ij5Var.o, ij5Var.p, ij5Var.q, sq5Var3, ij5Var.s, ij5Var.v, ij5Var.t, ij5Var.w, ij5Var.x);
                } else if (!z4) {
                    z2 = true;
                    sq5Var = sq5Var2;
                    j2 = j4;
                    ij5Var2 = ij5Var3;
                    r1 = 0;
                } else if (ij5Var3.o) {
                    sq5Var = sq5Var2;
                    j2 = j4;
                    ij5Var2 = ij5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    sq5Var = sq5Var2;
                    ij5Var2 = new ij5(ij5Var3.d, ij5Var3.a, ij5Var3.b, ij5Var3.e, ij5Var3.g, ij5Var3.h, ij5Var3.i, ij5Var3.j, ij5Var3.k, ij5Var3.l, ij5Var3.m, ij5Var3.n, ij5Var3.c, true, ij5Var3.p, ij5Var3.q, ij5Var3.r, ij5Var3.s, ij5Var3.v, ij5Var3.t, ij5Var3.w, ij5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = ij5Var2;
                Uri uri = this.a;
                if (ij5Var2 == ij5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(yb3Var.K)) {
                        yb3Var.I = uri;
                        yb3Var.K = r1;
                    }
                    if (uri.equals(yb3Var.I)) {
                        if (yb3Var.J == null) {
                            yb3Var.L = !ij5Var2.o;
                            yb3Var.M = ij5Var2.h;
                        }
                        yb3Var.J = ij5Var2;
                        yb3Var.r.v(ij5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((rj5) it.next()).a();
                    }
                } else if (!ij5Var2.o) {
                    long size5 = j2 + sq5Var.size();
                    ij5 ij5Var6 = this.e;
                    if (size5 < ij5Var6.k) {
                        gl2Var = new gl2();
                        z3 = z2;
                    } else {
                        gl2Var = ((double) (elapsedRealtime - this.h)) > ((double) egc.i0(ij5Var6.m)) * 3.5d ? new gl2() : r1;
                        z3 = false;
                    }
                    if (gl2Var != null) {
                        this.w = gl2Var;
                        ed edVar = new ed((Object) gl2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((rj5) it2.next()).b(uri, edVar, z3);
                        }
                    }
                }
                ij5 ij5Var7 = this.e;
                hj5Var = ij5Var7.v;
                long j10 = ij5Var7.m;
                if (!hj5Var.e) {
                    if (ij5Var7 == ij5Var3) {
                        long j11 = ij5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (egc.i0(j6) + elapsedRealtime) - rc6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(yb3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (ij5Var7 == ij5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (egc.i0(j6) + elapsedRealtime) - rc6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        sq5 sq5Var32 = ij5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = ij5Var2;
        Uri uri2 = this.a;
        if (ij5Var2 == ij5Var3) {
        }
        ij5 ij5Var72 = this.e;
        hj5Var = ij5Var72.v;
        long j102 = ij5Var72.m;
        if (!hj5Var.e) {
        }
        j62 = j102;
        this.n = (egc.i0(j62) + elapsedRealtime) - rc6Var.f;
        if (this.e.o) {
        }
    }

    @Override // tc6
    public final void f0(wc6 wc6Var, long j, long j2) {
        n18 n18Var = (n18) wc6Var;
        nj5 nj5Var = (nj5) n18Var.f;
        qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
        v5b v5bVar = n18Var.d;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        if (nj5Var instanceof ij5) {
            d((ij5) nj5Var, rc6Var);
            this.y.f.p(rc6Var, 4);
        } else {
            l18 b = l18.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(rc6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // tc6
    public final void w(wc6 wc6Var, long j, long j2, boolean z) {
        n18 n18Var = (n18) wc6Var;
        qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
        v5b v5bVar = n18Var.d;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        yb3 yb3Var = this.y;
        yb3Var.c.getClass();
        yb3Var.f.o(rc6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
