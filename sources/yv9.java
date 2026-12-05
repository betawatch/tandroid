// default package

import android.content.Context;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class yv9 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public volatile boolean I;
    public long J;
    public long K;
    public long L;
    public long M;
    public long O;
    public long P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public volatile uv9 U;
    public volatile su9 V;
    public volatile File W;
    public t84 X;
    public final jv9 Y;
    public final Context a;
    public final z30 a0;
    public final yu5 b;
    public final File c;
    public final yi4 d;
    public final vv9 e;
    public final x35 f;
    public final fu9 l;
    public final ju9 m;
    public final wv9 n;
    public final int o;
    public final tv9 p;
    public final boolean q;
    public final char r;
    public rv9 s;
    public rv9 t;
    public sv9 u;
    public tv9 v;
    public boolean x;
    public boolean y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new v30((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new v30((byte) 8));
    public int b0 = 1;
    public int c0 = 1;
    public float w = 1.0f;
    public long N = 1;
    public final k97 Z = new k97(this, 23);

    public yv9(pv9 pv9Var) {
        byte b = 1;
        this.Y = new jv9(this, b);
        mc9 mc9Var = new mc9((Object) this, (byte) 5);
        this.a0 = new z30(this, b);
        v();
        Context context = pv9Var.a;
        Context applicationContext = context.getApplicationContext();
        Context context2 = applicationContext == null ? context : applicationContext;
        this.a = context2;
        yu5 yu5Var = pv9Var.b;
        this.b = yu5Var;
        File file = pv9Var.c;
        this.c = file == null ? context2.getCacheDir() : file;
        this.s = pv9Var.d;
        wv9 wv9Var = pv9Var.e;
        this.n = wv9Var;
        int i = pv9Var.h;
        this.o = i;
        sv9 sv9Var = pv9Var.f;
        tv9 tv9Var = pv9Var.g;
        this.p = tv9Var;
        this.r = (char) 60000;
        boolean z = pv9Var.i;
        boolean z2 = pv9Var.j;
        this.q = z2;
        this.d = pv9Var.k;
        this.e = pv9Var.l;
        this.f = pv9Var.m;
        ju9 ju9Var = new ju9();
        this.m = ju9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) wv9Var.a);
        sb.append("x");
        zt2.v(sb, wv9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(sv9Var);
        sb.append(", fps=");
        sb.append((int) tv9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.s);
        sb.append(", maxDurationMs=60000");
        ju9Var.b(sb.toString());
        this.l = new fu9(context2, yu5Var, wv9Var, i, sv9Var, tv9Var, z, ju9Var, mc9Var);
    }

    public static long f(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        xob.c("RoundVideoSession must be used from the main thread");
    }

    public final boolean a() {
        v();
        int i = this.b0;
        if (i == 10 || i == 8) {
            return false;
        }
        this.m.b("cancel requested: state=".concat(io9.A(this.b0)));
        b(3, true);
        e();
        t();
        x(10);
        if (!this.F && !this.l.Y()) {
            i();
            return true;
        }
        this.F = true;
        this.D = true;
        return true;
    }

    public final boolean b(int i, boolean z) {
        synchronized (this.g) {
            uv9 uv9Var = this.U;
            if (uv9Var != null && uv9Var.e && !z) {
                return false;
            }
            this.I = true;
            if (uv9Var != null && !uv9Var.d) {
                uv9Var.d = true;
                this.m.b("output generation invalidated: id=" + uv9Var.a + ", reason=" + io9.z(i) + ", availableSize=" + uv9Var.c);
                this.k.execute(new iv9(this, uv9Var, i, (byte) 0));
            }
            return true;
        }
    }

    public final void c(boolean z) {
        synchronized (this.g) {
            g();
            File d = d("round_video_");
            long j = this.N;
            this.N = 1 + j;
            uv9 uv9Var = new uv9(j, d);
            this.U = uv9Var;
            this.V = new su9(d, this.n.a, z, this.q, this.m, new ue8((Object) this, (Object) uv9Var, (byte) 26));
            this.m.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + d.getName());
            this.k.execute(new ts9(this, uv9Var, d, (byte) 3));
        }
    }

    public final File d(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                jg.e(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            jg.e(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void e() {
        this.x = false;
        fu9 fu9Var = this.l;
        fu9Var.U(0.0f);
        fu9Var.T(false);
        w(false);
    }

    public final void g() {
        if (this.I) {
            zt3.d("Round-video operation was cancelled");
        }
    }

    public final void h(Exception exc) {
        int i = this.b0;
        if (i == 9 || i == 10) {
            return;
        }
        this.m.a("fatal error in state=".concat(io9.A(this.b0)), exc);
        if (b(4, false)) {
            e();
            t();
            this.i.removeCallbacks(this.Y);
            uv9 uv9Var = this.U;
            if (uv9Var != null) {
                this.k.execute(new iv9(this, uv9Var, exc));
            }
            x(9);
            m("error");
            r rVar = (r) this.d.b;
            rVar.x();
            ef4.g(exc, true);
            srb srbVar = rVar.U;
            if (srbVar != null) {
                srbVar.d(true);
            }
            rVar.U = null;
            if (rVar.b0) {
                rVar.b0 = false;
                rVar.Q = null;
            } else {
                MediaController.z().b0(false);
                if (rVar.i0) {
                    rVar.s(6);
                } else {
                    rt7.f(rVar.h).k(rt7.o2, Integer.valueOf(rVar.n));
                }
                rVar.w(false);
            }
            if (!this.F && !this.l.Y()) {
                i();
            } else {
                this.F = true;
                this.D = true;
            }
        }
    }

    public final void i() {
        if (this.G) {
            return;
        }
        this.G = true;
        m("cancelled");
        jv9 jv9Var = new jv9(this, (byte) 0);
        ExecutorService executorService = this.j;
        executorService.execute(jv9Var);
        this.l.L();
        this.i.removeCallbacksAndMessages(null);
        executorService.shutdown();
        this.k.shutdown();
    }

    public final long j() {
        v();
        if (this.b0 != 3) {
            return this.J;
        }
        return Math.min(this.r, (SystemClock.elapsedRealtime() + this.J) - this.K);
    }

    public final void k(uv9 uv9Var, int i) {
        synchronized (this.g) {
            if (uv9Var.d || uv9Var.e) {
                return;
            }
            uv9Var.d = true;
            this.m.b("output generation invalidated: id=" + uv9Var.a + ", reason=" + io9.z(i) + ", availableSize=" + uv9Var.c);
            this.k.execute(new iv9(this, uv9Var, i, (byte) 1));
        }
    }

    public final boolean l() {
        long j = this.P;
        if (j <= 0) {
            j = this.J;
        }
        return j > ((long) this.r) || this.L > 0 || this.M + 10 < j;
    }

    public final void m(String str) {
        if (this.T) {
            return;
        }
        this.T = true;
        uv9 uv9Var = this.U;
        ju9 ju9Var = this.m;
        StringBuilder p = xq8.p("session summary: terminal=", str, ", state=");
        p.append(io9.A(this.b0));
        p.append(", durationMs=");
        p.append(j());
        p.append(", pauses=");
        p.append(this.Q);
        p.append(", resumes=");
        p.append(this.R);
        p.append(", cameraSwitches=");
        p.append(this.S);
        p.append(", facing=");
        p.append(this.t);
        p.append(", cameraMode=");
        p.append(this.u);
        p.append(", generation=");
        p.append(uv9Var == null ? 0L : uv9Var.a);
        p.append(", availableSize=");
        p.append(uv9Var != null ? uv9Var.c : 0L);
        ju9Var.b(p.toString());
    }

    public final void n() {
        rv9 rv9Var = this.s;
        rv9 rv9Var2 = this.t;
        qv9 qv9Var = new qv9(rv9Var, rv9Var2, this.c0, this.w);
        r rVar = (r) this.d.b;
        rVar.T = qv9Var;
        if (rv9Var2 != null) {
            aqd.i.b(rv9Var2);
        }
        rVar.z();
    }

    public final void o() {
        int i = this.b0;
        long j = this.J;
        long j2 = this.K;
        long j3 = this.r;
        boolean z = this.A;
        xv9 xv9Var = new xv9(i, j, j2, j3, z, this.z, this.x);
        r rVar = (r) this.d.b;
        xv9 xv9Var2 = rVar.S;
        int i2 = rVar.h;
        int i3 = xv9Var2 == null ? 0 : xv9Var2.a;
        rVar.S = xv9Var;
        if (i3 == 3 && i != 3) {
            rVar.t(true);
        }
        rVar.x0 = Math.max(rVar.x0, j);
        if (i == 3) {
            if (!rVar.F0) {
                rVar.F0 = true;
                rt7.e().k(rt7.l1, 512);
            }
            rVar.o();
            rVar.setRecordingUiFrameClockActive(true);
            rVar.B();
            if (!rVar.i0) {
                rVar.i0 = true;
                rt7.f(i2).k(rt7.n2, Integer.valueOf(rVar.n), Boolean.FALSE);
            } else if (rVar.j0) {
                rVar.j0 = false;
                rt7.f(i2).k(rt7.r2, new Object[0]);
            }
        } else {
            rVar.setRecordingUiFrameClockActive(false);
            rVar.x.setProgress(j / xv9Var.d);
        }
        if (i == 8 || i == 9 || i == 10) {
            rVar.g();
            rVar.x();
        }
        if (i3 == 3 && i == 4) {
            rVar.s(2);
        }
        rVar.z();
        if (rVar.W != null && !rVar.a0) {
            pl.e3(new vu5(rVar, (byte) 1));
        }
        if (!z || rVar.getWindowVisibility() == 0) {
            return;
        }
        pl.e3(new vu5(rVar, (byte) 2));
    }

    public final void p() {
        t84 t84Var;
        v();
        if (this.b0 != 5 || (t84Var = this.X) == null) {
            return;
        }
        t84Var.V(false);
        z(false);
        this.X.k();
        this.d.getClass();
    }

    public final void q() {
        v();
        if (this.b0 != 3) {
            return;
        }
        this.J = j();
        this.Q++;
        this.m.b("pause requested: durationMs=" + this.J);
        e();
        this.i.removeCallbacks(this.Y);
        x(4);
        boolean Y = this.l.Y();
        this.F = Y;
        if (Y) {
            return;
        }
        h(new IllegalStateException("Unable to stop the camera segment"));
    }

    public final void r() {
        t84 t84Var;
        v();
        if (this.b0 != 5 || (t84Var = this.X) == null) {
            return;
        }
        long k = t84Var.k();
        long j = this.L;
        if (k < j || k >= this.M) {
            this.X.k1(j);
        }
        this.X.V(true);
        z(true);
    }

    public final void s() {
        v();
        int i = this.b0;
        if (i == 10) {
            if (this.G) {
                return;
            }
            i();
            return;
        }
        if (i == 7) {
            if (this.H) {
                return;
            }
            this.H = true;
            this.m.b("release deferred: output is still finishing");
            e();
            t();
            return;
        }
        if (i != 8) {
            a();
            return;
        }
        e();
        t();
        this.l.L();
        this.G = true;
        x(10);
        m("released");
        this.i.removeCallbacksAndMessages(null);
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void t() {
        this.i.removeCallbacks(this.Z);
        this.A = false;
        t84 t84Var = this.X;
        if (t84Var == null) {
            return;
        }
        t84Var.p0(this.a0);
        t84 t84Var2 = this.X;
        t84Var2.y1();
        yu5 yu5Var = this.b;
        if (yu5Var != null && yu5Var == t84Var2.X) {
            t84Var2.y1();
            t84Var2.i1();
            t84Var2.q1(null);
            t84Var2.f1(0, 0);
        }
        this.X.g1();
        this.X = null;
    }

    public final void u(File file, int i, long j, long j2, boolean z, int i2) {
        long nanoTime = System.nanoTime();
        ju9 ju9Var = this.m;
        StringBuilder o = xq8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(io9.z(i2));
        ju9Var.b(o.toString());
        g();
        k(this.U, i2);
        c(z);
        g();
        su9 su9Var = this.V;
        int i3 = i;
        short s = this.n.a;
        int i4 = this.o;
        if (i3 <= 0) {
            i3 = this.p.a;
        }
        hv9 a = l6f.a(file, su9Var, j, j2, z, new gv9(s, i4, i3));
        this.V.g();
        long h = this.V.h();
        ju9 ju9Var2 = this.m;
        StringBuilder o2 = xq8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append(a.c);
        o2.append(", size=");
        o2.append(this.V.a.length());
        o2.append(", elapsedMs=");
        o2.append(f(nanoTime));
        ju9Var2.b(o2.toString());
        g();
        this.k.execute(new nv9(this, this.U, this.V.a, h, z));
    }

    public final void w(boolean z) {
        if (this.y != z) {
            this.y = z;
            x35 x35Var = this.f;
            if (x35Var != null) {
                ((r) x35Var.b).setScreenFlashEnabled(z);
            }
        }
    }

    public final void x(int i) {
        int i2 = this.b0;
        this.b0 = i;
        this.m.b("state: " + io9.A(i2) + " -> " + io9.A(i) + ", durationMs=" + j());
        o();
    }

    public final void y(float f) {
        v();
        if (this.b0 != 3 || this.z) {
            return;
        }
        this.l.U(Math.max(0.0f, Math.min(1.0f, f)));
    }

    public final void z(boolean z) {
        if (this.A == z) {
            return;
        }
        this.A = z;
        Handler handler = this.i;
        k97 k97Var = this.Z;
        handler.removeCallbacks(k97Var);
        if (z) {
            handler.post(k97Var);
        }
        this.d.getClass();
        o();
    }
}
