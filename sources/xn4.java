// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.provider.Settings;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class xn4 {
    public static final ara W = new ara(new kk4((byte) 8), new kk4((byte) 9));
    public static final ara X = new ara(new kk4((byte) 10), new kk4((byte) 11));
    public int A;
    public int B;
    public float E;
    public float F;
    public tua G;
    public tua H;
    public w3a J;
    public boolean K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public boolean R;
    public final aj8 a;
    public final xi8 b;
    public final Activity c;
    public final boolean d;
    public WindowManager e;
    public boolean g;
    public boolean h;
    public boolean i;
    public wn4 j;
    public on4 k;
    public bj8 l;
    public View m;
    public ImageView n;
    public on4 o;
    public ImageView p;
    public vn4 q;
    public un4 r;
    public ScaleGestureDetector s;
    public uh4 t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public ValueAnimator y;
    public boolean z;
    public final WindowManager.LayoutParams f = new WindowManager.LayoutParams();
    public float C = 1.0f;
    public float D = 1.4f;
    public final vjc I = new vjc(false);
    public final float[] S = new float[2];
    public final mn4 T = new mn4(this, 2);
    public final pn4 U = new pn4(this, 0 == true ? 1 : 0);
    public final pn4 V = new pn4(this, 1);

    /* JADX WARN: Multi-variable type inference failed */
    public xn4(aj8 aj8Var, Activity activity) {
        this.a = aj8Var;
        xi8 xi8Var = aj8Var.a;
        this.b = xi8Var;
        this.c = activity;
        this.d = xi8Var.O() == 1;
    }

    public static float e(float f, float f2) {
        return aze.a(f, n(), (gl.q.y - f2) - n());
    }

    public static int j(float f) {
        Point point = gl.q;
        return (int) (Math.min(point.x, point.y) * (f >= 1.0f ? 0.35f : 0.6f));
    }

    public static void k(RectF rectF, int i, int i2) {
        float f = (i <= 0 || i2 <= 0) ? 0.5625f : i2 / i;
        SharedPreferences sharedPreferences = tn4.b(false).a;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        float p = f3 != -1.0f ? p(f3, j) : (gl.q.x - j) - n();
        float e = (f4 != -1.0f ? e(f4, j2) : n()) + gl.m;
        rectF.set(p, e, j + p, j2 + e);
    }

    public static float n() {
        return gl.M(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = gl.q.x;
        return f3 >= ((float) i) / 2.0f ? (i - f2) - n() : n();
    }

    public final void a() {
        if (this.h) {
            return;
        }
        boolean z = !this.d && this.b.B() && Settings.canDrawOverlays(this.c);
        this.g = z;
        this.e = (WindowManager) (z ? a.b : this.c).getSystemService("window");
        WindowManager.LayoutParams layoutParams = this.f;
        layoutParams.token = null;
        layoutParams.gravity = 51;
        layoutParams.format = -3;
        if (this.g) {
            layoutParams.type = Build.VERSION.SDK_INT >= 26 ? 2038 : 2002;
        } else {
            layoutParams.type = 2;
        }
        boolean u = this.b.u();
        this.i = u;
        WindowManager.LayoutParams layoutParams2 = this.f;
        layoutParams2.flags = 520;
        if (u) {
            layoutParams2.flags = 8712;
        }
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.width = this.A;
        layoutParams2.height = this.B;
        layoutParams2.x = (int) this.E;
        layoutParams2.y = (int) this.F;
        try {
            gl.t3(this.e, this.j, layoutParams2);
            this.e.addView(this.j, this.f);
            this.h = true;
            ld3.e("floating window added, overlay=" + this.g);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final boolean b() {
        return (this.N || this.K || this.u || this.s.isInProgress() || !this.R) ? false : true;
    }

    public final boolean c() {
        xi8 xi8Var = this.b;
        if (xi8Var.B0()) {
            return xi8Var.k() != -9223372036854775807L && xi8Var.getDuration() >= 15000;
        }
        return false;
    }

    public final void d() {
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.z) {
            gl.r(this.V);
            this.z = false;
        }
        gl.r(this.U);
        gl.r(this.T);
        un4 un4Var = this.r;
        if (un4Var != null) {
            un4Var.removeCallbacks(un4Var.b);
        }
        this.R = false;
        this.u = false;
        this.w = null;
        this.b.Q();
    }

    public final void f(a78 a78Var) {
        m();
        bj8 bj8Var = this.l;
        this.l = null;
        if (bj8Var != null) {
            gl.C2(bj8Var);
        }
        View view = this.m;
        if (view != null) {
            gl.C2(view);
            this.m = null;
        }
        a78Var.run();
        if (bj8Var != null) {
            SurfaceTexture surfaceTexture = bj8Var.a;
            bj8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        wn4 wn4Var = this.j;
        if (wn4Var == null || !wn4Var.isAttachedToWindow()) {
            float f = this.E;
            float f2 = this.F + gl.m;
            rectF.set(f, f2, this.A + f, this.B + f2);
        } else {
            int[] iArr = new int[2];
            this.j.getLocationOnScreen(iArr);
            rectF.set(iArr[0], iArr[1], r1 + this.A, r0 + this.B);
        }
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.E), (this.E + this.A) - gl.q.x);
    }

    public final int i() {
        xi8 xi8Var = this.b;
        int R = xi8Var.R();
        int n0 = xi8Var.n0();
        return j((R <= 0 || n0 <= 0) ? 0.5625f : n0 / R);
    }

    public final void l() {
        if (this.b.g()) {
            this.K = false;
        }
        u();
        s();
        t();
        un4 un4Var = this.r;
        if (un4Var != null) {
            un4Var.invalidate();
        }
    }

    public final void m() {
        if (this.h) {
            this.h = false;
            try {
                this.e.removeViewImmediate(this.j);
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    public final void o() {
        this.O = true;
        d();
        this.G.d();
        this.H.d();
        float f = this.E;
        int i = this.A;
        float f2 = (i / 2.0f) + f;
        float f3 = gl.q.x;
        if (f2 < f3 / 2.0f) {
            f3 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f3);
        ofFloat.addUpdateListener(new en1(this, this.j.getAlpha(), (byte) 5));
        ofFloat.addListener(new qn4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(q53.f);
        ofFloat.start();
    }

    public final void q(boolean z) {
        if (this.o == null) {
            return;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
        this.y = duration;
        duration.setInterpolator(q53.f);
        this.y.addUpdateListener(new dh4((Object) this, (byte) 6));
        this.y.addListener(new qn4(this, (byte) 1));
        this.y.start();
    }

    public final void r() {
        xi8 xi8Var = this.b;
        if (xi8Var.g()) {
            xi8Var.b();
        } else {
            if (this.K) {
                xi8Var.d(0L);
                this.K = false;
            }
            xi8Var.j();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.p == null) {
            return;
        }
        pn4 pn4Var = this.U;
        gl.r(pn4Var);
        if (this.b.g()) {
            this.p.setImageResource(R.drawable.pip_pause_large);
            gl.e3(pn4Var, 500L);
            return;
        }
        boolean z = this.K;
        ImageView imageView = this.p;
        if (z) {
            imageView.setImageResource(R.drawable.pip_replay_large);
        } else {
            imageView.setImageResource(R.drawable.pip_play_large);
        }
    }

    public final void t() {
        if (this.q == null || this.K) {
            return;
        }
        xi8 xi8Var = this.b;
        long duration = xi8Var.getDuration();
        if (duration > 0) {
            this.L = xi8Var.k() / duration;
        }
        this.M = Math.max(this.M, xi8Var.o0());
        this.q.invalidate();
    }

    public final void u() {
        if (this.h) {
            boolean u = this.b.u();
            boolean z = this.i;
            if (u != z) {
                this.i = !z;
                WindowManager.LayoutParams layoutParams = this.f;
                if (z) {
                    layoutParams.flags &= -8193;
                } else {
                    layoutParams.flags |= TLObject.FLAG_13;
                }
                v();
            }
        }
    }

    public final void v() {
        if (this.h) {
            try {
                this.e.updateViewLayout(this.j, this.f);
            } catch (IllegalArgumentException unused) {
                tua tuaVar = this.G;
                if (tuaVar != null) {
                    tuaVar.d();
                    this.H.d();
                }
            }
        }
    }
}
