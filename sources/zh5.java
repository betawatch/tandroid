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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class zh5 extends FrameLayout {
    public boolean A0;
    public boolean B0;
    public ValueAnimator C0;
    public long D0;
    public yg5 E;
    public boolean E0;
    public yg5 F;
    public float F0;
    public final gf5 G;
    public float G0;
    public final pd5 H;
    public boolean H0;
    public final ArrayList I;
    public boolean I0;
    public final p7a J;
    public float J0;
    public final sd0 K;
    public ValueAnimator K0;
    public final TextView L;
    public final UndoView[] L0;
    public boolean M;
    public boolean M0;
    public long N;
    public boolean N0;
    public float O;
    public ValueAnimator O0;
    public float P;
    public long P0;
    public float Q;
    public ra5 Q0;
    public float R;
    public float S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public float a0;
    public boolean b;
    public final GradientDrawable b0;
    public float c;
    public final GradientDrawable c0;
    public long d;
    public final x63 d0;
    public af2 e;
    public final TextView e0;
    public boolean f;
    public final TextView f0;
    public final n91 g0;
    public long h;
    public boolean h0;
    public final ex3 i0;
    public ze2 j0;
    public final xf5 k0;
    public final m51 l0;
    public final e7 m0;
    public float n;
    public final View n0;
    public final View o0;
    public float p0;
    public float q0;
    public ValueAnimator r;
    public float r0;
    public boolean s;
    public float s0;
    public float t0;
    public boolean u0;
    public float v0;
    public final ImageView w;
    public float w0;
    public final LongSparseIntArray x;
    public int x0;
    public final qo y;
    public int y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public zh5(LaunchActivity launchActivity, gf5 gf5Var, pd5 pd5Var, ArrayList arrayList, ze2 ze2Var, xf5 xf5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new qo((int[]) null);
        this.P = 1.0f;
        final byte b = 1;
        this.W = true;
        final td5 td5Var = (td5) this;
        this.i0 = new ex3(td5Var, (byte) 15);
        this.z0 = 1.0f;
        byte b2 = 2;
        this.L0 = new UndoView[2];
        this.G = gf5Var;
        this.H = pd5Var;
        this.I = arrayList;
        this.j0 = ze2Var;
        this.k0 = xf5Var;
        m51 m51Var = new m51(launchActivity, b2);
        this.l0 = m51Var;
        pe0 pe0Var = new pe0(false);
        pe0Var.a(-1);
        m51Var.setImageDrawable(pe0Var);
        m51Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        m51Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        m51Var.setBackground(gyb.c0(hp2.o(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.n0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, hp2.o(-16777216, uv7.y1)});
        this.b0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, l3f.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.o0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, hp2.o(-16777216, uv7.y1)});
        this.c0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, l3f.e(uv7.p2, -1, 5));
        addView(m51Var, l3f.e(56, -1, 51));
        final Object[] objArr = 0 == true ? 1 : 0;
        m51Var.setOnClickListener(new View.OnClickListener() { // from class: vh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = objArr;
                td5 td5Var2 = td5Var;
                switch (b3) {
                    case 0:
                        td5Var2.R0.onBackPressed();
                        break;
                    default:
                        if (td5Var2.b) {
                            boolean z = !td5Var2.f;
                            td5Var2.f = z;
                            td5Var2.d0.a(z, true);
                            td5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        e7 e7Var = new e7(b2, launchActivity, td5Var);
        this.m0 = e7Var;
        int M = bm.M(20.0f);
        int o = hp2.o(-1, 100);
        zv9 g0 = gyb.g0(M, M, M, M, 0, o, o);
        n91 n91Var = new n91((Object) td5Var, (Context) launchActivity, (Object) g0, (byte) 8);
        this.g0 = n91Var;
        n91Var.setOnClickListener(new View.OnClickListener() { // from class: vh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                td5 td5Var2 = td5Var;
                switch (b3) {
                    case 0:
                        td5Var2.R0.onBackPressed();
                        break;
                    default:
                        if (td5Var2.b) {
                            boolean z = !td5Var2.f;
                            td5Var2.f = z;
                            td5Var2.d0.a(z, true);
                            td5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        g0.setCallback(n91Var);
        addView(n91Var);
        x63 x63Var = new x63(launchActivity, R.drawable.msg_pin_filled, -1);
        this.d0 = x63Var;
        float f = -bm.M(1.0f);
        float M2 = bm.M(2.0f);
        float M3 = bm.M(1.0f);
        x63Var.i = f;
        x63Var.j = M2;
        x63Var.k = M3;
        x63Var.invalidateSelf();
        e7Var.setImageDrawable(x63Var);
        e7Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        addView(e7Var, l3f.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.e0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        textView.setText(ki6.M0(2131752574, null));
        TextView textView2 = new TextView(launchActivity);
        this.f0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(ki6.M0(2131752573, null));
        addView(textView, l3f.e(-2, -2, 51));
        addView(textView2, l3f.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(ki6.M0(2131754803, null));
        int M4 = bm.M(4.0f);
        imageView.setPadding(M4, M4, M4, M4);
        imageView.setBackground(gyb.c0(hp2.o(-1, 55), 1, -1));
        imageView.setOnClickListener(new eh3(td5Var, xf5Var, (byte) 28));
        addView(imageView, l3f.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        p7a p7aVar = new p7a(td5Var, launchActivity, gyb.Y(bm.M(18.0f), hp2.o(gyb.v0(null, gyb.ch, false), uv7.h3)), (byte) 19);
        this.J = p7aVar;
        sd0 sd0Var = new sd0(launchActivity, true);
        this.K = sd0Var;
        sd0Var.setStyle(10);
        p7aVar.setClipChildren(false);
        p7aVar.setClipToPadding(false);
        p7aVar.addView(sd0Var, l3f.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.L = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        p7aVar.addView(textView3, l3f.e(-2, -2, 16));
        addView(p7aVar, l3f.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.L0[i] = new st1(td5Var, launchActivity);
            this.L0[i].setHideAnimationType(2);
            this.L0[i].setAdditionalTranslationY(bm.M(10.0f));
            addView(this.L0[i], l3f.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.g0.setVisibility(8);
        setIsTablet(xf5.r5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiVisible(boolean z) {
        if (this.W != z) {
            this.W = z;
            xf5 xf5Var = ((td5) this).R0;
            if (xf5Var.P3 != null) {
                xf5Var.k5.a(!r1.W, true);
            }
            ex3 ex3Var = this.i0;
            if (!z || !this.b) {
                this.h0 = false;
                bm.r(ex3Var);
            } else if (!this.h0) {
                this.h0 = true;
                bm.g3(ex3Var, 3000L);
            }
            yg5 yg5Var = this.E;
            if (yg5Var != null) {
                yg5Var.requestLayout();
            }
        }
    }

    public final void b(boolean z) {
        ValueAnimator ofFloat;
        byte b = 0;
        if (this.H0) {
            this.H0 = false;
            float f = this.J0;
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
            this.K0 = ofFloat;
            ofFloat.addUpdateListener(new wh5(this, b));
            this.K0.addListener(new yh5(this, b2));
            ValueAnimator valueAnimator = this.K0;
            f73 f73Var = f73.f;
            valueAnimator.setInterpolator(f73Var);
            this.K0.setDuration(z ? 350L : 200L);
            this.K0.setInterpolator(f73Var);
            yg5 yg5Var = this.E;
            if (yg5Var != null) {
                ug5 ug5Var = yg5Var.a;
                ValueAnimator valueAnimator2 = this.K0;
                if (ug5Var.F) {
                    ug5Var.H.add(valueAnimator2);
                } else {
                    valueAnimator2.start();
                }
            } else {
                this.K0.start();
            }
            this.h = System.currentTimeMillis();
        }
        this.I0 = false;
    }

    public final boolean c() {
        return (this.f || System.currentTimeMillis() - this.h <= 2000 || this.H0 || this.u0) ? false : true;
    }

    public final void d() {
        yg5 yg5Var = this.E;
        if (yg5Var != null) {
            if (yg5Var.o0 || yg5Var.p0 != 0.0f) {
                yg5Var.o0 = false;
                yg5Var.p0 = 0.0f;
                yg5Var.a.invalidate();
                yg5Var.invalidate();
            }
            this.E.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yg5 yg5Var;
        yg5 yg5Var2;
        yg5 yg5Var3;
        UndoView[] undoViewArr;
        if (xf5.r5) {
            this.T = true;
            super.dispatchDraw(canvas);
            this.T = false;
        }
        this.U = true;
        super.dispatchDraw(canvas);
        this.U = false;
        if (this.F != null || this.E != null) {
            gf5 gf5Var = this.G;
            float y = gf5Var.getY() - getTop();
            float measuredHeight = (gf5Var.getMeasuredHeight() + y) - gf5Var.getTranslationY();
            float f = this.c;
            canvas.save();
            boolean z = xf5.r5;
            if (!z && (yg5Var = this.E) != null && !yg5Var.P && yg5Var.c != null) {
                float f2 = 1.0f - f;
                canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            } else if (z) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            yg5 yg5Var4 = this.F;
            if (yg5Var4 != null && yg5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.F.getX(), this.F.getY());
                this.F.draw(canvas);
                canvas.restore();
            }
            yg5 yg5Var5 = this.E;
            if (yg5Var5 != null && yg5Var5.getParent() != null) {
                if (this.E.getAlpha() != 1.0f) {
                    RectF rectF = bm.P;
                    rectF.set(this.E.getX(), this.E.getY(), this.E.getX() + this.E.getMeasuredWidth(), this.E.getY() + this.E.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.E.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                boolean z2 = this.H0 || this.K0 != null;
                if (z2) {
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - ((xf5.q5 || xf5.r5) ? 0 : bm.M(90.0f)));
                }
                canvas.translate(this.E.getX(), this.E.getY());
                yg5 yg5Var6 = this.E;
                float f3 = this.J0;
                if (yg5Var6.o0 != z2 || yg5Var6.p0 != f3) {
                    yg5Var6.o0 = z2;
                    yg5Var6.p0 = f3;
                    yg5Var6.a.invalidate();
                    yg5Var6.invalidate();
                }
                this.E.i(this.z0, this.v0, this.w0, this.s0, this.t0, this.A0 || this.C0 != null);
                this.E.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        for (int i = 0; i < 2; i++) {
            UndoView[] undoViewArr2 = this.L0;
            if (undoViewArr2[i].getVisibility() == 0) {
                canvas.save();
                float f4 = xf5.q5 ? 0.0f : (1.0f - this.a0) * (-bm.M(90.0f));
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), ((getMeasuredHeight() - (xf5.q5 ? 0 : bm.M(90.0f))) + f4) - bm.M(18.0f));
                if (this.N0) {
                    canvas.translate(undoViewArr2[i].getX() - bm.M(8.0f), undoViewArr2[i].getY() - bm.M(8.0f));
                } else {
                    canvas.translate(undoViewArr2[i].getX() - bm.M(8.0f), ((undoViewArr2[i].getY() - (xf5.q5 ? 0 : bm.M(90.0f))) + f4) - bm.M(26.0f));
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
        float f5 = (1.0f - this.a0) * this.c;
        ValueAnimator valueAnimator = this.O0;
        GradientDrawable gradientDrawable = this.b0;
        GradientDrawable gradientDrawable2 = this.c0;
        if (valueAnimator == null || (yg5Var2 = this.F) == null || (yg5Var3 = this.E) == null) {
            yg5 yg5Var7 = this.E;
            float f6 = 255.0f * f5;
            if (yg5Var7 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - yg5Var7.a0) * f6));
                gradientDrawable2.setAlpha((int) ((1.0f - this.E.a0) * f6));
            } else {
                int i2 = (int) f6;
                gradientDrawable.setAlpha(i2);
                gradientDrawable2.setAlpha(i2);
            }
        } else {
            boolean z3 = yg5Var2.W;
            boolean z4 = yg5Var3.W;
            int alpha = (int) ((z3 != z4 ? (!z4 ? 1.0f - yg5Var3.getAlpha() : yg5Var3.getAlpha()) * f5 : !z4 ? 0.0f : f5) * 255.0f);
            gradientDrawable.setAlpha(alpha);
            gradientDrawable2.setAlpha(alpha);
        }
        this.l0.setAlpha(f5);
        ze2 ze2Var = this.j0;
        e7 e7Var = this.m0;
        ImageView imageView = this.w;
        if (ze2Var == null || !ze2Var.b.rtmp_stream) {
            e7Var.setAlpha(f5);
            e7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        } else {
            e7Var.setAlpha(0.0f);
            e7Var.setVisibility(4);
            imageView.setAlpha(f5);
            imageView.setVisibility(0);
            if (xf5.q5) {
                imageView.setTranslationX((1.0f - this.a0) * (-bm.M(72.0f)));
            } else {
                imageView.setTranslationX(0.0f);
            }
        }
        int measuredWidth = getMeasuredWidth();
        TextView textView = this.e0;
        float measuredWidth2 = measuredWidth - textView.getMeasuredWidth();
        int measuredWidth3 = getMeasuredWidth();
        TextView textView2 = this.f0;
        float measuredWidth4 = measuredWidth3 - textView2.getMeasuredWidth();
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - bm.M(1.0f);
        x63 x63Var = this.d0;
        float f7 = x63Var.g;
        float z5 = (jo4.z(1.0f, f7, measuredWidth2, measuredWidth4 * f7) - bm.M(21.0f)) - (xf5.r5 ? bm.M(328.0f) : xf5.q5 ? bm.M(180.0f) : 0);
        textView.setTranslationX(z5);
        textView2.setTranslationX(z5);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        n91 n91Var = this.g0;
        n91Var.setTranslationX(z5 - bm.M(36.0f));
        n91Var.setTranslationY((a.getCurrentActionBarHeight() - n91Var.getMeasuredHeight()) / 2.0f);
        e7Var.setTranslationX(z5 - bm.M(44.0f));
        textView.setAlpha((1.0f - x63Var.g) * f5);
        textView2.setAlpha(x63Var.g * f5);
        n91Var.setAlpha(f5);
        float f8 = this.P;
        p7a p7aVar = this.J;
        if (f8 != 1.0f) {
            float f9 = f8 + 0.07272727f;
            this.P = f9;
            if (f9 > 1.0f) {
                this.P = 1.0f;
            } else {
                invalidate();
            }
            p7aVar.invalidate();
        }
        boolean z6 = this.M;
        float f10 = this.O;
        if (z6) {
            if (f10 != 1.0f) {
                float f11 = f10 + 0.10666667f;
                this.O = f11;
                if (f11 > 1.0f) {
                    this.O = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f10 != 0.0f) {
            float f12 = f10 - 0.10666667f;
            this.O = f12;
            if (f12 < 0.0f) {
                this.O = 0.0f;
            } else {
                invalidate();
            }
        }
        if (xf5.q5) {
            p7aVar.setTranslationY(bm.M(16.0f));
        } else {
            p7aVar.setTranslationY((bm.M(8.0f) * this.a0) + ((1.0f - this.a0) * a.getCurrentActionBarHeight()) + bm.M(8.0f));
        }
        p7aVar.setAlpha(this.O * this.c);
        p7aVar.setScaleX((this.O * 0.5f) + 0.5f);
        p7aVar.setScaleY((this.O * 0.5f) + 0.5f);
        if (xf5.r5) {
            this.V = true;
            super.dispatchDraw(canvas);
            this.V = false;
        } else {
            super.dispatchDraw(canvas);
        }
        pd5 pd5Var = this.H;
        if (pd5Var.getVisibility() == 0) {
            for (int i3 = 0; i3 < pd5Var.getChildCount(); i3++) {
                cg5 cg5Var = (cg5) pd5Var.getChildAt(i3);
                if (cg5Var.getVisibility() == 0 && cg5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(pd5Var.getX() + cg5Var.getX(), pd5Var.getY() + cg5Var.getY());
                    canvas.scale(cg5Var.getScaleX(), cg5Var.getScaleY(), cg5Var.getMeasuredWidth() / 2.0f, cg5Var.getMeasuredHeight() / 2.0f);
                    cg5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.U;
        gf5 gf5Var = this.G;
        if (!z) {
            UndoView[] undoViewArr = this.L0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof yg5) {
                    yg5 yg5Var = (yg5) view;
                    if (yg5Var != this.E && yg5Var != this.F && !this.V && !yg5Var.y0) {
                        if (yg5Var.c == null) {
                            if (!xf5.r5) {
                                return super.drawChild(canvas, view, j);
                            }
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                        float y = gf5Var.getY() - getTop();
                        float measuredHeight = (gf5Var.getMeasuredHeight() + y) - gf5Var.getTranslationY();
                        float f = this.c;
                        if (yg5Var.d == null) {
                            f = 0.0f;
                        }
                        canvas.save();
                        float f2 = 1.0f - f;
                        canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
                        boolean drawChild2 = super.drawChild(canvas, view, j);
                        canvas.restore();
                        return drawChild2;
                    }
                } else if (!this.T) {
                    return super.drawChild(canvas, view, j);
                }
            }
        } else if ((view instanceof yg5) && ((yg5) view).y0) {
            float y2 = gf5Var.getY() - getTop();
            float measuredHeight2 = (gf5Var.getMeasuredHeight() + y2) - gf5Var.getTranslationY();
            canvas.save();
            canvas.clipRect(0.0f, y2, getMeasuredWidth(), measuredHeight2);
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        return true;
    }

    public final void e(yg5 yg5Var) {
        this.I.remove(yg5Var);
        long C1 = db7.C1(yg5Var.x.a.peer);
        this.x.put(C1, r2.get(C1, 0) - 1);
    }

    public final void f() {
        zh5 zh5Var;
        if (this.A0) {
            this.A0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.C0 = ofFloat;
            zh5Var = this;
            ofFloat.addUpdateListener(new cx4(zh5Var, this.z0, this.s0, this.t0, (byte) 1));
            zh5Var.C0.addListener(new yh5(zh5Var, (byte) 2));
            zh5Var.C0.setDuration(350L);
            zh5Var.C0.setInterpolator(f73.f);
            zh5Var.C0.start();
            zh5Var.h = System.currentTimeMillis();
        } else {
            zh5Var = this;
        }
        zh5Var.B0 = false;
        zh5Var.u0 = false;
    }

    public abstract void g(boolean z);

    public UndoView getUndoView() {
        UndoView[] undoViewArr = this.L0;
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
    public final void h(af2 af2Var) {
        long C1;
        yg5 yg5Var;
        yg5 yg5Var2;
        ug5 ug5Var;
        eg5 eg5Var;
        cg5 cg5Var;
        eg5 eg5Var2;
        af2 af2Var2;
        af2 af2Var3 = this.e;
        if (af2Var == null) {
            if (af2Var3 == null) {
                return;
            } else {
                C1 = 0;
            }
        } else if (af2Var.equals(af2Var3)) {
            return;
        } else {
            C1 = db7.C1(af2Var.a.peer);
        }
        yg5 yg5Var3 = this.E;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (yg5Var3 != null) {
            ArrayList arrayList = yg5Var3.m0;
            for (int i = 0; i < arrayList.size(); i++) {
                ((Runnable) arrayList.get(i)).run();
            }
            arrayList.clear();
        }
        ValueAnimator valueAnimator = this.O0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (af2Var2 = this.e) != null) {
            sharedInstance.requestFullScreen(af2Var2.a, false, af2Var2.b);
        }
        this.e = af2Var;
        byte b = 1;
        if (sharedInstance != null && af2Var != null) {
            sharedInstance.requestFullScreen(af2Var.a, true, af2Var.b);
        }
        this.d = C1;
        boolean z = this.b;
        this.h = System.currentTimeMillis();
        byte b2 = 2;
        m51 m51Var = this.l0;
        xf5 xf5Var = this.k0;
        if (af2Var == null) {
            if (this.b) {
                ValueAnimator valueAnimator2 = this.r;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.b = false;
                yg5 yg5Var4 = this.E;
                if (yg5Var4.c != null || yg5Var4.d != null || yg5Var4.e != null) {
                    af2 af2Var4 = yg5Var4.x;
                    if (ze2.E(af2Var4.a, af2Var4.b, this.j0)) {
                        this.E.h(false, true);
                    }
                }
                this.E.b(true);
                eg5 eg5Var3 = this.E.c;
                if (eg5Var3 != null) {
                    eg5Var3.setRenderer(null);
                }
                cg5 cg5Var2 = this.E.d;
                if (cg5Var2 != null) {
                    cg5Var2.setRenderer(null);
                }
                eg5 eg5Var4 = this.E.e;
                if (eg5Var4 != null) {
                    eg5Var4.setRenderer(null);
                }
                yg5 yg5Var5 = this.E;
                yg5Var5.animate().alpha(0.0f).setListener(new xh5(this, yg5Var5, b2)).setDuration(350L).start();
            }
            m51Var.setEnabled(false);
            this.f = false;
        } else {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.I;
                if (i2 >= arrayList2.size()) {
                    yg5Var = null;
                    break;
                } else {
                    if (((yg5) arrayList2.get(i2)).x.equals(af2Var)) {
                        yg5Var = (yg5) arrayList2.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            Property property = View.ALPHA;
            x63 x63Var = this.d0;
            if (yg5Var != null) {
                ValueAnimator valueAnimator3 = this.r;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                if (this.b) {
                    this.f = false;
                    x63Var.a(false, false);
                    this.E.b(false);
                    yg5Var.b(false);
                    if (!this.N0) {
                        yg5 yg5Var6 = this.E;
                        if (yg5Var6.c != null || yg5Var6.d != null || yg5Var6.e != null) {
                            yg5Var2 = new yg5(this, this.j0, xf5Var);
                            yg5 yg5Var7 = this.E;
                            eg5 eg5Var5 = yg5Var7.c;
                            cg5 cg5Var3 = yg5Var7.d;
                            eg5 eg5Var6 = yg5Var7.e;
                            yg5Var2.c = eg5Var5;
                            yg5Var2.d = cg5Var3;
                            yg5Var2.e = eg5Var6;
                            yg5Var2.g(this.b, false);
                            yg5Var2.j(false);
                            eg5 eg5Var7 = this.E.c;
                            if (eg5Var7 != null) {
                                eg5Var7.setRenderer(yg5Var2);
                            }
                            cg5 cg5Var4 = this.E.d;
                            if (cg5Var4 != null) {
                                cg5Var4.setRenderer(yg5Var2);
                            }
                            eg5 eg5Var8 = this.E.e;
                            if (eg5Var8 != null) {
                                eg5Var8.setRenderer(yg5Var2);
                            }
                            yg5 yg5Var8 = new yg5(this, this.j0, xf5Var);
                            yg5Var8.x = yg5Var.x;
                            eg5 eg5Var9 = yg5Var.c;
                            cg5 cg5Var5 = yg5Var.d;
                            eg5 eg5Var10 = yg5Var.e;
                            yg5Var8.c = eg5Var9;
                            yg5Var8.d = cg5Var5;
                            yg5Var8.e = eg5Var10;
                            yg5Var8.g(this.b, false);
                            yg5Var8.j(false);
                            ug5Var = yg5Var8.a;
                            ug5Var.d.setAlpha(1.0f);
                            ug5Var.e.setAlpha(1.0f);
                            eg5Var = yg5Var.c;
                            if (eg5Var != null) {
                                eg5Var.setRenderer(yg5Var8);
                            }
                            cg5Var = yg5Var.d;
                            if (cg5Var != null) {
                                cg5Var.setRenderer(yg5Var8);
                            }
                            eg5Var2 = yg5Var.e;
                            if (eg5Var2 != null) {
                                eg5Var2.setRenderer(yg5Var8);
                            }
                            yg5Var8.F = true;
                            yg5Var8.setAlpha(0.0f);
                            this.F = this.E;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(yg5Var8, (Property<yg5, Float>) property, 0.0f, 1.0f);
                            this.O0 = ofFloat;
                            ofFloat.addListener(new k8(this, yg5Var8, yg5Var, (byte) 7));
                            if (yg5Var2 != null) {
                                yg5Var2.setAlpha(0.0f);
                                yg5Var2.setScaleX(0.5f);
                                yg5Var2.setScaleY(0.5f);
                                yg5Var2.F = true;
                            }
                            pj4 pj4Var = new pj4((Object) this, (Object) yg5Var, (Object) yg5Var2, (byte) 20);
                            if (ug5Var.d.c.P) {
                                bm.g3(pj4Var, 250L);
                                yg5Var8.m0.add(pj4Var);
                            } else {
                                pj4Var.run();
                            }
                            d();
                            this.E = yg5Var8;
                            yg5Var8.h(true, false);
                            j();
                        }
                    }
                    yg5Var2 = null;
                    yg5 yg5Var82 = new yg5(this, this.j0, xf5Var);
                    yg5Var82.x = yg5Var.x;
                    eg5 eg5Var92 = yg5Var.c;
                    cg5 cg5Var52 = yg5Var.d;
                    eg5 eg5Var102 = yg5Var.e;
                    yg5Var82.c = eg5Var92;
                    yg5Var82.d = cg5Var52;
                    yg5Var82.e = eg5Var102;
                    yg5Var82.g(this.b, false);
                    yg5Var82.j(false);
                    ug5Var = yg5Var82.a;
                    ug5Var.d.setAlpha(1.0f);
                    ug5Var.e.setAlpha(1.0f);
                    eg5Var = yg5Var.c;
                    if (eg5Var != null) {
                    }
                    cg5Var = yg5Var.d;
                    if (cg5Var != null) {
                    }
                    eg5Var2 = yg5Var.e;
                    if (eg5Var2 != null) {
                    }
                    yg5Var82.F = true;
                    yg5Var82.setAlpha(0.0f);
                    this.F = this.E;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(yg5Var82, (Property<yg5, Float>) property, 0.0f, 1.0f);
                    this.O0 = ofFloat2;
                    ofFloat2.addListener(new k8(this, yg5Var82, yg5Var, (byte) 7));
                    if (yg5Var2 != null) {
                    }
                    pj4 pj4Var2 = new pj4((Object) this, (Object) yg5Var, (Object) yg5Var2, (byte) 20);
                    if (ug5Var.d.c.P) {
                    }
                    d();
                    this.E = yg5Var82;
                    yg5Var82.h(true, false);
                    j();
                } else {
                    this.b = true;
                    d();
                    this.E = yg5Var;
                    yg5Var.h(true, true);
                    invalidate();
                    x63Var.a(this.f, false);
                }
            } else if (this.b) {
                yg5 yg5Var9 = this.E;
                if (yg5Var9.c == null) {
                    if (!((yg5Var9.d != null) | (yg5Var9.e != null))) {
                        yg5Var9.b(true);
                        yg5 yg5Var10 = new yg5(this, this.j0, xf5Var);
                        yg5Var10.x = af2Var;
                        yg5Var10.g(this.b, false);
                        yg5Var10.h(true, false);
                        yg5Var10.F = true;
                        yg5Var10.setAlpha(0.0f);
                        this.F = this.E;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.O0 = ofFloat3;
                        ofFloat3.addUpdateListener(new fl(this, yg5Var10, (byte) 19));
                        this.O0.addListener(new xh5(this, yg5Var10, objArr2 == true ? 1 : 0));
                        this.O0.start();
                        d();
                        this.E = yg5Var10;
                        yg5Var10.h(true, false);
                        this.E.j(false);
                        j();
                    }
                }
                yg5Var9.b(false);
                yg5 yg5Var11 = new yg5(this, this.j0, xf5Var);
                yg5 yg5Var12 = this.E;
                eg5 eg5Var11 = yg5Var12.c;
                cg5 cg5Var6 = yg5Var12.d;
                eg5 eg5Var12 = yg5Var12.e;
                yg5Var11.c = eg5Var11;
                yg5Var11.d = cg5Var6;
                yg5Var11.e = eg5Var12;
                yg5Var11.g(this.b, false);
                yg5Var11.j(false);
                eg5 eg5Var13 = this.E.c;
                if (eg5Var13 != null) {
                    eg5Var13.setRenderer(yg5Var11);
                }
                cg5 cg5Var7 = this.E.d;
                if (cg5Var7 != null) {
                    cg5Var7.setRenderer(yg5Var11);
                }
                eg5 eg5Var14 = this.E.e;
                if (eg5Var14 != null) {
                    eg5Var14.setRenderer(yg5Var11);
                }
                yg5Var11.setAlpha(0.0f);
                yg5Var11.setScaleX(0.5f);
                yg5Var11.setScaleY(0.5f);
                yg5Var11.F = true;
                si4 si4Var = new si4(this, yg5Var11, (byte) 28);
                if (yg5Var11.a.d.c.P) {
                    si4Var.run();
                } else {
                    bm.g3(si4Var, 250L);
                    yg5Var11.m0.add(si4Var);
                }
                yg5 yg5Var102 = new yg5(this, this.j0, xf5Var);
                yg5Var102.x = af2Var;
                yg5Var102.g(this.b, false);
                yg5Var102.h(true, false);
                yg5Var102.F = true;
                yg5Var102.setAlpha(0.0f);
                this.F = this.E;
                ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.O0 = ofFloat32;
                ofFloat32.addUpdateListener(new fl(this, yg5Var102, (byte) 19));
                this.O0.addListener(new xh5(this, yg5Var102, objArr2 == true ? 1 : 0));
                this.O0.start();
                d();
                this.E = yg5Var102;
                yg5Var102.h(true, false);
                this.E.j(false);
                j();
            } else {
                this.b = true;
                d();
                yg5 yg5Var13 = new yg5(this, this.j0, xf5Var);
                this.E = yg5Var13;
                yg5Var13.x = af2Var;
                yg5Var13.g(this.b, false);
                this.E.h(true, false);
                this.E.h(true, false);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.E, (Property<yg5, Float>) property, 0.0f, 1.0f);
                this.O0 = ofFloat4;
                ofFloat4.addListener(new yh5(this, objArr == true ? 1 : 0));
                this.O0.start();
                invalidate();
                x63Var.a(this.f, false);
            }
            m51Var.setEnabled(true);
        }
        boolean z2 = this.b;
        if (z != z2) {
            if (z2) {
                m51Var.setVisibility(0);
                this.m0.setVisibility(0);
                this.f0.setVisibility(0);
                this.g0.setVisibility(0);
            } else {
                setUiVisible(true);
                if (this.h0) {
                    this.h0 = false;
                    bm.r(this.i0);
                }
            }
            g(true);
            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(this.c, this.b ? 1.0f : 0.0f);
            this.r = ofFloat5;
            ofFloat5.addUpdateListener(new wh5(this, b));
            yg5 yg5Var14 = this.E;
            yg5Var14.r = true;
            int i3 = xf5Var.a;
            this.M0 = this.H0;
            this.y.d();
            this.r.addListener(new xh5(this, yg5Var14, b));
            this.r.setInterpolator(f73.f);
            this.r.setDuration(350L);
            ug5 ug5Var2 = this.E.a;
            ValueAnimator valueAnimator4 = this.r;
            if (ug5Var2.F) {
                ug5Var2.H.add(valueAnimator4);
            } else {
                valueAnimator4.start();
            }
        }
        b(this.e == null);
    }

    public final void i(TLRPC.GroupCallParticipant groupCallParticipant, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I;
            if (i >= arrayList.size()) {
                return;
            }
            if (db7.C1(((yg5) arrayList.get(i)).x.a.peer) == db7.C1(groupCallParticipant.peer)) {
                ((yg5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = xf5.r5;
        View view = this.n0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = bm.M(328.0f);
        } else if (xf5.q5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = bm.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        this.o0.setVisibility((!xf5.q5 || xf5.r5) ? 8 : 0);
        n91 n91Var = this.g0;
        n91Var.getLayoutParams().height = bm.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.e0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.f0;
        textView2.measure(makeMeasureSpec2, i2);
        n91Var.getLayoutParams().width = bm.M(46.0f) + (!this.f ? textView.getMeasuredWidth() : textView2.getMeasuredWidth());
        ((ViewGroup.MarginLayoutParams) this.J.getLayoutParams()).rightMargin = xf5.q5 ? bm.M(45.0f) : 0;
        for (int i3 = 0; i3 < 2; i3++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.L0[i3].getLayoutParams();
            if (this.N0) {
                marginLayoutParams.rightMargin = bm.M(344.0f);
            } else {
                marginLayoutParams.rightMargin = xf5.q5 ? bm.M(180.0f) : 0;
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
        boolean z2 = this.I0;
        xf5 xf5Var = this.k0;
        if ((z2 || this.H0) && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            this.I0 = false;
            if (this.H0) {
                if (motionEvent.getActionMasked() != 1 || Math.abs(this.J0) <= bm.M(120.0f)) {
                    b(false);
                } else {
                    xf5Var.Q0(null);
                }
            }
            invalidate();
        }
        if (!this.b || (!(this.I0 || this.H0 || this.E0 || this.B0 || this.u0 || this.A0 || motionEvent.getActionMasked() == 0) || this.E == null)) {
            f();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.I0 = false;
            this.H0 = false;
            this.B0 = false;
            this.u0 = false;
            this.A0 = false;
        }
        if (motionEvent.getActionMasked() == 0 && this.K0 != null) {
            this.I0 = false;
            this.H0 = true;
            this.G0 = motionEvent.getY() - this.J0;
            this.K0.removeAllListeners();
            this.K0.cancel();
            this.K0 = null;
        } else if (this.K0 != null) {
            f();
            return false;
        }
        yg5 yg5Var = this.E;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ny0 ny0Var = yg5Var.O;
        Rect rect = yg5Var.z0;
        ny0Var.getHitRect(rect);
        if (!rect.contains((int) x, (int) y)) {
            if (motionEvent.getActionMasked() == 0 && !this.H0) {
                RectF rectF = bm.P;
                rectF.set(0.0f, a.getCurrentActionBarHeight(), this.E.getMeasuredWidth() + ((xf5.q5 && this.W) ? -bm.M(90.0f) : 0), this.E.getMeasuredHeight() + ((xf5.q5 || !this.W) ? 0 : -bm.M(90.0f)));
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.D0 = System.currentTimeMillis();
                    this.E0 = true;
                    this.I0 = true;
                    this.F0 = motionEvent.getX();
                    this.G0 = motionEvent.getY();
                }
            } else if ((this.I0 || this.H0 || this.E0) && motionEvent.getActionMasked() == 2) {
                float abs = Math.abs(this.F0 - motionEvent.getX());
                float f = this.a;
                if (abs > f || Math.abs(this.G0 - motionEvent.getY()) > f) {
                    this.E0 = false;
                }
                if (this.I0 && !this.A0 && Math.abs(this.G0 - motionEvent.getY()) > (r8 << 1)) {
                    this.G0 = motionEvent.getY();
                    this.I0 = false;
                    this.H0 = true;
                } else if (this.H0) {
                    this.J0 = motionEvent.getY() - this.G0;
                    invalidate();
                }
                if (this.I0 && Math.abs(this.F0 - motionEvent.getX()) > (r8 << 2)) {
                    this.I0 = false;
                }
            }
            if (this.E0 && motionEvent.getActionMasked() == 1 && System.currentTimeMillis() - this.D0 < 200) {
                this.E0 = false;
                if (this.M) {
                    RectF rectF2 = bm.P;
                    p7a p7aVar = this.J;
                    rectF2.set(p7aVar.getX(), p7aVar.getY(), p7aVar.getX() + p7aVar.getWidth(), p7aVar.getY() + p7aVar.getHeight());
                    if (this.j0 != null && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                        boolean z3 = false;
                        z = false;
                        for (int i = 0; i < this.j0.f.size(); i++) {
                            if (this.N == db7.C1(((af2) this.j0.f.get(i)).a.peer)) {
                                xf5Var.Q0((af2) this.j0.f.get(i));
                                z3 = true;
                                z = true;
                            }
                        }
                        if (!z3) {
                            xf5Var.Q0(new af2((TLRPC.GroupCallParticipant) this.j0.d.f(this.N), false));
                            z = true;
                        }
                        if (!z) {
                            setUiVisible(!this.W);
                        }
                        this.J0 = 0.0f;
                        invalidate();
                    }
                }
                z = false;
                if (!z) {
                }
                this.J0 = 0.0f;
                invalidate();
            }
            if (!this.E.W || this.H0) {
                f();
                if (this.E0 || this.H0 || this.I0) {
                    return true;
                }
            } else {
                if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                    if (motionEvent.getActionMasked() == 0) {
                        uwc uwcVar = this.E.a.d;
                        RectF rectF3 = bm.P;
                        rectF3.set(uwcVar.getX(), uwcVar.getY(), uwcVar.getX() + uwcVar.getMeasuredWidth(), uwcVar.getY() + uwcVar.getMeasuredHeight());
                        rectF3.inset(((uwcVar.getMeasuredHeight() * this.E.a.U) - uwcVar.getMeasuredHeight()) / 2.0f, ((uwcVar.getMeasuredWidth() * this.E.a.U) - uwcVar.getMeasuredWidth()) / 2.0f);
                        boolean z4 = xf5.q5;
                        float f2 = rectF3.top;
                        if (z4) {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.right = Math.min(rectF3.right, this.E.getMeasuredWidth() - bm.M(90.0f));
                        } else {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.bottom = Math.min(rectF3.bottom, this.E.getMeasuredHeight() - bm.M(90.0f));
                        }
                        boolean contains = rectF3.contains(motionEvent.getX(), motionEvent.getY());
                        this.B0 = contains;
                        if (!contains) {
                            f();
                            return this.I0;
                        }
                    }
                    if (!this.u0 && motionEvent.getPointerCount() == 2) {
                        this.r0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                        float x2 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                        this.v0 = x2;
                        this.p0 = x2;
                        float y2 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                        this.w0 = y2;
                        this.q0 = y2;
                        this.z0 = 1.0f;
                        this.x0 = motionEvent.getPointerId(0);
                        this.y0 = motionEvent.getPointerId(1);
                        this.u0 = true;
                    }
                } else if (motionEvent.getActionMasked() == 2 && this.u0) {
                    int i2 = -1;
                    int i3 = -1;
                    for (int i4 = 0; i4 < motionEvent.getPointerCount(); i4++) {
                        if (this.x0 == motionEvent.getPointerId(i4)) {
                            i2 = i4;
                        }
                        if (this.y0 == motionEvent.getPointerId(i4)) {
                            i3 = i4;
                        }
                    }
                    if (i2 == -1 || i3 == -1) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                        f();
                        return this.I0;
                    }
                    float hypot = ((float) Math.hypot(motionEvent.getX(i3) - motionEvent.getX(i2), motionEvent.getY(i3) - motionEvent.getY(i2))) / this.r0;
                    this.z0 = hypot;
                    if (hypot > 1.005f && !this.A0) {
                        this.r0 = (float) Math.hypot(motionEvent.getX(i3) - motionEvent.getX(i2), motionEvent.getY(i3) - motionEvent.getY(i2));
                        float x3 = (motionEvent.getX(i3) + motionEvent.getX(i2)) / 2.0f;
                        this.v0 = x3;
                        this.p0 = x3;
                        float y3 = (motionEvent.getY(i3) + motionEvent.getY(i2)) / 2.0f;
                        this.w0 = y3;
                        this.q0 = y3;
                        this.z0 = 1.0f;
                        this.s0 = 0.0f;
                        this.t0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.A0 = true;
                        this.u0 = true;
                    }
                    float x4 = (motionEvent.getX(i3) + motionEvent.getX(i2)) / 2.0f;
                    float y4 = (motionEvent.getY(i3) + motionEvent.getY(i2)) / 2.0f;
                    float f3 = this.p0 - x4;
                    float f4 = this.q0 - y4;
                    float f5 = -f3;
                    float f6 = this.z0;
                    this.s0 = f5 / f6;
                    this.t0 = (-f4) / f6;
                    invalidate();
                } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((this.x0 == motionEvent.getPointerId(0) && this.y0 == motionEvent.getPointerId(1)) || (this.x0 == motionEvent.getPointerId(1) && this.y0 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    f();
                }
                if (this.B0 || this.E0 || this.I0) {
                }
            }
        }
        return false;
    }

    public void setGroupCall(ze2 ze2Var) {
        this.j0 = ze2Var;
    }

    public void setIsTablet(boolean z) {
        if (this.N0 != z) {
            this.N0 = z;
            m51 m51Var = this.l0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) m51Var.getLayoutParams();
            layoutParams.gravity = z ? 85 : 51;
            layoutParams.rightMargin = z ? bm.M(328.0f) : 0;
            layoutParams.bottomMargin = z ? -bm.M(8.0f) : 0;
            if (this.N0) {
                m51Var.setImageDrawable(getContext().getDrawable(R.drawable.msg_calls_minimize));
                return;
            }
            pe0 pe0Var = new pe0(false);
            pe0Var.a(-1);
            m51Var.setImageDrawable(pe0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.a0 != f) {
            this.a0 = f;
            invalidate();
            yg5 yg5Var = this.E;
            if (yg5Var != null) {
                yg5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        sd0 sd0Var;
        boolean z2;
        int i;
        long j;
        TLRPC.Chat M0;
        TLRPC.User user;
        if (!this.b || this.N0 || this.e == null || this.r != null || this.j0 == null) {
            if (this.M) {
                this.M = false;
                this.O = 0.0f;
                return;
            }
            return;
        }
        int i2 = this.k0.a;
        long j2 = 500;
        if (System.currentTimeMillis() - this.P0 < 500) {
            if (this.Q0 == null) {
                ra5 ra5Var = new ra5(this, (byte) 10);
                this.Q0 = ra5Var;
                bm.g3(ra5Var, (System.currentTimeMillis() - this.P0) + 50);
                return;
            }
            return;
        }
        this.P0 = System.currentTimeMillis();
        int i3 = 0;
        int i4 = 0;
        SpannableStringBuilder spannableStringBuilder = null;
        while (true) {
            int m = this.j0.P.m();
            sd0Var = this.K;
            if (i3 >= m) {
                break;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.j0.P.f(this.j0.P.j(i3));
            if (groupCallParticipant.self || groupCallParticipant.muted_by_you) {
                i = i3;
                j = j2;
            } else {
                j = j2;
                if (db7.C1(this.e.a.peer) == db7.C1(groupCallParticipant.peer)) {
                    i = i3;
                } else {
                    long C1 = db7.C1(groupCallParticipant.peer);
                    i = i3;
                    if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                        continue;
                    } else {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i4 == 0) {
                            this.N = db7.C1(groupCallParticipant.peer);
                        }
                        if (i4 < 3) {
                            if (C1 > 0) {
                                user = oj7.s1(i2).X1(Long.valueOf(C1));
                                M0 = null;
                            } else {
                                M0 = oj7.s1(i2).M0(Long.valueOf(C1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                sd0Var.b(i4, i2, groupCallParticipant);
                                if (i4 != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(wlc.k(user, true), new hic(bm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new hic(bm.o()), 0);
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
        boolean z4 = this.M;
        TextView textView = this.L;
        if (!z4 && z3) {
            z2 = false;
        } else {
            if (!z3 && z4) {
                this.M = z3;
                invalidate();
                return;
            }
            if (z4 && z3) {
                p7a p7aVar = this.J;
                this.Q = p7aVar.getLeft();
                this.S = p7aVar.getRight();
                this.R = textView.getLeft();
                this.P = 0.0f;
            }
            z2 = z;
        }
        if (!z3) {
            this.M = z3;
            invalidate();
            return;
        }
        String J0 = ki6.J0(i4, "MembersAreSpeakingToast");
        int indexOf = J0.indexOf("un1");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
        spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
        textView.setText(spannableStringBuilder2);
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i4 != 0 ? i4 == 1 ? bm.M(40.0f) : i4 == 2 ? bm.M(64.0f) : bm.M(88.0f) : 0;
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = bm.M(16.0f);
        this.M = z3;
        invalidate();
        while (i4 < 3) {
            sd0Var.b(i4, i2, null);
            i4++;
        }
        sd0Var.a(z2);
    }
}
