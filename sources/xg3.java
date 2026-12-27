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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xg3 implements mn6 {
    public final Uri a;
    public final HashSet b;
    public final ta7 c;
    public final ec3 d;
    public ht5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ zg3 y;

    public xg3(zg3 zg3Var, Uri uri, String str) {
        this.y = zg3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new ta7("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((cc3) zg3Var.a.a).createDataSource();
    }

    @Override // mn6
    public final void G(pn6 pn6Var, long j, long j2) {
        ye8 ye8Var = (ye8) pn6Var;
        mt5 mt5Var = (mt5) ye8Var.f;
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        jlb jlbVar = ye8Var.d;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        if (mt5Var instanceof ht5) {
            d((ht5) mt5Var, kn6Var);
            this.y.f.q(kn6Var, 4);
        } else {
            we8 b = we8.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(kn6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // mn6
    public final nn6 N0(pn6 pn6Var, long j, long j2, IOException iOException, int i) {
        ye8 ye8Var = (ye8) pn6Var;
        nn6 nn6Var = ta7.y;
        long j3 = ye8Var.a;
        byte b = ye8Var.c;
        jn6 jn6Var = new jn6(j3, ye8Var.b, j);
        jlb jlbVar = ye8Var.d;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        boolean z = jlbVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof nt5;
        Uri uri = this.a;
        zg3 zg3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof pu5 ? ((pu5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                jr jrVar = zg3Var.f;
                String str = ghe.a;
                jrVar.t(kn6Var, b, iOException, true);
                return nn6Var;
            }
        }
        re reVar = new re((Object) iOException, i, (byte) 6);
        Iterator it = zg3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((qt5) it.next()).b(uri, reVar, false);
        }
        yhg yhgVar = zg3Var.c;
        if (z3) {
            yhgVar.getClass();
            long f = yhg.f(reVar);
            nn6Var = f != -9223372036854775807L ? new nn6(0, f) : ta7.H;
        }
        boolean a = nn6Var.a();
        zg3Var.f.t(kn6Var, b, iOException, !a);
        if (!a) {
            yhgVar.getClass();
        }
        return nn6Var;
    }

    public final Uri a() {
        ht5 ht5Var = this.e;
        Uri uri = this.a;
        if (ht5Var != null) {
            gt5 gt5Var = ht5Var.v;
            if (gt5Var.a != -9223372036854775807L || gt5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                ht5 ht5Var2 = this.e;
                if (ht5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ht5Var2.k + ht5Var2.r.size()));
                    ht5 ht5Var3 = this.e;
                    if (ht5Var3.n != -9223372036854775807L) {
                        t06 t06Var = ht5Var3.s;
                        int size = t06Var.size();
                        if (!t06Var.isEmpty() && ((ct5) hyg.c(t06Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                gt5 gt5Var2 = this.e.v;
                if (gt5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", gt5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        zg3 zg3Var = this.y;
        xe8 d = zg3Var.b.d(zg3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        i4h.l(uri, "The uri must be set.");
        ira iraVar = new ira(this.d, new kc3(uri, 1, null, map, 0L, -1L, null, 1), d);
        ws5 ws5Var = zg3Var.y;
        String str = null;
        if (ws5Var != null && ws5Var.k) {
            yg3 yg3Var = (yg3) zg3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (yg3Var != null) {
                String str2 = yg3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) hyg.b(hashSet, null);
        }
        iraVar.b = str;
        ye8 ye8Var = new ye8(iraVar);
        this.c.B0(ye8Var, this, zg3Var.c.e(ye8Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        ta7 ta7Var = this.c;
        if (ta7Var.b0() || ta7Var.X()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new sz2((Object) this, (Object) uri, (byte) 27), j - elapsedRealtime);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0255  */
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
    public final void d(ht5 ht5Var, kn6 kn6Var) {
        boolean z;
        boolean z2;
        long j;
        t06 t06Var;
        long j2;
        long j3;
        int i;
        ht5 ht5Var2;
        ?? r1;
        fp2 fp2Var;
        boolean z3;
        gt5 gt5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = ht5Var.o;
        t06 t06Var2 = ht5Var.r;
        long j4 = ht5Var.k;
        ht5 ht5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        zg3 zg3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = zg3Var.e;
        if (ht5Var3 != null) {
            long j5 = ht5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = t06Var2.size() - ht5Var3.r.size()) == 0 ? !((size2 = ht5Var.s.size()) > (size3 = ht5Var3.s.size()) || (size2 == size3 && z4 && !ht5Var3.o)) : size <= 0))) {
                z = false;
                t06 t06Var3 = ht5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (ht5Var.p) {
                        j = ht5Var.h;
                        t06Var = t06Var2;
                    } else {
                        ht5 ht5Var4 = zg3Var.M;
                        j = ht5Var4 != null ? ht5Var4.h : 0L;
                        t06Var = t06Var2;
                        if (ht5Var3 != null) {
                            long j7 = ht5Var3.h;
                            long j8 = ht5Var3.k;
                            t06 t06Var4 = ht5Var3.r;
                            int size4 = t06Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            et5 et5Var = i2 < t06Var4.size() ? (et5) t06Var4.get(i2) : null;
                            if (et5Var != null) {
                                j3 = et5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = ht5Var3.u;
                                }
                                long j9 = j;
                                if (ht5Var.i) {
                                    i = ht5Var.j;
                                } else {
                                    ht5 ht5Var5 = zg3Var.M;
                                    i = ht5Var5 != null ? ht5Var5.j : 0;
                                    if (ht5Var3 != null) {
                                        int i3 = (int) (j2 - ht5Var3.k);
                                        t06 t06Var5 = ht5Var3.r;
                                        et5 et5Var2 = i3 < t06Var5.size() ? (et5) t06Var5.get(i3) : null;
                                        if (et5Var2 != null) {
                                            i = (ht5Var3.j + et5Var2.d) - ((et5) t06Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                ht5Var2 = new ht5(ht5Var.d, ht5Var.a, ht5Var.b, ht5Var.e, ht5Var.g, j9, true, i, ht5Var.k, ht5Var.l, ht5Var.m, ht5Var.n, ht5Var.c, ht5Var.o, ht5Var.p, ht5Var.q, t06Var3, ht5Var.s, ht5Var.v, ht5Var.t, ht5Var.w, ht5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (ht5Var.i) {
                            }
                            r1 = 0;
                            ht5Var2 = new ht5(ht5Var.d, ht5Var.a, ht5Var.b, ht5Var.e, ht5Var.g, j92, true, i, ht5Var.k, ht5Var.l, ht5Var.m, ht5Var.n, ht5Var.c, ht5Var.o, ht5Var.p, ht5Var.q, t06Var3, ht5Var.s, ht5Var.v, ht5Var.t, ht5Var.w, ht5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (ht5Var.i) {
                    }
                    r1 = 0;
                    ht5Var2 = new ht5(ht5Var.d, ht5Var.a, ht5Var.b, ht5Var.e, ht5Var.g, j922, true, i, ht5Var.k, ht5Var.l, ht5Var.m, ht5Var.n, ht5Var.c, ht5Var.o, ht5Var.p, ht5Var.q, t06Var3, ht5Var.s, ht5Var.v, ht5Var.t, ht5Var.w, ht5Var.x);
                } else if (!z4) {
                    z2 = true;
                    t06Var = t06Var2;
                    j2 = j4;
                    ht5Var2 = ht5Var3;
                    r1 = 0;
                } else if (ht5Var3.o) {
                    t06Var = t06Var2;
                    j2 = j4;
                    ht5Var2 = ht5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    t06Var = t06Var2;
                    ht5Var2 = new ht5(ht5Var3.d, ht5Var3.a, ht5Var3.b, ht5Var3.e, ht5Var3.g, ht5Var3.h, ht5Var3.i, ht5Var3.j, ht5Var3.k, ht5Var3.l, ht5Var3.m, ht5Var3.n, ht5Var3.c, true, ht5Var3.p, ht5Var3.q, ht5Var3.r, ht5Var3.s, ht5Var3.v, ht5Var3.t, ht5Var3.w, ht5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = ht5Var2;
                Uri uri = this.a;
                if (ht5Var2 == ht5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(zg3Var.N)) {
                        zg3Var.L = uri;
                        zg3Var.N = r1;
                    }
                    if (uri.equals(zg3Var.L)) {
                        if (zg3Var.M == null) {
                            zg3Var.O = !ht5Var2.o;
                            zg3Var.P = ht5Var2.h;
                        }
                        zg3Var.M = ht5Var2;
                        zg3Var.r.v(ht5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((qt5) it.next()).a();
                    }
                } else if (!ht5Var2.o) {
                    long size5 = j2 + t06Var.size();
                    ht5 ht5Var6 = this.e;
                    if (size5 < ht5Var6.k) {
                        fp2Var = new fp2();
                        z3 = z2;
                    } else {
                        fp2Var = ((double) (elapsedRealtime - this.h)) > ((double) ghe.n0(ht5Var6.m)) * 3.5d ? new fp2() : r1;
                        z3 = false;
                    }
                    if (fp2Var != null) {
                        this.w = fp2Var;
                        re reVar = new re((Object) fp2Var, z2 ? 1 : 0, (byte) 6);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((qt5) it2.next()).b(uri, reVar, z3);
                        }
                    }
                }
                ht5 ht5Var7 = this.e;
                gt5Var = ht5Var7.v;
                long j10 = ht5Var7.m;
                if (!gt5Var.e) {
                    if (ht5Var7 == ht5Var3) {
                        long j11 = ht5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (ghe.n0(j6) + elapsedRealtime) - kn6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(zg3Var.L) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (ht5Var7 == ht5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (ghe.n0(j6) + elapsedRealtime) - kn6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        t06 t06Var32 = ht5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = ht5Var2;
        Uri uri2 = this.a;
        if (ht5Var2 == ht5Var3) {
        }
        ht5 ht5Var72 = this.e;
        gt5Var = ht5Var72.v;
        long j102 = ht5Var72.m;
        if (!gt5Var.e) {
        }
        j62 = j102;
        this.n = (ghe.n0(j62) + elapsedRealtime) - kn6Var.f;
        if (this.e.o) {
        }
    }

    @Override // mn6
    public final void p(pn6 pn6Var, long j, long j2, boolean z) {
        ye8 ye8Var = (ye8) pn6Var;
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        jlb jlbVar = ye8Var.d;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        zg3 zg3Var = this.y;
        zg3Var.c.getClass();
        zg3Var.f.p(kn6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // mn6
    public final void w0(pn6 pn6Var, long j, long j2, int i) {
        ye8 ye8Var = (ye8) pn6Var;
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        if (i != 0) {
            jlb jlbVar = ye8Var.d;
            jn6Var.d = jlbVar.c;
            jn6Var.e = jlbVar.d;
            jn6Var.f = j2;
            jn6Var.g = jlbVar.b;
        }
        this.y.f.v(new kn6(jn6Var), ye8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }
}
