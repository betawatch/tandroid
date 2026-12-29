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
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class xz extends Dialog {
    public static final DecelerateInterpolator t0 = new DecelerateInterpolator(1.5f);
    public static final qc4 u0 = new qc4((byte) 0);
    public byte H;
    public Interpolator I;
    public boolean J;
    public final oz K;
    public final pz L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public o1 R;
    public boolean S;
    public int T;
    public DialogInterface.OnDismissListener U;
    public hcf V;
    public wz W;
    public boolean X;
    public final nz Y;
    public boolean Z;
    public final ule a;
    public float a0;
    public final uz b;
    public float b0;
    public final View c;
    public TimeAnimator c0;
    public g22 d;
    public float d0;
    public final d65 e;
    public int e0;
    public final z9 f;
    public int f0;
    public boolean g0;
    public final boolean h;
    public final nz h0;
    public boolean i0;
    public int j0;
    public int k0;
    public final Paint l0;
    public final Rect m0;
    public final byte n;
    public float n0;
    public float o0;
    public VelocityTracker p0;
    public int q0;
    public final Drawable r;
    public boolean r0;
    public final int s;
    public final int[] s0;
    public final int w;
    public w22 x;
    public AnimatorSet y;

    public xz(Context context, ule uleVar) {
        super(context, R.style.TransparentDialog);
        this.e = new d65();
        byte b = 0;
        z9 z9Var = new z9(new nz(this, b));
        this.f = z9Var;
        this.h = true;
        this.n = (byte) 51;
        this.I = i63.h;
        oz ozVar = new oz(this, new nz(this, (byte) 1), b);
        this.K = ozVar;
        this.M = true;
        this.N = true;
        this.W = wz.j;
        this.Y = new nz(this, (byte) 2);
        this.e0 = -1;
        this.h0 = new nz(this, (byte) 3);
        this.l0 = new Paint();
        this.m0 = new Rect();
        this.q0 = -1;
        this.s0 = new int[2];
        this.a = uleVar;
        Window window = getWindow();
        nm.T(window);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        Rect rect = new Rect();
        Drawable e = h50.e(context, R.drawable.sheet_shadow_round);
        this.r = e;
        e.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.b5, uleVar), PorterDuff.Mode.MULTIPLY));
        e.getPadding(rect);
        this.w = rect.left;
        this.s = rect.top;
        uz uzVar = new uz(this, context);
        this.b = uzVar;
        this.c = new View(context);
        uzVar.setClipChildren(false);
        uzVar.setClipToPadding(false);
        if (i >= 30) {
            uzVar.setSystemUiVisibility(1792);
        } else {
            uzVar.setSystemUiVisibility(1280);
        }
        z9Var.setAlpha(0);
        l0 l0Var = new l0(this, (byte) 24);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(uzVar, l0Var);
        pz pzVar = new pz(this, uzVar);
        this.L = pzVar;
        ozVar.H = pzVar;
        ozVar.I = uzVar;
        pzVar.d.add(ozVar);
        ozVar.L = true;
    }

    public abstract void c();

    public void d() {
        try {
            super.dismiss();
        } catch (Exception e) {
            ug4.g(e, false);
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
        o41 o41Var;
        w22 w22Var;
        final n52 n52Var;
        TL_wallet.walletTransaction wallettransaction;
        if (this.Q) {
            return;
        }
        final byte b = 1;
        this.Q = true;
        final byte b2 = 0;
        this.S = false;
        DialogInterface.OnDismissListener onDismissListener = this.U;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        c();
        p();
        if (this.N && (n52Var = (w22Var = (w22) this).F1) != null && w22Var.K1 == n52Var) {
            final rs0 rs0Var = new rs0(w22Var, (byte) 5);
            int i = n52Var.M;
            fvf fvfVar = n52Var.j0;
            w22 w22Var2 = n52Var.d;
            AnimatorSet animatorSet = null;
            if (!n52Var.c0 && (wallettransaction = n52Var.d1) != null && n52Var.e1 == null && n52Var.f1 == null) {
                if (n52Var.g1) {
                    wrf wrfVar = new wrf();
                    wrfVar.setCurrentAccount(i);
                    e eVar = w22Var2.n1;
                    if (eVar != null && eVar.presentFragment(wrfVar, false, true)) {
                        tvf tvfVar = new tvf(w22Var2.b, w22Var2.d, fvfVar.getDiamondView(), wrfVar, n52Var.d1, new Runnable() { // from class: h52
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                rs0 rs0Var2 = rs0Var;
                                n52 n52Var2 = n52Var;
                                switch (b3) {
                                    case 0:
                                        if (!n52Var2.c0) {
                                            rs0Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!n52Var2.c0) {
                                            rs0Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, w22Var2);
                        n52Var.f1 = tvfVar;
                        animatorSet = tvfVar.m;
                    }
                } else if (wallettransaction.localMessageId != 0) {
                    btf diamondView = fvfVar.getDiamondView();
                    if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f) {
                        e eVar2 = w22Var2.n1;
                        if (eVar2 instanceof yv1) {
                            yv1 yv1Var = (yv1) eVar2;
                            if (yv1Var.getCurrentAccount() == i) {
                                j = 0;
                                if (yv1Var.a() == n52Var.N.id && yv1Var.k4 == 0 && yv1Var.getFragmentView() != null && yv1Var.getFragmentView().isAttachedToWindow()) {
                                    qsf qsfVar = new qsf(w22Var2.b, w22Var2.d, fvfVar.getDiamondView(), yv1Var, n52Var.d1, new Runnable() { // from class: h52
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            rs0 rs0Var2 = rs0Var;
                                            n52 n52Var2 = n52Var;
                                            switch (b3) {
                                                case 0:
                                                    if (!n52Var2.c0) {
                                                        rs0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (!n52Var2.c0) {
                                                        rs0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    }, w22Var2);
                                    n52Var.e1 = qsfVar;
                                    animatorSet = qsfVar.m;
                                }
                                if (animatorSet != null) {
                                    w22Var.y = animatorSet;
                                    w22Var.H = (byte) 2;
                                    j2 = j;
                                    o41Var = o41.x;
                                    if (o41Var == null && o41Var.m && o41Var.s) {
                                        if (j2 > j) {
                                            o41Var.c((long) (j2 * 0.6f), mk7.g1().getBoolean("view_animations", true));
                                            return;
                                        } else {
                                            o41Var.b();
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
        this.H = (byte) 2;
        this.y = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        g22 g22Var = this.d;
        if (g22Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(g22Var, (Property<g22, Float>) View.TRANSLATION_Y, nm.M(10.0f) + (g22Var != null ? g22Var.getMeasuredHeight() : 0)));
        }
        arrayList.add(ObjectAnimator.ofInt(this.f, fp.d, 0));
        this.y.playTogether(arrayList);
        j2 = 250;
        this.y.setDuration(250L);
        this.y.setInterpolator(i63.g);
        this.y.addListener(new g0(this, (byte) 15));
        ex7.e().k(ex7.l1, 512);
        this.y.start();
        o41Var = o41.x;
        if (o41Var == null) {
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.Q) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.n0 = motionEvent.getRawX();
            this.o0 = motionEvent.getRawY();
            this.q0 = motionEvent.getPointerId(0);
            this.r0 = false;
            VelocityTracker velocityTracker = this.p0;
            if (velocityTracker == null) {
                this.p0 = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
        } else if (actionMasked == 3) {
            this.r0 = true;
        } else if (actionMasked == 5) {
            this.q0 = motionEvent.getPointerId(motionEvent.getActionIndex());
        } else if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.q0) {
            this.q0 = motionEvent.getPointerId(motionEvent.getActionIndex() == 0 ? 1 : 0);
        }
        VelocityTracker velocityTracker2 = this.p0;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (this.e0 >= 0 && motionEvent.getActionMasked() == 1) {
            uz uzVar = this.b;
            float scaledTouchSlop = ViewConfiguration.get(uzVar.getContext()).getScaledTouchSlop();
            float rawX = motionEvent.getRawX() - this.n0;
            float rawY = motionEvent.getRawY() - this.o0;
            if ((rawY * rawY) + (rawX * rawX) <= scaledTouchSlop * scaledTouchSlop) {
                View findFocus = uzVar.findFocus();
                if (findFocus instanceof EditText) {
                    int[] iArr = this.s0;
                    findFocus.getLocationOnScreen(iArr);
                    float rawX2 = motionEvent.getRawX();
                    float rawY2 = motionEvent.getRawY();
                    if (rawX2 >= iArr[0] && rawX2 < findFocus.getWidth() + r1) {
                        if (rawY2 >= iArr[1] && rawY2 < findFocus.getHeight() + r1 && this.e0 >= 0) {
                            this.g0 = true;
                            nz nzVar = this.h0;
                            nm.r(nzVar);
                            nm.i3(nzVar, 400L);
                        }
                    }
                }
            }
        }
        return dispatchTouchEvent;
    }

    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.f.b;
        if (i <= 0 || f3 <= f || f4 <= f2 || nm.n0) {
            return;
        }
        Paint paint = this.l0;
        paint.setColor(-16777216);
        paint.setAlpha(i);
        canvas.drawRect(f, f2, f3, f4, paint);
    }

    public final void f() {
        nm.r(this.h0);
        this.e0 = -1;
        this.g0 = false;
    }

    public abstract boolean g(Rect rect);

    public abstract ArrayList h();

    public final boolean i(b4g b4gVar) {
        if (!this.O) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        y3g y3gVar = b4gVar.a;
        int i = y3gVar.f(8).d;
        ex5 g = y3gVar.g(2);
        ex5 f = y3gVar.f(519);
        return i > Math.max(Math.max(g.a, g.c), Math.max(g.d, Math.max(f.d, Math.max(f.a, f.c))));
    }

    public final void j(View view) {
        if (view != null) {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
                if (inputMethodManager == null || !inputMethodManager.isActive()) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 30 || this.W.g <= 0 || view.getWindowToken() != this.b.getWindowToken()) {
                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                    return;
                }
                boolean r = r(false);
                if (inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0, new sz(this, this.f0)) || !r) {
                    return;
                }
                t();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final boolean k() {
        if (this.Z) {
            return true;
        }
        if (!this.O) {
            return false;
        }
        if (this.X) {
            return true;
        }
        pz pzVar = this.L;
        return pzVar != null && pzVar.c > 0;
    }

    public final boolean l() {
        return !m() && o();
    }

    public final boolean m() {
        return Math.min(this.j0, this.k0) >= nm.M(600.0f);
    }

    public final boolean n(float f, float f2) {
        g22 g22Var = this.d;
        if (g22Var == null) {
            return false;
        }
        if (!this.Q && (this.R != null || this.S || this.H == 1)) {
            return false;
        }
        int left = g22Var.getLeft();
        int i = this.w;
        if (f >= left + i && f <= this.d.getRight() - i) {
            float y = this.d.getY();
            w22 w22Var = (w22) this;
            w22Var.S();
            if (f2 >= y + w22Var.i3.u) {
                return false;
            }
        }
        return true;
    }

    public final boolean o() {
        return this.j0 > this.k0;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        uz uzVar = this.b;
        setContentView(uzVar, layoutParams);
        if (yle.v0(null, yle.m8, true) == -1) {
            uzVar.setSystemUiVisibility(uzVar.getSystemUiVisibility() | TLObject.FLAG_13);
        }
        this.d.setVisibility(4);
        uzVar.addView(this.d, 0, euh.e(-1, -2, 80));
        View view = this.c;
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.setImportantForAccessibility(2);
        uzVar.addView(view, new FrameLayout.LayoutParams(0, 0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        nm.m(attributes);
        attributes.preferredRefreshRate = nm.s;
        window.setAttributes(attributes);
        x();
    }

    public abstract void q();

    public final boolean r(boolean z) {
        w22 w22Var;
        k22 k22Var;
        k22 k22Var2;
        if (Build.VERSION.SDK_INT >= 30 || this.e0 >= 0 || this.W.g <= 0 || !this.O || !(((k22Var = (w22Var = (w22) this).K1) == null || k22Var.b()) && ((k22Var2 = w22Var.L1) == null || k22Var2.b()))) {
            return false;
        }
        this.e0 = 0;
        this.f0++;
        this.g0 = false;
        w(false, true);
        long j = z ? 2500L : 400L;
        nz nzVar = this.h0;
        nm.r(nzVar);
        nm.i3(nzVar, j);
        if (w22Var.d == null) {
            return true;
        }
        k22 k22Var3 = w22Var.K1;
        if (k22Var3 == null || k22Var3.getImeMode() != 1) {
            w22Var.h1(false);
            return true;
        }
        w22Var.y3 = true;
        w22Var.d.requestLayout();
        return true;
    }

    public final void s() {
        this.W = wz.j;
        this.J = false;
        this.Z = false;
        TimeAnimator timeAnimator = this.c0;
        if (timeAnimator != null) {
            this.c0 = null;
            timeAnimator.cancel();
        }
        f();
        this.d0 = 0.0f;
        pz pzVar = this.L;
        if (pzVar != null) {
            pzVar.c = 0;
        }
        this.X = false;
        nz nzVar = this.Y;
        uz uzVar = this.b;
        uzVar.removeCallbacks(nzVar);
        oz ozVar = this.K;
        nm.r(ozVar.y);
        ozVar.s = (byte) 1;
        ozVar.w = 0;
        ozVar.x = 0;
        ozVar.K = 0;
        ozVar.J = 0;
        ozVar.r = null;
        ozVar.k(null, false);
        ((w22) this).Q0();
        if (uzVar.isAttachedToWindow()) {
            uzVar.requestApplyInsets();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (nm.O1(getContext())) {
            super.show();
            x();
            s();
            this.Q = false;
            c();
            this.f.setAlpha(0);
            this.d.setTranslationY(Math.max(r0.getHeight(), this.b.getHeight()));
            o1 o1Var = this.R;
            if (o1Var != null) {
                nm.r(o1Var);
            }
            this.T = 2;
            o1 o1Var2 = new o1(this, (byte) 3);
            this.R = o1Var2;
            nm.i3(o1Var2, 150L);
        }
    }

    public final void t() {
        if (this.e0 >= 0) {
            f();
            w(true, false);
            w22 w22Var = (w22) this;
            if (w22Var.d == null) {
                return;
            }
            k22 k22Var = w22Var.K1;
            if (k22Var == null || k22Var.getImeMode() != 1) {
                w22Var.h1(true);
            } else {
                w22Var.y3 = true;
                w22Var.d.requestLayout();
            }
        }
    }

    public final void u(boolean z, boolean z2) {
        boolean z3 = this.O;
        boolean z4 = false;
        if (z3 == z) {
            if (this.P == (z && z2)) {
                return;
            }
        }
        boolean z5 = z3 != z;
        this.O = z;
        if (z && z2) {
            z4 = true;
        }
        this.P = z4;
        x();
        if (z5) {
            this.b.requestApplyInsets();
        }
    }

    public final void v(View view) {
        if (view == null) {
            return;
        }
        if (this.e0 >= 0) {
            this.g0 = true;
            nz nzVar = this.h0;
            nm.r(nzVar);
            nm.i3(nzVar, 400L);
        }
        nm.J3(view);
    }

    public final void w(boolean z, boolean z2) {
        this.Z = false;
        TimeAnimator timeAnimator = this.c0;
        if (timeAnimator != null) {
            this.c0 = null;
            timeAnimator.cancel();
        }
        this.Z = true;
        this.a0 = this.d0;
        this.b0 = 0.0f;
        final long j = z2 ? 32L : 0L;
        final long j2 = z2 ? 180L : z ? 200L : 160L;
        final Interpolator interpolator = z ? t0 : u0;
        float durationScale = Build.VERSION.SDK_INT >= 33 ? ValueAnimator.getDurationScale() : nm.x0();
        final float f = (j + j2) * (durationScale > 0.0f ? durationScale : 1.0f);
        float f2 = durationScale > 0.0f ? durationScale * 34.0f : f;
        TimeAnimator timeAnimator2 = new TimeAnimator();
        final float[] fArr = new float[1];
        final float f3 = f2;
        timeAnimator2.setTimeListener(new TimeAnimator.TimeListener(fArr, f, f3, j, j2, interpolator) { // from class: mz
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
                xz xzVar = xz.this;
                if (xzVar.c0 != timeAnimator3) {
                    return;
                }
                float[] fArr2 = this.b;
                float min = Math.min(j4, this.d) + fArr2[0];
                float f4 = this.c;
                float min2 = Math.min(f4, min);
                fArr2[0] = min2;
                xzVar.b0 = this.g.getInterpolation(mvh.a((((min2 / f4) * (j5 + j6)) - j5) / j6, 0.0f, 1.0f));
                if (fArr2[0] >= f4) {
                    xzVar.c0 = null;
                    xzVar.Z = false;
                    timeAnimator3.cancel();
                }
                xzVar.q();
            }
        });
        this.c0 = timeAnimator2;
        timeAnimator2.start();
    }

    public final void x() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i = (Build.VERSION.SDK_INT >= 30 || !this.O) ? 48 : 16;
            boolean z = this.O;
            if (z && this.P) {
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
