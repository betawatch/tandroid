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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ytb implements p97 {
    public final float A;
    public final kw1 B;
    public final LinearGradient C;
    public final float D;
    public final po E;
    public final ma7 F;
    public final NinePatchDrawable G;
    public final ys1 H;
    public final xm I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final iwb O;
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
    public final pa7 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final vd2 s;
    public final hf9 t;
    public final q97 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public ytb(vd2 vd2Var, kw1 kw1Var, hf9 hf9Var, q97 q97Var, iwb iwbVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        n97 N1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new po((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = iwbVar;
        if (vd2Var.getMessageObject().B2 == null || vd2Var.getMessageObject().B2.size() > 1 || vd2Var.getMessageObject().B2.isEmpty() || ((ma7) vd2Var.getMessageObject().B2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = vd2Var;
        this.t = hf9Var;
        this.u = q97Var;
        this.B = kw1Var;
        ys1 ys1Var = kw1Var.a0;
        this.H = ys1Var;
        if (ys1Var == null || ys1Var.getEditField() == null || ys1Var.getEditField().getLayout() == null) {
            return;
        }
        ys1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = vd2Var.getMessageObject();
        if (!vd2Var.getTransitionParams().w0) {
            vd2Var.draw(new Canvas());
        }
        vd2Var.setEnterTransitionInProgress(true);
        Editable editText = ys1Var.getEditText();
        CharSequence charSequence = vd2Var.getMessageObject().v;
        this.n = false;
        this.o = ys1Var.D6 != 0 && SystemClock.uptimeMillis() - ys1Var.D6 < 1500;
        ys1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = nwb.o2;
        Typeface typeface = bm.a;
        if (vd2Var.getMessageObject().P1 != 0) {
            boolean z = vd2Var.getMessageObject().P1 == vd2Var.getMessageObject().Q1;
            switch (Math.max(vd2Var.getMessageObject().P1, vd2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = nwb.y2[0];
                        break;
                    } else {
                        textPaint = nwb.y2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = nwb.y2[1];
                        break;
                    } else {
                        textPaint = nwb.y2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = nwb.y2[2];
                        break;
                    } else {
                        textPaint = nwb.y2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = nwb.y2[3];
                        break;
                    } else {
                        textPaint = nwb.y2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = nwb.y2[4];
                        break;
                    } else {
                        textPaint = nwb.y2[5];
                        break;
                    }
                default:
                    textPaint = nwb.y2[5];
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
            CharSequence M3 = bm.M3(editText, iArr);
            if (iArr[0] > 0) {
                i = ys1Var.getEditField().getLayout().getLineTop(ys1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                ys1Var.getEditField().getLayout().getLineBottom(ys1Var.getEditField().getLayout().getLineForOffset(M3.length() + iArr[0]));
            } else {
                i = 0;
            }
            bn.cloneSpans(charSequence);
            charSequence = dy3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = ys1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = ys1Var.getEditField().getLayout().getLineCount();
        int width = (int) (ys1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = bn.update(2, (View) null, this.I, staticLayout);
        prc.b(ys1Var.getEditField(), kw1Var.m1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((bm.M(10.0f) + f) - ys1Var.getEditField().getScrollY()) + i;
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
        if (this.H.Z0()) {
            this.j = M - bm.M(12.0f);
        }
        this.y = f + ys1Var.getEditField().getMeasuredHeight();
        ma7 ma7Var = (ma7) vd2Var.getMessageObject().B2.get(0);
        this.F = ma7Var;
        StaticLayout staticLayout3 = ma7Var.e;
        int i5 = nwb.Wc;
        double h = vo2.h(nwb.w0(i5, this.O));
        int i6 = nwb.Le;
        if (Math.abs(h - vo2.h(nwb.w0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = nwb.w0(i6, this.O);
        this.N = nwb.w0(i5, this.O);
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
                    spannableString2.setSpan(new m03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new m03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((ma7) vd2Var.getMessageObject().B2.get(0)).e.getWidth();
        boolean z3 = (vd2Var.getMessageObject().O1() == 0 || vd2Var.S7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            qua quaVar = ((ff2[]) kw1Var.c0.b)[0].c;
            prc.b(quaVar, kw1Var.m1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) quaVar.getParent()).getWidth();
            qua quaVar2 = ((ff2[]) kw1Var.c0.b)[0].d;
            prc.b(quaVar2, kw1Var.m1, this.P);
            float f4 = this.P.y;
            this.h = quaVar.getTextColor();
            this.i = quaVar2.getTextColor();
            this.j -= bm.M(46.0f);
        }
        this.U = hf9Var.getPaddingBottom() - (kw1Var.xd - ys1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, bm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = vd2Var.getMessageObject().m1;
        ys1Var.getEditField().setAlpha(0.0f);
        ys1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = vd2Var.S7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && vd2Var.S7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = vd2Var.S7.getWidth() - vd2Var.S7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new hl(this, ys1Var, q97Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        q97Var.a.add(this);
        q97Var.a();
        q97Var.c.invalidate();
        this.E.d();
        ofFloat.addListener(new zf5(this, q97Var, vd2Var, ys1Var, kw1Var));
        if (bna.o() != 2 || (N1 = vd2Var.N1(true)) == null) {
            return;
        }
        int w0 = nwb.w0(nwb.Je, this.O);
        Rect rect = N1.o;
        if (N1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(N1.b(50.0f), N1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(N1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            N1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            N1.c(canvas, paint3);
            N1.F = new NinePatchDrawable(createBitmap, a4f.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
            N1.setBounds(rect);
        }
        if (N1.G != w0) {
            N1.G = w0;
            N1.F.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
        }
        this.G = N1.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e0, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.z) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03f8, code lost:
    
        if ((pa7.o1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0449, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0461, code lost:
    
        if ((pa7.o1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0243  */
    @Override // p97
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
        ce2 ce2Var;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        q97 q97Var;
        float f10;
        float f11;
        ArrayList arrayList;
        float f12;
        float f13;
        float f14;
        pa7 pa7Var;
        kw1 kw1Var;
        float f15;
        vd2 vd2Var;
        int i2;
        float f16;
        float f17;
        float f18;
        float f19;
        ytb ytbVar;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        kw1 kw1Var2;
        float f27;
        float f28;
        int i3;
        ce2 ce2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f29;
        vd2 vd2Var2;
        float f30;
        float f31;
        float f32;
        float f33;
        ma7 ma7Var;
        float f34;
        float f35;
        int i5;
        boolean z3;
        float f36;
        float f37;
        float f38;
        int w0;
        pa7 pa7Var2;
        int w02;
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
        hf9 hf9Var = this.t;
        float y = hf9Var.getY();
        q97 q97Var2 = this.u;
        float y2 = (y - q97Var2.getY()) + hf9Var.getMeasuredHeight();
        float x = this.z - q97Var2.getX();
        float y3 = this.A - q97Var2.getY();
        vd2 vd2Var3 = this.s;
        int textX = vd2Var3.getTextX();
        ce2 ce2Var3 = vd2Var3.xb;
        ImageReceiver imageReceiver2 = vd2Var3.V7;
        ArrayList arrayList2 = vd2Var3.ic;
        this.J = textX;
        this.K = vd2Var3.getTextY();
        if (vd2Var3.getMessageObject().m1 == this.x) {
            float x2 = (hf9Var.getX() + vd2Var3.getX()) - q97Var2.getX();
            float top = ((hf9Var.getTop() + (vd2Var3.getPaddingTop() + vd2Var3.getTop())) - q97Var2.getY()) - (this.U - hf9Var.getPaddingBottom());
            float interpolation = zc2.V.getInterpolation(this.a);
            float f45 = this.a;
            float f46 = f45 > 0.4f ? 1.0f : f45 / 0.4f;
            float f47 = 1.0f - f46;
            float f48 = f46;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f45 / 0.14f);
                f = y2;
                float h = lu2.h(this.a, 0.08f, 0.16f, 1.0f, 0.0f);
                f2 = min;
                f3 = kwb.B(h, 2.0f, 3.0f, h * h);
            } else {
                f = y2;
                f2 = f47;
                f3 = f48;
            }
            float interpolation2 = t63.g.getInterpolation(t63.h.getInterpolation(this.a));
            float f49 = this.J + x2;
            float f50 = this.K + top;
            float f51 = 1.0f - interpolation2;
            int measuredHeight = (int) ((f * interpolation2) + (q97Var2.getMeasuredHeight() * f51));
            boolean z4 = vd2Var3.getBottom() - bm.M(4.0f) > hf9Var.getMeasuredHeight() && (((float) vd2Var3.getMeasuredHeight()) + top) - ((float) bm.M(8.0f)) > ((float) measuredHeight) && q97Var2.getMeasuredHeight() > 0;
            if (z4) {
                float max = Math.max(0.0f, top);
                float measuredWidth = q97Var2.getMeasuredWidth();
                float measuredHeight2 = q97Var2.getMeasuredHeight();
                f5 = f49;
                f4 = x2;
                ce2Var = ce2Var3;
                f6 = f48;
                i = measuredHeight;
                f8 = 3.0f;
                f9 = 2.0f;
                q97Var = q97Var2;
                f11 = top;
                f7 = f51;
                imageReceiver = imageReceiver2;
                f10 = f50;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, max, measuredWidth, measuredHeight2, dv7.d4, 31);
            } else {
                canvas2 = canvas;
                f4 = x2;
                f5 = f49;
                i = measuredHeight;
                ce2Var = ce2Var3;
                f6 = f48;
                f7 = f51;
                f8 = 3.0f;
                f9 = 2.0f;
                imageReceiver = imageReceiver2;
                q97Var = q97Var2;
                f10 = f50;
                f11 = top;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
            }
            canvas2.save();
            float y4 = hf9Var.getY();
            kw1 kw1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + kw1Var3.R9) - q97Var.getY()) - bm.M(f8), q97Var.getMeasuredWidth(), q97Var.getMeasuredHeight());
            canvas2.save();
            float f52 = this.l;
            float backgroundDrawableLeft = f4 + vd2Var3.getBackgroundDrawableLeft() + ((f13 - (f5 - f52)) * f7);
            float backgroundDrawableTop = vd2Var3.getBackgroundDrawableTop() + f11;
            float f53 = 1.0f - f14;
            float y5 = (backgroundDrawableTop * f14) + ((this.j - q97Var.getY()) * f53);
            float v = op9.v(backgroundDrawableTop, vd2Var3.getBackgroundDrawableBottom() - vd2Var3.getBackgroundDrawableTop(), f14, (this.y - q97Var.getY()) * f53);
            int M = (int) ((bm.M(4.0f) * f7) + f4 + vd2Var3.getBackgroundDrawableRight());
            pa7 pa7Var3 = this.k;
            float f54 = f12;
            n97 N1 = !pa7Var3.J2() ? vd2Var3.N1(true) : null;
            if (N1 != null) {
                f15 = f14;
                vd2Var3.setBackgroundTopY(q97Var.getTop() - hf9Var.getTop());
                Drawable k = N1.k();
                if (f6 != 1.0f) {
                    pa7Var = pa7Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    kw1Var = kw1Var3;
                    if (ninePatchDrawable != null) {
                        vd2Var = vd2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f54 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                            k.draw(canvas2);
                            k.setAlpha(dv7.d4);
                        }
                        N1.setAlpha((int) (f6 * 255.0f));
                        N1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                        N1.I = true;
                        N1.draw(canvas2);
                        N1.I = false;
                        N1.setAlpha(dv7.d4);
                    }
                } else {
                    pa7Var = pa7Var3;
                    kw1Var = kw1Var3;
                }
                vd2Var = vd2Var3;
                if (k != null) {
                }
                N1.setAlpha((int) (f6 * 255.0f));
                N1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                N1.I = true;
                N1.draw(canvas2);
                N1.I = false;
                N1.setAlpha(dv7.d4);
            } else {
                pa7Var = pa7Var3;
                kw1Var = kw1Var3;
                f15 = f14;
                vd2Var = vd2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (N1 != null) {
                if (pa7Var.P3()) {
                    canvas2.clipRect(bm.M(4.0f) + backgroundDrawableLeft, bm.M(4.0f) + y5, M - bm.M(10.0f), v - bm.M(4.0f));
                } else {
                    canvas2.clipRect(bm.M(4.0f) + backgroundDrawableLeft, bm.M(4.0f) + y5, M - bm.M(4.0f), v - bm.M(4.0f));
                }
            }
            float x3 = (hf9Var.getX() + vd2Var.getLeft()) - q97Var.getX();
            float A = bh4.A(y3, f10, f53, f11);
            canvas2.translate(x3, A);
            vd2 vd2Var4 = vd2Var;
            vd2Var4.z1(f6, canvas2, false);
            vd2Var4.g1(canvas2, f6);
            vd2Var4.T0(canvas2, f6);
            vd2Var4.P0(f6, canvas2, false);
            vd2Var4.p1(canvas2, f6, null);
            vd2Var4.U0(canvas2, f6);
            vd2Var4.d1(canvas2, f6);
            canvas2.restore();
            if (this.c) {
                kw1 kw1Var4 = kw1Var;
                ((ff2[]) kw1Var4.c0.b)[0].c.setAlpha(0.0f);
                ((ff2[]) kw1Var4.c0.b)[0].d.setAlpha(0.0f);
                int M2 = bm.M(10.0f);
                float x4 = this.e - q97Var.getX();
                float y6 = this.g - q97Var.getY();
                i2 = M;
                float f55 = f4 + vd2Var4.W7;
                f16 = backgroundDrawableLeft;
                float f56 = vd2Var4.X7 + f11;
                dj9 dj9Var = vd2Var4.r8;
                if (dj9Var == null) {
                    dj9Var = new dj9(vd2Var4);
                    vd2Var4.r8 = dj9Var;
                }
                dj9Var.a(vd2Var4.getMessageObject(), vd2Var4.getCurrentUser(), vd2Var4.getCurrentChat(), this.O, 0);
                boolean Q5 = pa7Var.Q5();
                f19 = f10;
                iwb iwbVar = this.O;
                if (Q5) {
                    w0 = nwb.w0(nwb.Od, iwbVar);
                    f38 = x4;
                    b(nwb.Md);
                } else {
                    f38 = x4;
                    dj9 dj9Var2 = vd2Var4.r8;
                    if (dj9Var2 != null) {
                        w0 = dj9Var2.I.c;
                    } else if (pa7Var.P3()) {
                        w0 = nwb.w0(nwb.Tb, iwbVar);
                        b(nwb.Rb);
                    } else {
                        w0 = nwb.w0(nwb.Nd, iwbVar);
                        b(nwb.Ld);
                    }
                }
                if (pa7Var.Q5()) {
                    f18 = f53;
                    f20 = v;
                    pa7Var2 = pa7Var;
                    f17 = y5;
                    dj9 dj9Var3 = vd2Var4.r8;
                    if (dj9Var3 != null) {
                        w02 = dj9Var3.I.c;
                    } else {
                        if (pa7Var2.C2()) {
                            pa7 pa7Var4 = pa7Var2.C;
                            if (pa7Var4.D == 0 || !TextUtils.isEmpty(pa7Var4.z)) {
                                TLRPC.MessageMedia messageMedia = pa7Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    w02 = nwb.w0(nwb.Ub, iwbVar);
                                }
                            }
                        }
                        w02 = nwb.w0(nwb.Vb, iwbVar);
                    }
                } else if (!pa7Var.P3()) {
                    f18 = f53;
                    f20 = v;
                    pa7Var2 = pa7Var;
                    f17 = y5;
                    if (!pa7Var2.f4()) {
                        int w03 = nwb.w0(nwb.Pd, iwbVar);
                        if (!pa7Var2.l2) {
                            if (pa7Var2.C2()) {
                                pa7 pa7Var5 = pa7Var2.C;
                                if (pa7Var5.D != 0) {
                                }
                                if (!(pa7.o1(pa7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!vd2Var4.P7) {
                                w03 = nwb.w0(nwb.Qd, iwbVar);
                                f43 = 0.6f;
                                w02 = vo2.f(f43, w03, nwb.b(w03, w0));
                            }
                        }
                        f43 = 0.0f;
                        w02 = vo2.f(f43, w03, nwb.b(w03, w0));
                    }
                    w02 = w0;
                } else if (pa7Var.f4()) {
                    f18 = f53;
                    f20 = v;
                    pa7Var2 = pa7Var;
                    f17 = y5;
                    w02 = w0;
                } else {
                    int w04 = nwb.w0(nwb.Ub, iwbVar);
                    pa7Var2 = pa7Var;
                    f17 = y5;
                    if (pa7Var2.l2) {
                        f18 = f53;
                    } else {
                        if (pa7Var2.C2()) {
                            pa7 pa7Var6 = pa7Var2.C;
                            f18 = f53;
                            if (pa7Var6.D != 0) {
                            }
                            if (!(pa7.o1(pa7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f18 = f53;
                        }
                        if (!vd2Var4.P7) {
                            i7 = nwb.w0(nwb.Vb, iwbVar);
                            f44 = 0.6f;
                            f20 = v;
                            w02 = vo2.f(f44, i7, nwb.b(i7, w0));
                        }
                    }
                    i7 = w04;
                    f44 = 0.0f;
                    f20 = v;
                    w02 = vo2.f(f44, i7, nwb.b(i7, w0));
                }
                f22 = y3;
                f27 = f15;
                nwb.Z2.setColor(vo2.f(f27, this.i, w02));
                nwb.Y2.setColor(vo2.f(f27, this.h, w0));
                float M3 = vd2Var4.f8 ? f38 - bm.M(44.0f) : f38;
                f26 = f54;
                float U1 = bm.U1(M3, f55, f26);
                float U12 = bm.U1((bm.M(12.0f) * f27) + y6, f56, f27);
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
                RectF rectF3 = vd2Var4.bb;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f4, A);
                RectF rectF5 = this.Q;
                bm.Y1(f26, rectF2, rectF4, rectF5);
                f21 = A;
                f25 = f52;
                pa7 pa7Var7 = pa7Var2;
                float f57 = f6;
                vd2Var4.r8.e(canvas, rectF5, f57, vd2Var4.P7, vd2Var4.getMessageObject().Q5());
                canvas2 = canvas;
                vd2Var4.r8.f(canvas2, rectF5, f57);
                if (vd2Var4.f8) {
                    canvas2.save();
                    float U13 = bm.U1(bm.M(35.0f), Math.min(rectF5.height() - bm.M(10.0f), nwb.Z2.getTextSize() + nwb.Y2.getTextSize() + bm.M(vd2Var4.P7 ? f8 : 7.0f)), f26);
                    float U14 = bm.U1(U1, rectF5.left + bm.M(8.0f), f26);
                    float f58 = rectF5.top;
                    if (!vd2Var4.P7 || (staticLayout = vd2Var4.T7) == null) {
                        f40 = f57;
                    } else {
                        f40 = f57;
                        if (staticLayout.getLineCount() <= 1) {
                            i6 = 2;
                            float U15 = bm.U1(U12, f58 + bm.M(i6 + 5), f26);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.i0(U14, U15, U13, U13);
                            imageReceiver3.h(canvas2, null);
                            canvas2.restore();
                            f41 = U13;
                        }
                    }
                    i6 = 0;
                    float U152 = bm.U1(U12, f58 + bm.M(i6 + 5), f26);
                    ImageReceiver imageReceiver32 = imageReceiver;
                    imageReceiver32.i0(U14, U152, U13, U13);
                    imageReceiver32.h(canvas2, null);
                    canvas2.restore();
                    f41 = U13;
                } else {
                    f40 = f57;
                    f41 = 0.0f;
                }
                canvas2.save();
                float f59 = M2 * f26;
                canvas2.translate(f59, 0.0f);
                float f60 = -(pa7Var7.Q5() ? bm.M(6.0f) : bm.M(1.0f));
                float M5 = pa7Var7.Q5() ? bm.M(1.0f) : bm.M(f8);
                float f61 = (f39 - vd2Var4.d8) + f60;
                float U16 = bm.U1(M3, (f39 - this.L) + f60, f26) + (vd2Var4.f8 ? bm.M(f8) + f41 : 0.0f);
                if (vd2Var4.S7 != null) {
                    canvas2.save();
                    canvas2.translate(U16, (M5 * f26) + U12);
                    int alpha = nwb.Y2.getAlpha();
                    nwb.Y2.setAlpha((int) (alpha * f26));
                    vd2Var4.S7.draw(canvas2);
                    nwb.Y2.setAlpha(alpha);
                    qua quaVar = ((ff2[]) kw1Var4.c0.b)[0].c;
                    f23 = f40;
                    kw1Var2 = kw1Var4;
                    rectF = rectF5;
                    f42 = f59;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, quaVar.getWidth(), quaVar.getHeight(), (int) (f7 * 255.0f), 31);
                    quaVar.setAlpha(1.0f);
                    quaVar.draw(canvas2);
                    quaVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    kw1Var2 = kw1Var4;
                    f23 = f40;
                    f42 = f59;
                }
                if (vd2Var4.P7 && vd2Var4.L7 != null) {
                    if (vd2Var4.r8.h() != vd2Var4.I7) {
                        Drawable drawable = vd2Var4.L7;
                        int h2 = vd2Var4.r8.h();
                        vd2Var4.I7 = h2;
                        drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                    }
                    vd2Var4.L7.setBounds((int) (((rectF.right - f42) - bm.M((!vd2Var4.I ? 1 : 0) + 2)) - vd2Var4.L7.getIntrinsicWidth()), (int) (rectF.top + bm.M((!vd2Var4.I ? 1 : 0) + 2)), (int) ((rectF.right - f42) - bm.M((!vd2Var4.I ? 1 : 0) + 2)), (int) (rectF.top + bm.M((!vd2Var4.I ? 1 : 0) + 2) + vd2Var4.L7.getIntrinsicHeight()));
                    vd2Var4.L7.setAlpha((int) (f26 * 255.0f));
                    vd2Var4.L7.draw(canvas2);
                }
                if (vd2Var4.T7 != null) {
                    canvas2.save();
                    float U17 = bm.U1(bm.M(19.0f), nwb.Y2.getTextSize() + bm.M(4.0f) + M5, f26) + U12;
                    if (vd2Var4.P7 && vd2Var4.f8) {
                        f61 -= bm.M(f9);
                    }
                    if (vd2Var4.f8 && (!vd2Var4.P7 || vd2Var4.e8)) {
                        f61 = f41 + bm.M(f8) + f61;
                    }
                    float f62 = f61;
                    if (vd2Var4.Q7 && vd2Var4.R7 != null) {
                        float U18 = bm.U1(M3 - vd2Var4.d8, f62, f26);
                        vd2Var4.R7.e((int) U18, bm.M(f9) + ((int) U17), bm.M(12.0f), bm.M(12.0f));
                        nwb.X1.setColor(nwb.w0(pa7Var7.P3() ? nwb.Kb : nwb.rd, iwbVar));
                        canvas2.drawCircle(U18 + bm.M(6.0f), bm.M(8.0f) + U17, bm.M(5.0f), nwb.X1);
                        vd2Var4.R7.h(-1, pa7Var7.P3() ? nwb.qc : nwb.oe, nwb.k7);
                        CheckBoxBase checkBoxBase = vd2Var4.R7;
                        if (checkBoxBase.h != f27) {
                            checkBoxBase.h = f27;
                            checkBoxBase.b();
                        }
                        vd2Var4.R7.a(canvas2);
                    }
                    if (vd2Var4.Q7) {
                        f62 += bm.M(16.0f);
                    }
                    if (vd2Var4.e8 && vd2Var4.d8 > 0) {
                        f62 = ((rectF.right - bm.M(8.0f)) - vd2Var4.T7.getWidth()) - f42;
                    }
                    canvas2.translate(bm.U1(M3 - vd2Var4.d8, f62, f26), U17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    wxa.d(canvas2, arrayList3);
                    ytbVar = this;
                    f24 = f5;
                    bn.drawAnimatedEmojis(canvas2, vd2Var4.T7, vd2Var4.Qa, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    vd2Var4.T7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        wxa wxaVar = (wxa) obj;
                        boolean z5 = wxaVar.p;
                        wxaVar.p = false;
                        if (z5) {
                            wxaVar.h(vd2Var4.T7.getPaint().getColor());
                        }
                        wxaVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    ytbVar = this;
                    f24 = f5;
                }
                canvas2.restore();
            } else {
                i2 = M;
                f16 = backgroundDrawableLeft;
                f17 = y5;
                f18 = f53;
                f19 = f10;
                ytbVar = this;
                f20 = v;
                f21 = A;
                f22 = y3;
                f23 = f6;
                f24 = f5;
                f25 = f52;
                f26 = f54;
                kw1Var2 = kw1Var;
                f27 = f15;
            }
            canvas2.save();
            if (vd2Var4.getMessageObject() == null || vd2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f16 + bm.M(4.0f), f17 + bm.M(4.0f), i2 - bm.M(4.0f), f20 - bm.M(4.0f));
            }
            float f63 = (ytbVar.D * f7) + f26;
            canvas2.save();
            float f64 = f13 * f7;
            float A2 = bh4.A(f24, f25, f26, f64);
            float f65 = f22 * f18;
            ArrayList arrayList4 = vd2Var4.getMessageObject().B2;
            ma7 ma7Var2 = ytbVar.F;
            ce2 ce2Var4 = ce2Var;
            canvas2.translate(A2, ((ma7Var2.r(arrayList4, ce2Var4) + f19) * f27) + f65);
            float f66 = f63 * 1.0f;
            canvas2.scale(f63, f66, 0.0f, 0.0f);
            int i9 = ytbVar.M;
            boolean z6 = ytbVar.p;
            int i10 = ytbVar.N;
            boolean z7 = ytbVar.n;
            StaticLayout staticLayout2 = ytbVar.q;
            if (!z7) {
                f28 = f66;
                i3 = i9;
                ce2Var2 = ce2Var4;
                z = z6;
                i4 = i10;
                z2 = z7;
                f29 = f27;
                vd2Var2 = vd2Var4;
                f30 = f2;
                f31 = f23;
                f32 = f64;
                f33 = f63;
                ma7Var = ma7Var2;
                staticLayout2.draw(canvas2);
                bn.drawAnimatedEmojis(canvas2, ytbVar.q, ytbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z6) {
                int color = staticLayout2.getPaint().getColor();
                float f67 = f23;
                staticLayout2.getPaint().setColor(vo2.f(f67, i9, i10));
                z2 = z7;
                z = z6;
                ce2Var2 = ce2Var4;
                i4 = i10;
                f28 = f66;
                i3 = i9;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f2 * 255.0f), 31);
                staticLayout2.draw(canvas);
                ma7Var = ma7Var2;
                float f68 = f2;
                f33 = f63;
                f29 = f27;
                vd2Var2 = vd2Var4;
                f32 = f64;
                f31 = f67;
                bn.drawAnimatedEmojis(canvas, ytbVar.q, ytbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f68);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f30 = f68;
            } else {
                ma7Var = ma7Var2;
                float f69 = f2;
                f33 = f63;
                f28 = f66;
                i3 = i9;
                ce2Var2 = ce2Var4;
                z = z6;
                i4 = i10;
                z2 = z7;
                f29 = f27;
                vd2Var2 = vd2Var4;
                f31 = f23;
                f32 = f64;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f69 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                bn.drawAnimatedEmojis(canvas2, ytbVar.q, ytbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f69);
                f30 = f69;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = ytbVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(bh4.A(f24, ytbVar.m, f26, f32), ((ma7Var.r(vd2Var2.getMessageObject().B2, ce2Var2) + f19) * f29) + f65);
                f34 = f33;
                f35 = f28;
                canvas2.scale(f34, f35, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(vo2.o(vo2.f(f31, i3, i5), (int) (Color.alpha(color2) * f30)));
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
                canvas2.translate(bh4.A(f13, f24, f7, (hf9Var.getX() + vd2Var2.getLeft()) - q97Var.getX()), f21);
                canvas2.scale(f34, f35, vd2Var2.getTextX(), vd2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = nwb.o2.getColor();
                nwb.o2.setColor(i5);
                ArrayList arrayList5 = vd2Var2.getMessageObject().B2;
                vd2 vd2Var5 = vd2Var2;
                float f70 = vd2Var5.t0;
                ce2 ce2Var5 = vd2Var5.xb;
                if (ce2Var5.m2) {
                    float f71 = ce2Var5.o2;
                    float f72 = ce2Var5.L1;
                    f37 = 1.0f;
                    f70 = (f70 * f72) + ((1.0f - f72) * f71);
                } else {
                    f37 = 1.0f;
                }
                float f73 = f70;
                float f74 = vd2Var5.n0;
                pa7 pa7Var8 = vd2Var5.S5;
                f36 = 0.0f;
                float f75 = f3;
                Canvas canvas3 = canvas2;
                z3 = false;
                vd2Var5.e1(f74, f73, canvas3, arrayList5, pa7Var8 == null ? 0.0f : pa7Var8.x2, true, f75, false, true, false, false);
                canvas2 = canvas3;
                vd2Var5.I0(canvas2, f75);
                if (nwb.o2.getColor() != color3) {
                    nwb.o2.setColor(color3);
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
                Matrix matrix = ytbVar.v;
                matrix.setTranslate(f36, f76);
                ytbVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f76, q97Var.getMeasuredWidth(), q97Var.getMeasuredHeight(), ytbVar.w);
                canvas2.restore();
            }
            float f77 = ytbVar.a;
            float f78 = f77 > 0.4f ? f37 : f77 / 0.4f;
            ys1 ys1Var = ytbVar.H;
            if (f78 == f37) {
                ys1Var.setTextTransitionIsRunning(z3);
            }
            if (ys1Var.getSendButton().getVisibility() != 0 || f78 >= f37) {
                return;
            }
            View sendButton = ys1Var.getSendButton();
            yu1 yu1Var = kw1Var2.m1;
            PointF pointF = ytbVar.P;
            prc.b(sendButton, yu1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - q97Var.getX(), pointF.y - q97Var.getY());
            View sendButton2 = ys1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f37 - f78) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return nwb.w0(i, this.O);
    }
}
