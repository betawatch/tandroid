// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y5a {
    public static y15 n0;
    public boolean A;
    public r5a B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public volatile boolean M;
    public long N;
    public long O;
    public final ArrayList P;
    public final ArrayList Q;
    public long R;
    public long S;
    public long T;
    public long U;
    public long V;
    public long W;
    public int X;
    public int Y;
    public int Z;
    public final Context a;
    public boolean a0;
    public final e36 b;
    public volatile u5a b0;
    public final File c;
    public volatile r4a c0;
    public final gk3 d;
    public volatile File d0;
    public final v5a e;
    public sd4 e0;
    public final y26 f;
    public final j5a f0;
    public final mj7 g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final r50 k0;
    public final x3a l;
    public int l0;
    public final c4a m;
    public int m0;
    public final c50 n;
    public final a4a o;
    public final w5a p;
    public final int q;
    public final t5a r;
    public final boolean s;
    public final char t;
    public r5a u;
    public r5a v;
    public s5a w;
    public t5a x;
    public float y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new o50((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new o50((byte) 8));

    public y5a(p5a p5aVar) {
        c4a c4aVar = new c4a();
        c4aVar.a = 0;
        c4aVar.c = (byte) 0;
        this.m = c4aVar;
        byte b = 1;
        this.l0 = 1;
        this.m0 = 1;
        this.y = 1.0f;
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.U = 1L;
        this.f0 = new j5a(this, b);
        this.g0 = new mj7(this, (byte) 22);
        qr8 qr8Var = new qr8((Object) this, (byte) 11);
        this.k0 = new r50(this, b);
        E();
        Context context = p5aVar.a;
        Context applicationContext = context.getApplicationContext();
        Context context2 = applicationContext == null ? context : applicationContext;
        this.a = context2;
        e36 e36Var = p5aVar.b;
        this.b = e36Var;
        File file = p5aVar.c;
        this.c = file == null ? context2.getCacheDir() : file;
        this.u = p5aVar.d;
        w5a w5aVar = p5aVar.e;
        this.p = w5aVar;
        int i = p5aVar.h;
        this.q = i;
        s5a s5aVar = p5aVar.f;
        t5a t5aVar = p5aVar.g;
        this.r = t5aVar;
        this.t = (char) 60000;
        boolean z = p5aVar.i;
        boolean z2 = p5aVar.j;
        this.s = z2;
        this.d = p5aVar.l;
        this.e = p5aVar.m;
        this.f = p5aVar.n;
        a4a a4aVar = new a4a();
        this.o = a4aVar;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) w5aVar.a);
        sb.append("x");
        rw2.w(sb, w5aVar.a, ", bitrate=", i, ", cameraMode=");
        sb.append(s5aVar);
        sb.append(", fps=");
        sb.append((int) t5aVar.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.u);
        sb.append(", maxDurationMs=60000");
        a4aVar.b(sb.toString());
        x3a x3aVar = new x3a(context2, e36Var, w5aVar, i, s5aVar, t5aVar, z, a4aVar, qr8Var);
        this.l = x3aVar;
        c50 c50Var = p5aVar.k ? new c50((byte) 3) : null;
        this.n = c50Var;
        if (c50Var != null) {
            x3aVar.q1 = c4aVar;
            x3aVar.r1 = c50Var;
        }
    }

    public static void E() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        ujd.b("RoundVideoSession must be used from the main thread");
    }

    public static long i(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public final void A() {
        E();
        int i = this.l0;
        if (i == 10) {
            if (this.K) {
                return;
            }
            m();
            return;
        }
        if (i == 7) {
            if (this.L) {
                return;
            }
            this.L = true;
            this.o.b("release deferred: output is still finishing");
            h();
            B();
            return;
        }
        if (i != 8) {
            b();
            return;
        }
        h();
        B();
        this.l.O();
        this.K = true;
        F(10);
        t("released");
        H();
    }

    public final void B() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        sd4 sd4Var = this.e0;
        if (sd4Var == null) {
            return;
        }
        sd4Var.p0(this.k0);
        this.e0.T0(this.b);
        this.e0.h1();
        this.e0 = null;
    }

    public final void C() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        sd4 sd4Var = this.e0;
        if (sd4Var == null) {
            return;
        }
        this.e0 = null;
        sd4Var.p0(this.k0);
        sd4Var.V(false);
        e36 e36Var = this.b;
        y15 y15Var = new y15((Object) e36Var, (Object) sd4Var, (byte) 11);
        y15 y15Var2 = n0;
        if (y15Var2 != null) {
            y15Var2.run();
        }
        n0 = y15Var;
        e36Var.postDelayed(y15Var, 1500L);
    }

    public final void D(File file, r4a r4aVar, long j, long j2, boolean z, int i) {
        long nanoTime = System.nanoTime();
        a4a a4aVar = this.o;
        StringBuilder o = g09.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(dd9.A(i));
        a4aVar.b(o.toString());
        k();
        p(this.b0, i);
        e(z);
        k();
        gf3 a = l4h.a(file, this.c0, j, j2, z, j(r4aVar));
        this.c0.g();
        c50 c50Var = this.n;
        if (c50Var != null) {
            c50Var.d(a.a * 1000, 1000 * j2);
        }
        long h = this.c0.h();
        a4a a4aVar2 = this.o;
        StringBuilder o2 = g09.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append((String) a.c);
        o2.append(", size=");
        o2.append(this.c0.a.length());
        o2.append(", elapsedMs=");
        o2.append(i(nanoTime));
        a4aVar2.b(o2.toString());
        k();
        d(this.b0, this.c0.a, h, z);
    }

    public final void F(int i) {
        int i2 = this.l0;
        this.l0 = i;
        this.o.b("state: " + dd9.B(i2) + " -> " + dd9.B(i) + ", durationMs=" + o());
        v();
    }

    public final void G(float f) {
        E();
        if (this.l0 != 3 || this.D) {
            return;
        }
        this.l.X(Math.max(0.0f, Math.min(1.0f, f)));
    }

    public final void H() {
        this.i.removeCallbacksAndMessages(null);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
        arrayList.clear();
        this.Q.clear();
        this.R = 0L;
        this.j.shutdown();
        this.k.shutdown();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I() {
        r5a r5aVar;
        if (this.B != null) {
            x3a x3aVar = this.l;
            if (x3aVar.n0 && !x3aVar.m0) {
                r5aVar = this.B;
                if (r5aVar != r5a.a) {
                    this.m0 = this.f != null ? 3 : 1;
                    return;
                } else if (r5aVar == this.v) {
                    this.m0 = this.h0 ? 2 : 1;
                    return;
                } else {
                    this.m0 = 2;
                    return;
                }
            }
        }
        r5aVar = this.v;
        if (r5aVar != r5a.a) {
        }
    }

    public final void J(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        Handler handler = this.i;
        mj7 mj7Var = this.g0;
        handler.removeCallbacks(mj7Var);
        if (z) {
            handler.post(mj7Var);
        }
        this.d.getClass();
        v();
    }

    public final void a() {
        r5a r5aVar = r5a.b;
        x3a x3aVar = this.l;
        r5a r5aVar2 = (this.B == null || !x3aVar.n0 || x3aVar.m0) ? this.v : this.B;
        byte b = 0;
        char c = 1;
        boolean z = this.z && this.m0 != 1;
        this.o.b("flash applied: enabled=" + z + ", target=" + r5aVar2 + ", active=" + this.v + ", type=" + dd9.z(this.m0));
        boolean z2 = z && r5aVar2 == r5a.a;
        if (this.C != z2) {
            this.C = z2;
            y26 y26Var = this.f;
            if (y26Var != null) {
                y26Var.a.setScreenFlashEnabled(z2);
            }
        }
        boolean z3 = z && r5aVar2 == r5aVar && r5aVar2 == this.v;
        Handler handler = x3aVar.n;
        if (x3aVar.V && handler != null) {
            handler.post(new m3a(x3aVar, z3, c == true ? 1 : 0));
        }
        boolean z4 = z && r5aVar2 == r5aVar && r5aVar2 != this.v;
        Handler handler2 = x3aVar.n;
        if (!x3aVar.V || handler2 == null) {
            return;
        }
        handler2.post(new m3a(x3aVar, z4, b));
    }

    public final boolean b() {
        E();
        int i = this.l0;
        if (i == 10 || i == 8) {
            return false;
        }
        this.o.b("cancel requested: state=".concat(dd9.B(this.l0)));
        c(3, true);
        h();
        C();
        F(10);
        if (!this.J && !this.l.b0()) {
            m();
            return true;
        }
        this.J = true;
        this.H = true;
        return true;
    }

    public final boolean c(int i, boolean z) {
        synchronized (this.g) {
            u5a u5aVar = this.b0;
            if (u5aVar != null && u5aVar.e && !z) {
                return false;
            }
            this.M = true;
            if (u5aVar != null && !u5aVar.d) {
                u5aVar.d = true;
                this.o.b("output generation invalidated: id=" + u5aVar.a + ", reason=" + dd9.A(i) + ", availableSize=" + u5aVar.c);
                this.k.execute(new i5a(this, u5aVar, i, (byte) 0));
            }
            return true;
        }
    }

    public final void d(u5a u5aVar, File file, long j, boolean z) {
        int j2 = this.c0.j();
        int i = this.c0.i();
        c50 c50Var = this.n;
        this.k.execute(new l5a(this, u5aVar, file, j, z, j2, i, c50Var == null ? null : c50Var.b(j2, i)));
    }

    public final void e(boolean z) {
        synchronized (this.g) {
            k();
            File g = g("round_video_");
            long j = this.U;
            this.U = 1 + j;
            u5a u5aVar = new u5a(j, g);
            this.b0 = u5aVar;
            this.c0 = new r4a(g, this.p.a, z, this.s, this.o, new m5a((Object) this, (Object) u5aVar, (byte) 0));
            c50 c50Var = this.n;
            if (c50Var != null) {
                c50Var.i();
                this.c0.g = this.n;
            }
            this.o.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + g.getName());
            this.k.execute(new dg9((Object) this, (Object) u5aVar, (Object) g, (byte) 13));
        }
    }

    public final void f() {
        try {
            File g = g("round_video_preview_");
            this.d0 = g;
            this.V = System.nanoTime();
            this.o.b("preview snapshot started: file=" + g.getName());
            this.j.execute(new dg9((Object) this, (Object) this.c0, (Object) g, (byte) 14));
        } catch (IOException e) {
            l(e);
        }
    }

    public final File g(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                yz.b(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            yz.b(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h() {
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        this.z = false;
        x3a x3aVar = this.l;
        x3aVar.X(0.0f);
        this.A = false;
        Handler handler = x3aVar.n;
        if (x3aVar.V && handler != null) {
            handler.post(new m3a(x3aVar, z, (byte) 1));
        }
        Handler handler2 = x3aVar.n;
        if (x3aVar.V && handler2 != null) {
            handler2.post(new m3a(x3aVar, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0));
        }
        if (this.C) {
            this.C = false;
            y26 y26Var = this.f;
            if (y26Var != null) {
                y26Var.a.setScreenFlashEnabled(false);
            }
        }
    }

    public final f5a j(r4a r4aVar) {
        byte b;
        synchronized (r4aVar) {
            b = r4aVar.u;
        }
        int j = r4aVar.j();
        int i = r4aVar.i();
        short s = this.p.a;
        int i2 = this.q;
        if (i > s) {
            i2 = (i2 * 3) / 2;
        }
        if (b <= 0) {
            b = this.r.a;
        }
        return new f5a(j, i, i2, b);
    }

    public final void k() {
        if (this.M) {
            av3.d("Round-video operation was cancelled");
        }
    }

    public final void l(Exception exc) {
        int i = this.l0;
        if (i == 9 || i == 10) {
            return;
        }
        this.o.a("fatal error in state=".concat(dd9.B(this.l0)), exc);
        if (c(4, false)) {
            h();
            B();
            this.i.removeCallbacks(this.f0);
            u5a u5aVar = this.b0;
            if (u5aVar != null) {
                this.k.execute(new i5a(this, u5aVar, exc));
            }
            F(9);
            t("error");
            s sVar = (s) this.d.b;
            sVar.S();
            lk4.g(exc, true);
            lmd lmdVar = sVar.c0;
            if (lmdVar != null) {
                lmdVar.d(true);
            }
            sVar.c0 = null;
            if (sVar.g0) {
                sVar.g0 = false;
                sVar.V = null;
            } else {
                MediaController.x().W(false);
                if (sVar.k0) {
                    sVar.H(6);
                } else {
                    q28.f(sVar.n).k(q28.o2, Integer.valueOf(sVar.r));
                }
                sVar.Q(false);
            }
            if (!this.J && !this.l.b0()) {
                m();
            } else {
                this.J = true;
                this.H = true;
            }
        }
    }

    public final void m() {
        if (this.K) {
            return;
        }
        this.K = true;
        t("cancelled");
        this.j.execute(new j5a(this, (byte) 0));
        this.l.O();
        H();
    }

    public final ArrayList n(long j) {
        E();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.P;
        int size = arrayList2.size();
        if (size != 0 && j > 0) {
            Bitmap[] bitmapArr = new Bitmap[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                long j2 = ((1000 * j) * i2) / size;
                while (true) {
                    int i3 = i + 1;
                    if (i3 >= size) {
                        break;
                    }
                    ArrayList arrayList3 = this.Q;
                    if (Math.abs(((Long) arrayList3.get(i3)).longValue() - j2) > Math.abs(((Long) arrayList3.get(i)).longValue() - j2)) {
                        break;
                    }
                    i = i3;
                }
                if (bitmapArr[i] == null) {
                    Bitmap bitmap = (Bitmap) arrayList2.get(i);
                    Bitmap copy = bitmap.isRecycled() ? null : bitmap.copy(Bitmap.Config.ARGB_8888, false);
                    bitmapArr[i] = copy;
                    if (copy == null) {
                        for (int i4 = 0; i4 < size; i4++) {
                            Bitmap bitmap2 = bitmapArr[i4];
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                            }
                        }
                        arrayList.clear();
                        return arrayList;
                    }
                    copy.setHasAlpha(false);
                }
                arrayList.add(bitmapArr[i]);
            }
        }
        return arrayList;
    }

    public final long o() {
        E();
        if (this.l0 != 3) {
            return this.N;
        }
        return Math.min(this.t, (SystemClock.elapsedRealtime() + this.N) - this.O);
    }

    public final void p(u5a u5aVar, int i) {
        synchronized (this.g) {
            if (u5aVar.d || u5aVar.e) {
                return;
            }
            u5aVar.d = true;
            this.o.b("output generation invalidated: id=" + u5aVar.a + ", reason=" + dd9.A(i) + ", availableSize=" + u5aVar.c);
            this.k.execute(new i5a(this, u5aVar, i, (byte) 1));
        }
    }

    public final boolean q() {
        n4a n4aVar = this.l.v;
        if (n4aVar != null) {
            return (((n4aVar.z0 != 0 && n4aVar.N0) || n4aVar.d0 != 0) && n4aVar.b2 >= 2) || SystemClock.elapsedRealtimeNanos() < n4aVar.b0;
        }
        return false;
    }

    public final boolean r() {
        int i = this.l0;
        return i == 7 || i == 8 || i == 9 || i == 10;
    }

    public final boolean s() {
        long j = this.W;
        if (j <= 0) {
            j = this.N;
        }
        return j > ((long) this.t) || this.S > 0 || this.T + 10 < j;
    }

    public final void t(String str) {
        if (this.a0) {
            return;
        }
        this.a0 = true;
        u5a u5aVar = this.b0;
        a4a a4aVar = this.o;
        StringBuilder p = g09.p("session summary: terminal=", str, ", state=");
        p.append(dd9.B(this.l0));
        p.append(", durationMs=");
        p.append(o());
        p.append(", pauses=");
        p.append(this.X);
        p.append(", resumes=");
        p.append(this.Y);
        p.append(", cameraSwitches=");
        p.append(this.Z);
        p.append(", facing=");
        p.append(this.v);
        p.append(", cameraMode=");
        p.append(this.w);
        p.append(", generation=");
        p.append(u5aVar == null ? 0L : u5aVar.a);
        p.append(", availableSize=");
        p.append(u5aVar != null ? u5aVar.c : 0L);
        a4aVar.b(p.toString());
    }

    public final void u() {
        r5a r5aVar = this.u;
        r5a r5aVar2 = this.v;
        int i = this.m0;
        float f = this.y;
        q5a q5aVar = new q5a(r5aVar, r5aVar2, i, f);
        s sVar = (s) this.d.b;
        sVar.b0 = q5aVar;
        sVar.c2.setMaxRatio(Math.min(10.0f, f));
        if (r5aVar2 != null) {
            pnf.g.b(r5aVar2);
        }
        if (sVar.y()) {
            sVar.b0();
        }
        sVar.a0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f8, code lost:
    
        if (r12 != r6.y0) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v() {
        int i;
        Bitmap bitmap;
        gk3 gk3Var = this.d;
        int i2 = this.l0;
        long j = this.N;
        long j2 = this.O;
        long j3 = this.t;
        boolean z = this.E;
        x5a x5aVar = new x5a(i2, j, j2, j3, z, this.D, this.z);
        s sVar = (s) gk3Var.b;
        x5a x5aVar2 = sVar.a0;
        int i3 = x5aVar2 == null ? 0 : x5aVar2.a;
        sVar.a0 = x5aVar;
        if (i3 == 3 && i2 != 3) {
            if (sVar.I.isAvailable()) {
                int i4 = sVar.J0;
                if (i4 > 0) {
                    int min = Math.min(i4, an.M(240.0f));
                    Bitmap bitmap2 = sVar.I.getBitmap(min, min);
                    if (bitmap2 != null) {
                        Bitmap bitmap3 = sVar.o2;
                        if (bitmap3 != null && !bitmap3.isRecycled()) {
                            sVar.o2.recycle();
                        }
                        sVar.o2 = bitmap2;
                        sVar.p2 = SystemClock.uptimeMillis();
                        bitmap = Bitmap.createScaledBitmap(bitmap2, q28.J2, q28.J2, true);
                    }
                } else {
                    bitmap = sVar.I.getBitmap(q28.J2, q28.J2);
                }
                if (bitmap != null) {
                    try {
                        if (bitmap.getWidth() != 0 && bitmap.getHeight() != 0 && bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) != 0) {
                            bitmap = sVar.k(bitmap);
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            Bitmap.Config config = Bitmap.Config.ARGB_8888;
                            Bitmap createBitmap = Bitmap.createBitmap(width, height, config);
                            Canvas canvas = new Canvas(createBitmap);
                            Paint paint = new Paint(2);
                            canvas.drawColor(-16777216);
                            canvas.save();
                            canvas.scale(1.4f, 1.4f, width / 2.0f, height / 2.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                            canvas.restore();
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                            if (createBitmap != bitmap) {
                                bitmap.recycle();
                                bitmap = createBitmap;
                            }
                            Utilities.stackBlurBitmap(bitmap, 15);
                            Bitmap bitmap4 = sVar.y0;
                            sVar.y0 = bitmap;
                            if (bitmap4 != null && bitmap4 != bitmap && !bitmap4.isRecycled()) {
                                bitmap4.recycle();
                            }
                            Bitmap copy = bitmap.copy(config, false);
                            if (copy != null) {
                                Utilities.e.b(new xm0(copy, (byte) 1));
                            }
                        }
                    } finally {
                        if (bitmap != sVar.y0) {
                            bitmap.recycle();
                        }
                    }
                }
            }
            ((s) gk3Var.b).m();
        }
        s sVar2 = (s) gk3Var.b;
        sVar2.z0 = Math.max(sVar2.z0, j);
        if (i2 == 6 || i2 == 2) {
            i = 3;
        } else {
            s sVar3 = (s) gk3Var.b;
            sVar3.O0 = false;
            i = 3;
            sVar3.x(i2 == 3);
        }
        s sVar4 = (s) gk3Var.b;
        if (i2 == i) {
            if (!sVar4.H0) {
                sVar4.H0 = true;
                q28.e().k(q28.l1, 512);
            }
            ((s) gk3Var.b).w();
            ((s) gk3Var.b).setRecordingUiFrameClockActive(true);
            ((s) gk3Var.b).d0();
            s sVar5 = (s) gk3Var.b;
            if (!sVar5.k0) {
                sVar5.k0 = true;
                q28.f(sVar5.n).k(q28.n2, Integer.valueOf(((s) gk3Var.b).r), Boolean.FALSE);
            }
        } else {
            sVar4.setRecordingUiFrameClockActive(false);
            s sVar6 = (s) gk3Var.b;
            if (!sVar6.O0) {
                sVar6.a(false);
            }
            ((s) gk3Var.b).y.setProgress(j / x5aVar.d);
        }
        if (i2 == 8 || i2 == 9 || i2 == 10) {
            ((s) gk3Var.b).m();
            ((s) gk3Var.b).S();
        }
        if ((i3 == 3 || i3 == 2) && i2 == 4) {
            ((s) gk3Var.b).H(2);
        }
        ((s) gk3Var.b).a0();
        ((s) gk3Var.b).e0(i2);
        if (i2 == 3) {
            ((s) gk3Var.b).b0();
            s sVar7 = (s) gk3Var.b;
            int i5 = sVar7.T1;
            if (i5 != 0 && !sVar7.W1) {
                y5a y5aVar = sVar7.V;
                float[][] fArr = b6a.c;
                float[] fArr2 = (float[]) fArr[i5].clone();
                x3a x3aVar = y5aVar.l;
                x3aVar.t1 = fArr2;
                n4a n4aVar = x3aVar.v;
                if (n4aVar != null) {
                    n4aVar.j0 = fArr2;
                }
                s sVar8 = (s) gk3Var.b;
                int i6 = sVar8.T1;
                sVar8.setShownShape(i6 == 0 ? null : (float[]) fArr[i6].clone());
            }
            s sVar9 = (s) gk3Var.b;
            sVar9.H1 = false;
            sVar9.I();
        }
        s sVar10 = (s) gk3Var.b;
        if (sVar10.e0 != null && !sVar10.f0) {
            an.h3(new x26(sVar10, (byte) 3));
        }
        if (!z || ((s) gk3Var.b).getWindowVisibility() == 0) {
            return;
        }
        an.h3(new x26((s) gk3Var.b, (byte) 4));
    }

    public final void w() {
        sd4 sd4Var;
        E();
        if (this.l0 != 5 || (sd4Var = this.e0) == null) {
            return;
        }
        sd4Var.V(false);
        J(false);
        this.e0.j();
        this.d.getClass();
    }

    public final void x() {
        E();
        if (this.l0 != 3) {
            return;
        }
        this.N = o();
        this.X++;
        this.o.b("pause requested: durationMs=" + this.N);
        h();
        this.i.removeCallbacks(this.f0);
        F(4);
        boolean b0 = this.l.b0();
        this.J = b0;
        if (b0) {
            return;
        }
        l(new IllegalStateException("Unable to stop the camera segment"));
    }

    public final boolean y() {
        E();
        int i = this.l0;
        if (i != 2 && i != 6) {
            return false;
        }
        this.o.b("pause requested while starting: state=".concat(dd9.B(this.l0)));
        this.I = true;
        return true;
    }

    public final void z() {
        sd4 sd4Var;
        E();
        if (this.l0 != 5 || (sd4Var = this.e0) == null) {
            return;
        }
        long j = sd4Var.j();
        long j2 = this.S;
        if (j < j2 || j >= this.T) {
            this.e0.l1(j2);
        }
        this.e0.V(true);
        J(true);
    }
}
