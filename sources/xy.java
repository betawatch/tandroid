// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class xy extends Dialog {
    public static final DecelerateInterpolator q0 = new DecelerateInterpolator(1.5f);
    public static final ya4 r0 = new ya4((byte) 0);
    public byte E;
    public Interpolator F;
    public boolean G;
    public final py H;
    public final qy I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public p1 O;
    public boolean P;
    public int Q;
    public DialogInterface.OnDismissListener R;
    public djc S;
    public wy T;
    public boolean U;
    public final oy V;
    public boolean W;
    public float X;
    public float Y;
    public TimeAnimator Z;
    public final stb a;
    public float a0;
    public final uy b;
    public int b0;
    public final View c;
    public int c0;
    public g22 d;
    public boolean d0;
    public final f25 e;
    public final oy e0;
    public final y9 f;
    public boolean f0;
    public int g0;
    public final boolean h;
    public int h0;
    public final Paint i0;
    public final Rect j0;
    public float k0;
    public float l0;
    public VelocityTracker m0;
    public final byte n;
    public int n0;
    public boolean o0;
    public final int[] p0;
    public final Drawable r;
    public final int s;
    public final int w;
    public x22 x;
    public AnimatorSet y;

    public xy(Context context, stb stbVar) {
        super(context, R.style.TransparentDialog);
        this.e = new f25();
        y9 y9Var = new y9(new oy(this, (byte) 0));
        this.f = y9Var;
        this.h = true;
        this.n = (byte) 51;
        this.F = k63.h;
        py pyVar = new py(this, new oy(this, (byte) 1), (byte) 0);
        this.H = pyVar;
        this.J = true;
        this.K = true;
        this.T = wy.j;
        this.V = new oy(this, (byte) 2);
        this.b0 = -1;
        this.e0 = new oy(this, (byte) 3);
        this.i0 = new Paint();
        this.j0 = new Rect();
        this.n0 = -1;
        this.p0 = new int[2];
        this.a = stbVar;
        Window window = getWindow();
        pl.T(window);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        Rect rect = new Rect();
        Drawable e = a10.e(context, R.drawable.sheet_shadow_round);
        this.r = e;
        e.setColorFilter(new PorterDuffColorFilter(wtb.v0(wtb.h5, stbVar), PorterDuff.Mode.MULTIPLY));
        e.getPadding(rect);
        this.w = rect.left;
        this.s = rect.top;
        uy uyVar = new uy(this, context);
        this.b = uyVar;
        this.c = new View(context);
        uyVar.setClipChildren(false);
        uyVar.setClipToPadding(false);
        if (i >= 30) {
            uyVar.setSystemUiVisibility(1792);
        } else {
            uyVar.setSystemUiVisibility(1280);
        }
        y9Var.setAlpha(0);
        m0 m0Var = new m0(this, (byte) 22);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(uyVar, m0Var);
        qy qyVar = new qy(this, uyVar);
        this.I = qyVar;
        pyVar.E = qyVar;
        pyVar.F = uyVar;
        qyVar.d.add(pyVar);
        pyVar.I = true;
    }

    public abstract void c();

    public void d() {
        try {
            super.dismiss();
        } catch (Exception e) {
            ve4.g(e, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ed  */
    @Override // android.app.Dialog, android.content.DialogInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dismiss() {
        long j;
        long j2;
        u31 u31Var;
        x22 x22Var;
        final q52 q52Var;
        TL_wallet.walletTransaction wallettransaction;
        if (this.N) {
            return;
        }
        final byte b = 1;
        this.N = true;
        final byte b2 = 0;
        this.P = false;
        DialogInterface.OnDismissListener onDismissListener = this.R;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        c();
        p();
        if (this.K && (q52Var = (x22Var = (x22) this).C1) != null && x22Var.H1 == q52Var) {
            final tr0 tr0Var = new tr0(x22Var, (byte) 5);
            int i = q52Var.J;
            j0d j0dVar = q52Var.g0;
            x22 x22Var2 = q52Var.d;
            AnimatorSet animatorSet = null;
            if (!q52Var.W && (wallettransaction = q52Var.a1) != null && q52Var.b1 == null && q52Var.c1 == null) {
                if (q52Var.d1) {
                    ywc ywcVar = new ywc();
                    ywcVar.setCurrentAccount(i);
                    e eVar = x22Var2.k1;
                    if (eVar != null && eVar.presentFragment(ywcVar, false, true)) {
                        w0d w0dVar = new w0d(x22Var2.b, x22Var2.d, j0dVar.getDiamondView(), ywcVar, q52Var.a1, new Runnable() { // from class: i52
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                tr0 tr0Var2 = tr0Var;
                                q52 q52Var2 = q52Var;
                                switch (b3) {
                                    case 0:
                                        if (!q52Var2.W) {
                                            tr0Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!q52Var2.W) {
                                            tr0Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, x22Var2);
                        q52Var.c1 = w0dVar;
                        animatorSet = w0dVar.m;
                    }
                } else if (wallettransaction.localMessageId != 0) {
                    fyc diamondView = j0dVar.getDiamondView();
                    if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f) {
                        e eVar2 = x22Var2.k1;
                        if (eVar2 instanceof cw1) {
                            cw1 cw1Var = (cw1) eVar2;
                            if (cw1Var.getCurrentAccount() == i) {
                                j = 0;
                                if (cw1Var.a() == q52Var.K.id && cw1Var.g4 == 0 && cw1Var.getFragmentView() != null && cw1Var.getFragmentView().isAttachedToWindow()) {
                                    txc txcVar = new txc(x22Var2.b, x22Var2.d, j0dVar.getDiamondView(), cw1Var, q52Var.a1, new Runnable() { // from class: i52
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            tr0 tr0Var2 = tr0Var;
                                            q52 q52Var2 = q52Var;
                                            switch (b3) {
                                                case 0:
                                                    if (!q52Var2.W) {
                                                        tr0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (!q52Var2.W) {
                                                        tr0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    }, x22Var2);
                                    q52Var.b1 = txcVar;
                                    animatorSet = txcVar.m;
                                }
                                if (animatorSet != null) {
                                    x22Var.y = animatorSet;
                                    x22Var.E = (byte) 2;
                                    j2 = j;
                                    u31Var = u31.x;
                                    if (u31Var == null && u31Var.m && u31Var.s) {
                                        if (j2 > j) {
                                            u31Var.c((long) (j2 * 0.6f), ah7.e1().getBoolean("view_animations", true));
                                            return;
                                        } else {
                                            u31Var.b();
                                            return;
                                        }
                                    }
                                    return;
                                }
                            }
                        }
                    }
                }
            }
            j = 0;
            if (animatorSet != null) {
            }
        } else {
            j = 0;
        }
        View view = this.b;
        if (view.findFocus() != null) {
            view = view.findFocus();
        }
        j(view);
        this.E = (byte) 2;
        this.y = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        g22 g22Var = this.d;
        if (g22Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(g22Var, (Property<g22, Float>) View.TRANSLATION_Y, pl.M(10.0f) + (g22Var != null ? g22Var.getMeasuredHeight() : 0)));
        }
        arrayList.add(ObjectAnimator.ofInt(this.f, go.d, 0));
        this.y.playTogether(arrayList);
        j2 = 250;
        this.y.setDuration(250L);
        this.y.setInterpolator(k63.g);
        this.y.addListener(new h0(this, (byte) 14));
        es7.e().k(es7.j1, 512);
        this.y.start();
        u31Var = u31.x;
        if (u31Var == null) {
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.N) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.k0 = motionEvent.getRawX();
            this.l0 = motionEvent.getRawY();
            this.n0 = motionEvent.getPointerId(0);
            this.o0 = false;
            VelocityTracker velocityTracker = this.m0;
            if (velocityTracker == null) {
                this.m0 = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
        } else if (actionMasked == 3) {
            this.o0 = true;
        } else if (actionMasked == 5) {
            this.n0 = motionEvent.getPointerId(motionEvent.getActionIndex());
        } else if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.n0) {
            this.n0 = motionEvent.getPointerId(motionEvent.getActionIndex() == 0 ? 1 : 0);
        }
        VelocityTracker velocityTracker2 = this.m0;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (this.b0 >= 0 && motionEvent.getActionMasked() == 1) {
            uy uyVar = this.b;
            float scaledTouchSlop = ViewConfiguration.get(uyVar.getContext()).getScaledTouchSlop();
            float rawX = motionEvent.getRawX() - this.k0;
            float rawY = motionEvent.getRawY() - this.l0;
            if ((rawY * rawY) + (rawX * rawX) <= scaledTouchSlop * scaledTouchSlop) {
                View findFocus = uyVar.findFocus();
                if (findFocus instanceof EditText) {
                    int[] iArr = this.p0;
                    findFocus.getLocationOnScreen(iArr);
                    float rawX2 = motionEvent.getRawX();
                    float rawY2 = motionEvent.getRawY();
                    if (rawX2 >= iArr[0] && rawX2 < findFocus.getWidth() + r1) {
                        if (rawY2 >= iArr[1] && rawY2 < findFocus.getHeight() + r1 && this.b0 >= 0) {
                            this.d0 = true;
                            oy oyVar = this.e0;
                            pl.r(oyVar);
                            pl.f3(oyVar, 400L);
                        }
                    }
                }
            }
        }
        return dispatchTouchEvent;
    }

    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.f.b;
        if (i <= 0 || f3 <= f || f4 <= f2 || pl.n0) {
            return;
        }
        Paint paint = this.i0;
        paint.setColor(-16777216);
        paint.setAlpha(i);
        canvas.drawRect(f, f2, f3, f4, paint);
    }

    public final void f() {
        pl.r(this.e0);
        this.b0 = -1;
        this.d0 = false;
    }

    public abstract boolean g(Rect rect);

    public abstract ArrayList h();

    public final boolean i(d9d d9dVar) {
        if (!this.L) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        a9d a9dVar = d9dVar.a;
        int i = a9dVar.f(8).d;
        gu5 g = a9dVar.g(2);
        gu5 f = a9dVar.f(519);
        return i > Math.max(Math.max(g.a, g.c), Math.max(g.d, Math.max(f.d, Math.max(f.a, f.c))));
    }

    public final void j(View view) {
        if (view != null) {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
                if (inputMethodManager == null || !inputMethodManager.isActive()) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 30 || this.T.g <= 0 || view.getWindowToken() != this.b.getWindowToken()) {
                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                    return;
                }
                boolean r = r(false);
                if (inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0, new sy(this, this.c0)) || !r) {
                    return;
                }
                t();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final boolean k() {
        if (this.W) {
            return true;
        }
        if (!this.L) {
            return false;
        }
        if (this.U) {
            return true;
        }
        qy qyVar = this.I;
        return qyVar != null && qyVar.c > 0;
    }

    public final boolean l() {
        return !m() && o();
    }

    public final boolean m() {
        return Math.min(this.g0, this.h0) >= pl.M(600.0f);
    }

    public final boolean n(float f, float f2) {
        g22 g22Var = this.d;
        if (g22Var == null) {
            return false;
        }
        if (!this.N && (this.O != null || this.P || this.E == 1)) {
            return false;
        }
        int left = g22Var.getLeft();
        int i = this.w;
        if (f >= left + i && f <= this.d.getRight() - i) {
            float y = this.d.getY();
            x22 x22Var = (x22) this;
            x22Var.T();
            if (f2 >= y + x22Var.f3.u) {
                return false;
            }
        }
        return true;
    }

    public final boolean o() {
        return this.g0 > this.h0;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        uy uyVar = this.b;
        setContentView(uyVar, layoutParams);
        if (wtb.w0(null, wtb.s8, true) == -1) {
            uyVar.setSystemUiVisibility(uyVar.getSystemUiVisibility() | TLObject.FLAG_13);
        }
        this.d.setVisibility(4);
        uyVar.addView(this.d, 0, sye.e(-1, -2, 80));
        View view = this.c;
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.setImportantForAccessibility(2);
        uyVar.addView(view, new FrameLayout.LayoutParams(0, 0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        pl.m(attributes);
        attributes.preferredRefreshRate = pl.s;
        window.setAttributes(attributes);
        x();
    }

    public abstract void q();

    public final boolean r(boolean z) {
        x22 x22Var;
        l22 l22Var;
        l22 l22Var2;
        if (Build.VERSION.SDK_INT >= 30 || this.b0 >= 0 || this.T.g <= 0 || !this.L || !(((l22Var = (x22Var = (x22) this).H1) == null || l22Var.b()) && ((l22Var2 = x22Var.I1) == null || l22Var2.b()))) {
            return false;
        }
        this.b0 = 0;
        this.c0++;
        this.d0 = false;
        w(false, true);
        long j = z ? 2500L : 400L;
        oy oyVar = this.e0;
        pl.r(oyVar);
        pl.f3(oyVar, j);
        if (x22Var.d == null) {
            return true;
        }
        l22 l22Var3 = x22Var.H1;
        if (l22Var3 == null || l22Var3.getImeMode() != 1) {
            x22Var.h1(false);
            return true;
        }
        x22Var.v3 = true;
        x22Var.d.requestLayout();
        return true;
    }

    public final void s() {
        this.T = wy.j;
        this.G = false;
        this.W = false;
        TimeAnimator timeAnimator = this.Z;
        if (timeAnimator != null) {
            this.Z = null;
            timeAnimator.cancel();
        }
        f();
        this.a0 = 0.0f;
        qy qyVar = this.I;
        if (qyVar != null) {
            qyVar.c = 0;
        }
        this.U = false;
        oy oyVar = this.V;
        uy uyVar = this.b;
        uyVar.removeCallbacks(oyVar);
        py pyVar = this.H;
        pl.r(pyVar.y);
        pyVar.s = (byte) 1;
        pyVar.w = 0;
        pyVar.x = 0;
        pyVar.H = 0;
        pyVar.G = 0;
        pyVar.r = null;
        pyVar.k(null, false);
        ((x22) this).Q0();
        if (uyVar.isAttachedToWindow()) {
            uyVar.requestApplyInsets();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (pl.M1(getContext())) {
            super.show();
            x();
            s();
            this.N = false;
            c();
            this.f.setAlpha(0);
            this.d.setTranslationY(Math.max(r0.getHeight(), this.b.getHeight()));
            p1 p1Var = this.O;
            if (p1Var != null) {
                pl.r(p1Var);
            }
            this.Q = 2;
            p1 p1Var2 = new p1(this, (byte) 3);
            this.O = p1Var2;
            pl.f3(p1Var2, 150L);
        }
    }

    public final void t() {
        if (this.b0 >= 0) {
            f();
            w(true, false);
            x22 x22Var = (x22) this;
            if (x22Var.d == null) {
                return;
            }
            l22 l22Var = x22Var.H1;
            if (l22Var == null || l22Var.getImeMode() != 1) {
                x22Var.h1(true);
            } else {
                x22Var.v3 = true;
                x22Var.d.requestLayout();
            }
        }
    }

    public final void u(boolean z, boolean z2) {
        boolean z3 = this.L;
        boolean z4 = false;
        if (z3 == z) {
            if (this.M == (z && z2)) {
                return;
            }
        }
        boolean z5 = z3 != z;
        this.L = z;
        if (z && z2) {
            z4 = true;
        }
        this.M = z4;
        x();
        if (z5) {
            this.b.requestApplyInsets();
        }
    }

    public final void v(View view) {
        if (view == null) {
            return;
        }
        if (this.b0 >= 0) {
            this.d0 = true;
            oy oyVar = this.e0;
            pl.r(oyVar);
            pl.f3(oyVar, 400L);
        }
        pl.G3(view);
    }

    public final void w(boolean z, boolean z2) {
        float f;
        this.W = false;
        TimeAnimator timeAnimator = this.Z;
        if (timeAnimator != null) {
            this.Z = null;
            timeAnimator.cancel();
        }
        this.W = true;
        this.X = this.a0;
        this.Y = 0.0f;
        final long j = z2 ? 32L : 0L;
        final long j2 = z2 ? 180L : z ? 200L : 160L;
        final Interpolator interpolator = z ? q0 : r0;
        if (Build.VERSION.SDK_INT >= 33) {
            f = ValueAnimator.getDurationScale();
        } else {
            Typeface typeface = pl.a;
            try {
                f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
            } catch (Exception unused) {
                f = 1.0f;
            }
        }
        final float f2 = (j + j2) * (f > 0.0f ? f : 1.0f);
        float f3 = f > 0.0f ? f * 34.0f : f2;
        TimeAnimator timeAnimator2 = new TimeAnimator();
        final float[] fArr = new float[1];
        final float f4 = f3;
        timeAnimator2.setTimeListener(new TimeAnimator.TimeListener(fArr, f2, f4, j, j2, interpolator) { // from class: ny
            public final /* synthetic */ float[] b;
            public final /* synthetic */ float c;
            public final /* synthetic */ float d;
            public final /* synthetic */ byte e;
            public final /* synthetic */ short f;
            public final /* synthetic */ Interpolator g;

            /* JADX WARN: Type inference failed for: r1v1, types: [byte, int] */
            /* JADX WARN: Type inference failed for: r1v2, types: [int, short] */
            {
                this.e = (int) j;
                this.f = (int) j2;
                this.g = interpolator;
            }

            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator3, long j3, long j4) {
                long j5 = this.e;
                long j6 = this.f;
                xy xyVar = xy.this;
                if (xyVar.Z != timeAnimator3) {
                    return;
                }
                float[] fArr2 = this.b;
                float min = Math.min(j4, this.d) + fArr2[0];
                float f5 = this.c;
                float min2 = Math.min(f5, min);
                fArr2[0] = min2;
                xyVar.Y = this.g.getInterpolation(yze.a((((min2 / f5) * (j5 + j6)) - j5) / j6, 0.0f, 1.0f));
                if (fArr2[0] >= f5) {
                    xyVar.Z = null;
                    xyVar.W = false;
                    timeAnimator3.cancel();
                }
                xyVar.q();
            }
        });
        this.Z = timeAnimator2;
        timeAnimator2.start();
    }

    public final void x() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i = (Build.VERSION.SDK_INT >= 30 || !this.L) ? 48 : 16;
            boolean z = this.L;
            if (z && this.M) {
                i |= 4;
            }
            int i2 = attributes.flags;
            int i3 = z ? (-131073) & i2 : 131072 | i2;
            if (attributes.softInputMode == i && i2 == i3) {
                return;
            }
            attributes.softInputMode = i;
            attributes.flags = i3;
            window.setAttributes(attributes);
        }
    }

    public void p() {
    }
}
