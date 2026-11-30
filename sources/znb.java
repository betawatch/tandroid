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
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class znb implements z47 {
    public final float A;
    public final cv1 B;
    public final LinearGradient C;
    public final float D;
    public final on E;
    public final v57 F;
    public final NinePatchDrawable G;
    public final pr1 H;
    public final cm I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final kqb O;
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
    public final y57 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final ec2 s;
    public final l99 t;
    public final r12 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public znb(ec2 ec2Var, cv1 cv1Var, l99 l99Var, r12 r12Var, kqb kqbVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        y47 O1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new on(null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = kqbVar;
        if (ec2Var.getMessageObject().B2 == null || ec2Var.getMessageObject().B2.size() > 1 || ec2Var.getMessageObject().B2.isEmpty() || ((v57) ec2Var.getMessageObject().B2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = ec2Var;
        this.t = l99Var;
        this.u = r12Var;
        this.B = cv1Var;
        pr1 pr1Var = cv1Var.a0;
        this.H = pr1Var;
        if (pr1Var == null || pr1Var.getEditField() == null || pr1Var.getEditField().getLayout() == null) {
            return;
        }
        pr1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = ec2Var.getMessageObject();
        if (!ec2Var.getTransitionParams().w0) {
            ec2Var.draw(new Canvas());
        }
        ec2Var.setEnterTransitionInProgress(true);
        Editable editText = pr1Var.getEditText();
        CharSequence charSequence = ec2Var.getMessageObject().v;
        this.n = false;
        this.o = pr1Var.E6 != 0 && SystemClock.uptimeMillis() - pr1Var.E6 < 1500;
        pr1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = pqb.o2;
        Typeface typeface = gl.a;
        if (ec2Var.getMessageObject().P1 != 0) {
            boolean z = ec2Var.getMessageObject().P1 == ec2Var.getMessageObject().Q1;
            switch (Math.max(ec2Var.getMessageObject().P1, ec2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = pqb.y2[0];
                        break;
                    } else {
                        textPaint = pqb.y2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = pqb.y2[1];
                        break;
                    } else {
                        textPaint = pqb.y2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = pqb.y2[2];
                        break;
                    } else {
                        textPaint = pqb.y2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = pqb.y2[3];
                        break;
                    } else {
                        textPaint = pqb.y2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = pqb.y2[4];
                        break;
                    } else {
                        textPaint = pqb.y2[5];
                        break;
                    }
                default:
                    textPaint = pqb.y2[5];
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
            CharSequence K3 = gl.K3(editText, iArr);
            if (iArr[0] > 0) {
                i = pr1Var.getEditField().getLayout().getLineTop(pr1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                pr1Var.getEditField().getLayout().getLineBottom(pr1Var.getEditField().getLayout().getLineForOffset(K3.length() + iArr[0]));
            } else {
                i = 0;
            }
            gm.cloneSpans(charSequence);
            charSequence = yv3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = pr1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = pr1Var.getEditField().getLayout().getLineCount();
        int width = (int) (pr1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = gm.update(2, (View) null, this.I, staticLayout);
        plc.b(pr1Var.getEditField(), cv1Var.m1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((gl.M(10.0f) + f) - pr1Var.getEditField().getScrollY()) + i;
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
        float M = gl.M(4.0f) + f;
        this.j = M;
        if (this.H.a1()) {
            this.j = M - gl.M(12.0f);
        }
        this.y = f + pr1Var.getEditField().getMeasuredHeight();
        v57 v57Var = (v57) ec2Var.getMessageObject().B2.get(0);
        this.F = v57Var;
        StaticLayout staticLayout3 = v57Var.e;
        int i5 = pqb.Wc;
        double h = en2.h(pqb.v0(i5, this.O));
        int i6 = pqb.Le;
        if (Math.abs(h - en2.h(pqb.v0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = pqb.v0(i6, this.O);
        this.N = pqb.v0(i5, this.O);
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
                    spannableString2.setSpan(new oy2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new oy2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((v57) ec2Var.getMessageObject().B2.get(0)).e.getWidth();
        boolean z3 = (ec2Var.getMessageObject().N1() == 0 || ec2Var.Q7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            qoa qoaVar = ((od2[]) cv1Var.c0.b)[0].c;
            plc.b(qoaVar, cv1Var.m1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) qoaVar.getParent()).getWidth();
            qoa qoaVar2 = ((od2[]) cv1Var.c0.b)[0].d;
            plc.b(qoaVar2, cv1Var.m1, this.P);
            float f4 = this.P.y;
            this.h = qoaVar.getTextColor();
            this.i = qoaVar2.getTextColor();
            this.j -= gl.M(46.0f);
        }
        this.U = l99Var.getPaddingBottom() - (cv1Var.pd - pr1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, gl.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = ec2Var.getMessageObject().m1;
        pr1Var.getEditField().setAlpha(0.0f);
        pr1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = ec2Var.Q7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && ec2Var.Q7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = ec2Var.Q7.getWidth() - ec2Var.Q7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new mk(this, pr1Var, r12Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        ((ArrayList) r12Var.c).add(this);
        r12Var.a();
        ((ViewGroup) r12Var.d).invalidate();
        this.E.d();
        ofFloat.addListener(new jb5(this, r12Var, ec2Var, pr1Var, cv1Var));
        if (kha.o() != 2 || (O1 = ec2Var.O1(true)) == null) {
            return;
        }
        int v0 = pqb.v0(pqb.Je, this.O);
        Rect rect = O1.o;
        if (O1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(O1.b(50.0f), O1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(O1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            O1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            O1.c(canvas, paint3);
            O1.F = new NinePatchDrawable(createBitmap, kxe.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
            O1.setBounds(rect);
        }
        if (O1.G != v0) {
            O1.G = v0;
            O1.F.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        }
        this.G = O1.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e3, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.z) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03fb, code lost:
    
        if ((y57.n1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x044c, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0464, code lost:
    
        if ((y57.n1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0246  */
    @Override // z47
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas) {
        float f;
        float f2;
        Canvas canvas2;
        int i;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        ArrayList arrayList;
        lc2 lc2Var;
        float f10;
        float f11;
        float f12;
        r12 r12Var;
        float f13;
        y57 y57Var;
        cv1 cv1Var;
        float f14;
        ec2 ec2Var;
        int i2;
        float f15;
        float f16;
        float f17;
        float f18;
        znb znbVar;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        cv1 cv1Var2;
        float f26;
        float f27;
        int i3;
        lc2 lc2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f28;
        ec2 ec2Var2;
        float f29;
        float f30;
        float f31;
        float f32;
        v57 v57Var;
        float f33;
        float f34;
        int i5;
        int i6;
        float f35;
        float f36;
        float f37;
        int v0;
        y57 y57Var2;
        int v02;
        float f38;
        float f39;
        float f40;
        RectF rectF;
        float f41;
        int i7;
        StaticLayout staticLayout;
        float f42;
        int i8;
        float f43;
        l99 l99Var = this.t;
        float y = l99Var.getY();
        r12 r12Var2 = this.u;
        float y2 = (y - r12Var2.getY()) + l99Var.getMeasuredHeight();
        float x = this.z - r12Var2.getX();
        float y3 = this.A - r12Var2.getY();
        ec2 ec2Var3 = this.s;
        int textX = ec2Var3.getTextX();
        lc2 lc2Var3 = ec2Var3.vb;
        ImageReceiver imageReceiver2 = ec2Var3.T7;
        ArrayList arrayList2 = ec2Var3.gc;
        this.J = textX;
        this.K = ec2Var3.getTextY();
        if (ec2Var3.getMessageObject().m1 == this.x) {
            float x2 = (l99Var.getX() + ec2Var3.getX()) - r12Var2.getX();
            float top = ((l99Var.getTop() + (ec2Var3.getPaddingTop() + ec2Var3.getTop())) - r12Var2.getY()) - (this.U - l99Var.getPaddingBottom());
            float interpolation = ib2.V.getInterpolation(this.a);
            float f44 = this.a;
            float f45 = f44 > 0.4f ? 1.0f : f44 / 0.4f;
            float f46 = 1.0f - f45;
            float f47 = f45;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f44 / 0.14f);
                float max = Math.max(0.0f, Math.min(1.0f, (this.a - 0.08f) / 0.16f));
                f = min;
                f2 = mqb.B(max, 2.0f, 3.0f, max * max);
            } else {
                f = f46;
                f2 = f47;
            }
            float interpolation2 = t43.g.getInterpolation(t43.h.getInterpolation(this.a));
            float f48 = this.J + x2;
            float f49 = this.K + top;
            float f50 = 1.0f - interpolation2;
            int measuredHeight = (int) ((y2 * interpolation2) + (r12Var2.getMeasuredHeight() * f50));
            boolean z3 = ec2Var3.getBottom() - gl.M(4.0f) > l99Var.getMeasuredHeight() && (((float) ec2Var3.getMeasuredHeight()) + top) - ((float) gl.M(8.0f)) > ((float) measuredHeight) && r12Var2.getMeasuredHeight() > 0;
            if (z3) {
                float max2 = Math.max(0.0f, top);
                float measuredWidth = r12Var2.getMeasuredWidth();
                float measuredHeight2 = r12Var2.getMeasuredHeight();
                arrayList = arrayList2;
                f11 = interpolation2;
                f5 = x2;
                i = measuredHeight;
                f3 = x;
                f4 = f48;
                f7 = 3.0f;
                f9 = interpolation;
                lc2Var = lc2Var3;
                f10 = f47;
                r12Var = r12Var2;
                f13 = top;
                canvas2 = canvas;
                f6 = f50;
                imageReceiver = imageReceiver2;
                f12 = f49;
                f8 = 2.0f;
                canvas2.saveLayerAlpha(0.0f, max2, measuredWidth, measuredHeight2, ep7.d4, 31);
            } else {
                canvas2 = canvas;
                i = measuredHeight;
                f3 = x;
                f4 = f48;
                f5 = x2;
                f6 = f50;
                f7 = 3.0f;
                f8 = 2.0f;
                f9 = interpolation;
                imageReceiver = imageReceiver2;
                arrayList = arrayList2;
                lc2Var = lc2Var3;
                f10 = f47;
                f11 = interpolation2;
                f12 = f49;
                r12Var = r12Var2;
                f13 = top;
            }
            canvas2.save();
            float y4 = l99Var.getY();
            cv1 cv1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + cv1Var3.Q9) - r12Var.getY()) - gl.M(f7), r12Var.getMeasuredWidth(), r12Var.getMeasuredHeight());
            canvas2.save();
            float f51 = this.l;
            float backgroundDrawableLeft = f5 + ec2Var3.getBackgroundDrawableLeft() + ((f3 - (f4 - f51)) * f6);
            float backgroundDrawableTop = ec2Var3.getBackgroundDrawableTop() + f13;
            float f52 = 1.0f - f9;
            float y5 = (backgroundDrawableTop * f9) + ((this.j - r12Var.getY()) * f52);
            float v = ck9.v(backgroundDrawableTop, ec2Var3.getBackgroundDrawableBottom() - ec2Var3.getBackgroundDrawableTop(), f9, (this.y - r12Var.getY()) * f52);
            int M = (int) ((gl.M(4.0f) * f6) + f5 + ec2Var3.getBackgroundDrawableRight());
            y57 y57Var3 = this.k;
            float f53 = f11;
            y47 O1 = !y57Var3.I2() ? ec2Var3.O1(true) : null;
            if (O1 != null) {
                f14 = f9;
                ec2Var3.setBackgroundTopY(r12Var.getTop() - l99Var.getTop());
                Drawable k = O1.k();
                if (f10 != 1.0f) {
                    y57Var = y57Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    cv1Var = cv1Var3;
                    if (ninePatchDrawable != null) {
                        ec2Var = ec2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f53 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                            k.draw(canvas2);
                            k.setAlpha(ep7.d4);
                        }
                        O1.setAlpha((int) (f10 * 255.0f));
                        O1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                        O1.I = true;
                        O1.draw(canvas2);
                        O1.I = false;
                        O1.setAlpha(ep7.d4);
                    }
                } else {
                    y57Var = y57Var3;
                    cv1Var = cv1Var3;
                }
                ec2Var = ec2Var3;
                if (k != null) {
                }
                O1.setAlpha((int) (f10 * 255.0f));
                O1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                O1.I = true;
                O1.draw(canvas2);
                O1.I = false;
                O1.setAlpha(ep7.d4);
            } else {
                y57Var = y57Var3;
                cv1Var = cv1Var3;
                f14 = f9;
                ec2Var = ec2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (O1 != null) {
                if (y57Var.O3()) {
                    canvas2.clipRect(gl.M(4.0f) + backgroundDrawableLeft, gl.M(4.0f) + y5, M - gl.M(10.0f), v - gl.M(4.0f));
                } else {
                    canvas2.clipRect(gl.M(4.0f) + backgroundDrawableLeft, gl.M(4.0f) + y5, M - gl.M(4.0f), v - gl.M(4.0f));
                }
            }
            float x3 = (l99Var.getX() + ec2Var.getLeft()) - r12Var.getX();
            float A = me4.A(y3, f12, f52, f13);
            canvas2.translate(x3, A);
            ec2 ec2Var4 = ec2Var;
            ec2Var4.A1(f10, canvas2, false);
            ec2Var4.h1(canvas2, f10);
            ec2Var4.U0(canvas2, f10);
            ec2Var4.Q0(f10, canvas2, false);
            ec2Var4.q1(canvas2, f10, null);
            ec2Var4.V0(canvas2, f10);
            ec2Var4.e1(canvas2, f10);
            canvas2.restore();
            if (this.c) {
                cv1 cv1Var4 = cv1Var;
                ((od2[]) cv1Var4.c0.b)[0].c.setAlpha(0.0f);
                ((od2[]) cv1Var4.c0.b)[0].d.setAlpha(0.0f);
                int M2 = gl.M(10.0f);
                float x4 = this.e - r12Var.getX();
                float y6 = this.g - r12Var.getY();
                i2 = M;
                float f54 = f5 + ec2Var4.U7;
                f15 = backgroundDrawableLeft;
                float f55 = ec2Var4.V7 + f13;
                id9 id9Var = ec2Var4.p8;
                if (id9Var == null) {
                    id9Var = new id9(ec2Var4);
                    ec2Var4.p8 = id9Var;
                }
                id9Var.a(ec2Var4.getMessageObject(), ec2Var4.getCurrentUser(), ec2Var4.getCurrentChat(), this.O, 0);
                boolean O5 = y57Var.O5();
                f18 = f12;
                kqb kqbVar = this.O;
                if (O5) {
                    v0 = pqb.v0(pqb.Od, kqbVar);
                    f37 = x4;
                    b(pqb.Md);
                } else {
                    f37 = x4;
                    id9 id9Var2 = ec2Var4.p8;
                    if (id9Var2 != null) {
                        v0 = id9Var2.I.c;
                    } else if (y57Var.O3()) {
                        v0 = pqb.v0(pqb.Tb, kqbVar);
                        b(pqb.Rb);
                    } else {
                        v0 = pqb.v0(pqb.Nd, kqbVar);
                        b(pqb.Ld);
                    }
                }
                if (y57Var.O5()) {
                    f17 = f52;
                    f19 = v;
                    y57Var2 = y57Var;
                    f16 = y5;
                    id9 id9Var3 = ec2Var4.p8;
                    if (id9Var3 != null) {
                        v02 = id9Var3.I.c;
                    } else {
                        if (y57Var2.B2()) {
                            y57 y57Var4 = y57Var2.C;
                            if (y57Var4.D == 0 || !TextUtils.isEmpty(y57Var4.z)) {
                                TLRPC.MessageMedia messageMedia = y57Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    v02 = pqb.v0(pqb.Ub, kqbVar);
                                }
                            }
                        }
                        v02 = pqb.v0(pqb.Vb, kqbVar);
                    }
                } else if (!y57Var.O3()) {
                    f17 = f52;
                    f19 = v;
                    y57Var2 = y57Var;
                    f16 = y5;
                    if (!y57Var2.e4()) {
                        int v03 = pqb.v0(pqb.Pd, kqbVar);
                        if (!y57Var2.l2) {
                            if (y57Var2.B2()) {
                                y57 y57Var5 = y57Var2.C;
                                if (y57Var5.D != 0) {
                                }
                                if (!(y57.n1(y57Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!ec2Var4.N7) {
                                v03 = pqb.v0(pqb.Qd, kqbVar);
                                f42 = 0.6f;
                                v02 = en2.f(f42, v03, pqb.b(v03, v0));
                            }
                        }
                        f42 = 0.0f;
                        v02 = en2.f(f42, v03, pqb.b(v03, v0));
                    }
                    v02 = v0;
                } else if (y57Var.e4()) {
                    f17 = f52;
                    f19 = v;
                    y57Var2 = y57Var;
                    f16 = y5;
                    v02 = v0;
                } else {
                    int v04 = pqb.v0(pqb.Ub, kqbVar);
                    y57Var2 = y57Var;
                    f16 = y5;
                    if (y57Var2.l2) {
                        f17 = f52;
                    } else {
                        if (y57Var2.B2()) {
                            y57 y57Var6 = y57Var2.C;
                            f17 = f52;
                            if (y57Var6.D != 0) {
                            }
                            if (!(y57.n1(y57Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f17 = f52;
                        }
                        if (!ec2Var4.N7) {
                            i8 = pqb.v0(pqb.Vb, kqbVar);
                            f43 = 0.6f;
                            f19 = v;
                            v02 = en2.f(f43, i8, pqb.b(i8, v0));
                        }
                    }
                    i8 = v04;
                    f43 = 0.0f;
                    f19 = v;
                    v02 = en2.f(f43, i8, pqb.b(i8, v0));
                }
                f21 = y3;
                f26 = f14;
                pqb.Z2.setColor(en2.f(f26, this.i, v02));
                pqb.Y2.setColor(en2.f(f26, this.h, v0));
                float M3 = ec2Var4.d8 ? f37 - gl.M(44.0f) : f37;
                f25 = f53;
                float S1 = gl.S1(M3, f54, f25);
                float S12 = gl.S1((gl.M(12.0f) * f26) + y6, f55, f26);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f38 = f54;
                    float M4 = gl.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f38 = f54;
                }
                RectF rectF2 = gl.P;
                rectF2.set(M3, y6, this.f + M3, gl.M(35.0f) + y6);
                rectF2.offset(0.0f, gl.M(12.0f) * f26);
                RectF rectF3 = ec2Var4.Za;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f5, A);
                RectF rectF5 = this.Q;
                gl.W1(f25, rectF2, rectF4, rectF5);
                f20 = A;
                f24 = f51;
                y57 y57Var7 = y57Var2;
                float f56 = f10;
                ec2Var4.p8.e(canvas, rectF5, f56, ec2Var4.N7, ec2Var4.getMessageObject().O5());
                canvas2 = canvas;
                ec2Var4.p8.f(canvas2, rectF5, f56);
                if (ec2Var4.d8) {
                    canvas2.save();
                    float S13 = gl.S1(gl.M(35.0f), Math.min(rectF5.height() - gl.M(10.0f), pqb.Z2.getTextSize() + pqb.Y2.getTextSize() + gl.M(ec2Var4.N7 ? f7 : 7.0f)), f25);
                    float S14 = gl.S1(S1, rectF5.left + gl.M(8.0f), f25);
                    float f57 = rectF5.top;
                    if (!ec2Var4.N7 || (staticLayout = ec2Var4.R7) == null) {
                        f39 = f56;
                    } else {
                        f39 = f56;
                        if (staticLayout.getLineCount() <= 1) {
                            i7 = 2;
                            float S15 = gl.S1(S12, f57 + gl.M(i7 + 5), f25);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.i0(S14, S15, S13, S13);
                            imageReceiver3.h(canvas2, null);
                            canvas2.restore();
                            f40 = S13;
                        }
                    }
                    i7 = 0;
                    float S152 = gl.S1(S12, f57 + gl.M(i7 + 5), f25);
                    ImageReceiver imageReceiver32 = imageReceiver;
                    imageReceiver32.i0(S14, S152, S13, S13);
                    imageReceiver32.h(canvas2, null);
                    canvas2.restore();
                    f40 = S13;
                } else {
                    f39 = f56;
                    f40 = 0.0f;
                }
                canvas2.save();
                float f58 = M2 * f25;
                canvas2.translate(f58, 0.0f);
                float f59 = -(y57Var7.O5() ? gl.M(6.0f) : gl.M(1.0f));
                float M5 = y57Var7.O5() ? gl.M(1.0f) : gl.M(f7);
                float f60 = (f38 - ec2Var4.b8) + f59;
                float S16 = gl.S1(M3, (f38 - this.L) + f59, f25) + (ec2Var4.d8 ? gl.M(f7) + f40 : 0.0f);
                if (ec2Var4.Q7 != null) {
                    canvas2.save();
                    canvas2.translate(S16, (M5 * f25) + S12);
                    int alpha = pqb.Y2.getAlpha();
                    pqb.Y2.setAlpha((int) (alpha * f25));
                    ec2Var4.Q7.draw(canvas2);
                    pqb.Y2.setAlpha(alpha);
                    qoa qoaVar = ((od2[]) cv1Var4.c0.b)[0].c;
                    f22 = f39;
                    cv1Var2 = cv1Var4;
                    rectF = rectF5;
                    f41 = f58;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, qoaVar.getWidth(), qoaVar.getHeight(), (int) (f6 * 255.0f), 31);
                    qoaVar.setAlpha(1.0f);
                    qoaVar.draw(canvas2);
                    qoaVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    cv1Var2 = cv1Var4;
                    f22 = f39;
                    f41 = f58;
                }
                if (ec2Var4.N7 && ec2Var4.J7 != null) {
                    if (ec2Var4.p8.h() != ec2Var4.G7) {
                        Drawable drawable = ec2Var4.J7;
                        int h = ec2Var4.p8.h();
                        ec2Var4.G7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    ec2Var4.J7.setBounds((int) (((rectF.right - f41) - gl.M((!ec2Var4.J ? 1 : 0) + 2)) - ec2Var4.J7.getIntrinsicWidth()), (int) (rectF.top + gl.M((!ec2Var4.J ? 1 : 0) + 2)), (int) ((rectF.right - f41) - gl.M((!ec2Var4.J ? 1 : 0) + 2)), (int) (rectF.top + gl.M((!ec2Var4.J ? 1 : 0) + 2) + ec2Var4.J7.getIntrinsicHeight()));
                    ec2Var4.J7.setAlpha((int) (f25 * 255.0f));
                    ec2Var4.J7.draw(canvas2);
                }
                if (ec2Var4.R7 != null) {
                    canvas2.save();
                    float S17 = gl.S1(gl.M(19.0f), pqb.Y2.getTextSize() + gl.M(4.0f) + M5, f25) + S12;
                    if (ec2Var4.N7 && ec2Var4.d8) {
                        f60 -= gl.M(f8);
                    }
                    if (ec2Var4.d8 && (!ec2Var4.N7 || ec2Var4.c8)) {
                        f60 = f40 + gl.M(f7) + f60;
                    }
                    float f61 = f60;
                    if (ec2Var4.O7 && ec2Var4.P7 != null) {
                        float S18 = gl.S1(M3 - ec2Var4.b8, f61, f25);
                        ec2Var4.P7.e((int) S18, gl.M(f8) + ((int) S17), gl.M(12.0f), gl.M(12.0f));
                        pqb.X1.setColor(pqb.v0(y57Var7.O3() ? pqb.Kb : pqb.rd, kqbVar));
                        canvas2.drawCircle(S18 + gl.M(6.0f), gl.M(8.0f) + S17, gl.M(5.0f), pqb.X1);
                        ec2Var4.P7.h(-1, y57Var7.O3() ? pqb.qc : pqb.oe, pqb.k7);
                        CheckBoxBase checkBoxBase = ec2Var4.P7;
                        if (checkBoxBase.h != f26) {
                            checkBoxBase.h = f26;
                            checkBoxBase.b();
                        }
                        ec2Var4.P7.a(canvas2);
                    }
                    if (ec2Var4.O7) {
                        f61 += gl.M(16.0f);
                    }
                    if (ec2Var4.c8 && ec2Var4.b8 > 0) {
                        f61 = ((rectF.right - gl.M(8.0f)) - ec2Var4.R7.getWidth()) - f41;
                    }
                    canvas2.translate(gl.S1(M3 - ec2Var4.b8, f61, f25), S17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    zra.d(canvas2, arrayList3);
                    znbVar = this;
                    f23 = f4;
                    gm.drawAnimatedEmojis(canvas2, ec2Var4.R7, ec2Var4.Oa, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    ec2Var4.R7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = arrayList3.get(i9);
                        i9++;
                        zra zraVar = (zra) obj;
                        boolean z4 = zraVar.p;
                        zraVar.p = false;
                        if (z4) {
                            zraVar.i(ec2Var4.R7.getPaint().getColor());
                        }
                        zraVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    znbVar = this;
                    f23 = f4;
                }
                canvas2.restore();
            } else {
                i2 = M;
                f15 = backgroundDrawableLeft;
                f16 = y5;
                f17 = f52;
                f18 = f12;
                znbVar = this;
                f19 = v;
                f20 = A;
                f21 = y3;
                f22 = f10;
                f23 = f4;
                f24 = f51;
                f25 = f53;
                cv1Var2 = cv1Var;
                f26 = f14;
            }
            canvas2.save();
            if (ec2Var4.getMessageObject() == null || ec2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f15 + gl.M(4.0f), f16 + gl.M(4.0f), i2 - gl.M(4.0f), f19 - gl.M(4.0f));
            }
            float f62 = (znbVar.D * f6) + f25;
            canvas2.save();
            float f63 = f3 * f6;
            float A2 = me4.A(f23, f24, f25, f63);
            float f64 = f21 * f17;
            ArrayList arrayList4 = ec2Var4.getMessageObject().B2;
            v57 v57Var2 = znbVar.F;
            lc2 lc2Var4 = lc2Var;
            canvas2.translate(A2, ((v57Var2.p(arrayList4, lc2Var4) + f18) * f26) + f64);
            float f65 = f62 * 1.0f;
            canvas2.scale(f62, f65, 0.0f, 0.0f);
            int i10 = znbVar.M;
            boolean z5 = znbVar.p;
            int i11 = znbVar.N;
            boolean z6 = znbVar.n;
            StaticLayout staticLayout2 = znbVar.q;
            if (!z6) {
                f27 = f65;
                i3 = i10;
                lc2Var2 = lc2Var4;
                z = z5;
                i4 = i11;
                z2 = z6;
                f28 = f26;
                ec2Var2 = ec2Var4;
                f29 = f;
                f30 = f22;
                f31 = f63;
                f32 = f62;
                v57Var = v57Var2;
                staticLayout2.draw(canvas2);
                gm.drawAnimatedEmojis(canvas2, znbVar.q, znbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z5) {
                int color = staticLayout2.getPaint().getColor();
                float f66 = f22;
                staticLayout2.getPaint().setColor(en2.f(f66, i10, i11));
                z2 = z6;
                z = z5;
                lc2Var2 = lc2Var4;
                i4 = i11;
                f27 = f65;
                i3 = i10;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f * 255.0f), 31);
                staticLayout2.draw(canvas);
                v57Var = v57Var2;
                float f67 = f;
                f32 = f62;
                f28 = f26;
                ec2Var2 = ec2Var4;
                f31 = f63;
                f30 = f66;
                gm.drawAnimatedEmojis(canvas, znbVar.q, znbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f67);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f29 = f67;
            } else {
                v57Var = v57Var2;
                float f68 = f;
                f32 = f62;
                f27 = f65;
                i3 = i10;
                lc2Var2 = lc2Var4;
                z = z5;
                i4 = i11;
                z2 = z6;
                f28 = f26;
                ec2Var2 = ec2Var4;
                f30 = f22;
                f31 = f63;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f68 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                gm.drawAnimatedEmojis(canvas2, znbVar.q, znbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f68);
                f29 = f68;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = znbVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(me4.A(f23, znbVar.m, f25, f31), ((v57Var.p(ec2Var2.getMessageObject().B2, lc2Var2) + f18) * f28) + f64);
                f33 = f32;
                f34 = f27;
                canvas2.scale(f33, f34, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(en2.o(en2.f(f30, i3, i5), (int) (Color.alpha(color2) * f29)));
                    staticLayout3.draw(canvas2);
                    staticLayout3.getPaint().setColor(color2);
                } else {
                    i5 = i4;
                    int alpha2 = staticLayout3.getPaint().getAlpha();
                    staticLayout3.getPaint().setAlpha((int) (alpha2 * f29));
                    staticLayout3.draw(canvas2);
                    staticLayout3.getPaint().setAlpha(alpha2);
                }
                canvas2.restore();
            } else {
                f33 = f32;
                f34 = f27;
                i5 = i4;
            }
            if (z2) {
                canvas2.save();
                canvas2.translate(me4.A(f3, f23, f6, (l99Var.getX() + ec2Var2.getLeft()) - r12Var.getX()), f20);
                canvas2.scale(f33, f34, ec2Var2.getTextX(), ec2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = pqb.o2.getColor();
                pqb.o2.setColor(i5);
                ArrayList arrayList5 = ec2Var2.getMessageObject().B2;
                ec2 ec2Var5 = ec2Var2;
                float f69 = ec2Var5.u0;
                lc2 lc2Var5 = ec2Var5.vb;
                if (lc2Var5.m2) {
                    float f70 = lc2Var5.o2;
                    float f71 = lc2Var5.L1;
                    f36 = 1.0f;
                    f69 = (f69 * f71) + ((1.0f - f71) * f70);
                } else {
                    f36 = 1.0f;
                }
                float f72 = f69;
                float f73 = ec2Var5.o0;
                y57 y57Var8 = ec2Var5.Q5;
                f35 = 0.0f;
                float f74 = f2;
                Canvas canvas3 = canvas2;
                i6 = i;
                ec2Var5.f1(f73, f72, canvas3, arrayList5, y57Var8 == null ? 0.0f : y57Var8.x2, true, f74, false, true, false, false);
                canvas2 = canvas3;
                ec2Var5.J0(canvas2, f74);
                if (pqb.o2.getColor() != color3) {
                    pqb.o2.setColor(color3);
                }
                canvas2.restore();
            } else {
                i6 = i;
                f35 = 0.0f;
                f36 = 1.0f;
            }
            canvas2.restore();
            if (z3) {
                float f75 = i6;
                Matrix matrix = znbVar.v;
                matrix.setTranslate(f35, f75);
                znbVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f75, r12Var.getMeasuredWidth(), r12Var.getMeasuredHeight(), znbVar.w);
                canvas2.restore();
            }
            float f76 = znbVar.a;
            float f77 = f76 > 0.4f ? f36 : f76 / 0.4f;
            pr1 pr1Var = znbVar.H;
            if (f77 == f36) {
                pr1Var.setTextTransitionIsRunning(false);
            }
            if (pr1Var.getSendButton().getVisibility() != 0 || f77 >= f36) {
                return;
            }
            View sendButton = pr1Var.getSendButton();
            qt1 qt1Var = cv1Var2.m1;
            PointF pointF = znbVar.P;
            plc.b(sendButton, qt1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - r12Var.getX(), pointF.y - r12Var.getY());
            View sendButton2 = pr1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f36 - f77) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return pqb.v0(i, this.O);
    }
}
