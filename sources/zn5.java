// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class zn5 extends FrameLayout {
    public int A0;
    public int B0;
    public float C0;
    public boolean D0;
    public boolean E0;
    public ValueAnimator F0;
    public long G0;
    public ym5 H;
    public boolean H0;
    public ym5 I;
    public float I0;
    public final hl5 J;
    public float J0;
    public final pj5 K;
    public boolean K0;
    public final ArrayList L;
    public boolean L0;
    public final wga M;
    public float M0;
    public final df0 N;
    public ValueAnimator N0;
    public final TextView O;
    public final UndoView[] O0;
    public boolean P;
    public boolean P0;
    public long Q;
    public boolean Q0;
    public float R;
    public ValueAnimator R0;
    public float S;
    public long S0;
    public float T;
    public rb5 T0;
    public float U;
    public float V;
    public boolean W;
    public final int a;
    public boolean a0;
    public boolean b;
    public boolean b0;
    public float c;
    public boolean c0;
    public long d;
    public float d0;
    public gh2 e;
    public final GradientDrawable e0;
    public boolean f;
    public final GradientDrawable f0;
    public final e93 g0;
    public long h;
    public final TextView h0;
    public final TextView i0;
    public final eb1 j0;
    public boolean k0;
    public final z04 l0;
    public fh2 m0;
    public float n;
    public final yl5 n0;
    public final d71 o0;
    public final e7 p0;
    public final View q0;
    public ValueAnimator r;
    public final View r0;
    public boolean s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final ImageView w;
    public float w0;
    public final LongSparseIntArray x;
    public boolean x0;
    public final rp y;
    public float y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public zn5(LaunchActivity launchActivity, hl5 hl5Var, pj5 pj5Var, ArrayList arrayList, fh2 fh2Var, yl5 yl5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new rp((int[]) null);
        this.S = 1.0f;
        final byte b = 1;
        this.c0 = true;
        final tj5 tj5Var = (tj5) this;
        this.l0 = new z04(tj5Var, (byte) 15);
        this.C0 = 1.0f;
        byte b2 = 2;
        this.O0 = new UndoView[2];
        this.J = hl5Var;
        this.K = pj5Var;
        this.L = arrayList;
        this.m0 = fh2Var;
        this.n0 = yl5Var;
        d71 d71Var = new d71(launchActivity, b2);
        this.o0 = d71Var;
        ag0 ag0Var = new ag0(false);
        ag0Var.a(-1);
        d71Var.setImageDrawable(ag0Var);
        d71Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        d71Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        d71Var.setBackground(l8c.d0(or2.p(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.q0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, or2.p(-16777216, j38.y1)});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, mgf.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.r0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, or2.p(-16777216, j38.y1)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, mgf.e(j38.p2, -1, 5));
        addView(d71Var, mgf.e(56, -1, 51));
        final Object[] objArr = 0 == true ? 1 : 0;
        d71Var.setOnClickListener(new View.OnClickListener() { // from class: vn5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = objArr;
                tj5 tj5Var2 = tj5Var;
                switch (b3) {
                    case 0:
                        tj5Var2.U0.onBackPressed();
                        break;
                    default:
                        if (tj5Var2.b) {
                            boolean z = !tj5Var2.f;
                            tj5Var2.f = z;
                            tj5Var2.g0.a(z, true);
                            tj5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        e7 e7Var = new e7(b2, launchActivity, tj5Var);
        this.p0 = e7Var;
        int M = cn.M(20.0f);
        int p = or2.p(-1, 100);
        l4a h0 = l8c.h0(M, M, M, M, 0, p, p);
        eb1 eb1Var = new eb1((Object) tj5Var, (Context) launchActivity, (Object) h0, (byte) 8);
        this.j0 = eb1Var;
        eb1Var.setOnClickListener(new View.OnClickListener() { // from class: vn5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                tj5 tj5Var2 = tj5Var;
                switch (b3) {
                    case 0:
                        tj5Var2.U0.onBackPressed();
                        break;
                    default:
                        if (tj5Var2.b) {
                            boolean z = !tj5Var2.f;
                            tj5Var2.f = z;
                            tj5Var2.g0.a(z, true);
                            tj5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        h0.setCallback(eb1Var);
        addView(eb1Var);
        e93 e93Var = new e93(launchActivity, R.drawable.msg_pin_filled);
        this.g0 = e93Var;
        float f = -cn.M(1.0f);
        float M2 = cn.M(2.0f);
        float M3 = cn.M(1.0f);
        e93Var.i = f;
        e93Var.j = M2;
        e93Var.k = M3;
        e93Var.invalidateSelf();
        e7Var.setImageDrawable(e93Var);
        e7Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        addView(e7Var, mgf.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.h0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cn.o());
        textView.setText(xo6.M0(2131752542, null));
        TextView textView2 = new TextView(launchActivity);
        this.i0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(cn.o());
        textView2.setText(xo6.M0(2131752541, null));
        addView(textView, mgf.e(-2, -2, 51));
        addView(textView2, mgf.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(xo6.M0(2131754803, null));
        int M4 = cn.M(4.0f);
        imageView.setPadding(M4, M4, M4, M4);
        imageView.setBackground(l8c.d0(or2.p(-1, 55), 1, -1));
        imageView.setOnClickListener(new yk3(tj5Var, yl5Var, (byte) 28));
        addView(imageView, mgf.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        wga wgaVar = new wga(tj5Var, launchActivity, l8c.Z(cn.M(18.0f), or2.p(l8c.v0(null, l8c.ch, false), j38.h3)), (byte) 19);
        this.M = wgaVar;
        df0 df0Var = new df0(launchActivity, true);
        this.N = df0Var;
        df0Var.setStyle(10);
        wgaVar.setClipChildren(false);
        wgaVar.setClipToPadding(false);
        wgaVar.addView(df0Var, mgf.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.O = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        wgaVar.addView(textView3, mgf.e(-2, -2, 16));
        addView(wgaVar, mgf.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.O0[i] = new iv1(tj5Var, launchActivity);
            this.O0[i].setHideAnimationType(2);
            this.O0[i].setAdditionalTranslationY(cn.M(10.0f));
            addView(this.O0[i], mgf.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.j0.setVisibility(8);
        setIsTablet(yl5.u5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiVisible(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            yl5 yl5Var = ((tj5) this).U0;
            if (yl5Var.S3 != null) {
                yl5Var.n5.a(!r1.c0, true);
            }
            z04 z04Var = this.l0;
            if (!z || !this.b) {
                this.k0 = false;
                cn.r(z04Var);
            } else if (!this.k0) {
                this.k0 = true;
                cn.h3(z04Var, 3000L);
            }
            ym5 ym5Var = this.H;
            if (ym5Var != null) {
                ym5Var.requestLayout();
            }
        }
    }

    public final void b(boolean z) {
        ValueAnimator ofFloat;
        byte b = 0;
        if (this.K0) {
            this.K0 = false;
            float f = this.M0;
            byte b2 = 1;
            float[] fArr = new float[2];
            if (z) {
                fArr[0] = f;
                fArr[1] = 0.0f;
                ofFloat = ValueAnimator.ofFloat(fArr);
            } else {
                fArr[0] = f;
                fArr[1] = 0.0f;
                ofFloat = ValueAnimator.ofFloat(fArr);
            }
            this.N0 = ofFloat;
            ofFloat.addUpdateListener(new wn5(this, b));
            this.N0.addListener(new yn5(this, b2));
            ValueAnimator valueAnimator = this.N0;
            m93 m93Var = m93.f;
            valueAnimator.setInterpolator(m93Var);
            this.N0.setDuration(z ? 350L : 200L);
            this.N0.setInterpolator(m93Var);
            ym5 ym5Var = this.H;
            if (ym5Var != null) {
                um5 um5Var = ym5Var.a;
                ValueAnimator valueAnimator2 = this.N0;
                if (um5Var.I) {
                    um5Var.K.add(valueAnimator2);
                } else {
                    valueAnimator2.start();
                }
            } else {
                this.N0.start();
            }
            this.h = System.currentTimeMillis();
        }
        this.L0 = false;
    }

    public final boolean c() {
        return (this.f || System.currentTimeMillis() - this.h <= 2000 || this.K0 || this.x0) ? false : true;
    }

    public final void d() {
        ym5 ym5Var = this.H;
        if (ym5Var != null) {
            if (ym5Var.r0 || ym5Var.s0 != 0.0f) {
                ym5Var.r0 = false;
                ym5Var.s0 = 0.0f;
                ym5Var.a.invalidate();
                ym5Var.invalidate();
            }
            this.H.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ym5 ym5Var;
        ym5 ym5Var2;
        ym5 ym5Var3;
        UndoView[] undoViewArr;
        if (yl5.u5) {
            this.W = true;
            super.dispatchDraw(canvas);
            this.W = false;
        }
        this.a0 = true;
        super.dispatchDraw(canvas);
        this.a0 = false;
        if (this.I != null || this.H != null) {
            hl5 hl5Var = this.J;
            float y = hl5Var.getY() - getTop();
            float measuredHeight = (hl5Var.getMeasuredHeight() + y) - hl5Var.getTranslationY();
            float f = this.c;
            canvas.save();
            boolean z = yl5.u5;
            if (!z && (ym5Var = this.H) != null && !ym5Var.S && ym5Var.c != null) {
                float f2 = 1.0f - f;
                canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            } else if (z) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            ym5 ym5Var4 = this.I;
            if (ym5Var4 != null && ym5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.I.getX(), this.I.getY());
                this.I.draw(canvas);
                canvas.restore();
            }
            ym5 ym5Var5 = this.H;
            if (ym5Var5 != null && ym5Var5.getParent() != null) {
                if (this.H.getAlpha() != 1.0f) {
                    RectF rectF = cn.P;
                    rectF.set(this.H.getX(), this.H.getY(), this.H.getX() + this.H.getMeasuredWidth(), this.H.getY() + this.H.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.H.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                boolean z2 = this.K0 || this.N0 != null;
                if (z2) {
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - ((yl5.t5 || yl5.u5) ? 0 : cn.M(90.0f)));
                }
                canvas.translate(this.H.getX(), this.H.getY());
                ym5 ym5Var6 = this.H;
                float f3 = this.M0;
                if (ym5Var6.r0 != z2 || ym5Var6.s0 != f3) {
                    ym5Var6.r0 = z2;
                    ym5Var6.s0 = f3;
                    ym5Var6.a.invalidate();
                    ym5Var6.invalidate();
                }
                this.H.i(this.C0, this.y0, this.z0, this.v0, this.w0, this.D0 || this.F0 != null);
                this.H.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        for (int i = 0; i < 2; i++) {
            UndoView[] undoViewArr2 = this.O0;
            if (undoViewArr2[i].getVisibility() == 0) {
                canvas.save();
                float f4 = yl5.t5 ? 0.0f : (1.0f - this.d0) * (-cn.M(90.0f));
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), ((getMeasuredHeight() - (yl5.t5 ? 0 : cn.M(90.0f))) + f4) - cn.M(18.0f));
                if (this.Q0) {
                    canvas.translate(undoViewArr2[i].getX() - cn.M(8.0f), undoViewArr2[i].getY() - cn.M(8.0f));
                } else {
                    canvas.translate(undoViewArr2[i].getX() - cn.M(8.0f), ((undoViewArr2[i].getY() - (yl5.t5 ? 0 : cn.M(90.0f))) + f4) - cn.M(26.0f));
                }
                if (undoViewArr2[i].getAlpha() != 1.0f) {
                    undoViewArr = undoViewArr2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, undoViewArr2[i].getMeasuredWidth(), undoViewArr2[i].getMeasuredHeight(), (int) (undoViewArr2[i].getAlpha() * 255.0f), 31);
                } else {
                    undoViewArr = undoViewArr2;
                    canvas.save();
                }
                canvas.scale(undoViewArr[i].getScaleX(), undoViewArr[i].getScaleY(), undoViewArr[i].getMeasuredWidth() / 2.0f, undoViewArr[i].getMeasuredHeight() / 2.0f);
                undoViewArr[i].draw(canvas);
                canvas.restore();
                canvas.restore();
            }
        }
        float f5 = (1.0f - this.d0) * this.c;
        ValueAnimator valueAnimator = this.R0;
        GradientDrawable gradientDrawable = this.e0;
        GradientDrawable gradientDrawable2 = this.f0;
        if (valueAnimator == null || (ym5Var2 = this.I) == null || (ym5Var3 = this.H) == null) {
            ym5 ym5Var7 = this.H;
            float f6 = 255.0f * f5;
            if (ym5Var7 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - ym5Var7.d0) * f6));
                gradientDrawable2.setAlpha((int) ((1.0f - this.H.d0) * f6));
            } else {
                int i2 = (int) f6;
                gradientDrawable.setAlpha(i2);
                gradientDrawable2.setAlpha(i2);
            }
        } else {
            boolean z3 = ym5Var2.c0;
            boolean z4 = ym5Var3.c0;
            int alpha = (int) ((z3 != z4 ? (!z4 ? 1.0f - ym5Var3.getAlpha() : ym5Var3.getAlpha()) * f5 : !z4 ? 0.0f : f5) * 255.0f);
            gradientDrawable.setAlpha(alpha);
            gradientDrawable2.setAlpha(alpha);
        }
        this.o0.setAlpha(f5);
        fh2 fh2Var = this.m0;
        e7 e7Var = this.p0;
        ImageView imageView = this.w;
        if (fh2Var == null || !fh2Var.b.rtmp_stream) {
            e7Var.setAlpha(f5);
            e7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        } else {
            e7Var.setAlpha(0.0f);
            e7Var.setVisibility(4);
            imageView.setAlpha(f5);
            imageView.setVisibility(0);
            if (yl5.t5) {
                imageView.setTranslationX((1.0f - this.d0) * (-cn.M(72.0f)));
            } else {
                imageView.setTranslationX(0.0f);
            }
        }
        int measuredWidth = getMeasuredWidth();
        TextView textView = this.h0;
        float measuredWidth2 = measuredWidth - textView.getMeasuredWidth();
        int measuredWidth3 = getMeasuredWidth();
        TextView textView2 = this.i0;
        float measuredWidth4 = measuredWidth3 - textView2.getMeasuredWidth();
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - cn.M(1.0f);
        e93 e93Var = this.g0;
        float f7 = e93Var.g;
        float z5 = (rl4.z(1.0f, f7, measuredWidth2, measuredWidth4 * f7) - cn.M(21.0f)) - (yl5.u5 ? cn.M(328.0f) : yl5.t5 ? cn.M(180.0f) : 0);
        textView.setTranslationX(z5);
        textView2.setTranslationX(z5);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        eb1 eb1Var = this.j0;
        eb1Var.setTranslationX(z5 - cn.M(36.0f));
        eb1Var.setTranslationY((a.getCurrentActionBarHeight() - eb1Var.getMeasuredHeight()) / 2.0f);
        e7Var.setTranslationX(z5 - cn.M(44.0f));
        textView.setAlpha((1.0f - e93Var.g) * f5);
        textView2.setAlpha(e93Var.g * f5);
        eb1Var.setAlpha(f5);
        float f8 = this.S;
        wga wgaVar = this.M;
        if (f8 != 1.0f) {
            float f9 = f8 + 0.07272727f;
            this.S = f9;
            if (f9 > 1.0f) {
                this.S = 1.0f;
            } else {
                invalidate();
            }
            wgaVar.invalidate();
        }
        boolean z6 = this.P;
        float f10 = this.R;
        if (z6) {
            if (f10 != 1.0f) {
                float f11 = f10 + 0.10666667f;
                this.R = f11;
                if (f11 > 1.0f) {
                    this.R = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f10 != 0.0f) {
            float f12 = f10 - 0.10666667f;
            this.R = f12;
            if (f12 < 0.0f) {
                this.R = 0.0f;
            } else {
                invalidate();
            }
        }
        if (yl5.t5) {
            wgaVar.setTranslationY(cn.M(16.0f));
        } else {
            wgaVar.setTranslationY((cn.M(8.0f) * this.d0) + ((1.0f - this.d0) * a.getCurrentActionBarHeight()) + cn.M(8.0f));
        }
        wgaVar.setAlpha(this.R * this.c);
        wgaVar.setScaleX((this.R * 0.5f) + 0.5f);
        wgaVar.setScaleY((this.R * 0.5f) + 0.5f);
        if (yl5.u5) {
            this.b0 = true;
            super.dispatchDraw(canvas);
            this.b0 = false;
        } else {
            super.dispatchDraw(canvas);
        }
        pj5 pj5Var = this.K;
        if (pj5Var.getVisibility() == 0) {
            for (int i3 = 0; i3 < pj5Var.getChildCount(); i3++) {
                dm5 dm5Var = (dm5) pj5Var.getChildAt(i3);
                if (dm5Var.getVisibility() == 0 && dm5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(pj5Var.getX() + dm5Var.getX(), pj5Var.getY() + dm5Var.getY());
                    canvas.scale(dm5Var.getScaleX(), dm5Var.getScaleY(), dm5Var.getMeasuredWidth() / 2.0f, dm5Var.getMeasuredHeight() / 2.0f);
                    dm5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.a0;
        hl5 hl5Var = this.J;
        if (!z) {
            UndoView[] undoViewArr = this.O0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof ym5) {
                    ym5 ym5Var = (ym5) view;
                    if (ym5Var != this.H && ym5Var != this.I && !this.b0 && !ym5Var.B0) {
                        if (ym5Var.c == null) {
                            if (!yl5.u5) {
                                return super.drawChild(canvas, view, j);
                            }
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                        float y = hl5Var.getY() - getTop();
                        float measuredHeight = (hl5Var.getMeasuredHeight() + y) - hl5Var.getTranslationY();
                        float f = this.c;
                        if (ym5Var.d == null) {
                            f = 0.0f;
                        }
                        canvas.save();
                        float f2 = 1.0f - f;
                        canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
                        boolean drawChild2 = super.drawChild(canvas, view, j);
                        canvas.restore();
                        return drawChild2;
                    }
                } else if (!this.W) {
                    return super.drawChild(canvas, view, j);
                }
            }
        } else if ((view instanceof ym5) && ((ym5) view).B0) {
            float y2 = hl5Var.getY() - getTop();
            float measuredHeight2 = (hl5Var.getMeasuredHeight() + y2) - hl5Var.getTranslationY();
            canvas.save();
            canvas.clipRect(0.0f, y2, getMeasuredWidth(), measuredHeight2);
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        return true;
    }

    public final void e(ym5 ym5Var) {
        this.L.remove(ym5Var);
        long F1 = fi7.F1(ym5Var.x.a.peer);
        this.x.put(F1, r2.get(F1, 0) - 1);
    }

    public final void f() {
        zn5 zn5Var;
        if (this.D0) {
            this.D0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.F0 = ofFloat;
            zn5Var = this;
            ofFloat.addUpdateListener(new j25(zn5Var, this.C0, this.v0, this.w0, (byte) 1));
            zn5Var.F0.addListener(new yn5(zn5Var, (byte) 2));
            zn5Var.F0.setDuration(350L);
            zn5Var.F0.setInterpolator(m93.f);
            zn5Var.F0.start();
            zn5Var.h = System.currentTimeMillis();
        } else {
            zn5Var = this;
        }
        zn5Var.E0 = false;
        zn5Var.x0 = false;
    }

    public abstract void g(boolean z);

    public UndoView getUndoView() {
        UndoView[] undoViewArr = this.O0;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(2, true);
            removeView(undoViewArr[0]);
            addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0205  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(gh2 gh2Var) {
        long F1;
        ym5 ym5Var;
        ym5 ym5Var2;
        um5 um5Var;
        fm5 fm5Var;
        dm5 dm5Var;
        fm5 fm5Var2;
        gh2 gh2Var2;
        gh2 gh2Var3 = this.e;
        if (gh2Var == null) {
            if (gh2Var3 == null) {
                return;
            } else {
                F1 = 0;
            }
        } else if (gh2Var.equals(gh2Var3)) {
            return;
        } else {
            F1 = fi7.F1(gh2Var.a.peer);
        }
        ym5 ym5Var3 = this.H;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (ym5Var3 != null) {
            ArrayList arrayList = ym5Var3.p0;
            for (int i = 0; i < arrayList.size(); i++) {
                ((Runnable) arrayList.get(i)).run();
            }
            arrayList.clear();
        }
        ValueAnimator valueAnimator = this.R0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (gh2Var2 = this.e) != null) {
            sharedInstance.requestFullScreen(gh2Var2.a, false, gh2Var2.b);
        }
        this.e = gh2Var;
        byte b = 1;
        if (sharedInstance != null && gh2Var != null) {
            sharedInstance.requestFullScreen(gh2Var.a, true, gh2Var.b);
        }
        this.d = F1;
        boolean z = this.b;
        this.h = System.currentTimeMillis();
        byte b2 = 2;
        d71 d71Var = this.o0;
        yl5 yl5Var = this.n0;
        if (gh2Var == null) {
            if (this.b) {
                ValueAnimator valueAnimator2 = this.r;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.b = false;
                ym5 ym5Var4 = this.H;
                if (ym5Var4.c != null || ym5Var4.d != null || ym5Var4.e != null) {
                    gh2 gh2Var4 = ym5Var4.x;
                    if (fh2.E(gh2Var4.a, gh2Var4.b, this.m0)) {
                        this.H.h(false, true);
                    }
                }
                this.H.b(true);
                fm5 fm5Var3 = this.H.c;
                if (fm5Var3 != null) {
                    fm5Var3.setRenderer(null);
                }
                dm5 dm5Var2 = this.H.d;
                if (dm5Var2 != null) {
                    dm5Var2.setRenderer(null);
                }
                fm5 fm5Var4 = this.H.e;
                if (fm5Var4 != null) {
                    fm5Var4.setRenderer(null);
                }
                ym5 ym5Var5 = this.H;
                ym5Var5.animate().alpha(0.0f).setListener(new xn5(this, ym5Var5, b2)).setDuration(350L).start();
            }
            d71Var.setEnabled(false);
            this.f = false;
        } else {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.L;
                if (i2 >= arrayList2.size()) {
                    ym5Var = null;
                    break;
                } else {
                    if (((ym5) arrayList2.get(i2)).x.equals(gh2Var)) {
                        ym5Var = (ym5) arrayList2.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            Property property = View.ALPHA;
            e93 e93Var = this.g0;
            if (ym5Var != null) {
                ValueAnimator valueAnimator3 = this.r;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                if (this.b) {
                    this.f = false;
                    e93Var.a(false, false);
                    this.H.b(false);
                    ym5Var.b(false);
                    if (!this.Q0) {
                        ym5 ym5Var6 = this.H;
                        if (ym5Var6.c != null || ym5Var6.d != null || ym5Var6.e != null) {
                            ym5Var2 = new ym5(this, this.m0, yl5Var);
                            ym5 ym5Var7 = this.H;
                            fm5 fm5Var5 = ym5Var7.c;
                            dm5 dm5Var3 = ym5Var7.d;
                            fm5 fm5Var6 = ym5Var7.e;
                            ym5Var2.c = fm5Var5;
                            ym5Var2.d = dm5Var3;
                            ym5Var2.e = fm5Var6;
                            ym5Var2.g(this.b, false);
                            ym5Var2.j(false);
                            fm5 fm5Var7 = this.H.c;
                            if (fm5Var7 != null) {
                                fm5Var7.setRenderer(ym5Var2);
                            }
                            dm5 dm5Var4 = this.H.d;
                            if (dm5Var4 != null) {
                                dm5Var4.setRenderer(ym5Var2);
                            }
                            fm5 fm5Var8 = this.H.e;
                            if (fm5Var8 != null) {
                                fm5Var8.setRenderer(ym5Var2);
                            }
                            ym5 ym5Var8 = new ym5(this, this.m0, yl5Var);
                            ym5Var8.x = ym5Var.x;
                            fm5 fm5Var9 = ym5Var.c;
                            dm5 dm5Var5 = ym5Var.d;
                            fm5 fm5Var10 = ym5Var.e;
                            ym5Var8.c = fm5Var9;
                            ym5Var8.d = dm5Var5;
                            ym5Var8.e = fm5Var10;
                            ym5Var8.g(this.b, false);
                            ym5Var8.j(false);
                            um5Var = ym5Var8.a;
                            um5Var.d.setAlpha(1.0f);
                            um5Var.e.setAlpha(1.0f);
                            fm5Var = ym5Var.c;
                            if (fm5Var != null) {
                                fm5Var.setRenderer(ym5Var8);
                            }
                            dm5Var = ym5Var.d;
                            if (dm5Var != null) {
                                dm5Var.setRenderer(ym5Var8);
                            }
                            fm5Var2 = ym5Var.e;
                            if (fm5Var2 != null) {
                                fm5Var2.setRenderer(ym5Var8);
                            }
                            ym5Var8.I = true;
                            ym5Var8.setAlpha(0.0f);
                            this.I = this.H;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ym5Var8, (Property<ym5, Float>) property, 0.0f, 1.0f);
                            this.R0 = ofFloat;
                            ofFloat.addListener(new k8(this, ym5Var8, ym5Var, (byte) 7));
                            if (ym5Var2 != null) {
                                ym5Var2.setAlpha(0.0f);
                                ym5Var2.setScaleX(0.5f);
                                ym5Var2.setScaleY(0.5f);
                                ym5Var2.I = true;
                            }
                            qn4 qn4Var = new qn4((Object) this, (Object) ym5Var, (Object) ym5Var2, (byte) 22);
                            if (um5Var.d.c.S) {
                                cn.h3(qn4Var, 250L);
                                ym5Var8.p0.add(qn4Var);
                            } else {
                                qn4Var.run();
                            }
                            d();
                            this.H = ym5Var8;
                            ym5Var8.h(true, false);
                            j();
                        }
                    }
                    ym5Var2 = null;
                    ym5 ym5Var82 = new ym5(this, this.m0, yl5Var);
                    ym5Var82.x = ym5Var.x;
                    fm5 fm5Var92 = ym5Var.c;
                    dm5 dm5Var52 = ym5Var.d;
                    fm5 fm5Var102 = ym5Var.e;
                    ym5Var82.c = fm5Var92;
                    ym5Var82.d = dm5Var52;
                    ym5Var82.e = fm5Var102;
                    ym5Var82.g(this.b, false);
                    ym5Var82.j(false);
                    um5Var = ym5Var82.a;
                    um5Var.d.setAlpha(1.0f);
                    um5Var.e.setAlpha(1.0f);
                    fm5Var = ym5Var.c;
                    if (fm5Var != null) {
                    }
                    dm5Var = ym5Var.d;
                    if (dm5Var != null) {
                    }
                    fm5Var2 = ym5Var.e;
                    if (fm5Var2 != null) {
                    }
                    ym5Var82.I = true;
                    ym5Var82.setAlpha(0.0f);
                    this.I = this.H;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ym5Var82, (Property<ym5, Float>) property, 0.0f, 1.0f);
                    this.R0 = ofFloat2;
                    ofFloat2.addListener(new k8(this, ym5Var82, ym5Var, (byte) 7));
                    if (ym5Var2 != null) {
                    }
                    qn4 qn4Var2 = new qn4((Object) this, (Object) ym5Var, (Object) ym5Var2, (byte) 22);
                    if (um5Var.d.c.S) {
                    }
                    d();
                    this.H = ym5Var82;
                    ym5Var82.h(true, false);
                    j();
                } else {
                    this.b = true;
                    d();
                    this.H = ym5Var;
                    ym5Var.h(true, true);
                    invalidate();
                    e93Var.a(this.f, false);
                }
            } else if (this.b) {
                ym5 ym5Var9 = this.H;
                if (ym5Var9.c == null) {
                    if (!((ym5Var9.d != null) | (ym5Var9.e != null))) {
                        ym5Var9.b(true);
                        ym5 ym5Var10 = new ym5(this, this.m0, yl5Var);
                        ym5Var10.x = gh2Var;
                        ym5Var10.g(this.b, false);
                        ym5Var10.h(true, false);
                        ym5Var10.I = true;
                        ym5Var10.setAlpha(0.0f);
                        this.I = this.H;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.R0 = ofFloat3;
                        ofFloat3.addUpdateListener(new gm(this, ym5Var10, (byte) 19));
                        this.R0.addListener(new xn5(this, ym5Var10, objArr2 == true ? 1 : 0));
                        this.R0.start();
                        d();
                        this.H = ym5Var10;
                        ym5Var10.h(true, false);
                        this.H.j(false);
                        j();
                    }
                }
                ym5Var9.b(false);
                ym5 ym5Var11 = new ym5(this, this.m0, yl5Var);
                ym5 ym5Var12 = this.H;
                fm5 fm5Var11 = ym5Var12.c;
                dm5 dm5Var6 = ym5Var12.d;
                fm5 fm5Var12 = ym5Var12.e;
                ym5Var11.c = fm5Var11;
                ym5Var11.d = dm5Var6;
                ym5Var11.e = fm5Var12;
                ym5Var11.g(this.b, false);
                ym5Var11.j(false);
                fm5 fm5Var13 = this.H.c;
                if (fm5Var13 != null) {
                    fm5Var13.setRenderer(ym5Var11);
                }
                dm5 dm5Var7 = this.H.d;
                if (dm5Var7 != null) {
                    dm5Var7.setRenderer(ym5Var11);
                }
                fm5 fm5Var14 = this.H.e;
                if (fm5Var14 != null) {
                    fm5Var14.setRenderer(ym5Var11);
                }
                ym5Var11.setAlpha(0.0f);
                ym5Var11.setScaleX(0.5f);
                ym5Var11.setScaleY(0.5f);
                ym5Var11.I = true;
                ef5 ef5Var = new ef5(this, ym5Var11, (byte) 7);
                if (ym5Var11.a.d.c.S) {
                    ef5Var.run();
                } else {
                    cn.h3(ef5Var, 250L);
                    ym5Var11.p0.add(ef5Var);
                }
                ym5 ym5Var102 = new ym5(this, this.m0, yl5Var);
                ym5Var102.x = gh2Var;
                ym5Var102.g(this.b, false);
                ym5Var102.h(true, false);
                ym5Var102.I = true;
                ym5Var102.setAlpha(0.0f);
                this.I = this.H;
                ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.R0 = ofFloat32;
                ofFloat32.addUpdateListener(new gm(this, ym5Var102, (byte) 19));
                this.R0.addListener(new xn5(this, ym5Var102, objArr2 == true ? 1 : 0));
                this.R0.start();
                d();
                this.H = ym5Var102;
                ym5Var102.h(true, false);
                this.H.j(false);
                j();
            } else {
                this.b = true;
                d();
                ym5 ym5Var13 = new ym5(this, this.m0, yl5Var);
                this.H = ym5Var13;
                ym5Var13.x = gh2Var;
                ym5Var13.g(this.b, false);
                this.H.h(true, false);
                this.H.h(true, false);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.H, (Property<ym5, Float>) property, 0.0f, 1.0f);
                this.R0 = ofFloat4;
                ofFloat4.addListener(new yn5(this, objArr == true ? 1 : 0));
                this.R0.start();
                invalidate();
                e93Var.a(this.f, false);
            }
            d71Var.setEnabled(true);
        }
        boolean z2 = this.b;
        if (z != z2) {
            if (z2) {
                d71Var.setVisibility(0);
                this.p0.setVisibility(0);
                this.i0.setVisibility(0);
                this.j0.setVisibility(0);
            } else {
                setUiVisible(true);
                if (this.k0) {
                    this.k0 = false;
                    cn.r(this.l0);
                }
            }
            g(true);
            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(this.c, this.b ? 1.0f : 0.0f);
            this.r = ofFloat5;
            ofFloat5.addUpdateListener(new wn5(this, b));
            ym5 ym5Var14 = this.H;
            ym5Var14.r = true;
            int i3 = yl5Var.a;
            this.P0 = this.K0;
            this.y.d();
            this.r.addListener(new xn5(this, ym5Var14, b));
            this.r.setInterpolator(m93.f);
            this.r.setDuration(350L);
            um5 um5Var2 = this.H.a;
            ValueAnimator valueAnimator4 = this.r;
            if (um5Var2.I) {
                um5Var2.K.add(valueAnimator4);
            } else {
                valueAnimator4.start();
            }
        }
        b(this.e == null);
    }

    public final void i(TLRPC.GroupCallParticipant groupCallParticipant, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L;
            if (i >= arrayList.size()) {
                return;
            }
            if (fi7.F1(((ym5) arrayList.get(i)).x.a.peer) == fi7.F1(groupCallParticipant.peer)) {
                ((ym5) arrayList.get(i)).setAmplitude(f);
            }
            i++;
        }
    }

    public abstract void j();

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = yl5.u5;
        View view = this.q0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = cn.M(328.0f);
        } else if (yl5.t5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = cn.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        this.r0.setVisibility((!yl5.t5 || yl5.u5) ? 8 : 0);
        eb1 eb1Var = this.j0;
        eb1Var.getLayoutParams().height = cn.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.h0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.i0;
        textView2.measure(makeMeasureSpec2, i2);
        eb1Var.getLayoutParams().width = cn.M(46.0f) + (!this.f ? textView.getMeasuredWidth() : textView2.getMeasuredWidth());
        ((ViewGroup.MarginLayoutParams) this.M.getLayoutParams()).rightMargin = yl5.t5 ? cn.M(45.0f) : 0;
        for (int i3 = 0; i3 < 2; i3++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.O0[i3].getLayoutParams();
            if (this.Q0) {
                marginLayoutParams.rightMargin = cn.M(344.0f);
            } else {
                marginLayoutParams.rightMargin = yl5.t5 ? cn.M(180.0f) : 0;
            }
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x04ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x024d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2 = this.L0;
        yl5 yl5Var = this.n0;
        if ((z2 || this.K0) && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            this.L0 = false;
            if (this.K0) {
                if (motionEvent.getActionMasked() != 1 || Math.abs(this.M0) <= cn.M(120.0f)) {
                    b(false);
                } else {
                    yl5Var.R0(null);
                }
            }
            invalidate();
        }
        if (!this.b || (!(this.L0 || this.K0 || this.H0 || this.E0 || this.x0 || this.D0 || motionEvent.getActionMasked() == 0) || this.H == null)) {
            f();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.L0 = false;
            this.K0 = false;
            this.E0 = false;
            this.x0 = false;
            this.D0 = false;
        }
        if (motionEvent.getActionMasked() == 0 && this.N0 != null) {
            this.L0 = false;
            this.K0 = true;
            this.J0 = motionEvent.getY() - this.M0;
            this.N0.removeAllListeners();
            this.N0.cancel();
            this.N0 = null;
        } else if (this.N0 != null) {
            f();
            return false;
        }
        ym5 ym5Var = this.H;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        a01 a01Var = ym5Var.R;
        Rect rect = ym5Var.C0;
        a01Var.getHitRect(rect);
        if (!rect.contains((int) x, (int) y)) {
            if (motionEvent.getActionMasked() == 0 && !this.K0) {
                RectF rectF = cn.P;
                rectF.set(0.0f, a.getCurrentActionBarHeight(), this.H.getMeasuredWidth() + ((yl5.t5 && this.c0) ? -cn.M(90.0f) : 0), this.H.getMeasuredHeight() + ((yl5.t5 || !this.c0) ? 0 : -cn.M(90.0f)));
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.G0 = System.currentTimeMillis();
                    this.H0 = true;
                    this.L0 = true;
                    this.I0 = motionEvent.getX();
                    this.J0 = motionEvent.getY();
                }
            } else if ((this.L0 || this.K0 || this.H0) && motionEvent.getActionMasked() == 2) {
                float abs = Math.abs(this.I0 - motionEvent.getX());
                float f = this.a;
                if (abs > f || Math.abs(this.J0 - motionEvent.getY()) > f) {
                    this.H0 = false;
                }
                if (this.L0 && !this.D0 && Math.abs(this.J0 - motionEvent.getY()) > (r8 << 1)) {
                    this.J0 = motionEvent.getY();
                    this.L0 = false;
                    this.K0 = true;
                } else if (this.K0) {
                    this.M0 = motionEvent.getY() - this.J0;
                    invalidate();
                }
                if (this.L0 && Math.abs(this.I0 - motionEvent.getX()) > (r8 << 2)) {
                    this.L0 = false;
                }
            }
            if (this.H0 && motionEvent.getActionMasked() == 1 && System.currentTimeMillis() - this.G0 < 200) {
                this.H0 = false;
                if (this.P) {
                    RectF rectF2 = cn.P;
                    wga wgaVar = this.M;
                    rectF2.set(wgaVar.getX(), wgaVar.getY(), wgaVar.getX() + wgaVar.getWidth(), wgaVar.getY() + wgaVar.getHeight());
                    if (this.m0 != null && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                        boolean z3 = false;
                        z = false;
                        for (int i = 0; i < this.m0.f.size(); i++) {
                            if (this.Q == fi7.F1(((gh2) this.m0.f.get(i)).a.peer)) {
                                yl5Var.R0((gh2) this.m0.f.get(i));
                                z3 = true;
                                z = true;
                            }
                        }
                        if (!z3) {
                            yl5Var.R0(new gh2((TLRPC.GroupCallParticipant) this.m0.d.f(this.Q), false));
                            z = true;
                        }
                        if (!z) {
                            setUiVisible(!this.c0);
                        }
                        this.M0 = 0.0f;
                        invalidate();
                    }
                }
                z = false;
                if (!z) {
                }
                this.M0 = 0.0f;
                invalidate();
            }
            if (!this.H.c0 || this.K0) {
                f();
                if (this.H0 || this.K0 || this.L0) {
                    return true;
                }
            } else {
                if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                    if (motionEvent.getActionMasked() == 0) {
                        p9d p9dVar = this.H.a.d;
                        RectF rectF3 = cn.P;
                        rectF3.set(p9dVar.getX(), p9dVar.getY(), p9dVar.getX() + p9dVar.getMeasuredWidth(), p9dVar.getY() + p9dVar.getMeasuredHeight());
                        rectF3.inset(((p9dVar.getMeasuredHeight() * this.H.a.a0) - p9dVar.getMeasuredHeight()) / 2.0f, ((p9dVar.getMeasuredWidth() * this.H.a.a0) - p9dVar.getMeasuredWidth()) / 2.0f);
                        boolean z4 = yl5.t5;
                        float f2 = rectF3.top;
                        if (z4) {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.right = Math.min(rectF3.right, this.H.getMeasuredWidth() - cn.M(90.0f));
                        } else {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.bottom = Math.min(rectF3.bottom, this.H.getMeasuredHeight() - cn.M(90.0f));
                        }
                        boolean contains = rectF3.contains(motionEvent.getX(), motionEvent.getY());
                        this.E0 = contains;
                        if (!contains) {
                            f();
                            return this.L0;
                        }
                    }
                    if (!this.x0 && motionEvent.getPointerCount() == 2) {
                        this.u0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                        float x2 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                        this.y0 = x2;
                        this.s0 = x2;
                        float y2 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                        this.z0 = y2;
                        this.t0 = y2;
                        this.C0 = 1.0f;
                        this.A0 = motionEvent.getPointerId(0);
                        this.B0 = motionEvent.getPointerId(1);
                        this.x0 = true;
                    }
                } else if (motionEvent.getActionMasked() == 2 && this.x0) {
                    int i2 = -1;
                    int i3 = -1;
                    for (int i4 = 0; i4 < motionEvent.getPointerCount(); i4++) {
                        if (this.A0 == motionEvent.getPointerId(i4)) {
                            i2 = i4;
                        }
                        if (this.B0 == motionEvent.getPointerId(i4)) {
                            i3 = i4;
                        }
                    }
                    if (i2 == -1 || i3 == -1) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                        f();
                        return this.L0;
                    }
                    float hypot = ((float) Math.hypot(motionEvent.getX(i3) - motionEvent.getX(i2), motionEvent.getY(i3) - motionEvent.getY(i2))) / this.u0;
                    this.C0 = hypot;
                    if (hypot > 1.005f && !this.D0) {
                        this.u0 = (float) Math.hypot(motionEvent.getX(i3) - motionEvent.getX(i2), motionEvent.getY(i3) - motionEvent.getY(i2));
                        float x3 = (motionEvent.getX(i3) + motionEvent.getX(i2)) / 2.0f;
                        this.y0 = x3;
                        this.s0 = x3;
                        float y3 = (motionEvent.getY(i3) + motionEvent.getY(i2)) / 2.0f;
                        this.z0 = y3;
                        this.t0 = y3;
                        this.C0 = 1.0f;
                        this.v0 = 0.0f;
                        this.w0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.D0 = true;
                        this.x0 = true;
                    }
                    float x4 = (motionEvent.getX(i3) + motionEvent.getX(i2)) / 2.0f;
                    float y4 = (motionEvent.getY(i3) + motionEvent.getY(i2)) / 2.0f;
                    float f3 = this.s0 - x4;
                    float f4 = this.t0 - y4;
                    float f5 = -f3;
                    float f6 = this.C0;
                    this.v0 = f5 / f6;
                    this.w0 = (-f4) / f6;
                    invalidate();
                } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((this.A0 == motionEvent.getPointerId(0) && this.B0 == motionEvent.getPointerId(1)) || (this.A0 == motionEvent.getPointerId(1) && this.B0 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    f();
                }
                if (this.E0 || this.H0 || this.L0) {
                }
            }
        }
        return false;
    }

    public void setGroupCall(fh2 fh2Var) {
        this.m0 = fh2Var;
    }

    public void setIsTablet(boolean z) {
        if (this.Q0 != z) {
            this.Q0 = z;
            d71 d71Var = this.o0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d71Var.getLayoutParams();
            layoutParams.gravity = z ? 85 : 51;
            layoutParams.rightMargin = z ? cn.M(328.0f) : 0;
            layoutParams.bottomMargin = z ? -cn.M(8.0f) : 0;
            if (this.Q0) {
                d71Var.setImageDrawable(getContext().getDrawable(R.drawable.msg_calls_minimize));
                return;
            }
            ag0 ag0Var = new ag0(false);
            ag0Var.a(-1);
            d71Var.setImageDrawable(ag0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.d0 != f) {
            this.d0 = f;
            invalidate();
            ym5 ym5Var = this.H;
            if (ym5Var != null) {
                ym5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        df0 df0Var;
        boolean z2;
        int i;
        long j;
        TLRPC.Chat N0;
        TLRPC.User user;
        if (!this.b || this.Q0 || this.e == null || this.r != null || this.m0 == null) {
            if (this.P) {
                this.P = false;
                this.R = 0.0f;
                return;
            }
            return;
        }
        int i2 = this.n0.a;
        long j2 = 500;
        if (System.currentTimeMillis() - this.S0 < 500) {
            if (this.T0 == null) {
                rb5 rb5Var = new rb5(this, (byte) 16);
                this.T0 = rb5Var;
                cn.h3(rb5Var, (System.currentTimeMillis() - this.S0) + 50);
                return;
            }
            return;
        }
        this.S0 = System.currentTimeMillis();
        int i3 = 0;
        int i4 = 0;
        SpannableStringBuilder spannableStringBuilder = null;
        while (true) {
            int m = this.m0.P.m();
            df0Var = this.N;
            if (i3 >= m) {
                break;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.m0.P.f(this.m0.P.j(i3));
            if (groupCallParticipant.self || groupCallParticipant.muted_by_you) {
                i = i3;
                j = j2;
            } else {
                j = j2;
                if (fi7.F1(this.e.a.peer) == fi7.F1(groupCallParticipant.peer)) {
                    i = i3;
                } else {
                    long F1 = fi7.F1(groupCallParticipant.peer);
                    i = i3;
                    if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                        continue;
                    } else {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i4 == 0) {
                            this.Q = fi7.F1(groupCallParticipant.peer);
                        }
                        if (i4 < 3) {
                            if (F1 > 0) {
                                user = pq7.v1(i2).a2(Long.valueOf(F1));
                                N0 = null;
                            } else {
                                N0 = pq7.v1(i2).N0(Long.valueOf(F1));
                                user = null;
                            }
                            if (user != null || N0 != null) {
                                df0Var.b(i4, i2, groupCallParticipant);
                                if (i4 != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(uwc.k(user, true), new etc(cn.o()), 0);
                                } else {
                                    spannableStringBuilder.append(N0.title, new etc(cn.o()), 0);
                                }
                            }
                        }
                        i4++;
                        if (i4 == 3) {
                            break;
                        }
                    }
                }
            }
            i3 = i + 1;
            j2 = j;
        }
        boolean z3 = i4 != 0;
        boolean z4 = this.P;
        TextView textView = this.O;
        if (!z4 && z3) {
            z2 = false;
        } else {
            if (!z3 && z4) {
                this.P = z3;
                invalidate();
                return;
            }
            if (z4 && z3) {
                wga wgaVar = this.M;
                this.T = wgaVar.getLeft();
                this.V = wgaVar.getRight();
                this.U = textView.getLeft();
                this.S = 0.0f;
            }
            z2 = z;
        }
        if (!z3) {
            this.P = z3;
            invalidate();
            return;
        }
        String J0 = xo6.J0(i4, "MembersAreSpeakingToast");
        int indexOf = J0.indexOf("un1");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
        spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
        textView.setText(spannableStringBuilder2);
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i4 != 0 ? i4 == 1 ? cn.M(40.0f) : i4 == 2 ? cn.M(64.0f) : cn.M(88.0f) : 0;
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = cn.M(16.0f);
        this.P = z3;
        invalidate();
        while (i4 < 3) {
            df0Var.b(i4, i2, null);
            i4++;
        }
        df0Var.a(z2);
    }
}
