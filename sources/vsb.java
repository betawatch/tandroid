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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vsb implements e87 {
    public final float A;
    public final bw1 B;
    public final LinearGradient C;
    public final float D;
    public final co E;
    public final b97 F;
    public final NinePatchDrawable G;
    public final ns1 H;
    public final lm I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final hvb O;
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
    public final e97 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final ld2 s;
    public final td9 t;
    public final f87 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public vsb(ld2 ld2Var, bw1 bw1Var, td9 td9Var, f87 f87Var, hvb hvbVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        d87 O1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new co((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = hvbVar;
        if (ld2Var.getMessageObject().B2 == null || ld2Var.getMessageObject().B2.size() > 1 || ld2Var.getMessageObject().B2.isEmpty() || ((b97) ld2Var.getMessageObject().B2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = ld2Var;
        this.t = td9Var;
        this.u = f87Var;
        this.B = bw1Var;
        ns1 ns1Var = bw1Var.a0;
        this.H = ns1Var;
        if (ns1Var == null || ns1Var.getEditField() == null || ns1Var.getEditField().getLayout() == null) {
            return;
        }
        ns1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = ld2Var.getMessageObject();
        if (!ld2Var.getTransitionParams().w0) {
            ld2Var.draw(new Canvas());
        }
        ld2Var.setEnterTransitionInProgress(true);
        Editable editText = ns1Var.getEditText();
        CharSequence charSequence = ld2Var.getMessageObject().v;
        this.n = false;
        this.o = ns1Var.F6 != 0 && SystemClock.uptimeMillis() - ns1Var.F6 < 1500;
        ns1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = lvb.o2;
        Typeface typeface = pl.a;
        if (ld2Var.getMessageObject().P1 != 0) {
            boolean z = ld2Var.getMessageObject().P1 == ld2Var.getMessageObject().Q1;
            switch (Math.max(ld2Var.getMessageObject().P1, ld2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = lvb.y2[0];
                        break;
                    } else {
                        textPaint = lvb.y2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = lvb.y2[1];
                        break;
                    } else {
                        textPaint = lvb.y2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = lvb.y2[2];
                        break;
                    } else {
                        textPaint = lvb.y2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = lvb.y2[3];
                        break;
                    } else {
                        textPaint = lvb.y2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = lvb.y2[4];
                        break;
                    } else {
                        textPaint = lvb.y2[5];
                        break;
                    }
                default:
                    textPaint = lvb.y2[5];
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
            CharSequence L3 = pl.L3(editText, iArr);
            if (iArr[0] > 0) {
                i = ns1Var.getEditField().getLayout().getLineTop(ns1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                ns1Var.getEditField().getLayout().getLineBottom(ns1Var.getEditField().getLayout().getLineForOffset(L3.length() + iArr[0]));
            } else {
                i = 0;
            }
            pm.cloneSpans(charSequence);
            charSequence = ux3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = ns1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = ns1Var.getEditField().getLayout().getLineCount();
        int width = (int) (ns1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = pm.update(2, (View) null, this.I, staticLayout);
        pqc.b(ns1Var.getEditField(), bw1Var.m1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((pl.M(10.0f) + f) - ns1Var.getEditField().getScrollY()) + i;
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
        float M = pl.M(4.0f) + f;
        this.j = M;
        if (this.H.Z0()) {
            this.j = M - pl.M(12.0f);
        }
        this.y = f + ns1Var.getEditField().getMeasuredHeight();
        b97 b97Var = (b97) ld2Var.getMessageObject().B2.get(0);
        this.F = b97Var;
        StaticLayout staticLayout3 = b97Var.e;
        int i5 = lvb.Wc;
        double h = mo2.h(lvb.v0(i5, this.O));
        int i6 = lvb.Le;
        if (Math.abs(h - mo2.h(lvb.v0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = lvb.v0(i6, this.O);
        this.N = lvb.v0(i5, this.O);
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
                    spannableString2.setSpan(new c03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new c03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((b97) ld2Var.getMessageObject().B2.get(0)).e.getWidth();
        boolean z3 = (ld2Var.getMessageObject().O1() == 0 || ld2Var.T7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            gta gtaVar = ((we2[]) bw1Var.c0.b)[0].c;
            pqc.b(gtaVar, bw1Var.m1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) gtaVar.getParent()).getWidth();
            gta gtaVar2 = ((we2[]) bw1Var.c0.b)[0].d;
            pqc.b(gtaVar2, bw1Var.m1, this.P);
            float f4 = this.P.y;
            this.h = gtaVar.getTextColor();
            this.i = gtaVar2.getTextColor();
            this.j -= pl.M(46.0f);
        }
        this.U = td9Var.getPaddingBottom() - (bw1Var.xd - ns1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, pl.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = ld2Var.getMessageObject().m1;
        ns1Var.getEditField().setAlpha(0.0f);
        ns1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = ld2Var.T7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && ld2Var.T7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = ld2Var.T7.getWidth() - ld2Var.T7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new vk(this, ns1Var, f87Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        f87Var.a.add(this);
        f87Var.a();
        f87Var.c.invalidate();
        this.E.d();
        ofFloat.addListener(new oe5(this, f87Var, ld2Var, ns1Var, bw1Var));
        if (tla.o() != 2 || (O1 = ld2Var.O1(true)) == null) {
            return;
        }
        int v0 = lvb.v0(lvb.Je, this.O);
        Rect rect = O1.o;
        if (O1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(O1.b(50.0f), O1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(O1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            O1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            O1.c(canvas, paint3);
            O1.F = new NinePatchDrawable(createBitmap, a3f.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
            O1.setBounds(rect);
        }
        if (O1.G != v0) {
            O1.G = v0;
            O1.F.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        }
        this.G = O1.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e0, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.z) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03f8, code lost:
    
        if ((e97.o1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0449, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0461, code lost:
    
        if ((e97.o1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0243  */
    @Override // e87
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
        sd2 sd2Var;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        f87 f87Var;
        float f10;
        float f11;
        ArrayList arrayList;
        float f12;
        float f13;
        float f14;
        e97 e97Var;
        bw1 bw1Var;
        float f15;
        ld2 ld2Var;
        int i2;
        float f16;
        float f17;
        float f18;
        float f19;
        vsb vsbVar;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        bw1 bw1Var2;
        float f27;
        float f28;
        int i3;
        sd2 sd2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f29;
        ld2 ld2Var2;
        float f30;
        float f31;
        float f32;
        float f33;
        b97 b97Var;
        float f34;
        float f35;
        int i5;
        boolean z3;
        float f36;
        float f37;
        float f38;
        int v0;
        e97 e97Var2;
        int v02;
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
        td9 td9Var = this.t;
        float y = td9Var.getY();
        f87 f87Var2 = this.u;
        float y2 = (y - f87Var2.getY()) + td9Var.getMeasuredHeight();
        float x = this.z - f87Var2.getX();
        float y3 = this.A - f87Var2.getY();
        ld2 ld2Var3 = this.s;
        int textX = ld2Var3.getTextX();
        sd2 sd2Var3 = ld2Var3.yb;
        ImageReceiver imageReceiver2 = ld2Var3.W7;
        ArrayList arrayList2 = ld2Var3.jc;
        this.J = textX;
        this.K = ld2Var3.getTextY();
        if (ld2Var3.getMessageObject().m1 == this.x) {
            float x2 = (td9Var.getX() + ld2Var3.getX()) - f87Var2.getX();
            float top = ((td9Var.getTop() + (ld2Var3.getPaddingTop() + ld2Var3.getTop())) - f87Var2.getY()) - (this.U - td9Var.getPaddingBottom());
            float interpolation = pc2.V.getInterpolation(this.a);
            float f45 = this.a;
            float f46 = f45 > 0.4f ? 1.0f : f45 / 0.4f;
            float f47 = 1.0f - f46;
            float f48 = f46;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f45 / 0.14f);
                f = y2;
                float i8 = zt2.i(this.a, 0.08f, 0.16f, 1.0f, 0.0f);
                f2 = min;
                f3 = wub.B(i8, 2.0f, 3.0f, i8 * i8);
            } else {
                f = y2;
                f2 = f47;
                f3 = f48;
            }
            float interpolation2 = j63.g.getInterpolation(j63.h.getInterpolation(this.a));
            float f49 = this.J + x2;
            float f50 = this.K + top;
            float f51 = 1.0f - interpolation2;
            int measuredHeight = (int) ((f * interpolation2) + (f87Var2.getMeasuredHeight() * f51));
            boolean z4 = ld2Var3.getBottom() - pl.M(4.0f) > td9Var.getMeasuredHeight() && (((float) ld2Var3.getMeasuredHeight()) + top) - ((float) pl.M(8.0f)) > ((float) measuredHeight) && f87Var2.getMeasuredHeight() > 0;
            if (z4) {
                float max = Math.max(0.0f, top);
                float measuredWidth = f87Var2.getMeasuredWidth();
                float measuredHeight2 = f87Var2.getMeasuredHeight();
                f5 = f49;
                f4 = x2;
                sd2Var = sd2Var3;
                f6 = f48;
                i = measuredHeight;
                f8 = 3.0f;
                f9 = 2.0f;
                f87Var = f87Var2;
                f11 = top;
                f7 = f51;
                imageReceiver = imageReceiver2;
                f10 = f50;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, max, measuredWidth, measuredHeight2, rt7.d4, 31);
            } else {
                canvas2 = canvas;
                f4 = x2;
                f5 = f49;
                i = measuredHeight;
                sd2Var = sd2Var3;
                f6 = f48;
                f7 = f51;
                f8 = 3.0f;
                f9 = 2.0f;
                imageReceiver = imageReceiver2;
                f87Var = f87Var2;
                f10 = f50;
                f11 = top;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
            }
            canvas2.save();
            float y4 = td9Var.getY();
            bw1 bw1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + bw1Var3.R9) - f87Var.getY()) - pl.M(f8), f87Var.getMeasuredWidth(), f87Var.getMeasuredHeight());
            canvas2.save();
            float f52 = this.l;
            float backgroundDrawableLeft = f4 + ld2Var3.getBackgroundDrawableLeft() + ((f13 - (f5 - f52)) * f7);
            float backgroundDrawableTop = ld2Var3.getBackgroundDrawableTop() + f11;
            float f53 = 1.0f - f14;
            float y5 = (backgroundDrawableTop * f14) + ((this.j - f87Var.getY()) * f53);
            float u = io9.u(backgroundDrawableTop, ld2Var3.getBackgroundDrawableBottom() - ld2Var3.getBackgroundDrawableTop(), f14, (this.y - f87Var.getY()) * f53);
            int M = (int) ((pl.M(4.0f) * f7) + f4 + ld2Var3.getBackgroundDrawableRight());
            e97 e97Var3 = this.k;
            float f54 = f12;
            d87 O1 = !e97Var3.J2() ? ld2Var3.O1(true) : null;
            if (O1 != null) {
                f15 = f14;
                ld2Var3.setBackgroundTopY(f87Var.getTop() - td9Var.getTop());
                Drawable k = O1.k();
                if (f6 != 1.0f) {
                    e97Var = e97Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    bw1Var = bw1Var3;
                    if (ninePatchDrawable != null) {
                        ld2Var = ld2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f54 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                            k.draw(canvas2);
                            k.setAlpha(rt7.d4);
                        }
                        O1.setAlpha((int) (f6 * 255.0f));
                        O1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                        O1.I = true;
                        O1.draw(canvas2);
                        O1.I = false;
                        O1.setAlpha(rt7.d4);
                    }
                } else {
                    e97Var = e97Var3;
                    bw1Var = bw1Var3;
                }
                ld2Var = ld2Var3;
                if (k != null) {
                }
                O1.setAlpha((int) (f6 * 255.0f));
                O1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                O1.I = true;
                O1.draw(canvas2);
                O1.I = false;
                O1.setAlpha(rt7.d4);
            } else {
                e97Var = e97Var3;
                bw1Var = bw1Var3;
                f15 = f14;
                ld2Var = ld2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (O1 != null) {
                if (e97Var.P3()) {
                    canvas2.clipRect(pl.M(4.0f) + backgroundDrawableLeft, pl.M(4.0f) + y5, M - pl.M(10.0f), u - pl.M(4.0f));
                } else {
                    canvas2.clipRect(pl.M(4.0f) + backgroundDrawableLeft, pl.M(4.0f) + y5, M - pl.M(4.0f), u - pl.M(4.0f));
                }
            }
            float x3 = (td9Var.getX() + ld2Var.getLeft()) - f87Var.getX();
            float A = tg4.A(y3, f10, f53, f11);
            canvas2.translate(x3, A);
            ld2 ld2Var4 = ld2Var;
            ld2Var4.A1(f6, canvas2, false);
            ld2Var4.h1(canvas2, f6);
            ld2Var4.U0(canvas2, f6);
            ld2Var4.Q0(f6, canvas2, false);
            ld2Var4.q1(canvas2, f6, null);
            ld2Var4.V0(canvas2, f6);
            ld2Var4.e1(canvas2, f6);
            canvas2.restore();
            if (this.c) {
                bw1 bw1Var4 = bw1Var;
                ((we2[]) bw1Var4.c0.b)[0].c.setAlpha(0.0f);
                ((we2[]) bw1Var4.c0.b)[0].d.setAlpha(0.0f);
                int M2 = pl.M(10.0f);
                float x4 = this.e - f87Var.getX();
                float y6 = this.g - f87Var.getY();
                i2 = M;
                float f55 = f4 + ld2Var4.X7;
                f16 = backgroundDrawableLeft;
                float f56 = ld2Var4.Y7 + f11;
                ph9 ph9Var = ld2Var4.s8;
                if (ph9Var == null) {
                    ph9Var = new ph9(ld2Var4);
                    ld2Var4.s8 = ph9Var;
                }
                ph9Var.a(ld2Var4.getMessageObject(), ld2Var4.getCurrentUser(), ld2Var4.getCurrentChat(), this.O, 0);
                boolean Q5 = e97Var.Q5();
                f19 = f10;
                hvb hvbVar = this.O;
                if (Q5) {
                    v0 = lvb.v0(lvb.Od, hvbVar);
                    f38 = x4;
                    b(lvb.Md);
                } else {
                    f38 = x4;
                    ph9 ph9Var2 = ld2Var4.s8;
                    if (ph9Var2 != null) {
                        v0 = ph9Var2.I.c;
                    } else if (e97Var.P3()) {
                        v0 = lvb.v0(lvb.Tb, hvbVar);
                        b(lvb.Rb);
                    } else {
                        v0 = lvb.v0(lvb.Nd, hvbVar);
                        b(lvb.Ld);
                    }
                }
                if (e97Var.Q5()) {
                    f18 = f53;
                    f20 = u;
                    e97Var2 = e97Var;
                    f17 = y5;
                    ph9 ph9Var3 = ld2Var4.s8;
                    if (ph9Var3 != null) {
                        v02 = ph9Var3.I.c;
                    } else {
                        if (e97Var2.C2()) {
                            e97 e97Var4 = e97Var2.C;
                            if (e97Var4.D == 0 || !TextUtils.isEmpty(e97Var4.z)) {
                                TLRPC.MessageMedia messageMedia = e97Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    v02 = lvb.v0(lvb.Ub, hvbVar);
                                }
                            }
                        }
                        v02 = lvb.v0(lvb.Vb, hvbVar);
                    }
                } else if (!e97Var.P3()) {
                    f18 = f53;
                    f20 = u;
                    e97Var2 = e97Var;
                    f17 = y5;
                    if (!e97Var2.f4()) {
                        int v03 = lvb.v0(lvb.Pd, hvbVar);
                        if (!e97Var2.l2) {
                            if (e97Var2.C2()) {
                                e97 e97Var5 = e97Var2.C;
                                if (e97Var5.D != 0) {
                                }
                                if (!(e97.o1(e97Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!ld2Var4.Q7) {
                                v03 = lvb.v0(lvb.Qd, hvbVar);
                                f43 = 0.6f;
                                v02 = mo2.f(f43, v03, lvb.b(v03, v0));
                            }
                        }
                        f43 = 0.0f;
                        v02 = mo2.f(f43, v03, lvb.b(v03, v0));
                    }
                    v02 = v0;
                } else if (e97Var.f4()) {
                    f18 = f53;
                    f20 = u;
                    e97Var2 = e97Var;
                    f17 = y5;
                    v02 = v0;
                } else {
                    int v04 = lvb.v0(lvb.Ub, hvbVar);
                    e97Var2 = e97Var;
                    f17 = y5;
                    if (e97Var2.l2) {
                        f18 = f53;
                    } else {
                        if (e97Var2.C2()) {
                            e97 e97Var6 = e97Var2.C;
                            f18 = f53;
                            if (e97Var6.D != 0) {
                            }
                            if (!(e97.o1(e97Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f18 = f53;
                        }
                        if (!ld2Var4.Q7) {
                            i7 = lvb.v0(lvb.Vb, hvbVar);
                            f44 = 0.6f;
                            f20 = u;
                            v02 = mo2.f(f44, i7, lvb.b(i7, v0));
                        }
                    }
                    i7 = v04;
                    f44 = 0.0f;
                    f20 = u;
                    v02 = mo2.f(f44, i7, lvb.b(i7, v0));
                }
                f22 = y3;
                f27 = f15;
                lvb.Z2.setColor(mo2.f(f27, this.i, v02));
                lvb.Y2.setColor(mo2.f(f27, this.h, v0));
                float M3 = ld2Var4.g8 ? f38 - pl.M(44.0f) : f38;
                f26 = f54;
                float T1 = pl.T1(M3, f55, f26);
                float T12 = pl.T1((pl.M(12.0f) * f27) + y6, f56, f27);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f39 = f55;
                    float M4 = pl.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f39 = f55;
                }
                RectF rectF2 = pl.P;
                rectF2.set(M3, y6, this.f + M3, pl.M(35.0f) + y6);
                rectF2.offset(0.0f, pl.M(12.0f) * f27);
                RectF rectF3 = ld2Var4.cb;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f4, A);
                RectF rectF5 = this.Q;
                pl.X1(f26, rectF2, rectF4, rectF5);
                f21 = A;
                f25 = f52;
                e97 e97Var7 = e97Var2;
                float f57 = f6;
                ld2Var4.s8.e(canvas, rectF5, f57, ld2Var4.Q7, ld2Var4.getMessageObject().Q5());
                canvas2 = canvas;
                ld2Var4.s8.f(canvas2, rectF5, f57);
                if (ld2Var4.g8) {
                    canvas2.save();
                    float T13 = pl.T1(pl.M(35.0f), Math.min(rectF5.height() - pl.M(10.0f), lvb.Z2.getTextSize() + lvb.Y2.getTextSize() + pl.M(ld2Var4.Q7 ? f8 : 7.0f)), f26);
                    float T14 = pl.T1(T1, rectF5.left + pl.M(8.0f), f26);
                    float f58 = rectF5.top;
                    if (!ld2Var4.Q7 || (staticLayout = ld2Var4.U7) == null) {
                        f40 = f57;
                    } else {
                        f40 = f57;
                        if (staticLayout.getLineCount() <= 1) {
                            i6 = 2;
                            float T15 = pl.T1(T12, f58 + pl.M(i6 + 5), f26);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.i0(T14, T15, T13, T13);
                            imageReceiver3.h(canvas2, null);
                            canvas2.restore();
                            f41 = T13;
                        }
                    }
                    i6 = 0;
                    float T152 = pl.T1(T12, f58 + pl.M(i6 + 5), f26);
                    ImageReceiver imageReceiver32 = imageReceiver;
                    imageReceiver32.i0(T14, T152, T13, T13);
                    imageReceiver32.h(canvas2, null);
                    canvas2.restore();
                    f41 = T13;
                } else {
                    f40 = f57;
                    f41 = 0.0f;
                }
                canvas2.save();
                float f59 = M2 * f26;
                canvas2.translate(f59, 0.0f);
                float f60 = -(e97Var7.Q5() ? pl.M(6.0f) : pl.M(1.0f));
                float M5 = e97Var7.Q5() ? pl.M(1.0f) : pl.M(f8);
                float f61 = (f39 - ld2Var4.e8) + f60;
                float T16 = pl.T1(M3, (f39 - this.L) + f60, f26) + (ld2Var4.g8 ? pl.M(f8) + f41 : 0.0f);
                if (ld2Var4.T7 != null) {
                    canvas2.save();
                    canvas2.translate(T16, (M5 * f26) + T12);
                    int alpha = lvb.Y2.getAlpha();
                    lvb.Y2.setAlpha((int) (alpha * f26));
                    ld2Var4.T7.draw(canvas2);
                    lvb.Y2.setAlpha(alpha);
                    gta gtaVar = ((we2[]) bw1Var4.c0.b)[0].c;
                    f23 = f40;
                    bw1Var2 = bw1Var4;
                    rectF = rectF5;
                    f42 = f59;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, gtaVar.getWidth(), gtaVar.getHeight(), (int) (f7 * 255.0f), 31);
                    gtaVar.setAlpha(1.0f);
                    gtaVar.draw(canvas2);
                    gtaVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    bw1Var2 = bw1Var4;
                    f23 = f40;
                    f42 = f59;
                }
                if (ld2Var4.Q7 && ld2Var4.M7 != null) {
                    if (ld2Var4.s8.h() != ld2Var4.J7) {
                        Drawable drawable = ld2Var4.M7;
                        int h = ld2Var4.s8.h();
                        ld2Var4.J7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    ld2Var4.M7.setBounds((int) (((rectF.right - f42) - pl.M((!ld2Var4.J ? 1 : 0) + 2)) - ld2Var4.M7.getIntrinsicWidth()), (int) (rectF.top + pl.M((!ld2Var4.J ? 1 : 0) + 2)), (int) ((rectF.right - f42) - pl.M((!ld2Var4.J ? 1 : 0) + 2)), (int) (rectF.top + pl.M((!ld2Var4.J ? 1 : 0) + 2) + ld2Var4.M7.getIntrinsicHeight()));
                    ld2Var4.M7.setAlpha((int) (f26 * 255.0f));
                    ld2Var4.M7.draw(canvas2);
                }
                if (ld2Var4.U7 != null) {
                    canvas2.save();
                    float T17 = pl.T1(pl.M(19.0f), lvb.Y2.getTextSize() + pl.M(4.0f) + M5, f26) + T12;
                    if (ld2Var4.Q7 && ld2Var4.g8) {
                        f61 -= pl.M(f9);
                    }
                    if (ld2Var4.g8 && (!ld2Var4.Q7 || ld2Var4.f8)) {
                        f61 = f41 + pl.M(f8) + f61;
                    }
                    float f62 = f61;
                    if (ld2Var4.R7 && ld2Var4.S7 != null) {
                        float T18 = pl.T1(M3 - ld2Var4.e8, f62, f26);
                        ld2Var4.S7.e((int) T18, pl.M(f9) + ((int) T17), pl.M(12.0f), pl.M(12.0f));
                        lvb.X1.setColor(lvb.v0(e97Var7.P3() ? lvb.Kb : lvb.rd, hvbVar));
                        canvas2.drawCircle(T18 + pl.M(6.0f), pl.M(8.0f) + T17, pl.M(5.0f), lvb.X1);
                        ld2Var4.S7.h(-1, e97Var7.P3() ? lvb.qc : lvb.oe, lvb.k7);
                        CheckBoxBase checkBoxBase = ld2Var4.S7;
                        if (checkBoxBase.h != f27) {
                            checkBoxBase.h = f27;
                            checkBoxBase.b();
                        }
                        ld2Var4.S7.a(canvas2);
                    }
                    if (ld2Var4.R7) {
                        f62 += pl.M(16.0f);
                    }
                    if (ld2Var4.f8 && ld2Var4.e8 > 0) {
                        f62 = ((rectF.right - pl.M(8.0f)) - ld2Var4.U7.getWidth()) - f42;
                    }
                    canvas2.translate(pl.T1(M3 - ld2Var4.e8, f62, f26), T17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    swa.d(canvas2, arrayList3);
                    vsbVar = this;
                    f24 = f5;
                    pm.drawAnimatedEmojis(canvas2, ld2Var4.U7, ld2Var4.Ra, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    ld2Var4.U7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = arrayList3.get(i9);
                        i9++;
                        swa swaVar = (swa) obj;
                        boolean z5 = swaVar.p;
                        swaVar.p = false;
                        if (z5) {
                            swaVar.i(ld2Var4.U7.getPaint().getColor());
                        }
                        swaVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    vsbVar = this;
                    f24 = f5;
                }
                canvas2.restore();
            } else {
                i2 = M;
                f16 = backgroundDrawableLeft;
                f17 = y5;
                f18 = f53;
                f19 = f10;
                vsbVar = this;
                f20 = u;
                f21 = A;
                f22 = y3;
                f23 = f6;
                f24 = f5;
                f25 = f52;
                f26 = f54;
                bw1Var2 = bw1Var;
                f27 = f15;
            }
            canvas2.save();
            if (ld2Var4.getMessageObject() == null || ld2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f16 + pl.M(4.0f), f17 + pl.M(4.0f), i2 - pl.M(4.0f), f20 - pl.M(4.0f));
            }
            float f63 = (vsbVar.D * f7) + f26;
            canvas2.save();
            float f64 = f13 * f7;
            float A2 = tg4.A(f24, f25, f26, f64);
            float f65 = f22 * f18;
            ArrayList arrayList4 = ld2Var4.getMessageObject().B2;
            b97 b97Var2 = vsbVar.F;
            sd2 sd2Var4 = sd2Var;
            canvas2.translate(A2, ((b97Var2.r(arrayList4, sd2Var4) + f19) * f27) + f65);
            float f66 = f63 * 1.0f;
            canvas2.scale(f63, f66, 0.0f, 0.0f);
            int i10 = vsbVar.M;
            boolean z6 = vsbVar.p;
            int i11 = vsbVar.N;
            boolean z7 = vsbVar.n;
            StaticLayout staticLayout2 = vsbVar.q;
            if (!z7) {
                f28 = f66;
                i3 = i10;
                sd2Var2 = sd2Var4;
                z = z6;
                i4 = i11;
                z2 = z7;
                f29 = f27;
                ld2Var2 = ld2Var4;
                f30 = f2;
                f31 = f23;
                f32 = f64;
                f33 = f63;
                b97Var = b97Var2;
                staticLayout2.draw(canvas2);
                pm.drawAnimatedEmojis(canvas2, vsbVar.q, vsbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z6) {
                int color = staticLayout2.getPaint().getColor();
                float f67 = f23;
                staticLayout2.getPaint().setColor(mo2.f(f67, i10, i11));
                z2 = z7;
                z = z6;
                sd2Var2 = sd2Var4;
                i4 = i11;
                f28 = f66;
                i3 = i10;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f2 * 255.0f), 31);
                staticLayout2.draw(canvas);
                b97Var = b97Var2;
                float f68 = f2;
                f33 = f63;
                f29 = f27;
                ld2Var2 = ld2Var4;
                f32 = f64;
                f31 = f67;
                pm.drawAnimatedEmojis(canvas, vsbVar.q, vsbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f68);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f30 = f68;
            } else {
                b97Var = b97Var2;
                float f69 = f2;
                f33 = f63;
                f28 = f66;
                i3 = i10;
                sd2Var2 = sd2Var4;
                z = z6;
                i4 = i11;
                z2 = z7;
                f29 = f27;
                ld2Var2 = ld2Var4;
                f31 = f23;
                f32 = f64;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f69 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                pm.drawAnimatedEmojis(canvas2, vsbVar.q, vsbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f69);
                f30 = f69;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = vsbVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(tg4.A(f24, vsbVar.m, f26, f32), ((b97Var.r(ld2Var2.getMessageObject().B2, sd2Var2) + f19) * f29) + f65);
                f34 = f33;
                f35 = f28;
                canvas2.scale(f34, f35, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(mo2.o(mo2.f(f31, i3, i5), (int) (Color.alpha(color2) * f30)));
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
                canvas2.translate(tg4.A(f13, f24, f7, (td9Var.getX() + ld2Var2.getLeft()) - f87Var.getX()), f21);
                canvas2.scale(f34, f35, ld2Var2.getTextX(), ld2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = lvb.o2.getColor();
                lvb.o2.setColor(i5);
                ArrayList arrayList5 = ld2Var2.getMessageObject().B2;
                ld2 ld2Var5 = ld2Var2;
                float f70 = ld2Var5.u0;
                sd2 sd2Var5 = ld2Var5.yb;
                if (sd2Var5.m2) {
                    float f71 = sd2Var5.o2;
                    float f72 = sd2Var5.L1;
                    f37 = 1.0f;
                    f70 = (f70 * f72) + ((1.0f - f72) * f71);
                } else {
                    f37 = 1.0f;
                }
                float f73 = f70;
                float f74 = ld2Var5.o0;
                e97 e97Var8 = ld2Var5.T5;
                f36 = 0.0f;
                float f75 = f3;
                Canvas canvas3 = canvas2;
                z3 = false;
                ld2Var5.f1(f74, f73, canvas3, arrayList5, e97Var8 == null ? 0.0f : e97Var8.x2, true, f75, false, true, false, false);
                canvas2 = canvas3;
                ld2Var5.J0(canvas2, f75);
                if (lvb.o2.getColor() != color3) {
                    lvb.o2.setColor(color3);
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
                Matrix matrix = vsbVar.v;
                matrix.setTranslate(f36, f76);
                vsbVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f76, f87Var.getMeasuredWidth(), f87Var.getMeasuredHeight(), vsbVar.w);
                canvas2.restore();
            }
            float f77 = vsbVar.a;
            float f78 = f77 > 0.4f ? f37 : f77 / 0.4f;
            ns1 ns1Var = vsbVar.H;
            if (f78 == f37) {
                ns1Var.setTextTransitionIsRunning(z3);
            }
            if (ns1Var.getSendButton().getVisibility() != 0 || f78 >= f37) {
                return;
            }
            View sendButton = ns1Var.getSendButton();
            pu1 pu1Var = bw1Var2.m1;
            PointF pointF = vsbVar.P;
            pqc.b(sendButton, pu1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - f87Var.getX(), pointF.y - f87Var.getY());
            View sendButton2 = ns1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f37 - f78) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return lvb.v0(i, this.O);
    }
}
