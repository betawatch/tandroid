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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class y71 implements q8 {
    public z4c A;
    public StaticLayout B;
    public boolean C;
    public boolean D;
    public int E;
    public final io F;
    public b73 G;
    public x71 H;
    public int I;
    public int J;
    public int K;
    public z4c L;
    public StaticLayout M;
    public float N;
    public boolean O;
    public t85 P;
    public boolean Q;
    public ColorMatrixColorFilter R;
    public CornerPathEffect S;
    private Path T;
    public z4c U;
    private final Path V;
    public seb W;
    public int X;
    public RadialProgressView Y;
    public float Z;
    public final ic2 a;
    public do6 a0;
    public final Paint b = new Paint(1);
    public boolean b0;
    public final int c;
    public boolean c0;
    public final h8c d;
    public boolean d0;
    public final ImageReceiver e;
    public y8b e0;
    public final TextPaint f;
    public boolean f0;
    public final TextPaint g;
    public final TextPaint h;
    public fi7 i;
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

    public y71(ic2 ic2Var, int i, h8c h8cVar) {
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
        this.a = ic2Var;
        this.c = i;
        this.d = h8cVar;
        this.e = ic2Var.getPhotoImage();
        this.F = new io(ic2Var, 0L, 320L, m93.h);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, ic2Var.getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, ic2Var.getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, ic2Var.getResources().getDisplayMetrics()));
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
        return this instanceof g78;
    }

    public boolean D() {
        return false;
    }

    public boolean E(float f, float f2) {
        return false;
    }

    public boolean F(fi7 fi7Var) {
        return fi7Var.D == 31;
    }

    public boolean G() {
        return false;
    }

    public abstract void I(fi7 fi7Var, co1 co1Var);

    public boolean J(float f, float f2, MotionEvent motionEvent) {
        return false;
    }

    public void K(fi7 fi7Var, co1 co1Var) {
        m06 m06Var;
        if (co1Var == null) {
            return;
        }
        if (fi7Var.D == 21 && (m06Var = (m06) pq7.v1(this.c).t4.get(fi7Var.k.local_id)) != null && m06Var.a0 != 1.0f) {
            m06Var.a();
            return;
        }
        ic2 ic2Var = this.a;
        co1Var.r(ic2Var);
        ic2Var.playSoundEffect(0);
    }

    public boolean L() {
        return !(this instanceof g78);
    }

    public final void M(boolean z) {
        ic2 ic2Var = this.a;
        View view = ic2Var.H0;
        this.d0 = z;
        view.setPressed(z);
        ic2Var.getBounce().c(z);
    }

    public final void N(TL_stars.StarGift starGift) {
        t85 t85Var = this.P;
        if (t85Var == null) {
            t85Var = new t85(this.d, this.a, false);
            this.P = t85Var;
        }
        t85Var.d((TL_stars.starGiftAttributeBackdrop) ygb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
        this.P.e((TL_stars.starGiftAttributePattern) ygb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
    }

    public final void O(fi7 fi7Var, TLRPC.Document document, Object obj) {
        ImageReceiver imageReceiver = this.e;
        imageReceiver.y0 = true;
        q0c f = hw3.f(document, l8c.U6, 0.3f, null);
        imageReceiver.L(0);
        xz5 b = xz5.b(document);
        Locale locale = Locale.US;
        this.e.c0(b, dg9.m(fi7Var.m1, "160_160_nr_messageId="), f, "tgs", obj, 1);
    }

    public abstract void P(fi7 fi7Var, boolean z);

    public final void Q(float f, float f2, float f3) {
        this.u = f;
        this.v = f2;
        this.x = f3;
        this.w = f3;
        this.e.h0(this.k + f, this.l + f2, f3, f3);
    }

    public final void R(boolean z) {
        seb sebVar = this.W;
        if (sebVar == null || z == sebVar.g) {
            return;
        }
        sebVar.g = z;
        if (z) {
            sebVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.W.n.size(); i++) {
            reb rebVar = (reb) this.W.n.get(i);
            rebVar.a = (System.currentTimeMillis() - this.W.Q) + rebVar.a;
        }
        this.a.invalidate();
    }

    public boolean S() {
        return false;
    }

    public void T(fi7 fi7Var) {
        if (fi7Var.D == 31) {
            this.n = Math.min(this.n, cn.M(192.0f));
            this.o = cn.M(78.0f);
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
        ic2 ic2Var;
        float f6;
        boolean z;
        RectF rectF;
        StaticLayout staticLayout2;
        boolean z2;
        float i4;
        x71 x71Var;
        z4c z4cVar;
        z4c z4cVar2;
        Paint paint;
        Canvas canvas2 = canvas;
        fi7 fi7Var = this.i;
        if (fi7Var != null) {
            float e = this.F.e(!this.D);
            d(this.s);
            float f7 = -(this.j ? cn.M(4.0f) : cn.M(12.0f));
            int i5 = this.o;
            int M5 = this.n - cn.M(106.0f);
            this.o = M5;
            boolean z3 = this.j;
            ic2 ic2Var2 = this.a;
            if (!z3) {
                i = 1;
                f = 2.0f;
                f2 = 10.0f;
                f3 = 1.0f;
                if (fi7Var.D == 25) {
                    i5 = (int) (M5 * (cn.S1() ? 1.0f : 1.2f));
                    Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - cn.M(22.0f), i5);
                } else if (fi7Var.D4()) {
                    Q((r3 - i5) / 2.0f, (this.n * 0.075f) + f7 + cn.M(2.0f), i5);
                } else {
                    int i6 = fi7Var.D;
                    i2 = this.o;
                    if (i6 == 30) {
                        i5 = (int) (i2 * 1.1f);
                        TLRPC.Message message = fi7Var.k;
                        if (message == null || (message.action instanceof TLRPC.TL_messageActionStarGift)) {
                            Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - cn.M(12.0f), i5);
                        } else {
                            Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - cn.M(22.0f), i5);
                        }
                    } else {
                        Q((r2 - i2) / 2.0f, ((this.n * 0.075f) + f7) - cn.M(4.0f), i2);
                        i5 = i2;
                    }
                }
                textPaint = (TextPaint) ic2Var2.Q("paintChatActionText");
                TextPaint textPaint2 = this.g;
                if (textPaint != null) {
                }
                if (this.P == null) {
                }
                f4 = 14.0f;
                q(canvas2, fi7Var);
                r(canvas2, fi7Var);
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
                    float j = z4cVar2.j() + cn.M(12.0f);
                    float x = ds1.x(this.n - cn.M(16.0f), j, f, M);
                    float height = M2 + this.y.getHeight() + cn.M(f4);
                    paint = this.z;
                    if (paint == null) {
                    }
                    paint.setColor(!l8c.I.o() ? 285212671 : 268435456);
                    RectF rectF2 = cn.P;
                    rectF2.set(x, height - cn.M(8.0f), j + x, cn.M(8.0f) + height);
                    canvas2.drawRoundRect(rectF2, cn.M(8.0f), cn.M(8.0f), this.z);
                    this.A.c(x + cn.M(6.0f), height, 1.0f, -855638017, canvas2);
                    f5 += cn.M(24.0f);
                }
                M4 = f5 + cn.M(4.0f);
                if (fi7Var.D == 18) {
                }
                canvas2.save();
                canvas2.translate(M, M4);
                if (p(canvas2, fi7Var, M, M4)) {
                }
                i3 = 2;
                ic2Var = ic2Var2;
                f6 = 8.0f;
                z = false;
                canvas2.restore();
                ic2Var.d0(this.k, this.l);
                float a = ic2Var.getBounce().a(0.02f);
                canvas2.save();
                rectF = this.t;
                canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
                staticLayout2 = this.M;
                h8c h8cVar = this.d;
                if (staticLayout2 != null) {
                }
                z2 = fi7Var.q;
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
                    canvas2.translate(!G() ? 0.0f : cn.M(f6), rectF.top + cn.M(7.0f));
                    canvas2.translate(((this.n - cn.M(16.0f)) - this.M.getWidth()) / 2.0f, 0.0f);
                    this.M.draw(canvas2);
                    canvas2.restore();
                }
                if (fi7Var.r) {
                }
                if (this.a0 == null) {
                }
                do6 do6Var = this.a0;
                do6Var.c = -1L;
                do6Var.f(rectF);
                this.a0.k(16.0f);
                this.a0.draw(canvas2);
                canvas2.restore();
                if (this.T != null) {
                    return;
                } else {
                    return;
                }
            }
            i5 = t(fi7Var);
            float f10 = (this.n - i5) / 2.0f;
            float M6 = cn.M(16.0f);
            f2 = 10.0f;
            RectF rectF3 = ic2Var2.L0.F;
            f3 = 1.0f;
            float f11 = this.k + f10;
            i = 1;
            float f12 = this.l + M6;
            f = 2.0f;
            float f13 = i5;
            rectF3.set(f11, f12, f11 + f13, f13 + f12);
            if (C()) {
                f10 += cn.M(10.0f);
                M6 += cn.M(10.0f);
                i5 -= cn.M(20.0f);
            }
            Q(v() + f10, M6, Math.max(0, i5));
            if (C()) {
                i2 = cn.M(20.0f) + i5;
                i5 = i2;
            }
            textPaint = (TextPaint) ic2Var2.Q("paintChatActionText");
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
                this.P.setBounds((int) (this.u - cn.M(13.33f)), (int) (this.v - cn.M(14.0f)), (int) (this.u + this.w + cn.M(13.33f)), (int) (this.v + this.x + cn.M(14.0f)));
                this.P.draw(canvas2);
            } else {
                f4 = 14.0f;
            }
            q(canvas2, fi7Var);
            r(canvas2, fi7Var);
            M = !G() ? 0.0f : cn.M(8.0f);
            if (this.j) {
                M2 = cn.M(4.0f) + (this.n * 0.075f) + f7 + this.o;
                if (fi7Var.D4()) {
                    M2 += cn.M(12.0f);
                } else if (fi7Var.D == 30) {
                    M2 -= cn.M(3.66f);
                }
            } else {
                int M7 = cn.M(16.0f);
                if (i5 > 0) {
                    M7 = (M7 << 1) + i5;
                }
                M2 = M7;
            }
            if (A()) {
                M2 -= cn.M(3.66f);
            }
            canvas2.save();
            canvas2.translate(M, M2);
            if (this.y == null) {
                canvas2.save();
                canvas2.translate(((this.n - cn.M(16.0f)) - this.y.getWidth()) / f, 0.0f);
                this.y.draw(canvas2);
                canvas2.restore();
                float height2 = this.y.getHeight() + M2;
                if (this.B != null) {
                    canvas2.save();
                    canvas2.translate(((this.n - cn.M(16.0f)) - this.B.getWidth()) / f, cn.M(4.0f) + this.y.getHeight());
                    this.B.draw(canvas2);
                    canvas2.restore();
                    height2 += cn.M(f2) + this.B.getHeight();
                }
                M3 = height2 + cn.M(fi7Var.D == 25 ? 6.0f : 0.0f);
            } else {
                M3 = M2 - cn.M(4.0f);
            }
            f5 = M3;
            canvas2.restore();
            staticLayout = this.y;
            int i72 = TLObject.FLAG_28;
            if (staticLayout != null && (z4cVar2 = this.A) != null) {
                float j2 = z4cVar2.j() + cn.M(12.0f);
                float x2 = ds1.x(this.n - cn.M(16.0f), j2, f, M);
                float height3 = M2 + this.y.getHeight() + cn.M(f4);
                paint = this.z;
                if (paint == null) {
                    paint = new Paint(i);
                    this.z = paint;
                }
                paint.setColor(!l8c.I.o() ? 285212671 : 268435456);
                RectF rectF22 = cn.P;
                rectF22.set(x2, height3 - cn.M(8.0f), j2 + x2, cn.M(8.0f) + height3);
                canvas2.drawRoundRect(rectF22, cn.M(8.0f), cn.M(8.0f), this.z);
                this.A.c(x2 + cn.M(6.0f), height3, 1.0f, -855638017, canvas2);
                f5 += cn.M(24.0f);
            }
            M4 = f5 + cn.M(4.0f);
            if (fi7Var.D == 18) {
                M4 += cn.M(2.0f);
            }
            canvas2.save();
            canvas2.translate(M, M4);
            if (!p(canvas2, fi7Var, M, M4) || (x71Var = this.H) == null) {
                i3 = 2;
                ic2Var = ic2Var2;
                f6 = 8.0f;
                z = false;
            } else {
                float height4 = x71Var.d.getHeight();
                if (e < f3) {
                    height4 = cn.V1(this.E, height4, e);
                    RectF rectF4 = cn.P;
                    rectF4.set(0.0f, -cn.M(20.0f), ic2Var2.getWidth(), height4);
                    canvas2.saveLayerAlpha(rectF4, j38.d4, 31);
                } else {
                    canvas2.save();
                }
                canvas2.translate(((this.n - cn.M(16.0f)) - this.H.d.getWidth()) / 2.0f, 0.0f);
                this.H.a = (((this.n - cn.M(16.0f)) - this.H.d.getWidth()) / 2.0f) + M;
                x71 x71Var2 = this.H;
                x71Var2.b = M4;
                int color = x71Var2.e.getColor();
                x71 x71Var3 = this.H;
                f6 = 8.0f;
                float f14 = height4;
                y8b.g(ic2Var2, false, color, 0, x71Var3.g, 1, x71Var3.d, x71Var3.f, canvas, false);
                x71 x71Var4 = this.H;
                StaticLayout staticLayout3 = x71Var4.d;
                yn ynVar = x71Var4.h;
                ColorFilter L = ic2Var2.L(textPaint22.getColor());
                ic2Var = ic2Var2;
                co.drawAnimatedEmojis(canvas, staticLayout3, ynVar, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, L);
                canvas2 = canvas;
                if (e >= f3 || this.L == null) {
                    z = false;
                    i3 = 2;
                } else {
                    canvas2.save();
                    if (this.G == null) {
                        this.G = new b73((byte) 13);
                    }
                    canvas2.translate((-((this.n - cn.M(16.0f)) - this.H.d.getWidth())) / 2.0f, 0.0f);
                    RectF rectF5 = cn.P;
                    rectF5.set((this.I - this.L.c) + cn.M(8.0f), (this.J - this.K) - cn.M(6.0f), cn.M(6.0f) + this.I, this.J);
                    b73 b73Var = this.G;
                    float f15 = f3 - e;
                    Paint[] paintArr = (Paint[]) b73Var.b;
                    z = false;
                    if (paintArr[0] == null) {
                        Paint paint2 = new Paint(1);
                        paintArr[0] = paint2;
                        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    paintArr[0].setShader((LinearGradient) b73Var.c);
                    paintArr[0].setAlpha((int) (255.0f * f15));
                    canvas2.drawRect(rectF5, paintArr[0]);
                    rectF5.set((this.I - this.L.c) - cn.M(16.0f), (this.J - this.K) - cn.M(6.0f), (this.I - this.L.c) + cn.M(8.0f), this.J);
                    i3 = 2;
                    this.G.l(canvas2, rectF5, 2, f15);
                    rectF5.set(0.0f, f14 - cn.M(12.0f), ic2Var.getWidth(), f14);
                    this.G.l(canvas2, rectF5, 3, (f3 - f15) * f15 * 4.0f);
                    canvas2.restore();
                }
                canvas2.restore();
                if (e < f3 && (z4cVar = this.L) != null) {
                    z4cVar.c((this.I - z4cVar.c) + cn.M(5.0f), (this.J - (this.K / 2.0f)) - cn.M(f3), f3 - e, this.H.e.getColor(), canvas2);
                }
            }
            canvas2.restore();
            ic2Var.d0(this.k, this.l);
            float a2 = ic2Var.getBounce().a(0.02f);
            canvas2.save();
            rectF = this.t;
            canvas2.scale(a2, a2, rectF.centerX(), rectF.centerY());
            staticLayout2 = this.M;
            h8c h8cVar2 = this.d;
            if (staticLayout2 != null) {
                canvas2.drawRoundRect(rectF, cn.M(15.0f), cn.M(15.0f), ic2Var.O(f3, i3));
                Paint dimPaint = ic2Var.getDimPaint();
                if (dimPaint != null) {
                    canvas2.drawRoundRect(rectF, cn.M(15.0f), cn.M(15.0f), dimPaint);
                }
                if (A()) {
                    if (h8cVar2 != null ? h8cVar2.a() : l8c.I.o()) {
                        i72 = 620756991;
                    }
                    Paint paint3 = this.b;
                    paint3.setColor(i72);
                    canvas2.drawRoundRect(rectF, cn.M(15.0f), cn.M(15.0f), paint3);
                }
                if (B()) {
                    this.V.rewind();
                    this.V.addRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), Path.Direction.CW);
                    canvas2.save();
                    canvas2.clipPath(this.V);
                    if (this.W == null) {
                        seb sebVar = new seb(10);
                        this.W = sebVar;
                        sebVar.N = 100;
                        sebVar.I = z;
                        sebVar.L = true;
                        sebVar.G = z;
                        sebVar.J = true;
                        sebVar.H = true;
                        sebVar.r = (byte) 1;
                        sebVar.w = 0.98f;
                        sebVar.v = 0.98f;
                        sebVar.u = 0.98f;
                        sebVar.g = z;
                        sebVar.o = 0.0f;
                        sebVar.x = (short) 750;
                        sebVar.y = (short) 750;
                        sebVar.c();
                        this.W.a.set(rectF);
                        this.W.b.set(rectF);
                        this.W.f();
                    }
                    seb sebVar2 = this.W;
                    sebVar2.d(canvas2);
                    if (!sebVar2.g) {
                        ic2Var.invalidate();
                    }
                    canvas2.restore();
                } else {
                    ic2Var.invalidate();
                }
            }
            z2 = fi7Var.q;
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
                    this.Y = new RadialProgressView(ic2Var.getContext(), null);
                }
                int M8 = cn.M(16.0f);
                canvas2.save();
                float f16 = this.Z;
                canvas2.scale(f16, f16, rectF.centerX(), rectF.centerY());
                this.Y.setSize(M8);
                this.Y.setProgressColor(l8c.v0(null, l8c.Tc, z));
                this.Y.a(canvas2, rectF.centerX(), rectF.centerY());
                canvas2.restore();
            }
            if (this.Z != 1.0f && this.M != null) {
                canvas2.save();
                float f92 = 1.0f - this.Z;
                canvas2.scale(f92, f92, rectF.centerX(), rectF.centerY());
                canvas2.translate(!G() ? 0.0f : cn.M(f6), rectF.top + cn.M(7.0f));
                canvas2.translate(((this.n - cn.M(16.0f)) - this.M.getWidth()) / 2.0f, 0.0f);
                this.M.draw(canvas2);
                canvas2.restore();
            }
            if (!fi7Var.r || D()) {
                if (this.a0 == null) {
                    do6 do6Var2 = new do6(h8cVar2);
                    this.a0 = do6Var2;
                    do6Var2.setCallback(ic2Var);
                    do6 do6Var3 = this.a0;
                    do6Var3.t = 2.0f;
                    do6Var3.D = true;
                    do6Var3.h(l8c.q1(0.08f, -1), l8c.q1(0.2f, -1), l8c.q1(0.2f, -1), l8c.q1(0.7f, -1));
                    this.a0.x.setStrokeWidth(cn.M(1.0f));
                }
                do6 do6Var4 = this.a0;
                do6Var4.c = -1L;
                do6Var4.f(rectF);
                this.a0.k(16.0f);
                this.a0.draw(canvas2);
            } else {
                do6 do6Var5 = this.a0;
                if (do6Var5 != null) {
                    do6Var5.f(rectF);
                    this.a0.k(16.0f);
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
            float M9 = cn.M(2.0f) + (this.n - cn.M(65.0f));
            float f17 = -cn.M(2.0f);
            ic2Var.d0(this.k + M9, this.l + f17);
            Paint O = ic2Var.O(1.0f, 1);
            canvas2.save();
            canvas2.translate(M9, f17);
            ColorFilter colorFilter = O.getColorFilter();
            PathEffect pathEffect = O.getPathEffect();
            boolean a3 = h8cVar2 != null ? h8cVar2.a() : l8c.I.o();
            ColorMatrixColorFilter colorMatrixColorFilter = this.R;
            if (colorMatrixColorFilter == null || this.Q != a3) {
                ColorMatrix colorMatrix = new ColorMatrix();
                cn.h(colorMatrix, a3 ? 0.1f : -0.08f);
                cn.i(colorMatrix, a3 ? 0.15f : 0.1f);
                ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                this.R = colorMatrixColorFilter2;
                this.Q = a3;
                colorMatrixColorFilter = colorMatrixColorFilter2;
            }
            O.setColorFilter(colorMatrixColorFilter);
            O.setPathEffect(this.S);
            canvas2.drawPath(this.T, O);
            O.setColorFilter(colorFilter);
            O.setPathEffect(pathEffect);
            canvas2.rotate(45.0f, cn.M(40.43f), cn.M(24.56f));
            this.U.c(cn.M(40.43f) - (this.U.c / 2.0f), cn.M(26.0f), 1.0f, -1, canvas2);
            canvas.restore();
        }
    }

    @Override // q8
    public final void c() {
        x71 x71Var = this.H;
        if (x71Var != null) {
            co.release(x71Var.i.a, x71Var.h);
        }
        R(true);
    }

    @Override // q8
    public final void d(RectF rectF) {
        x71 x71Var;
        rectF.set(0.0f, 0.0f, this.n, getHeight());
        fi7 fi7Var = this.i;
        if (fi7Var != null && fi7Var.D == 18 && !this.D && (x71Var = this.H) != null && this.E > 0) {
            rectF.bottom -= (1.0f - this.F.e(!this.D)) * (x71Var.d.getHeight() - this.E);
        }
        this.s.set(rectF);
    }

    @Override // q8
    public final float f(int i) {
        return i + cn.M(this.j ? 4.0f : 12.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
    
        if (r10.contains(r3, r4) != false) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [y71] */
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
        fi7 fi7Var = this.i;
        byte b = 0;
        if (fi7Var == null) {
            return false;
        }
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        ic2 ic2Var = this.a;
        co1 delegate = ic2Var.getDelegate();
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
                x71 x71Var = this.H;
                boolean z3 = z2;
                if (x71Var != null) {
                    z3 = z2;
                    if (this.D) {
                        RectF rectF3 = cn.P;
                        float f3 = x71Var.a;
                        rectF3.set(f3, x71Var.b, x71Var.d.getWidth() + f3, this.H.b + r13.d.getHeight());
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
                    ic2Var.q();
                }
            }
            r1 = 0;
        } else {
            if (motionEvent.getAction() != 2) {
                ic2Var.k();
            }
            if (this.c0) {
                int action2 = motionEvent.getAction();
                if (action2 == 1) {
                    View view = ic2Var.H0;
                    this.c0 = false;
                    view.setPressed(false);
                    ic2Var.getBounce().c(false);
                    if (delegate != null && fi7Var.C != null && m()) {
                        delegate.L(ic2Var, fi7Var.R1());
                    } else if (this.D && !this.C && this.H != null) {
                        s(cn.M(24.0f));
                        return true;
                    }
                } else if (action2 == 2) {
                    x71 x71Var2 = this.H;
                    if (x71Var2 == null || !this.D) {
                        this.c0 = false;
                    } else {
                        RectF rectF4 = cn.P;
                        float f4 = x71Var2.a;
                        rectF4.set(f4, x71Var2.b, x71Var2.d.getWidth() + f4, this.H.b + r9.d.getHeight());
                        if (!rectF4.contains(x, y)) {
                            this.c0 = false;
                        }
                    }
                    r1 = 1;
                } else if (action2 == 3) {
                    this.c0 = false;
                    ic2Var.getBounce().c(false);
                }
            } else if (this.d0) {
                int action3 = motionEvent.getAction();
                if (action3 == 1) {
                    this.b0 = false;
                    M(false);
                    I(fi7Var, delegate);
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
                        s(cn.M(16.0f));
                        return true;
                    }
                    K(fi7Var, delegate);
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
            x71 x71Var3 = this.H;
            if (x71Var3 != null && !x71Var3.f.isEmpty() && !this.f0) {
                ArrayList arrayList = this.H.f;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    y8b y8bVar = (y8b) obj;
                    Rect bounds = y8bVar.getBounds();
                    x71 x71Var4 = this.H;
                    if (bounds.contains((int) (x - x71Var4.a), (int) (y - x71Var4.b))) {
                        if (motionEvent.getAction() == 0) {
                            this.e0 = y8bVar;
                        } else {
                            y8b y8bVar2 = this.e0;
                            if (y8bVar == y8bVar2) {
                                this.f0 = true;
                                x71 x71Var5 = this.H;
                                y8bVar2.q = new w71(this, x71Var5, b);
                                this.e0.j((int) (x - x71Var5.a), (int) (y - x71Var5.b), (float) Math.sqrt(Math.pow(x71Var5.d.getHeight(), 2.0d) + Math.pow(x71Var5.d.getWidth(), 2.0d)), false);
                                ic2Var.invalidate();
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
        x71 x71Var = this.H;
        if (x71Var != null) {
            x71Var.h = co.update(0, (View) x71Var.i.a, false, x71Var.h, x71Var.d);
        }
        R(false);
    }

    @Override // q8
    public boolean i() {
        return true;
    }

    @Override // q8
    public int j() {
        return this.j ? cn.M(6.0f) : cn.M(14.0f) - this.m;
    }

    @Override // q8
    public void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, cn.M(20.0f), cn.M(20.0f), paint);
    }

    public abstract void l(CharSequence charSequence);

    public boolean m() {
        return false;
    }

    public final void n(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        CharSequence charSequence4 = charSequence2;
        int x = i2 - (x() + cn.M(16.0f));
        if (charSequence != null) {
            float M = cn.M(z());
            TextPaint textPaint = this.f;
            textPaint.setTextSize(M);
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new etc(cn.o()), 0, valueOf.length(), 33);
            this.y = new StaticLayout(valueOf, textPaint, x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            this.y = null;
        }
        this.B = null;
        if (spannableStringBuilder != null) {
            z4c z4cVar = new z4c(spannableStringBuilder, 10.0f, null);
            this.A = z4cVar;
            z4cVar.a.linkColor = -1;
        } else {
            this.A = null;
        }
        float y = y();
        TextPaint textPaint2 = this.g;
        textPaint2.setTextSize(y);
        int a = a(x - cn.M(12.0f), charSequence4);
        x71 x71Var = this.H;
        if (charSequence4 == null) {
            if (x71Var != null) {
                co.release(x71Var.i.a, x71Var.h);
                this.H = null;
            }
            this.D = false;
        } else {
            if (x71Var == null) {
                this.H = new x71(this);
            }
            try {
                charSequence4 = u24.m(charSequence4, textPaint2.getFontMetricsInt(), false, null, 0);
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
                this.L = new z4c(xo6.M0(2131750144, null), textPaint2.getTextSize() / cn.p, cn.o());
                int lineBottom = this.H.d.getLineBottom(2);
                this.J = lineBottom;
                this.K = lineBottom - this.H.d.getLineTop(2);
                this.I = (int) this.H.d.getLineRight(2);
            }
            if (this.D) {
                int lineEnd = this.H.d.getLineEnd(2) - 1;
                x71 x71Var2 = this.H;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(0, lineEnd);
                }
                x71Var2.a(a, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new etc(cn.o()), 0, valueOf2.length(), 33);
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) this.a.Q("paintChatActionText"), x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
            this.S = new CornerPathEffect(cn.M(5.0f));
        }
        if (this.T == null) {
            Path path = new Path();
            this.T = path;
            z85.d(path, 1.35f, false);
        }
        z4c z4cVar2 = new z4c(str, i, cn.o());
        this.U = z4cVar2;
        z4cVar2.p = cn.M(62.0f);
    }

    public boolean p(Canvas canvas, fi7 fi7Var, float f, float f2) {
        return false;
    }

    public void q(Canvas canvas, fi7 fi7Var) {
        canvas.save();
        canvas.translate(-this.k, -this.l);
        this.e.g(canvas);
        canvas.restore();
    }

    public final void s(int i) {
        int height = this.H.d.getHeight() - this.E;
        this.C = true;
        fo1 fo1Var = this.a;
        co1 delegate = fo1Var.getDelegate();
        if (delegate != null) {
            delegate.l(fo1Var);
            if (fo1Var.getParent() instanceof uo9) {
                ((uo9) fo1Var.getParent()).C0(0, height + i, null);
            }
        }
    }

    public int t(fi7 fi7Var) {
        return this.j ? cn.M(78.0f) : this.o;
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

    public float w(fi7 fi7Var) {
        if (cn.S1()) {
            return 1.0f;
        }
        int i = fi7Var.D;
        return (i == 18 || i == 30) ? 1.2f : 1.0f;
    }

    public int x() {
        return 0;
    }

    public float y() {
        return cn.M(13.0f);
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

    public void r(Canvas canvas, fi7 fi7Var) {
    }
}
