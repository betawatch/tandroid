// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vq8 extends Dialog {
    public float H;
    public float I;
    public final y65 J;
    public final kn0 K;
    public xa7 L;
    public boolean M;
    public tq8 N;
    public uq8 O;
    public od2 P;
    public float Q;
    public float R;
    public boolean S;
    public byte[] T;
    public vc9 U;
    public ViewGroup V;
    public float W;
    public ViewGroup X;
    public float Y;
    public boolean Z;
    public final Activity a;
    public float a0;
    public final wie b;
    public float b0;
    public final sq8 c;
    public boolean c0;
    public final sq8 d;
    public float d0;
    public final sq8 e;
    public float e0;
    public final ms1 f;
    public boolean f0;
    public boolean g0;
    public final TextView h;
    public boolean h0;
    public uu1 i0;
    public ValueAnimator j0;
    public ValueAnimator k0;
    public final ub7 n;
    public dx5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public vq8(Activity activity, wie wieVar) {
        super(activity, R.style.TransparentDialog);
        this.r = dx5.e;
        this.Q = 0.0f;
        this.R = 0.0f;
        this.W = -1.0f;
        this.Y = -1.0f;
        this.g0 = false;
        this.a = activity;
        this.b = wieVar;
        sq8 sq8Var = new sq8(this, activity, (byte) 0);
        this.c = sq8Var;
        sq8Var.setOnClickListener(new hq6(this, (byte) 28));
        y65 y65Var = new y65();
        this.J = y65Var;
        kn0 kn0Var = new kn0(y65Var, y65Var, y65Var);
        this.K = kn0Var;
        kn0Var.h = new wff(sq8Var);
        kn0Var.i = sq8Var;
        sq8 sq8Var2 = new sq8(this, activity, (byte) 1);
        this.d = sq8Var2;
        sq8Var2.setClipToPadding(false);
        sq8Var.addView(sq8Var2, nqh.e(-1, -1, yv7.D1));
        byte b = 7;
        ms1 ms1Var = new ms1(b, activity, this);
        this.f = ms1Var;
        ms1Var.setAdapter(new ap0((byte) 5, activity, this));
        sq8Var2.addView(ms1Var, nqh.e(-1, -1, yv7.D1));
        sq8 sq8Var3 = new sq8(this, activity, (byte) 2);
        this.e = sq8Var3;
        sq8Var2.addView(sq8Var3, nqh.e(-1, -1, yv7.D1));
        ub7 ub7Var = new ub7(activity, wieVar);
        this.n = ub7Var;
        ub7Var.a(0, ki6.M0(2131746732, null));
        ub7Var.a(1, ki6.M0(2131746731, null));
        sq8Var2.addView(ub7Var, nqh.e(-1, 66, 80));
        ub7Var.setOnTabClick(new gb7(ms1Var, (byte) 17));
        in0 c = kn0Var.c(ub7Var, null, false);
        c.q(ksg.k(wieVar));
        c.V.e = true;
        c.r(nm.M(8.0f));
        c.s(nm.M(16.0f));
        ub7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(ub7Var.getColor());
        textView.setText(ki6.M0(2131746733, null));
        textView.setGravity(17);
        sq8Var2.addView(textView, nqh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        f98 f98Var = new f98(this, b);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(sq8Var, f98Var);
    }

    public final void a(boolean z, nq8 nq8Var) {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.k0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        final byte b = 0;
        final byte b2 = 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.j0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: oq8
            public final /* synthetic */ vq8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                vq8 vq8Var = this.b;
                switch (b3) {
                    case 0:
                        vq8Var.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        vq8Var.c.invalidate();
                        vq8Var.d.invalidate();
                        tq8 tq8Var = vq8Var.N;
                        if (tq8Var != null) {
                            tq8Var.invalidate();
                        }
                        vq8Var.e();
                        break;
                    default:
                        vq8Var.I = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.j0.addListener(new yx((Object) this, z, (Object) nq8Var, (byte) 7));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.j0;
        h63 h63Var = h63.h;
        valueAnimator3.setInterpolator(h63Var);
        this.j0.setDuration(j);
        this.j0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I, z ? 1.0f : 0.0f);
        this.k0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: oq8
            public final /* synthetic */ vq8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                vq8 vq8Var = this.b;
                switch (b3) {
                    case 0:
                        vq8Var.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        vq8Var.c.invalidate();
                        vq8Var.d.invalidate();
                        tq8 tq8Var = vq8Var.N;
                        if (tq8Var != null) {
                            tq8Var.invalidate();
                        }
                        vq8Var.e();
                        break;
                    default:
                        vq8Var.I = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.k0.addListener(new vl4(this, z, (byte) 22));
        this.k0.setDuration((long) (j * 1.5f));
        this.k0.setInterpolator(h63Var);
        this.k0.start();
    }

    public final void b(boolean z) {
        od2 od2Var;
        vc9 vc9Var;
        if (z && (vc9Var = this.U) != null && vc9Var.getReactionsWindow() != null && !this.U.getReactionsWindow().r) {
            this.U.b();
            return;
        }
        if (this.g0) {
            return;
        }
        this.g0 = true;
        this.c0 = false;
        ms1 ms1Var = this.f;
        ms1Var.j();
        boolean z2 = ms1Var.getCurrentPosition() == 1;
        if (!z) {
            od2 od2Var2 = this.P;
            if (od2Var2 != null) {
                od2Var2.setVisibility(0);
                od2 od2Var3 = this.P;
                od2Var3.j6 = null;
                od2Var3.invalidate();
            }
        } else if (z2 && (od2Var = this.P) != null) {
            od2Var.setVisibility(4);
            this.P.invalidate();
        }
        this.h0 = !z;
        d();
        a(false, new nq8(this, z2));
        this.c.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.c0) {
            return;
        }
        sq8 sq8Var = this.c;
        if (sq8Var.getWidth() > 0) {
            od2 od2Var = this.P;
            if (od2Var != null) {
                int[] iArr = new int[2];
                od2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                dx5 dx5Var = this.r;
                this.a0 = i - dx5Var.a;
                float f = iArr[1] - dx5Var.b;
                this.b0 = f;
                if (!this.f0) {
                    this.f0 = true;
                    this.d0 = f;
                    if (this.X != null) {
                        float height = f + this.P.getHeight() + this.X.getHeight();
                        int height2 = sq8Var.getHeight();
                        dx5 dx5Var2 = this.r;
                        if (height > ((height2 - dx5Var2.b) - dx5Var2.d) - nm.M(66.0f)) {
                            int height3 = sq8Var.getHeight();
                            dx5 dx5Var3 = this.r;
                            this.d0 = ((((height3 - dx5Var3.b) - dx5Var3.d) - nm.M(66.0f)) - this.P.getHeight()) - this.X.getHeight();
                        }
                    }
                    int c2 = this.N.c2(this.T);
                    this.N.b2(c2);
                    float a2 = this.N.a2(c2);
                    float f2 = this.b0;
                    this.e0 = f2;
                    float f3 = (int) a2;
                    float f4 = f2 + f3;
                    int height4 = sq8Var.getHeight();
                    dx5 dx5Var4 = this.r;
                    int M = ((height4 - dx5Var4.b) - dx5Var4.d) - nm.M(78.0f);
                    TextView textView = this.h;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = sq8Var.getHeight();
                        dx5 dx5Var5 = this.r;
                        this.e0 = ((((height5 - dx5Var5.b) - dx5Var5.d) - nm.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.V != null) {
                        float height6 = this.e0 + f3 + r3.getHeight();
                        int height7 = sq8Var.getHeight();
                        dx5 dx5Var6 = this.r;
                        if (height6 > (((height7 - dx5Var6.b) - dx5Var6.d) - nm.M(78.0f)) - textView.getHeight()) {
                            int height8 = sq8Var.getHeight();
                            dx5 dx5Var7 = this.r;
                            this.e0 = (((((height8 - dx5Var7.b) - dx5Var7.d) - nm.M(78.0f)) - textView.getHeight()) - r1) - this.V.getHeight();
                        }
                    }
                }
                e();
            } else {
                this.b0 = 0.0f;
                this.a0 = 0.0f;
            }
            this.c0 = true;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        b(true);
    }

    public final void e() {
        ms1 ms1Var = this.f;
        float positionAnimated = ms1Var.getPositionAnimated();
        float Y1 = nm.Y1(positionAnimated, 0, -ms1Var.getWidth());
        float Y12 = nm.Y1(positionAnimated, ms1Var.getWidth(), 0);
        if (this.c0) {
            ViewGroup viewGroup = this.X;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.b0;
                this.d0 = f;
                float height = f + this.P.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                sq8 sq8Var = this.c;
                int height2 = sq8Var.getHeight();
                dx5 dx5Var = this.r;
                if (height > ((height2 - dx5Var.b) - dx5Var.d) - nm.M(66.0f)) {
                    int height3 = sq8Var.getHeight();
                    dx5 dx5Var2 = this.r;
                    this.d0 = ((((height3 - dx5Var2.b) - dx5Var2.d) - nm.M(66.0f)) - this.P.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.O.setTranslationX(nm.V1(this.a0, 0.0f, this.h0 ? 1.0f : this.H) + Y12);
        this.O.setTranslationY(nm.V1(this.b0, this.d0, this.h0 ? 1.0f : this.H));
        ViewGroup viewGroup2 = this.X;
        sq8 sq8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.M;
            uq8 uq8Var = this.O;
            if (z) {
                viewGroup2.setTranslationX(((this.O.getPollButtonsLeft() + ((Y12 + 0.0f) + uq8Var.getLeft())) - nm.M(8.0f)) - this.X.getLeft());
            } else {
                viewGroup2.setTranslationX((((Y12 + 0.0f) + (uq8Var.o3() ? nm.M(48.0f) : 0)) + this.O.getLeft()) - this.X.getLeft());
            }
            this.Y = sq8Var2.getMeasuredWidth() - (this.X.getX() - Y12);
            this.X.setTranslationY(((this.O.getY() + this.O.getHeight()) - this.X.getTop()) - sq8Var2.getTop());
            this.X.setAlpha(this.H);
            float V1 = nm.V1(0.75f, 1.0f, this.H);
            this.X.setScaleX(V1);
            this.X.setScaleY(V1);
        }
        this.N.setTranslationX(nm.V1(this.a0, 0.0f, this.h0 ? 1.0f : this.H) + Y1);
        this.N.setTranslationY(nm.V1(this.b0, this.e0, this.h0 ? 1.0f : this.H));
        if (this.V != null) {
            int c2 = this.N.c2(this.T);
            this.N.b2(c2);
            float a2 = this.N.a2(c2);
            boolean z2 = this.M;
            ViewGroup viewGroup3 = this.V;
            tq8 tq8Var = this.N;
            if (z2) {
                viewGroup3.setTranslationX(((this.N.getPollButtonsLeft() + ((Y1 + 0.0f) + tq8Var.getLeft())) - nm.M(8.0f)) - this.V.getLeft());
            } else {
                viewGroup3.setTranslationX((((Y1 + 0.0f) + (tq8Var.o3() ? nm.M(48.0f) : 0)) + this.N.getLeft()) - this.V.getLeft());
            }
            this.W = sq8Var2.getMeasuredWidth() - (this.V.getX() - Y12);
            this.V.setTranslationY(((this.N.getY() + ((int) a2)) - this.V.getTop()) - sq8Var2.getTop());
            this.V.setAlpha(this.H);
            float V12 = nm.V1(0.75f, 1.0f, this.H);
            this.V.setScaleX(V12);
            this.V.setScaleY(V12);
        }
        if (this.h0) {
            this.O.setAlpha(this.H);
            this.N.setAlpha(this.H);
        }
        if (this.U != null) {
            float max = Y12 + Math.max(0.0f, ((this.O.getBoundsLeft() + this.O.getBoundsRight()) / 2.0f) - (this.U.getWidth() * 0.8f));
            this.U.setTranslationX(max);
            this.U.setTranslationY(Math.max(0.0f, ((this.O.getY() - this.U.getHeight()) + nm.M(22.0f)) - sq8Var2.getTop()));
            this.U.setAlpha(this.H);
            View windowView = this.U.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.H);
            }
        }
        TextView textView = this.h;
        textView.setTranslationX(Y1);
        textView.setAlpha(this.H);
        ub7 ub7Var = this.n;
        ub7Var.setSelectedTab(positionAnimated);
        ub7Var.setAlpha(this.H);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        sq8 sq8Var = this.c;
        setContentView(sq8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = yv7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        nm.m(attributes);
        window.setAttributes(attributes);
        sq8Var.setSystemUiVisibility(1284);
        nm.o3(sq8Var, !aje.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (nm.O1(getContext())) {
            super.show();
            q2a.d(new iz4((Object) this, (byte) 29));
            this.S = true;
            a(true, null);
        }
    }
}
