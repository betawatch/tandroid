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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wg3 implements kn6 {
    public final Uri a;
    public final HashSet b;
    public final fa7 c;
    public final dc3 d;
    public ft5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ yg3 y;

    public wg3(yg3 yg3Var, Uri uri, String str) {
        this.y = yg3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new fa7("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((bc3) yg3Var.a.a).createDataSource();
    }

    @Override // kn6
    public final void G(nn6 nn6Var, long j, long j2) {
        yd8 yd8Var = (yd8) nn6Var;
        kt5 kt5Var = (kt5) yd8Var.f;
        hn6 hn6Var = new hn6(yd8Var.a, yd8Var.b, j);
        kkb kkbVar = yd8Var.d;
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        in6 in6Var = new in6(hn6Var);
        if (kt5Var instanceof ft5) {
            d((ft5) kt5Var, in6Var);
            this.y.f.q(in6Var, 4);
        } else {
            wd8 b = wd8.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(in6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // kn6
    public final ln6 M0(nn6 nn6Var, long j, long j2, IOException iOException, int i) {
        yd8 yd8Var = (yd8) nn6Var;
        ln6 ln6Var = fa7.y;
        long j3 = yd8Var.a;
        byte b = yd8Var.c;
        hn6 hn6Var = new hn6(j3, yd8Var.b, j);
        kkb kkbVar = yd8Var.d;
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        in6 in6Var = new in6(hn6Var);
        boolean z = kkbVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof lt5;
        Uri uri = this.a;
        yg3 yg3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof nu5 ? ((nu5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                jr jrVar = yg3Var.f;
                String str = ufe.a;
                jrVar.t(in6Var, b, iOException, true);
                return ln6Var;
            }
        }
        re reVar = new re((Object) iOException, i, (byte) 6);
        Iterator it = yg3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((ot5) it.next()).b(uri, reVar, false);
        }
        jgg jggVar = yg3Var.c;
        if (z3) {
            jggVar.getClass();
            long g = jgg.g(reVar);
            ln6Var = g != -9223372036854775807L ? new ln6(0, g) : fa7.H;
        }
        boolean a = ln6Var.a();
        yg3Var.f.t(in6Var, b, iOException, !a);
        if (!a) {
            jggVar.getClass();
        }
        return ln6Var;
    }

    public final Uri a() {
        ft5 ft5Var = this.e;
        Uri uri = this.a;
        if (ft5Var != null) {
            et5 et5Var = ft5Var.v;
            if (et5Var.a != -9223372036854775807L || et5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                ft5 ft5Var2 = this.e;
                if (ft5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ft5Var2.k + ft5Var2.r.size()));
                    ft5 ft5Var3 = this.e;
                    if (ft5Var3.n != -9223372036854775807L) {
                        r06 r06Var = ft5Var3.s;
                        int size = r06Var.size();
                        if (!r06Var.isEmpty() && ((at5) hxg.c(r06Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                et5 et5Var2 = this.e.v;
                if (et5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", et5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        yg3 yg3Var = this.y;
        xd8 d = yg3Var.b.d(yg3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        v2h.l(uri, "The uri must be set.");
        jqa jqaVar = new jqa(this.d, new jc3(uri, 1, null, map, 0L, -1L, null, 1), d);
        us5 us5Var = yg3Var.y;
        String str = null;
        if (us5Var != null && us5Var.k) {
            xg3 xg3Var = (xg3) yg3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (xg3Var != null) {
                String str2 = xg3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) hxg.b(hashSet, null);
        }
        jqaVar.b = str;
        yd8 yd8Var = new yd8(jqaVar);
        this.c.B0(yd8Var, this, yg3Var.c.f(yd8Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        fa7 fa7Var = this.c;
        if (fa7Var.b0() || fa7Var.X()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new rz2((Object) this, (Object) uri, (byte) 27), j - elapsedRealtime);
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
    public final void d(ft5 ft5Var, in6 in6Var) {
        boolean z;
        boolean z2;
        long j;
        r06 r06Var;
        long j2;
        long j3;
        int i;
        ft5 ft5Var2;
        ?? r1;
        ep2 ep2Var;
        boolean z3;
        et5 et5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = ft5Var.o;
        r06 r06Var2 = ft5Var.r;
        long j4 = ft5Var.k;
        ft5 ft5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        yg3 yg3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = yg3Var.e;
        if (ft5Var3 != null) {
            long j5 = ft5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = r06Var2.size() - ft5Var3.r.size()) == 0 ? !((size2 = ft5Var.s.size()) > (size3 = ft5Var3.s.size()) || (size2 == size3 && z4 && !ft5Var3.o)) : size <= 0))) {
                z = false;
                r06 r06Var3 = ft5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (ft5Var.p) {
                        j = ft5Var.h;
                        r06Var = r06Var2;
                    } else {
                        ft5 ft5Var4 = yg3Var.M;
                        j = ft5Var4 != null ? ft5Var4.h : 0L;
                        r06Var = r06Var2;
                        if (ft5Var3 != null) {
                            long j7 = ft5Var3.h;
                            long j8 = ft5Var3.k;
                            r06 r06Var4 = ft5Var3.r;
                            int size4 = r06Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            ct5 ct5Var = i2 < r06Var4.size() ? (ct5) r06Var4.get(i2) : null;
                            if (ct5Var != null) {
                                j3 = ct5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = ft5Var3.u;
                                }
                                long j9 = j;
                                if (ft5Var.i) {
                                    i = ft5Var.j;
                                } else {
                                    ft5 ft5Var5 = yg3Var.M;
                                    i = ft5Var5 != null ? ft5Var5.j : 0;
                                    if (ft5Var3 != null) {
                                        int i3 = (int) (j2 - ft5Var3.k);
                                        r06 r06Var5 = ft5Var3.r;
                                        ct5 ct5Var2 = i3 < r06Var5.size() ? (ct5) r06Var5.get(i3) : null;
                                        if (ct5Var2 != null) {
                                            i = (ft5Var3.j + ct5Var2.d) - ((ct5) r06Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                ft5Var2 = new ft5(ft5Var.d, ft5Var.a, ft5Var.b, ft5Var.e, ft5Var.g, j9, true, i, ft5Var.k, ft5Var.l, ft5Var.m, ft5Var.n, ft5Var.c, ft5Var.o, ft5Var.p, ft5Var.q, r06Var3, ft5Var.s, ft5Var.v, ft5Var.t, ft5Var.w, ft5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (ft5Var.i) {
                            }
                            r1 = 0;
                            ft5Var2 = new ft5(ft5Var.d, ft5Var.a, ft5Var.b, ft5Var.e, ft5Var.g, j92, true, i, ft5Var.k, ft5Var.l, ft5Var.m, ft5Var.n, ft5Var.c, ft5Var.o, ft5Var.p, ft5Var.q, r06Var3, ft5Var.s, ft5Var.v, ft5Var.t, ft5Var.w, ft5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (ft5Var.i) {
                    }
                    r1 = 0;
                    ft5Var2 = new ft5(ft5Var.d, ft5Var.a, ft5Var.b, ft5Var.e, ft5Var.g, j922, true, i, ft5Var.k, ft5Var.l, ft5Var.m, ft5Var.n, ft5Var.c, ft5Var.o, ft5Var.p, ft5Var.q, r06Var3, ft5Var.s, ft5Var.v, ft5Var.t, ft5Var.w, ft5Var.x);
                } else if (!z4) {
                    z2 = true;
                    r06Var = r06Var2;
                    j2 = j4;
                    ft5Var2 = ft5Var3;
                    r1 = 0;
                } else if (ft5Var3.o) {
                    r06Var = r06Var2;
                    j2 = j4;
                    ft5Var2 = ft5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    r06Var = r06Var2;
                    ft5Var2 = new ft5(ft5Var3.d, ft5Var3.a, ft5Var3.b, ft5Var3.e, ft5Var3.g, ft5Var3.h, ft5Var3.i, ft5Var3.j, ft5Var3.k, ft5Var3.l, ft5Var3.m, ft5Var3.n, ft5Var3.c, true, ft5Var3.p, ft5Var3.q, ft5Var3.r, ft5Var3.s, ft5Var3.v, ft5Var3.t, ft5Var3.w, ft5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = ft5Var2;
                Uri uri = this.a;
                if (ft5Var2 == ft5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(yg3Var.N)) {
                        yg3Var.L = uri;
                        yg3Var.N = r1;
                    }
                    if (uri.equals(yg3Var.L)) {
                        if (yg3Var.M == null) {
                            yg3Var.O = !ft5Var2.o;
                            yg3Var.P = ft5Var2.h;
                        }
                        yg3Var.M = ft5Var2;
                        yg3Var.r.v(ft5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((ot5) it.next()).a();
                    }
                } else if (!ft5Var2.o) {
                    long size5 = j2 + r06Var.size();
                    ft5 ft5Var6 = this.e;
                    if (size5 < ft5Var6.k) {
                        ep2Var = new ep2();
                        z3 = z2;
                    } else {
                        ep2Var = ((double) (elapsedRealtime - this.h)) > ((double) ufe.n0(ft5Var6.m)) * 3.5d ? new ep2() : r1;
                        z3 = false;
                    }
                    if (ep2Var != null) {
                        this.w = ep2Var;
                        re reVar = new re((Object) ep2Var, z2 ? 1 : 0, (byte) 6);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((ot5) it2.next()).b(uri, reVar, z3);
                        }
                    }
                }
                ft5 ft5Var7 = this.e;
                et5Var = ft5Var7.v;
                long j10 = ft5Var7.m;
                if (!et5Var.e) {
                    if (ft5Var7 == ft5Var3) {
                        long j11 = ft5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (ufe.n0(j6) + elapsedRealtime) - in6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(yg3Var.L) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (ft5Var7 == ft5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (ufe.n0(j6) + elapsedRealtime) - in6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        r06 r06Var32 = ft5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = ft5Var2;
        Uri uri2 = this.a;
        if (ft5Var2 == ft5Var3) {
        }
        ft5 ft5Var72 = this.e;
        et5Var = ft5Var72.v;
        long j102 = ft5Var72.m;
        if (!et5Var.e) {
        }
        j62 = j102;
        this.n = (ufe.n0(j62) + elapsedRealtime) - in6Var.f;
        if (this.e.o) {
        }
    }

    @Override // kn6
    public final void p(nn6 nn6Var, long j, long j2, boolean z) {
        yd8 yd8Var = (yd8) nn6Var;
        hn6 hn6Var = new hn6(yd8Var.a, yd8Var.b, j);
        kkb kkbVar = yd8Var.d;
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        in6 in6Var = new in6(hn6Var);
        yg3 yg3Var = this.y;
        yg3Var.c.getClass();
        yg3Var.f.p(in6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // kn6
    public final void v0(nn6 nn6Var, long j, long j2, int i) {
        yd8 yd8Var = (yd8) nn6Var;
        hn6 hn6Var = new hn6(yd8Var.a, yd8Var.b, j);
        if (i != 0) {
            kkb kkbVar = yd8Var.d;
            hn6Var.d = kkbVar.c;
            hn6Var.e = kkbVar.d;
            hn6Var.f = j2;
            hn6Var.g = kkbVar.b;
        }
        this.y.f.v(new in6(hn6Var), yd8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }
}
