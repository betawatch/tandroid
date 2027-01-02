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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class xsa extends FrameLayout {
    public final wwc[] A0;
    public final cn[] B0;
    public int C0;
    public float D0;
    public float E0;
    public ValueAnimator F0;
    public final RectF G0;
    public final x76[] H;
    public zxa H0;
    public final LinearLayout.LayoutParams[] I;
    public final int[] I0;
    public final wy4[] J;
    public final int[] J0;
    public final TextPaint K;
    public final int[] K0;
    public final rve L;
    public final zz8[] M;
    public final zz8 N;
    public final FrameLayout O;
    public final vf0 P;
    public final dsa Q;
    public boolean R;
    public boolean S;
    public final TextView T;
    public final ImageView U;
    public final ImageView V;
    public final ImageView W;
    public final ave a;
    public boolean a0;
    public final FrameLayout b;
    public Boolean b0;
    public final rsa c;
    public final View.OnClickListener c0;
    public final vf0[] d;
    public final View.OnClickListener d0;
    public final swc[] e;
    public final View.OnClickListener e0;
    public final LinearLayout[] f;
    public fsa f0;
    public final qwc[] g0;
    public final FrameLayout.LayoutParams[] h;
    public yf0 h0;
    public yf0 i0;
    public yf0 j0;
    public boolean k0;
    public CharSequence l0;
    public boolean m0;
    public final c05 n;
    public boolean n0;
    public boolean o0;
    public float p0;
    public float q0;
    public final x76[] r;
    public float r0;
    public final x76 s;
    public ValueAnimator s0;
    public final kqa t0;
    public final Paint[] u0;
    public final RadialGradient[] v0;
    public final TextView w;
    public final Matrix[] w0;
    public int x;
    public RadialGradient x0;
    public final FrameLayout y;
    public final Matrix y0;
    public final Paint z0;

    public xsa(Context context, ave aveVar, Runnable runnable, View.OnClickListener onClickListener, ppa ppaVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
        super(context);
        float f;
        float f2;
        float f3;
        int i;
        this.d = new vf0[5];
        this.e = new swc[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new x76[5];
        this.H = new x76[5];
        this.I = new LinearLayout.LayoutParams[5];
        this.J = new wy4[5];
        this.f0 = new fsa(0, 0);
        this.g0 = new qwc[3];
        this.t0 = new kqa((Object) this, (byte) 6);
        this.u0 = new Paint[3];
        this.v0 = new RadialGradient[3];
        this.w0 = new Matrix[3];
        this.y0 = new Matrix();
        int i2 = 1;
        this.z0 = new Paint(1);
        int i3 = 2;
        this.A0 = new wwc[2];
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
        this.a = aveVar;
        this.c0 = onClickListener4;
        this.d0 = onClickListener5;
        this.e0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i6 = 0;
        while (true) {
            vf0[] vf0VarArr = this.d;
            float f4 = 0.0f;
            f2 = f;
            if (i6 >= vf0VarArr.length) {
                break;
            }
            vf0VarArr[i6] = new ru4(context, (byte) 1);
            this.d[i6].setLayerNum(6660);
            if (i6 > 0) {
                this.d[i6].getImageReceiver().v1 = (short) 1;
            }
            this.b.addView(this.d[i6], f2i.e(-1, -1, jq7.D1));
            vf0 vf0Var = this.d[i6];
            if (i6 == 0) {
                f4 = 1.0f;
            }
            vf0Var.setAlpha(f4);
            i6++;
            f = f2;
        }
        x76 x76Var = new x76(context, null);
        this.s = x76Var;
        x76Var.setTextSize(1, 12.0f);
        x76Var.setGravity(17);
        fwe.X(x76Var, eve.A6, aveVar);
        fwe.G(x76Var, eve.Rc, aveVar);
        x76Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new usa(this, (byte) 0));
        bai.b(textView, 0.05f, 1.25f);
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
        bai.a(textView2);
        rve rveVar = new rve((byte) 19, context, this);
        this.L = rveVar;
        rveVar.setOrientation(0);
        this.M = new zz8[3];
        int i7 = 0;
        while (true) {
            zz8[] zz8VarArr = this.M;
            if (i7 >= zz8VarArr.length) {
                break;
            }
            zz8VarArr[i7] = new zz8(context);
            if (i7 == 0) {
                i = i2;
                this.M[i7].a(R.drawable.filled_gift_send, md6.M0(2131750313, null), false);
                this.M[i7].setOnClickListener(onClickListener2);
            } else if (i7 == i2) {
                i = i2;
                this.M[i7].a(R.drawable.filled_crown_on, md6.M0(2131750305, null), false);
                this.M[i7].setOnClickListener(onClickListener3);
            } else if (i7 != i3) {
                i = i2;
            } else {
                i = i2;
                this.M[i7].a(R.drawable.filled_share, md6.M0(2131750318, null), false);
                this.M[i7].setOnClickListener(onClickListener4);
            }
            this.M[i7].setBackground(eve.X(0, 285212671, 16, 16));
            bai.b(this.M[i7], 0.075f, 1.5f);
            rve rveVar2 = this.L;
            zz8[] zz8VarArr2 = this.M;
            rveVar2.addView(zz8VarArr2[i7], f2i.q(0, 56, 1.0f, jq7.D1, 0, 0, i7 != zz8VarArr2.length + (-1) ? 11 : 0, 0));
            i7++;
            i2 = i;
            i3 = 2;
        }
        zz8 zz8Var = new zz8(context);
        this.N = zz8Var;
        zz8Var.a(R.drawable.filled_card_color, md6.M0(2131742452, null), false);
        zz8Var.setBackground(eve.X(0, 285212671, 16, 16));
        bai.b(zz8Var, 0.075f, 1.5f);
        zz8Var.setVisibility(8);
        this.L.addView(zz8Var, i2, f2i.q(0, 56, 1.0f, jq7.D1, 0, 0, 11, 0));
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
                this.f[i8].addView(frameLayout, f2i.r(-1, jq7.Z1, jq7.D1));
                vf0 vf0Var2 = new vf0(context);
                this.P = vf0Var2;
                vf0Var2.setRoundRadius(pm.M(41.0f));
                frameLayout.addView(vf0Var2, f2i.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i8] = new x76(context, null);
                this.r[i8].setTextColor(-1);
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(pm.o());
                this.r[i8].setSingleLine();
                x76 x76Var2 = this.r[i8];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                x76Var2.setEllipsize(truncateAt);
                this.r[i8].setGravity(17);
                frameLayout.addView(this.r[i8], f2i.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.H[i8] = new x76(context, null);
                this.H[i8].setTextColor(eve.u0(eve.d5, aveVar));
                this.H[i8].setTextSize(1, 14.0f);
                fwe.G(this.H[i8], eve.Rc, aveVar);
                this.H[i8].setLineSpacing(pm.M(2.0f), 1.0f);
                this.H[i8].setDisablePaddingsOffsetY(true);
                this.H[i8].setSingleLine();
                this.H[i8].setGravity(17);
                this.H[i8].setEllipsize(truncateAt);
                frameLayout.addView(this.H[i8], f2i.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i8 == 4) {
                dsa dsaVar = new dsa(context, aveVar);
                this.Q = dsaVar;
                this.f[i8].addView(dsaVar, f2i.o(-1, -2));
                View view = this.f[i8];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = f2i.d(-1, -2.0f, jq7.D1, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i8] = d;
                addView(view, d);
                i8++;
            } else {
                this.r[i8] = new x76(context, null);
                x76[] x76VarArr = this.r;
                if (i8 == 3) {
                    x76VarArr[i8].setTextColor(-1);
                } else {
                    x76VarArr[i8].setTextColor(eve.u0(eve.d5, aveVar));
                }
                this.r[i8].setTextSize(1, 20.0f);
                this.r[i8].setTypeface(pm.o());
                this.r[i8].setGravity(17);
                this.f[i8].addView(this.r[i8], f2i.t(-1, -2, 17, 24, i8 == 3 ? 10 : 0, 24, 0));
                if (i8 == 0) {
                    this.f[i8].addView(this.s, f2i.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i8].addView(this.w, f2i.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.H[i8] = new x76(context, null);
                    x76[] x76VarArr2 = this.H;
                    if (i8 == 3) {
                        x76VarArr2[i8].setTextColor(eve.q1(0.75f, -1));
                    } else {
                        x76VarArr2[i8].setTextColor(eve.u0(eve.d5, aveVar));
                    }
                    this.H[i8].setTextSize(1, 14.0f);
                    this.H[i8].setGravity(17);
                    fwe.G(this.H[i8], eve.Rc, aveVar);
                    this.H[i8].setLineSpacing(pm.M(2.0f), 1.0f);
                    this.H[i8].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.H[i8], f2i.e(-2, -2, 17));
                    this.y.addView(this.T, f2i.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout = this.f[i8];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.I;
                    LinearLayout.LayoutParams t = f2i.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr2[i8] = t;
                    linearLayout.addView(frameLayout2, t);
                } else {
                    this.H[i8] = new x76(context, null);
                    x76[] x76VarArr3 = this.H;
                    if (i8 == 3) {
                        x76VarArr3[i8].setTextColor(eve.q1(0.75f, -1));
                    } else {
                        x76VarArr3[i8].setTextColor(eve.u0(eve.d5, aveVar));
                    }
                    this.H[i8].setTextSize(1, 14.0f);
                    this.H[i8].setGravity(17);
                    fwe.G(this.H[i8], eve.Rc, aveVar);
                    this.H[i8].setLineSpacing(pm.M(2.0f), 1.0f);
                    this.H[i8].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout2 = this.f[i8];
                    x76 x76Var3 = this.H[i8];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.I;
                    LinearLayout.LayoutParams t2 = f2i.t(-1, -2, 17, 24, 0, 24, i8 == 3 ? 6 : 0);
                    layoutParamsArr3[i8] = t2;
                    linearLayout2.addView(x76Var3, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.I[i8];
                if (i8 == 3) {
                    f3 = 6.0f;
                } else {
                    f3 = (i8 == 1 ? 7.33f : this.g0[0] == null ? 9.0f : 5.66f) - 4.0f;
                }
                layoutParams.topMargin = pm.M(f3);
                this.J[i8] = new wy4(context);
                this.J[i8].setVisibility(8);
                this.J[i8].setPadding(pm.M(30.0f), pm.M(2.0f), pm.M(30.0f), pm.M(2.0f));
                if (i8 == 0) {
                    this.K = this.J[i8].getTextPaint();
                }
                this.f[i8].addView(this.J[i8], f2i.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i8 == 0) {
                this.f[i8].addView(this.L, f2i.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i8];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            ViewGroup.LayoutParams d2 = f2i.d(-1, -2.0f, jq7.D1, 16.0f, i8 == 2 ? 32.0f : 170.0f, 16.0f, 0.0f);
            layoutParamsArr4[i8] = d2;
            addView(view2, d2);
            i8++;
        }
        addView(this.b, f2i.d(jq7.p2, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        rsa rsaVar = new rsa(context);
        this.c = rsaVar;
        addView(rsaVar, f2i.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setBackground(eve.I(pm.M(f2), 620756991));
        imageView.setImageResource(R.drawable.msg_close);
        bai.a(imageView);
        addView(imageView, f2i.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new ll3(runnable, (byte) 11));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.V = imageView2;
        imageView2.setImageResource(R.drawable.filled_forge);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(eve.d0(553648127, 1, -1));
        bai.a(imageView2);
        if (ppaVar != null) {
            addView(imageView2, f2i.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(ppaVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.W = imageView3;
        imageView3.setContentDescription(md6.M0(2131754874, null));
        imageView3.setImageResource(R.drawable.media_more);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(eve.d0(553648127, 1, -1));
        bai.a(imageView3);
        addView(imageView3, f2i.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        c05 c05Var = new c05(context);
        this.n = c05Var;
        c05Var.b(md6.M0(2131749616, null), true);
        e05 e05Var = c05Var.a;
        if (e05Var.w == null) {
            zxa zxaVar = new zxa(2, 12);
            e05Var.w = zxaVar;
            zxaVar.h = 5.0f;
        }
        e05Var.g();
        c05Var.setScaleX(1.2f);
        c05Var.setScaleY(1.2f);
        addView(c05Var, f2i.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        c05Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new vsa(this, (byte) 1));
        this.F0.addListener(new wsa(this, (byte) 5));
        this.F0.setDuration(320L);
        this.F0.setInterpolator(q33.g);
        this.F0.start();
    }

    public final int b(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.C0;
        float f5 = this.D0;
        RadialGradient[] radialGradientArr = this.v0;
        qwc[] qwcVarArr = this.g0;
        Matrix[] matrixArr = this.w0;
        Paint[] paintArr = this.u0;
        int i2 = 0;
        if (i != 0) {
            if (f5 < 1.0f && qwcVarArr[1] != null) {
                paintArr[1].setAlpha((int) (this.f0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                qwc qwcVar = qwcVarArr[1];
                i2 = im2.l(im2.p(im2.f(0.25f, qwcVar.edge_color | (-16777216), qwcVar.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
            }
            if (this.D0 <= 0.0f || qwcVarArr[2] == null) {
                return i2;
            }
            paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f * this.D0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            qwc qwcVar2 = qwcVarArr[2];
            return im2.l(im2.p(im2.f(0.25f, qwcVar2.edge_color | (-16777216), qwcVar2.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        if (f5 > 0.0f && qwcVarArr[2] != null) {
            paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            qwc qwcVar3 = qwcVarArr[2];
            i2 = im2.l(im2.p(im2.f(0.25f, qwcVar3.edge_color | (-16777216), qwcVar3.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
        }
        if (this.D0 >= 1.0f || qwcVarArr[1] == null) {
            return i2;
        }
        paintArr[1].setAlpha((int) ((1.0f - this.D0) * this.f0.a(1) * 255.0f));
        matrixArr[1].reset();
        matrixArr[1].postTranslate(f, f2);
        radialGradientArr[1].setLocalMatrix(matrixArr[1]);
        canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
        qwc qwcVar4 = qwcVarArr[1];
        return im2.l(im2.p(im2.f(0.25f, qwcVar4.edge_color | (-16777216), qwcVar4.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f, f2);
        qwc[] qwcVarArr = this.g0;
        qwc qwcVar = qwcVarArr[1];
        int i = qwcVar == null ? 0 : qwcVar.pattern_color | (-16777216);
        qwc qwcVar2 = qwcVarArr[2];
        int f5 = im2.f(this.D0, i, qwcVar2 != null ? qwcVar2.pattern_color | (-16777216) : 0);
        cn[] cnVarArr = this.B0;
        cnVarArr[1].k(Integer.valueOf(f5));
        epa.a(canvas, 0, cnVarArr[1], f3, f4, this.f0.a(1), this.E0);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0322  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(fsa fsaVar) {
        View[] viewArr;
        float f;
        x76[] x76VarArr;
        float a;
        int i;
        boolean z;
        this.f0 = fsaVar;
        int i2 = 0;
        while (true) {
            viewArr = this.f;
            if (i2 >= viewArr.length) {
                break;
            }
            float a2 = fsaVar.a(i2);
            viewArr[i2].setAlpha(a2);
            viewArr[i2].setVisibility(a2 > 0.0f ? 0 : 4);
            i2++;
        }
        qwc[] qwcVarArr = this.g0;
        float max = Math.max(qwcVarArr[0] != null ? fsaVar.a(2) : 0.0f, qwcVarArr[1] != null ? fsaVar.a(1) : 0.0f);
        ImageView imageView = this.U;
        imageView.setAlpha(max);
        imageView.setVisibility(((qwcVarArr[0] == null || fsaVar.b != 2) && (qwcVarArr[1] == null || fsaVar.b != 1)) ? 8 : 0);
        boolean z2 = qwcVarArr[0] != null || this.a0;
        float a3 = fsaVar.a(0);
        byte b = fsaVar.b;
        float X1 = pm.X1(false, z2, a3);
        ImageView imageView2 = this.W;
        imageView2.setAlpha(X1);
        imageView2.setVisibility((z2 && b == 0) ? 0 : 8);
        boolean z3 = qwcVarArr[0] != null;
        Boolean bool = this.b0;
        int i3 = -1;
        ave aveVar = this.a;
        if (bool == null || bool.booleanValue() != z3) {
            this.b0 = Boolean.valueOf(z3);
            if (z3) {
                imageView2.clearColorFilter();
                imageView2.setBackground(eve.d0(553648127, 1, -1));
            } else {
                fwe.s(imageView2, eve.D5, aveVar, PorterDuff.Mode.SRC_IN);
                int i4 = eve.c6;
                km9 d0 = eve.d0(eve.u0(i4, aveVar), 1, -1);
                bwe M = fwe.M(i4);
                imageView2.setBackground(d0);
                fwe.j(imageView2, d0, null, M, aveVar);
            }
        }
        if (this.o0) {
            f = 1.0f;
        } else {
            float X12 = pm.X1(false, this.R, fsaVar.a(0));
            TextView textView = this.T;
            textView.setAlpha(X12);
            f = 1.0f;
            textView.setScaleX(pm.V1(0.4f, this.R ? 1.0f : 0.4f, fsaVar.a(0)));
            textView.setScaleY(pm.V1(0.4f, this.R ? 1.0f : 0.4f, fsaVar.a(0)));
            textView.setVisibility(!this.R ? 8 : b == 0 ? 0 : 4);
        }
        int u0 = eve.u0(eve.d5, aveVar);
        int i5 = 0;
        while (true) {
            x76VarArr = this.H;
            if (i5 >= 2) {
                break;
            }
            this.r[i5].setTextColor(qwcVarArr[Math.min(1, i5)] == null ? u0 : i3);
            x76 x76Var = x76VarArr[i5];
            if (i5 == 0 || i5 == 2) {
                qwc qwcVar = qwcVarArr[i5];
                i = qwcVar == null ? u0 : qwcVar.text_color | (-16777216);
            } else {
                qwc qwcVar2 = qwcVarArr[1];
                int i6 = qwcVar2 == null ? u0 : qwcVar2.text_color | (-16777216);
                qwc qwcVar3 = qwcVarArr[2];
                i = im2.f(this.D0, i6, qwcVar3 == null ? u0 : qwcVar3.text_color | (-16777216));
            }
            x76Var.setTextColor(i);
            qwc qwcVar4 = qwcVarArr[i5];
            FrameLayout.LayoutParams[] layoutParamsArr = this.h;
            if (qwcVar4 != null) {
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
            layoutParamsArr2[i5].topMargin = pm.M((i5 == 1 ? 7.33f : qwcVarArr[0] == null ? 9.0f : 5.66f) - 4.0f);
            if (z) {
                viewArr[i5].setLayoutParams(layoutParamsArr[i5]);
                if (i5 == 0) {
                    this.y.setLayoutParams(layoutParamsArr2[i5]);
                } else {
                    x76VarArr[i5].setLayoutParams(layoutParamsArr2[i5]);
                }
            }
            i5++;
            i3 = -1;
        }
        int M2 = pm.M(24.0f);
        qwc qwcVar5 = qwcVarArr[0];
        this.w.setBackground(eve.Z(M2, qwcVar5 == null ? 553648127 : im2.f(0.25f, qwcVar5.edge_color | (-16777216), qwcVar5.pattern_color | (-16777216))));
        x76 x76Var2 = x76VarArr[2];
        qwc qwcVar6 = qwcVarArr[0];
        if (qwcVar6 != null) {
            u0 = qwcVar6.text_color | (-16777216);
        }
        x76Var2.setTextColor(u0);
        vf0[] vf0VarArr = this.d;
        vf0 vf0Var = vf0VarArr[0];
        fsa fsaVar2 = this.f0;
        vf0Var.setAlpha(Math.max((fsaVar2.b(0) && fsaVar2.b(2)) ? f : Math.max(fsaVar2.a(0), fsaVar2.a(2)), this.f0.a(3)));
        vf0VarArr[1].setAlpha((f - this.D0) * fsaVar.a(1));
        vf0VarArr[2].setAlpha(fsaVar.a(1) * this.D0);
        float f2 = this.S ? 0.9f : f;
        float V1 = pm.V1(f2, this.r0, fsaVar.a(2));
        FrameLayout frameLayout = this.b;
        frameLayout.setScaleX(V1);
        frameLayout.setScaleY(pm.V1(f2, this.r0, fsaVar.a(2)));
        frameLayout.setTranslationX(fsaVar.a(2) * this.p0);
        frameLayout.setTranslationY((fsaVar.a(2) * this.q0) + (fsaVar.a(1) * pm.M(16.0f)));
        View view = viewArr[2];
        byte b2 = fsaVar.a;
        if (b2 != 2) {
            b = b2;
        } else if (b == 2) {
            a = 0.0f;
            view.setTranslationY(a);
            int i7 = (this.k0 || !this.f0.b(0)) ? 8 : 0;
            c05 c05Var = this.n;
            c05Var.setVisibility(i7);
            c05Var.setAlpha(this.f0.a(0));
            int i8 = fsaVar.a(4) <= 0.0f ? 8 : 0;
            dsa dsaVar = this.Q;
            dsaVar.setVisibility(i8);
            dsaVar.setAlpha(fsaVar.a(4));
            invalidate();
        }
        a = (f - fsaVar.a(2)) * (-(viewArr[b].getMeasuredHeight() - viewArr[2].getMeasuredHeight()));
        view.setTranslationY(a);
        if (this.k0) {
        }
        c05 c05Var2 = this.n;
        c05Var2.setVisibility(i7);
        c05Var2.setAlpha(this.f0.a(0));
        if (fsaVar.a(4) <= 0.0f) {
        }
        dsa dsaVar2 = this.Q;
        dsaVar2.setVisibility(i8);
        dsaVar2.setAlpha(fsaVar.a(4));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        qwc[] qwcVarArr;
        float f;
        float f2;
        float f3;
        int[] iArr;
        int[] iArr2;
        xsa xsaVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        rsa rsaVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = pm.M(80.0f) + pm.Y1(this.f0.a(1), pm.M(8.0f), pm.M(24.0f));
        fsa fsaVar = this.f0;
        float max = ((fsaVar.b(0) && fsaVar.b(2)) || (fsaVar.b(2) && fsaVar.b(3)) || (fsaVar.b(3) && fsaVar.b(0))) ? 1.0f : Math.max(fsaVar.a(0), Math.max(fsaVar.a(2), fsaVar.a(3)));
        qwc[] qwcVarArr2 = this.g0;
        if (max <= 0.0f || qwcVarArr2[0] == null) {
            qwcVarArr = qwcVarArr2;
        } else {
            if (this.x0 == null || this.f0.a(2) < 1.0f) {
                Paint[] paintArr = this.u0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.w0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, M);
                this.v0[0].setLocalMatrix(matrixArr[0]);
                qwcVarArr = qwcVarArr2;
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paintArr[0]);
            } else {
                qwcVarArr = qwcVarArr2;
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
        qwc qwcVar = qwcVarArr[0];
        int[] iArr4 = this.K0;
        int[] iArr5 = this.J0;
        int[] iArr6 = this.I0;
        if (qwcVar != null) {
            int i2 = 0;
            while (i2 < iArr6.length) {
                qwc qwcVar2 = qwcVarArr[0];
                iArr5[i2] = qwcVar2.text_color | (-16777216);
                iArr6[i2] = im2.f(0.25f, qwcVar2.edge_color | (-16777216), qwcVar2.pattern_color | (-16777216));
                iArr4[i2] = qwcVarArr[0].pattern_color | (-16777216);
                i2++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        rsa rsaVar2 = this.c;
        if (rsaVar2.s == null && rsaVar2.w == null && rsaVar2.x == null) {
            xsaVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            rsaVar = rsaVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            lsa lsaVar = rsaVar2.s;
            float f10 = rsaVar2.y;
            int[] iArr7 = this.J0;
            int[] iArr8 = this.I0;
            int[] iArr9 = this.K0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            xsaVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            rsaVar2.a(canvas2, lsaVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            rsaVar2.a(canvas2, rsaVar2.w, rsaVar2.H, width2, realHeight, iArr7, iArr8, iArr9);
            rsaVar2.a(canvas2, rsaVar2.x, rsaVar2.I, width2, realHeight, iArr7, iArr8, iArr9);
            rsaVar = rsaVar2;
            xsaVar.invalidate();
        }
        if (max > 0.0f && qwcVarArr[0] != null) {
            int i3 = iArr3[iArr3.length / 2];
            fsa fsaVar2 = xsaVar.f0;
            float max2 = (fsaVar2.b(0) && fsaVar2.b(3)) ? 1.0f : Math.max(fsaVar2.a(0), fsaVar2.a(3));
            cn[] cnVarArr = xsaVar.B0;
            if (max2 > f7) {
                canvas2.save();
                canvas2.translate(f4, f3);
                cnVarArr[0].k(Integer.valueOf(i3));
                float f11 = realHeight;
                epa.a(canvas, 0, cnVarArr[0], xsaVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (xsaVar.f0.a(2) > f7) {
                canvas.save();
                cnVarArr[0].k(Integer.valueOf(i3));
                float f12 = realHeight;
                RectF rectF = pm.P;
                LinearLayout[] linearLayoutArr = xsaVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = xsaVar.O;
                float x2 = frameLayout.getX() + x;
                vf0 vf0Var = xsaVar.P;
                rectF.set(vf0Var.getX() + x2, vf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), vf0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + vf0Var.getWidth(), vf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + vf0Var.getHeight());
                epa.c(canvas, cnVarArr[0], xsaVar.getWidth(), f12 * 0.7f, 1.0f, rectF, xsaVar.f0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i4 = 0;
            while (true) {
                zz8[] zz8VarArr = xsaVar.M;
                if (i4 > zz8VarArr.length) {
                    break;
                }
                zz8 zz8Var = i4 < zz8VarArr.length ? zz8VarArr[i4] : xsaVar.N;
                int[] iArr10 = iArr2;
                if (eve.G1(zz8Var.getBackground(), iArr10[Utilities.j(Math.round((((zz8Var.getWidth() / f8) + zz8Var.getX()) / xsaVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    zz8Var.invalidate();
                }
                i4++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i5 = iArr11[iArr11.length / 2];
            int i6 = iArr12[iArr12.length / 2];
            TextView textView = xsaVar.w;
            if (textView != null && xsaVar.x != i5) {
                xsaVar.x = i5;
                textView.setTextColor(i5);
                eve.G1(textView.getBackground(), i6, false);
            }
            if (rsaVar.s != null || rsaVar.w != null || rsaVar.x != null) {
                xsaVar.H[0].setTextColor(i5);
            }
            if (xsaVar.f0.a(2) > f7) {
                if (xsaVar.H0 == null) {
                    xsaVar.H0 = new zxa(i, 12);
                }
                FrameLayout frameLayout2 = xsaVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = xsaVar.G0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                xsaVar.H0.g(rectF2);
                xsaVar.H0.d();
                xsaVar.H0.a(canvas2, eve.q1(xsaVar.f0.a(2), -1));
                xsaVar.invalidate();
            }
        }
        if (xsaVar.f0.a(1) > f7) {
            xsaVar.c(f4, f3, xsaVar.getWidth(), xsaVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, qwc qwcVar) {
        if (qwcVar == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pm.M(200.0f), new int[]{qwcVar.center_color | (-16777216), qwcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.v0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, pm.M(168.0f), new int[]{qwcVar.center_color | (-16777216), qwcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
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
    public final void f(cwc cwcVar, boolean z, boolean z2, boolean z3) {
        int i;
        int i2;
        wk c;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        this.R = false;
        boolean z6 = z || z2;
        boolean z7 = cwcVar instanceof kxc;
        rve rveVar = this.L;
        x76[] x76VarArr = this.H;
        qwc[] qwcVarArr = this.g0;
        if (z7) {
            qwcVarArr[0] = (qwc) nva.i(cwcVar.attributes, qwc.class);
            g(0, (wwc) nva.i(cwcVar.attributes, wwc.class), false);
            x76VarArr[0].setTextSize(1, 13.0f);
            rveVar.setVisibility(z6 ? 0 : 8);
            zz8[] zz8VarArr = this.M;
            zz8VarArr[2].setVisibility(0);
            if (z6) {
                zz8 zz8Var = zz8VarArr[1];
                if (z3) {
                    i3 = R.drawable.filled_crown_off;
                    i4 = 2131750302;
                } else {
                    i3 = R.drawable.filled_crown_on;
                    i4 = 2131750305;
                }
                zz8Var.a(i3, md6.M0(i4, null), false);
            }
            CharSequence charSequence = this.l0;
            float f = 1.0f;
            TextView textView = this.T;
            if (charSequence != null) {
                this.R = true;
                textView.setText(charSequence);
                int M = pm.M(12.0f);
                qwc qwcVar = qwcVarArr[0];
                textView.setBackground(eve.Z(M, im2.f(0.25f, qwcVar.edge_color | (-16777216), qwcVar.pattern_color | (-16777216))));
                textView.setOnClickListener(null);
                textView.setStateListAnimator(null);
            } else if (cwcVar.resell_amount != null && !bta.E1(yhf.w0, cwcVar)) {
                this.R = true;
                boolean p = ww7.p(cwcVar);
                xk xkVar = xk.b;
                if (p && cwcVar.fixed_sale) {
                    c = vci.c(cwcVar, xkVar);
                } else {
                    c = vci.c(cwcVar, cwcVar.resale_ton_only ? xkVar : xk.a);
                }
                xk xkVar2 = c.a;
                i = 2;
                boolean z8 = false;
                textView.setText(oxa.B1(md6.V(null, null, 2131749529, oxa.f1(xkVar2 == xkVar, "⭐️ " + ((Object) oxa.P0(c.q(), 1.0f, ',')), c.a == xkVar ? 1.3f : 1.13f, null)), xkVar2 == xkVar));
                qwc qwcVar2 = qwcVarArr[0];
                textView.setBackground(eve.Z(pm.M(12.0f), im2.f(0.25f, qwcVar2.edge_color | (-16777216), qwcVar2.pattern_color | (-16777216))));
                if (bta.G1(yhf.w0, pth.n(cwcVar.owner_id))) {
                    textView.setOnClickListener(new usa(this, (byte) 1));
                    bai.a(textView);
                    z4 = z8;
                } else {
                    textView.setOnClickListener(null);
                    textView.setStateListAnimator(null);
                    z4 = z8;
                }
                this.n0 = z;
                m();
                zz8 zz8Var2 = zz8VarArr[1];
                if (!z && !z2) {
                    f = 0.5f;
                }
                zz8Var2.setAlpha(f);
                if (z) {
                    boolean z9 = z4;
                    zz8VarArr[i].a(R.drawable.filled_share, md6.M0(2131750318, null), z9);
                    zz8VarArr[i].setOnClickListener(this.c0);
                    z5 = z9;
                } else {
                    ArrayList<ayc> arrayList = cwcVar.resell_amount;
                    View.OnClickListener onClickListener = this.d0;
                    if (arrayList != null) {
                        boolean z10 = z4;
                        zz8VarArr[i].a(R.drawable.filled_gift_sell_off, md6.M0(2131750312, null), z10);
                        zz8VarArr[i].setOnClickListener(onClickListener);
                        z5 = z10;
                    } else {
                        boolean z11 = z4;
                        zz8VarArr[i].a(R.drawable.filled_gift_sell_on, md6.M0(2131750326, null), z11);
                        zz8VarArr[i].setOnClickListener(onClickListener);
                        z5 = z11;
                    }
                }
                this.k0 = cwcVar.crafted;
                this.n.a.e(qwcVarArr[z5 ? 1 : 0], z5, true);
                i2 = z5;
            }
            z4 = false;
            i = 2;
            this.n0 = z;
            m();
            zz8 zz8Var22 = zz8VarArr[1];
            if (!z) {
                f = 0.5f;
            }
            zz8Var22.setAlpha(f);
            if (z) {
            }
            this.k0 = cwcVar.crafted;
            this.n.a.e(qwcVarArr[z5 ? 1 : 0], z5, true);
            i2 = z5;
        } else {
            i = 2;
            i2 = 0;
            qwcVarArr[0] = null;
            x76VarArr[0].setTextSize(1, 14.0f);
            this.k0 = false;
            rveVar.setVisibility(8);
        }
        e(i2, qwcVarArr[i2]);
        vf0[] vf0VarArr = this.d;
        oxa.n1(vf0VarArr[i2].getImageReceiver(), cwcVar, jq7.p2);
        if (this.S) {
            vf0VarArr[i2].getImageReceiver().L(i);
        }
        this.e[i2] = (swc) nva.i(cwcVar.attributes, swc.class);
        d(this.f0);
    }

    public final void g(int i, wwc wwcVar, boolean z) {
        if (wwcVar != null) {
            wwc[] wwcVarArr = this.A0;
            if (wwcVarArr[i] != wwcVar) {
                wwcVarArr[i] = wwcVar;
                this.B0[i].h(wwcVar.document, z);
            }
        }
    }

    public int getFinalHeight() {
        int M;
        int measuredHeight;
        boolean d = this.f0.d(0);
        qwc[] qwcVarArr = this.g0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            return linearLayoutArr[0].getMeasuredHeight() + pm.M(160.0f) + pm.M(qwcVarArr[0] != null ? 24.0f : 10.0f);
        }
        if (this.f0.d(1)) {
            return linearLayoutArr[1].getMeasuredHeight() + pm.M(160.0f) + pm.M(qwcVarArr[1] != null ? 24.0f : 10.0f);
        }
        if (this.f0.d(2)) {
            M = pm.M(64.0f);
            measuredHeight = linearLayoutArr[2].getMeasuredHeight();
        } else {
            if (!this.f0.d(3)) {
                if (!this.f0.d(4)) {
                    return 0;
                }
                dsa dsaVar = this.Q;
                return dsaVar.getMeasuredHeight() > 0 ? dsaVar.getMeasuredHeight() : pm.M(550.0f);
            }
            M = pm.M(160.0f);
            measuredHeight = linearLayoutArr[3].getMeasuredHeight();
        }
        return measuredHeight + M;
    }

    public float getRealHeight() {
        qwc[] qwcVarArr = this.g0;
        int M = pm.M(160.0f) + pm.M(qwcVarArr[0] != null ? 24.0f : 10.0f);
        LinearLayout[] linearLayoutArr = this.f;
        return (this.f0.a(4) * (this.Q.getMeasuredHeight() > 0 ? r1.getMeasuredHeight() : pm.M(550.0f))) + (this.f0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + pm.M(160.0f) + pm.M(qwcVarArr[0] != null ? 24.0f : 10.0f))) + (this.f0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + pm.M(64.0f))) + (this.f0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + pm.M(160.0f) + pm.M(qwcVarArr[1] != null ? 24.0f : 10.0f))) + (this.f0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M)) + 0.0f;
    }

    public qwc getUpgradeBackdropAttribute() {
        float f = this.D0;
        qwc[] qwcVarArr = this.g0;
        return f > 0.5f ? qwcVarArr[2] : qwcVarArr[1];
    }

    public vf0 getUpgradeImageView() {
        float f = this.D0;
        vf0[] vf0VarArr = this.d;
        return f > 0.5f ? vf0VarArr[2] : vf0VarArr[1];
    }

    public swc getUpgradeImageViewAttribute() {
        float f = this.D0;
        swc[] swcVarArr = this.e;
        return f > 0.5f ? swcVarArr[2] : swcVarArr[1];
    }

    public wwc getUpgradePatternAttribute() {
        return this.A0[1];
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, TLObject tLObject, Spannable spannable) {
        wy4 wy4Var;
        this.r[i].setText(charSequence);
        FrameLayout frameLayout = this.y;
        x76[] x76VarArr = this.H;
        x76 x76Var = this.s;
        TextView textView = this.w;
        if (i == 0) {
            if (!TextUtils.isEmpty(spannableStringBuilder)) {
                textView.setText(spannableStringBuilder);
                textView.setVisibility(0);
                x76Var.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    x76VarArr[i].setVisibility(8);
                }
            } else if (!TextUtils.isEmpty(spannableStringBuilder2)) {
                x76Var.setText(spannableStringBuilder2);
                x76Var.setVisibility(0);
                textView.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    x76VarArr[i].setVisibility(8);
                }
            }
            wy4[] wy4VarArr = this.J;
            wy4Var = wy4VarArr[i];
            if (wy4Var == null) {
                wy4Var.setVisibility(TextUtils.isEmpty(spannable) ? 8 : 0);
                wy4VarArr[i].setUser(tLObject);
                wy4VarArr[i].setMessage(spannable);
                return;
            }
            return;
        }
        x76VarArr[i].setText(charSequence2);
        if (i == 0) {
            frameLayout.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        } else {
            x76VarArr[i].setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        }
        x76Var.setVisibility(8);
        textView.setVisibility(8);
        wy4[] wy4VarArr2 = this.J;
        wy4Var = wy4VarArr2[i];
        if (wy4Var == null) {
        }
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        rve rveVar = this.L;
        rveVar.setVisibility(0);
        zz8[] zz8VarArr = this.M;
        zz8VarArr[0].setAlpha(1.0f);
        zz8VarArr[0].a(R.drawable.filled_gift_send, md6.M0(2131750313, null), false);
        zz8VarArr[0].setOnClickListener(onClickListener);
        int i = onClickListener2 != null ? 0 : 8;
        zz8 zz8Var = this.N;
        zz8Var.setVisibility(i);
        zz8Var.setOnClickListener(onClickListener2);
        zz8VarArr[1].a(R.drawable.filled_crown_on, md6.M0(2131750305, null), false);
        zz8VarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) zz8VarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        zz8VarArr[2].setVisibility(8);
        rveVar.requestLayout();
    }

    public final void l() {
        x76[] x76VarArr;
        qwc[] qwcVarArr;
        x76 x76Var;
        int i;
        x76[] x76VarArr2 = this.r;
        if (x76VarArr2 == null || (x76VarArr = this.H) == null || (qwcVarArr = this.g0) == null) {
            return;
        }
        int u0 = eve.u0(eve.d5, this.a);
        for (int i2 = 0; i2 < 2; i2++) {
            x76 x76Var2 = x76VarArr2[i2];
            if (x76Var2 != null && x76VarArr[i2] != null) {
                x76Var2.setTextColor(qwcVarArr[Math.min(1, i2)] == null ? u0 : -1);
                x76 x76Var3 = x76VarArr[i2];
                if (i2 == 0 || i2 == 2) {
                    qwc qwcVar = qwcVarArr[i2];
                    i = qwcVar == null ? u0 : (-16777216) | qwcVar.text_color;
                } else {
                    qwc qwcVar2 = qwcVarArr[1];
                    int i3 = qwcVar2 == null ? u0 : qwcVar2.text_color | (-16777216);
                    qwc qwcVar3 = qwcVarArr[2];
                    i = im2.f(this.D0, i3, qwcVar3 == null ? u0 : qwcVar3.text_color | (-16777216));
                }
                x76Var3.setTextColor(i);
            }
        }
        if (x76VarArr.length <= 2 || (x76Var = x76VarArr[2]) == null) {
            return;
        }
        qwc qwcVar4 = qwcVarArr[0];
        if (qwcVar4 != null) {
            u0 = qwcVar4.text_color | (-16777216);
        }
        x76Var.setTextColor(u0);
    }

    public final void m() {
        boolean z = this.n0;
        zz8[] zz8VarArr = this.M;
        if (z || this.m0) {
            zz8VarArr[0].setAlpha(1.0f);
            zz8VarArr[0].a(R.drawable.filled_gift_send, md6.M0(2131750313, null), false);
            return;
        }
        zz8VarArr[0].setAlpha(0.5f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
        spannableStringBuilder.setSpan(new jm2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) md6.M0(2131750313, null));
        zz8VarArr[0].a(R.drawable.filled_gift_send, spannableStringBuilder, false);
    }

    public final void n() {
        this.r0 = pm.O(33.33f) / pm.O(160.0f);
        float f = -this.b.getLeft();
        x76[] x76VarArr = this.r;
        this.p0 = ((((Math.min(x76VarArr[2].getPaint().measureText(x76VarArr[2].getText().toString()), x76VarArr[2].getWidth()) + x76VarArr[2].getWidth()) / 2.0f) + (x76VarArr[2].getX() + f)) + pm.M(24.0f)) - (pm.M(126.67f) / 2.0f);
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

    public void setPreviewAttributes(ipa ipaVar) {
        fsa fsaVar = this.f0;
        if (fsaVar != null && fsaVar.b == 1 && isAttachedToWindow()) {
            pm.r(this.t0);
            ValueAnimator valueAnimator = this.s0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.s0 = null;
            }
            int i = 1 - this.C0;
            this.C0 = i;
            vf0[] vf0VarArr = this.d;
            n39 x = vf0VarArr[2 - i].getImageReceiver().x();
            n39 x2 = vf0VarArr[this.C0 + 1].getImageReceiver().x();
            if (x2 != null && x != null) {
                x2.P(false, x.p());
            }
            int i2 = this.C0 + 1;
            qwc qwcVar = ipaVar.a;
            this.g0[i2] = qwcVar;
            e(i2, qwcVar);
            g(1, ipaVar.b, true);
            int i3 = this.C0 + 1;
            swc swcVar = ipaVar.c;
            swc[] swcVarArr = this.e;
            swcVarArr[i3] = swcVar;
            oxa.m1(vf0VarArr[i3].getImageReceiver(), swcVarArr[this.C0 + 1].document, jq7.p2);
            a();
            float f = this.C0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.s0 = ofFloat;
            ofFloat.addUpdateListener(new vsa(this, (byte) 0));
            this.s0.addListener(new wsa(this, (byte) 3));
            this.s0.setDuration(320L);
            this.s0.setInterpolator(q33.h);
            this.s0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<ewc> arrayList) {
        this.h0 = new yf0(nva.j(arrayList, swc.class));
        this.i0 = new yf0(nva.j(arrayList, wwc.class));
        this.j0 = new yf0(nva.j(arrayList, qwc.class));
        this.H[1].setTextSize(1, 14.0f);
        this.L.setVisibility(8);
        this.D0 = 0.0f;
        this.C0 = 0;
        g(1, (wwc) this.i0.e(), true);
        swc swcVar = (swc) this.h0.e();
        swc[] swcVarArr = this.e;
        swcVarArr[1] = swcVar;
        vf0[] vf0VarArr = this.d;
        oxa.m1(vf0VarArr[1].getImageReceiver(), swcVarArr[1].document, jq7.p2);
        qwc qwcVar = (qwc) this.j0.e();
        this.g0[1] = qwcVar;
        e(1, qwcVar);
        swcVarArr[2] = (swc) this.h0.f;
        oxa.m1(vf0VarArr[2].getImageReceiver(), swcVarArr[2].document, jq7.p2);
        kqa kqaVar = this.t0;
        pm.r(kqaVar);
        pm.i3(kqaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(wk wkVar) {
        boolean l = wkVar.l();
        xk xkVar = wkVar.a;
        this.R = !l;
        x76[] x76VarArr = this.H;
        byte b = 0;
        byte b2 = 1;
        TextView textView = this.T;
        if (l) {
            ViewPropertyAnimator duration = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            q33 q33Var = q33.h;
            duration.setInterpolator(q33Var).setListener(new wsa(this, (byte) 2)).setListener(new wsa(this, b2)).start();
            x76VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(q33Var).start();
        } else {
            xk xkVar2 = xk.b;
            textView.setText(oxa.B1(md6.V(null, null, 2131749529, oxa.f1(xkVar == xkVar2, "⭐️ " + ((Object) oxa.P0(wkVar.q(), 1.0f, ',')), xkVar == xkVar2 ? 1.3f : 0.9f, null)), xkVar == xkVar2));
            qwc qwcVar = this.g0[0];
            textView.setBackground(eve.Z(pm.M(12.0f), im2.f(0.25f, qwcVar.edge_color | (-16777216), qwcVar.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.o0 = true;
            ViewPropertyAnimator duration2 = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            q33 q33Var2 = q33.h;
            duration2.setInterpolator(q33Var2).setListener(new wsa(this, b)).start();
            x76VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(q33Var2).start();
        }
        boolean z = this.R;
        zz8[] zz8VarArr = this.M;
        if (z) {
            zz8VarArr[2].a(R.drawable.filled_gift_sell_off, md6.M0(2131750312, null), true);
        } else {
            zz8VarArr[2].a(R.drawable.filled_gift_sell_on, md6.M0(2131750326, null), true);
        }
        zz8VarArr[2].setOnClickListener(this.d0);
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
        zz8 zz8Var = this.M[1];
        if (z) {
            i = R.drawable.filled_card_remove;
            i2 = 2131742445;
        } else {
            i = R.drawable.filled_card_add;
            i2 = 2131742453;
        }
        zz8Var.a(i, md6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        this.M[1].setAlpha(z ? 1.0f : 0.5f);
    }

    public void setWearPreview(TLObject tLObject) {
        String H;
        String str;
        if (tLObject instanceof w8d) {
            str = hif.r((w8d) tLObject);
            H = md6.M0(2131747358, null);
        } else {
            if (!(tLObject instanceof jlb)) {
                return;
            }
            jlb jlbVar = (jlb) tLObject;
            String str2 = jlbVar.title;
            boolean V = lc2.V(jlbVar);
            int i = jlbVar.participants_count;
            H = V ? i > 1 ? md6.H(',', "Subscribers", i) : md6.M0(2131751313, null) : i > 1 ? md6.H(',', "Members", i) : md6.M0(2131754872, null).toLowerCase();
            str = str2;
        }
        md0 md0Var = new md0((ave) null);
        md0Var.n(tLObject);
        this.P.h(tLObject, md0Var);
        this.r[2].setText(str);
        this.H[2].setText(H);
        n();
        d(this.f0);
    }

    public void k(int i) {
    }
}
