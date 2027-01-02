// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class x51 implements q8 {
    public tre A;
    public StaticLayout B;
    public boolean C;
    public boolean D;
    public int E;
    public final un F;
    public qg2 G;
    public w51 H;
    public int I;
    public int J;
    public int K;
    public tre L;
    public StaticLayout M;
    public float N;
    public boolean O;
    public yz4 P;
    public boolean Q;
    public ColorMatrixColorFilter R;
    public CornerPathEffect S;
    private Path T;
    public tre U;
    private final Path V;
    public hta W;
    public int X;
    public RadialProgressView Y;
    public float Z;
    public final b82 a;
    public ec6 a0;
    public final Paint b = new Paint(1);
    public boolean b0;
    public final int c;
    public boolean c0;
    public final ave d;
    public boolean d0;
    public final ImageReceiver e;
    public wna e0;
    public final TextPaint f;
    public boolean f0;
    public final TextPaint g;
    public final TextPaint h;
    public n57 i;
    public boolean j;
    public float k;
    public float l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public final RectF s;
    public final RectF t;
    public float u;
    public float v;
    public float w;
    public float x;
    public StaticLayout y;
    public Paint z;

    public x51(b82 b82Var, int i, ave aveVar) {
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.g = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.h = textPaint3;
        this.s = new RectF();
        this.t = new RectF();
        this.C = false;
        this.D = false;
        this.O = true;
        this.V = new Path();
        this.a = b82Var;
        this.c = i;
        this.d = aveVar;
        this.e = b82Var.getPhotoImage();
        this.F = new un(b82Var, 0L, 320L, q33.h);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, b82Var.getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, b82Var.getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, b82Var.getResources().getDisplayMetrics()));
    }

    public static float H(StaticLayout staticLayout) {
        float f = 0.0f;
        for (int i = 0; i < staticLayout.getLineCount(); i++) {
            float ceil = (int) Math.ceil(staticLayout.getLineWidth(i));
            if (ceil > f) {
                f = ceil;
            }
        }
        return f;
    }

    public boolean A() {
        return this.j;
    }

    public boolean B() {
        return !this.j;
    }

    public boolean C() {
        return this instanceof du7;
    }

    public boolean D() {
        return false;
    }

    public boolean E(float f, float f2) {
        return false;
    }

    public boolean F(n57 n57Var) {
        return n57Var.D == 31;
    }

    public boolean G() {
        return false;
    }

    public abstract void I(n57 n57Var, ml1 ml1Var);

    public boolean J(float f, float f2, MotionEvent motionEvent) {
        return false;
    }

    public void K(n57 n57Var, ml1 ml1Var) {
        jp5 jp5Var;
        if (ml1Var == null) {
            return;
        }
        if (n57Var.D == 21 && (jp5Var = (jp5) rd7.w1(this.c).t4.get(n57Var.k.local_id)) != null && jp5Var.a0 != 1.0f) {
            jp5Var.a();
            return;
        }
        b82 b82Var = this.a;
        ml1Var.u(b82Var);
        b82Var.playSoundEffect(0);
    }

    public boolean L() {
        return !(this instanceof du7);
    }

    public final void M(boolean z) {
        b82 b82Var = this.a;
        View view = b82Var.H0;
        this.d0 = z;
        view.setPressed(z);
        b82Var.getBounce().c(z);
    }

    public final void N(cwc cwcVar) {
        yz4 yz4Var = this.P;
        if (yz4Var == null) {
            yz4Var = new yz4(this.d, this.a, false);
            this.P = yz4Var;
        }
        yz4Var.d((qwc) nva.i(cwcVar.attributes, qwc.class));
        this.P.e((wwc) nva.i(cwcVar.attributes, wwc.class));
    }

    public final void O(n57 n57Var, dsb dsbVar, Object obj) {
        ImageReceiver imageReceiver = this.e;
        imageReceiver.y0 = true;
        aeb e = iuh.e(dsbVar, eve.U6, 0.3f, null);
        imageReceiver.L(0);
        vo5 b = vo5.b(dsbVar);
        Locale locale = Locale.US;
        this.e.b0(b, dja.j(n57Var.m1, "160_160_nr_messageId="), e, "tgs", obj, 1);
    }

    public abstract void P(n57 n57Var, boolean z);

    public final void Q(float f, float f2, float f3) {
        this.u = f;
        this.v = f2;
        this.x = f3;
        this.w = f3;
        this.e.g0(this.k + f, this.l + f2, f3, f3);
    }

    public final void R(boolean z) {
        hta htaVar = this.W;
        if (htaVar == null || z == htaVar.g) {
            return;
        }
        htaVar.g = z;
        if (z) {
            htaVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.W.n.size(); i++) {
            gta gtaVar = (gta) this.W.n.get(i);
            gtaVar.a = (System.currentTimeMillis() - this.W.Q) + gtaVar.a;
        }
        this.a.invalidate();
    }

    public boolean S() {
        return false;
    }

    public void T(n57 n57Var) {
        if (n57Var.D == 31) {
            this.n = Math.min(this.n, pm.M(192.0f));
            this.o = pm.M(78.0f);
        }
    }

    public boolean U(Drawable drawable) {
        return drawable == this.a0;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x055f  */
    @Override // q8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        int i;
        float f;
        float f2;
        float f3;
        int i2;
        TextPaint textPaint;
        float f4;
        float M;
        float M2;
        float M3;
        float f5;
        StaticLayout staticLayout;
        float M4;
        int i3;
        b82 b82Var;
        float f6;
        boolean z;
        RectF rectF;
        StaticLayout staticLayout2;
        boolean z2;
        float i4;
        w51 w51Var;
        tre treVar;
        tre treVar2;
        Paint paint;
        Canvas canvas2 = canvas;
        n57 n57Var = this.i;
        if (n57Var != null) {
            float e = this.F.e(!this.D);
            d(this.s);
            float f7 = -(this.j ? pm.M(4.0f) : pm.M(12.0f));
            int i5 = this.o;
            int M5 = this.n - pm.M(106.0f);
            this.o = M5;
            boolean z3 = this.j;
            b82 b82Var2 = this.a;
            if (!z3) {
                i = 1;
                f = 2.0f;
                f2 = 10.0f;
                f3 = 1.0f;
                if (n57Var.D == 25) {
                    i5 = (int) (M5 * (pm.S1() ? 1.0f : 1.2f));
                    Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - pm.M(22.0f), i5);
                } else if (n57Var.F4()) {
                    Q((r3 - i5) / 2.0f, (this.n * 0.075f) + f7 + pm.M(2.0f), i5);
                } else {
                    int i6 = n57Var.D;
                    i2 = this.o;
                    if (i6 == 30) {
                        i5 = (int) (i2 * 1.1f);
                        a9c a9cVar = n57Var.k;
                        if (a9cVar == null || (a9cVar.action instanceof ccc)) {
                            Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - pm.M(12.0f), i5);
                        } else {
                            Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - pm.M(22.0f), i5);
                        }
                    } else {
                        Q((r2 - i2) / 2.0f, ((this.n * 0.075f) + f7) - pm.M(4.0f), i2);
                        i5 = i2;
                    }
                }
                textPaint = (TextPaint) b82Var2.P("paintChatActionText");
                TextPaint textPaint2 = this.g;
                if (textPaint != null) {
                }
                if (this.P == null) {
                }
                f4 = 14.0f;
                q(canvas2, n57Var);
                r(canvas2, n57Var);
                if (!G()) {
                }
                if (this.j) {
                }
                if (A()) {
                }
                canvas2.save();
                canvas2.translate(M, M2);
                if (this.y == null) {
                }
                f5 = M3;
                canvas2.restore();
                staticLayout = this.y;
                int i7 = TLObject.FLAG_28;
                if (staticLayout != null) {
                    float j = treVar2.j() + pm.M(12.0f);
                    float x = op1.x(this.n - pm.M(16.0f), j, f, M);
                    float height = M2 + this.y.getHeight() + pm.M(f4);
                    paint = this.z;
                    if (paint == null) {
                    }
                    paint.setColor(!eve.I.o() ? 285212671 : 268435456);
                    RectF rectF2 = pm.P;
                    rectF2.set(x, height - pm.M(8.0f), j + x, pm.M(8.0f) + height);
                    canvas2.drawRoundRect(rectF2, pm.M(8.0f), pm.M(8.0f), this.z);
                    this.A.c(x + pm.M(6.0f), height, 1.0f, -855638017, canvas2);
                    f5 += pm.M(24.0f);
                }
                M4 = f5 + pm.M(4.0f);
                if (n57Var.D == 18) {
                }
                canvas2.save();
                canvas2.translate(M, M4);
                if (p(canvas2, n57Var, M, M4)) {
                }
                i3 = 2;
                b82Var = b82Var2;
                f6 = 8.0f;
                z = false;
                canvas2.restore();
                b82Var.c0(this.k, this.l);
                float a = b82Var.getBounce().a(0.02f);
                canvas2.save();
                rectF = this.t;
                canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
                staticLayout2 = this.M;
                ave aveVar = this.d;
                if (staticLayout2 != null) {
                }
                z2 = n57Var.q;
                float f8 = this.Z;
                if (z2) {
                }
                i4 = Utilities.i(f8, 1.0f, 0.0f);
                this.Z = i4;
                if (i4 != 0.0f) {
                }
                if (this.Z != 1.0f) {
                    canvas2.save();
                    float f9 = 1.0f - this.Z;
                    canvas2.scale(f9, f9, rectF.centerX(), rectF.centerY());
                    canvas2.translate(!G() ? 0.0f : pm.M(f6), rectF.top + pm.M(7.0f));
                    canvas2.translate(((this.n - pm.M(16.0f)) - this.M.getWidth()) / 2.0f, 0.0f);
                    this.M.draw(canvas2);
                    canvas2.restore();
                }
                if (n57Var.r) {
                }
                if (this.a0 == null) {
                }
                ec6 ec6Var = this.a0;
                ec6Var.c = -1L;
                ec6Var.e(rectF);
                this.a0.j(16.0f);
                this.a0.draw(canvas2);
                canvas2.restore();
                if (this.T != null) {
                    return;
                } else {
                    return;
                }
            }
            i5 = t(n57Var);
            float f10 = (this.n - i5) / 2.0f;
            float M6 = pm.M(16.0f);
            f2 = 10.0f;
            RectF rectF3 = b82Var2.L0.F;
            f3 = 1.0f;
            float f11 = this.k + f10;
            i = 1;
            float f12 = this.l + M6;
            f = 2.0f;
            float f13 = i5;
            rectF3.set(f11, f12, f11 + f13, f13 + f12);
            if (C()) {
                f10 += pm.M(10.0f);
                M6 += pm.M(10.0f);
                i5 -= pm.M(20.0f);
            }
            Q(v() + f10, M6, Math.max(0, i5));
            if (C()) {
                i2 = pm.M(20.0f) + i5;
                i5 = i2;
            }
            textPaint = (TextPaint) b82Var2.P("paintChatActionText");
            TextPaint textPaint22 = this.g;
            if (textPaint != null) {
                TextPaint textPaint3 = this.f;
                if (textPaint3.getColor() != textPaint.getColor()) {
                    textPaint3.setColor(textPaint.getColor());
                }
                TextPaint textPaint4 = this.h;
                if (textPaint4.getColor() != textPaint.getColor()) {
                    textPaint4.setColor(textPaint.getColor());
                    textPaint4.linkColor = textPaint.getColor();
                }
                if (textPaint22.getColor() != textPaint.getColor()) {
                    textPaint22.setColor(textPaint.getColor());
                    textPaint22.linkColor = textPaint.getColor();
                }
            }
            if (this.P == null && A()) {
                f4 = 14.0f;
                this.P.setBounds((int) (this.u - pm.M(13.33f)), (int) (this.v - pm.M(14.0f)), (int) (this.u + this.w + pm.M(13.33f)), (int) (this.v + this.x + pm.M(14.0f)));
                this.P.draw(canvas2);
            } else {
                f4 = 14.0f;
            }
            q(canvas2, n57Var);
            r(canvas2, n57Var);
            M = !G() ? 0.0f : pm.M(8.0f);
            if (this.j) {
                M2 = pm.M(4.0f) + (this.n * 0.075f) + f7 + this.o;
                if (n57Var.F4()) {
                    M2 += pm.M(12.0f);
                } else if (n57Var.D == 30) {
                    M2 -= pm.M(3.66f);
                }
            } else {
                int M7 = pm.M(16.0f);
                if (i5 > 0) {
                    M7 = (M7 << 1) + i5;
                }
                M2 = M7;
            }
            if (A()) {
                M2 -= pm.M(3.66f);
            }
            canvas2.save();
            canvas2.translate(M, M2);
            if (this.y == null) {
                canvas2.save();
                canvas2.translate(((this.n - pm.M(16.0f)) - this.y.getWidth()) / f, 0.0f);
                this.y.draw(canvas2);
                canvas2.restore();
                float height2 = this.y.getHeight() + M2;
                if (this.B != null) {
                    canvas2.save();
                    canvas2.translate(((this.n - pm.M(16.0f)) - this.B.getWidth()) / f, pm.M(4.0f) + this.y.getHeight());
                    this.B.draw(canvas2);
                    canvas2.restore();
                    height2 += pm.M(f2) + this.B.getHeight();
                }
                M3 = height2 + pm.M(n57Var.D == 25 ? 6.0f : 0.0f);
            } else {
                M3 = M2 - pm.M(4.0f);
            }
            f5 = M3;
            canvas2.restore();
            staticLayout = this.y;
            int i72 = TLObject.FLAG_28;
            if (staticLayout != null && (treVar2 = this.A) != null) {
                float j2 = treVar2.j() + pm.M(12.0f);
                float x2 = op1.x(this.n - pm.M(16.0f), j2, f, M);
                float height3 = M2 + this.y.getHeight() + pm.M(f4);
                paint = this.z;
                if (paint == null) {
                    paint = new Paint(i);
                    this.z = paint;
                }
                paint.setColor(!eve.I.o() ? 285212671 : 268435456);
                RectF rectF22 = pm.P;
                rectF22.set(x2, height3 - pm.M(8.0f), j2 + x2, pm.M(8.0f) + height3);
                canvas2.drawRoundRect(rectF22, pm.M(8.0f), pm.M(8.0f), this.z);
                this.A.c(x2 + pm.M(6.0f), height3, 1.0f, -855638017, canvas2);
                f5 += pm.M(24.0f);
            }
            M4 = f5 + pm.M(4.0f);
            if (n57Var.D == 18) {
                M4 += pm.M(2.0f);
            }
            canvas2.save();
            canvas2.translate(M, M4);
            if (!p(canvas2, n57Var, M, M4) || (w51Var = this.H) == null) {
                i3 = 2;
                b82Var = b82Var2;
                f6 = 8.0f;
                z = false;
            } else {
                float height4 = w51Var.d.getHeight();
                if (e < f3) {
                    height4 = pm.V1(this.E, height4, e);
                    RectF rectF4 = pm.P;
                    rectF4.set(0.0f, -pm.M(20.0f), b82Var2.getWidth(), height4);
                    canvas2.saveLayerAlpha(rectF4, jq7.d4, 31);
                } else {
                    canvas2.save();
                }
                canvas2.translate(((this.n - pm.M(16.0f)) - this.H.d.getWidth()) / 2.0f, 0.0f);
                this.H.a = (((this.n - pm.M(16.0f)) - this.H.d.getWidth()) / 2.0f) + M;
                w51 w51Var2 = this.H;
                w51Var2.b = M4;
                int color = w51Var2.e.getColor();
                w51 w51Var3 = this.H;
                f6 = 8.0f;
                float f14 = height4;
                wna.g(b82Var2, false, color, 0, w51Var3.g, 1, w51Var3.d, w51Var3.f, canvas, false);
                w51 w51Var4 = this.H;
                StaticLayout staticLayout3 = w51Var4.d;
                ln lnVar = w51Var4.h;
                ColorFilter J = b82Var2.J(textPaint22.getColor());
                b82Var = b82Var2;
                pn.drawAnimatedEmojis(canvas, staticLayout3, lnVar, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, J);
                canvas2 = canvas;
                if (e >= f3 || this.L == null) {
                    z = false;
                    i3 = 2;
                } else {
                    canvas2.save();
                    if (this.G == null) {
                        this.G = new qg2((byte) 21);
                    }
                    canvas2.translate((-((this.n - pm.M(16.0f)) - this.H.d.getWidth())) / 2.0f, 0.0f);
                    RectF rectF5 = pm.P;
                    rectF5.set((this.I - this.L.c) + pm.M(8.0f), (this.J - this.K) - pm.M(6.0f), pm.M(6.0f) + this.I, this.J);
                    qg2 qg2Var = this.G;
                    float f15 = f3 - e;
                    Paint[] paintArr = (Paint[]) qg2Var.b;
                    z = false;
                    if (paintArr[0] == null) {
                        Paint paint2 = new Paint(1);
                        paintArr[0] = paint2;
                        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    paintArr[0].setShader((LinearGradient) qg2Var.c);
                    paintArr[0].setAlpha((int) (255.0f * f15));
                    canvas2.drawRect(rectF5, paintArr[0]);
                    rectF5.set((this.I - this.L.c) - pm.M(16.0f), (this.J - this.K) - pm.M(6.0f), (this.I - this.L.c) + pm.M(8.0f), this.J);
                    i3 = 2;
                    this.G.l(canvas2, rectF5, 2, f15);
                    rectF5.set(0.0f, f14 - pm.M(12.0f), b82Var.getWidth(), f14);
                    this.G.l(canvas2, rectF5, 3, (f3 - f15) * f15 * 4.0f);
                    canvas2.restore();
                }
                canvas2.restore();
                if (e < f3 && (treVar = this.L) != null) {
                    treVar.c((this.I - treVar.c) + pm.M(5.0f), (this.J - (this.K / 2.0f)) - pm.M(f3), f3 - e, this.H.e.getColor(), canvas2);
                }
            }
            canvas2.restore();
            b82Var.c0(this.k, this.l);
            float a2 = b82Var.getBounce().a(0.02f);
            canvas2.save();
            rectF = this.t;
            canvas2.scale(a2, a2, rectF.centerX(), rectF.centerY());
            staticLayout2 = this.M;
            ave aveVar2 = this.d;
            if (staticLayout2 != null) {
                canvas2.drawRoundRect(rectF, pm.M(15.0f), pm.M(15.0f), b82Var.N(f3, i3));
                Paint dimPaint = b82Var.getDimPaint();
                if (dimPaint != null) {
                    canvas2.drawRoundRect(rectF, pm.M(15.0f), pm.M(15.0f), dimPaint);
                }
                if (A()) {
                    if (aveVar2 != null ? aveVar2.a() : eve.I.o()) {
                        i72 = 620756991;
                    }
                    Paint paint3 = this.b;
                    paint3.setColor(i72);
                    canvas2.drawRoundRect(rectF, pm.M(15.0f), pm.M(15.0f), paint3);
                }
                if (B()) {
                    this.V.rewind();
                    this.V.addRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), Path.Direction.CW);
                    canvas2.save();
                    canvas2.clipPath(this.V);
                    if (this.W == null) {
                        hta htaVar = new hta(10);
                        this.W = htaVar;
                        htaVar.N = 100;
                        htaVar.I = z;
                        htaVar.L = true;
                        htaVar.G = z;
                        htaVar.J = true;
                        htaVar.H = true;
                        htaVar.r = (byte) 1;
                        htaVar.w = 0.98f;
                        htaVar.v = 0.98f;
                        htaVar.u = 0.98f;
                        htaVar.g = z;
                        htaVar.o = 0.0f;
                        htaVar.x = (short) 750;
                        htaVar.y = (short) 750;
                        htaVar.c();
                        this.W.a.set(rectF);
                        this.W.b.set(rectF);
                        this.W.f();
                    }
                    hta htaVar2 = this.W;
                    htaVar2.d(canvas2);
                    if (!htaVar2.g) {
                        b82Var.invalidate();
                    }
                    canvas2.restore();
                } else {
                    b82Var.invalidate();
                }
            }
            z2 = n57Var.q;
            float f82 = this.Z;
            if (z2) {
                if (f82 != 0.0f) {
                    f82 -= 0.10666667f;
                    this.Z = f82;
                }
            } else if (f82 != 1.0f) {
                f82 += 0.10666667f;
                this.Z = f82;
            }
            i4 = Utilities.i(f82, 1.0f, 0.0f);
            this.Z = i4;
            if (i4 != 0.0f) {
                if (this.Y == null) {
                    this.Y = new RadialProgressView(b82Var.getContext(), null);
                }
                int M8 = pm.M(16.0f);
                canvas2.save();
                float f16 = this.Z;
                canvas2.scale(f16, f16, rectF.centerX(), rectF.centerY());
                this.Y.setSize(M8);
                this.Y.setProgressColor(eve.v0(null, eve.Tc, z));
                this.Y.a(canvas2, rectF.centerX(), rectF.centerY());
                canvas2.restore();
            }
            if (this.Z != 1.0f && this.M != null) {
                canvas2.save();
                float f92 = 1.0f - this.Z;
                canvas2.scale(f92, f92, rectF.centerX(), rectF.centerY());
                canvas2.translate(!G() ? 0.0f : pm.M(f6), rectF.top + pm.M(7.0f));
                canvas2.translate(((this.n - pm.M(16.0f)) - this.M.getWidth()) / 2.0f, 0.0f);
                this.M.draw(canvas2);
                canvas2.restore();
            }
            if (!n57Var.r || D()) {
                if (this.a0 == null) {
                    ec6 ec6Var2 = new ec6(aveVar2);
                    this.a0 = ec6Var2;
                    ec6Var2.setCallback(b82Var);
                    ec6 ec6Var3 = this.a0;
                    ec6Var3.t = 2.0f;
                    ec6Var3.D = true;
                    ec6Var3.g(eve.q1(0.08f, -1), eve.q1(0.2f, -1), eve.q1(0.2f, -1), eve.q1(0.7f, -1));
                    this.a0.x.setStrokeWidth(pm.M(1.0f));
                }
                ec6 ec6Var4 = this.a0;
                ec6Var4.c = -1L;
                ec6Var4.e(rectF);
                this.a0.j(16.0f);
                this.a0.draw(canvas2);
            } else {
                ec6 ec6Var5 = this.a0;
                if (ec6Var5 != null) {
                    ec6Var5.e(rectF);
                    this.a0.j(16.0f);
                    this.a0.a();
                    this.a0.draw(canvas2);
                    if (this.a0.c()) {
                        this.a0.b = -1L;
                    }
                }
            }
            canvas2.restore();
            if (this.T != null || this.U == null) {
                return;
            }
            float M9 = pm.M(2.0f) + (this.n - pm.M(65.0f));
            float f17 = -pm.M(2.0f);
            b82Var.c0(this.k + M9, this.l + f17);
            Paint N = b82Var.N(1.0f, 1);
            canvas2.save();
            canvas2.translate(M9, f17);
            ColorFilter colorFilter = N.getColorFilter();
            PathEffect pathEffect = N.getPathEffect();
            boolean a3 = aveVar2 != null ? aveVar2.a() : eve.I.o();
            ColorMatrixColorFilter colorMatrixColorFilter = this.R;
            if (colorMatrixColorFilter == null || this.Q != a3) {
                ColorMatrix colorMatrix = new ColorMatrix();
                pm.h(colorMatrix, a3 ? 0.1f : -0.08f);
                pm.i(colorMatrix, a3 ? 0.15f : 0.1f);
                ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                this.R = colorMatrixColorFilter2;
                this.Q = a3;
                colorMatrixColorFilter = colorMatrixColorFilter2;
            }
            N.setColorFilter(colorMatrixColorFilter);
            N.setPathEffect(this.S);
            canvas2.drawPath(this.T, N);
            N.setColorFilter(colorFilter);
            N.setPathEffect(pathEffect);
            canvas2.rotate(45.0f, pm.M(40.43f), pm.M(24.56f));
            this.U.c(pm.M(40.43f) - (this.U.c / 2.0f), pm.M(26.0f), 1.0f, -1, canvas2);
            canvas.restore();
        }
    }

    @Override // q8
    public final void c() {
        w51 w51Var = this.H;
        if (w51Var != null) {
            pn.release(w51Var.i.a, w51Var.h);
        }
        R(true);
    }

    @Override // q8
    public final void d(RectF rectF) {
        w51 w51Var;
        rectF.set(0.0f, 0.0f, this.n, getHeight());
        n57 n57Var = this.i;
        if (n57Var != null && n57Var.D == 18 && !this.D && (w51Var = this.H) != null && this.E > 0) {
            rectF.bottom -= (1.0f - this.F.e(!this.D)) * (w51Var.d.getHeight() - this.E);
        }
        this.s.set(rectF);
    }

    @Override // q8
    public final float f(int i) {
        return i + pm.M(this.j ? 4.0f : 12.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
    
        if (r10.contains(r3, r4) != false) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [x51] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v61 */
    @Override // q8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        ?? r1;
        boolean z;
        n57 n57Var = this.i;
        byte b = 0;
        if (n57Var == null) {
            return false;
        }
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        b82 b82Var = this.a;
        ml1 delegate = b82Var.getDelegate();
        int action = motionEvent.getAction();
        ImageReceiver imageReceiver = this.e;
        RectF rectF = this.t;
        RectF rectF2 = this.s;
        if (action == 0) {
            if (delegate != null) {
                if (imageReceiver.G(this.k + x, this.l + y)) {
                    this.b0 = true;
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = z;
                if (E(x, y)) {
                    this.b0 = true;
                    z2 = true;
                }
                w51 w51Var = this.H;
                boolean z3 = z2;
                if (w51Var != null) {
                    z3 = z2;
                    if (this.D) {
                        RectF rectF3 = pm.P;
                        float f3 = w51Var.a;
                        rectF3.set(f3, w51Var.b, w51Var.d.getWidth() + f3, this.H.b + r13.d.getHeight());
                        z3 = z2;
                        if (rectF3.contains(x, y)) {
                            this.c0 = true;
                            z3 = true;
                        }
                    }
                }
                r1 = z3;
                if (this.M != null) {
                    r1 = z3;
                    if (!D()) {
                        if (!rectF.contains(x, y)) {
                            r1 = z3;
                            if (this.O) {
                                r1 = z3;
                            }
                        }
                        M(true);
                        r1 = 1;
                    }
                }
                if (r1 == 0 && m()) {
                    this.c0 = true;
                    r1 = 1;
                }
                if (r1 != 0) {
                    b82Var.s();
                }
            }
            r1 = 0;
        } else {
            if (motionEvent.getAction() != 2) {
                b82Var.m();
            }
            if (this.c0) {
                int action2 = motionEvent.getAction();
                if (action2 == 1) {
                    View view = b82Var.H0;
                    this.c0 = false;
                    view.setPressed(false);
                    b82Var.getBounce().c(false);
                    if (delegate != null && n57Var.C != null && m()) {
                        delegate.K(b82Var, n57Var.S1());
                    } else if (this.D && !this.C && this.H != null) {
                        s(pm.M(24.0f));
                        return true;
                    }
                } else if (action2 == 2) {
                    w51 w51Var2 = this.H;
                    if (w51Var2 == null || !this.D) {
                        this.c0 = false;
                    } else {
                        RectF rectF4 = pm.P;
                        float f4 = w51Var2.a;
                        rectF4.set(f4, w51Var2.b, w51Var2.d.getWidth() + f4, this.H.b + r9.d.getHeight());
                        if (!rectF4.contains(x, y)) {
                            this.c0 = false;
                        }
                    }
                    r1 = 1;
                } else if (action2 == 3) {
                    this.c0 = false;
                    b82Var.getBounce().c(false);
                }
            } else if (this.d0) {
                int action3 = motionEvent.getAction();
                if (action3 == 1) {
                    this.b0 = false;
                    M(false);
                    I(n57Var, delegate);
                } else if (action3 != 2) {
                    if (action3 == 3) {
                        this.b0 = false;
                        M(false);
                    }
                } else if (!rectF.contains(x, y) && !rectF2.contains(x, y)) {
                    M(false);
                }
            } else if (this.b0) {
                int action4 = motionEvent.getAction();
                if (action4 == 1) {
                    this.b0 = false;
                    if (this.D && !this.C && this.H != null) {
                        s(pm.M(16.0f));
                        return true;
                    }
                    K(n57Var, delegate);
                } else if (action4 != 2) {
                    if (action4 == 3) {
                        this.b0 = false;
                    }
                } else if (this.j) {
                    if (!rectF2.contains(x, y)) {
                        this.b0 = false;
                    }
                } else if (!imageReceiver.G(this.k + x, this.l + y)) {
                    this.b0 = false;
                }
            }
            r1 = 0;
        }
        if (r1 == 0 && (motionEvent.getAction() == 0 || (this.e0 != null && motionEvent.getAction() == 1))) {
            w51 w51Var3 = this.H;
            if (w51Var3 != null && !w51Var3.f.isEmpty() && !this.f0) {
                ArrayList arrayList = this.H.f;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    wna wnaVar = (wna) obj;
                    Rect bounds = wnaVar.getBounds();
                    w51 w51Var4 = this.H;
                    if (bounds.contains((int) (x - w51Var4.a), (int) (y - w51Var4.b))) {
                        if (motionEvent.getAction() == 0) {
                            this.e0 = wnaVar;
                        } else {
                            wna wnaVar2 = this.e0;
                            if (wnaVar == wnaVar2) {
                                this.f0 = true;
                                w51 w51Var5 = this.H;
                                wnaVar2.q = new v51(this, w51Var5, b);
                                this.e0.j((int) (x - w51Var5.a), (int) (y - w51Var5.b), (float) Math.sqrt(Math.pow(w51Var5.d.getHeight(), 2.0d) + Math.pow(w51Var5.d.getWidth(), 2.0d)), false);
                                b82Var.invalidate();
                            }
                        }
                        b = 1;
                    }
                }
            }
            r1 = b;
        }
        return r1 == 0 ? J(x, y, motionEvent) : r1;
    }

    @Override // q8
    public final float getHeight() {
        return this.j ? this.p : this.n + this.r;
    }

    @Override // q8
    public final float getWidth() {
        return this.n;
    }

    @Override // q8
    public final void h() {
        w51 w51Var = this.H;
        if (w51Var != null) {
            w51Var.h = pn.update(0, (View) w51Var.i.a, false, w51Var.h, w51Var.d);
        }
        R(false);
    }

    @Override // q8
    public boolean i() {
        return true;
    }

    @Override // q8
    public int j() {
        return this.j ? pm.M(6.0f) : pm.M(14.0f) - this.m;
    }

    @Override // q8
    public void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, pm.M(20.0f), pm.M(20.0f), paint);
    }

    public abstract void l(CharSequence charSequence);

    public boolean m() {
        return false;
    }

    public final void n(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        CharSequence charSequence4 = charSequence2;
        int x = i2 - (x() + pm.M(16.0f));
        if (charSequence != null) {
            float M = pm.M(z());
            TextPaint textPaint = this.f;
            textPaint.setTextSize(M);
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new wef(pm.o()), 0, valueOf.length(), 33);
            this.y = new StaticLayout(valueOf, textPaint, x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            this.y = null;
        }
        this.B = null;
        if (spannableStringBuilder != null) {
            tre treVar = new tre(spannableStringBuilder, 10.0f, null);
            this.A = treVar;
            treVar.a.linkColor = -1;
        } else {
            this.A = null;
        }
        float y = y();
        TextPaint textPaint2 = this.g;
        textPaint2.setTextSize(y);
        int a = a(x - pm.M(12.0f), charSequence4);
        w51 w51Var = this.H;
        if (charSequence4 == null) {
            if (w51Var != null) {
                pn.release(w51Var.i.a, w51Var.h);
                this.H = null;
            }
            this.D = false;
        } else {
            if (w51Var == null) {
                this.H = new w51(this);
            }
            try {
                charSequence4 = lw3.m(charSequence4, textPaint2.getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            this.H.a(a, textPaint2, charSequence4);
            if (!z || this.H.d.getLineCount() <= 3) {
                this.D = false;
                this.F.g(true, true);
                this.E = 0;
            } else {
                this.D = !this.C;
                this.E = this.H.d.getLineBottom(2);
                this.L = new tre(md6.M0(2131750143, null), textPaint2.getTextSize() / pm.p, pm.o());
                int lineBottom = this.H.d.getLineBottom(2);
                this.J = lineBottom;
                this.K = lineBottom - this.H.d.getLineTop(2);
                this.I = (int) this.H.d.getLineRight(2);
            }
            if (this.D) {
                int lineEnd = this.H.d.getLineEnd(2) - 1;
                w51 w51Var2 = this.H;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(0, lineEnd);
                }
                w51Var2.a(a, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new wef(pm.o()), 0, valueOf2.length(), 33);
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) this.a.P("paintChatActionText"), x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.M = staticLayout;
            this.O = z2 && !this.D;
            this.N = H(staticLayout);
        } else {
            this.M = null;
            this.O = false;
            this.N = 0.0f;
        }
        if (str == null) {
            this.T = null;
            this.U = null;
            return;
        }
        if (this.S == null) {
            this.S = new CornerPathEffect(pm.M(5.0f));
        }
        if (this.T == null) {
            Path path = new Path();
            this.T = path;
            e05.d(path, 1.35f, false);
        }
        tre treVar2 = new tre(str, i, pm.o());
        this.U = treVar2;
        treVar2.p = pm.M(62.0f);
    }

    public boolean p(Canvas canvas, n57 n57Var, float f, float f2) {
        return false;
    }

    public void q(Canvas canvas, n57 n57Var) {
        canvas.save();
        canvas.translate(-this.k, -this.l);
        this.e.g(canvas);
        canvas.restore();
    }

    public final void s(int i) {
        int height = this.H.d.getHeight() - this.E;
        this.C = true;
        pl1 pl1Var = this.a;
        ml1 delegate = pl1Var.getDelegate();
        if (delegate != null) {
            delegate.o(pl1Var);
            if (pl1Var.getParent() instanceof a89) {
                ((a89) pl1Var.getParent()).C0(0, height + i, null);
            }
        }
    }

    public int t(n57 n57Var) {
        return this.j ? pm.M(78.0f) : this.o;
    }

    public int u() {
        if (this.j) {
            return this.o / 2;
        }
        return 0;
    }

    public float v() {
        return 0.0f;
    }

    public float w(n57 n57Var) {
        if (pm.S1()) {
            return 1.0f;
        }
        int i = n57Var.D;
        return (i == 18 || i == 30) ? 1.2f : 1.0f;
    }

    public int x() {
        return 0;
    }

    public float y() {
        return pm.M(13.0f);
    }

    public int z() {
        return 16;
    }

    @Override // q8
    public final void e(Canvas canvas) {
    }

    public void o(Canvas canvas) {
    }

    public int a(int i, CharSequence charSequence) {
        return i;
    }

    public void r(Canvas canvas, n57 n57Var) {
    }
}
