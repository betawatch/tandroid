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
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class y2b extends FrameLayout {
    public final xpc[] A0;
    public final an[] B0;
    public int C0;
    public float D0;
    public float E0;
    public ValueAnimator F0;
    public final RectF G0;
    public final kd6[] H;
    public d8b H0;
    public final LinearLayout.LayoutParams[] I;
    public final int[] I0;
    public final h35[] J;
    public final int[] J0;
    public final TextPaint K;
    public final int[] K0;
    public final oje L;
    public final y69[] M;
    public final y69 N;
    public final FrameLayout O;
    public final cg0 P;
    public final b2b Q;
    public boolean R;
    public boolean S;
    public final TextView T;
    public final ImageView U;
    public final ImageView V;
    public final ImageView W;
    public final wie a;
    public boolean a0;
    public final FrameLayout b;
    public Boolean b0;
    public final r2b c;
    public final View.OnClickListener c0;
    public final cg0[] d;
    public final View.OnClickListener d0;
    public final tpc[] e;
    public final View.OnClickListener e0;
    public final LinearLayout[] f;
    public e2b f0;
    public final rpc[] g0;
    public final FrameLayout.LayoutParams[] h;
    public fg0 h0;
    public fg0 i0;
    public fg0 j0;
    public boolean k0;
    public CharSequence l0;
    public boolean m0;
    public final q45 n;
    public boolean n0;
    public boolean o0;
    public float p0;
    public float q0;
    public final kd6[] r;
    public float r0;
    public final kd6 s;
    public ValueAnimator s0;
    public final zya t0;
    public final Paint[] u0;
    public final RadialGradient[] v0;
    public final TextView w;
    public final Matrix[] w0;
    public int x;
    public RadialGradient x0;
    public final FrameLayout y;
    public final Matrix y0;
    public final Paint z0;

    public y2b(Context context, wie wieVar, Runnable runnable, View.OnClickListener onClickListener, hza hzaVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
        super(context);
        float f;
        float f2;
        float f3;
        int i;
        this.d = new cg0[5];
        this.e = new tpc[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new kd6[5];
        this.H = new kd6[5];
        this.I = new LinearLayout.LayoutParams[5];
        this.J = new h35[5];
        this.f0 = new e2b(0, 0);
        this.g0 = new rpc[3];
        this.t0 = new zya((Object) this, (byte) 8);
        this.u0 = new Paint[3];
        this.v0 = new RadialGradient[3];
        this.w0 = new Matrix[3];
        this.y0 = new Matrix();
        int i2 = 1;
        this.z0 = new Paint(1);
        this.A0 = new xpc[2];
        this.B0 = new an[2];
        int i3 = 0;
        while (true) {
            Paint[] paintArr = this.u0;
            if (i3 >= paintArr.length) {
                break;
            }
            paintArr[i3] = new Paint(1);
            i3++;
        }
        int i4 = 0;
        while (true) {
            an[] anVarArr = this.B0;
            f = 28.0f;
            if (i4 >= anVarArr.length) {
                break;
            }
            anVarArr[i4] = new an(nm.M(28.0f), this);
            i4++;
        }
        this.E0 = 1.0f;
        this.G0 = new RectF();
        this.I0 = new int[12];
        this.J0 = new int[12];
        this.K0 = new int[12];
        this.a = wieVar;
        this.c0 = onClickListener4;
        this.d0 = onClickListener5;
        this.e0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i5 = 0;
        while (true) {
            cg0[] cg0VarArr = this.d;
            f2 = f;
            float f4 = 0.0f;
            if (i5 >= cg0VarArr.length) {
                break;
            }
            cg0VarArr[i5] = new az4(context, (byte) 1);
            this.d[i5].setLayerNum(6660);
            if (i5 > 0) {
                this.d[i5].getImageReceiver().v1 = (short) 1;
            }
            this.b.addView(this.d[i5], nqh.e(-1, -1, yv7.D1));
            cg0 cg0Var = this.d[i5];
            if (i5 == 0) {
                f4 = 1.0f;
            }
            cg0Var.setAlpha(f4);
            i5++;
            f = f2;
        }
        kd6 kd6Var = new kd6(context, null);
        this.s = kd6Var;
        kd6Var.setTextSize(1, 12.0f);
        kd6Var.setGravity(17);
        cke.X(kd6Var, aje.A6, wieVar);
        cke.G(kd6Var, aje.Rc, wieVar);
        kd6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new u2b(this, (byte) 0));
        cxh.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setLinkTextColor(-1);
        textView.setPadding(nm.M(7.0f), 0, nm.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.T = textView2;
        textView2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(nm.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        cxh.a(textView2);
        oje ojeVar = new oje((byte) 19, context, this);
        this.L = ojeVar;
        ojeVar.setOrientation(0);
        this.M = new y69[3];
        int i6 = 0;
        while (true) {
            y69[] y69VarArr = this.M;
            if (i6 >= y69VarArr.length) {
                break;
            }
            y69VarArr[i6] = new y69(context);
            if (i6 == 0) {
                i = i2;
                this.M[i6].a(R.drawable.filled_gift_send, ki6.M0(2131750313, null), false);
                this.M[i6].setOnClickListener(onClickListener2);
            } else if (i6 == i2) {
                i = i2;
                this.M[i6].a(R.drawable.filled_crown_on, ki6.M0(2131750305, null), false);
                this.M[i6].setOnClickListener(onClickListener3);
            } else if (i6 != 2) {
                i = i2;
            } else {
                i = i2;
                this.M[i6].a(R.drawable.filled_share, ki6.M0(2131750318, null), false);
                this.M[i6].setOnClickListener(onClickListener4);
            }
            this.M[i6].setBackground(aje.X(0, 285212671, 16, 16));
            cxh.b(this.M[i6], 0.075f, 1.5f);
            oje ojeVar2 = this.L;
            y69[] y69VarArr2 = this.M;
            ojeVar2.addView(y69VarArr2[i6], nqh.q(0, 56, 1.0f, yv7.D1, 0, 0, i6 != y69VarArr2.length + (-1) ? 11 : 0, 0));
            i6++;
            i2 = i;
        }
        y69 y69Var = new y69(context);
        this.N = y69Var;
        y69Var.a(R.drawable.filled_card_color, ki6.M0(2131742551, null), false);
        y69Var.setBackground(aje.X(0, 285212671, 16, 16));
        cxh.b(y69Var, 0.075f, 1.5f);
        y69Var.setVisibility(8);
        this.L.addView(y69Var, i2, nqh.q(0, 56, 1.0f, yv7.D1, 0, 0, 11, 0));
        this.y = new FrameLayout(context);
        int i7 = 0;
        while (true) {
            LinearLayout[] linearLayoutArr = this.f;
            if (i7 >= linearLayoutArr.length) {
                break;
            }
            linearLayoutArr[i7] = new LinearLayout(context);
            this.f[i7].setOrientation(1);
            if (i7 == 2) {
                FrameLayout frameLayout = new FrameLayout(context);
                this.O = frameLayout;
                this.f[i7].addView(frameLayout, nqh.r(-1, yv7.Z1, yv7.D1));
                cg0 cg0Var2 = new cg0(context);
                this.P = cg0Var2;
                cg0Var2.setRoundRadius(nm.M(41.0f));
                frameLayout.addView(cg0Var2, nqh.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i7] = new kd6(context, null);
                this.r[i7].setTextColor(-1);
                this.r[i7].setTextSize(1, 20.0f);
                this.r[i7].setTypeface(nm.o());
                this.r[i7].setSingleLine();
                kd6 kd6Var2 = this.r[i7];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                kd6Var2.setEllipsize(truncateAt);
                this.r[i7].setGravity(17);
                frameLayout.addView(this.r[i7], nqh.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.H[i7] = new kd6(context, null);
                this.H[i7].setTextColor(aje.u0(aje.d5, wieVar));
                this.H[i7].setTextSize(1, 14.0f);
                cke.G(this.H[i7], aje.Rc, wieVar);
                this.H[i7].setLineSpacing(nm.M(2.0f), 1.0f);
                this.H[i7].setDisablePaddingsOffsetY(true);
                this.H[i7].setSingleLine();
                this.H[i7].setGravity(17);
                this.H[i7].setEllipsize(truncateAt);
                frameLayout.addView(this.H[i7], nqh.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i7 == 4) {
                b2b b2bVar = new b2b(context, wieVar);
                this.Q = b2bVar;
                this.f[i7].addView(b2bVar, nqh.o(-1, -2));
                View view = this.f[i7];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = nqh.d(-1, -2.0f, yv7.D1, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i7] = d;
                addView(view, d);
                i7++;
            } else {
                this.r[i7] = new kd6(context, null);
                kd6[] kd6VarArr = this.r;
                if (i7 == 3) {
                    kd6VarArr[i7].setTextColor(-1);
                } else {
                    kd6VarArr[i7].setTextColor(aje.u0(aje.d5, wieVar));
                }
                this.r[i7].setTextSize(1, 20.0f);
                this.r[i7].setTypeface(nm.o());
                this.r[i7].setGravity(17);
                this.f[i7].addView(this.r[i7], nqh.t(-1, -2, 17, 24, i7 == 3 ? 10 : 0, 24, 0));
                if (i7 == 0) {
                    this.f[i7].addView(this.s, nqh.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i7].addView(this.w, nqh.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.H[i7] = new kd6(context, null);
                    kd6[] kd6VarArr2 = this.H;
                    if (i7 == 3) {
                        kd6VarArr2[i7].setTextColor(aje.q1(0.75f, -1));
                    } else {
                        kd6VarArr2[i7].setTextColor(aje.u0(aje.d5, wieVar));
                    }
                    this.H[i7].setTextSize(1, 14.0f);
                    this.H[i7].setGravity(17);
                    cke.G(this.H[i7], aje.Rc, wieVar);
                    this.H[i7].setLineSpacing(nm.M(2.0f), 1.0f);
                    this.H[i7].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.H[i7], nqh.e(-2, -2, 17));
                    this.y.addView(this.T, nqh.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout = this.f[i7];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.I;
                    LinearLayout.LayoutParams t = nqh.t(-1, -2, 17, 24, 0, 24, i7 == 3 ? 6 : 0);
                    layoutParamsArr2[i7] = t;
                    linearLayout.addView(frameLayout2, t);
                } else {
                    this.H[i7] = new kd6(context, null);
                    kd6[] kd6VarArr3 = this.H;
                    if (i7 == 3) {
                        kd6VarArr3[i7].setTextColor(aje.q1(0.75f, -1));
                    } else {
                        kd6VarArr3[i7].setTextColor(aje.u0(aje.d5, wieVar));
                    }
                    this.H[i7].setTextSize(1, 14.0f);
                    this.H[i7].setGravity(17);
                    cke.G(this.H[i7], aje.Rc, wieVar);
                    this.H[i7].setLineSpacing(nm.M(2.0f), 1.0f);
                    this.H[i7].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout2 = this.f[i7];
                    kd6 kd6Var3 = this.H[i7];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.I;
                    LinearLayout.LayoutParams t2 = nqh.t(-1, -2, 17, 24, 0, 24, i7 == 3 ? 6 : 0);
                    layoutParamsArr3[i7] = t2;
                    linearLayout2.addView(kd6Var3, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.I[i7];
                if (i7 == 3) {
                    f3 = 6.0f;
                } else {
                    f3 = (i7 == 1 ? 7.33f : this.g0[0] == null ? 9.0f : 5.66f) - 4.0f;
                }
                layoutParams.topMargin = nm.M(f3);
                this.J[i7] = new h35(context);
                this.J[i7].setVisibility(8);
                this.J[i7].setPadding(nm.M(30.0f), nm.M(2.0f), nm.M(30.0f), nm.M(2.0f));
                if (i7 == 0) {
                    this.K = this.J[i7].getTextPaint();
                }
                this.f[i7].addView(this.J[i7], nqh.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i7 == 0) {
                this.f[i7].addView(this.L, nqh.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i7];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            ViewGroup.LayoutParams d2 = nqh.d(-1, -2.0f, yv7.D1, 16.0f, i7 == 2 ? 32.0f : 170.0f, 16.0f, 0.0f);
            layoutParamsArr4[i7] = d2;
            addView(view2, d2);
            i7++;
        }
        addView(this.b, nqh.d(yv7.p2, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        r2b r2bVar = new r2b(context);
        this.c = r2bVar;
        addView(r2bVar, nqh.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setBackground(aje.I(nm.M(f2), 620756991));
        imageView.setImageResource(R.drawable.msg_close);
        cxh.a(imageView);
        addView(imageView, nqh.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new jo3(runnable, (byte) 11));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.V = imageView2;
        imageView2.setImageResource(R.drawable.filled_forge);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(aje.d0(553648127, 1, -1));
        cxh.a(imageView2);
        if (hzaVar != null) {
            addView(imageView2, nqh.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(hzaVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.W = imageView3;
        imageView3.setContentDescription(ki6.M0(2131754874, null));
        imageView3.setImageResource(R.drawable.media_more);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(aje.d0(553648127, 1, -1));
        cxh.a(imageView3);
        addView(imageView3, nqh.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        q45 q45Var = new q45(context);
        this.n = q45Var;
        q45Var.b(ki6.M0(2131749616, null), true);
        t45 t45Var = q45Var.a;
        if (t45Var.w == null) {
            d8b d8bVar = new d8b(2, 12);
            t45Var.w = d8bVar;
            d8bVar.h = 5.0f;
        }
        t45Var.g();
        q45Var.setScaleX(1.2f);
        q45Var.setScaleY(1.2f);
        addView(q45Var, nqh.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        q45Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new v2b(this, (byte) 1));
        this.F0.addListener(new w2b(this, (byte) 4));
        this.F0.setDuration(320L);
        this.F0.setInterpolator(h63.g);
        this.F0.start();
    }

    public final int b(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.C0;
        float f5 = this.D0;
        RadialGradient[] radialGradientArr = this.v0;
        rpc[] rpcVarArr = this.g0;
        Matrix[] matrixArr = this.w0;
        Paint[] paintArr = this.u0;
        int i2 = 0;
        if (i != 0) {
            if (f5 < 1.0f && rpcVarArr[1] != null) {
                paintArr[1].setAlpha((int) (this.f0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                rpc rpcVar = rpcVarArr[1];
                i2 = ro2.l(ro2.p(ro2.f(0.25f, rpcVar.edge_color | (-16777216), rpcVar.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
            }
            if (this.D0 <= 0.0f || rpcVarArr[2] == null) {
                return i2;
            }
            paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f * this.D0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            rpc rpcVar2 = rpcVarArr[2];
            return ro2.l(ro2.p(ro2.f(0.25f, rpcVar2.edge_color | (-16777216), rpcVar2.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        if (f5 > 0.0f && rpcVarArr[2] != null) {
            paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            rpc rpcVar3 = rpcVarArr[2];
            i2 = ro2.l(ro2.p(ro2.f(0.25f, rpcVar3.edge_color | (-16777216), rpcVar3.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
        }
        if (this.D0 >= 1.0f || rpcVarArr[1] == null) {
            return i2;
        }
        paintArr[1].setAlpha((int) ((1.0f - this.D0) * this.f0.a(1) * 255.0f));
        matrixArr[1].reset();
        matrixArr[1].postTranslate(f, f2);
        radialGradientArr[1].setLocalMatrix(matrixArr[1]);
        canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
        rpc rpcVar4 = rpcVarArr[1];
        return ro2.l(ro2.p(ro2.f(0.25f, rpcVar4.edge_color | (-16777216), rpcVar4.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f, f2);
        rpc[] rpcVarArr = this.g0;
        rpc rpcVar = rpcVarArr[1];
        int i = rpcVar == null ? 0 : rpcVar.pattern_color | (-16777216);
        rpc rpcVar2 = rpcVarArr[2];
        int f5 = ro2.f(this.D0, i, rpcVar2 != null ? rpcVar2.pattern_color | (-16777216) : 0);
        an[] anVarArr = this.B0;
        anVarArr[1].k(Integer.valueOf(f5));
        xya.a(canvas, 0, anVarArr[1], f3, f4, this.f0.a(1), this.E0);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0322  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(e2b e2bVar) {
        View[] viewArr;
        float f;
        kd6[] kd6VarArr;
        float a;
        int i;
        boolean z;
        this.f0 = e2bVar;
        int i2 = 0;
        while (true) {
            viewArr = this.f;
            if (i2 >= viewArr.length) {
                break;
            }
            float a2 = e2bVar.a(i2);
            viewArr[i2].setAlpha(a2);
            viewArr[i2].setVisibility(a2 > 0.0f ? 0 : 4);
            i2++;
        }
        rpc[] rpcVarArr = this.g0;
        float max = Math.max(rpcVarArr[0] != null ? e2bVar.a(2) : 0.0f, rpcVarArr[1] != null ? e2bVar.a(1) : 0.0f);
        ImageView imageView = this.U;
        imageView.setAlpha(max);
        imageView.setVisibility(((rpcVarArr[0] == null || e2bVar.b != 2) && (rpcVarArr[1] == null || e2bVar.b != 1)) ? 8 : 0);
        boolean z2 = rpcVarArr[0] != null || this.a0;
        float a3 = e2bVar.a(0);
        byte b = e2bVar.b;
        float X1 = nm.X1(false, z2, a3);
        ImageView imageView2 = this.W;
        imageView2.setAlpha(X1);
        imageView2.setVisibility((z2 && b == 0) ? 0 : 8);
        boolean z3 = rpcVarArr[0] != null;
        Boolean bool = this.b0;
        int i3 = -1;
        wie wieVar = this.a;
        if (bool == null || bool.booleanValue() != z3) {
            this.b0 = Boolean.valueOf(z3);
            if (z3) {
                imageView2.clearColorFilter();
                imageView2.setBackground(aje.d0(553648127, 1, -1));
            } else {
                cke.s(imageView2, aje.D5, wieVar, PorterDuff.Mode.SRC_IN);
                int i4 = aje.c6;
                wu9 d0 = aje.d0(aje.u0(i4, wieVar), 1, -1);
                yje M = cke.M(i4);
                imageView2.setBackground(d0);
                cke.j(imageView2, d0, null, M, wieVar);
            }
        }
        if (this.o0) {
            f = 1.0f;
        } else {
            float X12 = nm.X1(false, this.R, e2bVar.a(0));
            TextView textView = this.T;
            textView.setAlpha(X12);
            f = 1.0f;
            textView.setScaleX(nm.V1(0.4f, this.R ? 1.0f : 0.4f, e2bVar.a(0)));
            textView.setScaleY(nm.V1(0.4f, this.R ? 1.0f : 0.4f, e2bVar.a(0)));
            textView.setVisibility(!this.R ? 8 : b == 0 ? 0 : 4);
        }
        int u0 = aje.u0(aje.d5, wieVar);
        int i5 = 0;
        while (true) {
            kd6VarArr = this.H;
            if (i5 >= 2) {
                break;
            }
            this.r[i5].setTextColor(rpcVarArr[Math.min(1, i5)] == null ? u0 : i3);
            kd6 kd6Var = kd6VarArr[i5];
            if (i5 == 0 || i5 == 2) {
                rpc rpcVar = rpcVarArr[i5];
                i = rpcVar == null ? u0 : rpcVar.text_color | (-16777216);
            } else {
                rpc rpcVar2 = rpcVarArr[1];
                int i6 = rpcVar2 == null ? u0 : rpcVar2.text_color | (-16777216);
                rpc rpcVar3 = rpcVarArr[2];
                i = ro2.f(this.D0, i6, rpcVar3 == null ? u0 : rpcVar3.text_color | (-16777216));
            }
            kd6Var.setTextColor(i);
            rpc rpcVar4 = rpcVarArr[i5];
            FrameLayout.LayoutParams[] layoutParamsArr = this.h;
            if (rpcVar4 != null) {
                z = (nm.M(184.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == nm.M(18.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, nm.M(18.0f));
                    layoutParamsArr[i5].topMargin = nm.M(184.0f);
                }
            } else {
                z = (nm.M(170.0f) == layoutParamsArr[i5].topMargin && viewArr[i5].getPaddingBottom() == nm.M(3.0f)) ? false : true;
                if (z) {
                    viewArr[i5].setPadding(0, 0, 0, nm.M(3.0f));
                    layoutParamsArr[i5].topMargin = nm.M(170.0f);
                }
            }
            LinearLayout.LayoutParams[] layoutParamsArr2 = this.I;
            layoutParamsArr2[i5].topMargin = nm.M((i5 == 1 ? 7.33f : rpcVarArr[0] == null ? 9.0f : 5.66f) - 4.0f);
            if (z) {
                viewArr[i5].setLayoutParams(layoutParamsArr[i5]);
                if (i5 == 0) {
                    this.y.setLayoutParams(layoutParamsArr2[i5]);
                } else {
                    kd6VarArr[i5].setLayoutParams(layoutParamsArr2[i5]);
                }
            }
            i5++;
            i3 = -1;
        }
        int M2 = nm.M(24.0f);
        rpc rpcVar5 = rpcVarArr[0];
        this.w.setBackground(aje.Z(M2, rpcVar5 == null ? 553648127 : ro2.f(0.25f, rpcVar5.edge_color | (-16777216), rpcVar5.pattern_color | (-16777216))));
        kd6 kd6Var2 = kd6VarArr[2];
        rpc rpcVar6 = rpcVarArr[0];
        if (rpcVar6 != null) {
            u0 = rpcVar6.text_color | (-16777216);
        }
        kd6Var2.setTextColor(u0);
        cg0[] cg0VarArr = this.d;
        cg0 cg0Var = cg0VarArr[0];
        e2b e2bVar2 = this.f0;
        cg0Var.setAlpha(Math.max((e2bVar2.b(0) && e2bVar2.b(2)) ? f : Math.max(e2bVar2.a(0), e2bVar2.a(2)), this.f0.a(3)));
        cg0VarArr[1].setAlpha((f - this.D0) * e2bVar.a(1));
        cg0VarArr[2].setAlpha(e2bVar.a(1) * this.D0);
        float f2 = this.S ? 0.9f : f;
        float V1 = nm.V1(f2, this.r0, e2bVar.a(2));
        FrameLayout frameLayout = this.b;
        frameLayout.setScaleX(V1);
        frameLayout.setScaleY(nm.V1(f2, this.r0, e2bVar.a(2)));
        frameLayout.setTranslationX(e2bVar.a(2) * this.p0);
        frameLayout.setTranslationY((e2bVar.a(2) * this.q0) + (e2bVar.a(1) * nm.M(16.0f)));
        View view = viewArr[2];
        byte b2 = e2bVar.a;
        if (b2 != 2) {
            b = b2;
        } else if (b == 2) {
            a = 0.0f;
            view.setTranslationY(a);
            int i7 = (this.k0 || !this.f0.b(0)) ? 8 : 0;
            q45 q45Var = this.n;
            q45Var.setVisibility(i7);
            q45Var.setAlpha(this.f0.a(0));
            int i8 = e2bVar.a(4) <= 0.0f ? 8 : 0;
            b2b b2bVar = this.Q;
            b2bVar.setVisibility(i8);
            b2bVar.setAlpha(e2bVar.a(4));
            invalidate();
        }
        a = (f - e2bVar.a(2)) * (-(viewArr[b].getMeasuredHeight() - viewArr[2].getMeasuredHeight()));
        view.setTranslationY(a);
        if (this.k0) {
        }
        q45 q45Var2 = this.n;
        q45Var2.setVisibility(i7);
        q45Var2.setAlpha(this.f0.a(0));
        if (e2bVar.a(4) <= 0.0f) {
        }
        b2b b2bVar2 = this.Q;
        b2bVar2.setVisibility(i8);
        b2bVar2.setAlpha(e2bVar.a(4));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        rpc[] rpcVarArr;
        float f;
        float f2;
        float f3;
        int[] iArr;
        int[] iArr2;
        y2b y2bVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        r2b r2bVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = nm.M(80.0f) + nm.Y1(this.f0.a(1), nm.M(8.0f), nm.M(24.0f));
        e2b e2bVar = this.f0;
        float max = ((e2bVar.b(0) && e2bVar.b(2)) || (e2bVar.b(2) && e2bVar.b(3)) || (e2bVar.b(3) && e2bVar.b(0))) ? 1.0f : Math.max(e2bVar.a(0), Math.max(e2bVar.a(2), e2bVar.a(3)));
        rpc[] rpcVarArr2 = this.g0;
        if (max <= 0.0f || rpcVarArr2[0] == null) {
            rpcVarArr = rpcVarArr2;
        } else {
            if (this.x0 == null || this.f0.a(2) < 1.0f) {
                Paint[] paintArr = this.u0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.w0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, M);
                this.v0[0].setLocalMatrix(matrixArr[0]);
                rpcVarArr = rpcVarArr2;
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paintArr[0]);
            } else {
                rpcVarArr = rpcVarArr2;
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
        rpc rpcVar = rpcVarArr[0];
        int[] iArr4 = this.K0;
        int[] iArr5 = this.J0;
        int[] iArr6 = this.I0;
        if (rpcVar != null) {
            int i2 = 0;
            while (i2 < iArr6.length) {
                rpc rpcVar2 = rpcVarArr[0];
                iArr5[i2] = rpcVar2.text_color | (-16777216);
                iArr6[i2] = ro2.f(0.25f, rpcVar2.edge_color | (-16777216), rpcVar2.pattern_color | (-16777216));
                iArr4[i2] = rpcVarArr[0].pattern_color | (-16777216);
                i2++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        r2b r2bVar2 = this.c;
        if (r2bVar2.s == null && r2bVar2.w == null && r2bVar2.x == null) {
            y2bVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            r2bVar = r2bVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            l2b l2bVar = r2bVar2.s;
            float f10 = r2bVar2.y;
            int[] iArr7 = this.J0;
            int[] iArr8 = this.I0;
            int[] iArr9 = this.K0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            y2bVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            r2bVar2.a(canvas2, l2bVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            r2bVar2.a(canvas2, r2bVar2.w, r2bVar2.H, width2, realHeight, iArr7, iArr8, iArr9);
            r2bVar2.a(canvas2, r2bVar2.x, r2bVar2.I, width2, realHeight, iArr7, iArr8, iArr9);
            r2bVar = r2bVar2;
            y2bVar.invalidate();
        }
        if (max > 0.0f && rpcVarArr[0] != null) {
            int i3 = iArr3[iArr3.length / 2];
            e2b e2bVar2 = y2bVar.f0;
            float max2 = (e2bVar2.b(0) && e2bVar2.b(3)) ? 1.0f : Math.max(e2bVar2.a(0), e2bVar2.a(3));
            an[] anVarArr = y2bVar.B0;
            if (max2 > f7) {
                canvas2.save();
                canvas2.translate(f4, f3);
                anVarArr[0].k(Integer.valueOf(i3));
                float f11 = realHeight;
                xya.a(canvas, 0, anVarArr[0], y2bVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (y2bVar.f0.a(2) > f7) {
                canvas.save();
                anVarArr[0].k(Integer.valueOf(i3));
                float f12 = realHeight;
                RectF rectF = nm.P;
                LinearLayout[] linearLayoutArr = y2bVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = y2bVar.O;
                float x2 = frameLayout.getX() + x;
                cg0 cg0Var = y2bVar.P;
                rectF.set(cg0Var.getX() + x2, cg0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), cg0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + cg0Var.getWidth(), cg0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + cg0Var.getHeight());
                xya.c(canvas, anVarArr[0], y2bVar.getWidth(), f12 * 0.7f, 1.0f, rectF, y2bVar.f0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i4 = 0;
            while (true) {
                y69[] y69VarArr = y2bVar.M;
                if (i4 > y69VarArr.length) {
                    break;
                }
                y69 y69Var = i4 < y69VarArr.length ? y69VarArr[i4] : y2bVar.N;
                int[] iArr10 = iArr2;
                if (aje.G1(y69Var.getBackground(), iArr10[Utilities.j(Math.round((((y69Var.getWidth() / f8) + y69Var.getX()) / y2bVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    y69Var.invalidate();
                }
                i4++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i5 = iArr11[iArr11.length / 2];
            int i6 = iArr12[iArr12.length / 2];
            TextView textView = y2bVar.w;
            if (textView != null && y2bVar.x != i5) {
                y2bVar.x = i5;
                textView.setTextColor(i5);
                aje.G1(textView.getBackground(), i6, false);
            }
            if (r2bVar.s != null || r2bVar.w != null || r2bVar.x != null) {
                y2bVar.H[0].setTextColor(i5);
            }
            if (y2bVar.f0.a(2) > f7) {
                if (y2bVar.H0 == null) {
                    y2bVar.H0 = new d8b(i, 12);
                }
                FrameLayout frameLayout2 = y2bVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = y2bVar.G0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                y2bVar.H0.g(rectF2);
                y2bVar.H0.d();
                y2bVar.H0.a(canvas2, aje.q1(y2bVar.f0.a(2), -1));
                y2bVar.invalidate();
            }
        }
        if (y2bVar.f0.a(1) > f7) {
            y2bVar.c(f4, f3, y2bVar.getWidth(), y2bVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, rpc rpcVar) {
        if (rpcVar == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, nm.M(200.0f), new int[]{rpcVar.center_color | (-16777216), rpcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.v0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, nm.M(168.0f), new int[]{rpcVar.center_color | (-16777216), rpcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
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
    public final void f(TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3) {
        int i;
        int i2;
        uk resellAmount;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        this.R = false;
        boolean z6 = z || z2;
        boolean z7 = starGift instanceof TL_stars.TL_starGiftUnique;
        oje ojeVar = this.L;
        kd6[] kd6VarArr = this.H;
        rpc[] rpcVarArr = this.g0;
        if (z7) {
            rpcVarArr[0] = (rpc) o5b.i(starGift.attributes, rpc.class);
            g(0, (xpc) o5b.i(starGift.attributes, xpc.class), false);
            kd6VarArr[0].setTextSize(1, 13.0f);
            ojeVar.setVisibility(z6 ? 0 : 8);
            y69[] y69VarArr = this.M;
            y69VarArr[2].setVisibility(0);
            if (z6) {
                y69 y69Var = y69VarArr[1];
                if (z3) {
                    i3 = R.drawable.filled_crown_off;
                    i4 = 2131750302;
                } else {
                    i3 = R.drawable.filled_crown_on;
                    i4 = 2131750305;
                }
                y69Var.a(i3, ki6.M0(i4, null), false);
            }
            CharSequence charSequence = this.l0;
            float f = 1.0f;
            TextView textView = this.T;
            if (charSequence != null) {
                this.R = true;
                textView.setText(charSequence);
                int M = nm.M(12.0f);
                rpc rpcVar = rpcVarArr[0];
                textView.setBackground(aje.Z(M, ro2.f(0.25f, rpcVar.edge_color | (-16777216), rpcVar.pattern_color | (-16777216))));
                textView.setOnClickListener(null);
                textView.setStateListAnimator(null);
            } else if (starGift.resell_amount != null && !c3b.D1(b6f.w0, starGift)) {
                this.R = true;
                boolean p = d28.p(starGift);
                vk vkVar = vk.b;
                if (p && starGift.fixed_sale) {
                    resellAmount = starGift.getResellAmount(vkVar);
                } else {
                    resellAmount = starGift.getResellAmount(starGift.resale_ton_only ? vkVar : vk.a);
                }
                vk vkVar2 = resellAmount.a;
                i = 2;
                boolean z8 = false;
                textView.setText(s7b.B1(ki6.V(null, null, 2131749529, s7b.f1(vkVar2 == vkVar, "⭐️ " + ((Object) s7b.P0(resellAmount.q(), 1.0f, ',')), resellAmount.a == vkVar ? 1.3f : 1.13f, null)), vkVar2 == vkVar));
                rpc rpcVar2 = rpcVarArr[0];
                textView.setBackground(aje.Z(nm.M(12.0f), ro2.f(0.25f, rpcVar2.edge_color | (-16777216), rpcVar2.pattern_color | (-16777216))));
                if (c3b.F1(b6f.w0, fj3.n(starGift.owner_id))) {
                    textView.setOnClickListener(new u2b(this, (byte) 1));
                    cxh.a(textView);
                    z4 = z8;
                } else {
                    textView.setOnClickListener(null);
                    textView.setStateListAnimator(null);
                    z4 = z8;
                }
                this.n0 = z;
                m();
                y69 y69Var2 = y69VarArr[1];
                if (!z && !z2) {
                    f = 0.5f;
                }
                y69Var2.setAlpha(f);
                if (z) {
                    boolean z9 = z4;
                    y69VarArr[i].a(R.drawable.filled_share, ki6.M0(2131750318, null), z9);
                    y69VarArr[i].setOnClickListener(this.c0);
                    z5 = z9;
                } else {
                    ArrayList<TL_stars.StarsAmount> arrayList = starGift.resell_amount;
                    View.OnClickListener onClickListener = this.d0;
                    if (arrayList != null) {
                        boolean z10 = z4;
                        y69VarArr[i].a(R.drawable.filled_gift_sell_off, ki6.M0(2131750312, null), z10);
                        y69VarArr[i].setOnClickListener(onClickListener);
                        z5 = z10;
                    } else {
                        boolean z11 = z4;
                        y69VarArr[i].a(R.drawable.filled_gift_sell_on, ki6.M0(2131750326, null), z11);
                        y69VarArr[i].setOnClickListener(onClickListener);
                        z5 = z11;
                    }
                }
                this.k0 = starGift.crafted;
                this.n.a.e(rpcVarArr[z5 ? 1 : 0], z5, true);
                i2 = z5;
            }
            z4 = false;
            i = 2;
            this.n0 = z;
            m();
            y69 y69Var22 = y69VarArr[1];
            if (!z) {
                f = 0.5f;
            }
            y69Var22.setAlpha(f);
            if (z) {
            }
            this.k0 = starGift.crafted;
            this.n.a.e(rpcVarArr[z5 ? 1 : 0], z5, true);
            i2 = z5;
        } else {
            i = 2;
            i2 = 0;
            rpcVarArr[0] = null;
            kd6VarArr[0].setTextSize(1, 14.0f);
            this.k0 = false;
            ojeVar.setVisibility(8);
        }
        e(i2, rpcVarArr[i2]);
        cg0[] cg0VarArr = this.d;
        s7b.n1(cg0VarArr[i2].getImageReceiver(), starGift, yv7.p2);
        if (this.S) {
            cg0VarArr[i2].getImageReceiver().L(i);
        }
        this.e[i2] = (tpc) o5b.i(starGift.attributes, tpc.class);
        d(this.f0);
    }

    public final void g(int i, xpc xpcVar, boolean z) {
        if (xpcVar != null) {
            xpc[] xpcVarArr = this.A0;
            if (xpcVarArr[i] != xpcVar) {
                xpcVarArr[i] = xpcVar;
                this.B0[i].i(xpcVar.document, z);
            }
        }
    }

    public int getFinalHeight() {
        int M;
        int measuredHeight;
        boolean d = this.f0.d(0);
        rpc[] rpcVarArr = this.g0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            return linearLayoutArr[0].getMeasuredHeight() + nm.M(160.0f) + nm.M(rpcVarArr[0] != null ? 24.0f : 10.0f);
        }
        if (this.f0.d(1)) {
            return linearLayoutArr[1].getMeasuredHeight() + nm.M(160.0f) + nm.M(rpcVarArr[1] != null ? 24.0f : 10.0f);
        }
        if (this.f0.d(2)) {
            M = nm.M(64.0f);
            measuredHeight = linearLayoutArr[2].getMeasuredHeight();
        } else {
            if (!this.f0.d(3)) {
                if (!this.f0.d(4)) {
                    return 0;
                }
                b2b b2bVar = this.Q;
                return b2bVar.getMeasuredHeight() > 0 ? b2bVar.getMeasuredHeight() : nm.M(550.0f);
            }
            M = nm.M(160.0f);
            measuredHeight = linearLayoutArr[3].getMeasuredHeight();
        }
        return measuredHeight + M;
    }

    public float getRealHeight() {
        rpc[] rpcVarArr = this.g0;
        int M = nm.M(160.0f) + nm.M(rpcVarArr[0] != null ? 24.0f : 10.0f);
        LinearLayout[] linearLayoutArr = this.f;
        return (this.f0.a(4) * (this.Q.getMeasuredHeight() > 0 ? r1.getMeasuredHeight() : nm.M(550.0f))) + (this.f0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + nm.M(160.0f) + nm.M(rpcVarArr[0] != null ? 24.0f : 10.0f))) + (this.f0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + nm.M(64.0f))) + (this.f0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + nm.M(160.0f) + nm.M(rpcVarArr[1] != null ? 24.0f : 10.0f))) + (this.f0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M)) + 0.0f;
    }

    public rpc getUpgradeBackdropAttribute() {
        float f = this.D0;
        rpc[] rpcVarArr = this.g0;
        return f > 0.5f ? rpcVarArr[2] : rpcVarArr[1];
    }

    public cg0 getUpgradeImageView() {
        float f = this.D0;
        cg0[] cg0VarArr = this.d;
        return f > 0.5f ? cg0VarArr[2] : cg0VarArr[1];
    }

    public tpc getUpgradeImageViewAttribute() {
        float f = this.D0;
        tpc[] tpcVarArr = this.e;
        return f > 0.5f ? tpcVarArr[2] : tpcVarArr[1];
    }

    public xpc getUpgradePatternAttribute() {
        return this.A0[1];
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, TLObject tLObject, Spannable spannable) {
        h35 h35Var;
        this.r[i].setText(charSequence);
        FrameLayout frameLayout = this.y;
        kd6[] kd6VarArr = this.H;
        kd6 kd6Var = this.s;
        TextView textView = this.w;
        if (i == 0) {
            if (!TextUtils.isEmpty(spannableStringBuilder)) {
                textView.setText(spannableStringBuilder);
                textView.setVisibility(0);
                kd6Var.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    kd6VarArr[i].setVisibility(8);
                }
            } else if (!TextUtils.isEmpty(spannableStringBuilder2)) {
                kd6Var.setText(spannableStringBuilder2);
                kd6Var.setVisibility(0);
                textView.setVisibility(8);
                if (i == 0) {
                    frameLayout.setVisibility(8);
                } else {
                    kd6VarArr[i].setVisibility(8);
                }
            }
            h35[] h35VarArr = this.J;
            h35Var = h35VarArr[i];
            if (h35Var == null) {
                h35Var.setVisibility(TextUtils.isEmpty(spannable) ? 8 : 0);
                h35VarArr[i].setUser(tLObject);
                h35VarArr[i].setMessage(spannable);
                return;
            }
            return;
        }
        kd6VarArr[i].setText(charSequence2);
        if (i == 0) {
            frameLayout.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        } else {
            kd6VarArr[i].setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        }
        kd6Var.setVisibility(8);
        textView.setVisibility(8);
        h35[] h35VarArr2 = this.J;
        h35Var = h35VarArr2[i];
        if (h35Var == null) {
        }
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        oje ojeVar = this.L;
        ojeVar.setVisibility(0);
        y69[] y69VarArr = this.M;
        y69VarArr[0].setAlpha(1.0f);
        y69VarArr[0].a(R.drawable.filled_gift_send, ki6.M0(2131750313, null), false);
        y69VarArr[0].setOnClickListener(onClickListener);
        int i = onClickListener2 != null ? 0 : 8;
        y69 y69Var = this.N;
        y69Var.setVisibility(i);
        y69Var.setOnClickListener(onClickListener2);
        y69VarArr[1].a(R.drawable.filled_crown_on, ki6.M0(2131750305, null), false);
        y69VarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) y69VarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        y69VarArr[2].setVisibility(8);
        ojeVar.requestLayout();
    }

    public final void l() {
        kd6[] kd6VarArr;
        rpc[] rpcVarArr;
        kd6 kd6Var;
        int i;
        kd6[] kd6VarArr2 = this.r;
        if (kd6VarArr2 == null || (kd6VarArr = this.H) == null || (rpcVarArr = this.g0) == null) {
            return;
        }
        int u0 = aje.u0(aje.d5, this.a);
        for (int i2 = 0; i2 < 2; i2++) {
            kd6 kd6Var2 = kd6VarArr2[i2];
            if (kd6Var2 != null && kd6VarArr[i2] != null) {
                kd6Var2.setTextColor(rpcVarArr[Math.min(1, i2)] == null ? u0 : -1);
                kd6 kd6Var3 = kd6VarArr[i2];
                if (i2 == 0 || i2 == 2) {
                    rpc rpcVar = rpcVarArr[i2];
                    i = rpcVar == null ? u0 : (-16777216) | rpcVar.text_color;
                } else {
                    rpc rpcVar2 = rpcVarArr[1];
                    int i3 = rpcVar2 == null ? u0 : rpcVar2.text_color | (-16777216);
                    rpc rpcVar3 = rpcVarArr[2];
                    i = ro2.f(this.D0, i3, rpcVar3 == null ? u0 : rpcVar3.text_color | (-16777216));
                }
                kd6Var3.setTextColor(i);
            }
        }
        if (kd6VarArr.length <= 2 || (kd6Var = kd6VarArr[2]) == null) {
            return;
        }
        rpc rpcVar4 = rpcVarArr[0];
        if (rpcVar4 != null) {
            u0 = rpcVar4.text_color | (-16777216);
        }
        kd6Var.setTextColor(u0);
    }

    public final void m() {
        boolean z = this.n0;
        y69[] y69VarArr = this.M;
        if (z || this.m0) {
            y69VarArr[0].setAlpha(1.0f);
            y69VarArr[0].a(R.drawable.filled_gift_send, ki6.M0(2131750313, null), false);
            return;
        }
        y69VarArr[0].setAlpha(0.5f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
        spannableStringBuilder.setSpan(new so2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ki6.M0(2131750313, null));
        y69VarArr[0].a(R.drawable.filled_gift_send, spannableStringBuilder, false);
    }

    public final void n() {
        this.r0 = nm.O(33.33f) / nm.O(160.0f);
        float f = -this.b.getLeft();
        kd6[] kd6VarArr = this.r;
        this.p0 = ((((Math.min(kd6VarArr[2].getPaint().measureText(kd6VarArr[2].getText().toString()), kd6VarArr[2].getWidth()) + kd6VarArr[2].getWidth()) / 2.0f) + (kd6VarArr[2].getX() + f)) + nm.M(24.0f)) - (nm.M(126.67f) / 2.0f);
        this.q0 = (nm.M(124.0f) + (-r0.getTop())) - (nm.M(126.67f) / 2.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        an[] anVarArr = this.B0;
        anVarArr[0].a();
        anVarArr[1].a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        an[] anVarArr = this.B0;
        anVarArr[0].b();
        anVarArr[1].b();
        nm.r(this.t0);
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

    public void setPreviewAttributes(cza czaVar) {
        e2b e2bVar = this.f0;
        if (e2bVar != null && e2bVar.b == 1 && isAttachedToWindow()) {
            nm.r(this.t0);
            ValueAnimator valueAnimator = this.s0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.s0 = null;
            }
            int i = 1 - this.C0;
            this.C0 = i;
            cg0[] cg0VarArr = this.d;
            pa9 x = cg0VarArr[2 - i].getImageReceiver().x();
            pa9 x2 = cg0VarArr[this.C0 + 1].getImageReceiver().x();
            if (x2 != null && x != null) {
                x2.P(false, x.p());
            }
            int i2 = this.C0 + 1;
            rpc rpcVar = czaVar.a;
            this.g0[i2] = rpcVar;
            e(i2, rpcVar);
            g(1, czaVar.b, true);
            int i3 = this.C0 + 1;
            tpc tpcVar = czaVar.c;
            tpc[] tpcVarArr = this.e;
            tpcVarArr[i3] = tpcVar;
            s7b.m1(cg0VarArr[i3].getImageReceiver(), tpcVarArr[this.C0 + 1].document, yv7.p2);
            a();
            float f = this.C0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.s0 = ofFloat;
            ofFloat.addUpdateListener(new v2b(this, (byte) 0));
            this.s0.addListener(new w2b(this, (byte) 3));
            this.s0.setDuration(320L);
            this.s0.setInterpolator(h63.h);
            this.s0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<fpc> arrayList) {
        this.h0 = new fg0(o5b.j(arrayList, tpc.class));
        this.i0 = new fg0(o5b.j(arrayList, xpc.class));
        this.j0 = new fg0(o5b.j(arrayList, rpc.class));
        this.H[1].setTextSize(1, 14.0f);
        this.L.setVisibility(8);
        this.D0 = 0.0f;
        this.C0 = 0;
        g(1, (xpc) this.i0.e(), true);
        tpc tpcVar = (tpc) this.h0.e();
        tpc[] tpcVarArr = this.e;
        tpcVarArr[1] = tpcVar;
        cg0[] cg0VarArr = this.d;
        s7b.m1(cg0VarArr[1].getImageReceiver(), tpcVarArr[1].document, yv7.p2);
        rpc rpcVar = (rpc) this.j0.e();
        this.g0[1] = rpcVar;
        e(1, rpcVar);
        tpcVarArr[2] = (tpc) this.h0.f;
        s7b.m1(cg0VarArr[2].getImageReceiver(), tpcVarArr[2].document, yv7.p2);
        zya zyaVar = this.t0;
        nm.r(zyaVar);
        nm.i3(zyaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(uk ukVar) {
        boolean l = ukVar.l();
        vk vkVar = ukVar.a;
        this.R = !l;
        kd6[] kd6VarArr = this.H;
        TextView textView = this.T;
        if (l) {
            ViewPropertyAnimator duration = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            h63 h63Var = h63.h;
            duration.setInterpolator(h63Var).setListener(new w2b(this, (byte) 2)).setListener(new w2b(this, (byte) 1)).start();
            kd6VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(h63Var).start();
        } else {
            vk vkVar2 = vk.b;
            textView.setText(s7b.B1(ki6.V(null, null, 2131749529, s7b.f1(vkVar == vkVar2, "⭐️ " + ((Object) s7b.P0(ukVar.q(), 1.0f, ',')), vkVar == vkVar2 ? 1.3f : 0.9f, null)), vkVar == vkVar2));
            rpc rpcVar = this.g0[0];
            textView.setBackground(aje.Z(nm.M(12.0f), ro2.f(0.25f, rpcVar.edge_color | (-16777216), rpcVar.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.o0 = true;
            ViewPropertyAnimator duration2 = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            h63 h63Var2 = h63.h;
            duration2.setInterpolator(h63Var2).setListener(new w2b(this, (byte) 0)).start();
            kd6VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(h63Var2).start();
        }
        boolean z = this.R;
        y69[] y69VarArr = this.M;
        if (z) {
            y69VarArr[2].a(R.drawable.filled_gift_sell_off, ki6.M0(2131750312, null), true);
        } else {
            y69VarArr[2].a(R.drawable.filled_gift_sell_on, ki6.M0(2131750326, null), true);
        }
        y69VarArr[2].setOnClickListener(this.d0);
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
        y69 y69Var = this.M[1];
        if (z) {
            i = R.drawable.filled_card_remove;
            i2 = 2131742544;
        } else {
            i = R.drawable.filled_card_add;
            i2 = 2131742552;
        }
        y69Var.a(i, ki6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        this.M[1].setAlpha(z ? 1.0f : 0.5f);
    }

    public void setWearPreview(TLObject tLObject) {
        String H;
        String str;
        if (tLObject instanceof qzc) {
            str = n6f.r((qzc) tLObject);
            H = ki6.M0(2131747391, null);
        } else {
            if (!(tLObject instanceof tub)) {
                return;
            }
            tub tubVar = (tub) tLObject;
            String str2 = tubVar.title;
            boolean V = pe2.V(tubVar);
            int i = tubVar.participants_count;
            H = V ? i > 1 ? ki6.H(',', "Subscribers", i) : ki6.M0(2131751313, null) : i > 1 ? ki6.H(',', "Members", i) : ki6.M0(2131754872, null).toLowerCase();
            str = str2;
        }
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.n(tLObject);
        this.P.g(tLObject, sd0Var);
        this.r[2].setText(str);
        this.H[2].setText(H);
        n();
        d(this.f0);
    }

    public void k(int i) {
    }
}
