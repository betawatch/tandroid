// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vn5 extends ri0 {
    public final ae3 i;
    public final zd3 j;
    public final lo7 k;
    public final fv3 l;
    public final d8i m;
    public final boolean n;
    public final boolean o;
    public final fe3 p;
    public final long q;
    public o07 r;
    public b1f s;
    public u07 t;

    static {
        v07.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vn5(u07 u07Var, zd3 zd3Var, ae3 ae3Var, lo7 lo7Var, fv3 fv3Var, d8i d8iVar, fe3 fe3Var, long j, boolean z, int i) {
        this.t = u07Var;
        this.r = u07Var.c;
        this.j = zd3Var;
        this.i = ae3Var;
        this.k = lo7Var;
        this.l = fv3Var;
        this.m = d8iVar;
        this.p = fe3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static pn5 u(fv5 fv5Var, long j) {
        pn5 pn5Var = null;
        for (int i = 0; i < fv5Var.size(); i++) {
            pn5 pn5Var2 = (pn5) fv5Var.get(i);
            if (pn5Var2.e > j) {
                break;
            }
            if (pn5Var2.x) {
                pn5Var = pn5Var2;
            }
        }
        return pn5Var;
    }

    @Override // ri0
    public final boolean a(u07 u07Var) {
        u07 i = i();
        p07 p07Var = i.b;
        p07Var.getClass();
        p07 p07Var2 = u07Var.b;
        return p07Var2 != null && p07Var2.a.equals(p07Var.a) && p07Var2.e.equals(p07Var.e) && Objects.equals(p07Var2.c, p07Var.c) && i.c.equals(u07Var.c);
    }

    @Override // ri0
    public final m17 c(h77 h77Var, cl2 cl2Var, long j) {
        wq b = b(h77Var);
        cv3 cv3Var = new cv3(this.d.c, 0, h77Var);
        b1f b1fVar = this.s;
        mq8 mq8Var = this.g;
        mq8Var.getClass();
        return new ln5(this.i, this.p, this.j, b1fVar, this.l, cv3Var, this.m, b, cl2Var, this.k, this.n, this.o ? 1 : 0, mq8Var);
    }

    @Override // ri0
    public final synchronized u07 i() {
        return this.t;
    }

    @Override // ri0
    public final void k() {
        fe3 fe3Var = this.p;
        d57 d57Var = fe3Var.h;
        if (d57Var != null) {
            d57Var.e();
        }
        u88 u88Var = fe3Var.x;
        if (u88Var != null) {
            throw u88Var;
        }
        Uri uri = fe3Var.L;
        if (uri != null) {
            fe3Var.j(uri);
        }
    }

    @Override // ri0
    public final void m(b1f b1fVar) {
        this.s = b1fVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        mq8 mq8Var = this.g;
        mq8Var.getClass();
        fv3 fv3Var = this.l;
        fv3Var.o(myLooper, mq8Var);
        fv3Var.a();
        wq b = b(null);
        p07 p07Var = i().b;
        p07Var.getClass();
        Uri uri = p07Var.a;
        uc3 uc3Var = this.h;
        uc3Var.getClass();
        Handler r = lbf.r(null);
        fe3 fe3Var = this.p;
        fe3Var.n = r;
        fe3Var.f = b;
        fe3Var.r = this;
        fe3Var.s = uc3Var;
        Map map = Collections.EMPTY_MAP;
        wyh.l(uri, "The uri must be set.");
        w88 w88Var = new w88(((g93) fe3Var.a.b).createDataSource(), new o93(uri, 1, null, map, 0L, -1L, null, 1), 4, fe3Var.b.c());
        wyh.q(fe3Var.h == null);
        d57 d57Var = new d57("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        fe3Var.h = d57Var;
        d57Var.q0(w88Var, fe3Var, fe3Var.c.f(w88Var.c));
    }

    @Override // ri0
    public final void q() {
        fe3 fe3Var = this.p;
        HashMap hashMap = fe3Var.d;
        fe3Var.L = null;
        fe3Var.M = null;
        fe3Var.w = null;
        jn5 jn5Var = fe3Var.y;
        if (jn5Var != null) {
            jn5Var.f();
        }
        fe3Var.H = null;
        fe3Var.I = null;
        fe3Var.J = null;
        fe3Var.K = null;
        fe3Var.x = null;
        fe3Var.P = -9223372036854775807L;
        fe3Var.h.Y(null);
        fe3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((ee3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((de3) it2.next()).c.Y(null);
            }
        }
        fe3Var.n.removeCallbacksAndMessages(null);
        fe3Var.n = null;
        fe3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // ri0
    public final synchronized void t(u07 u07Var) {
        this.t = u07Var;
    }

    public final void v(un5 un5Var) {
        long j;
        ewa ewaVar;
        long j2;
        long j3;
        long j4;
        boolean z = un5Var.p;
        boolean z2 = un5Var.g;
        fv5 fv5Var = un5Var.r;
        long j5 = un5Var.u;
        long j6 = un5Var.e;
        byte b = un5Var.d;
        long j7 = un5Var.h;
        long n0 = z ? lbf.n0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? n0 : -9223372036854775807L;
        fe3 fe3Var = this.p;
        fe3Var.w.getClass();
        yji yjiVar = new yji((byte) 21);
        if (fe3Var.O) {
            tn5 tn5Var = un5Var.v;
            long j9 = tn5Var.c;
            long j10 = tn5Var.d;
            long j11 = j7 - fe3Var.P;
            boolean z3 = un5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long X = un5Var.p ? lbf.X(lbf.G(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = lbf.X(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || un5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * un5Var.m : j10) + X;
            }
            long j14 = j5 + X;
            long k = lbf.k(j2, X, j14);
            o07 o07Var = i().c;
            boolean z4 = false;
            boolean z5 = o07Var.d == -3.4028235E38f && o07Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            n07 a = this.r.a();
            a.a = lbf.n0(k);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            o07 o07Var2 = new o07(a);
            this.r = o07Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - lbf.X(o07Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                pn5 u = u(un5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (fv5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    rn5 rn5Var = (rn5) fv5Var.get(lbf.d(fv5Var, Long.valueOf(j6), true));
                    pn5 u2 = u(rn5Var.y, j6);
                    j3 = u2 != null ? u2.e : rn5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && un5Var.f) {
                z4 = true;
            }
            ewaVar = new ewa(j8, n0, j12, un5Var.u, j11, j4, true, !z3, z4, yjiVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || fv5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((rn5) fv5Var.get(lbf.d(fv5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j15 = un5Var.u;
            ewaVar = new ewa(j8, n0, j15, j15, 0L, j, true, false, true, yjiVar, i(), null);
        }
        n(ewaVar);
    }
}
