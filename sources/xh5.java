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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class xh5 extends FrameLayout {
    public boolean A0;
    public boolean B0;
    public ValueAnimator C0;
    public long D0;
    public wg5 E;
    public boolean E0;
    public wg5 F;
    public float F0;
    public final ef5 G;
    public float G0;
    public final nd5 H;
    public boolean H0;
    public final ArrayList I;
    public boolean I0;
    public final n7a J;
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
    public xb5 Q0;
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
    public final vf5 k0;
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
    public xh5(LaunchActivity launchActivity, ef5 ef5Var, nd5 nd5Var, ArrayList arrayList, ze2 ze2Var, vf5 vf5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new qo((int[]) null);
        this.P = 1.0f;
        final byte b = 1;
        this.W = true;
        final rd5 rd5Var = (rd5) this;
        this.i0 = new ex3(rd5Var, (byte) 15);
        this.z0 = 1.0f;
        byte b2 = 2;
        this.L0 = new UndoView[2];
        this.G = ef5Var;
        this.H = nd5Var;
        this.I = arrayList;
        this.j0 = ze2Var;
        this.k0 = vf5Var;
        m51 m51Var = new m51(launchActivity, b2);
        this.l0 = m51Var;
        pe0 pe0Var = new pe0(false);
        pe0Var.a(-1);
        m51Var.setImageDrawable(pe0Var);
        m51Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        m51Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        m51Var.setBackground(eyb.c0(hp2.o(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.n0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, hp2.o(-16777216, sv7.y1)});
        this.b0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, j3f.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.o0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, hp2.o(-16777216, sv7.y1)});
        this.c0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, j3f.e(sv7.p2, -1, 5));
        addView(m51Var, j3f.e(56, -1, 51));
        final Object[] objArr = 0 == true ? 1 : 0;
        m51Var.setOnClickListener(new View.OnClickListener() { // from class: th5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = objArr;
                rd5 rd5Var2 = rd5Var;
                switch (b3) {
                    case 0:
                        rd5Var2.R0.onBackPressed();
                        break;
                    default:
                        if (rd5Var2.b) {
                            boolean z = !rd5Var2.f;
                            rd5Var2.f = z;
                            rd5Var2.d0.a(z, true);
                            rd5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        e7 e7Var = new e7(b2, launchActivity, rd5Var);
        this.m0 = e7Var;
        int M = bm.M(20.0f);
        int o = hp2.o(-1, 100);
        xv9 g0 = eyb.g0(M, M, M, M, 0, o, o);
        n91 n91Var = new n91((Object) rd5Var, (Context) launchActivity, (Object) g0, (byte) 8);
        this.g0 = n91Var;
        n91Var.setOnClickListener(new View.OnClickListener() { // from class: th5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                rd5 rd5Var2 = rd5Var;
                switch (b3) {
                    case 0:
                        rd5Var2.R0.onBackPressed();
                        break;
                    default:
                        if (rd5Var2.b) {
                            boolean z = !rd5Var2.f;
                            rd5Var2.f = z;
                            rd5Var2.d0.a(z, true);
                            rd5Var2.requestLayout();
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
        addView(e7Var, j3f.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.e0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        textView.setText(ii6.M0(2131752574, null));
        TextView textView2 = new TextView(launchActivity);
        this.f0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(ii6.M0(2131752573, null));
        addView(textView, j3f.e(-2, -2, 51));
        addView(textView2, j3f.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(ii6.M0(2131754803, null));
        int M4 = bm.M(4.0f);
        imageView.setPadding(M4, M4, M4, M4);
        imageView.setBackground(eyb.c0(hp2.o(-1, 55), 1, -1));
        imageView.setOnClickListener(new eh3(rd5Var, vf5Var, (byte) 28));
        addView(imageView, j3f.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        n7a n7aVar = new n7a(rd5Var, launchActivity, eyb.Y(bm.M(18.0f), hp2.o(eyb.v0(null, eyb.ch, false), sv7.h3)), (byte) 19);
        this.J = n7aVar;
        sd0 sd0Var = new sd0(launchActivity, true);
        this.K = sd0Var;
        sd0Var.setStyle(10);
        n7aVar.setClipChildren(false);
        n7aVar.setClipToPadding(false);
        n7aVar.addView(sd0Var, j3f.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.L = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        n7aVar.addView(textView3, j3f.e(-2, -2, 16));
        addView(n7aVar, j3f.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.L0[i] = new st1(rd5Var, launchActivity);
            this.L0[i].setHideAnimationType(2);
            this.L0[i].setAdditionalTranslationY(bm.M(10.0f));
            addView(this.L0[i], j3f.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.g0.setVisibility(8);
        setIsTablet(vf5.r5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiVisible(boolean z) {
        if (this.W != z) {
            this.W = z;
            vf5 vf5Var = ((rd5) this).R0;
            if (vf5Var.P3 != null) {
                vf5Var.k5.a(!r1.W, true);
            }
            ex3 ex3Var = this.i0;
            if (!z || !this.b) {
                this.h0 = false;
                bm.r(ex3Var);
            } else if (!this.h0) {
                this.h0 = true;
                bm.g3(ex3Var, 3000L);
            }
            wg5 wg5Var = this.E;
            if (wg5Var != null) {
                wg5Var.requestLayout();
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
            ofFloat.addUpdateListener(new uh5(this, b));
            this.K0.addListener(new wh5(this, b2));
            ValueAnimator valueAnimator = this.K0;
            f73 f73Var = f73.f;
            valueAnimator.setInterpolator(f73Var);
            this.K0.setDuration(z ? 350L : 200L);
            this.K0.setInterpolator(f73Var);
            wg5 wg5Var = this.E;
            if (wg5Var != null) {
                sg5 sg5Var = wg5Var.a;
                ValueAnimator valueAnimator2 = this.K0;
                if (sg5Var.F) {
                    sg5Var.H.add(valueAnimator2);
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
        wg5 wg5Var = this.E;
        if (wg5Var != null) {
            if (wg5Var.o0 || wg5Var.p0 != 0.0f) {
                wg5Var.o0 = false;
                wg5Var.p0 = 0.0f;
                wg5Var.a.invalidate();
                wg5Var.invalidate();
            }
            this.E.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wg5 wg5Var;
        wg5 wg5Var2;
        wg5 wg5Var3;
        UndoView[] undoViewArr;
        if (vf5.r5) {
            this.T = true;
            super.dispatchDraw(canvas);
            this.T = false;
        }
        this.U = true;
        super.dispatchDraw(canvas);
        this.U = false;
        if (this.F != null || this.E != null) {
            ef5 ef5Var = this.G;
            float y = ef5Var.getY() - getTop();
            float measuredHeight = (ef5Var.getMeasuredHeight() + y) - ef5Var.getTranslationY();
            float f = this.c;
            canvas.save();
            boolean z = vf5.r5;
            if (!z && (wg5Var = this.E) != null && !wg5Var.P && wg5Var.c != null) {
                float f2 = 1.0f - f;
                canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            } else if (z) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            wg5 wg5Var4 = this.F;
            if (wg5Var4 != null && wg5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.F.getX(), this.F.getY());
                this.F.draw(canvas);
                canvas.restore();
            }
            wg5 wg5Var5 = this.E;
            if (wg5Var5 != null && wg5Var5.getParent() != null) {
                if (this.E.getAlpha() != 1.0f) {
                    RectF rectF = bm.P;
                    rectF.set(this.E.getX(), this.E.getY(), this.E.getX() + this.E.getMeasuredWidth(), this.E.getY() + this.E.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.E.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                boolean z2 = this.H0 || this.K0 != null;
                if (z2) {
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - ((vf5.q5 || vf5.r5) ? 0 : bm.M(90.0f)));
                }
                canvas.translate(this.E.getX(), this.E.getY());
                wg5 wg5Var6 = this.E;
                float f3 = this.J0;
                if (wg5Var6.o0 != z2 || wg5Var6.p0 != f3) {
                    wg5Var6.o0 = z2;
                    wg5Var6.p0 = f3;
                    wg5Var6.a.invalidate();
                    wg5Var6.invalidate();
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
                float f4 = vf5.q5 ? 0.0f : (1.0f - this.a0) * (-bm.M(90.0f));
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), ((getMeasuredHeight() - (vf5.q5 ? 0 : bm.M(90.0f))) + f4) - bm.M(18.0f));
                if (this.N0) {
                    canvas.translate(undoViewArr2[i].getX() - bm.M(8.0f), undoViewArr2[i].getY() - bm.M(8.0f));
                } else {
                    canvas.translate(undoViewArr2[i].getX() - bm.M(8.0f), ((undoViewArr2[i].getY() - (vf5.q5 ? 0 : bm.M(90.0f))) + f4) - bm.M(26.0f));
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
        if (valueAnimator == null || (wg5Var2 = this.F) == null || (wg5Var3 = this.E) == null) {
            wg5 wg5Var7 = this.E;
            float f6 = 255.0f * f5;
            if (wg5Var7 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - wg5Var7.a0) * f6));
                gradientDrawable2.setAlpha((int) ((1.0f - this.E.a0) * f6));
            } else {
                int i2 = (int) f6;
                gradientDrawable.setAlpha(i2);
                gradientDrawable2.setAlpha(i2);
            }
        } else {
            boolean z3 = wg5Var2.W;
            boolean z4 = wg5Var3.W;
            int alpha = (int) ((z3 != z4 ? (!z4 ? 1.0f - wg5Var3.getAlpha() : wg5Var3.getAlpha()) * f5 : !z4 ? 0.0f : f5) * 255.0f);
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
            if (vf5.q5) {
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
        float z5 = (jo4.z(1.0f, f7, measuredWidth2, measuredWidth4 * f7) - bm.M(21.0f)) - (vf5.r5 ? bm.M(328.0f) : vf5.q5 ? bm.M(180.0f) : 0);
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
        n7a n7aVar = this.J;
        if (f8 != 1.0f) {
            float f9 = f8 + 0.07272727f;
            this.P = f9;
            if (f9 > 1.0f) {
                this.P = 1.0f;
            } else {
                invalidate();
            }
            n7aVar.invalidate();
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
        if (vf5.q5) {
            n7aVar.setTranslationY(bm.M(16.0f));
        } else {
            n7aVar.setTranslationY((bm.M(8.0f) * this.a0) + ((1.0f - this.a0) * a.getCurrentActionBarHeight()) + bm.M(8.0f));
        }
        n7aVar.setAlpha(this.O * this.c);
        n7aVar.setScaleX((this.O * 0.5f) + 0.5f);
        n7aVar.setScaleY((this.O * 0.5f) + 0.5f);
        if (vf5.r5) {
            this.V = true;
            super.dispatchDraw(canvas);
            this.V = false;
        } else {
            super.dispatchDraw(canvas);
        }
        nd5 nd5Var = this.H;
        if (nd5Var.getVisibility() == 0) {
            for (int i3 = 0; i3 < nd5Var.getChildCount(); i3++) {
                ag5 ag5Var = (ag5) nd5Var.getChildAt(i3);
                if (ag5Var.getVisibility() == 0 && ag5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(nd5Var.getX() + ag5Var.getX(), nd5Var.getY() + ag5Var.getY());
                    canvas.scale(ag5Var.getScaleX(), ag5Var.getScaleY(), ag5Var.getMeasuredWidth() / 2.0f, ag5Var.getMeasuredHeight() / 2.0f);
                    ag5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.U;
        ef5 ef5Var = this.G;
        if (!z) {
            UndoView[] undoViewArr = this.L0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof wg5) {
                    wg5 wg5Var = (wg5) view;
                    if (wg5Var != this.E && wg5Var != this.F && !this.V && !wg5Var.y0) {
                        if (wg5Var.c == null) {
                            if (!vf5.r5) {
                                return super.drawChild(canvas, view, j);
                            }
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                        float y = ef5Var.getY() - getTop();
                        float measuredHeight = (ef5Var.getMeasuredHeight() + y) - ef5Var.getTranslationY();
                        float f = this.c;
                        if (wg5Var.d == null) {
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
        } else if ((view instanceof wg5) && ((wg5) view).y0) {
            float y2 = ef5Var.getY() - getTop();
            float measuredHeight2 = (ef5Var.getMeasuredHeight() + y2) - ef5Var.getTranslationY();
            canvas.save();
            canvas.clipRect(0.0f, y2, getMeasuredWidth(), measuredHeight2);
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        return true;
    }

    public final void e(wg5 wg5Var) {
        this.I.remove(wg5Var);
        long C1 = bb7.C1(wg5Var.x.a.peer);
        this.x.put(C1, r2.get(C1, 0) - 1);
    }

    public final void f() {
        xh5 xh5Var;
        if (this.A0) {
            this.A0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.C0 = ofFloat;
            xh5Var = this;
            ofFloat.addUpdateListener(new ax4(xh5Var, this.z0, this.s0, this.t0, (byte) 1));
            xh5Var.C0.addListener(new wh5(xh5Var, (byte) 2));
            xh5Var.C0.setDuration(350L);
            xh5Var.C0.setInterpolator(f73.f);
            xh5Var.C0.start();
            xh5Var.h = System.currentTimeMillis();
        } else {
            xh5Var = this;
        }
        xh5Var.B0 = false;
        xh5Var.u0 = false;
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
        wg5 wg5Var;
        wg5 wg5Var2;
        sg5 sg5Var;
        cg5 cg5Var;
        ag5 ag5Var;
        cg5 cg5Var2;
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
            C1 = bb7.C1(af2Var.a.peer);
        }
        wg5 wg5Var3 = this.E;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (wg5Var3 != null) {
            ArrayList arrayList = wg5Var3.m0;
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
        vf5 vf5Var = this.k0;
        if (af2Var == null) {
            if (this.b) {
                ValueAnimator valueAnimator2 = this.r;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.b = false;
                wg5 wg5Var4 = this.E;
                if (wg5Var4.c != null || wg5Var4.d != null || wg5Var4.e != null) {
                    af2 af2Var4 = wg5Var4.x;
                    if (ze2.E(af2Var4.a, af2Var4.b, this.j0)) {
                        this.E.h(false, true);
                    }
                }
                this.E.b(true);
                cg5 cg5Var3 = this.E.c;
                if (cg5Var3 != null) {
                    cg5Var3.setRenderer(null);
                }
                ag5 ag5Var2 = this.E.d;
                if (ag5Var2 != null) {
                    ag5Var2.setRenderer(null);
                }
                cg5 cg5Var4 = this.E.e;
                if (cg5Var4 != null) {
                    cg5Var4.setRenderer(null);
                }
                wg5 wg5Var5 = this.E;
                wg5Var5.animate().alpha(0.0f).setListener(new vh5(this, wg5Var5, b2)).setDuration(350L).start();
            }
            m51Var.setEnabled(false);
            this.f = false;
        } else {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.I;
                if (i2 >= arrayList2.size()) {
                    wg5Var = null;
                    break;
                } else {
                    if (((wg5) arrayList2.get(i2)).x.equals(af2Var)) {
                        wg5Var = (wg5) arrayList2.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            Property property = View.ALPHA;
            x63 x63Var = this.d0;
            if (wg5Var != null) {
                ValueAnimator valueAnimator3 = this.r;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                if (this.b) {
                    this.f = false;
                    x63Var.a(false, false);
                    this.E.b(false);
                    wg5Var.b(false);
                    if (!this.N0) {
                        wg5 wg5Var6 = this.E;
                        if (wg5Var6.c != null || wg5Var6.d != null || wg5Var6.e != null) {
                            wg5Var2 = new wg5(this, this.j0, vf5Var);
                            wg5 wg5Var7 = this.E;
                            cg5 cg5Var5 = wg5Var7.c;
                            ag5 ag5Var3 = wg5Var7.d;
                            cg5 cg5Var6 = wg5Var7.e;
                            wg5Var2.c = cg5Var5;
                            wg5Var2.d = ag5Var3;
                            wg5Var2.e = cg5Var6;
                            wg5Var2.g(this.b, false);
                            wg5Var2.j(false);
                            cg5 cg5Var7 = this.E.c;
                            if (cg5Var7 != null) {
                                cg5Var7.setRenderer(wg5Var2);
                            }
                            ag5 ag5Var4 = this.E.d;
                            if (ag5Var4 != null) {
                                ag5Var4.setRenderer(wg5Var2);
                            }
                            cg5 cg5Var8 = this.E.e;
                            if (cg5Var8 != null) {
                                cg5Var8.setRenderer(wg5Var2);
                            }
                            wg5 wg5Var8 = new wg5(this, this.j0, vf5Var);
                            wg5Var8.x = wg5Var.x;
                            cg5 cg5Var9 = wg5Var.c;
                            ag5 ag5Var5 = wg5Var.d;
                            cg5 cg5Var10 = wg5Var.e;
                            wg5Var8.c = cg5Var9;
                            wg5Var8.d = ag5Var5;
                            wg5Var8.e = cg5Var10;
                            wg5Var8.g(this.b, false);
                            wg5Var8.j(false);
                            sg5Var = wg5Var8.a;
                            sg5Var.d.setAlpha(1.0f);
                            sg5Var.e.setAlpha(1.0f);
                            cg5Var = wg5Var.c;
                            if (cg5Var != null) {
                                cg5Var.setRenderer(wg5Var8);
                            }
                            ag5Var = wg5Var.d;
                            if (ag5Var != null) {
                                ag5Var.setRenderer(wg5Var8);
                            }
                            cg5Var2 = wg5Var.e;
                            if (cg5Var2 != null) {
                                cg5Var2.setRenderer(wg5Var8);
                            }
                            wg5Var8.F = true;
                            wg5Var8.setAlpha(0.0f);
                            this.F = this.E;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wg5Var8, (Property<wg5, Float>) property, 0.0f, 1.0f);
                            this.O0 = ofFloat;
                            ofFloat.addListener(new k8(this, wg5Var8, wg5Var, (byte) 7));
                            if (wg5Var2 != null) {
                                wg5Var2.setAlpha(0.0f);
                                wg5Var2.setScaleX(0.5f);
                                wg5Var2.setScaleY(0.5f);
                                wg5Var2.F = true;
                            }
                            pj4 pj4Var = new pj4((Object) this, (Object) wg5Var, (Object) wg5Var2, (byte) 20);
                            if (sg5Var.d.c.P) {
                                bm.g3(pj4Var, 250L);
                                wg5Var8.m0.add(pj4Var);
                            } else {
                                pj4Var.run();
                            }
                            d();
                            this.E = wg5Var8;
                            wg5Var8.h(true, false);
                            j();
                        }
                    }
                    wg5Var2 = null;
                    wg5 wg5Var82 = new wg5(this, this.j0, vf5Var);
                    wg5Var82.x = wg5Var.x;
                    cg5 cg5Var92 = wg5Var.c;
                    ag5 ag5Var52 = wg5Var.d;
                    cg5 cg5Var102 = wg5Var.e;
                    wg5Var82.c = cg5Var92;
                    wg5Var82.d = ag5Var52;
                    wg5Var82.e = cg5Var102;
                    wg5Var82.g(this.b, false);
                    wg5Var82.j(false);
                    sg5Var = wg5Var82.a;
                    sg5Var.d.setAlpha(1.0f);
                    sg5Var.e.setAlpha(1.0f);
                    cg5Var = wg5Var.c;
                    if (cg5Var != null) {
                    }
                    ag5Var = wg5Var.d;
                    if (ag5Var != null) {
                    }
                    cg5Var2 = wg5Var.e;
                    if (cg5Var2 != null) {
                    }
                    wg5Var82.F = true;
                    wg5Var82.setAlpha(0.0f);
                    this.F = this.E;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(wg5Var82, (Property<wg5, Float>) property, 0.0f, 1.0f);
                    this.O0 = ofFloat2;
                    ofFloat2.addListener(new k8(this, wg5Var82, wg5Var, (byte) 7));
                    if (wg5Var2 != null) {
                    }
                    pj4 pj4Var2 = new pj4((Object) this, (Object) wg5Var, (Object) wg5Var2, (byte) 20);
                    if (sg5Var.d.c.P) {
                    }
                    d();
                    this.E = wg5Var82;
                    wg5Var82.h(true, false);
                    j();
                } else {
                    this.b = true;
                    d();
                    this.E = wg5Var;
                    wg5Var.h(true, true);
                    invalidate();
                    x63Var.a(this.f, false);
                }
            } else if (this.b) {
                wg5 wg5Var9 = this.E;
                if (wg5Var9.c == null) {
                    if (!((wg5Var9.d != null) | (wg5Var9.e != null))) {
                        wg5Var9.b(true);
                        wg5 wg5Var10 = new wg5(this, this.j0, vf5Var);
                        wg5Var10.x = af2Var;
                        wg5Var10.g(this.b, false);
                        wg5Var10.h(true, false);
                        wg5Var10.F = true;
                        wg5Var10.setAlpha(0.0f);
                        this.F = this.E;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.O0 = ofFloat3;
                        ofFloat3.addUpdateListener(new fl(this, wg5Var10, (byte) 19));
                        this.O0.addListener(new vh5(this, wg5Var10, objArr2 == true ? 1 : 0));
                        this.O0.start();
                        d();
                        this.E = wg5Var10;
                        wg5Var10.h(true, false);
                        this.E.j(false);
                        j();
                    }
                }
                wg5Var9.b(false);
                wg5 wg5Var11 = new wg5(this, this.j0, vf5Var);
                wg5 wg5Var12 = this.E;
                cg5 cg5Var11 = wg5Var12.c;
                ag5 ag5Var6 = wg5Var12.d;
                cg5 cg5Var12 = wg5Var12.e;
                wg5Var11.c = cg5Var11;
                wg5Var11.d = ag5Var6;
                wg5Var11.e = cg5Var12;
                wg5Var11.g(this.b, false);
                wg5Var11.j(false);
                cg5 cg5Var13 = this.E.c;
                if (cg5Var13 != null) {
                    cg5Var13.setRenderer(wg5Var11);
                }
                ag5 ag5Var7 = this.E.d;
                if (ag5Var7 != null) {
                    ag5Var7.setRenderer(wg5Var11);
                }
                cg5 cg5Var14 = this.E.e;
                if (cg5Var14 != null) {
                    cg5Var14.setRenderer(wg5Var11);
                }
                wg5Var11.setAlpha(0.0f);
                wg5Var11.setScaleX(0.5f);
                wg5Var11.setScaleY(0.5f);
                wg5Var11.F = true;
                si4 si4Var = new si4(this, wg5Var11, (byte) 28);
                if (wg5Var11.a.d.c.P) {
                    si4Var.run();
                } else {
                    bm.g3(si4Var, 250L);
                    wg5Var11.m0.add(si4Var);
                }
                wg5 wg5Var102 = new wg5(this, this.j0, vf5Var);
                wg5Var102.x = af2Var;
                wg5Var102.g(this.b, false);
                wg5Var102.h(true, false);
                wg5Var102.F = true;
                wg5Var102.setAlpha(0.0f);
                this.F = this.E;
                ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.O0 = ofFloat32;
                ofFloat32.addUpdateListener(new fl(this, wg5Var102, (byte) 19));
                this.O0.addListener(new vh5(this, wg5Var102, objArr2 == true ? 1 : 0));
                this.O0.start();
                d();
                this.E = wg5Var102;
                wg5Var102.h(true, false);
                this.E.j(false);
                j();
            } else {
                this.b = true;
                d();
                wg5 wg5Var13 = new wg5(this, this.j0, vf5Var);
                this.E = wg5Var13;
                wg5Var13.x = af2Var;
                wg5Var13.g(this.b, false);
                this.E.h(true, false);
                this.E.h(true, false);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.E, (Property<wg5, Float>) property, 0.0f, 1.0f);
                this.O0 = ofFloat4;
                ofFloat4.addListener(new wh5(this, objArr == true ? 1 : 0));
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
            ofFloat5.addUpdateListener(new uh5(this, b));
            wg5 wg5Var14 = this.E;
            wg5Var14.r = true;
            int i3 = vf5Var.a;
            this.M0 = this.H0;
            this.y.d();
            this.r.addListener(new vh5(this, wg5Var14, b));
            this.r.setInterpolator(f73.f);
            this.r.setDuration(350L);
            sg5 sg5Var2 = this.E.a;
            ValueAnimator valueAnimator4 = this.r;
            if (sg5Var2.F) {
                sg5Var2.H.add(valueAnimator4);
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
            if (bb7.C1(((wg5) arrayList.get(i)).x.a.peer) == bb7.C1(groupCallParticipant.peer)) {
                ((wg5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = vf5.r5;
        View view = this.n0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = bm.M(328.0f);
        } else if (vf5.q5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = bm.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        this.o0.setVisibility((!vf5.q5 || vf5.r5) ? 8 : 0);
        n91 n91Var = this.g0;
        n91Var.getLayoutParams().height = bm.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.e0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.f0;
        textView2.measure(makeMeasureSpec2, i2);
        n91Var.getLayoutParams().width = bm.M(46.0f) + (!this.f ? textView.getMeasuredWidth() : textView2.getMeasuredWidth());
        ((ViewGroup.MarginLayoutParams) this.J.getLayoutParams()).rightMargin = vf5.q5 ? bm.M(45.0f) : 0;
        for (int i3 = 0; i3 < 2; i3++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.L0[i3].getLayoutParams();
            if (this.N0) {
                marginLayoutParams.rightMargin = bm.M(344.0f);
            } else {
                marginLayoutParams.rightMargin = vf5.q5 ? bm.M(180.0f) : 0;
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
        vf5 vf5Var = this.k0;
        if ((z2 || this.H0) && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            this.I0 = false;
            if (this.H0) {
                if (motionEvent.getActionMasked() != 1 || Math.abs(this.J0) <= bm.M(120.0f)) {
                    b(false);
                } else {
                    vf5Var.Q0(null);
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
        wg5 wg5Var = this.E;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ny0 ny0Var = wg5Var.O;
        Rect rect = wg5Var.z0;
        ny0Var.getHitRect(rect);
        if (!rect.contains((int) x, (int) y)) {
            if (motionEvent.getActionMasked() == 0 && !this.H0) {
                RectF rectF = bm.P;
                rectF.set(0.0f, a.getCurrentActionBarHeight(), this.E.getMeasuredWidth() + ((vf5.q5 && this.W) ? -bm.M(90.0f) : 0), this.E.getMeasuredHeight() + ((vf5.q5 || !this.W) ? 0 : -bm.M(90.0f)));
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
                    n7a n7aVar = this.J;
                    rectF2.set(n7aVar.getX(), n7aVar.getY(), n7aVar.getX() + n7aVar.getWidth(), n7aVar.getY() + n7aVar.getHeight());
                    if (this.j0 != null && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                        boolean z3 = false;
                        z = false;
                        for (int i = 0; i < this.j0.f.size(); i++) {
                            if (this.N == bb7.C1(((af2) this.j0.f.get(i)).a.peer)) {
                                vf5Var.Q0((af2) this.j0.f.get(i));
                                z3 = true;
                                z = true;
                            }
                        }
                        if (!z3) {
                            vf5Var.Q0(new af2((TLRPC.GroupCallParticipant) this.j0.d.f(this.N), false));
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
                        swc swcVar = this.E.a.d;
                        RectF rectF3 = bm.P;
                        rectF3.set(swcVar.getX(), swcVar.getY(), swcVar.getX() + swcVar.getMeasuredWidth(), swcVar.getY() + swcVar.getMeasuredHeight());
                        rectF3.inset(((swcVar.getMeasuredHeight() * this.E.a.U) - swcVar.getMeasuredHeight()) / 2.0f, ((swcVar.getMeasuredWidth() * this.E.a.U) - swcVar.getMeasuredWidth()) / 2.0f);
                        boolean z4 = vf5.q5;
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
            wg5 wg5Var = this.E;
            if (wg5Var != null) {
                wg5Var.invalidate();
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
                xb5 xb5Var = new xb5(this, (byte) 9);
                this.Q0 = xb5Var;
                bm.g3(xb5Var, (System.currentTimeMillis() - this.P0) + 50);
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
                if (bb7.C1(this.e.a.peer) == bb7.C1(groupCallParticipant.peer)) {
                    i = i3;
                } else {
                    long C1 = bb7.C1(groupCallParticipant.peer);
                    i = i3;
                    if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                        continue;
                    } else {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i4 == 0) {
                            this.N = bb7.C1(groupCallParticipant.peer);
                        }
                        if (i4 < 3) {
                            if (C1 > 0) {
                                user = mj7.s1(i2).X1(Long.valueOf(C1));
                                M0 = null;
                            } else {
                                M0 = mj7.s1(i2).M0(Long.valueOf(C1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                sd0Var.b(i4, i2, groupCallParticipant);
                                if (i4 != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(tlc.k(user, true), new fic(bm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new fic(bm.o()), 0);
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
                n7a n7aVar = this.J;
                this.Q = n7aVar.getLeft();
                this.S = n7aVar.getRight();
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
        String J0 = ii6.J0(i4, "MembersAreSpeakingToast");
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
