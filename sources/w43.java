// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class w43 extends FrameLayout {
    public final a53 E;
    public boolean F;
    public final jgb a;
    public fe8 b;
    public final lm c;
    public final lm d;
    public final v43 e;
    public final FrameLayout f;
    public final o43 h;
    public final z43 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public w43(Context context, jgb jgbVar) {
        super(context);
        this.s = 0.0f;
        final byte b = 2;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.E = new a53();
        this.a = jgbVar;
        v43 v43Var = new v43(this, context);
        this.e = v43Var;
        q53 q53Var = q53.h;
        this.c = new lm(v43Var, 0L, 320L, q53Var);
        this.d = new lm(v43Var, 0L, 320L, q53Var);
        final byte b2 = 1;
        o43 o43Var = new o43(this, context, b2);
        this.h = o43Var;
        o43Var.setListener(new yl6(this, (byte) 23));
        addView(o43Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, uxe.e(-1, -1, nr7.D1));
        z43 z43Var = new z43(context);
        this.n = z43Var;
        z43Var.setListener(new p43(this, b2));
        frameLayout.addView(z43Var, uxe.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, uxe.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        et2.s(textView, 1, 14.0f);
        final byte b3 = 0;
        textView.setBackground(ctb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(ve6.M0(2131752562, null));
        textView.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView, uxe.e(-2, -1, nr7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: u43
            public final /* synthetic */ w43 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                w43 w43Var = this.b;
                switch (b4) {
                    case 0:
                        ((ggb) w43Var).G.l0(-1, false, true);
                        break;
                    case 1:
                        w43Var.h.l(true);
                        z43 z43Var2 = w43Var.n;
                        z43Var2.setRotated(false);
                        z43Var2.setMirrored(false);
                        z43Var2.b(0.0f);
                        break;
                    default:
                        fe8 fe8Var = w43Var.b;
                        if (fe8Var != null) {
                            fe8Var.J0 = new kr6();
                            w43Var.h.a(w43Var.b.J0);
                            fe8 fe8Var2 = w43Var.b;
                            fe8Var2.J0.z = fe8Var2.getOrientation();
                            w43Var.b.k();
                            w43Var.b.requestLayout();
                            w43Var.b.B0.requestLayout();
                            w43Var.b.B0.invalidate();
                            w43Var.b.B0.post(new od2(w43Var, (byte) 23));
                        }
                        ((ggb) w43Var).G.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setBackground(ctb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(ve6.M0(2131751653, null));
        textView2.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView2, uxe.e(-2, -1, nr7.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: u43
            public final /* synthetic */ w43 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                w43 w43Var = this.b;
                switch (b4) {
                    case 0:
                        ((ggb) w43Var).G.l0(-1, false, true);
                        break;
                    case 1:
                        w43Var.h.l(true);
                        z43 z43Var2 = w43Var.n;
                        z43Var2.setRotated(false);
                        z43Var2.setMirrored(false);
                        z43Var2.b(0.0f);
                        break;
                    default:
                        fe8 fe8Var = w43Var.b;
                        if (fe8Var != null) {
                            fe8Var.J0 = new kr6();
                            w43Var.h.a(w43Var.b.J0);
                            fe8 fe8Var2 = w43Var.b;
                            fe8Var2.J0.z = fe8Var2.getOrientation();
                            w43Var.b.k();
                            w43Var.b.requestLayout();
                            w43Var.b.B0.requestLayout();
                            w43Var.b.B0.invalidate();
                            w43Var.b.B0.post(new od2(w43Var, (byte) 23));
                        }
                        ((ggb) w43Var).G.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(gl.o());
        textView3.setBackground(ctb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(ve6.M0(2131744334, null));
        textView3.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView3, uxe.e(-2, -1, nr7.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: u43
            public final /* synthetic */ w43 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                w43 w43Var = this.b;
                switch (b4) {
                    case 0:
                        ((ggb) w43Var).G.l0(-1, false, true);
                        break;
                    case 1:
                        w43Var.h.l(true);
                        z43 z43Var2 = w43Var.n;
                        z43Var2.setRotated(false);
                        z43Var2.setMirrored(false);
                        z43Var2.b(0.0f);
                        break;
                    default:
                        fe8 fe8Var = w43Var.b;
                        if (fe8Var != null) {
                            fe8Var.J0 = new kr6();
                            w43Var.h.a(w43Var.b.J0);
                            fe8 fe8Var2 = w43Var.b;
                            fe8Var2.J0.z = fe8Var2.getOrientation();
                            w43Var.b.k();
                            w43Var.b.requestLayout();
                            w43Var.b.B0.requestLayout();
                            w43Var.b.B0.invalidate();
                            w43Var.b.B0.post(new od2(w43Var, (byte) 23));
                        }
                        ((ggb) w43Var).G.l0(-1, false, true);
                        break;
                }
            }
        });
        new LinearLayout(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        fe8 fe8Var = this.b;
        if (fe8Var == null) {
            return 1;
        }
        return (fe8Var.getOrientation() == 90 || this.b.getOrientation() == 270) ? this.b.getContentWidth() : this.b.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        fe8 fe8Var = this.b;
        if (fe8Var == null) {
            return 1;
        }
        return (fe8Var.getOrientation() == 90 || this.b.getOrientation() == 270) ? this.b.getContentHeight() : this.b.getContentWidth();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public float getAppearProgress() {
        return this.s;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float M = gl.M(52.0f);
        o43 o43Var = this.h;
        o43Var.setTopPadding(M);
        o43Var.setBottomPadding(gl.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(fe8 fe8Var) {
        if (fe8Var == null) {
            return;
        }
        this.b = fe8Var;
        setVisibility(0);
        this.F = false;
        o43 o43Var = this.h;
        o43Var.K = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        fe8Var.getLocationOnScreen(this.y);
        kr6 kr6Var = fe8Var.J0;
        if (kr6Var == null) {
            kr6Var = null;
        }
        o43Var.p(fe8Var.getOrientation(), this.E, kr6Var);
        float rotation = o43Var.getRotation();
        z43 z43Var = this.n;
        z43Var.setRotation(rotation);
        lm lmVar = this.c;
        if (kr6Var != null) {
            z43Var.b(kr6Var.d);
            z43Var.setRotated(kr6Var.k != 0);
            z43Var.setMirrored(kr6Var.l);
            lmVar.f(kr6Var.l, false);
        } else {
            z43Var.b(0.0f);
            z43Var.setRotated(false);
            z43Var.setMirrored(false);
            lmVar.getClass();
            lmVar.e(false, 0.0f);
        }
        o43Var.r(false);
        v43 v43Var = this.e;
        v43Var.setVisibility(0);
        v43Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        o43 o43Var = this.h;
        CropAreaView cropAreaView = o43Var.a;
        CropAreaView cropAreaView2 = o43Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
