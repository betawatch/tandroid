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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class vxa extends FrameLayout {
    public final zwc[] A0;
    public final cn[] B0;
    public int C0;
    public float D0;
    public float E0;
    public ValueAnimator F0;
    public final RectF G0;
    public final aa6[] H;
    public y2b H0;
    public final LinearLayout.LayoutParams[] I;
    public final int[] I0;
    public final s05[] J;
    public final int[] J0;
    public final TextPaint K;
    public final int[] K0;
    public final nve L;
    public final i39[] M;
    public final i39 N;
    public final FrameLayout O;
    public final wf0 P;
    public final axa Q;
    public boolean R;
    public boolean S;
    public final TextView T;
    public final ImageView U;
    public final ImageView V;
    public final ImageView W;
    public final wue a;
    public boolean a0;
    public final FrameLayout b;
    public Boolean b0;
    public final oxa c;
    public final View.OnClickListener c0;
    public final wf0[] d;
    public final View.OnClickListener d0;
    public final vwc[] e;
    public final View.OnClickListener e0;
    public final LinearLayout[] f;
    public cxa f0;
    public final twc[] g0;
    public final FrameLayout.LayoutParams[] h;
    public zf0 h0;
    public zf0 i0;
    public zf0 j0;
    public boolean k0;
    public CharSequence l0;
    public boolean m0;
    public final y15 n;
    public boolean n0;
    public boolean o0;
    public float p0;
    public float q0;
    public final aa6[] r;
    public float r0;
    public final aa6 s;
    public ValueAnimator s0;
    public final jva t0;
    public final Paint[] u0;
    public final RadialGradient[] v0;
    public final TextView w;
    public final Matrix[] w0;
    public int x;
    public RadialGradient x0;
    public final FrameLayout y;
    public final Matrix y0;
    public final Paint z0;

    public vxa(Context context, wue wueVar, Runnable runnable, View.OnClickListener onClickListener, mua muaVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
        super(context);
        float f;
        float f2;
        float f3;
        int i;
        this.d = new wf0[5];
        this.e = new vwc[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new aa6[5];
        this.H = new aa6[5];
        this.I = new LinearLayout.LayoutParams[5];
        this.J = new s05[5];
        this.f0 = new cxa(0, 0);
        this.g0 = new twc[3];
        this.t0 = new jva((Object) this, (byte) 7);
        this.u0 = new Paint[3];
        this.v0 = new RadialGradient[3];
        this.w0 = new Matrix[3];
        this.y0 = new Matrix();
        int i2 = 1;
        this.z0 = new Paint(1);
        int i3 = 2;
        this.A0 = new zwc[2];
        this.B0 = new cn[2];
        int i4 = 0;
        while (true) {
            Paint[] paintArr = this.u0;
            if (i4 >= paintArr.length) {
                break;
            }
            paintArr[i4] = new Paint(1);
            i4++;
        }
        int i5 = 0;
        while (true) {
            cn[] cnVarArr = this.B0;
            f = 28.0f;
            if (i5 >= cnVarArr.length) {
                break;
            }
            cnVarArr[i5] = new cn(pm.M(28.0f), this);
            i5++;
        }
        this.E0 = 1.0f;
        this.G0 = new RectF();
        this.I0 = new int[12];
        this.J0 = new int[12];
        this.K0 = new int[12];
        this.a = wueVar;
        this.c0 = onClickListener4;
        this.d0 = onClickListener5;
        this.e0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i6 = 0;
        while (true) {
            wf0[] wf0VarArr = this.d;
            float f4 = 0.0f;
            f2 = f;
            if (i6 >= wf0VarArr.length) {
                break;
            }
            wf0VarArr[i6] = new lw4(context, (byte) 1);
            this.d[i6].setLayerNum(6660);
            if (i6 > 0) {
                this.d[i6].getImageReceiver().v1 = (short) 1;
            }
            this.b.addView(this.d[i6], g2i.e(-1, -1, ws7.D1));
            wf0 wf0Var = this.d[i6];
            if (i6 == 0) {
                f4 = 1.0f;
            }
            wf0Var.setAlpha(f4);
            i6++;
            f = f2;
        }
        aa6 aa6Var = new aa6(context, null);
        this.s = aa6Var;
        aa6Var.setTextSize(1, 12.0f);
        aa6Var.setGravity(17);
        bwe.X(aa6Var, ave.A6, wueVar);
        bwe.G(aa6Var, ave.Rc, wueVar);
        aa6Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new rxa(this, (byte) 0));
        u8i.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setLinkTextColor(-1);
        textView.setPadding(pm.M(7.0f), 0, pm.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.T = textView2;
        textView2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(pm.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        u8i.a(textView2);
        nve nveVar = new nve((byte) 19, context, this);
        this.L = nveVar;
        nveVar.setOrientation(0);
        this.M = new i39[3];
        int i7 = 0;
        while (true) {
            i39[] i39VarArr = this.M;
            if (i7 >= i39VarArr.length) {
                break;
            }
            i39VarArr[i7] = new i39(context);
            if (i7 == 0) {
                i = i2;
                this.M[i7].a(R.drawable.filled_gift_send, rf6.M0(2131750313, null), false);
                this.M[i7].setOnClickListener(onClickListener2);
            } else if (i7 == i2) {
                i = i2;
                this.M[i7].a(R.drawable.filled_crown_on, rf6.M0(2131750305, null), false);
                this.M[i7].setOnClickListener(onClickListener3);
            } else if (i7 != i3) {
                i = i2;
            } else {
                i = i2;
                this.M[i7].a(R.drawable.filled_share, rf6.M0(2131750318, null), false);
                this.M[i7].setOnClickListener(onClickListener4);
            }
            this.M[i7].setBackground(ave.X(0, 285212671, 16, 16));
            u8i.b(this.M[i7], 0.075f, 1.5f);
            nve nveVar2 = this.L;
            i39[] i39VarArr2 = this.M;
            nveVar2.addView(i39VarArr2[i7], g2i.q(0, 56, 1.0f, ws7.D1, 0, 0, i7 != i39VarArr2.length + (-1) ? 11 : 0, 0));
            i7++;
            i2 = i;
            i3 = 2;
        }
        i39 i39Var = new i39(context);
        this.N = i39Var;
        i39Var.a(R.drawable.filled_card_color, rf6.M0(2131742514, null), false);
        i39Var.setBackground(ave.X(0, 285212671, 16, 16));
        u8i.b(i39Var, 0.075f, 1.5f);
        i39Var.setVisibility(8);
        this.L.addView(i39Var, i2, g2i.q(0, 56, 1.0f, ws7.D1, 0, 0, 11, 0));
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
                this.O = frameLayout;
                this.f[i8].addView(frameLayout, g2i.r(-1, ws7.Z1, ws7.D1));
                wf0 wf0Var2 = new wf0(context);
                this.P = wf0Var2;
                wf0Var2.setRoundRadius(pm.M(41.0f));
                frameLayout.addView(wf0Var2, g2i.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i8] = new aa6(context, null);
                this.r[i8].setTextColor(-1);
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(pm.o());
                this.r[i8].setSingleLine();
                aa6 aa6Var2 = this.r[i8];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                aa6Var2.setEllipsize(truncateAt);
                this.r[i8].setGravity(17);
                frameLayout.addView(this.r[i8], g2i.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.H[i8] = new aa6(context, null);
                this.H[i8].setTextColor(ave.u0(ave.d5, wueVar));
                this.H[i8].setTextSize(1, 14.0f);
                bwe.G(this.H[i8], ave.Rc, wueVar);
                this.H[i8].setLineSpacing(pm.M(2.0f), 1.0f);
                this.H[i8].setDisablePaddingsOffsetY(true);
                this.H[i8].setSingleLine();
                this.H[i8].setGravity(17);
                this.H[i8].setEllipsize(truncateAt);
                frameLayout.addView(this.H[i8], g2i.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i8 == 4) {
                axa axaVar = new axa(context, wueVar);
                this.Q = axaVar;
                this.f[i8].addView(axaVar, g2i.o(-1, -2));
                View view = this.f[i8];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = g2i.d(-1, -2.0f, ws7.D1, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i8] = d;
                addView(view, d);
                i8++;
            } else {
                this.r[i8] = new aa6(context, null);
                aa6[] aa6VarArr = this.r;
                if (i8 == 3) {
                    aa6VarArr[i8].setTextColor(-1);
                } else {
                    aa6VarArr[i8].setTextColor(ave.u0(ave.d5, wueVar));
                }
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(pm.o());
                this.r[i8].setGravity(17);
                this.f[i8].addView(this.r[i8], g2i.t(-1, -2, 17, 24, i8 == 3 ? 10 : 0, 24, 0));
                if (i8 == 0) {
                    this.f[i8].addView(this.s, g2i.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i8].addView(this.w, g2i.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.H[i8] = new aa6(context, null);
                    aa6[] aa6VarArr2 = this.H;
                    if (i8 == 3) {
                        aa6VarArr2[i8].setTextColor(ave.q1(0.75f, -1));
                    } else {
                        aa6VarArr2[i8].setTextColor(ave.u0(ave.d5, wueVar));
                    }
                    this.H[i8].setTextSize(1, 14.0f);
                    this.H[i8].setGravity(17);
                    bwe.G(this.H[i8], ave.Rc, wueVar);
                    this.H[i8].setLineSpacing(pm.M(2.0f), 1.0f);
                    this.H[i8].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.H[i8], g2i.e(-2, -2, 17));
                    this.y.addView(this.T, g2i.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout = this.f[i8];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.I;
                    LinearLayout.LayoutParams t = g2i.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr2[i8] = t;
                    linearLayout.addView(frameLayout2, t);
                } else {
                    this.H[i8] = new aa6(context, null);
                    aa6[] aa6VarArr3 = this.H;
                    if (i8 == 3) {
                        aa6VarArr3[i8].setTextColor(ave.q1(0.75f, -1));
                    } else {
                        aa6VarArr3[i8].setTextColor(ave.u0(ave.d5, wueVar));
                    }
                    this.H[i8].setTextSize(1, 14.0f);
                    this.H[i8].setGravity(17);
                    bwe.G(this.H[i8], ave.Rc, wueVar);
                    this.H[i8].setLineSpacing(pm.M(2.0f), 1.0f);
                    this.H[i8].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout2 = this.f[i8];
                    aa6 aa6Var3 = this.H[i8];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.I;
                    LinearLayout.LayoutParams t2 = g2i.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr3[i8] = t2;
                    linearLayout2.addView(aa6Var3, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.I[i8];
                if (i8 == 3) {
                    f3 = 6.0f;
                } else {
                    f3 = (i8 == 1 ? 7.33f : this.g0[0] == null ? 9.0f : 5.66f) - 4.0f;
                }
                layoutParams.topMargin = pm.M(f3);
                this.J[i8] = new s05(context);
                this.J[i8].setVisibility(8);
                this.J[i8].setPadding(pm.M(30.0f), pm.M(2.0f), pm.M(30.0f), pm.M(2.0f));
                if (i8 == 0) {
                    this.K = this.J[i8].getTextPaint();
                }
                this.f[i8].addView(this.J[i8], g2i.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i8 == 0) {
                this.f[i8].addView(this.L, g2i.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i8];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            ViewGroup.LayoutParams d2 = g2i.d(-1, -2.0f, ws7.D1, 16.0f, i8 == 2 ? 32.0f : 170.0f, 16.0f, 0.0f);
            layoutParamsArr4[i8] = d2;
            addView(view2, d2);
            i8++;
        }
        addView(this.b, g2i.d(ws7.p2, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        oxa oxaVar = new oxa(context);
        this.c = oxaVar;
        addView(oxaVar, g2i.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setBackground(ave.I(pm.M(f2), 620756991));
        imageView.setImageResource(R.drawable.msg_close);
        u8i.a(imageView);
        addView(imageView, g2i.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new sm3(runnable, (byte) 11));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.V = imageView2;
        imageView2.setImageResource(R.drawable.filled_forge);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(ave.d0(553648127, 1, -1));
        u8i.a(imageView2);
        if (muaVar != null) {
            addView(imageView2, g2i.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(muaVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.W = imageView3;
        imageView3.setContentDescription(rf6.M0(2131754874, null));
        imageView3.setImageResource(R.drawable.media_more);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(ave.d0(553648127, 1, -1));
        u8i.a(imageView3);
        addView(imageView3, g2i.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        y15 y15Var = new y15(context);
        this.n = y15Var;
        y15Var.b(rf6.M0(2131749616, null), true);
        a25 a25Var = y15Var.a;
        if (a25Var.w == null) {
            y2b y2bVar = new y2b(2, 12);
            a25Var.w = y2bVar;
            y2bVar.h = 5.0f;
        }
        a25Var.g();
        y15Var.setScaleX(1.2f);
        y15Var.setScaleY(1.2f);
        addView(y15Var, g2i.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        y15Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new sxa(this, (byte) 1));
        this.F0.addListener(new txa(this, (byte) 4));
        this.F0.setDuration(320L);
        this.F0.setInterpolator(t43.g);
        this.F0.start();
    }

    public final int b(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.C0;
        float f5 = this.D0;
        RadialGradient[] radialGradientArr = this.v0;
        twc[] twcVarArr = this.g0;
        Matrix[] matrixArr = this.w0;
        Paint[] paintArr = this.u0;
        int i2 = 0;
        if (i != 0) {
            if (f5 < 1.0f && twcVarArr[1] != null) {
                paintArr[1].setAlpha((int) (this.f0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                twc twcVar = twcVarArr[1];
                i2 = en2.l(en2.p(en2.f(0.25f, twcVar.edge_color | (-16777216), twcVar.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
            }
            if (this.D0 <= 0.0f || twcVarArr[2] == null) {
                return i2;
            }
            paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f * this.D0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            twc twcVar2 = twcVarArr[2];
            return en2.l(en2.p(en2.f(0.25f, twcVar2.edge_color | (-16777216), twcVar2.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        if (f5 > 0.0f && twcVarArr[2] != null) {
            paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            twc twcVar3 = twcVarArr[2];
            i2 = en2.l(en2.p(en2.f(0.25f, twcVar3.edge_color | (-16777216), twcVar3.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
        }
        if (this.D0 >= 1.0f || twcVarArr[1] == null) {
            return i2;
        }
        paintArr[1].setAlpha((int) ((1.0f - this.D0) * this.f0.a(1) * 255.0f));
        matrixArr[1].reset();
        matrixArr[1].postTranslate(f, f2);
        radialGradientArr[1].setLocalMatrix(matrixArr[1]);
        canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
        twc twcVar4 = twcVarArr[1];
        return en2.l(en2.p(en2.f(0.25f, twcVar4.edge_color | (-16777216), twcVar4.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f, f2);
        twc[] twcVarArr = this.g0;
        twc twcVar = twcVarArr[1];
        int i = twcVar == null ? 0 : twcVar.pattern_color | (-16777216);
        twc twcVar2 = twcVarArr[2];
        int f5 = en2.f(this.D0, i, twcVar2 != null ? twcVar2.pattern_color | (-16777216) : 0);
        cn[] cnVarArr = this.B0;
        cnVarArr[1].k(Integer.valueOf(f5));
        aua.a(canvas, 0, cnVarArr[1], f3, f4, this.f0.a(1), this.E0);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0322  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(cxa cxaVar) {
        View[] viewArr;
        float f;
        aa6[] aa6VarArr;
        float a;
        int i;
        boolean z;
        this.f0 = cxaVar;
        int i2 = 0;
        while (true) {
            viewArr = this.f;
            if (i2 >= viewArr.length) {
                break;
            }
            float a2 = cxaVar.a(i2);
            viewArr[i2].setAlpha(a2);
            viewArr[i2].setVisibility(a2 > 0.0f ? 0 : 4);
            i2++;
        }
        twc[] twcVarArr = this.g0;
        float max = Math.max(twcVarArr[0] != null ? cxaVar.a(2) : 0.0f, twcVarArr[1] != null ? cxaVar.a(1) : 0.0f);
        ImageView imageView = this.U;
        imageView.setAlpha(max);
        imageView.setVisibility(((twcVarArr[0] == null || cxaVar.b != 2) && (twcVarArr[1] == null || cxaVar.b != 1)) ? 8 : 0);
        boolean z2 = twcVarArr[0] != null || this.a0;
        float a3 = cxaVar.a(0);
        byte b = cxaVar.b;
        float X1 = pm.X1(false, z2, a3);
        ImageView imageView2 = this.W;
        imageView2.setAlpha(X1);
        imageView2.setVisibility((z2 && b == 0) ? 0 : 8);
        boolean z3 = twcVarArr[0] != null;
        Boolean bool = this.b0;
        int i3 = -1;
        wue wueVar = this.a;
        if (bool == null || bool.booleanValue() != z3) {
            this.b0 = Boolean.valueOf(z3);
            if (z3) {
                imageView2.clearColorFilter();
                imageView2.setBackground(ave.d0(553648127, 1, -1));
            } else {
                bwe.s(imageView2, ave.D5, wueVar, PorterDuff.Mode.SRC_IN);
                int i4 = ave.c6;
                rq9 d0 = ave.d0(ave.u0(i4, wueVar), 1, -1);
                xve M = bwe.M(i4);
                imageView2.setBackground(d0);
                bwe.j(imageView2, d0, null, M, wueVar);
            }
        }
        if (this.o0) {
            f = 1.0f;
        } else {
            float X12 = pm.X1(false, this.R, cxaVar.a(0));
            TextView textView = this.T;
            textView.setAlpha(X12);
            f = 1.0f;
            textView.setScaleX(pm.V1(0.4f, this.R ? 1.0f : 0.4f, cxaVar.a(0)));
            textView.setScaleY(pm.V1(0.4f, this.R ? 1.0f : 0.4f, cxaVar.a(0)));
            textView.setVisibility(!this.R ? 8 : b == 0 ? 0 : 4);
        }
        int u0 = ave.u0(ave.d5, wueVar);
        int i5 = 0;
        while (true) {
            aa6VarArr = this.H;
            if (i5 >= 2) {
                break;
            }
            this.r[i5].setTextColor(twcVarArr[Math.min(1, i5)] == null ? u0 : i3);
            aa6 aa6Var = aa6VarArr[i5];
            if (i5 == 0 || i5 == 2) {
                twc twcVar = twcVarArr[i5];
                i = twcVar == null ? u0 : twcVar.text_color | (-16777216);
            } else {
                twc twcVar2 = twcVarArr[1];
                int i6 = twcVar2 == null ? u0 : twcVar2.text_color | (-16777216);
                twc twcVar3 = twcVarArr[2];
                i = en2.f(this.D0, i6, twcVar3 == null ? u0 : twcVar3.text_color | (-16777216));
            }
            aa6Var.setTextColor(i);
            twc twcVar4 = twcVarArr[i5];
            FrameLayout.LayoutParams[] layoutParamsArr = this.h;
            if (twcVar4 != null) {
                z = (pm.M(184.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == pm.M(18.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, pm.M(18.0f));
                    layoutParamsArr[i5].topMargin = pm.M(184.0f);
                }
            } else {
                z = (pm.M(170.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == pm.M(3.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, pm.M(3.0f));
                    layoutParamsArr[i5].topMargin = pm.M(170.0f);
                }
            }
            LinearLayout.LayoutParams[] layoutParamsArr2 = this.I;
            layoutParamsArr2[i5].topMargin = pm.M((i5 == 1 ? 7.33f : twcVarArr[0] == null ? 9.0f : 5.66f) - 4.0f);
            if (z) {
                viewArr[i5].setLayoutParams(layoutParamsArr[i5]);
                if (i5 == 0) {
                    this.y.setLayoutParams(layoutParamsArr2[i5]);
                } else {
                    aa6VarArr[i5].setLayoutParams(layoutParamsArr2[i5]);
                }
            }
            i5++;
            i3 = -1;
        }
        int M2 = pm.M(24.0f);
        twc twcVar5 = twcVarArr[0];
        this.w.setBackground(ave.Z(M2, twcVar5 == null ? 553648127 : en2.f(0.25f, twcVar5.edge_color | (-16777216), twcVar5.pattern_color | (-16777216))));
        aa6 aa6Var2 = aa6VarArr[2];
        twc twcVar6 = twcVarArr[0];
        if (twcVar6 != null) {
            u0 = twcVar6.text_color | (-16777216);
        }
        aa6Var2.setTextColor(u0);
        wf0[] wf0VarArr = this.d;
        wf0 wf0Var = wf0VarArr[0];
        cxa cxaVar2 = this.f0;
        wf0Var.setAlpha(Math.max((cxaVar2.b(0) && cxaVar2.b(2)) ? f : Math.max(cxaVar2.a(0), cxaVar2.a(2)), this.f0.a(3)));
        wf0VarArr[1].setAlpha((f - this.D0) * cxaVar.a(1));
        wf0VarArr[2].setAlpha(cxaVar.a(1) * this.D0);
        float f2 = this.S ? 0.9f : f;
        float V1 = pm.V1(f2, this.r0, cxaVar.a(2));
        FrameLayout frameLayout = this.b;
        frameLayout.setScaleX(V1);
        frameLayout.setScaleY(pm.V1(f2, this.r0, cxaVar.a(2)));
        frameLayout.setTranslationX(cxaVar.a(2) * this.p0);
        frameLayout.setTranslationY((cxaVar.a(2) * this.q0) + (cxaVar.a(1) * pm.M(16.0f)));
        View view = viewArr[2];
        byte b2 = cxaVar.a;
        if (b2 != 2) {
            b = b2;
        } else if (b == 2) {
            a = 0.0f;
            view.setTranslationY(a);
            int i7 = (this.k0 || !this.f0.b(0)) ? 8 : 0;
            y15 y15Var = this.n;
            y15Var.setVisibility(i7);
            y15Var.setAlpha(this.f0.a(0));
            int i8 = cxaVar.a(4) <= 0.0f ? 8 : 0;
            axa axaVar = this.Q;
            axaVar.setVisibility(i8);
            axaVar.setAlpha(cxaVar.a(4));
            invalidate();
        }
        a = (f - cxaVar.a(2)) * (-(viewArr[b].getMeasuredHeight() - viewArr[2].getMeasuredHeight()));
        view.setTranslationY(a);
        if (this.k0) {
        }
        y15 y15Var2 = this.n;
        y15Var2.setVisibility(i7);
        y15Var2.setAlpha(this.f0.a(0));
        if (cxaVar.a(4) <= 0.0f) {
        }
        axa axaVar2 = this.Q;
        axaVar2.setVisibility(i8);
        axaVar2.setAlpha(cxaVar.a(4));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        twc[] twcVarArr;
        float f;
        float f2;
        float f3;
        int[] iArr;
        int[] iArr2;
        vxa vxaVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        oxa oxaVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = pm.M(80.0f) + pm.Y1(this.f0.a(1), pm.M(8.0f), pm.M(24.0f));
        cxa cxaVar = this.f0;
        float max = ((cxaVar.b(0) && cxaVar.b(2)) || (cxaVar.b(2) && cxaVar.b(3)) || (cxaVar.b(3) && cxaVar.b(0))) ? 1.0f : Math.max(cxaVar.a(0), Math.max(cxaVar.a(2), cxaVar.a(3)));
        twc[] twcVarArr2 = this.g0;
        if (max <= 0.0f || twcVarArr2[0] == null) {
            twcVarArr = twcVarArr2;
        } else {
            if (this.x0 == null || this.f0.a(2) < 1.0f) {
                Paint[] paintArr = this.u0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.w0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, M);
                this.v0[0].setLocalMatrix(matrixArr[0]);
                twcVarArr = twcVarArr2;
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paintArr[0]);
            } else {
                twcVarArr = twcVarArr2;
            }
            if (this.x0 != null && this.f0.a(2) > 0.0f) {
                int a = (int) (this.f0.a(2) * 255.0f);
                Paint paint = this.z0;
                paint.setAlpha(a);
                Matrix matrix = this.y0;
                matrix.reset();
                matrix.postTranslate(getWidth() / 2.0f, 0.4f * realHeight);
                this.x0.setLocalMatrix(matrix);
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paint);
            }
        }
        if (this.f0.a(1) > 0.0f) {
            f = width;
            f2 = M;
            int b = b(f, f2, getWidth(), realHeight, canvas);
            realHeight = realHeight;
            k(b);
        } else {
            f = width;
            f2 = M;
        }
        twc twcVar = twcVarArr[0];
        int[] iArr4 = this.K0;
        int[] iArr5 = this.J0;
        int[] iArr6 = this.I0;
        if (twcVar != null) {
            int i2 = 0;
            while (i2 < iArr6.length) {
                twc twcVar2 = twcVarArr[0];
                iArr5[i2] = twcVar2.text_color | (-16777216);
                iArr6[i2] = en2.f(0.25f, twcVar2.edge_color | (-16777216), twcVar2.pattern_color | (-16777216));
                iArr4[i2] = twcVarArr[0].pattern_color | (-16777216);
                i2++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        oxa oxaVar2 = this.c;
        if (oxaVar2.s == null && oxaVar2.w == null && oxaVar2.x == null) {
            vxaVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            oxaVar = oxaVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            ixa ixaVar = oxaVar2.s;
            float f10 = oxaVar2.y;
            int[] iArr7 = this.J0;
            int[] iArr8 = this.I0;
            int[] iArr9 = this.K0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            vxaVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            oxaVar2.a(canvas2, ixaVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            oxaVar2.a(canvas2, oxaVar2.w, oxaVar2.H, width2, realHeight, iArr7, iArr8, iArr9);
            oxaVar2.a(canvas2, oxaVar2.x, oxaVar2.I, width2, realHeight, iArr7, iArr8, iArr9);
            oxaVar = oxaVar2;
            vxaVar.invalidate();
        }
        if (max > 0.0f && twcVarArr[0] != null) {
            int i3 = iArr3[iArr3.length / 2];
            cxa cxaVar2 = vxaVar.f0;
            float max2 = (cxaVar2.b(0) && cxaVar2.b(3)) ? 1.0f : Math.max(cxaVar2.a(0), cxaVar2.a(3));
            cn[] cnVarArr = vxaVar.B0;
            if (max2 > f7) {
                canvas2.save();
                canvas2.translate(f4, f3);
                cnVarArr[0].k(Integer.valueOf(i3));
                float f11 = realHeight;
                aua.a(canvas, 0, cnVarArr[0], vxaVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (vxaVar.f0.a(2) > f7) {
                canvas.save();
                cnVarArr[0].k(Integer.valueOf(i3));
                float f12 = realHeight;
                RectF rectF = pm.P;
                LinearLayout[] linearLayoutArr = vxaVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = vxaVar.O;
                float x2 = frameLayout.getX() + x;
                wf0 wf0Var = vxaVar.P;
                rectF.set(wf0Var.getX() + x2, wf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), wf0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + wf0Var.getWidth(), wf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + wf0Var.getHeight());
                aua.c(canvas, cnVarArr[0], vxaVar.getWidth(), f12 * 0.7f, 1.0f, rectF, vxaVar.f0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i4 = 0;
            while (true) {
                i39[] i39VarArr = vxaVar.M;
                if (i4 > i39VarArr.length) {
                    break;
                }
                i39 i39Var = i4 < i39VarArr.length ? i39VarArr[i4] : vxaVar.N;
                int[] iArr10 = iArr2;
                if (ave.G1(i39Var.getBackground(), iArr10[Utilities.j(Math.round((((i39Var.getWidth() / f8) + i39Var.getX()) / vxaVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    i39Var.invalidate();
                }
                i4++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i5 = iArr11[iArr11.length / 2];
            int i6 = iArr12[iArr12.length / 2];
            TextView textView = vxaVar.w;
            if (textView != null && vxaVar.x != i5) {
                vxaVar.x = i5;
                textView.setTextColor(i5);
                ave.G1(textView.getBackground(), i6, false);
            }
            if (oxaVar.s != null || oxaVar.w != null || oxaVar.x != null) {
                vxaVar.H[0].setTextColor(i5);
            }
            if (vxaVar.f0.a(2) > f7) {
                if (vxaVar.H0 == null) {
                    vxaVar.H0 = new y2b(i, 12);
                }
                FrameLayout frameLayout2 = vxaVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = vxaVar.G0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                vxaVar.H0.g(rectF2);
                vxaVar.H0.d();
                vxaVar.H0.a(canvas2, ave.q1(vxaVar.f0.a(2), -1));
                vxaVar.invalidate();
            }
        }
        if (vxaVar.f0.a(1) > f7) {
            vxaVar.c(f4, f3, vxaVar.getWidth(), vxaVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, twc twcVar) {
        if (twcVar == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pm.M(200.0f), new int[]{twcVar.center_color | (-16777216), twcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.v0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, pm.M(168.0f), new int[]{twcVar.center_color | (-16777216), twcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
            this.x0 = radialGradient2;
            this.z0.setShader(radialGradient2);
        }
        Matrix[] matrixArr = this.w0;
        if (matrixArr[i] == null) {
            matrixArr[i] = new Matrix();
        }
        this.u0[i].setShader(radialGradientArr[i]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(fwc fwcVar, boolean z, boolean z2, boolean z3) {
        int i;
        int i2;
        wk c;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        this.R = false;
        boolean z6 = z || z2;
        boolean z7 = fwcVar instanceof nxc;
        nve nveVar = this.L;
        aa6[] aa6VarArr = this.H;
        twc[] twcVarArr = this.g0;
        if (z7) {
            twcVarArr[0] = (twc) l0b.i(fwcVar.attributes, twc.class);
            g(0, (zwc) l0b.i(fwcVar.attributes, zwc.class), false);
            aa6VarArr[0].setTextSize(1, 13.0f);
            nveVar.setVisibility(z6 ? 0 : 8);
            i39[] i39VarArr = this.M;
            i39VarArr[2].setVisibility(0);
            if (z6) {
                i39 i39Var = i39VarArr[1];
                if (z3) {
                    i3 = R.drawable.filled_crown_off;
                    i4 = 2131750302;
                } else {
                    i3 = R.drawable.filled_crown_on;
                    i4 = 2131750305;
                }
                i39Var.a(i3, rf6.M0(i4, null), false);
            }
            CharSequence charSequence = this.l0;
            float f = 1.0f;
            TextView textView = this.T;
            if (charSequence != null) {
                this.R = true;
                textView.setText(charSequence);
                int M = pm.M(12.0f);
                twc twcVar = twcVarArr[0];
                textView.setBackground(ave.Z(M, en2.f(0.25f, twcVar.edge_color | (-16777216), twcVar.pattern_color | (-16777216))));
                textView.setOnClickListener(null);
                textView.setStateListAnimator(null);
            } else if (fwcVar.resell_amount != null && !zxa.E1(zhf.w0, fwcVar)) {
                this.R = true;
                boolean p = mz7.p(fwcVar);
                xk xkVar = xk.b;
                if (p && fwcVar.fixed_sale) {
                    c = roe.c(fwcVar, xkVar);
                } else {
                    c = roe.c(fwcVar, fwcVar.resale_ton_only ? xkVar : xk.a);
                }
                xk xkVar2 = c.a;
                i = 2;
                boolean z8 = false;
                textView.setText(n2b.B1(rf6.V(null, null, 2131749529, n2b.f1(xkVar2 == xkVar, "⭐️ " + ((Object) n2b.P0(c.q(), 1.0f, ',')), c.a == xkVar ? 1.3f : 1.13f, null)), xkVar2 == xkVar));
                twc twcVar2 = twcVarArr[0];
                textView.setBackground(ave.Z(pm.M(12.0f), en2.f(0.25f, twcVar2.edge_color | (-16777216), twcVar2.pattern_color | (-16777216))));
                if (zxa.G1(zhf.w0, nth.n(fwcVar.owner_id))) {
                    textView.setOnClickListener(new rxa(this, (byte) 1));
                    u8i.a(textView);
                    z4 = z8;
                } else {
                    textView.setOnClickListener(null);
                    textView.setStateListAnimator(null);
                    z4 = z8;
                }
                this.n0 = z;
                m();
                i39 i39Var2 = i39VarArr[1];
                if (!z && !z2) {
                    f = 0.5f;
                }
                i39Var2.setAlpha(f);
                if (z) {
                    boolean z9 = z4;
                    i39VarArr[i].a(R.drawable.filled_share, rf6.M0(2131750318, null), z9);
                    i39VarArr[i].setOnClickListener(this.c0);
                    z5 = z9;
                } else {
                    ArrayList<xxc> arrayList = fwcVar.resell_amount;
                    View.OnClickListener onClickListener = this.d0;
                    if (arrayList != null) {
                        boolean z10 = z4;
                        i39VarArr[i].a(R.drawable.filled_gift_sell_off, rf6.M0(2131750312, null), z10);
                        i39VarArr[i].setOnClickListener(onClickListener);
                        z5 = z10;
                    } else {
                        boolean z11 = z4;
                        i39VarArr[i].a(R.drawable.filled_gift_sell_on, rf6.M0(2131750326, null), z11);
                        i39VarArr[i].setOnClickListener(onClickListener);
                        z5 = z11;
                    }
                }
                this.k0 = fwcVar.crafted;
                this.n.a.e(twcVarArr[z5 ? 1 : 0], z5, true);
                i2 = z5;
            }
            z4 = false;
            i = 2;
            this.n0 = z;
            m();
            i39 i39Var22 = i39VarArr[1];
            if (!z) {
                f = 0.5f;
            }
            i39Var22.setAlpha(f);
            if (z) {
            }
            this.k0 = fwcVar.crafted;
            this.n.a.e(twcVarArr[z5 ? 1 : 0], z5, true);
            i2 = z5;
        } else {
            i = 2;
            i2 = 0;
            twcVarArr[0] = null;
            aa6VarArr[0].setTextSize(1, 14.0f);
            this.k0 = false;
            nveVar.setVisibility(8);
        }
        e(i2, twcVarArr[i2]);
        wf0[] wf0VarArr = this.d;
        n2b.m1(wf0VarArr[i2].getImageReceiver(), fwcVar, ws7.p2);
        if (this.S) {
            wf0VarArr[i2].getImageReceiver().L(i);
        }
        this.e[i2] = (vwc) l0b.i(fwcVar.attributes, vwc.class);
        d(this.f0);
    }

    public final void g(int i, zwc zwcVar, boolean z) {
        if (zwcVar != null) {
            zwc[] zwcVarArr = this.A0;
            if (zwcVarArr[i] != zwcVar) {
                zwcVarArr[i] = zwcVar;
                this.B0[i].i(zwcVar.document, z);
            }
        }
    }

    public int getFinalHeight() {
        int M;
        int measuredHeight;
        boolean d = this.f0.d(0);
        twc[] twcVarArr = this.g0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            return linearLayoutArr[0].getMeasuredHeight() + pm.M(160.0f) + pm.M(twcVarArr[0] != null ? 24.0f : 10.0f);
        }
        if (this.f0.d(1)) {
            return linearLayoutArr[1].getMeasuredHeight() + pm.M(160.0f) + pm.M(twcVarArr[1] != null ? 24.0f : 10.0f);
        }
        if (this.f0.d(2)) {
            M = pm.M(64.0f);
            measuredHeight = linearLayoutArr[2].getMeasuredHeight();
        } else {
            if (!this.f0.d(3)) {
                if (!this.f0.d(4)) {
                    return 0;
                }
                axa axaVar = this.Q;
                return axaVar.getMeasuredHeight() > 0 ? axaVar.getMeasuredHeight() : pm.M(550.0f);
            }
            M = pm.M(160.0f);
            measuredHeight = linearLayoutArr[3].getMeasuredHeight();
        }
        return measuredHeight + M;
    }

    public float getRealHeight() {
        twc[] twcVarArr = this.g0;
        int M = pm.M(160.0f) + pm.M(twcVarArr[0] != null ? 24.0f : 10.0f);
        LinearLayout[] linearLayoutArr = this.f;
        return (this.f0.a(4) * (this.Q.getMeasuredHeight() > 0 ? r1.getMeasuredHeight() : pm.M(550.0f))) + (this.f0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + pm.M(160.0f) + pm.M(twcVarArr[0] != null ? 24.0f : 10.0f))) + (this.f0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + pm.M(64.0f))) + (this.f0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + pm.M(160.0f) + pm.M(twcVarArr[1] != null ? 24.0f : 10.0f))) + (this.f0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M)) + 0.0f;
    }

    public twc getUpgradeBackdropAttribute() {
        float f = this.D0;
        twc[] twcVarArr = this.g0;
        return f > 0.5f ? twcVarArr[2] : twcVarArr[1];
    }

    public wf0 getUpgradeImageView() {
        float f = this.D0;
        wf0[] wf0VarArr = this.d;
        return f > 0.5f ? wf0VarArr[2] : wf0VarArr[1];
    }

    public vwc getUpgradeImageViewAttribute() {
        float f = this.D0;
        vwc[] vwcVarArr = this.e;
        return f > 0.5f ? vwcVarArr[2] : vwcVarArr[1];
    }

    public zwc getUpgradePatternAttribute() {
        return this.A0[1];
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, TLObject tLObject, Spannable spannable) {
        s05 s05Var;
        this.r[i].setText(charSequence);
        FrameLayout frameLayout = this.y;
        aa6[] aa6VarArr = this.H;
        aa6 aa6Var = this.s;
        TextView textView = this.w;
        if (i == 0) {
            if (!TextUtils.isEmpty(spannableStringBuilder)) {
                textView.setText(spannableStringBuilder);
                textView.setVisibility(0);
                aa6Var.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    aa6VarArr[i].setVisibility(8);
                }
            } else if (!TextUtils.isEmpty(spannableStringBuilder2)) {
                aa6Var.setText(spannableStringBuilder2);
                aa6Var.setVisibility(0);
                textView.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    aa6VarArr[i].setVisibility(8);
                }
            }
            s05[] s05VarArr = this.J;
            s05Var = s05VarArr[i];
            if (s05Var == null) {
                s05Var.setVisibility(TextUtils.isEmpty(spannable) ? 8 : 0);
                s05VarArr[i].setUser(tLObject);
                s05VarArr[i].setMessage(spannable);
                return;
            }
            return;
        }
        aa6VarArr[i].setText(charSequence2);
        if (i == 0) {
            frameLayout.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        } else {
            aa6VarArr[i].setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        }
        aa6Var.setVisibility(8);
        textView.setVisibility(8);
        s05[] s05VarArr2 = this.J;
        s05Var = s05VarArr2[i];
        if (s05Var == null) {
        }
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        nve nveVar = this.L;
        nveVar.setVisibility(0);
        i39[] i39VarArr = this.M;
        i39VarArr[0].setAlpha(1.0f);
        i39VarArr[0].a(R.drawable.filled_gift_send, rf6.M0(2131750313, null), false);
        i39VarArr[0].setOnClickListener(onClickListener);
        int i = onClickListener2 != null ? 0 : 8;
        i39 i39Var = this.N;
        i39Var.setVisibility(i);
        i39Var.setOnClickListener(onClickListener2);
        i39VarArr[1].a(R.drawable.filled_crown_on, rf6.M0(2131750305, null), false);
        i39VarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) i39VarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        i39VarArr[2].setVisibility(8);
        nveVar.requestLayout();
    }

    public final void l() {
        aa6[] aa6VarArr;
        twc[] twcVarArr;
        aa6 aa6Var;
        int i;
        aa6[] aa6VarArr2 = this.r;
        if (aa6VarArr2 == null || (aa6VarArr = this.H) == null || (twcVarArr = this.g0) == null) {
            return;
        }
        int u0 = ave.u0(ave.d5, this.a);
        for (int i2 = 0; i2 < 2; i2++) {
            aa6 aa6Var2 = aa6VarArr2[i2];
            if (aa6Var2 != null && aa6VarArr[i2] != null) {
                aa6Var2.setTextColor(twcVarArr[Math.min(1, i2)] == null ? u0 : -1);
                aa6 aa6Var3 = aa6VarArr[i2];
                if (i2 == 0 || i2 == 2) {
                    twc twcVar = twcVarArr[i2];
                    i = twcVar == null ? u0 : (-16777216) | twcVar.text_color;
                } else {
                    twc twcVar2 = twcVarArr[1];
                    int i3 = twcVar2 == null ? u0 : twcVar2.text_color | (-16777216);
                    twc twcVar3 = twcVarArr[2];
                    i = en2.f(this.D0, i3, twcVar3 == null ? u0 : twcVar3.text_color | (-16777216));
                }
                aa6Var3.setTextColor(i);
            }
        }
        if (aa6VarArr.length <= 2 || (aa6Var = aa6VarArr[2]) == null) {
            return;
        }
        twc twcVar4 = twcVarArr[0];
        if (twcVar4 != null) {
            u0 = twcVar4.text_color | (-16777216);
        }
        aa6Var.setTextColor(u0);
    }

    public final void m() {
        boolean z = this.n0;
        i39[] i39VarArr = this.M;
        if (z || this.m0) {
            i39VarArr[0].setAlpha(1.0f);
            i39VarArr[0].a(R.drawable.filled_gift_send, rf6.M0(2131750313, null), false);
            return;
        }
        i39VarArr[0].setAlpha(0.5f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
        spannableStringBuilder.setSpan(new fn2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) rf6.M0(2131750313, null));
        i39VarArr[0].a(R.drawable.filled_gift_send, spannableStringBuilder, false);
    }

    public final void n() {
        this.r0 = pm.O(33.33f) / pm.O(160.0f);
        float f = -this.b.getLeft();
        aa6[] aa6VarArr = this.r;
        this.p0 = ((((Math.min(aa6VarArr[2].getPaint().measureText(aa6VarArr[2].getText().toString()), aa6VarArr[2].getWidth()) + aa6VarArr[2].getWidth()) / 2.0f) + (aa6VarArr[2].getX() + f)) + pm.M(24.0f)) - (pm.M(126.67f) / 2.0f);
        this.q0 = (pm.M(124.0f) + (-r0.getTop())) - (pm.M(126.67f) / 2.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cn[] cnVarArr = this.B0;
        cnVarArr[0].a();
        cnVarArr[1].a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn[] cnVarArr = this.B0;
        cnVarArr[0].b();
        cnVarArr[1].b();
        pm.r(this.t0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f0.b(2)) {
            n();
            d(this.f0);
        }
    }

    public void setInWallet(boolean z) {
        if (this.m0 == z) {
            return;
        }
        this.m0 = z;
        m();
    }

    public void setPreviewAttributes(eua euaVar) {
        cxa cxaVar = this.f0;
        if (cxaVar != null && cxaVar.b == 1 && isAttachedToWindow()) {
            pm.r(this.t0);
            ValueAnimator valueAnimator = this.s0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.s0 = null;
            }
            int i = 1 - this.C0;
            this.C0 = i;
            wf0[] wf0VarArr = this.d;
            a79 x = wf0VarArr[2 - i].getImageReceiver().x();
            a79 x2 = wf0VarArr[this.C0 + 1].getImageReceiver().x();
            if (x2 != null && x != null) {
                x2.P(false, x.p());
            }
            int i2 = this.C0 + 1;
            twc twcVar = euaVar.a;
            this.g0[i2] = twcVar;
            e(i2, twcVar);
            g(1, euaVar.b, true);
            int i3 = this.C0 + 1;
            vwc vwcVar = euaVar.c;
            vwc[] vwcVarArr = this.e;
            vwcVarArr[i3] = vwcVar;
            n2b.n1(wf0VarArr[i3].getImageReceiver(), vwcVarArr[this.C0 + 1].document, ws7.p2);
            a();
            float f = this.C0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.s0 = ofFloat;
            ofFloat.addUpdateListener(new sxa(this, (byte) 0));
            this.s0.addListener(new txa(this, (byte) 3));
            this.s0.setDuration(320L);
            this.s0.setInterpolator(t43.h);
            this.s0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<hwc> arrayList) {
        this.h0 = new zf0(l0b.j(arrayList, vwc.class));
        this.i0 = new zf0(l0b.j(arrayList, zwc.class));
        this.j0 = new zf0(l0b.j(arrayList, twc.class));
        this.H[1].setTextSize(1, 14.0f);
        this.L.setVisibility(8);
        this.D0 = 0.0f;
        this.C0 = 0;
        g(1, (zwc) this.i0.e(), true);
        vwc vwcVar = (vwc) this.h0.e();
        vwc[] vwcVarArr = this.e;
        vwcVarArr[1] = vwcVar;
        wf0[] wf0VarArr = this.d;
        n2b.n1(wf0VarArr[1].getImageReceiver(), vwcVarArr[1].document, ws7.p2);
        twc twcVar = (twc) this.j0.e();
        this.g0[1] = twcVar;
        e(1, twcVar);
        vwcVarArr[2] = (vwc) this.h0.f;
        n2b.n1(wf0VarArr[2].getImageReceiver(), vwcVarArr[2].document, ws7.p2);
        jva jvaVar = this.t0;
        pm.r(jvaVar);
        pm.i3(jvaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(wk wkVar) {
        boolean l = wkVar.l();
        xk xkVar = wkVar.a;
        this.R = !l;
        aa6[] aa6VarArr = this.H;
        TextView textView = this.T;
        if (l) {
            ViewPropertyAnimator duration = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).setListener(new txa(this, (byte) 2)).setListener(new txa(this, (byte) 1)).start();
            aa6VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(t43Var).start();
        } else {
            xk xkVar2 = xk.b;
            textView.setText(n2b.B1(rf6.V(null, null, 2131749529, n2b.f1(xkVar == xkVar2, "⭐️ " + ((Object) n2b.P0(wkVar.q(), 1.0f, ',')), xkVar == xkVar2 ? 1.3f : 0.9f, null)), xkVar == xkVar2));
            twc twcVar = this.g0[0];
            textView.setBackground(ave.Z(pm.M(12.0f), en2.f(0.25f, twcVar.edge_color | (-16777216), twcVar.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.o0 = true;
            ViewPropertyAnimator duration2 = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            t43 t43Var2 = t43.h;
            duration2.setInterpolator(t43Var2).setListener(new txa(this, (byte) 0)).start();
            aa6VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(t43Var2).start();
        }
        boolean z = this.R;
        i39[] i39VarArr = this.M;
        if (z) {
            i39VarArr[2].a(R.drawable.filled_gift_sell_off, rf6.M0(2131750312, null), true);
        } else {
            i39VarArr[2].a(R.drawable.filled_gift_sell_on, rf6.M0(2131750326, null), true);
        }
        i39VarArr[2].setOnClickListener(this.d0);
    }

    public void setShowOptions(boolean z) {
        this.a0 = z;
        d(this.f0);
    }

    public void setStatusPill(CharSequence charSequence) {
        this.l0 = charSequence;
    }

    public void setWalletCard(boolean z) {
        int i;
        int i2;
        i39 i39Var = this.M[1];
        if (z) {
            i = R.drawable.filled_card_remove;
            i2 = 2131742507;
        } else {
            i = R.drawable.filled_card_add;
            i2 = 2131742515;
        }
        i39Var.a(i, rf6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        this.M[1].setAlpha(z ? 1.0f : 0.5f);
    }

    public void setWearPreview(TLObject tLObject) {
        String H;
        String str;
        if (tLObject instanceof s8d) {
            str = iif.r((s8d) tLObject);
            H = rf6.M0(2131747358, null);
        } else {
            if (!(tLObject instanceof iqb)) {
                return;
            }
            iqb iqbVar = (iqb) tLObject;
            String str2 = iqbVar.title;
            boolean V = gd2.V(iqbVar);
            int i = iqbVar.participants_count;
            H = V ? i > 1 ? rf6.H(',', "Subscribers", i) : rf6.M0(2131751313, null) : i > 1 ? rf6.H(',', "Members", i) : rf6.M0(2131754872, null).toLowerCase();
            str = str2;
        }
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.n(tLObject);
        this.P.g(tLObject, nd0Var);
        this.r[2].setText(str);
        this.H[2].setText(H);
        n();
        d(this.f0);
    }

    public void k(int i) {
    }
}
