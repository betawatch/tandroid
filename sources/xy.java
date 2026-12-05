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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class xy extends Dialog {
    public static final DecelerateInterpolator q0 = new DecelerateInterpolator(1.5f);
    public static final xa4 r0 = new xa4((byte) 0);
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
    public skc S;
    public wy T;
    public boolean U;
    public final oy V;
    public boolean W;
    public float X;
    public float Y;
    public TimeAnimator Z;
    public final hvb a;
    public float a0;
    public final uy b;
    public int b0;
    public final View c;
    public int c0;
    public f22 d;
    public boolean d0;
    public final n25 e;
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
    public w22 x;
    public AnimatorSet y;

    public xy(Context context, hvb hvbVar) {
        super(context, R.style.TransparentDialog);
        this.e = new n25();
        y9 y9Var = new y9(new oy(this, (byte) 0));
        this.f = y9Var;
        this.h = true;
        this.n = (byte) 51;
        this.F = j63.h;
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
        this.a = hvbVar;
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
        e.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.h5, hvbVar), PorterDuff.Mode.MULTIPLY));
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
        WeakHashMap weakHashMap = zoc.a;
        roc.i(uyVar, m0Var);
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
            ef4.g(e, false);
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
        w22 w22Var;
        final p52 p52Var;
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
        if (this.K && (p52Var = (w22Var = (w22) this).C1) != null && w22Var.H1 == p52Var) {
            final tr0 tr0Var = new tr0(w22Var, (byte) 5);
            int i = p52Var.J;
            w1d w1dVar = p52Var.g0;
            w22 w22Var2 = p52Var.d;
            AnimatorSet animatorSet = null;
            if (!p52Var.W && (wallettransaction = p52Var.a1) != null && p52Var.b1 == null && p52Var.c1 == null) {
                if (p52Var.d1) {
                    pyc pycVar = new pyc();
                    pycVar.setCurrentAccount(i);
                    e eVar = w22Var2.k1;
                    if (eVar != null && eVar.presentFragment(pycVar, false, true)) {
                        j2d j2dVar = new j2d(w22Var2.b, w22Var2.d, w1dVar.getDiamondView(), pycVar, p52Var.a1, new Runnable() { // from class: h52
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                tr0 tr0Var2 = tr0Var;
                                p52 p52Var2 = p52Var;
                                switch (b3) {
                                    case 0:
                                        if (!p52Var2.W) {
                                            tr0Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!p52Var2.W) {
                                            tr0Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, w22Var2);
                        p52Var.c1 = j2dVar;
                        animatorSet = j2dVar.m;
                    }
                } else if (wallettransaction.localMessageId != 0) {
                    vzc diamondView = w1dVar.getDiamondView();
                    if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f) {
                        e eVar2 = w22Var2.k1;
                        if (eVar2 instanceof bw1) {
                            bw1 bw1Var = (bw1) eVar2;
                            if (bw1Var.getCurrentAccount() == i) {
                                j = 0;
                                if (bw1Var.a() == p52Var.K.id && bw1Var.g4 == 0 && bw1Var.getFragmentView() != null && bw1Var.getFragmentView().isAttachedToWindow()) {
                                    kzc kzcVar = new kzc(w22Var2.b, w22Var2.d, w1dVar.getDiamondView(), bw1Var, p52Var.a1, new Runnable() { // from class: h52
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            tr0 tr0Var2 = tr0Var;
                                            p52 p52Var2 = p52Var;
                                            switch (b3) {
                                                case 0:
                                                    if (!p52Var2.W) {
                                                        tr0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (!p52Var2.W) {
                                                        tr0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    }, w22Var2);
                                    p52Var.b1 = kzcVar;
                                    animatorSet = kzcVar.m;
                                }
                                if (animatorSet != null) {
                                    w22Var.y = animatorSet;
                                    w22Var.E = (byte) 2;
                                    j2 = j;
                                    u31Var = u31.x;
                                    if (u31Var == null && u31Var.m && u31Var.s) {
                                        if (j2 > j) {
                                            u31Var.c((long) (j2 * 0.6f), kh7.e1().getBoolean("view_animations", true));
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
        f22 f22Var = this.d;
        if (f22Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) View.TRANSLATION_Y, pl.M(10.0f) + (f22Var != null ? f22Var.getMeasuredHeight() : 0)));
        }
        arrayList.add(ObjectAnimator.ofInt(this.f, go.d, 0));
        this.y.playTogether(arrayList);
        j2 = 250;
        this.y.setDuration(250L);
        this.y.setInterpolator(j63.g);
        this.y.addListener(new h0(this, (byte) 14));
        rt7.e().k(rt7.l1, 512);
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

    public final boolean i(tad tadVar) {
        if (!this.L) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        qad qadVar = tadVar.a;
        int i = qadVar.f(8).d;
        nu5 g = qadVar.g(2);
        nu5 f = qadVar.f(519);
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
                ef4.g(e, true);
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
        f22 f22Var = this.d;
        if (f22Var == null) {
            return false;
        }
        if (!this.N && (this.O != null || this.P || this.E == 1)) {
            return false;
        }
        int left = f22Var.getLeft();
        int i = this.w;
        if (f >= left + i && f <= this.d.getRight() - i) {
            float y = this.d.getY();
            w22 w22Var = (w22) this;
            w22Var.T();
            if (f2 >= y + w22Var.f3.u) {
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
        if (lvb.w0(null, lvb.s8, true) == -1) {
            uyVar.setSystemUiVisibility(uyVar.getSystemUiVisibility() | TLObject.FLAG_13);
        }
        this.d.setVisibility(4);
        uyVar.addView(this.d, 0, j0f.e(-1, -2, 80));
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
        w22 w22Var;
        k22 k22Var;
        k22 k22Var2;
        if (Build.VERSION.SDK_INT >= 30 || this.b0 >= 0 || this.T.g <= 0 || !this.L || !(((k22Var = (w22Var = (w22) this).H1) == null || k22Var.b()) && ((k22Var2 = w22Var.I1) == null || k22Var2.b()))) {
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
        if (w22Var.d == null) {
            return true;
        }
        k22 k22Var3 = w22Var.H1;
        if (k22Var3 == null || k22Var3.getImeMode() != 1) {
            w22Var.h1(false);
            return true;
        }
        w22Var.v3 = true;
        w22Var.d.requestLayout();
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
        ((w22) this).Q0();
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
            w22 w22Var = (w22) this;
            if (w22Var.d == null) {
                return;
            }
            k22 k22Var = w22Var.H1;
            if (k22Var == null || k22Var.getImeMode() != 1) {
                w22Var.h1(true);
            } else {
                w22Var.v3 = true;
                w22Var.d.requestLayout();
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
                xyVar.Y = this.g.getInterpolation(p1f.a((((min2 / f5) * (j5 + j6)) - j5) / j6, 0.0f, 1.0f));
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
