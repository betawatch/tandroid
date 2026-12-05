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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xo8 extends Dialog {
    public float E;
    public float F;
    public final g35 G;
    public final jm0 H;
    public e97 I;
    public boolean J;
    public vo8 K;
    public wo8 L;
    public ld2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public za9 R;
    public ViewGroup S;
    public float T;
    public ViewGroup U;
    public float V;
    public boolean W;
    public float X;
    public float Y;
    public boolean Z;
    public final Activity a;
    public float a0;
    public final hvb b;
    public float b0;
    public final uo8 c;
    public boolean c0;
    public final uo8 d;
    public boolean d0;
    public final uo8 e;
    public boolean e0;
    public final is1 f;
    public uu1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final ea7 n;
    public nu5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public xo8(Activity activity, hvb hvbVar) {
        super(activity, R.style.TransparentDialog);
        this.r = nu5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = hvbVar;
        uo8 uo8Var = new uo8(this, activity, (byte) 0);
        this.c = uo8Var;
        uo8Var.setOnClickListener(new is7(this, (byte) 22));
        g35 g35Var = new g35();
        this.G = g35Var;
        jm0 jm0Var = new jm0(g35Var, g35Var, g35Var);
        this.H = jm0Var;
        jm0Var.h = new pqc(uo8Var);
        jm0Var.i = uo8Var;
        uo8 uo8Var2 = new uo8(this, activity, (byte) 1);
        this.d = uo8Var2;
        uo8Var2.setClipToPadding(false);
        uo8Var.addView(uo8Var2, j0f.e(-1, -1, rt7.D1));
        is1 is1Var = new is1((byte) 6, activity, this);
        this.f = is1Var;
        is1Var.setAdapter(new zn0((byte) 4, activity, this));
        uo8Var2.addView(is1Var, j0f.e(-1, -1, rt7.D1));
        uo8 uo8Var3 = new uo8(this, activity, (byte) 2);
        this.e = uo8Var3;
        uo8Var2.addView(uo8Var3, j0f.e(-1, -1, rt7.D1));
        ea7 ea7Var = new ea7(activity, hvbVar);
        this.n = ea7Var;
        ea7Var.a(0, ag6.M0(2131746842, null));
        ea7Var.a(1, ag6.M0(2131746841, null));
        uo8Var2.addView(ea7Var, j0f.e(-1, 66, 80));
        ea7Var.setOnTabClick(new wm7(is1Var, (byte) 15));
        hm0 c = jm0Var.c(ea7Var, null, false);
        c.q(x1e.k(hvbVar));
        c.S.e = true;
        c.r(pl.M(8.0f));
        c.s(pl.M(16.0f));
        ea7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(ea7Var.getColor());
        textView.setText(ag6.M0(2131746843, null));
        textView.setGravity(17);
        uo8Var2.addView(textView, j0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        or3 or3Var = new or3(this);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(uo8Var, or3Var);
    }

    public final void a(boolean z, oo8 oo8Var) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.h0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        final byte b = 0;
        final byte b2 = 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: po8
            public final /* synthetic */ xo8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                xo8 xo8Var = this.b;
                switch (b3) {
                    case 0:
                        xo8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        xo8Var.c.invalidate();
                        xo8Var.d.invalidate();
                        vo8 vo8Var = xo8Var.K;
                        if (vo8Var != null) {
                            vo8Var.invalidate();
                        }
                        xo8Var.e();
                        break;
                    default:
                        xo8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.g0.addListener(new dx((Object) this, z, (Object) oo8Var, (byte) 7));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.g0;
        j63 j63Var = j63.h;
        valueAnimator3.setInterpolator(j63Var);
        this.g0.setDuration(j);
        this.g0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: po8
            public final /* synthetic */ xo8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                xo8 xo8Var = this.b;
                switch (b3) {
                    case 0:
                        xo8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        xo8Var.c.invalidate();
                        xo8Var.d.invalidate();
                        vo8 vo8Var = xo8Var.K;
                        if (vo8Var != null) {
                            vo8Var.invalidate();
                        }
                        xo8Var.e();
                        break;
                    default:
                        xo8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.h0.addListener(new ki4((byte) 23, this, z));
        this.h0.setDuration((long) (j * 1.5f));
        this.h0.setInterpolator(j63Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        ld2 ld2Var;
        za9 za9Var;
        if (z && (za9Var = this.R) != null && za9Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
            this.R.b();
            return;
        }
        if (this.d0) {
            return;
        }
        this.d0 = true;
        this.Z = false;
        is1 is1Var = this.f;
        is1Var.h();
        boolean z2 = is1Var.getCurrentPosition() == 1;
        if (!z) {
            ld2 ld2Var2 = this.M;
            if (ld2Var2 != null) {
                ld2Var2.setVisibility(0);
                ld2 ld2Var3 = this.M;
                ld2Var3.g6 = null;
                ld2Var3.invalidate();
            }
        } else if (z2 && (ld2Var = this.M) != null) {
            ld2Var.setVisibility(4);
            this.M.invalidate();
        }
        this.e0 = !z;
        d();
        a(false, new oo8(this, z2));
        this.c.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.Z) {
            return;
        }
        uo8 uo8Var = this.c;
        if (uo8Var.getWidth() > 0) {
            ld2 ld2Var = this.M;
            if (ld2Var != null) {
                int[] iArr = new int[2];
                ld2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                nu5 nu5Var = this.r;
                this.X = i - nu5Var.a;
                float f = iArr[1] - nu5Var.b;
                this.Y = f;
                if (!this.c0) {
                    this.c0 = true;
                    this.a0 = f;
                    if (this.U != null) {
                        float height = f + this.M.getHeight() + this.U.getHeight();
                        int height2 = uo8Var.getHeight();
                        nu5 nu5Var2 = this.r;
                        if (height > ((height2 - nu5Var2.b) - nu5Var2.d) - pl.M(66.0f)) {
                            int height3 = uo8Var.getHeight();
                            nu5 nu5Var3 = this.r;
                            this.a0 = ((((height3 - nu5Var3.b) - nu5Var3.d) - pl.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                        }
                    }
                    int Y1 = this.K.Y1(this.Q);
                    this.K.X1(Y1);
                    float W1 = this.K.W1(Y1);
                    float f2 = this.Y;
                    this.b0 = f2;
                    float f3 = (int) W1;
                    float f4 = f2 + f3;
                    int height4 = uo8Var.getHeight();
                    nu5 nu5Var4 = this.r;
                    int M = ((height4 - nu5Var4.b) - nu5Var4.d) - pl.M(78.0f);
                    TextView textView = this.h;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = uo8Var.getHeight();
                        nu5 nu5Var5 = this.r;
                        this.b0 = ((((height5 - nu5Var5.b) - nu5Var5.d) - pl.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.S != null) {
                        float height6 = this.b0 + f3 + r3.getHeight();
                        int height7 = uo8Var.getHeight();
                        nu5 nu5Var6 = this.r;
                        if (height6 > (((height7 - nu5Var6.b) - nu5Var6.d) - pl.M(78.0f)) - textView.getHeight()) {
                            int height8 = uo8Var.getHeight();
                            nu5 nu5Var7 = this.r;
                            this.b0 = (((((height8 - nu5Var7.b) - nu5Var7.d) - pl.M(78.0f)) - textView.getHeight()) - r1) - this.S.getHeight();
                        }
                    }
                }
                e();
            } else {
                this.Y = 0.0f;
                this.X = 0.0f;
            }
            this.Z = true;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        b(true);
    }

    public final void e() {
        is1 is1Var = this.f;
        float positionAnimated = is1Var.getPositionAnimated();
        float W1 = pl.W1(positionAnimated, 0, -is1Var.getWidth());
        float W12 = pl.W1(positionAnimated, is1Var.getWidth(), 0);
        if (this.Z) {
            ViewGroup viewGroup = this.U;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.Y;
                this.a0 = f;
                float height = f + this.M.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                uo8 uo8Var = this.c;
                int height2 = uo8Var.getHeight();
                nu5 nu5Var = this.r;
                if (height > ((height2 - nu5Var.b) - nu5Var.d) - pl.M(66.0f)) {
                    int height3 = uo8Var.getHeight();
                    nu5 nu5Var2 = this.r;
                    this.a0 = ((((height3 - nu5Var2.b) - nu5Var2.d) - pl.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.L.setTranslationX(pl.T1(this.X, 0.0f, this.e0 ? 1.0f : this.E) + W12);
        this.L.setTranslationY(pl.T1(this.Y, this.a0, this.e0 ? 1.0f : this.E));
        ViewGroup viewGroup2 = this.U;
        uo8 uo8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            wo8 wo8Var = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((W12 + 0.0f) + wo8Var.getLeft())) - pl.M(8.0f)) - this.U.getLeft());
            } else {
                viewGroup2.setTranslationX((((W12 + 0.0f) + (wo8Var.b3() ? pl.M(48.0f) : 0)) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = uo8Var2.getMeasuredWidth() - (this.U.getX() - W12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - uo8Var2.getTop());
            this.U.setAlpha(this.E);
            float T1 = pl.T1(0.75f, 1.0f, this.E);
            this.U.setScaleX(T1);
            this.U.setScaleY(T1);
        }
        this.K.setTranslationX(pl.T1(this.X, 0.0f, this.e0 ? 1.0f : this.E) + W1);
        this.K.setTranslationY(pl.T1(this.Y, this.b0, this.e0 ? 1.0f : this.E));
        if (this.S != null) {
            int Y1 = this.K.Y1(this.Q);
            this.K.X1(Y1);
            float W13 = this.K.W1(Y1);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            vo8 vo8Var = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((W1 + 0.0f) + vo8Var.getLeft())) - pl.M(8.0f)) - this.S.getLeft());
            } else {
                viewGroup3.setTranslationX((((W1 + 0.0f) + (vo8Var.b3() ? pl.M(48.0f) : 0)) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = uo8Var2.getMeasuredWidth() - (this.S.getX() - W12);
            this.S.setTranslationY(((this.K.getY() + ((int) W13)) - this.S.getTop()) - uo8Var2.getTop());
            this.S.setAlpha(this.E);
            float T12 = pl.T1(0.75f, 1.0f, this.E);
            this.S.setScaleX(T12);
            this.S.setScaleY(T12);
        }
        if (this.e0) {
            this.L.setAlpha(this.E);
            this.K.setAlpha(this.E);
        }
        if (this.R != null) {
            float max = W12 + Math.max(0.0f, ((this.L.getBoundsLeft() + this.L.getBoundsRight()) / 2.0f) - (this.R.getWidth() * 0.8f));
            this.R.setTranslationX(max);
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + pl.M(22.0f)) - uo8Var2.getTop()));
            this.R.setAlpha(this.E);
            View windowView = this.R.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.E);
            }
        }
        TextView textView = this.h;
        textView.setTranslationX(W1);
        textView.setAlpha(this.E);
        ea7 ea7Var = this.n;
        ea7Var.setSelectedTab(positionAnimated);
        ea7Var.setAlpha(this.E);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        uo8 uo8Var = this.c;
        setContentView(uo8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = rt7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        pl.m(attributes);
        window.setAttributes(attributes);
        uo8Var.setSystemUiVisibility(1284);
        pl.l3(uo8Var, !lvb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pl.M1(getContext())) {
            super.show();
            d1a.d(new ix4((Object) this, (byte) 29));
            this.P = true;
            a(true, null);
        }
    }
}
