// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zod implements wg7 {
    public final float A;
    public final rx1 B;
    public final LinearGradient C;
    public final float D;
    public final pp E;
    public final sh7 F;
    public final NinePatchDrawable G;
    public final eu1 H;
    public final wn I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final krd O;
    public final PointF P;
    public final RectF Q;
    public final RectF R;
    private Path S;
    public float[] T;
    public final float U;
    public float a;
    public final Paint b;
    public final boolean c;
    public final ValueAnimator d;
    public final float e;
    public final float f;
    public final float g;
    public final int h;
    public final int i;
    public final float j;
    public final vh7 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final wf2 s;
    public final oo9 t;
    public final xg7 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public zod(wf2 wf2Var, rx1 rx1Var, oo9 oo9Var, xg7 xg7Var, krd krdVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        vg7 S1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new pp((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = krdVar;
        if (wf2Var.getMessageObject().C2 == null || wf2Var.getMessageObject().C2.size() > 1 || wf2Var.getMessageObject().C2.isEmpty() || ((sh7) wf2Var.getMessageObject().C2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = wf2Var;
        this.t = oo9Var;
        this.u = xg7Var;
        this.B = rx1Var;
        eu1 eu1Var = rx1Var.e0;
        this.H = eu1Var;
        if (eu1Var == null || eu1Var.getEditField() == null || eu1Var.getEditField().getLayout() == null) {
            return;
        }
        eu1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = wf2Var.getMessageObject();
        if (!wf2Var.getTransitionParams().w0) {
            wf2Var.draw(new Canvas());
        }
        wf2Var.setEnterTransitionInProgress(true);
        Editable editText = eu1Var.getEditText();
        CharSequence charSequence = wf2Var.getMessageObject().v;
        this.n = false;
        this.o = eu1Var.G6 != 0 && SystemClock.uptimeMillis() - eu1Var.G6 < 1500;
        eu1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = ord.i2;
        Typeface typeface = an.a;
        if (wf2Var.getMessageObject().P1 != 0) {
            boolean z = wf2Var.getMessageObject().P1 == wf2Var.getMessageObject().Q1;
            switch (Math.max(wf2Var.getMessageObject().P1, wf2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = ord.s2[0];
                        break;
                    } else {
                        textPaint = ord.s2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = ord.s2[1];
                        break;
                    } else {
                        textPaint = ord.s2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = ord.s2[2];
                        break;
                    } else {
                        textPaint = ord.s2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = ord.s2[3];
                        break;
                    } else {
                        textPaint = ord.s2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = ord.s2[4];
                        break;
                    } else {
                        textPaint = ord.s2[5];
                        break;
                    }
                default:
                    textPaint = ord.s2[5];
                    break;
            }
            if (textPaint != null) {
                textPaint.getTextSize();
            }
        }
        boolean z2 = (charSequence instanceof Spannable) && (spans = ((Spannable) charSequence).getSpans(0, charSequence.length(), Object.class)) != null && spans.length > 0;
        if (editText.length() != charSequence.length() || z2) {
            this.n = true;
            int[] iArr = new int[1];
            CharSequence O3 = an.O3(editText, iArr);
            if (iArr[0] > 0) {
                i = eu1Var.getEditField().getLayout().getLineTop(eu1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                eu1Var.getEditField().getLayout().getLineBottom(eu1Var.getEditField().getLayout().getLineForOffset(O3.length() + iArr[0]));
            } else {
                i = 0;
            }
            ao.cloneSpans(charSequence);
            charSequence = p24.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = eu1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = eu1Var.getEditField().getLayout().getLineCount();
        int width = (int) (eu1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = ao.update(2, (View) null, this.I, staticLayout);
        ipe.b(eu1Var.getEditField(), rx1Var.q1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((an.M(10.0f) + f) - eu1Var.getEditField().getScrollY()) + i;
        this.l = 0.0f;
        float f2 = Float.MAX_VALUE;
        for (int i4 = 0; i4 < this.q.getLineCount(); i4++) {
            float lineLeft = this.q.getLineLeft(i4);
            if (lineLeft < f2) {
                f2 = lineLeft;
            }
        }
        if (f2 != Float.MAX_VALUE) {
            this.l = f2;
        }
        this.q.getHeight();
        float M = an.M(4.0f) + f;
        this.j = M;
        if (this.H.g1()) {
            this.j = M - an.M(12.0f);
        }
        this.y = f + eu1Var.getEditField().getMeasuredHeight();
        sh7 sh7Var = (sh7) wf2Var.getMessageObject().C2.get(0);
        this.F = sh7Var;
        StaticLayout staticLayout3 = sh7Var.e;
        int i5 = ord.Qc;
        double h = gr2.h(ord.u0(i5, this.O));
        int i6 = ord.Fe;
        if (Math.abs(h - gr2.h(ord.u0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = ord.u0(i6, this.O);
        this.N = ord.u0(i5, this.O);
        if (staticLayout3.getLineCount() == this.q.getLineCount()) {
            lineCount = staticLayout3.getLineCount();
            int i7 = 0;
            int i8 = 0;
            i2 = 0;
            while (true) {
                if (i7 < lineCount) {
                    StaticLayout staticLayout4 = this.q;
                    int i9 = i8;
                    if (staticLayout4.getLineRight(i7) != staticLayout4.getWidth() || staticLayout4.getLineLeft(i7) == 0.0f) {
                        i8 = i9 + 1;
                    } else {
                        i2++;
                        i8 = i9;
                    }
                    if (staticLayout3.getLineEnd(i7) != this.q.getLineEnd(i7)) {
                        this.n = true;
                    } else {
                        i7++;
                    }
                }
            }
            i3 = i8;
        } else {
            this.n = true;
            i2 = 0;
            i3 = 0;
        }
        if (!this.n && i2 > 0 && i3 > 0) {
            SpannableString spannableString = new SpannableString(charSequence);
            SpannableString spannableString2 = new SpannableString(charSequence);
            float f3 = Float.MAX_VALUE;
            for (int i10 = 0; i10 < lineCount; i10++) {
                StaticLayout staticLayout5 = this.q;
                if (staticLayout5.getLineRight(i10) != staticLayout5.getWidth() || staticLayout5.getLineLeft(i10) == 0.0f) {
                    spannableString2.setSpan(new v23((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new v23((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                    float lineLeft2 = this.q.getLineLeft(i10);
                    if (lineLeft2 < f3) {
                        f3 = lineLeft2;
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 24) {
                StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannableString, 0, spannableString.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.q = hyphenationFrequency.setAlignment(alignment).build();
                this.r = StaticLayout.Builder.obtain(spannableString2, 0, spannableString2.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(alignment).build();
            } else {
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                TextPaint textPaint2 = textPaint;
                this.q = new StaticLayout(spannableString, textPaint2, width, alignment2, 1.0f, 0.0f, false);
                this.r = new StaticLayout(spannableString2, textPaint2, width, alignment2, 1.0f, 0.0f, false);
            }
        }
        this.m = this.q.getWidth() - ((sh7) wf2Var.getMessageObject().C2.get(0)).e.getWidth();
        boolean z3 = (wf2Var.getMessageObject().R1() == 0 || wf2Var.Y7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            i5b i5bVar = ((kh2[]) rx1Var.g0.b)[0].c;
            ipe.b(i5bVar, rx1Var.q1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) i5bVar.getParent()).getWidth();
            i5b i5bVar2 = ((kh2[]) rx1Var.g0.b)[0].d;
            ipe.b(i5bVar2, rx1Var.q1, this.P);
            float f4 = this.P.y;
            this.h = i5bVar.getTextColor();
            this.i = i5bVar2.getTextColor();
            this.j -= an.M(46.0f);
        }
        this.U = oo9Var.getPaddingBottom() - (rx1Var.Jd - eu1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, an.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = wf2Var.getMessageObject().m1;
        eu1Var.getEditField().setAlpha(0.0f);
        eu1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = wf2Var.Y7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && wf2Var.Y7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = wf2Var.Y7.getWidth() - wf2Var.Y7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new gm(this, eu1Var, xg7Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        xg7Var.a.add(this);
        xg7Var.a();
        xg7Var.c.invalidate();
        this.E.d();
        ofFloat.addListener(new qm5(this, xg7Var, wf2Var, eu1Var, rx1Var));
        if (pxa.o() != 2 || (S1 = wf2Var.S1(true)) == null) {
            return;
        }
        int u0 = ord.u0(ord.De, this.O);
        Rect rect = S1.o;
        if (S1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(S1.b(50.0f), S1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(S1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            S1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            S1.c(canvas, paint3);
            S1.F = new NinePatchDrawable(createBitmap, m2h.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
            S1.setBounds(rect);
        }
        if (S1.G != u0) {
            S1.G = u0;
            S1.F.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        }
        this.G = S1.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e0, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.z) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03f8, code lost:
    
        if ((vh7.r1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0449, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0461, code lost:
    
        if ((vh7.r1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0243  */
    @Override // wg7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        Canvas canvas2;
        float f4;
        float f5;
        int i;
        dg2 dg2Var;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        xg7 xg7Var;
        float f10;
        float f11;
        ArrayList arrayList;
        float f12;
        float f13;
        float f14;
        vh7 vh7Var;
        rx1 rx1Var;
        float f15;
        wf2 wf2Var;
        float f16;
        float f17;
        float f18;
        float f19;
        zod zodVar;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        rx1 rx1Var2;
        float f27;
        int i2;
        float f28;
        int i3;
        dg2 dg2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f29;
        wf2 wf2Var2;
        float f30;
        float f31;
        float f32;
        float f33;
        sh7 sh7Var;
        float f34;
        float f35;
        int i5;
        boolean z3;
        float f36;
        float f37;
        float f38;
        int u0;
        vh7 vh7Var2;
        int u02;
        float f39;
        float f40;
        float f41;
        RectF rectF;
        float f42;
        int i6;
        StaticLayout staticLayout;
        float f43;
        int i7;
        float f44;
        oo9 oo9Var = this.t;
        float y = oo9Var.getY();
        xg7 xg7Var2 = this.u;
        float y2 = (y - xg7Var2.getY()) + oo9Var.getMeasuredHeight();
        float x = this.z - xg7Var2.getX();
        float y3 = this.A - xg7Var2.getY();
        wf2 wf2Var3 = this.s;
        int textX = wf2Var3.getTextX();
        dg2 dg2Var3 = wf2Var3.Hb;
        ImageReceiver imageReceiver2 = wf2Var3.b8;
        ArrayList arrayList2 = wf2Var3.sc;
        this.J = textX;
        this.K = wf2Var3.getTextY();
        if (wf2Var3.getMessageObject().m1 == this.x) {
            float x2 = (oo9Var.getX() + wf2Var3.getX()) - xg7Var2.getX();
            float top = ((oo9Var.getTop() + (wf2Var3.getPaddingTop() + wf2Var3.getTop())) - xg7Var2.getY()) - (this.U - oo9Var.getPaddingBottom());
            float interpolation = ye2.V.getInterpolation(this.a);
            float f45 = this.a;
            float f46 = f45 > 0.4f ? 1.0f : f45 / 0.4f;
            float f47 = 1.0f - f46;
            float f48 = f46;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f45 / 0.14f);
                f = y2;
                float j = sw2.j(this.a, 0.08f, 0.16f, 1.0f, 0.0f);
                f2 = min;
                f3 = ayb.B(j, 2.0f, 3.0f, j * j);
            } else {
                f = y2;
                f2 = f47;
                f3 = f48;
            }
            float interpolation2 = d93.g.getInterpolation(d93.h.getInterpolation(this.a));
            float f49 = this.J + x2;
            float f50 = this.K + top;
            float f51 = 1.0f - interpolation2;
            int measuredHeight = (int) ((f * interpolation2) + (xg7Var2.getMeasuredHeight() * f51));
            boolean z4 = wf2Var3.getBottom() - an.M(4.0f) > oo9Var.getMeasuredHeight() && (((float) wf2Var3.getMeasuredHeight()) + top) - ((float) an.M(8.0f)) > ((float) measuredHeight) && xg7Var2.getMeasuredHeight() > 0;
            if (z4) {
                float max = Math.max(0.0f, top);
                float measuredWidth = xg7Var2.getMeasuredWidth();
                float measuredHeight2 = xg7Var2.getMeasuredHeight();
                f5 = f49;
                f4 = x2;
                dg2Var = dg2Var3;
                f6 = f48;
                i = measuredHeight;
                f8 = 3.0f;
                f9 = 2.0f;
                xg7Var = xg7Var2;
                f11 = top;
                f7 = f51;
                imageReceiver = imageReceiver2;
                f10 = f50;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, max, measuredWidth, measuredHeight2, e38.d4, 31);
            } else {
                canvas2 = canvas;
                f4 = x2;
                f5 = f49;
                i = measuredHeight;
                dg2Var = dg2Var3;
                f6 = f48;
                f7 = f51;
                f8 = 3.0f;
                f9 = 2.0f;
                imageReceiver = imageReceiver2;
                xg7Var = xg7Var2;
                f10 = f50;
                f11 = top;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
            }
            canvas2.save();
            float y4 = oo9Var.getY();
            rx1 rx1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + rx1Var3.Y9) - xg7Var.getY()) - an.M(f8), xg7Var.getMeasuredWidth(), xg7Var.getMeasuredHeight());
            canvas2.save();
            float f52 = this.l;
            float backgroundDrawableLeft = f4 + wf2Var3.getBackgroundDrawableLeft() + ((f13 - (f5 - f52)) * f7);
            float backgroundDrawableTop = wf2Var3.getBackgroundDrawableTop() + f11;
            float f53 = 1.0f - f14;
            float y5 = (backgroundDrawableTop * f14) + ((this.j - xg7Var.getY()) * f53);
            float f54 = ayb.f(backgroundDrawableTop, wf2Var3.getBackgroundDrawableBottom() - wf2Var3.getBackgroundDrawableTop(), f14, (this.y - xg7Var.getY()) * f53);
            int M = (int) ((an.M(4.0f) * f7) + f4 + wf2Var3.getBackgroundDrawableRight());
            vh7 vh7Var3 = this.k;
            float f55 = f12;
            vg7 S1 = !vh7Var3.S2() ? wf2Var3.S1(true) : null;
            if (S1 != null) {
                f15 = f14;
                wf2Var3.setBackgroundTopY(xg7Var.getTop() - oo9Var.getTop());
                Drawable k = S1.k();
                if (f6 != 1.0f) {
                    vh7Var = vh7Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    rx1Var = rx1Var3;
                    if (ninePatchDrawable != null) {
                        wf2Var = wf2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f55 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                            k.draw(canvas2);
                            k.setAlpha(e38.d4);
                        }
                        S1.setAlpha((int) (f6 * 255.0f));
                        S1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                        S1.I = true;
                        S1.draw(canvas2);
                        S1.I = false;
                        S1.setAlpha(e38.d4);
                    }
                } else {
                    vh7Var = vh7Var3;
                    rx1Var = rx1Var3;
                }
                wf2Var = wf2Var3;
                if (k != null) {
                }
                S1.setAlpha((int) (f6 * 255.0f));
                S1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                S1.I = true;
                S1.draw(canvas2);
                S1.I = false;
                S1.setAlpha(e38.d4);
            } else {
                vh7Var = vh7Var3;
                rx1Var = rx1Var3;
                f15 = f14;
                wf2Var = wf2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (S1 != null) {
                if (vh7Var.a4()) {
                    canvas2.clipRect(an.M(4.0f) + backgroundDrawableLeft, an.M(4.0f) + y5, M - an.M(10.0f), f54 - an.M(4.0f));
                } else {
                    canvas2.clipRect(an.M(4.0f) + backgroundDrawableLeft, an.M(4.0f) + y5, M - an.M(4.0f), f54 - an.M(4.0f));
                }
            }
            float x3 = (oo9Var.getX() + wf2Var.getLeft()) - xg7Var.getX();
            float z5 = kl4.z(y3, f10, f53, f11);
            canvas2.translate(x3, z5);
            wf2 wf2Var4 = wf2Var;
            wf2Var4.C1(f6, canvas2, false);
            wf2Var4.j1(canvas2, f6);
            wf2Var4.V0(canvas2, f6);
            wf2Var4.R0(f6, canvas2, false);
            wf2Var4.s1(canvas2, f6, null);
            wf2Var4.W0(canvas2, f6);
            wf2Var4.g1(canvas2, f6);
            canvas2.restore();
            if (this.c) {
                rx1 rx1Var4 = rx1Var;
                ((kh2[]) rx1Var4.g0.b)[0].c.setAlpha(0.0f);
                ((kh2[]) rx1Var4.g0.b)[0].d.setAlpha(0.0f);
                int M2 = an.M(10.0f);
                float x4 = this.e - xg7Var.getX();
                float y6 = this.g - xg7Var.getY();
                i2 = M;
                float f56 = f4 + wf2Var4.c8;
                f16 = backgroundDrawableLeft;
                float f57 = wf2Var4.d8 + f11;
                ms9 ms9Var = wf2Var4.x8;
                if (ms9Var == null) {
                    ms9Var = new ms9(wf2Var4);
                    wf2Var4.x8 = ms9Var;
                }
                ms9Var.a(wf2Var4.getMessageObject(), wf2Var4.getCurrentUser(), wf2Var4.getCurrentChat(), this.O, 0);
                boolean d6 = vh7Var.d6();
                f19 = f10;
                krd krdVar = this.O;
                if (d6) {
                    u0 = ord.u0(ord.Id, krdVar);
                    f38 = x4;
                    b(ord.Gd);
                } else {
                    f38 = x4;
                    ms9 ms9Var2 = wf2Var4.x8;
                    if (ms9Var2 != null) {
                        u0 = ms9Var2.I.c;
                    } else if (vh7Var.a4()) {
                        u0 = ord.u0(ord.Nb, krdVar);
                        b(ord.Lb);
                    } else {
                        u0 = ord.u0(ord.Hd, krdVar);
                        b(ord.Fd);
                    }
                }
                if (vh7Var.d6()) {
                    f18 = f53;
                    f20 = f54;
                    vh7Var2 = vh7Var;
                    f17 = y5;
                    ms9 ms9Var3 = wf2Var4.x8;
                    if (ms9Var3 != null) {
                        u02 = ms9Var3.I.c;
                    } else {
                        if (vh7Var2.L2()) {
                            vh7 vh7Var4 = vh7Var2.C;
                            if (vh7Var4.D == 0 || !TextUtils.isEmpty(vh7Var4.z)) {
                                TLRPC.MessageMedia messageMedia = vh7Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    u02 = ord.u0(ord.Ob, krdVar);
                                }
                            }
                        }
                        u02 = ord.u0(ord.Pb, krdVar);
                    }
                } else if (!vh7Var.a4()) {
                    f18 = f53;
                    f20 = f54;
                    vh7Var2 = vh7Var;
                    f17 = y5;
                    if (!vh7Var2.q4()) {
                        int u03 = ord.u0(ord.Jd, krdVar);
                        if (!vh7Var2.m2) {
                            if (vh7Var2.L2()) {
                                vh7 vh7Var5 = vh7Var2.C;
                                if (vh7Var5.D != 0) {
                                }
                                if (!(vh7.r1(vh7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!wf2Var4.V7) {
                                u03 = ord.u0(ord.Kd, krdVar);
                                f43 = 0.6f;
                                u02 = gr2.f(f43, u03, ord.b(u03, u0));
                            }
                        }
                        f43 = 0.0f;
                        u02 = gr2.f(f43, u03, ord.b(u03, u0));
                    }
                    u02 = u0;
                } else if (vh7Var.q4()) {
                    f18 = f53;
                    f20 = f54;
                    vh7Var2 = vh7Var;
                    f17 = y5;
                    u02 = u0;
                } else {
                    int u04 = ord.u0(ord.Ob, krdVar);
                    vh7Var2 = vh7Var;
                    f17 = y5;
                    if (vh7Var2.m2) {
                        f18 = f53;
                    } else {
                        if (vh7Var2.L2()) {
                            vh7 vh7Var6 = vh7Var2.C;
                            f18 = f53;
                            if (vh7Var6.D != 0) {
                            }
                            if (!(vh7.r1(vh7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f18 = f53;
                        }
                        if (!wf2Var4.V7) {
                            i7 = ord.u0(ord.Pb, krdVar);
                            f44 = 0.6f;
                            f20 = f54;
                            u02 = gr2.f(f44, i7, ord.b(i7, u0));
                        }
                    }
                    i7 = u04;
                    f44 = 0.0f;
                    f20 = f54;
                    u02 = gr2.f(f44, i7, ord.b(i7, u0));
                }
                f22 = y3;
                f27 = f15;
                ord.T2.setColor(gr2.f(f27, this.i, u02));
                ord.S2.setColor(gr2.f(f27, this.h, u0));
                float M3 = wf2Var4.l8 ? f38 - an.M(44.0f) : f38;
                f26 = f55;
                float V1 = an.V1(M3, f56, f26);
                float V12 = an.V1((an.M(12.0f) * f27) + y6, f57, f27);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f39 = f56;
                    float M4 = an.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f39 = f56;
                }
                RectF rectF2 = an.P;
                rectF2.set(M3, y6, this.f + M3, an.M(35.0f) + y6);
                rectF2.offset(0.0f, an.M(12.0f) * f27);
                RectF rectF3 = wf2Var4.lb;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f4, z5);
                RectF rectF5 = this.Q;
                an.Z1(f26, rectF2, rectF4, rectF5);
                f21 = z5;
                f25 = f52;
                vh7 vh7Var7 = vh7Var2;
                float f58 = f6;
                wf2Var4.x8.e(canvas, rectF5, f58, wf2Var4.V7, wf2Var4.getMessageObject().d6());
                canvas2 = canvas;
                wf2Var4.x8.f(canvas2, rectF5, f58);
                if (wf2Var4.l8) {
                    canvas2.save();
                    float V13 = an.V1(an.M(35.0f), Math.min(rectF5.height() - an.M(10.0f), ord.T2.getTextSize() + ord.S2.getTextSize() + an.M(wf2Var4.V7 ? f8 : 7.0f)), f26);
                    float V14 = an.V1(V1, rectF5.left + an.M(8.0f), f26);
                    float f59 = rectF5.top;
                    if (!wf2Var4.V7 || (staticLayout = wf2Var4.Z7) == null) {
                        f40 = f58;
                    } else {
                        f40 = f58;
                        if (staticLayout.getLineCount() <= 1) {
                            i6 = 2;
                            float V15 = an.V1(V12, f59 + an.M(i6 + 5), f26);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.h0(V14, V15, V13, V13);
                            imageReceiver3.g(canvas2);
                            canvas2.restore();
                            f41 = V13;
                        }
                    }
                    i6 = 0;
                    float V152 = an.V1(V12, f59 + an.M(i6 + 5), f26);
                    ImageReceiver imageReceiver32 = imageReceiver;
                    imageReceiver32.h0(V14, V152, V13, V13);
                    imageReceiver32.g(canvas2);
                    canvas2.restore();
                    f41 = V13;
                } else {
                    f40 = f58;
                    f41 = 0.0f;
                }
                canvas2.save();
                float f60 = M2 * f26;
                canvas2.translate(f60, 0.0f);
                float f61 = -(vh7Var7.d6() ? an.M(6.0f) : an.M(1.0f));
                float M5 = vh7Var7.d6() ? an.M(1.0f) : an.M(f8);
                float f62 = (f39 - wf2Var4.j8) + f61;
                float V16 = an.V1(M3, (f39 - this.L) + f61, f26) + (wf2Var4.l8 ? an.M(f8) + f41 : 0.0f);
                if (wf2Var4.Y7 != null) {
                    canvas2.save();
                    canvas2.translate(V16, (M5 * f26) + V12);
                    int alpha = ord.S2.getAlpha();
                    ord.S2.setAlpha((int) (alpha * f26));
                    wf2Var4.Y7.draw(canvas2);
                    ord.S2.setAlpha(alpha);
                    i5b i5bVar = ((kh2[]) rx1Var4.g0.b)[0].c;
                    f23 = f40;
                    rx1Var2 = rx1Var4;
                    rectF = rectF5;
                    f42 = f60;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, i5bVar.getWidth(), i5bVar.getHeight(), (int) (f7 * 255.0f), 31);
                    i5bVar.setAlpha(1.0f);
                    i5bVar.draw(canvas2);
                    i5bVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    rx1Var2 = rx1Var4;
                    f23 = f40;
                    f42 = f60;
                }
                if (wf2Var4.V7 && wf2Var4.R7 != null) {
                    if (wf2Var4.x8.h() != wf2Var4.O7) {
                        Drawable drawable = wf2Var4.R7;
                        int h = wf2Var4.x8.h();
                        wf2Var4.O7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    wf2Var4.R7.setBounds((int) (((rectF.right - f42) - an.M((!wf2Var4.L ? 1 : 0) + 2)) - wf2Var4.R7.getIntrinsicWidth()), (int) (rectF.top + an.M((!wf2Var4.L ? 1 : 0) + 2)), (int) ((rectF.right - f42) - an.M((!wf2Var4.L ? 1 : 0) + 2)), (int) (rectF.top + an.M((!wf2Var4.L ? 1 : 0) + 2) + wf2Var4.R7.getIntrinsicHeight()));
                    wf2Var4.R7.setAlpha((int) (f26 * 255.0f));
                    wf2Var4.R7.draw(canvas2);
                }
                if (wf2Var4.Z7 != null) {
                    canvas2.save();
                    float V17 = an.V1(an.M(19.0f), ord.S2.getTextSize() + an.M(4.0f) + M5, f26) + V12;
                    if (wf2Var4.V7 && wf2Var4.l8) {
                        f62 -= an.M(f9);
                    }
                    if (wf2Var4.l8 && (!wf2Var4.V7 || wf2Var4.k8)) {
                        f62 = f41 + an.M(f8) + f62;
                    }
                    float f63 = f62;
                    if (wf2Var4.W7 && wf2Var4.X7 != null) {
                        float V18 = an.V1(M3 - wf2Var4.j8, f63, f26);
                        wf2Var4.X7.e((int) V18, an.M(f9) + ((int) V17), an.M(12.0f), an.M(12.0f));
                        ord.V1.setColor(ord.u0(vh7Var7.a4() ? ord.Eb : ord.ld, krdVar));
                        canvas2.drawCircle(V18 + an.M(6.0f), an.M(8.0f) + V17, an.M(5.0f), ord.V1);
                        wf2Var4.X7.h(-1, vh7Var7.a4() ? ord.kc : ord.ie, ord.e7);
                        CheckBoxBase checkBoxBase = wf2Var4.X7;
                        if (checkBoxBase.h != f27) {
                            checkBoxBase.h = f27;
                            checkBoxBase.b();
                        }
                        wf2Var4.X7.a(canvas2);
                    }
                    if (wf2Var4.W7) {
                        f63 += an.M(16.0f);
                    }
                    if (wf2Var4.k8 && wf2Var4.j8 > 0) {
                        f63 = ((rectF.right - an.M(8.0f)) - wf2Var4.Z7.getWidth()) - f42;
                    }
                    canvas2.translate(an.V1(M3 - wf2Var4.j8, f63, f26), V17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    r8b.d(canvas2, arrayList3);
                    zodVar = this;
                    f24 = f5;
                    ao.drawAnimatedEmojis(canvas2, wf2Var4.Z7, wf2Var4.ab, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    wf2Var4.Z7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        r8b r8bVar = (r8b) obj;
                        boolean z6 = r8bVar.p;
                        r8bVar.p = false;
                        if (z6) {
                            r8bVar.h(wf2Var4.Z7.getPaint().getColor());
                        }
                        r8bVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    zodVar = this;
                    f24 = f5;
                }
                canvas2.restore();
            } else {
                f16 = backgroundDrawableLeft;
                f17 = y5;
                f18 = f53;
                f19 = f10;
                zodVar = this;
                f20 = f54;
                f21 = z5;
                f22 = y3;
                f23 = f6;
                f24 = f5;
                f25 = f52;
                f26 = f55;
                rx1Var2 = rx1Var;
                f27 = f15;
                i2 = M;
            }
            canvas2.save();
            if (wf2Var4.getMessageObject() == null || wf2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f16 + an.M(4.0f), f17 + an.M(4.0f), i2 - an.M(4.0f), f20 - an.M(4.0f));
            }
            float f64 = (zodVar.D * f7) + f26;
            canvas2.save();
            float f65 = f13 * f7;
            float z7 = kl4.z(f24, f25, f26, f65);
            float f66 = f22 * f18;
            ArrayList arrayList4 = wf2Var4.getMessageObject().C2;
            sh7 sh7Var2 = zodVar.F;
            dg2 dg2Var4 = dg2Var;
            canvas2.translate(z7, ((sh7Var2.r(arrayList4, dg2Var4) + f19) * f27) + f66);
            float f67 = f64 * 1.0f;
            canvas2.scale(f64, f67, 0.0f, 0.0f);
            int i9 = zodVar.M;
            boolean z8 = zodVar.p;
            int i10 = zodVar.N;
            boolean z9 = zodVar.n;
            StaticLayout staticLayout2 = zodVar.q;
            if (!z9) {
                f28 = f67;
                i3 = i9;
                dg2Var2 = dg2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                wf2Var2 = wf2Var4;
                f30 = f2;
                f31 = f23;
                f32 = f65;
                f33 = f64;
                sh7Var = sh7Var2;
                staticLayout2.draw(canvas2);
                ao.drawAnimatedEmojis(canvas2, zodVar.q, zodVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z8) {
                int color = staticLayout2.getPaint().getColor();
                float f68 = f23;
                staticLayout2.getPaint().setColor(gr2.f(f68, i9, i10));
                z2 = z9;
                z = z8;
                dg2Var2 = dg2Var4;
                i4 = i10;
                f28 = f67;
                i3 = i9;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f2 * 255.0f), 31);
                staticLayout2.draw(canvas);
                f31 = f68;
                sh7Var = sh7Var2;
                float f69 = f2;
                f33 = f64;
                f29 = f27;
                wf2Var2 = wf2Var4;
                f32 = f65;
                ao.drawAnimatedEmojis(canvas, zodVar.q, zodVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f69);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f30 = f69;
            } else {
                sh7Var = sh7Var2;
                float f70 = f2;
                f33 = f64;
                f28 = f67;
                i3 = i9;
                dg2Var2 = dg2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                wf2Var2 = wf2Var4;
                f31 = f23;
                f32 = f65;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f70 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                ao.drawAnimatedEmojis(canvas2, zodVar.q, zodVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f70);
                f30 = f70;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = zodVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(kl4.z(f24, zodVar.m, f26, f32), ((sh7Var.r(wf2Var2.getMessageObject().C2, dg2Var2) + f19) * f29) + f66);
                f34 = f33;
                f35 = f28;
                canvas2.scale(f34, f35, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(gr2.p(gr2.f(f31, i3, i5), (int) (Color.alpha(color2) * f30)));
                    staticLayout3.draw(canvas2);
                    staticLayout3.getPaint().setColor(color2);
                } else {
                    i5 = i4;
                    int alpha2 = staticLayout3.getPaint().getAlpha();
                    staticLayout3.getPaint().setAlpha((int) (alpha2 * f30));
                    staticLayout3.draw(canvas2);
                    staticLayout3.getPaint().setAlpha(alpha2);
                }
                canvas2.restore();
            } else {
                f34 = f33;
                f35 = f28;
                i5 = i4;
            }
            if (z2) {
                canvas2.save();
                canvas2.translate(kl4.z(f13, f24, f7, (oo9Var.getX() + wf2Var2.getLeft()) - xg7Var.getX()), f21);
                canvas2.scale(f34, f35, wf2Var2.getTextX(), wf2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = ord.i2.getColor();
                ord.i2.setColor(i5);
                ArrayList arrayList5 = wf2Var2.getMessageObject().C2;
                wf2 wf2Var5 = wf2Var2;
                float f71 = wf2Var5.x0;
                dg2 dg2Var5 = wf2Var5.Hb;
                if (dg2Var5.o2) {
                    float f72 = dg2Var5.q2;
                    float f73 = dg2Var5.N1;
                    f37 = 1.0f;
                    f71 = (f71 * f73) + ((1.0f - f73) * f72);
                } else {
                    f37 = 1.0f;
                }
                float f74 = f71;
                float f75 = wf2Var5.r0;
                vh7 vh7Var8 = wf2Var5.W5;
                f36 = 0.0f;
                float f76 = f3;
                Canvas canvas3 = canvas2;
                z3 = false;
                wf2Var5.h1(f75, f74, canvas3, arrayList5, vh7Var8 == null ? 0.0f : vh7Var8.y2, true, f76, false, true, false, false);
                canvas2 = canvas3;
                wf2Var5.K0(canvas2, f76);
                if (ord.i2.getColor() != color3) {
                    ord.i2.setColor(color3);
                }
                canvas2.restore();
            } else {
                z3 = false;
                f36 = 0.0f;
                f37 = 1.0f;
            }
            canvas2.restore();
            if (z4) {
                float f77 = i;
                Matrix matrix = zodVar.v;
                matrix.setTranslate(f36, f77);
                zodVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f77, xg7Var.getMeasuredWidth(), xg7Var.getMeasuredHeight(), zodVar.w);
                canvas2.restore();
            }
            float f78 = zodVar.a;
            float f79 = f78 > 0.4f ? f37 : f78 / 0.4f;
            eu1 eu1Var = zodVar.H;
            if (f79 == f37) {
                eu1Var.setTextTransitionIsRunning(z3);
            }
            if (eu1Var.getSendButton().getVisibility() != 0 || f79 >= f37) {
                return;
            }
            View sendButton = eu1Var.getSendButton();
            ew1 ew1Var = rx1Var2.q1;
            PointF pointF = zodVar.P;
            ipe.b(sendButton, ew1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - xg7Var.getX(), pointF.y - xg7Var.getY());
            View sendButton2 = eu1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f37 - f79) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return ord.u0(i, this.O);
    }
}
