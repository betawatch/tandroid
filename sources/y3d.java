// default package

import android.content.Context;
import android.os.SystemClock;
import android.view.Choreographer;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class y3d {
    public long A;
    public int B;
    public long C;
    public final String a;
    public final String b;
    public final Context c;
    public i7f d;
    public z e;
    public i4d f;
    public d4d g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public String r;
    public String s;
    public String t;
    public volatile String w;
    public boolean x;
    public boolean y;
    public boolean z;
    public String u = "{}";
    public String v = "{}";
    public boolean l = false;

    public y3d(Context context, String str, String str2) {
        this.c = context.getApplicationContext();
        this.a = str;
        this.b = str2;
    }

    public final void a() {
        z zVar;
        if (this.n || z.a()) {
            return;
        }
        this.n = true;
        z zVar2 = this.e;
        if (zVar2 != null) {
            zVar2.I = true;
            return;
        }
        String str = this.r;
        if (str == null && this.s == null && this.t == null) {
            zVar = new z(this.c, this.b, k4d.d(this.l), null, null);
        } else {
            Context context = this.c;
            String str2 = this.b;
            if (str == null) {
                str = k4d.d(this.l);
            }
            zVar = new z(context, str2, str, this.s, this.t);
        }
        String str3 = "{\"data\":" + this.u + ",\"context\":" + this.v + "}";
        boolean z = false;
        if (str3 != null) {
            zVar.j = str3;
            try {
                JSONObject optJSONObject = new JSONObject(str3).optJSONObject("context");
                zVar.e0 = optJSONObject != null && "profile".equals(optJSONObject.optString("surface"));
                zVar.d = new l3d(optJSONObject);
            } catch (Exception unused) {
                zVar.d = new l3d(null);
            }
        }
        zVar.f(this.w);
        zVar.z = this.A;
        zVar.R = this;
        zVar.T = this;
        if (this.m && !this.o) {
            z = true;
        }
        zVar.g(z);
        this.e = zVar;
        this.p++;
        e4d.a.execute(new fwc(zVar, this.i, (byte) 3));
    }

    public final void b(int i, String str, long j) {
        z zVar = this.e;
        if (zVar != null) {
            l3d l3dVar = zVar.d;
            boolean z = i == 0;
            synchronized (l3dVar) {
                if (l3dVar.j && z) {
                    l3dVar.h = SystemClock.elapsedRealtime();
                }
                l3dVar.j = false;
                l3dVar.i = false;
            }
            long j2 = zVar.v;
            if (zVar.A || j2 == 0) {
                return;
            }
            zVar.c.a(j2, j, i, str == null ? null : str.getBytes(StandardCharsets.UTF_8));
        }
    }

    public final void c() {
        int i;
        z zVar = this.e;
        if (zVar == null || zVar.A || zVar.v == 0 || zVar.K) {
            return;
        }
        i4d i4dVar = zVar.N;
        if (i4dVar == null || (((i = zVar.M) != 0 && Math.abs(i4dVar.d - i) > 1) || !i4dVar.a())) {
            zVar.K = true;
            zVar.c.g(zVar.v);
        }
    }

    public final i4d d() {
        z zVar = this.e;
        i4d i4dVar = zVar == null ? null : zVar.N;
        if (i4dVar != null && (this.f == null || zVar.B)) {
            return i4dVar;
        }
        i4d i4dVar2 = this.f;
        return (i4dVar2 == null || Math.abs(i4dVar2.d - this.i) > 1) ? i4dVar != null ? i4dVar : this.f : this.f;
    }

    public final boolean e() {
        i4d i4dVar;
        z zVar = this.e;
        if (zVar == null || (i4dVar = zVar.N) == null) {
            return false;
        }
        return i4dVar.h || zVar.F;
    }

    public final boolean f() {
        z zVar;
        i4d i4dVar;
        if (this.q == this.p || (zVar = this.e) == null || (i4dVar = zVar.N) == null) {
            return false;
        }
        if (!i4dVar.h && !zVar.F) {
            return false;
        }
        this.q = this.p;
        if (this.d == null) {
            return true;
        }
        r3d.b();
        o3d g = r3d.g(this);
        if (g == null) {
            return true;
        }
        r3d.s(g);
        return true;
    }

    public final void g(String str) {
        if (this.d != null) {
            fd4.d("widget " + this.a + ": " + str);
        }
        d4d d4dVar = this.g;
        if (d4dVar != null) {
            d4dVar.a.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(z zVar) {
        i4d i4dVar;
        o3d g;
        d4d d4dVar;
        if (zVar != this.e || (i4dVar = zVar.N) == null) {
            return;
        }
        if (this.f == null || zVar.B) {
            this.f = null;
            this.j = i4dVar.d;
            boolean z = i4dVar.i;
            Object[] objArr = z != this.k;
            this.k = z;
            int max = Math.max(1, i4dVar.e);
            boolean z2 = max != this.h;
            this.h = max;
            d4d d4dVar2 = this.g;
            if (d4dVar2 != null) {
                c4d c4dVar = d4dVar2.a;
                if (z2) {
                    c4dVar.i();
                }
                c4dVar.f();
            }
            if ((z2 || objArr != false) && this.d != null && (g = r3d.g(this)) != null && this.h > 0) {
                int e = r3d.e(this.j);
                int max2 = Math.max(50, Math.min(600, r3d.e(this.h)));
                boolean z3 = this.k;
                if (e > 0 && g.f == 0 && !g.k && !g.o && r3d.k(g.a()).a(e, max2, z3)) {
                    nh7 a0 = nh7.a0(g.b);
                    a0.a.c(new ef7(a0, g.c, g.d, e, max2, z3 ? 1 : 0, (byte) 2));
                }
                fp9 fp9Var = g.w;
                if (fp9Var != null) {
                    fp9Var.o0("frame off screen");
                }
            }
            if (!f() || z2 || (d4dVar = this.g) == null) {
                return;
            }
            c4d c4dVar2 = d4dVar.a;
            c4dVar2.i();
            c4dVar2.f();
        }
    }

    public final void i(String str) {
        if (str == null || str.equals(this.u)) {
            return;
        }
        this.u = str;
        z zVar = this.e;
        if (zVar != null) {
            long j = zVar.v;
            if (zVar.A || j == 0) {
                return;
            }
            zVar.c.c(j, str.getBytes(StandardCharsets.UTF_8));
        }
    }

    public final synchronized void j(float f, float f2, boolean z) {
        byte b = 0;
        boolean z2 = f > 0.0f;
        if (!z) {
            if (this.x && z2 == this.y) {
                return;
            }
        }
        this.x = z;
        this.y = z2;
        String format = String.format(Locale.US, "{\"top\":0,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":%.2f}", Float.valueOf(f), Float.valueOf(f2));
        if (format.equals(this.w)) {
            return;
        }
        this.w = format;
        hm.c3(new x3d(this, b));
    }

    public final void k(String str) {
        if (str == null || str.equals(this.r)) {
            return;
        }
        this.r = str;
        this.l = str.contains("\"dark\"");
        z zVar = this.e;
        if (zVar == null || zVar.A || str == null || str.equals(zVar.H)) {
            return;
        }
        zVar.H = str;
        str.contains("\"dark\"");
        long j = zVar.v;
        if (j != 0) {
            zVar.c.i(j, str.getBytes(StandardCharsets.UTF_8));
        }
    }

    public final void l(boolean z) {
        this.m = z;
        z zVar = this.e;
        if (zVar != null) {
            zVar.g(z && !this.o);
        }
    }

    public final void m(int i) {
        if (i <= 0 || i == this.i) {
            return;
        }
        this.i = i;
        z zVar = this.e;
        if (zVar == null || i <= 0 || i == zVar.M || zVar.A) {
            return;
        }
        zVar.M = i;
        long j = zVar.v;
        if (j != 0) {
            zVar.c.m(j, i / zVar.l);
        }
    }

    public final void n() {
        this.n = false;
        if (this.e != null) {
            i4d d = d();
            if (d != null) {
                this.f = d;
            }
            z zVar = this.e;
            if (!zVar.A) {
                zVar.A = true;
                zVar.R = null;
                zVar.a.removeCallbacks(zVar.W);
                zVar.a.removeCallbacks(zVar.V);
                zVar.a.removeCallbacks(zVar.X);
                zVar.a.removeCallbacks(zVar.b0);
                if (zVar.J) {
                    Choreographer.getInstance().removeFrameCallback(zVar.Y);
                }
                zVar.J = false;
                synchronized (zVar.s) {
                    i4d i4dVar = zVar.O;
                    if (i4dVar != null) {
                        i4dVar.a.b();
                    }
                    zVar.O = null;
                    zVar.P = null;
                }
                long j = zVar.v;
                zVar.v = 0L;
                if (j != 0) {
                    e4d.a.execute(new kta(zVar, j, (byte) 9));
                }
            }
            this.e = null;
            if (this.z) {
                this.z = false;
                i7f i7fVar = this.d;
                if (i7fVar != null) {
                    i7fVar.getClass();
                    r3d.F();
                }
            }
        }
    }
}
