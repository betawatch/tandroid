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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class yxb implements fb7 {
    public final float A;
    public final zv1 B;
    public final LinearGradient C;
    public final float D;
    public final qo E;
    public final cc7 F;
    public final NinePatchDrawable G;
    public final ps1 H;
    public final xm I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final k0c O;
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
    public final fc7 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final yd2 s;
    public final bi9 t;
    public final gb7 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public yxb(yd2 yd2Var, zv1 zv1Var, bi9 bi9Var, gb7 gb7Var, k0c k0cVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        eb7 Q1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new qo((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = k0cVar;
        if (yd2Var.getMessageObject().C2 == null || yd2Var.getMessageObject().C2.size() > 1 || yd2Var.getMessageObject().C2.isEmpty() || ((cc7) yd2Var.getMessageObject().C2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = yd2Var;
        this.t = bi9Var;
        this.u = gb7Var;
        this.B = zv1Var;
        ps1 ps1Var = zv1Var.b0;
        this.H = ps1Var;
        if (ps1Var == null || ps1Var.getEditField() == null || ps1Var.getEditField().getLayout() == null) {
            return;
        }
        ps1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = yd2Var.getMessageObject();
        if (!yd2Var.getTransitionParams().w0) {
            yd2Var.draw(new Canvas());
        }
        yd2Var.setEnterTransitionInProgress(true);
        Editable editText = ps1Var.getEditText();
        CharSequence charSequence = yd2Var.getMessageObject().v;
        this.n = false;
        this.o = ps1Var.D6 != 0 && SystemClock.uptimeMillis() - ps1Var.D6 < 1500;
        ps1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = p0c.i2;
        Typeface typeface = bm.a;
        if (yd2Var.getMessageObject().P1 != 0) {
            boolean z = yd2Var.getMessageObject().P1 == yd2Var.getMessageObject().Q1;
            switch (Math.max(yd2Var.getMessageObject().P1, yd2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = p0c.s2[0];
                        break;
                    } else {
                        textPaint = p0c.s2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = p0c.s2[1];
                        break;
                    } else {
                        textPaint = p0c.s2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = p0c.s2[2];
                        break;
                    } else {
                        textPaint = p0c.s2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = p0c.s2[3];
                        break;
                    } else {
                        textPaint = p0c.s2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = p0c.s2[4];
                        break;
                    } else {
                        textPaint = p0c.s2[5];
                        break;
                    }
                default:
                    textPaint = p0c.s2[5];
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
            CharSequence N3 = bm.N3(editText, iArr);
            if (iArr[0] > 0) {
                i = ps1Var.getEditField().getLayout().getLineTop(ps1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                ps1Var.getEditField().getLayout().getLineBottom(ps1Var.getEditField().getLayout().getLineForOffset(N3.length() + iArr[0]));
            } else {
                i = 0;
            }
            bn.cloneSpans(charSequence);
            charSequence = sy3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = ps1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = ps1Var.getEditField().getLayout().getLineCount();
        int width = (int) (ps1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = bn.update(2, (View) null, this.I, staticLayout);
        rwc.b(ps1Var.getEditField(), zv1Var.n1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((bm.M(10.0f) + f) - ps1Var.getEditField().getScrollY()) + i;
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
        float M = bm.M(4.0f) + f;
        this.j = M;
        if (this.H.a1()) {
            this.j = M - bm.M(12.0f);
        }
        this.y = f + ps1Var.getEditField().getMeasuredHeight();
        cc7 cc7Var = (cc7) yd2Var.getMessageObject().C2.get(0);
        this.F = cc7Var;
        StaticLayout staticLayout3 = cc7Var.e;
        int i5 = p0c.Qc;
        double h = fp2.h(p0c.u0(i5, this.O));
        int i6 = p0c.Fe;
        if (Math.abs(h - fp2.h(p0c.u0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = p0c.u0(i6, this.O);
        this.N = p0c.u0(i5, this.O);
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
                    spannableString2.setSpan(new t03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new t03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((cc7) yd2Var.getMessageObject().C2.get(0)).e.getWidth();
        boolean z3 = (yd2Var.getMessageObject().R1() == 0 || yd2Var.V7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            xxa xxaVar = ((nf2[]) zv1Var.d0.b)[0].c;
            rwc.b(xxaVar, zv1Var.n1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) xxaVar.getParent()).getWidth();
            xxa xxaVar2 = ((nf2[]) zv1Var.d0.b)[0].d;
            rwc.b(xxaVar2, zv1Var.n1, this.P);
            float f4 = this.P.y;
            this.h = xxaVar.getTextColor();
            this.i = xxaVar2.getTextColor();
            this.j -= bm.M(46.0f);
        }
        this.U = bi9Var.getPaddingBottom() - (zv1Var.Dd - ps1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, bm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = yd2Var.getMessageObject().m1;
        ps1Var.getEditField().setAlpha(0.0f);
        ps1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = yd2Var.V7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && yd2Var.V7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = yd2Var.V7.getWidth() - yd2Var.V7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new hl(this, ps1Var, gb7Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        gb7Var.a.add(this);
        gb7Var.a();
        gb7Var.c.invalidate();
        this.E.d();
        ofFloat.addListener(new kh5(this, gb7Var, yd2Var, ps1Var, zv1Var));
        if (hqa.o() != 2 || (Q1 = yd2Var.Q1(true)) == null) {
            return;
        }
        int u0 = p0c.u0(p0c.De, this.O);
        Rect rect = Q1.o;
        if (Q1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(Q1.b(50.0f), Q1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(Q1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            Q1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            Q1.c(canvas, paint3);
            Q1.F = new NinePatchDrawable(createBitmap, f9f.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
            Q1.setBounds(rect);
        }
        if (Q1.G != u0) {
            Q1.G = u0;
            Q1.F.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        }
        this.G = Q1.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e0, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.z) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03f8, code lost:
    
        if ((fc7.r1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0449, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0461, code lost:
    
        if ((fc7.r1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0243  */
    @Override // fb7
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
        fe2 fe2Var;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        gb7 gb7Var;
        float f10;
        float f11;
        ArrayList arrayList;
        float f12;
        float f13;
        float f14;
        fc7 fc7Var;
        zv1 zv1Var;
        float f15;
        yd2 yd2Var;
        float f16;
        float f17;
        float f18;
        float f19;
        yxb yxbVar;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        zv1 zv1Var2;
        float f27;
        int i2;
        float f28;
        int i3;
        fe2 fe2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f29;
        yd2 yd2Var2;
        float f30;
        float f31;
        float f32;
        float f33;
        cc7 cc7Var;
        float f34;
        float f35;
        int i5;
        boolean z3;
        float f36;
        float f37;
        float f38;
        int u0;
        fc7 fc7Var2;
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
        bi9 bi9Var = this.t;
        float y = bi9Var.getY();
        gb7 gb7Var2 = this.u;
        float y2 = (y - gb7Var2.getY()) + bi9Var.getMeasuredHeight();
        float x = this.z - gb7Var2.getX();
        float y3 = this.A - gb7Var2.getY();
        yd2 yd2Var3 = this.s;
        int textX = yd2Var3.getTextX();
        fe2 fe2Var3 = yd2Var3.Ab;
        ImageReceiver imageReceiver2 = yd2Var3.Y7;
        ArrayList arrayList2 = yd2Var3.lc;
        this.J = textX;
        this.K = yd2Var3.getTextY();
        if (yd2Var3.getMessageObject().m1 == this.x) {
            float x2 = (bi9Var.getX() + yd2Var3.getX()) - gb7Var2.getX();
            float top = ((bi9Var.getTop() + (yd2Var3.getPaddingTop() + yd2Var3.getTop())) - gb7Var2.getY()) - (this.U - bi9Var.getPaddingBottom());
            float interpolation = bd2.V.getInterpolation(this.a);
            float f45 = this.a;
            float f46 = f45 > 0.4f ? 1.0f : f45 / 0.4f;
            float f47 = 1.0f - f46;
            float f48 = f46;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f45 / 0.14f);
                f = y2;
                float g = xu2.g(this.a, 0.08f, 0.16f, 1.0f, 0.0f);
                f2 = min;
                f3 = m0c.B(g, 2.0f, 3.0f, g * g);
            } else {
                f = y2;
                f2 = f47;
                f3 = f48;
            }
            float interpolation2 = a73.g.getInterpolation(a73.h.getInterpolation(this.a));
            float f49 = this.J + x2;
            float f50 = this.K + top;
            float f51 = 1.0f - interpolation2;
            int measuredHeight = (int) ((f * interpolation2) + (gb7Var2.getMeasuredHeight() * f51));
            boolean z4 = yd2Var3.getBottom() - bm.M(4.0f) > bi9Var.getMeasuredHeight() && (((float) yd2Var3.getMeasuredHeight()) + top) - ((float) bm.M(8.0f)) > ((float) measuredHeight) && gb7Var2.getMeasuredHeight() > 0;
            if (z4) {
                float max = Math.max(0.0f, top);
                float measuredWidth = gb7Var2.getMeasuredWidth();
                float measuredHeight2 = gb7Var2.getMeasuredHeight();
                f5 = f49;
                f4 = x2;
                fe2Var = fe2Var3;
                f6 = f48;
                i = measuredHeight;
                f8 = 3.0f;
                f9 = 2.0f;
                gb7Var = gb7Var2;
                f11 = top;
                f7 = f51;
                imageReceiver = imageReceiver2;
                f10 = f50;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, max, measuredWidth, measuredHeight2, xw7.d4, 31);
            } else {
                canvas2 = canvas;
                f4 = x2;
                f5 = f49;
                i = measuredHeight;
                fe2Var = fe2Var3;
                f6 = f48;
                f7 = f51;
                f8 = 3.0f;
                f9 = 2.0f;
                imageReceiver = imageReceiver2;
                gb7Var = gb7Var2;
                f10 = f50;
                f11 = top;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
            }
            canvas2.save();
            float y4 = bi9Var.getY();
            zv1 zv1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + zv1Var3.T9) - gb7Var.getY()) - bm.M(f8), gb7Var.getMeasuredWidth(), gb7Var.getMeasuredHeight());
            canvas2.save();
            float f52 = this.l;
            float backgroundDrawableLeft = f4 + yd2Var3.getBackgroundDrawableLeft() + ((f13 - (f5 - f52)) * f7);
            float backgroundDrawableTop = yd2Var3.getBackgroundDrawableTop() + f11;
            float f53 = 1.0f - f14;
            float y5 = (backgroundDrawableTop * f14) + ((this.j - gb7Var.getY()) * f53);
            float v = nu9.v(backgroundDrawableTop, yd2Var3.getBackgroundDrawableBottom() - yd2Var3.getBackgroundDrawableTop(), f14, (this.y - gb7Var.getY()) * f53);
            int M = (int) ((bm.M(4.0f) * f7) + f4 + yd2Var3.getBackgroundDrawableRight());
            fc7 fc7Var3 = this.k;
            float f54 = f12;
            eb7 Q1 = !fc7Var3.O2() ? yd2Var3.Q1(true) : null;
            if (Q1 != null) {
                f15 = f14;
                yd2Var3.setBackgroundTopY(gb7Var.getTop() - bi9Var.getTop());
                Drawable k = Q1.k();
                if (f6 != 1.0f) {
                    fc7Var = fc7Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    zv1Var = zv1Var3;
                    if (ninePatchDrawable != null) {
                        yd2Var = yd2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f54 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                            k.draw(canvas2);
                            k.setAlpha(xw7.d4);
                        }
                        Q1.setAlpha((int) (f6 * 255.0f));
                        Q1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                        Q1.I = true;
                        Q1.draw(canvas2);
                        Q1.I = false;
                        Q1.setAlpha(xw7.d4);
                    }
                } else {
                    fc7Var = fc7Var3;
                    zv1Var = zv1Var3;
                }
                yd2Var = yd2Var3;
                if (k != null) {
                }
                Q1.setAlpha((int) (f6 * 255.0f));
                Q1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                Q1.I = true;
                Q1.draw(canvas2);
                Q1.I = false;
                Q1.setAlpha(xw7.d4);
            } else {
                fc7Var = fc7Var3;
                zv1Var = zv1Var3;
                f15 = f14;
                yd2Var = yd2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (Q1 != null) {
                if (fc7Var.Y3()) {
                    canvas2.clipRect(bm.M(4.0f) + backgroundDrawableLeft, bm.M(4.0f) + y5, M - bm.M(10.0f), v - bm.M(4.0f));
                } else {
                    canvas2.clipRect(bm.M(4.0f) + backgroundDrawableLeft, bm.M(4.0f) + y5, M - bm.M(4.0f), v - bm.M(4.0f));
                }
            }
            float x3 = (bi9Var.getX() + yd2Var.getLeft()) - gb7Var.getX();
            float z5 = ho4.z(y3, f10, f53, f11);
            canvas2.translate(x3, z5);
            yd2 yd2Var4 = yd2Var;
            yd2Var4.z1(f6, canvas2, false);
            yd2Var4.h1(canvas2, f6);
            yd2Var4.U0(canvas2, f6);
            yd2Var4.Q0(f6, canvas2, false);
            yd2Var4.q1(canvas2, f6, null);
            yd2Var4.V0(canvas2, f6);
            yd2Var4.e1(canvas2, f6);
            canvas2.restore();
            if (this.c) {
                zv1 zv1Var4 = zv1Var;
                ((nf2[]) zv1Var4.d0.b)[0].c.setAlpha(0.0f);
                ((nf2[]) zv1Var4.d0.b)[0].d.setAlpha(0.0f);
                int M2 = bm.M(10.0f);
                float x4 = this.e - gb7Var.getX();
                float y6 = this.g - gb7Var.getY();
                i2 = M;
                float f55 = f4 + yd2Var4.Z7;
                f16 = backgroundDrawableLeft;
                float f56 = yd2Var4.a8 + f11;
                yl9 yl9Var = yd2Var4.u8;
                if (yl9Var == null) {
                    yl9Var = new yl9(yd2Var4);
                    yd2Var4.u8 = yl9Var;
                }
                yl9Var.a(yd2Var4.getMessageObject(), yd2Var4.getCurrentUser(), yd2Var4.getCurrentChat(), this.O, 0);
                boolean b6 = fc7Var.b6();
                f19 = f10;
                k0c k0cVar = this.O;
                if (b6) {
                    u0 = p0c.u0(p0c.Id, k0cVar);
                    f38 = x4;
                    b(p0c.Gd);
                } else {
                    f38 = x4;
                    yl9 yl9Var2 = yd2Var4.u8;
                    if (yl9Var2 != null) {
                        u0 = yl9Var2.I.c;
                    } else if (fc7Var.Y3()) {
                        u0 = p0c.u0(p0c.Nb, k0cVar);
                        b(p0c.Lb);
                    } else {
                        u0 = p0c.u0(p0c.Hd, k0cVar);
                        b(p0c.Fd);
                    }
                }
                if (fc7Var.b6()) {
                    f18 = f53;
                    f20 = v;
                    fc7Var2 = fc7Var;
                    f17 = y5;
                    yl9 yl9Var3 = yd2Var4.u8;
                    if (yl9Var3 != null) {
                        u02 = yl9Var3.I.c;
                    } else {
                        if (fc7Var2.H2()) {
                            fc7 fc7Var4 = fc7Var2.C;
                            if (fc7Var4.D == 0 || !TextUtils.isEmpty(fc7Var4.z)) {
                                TLRPC.MessageMedia messageMedia = fc7Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    u02 = p0c.u0(p0c.Ob, k0cVar);
                                }
                            }
                        }
                        u02 = p0c.u0(p0c.Pb, k0cVar);
                    }
                } else if (!fc7Var.Y3()) {
                    f18 = f53;
                    f20 = v;
                    fc7Var2 = fc7Var;
                    f17 = y5;
                    if (!fc7Var2.o4()) {
                        int u03 = p0c.u0(p0c.Jd, k0cVar);
                        if (!fc7Var2.m2) {
                            if (fc7Var2.H2()) {
                                fc7 fc7Var5 = fc7Var2.C;
                                if (fc7Var5.D != 0) {
                                }
                                if (!(fc7.r1(fc7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!yd2Var4.S7) {
                                u03 = p0c.u0(p0c.Kd, k0cVar);
                                f43 = 0.6f;
                                u02 = fp2.f(f43, u03, p0c.b(u03, u0));
                            }
                        }
                        f43 = 0.0f;
                        u02 = fp2.f(f43, u03, p0c.b(u03, u0));
                    }
                    u02 = u0;
                } else if (fc7Var.o4()) {
                    f18 = f53;
                    f20 = v;
                    fc7Var2 = fc7Var;
                    f17 = y5;
                    u02 = u0;
                } else {
                    int u04 = p0c.u0(p0c.Ob, k0cVar);
                    fc7Var2 = fc7Var;
                    f17 = y5;
                    if (fc7Var2.m2) {
                        f18 = f53;
                    } else {
                        if (fc7Var2.H2()) {
                            fc7 fc7Var6 = fc7Var2.C;
                            f18 = f53;
                            if (fc7Var6.D != 0) {
                            }
                            if (!(fc7.r1(fc7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f18 = f53;
                        }
                        if (!yd2Var4.S7) {
                            i7 = p0c.u0(p0c.Pb, k0cVar);
                            f44 = 0.6f;
                            f20 = v;
                            u02 = fp2.f(f44, i7, p0c.b(i7, u0));
                        }
                    }
                    i7 = u04;
                    f44 = 0.0f;
                    f20 = v;
                    u02 = fp2.f(f44, i7, p0c.b(i7, u0));
                }
                f22 = y3;
                f27 = f15;
                p0c.T2.setColor(fp2.f(f27, this.i, u02));
                p0c.S2.setColor(fp2.f(f27, this.h, u0));
                float M3 = yd2Var4.i8 ? f38 - bm.M(44.0f) : f38;
                f26 = f54;
                float V1 = bm.V1(M3, f55, f26);
                float V12 = bm.V1((bm.M(12.0f) * f27) + y6, f56, f27);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f39 = f55;
                    float M4 = bm.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f39 = f55;
                }
                RectF rectF2 = bm.P;
                rectF2.set(M3, y6, this.f + M3, bm.M(35.0f) + y6);
                rectF2.offset(0.0f, bm.M(12.0f) * f27);
                RectF rectF3 = yd2Var4.eb;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f4, z5);
                RectF rectF5 = this.Q;
                bm.Z1(f26, rectF2, rectF4, rectF5);
                f21 = z5;
                f25 = f52;
                fc7 fc7Var7 = fc7Var2;
                float f57 = f6;
                yd2Var4.u8.e(canvas, rectF5, f57, yd2Var4.S7, yd2Var4.getMessageObject().b6());
                canvas2 = canvas;
                yd2Var4.u8.f(canvas2, rectF5, f57);
                if (yd2Var4.i8) {
                    canvas2.save();
                    float V13 = bm.V1(bm.M(35.0f), Math.min(rectF5.height() - bm.M(10.0f), p0c.T2.getTextSize() + p0c.S2.getTextSize() + bm.M(yd2Var4.S7 ? f8 : 7.0f)), f26);
                    float V14 = bm.V1(V1, rectF5.left + bm.M(8.0f), f26);
                    float f58 = rectF5.top;
                    if (!yd2Var4.S7 || (staticLayout = yd2Var4.W7) == null) {
                        f40 = f57;
                    } else {
                        f40 = f57;
                        if (staticLayout.getLineCount() <= 1) {
                            i6 = 2;
                            float V15 = bm.V1(V12, f58 + bm.M(i6 + 5), f26);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.g0(V14, V15, V13, V13);
                            imageReceiver3.g(canvas2);
                            canvas2.restore();
                            f41 = V13;
                        }
                    }
                    i6 = 0;
                    float V152 = bm.V1(V12, f58 + bm.M(i6 + 5), f26);
                    ImageReceiver imageReceiver32 = imageReceiver;
                    imageReceiver32.g0(V14, V152, V13, V13);
                    imageReceiver32.g(canvas2);
                    canvas2.restore();
                    f41 = V13;
                } else {
                    f40 = f57;
                    f41 = 0.0f;
                }
                canvas2.save();
                float f59 = M2 * f26;
                canvas2.translate(f59, 0.0f);
                float f60 = -(fc7Var7.b6() ? bm.M(6.0f) : bm.M(1.0f));
                float M5 = fc7Var7.b6() ? bm.M(1.0f) : bm.M(f8);
                float f61 = (f39 - yd2Var4.g8) + f60;
                float V16 = bm.V1(M3, (f39 - this.L) + f60, f26) + (yd2Var4.i8 ? bm.M(f8) + f41 : 0.0f);
                if (yd2Var4.V7 != null) {
                    canvas2.save();
                    canvas2.translate(V16, (M5 * f26) + V12);
                    int alpha = p0c.S2.getAlpha();
                    p0c.S2.setAlpha((int) (alpha * f26));
                    yd2Var4.V7.draw(canvas2);
                    p0c.S2.setAlpha(alpha);
                    xxa xxaVar = ((nf2[]) zv1Var4.d0.b)[0].c;
                    f23 = f40;
                    zv1Var2 = zv1Var4;
                    rectF = rectF5;
                    f42 = f59;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, xxaVar.getWidth(), xxaVar.getHeight(), (int) (f7 * 255.0f), 31);
                    xxaVar.setAlpha(1.0f);
                    xxaVar.draw(canvas2);
                    xxaVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    zv1Var2 = zv1Var4;
                    f23 = f40;
                    f42 = f59;
                }
                if (yd2Var4.S7 && yd2Var4.O7 != null) {
                    if (yd2Var4.u8.h() != yd2Var4.L7) {
                        Drawable drawable = yd2Var4.O7;
                        int h = yd2Var4.u8.h();
                        yd2Var4.L7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    yd2Var4.O7.setBounds((int) (((rectF.right - f42) - bm.M((!yd2Var4.I ? 1 : 0) + 2)) - yd2Var4.O7.getIntrinsicWidth()), (int) (rectF.top + bm.M((!yd2Var4.I ? 1 : 0) + 2)), (int) ((rectF.right - f42) - bm.M((!yd2Var4.I ? 1 : 0) + 2)), (int) (rectF.top + bm.M((!yd2Var4.I ? 1 : 0) + 2) + yd2Var4.O7.getIntrinsicHeight()));
                    yd2Var4.O7.setAlpha((int) (f26 * 255.0f));
                    yd2Var4.O7.draw(canvas2);
                }
                if (yd2Var4.W7 != null) {
                    canvas2.save();
                    float V17 = bm.V1(bm.M(19.0f), p0c.S2.getTextSize() + bm.M(4.0f) + M5, f26) + V12;
                    if (yd2Var4.S7 && yd2Var4.i8) {
                        f61 -= bm.M(f9);
                    }
                    if (yd2Var4.i8 && (!yd2Var4.S7 || yd2Var4.h8)) {
                        f61 = f41 + bm.M(f8) + f61;
                    }
                    float f62 = f61;
                    if (yd2Var4.T7 && yd2Var4.U7 != null) {
                        float V18 = bm.V1(M3 - yd2Var4.g8, f62, f26);
                        yd2Var4.U7.e((int) V18, bm.M(f9) + ((int) V17), bm.M(12.0f), bm.M(12.0f));
                        p0c.V1.setColor(p0c.u0(fc7Var7.Y3() ? p0c.Eb : p0c.ld, k0cVar));
                        canvas2.drawCircle(V18 + bm.M(6.0f), bm.M(8.0f) + V17, bm.M(5.0f), p0c.V1);
                        yd2Var4.U7.h(-1, fc7Var7.Y3() ? p0c.kc : p0c.ie, p0c.e7);
                        CheckBoxBase checkBoxBase = yd2Var4.U7;
                        if (checkBoxBase.h != f27) {
                            checkBoxBase.h = f27;
                            checkBoxBase.b();
                        }
                        yd2Var4.U7.a(canvas2);
                    }
                    if (yd2Var4.T7) {
                        f62 += bm.M(16.0f);
                    }
                    if (yd2Var4.h8 && yd2Var4.g8 > 0) {
                        f62 = ((rectF.right - bm.M(8.0f)) - yd2Var4.W7.getWidth()) - f42;
                    }
                    canvas2.translate(bm.V1(M3 - yd2Var4.g8, f62, f26), V17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    d1b.d(canvas2, arrayList3);
                    yxbVar = this;
                    f24 = f5;
                    bn.drawAnimatedEmojis(canvas2, yd2Var4.W7, yd2Var4.Ta, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    yd2Var4.W7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        d1b d1bVar = (d1b) obj;
                        boolean z6 = d1bVar.p;
                        d1bVar.p = false;
                        if (z6) {
                            d1bVar.h(yd2Var4.W7.getPaint().getColor());
                        }
                        d1bVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    yxbVar = this;
                    f24 = f5;
                }
                canvas2.restore();
            } else {
                f16 = backgroundDrawableLeft;
                f17 = y5;
                f18 = f53;
                f19 = f10;
                yxbVar = this;
                f20 = v;
                f21 = z5;
                f22 = y3;
                f23 = f6;
                f24 = f5;
                f25 = f52;
                f26 = f54;
                zv1Var2 = zv1Var;
                f27 = f15;
                i2 = M;
            }
            canvas2.save();
            if (yd2Var4.getMessageObject() == null || yd2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f16 + bm.M(4.0f), f17 + bm.M(4.0f), i2 - bm.M(4.0f), f20 - bm.M(4.0f));
            }
            float f63 = (yxbVar.D * f7) + f26;
            canvas2.save();
            float f64 = f13 * f7;
            float z7 = ho4.z(f24, f25, f26, f64);
            float f65 = f22 * f18;
            ArrayList arrayList4 = yd2Var4.getMessageObject().C2;
            cc7 cc7Var2 = yxbVar.F;
            fe2 fe2Var4 = fe2Var;
            canvas2.translate(z7, ((cc7Var2.r(arrayList4, fe2Var4) + f19) * f27) + f65);
            float f66 = f63 * 1.0f;
            canvas2.scale(f63, f66, 0.0f, 0.0f);
            int i9 = yxbVar.M;
            boolean z8 = yxbVar.p;
            int i10 = yxbVar.N;
            boolean z9 = yxbVar.n;
            StaticLayout staticLayout2 = yxbVar.q;
            if (!z9) {
                f28 = f66;
                i3 = i9;
                fe2Var2 = fe2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                yd2Var2 = yd2Var4;
                f30 = f2;
                f31 = f23;
                f32 = f64;
                f33 = f63;
                cc7Var = cc7Var2;
                staticLayout2.draw(canvas2);
                bn.drawAnimatedEmojis(canvas2, yxbVar.q, yxbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z8) {
                int color = staticLayout2.getPaint().getColor();
                float f67 = f23;
                staticLayout2.getPaint().setColor(fp2.f(f67, i9, i10));
                z2 = z9;
                z = z8;
                fe2Var2 = fe2Var4;
                i4 = i10;
                f28 = f66;
                i3 = i9;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f2 * 255.0f), 31);
                staticLayout2.draw(canvas);
                f31 = f67;
                cc7Var = cc7Var2;
                float f68 = f2;
                f33 = f63;
                f29 = f27;
                yd2Var2 = yd2Var4;
                f32 = f64;
                bn.drawAnimatedEmojis(canvas, yxbVar.q, yxbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f68);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f30 = f68;
            } else {
                cc7Var = cc7Var2;
                float f69 = f2;
                f33 = f63;
                f28 = f66;
                i3 = i9;
                fe2Var2 = fe2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                yd2Var2 = yd2Var4;
                f31 = f23;
                f32 = f64;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f69 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                bn.drawAnimatedEmojis(canvas2, yxbVar.q, yxbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f69);
                f30 = f69;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = yxbVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(ho4.z(f24, yxbVar.m, f26, f32), ((cc7Var.r(yd2Var2.getMessageObject().C2, fe2Var2) + f19) * f29) + f65);
                f34 = f33;
                f35 = f28;
                canvas2.scale(f34, f35, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(fp2.p(fp2.f(f31, i3, i5), (int) (Color.alpha(color2) * f30)));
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
                canvas2.translate(ho4.z(f13, f24, f7, (bi9Var.getX() + yd2Var2.getLeft()) - gb7Var.getX()), f21);
                canvas2.scale(f34, f35, yd2Var2.getTextX(), yd2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = p0c.i2.getColor();
                p0c.i2.setColor(i5);
                ArrayList arrayList5 = yd2Var2.getMessageObject().C2;
                yd2 yd2Var5 = yd2Var2;
                float f70 = yd2Var5.u0;
                fe2 fe2Var5 = yd2Var5.Ab;
                if (fe2Var5.m2) {
                    float f71 = fe2Var5.o2;
                    float f72 = fe2Var5.L1;
                    f37 = 1.0f;
                    f70 = (f70 * f72) + ((1.0f - f72) * f71);
                } else {
                    f37 = 1.0f;
                }
                float f73 = f70;
                float f74 = yd2Var5.o0;
                fc7 fc7Var8 = yd2Var5.T5;
                f36 = 0.0f;
                float f75 = f3;
                Canvas canvas3 = canvas2;
                z3 = false;
                yd2Var5.f1(f74, f73, canvas3, arrayList5, fc7Var8 == null ? 0.0f : fc7Var8.y2, true, f75, false, true, false, false);
                canvas2 = canvas3;
                yd2Var5.J0(canvas2, f75);
                if (p0c.i2.getColor() != color3) {
                    p0c.i2.setColor(color3);
                }
                canvas2.restore();
            } else {
                z3 = false;
                f36 = 0.0f;
                f37 = 1.0f;
            }
            canvas2.restore();
            if (z4) {
                float f76 = i;
                Matrix matrix = yxbVar.v;
                matrix.setTranslate(f36, f76);
                yxbVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f76, gb7Var.getMeasuredWidth(), gb7Var.getMeasuredHeight(), yxbVar.w);
                canvas2.restore();
            }
            float f77 = yxbVar.a;
            float f78 = f77 > 0.4f ? f37 : f77 / 0.4f;
            ps1 ps1Var = yxbVar.H;
            if (f78 == f37) {
                ps1Var.setTextTransitionIsRunning(z3);
            }
            if (ps1Var.getSendButton().getVisibility() != 0 || f78 >= f37) {
                return;
            }
            View sendButton = ps1Var.getSendButton();
            nu1 nu1Var = zv1Var2.n1;
            PointF pointF = yxbVar.P;
            rwc.b(sendButton, nu1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - gb7Var.getX(), pointF.y - gb7Var.getY());
            View sendButton2 = ps1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f37 - f78) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return p0c.u0(i, this.O);
    }
}
