// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class z1b extends FrameLayout {
    public float A0;
    public ValueAnimator B0;
    public final RectF C0;
    public e7b D0;
    public final ya6[] E;
    public final int[] E0;
    public final LinearLayout.LayoutParams[] F;
    public final int[] F0;
    public final b05[] G;
    public final int[] G0;
    public final TextPaint H;
    public final zvb I;
    public final fu[] J;
    public final fu K;
    public final FrameLayout L;
    public final bf0 M;
    public final c1b N;
    public boolean O;
    public final TextView P;
    public final ImageView Q;
    public final ImageView R;
    public final ImageView S;
    public boolean T;
    public Boolean U;
    public final View.OnClickListener V;
    public final View.OnClickListener W;
    public final hvb a;
    public final View.OnClickListener a0;
    public final FrameLayout b;
    public f1b b0;
    public final s1b c;
    public final TL_stars.starGiftAttributeBackdrop[] c0;
    public final bf0[] d;
    public ef0 d0;
    public final TL_stars.starGiftAttributeModel[] e;
    public ef0 e0;
    public final LinearLayout[] f;
    public ef0 f0;
    public boolean g0;
    public final FrameLayout.LayoutParams[] h;
    public CharSequence h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public float l0;
    public float m0;
    public final l15 n;
    public float n0;
    public ValueAnimator o0;
    public final yma p0;
    public final Paint[] q0;
    public final ya6[] r;
    public final RadialGradient[] r0;
    public final ya6 s;
    public final Matrix[] s0;
    public RadialGradient t0;
    public final Matrix u0;
    public final Paint v0;
    public final TextView w;
    public final TL_stars.starGiftAttributePattern[] w0;
    public int x;
    public final cm[] x0;
    public final FrameLayout y;
    public int y0;
    public float z0;

    public z1b(Context context, hvb hvbVar, Runnable runnable, View.OnClickListener onClickListener, nya nyaVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
        super(context);
        float f;
        float f2;
        float f3;
        int i;
        this.d = new bf0[5];
        this.e = new TL_stars.starGiftAttributeModel[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new ya6[5];
        this.E = new ya6[5];
        this.F = new LinearLayout.LayoutParams[5];
        this.G = new b05[5];
        this.b0 = new f1b(0, 0);
        this.c0 = new TL_stars.starGiftAttributeBackdrop[3];
        this.p0 = new yma((Object) this, (byte) 19);
        this.q0 = new Paint[3];
        this.r0 = new RadialGradient[3];
        this.s0 = new Matrix[3];
        this.u0 = new Matrix();
        int i2 = 1;
        this.v0 = new Paint(1);
        int i3 = 2;
        this.w0 = new TL_stars.starGiftAttributePattern[2];
        this.x0 = new cm[2];
        int i4 = 0;
        while (true) {
            Paint[] paintArr = this.q0;
            if (i4 >= paintArr.length) {
                break;
            }
            paintArr[i4] = new Paint(1);
            i4++;
        }
        int i5 = 0;
        while (true) {
            cm[] cmVarArr = this.x0;
            f = 28.0f;
            if (i5 >= cmVarArr.length) {
                break;
            }
            cmVarArr[i5] = new cm(pl.M(28.0f), this);
            i5++;
        }
        this.A0 = 1.0f;
        this.C0 = new RectF();
        this.E0 = new int[12];
        this.F0 = new int[12];
        this.G0 = new int[12];
        this.a = hvbVar;
        this.V = onClickListener4;
        this.W = onClickListener5;
        this.a0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i6 = 0;
        while (true) {
            bf0[] bf0VarArr = this.d;
            float f4 = 0.0f;
            f2 = f;
            if (i6 >= bf0VarArr.length) {
                break;
            }
            bf0VarArr[i6] = new ax4(context, (byte) 1);
            this.d[i6].setLayerNum(6660);
            if (i6 > 0) {
                this.d[i6].getImageReceiver().t1 = (short) 1;
            }
            this.b.addView(this.d[i6], j0f.e(-1, -1, rt7.D1));
            bf0 bf0Var = this.d[i6];
            if (i6 == 0) {
                f4 = 1.0f;
            }
            bf0Var.setAlpha(f4);
            i6++;
            f = f2;
        }
        ya6 ya6Var = new ya6(context, null);
        this.s = ya6Var;
        ya6Var.setTextSize(1, 12.0f);
        ya6Var.setGravity(17);
        jwb.X(ya6Var, lvb.G6, hvbVar);
        jwb.G(ya6Var, lvb.Xc, hvbVar);
        ya6Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new v1b(this, (byte) 0));
        x6f.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setLinkTextColor(-1);
        textView.setPadding(pl.M(7.0f), 0, pl.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(pl.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        x6f.a(textView2);
        zvb zvbVar = new zvb((byte) 18, context, this);
        this.I = zvbVar;
        zvbVar.setOrientation(0);
        this.J = new fu[3];
        int i7 = 0;
        while (true) {
            fu[] fuVarArr = this.J;
            if (i7 >= fuVarArr.length) {
                break;
            }
            fuVarArr[i7] = new fu(context);
            if (i7 == 0) {
                i = i2;
                this.J[i7].e(R.drawable.filled_gift_send, ag6.M0(2131750386, null), false);
                this.J[i7].setOnClickListener(onClickListener2);
            } else if (i7 == i2) {
                i = i2;
                this.J[i7].e(R.drawable.filled_crown_on, ag6.M0(2131750378, null), false);
                this.J[i7].setOnClickListener(onClickListener3);
            } else if (i7 != i3) {
                i = i2;
            } else {
                i = i2;
                this.J[i7].e(R.drawable.filled_share, ag6.M0(2131750391, null), false);
                this.J[i7].setOnClickListener(onClickListener4);
            }
            this.J[i7].setBackground(lvb.Z(0, 285212671, 16, 16));
            x6f.b(this.J[i7], 0.075f, 1.5f);
            zvb zvbVar2 = this.I;
            fu[] fuVarArr2 = this.J;
            zvbVar2.addView(fuVarArr2[i7], j0f.q(0, 56, 1.0f, rt7.D1, 0, 0, i7 != fuVarArr2.length + (-1) ? 11 : 0, 0));
            i7++;
            i2 = i;
            i3 = 2;
        }
        fu fuVar = new fu(context);
        this.K = fuVar;
        fuVar.e(R.drawable.filled_card_color, ag6.M0(2131742700, null), false);
        fuVar.setBackground(lvb.Z(0, 285212671, 16, 16));
        x6f.b(fuVar, 0.075f, 1.5f);
        fuVar.setVisibility(8);
        this.I.addView(fuVar, i2, j0f.q(0, 56, 1.0f, rt7.D1, 0, 0, 11, 0));
        this.y = new FrameLayout(context);
        int i8 = 0;
        while (true) {
            LinearLayout[] linearLayoutArr = this.f;
            if (i8 >= linearLayoutArr.length) {
                break;
            }
            linearLayoutArr[i8] = new LinearLayout(context);
            this.f[i8].setOrientation(1);
            if (i8 == 2) {
                FrameLayout frameLayout = new FrameLayout(context);
                this.L = frameLayout;
                this.f[i8].addView(frameLayout, j0f.r(-1, rt7.Z1, rt7.D1));
                bf0 bf0Var2 = new bf0(context);
                this.M = bf0Var2;
                bf0Var2.setRoundRadius(pl.M(41.0f));
                frameLayout.addView(bf0Var2, j0f.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i8] = new ya6(context, null);
                this.r[i8].setTextColor(-1);
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(pl.o());
                this.r[i8].setSingleLine();
                ya6 ya6Var2 = this.r[i8];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                ya6Var2.setEllipsize(truncateAt);
                this.r[i8].setGravity(17);
                frameLayout.addView(this.r[i8], j0f.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.E[i8] = new ya6(context, null);
                this.E[i8].setTextColor(lvb.v0(lvb.j5, hvbVar));
                this.E[i8].setTextSize(1, 14.0f);
                jwb.G(this.E[i8], lvb.Xc, hvbVar);
                this.E[i8].setLineSpacing(pl.M(2.0f), 1.0f);
                this.E[i8].setDisablePaddingsOffsetY(true);
                this.E[i8].setSingleLine();
                this.E[i8].setGravity(17);
                this.E[i8].setEllipsize(truncateAt);
                frameLayout.addView(this.E[i8], j0f.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i8 == 4) {
                c1b c1bVar = new c1b(context, hvbVar);
                this.N = c1bVar;
                this.f[i8].addView(c1bVar, j0f.o(-1, -2));
                View view = this.f[i8];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = j0f.d(-1, -2.0f, rt7.D1, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i8] = d;
                addView(view, d);
                i8++;
            } else {
                this.r[i8] = new ya6(context, null);
                ya6[] ya6VarArr = this.r;
                if (i8 == 3) {
                    ya6VarArr[i8].setTextColor(-1);
                } else {
                    ya6VarArr[i8].setTextColor(lvb.v0(lvb.j5, hvbVar));
                }
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(pl.o());
                this.r[i8].setGravity(17);
                this.f[i8].addView(this.r[i8], j0f.t(-1, -2, 17, 24, i8 == 3 ? 10 : 0, 24, 0));
                if (i8 == 0) {
                    this.f[i8].addView(this.s, j0f.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i8].addView(this.w, j0f.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.E[i8] = new ya6(context, null);
                    ya6[] ya6VarArr2 = this.E;
                    if (i8 == 3) {
                        ya6VarArr2[i8].setTextColor(lvb.p1(0.75f, -1));
                    } else {
                        ya6VarArr2[i8].setTextColor(lvb.v0(lvb.j5, hvbVar));
                    }
                    this.E[i8].setTextSize(1, 14.0f);
                    this.E[i8].setGravity(17);
                    jwb.G(this.E[i8], lvb.Xc, hvbVar);
                    this.E[i8].setLineSpacing(pl.M(2.0f), 1.0f);
                    this.E[i8].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.E[i8], j0f.e(-2, -2, 17));
                    this.y.addView(this.P, j0f.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout = this.f[i8];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
                    LinearLayout.LayoutParams t = j0f.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr2[i8] = t;
                    linearLayout.addView(frameLayout2, t);
                } else {
                    this.E[i8] = new ya6(context, null);
                    ya6[] ya6VarArr3 = this.E;
                    if (i8 == 3) {
                        ya6VarArr3[i8].setTextColor(lvb.p1(0.75f, -1));
                    } else {
                        ya6VarArr3[i8].setTextColor(lvb.v0(lvb.j5, hvbVar));
                    }
                    this.E[i8].setTextSize(1, 14.0f);
                    this.E[i8].setGravity(17);
                    jwb.G(this.E[i8], lvb.Xc, hvbVar);
                    this.E[i8].setLineSpacing(pl.M(2.0f), 1.0f);
                    this.E[i8].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout2 = this.f[i8];
                    ya6 ya6Var3 = this.E[i8];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.F;
                    LinearLayout.LayoutParams t2 = j0f.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr3[i8] = t2;
                    linearLayout2.addView(ya6Var3, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.F[i8];
                if (i8 == 3) {
                    f3 = 6.0f;
                } else {
                    f3 = (i8 == 1 ? 7.33f : this.c0[0] == null ? 9.0f : 5.66f) - 4.0f;
                }
                layoutParams.topMargin = pl.M(f3);
                this.G[i8] = new b05(context);
                this.G[i8].setVisibility(8);
                this.G[i8].setPadding(pl.M(30.0f), pl.M(2.0f), pl.M(30.0f), pl.M(2.0f));
                if (i8 == 0) {
                    this.H = this.G[i8].getTextPaint();
                }
                this.f[i8].addView(this.G[i8], j0f.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i8 == 0) {
                this.f[i8].addView(this.I, j0f.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i8];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            ViewGroup.LayoutParams d2 = j0f.d(-1, -2.0f, rt7.D1, 16.0f, i8 == 2 ? 32.0f : 170.0f, 16.0f, 0.0f);
            layoutParamsArr4[i8] = d2;
            addView(view2, d2);
            i8++;
        }
        addView(this.b, j0f.d(rt7.p2, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        s1b s1bVar = new s1b(context);
        this.c = s1bVar;
        addView(s1bVar, j0f.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setBackground(lvb.K(pl.M(f2), 620756991));
        imageView.setImageResource(R.drawable.msg_close);
        x6f.a(imageView);
        addView(imageView, j0f.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new bn3(runnable, (byte) 8));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.R = imageView2;
        imageView2.setImageResource(R.drawable.filled_forge);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(lvb.f0(553648127, 1, -1));
        x6f.a(imageView2);
        if (nyaVar != null) {
            addView(imageView2, j0f.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(nyaVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.S = imageView3;
        imageView3.setContentDescription(ag6.M0(2131754874, null));
        imageView3.setImageResource(R.drawable.media_more);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(lvb.f0(553648127, 1, -1));
        x6f.a(imageView3);
        addView(imageView3, j0f.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        l15 l15Var = new l15(context);
        this.n = l15Var;
        l15Var.b(ag6.M0(2131749691, null), true);
        n15 n15Var = l15Var.a;
        if (n15Var.w == null) {
            e7b e7bVar = new e7b(2, 12);
            n15Var.w = e7bVar;
            e7bVar.h = 5.0f;
        }
        n15Var.g();
        l15Var.setScaleX(1.2f);
        l15Var.setScaleY(1.2f);
        addView(l15Var, j0f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        l15Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.B0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new w1b(this, (byte) 1));
        this.B0.addListener(new x1b(this, (byte) 4));
        this.B0.setDuration(320L);
        this.B0.setInterpolator(j63.g);
        this.B0.start();
    }

    public final int b(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.y0;
        float f5 = this.z0;
        RadialGradient[] radialGradientArr = this.r0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        Matrix[] matrixArr = this.s0;
        Paint[] paintArr = this.q0;
        int i2 = 0;
        if (i != 0) {
            if (f5 < 1.0f && stargiftattributebackdropArr[1] != null) {
                paintArr[1].setAlpha((int) (this.b0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
                i2 = mo2.k(mo2.o(mo2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
            }
            if (this.z0 <= 0.0f || stargiftattributebackdropArr[2] == null) {
                return i2;
            }
            paintArr[2].setAlpha((int) (this.b0.a(1) * 255.0f * this.z0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
            return mo2.k(mo2.o(mo2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        if (f5 > 0.0f && stargiftattributebackdropArr[2] != null) {
            paintArr[2].setAlpha((int) (this.b0.a(1) * 255.0f));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
            i2 = mo2.k(mo2.o(mo2.f(0.25f, stargiftattributebackdrop3.edge_color | (-16777216), stargiftattributebackdrop3.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
        }
        if (this.z0 >= 1.0f || stargiftattributebackdropArr[1] == null) {
            return i2;
        }
        paintArr[1].setAlpha((int) ((1.0f - this.z0) * this.b0.a(1) * 255.0f));
        matrixArr[1].reset();
        matrixArr[1].postTranslate(f, f2);
        radialGradientArr[1].setLocalMatrix(matrixArr[1]);
        canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[1];
        return mo2.k(mo2.o(mo2.f(0.25f, stargiftattributebackdrop4.edge_color | (-16777216), stargiftattributebackdrop4.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f, f2);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
        int i = stargiftattributebackdrop == null ? 0 : stargiftattributebackdrop.pattern_color | (-16777216);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
        int f5 = mo2.f(this.z0, i, stargiftattributebackdrop2 != null ? stargiftattributebackdrop2.pattern_color | (-16777216) : 0);
        cm[] cmVarArr = this.x0;
        cmVarArr[1].k(Integer.valueOf(f5));
        cya.a(canvas, 0, cmVarArr[1], f3, f4, this.b0.a(1), this.A0);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0318  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(f1b f1bVar) {
        View[] viewArr;
        ya6[] ya6VarArr;
        float a;
        int i;
        boolean z;
        this.b0 = f1bVar;
        int i2 = 0;
        while (true) {
            viewArr = this.f;
            if (i2 >= viewArr.length) {
                break;
            }
            float a2 = f1bVar.a(i2);
            viewArr[i2].setAlpha(a2);
            viewArr[i2].setVisibility(a2 > 0.0f ? 0 : 4);
            i2++;
        }
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        float max = Math.max(stargiftattributebackdropArr[0] != null ? f1bVar.a(2) : 0.0f, stargiftattributebackdropArr[1] != null ? f1bVar.a(1) : 0.0f);
        ImageView imageView = this.Q;
        imageView.setAlpha(max);
        imageView.setVisibility(((stargiftattributebackdropArr[0] == null || f1bVar.b != 2) && (stargiftattributebackdropArr[1] == null || f1bVar.b != 1)) ? 8 : 0);
        boolean z2 = stargiftattributebackdropArr[0] != null || this.T;
        float a3 = f1bVar.a(0);
        byte b = f1bVar.b;
        float V1 = pl.V1(false, z2, a3);
        ImageView imageView2 = this.S;
        imageView2.setAlpha(V1);
        imageView2.setVisibility((z2 && b == 0) ? 0 : 8);
        boolean z3 = stargiftattributebackdropArr[0] != null;
        Boolean bool = this.U;
        int i3 = -1;
        hvb hvbVar = this.a;
        if (bool == null || bool.booleanValue() != z3) {
            this.U = Boolean.valueOf(z3);
            if (z3) {
                imageView2.clearColorFilter();
                imageView2.setBackground(lvb.f0(553648127, 1, -1));
            } else {
                jwb.s(imageView2, lvb.J5, hvbVar, PorterDuff.Mode.SRC_IN);
                int i4 = lvb.i6;
                fg0 f0 = lvb.f0(lvb.v0(i4, hvbVar), 1, -1);
                fwb M = jwb.M(i4);
                imageView2.setBackground(f0);
                jwb.j(imageView2, f0, null, M, hvbVar);
            }
        }
        if (!this.k0) {
            float V12 = pl.V1(false, this.O, f1bVar.a(0));
            TextView textView = this.P;
            textView.setAlpha(V12);
            textView.setScaleX(pl.T1(0.4f, this.O ? 1.0f : 0.4f, f1bVar.a(0)));
            textView.setScaleY(pl.T1(0.4f, this.O ? 1.0f : 0.4f, f1bVar.a(0)));
            textView.setVisibility(!this.O ? 8 : b == 0 ? 0 : 4);
        }
        int v0 = lvb.v0(lvb.j5, hvbVar);
        int i5 = 0;
        while (true) {
            ya6VarArr = this.E;
            if (i5 >= 2) {
                break;
            }
            this.r[i5].setTextColor(stargiftattributebackdropArr[Math.min(1, i5)] == null ? v0 : i3);
            ya6 ya6Var = ya6VarArr[i5];
            if (i5 == 0 || i5 == 2) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i5];
                i = stargiftattributebackdrop == null ? v0 : stargiftattributebackdrop.text_color | (-16777216);
            } else {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                int i6 = stargiftattributebackdrop2 == null ? v0 : stargiftattributebackdrop2.text_color | (-16777216);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                i = mo2.f(this.z0, i6, stargiftattributebackdrop3 == null ? v0 : stargiftattributebackdrop3.text_color | (-16777216));
            }
            ya6Var.setTextColor(i);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[i5];
            FrameLayout.LayoutParams[] layoutParamsArr = this.h;
            if (stargiftattributebackdrop4 != null) {
                z = (pl.M(184.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == pl.M(18.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, pl.M(18.0f));
                    layoutParamsArr[i5].topMargin = pl.M(184.0f);
                }
            } else {
                z = (pl.M(170.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == pl.M(3.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, pl.M(3.0f));
                    layoutParamsArr[i5].topMargin = pl.M(170.0f);
                }
            }
            LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
            layoutParamsArr2[i5].topMargin = pl.M((i5 == 1 ? 7.33f : stargiftattributebackdropArr[0] == null ? 9.0f : 5.66f) - 4.0f);
            if (z) {
                viewArr[i5].setLayoutParams(layoutParamsArr[i5]);
                if (i5 == 0) {
                    this.y.setLayoutParams(layoutParamsArr2[i5]);
                } else {
                    ya6VarArr[i5].setLayoutParams(layoutParamsArr2[i5]);
                }
            }
            i5++;
            i3 = -1;
        }
        int M2 = pl.M(24.0f);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop5 = stargiftattributebackdropArr[0];
        this.w.setBackground(lvb.b0(M2, stargiftattributebackdrop5 == null ? 553648127 : mo2.f(0.25f, stargiftattributebackdrop5.edge_color | (-16777216), stargiftattributebackdrop5.pattern_color | (-16777216))));
        ya6 ya6Var2 = ya6VarArr[2];
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop6 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop6 != null) {
            v0 = stargiftattributebackdrop6.text_color | (-16777216);
        }
        ya6Var2.setTextColor(v0);
        bf0[] bf0VarArr = this.d;
        bf0 bf0Var = bf0VarArr[0];
        f1b f1bVar2 = this.b0;
        bf0Var.setAlpha(Math.max((f1bVar2.b(0) && f1bVar2.b(2)) ? 1.0f : Math.max(f1bVar2.a(0), f1bVar2.a(2)), this.b0.a(3)));
        bf0VarArr[1].setAlpha((1.0f - this.z0) * f1bVar.a(1));
        bf0VarArr[2].setAlpha(f1bVar.a(1) * this.z0);
        float T1 = pl.T1(1.0f, this.n0, f1bVar.a(2));
        FrameLayout frameLayout = this.b;
        frameLayout.setScaleX(T1);
        frameLayout.setScaleY(pl.T1(1.0f, this.n0, f1bVar.a(2)));
        frameLayout.setTranslationX(f1bVar.a(2) * this.l0);
        frameLayout.setTranslationY((f1bVar.a(2) * this.m0) + (f1bVar.a(1) * pl.M(16.0f)));
        View view = viewArr[2];
        byte b2 = f1bVar.a;
        if (b2 != 2) {
            b = b2;
        } else if (b == 2) {
            a = 0.0f;
            view.setTranslationY(a);
            int i7 = (this.g0 || !this.b0.b(0)) ? 8 : 0;
            l15 l15Var = this.n;
            l15Var.setVisibility(i7);
            l15Var.setAlpha(this.b0.a(0));
            int i8 = f1bVar.a(4) <= 0.0f ? 8 : 0;
            c1b c1bVar = this.N;
            c1bVar.setVisibility(i8);
            c1bVar.setAlpha(f1bVar.a(4));
            invalidate();
        }
        a = (1.0f - f1bVar.a(2)) * (-(viewArr[b].getMeasuredHeight() - viewArr[2].getMeasuredHeight()));
        view.setTranslationY(a);
        if (this.g0) {
        }
        l15 l15Var2 = this.n;
        l15Var2.setVisibility(i7);
        l15Var2.setAlpha(this.b0.a(0));
        if (f1bVar.a(4) <= 0.0f) {
        }
        c1b c1bVar2 = this.N;
        c1bVar2.setVisibility(i8);
        c1bVar2.setAlpha(f1bVar.a(4));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        float f;
        float f2;
        float f3;
        int[] iArr;
        int[] iArr2;
        z1b z1bVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        s1b s1bVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = pl.M(80.0f) + pl.W1(this.b0.a(1), pl.M(8.0f), pl.M(24.0f));
        f1b f1bVar = this.b0;
        float max = ((f1bVar.b(0) && f1bVar.b(2)) || (f1bVar.b(2) && f1bVar.b(3)) || (f1bVar.b(3) && f1bVar.b(0))) ? 1.0f : Math.max(f1bVar.a(0), Math.max(f1bVar.a(2), f1bVar.a(3)));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr2 = this.c0;
        if (max <= 0.0f || stargiftattributebackdropArr2[0] == null) {
            stargiftattributebackdropArr = stargiftattributebackdropArr2;
        } else {
            if (this.t0 == null || this.b0.a(2) < 1.0f) {
                Paint[] paintArr = this.q0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.s0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, M);
                this.r0[0].setLocalMatrix(matrixArr[0]);
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paintArr[0]);
            } else {
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
            }
            if (this.t0 != null && this.b0.a(2) > 0.0f) {
                int a = (int) (this.b0.a(2) * 255.0f);
                Paint paint = this.v0;
                paint.setAlpha(a);
                Matrix matrix = this.u0;
                matrix.reset();
                matrix.postTranslate(getWidth() / 2.0f, 0.4f * realHeight);
                this.t0.setLocalMatrix(matrix);
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paint);
            }
        }
        if (this.b0.a(1) > 0.0f) {
            f = width;
            f2 = M;
            int b = b(f, f2, getWidth(), realHeight, canvas);
            realHeight = realHeight;
            k(b);
        } else {
            f = width;
            f2 = M;
        }
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[0];
        int[] iArr4 = this.G0;
        int[] iArr5 = this.F0;
        int[] iArr6 = this.E0;
        if (stargiftattributebackdrop != null) {
            int i2 = 0;
            while (i2 < iArr6.length) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                iArr5[i2] = stargiftattributebackdrop2.text_color | (-16777216);
                iArr6[i2] = mo2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216));
                iArr4[i2] = stargiftattributebackdropArr[0].pattern_color | (-16777216);
                i2++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        s1b s1bVar2 = this.c;
        if (s1bVar2.s == null && s1bVar2.w == null && s1bVar2.x == null) {
            z1bVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            s1bVar = s1bVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            m1b m1bVar = s1bVar2.s;
            float f10 = s1bVar2.y;
            int[] iArr7 = this.F0;
            int[] iArr8 = this.E0;
            int[] iArr9 = this.G0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            z1bVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            s1bVar2.a(canvas2, m1bVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            s1bVar2.a(canvas2, s1bVar2.w, s1bVar2.E, width2, realHeight, iArr7, iArr8, iArr9);
            s1bVar2.a(canvas2, s1bVar2.x, s1bVar2.F, width2, realHeight, iArr7, iArr8, iArr9);
            s1bVar = s1bVar2;
            z1bVar.invalidate();
        }
        if (max > 0.0f && stargiftattributebackdropArr[0] != null) {
            int i3 = iArr3[iArr3.length / 2];
            f1b f1bVar2 = z1bVar.b0;
            float max2 = (f1bVar2.b(0) && f1bVar2.b(3)) ? 1.0f : Math.max(f1bVar2.a(0), f1bVar2.a(3));
            cm[] cmVarArr = z1bVar.x0;
            if (max2 > f7) {
                canvas2.save();
                canvas2.translate(f4, f3);
                cmVarArr[0].k(Integer.valueOf(i3));
                float f11 = realHeight;
                cya.a(canvas, 0, cmVarArr[0], z1bVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (z1bVar.b0.a(2) > f7) {
                canvas.save();
                cmVarArr[0].k(Integer.valueOf(i3));
                float f12 = realHeight;
                RectF rectF = pl.P;
                LinearLayout[] linearLayoutArr = z1bVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = z1bVar.L;
                float x2 = frameLayout.getX() + x;
                bf0 bf0Var = z1bVar.M;
                rectF.set(bf0Var.getX() + x2, bf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), bf0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + bf0Var.getWidth(), bf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + bf0Var.getHeight());
                cya.c(canvas, cmVarArr[0], z1bVar.getWidth(), f12 * 0.7f, 1.0f, rectF, z1bVar.b0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i4 = 0;
            while (true) {
                fu[] fuVarArr = z1bVar.J;
                if (i4 > fuVarArr.length) {
                    break;
                }
                fu fuVar = i4 < fuVarArr.length ? fuVarArr[i4] : z1bVar.K;
                int[] iArr10 = iArr2;
                if (lvb.F1(fuVar.getBackground(), iArr10[Utilities.j(Math.round((((fuVar.getWidth() / f8) + fuVar.getX()) / z1bVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    fuVar.invalidate();
                }
                i4++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i5 = iArr11[iArr11.length / 2];
            int i6 = iArr12[iArr12.length / 2];
            TextView textView = z1bVar.w;
            if (textView != null && z1bVar.x != i5) {
                z1bVar.x = i5;
                textView.setTextColor(i5);
                lvb.F1(textView.getBackground(), i6, false);
            }
            if (s1bVar.s != null || s1bVar.w != null || s1bVar.x != null) {
                z1bVar.E[0].setTextColor(i5);
            }
            if (z1bVar.b0.a(2) > f7) {
                if (z1bVar.D0 == null) {
                    z1bVar.D0 = new e7b(i, 12);
                }
                FrameLayout frameLayout2 = z1bVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = z1bVar.C0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                z1bVar.D0.g(rectF2);
                z1bVar.D0.d();
                z1bVar.D0.a(canvas2, lvb.p1(z1bVar.b0.a(2), -1));
                z1bVar.invalidate();
            }
        }
        if (z1bVar.b0.a(1) > f7) {
            z1bVar.c(f4, f3, z1bVar.getWidth(), z1bVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (stargiftattributebackdrop == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pl.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.r0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, pl.M(168.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
            this.t0 = radialGradient2;
            this.v0.setShader(radialGradient2);
        }
        Matrix[] matrixArr = this.s0;
        if (matrixArr[i] == null) {
            matrixArr[i] = new Matrix();
        }
        this.q0[i].setShader(radialGradientArr[i]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3) {
        int i;
        wj resellAmount;
        boolean z4;
        char c;
        boolean z5;
        int i2;
        int i3;
        this.O = false;
        boolean z6 = z || z2;
        boolean z7 = starGift instanceof TL_stars.TL_starGiftUnique;
        zvb zvbVar = this.I;
        ya6[] ya6VarArr = this.E;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        if (z7) {
            stargiftattributebackdropArr[0] = (TL_stars.starGiftAttributeBackdrop) o4b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            g(0, (TL_stars.starGiftAttributePattern) o4b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class), false);
            ya6VarArr[0].setTextSize(1, 13.0f);
            zvbVar.setVisibility(z6 ? 0 : 8);
            fu[] fuVarArr = this.J;
            fuVarArr[2].setVisibility(0);
            if (z6) {
                fu fuVar = fuVarArr[1];
                if (z3) {
                    i2 = R.drawable.filled_crown_off;
                    i3 = 2131750375;
                } else {
                    i2 = R.drawable.filled_crown_on;
                    i3 = 2131750378;
                }
                fuVar.e(i2, ag6.M0(i3, null), false);
            }
            CharSequence charSequence = this.h0;
            float f = 1.0f;
            TextView textView = this.P;
            if (charSequence != null) {
                this.O = true;
                textView.setText(charSequence);
                int M = pl.M(12.0f);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[0];
                textView.setBackground(lvb.b0(M, mo2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
                textView.setOnClickListener(null);
                textView.setStateListAnimator(null);
            } else if (starGift.resell_amount != null && !d2b.y1(nic.t0, starGift)) {
                this.O = true;
                boolean o = pz7.o(starGift);
                xj xjVar = xj.b;
                if (o && starGift.fixed_sale) {
                    resellAmount = starGift.getResellAmount(xjVar);
                } else {
                    resellAmount = starGift.getResellAmount(starGift.resale_ton_only ? xjVar : xj.a);
                }
                char c2 = 2;
                xj xjVar2 = resellAmount.a;
                boolean z8 = false;
                textView.setText(t6b.t1(ag6.V(null, null, 2131749618, t6b.X0(xjVar2 == xjVar, "⭐️ " + ((Object) t6b.H0(resellAmount.q(), 1.0f, ',')), resellAmount.a == xjVar ? 1.3f : 1.13f, null)), xjVar2 == xjVar));
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                textView.setBackground(lvb.b0(pl.M(12.0f), mo2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216))));
                if (d2b.A1(nic.t0, uh3.n(starGift.owner_id))) {
                    textView.setOnClickListener(new v1b(this, (byte) 1));
                    x6f.a(textView);
                    c = c2;
                    z4 = z8;
                } else {
                    textView.setOnClickListener(null);
                    textView.setStateListAnimator(null);
                    c = c2;
                    z4 = z8;
                }
                this.j0 = z;
                m();
                fu fuVar2 = fuVarArr[1];
                if (!z && !z2) {
                    f = 0.5f;
                }
                fuVar2.setAlpha(f);
                if (z) {
                    boolean z9 = z4;
                    fuVarArr[c].e(R.drawable.filled_share, ag6.M0(2131750391, null), z9);
                    fuVarArr[c].setOnClickListener(this.V);
                    z5 = z9;
                } else {
                    ArrayList<TL_stars.StarsAmount> arrayList = starGift.resell_amount;
                    View.OnClickListener onClickListener = this.W;
                    if (arrayList != null) {
                        boolean z10 = z4;
                        fuVarArr[c].e(R.drawable.filled_gift_sell_off, ag6.M0(2131750385, null), z10);
                        fuVarArr[c].setOnClickListener(onClickListener);
                        z5 = z10;
                    } else {
                        boolean z11 = z4;
                        fuVarArr[c].e(R.drawable.filled_gift_sell_on, ag6.M0(2131750399, null), z11);
                        fuVarArr[c].setOnClickListener(onClickListener);
                        z5 = z11;
                    }
                }
                this.g0 = starGift.crafted;
                this.n.a.e(stargiftattributebackdropArr[z5 ? 1 : 0], z5, true);
                i = z5;
            }
            z4 = false;
            c = 2;
            this.j0 = z;
            m();
            fu fuVar22 = fuVarArr[1];
            if (!z) {
                f = 0.5f;
            }
            fuVar22.setAlpha(f);
            if (z) {
            }
            this.g0 = starGift.crafted;
            this.n.a.e(stargiftattributebackdropArr[z5 ? 1 : 0], z5, true);
            i = z5;
        } else {
            i = 0;
            stargiftattributebackdropArr[0] = null;
            ya6VarArr[0].setTextSize(1, 14.0f);
            this.g0 = false;
            zvbVar.setVisibility(8);
        }
        e(i, stargiftattributebackdropArr[i]);
        t6b.f1(this.d[i].getImageReceiver(), starGift, rt7.p2);
        this.e[i] = (TL_stars.starGiftAttributeModel) o4b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        d(this.b0);
    }

    public final void g(int i, TL_stars.starGiftAttributePattern stargiftattributepattern, boolean z) {
        if (stargiftattributepattern != null) {
            TL_stars.starGiftAttributePattern[] stargiftattributepatternArr = this.w0;
            if (stargiftattributepatternArr[i] != stargiftattributepattern) {
                stargiftattributepatternArr[i] = stargiftattributepattern;
                this.x0[i].i(stargiftattributepattern.document, z);
            }
        }
    }

    public int getFinalHeight() {
        int M;
        int measuredHeight;
        boolean d = this.b0.d(0);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            return linearLayoutArr[0].getMeasuredHeight() + pl.M(160.0f) + pl.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f);
        }
        if (this.b0.d(1)) {
            return linearLayoutArr[1].getMeasuredHeight() + pl.M(160.0f) + pl.M(stargiftattributebackdropArr[1] != null ? 24.0f : 10.0f);
        }
        if (this.b0.d(2)) {
            M = pl.M(64.0f);
            measuredHeight = linearLayoutArr[2].getMeasuredHeight();
        } else {
            if (!this.b0.d(3)) {
                if (!this.b0.d(4)) {
                    return 0;
                }
                c1b c1bVar = this.N;
                return c1bVar.getMeasuredHeight() > 0 ? c1bVar.getMeasuredHeight() : pl.M(550.0f);
            }
            M = pl.M(160.0f);
            measuredHeight = linearLayoutArr[3].getMeasuredHeight();
        }
        return measuredHeight + M;
    }

    public float getRealHeight() {
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        int M = pl.M(160.0f) + pl.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f);
        LinearLayout[] linearLayoutArr = this.f;
        return (this.b0.a(4) * (this.N.getMeasuredHeight() > 0 ? r1.getMeasuredHeight() : pl.M(550.0f))) + (this.b0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + pl.M(160.0f) + pl.M(stargiftattributebackdropArr[0] != null ? 24.0f : 10.0f))) + (this.b0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + pl.M(64.0f))) + (this.b0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + pl.M(160.0f) + pl.M(stargiftattributebackdropArr[1] != null ? 24.0f : 10.0f))) + (this.b0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M)) + 0.0f;
    }

    public TL_stars.starGiftAttributeBackdrop getUpgradeBackdropAttribute() {
        float f = this.z0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        return f > 0.5f ? stargiftattributebackdropArr[2] : stargiftattributebackdropArr[1];
    }

    public bf0 getUpgradeImageView() {
        float f = this.z0;
        bf0[] bf0VarArr = this.d;
        return f > 0.5f ? bf0VarArr[2] : bf0VarArr[1];
    }

    public TL_stars.starGiftAttributeModel getUpgradeImageViewAttribute() {
        float f = this.z0;
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        return f > 0.5f ? stargiftattributemodelArr[2] : stargiftattributemodelArr[1];
    }

    public TL_stars.starGiftAttributePattern getUpgradePatternAttribute() {
        return this.w0[1];
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, TLObject tLObject, Spannable spannable) {
        b05 b05Var;
        this.r[i].setText(charSequence);
        FrameLayout frameLayout = this.y;
        ya6[] ya6VarArr = this.E;
        ya6 ya6Var = this.s;
        TextView textView = this.w;
        if (i == 0) {
            if (!TextUtils.isEmpty(spannableStringBuilder)) {
                textView.setText(spannableStringBuilder);
                textView.setVisibility(0);
                ya6Var.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    ya6VarArr[i].setVisibility(8);
                }
            } else if (!TextUtils.isEmpty(spannableStringBuilder2)) {
                ya6Var.setText(spannableStringBuilder2);
                ya6Var.setVisibility(0);
                textView.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    ya6VarArr[i].setVisibility(8);
                }
            }
            b05[] b05VarArr = this.G;
            b05Var = b05VarArr[i];
            if (b05Var == null) {
                b05Var.setVisibility(TextUtils.isEmpty(spannable) ? 8 : 0);
                b05VarArr[i].setUser(tLObject);
                b05VarArr[i].setMessage(spannable);
                return;
            }
            return;
        }
        ya6VarArr[i].setText(charSequence2);
        if (i == 0) {
            frameLayout.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        } else {
            ya6VarArr[i].setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        }
        ya6Var.setVisibility(8);
        textView.setVisibility(8);
        b05[] b05VarArr2 = this.G;
        b05Var = b05VarArr2[i];
        if (b05Var == null) {
        }
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        zvb zvbVar = this.I;
        zvbVar.setVisibility(0);
        fu[] fuVarArr = this.J;
        fuVarArr[0].setAlpha(1.0f);
        fuVarArr[0].e(R.drawable.filled_gift_send, ag6.M0(2131750386, null), false);
        fuVarArr[0].setOnClickListener(onClickListener);
        int i = onClickListener2 != null ? 0 : 8;
        fu fuVar = this.K;
        fuVar.setVisibility(i);
        fuVar.setOnClickListener(onClickListener2);
        fuVarArr[1].e(R.drawable.filled_crown_on, ag6.M0(2131750378, null), false);
        fuVarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) fuVarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        fuVarArr[2].setVisibility(8);
        zvbVar.requestLayout();
    }

    public final void l() {
        ya6[] ya6VarArr;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        ya6 ya6Var;
        int i;
        ya6[] ya6VarArr2 = this.r;
        if (ya6VarArr2 == null || (ya6VarArr = this.E) == null || (stargiftattributebackdropArr = this.c0) == null) {
            return;
        }
        int v0 = lvb.v0(lvb.j5, this.a);
        for (int i2 = 0; i2 < 2; i2++) {
            ya6 ya6Var2 = ya6VarArr2[i2];
            if (ya6Var2 != null && ya6VarArr[i2] != null) {
                ya6Var2.setTextColor(stargiftattributebackdropArr[Math.min(1, i2)] == null ? v0 : -1);
                ya6 ya6Var3 = ya6VarArr[i2];
                if (i2 == 0 || i2 == 2) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[i2];
                    i = stargiftattributebackdrop == null ? v0 : (-16777216) | stargiftattributebackdrop.text_color;
                } else {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                    int i3 = stargiftattributebackdrop2 == null ? v0 : stargiftattributebackdrop2.text_color | (-16777216);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[2];
                    i = mo2.f(this.z0, i3, stargiftattributebackdrop3 == null ? v0 : stargiftattributebackdrop3.text_color | (-16777216));
                }
                ya6Var3.setTextColor(i);
            }
        }
        if (ya6VarArr.length <= 2 || (ya6Var = ya6VarArr[2]) == null) {
            return;
        }
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[0];
        if (stargiftattributebackdrop4 != null) {
            v0 = stargiftattributebackdrop4.text_color | (-16777216);
        }
        ya6Var.setTextColor(v0);
    }

    public final void m() {
        boolean z = this.j0;
        fu[] fuVarArr = this.J;
        if (z || this.i0) {
            fuVarArr[0].setAlpha(1.0f);
            fuVarArr[0].e(R.drawable.filled_gift_send, ag6.M0(2131750386, null), false);
            return;
        }
        fuVarArr[0].setAlpha(0.5f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
        spannableStringBuilder.setSpan(new no2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ag6.M0(2131750386, null));
        fuVarArr[0].e(R.drawable.filled_gift_send, spannableStringBuilder, false);
    }

    public final void n() {
        this.n0 = pl.O(33.33f) / pl.O(160.0f);
        float f = -this.b.getLeft();
        ya6[] ya6VarArr = this.r;
        this.l0 = ((((Math.min(ya6VarArr[2].getPaint().measureText(ya6VarArr[2].getText().toString()), ya6VarArr[2].getWidth()) + ya6VarArr[2].getWidth()) / 2.0f) + (ya6VarArr[2].getX() + f)) + pl.M(24.0f)) - (pl.M(126.67f) / 2.0f);
        this.m0 = (pl.M(124.0f) + (-r0.getTop())) - (pl.M(126.67f) / 2.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cm[] cmVarArr = this.x0;
        cmVarArr[0].a();
        cmVarArr[1].a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cm[] cmVarArr = this.x0;
        cmVarArr[0].b();
        cmVarArr[1].b();
        pl.r(this.p0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.b0.b(2)) {
            n();
            d(this.b0);
        }
    }

    public void setInWallet(boolean z) {
        if (this.i0 == z) {
            return;
        }
        this.i0 = z;
        m();
    }

    public void setPreviewAttributes(iya iyaVar) {
        f1b f1bVar = this.b0;
        if (f1bVar != null && f1bVar.b == 1 && isAttachedToWindow()) {
            pl.r(this.p0);
            ValueAnimator valueAnimator = this.o0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o0 = null;
            }
            int i = 1 - this.y0;
            this.y0 = i;
            bf0[] bf0VarArr = this.d;
            u89 y = bf0VarArr[2 - i].getImageReceiver().y();
            u89 y2 = bf0VarArr[this.y0 + 1].getImageReceiver().y();
            if (y2 != null && y != null) {
                y2.P(false, y.p());
            }
            int i2 = this.y0 + 1;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = iyaVar.a;
            this.c0[i2] = stargiftattributebackdrop;
            e(i2, stargiftattributebackdrop);
            g(1, iyaVar.b, true);
            int i3 = this.y0 + 1;
            TL_stars.starGiftAttributeModel stargiftattributemodel = iyaVar.c;
            TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
            stargiftattributemodelArr[i3] = stargiftattributemodel;
            t6b.e1(bf0VarArr[i3].getImageReceiver(), stargiftattributemodelArr[this.y0 + 1].document, rt7.p2);
            a();
            float f = this.y0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.o0 = ofFloat;
            ofFloat.addUpdateListener(new w1b(this, (byte) 0));
            this.o0.addListener(new x1b(this, (byte) 3));
            this.o0.setDuration(320L);
            this.o0.setInterpolator(j63.h);
            this.o0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<TL_stars.StarGiftAttribute> arrayList) {
        this.d0 = new ef0(o4b.j(arrayList, TL_stars.starGiftAttributeModel.class));
        this.e0 = new ef0(o4b.j(arrayList, TL_stars.starGiftAttributePattern.class));
        this.f0 = new ef0(o4b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class));
        this.E[1].setTextSize(1, 14.0f);
        this.I.setVisibility(8);
        this.z0 = 0.0f;
        this.y0 = 0;
        g(1, (TL_stars.starGiftAttributePattern) this.e0.b(), true);
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.d0.b();
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        stargiftattributemodelArr[1] = stargiftattributemodel;
        bf0[] bf0VarArr = this.d;
        t6b.e1(bf0VarArr[1].getImageReceiver(), stargiftattributemodelArr[1].document, rt7.p2);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) this.f0.b();
        this.c0[1] = stargiftattributebackdrop;
        e(1, stargiftattributebackdrop);
        stargiftattributemodelArr[2] = (TL_stars.starGiftAttributeModel) this.d0.f;
        t6b.e1(bf0VarArr[2].getImageReceiver(), stargiftattributemodelArr[2].document, rt7.p2);
        yma ymaVar = this.p0;
        pl.r(ymaVar);
        pl.f3(ymaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(wj wjVar) {
        boolean l = wjVar.l();
        xj xjVar = wjVar.a;
        this.O = !l;
        ya6[] ya6VarArr = this.E;
        TextView textView = this.P;
        if (l) {
            ViewPropertyAnimator duration = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).setListener(new x1b(this, (byte) 2)).setListener(new x1b(this, (byte) 1)).start();
            ya6VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(j63Var).start();
        } else {
            xj xjVar2 = xj.b;
            textView.setText(t6b.t1(ag6.V(null, null, 2131749618, t6b.X0(xjVar == xjVar2, "⭐️ " + ((Object) t6b.H0(wjVar.q(), 1.0f, ',')), xjVar == xjVar2 ? 1.3f : 0.9f, null)), xjVar == xjVar2));
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.c0[0];
            textView.setBackground(lvb.b0(pl.M(12.0f), mo2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.k0 = true;
            ViewPropertyAnimator duration2 = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            j63 j63Var2 = j63.h;
            duration2.setInterpolator(j63Var2).setListener(new x1b(this, (byte) 0)).start();
            ya6VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(j63Var2).start();
        }
        boolean z = this.O;
        fu[] fuVarArr = this.J;
        if (z) {
            fuVarArr[2].e(R.drawable.filled_gift_sell_off, ag6.M0(2131750385, null), true);
        } else {
            fuVarArr[2].e(R.drawable.filled_gift_sell_on, ag6.M0(2131750399, null), true);
        }
        fuVarArr[2].setOnClickListener(this.W);
    }

    public void setShowOptions(boolean z) {
        this.T = z;
        d(this.b0);
    }

    public void setStatusPill(CharSequence charSequence) {
        this.h0 = charSequence;
    }

    public void setWalletCard(boolean z) {
        int i;
        int i2;
        fu fuVar = this.J[1];
        if (z) {
            i = R.drawable.filled_card_remove;
            i2 = 2131742693;
        } else {
            i = R.drawable.filled_card_add;
            i2 = 2131742701;
        }
        fuVar.e(i, ag6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        this.J[1].setAlpha(z ? 1.0f : 0.5f);
    }

    public void setWearPreview(TLObject tLObject) {
        String H;
        String str;
        if (tLObject instanceof TLRPC.User) {
            str = bjc.r((TLRPC.User) tLObject);
            H = ag6.M0(2131747500, null);
        } else {
            if (!(tLObject instanceof TLRPC.Chat)) {
                return;
            }
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String str2 = chat.title;
            boolean V = ne2.V(chat);
            int i = chat.participants_count;
            H = V ? i > 1 ? ag6.H(',', "Subscribers", i) : ag6.M0(2131751347, null) : i > 1 ? ag6.H(',', "Members", i) : ag6.M0(2131754872, null).toLowerCase();
            str = str2;
        }
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.k(tLObject);
        this.M.g(tLObject, pc0Var);
        this.r[2].setText(str);
        this.E[2].setText(H);
        n();
        d(this.b0);
    }

    public void k(int i) {
    }
}
