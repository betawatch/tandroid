// default package

import android.content.Context;
import android.os.SystemClock;
import android.view.Choreographer;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class w9g {
    public long A;
    public int B;
    public long C;
    public final String a;
    public final String b;
    public final Context c;
    public rhf d;
    public z e;
    public fag f;
    public bag g;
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

    public w9g(Context context, String str, String str2) {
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
            zVar = new z(this.c, this.b, hag.d(this.l), null, null);
        } else {
            Context context = this.c;
            String str2 = this.b;
            if (str == null) {
                str = hag.d(this.l);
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
                zVar.d = new j9g(optJSONObject);
            } catch (Exception unused) {
                zVar.d = new j9g(null);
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
        cag.a.execute(new y9f(zVar, this.i, (byte) 12));
    }

    public final void b(int i, String str, long j) {
        z zVar = this.e;
        if (zVar != null) {
            j9g j9gVar = zVar.d;
            boolean z = i == 0;
            synchronized (j9gVar) {
                if (j9gVar.j && z) {
                    j9gVar.h = SystemClock.elapsedRealtime();
                }
                j9gVar.j = false;
                j9gVar.i = false;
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
        fag fagVar = zVar.N;
        if (fagVar == null || (((i = zVar.M) != 0 && Math.abs(fagVar.d - i) > 1) || !fagVar.a())) {
            zVar.K = true;
            zVar.c.g(zVar.v);
        }
    }

    public final fag d() {
        z zVar = this.e;
        fag fagVar = zVar == null ? null : zVar.N;
        if (fagVar != null && (this.f == null || zVar.B)) {
            return fagVar;
        }
        fag fagVar2 = this.f;
        return (fagVar2 == null || Math.abs(fagVar2.d - this.i) > 1) ? fagVar != null ? fagVar : this.f : this.f;
    }

    public final boolean e() {
        fag fagVar;
        z zVar = this.e;
        if (zVar == null || (fagVar = zVar.N) == null) {
            return false;
        }
        return fagVar.h || zVar.F;
    }

    public final boolean f() {
        z zVar;
        fag fagVar;
        if (this.q == this.p || (zVar = this.e) == null || (fagVar = zVar.N) == null) {
            return false;
        }
        if (!fagVar.h && !zVar.F) {
            return false;
        }
        this.q = this.p;
        if (this.d == null) {
            return true;
        }
        q9g.b();
        n9g g = q9g.g(this);
        if (g == null) {
            return true;
        }
        q9g.s(g);
        return true;
    }

    public final void g(String str) {
        if (this.d != null) {
            qe4.d("widget " + this.a + ": " + str);
        }
        bag bagVar = this.g;
        if (bagVar != null) {
            bagVar.a.d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(z zVar) {
        fag fagVar;
        n9g g;
        bag bagVar;
        if (zVar != this.e || (fagVar = zVar.N) == null) {
            return;
        }
        if (this.f == null || zVar.B) {
            this.f = null;
            this.j = fagVar.d;
            boolean z = fagVar.i;
            Object[] objArr = z != this.k;
            this.k = z;
            int max = Math.max(1, fagVar.e);
            boolean z2 = max != this.h;
            this.h = max;
            bag bagVar2 = this.g;
            if (bagVar2 != null) {
                aag aagVar = bagVar2.a;
                if (z2) {
                    aagVar.k();
                }
                aagVar.d();
            }
            if ((z2 || objArr != false) && this.d != null && (g = q9g.g(this)) != null && this.h > 0) {
                int e = q9g.e(this.j);
                int max2 = Math.max(50, Math.min(600, q9g.e(this.h)));
                boolean z3 = this.k;
                if (e > 0 && g.f == 0 && !g.k && !g.o && q9g.k(g.a()).a(e, max2, z3)) {
                    wi7 c0 = wi7.c0(g.b);
                    c0.a.b(new lg7(c0, g.c, g.d, e, max2, z3 ? 1 : 0, (byte) 2));
                }
                fq9 fq9Var = g.w;
                if (fq9Var != null) {
                    fq9Var.q0("frame off screen");
                }
            }
            if (!f() || z2 || (bagVar = this.g) == null) {
                return;
            }
            aag aagVar2 = bagVar.a;
            aagVar2.k();
            aagVar2.d();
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
        pm.h3(new v9g(this, b));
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
            fag d = d();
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
                    fag fagVar = zVar.O;
                    if (fagVar != null) {
                        fagVar.a.b();
                    }
                    zVar.O = null;
                    zVar.P = null;
                }
                long j = zVar.v;
                zVar.v = 0L;
                if (j != 0) {
                    cag.a.execute(new ys9(zVar, j, (byte) 13));
                }
            }
            this.e = null;
            if (this.z) {
                this.z = false;
                rhf rhfVar = this.d;
                if (rhfVar != null) {
                    rhfVar.getClass();
                    q9g.E();
                }
            }
        }
    }
}
