// default package

import android.content.Context;
import android.os.SystemClock;
import android.view.Choreographer;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class wod {
    public long A;
    public int B;
    public long C;
    public final String a;
    public final String b;
    public final Context c;
    public kod d;
    public z e;
    public fpd f;
    public bpd g;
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

    public wod(Context context, String str, String str2) {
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
            zVar = new z(this.c, this.b, hpd.d(this.l), null, null);
        } else {
            Context context = this.c;
            String str2 = this.b;
            if (str == null) {
                str = hpd.d(this.l);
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
                zVar.d = new god(optJSONObject);
            } catch (Exception unused) {
                zVar.d = new god(null);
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
        cpd.a.execute(new byc(zVar, this.i, (byte) 9));
    }

    public final void b(int i, String str, long j) {
        z zVar = this.e;
        if (zVar != null) {
            god godVar = zVar.d;
            boolean z = i == 0;
            synchronized (godVar) {
                if (godVar.j && z) {
                    godVar.h = SystemClock.elapsedRealtime();
                }
                godVar.j = false;
                godVar.i = false;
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
        fpd fpdVar = zVar.N;
        if (fpdVar == null || (((i = zVar.M) != 0 && Math.abs(fpdVar.d - i) > 1) || !fpdVar.a())) {
            zVar.K = true;
            zVar.c.g(zVar.v);
        }
    }

    public final fpd d() {
        z zVar = this.e;
        fpd fpdVar = zVar == null ? null : zVar.N;
        if (fpdVar != null && (this.f == null || zVar.B)) {
            return fpdVar;
        }
        fpd fpdVar2 = this.f;
        return (fpdVar2 == null || Math.abs(fpdVar2.d - this.i) > 1) ? fpdVar != null ? fpdVar : this.f : this.f;
    }

    public final boolean e() {
        fpd fpdVar;
        z zVar = this.e;
        if (zVar == null || (fpdVar = zVar.N) == null) {
            return false;
        }
        return fpdVar.h || zVar.F;
    }

    public final boolean f() {
        z zVar;
        fpd fpdVar;
        if (this.q == this.p || (zVar = this.e) == null || (fpdVar = zVar.N) == null) {
            return false;
        }
        if (!fpdVar.h && !zVar.F) {
            return false;
        }
        this.q = this.p;
        if (this.d == null) {
            return true;
        }
        ood.b();
        lod g = ood.g(this);
        if (g == null) {
            return true;
        }
        ood.s(g);
        return true;
    }

    public final void g(String str) {
        if (this.d != null) {
            tk4.d("widget " + this.a + ": " + str);
        }
        bpd bpdVar = this.g;
        if (bpdVar != null) {
            bpdVar.a.h();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(z zVar) {
        fpd fpdVar;
        lod g;
        bpd bpdVar;
        if (zVar != this.e || (fpdVar = zVar.N) == null) {
            return;
        }
        if (this.f == null || zVar.B) {
            this.f = null;
            this.j = fpdVar.d;
            boolean z = fpdVar.i;
            Object[] objArr = z != this.k;
            this.k = z;
            int max = Math.max(1, fpdVar.e);
            boolean z2 = max != this.h;
            this.h = max;
            bpd bpdVar2 = this.g;
            if (bpdVar2 != null) {
                apd apdVar = bpdVar2.a;
                if (z2) {
                    apdVar.k();
                }
                apdVar.h();
            }
            if ((z2 || objArr != false) && this.d != null && (g = ood.g(this)) != null && this.h > 0) {
                int e = ood.e(this.j);
                int max2 = Math.max(50, Math.min(600, ood.e(this.h)));
                boolean z3 = this.k;
                if (e > 0 && g.f == 0 && !g.k && !g.o && ood.k(g.a()).a(e, max2, z3)) {
                    et7 a0 = et7.a0(g.b);
                    a0.a.b(new vq7(a0, g.c, g.d, e, max2, z3 ? 1 : 0, (byte) 2));
                }
                z3a z3aVar = g.w;
                if (z3aVar != null) {
                    z3aVar.q0("frame off screen");
                }
            }
            if (!f() || z2 || (bpdVar = this.g) == null) {
                return;
            }
            apd apdVar2 = bpdVar.a;
            apdVar2.k();
            apdVar2.h();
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
        cn.g3(new vod(this, b));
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
            fpd d = d();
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
                    fpd fpdVar = zVar.O;
                    if (fpdVar != null) {
                        fpdVar.a.b();
                    }
                    zVar.O = null;
                    zVar.P = null;
                }
                long j = zVar.v;
                zVar.v = 0L;
                if (j != 0) {
                    cpd.a.execute(new yx9(zVar, j, (byte) 14));
                }
            }
            this.e = null;
            if (this.z) {
                this.z = false;
                kod kodVar = this.d;
                if (kodVar != null) {
                    kodVar.getClass();
                    ood.E();
                }
            }
        }
    }
}
