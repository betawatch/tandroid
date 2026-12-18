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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xx8 extends Dialog {
    public float H;
    public float I;
    public final x95 J;
    public final jn0 K;
    public ug7 L;
    public boolean M;
    public vx8 N;
    public wx8 O;
    public bf2 P;
    public float Q;
    public float R;
    public boolean S;
    public byte[] T;
    public hk9 U;
    public ViewGroup V;
    public float W;
    public ViewGroup X;
    public float Y;
    public boolean Z;
    public final Activity a;
    public float a0;
    public final f6c b;
    public float b0;
    public final ux8 c;
    public boolean c0;
    public final ux8 d;
    public float d0;
    public final ux8 e;
    public float e0;
    public final jt1 f;
    public boolean f0;
    public boolean g0;
    public final TextView h;
    public boolean h0;
    public sv1 i0;
    public ValueAnimator j0;
    public ValueAnimator k0;
    public final th7 n;
    public u16 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public xx8(Activity activity, f6c f6cVar) {
        super(activity, R.style.TransparentDialog);
        this.r = u16.e;
        this.Q = 0.0f;
        this.R = 0.0f;
        this.W = -1.0f;
        this.Y = -1.0f;
        this.g0 = false;
        this.a = activity;
        this.b = f6cVar;
        ux8 ux8Var = new ux8(this, activity, (byte) 0);
        this.c = ux8Var;
        ux8Var.setOnClickListener(new k67(this, (byte) 26));
        x95 x95Var = new x95();
        this.J = x95Var;
        jn0 jn0Var = new jn0(x95Var, x95Var, x95Var);
        this.K = jn0Var;
        jn0Var.h = new s3d(ux8Var);
        jn0Var.i = ux8Var;
        byte b = 1;
        ux8 ux8Var2 = new ux8(this, activity, b);
        this.d = ux8Var2;
        ux8Var2.setClipToPadding(false);
        ux8Var.addView(ux8Var2, zdf.e(-1, -1, v18.D1));
        jt1 jt1Var = new jt1((byte) 6, activity, this);
        this.f = jt1Var;
        jt1Var.setAdapter(new ap0((byte) 4, activity, this));
        ux8Var2.addView(jt1Var, zdf.e(-1, -1, v18.D1));
        ux8 ux8Var3 = new ux8(this, activity, (byte) 2);
        this.e = ux8Var3;
        ux8Var2.addView(ux8Var3, zdf.e(-1, -1, v18.D1));
        th7 th7Var = new th7(activity, f6cVar);
        this.n = th7Var;
        th7Var.a(0, on6.M0(2131746774, null));
        th7Var.a(1, on6.M0(2131746773, null));
        ux8Var2.addView(th7Var, zdf.e(-1, 66, 80));
        th7Var.setOnTabClick(new hi7(jt1Var, (byte) 16));
        hn0 c = jn0Var.c(th7Var, null, false);
        c.q(pfe.k(f6cVar));
        c.W.e = true;
        c.r(cm.M(8.0f));
        c.s(cm.M(16.0f));
        th7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(th7Var.getColor());
        textView.setText(on6.M0(2131746775, null));
        textView.setGravity(17);
        ux8Var2.addView(textView, zdf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        it8 it8Var = new it8(this, b);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(ux8Var, it8Var);
    }

    public final void a(boolean z, px8 px8Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: qx8
            public final /* synthetic */ xx8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                xx8 xx8Var = this.b;
                switch (b3) {
                    case 0:
                        xx8Var.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        xx8Var.c.invalidate();
                        xx8Var.d.invalidate();
                        vx8 vx8Var = xx8Var.N;
                        if (vx8Var != null) {
                            vx8Var.invalidate();
                        }
                        xx8Var.e();
                        break;
                    default:
                        xx8Var.I = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.j0.addListener(new px((Object) this, z, (Object) px8Var, (byte) 7));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.j0;
        i83 i83Var = i83.h;
        valueAnimator3.setInterpolator(i83Var);
        this.j0.setDuration(j);
        this.j0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I, z ? 1.0f : 0.0f);
        this.k0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: qx8
            public final /* synthetic */ xx8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                xx8 xx8Var = this.b;
                switch (b3) {
                    case 0:
                        xx8Var.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        xx8Var.c.invalidate();
                        xx8Var.d.invalidate();
                        vx8 vx8Var = xx8Var.N;
                        if (vx8Var != null) {
                            vx8Var.invalidate();
                        }
                        xx8Var.e();
                        break;
                    default:
                        xx8Var.I = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.k0.addListener(new ro4((byte) 22, this, z));
        this.k0.setDuration((long) (j * 1.5f));
        this.k0.setInterpolator(i83Var);
        this.k0.start();
    }

    public final void b(boolean z) {
        bf2 bf2Var;
        hk9 hk9Var;
        if (z && (hk9Var = this.U) != null && hk9Var.getReactionsWindow() != null && !this.U.getReactionsWindow().r) {
            this.U.b();
            return;
        }
        if (this.g0) {
            return;
        }
        this.g0 = true;
        this.c0 = false;
        jt1 jt1Var = this.f;
        jt1Var.l();
        boolean z2 = jt1Var.getCurrentPosition() == 1;
        if (!z) {
            bf2 bf2Var2 = this.P;
            if (bf2Var2 != null) {
                bf2Var2.setVisibility(0);
                bf2 bf2Var3 = this.P;
                bf2Var3.j6 = null;
                bf2Var3.invalidate();
            }
        } else if (z2 && (bf2Var = this.P) != null) {
            bf2Var.setVisibility(4);
            this.P.invalidate();
        }
        this.h0 = !z;
        d();
        a(false, new px8(this, z2));
        this.c.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.c0) {
            return;
        }
        ux8 ux8Var = this.c;
        if (ux8Var.getWidth() > 0) {
            bf2 bf2Var = this.P;
            if (bf2Var != null) {
                int[] iArr = new int[2];
                bf2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                u16 u16Var = this.r;
                this.a0 = i - u16Var.a;
                float f = iArr[1] - u16Var.b;
                this.b0 = f;
                if (!this.f0) {
                    this.f0 = true;
                    this.d0 = f;
                    if (this.X != null) {
                        float height = f + this.P.getHeight() + this.X.getHeight();
                        int height2 = ux8Var.getHeight();
                        u16 u16Var2 = this.r;
                        if (height > ((height2 - u16Var2.b) - u16Var2.d) - cm.M(66.0f)) {
                            int height3 = ux8Var.getHeight();
                            u16 u16Var3 = this.r;
                            this.d0 = ((((height3 - u16Var3.b) - u16Var3.d) - cm.M(66.0f)) - this.P.getHeight()) - this.X.getHeight();
                        }
                    }
                    int Y1 = this.N.Y1(this.T);
                    this.N.X1(Y1);
                    float W1 = this.N.W1(Y1);
                    float f2 = this.b0;
                    this.e0 = f2;
                    float f3 = (int) W1;
                    float f4 = f2 + f3;
                    int height4 = ux8Var.getHeight();
                    u16 u16Var4 = this.r;
                    int M = ((height4 - u16Var4.b) - u16Var4.d) - cm.M(78.0f);
                    TextView textView = this.h;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = ux8Var.getHeight();
                        u16 u16Var5 = this.r;
                        this.e0 = ((((height5 - u16Var5.b) - u16Var5.d) - cm.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.V != null) {
                        float height6 = this.e0 + f3 + r3.getHeight();
                        int height7 = ux8Var.getHeight();
                        u16 u16Var6 = this.r;
                        if (height6 > (((height7 - u16Var6.b) - u16Var6.d) - cm.M(78.0f)) - textView.getHeight()) {
                            int height8 = ux8Var.getHeight();
                            u16 u16Var7 = this.r;
                            this.e0 = (((((height8 - u16Var7.b) - u16Var7.d) - cm.M(78.0f)) - textView.getHeight()) - r1) - this.V.getHeight();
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
        jt1 jt1Var = this.f;
        float positionAnimated = jt1Var.getPositionAnimated();
        float X1 = cm.X1(positionAnimated, 0, -jt1Var.getWidth());
        float X12 = cm.X1(positionAnimated, jt1Var.getWidth(), 0);
        if (this.c0) {
            ViewGroup viewGroup = this.X;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.b0;
                this.d0 = f;
                float height = f + this.P.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                ux8 ux8Var = this.c;
                int height2 = ux8Var.getHeight();
                u16 u16Var = this.r;
                if (height > ((height2 - u16Var.b) - u16Var.d) - cm.M(66.0f)) {
                    int height3 = ux8Var.getHeight();
                    u16 u16Var2 = this.r;
                    this.d0 = ((((height3 - u16Var2.b) - u16Var2.d) - cm.M(66.0f)) - this.P.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.O.setTranslationX(cm.U1(this.a0, 0.0f, this.h0 ? 1.0f : this.H) + X12);
        this.O.setTranslationY(cm.U1(this.b0, this.d0, this.h0 ? 1.0f : this.H));
        ViewGroup viewGroup2 = this.X;
        ux8 ux8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.M;
            wx8 wx8Var = this.O;
            if (z) {
                viewGroup2.setTranslationX(((this.O.getPollButtonsLeft() + ((X12 + 0.0f) + wx8Var.getLeft())) - cm.M(8.0f)) - this.X.getLeft());
            } else {
                viewGroup2.setTranslationX((((X12 + 0.0f) + (wx8Var.f3() ? cm.M(48.0f) : 0)) + this.O.getLeft()) - this.X.getLeft());
            }
            this.Y = ux8Var2.getMeasuredWidth() - (this.X.getX() - X12);
            this.X.setTranslationY(((this.O.getY() + this.O.getHeight()) - this.X.getTop()) - ux8Var2.getTop());
            this.X.setAlpha(this.H);
            float U1 = cm.U1(0.75f, 1.0f, this.H);
            this.X.setScaleX(U1);
            this.X.setScaleY(U1);
        }
        this.N.setTranslationX(cm.U1(this.a0, 0.0f, this.h0 ? 1.0f : this.H) + X1);
        this.N.setTranslationY(cm.U1(this.b0, this.e0, this.h0 ? 1.0f : this.H));
        if (this.V != null) {
            int Y1 = this.N.Y1(this.T);
            this.N.X1(Y1);
            float W1 = this.N.W1(Y1);
            boolean z2 = this.M;
            ViewGroup viewGroup3 = this.V;
            vx8 vx8Var = this.N;
            if (z2) {
                viewGroup3.setTranslationX(((this.N.getPollButtonsLeft() + ((X1 + 0.0f) + vx8Var.getLeft())) - cm.M(8.0f)) - this.V.getLeft());
            } else {
                viewGroup3.setTranslationX((((X1 + 0.0f) + (vx8Var.f3() ? cm.M(48.0f) : 0)) + this.N.getLeft()) - this.V.getLeft());
            }
            this.W = ux8Var2.getMeasuredWidth() - (this.V.getX() - X12);
            this.V.setTranslationY(((this.N.getY() + ((int) W1)) - this.V.getTop()) - ux8Var2.getTop());
            this.V.setAlpha(this.H);
            float U12 = cm.U1(0.75f, 1.0f, this.H);
            this.V.setScaleX(U12);
            this.V.setScaleY(U12);
        }
        if (this.h0) {
            this.O.setAlpha(this.H);
            this.N.setAlpha(this.H);
        }
        if (this.U != null) {
            float max = X12 + Math.max(0.0f, ((this.O.getBoundsLeft() + this.O.getBoundsRight()) / 2.0f) - (this.U.getWidth() * 0.8f));
            this.U.setTranslationX(max);
            this.U.setTranslationY(Math.max(0.0f, ((this.O.getY() - this.U.getHeight()) + cm.M(22.0f)) - ux8Var2.getTop()));
            this.U.setAlpha(this.H);
            View windowView = this.U.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.H);
            }
        }
        TextView textView = this.h;
        textView.setTranslationX(X1);
        textView.setAlpha(this.H);
        th7 th7Var = this.n;
        th7Var.setSelectedTab(positionAnimated);
        th7Var.setAlpha(this.H);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ux8 ux8Var = this.c;
        setContentView(ux8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = v18.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        cm.m(attributes);
        window.setAttributes(attributes);
        ux8Var.setSystemUiVisibility(1284);
        cm.m3(ux8Var, !j6c.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (cm.N1(getContext())) {
            super.show();
            cba.d(new k25((Object) this, (byte) 29));
            this.S = true;
            a(true, null);
        }
    }
}
