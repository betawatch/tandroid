// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.os.Looper;
import android.text.TextUtils;
import android.util.JsonReader;
import android.view.View;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class vj9 extends BitmapDrawable implements Animatable, dn0 {
    public static final AtomicInteger R0 = new AtomicInteger();
    public static final AtomicInteger S0 = new AtomicInteger();
    public static final ExecutorService T0 = Executors.newFixedThreadPool(4, new q50((byte) 5));
    public static final ExecutorService U0 = Executors.newFixedThreadPool(2, new q50((byte) 6));
    public static volatile qv3 V0;
    public final Runnable A0;
    public final Runnable B0;
    public Runnable C0;
    public fn0 D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public boolean H;
    public final Runnable H0;
    public boolean I;
    public int I0;
    public float J;
    public WeakReference J0;
    public final boolean K;
    public final hq9 K0;
    public WeakReference L;
    public RLottieNative L0;
    public int M;
    public int M0;
    public byte N;
    public volatile boolean N0;
    public byte O;
    public final go O0;
    public int P;
    public boolean P0;
    public int Q;
    public boolean Q0;
    public volatile boolean R;
    public n55 S;
    public Runnable T;
    public volatile Bitmap U;
    public volatile Bitmap V;
    public volatile Bitmap W;
    public boolean X;
    public CountDownLatch Y;
    public boolean Z;
    public boolean a;
    public boolean a0;
    public final int b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final int[] e;
    public int e0;
    public int f;
    public boolean f0;
    public final boolean g0;
    public boolean h;
    public float h0;
    public float i0;
    public boolean j0;
    public boolean k0;
    public final RectF l0;
    public volatile boolean m0;
    public int[] n;
    public volatile boolean n0;
    public volatile RLottieNative o0;
    public final boolean p0;
    public boolean q0;
    public int[] r;
    public boolean r0;
    public final HashMap s;
    public boolean s0;
    public final File t0;
    public final boolean u0;
    public Runnable v0;
    public final HashMap w;
    public final pt7 w0;
    public final HashMap x;
    public final Runnable x0;
    public HashMap y;
    public final Runnable y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vj9(File file, String str, int i, int i2, cn0 cn0Var, boolean z, int i3, boolean z2) {
        char c;
        int i4;
        RLottieNative a;
        JsonReader jsonReader;
        Throwable th;
        int[] iArr = new int[3];
        this.e = iArr;
        this.f = -1;
        this.s = new HashMap();
        this.w = new HashMap();
        HashMap hashMap = new HashMap();
        this.x = hashMap;
        this.H = false;
        this.I = true;
        this.J = 1.0f;
        this.O = (byte) 1;
        this.P = -1;
        this.h0 = 1.0f;
        this.i0 = 1.0f;
        this.l0 = new RectF();
        this.x0 = new n55(this, (byte) 2);
        this.y0 = new n55(this, (byte) 3);
        this.A0 = new n55(this, (byte) 4);
        this.B0 = new n55(this, (byte) 5);
        this.H0 = new n55(this, (byte) 6);
        this.K0 = new hq9(0, true);
        this.O0 = new go(this, (byte) 2);
        this.b = i;
        this.c = i2;
        this.f0 = z;
        this.K = z2;
        boolean z3 = cn0Var != null;
        this.u0 = z3;
        this.p0 = str == null && cn0Var != null && cn0Var.b;
        boolean z4 = cn0Var != null && cn0Var.c;
        this.g0 = z4;
        pt7 pt7Var = new pt7();
        this.w0 = pt7Var;
        pt7Var.e = file.getAbsoluteFile();
        pt7Var.c = str;
        pt7Var.d = null;
        pt7Var.a = i3;
        getPaint().setFlags(2);
        if (str == null) {
            this.t0 = file;
        }
        if (z3 && V0 == null) {
            k();
        }
        if (!z3) {
            this.o0 = RLottieNative.a(file.getAbsolutePath(), str, iArr, (int[]) pt7Var.d, i3, hashMap);
            if (this.o0 == null) {
                tk4.b("RLottieDrawable nativePtr == 0 " + file.getAbsolutePath() + " remove file");
                file.delete();
            }
            if (!this.f0 || iArr[1] >= 60) {
                return;
            }
            this.f0 = false;
            return;
        }
        if (z4) {
            return;
        }
        try {
            try {
                jsonReader = new JsonReader(new FileReader(file.getAbsoluteFile()));
            } catch (Exception e) {
                e = e;
                c = 1;
                tk4.g(e, false);
                String absolutePath = file.getAbsolutePath();
                pt7 pt7Var2 = this.w0;
                i4 = 60;
                a = RLottieNative.a(absolutePath, str, iArr, (int[]) pt7Var2.d, pt7Var2.a, this.x);
                if (a != null) {
                    a.d();
                }
                if (this.f0) {
                    this.f0 = false;
                }
                this.D0 = new fn0(file, this, cn0Var, i, i2, !z, i3);
            }
        } catch (Exception e2) {
            e = e2;
            tk4.g(e, false);
            String absolutePath2 = file.getAbsolutePath();
            pt7 pt7Var22 = this.w0;
            i4 = 60;
            a = RLottieNative.a(absolutePath2, str, iArr, (int[]) pt7Var22.d, pt7Var22.a, this.x);
            if (a != null) {
            }
            if (this.f0) {
            }
            this.D0 = new fn0(file, this, cn0Var, i, i2, !z, i3);
        }
        try {
            jsonReader.beginObject();
            double d = 0.0d;
            double d2 = 30.0d;
            double d3 = 0.0d;
            while (jsonReader.hasNext()) {
                try {
                    String nextName = jsonReader.nextName();
                    int hashCode = nextName.hashCode();
                    if (hashCode != 3276) {
                        if (hashCode != 3367) {
                            if (hashCode == 3553 && nextName.equals("op")) {
                                d = jsonReader.nextDouble();
                            }
                            jsonReader.skipValue();
                        } else if (nextName.equals("ip")) {
                            d3 = jsonReader.nextDouble();
                        } else {
                            jsonReader.skipValue();
                        }
                    } else if (nextName.equals("fr")) {
                        d2 = jsonReader.nextDouble();
                    } else {
                        jsonReader.skipValue();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c = 1;
                    try {
                        jsonReader.close();
                        throw th;
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                        throw th;
                    }
                }
            }
            jsonReader.endObject();
            jsonReader.close();
            c = 1;
            iArr[0] = (int) (d - d3);
            iArr[1] = (int) d2;
            i4 = 60;
            if (this.f0 && this.e[c] < i4) {
                this.f0 = false;
            }
            this.D0 = new fn0(file, this, cn0Var, i, i2, !z, i3);
        } catch (Throwable th4) {
            c = 1;
            th = th4;
        }
    }

    public static void k() {
        if (V0 != null) {
            return;
        }
        synchronized (vj9.class) {
            if (V0 == null) {
                V0 = new qv3("cache generator queue", true);
            }
        }
    }

    public final void A() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.U);
        arrayList.add(this.W);
        arrayList.add(this.V);
        this.V = null;
        this.U = null;
        this.W = null;
        cn.B2(arrayList);
        if (this.v0 != null) {
            this.v0 = null;
        }
    }

    public final void B(ImageReceiver imageReceiver) {
        this.K0.remove(imageReceiver);
        if (this.D0 == null || V0 == null || this.S == null) {
            return;
        }
        WeakReference weakReference = this.J0;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (this.K0.isEmpty() && getCallback() == null) {
            if (view == null || !view.isAttachedToWindow()) {
                if (this.S != null) {
                    V0.cancelRunnable(this.S);
                    fn0.d();
                    this.S = null;
                }
                this.z0 = false;
                this.F0 = false;
            }
        }
    }

    public final void C() {
        if (!this.d0 && !this.m0 && this.a0) {
            if (this.e0 <= 2) {
                this.e0 = 0;
            }
            this.R = false;
            this.b0 = false;
            if (!E()) {
                this.c0 = true;
            }
        }
        t();
    }

    public final boolean D(boolean z) {
        if (!z && ((this.O < 2 || this.Q == 0) && this.P < 0)) {
            return false;
        }
        this.Q = 0;
        this.O = (byte) 2;
        start();
        return true;
    }

    public final boolean E() {
        if (this.T != null || this.V != null || !f() || s() || this.Z || this.n0) {
            return false;
        }
        if (!this.m0 && (!this.a0 || this.b0)) {
            return false;
        }
        if (this.z0 && !this.G0) {
            return false;
        }
        if (!this.s.isEmpty()) {
            this.w.putAll(this.s);
            this.s.clear();
        }
        int[] iArr = this.n;
        if (iArr != null) {
            this.r = iArr;
            this.n = null;
        }
        Runnable runnable = this.H0;
        this.T = runnable;
        (this.f0 ? U0 : T0).execute(runnable);
        return true;
    }

    public final void F(boolean z) {
        this.a0 = true;
        E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G(int i) {
        if (this.O == 2 && i == 3 && this.e0 != 0) {
            return;
        }
        this.O = i;
    }

    public final void H() {
        J(85, false, false);
    }

    public final void I(int i) {
        J(i, true, false);
    }

    public final void J(int i, boolean z, boolean z2) {
        if (i < 0 || i > this.e[0]) {
            return;
        }
        if (this.e0 != i || z2) {
            this.e0 = i;
            this.R = false;
            this.b0 = false;
            if (this.q0) {
                this.r0 = true;
                if (this.T != null) {
                    this.s0 = true;
                }
            }
            if ((!z || z2) && this.X && this.V != null) {
                this.W = this.V;
                this.V = null;
                this.T = null;
                this.X = false;
            }
            if (!z && this.T == null) {
                this.Y = new CountDownLatch(1);
            }
            if (z2 && !this.m0) {
                this.m0 = true;
                g();
            }
            if (!E()) {
                this.c0 = true;
            } else if (!z) {
                try {
                    this.Y.await();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                this.Y = null;
            }
            invalidateSelf();
        }
    }

    public final void K(boolean z) {
        WeakReference weakReference;
        Runnable runnable;
        WeakReference weakReference2;
        this.W = this.U;
        this.U = this.V;
        this.V = null;
        this.P0 = false;
        if (this.N == 2 && (weakReference2 = this.L) != null && this.e0 - 1 >= this.M) {
            Runnable runnable2 = (Runnable) weakReference2.get();
            if (runnable2 != null) {
                runnable2.run();
            }
            this.L = null;
        }
        if (this.R || (this.P == 0 && this.O == 1)) {
            stop();
        }
        this.T = null;
        if (this.s0) {
            this.s0 = false;
        } else if (this.r0) {
            this.r0 = false;
        }
        this.b0 = true;
        this.X = false;
        if (z && this.c0) {
            this.b0 = false;
            this.c0 = false;
        }
        if (this.N == 0 && (weakReference = this.L) != null && this.e0 >= this.M && (runnable = (Runnable) weakReference.get()) != null) {
            runnable.run();
        }
        E();
    }

    public final boolean L(int i) {
        if (this.f == i || i > this.e[0]) {
            return false;
        }
        this.f = i;
        return true;
    }

    public final void M(int i, String str) {
        this.s.put(str, Integer.valueOf(i));
        C();
    }

    public final void N(View view) {
        this.J0 = new WeakReference(view);
    }

    public final void O(int i, Runnable runnable) {
        if (runnable != null) {
            this.L = new WeakReference(runnable);
            this.M = i;
        } else if (this.L != null) {
            this.L = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0009, code lost:
    
        if (r4 > 1.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(boolean z, float f) {
        float f2 = f >= 0.0f ? 1.0f : 0.0f;
        f = f2;
        J((int) (this.e[0] * f), z, false);
    }

    public final void Q(long j) {
        int i;
        int[] iArr = this.e;
        if (iArr[0] == 0 || (i = iArr[1]) == 0) {
            return;
        }
        J(Math.round(Math.max(0L, j) / (1000.0f / i)) % iArr[0], true, true);
    }

    public final void R(long j) {
        Integer num;
        this.M0 = 0;
        if (this.N0) {
            this.N0 = false;
            g();
        }
        boolean z = this.P0 || (!this.m0 && this.a0);
        if (!this.m0) {
            if ((this.c0 || (this.a0 && z)) && this.V != null) {
                K(true);
                return;
            }
            return;
        }
        if (this.U == null && this.V == null) {
            E();
            return;
        }
        if (this.V != null) {
            if (this.U == null || (z && !this.a)) {
                HashMap hashMap = this.y;
                if (hashMap != null && this.I && (num = (Integer) hashMap.get(Integer.valueOf(this.e0 - 1))) != null) {
                    try {
                        Activity activity = LaunchActivity.O1;
                        if (activity == null) {
                            activity = BubbleActivity.e0;
                        }
                        activity.getWindow().getDecorView().performHapticFeedback(num.intValue() == 1 ? 0 : 3, 2);
                    } catch (Exception unused) {
                    }
                }
                K(false);
            }
        }
    }

    @Override // dn0
    public final int a(Bitmap bitmap) {
        RLottieNative rLottieNative = this.L0;
        if (rLottieNative == null) {
            return -1;
        }
        int i = this.E0;
        if (i >= rLottieNative.a[0]) {
            return 0;
        }
        int i2 = this.f0 ? 2 : 1;
        if (rLottieNative.c(i, bitmap, true) == -5) {
            return -1;
        }
        this.E0 += i2;
        return 1;
    }

    @Override // dn0
    public final void b() {
        File file;
        pt7 pt7Var = this.w0;
        File file2 = (File) pt7Var.e;
        RLottieNative a = RLottieNative.a(file2 != null ? file2.toString() : null, pt7Var.c, this.g0 ? this.e : null, (int[]) pt7Var.d, pt7Var.a, this.x);
        this.L0 = a;
        this.E0 = 0;
        if (a != null || (file = this.t0) == null) {
            return;
        }
        file.delete();
    }

    @Override // dn0
    public final void c() {
        RLottieNative rLottieNative = this.L0;
        if (rLottieNative != null) {
            rLottieNative.d();
            this.L0 = null;
        }
    }

    public void d() {
        int i = this.f0 ? 2 : 1;
        int i2 = this.f;
        if (i2 >= 0 && this.h) {
            int i3 = this.e0;
            if (i3 > i2) {
                int i4 = i3 - i;
                if (i4 >= i2) {
                    this.e0 = i4;
                    this.R = false;
                    return;
                }
                this.R = true;
                Runnable runnable = this.v0;
                if (runnable != null) {
                    runnable.run();
                    this.v0 = null;
                    return;
                }
                return;
            }
            int i5 = i3 + i;
            if (i5 < i2) {
                this.e0 = i5;
                this.R = false;
                return;
            }
            this.R = true;
            Runnable runnable2 = this.v0;
            if (runnable2 != null) {
                runnable2.run();
                this.v0 = null;
                return;
            }
            return;
        }
        int i6 = this.e0 + i;
        if (i2 < 0) {
            i2 = this.e[0];
        }
        byte b = this.O;
        if (i6 < i2) {
            if (b == 3) {
                this.R = true;
                this.Q++;
                return;
            } else {
                this.e0 = i6;
                this.R = false;
                return;
            }
        }
        if (b == 1) {
            this.e0 = 0;
            this.R = false;
            if (this.H) {
                this.y = null;
                this.H = false;
            }
            int i7 = this.P;
            if (i7 > 0) {
                this.P = i7 - 1;
                return;
            }
            return;
        }
        if (b != 2) {
            this.R = true;
            Runnable runnable3 = this.v0;
            if (runnable3 != null) {
                runnable3.run();
                this.v0 = null;
                return;
            }
            return;
        }
        this.e0 = 0;
        this.R = true;
        this.Q++;
        if (this.H) {
            this.y = null;
            this.H = false;
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        m(canvas, null, 0L);
    }

    public int e() {
        if (this.n0) {
            return 3;
        }
        if (!f()) {
            return 2;
        }
        if (this.o0 != null || !this.d) {
            return 1;
        }
        String z2 = cn.z2(null, this.w0.b);
        if (TextUtils.isEmpty(z2)) {
            return 2;
        }
        this.o0 = RLottieNative.b(z2, this.e, (int[]) this.w0.d, this.x);
        this.d = false;
        return 1;
    }

    public final boolean f() {
        return this.u0 ? this.D0 != null || this.p0 : this.o0 != null || this.d;
    }

    public final void finalize() {
        try {
            y(false);
        } finally {
            super.finalize();
        }
    }

    public final void g() {
        n55 n55Var = new n55(this, (byte) 7);
        Typeface typeface = cn.a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            cn.g3(n55Var);
        } else {
            n55Var.run();
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.c;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return this.b;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    public final void h() {
        if (!this.m0 || this.N0) {
            if (this.Q0) {
                this.Q0 = false;
                this.M0 = 0;
                zl2.e().g(this.O0);
                return;
            }
            return;
        }
        if (this.Q0) {
            return;
        }
        int round = Math.round((this.e[1] / (this.f0 ? 2.0f : 1.0f)) * this.J);
        if (round > 0) {
            if (this.e[0] == 1 && this.N == 0) {
                return;
            }
            this.Q0 = true;
            this.M0 = 0;
            zl2.e().b(this.O0, round);
            t();
        }
    }

    public final void i() {
        if (this.S != null) {
            V0.cancelRunnable(this.S);
            fn0.d();
            this.S = null;
        }
        if (r() || this.V == null || this.T == null) {
            return;
        }
        this.T = null;
        this.V = null;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.m0;
    }

    public final void j() {
        if (this.d0) {
            this.d0 = false;
            if (!this.m0 && this.a0) {
                if (this.e0 <= 2) {
                    this.e0 = 0;
                }
                this.R = false;
                this.b0 = false;
                if (!E()) {
                    this.c0 = true;
                }
            }
            t();
        }
    }

    public void l() {
        if (this.Z) {
            i();
            if (this.T == null && this.S == null && this.o0 != null) {
                z(true);
            }
        }
        if ((this.o0 == null || this.p0) && this.D0 == null) {
            A();
            return;
        }
        this.X = true;
        if (!r()) {
            stop();
        }
        if (this.m0) {
            E();
        }
    }

    public final void m(Canvas canvas, Paint paint, long j) {
        if (!f() || this.Z) {
            return;
        }
        R(j);
        RectF rectF = this.l0;
        if (paint == null) {
            paint = getPaint();
        }
        if (paint.getAlpha() == 0 || this.r0 || this.U == null) {
            return;
        }
        rectF.set(getBounds());
        if (this.j0) {
            this.h0 = rectF.width() / this.b;
            this.i0 = rectF.height() / this.c;
            this.j0 = false;
            this.k0 = Math.abs(rectF.width() - ((float) this.b)) >= ((float) cn.M(1.0f)) || Math.abs(rectF.height() - ((float) this.c)) >= ((float) cn.M(1.0f));
        }
        if (!this.k0) {
            canvas.drawBitmap(this.U, rectF.left, rectF.top, paint);
            return;
        }
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        canvas.scale(this.h0, this.i0);
        canvas.drawBitmap(this.U, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    public final long n() {
        int[] iArr = this.e;
        return (long) ((iArr[0] / iArr[1]) * 1000.0f);
    }

    public final int o() {
        return this.e[0];
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.j0 = true;
    }

    public final float p() {
        return this.e0 / this.e[0];
    }

    public final boolean q() {
        if (this.n0) {
            return false;
        }
        return ((this.U == null && this.V == null) || this.r0) ? false : true;
    }

    public final boolean r() {
        if (!this.K0.isEmpty()) {
            return true;
        }
        WeakReference weakReference = this.J0;
        return ((weakReference == null || weakReference.get() == null) && getCallback() == null) ? false : true;
    }

    public boolean s() {
        return this.U != null && this.e[0] == 1;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (this.m0) {
            return;
        }
        if ((this.O < 2 || this.Q == 0) && this.f != this.e0) {
            this.m0 = true;
            this.N0 = false;
            if (this.q0) {
                this.r0 = true;
                if (this.T != null) {
                    this.s0 = true;
                }
            }
            E();
            t();
            g();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.m0 = false;
        g();
    }

    public final void t() {
        if (this.n0) {
            return;
        }
        Iterator it = this.K0.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
        WeakReference weakReference = this.J0;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null) {
            view.invalidate();
        }
        if (getCallback() != null) {
            invalidateSelf();
        }
    }

    public final boolean u() {
        return this.S != null;
    }

    public boolean v() {
        return true;
    }

    public final boolean w() {
        return this.e0 == this.e[0] - 1;
    }

    public int x(Bitmap bitmap, boolean z) {
        RLottieNative b;
        int c;
        fn0 fn0Var;
        RLottieNative rLottieNative = this.o0;
        if (rLottieNative != null) {
            try {
                if (!this.w.isEmpty() || this.r != null) {
                    this.x.putAll(this.w);
                    int[] iArr = this.r;
                    if (iArr != null) {
                        this.w0.d = (int[]) iArr.clone();
                    }
                    pt7 pt7Var = this.w0;
                    File file = (File) pt7Var.e;
                    if (file != null) {
                        String absolutePath = file.getAbsolutePath();
                        pt7 pt7Var2 = this.w0;
                        b = RLottieNative.a(absolutePath, pt7Var2.c, this.e, (int[]) pt7Var2.d, pt7Var2.a, this.x);
                    } else {
                        int i = pt7Var.b;
                        if (i == 0 || pt7Var.c != null) {
                            b = RLottieNative.b(pt7Var.c, this.e, (int[]) pt7Var.d, this.x);
                        } else {
                            String z2 = cn.z2(null, i);
                            if (!TextUtils.isEmpty(z2)) {
                                pt7 pt7Var3 = this.w0;
                                pt7Var3.c = z2;
                                b = RLottieNative.b(z2, this.e, (int[]) pt7Var3.d, this.x);
                            }
                        }
                    }
                    if (b != null) {
                        this.o0 = b;
                        rLottieNative.d();
                        this.w.clear();
                        this.r = null;
                    }
                }
            } catch (Exception unused) {
            }
        }
        RLottieNative rLottieNative2 = this.o0;
        int i2 = this.f0 ? 2 : 1;
        if (!this.u0 || (fn0Var = this.D0) == null) {
            c = rLottieNative2.c(this.e0, bitmap, z);
        } else {
            c = 0;
            try {
                c = fn0Var.g(this.e0 / i2, bitmap);
                if (!this.D0.h() && this.G0 && this.o0 != null) {
                    this.o0.d();
                    this.o0 = null;
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        fn0 fn0Var2 = this.D0;
        if (fn0Var2 != null && fn0Var2.h()) {
            if (!this.F0) {
                this.F0 = true;
                cn.g3(this.A0);
            }
            c = -1;
            if (this.G0) {
                if (this.o0 == null) {
                    String file2 = ((File) this.w0.e).toString();
                    pt7 pt7Var4 = this.w0;
                    this.o0 = RLottieNative.a(file2, pt7Var4.c, null, (int[]) pt7Var4.d, pt7Var4.a, this.x);
                }
                if (this.o0 != null) {
                    c = this.o0.c(this.e0, bitmap, z);
                }
            }
        }
        return c < 0 ? 2 : 1;
    }

    public void y(boolean z) {
        this.m0 = false;
        this.n0 = true;
        g();
        i();
        if (this.T != null || this.S != null || this.z0) {
            this.Z = true;
            return;
        }
        z(z);
        fn0 fn0Var = this.D0;
        if (fn0Var != null) {
            RandomAccessFile randomAccessFile = fn0Var.s;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                fn0Var.s = null;
            }
            fn0Var.r = true;
            this.D0 = null;
        }
        A();
    }

    public void z(boolean z) {
        RLottieNative rLottieNative = this.o0;
        this.o0 = null;
        if (rLottieNative != null) {
            h99 h99Var = new h99(rLottieNative, (byte) 13);
            if (z) {
                rv3.a(h99Var);
            } else {
                Utilities.e.b(h99Var);
            }
        }
    }

    public vj9(int i, int i2) {
        this.e = new int[3];
        this.f = -1;
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new HashMap();
        this.H = false;
        this.I = true;
        this.J = 1.0f;
        this.O = (byte) 1;
        this.P = -1;
        this.h0 = 1.0f;
        this.i0 = 1.0f;
        this.l0 = new RectF();
        this.x0 = new n55(this, (byte) 2);
        this.y0 = new n55(this, (byte) 3);
        this.A0 = new n55(this, (byte) 4);
        this.B0 = new n55(this, (byte) 5);
        this.H0 = new n55(this, (byte) 6);
        this.K0 = new hq9(0, true);
        this.O0 = new go(this, (byte) 2);
        this.b = i;
        this.c = i2;
        this.K = false;
    }

    public vj9(int i, int i2, int i3) {
        this(i, i2, i3, true, null);
    }

    public vj9(int i, int i2, int i3, boolean z, int[] iArr) {
        long j;
        this.e = new int[3];
        this.f = -1;
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new HashMap();
        boolean z2 = false;
        this.H = false;
        this.I = true;
        this.J = 1.0f;
        this.O = (byte) 1;
        this.P = -1;
        this.h0 = 1.0f;
        this.i0 = 1.0f;
        this.l0 = new RectF();
        this.x0 = new n55(this, (byte) 2);
        this.y0 = new n55(this, (byte) 3);
        this.A0 = new n55(this, (byte) 4);
        this.B0 = new n55(this, (byte) 5);
        this.H0 = new n55(this, (byte) 6);
        this.K0 = new hq9(0, true);
        this.O0 = new go(this, (byte) 2);
        this.b = i2;
        this.c = i3;
        this.O = (byte) 0;
        getPaint().setFlags(2);
        pt7 pt7Var = new pt7();
        this.w0 = pt7Var;
        pt7Var.d = iArr == null ? null : (int[]) iArr.clone();
        long[] jArr = tt9.a;
        int length = jArr.length - 1;
        int i4 = 0;
        while (true) {
            if (i4 > length) {
                j = -1;
                break;
            }
            int i5 = (i4 + length) >>> 1;
            j = jArr[i5];
            int i6 = (int) (j >>> 32);
            if (i6 >= i) {
                if (i6 <= i) {
                    break;
                } else {
                    length = i5 - 1;
                }
            } else {
                i4 = i5 + 1;
            }
        }
        if (j != -1) {
            this.d = true;
            this.w0.b = i;
            boolean z3 = (8388608 & j) != 0;
            this.K = z3;
            int[] iArr2 = this.e;
            iArr2[0] = (int) (8388607 & j);
            iArr2[1] = (int) ((j >>> 24) & 255);
            z2 = z3;
        } else {
            this.K = false;
            String z22 = cn.z2(null, i);
            if (TextUtils.isEmpty(z22)) {
                this.w0 = null;
                return;
            } else {
                pt7 pt7Var2 = this.w0;
                pt7Var2.c = z22;
                this.o0 = RLottieNative.b(z22, this.e, (int[]) pt7Var2.d, this.x);
            }
        }
        if (z2) {
            setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            F(true);
        }
    }
}
