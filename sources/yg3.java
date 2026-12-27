// default package

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yg3 implements kn6 {
    public static final df3 Q = new df3((byte) 19);
    public r06 H;
    public r06 I;
    public r06 J;
    public r06 K;
    public Uri L;
    public ft5 M;
    public Uri N;
    public boolean O;
    public final vv6 a;
    public final nt5 b;
    public final jgg c;
    public jr f;
    public fa7 h;
    public Handler n;
    public gt5 r;
    public pf3 s;
    public jt5 w;
    public wd8 x;
    public us5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long P = -9223372036854775807L;

    public yg3(vv6 vv6Var, jgg jggVar, nt5 nt5Var) {
        this.a = vv6Var;
        this.b = nt5Var;
        this.c = jggVar;
    }

    @Override // kn6
    public final void G(nn6 nn6Var, long j, long j2) {
        jt5 jt5Var;
        yd8 yd8Var = (yd8) nn6Var;
        kt5 kt5Var = (kt5) yd8Var.f;
        boolean z = kt5Var instanceof ft5;
        if (z) {
            String str = kt5Var.a;
            jt5 jt5Var2 = jt5.o;
            Uri parse = Uri.parse(str);
            ax4 ax4Var = new ax4();
            ax4Var.a = "0";
            ax4Var.r = ht7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new it5(parse, new bx4(ax4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            jt5Var = new jt5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            jt5Var = (jt5) kt5Var;
        }
        this.w = jt5Var;
        wm8 wm8Var = new wm8(jt5Var);
        try {
            wm8Var.d();
            this.H = (r06) wm8Var.f;
            this.I = wm8Var.c(1);
            this.J = wm8Var.c(2);
            this.K = wm8Var.c(3);
            si4 si4Var = this.w.n;
            if (si4Var != null) {
                vv6 vv6Var = this.a;
                xef xefVar = new xef((Object) this, (byte) 29);
                pf3 pf3Var = this.s;
                pf3Var.getClass();
                us5 us5Var = new us5(vv6Var, this, xefVar, pf3Var);
                this.y = us5Var;
                Uri uri = (Uri) si4Var.b;
                String str2 = (String) si4Var.c;
                jr jrVar = this.f;
                if (str2 != null) {
                    v2h.q(us5Var.h.contains(str2));
                    us5Var.l = str2;
                }
                us5Var.k = true;
                us5Var.c(-9223372036854775807L);
                q26 q26Var = us5Var.a;
                yo4 yo4Var = new yo4((Object) us5Var, (byte) 8);
                q26Var.e = uri;
                q26Var.f = yo4Var;
                q26Var.g = jrVar;
                q26Var.i = new tzb(new Handler(ufe.B(), null));
                q26Var.j = new fa7("SteeringManifestTracker");
                q26Var.a = true;
                q26Var.b();
            }
            this.L = ((qt5) this.H.get(0)).b();
            this.e.add(new vg3(this));
            a(this.H, true);
            a(this.I, false);
            a(this.J, false);
            a(this.K, false);
            hn6 hn6Var = new hn6(yd8Var.a, yd8Var.b, j);
            kkb kkbVar = yd8Var.d;
            hn6Var.d = kkbVar.c;
            hn6Var.e = kkbVar.d;
            hn6Var.f = j2;
            hn6Var.g = kkbVar.b;
            in6 in6Var = new in6(hn6Var);
            xg3 xg3Var = (xg3) this.d.get(this.L);
            xg3Var.getClass();
            if (z) {
                Uri uri2 = yd8Var.d.c;
                HashMap hashMap = xg3Var.b;
                v2h.q(hashMap.containsKey(uri2));
                wg3 wg3Var = (wg3) hashMap.get(uri2);
                wg3Var.getClass();
                wg3Var.d((ft5) kt5Var, in6Var);
            } else {
                xg3Var.e(this.L, false);
            }
            this.c.getClass();
            this.f.q(in6Var, 4);
        } catch (wd8 e) {
            this.x = e;
        }
    }

    @Override // kn6
    public final ln6 M0(nn6 nn6Var, long j, long j2, IOException iOException, int i) {
        long min;
        yd8 yd8Var = (yd8) nn6Var;
        hn6 hn6Var = new hn6(yd8Var.a, yd8Var.b, j);
        kkb kkbVar = yd8Var.d;
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        in6 in6Var = new in6(hn6Var);
        byte b = yd8Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            if (th == null) {
                min = Math.min((i - 1) * 1000, 5000);
                break;
            }
            if ((th instanceof wd8) || (th instanceof FileNotFoundException) || (th instanceof ku5) || (th instanceof pn6) || ((th instanceof gc3) && ((gc3) th).a == 2008)) {
                break;
            }
            th = th.getCause();
        }
        min = -9223372036854775807L;
        boolean z = min == -9223372036854775807L;
        this.f.t(in6Var, b, iOException, z);
        return z ? fa7.H : new ln6(0, min);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            qt5 qt5Var = (qt5) list.get(i);
            xg3 xg3Var = new xg3(this, qt5Var, z);
            xce it = d16.q(qt5Var.b.values()).iterator();
            while (it.hasNext()) {
                this.d.put((Uri) it.next(), xg3Var);
            }
        }
    }

    public final ft5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        xg3 xg3Var = (xg3) hashMap.get(uri);
        if (xg3Var == null) {
            return null;
        }
        ft5 b = xg3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            xg3 xg3Var2 = (xg3) hashMap.get(uri);
            xg3Var2.getClass();
            HashMap hashMap2 = xg3Var2.b;
            v2h.q(hashMap2.containsKey(uri));
            wg3 wg3Var = (wg3) hashMap2.get(uri);
            wg3Var.getClass();
            if (!wg3Var.x) {
                v2h.q(hashMap2.containsKey(uri));
                wg3 wg3Var2 = (wg3) hashMap2.get(uri);
                wg3Var2.getClass();
                wg3Var2.x = true;
                ft5 b2 = xg3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    xg3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final r06 c(int i) {
        if (i == 0) {
            return this.H;
        }
        if (i == 1) {
            return this.I;
        }
        if (i == 2) {
            return this.J;
        }
        if (i != 3) {
            return null;
        }
        return this.K;
    }

    public final Uri d(Uri uri) {
        bt5 bt5Var;
        ft5 ft5Var = this.M;
        if (ft5Var == null || !ft5Var.v.e || (bt5Var = (bt5) ft5Var.t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(bt5Var.b));
        int i = bt5Var.c;
        if (i != -1) {
            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
        }
        return buildUpon.build();
    }

    public final boolean e(long j, Uri uri) {
        xg3 xg3Var = (xg3) this.d.get(uri);
        if (xg3Var != null) {
            return xg3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(qt5 qt5Var, long j) {
        xg3 xg3Var = (xg3) this.d.get(qt5Var.b());
        if (xg3Var == null) {
            return false;
        }
        Iterator it = xg3Var.b.values().iterator();
        boolean z = true;
        while (it.hasNext()) {
            z &= j <= ((wg3) it.next()).r;
        }
        return z;
    }

    public final boolean g(Uri uri) {
        byte b;
        xg3 xg3Var = (xg3) this.d.get(uri);
        if (xg3Var == null) {
            return false;
        }
        HashMap hashMap = xg3Var.b;
        v2h.q(hashMap.containsKey(uri));
        wg3 wg3Var = (wg3) hashMap.get(uri);
        wg3Var.getClass();
        if (wg3Var.e == null) {
            return false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long max = Math.max(30000L, ufe.n0(wg3Var.e.u));
        ft5 ft5Var = wg3Var.e;
        return ft5Var.o || (b = ft5Var.d) == 2 || b == 1 || wg3Var.f + max > elapsedRealtime;
    }

    public final void h(Uri uri, boolean z) {
        if (uri.equals(this.L)) {
            return;
        }
        HashMap hashMap = this.d;
        xg3 xg3Var = (xg3) hashMap.get(uri);
        boolean z2 = false;
        if (xg3Var != null ? xg3Var.c : false) {
            ft5 ft5Var = this.M;
            if (ft5Var == null || !ft5Var.o) {
                xg3 xg3Var2 = (xg3) hashMap.get(uri);
                xg3Var2.getClass();
                ft5 b = xg3Var2.b(uri);
                if (b != null && b.o) {
                    z2 = true;
                }
                if (!z2 && z) {
                    xg3Var2.d(uri, d(uri));
                    this.N = uri;
                    return;
                }
                this.L = uri;
                if (!z2) {
                    xg3Var2.d(uri, d(uri));
                } else {
                    this.M = b;
                    this.r.v(b);
                }
            }
        }
    }

    public final void i(Uri uri) {
        xg3 xg3Var = (xg3) this.d.get(uri);
        if (xg3Var != null) {
            HashMap hashMap = xg3Var.b;
            v2h.q(hashMap.containsKey(uri));
            wg3 wg3Var = (wg3) hashMap.get(uri);
            wg3Var.getClass();
            wg3Var.c.b();
            IOException iOException = wg3Var.w;
            if (iOException != null) {
                throw iOException;
            }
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
        this.c.getClass();
        this.f.p(in6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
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
        this.f.v(new in6(hn6Var), yd8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }
}
