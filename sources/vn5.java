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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class vn5 extends FrameLayout {
    public int A0;
    public int B0;
    public float C0;
    public boolean D0;
    public boolean E0;
    public ValueAnimator F0;
    public long G0;
    public um5 H;
    public boolean H0;
    public um5 I;
    public float I0;
    public final dl5 J;
    public float J0;
    public final lj5 K;
    public boolean K0;
    public final ArrayList L;
    public boolean L0;
    public final xfa M;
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
    public w85 T0;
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
    public eh2 e;
    public final GradientDrawable e0;
    public boolean f;
    public final GradientDrawable f0;
    public final c93 g0;
    public long h;
    public final TextView h0;
    public final TextView i0;
    public final cb1 j0;
    public boolean k0;
    public final x04 l0;
    public dh2 m0;
    public float n;
    public final ul5 n0;
    public final b71 o0;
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
    public vn5(LaunchActivity launchActivity, dl5 dl5Var, lj5 lj5Var, ArrayList arrayList, dh2 dh2Var, ul5 ul5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new rp((int[]) null);
        this.S = 1.0f;
        final byte b = 1;
        this.c0 = true;
        final pj5 pj5Var = (pj5) this;
        this.l0 = new x04(pj5Var, (byte) 15);
        this.C0 = 1.0f;
        byte b2 = 2;
        this.O0 = new UndoView[2];
        this.J = dl5Var;
        this.K = lj5Var;
        this.L = arrayList;
        this.m0 = dh2Var;
        this.n0 = ul5Var;
        b71 b71Var = new b71(launchActivity, b2);
        this.o0 = b71Var;
        ag0 ag0Var = new ag0(false);
        ag0Var.a(-1);
        b71Var.setImageDrawable(ag0Var);
        b71Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        b71Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        b71Var.setBackground(d7c.d0(mr2.p(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.q0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, mr2.p(-16777216, v28.y1)});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, eff.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.r0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, mr2.p(-16777216, v28.y1)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, eff.e(v28.p2, -1, 5));
        addView(b71Var, eff.e(56, -1, 51));
        final Object[] objArr = 0 == true ? 1 : 0;
        b71Var.setOnClickListener(new View.OnClickListener() { // from class: rn5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = objArr;
                pj5 pj5Var2 = pj5Var;
                switch (b3) {
                    case 0:
                        pj5Var2.U0.onBackPressed();
                        break;
                    default:
                        if (pj5Var2.b) {
                            boolean z = !pj5Var2.f;
                            pj5Var2.f = z;
                            pj5Var2.g0.a(z, true);
                            pj5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        e7 e7Var = new e7(b2, launchActivity, pj5Var);
        this.p0 = e7Var;
        int M = cn.M(20.0f);
        int p = mr2.p(-1, 100);
        k3a h0 = d7c.h0(M, M, M, M, 0, p, p);
        cb1 cb1Var = new cb1((Object) pj5Var, (Context) launchActivity, (Object) h0, (byte) 8);
        this.j0 = cb1Var;
        cb1Var.setOnClickListener(new View.OnClickListener() { // from class: rn5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                pj5 pj5Var2 = pj5Var;
                switch (b3) {
                    case 0:
                        pj5Var2.U0.onBackPressed();
                        break;
                    default:
                        if (pj5Var2.b) {
                            boolean z = !pj5Var2.f;
                            pj5Var2.f = z;
                            pj5Var2.g0.a(z, true);
                            pj5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        h0.setCallback(cb1Var);
        addView(cb1Var);
        c93 c93Var = new c93(launchActivity, R.drawable.msg_pin_filled);
        this.g0 = c93Var;
        float f = -cn.M(1.0f);
        float M2 = cn.M(2.0f);
        float M3 = cn.M(1.0f);
        c93Var.i = f;
        c93Var.j = M2;
        c93Var.k = M3;
        c93Var.invalidateSelf();
        e7Var.setImageDrawable(c93Var);
        e7Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        addView(e7Var, eff.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.h0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cn.o());
        textView.setText(uo6.M0(2131752542, null));
        TextView textView2 = new TextView(launchActivity);
        this.i0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(cn.o());
        textView2.setText(uo6.M0(2131752541, null));
        addView(textView, eff.e(-2, -2, 51));
        addView(textView2, eff.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(uo6.M0(2131754803, null));
        int M4 = cn.M(4.0f);
        imageView.setPadding(M4, M4, M4, M4);
        imageView.setBackground(d7c.d0(mr2.p(-1, 55), 1, -1));
        imageView.setOnClickListener(new wk3(pj5Var, ul5Var, (byte) 28));
        addView(imageView, eff.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        xfa xfaVar = new xfa(pj5Var, launchActivity, d7c.Z(cn.M(18.0f), mr2.p(d7c.v0(null, d7c.ch, false), v28.h3)), (byte) 19);
        this.M = xfaVar;
        df0 df0Var = new df0(launchActivity, true);
        this.N = df0Var;
        df0Var.setStyle(10);
        xfaVar.setClipChildren(false);
        xfaVar.setClipToPadding(false);
        xfaVar.addView(df0Var, eff.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.O = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        xfaVar.addView(textView3, eff.e(-2, -2, 16));
        addView(xfaVar, eff.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.O0[i] = new gv1(pj5Var, launchActivity);
            this.O0[i].setHideAnimationType(2);
            this.O0[i].setAdditionalTranslationY(cn.M(10.0f));
            addView(this.O0[i], eff.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.j0.setVisibility(8);
        setIsTablet(ul5.u5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiVisible(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            ul5 ul5Var = ((pj5) this).U0;
            if (ul5Var.S3 != null) {
                ul5Var.n5.a(!r1.c0, true);
            }
            x04 x04Var = this.l0;
            if (!z || !this.b) {
                this.k0 = false;
                cn.r(x04Var);
            } else if (!this.k0) {
                this.k0 = true;
                cn.h3(x04Var, 3000L);
            }
            um5 um5Var = this.H;
            if (um5Var != null) {
                um5Var.requestLayout();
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
            ofFloat.addUpdateListener(new sn5(this, b));
            this.N0.addListener(new un5(this, b2));
            ValueAnimator valueAnimator = this.N0;
            k93 k93Var = k93.f;
            valueAnimator.setInterpolator(k93Var);
            this.N0.setDuration(z ? 350L : 200L);
            this.N0.setInterpolator(k93Var);
            um5 um5Var = this.H;
            if (um5Var != null) {
                qm5 qm5Var = um5Var.a;
                ValueAnimator valueAnimator2 = this.N0;
                if (qm5Var.I) {
                    qm5Var.K.add(valueAnimator2);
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
        um5 um5Var = this.H;
        if (um5Var != null) {
            if (um5Var.r0 || um5Var.s0 != 0.0f) {
                um5Var.r0 = false;
                um5Var.s0 = 0.0f;
                um5Var.a.invalidate();
                um5Var.invalidate();
            }
            this.H.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        um5 um5Var;
        um5 um5Var2;
        um5 um5Var3;
        UndoView[] undoViewArr;
        if (ul5.u5) {
            this.W = true;
            super.dispatchDraw(canvas);
            this.W = false;
        }
        this.a0 = true;
        super.dispatchDraw(canvas);
        this.a0 = false;
        if (this.I != null || this.H != null) {
            dl5 dl5Var = this.J;
            float y = dl5Var.getY() - getTop();
            float measuredHeight = (dl5Var.getMeasuredHeight() + y) - dl5Var.getTranslationY();
            float f = this.c;
            canvas.save();
            boolean z = ul5.u5;
            if (!z && (um5Var = this.H) != null && !um5Var.S && um5Var.c != null) {
                float f2 = 1.0f - f;
                canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            } else if (z) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            um5 um5Var4 = this.I;
            if (um5Var4 != null && um5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.I.getX(), this.I.getY());
                this.I.draw(canvas);
                canvas.restore();
            }
            um5 um5Var5 = this.H;
            if (um5Var5 != null && um5Var5.getParent() != null) {
                if (this.H.getAlpha() != 1.0f) {
                    RectF rectF = cn.P;
                    rectF.set(this.H.getX(), this.H.getY(), this.H.getX() + this.H.getMeasuredWidth(), this.H.getY() + this.H.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.H.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                boolean z2 = this.K0 || this.N0 != null;
                if (z2) {
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - ((ul5.t5 || ul5.u5) ? 0 : cn.M(90.0f)));
                }
                canvas.translate(this.H.getX(), this.H.getY());
                um5 um5Var6 = this.H;
                float f3 = this.M0;
                if (um5Var6.r0 != z2 || um5Var6.s0 != f3) {
                    um5Var6.r0 = z2;
                    um5Var6.s0 = f3;
                    um5Var6.a.invalidate();
                    um5Var6.invalidate();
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
                float f4 = ul5.t5 ? 0.0f : (1.0f - this.d0) * (-cn.M(90.0f));
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), ((getMeasuredHeight() - (ul5.t5 ? 0 : cn.M(90.0f))) + f4) - cn.M(18.0f));
                if (this.Q0) {
                    canvas.translate(undoViewArr2[i].getX() - cn.M(8.0f), undoViewArr2[i].getY() - cn.M(8.0f));
                } else {
                    canvas.translate(undoViewArr2[i].getX() - cn.M(8.0f), ((undoViewArr2[i].getY() - (ul5.t5 ? 0 : cn.M(90.0f))) + f4) - cn.M(26.0f));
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
        if (valueAnimator == null || (um5Var2 = this.I) == null || (um5Var3 = this.H) == null) {
            um5 um5Var7 = this.H;
            float f6 = 255.0f * f5;
            if (um5Var7 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - um5Var7.d0) * f6));
                gradientDrawable2.setAlpha((int) ((1.0f - this.H.d0) * f6));
            } else {
                int i2 = (int) f6;
                gradientDrawable.setAlpha(i2);
                gradientDrawable2.setAlpha(i2);
            }
        } else {
            boolean z3 = um5Var2.c0;
            boolean z4 = um5Var3.c0;
            int alpha = (int) ((z3 != z4 ? (!z4 ? 1.0f - um5Var3.getAlpha() : um5Var3.getAlpha()) * f5 : !z4 ? 0.0f : f5) * 255.0f);
            gradientDrawable.setAlpha(alpha);
            gradientDrawable2.setAlpha(alpha);
        }
        this.o0.setAlpha(f5);
        dh2 dh2Var = this.m0;
        e7 e7Var = this.p0;
        ImageView imageView = this.w;
        if (dh2Var == null || !dh2Var.b.rtmp_stream) {
            e7Var.setAlpha(f5);
            e7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        } else {
            e7Var.setAlpha(0.0f);
            e7Var.setVisibility(4);
            imageView.setAlpha(f5);
            imageView.setVisibility(0);
            if (ul5.t5) {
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
        c93 c93Var = this.g0;
        float f7 = c93Var.g;
        float z5 = (pl4.z(1.0f, f7, measuredWidth2, measuredWidth4 * f7) - cn.M(21.0f)) - (ul5.u5 ? cn.M(328.0f) : ul5.t5 ? cn.M(180.0f) : 0);
        textView.setTranslationX(z5);
        textView2.setTranslationX(z5);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        cb1 cb1Var = this.j0;
        cb1Var.setTranslationX(z5 - cn.M(36.0f));
        cb1Var.setTranslationY((a.getCurrentActionBarHeight() - cb1Var.getMeasuredHeight()) / 2.0f);
        e7Var.setTranslationX(z5 - cn.M(44.0f));
        textView.setAlpha((1.0f - c93Var.g) * f5);
        textView2.setAlpha(c93Var.g * f5);
        cb1Var.setAlpha(f5);
        float f8 = this.S;
        xfa xfaVar = this.M;
        if (f8 != 1.0f) {
            float f9 = f8 + 0.07272727f;
            this.S = f9;
            if (f9 > 1.0f) {
                this.S = 1.0f;
            } else {
                invalidate();
            }
            xfaVar.invalidate();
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
        if (ul5.t5) {
            xfaVar.setTranslationY(cn.M(16.0f));
        } else {
            xfaVar.setTranslationY((cn.M(8.0f) * this.d0) + ((1.0f - this.d0) * a.getCurrentActionBarHeight()) + cn.M(8.0f));
        }
        xfaVar.setAlpha(this.R * this.c);
        xfaVar.setScaleX((this.R * 0.5f) + 0.5f);
        xfaVar.setScaleY((this.R * 0.5f) + 0.5f);
        if (ul5.u5) {
            this.b0 = true;
            super.dispatchDraw(canvas);
            this.b0 = false;
        } else {
            super.dispatchDraw(canvas);
        }
        lj5 lj5Var = this.K;
        if (lj5Var.getVisibility() == 0) {
            for (int i3 = 0; i3 < lj5Var.getChildCount(); i3++) {
                zl5 zl5Var = (zl5) lj5Var.getChildAt(i3);
                if (zl5Var.getVisibility() == 0 && zl5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(lj5Var.getX() + zl5Var.getX(), lj5Var.getY() + zl5Var.getY());
                    canvas.scale(zl5Var.getScaleX(), zl5Var.getScaleY(), zl5Var.getMeasuredWidth() / 2.0f, zl5Var.getMeasuredHeight() / 2.0f);
                    zl5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.a0;
        dl5 dl5Var = this.J;
        if (!z) {
            UndoView[] undoViewArr = this.O0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof um5) {
                    um5 um5Var = (um5) view;
                    if (um5Var != this.H && um5Var != this.I && !this.b0 && !um5Var.B0) {
                        if (um5Var.c == null) {
                            if (!ul5.u5) {
                                return super.drawChild(canvas, view, j);
                            }
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                        float y = dl5Var.getY() - getTop();
                        float measuredHeight = (dl5Var.getMeasuredHeight() + y) - dl5Var.getTranslationY();
                        float f = this.c;
                        if (um5Var.d == null) {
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
        } else if ((view instanceof um5) && ((um5) view).B0) {
            float y2 = dl5Var.getY() - getTop();
            float measuredHeight2 = (dl5Var.getMeasuredHeight() + y2) - dl5Var.getTranslationY();
            canvas.save();
            canvas.clipRect(0.0f, y2, getMeasuredWidth(), measuredHeight2);
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        return true;
    }

    public final void e(um5 um5Var) {
        this.L.remove(um5Var);
        long F1 = qh7.F1(um5Var.x.a.peer);
        this.x.put(F1, r2.get(F1, 0) - 1);
    }

    public final void f() {
        vn5 vn5Var;
        if (this.D0) {
            this.D0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.F0 = ofFloat;
            vn5Var = this;
            ofFloat.addUpdateListener(new h25(vn5Var, this.C0, this.v0, this.w0, (byte) 1));
            vn5Var.F0.addListener(new un5(vn5Var, (byte) 2));
            vn5Var.F0.setDuration(350L);
            vn5Var.F0.setInterpolator(k93.f);
            vn5Var.F0.start();
            vn5Var.h = System.currentTimeMillis();
        } else {
            vn5Var = this;
        }
        vn5Var.E0 = false;
        vn5Var.x0 = false;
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
    public final void h(eh2 eh2Var) {
        long F1;
        um5 um5Var;
        um5 um5Var2;
        qm5 qm5Var;
        bm5 bm5Var;
        zl5 zl5Var;
        bm5 bm5Var2;
        eh2 eh2Var2;
        eh2 eh2Var3 = this.e;
        if (eh2Var == null) {
            if (eh2Var3 == null) {
                return;
            } else {
                F1 = 0;
            }
        } else if (eh2Var.equals(eh2Var3)) {
            return;
        } else {
            F1 = qh7.F1(eh2Var.a.peer);
        }
        um5 um5Var3 = this.H;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (um5Var3 != null) {
            ArrayList arrayList = um5Var3.p0;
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
        if (sharedInstance != null && (eh2Var2 = this.e) != null) {
            sharedInstance.requestFullScreen(eh2Var2.a, false, eh2Var2.b);
        }
        this.e = eh2Var;
        byte b = 1;
        if (sharedInstance != null && eh2Var != null) {
            sharedInstance.requestFullScreen(eh2Var.a, true, eh2Var.b);
        }
        this.d = F1;
        boolean z = this.b;
        this.h = System.currentTimeMillis();
        byte b2 = 2;
        b71 b71Var = this.o0;
        ul5 ul5Var = this.n0;
        if (eh2Var == null) {
            if (this.b) {
                ValueAnimator valueAnimator2 = this.r;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.b = false;
                um5 um5Var4 = this.H;
                if (um5Var4.c != null || um5Var4.d != null || um5Var4.e != null) {
                    eh2 eh2Var4 = um5Var4.x;
                    if (dh2.E(eh2Var4.a, eh2Var4.b, this.m0)) {
                        this.H.h(false, true);
                    }
                }
                this.H.b(true);
                bm5 bm5Var3 = this.H.c;
                if (bm5Var3 != null) {
                    bm5Var3.setRenderer(null);
                }
                zl5 zl5Var2 = this.H.d;
                if (zl5Var2 != null) {
                    zl5Var2.setRenderer(null);
                }
                bm5 bm5Var4 = this.H.e;
                if (bm5Var4 != null) {
                    bm5Var4.setRenderer(null);
                }
                um5 um5Var5 = this.H;
                um5Var5.animate().alpha(0.0f).setListener(new tn5(this, um5Var5, b2)).setDuration(350L).start();
            }
            b71Var.setEnabled(false);
            this.f = false;
        } else {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.L;
                if (i2 >= arrayList2.size()) {
                    um5Var = null;
                    break;
                } else {
                    if (((um5) arrayList2.get(i2)).x.equals(eh2Var)) {
                        um5Var = (um5) arrayList2.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            Property property = View.ALPHA;
            c93 c93Var = this.g0;
            if (um5Var != null) {
                ValueAnimator valueAnimator3 = this.r;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                if (this.b) {
                    this.f = false;
                    c93Var.a(false, false);
                    this.H.b(false);
                    um5Var.b(false);
                    if (!this.Q0) {
                        um5 um5Var6 = this.H;
                        if (um5Var6.c != null || um5Var6.d != null || um5Var6.e != null) {
                            um5Var2 = new um5(this, this.m0, ul5Var);
                            um5 um5Var7 = this.H;
                            bm5 bm5Var5 = um5Var7.c;
                            zl5 zl5Var3 = um5Var7.d;
                            bm5 bm5Var6 = um5Var7.e;
                            um5Var2.c = bm5Var5;
                            um5Var2.d = zl5Var3;
                            um5Var2.e = bm5Var6;
                            um5Var2.g(this.b, false);
                            um5Var2.j(false);
                            bm5 bm5Var7 = this.H.c;
                            if (bm5Var7 != null) {
                                bm5Var7.setRenderer(um5Var2);
                            }
                            zl5 zl5Var4 = this.H.d;
                            if (zl5Var4 != null) {
                                zl5Var4.setRenderer(um5Var2);
                            }
                            bm5 bm5Var8 = this.H.e;
                            if (bm5Var8 != null) {
                                bm5Var8.setRenderer(um5Var2);
                            }
                            um5 um5Var8 = new um5(this, this.m0, ul5Var);
                            um5Var8.x = um5Var.x;
                            bm5 bm5Var9 = um5Var.c;
                            zl5 zl5Var5 = um5Var.d;
                            bm5 bm5Var10 = um5Var.e;
                            um5Var8.c = bm5Var9;
                            um5Var8.d = zl5Var5;
                            um5Var8.e = bm5Var10;
                            um5Var8.g(this.b, false);
                            um5Var8.j(false);
                            qm5Var = um5Var8.a;
                            qm5Var.d.setAlpha(1.0f);
                            qm5Var.e.setAlpha(1.0f);
                            bm5Var = um5Var.c;
                            if (bm5Var != null) {
                                bm5Var.setRenderer(um5Var8);
                            }
                            zl5Var = um5Var.d;
                            if (zl5Var != null) {
                                zl5Var.setRenderer(um5Var8);
                            }
                            bm5Var2 = um5Var.e;
                            if (bm5Var2 != null) {
                                bm5Var2.setRenderer(um5Var8);
                            }
                            um5Var8.I = true;
                            um5Var8.setAlpha(0.0f);
                            this.I = this.H;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(um5Var8, (Property<um5, Float>) property, 0.0f, 1.0f);
                            this.R0 = ofFloat;
                            ofFloat.addListener(new k8(this, um5Var8, um5Var, (byte) 7));
                            if (um5Var2 != null) {
                                um5Var2.setAlpha(0.0f);
                                um5Var2.setScaleX(0.5f);
                                um5Var2.setScaleY(0.5f);
                                um5Var2.I = true;
                            }
                            on4 on4Var = new on4((Object) this, (Object) um5Var, (Object) um5Var2, (byte) 22);
                            if (qm5Var.d.c.S) {
                                cn.h3(on4Var, 250L);
                                um5Var8.p0.add(on4Var);
                            } else {
                                on4Var.run();
                            }
                            d();
                            this.H = um5Var8;
                            um5Var8.h(true, false);
                            j();
                        }
                    }
                    um5Var2 = null;
                    um5 um5Var82 = new um5(this, this.m0, ul5Var);
                    um5Var82.x = um5Var.x;
                    bm5 bm5Var92 = um5Var.c;
                    zl5 zl5Var52 = um5Var.d;
                    bm5 bm5Var102 = um5Var.e;
                    um5Var82.c = bm5Var92;
                    um5Var82.d = zl5Var52;
                    um5Var82.e = bm5Var102;
                    um5Var82.g(this.b, false);
                    um5Var82.j(false);
                    qm5Var = um5Var82.a;
                    qm5Var.d.setAlpha(1.0f);
                    qm5Var.e.setAlpha(1.0f);
                    bm5Var = um5Var.c;
                    if (bm5Var != null) {
                    }
                    zl5Var = um5Var.d;
                    if (zl5Var != null) {
                    }
                    bm5Var2 = um5Var.e;
                    if (bm5Var2 != null) {
                    }
                    um5Var82.I = true;
                    um5Var82.setAlpha(0.0f);
                    this.I = this.H;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(um5Var82, (Property<um5, Float>) property, 0.0f, 1.0f);
                    this.R0 = ofFloat2;
                    ofFloat2.addListener(new k8(this, um5Var82, um5Var, (byte) 7));
                    if (um5Var2 != null) {
                    }
                    on4 on4Var2 = new on4((Object) this, (Object) um5Var, (Object) um5Var2, (byte) 22);
                    if (qm5Var.d.c.S) {
                    }
                    d();
                    this.H = um5Var82;
                    um5Var82.h(true, false);
                    j();
                } else {
                    this.b = true;
                    d();
                    this.H = um5Var;
                    um5Var.h(true, true);
                    invalidate();
                    c93Var.a(this.f, false);
                }
            } else if (this.b) {
                um5 um5Var9 = this.H;
                if (um5Var9.c == null) {
                    if (!((um5Var9.d != null) | (um5Var9.e != null))) {
                        um5Var9.b(true);
                        um5 um5Var10 = new um5(this, this.m0, ul5Var);
                        um5Var10.x = eh2Var;
                        um5Var10.g(this.b, false);
                        um5Var10.h(true, false);
                        um5Var10.I = true;
                        um5Var10.setAlpha(0.0f);
                        this.I = this.H;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.R0 = ofFloat3;
                        ofFloat3.addUpdateListener(new gm(this, um5Var10, (byte) 19));
                        this.R0.addListener(new tn5(this, um5Var10, objArr2 == true ? 1 : 0));
                        this.R0.start();
                        d();
                        this.H = um5Var10;
                        um5Var10.h(true, false);
                        this.H.j(false);
                        j();
                    }
                }
                um5Var9.b(false);
                um5 um5Var11 = new um5(this, this.m0, ul5Var);
                um5 um5Var12 = this.H;
                bm5 bm5Var11 = um5Var12.c;
                zl5 zl5Var6 = um5Var12.d;
                bm5 bm5Var12 = um5Var12.e;
                um5Var11.c = bm5Var11;
                um5Var11.d = zl5Var6;
                um5Var11.e = bm5Var12;
                um5Var11.g(this.b, false);
                um5Var11.j(false);
                bm5 bm5Var13 = this.H.c;
                if (bm5Var13 != null) {
                    bm5Var13.setRenderer(um5Var11);
                }
                zl5 zl5Var7 = this.H.d;
                if (zl5Var7 != null) {
                    zl5Var7.setRenderer(um5Var11);
                }
                bm5 bm5Var14 = this.H.e;
                if (bm5Var14 != null) {
                    bm5Var14.setRenderer(um5Var11);
                }
                um5Var11.setAlpha(0.0f);
                um5Var11.setScaleX(0.5f);
                um5Var11.setScaleY(0.5f);
                um5Var11.I = true;
                af5 af5Var = new af5(this, um5Var11, (byte) 7);
                if (um5Var11.a.d.c.S) {
                    af5Var.run();
                } else {
                    cn.h3(af5Var, 250L);
                    um5Var11.p0.add(af5Var);
                }
                um5 um5Var102 = new um5(this, this.m0, ul5Var);
                um5Var102.x = eh2Var;
                um5Var102.g(this.b, false);
                um5Var102.h(true, false);
                um5Var102.I = true;
                um5Var102.setAlpha(0.0f);
                this.I = this.H;
                ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.R0 = ofFloat32;
                ofFloat32.addUpdateListener(new gm(this, um5Var102, (byte) 19));
                this.R0.addListener(new tn5(this, um5Var102, objArr2 == true ? 1 : 0));
                this.R0.start();
                d();
                this.H = um5Var102;
                um5Var102.h(true, false);
                this.H.j(false);
                j();
            } else {
                this.b = true;
                d();
                um5 um5Var13 = new um5(this, this.m0, ul5Var);
                this.H = um5Var13;
                um5Var13.x = eh2Var;
                um5Var13.g(this.b, false);
                this.H.h(true, false);
                this.H.h(true, false);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.H, (Property<um5, Float>) property, 0.0f, 1.0f);
                this.R0 = ofFloat4;
                ofFloat4.addListener(new un5(this, objArr == true ? 1 : 0));
                this.R0.start();
                invalidate();
                c93Var.a(this.f, false);
            }
            b71Var.setEnabled(true);
        }
        boolean z2 = this.b;
        if (z != z2) {
            if (z2) {
                b71Var.setVisibility(0);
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
            ofFloat5.addUpdateListener(new sn5(this, b));
            um5 um5Var14 = this.H;
            um5Var14.r = true;
            int i3 = ul5Var.a;
            this.P0 = this.K0;
            this.y.d();
            this.r.addListener(new tn5(this, um5Var14, b));
            this.r.setInterpolator(k93.f);
            this.r.setDuration(350L);
            qm5 qm5Var2 = this.H.a;
            ValueAnimator valueAnimator4 = this.r;
            if (qm5Var2.I) {
                qm5Var2.K.add(valueAnimator4);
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
            if (qh7.F1(((um5) arrayList.get(i)).x.a.peer) == qh7.F1(groupCallParticipant.peer)) {
                ((um5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = ul5.u5;
        View view = this.q0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = cn.M(328.0f);
        } else if (ul5.t5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = cn.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        this.r0.setVisibility((!ul5.t5 || ul5.u5) ? 8 : 0);
        cb1 cb1Var = this.j0;
        cb1Var.getLayoutParams().height = cn.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.h0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.i0;
        textView2.measure(makeMeasureSpec2, i2);
        cb1Var.getLayoutParams().width = cn.M(46.0f) + (!this.f ? textView.getMeasuredWidth() : textView2.getMeasuredWidth());
        ((ViewGroup.MarginLayoutParams) this.M.getLayoutParams()).rightMargin = ul5.t5 ? cn.M(45.0f) : 0;
        for (int i3 = 0; i3 < 2; i3++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.O0[i3].getLayoutParams();
            if (this.Q0) {
                marginLayoutParams.rightMargin = cn.M(344.0f);
            } else {
                marginLayoutParams.rightMargin = ul5.t5 ? cn.M(180.0f) : 0;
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
        ul5 ul5Var = this.n0;
        if ((z2 || this.K0) && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            this.L0 = false;
            if (this.K0) {
                if (motionEvent.getActionMasked() != 1 || Math.abs(this.M0) <= cn.M(120.0f)) {
                    b(false);
                } else {
                    ul5Var.R0(null);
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
        um5 um5Var = this.H;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        zz0 zz0Var = um5Var.R;
        Rect rect = um5Var.C0;
        zz0Var.getHitRect(rect);
        if (!rect.contains((int) x, (int) y)) {
            if (motionEvent.getActionMasked() == 0 && !this.K0) {
                RectF rectF = cn.P;
                rectF.set(0.0f, a.getCurrentActionBarHeight(), this.H.getMeasuredWidth() + ((ul5.t5 && this.c0) ? -cn.M(90.0f) : 0), this.H.getMeasuredHeight() + ((ul5.t5 || !this.c0) ? 0 : -cn.M(90.0f)));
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
                    xfa xfaVar = this.M;
                    rectF2.set(xfaVar.getX(), xfaVar.getY(), xfaVar.getX() + xfaVar.getWidth(), xfaVar.getY() + xfaVar.getHeight());
                    if (this.m0 != null && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                        boolean z3 = false;
                        z = false;
                        for (int i = 0; i < this.m0.f.size(); i++) {
                            if (this.Q == qh7.F1(((eh2) this.m0.f.get(i)).a.peer)) {
                                ul5Var.R0((eh2) this.m0.f.get(i));
                                z3 = true;
                                z = true;
                            }
                        }
                        if (!z3) {
                            ul5Var.R0(new eh2((TLRPC.GroupCallParticipant) this.m0.d.f(this.Q), false));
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
                        d8d d8dVar = this.H.a.d;
                        RectF rectF3 = cn.P;
                        rectF3.set(d8dVar.getX(), d8dVar.getY(), d8dVar.getX() + d8dVar.getMeasuredWidth(), d8dVar.getY() + d8dVar.getMeasuredHeight());
                        rectF3.inset(((d8dVar.getMeasuredHeight() * this.H.a.a0) - d8dVar.getMeasuredHeight()) / 2.0f, ((d8dVar.getMeasuredWidth() * this.H.a.a0) - d8dVar.getMeasuredWidth()) / 2.0f);
                        boolean z4 = ul5.t5;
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

    public void setGroupCall(dh2 dh2Var) {
        this.m0 = dh2Var;
    }

    public void setIsTablet(boolean z) {
        if (this.Q0 != z) {
            this.Q0 = z;
            b71 b71Var = this.o0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) b71Var.getLayoutParams();
            layoutParams.gravity = z ? 85 : 51;
            layoutParams.rightMargin = z ? cn.M(328.0f) : 0;
            layoutParams.bottomMargin = z ? -cn.M(8.0f) : 0;
            if (this.Q0) {
                b71Var.setImageDrawable(getContext().getDrawable(R.drawable.msg_calls_minimize));
                return;
            }
            ag0 ag0Var = new ag0(false);
            ag0Var.a(-1);
            b71Var.setImageDrawable(ag0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.d0 != f) {
            this.d0 = f;
            invalidate();
            um5 um5Var = this.H;
            if (um5Var != null) {
                um5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        df0 df0Var;
        boolean z2;
        int i;
        long j;
        TLRPC.Chat O0;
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
                w85 w85Var = new w85(this, (byte) 18);
                this.T0 = w85Var;
                cn.h3(w85Var, (System.currentTimeMillis() - this.S0) + 50);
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
                if (qh7.F1(this.e.a.peer) == qh7.F1(groupCallParticipant.peer)) {
                    i = i3;
                } else {
                    long F1 = qh7.F1(groupCallParticipant.peer);
                    i = i3;
                    if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                        continue;
                    } else {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i4 == 0) {
                            this.Q = qh7.F1(groupCallParticipant.peer);
                        }
                        if (i4 < 3) {
                            if (F1 > 0) {
                                user = cq7.w1(i2).b2(Long.valueOf(F1));
                                O0 = null;
                            } else {
                                O0 = cq7.w1(i2).O0(Long.valueOf(F1));
                                user = null;
                            }
                            if (user != null || O0 != null) {
                                df0Var.b(i4, i2, groupCallParticipant);
                                if (i4 != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(lvc.k(user, true), new vrc(cn.o()), 0);
                                } else {
                                    spannableStringBuilder.append(O0.title, new vrc(cn.o()), 0);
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
                xfa xfaVar = this.M;
                this.T = xfaVar.getLeft();
                this.V = xfaVar.getRight();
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
        String J0 = uo6.J0(i4, "MembersAreSpeakingToast");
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
