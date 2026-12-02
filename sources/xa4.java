// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class xa4 extends View implements gx5 {
    public final RectF E;
    public final Paint F;
    private final Path G;
    public final Drawable H;
    public va4 I;
    public iq7 J;
    public wa4 K;
    public float L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public float Q;
    public Bitmap R;
    public final ua4 S;
    public final ua4 T;
    public StaticLayout U;
    public StaticLayout V;
    public CharSequence W;
    public final atb a;
    public CharSequence[] a0;
    public final ImageReceiver b;
    public float b0;
    public final ImageReceiver c;
    public float c0;
    public final TextPaint d;
    public float d0;
    public final TextPaint e;
    public float e0;
    public final TextPaint f;
    public float f0;
    public float g0;
    public final TextPaint h;
    public final RectF h0;
    public final TextPaint n;
    public final TextPaint r;
    public final TextPaint s;
    public final Paint w;
    public final Paint x;
    public final RectF y;

    public xa4(Context context, atb atbVar) {
        super(context);
        this.b = new ImageReceiver(this);
        this.c = new ImageReceiver(this);
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.f = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.h = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.n = textPaint5;
        TextPaint textPaint6 = new TextPaint(1);
        this.r = textPaint6;
        TextPaint textPaint7 = new TextPaint(1);
        this.s = textPaint7;
        this.w = new Paint(1);
        this.x = new Paint(3);
        this.y = new RectF();
        this.E = new RectF();
        Paint paint = new Paint(1);
        this.F = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.G = new Path();
        this.K = new wa4();
        this.L = 1.5f;
        this.S = new ua4();
        this.T = new ua4();
        this.W = "";
        this.a0 = new CharSequence[0];
        this.f0 = -1.0f;
        this.h0 = new RectF();
        this.a = atbVar;
        textPaint.setTypeface(gl.o());
        textPaint.setTextSize(gl.M(15.0f));
        textPaint2.setTextSize(gl.M(12.0f));
        textPaint3.setTextSize(gl.M(15.0f));
        textPaint4.setTextSize(gl.M(16.0f));
        textPaint5.setTypeface(gl.o());
        textPaint5.setTextSize(gl.M(15.0f));
        textPaint6.setTypeface(gl.o());
        textPaint6.setTextSize(gl.M(14.0f));
        textPaint7.setTextSize(gl.M(14.0f));
        this.H = context.getDrawable(R.drawable.mini_external_link).mutate();
        or7.i(this);
    }

    public static float b(TextPaint textPaint, float f) {
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        return et2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, f);
    }

    public static StaticLayout k(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3) {
        int max = Math.max(1, i);
        return n5b.c(yw3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0), textPaint, max, Layout.Alignment.ALIGN_NORMAL, Math.max(0.0f, gl.M(i3) - textPaint.getFontSpacing()), TextUtils.TruncateAt.END, max, i2, true);
    }

    public static void l(float f, RectF rectF, RectF rectF2, RectF rectF3) {
        rectF.set(gl.S1(rectF2.left, rectF3.left, f), gl.S1(rectF2.top, rectF3.top, f), gl.S1(rectF2.right, rectF3.right, f), gl.S1(rectF2.bottom, rectF3.bottom, f));
    }

    public static float n(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public final boolean a() {
        if (!this.M) {
            return false;
        }
        byte b = this.K.b;
        return b == 1 || b == 2 || b == 3;
    }

    public final void c(RectF rectF, float f) {
        boolean a = a();
        ua4 ua4Var = this.T;
        ua4 ua4Var2 = this.S;
        if (!a) {
            l(f, rectF, ua4Var2.d, ua4Var.d);
            return;
        }
        RectF rectF2 = ua4Var2.b;
        RectF rectF3 = ua4Var.b;
        RectF rectF4 = this.E;
        l(f, rectF4, rectF2, rectF3);
        byte b = this.K.b;
        if (b == 2) {
            rectF.set(rectF4.left, rectF4.bottom - gl.M(48.0f), rectF4.right, rectF4.bottom);
        } else if (b != 3) {
            rectF.set(rectF4.left + gl.M(10.0f), rectF4.bottom - gl.M(50.0f), rectF4.right - gl.M(10.0f), rectF4.bottom - gl.M(10.0f));
        } else {
            rectF.set((rectF4.right - gl.M(10.0f)) - (this.c0 + gl.M(32.0f)), rectF4.bottom - gl.M(46.0f), rectF4.right - gl.M(10.0f), rectF4.bottom - gl.M(10.0f));
        }
    }

    public final void d(float f, float f2, float f3, int i, Canvas canvas) {
        TextPaint textPaint = this.n;
        textPaint.setColor(i);
        int i2 = (int) (f3 * 255.0f);
        textPaint.setAlpha(i2);
        canvas.drawText(this.J.e, f, b(textPaint, f2), textPaint);
        float measureText = textPaint.measureText(this.J.e) + f + gl.M(4.0f);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        Drawable drawable = this.H;
        drawable.setColorFilter(porterDuffColorFilter);
        drawable.setAlpha(i2);
        int i3 = (int) measureText;
        drawable.setBounds(i3, (int) (f2 - gl.M(8.0f)), gl.M(16.0f) + i3, (int) (f2 + gl.M(8.0f)));
        float f4 = gl.p * 0.05f;
        int i4 = 0;
        while (i4 < 4) {
            canvas.save();
            float f5 = 0.0f;
            float f6 = i4 == 0 ? -f4 : i4 == 1 ? f4 : 0.0f;
            if (i4 == 2) {
                f5 = -f4;
            } else if (i4 == 3) {
                f5 = f4;
            }
            canvas.translate(f6, f5);
            drawable.draw(canvas);
            canvas.restore();
            i4++;
        }
    }

    @Override // gx5
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // gx5
    public final void f(Canvas canvas, float f) {
        this.O = true;
        draw(canvas);
        this.O = false;
    }

    public final void g(Canvas canvas, RectF rectF, float f) {
        float height = rectF.height() / 2.0f;
        canvas.save();
        this.G.rewind();
        this.G.addRoundRect(rectF, height, height, Path.Direction.CW);
        canvas.clipPath(this.G);
        Paint paint = this.x;
        paint.setAlpha((int) (255.0f * f));
        canvas.drawBitmap(this.R, (Rect) null, this.E, paint);
        Paint paint2 = this.w;
        paint2.setColor(0);
        paint2.setAlpha((int) (64.0f * f));
        canvas.drawRect(rectF, paint2);
        canvas.restore();
        float max = Math.max(1, gl.M(0.66f));
        Paint paint3 = this.F;
        paint3.setStrokeWidth(max);
        paint3.setColor(16777215);
        paint3.setAlpha((int) (f * 77.0f));
        float strokeWidth = paint3.getStrokeWidth() / 2.0f;
        rectF.inset(strokeWidth, strokeWidth);
        float f2 = height - strokeWidth;
        canvas.drawRoundRect(rectF, f2, f2, paint3);
        float f3 = -strokeWidth;
        rectF.inset(f3, f3);
    }

    public iq7 getAd() {
        return this.J;
    }

    public int getMorphHeight() {
        return Math.round((1.0f - this.g0) * gl.V1(this.Q, this.S.p, this.T.p));
    }

    public float getProgress() {
        return this.Q;
    }

    public wa4 getStyle() {
        return this.K;
    }

    public final void h(Canvas canvas, RectF rectF, int i, float f) {
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) ((i >>> 24) * f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
    }

    public final void i(float f) {
        int i = 0;
        while (true) {
            ua4 ua4Var = this.T;
            RectF[] rectFArr = ua4Var.e;
            int length = rectFArr.length;
            ua4 ua4Var2 = this.S;
            if (i >= length) {
                RectF rectF = ua4Var2.d;
                RectF rectF2 = ua4Var.d;
                rectF.set(rectF2.left, f, rectF2.right, f);
                return;
            } else {
                RectF rectF3 = ua4Var2.e[i];
                RectF rectF4 = rectFArr[i];
                rectF3.set(rectF4.left, f, rectF4.right, f);
                i++;
            }
        }
    }

    public final float j(float f, float f2, int i) {
        return Math.min(f / this.L, Math.min(f * f2, gl.M(i)));
    }

    public final float m(float f) {
        String str = this.J.c;
        float max = Math.max(0.0f, f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        TextPaint textPaint = this.d;
        CharSequence ellipsize = TextUtils.ellipsize(str, textPaint, max, truncateAt);
        return textPaint.measureText(ellipsize, 0, ellipsize.length());
    }

    public final float o(float f, float f2, float f3) {
        float u;
        float f4;
        ua4 ua4Var = this.T;
        RectF[] rectFArr = ua4Var.e;
        RectF rectF = ua4Var.d;
        int length = rectFArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int i2 = i / 2;
            float M = ((f2 - f) - gl.M(8.0f)) / 2.0f;
            if (i == length + (-1) && i % 2 == 0) {
                u = f;
                f4 = f2;
            } else {
                u = nm9.u(M, gl.M(8.0f), i % 2, f);
                f4 = M + u;
            }
            float M2 = gl.M(10.0f) + f3 + (gl.M(48.0f) * i2);
            ua4Var.e[i].set(u, M2, f4, gl.M(40.0f) + M2);
            i++;
        }
        if (length > 0) {
            f3 = ua4Var.e[length - 1].bottom;
        }
        if (a()) {
            return f3;
        }
        if (this.K.b == 4) {
            return f3;
        }
        rectF.set(f, gl.M(10.0f) + f3, f2, f3 + gl.M(50.0f));
        return rectF.bottom;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.I();
        this.c.I();
        p();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.K();
        this.c.K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0423 A[LOOP:0: B:44:0x0420->B:46:0x0423, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x05bf A[ADDED_TO_REGION] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        Paint paint;
        ua4 ua4Var;
        atb atbVar;
        boolean z;
        ua4 ua4Var2;
        RectF rectF;
        xa4 xa4Var;
        float max;
        float f;
        Canvas canvas2;
        int i2;
        float S1;
        float S12;
        float n;
        atb atbVar2;
        float n2;
        xa4 xa4Var2;
        float f2;
        int i3;
        float f3;
        float f4;
        int indexOf;
        Bitmap bitmap;
        Canvas canvas3 = canvas;
        if (this.J == null) {
            return;
        }
        float f5 = this.Q;
        int i4 = etb.n6;
        atb atbVar3 = this.a;
        int v0 = etb.v0(i4, atbVar3);
        int v02 = etb.v0(etb.d6, atbVar3);
        int v03 = etb.v0(etb.G6, atbVar3);
        boolean z2 = this.K.a == 2;
        Paint paint2 = this.w;
        ua4 ua4Var3 = this.T;
        ua4 ua4Var4 = this.S;
        RectF rectF2 = this.y;
        if (z2) {
            i = 0;
            l(f5, rectF2, ua4Var4.c, ua4Var3.c);
            paint2.setColor(yn2.f(etb.I.o() ? 0.1f : 0.06f, v02, v0));
            canvas3.drawRoundRect(rectF2, gl.M(16.0f), gl.M(16.0f), paint2);
            this.G.rewind();
            this.G.addRoundRect(rectF2, gl.M(16.0f), gl.M(16.0f), Path.Direction.CW);
            canvas3.save();
            canvas3.clipPath(this.G);
        } else {
            i = 0;
        }
        if (this.M) {
            RectF rectF3 = ua4Var4.b;
            RectF rectF4 = ua4Var3.b;
            RectF rectF5 = this.E;
            l(f5, rectF5, rectF3, rectF4);
            int round = Math.round(gl.S1(ua4Var4.n, ua4Var3.n, f5));
            int round2 = Math.round(gl.S1(ua4Var4.o, ua4Var3.o, f5));
            ImageReceiver imageReceiver = this.c;
            imageReceiver.r0(round, round, round2, round2);
            z = z2;
            imageReceiver.i0(rectF5.left, rectF5.top, rectF5.width(), rectF5.height());
            imageReceiver.h(canvas3, null);
            if (a()) {
                float n3 = n(f5, 0.45f, 1.0f);
                if (this.R != null || imageReceiver.n() == null) {
                    f2 = n3;
                } else {
                    Bitmap n4 = imageReceiver.n();
                    if (n4 == null || n4.isRecycled()) {
                        f2 = n3;
                        bitmap = null;
                    } else {
                        int max2 = Math.max(1, n4.getWidth() / 12);
                        int max3 = Math.max(1, n4.getHeight() / 12);
                        f2 = n3;
                        bitmap = Bitmap.createScaledBitmap(n4, max2, max3, true).copy(Bitmap.Config.ARGB_8888, true);
                        Utilities.stackBlurBitmap(bitmap, Math.max(3, Math.min(max2, max3) / 10));
                    }
                    this.R = bitmap;
                }
                if (f2 > 0.0f && this.R != null) {
                    c(rectF2, f5);
                    byte b = this.K.b;
                    String str = "";
                    TextPaint textPaint = this.s;
                    if (b == 2) {
                        canvas3.save();
                        this.G.rewind();
                        float f6 = round;
                        float f7 = round2;
                        float[] fArr = new float[8];
                        fArr[i] = f6;
                        fArr[1] = f6;
                        fArr[2] = f6;
                        fArr[3] = f6;
                        fArr[4] = f7;
                        fArr[5] = f7;
                        fArr[6] = f7;
                        fArr[7] = f7;
                        this.G.addRoundRect(rectF5, fArr, Path.Direction.CW);
                        canvas3.clipPath(this.G);
                        canvas3.clipRect(rectF2);
                        Paint paint3 = this.x;
                        paint3.setAlpha((int) (f2 * 255.0f));
                        canvas3.drawBitmap(this.R, (Rect) null, rectF5, paint3);
                        paint2.setColor(i);
                        paint2.setAlpha((int) (85.0f * f2));
                        canvas3.drawRect(rectF2, paint2);
                        canvas3.restore();
                        textPaint.setTextSize(gl.M(14.0f));
                        textPaint.setColor(-1);
                        textPaint.setAlpha((int) (204.0f * f2));
                        String str2 = this.J.f;
                        if (str2 != null && (indexOf = (str = str2.replaceFirst("^https?://", "")).indexOf(47)) > 0) {
                            str = str.substring(0, indexOf);
                        }
                        CharSequence ellipsize = TextUtils.ellipsize(str, textPaint, (rectF2.width() - this.c0) - gl.M(42.0f), TextUtils.TruncateAt.END);
                        canvas3.drawText(ellipsize, 0, ellipsize.length(), rectF2.left + gl.M(14.0f), b(textPaint, rectF2.centerY()), textPaint);
                        canvas3 = canvas;
                        d((rectF2.right - gl.M(14.0f)) - this.c0, rectF2.centerY(), f2, -1, canvas3);
                        xa4Var = this;
                        atbVar = atbVar3;
                        rectF = rectF2;
                        paint = paint2;
                        ua4Var = ua4Var3;
                        ua4Var2 = ua4Var4;
                    } else {
                        xa4Var = this;
                        float f8 = f2;
                        if (b == 3) {
                            textPaint.setTextSize(gl.M(13.0f));
                            float M = ((rectF2.left - gl.M(8.0f)) - (rectF5.left + gl.M(10.0f))) - gl.M(24.0f);
                            String str3 = xa4Var.J.f;
                            if (str3 == null) {
                                f3 = 0.0f;
                                i3 = 0;
                            } else {
                                str = str3.replaceFirst("^https?://", "");
                                int indexOf2 = str.indexOf(47);
                                i3 = 0;
                                if (indexOf2 > 0) {
                                    str = str.substring(0, indexOf2);
                                }
                                f3 = 0.0f;
                            }
                            CharSequence ellipsize2 = TextUtils.ellipsize(str, textPaint, Math.max(f3, M), TextUtils.TruncateAt.END);
                            if (ellipsize2.length() > 0) {
                                float measureText = textPaint.measureText(ellipsize2, i3, ellipsize2.length()) + gl.M(24.0f);
                                float M2 = rectF5.left + gl.M(10.0f);
                                float f9 = rectF2.top;
                                float M3 = rectF5.left + gl.M(10.0f) + measureText;
                                float f10 = rectF2.bottom;
                                RectF rectF6 = xa4Var.h0;
                                rectF6.set(M2, f9, M3, f10);
                                xa4Var.g(canvas3, rectF6, f8);
                                textPaint.setColor(-1);
                                textPaint.setAlpha((int) (217.0f * f8));
                                int length = ellipsize2.length();
                                float M4 = rectF6.left + gl.M(12.0f);
                                float b2 = b(textPaint, rectF6.centerY());
                                f4 = f8;
                                atbVar = atbVar3;
                                paint = paint2;
                                ua4Var2 = ua4Var4;
                                rectF = rectF2;
                                ua4Var = ua4Var3;
                                canvas.drawText(ellipsize2, 0, length, M4, b2, textPaint);
                                canvas3 = canvas;
                            } else {
                                f4 = f8;
                                paint = paint2;
                                atbVar = atbVar3;
                                ua4Var = ua4Var3;
                                ua4Var2 = ua4Var4;
                                rectF = rectF2;
                            }
                            xa4Var.g(canvas3, rectF, f4);
                            xa4Var.d(gl.M(16.0f) + rectF.left, rectF.centerY(), f4, -1, canvas3);
                        } else {
                            paint = paint2;
                            atbVar = atbVar3;
                            ua4Var = ua4Var3;
                            ua4Var2 = ua4Var4;
                            rectF = rectF2;
                            xa4Var.g(canvas3, rectF, f8);
                            xa4Var.d(rectF.centerX() - (xa4Var.c0 / 2.0f), rectF.centerY(), f8, -1, canvas3);
                        }
                    }
                    if (z) {
                        canvas3.restore();
                    }
                    l(f5, rectF, ua4Var2.a, ua4Var.a);
                    int width = (int) (rectF.width() / 2.0f);
                    ImageReceiver imageReceiver2 = xa4Var.b;
                    imageReceiver2.q0(width);
                    imageReceiver2.i0(rectF.left, rectF.top, rectF.width(), rectF.height());
                    imageReceiver2.h(canvas3, null);
                    max = Math.max(0.0f, gl.S1(xa4Var.d0, xa4Var.e0, f5));
                    f = xa4Var.f0;
                    TextPaint textPaint2 = xa4Var.d;
                    if (max != f) {
                        xa4Var.f0 = max;
                        xa4Var.W = TextUtils.ellipsize(xa4Var.J.c, textPaint2, max, TextUtils.TruncateAt.END);
                    }
                    float S13 = gl.S1(ua4Var2.h, ua4Var.h, f5);
                    textPaint2.setColor(v03);
                    canvas3.save();
                    canvas3.translate(gl.S1(ua4Var2.f, ua4Var.f, f5), gl.S1(ua4Var2.g, ua4Var.g, f5));
                    canvas3.scale(S13, S13);
                    CharSequence charSequence = xa4Var.W;
                    canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, b(textPaint2, 0.0f), textPaint2);
                    canvas2 = canvas;
                    canvas2.restore();
                    float S14 = gl.S1(ua4Var2.i, ua4Var.i, f5);
                    float S15 = gl.S1(ua4Var2.j, ua4Var.j, f5);
                    rectF.set(S14, S15 - gl.M(9.0f), xa4Var.b0 + S14, gl.M(9.0f) + S15);
                    paint.setColor(yn2.o(v0, 34));
                    canvas2.drawRoundRect(rectF, gl.M(9.0f), gl.M(9.0f), paint);
                    TextPaint textPaint3 = xa4Var.e;
                    textPaint3.setColor(v0);
                    canvas2.drawText(xa4Var.K.c, gl.M(7.0f) + S14, b(textPaint3, S15), textPaint3);
                    xa4Var.K.getClass();
                    paint.setColor(v0);
                    float M5 = (S14 + xa4Var.b0) - gl.M(8.5f);
                    float M6 = gl.M(1.1f);
                    for (i2 = -1; i2 <= 1; i2++) {
                        canvas2.drawCircle(M5, (gl.M(3.4f) * i2) + S15, M6, paint);
                    }
                    S1 = gl.S1(ua4Var2.k, ua4Var.k, f5);
                    S12 = gl.S1(ua4Var2.l, ua4Var.l, f5);
                    float n5 = n(f5, 0.0f, 0.6f);
                    n = n(f5, 0.3f, 1.0f);
                    if (xa4Var.U != null || n5 >= 1.0f) {
                        atbVar2 = atbVar;
                    } else {
                        atbVar2 = atbVar;
                        int v04 = etb.v0(etb.g9, atbVar2);
                        TextPaint textPaint4 = xa4Var.f;
                        textPaint4.setColor(v04);
                        textPaint4.setAlpha((int) ((1.0f - n5) * 255.0f));
                        float S16 = gl.S1(1.0f, 1.0666667f, f5);
                        canvas2.save();
                        canvas2.translate(S1, S12);
                        canvas2.scale(S16, S16);
                        xa4Var.U.draw(canvas2);
                        canvas2.restore();
                    }
                    if (xa4Var.V != null && n > 0.0f) {
                        TextPaint textPaint5 = xa4Var.h;
                        textPaint5.setColor(v03);
                        textPaint5.setAlpha((int) (n * 255.0f));
                        float S17 = gl.S1(0.875f, 1.0f, f5);
                        int round3 = Math.round(gl.V1(f5, xa4Var.U == null ? r3.getHeight() : 0, xa4Var.V.getHeight()) / S17);
                        canvas2.save();
                        canvas2.translate(S1, S12);
                        canvas2.scale(S17, S17);
                        canvas2.clipRect(0, 0, xa4Var.V.getWidth(), round3);
                        xa4Var.V.draw(canvas2);
                        canvas2.restore();
                    }
                    n2 = n(f5, 0.35f, 1.0f);
                    if (n2 > 0.0f) {
                        int i5 = 0;
                        while (true) {
                            RectF[] rectFArr = ua4Var.e;
                            if (i5 >= rectFArr.length) {
                                break;
                            }
                            l(f5, rectF, ua4Var2.e[i5], rectFArr[i5]);
                            xa4Var.h(canvas2, rectF, yn2.o(v0, z ? 38 : 26), n2);
                            if (rectF.height() > gl.M(20.0f)) {
                                TextPaint textPaint6 = xa4Var.r;
                                textPaint6.setColor(v0);
                                textPaint6.setAlpha((int) (n2 * 255.0f));
                                CharSequence ellipsize3 = TextUtils.ellipsize(xa4Var.a0[i5], textPaint6, rectF.width() - gl.M(16.0f), TextUtils.TruncateAt.END);
                                Canvas canvas4 = canvas2;
                                canvas4.drawText(ellipsize3, 0, ellipsize3.length(), rectF.centerX() - (textPaint6.measureText(ellipsize3, 0, ellipsize3.length()) / 2.0f), b(textPaint6, rectF.centerY()), textPaint6);
                                canvas2 = canvas4;
                            }
                            i5++;
                        }
                        if (!xa4Var.a() && xa4Var.K.b != 4) {
                            xa4Var.c(rectF, f5);
                            boolean z3 = xa4Var.K.a == 3;
                            xa4Var.h(canvas2, rectF, z3 ? etb.v0(etb.Fi, atbVar2) : yn2.o(v0, z ? 38 : 26), n2);
                            if (rectF.height() > gl.M(20.0f)) {
                                float centerX = rectF.centerX() - (xa4Var.c0 / 2.0f);
                                float centerY = rectF.centerY();
                                if (z3) {
                                    v0 = etb.v0(etb.Ji, atbVar2);
                                }
                                xa4Var2 = xa4Var;
                                xa4Var2.d(centerX, centerY, n2, v0, canvas2);
                                if (!xa4Var2.N || z || xa4Var2.O) {
                                    return;
                                }
                                canvas.drawLine(gl.S1(ua4Var2.m, ua4Var.m, f5), xa4Var2.getHeight() - 1, xa4Var2.getWidth(), xa4Var2.getHeight() - 1, etb.j0);
                                return;
                            }
                        }
                    }
                    xa4Var2 = xa4Var;
                    if (xa4Var2.N) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            paint = paint2;
            atbVar = atbVar3;
            ua4Var = ua4Var3;
            ua4Var2 = ua4Var4;
        } else {
            paint = paint2;
            ua4Var = ua4Var3;
            atbVar = atbVar3;
            z = z2;
            ua4Var2 = ua4Var4;
        }
        rectF = rectF2;
        xa4Var = this;
        if (z) {
        }
        l(f5, rectF, ua4Var2.a, ua4Var.a);
        int width2 = (int) (rectF.width() / 2.0f);
        ImageReceiver imageReceiver22 = xa4Var.b;
        imageReceiver22.q0(width2);
        imageReceiver22.i0(rectF.left, rectF.top, rectF.width(), rectF.height());
        imageReceiver22.h(canvas3, null);
        max = Math.max(0.0f, gl.S1(xa4Var.d0, xa4Var.e0, f5));
        f = xa4Var.f0;
        TextPaint textPaint22 = xa4Var.d;
        if (max != f) {
        }
        float S132 = gl.S1(ua4Var2.h, ua4Var.h, f5);
        textPaint22.setColor(v03);
        canvas3.save();
        canvas3.translate(gl.S1(ua4Var2.f, ua4Var.f, f5), gl.S1(ua4Var2.g, ua4Var.g, f5));
        canvas3.scale(S132, S132);
        CharSequence charSequence2 = xa4Var.W;
        canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, b(textPaint22, 0.0f), textPaint22);
        canvas2 = canvas;
        canvas2.restore();
        float S142 = gl.S1(ua4Var2.i, ua4Var.i, f5);
        float S152 = gl.S1(ua4Var2.j, ua4Var.j, f5);
        rectF.set(S142, S152 - gl.M(9.0f), xa4Var.b0 + S142, gl.M(9.0f) + S152);
        paint.setColor(yn2.o(v0, 34));
        canvas2.drawRoundRect(rectF, gl.M(9.0f), gl.M(9.0f), paint);
        TextPaint textPaint32 = xa4Var.e;
        textPaint32.setColor(v0);
        canvas2.drawText(xa4Var.K.c, gl.M(7.0f) + S142, b(textPaint32, S152), textPaint32);
        xa4Var.K.getClass();
        paint.setColor(v0);
        float M52 = (S142 + xa4Var.b0) - gl.M(8.5f);
        float M62 = gl.M(1.1f);
        while (i2 <= 1) {
        }
        S1 = gl.S1(ua4Var2.k, ua4Var.k, f5);
        S12 = gl.S1(ua4Var2.l, ua4Var.l, f5);
        float n52 = n(f5, 0.0f, 0.6f);
        n = n(f5, 0.3f, 1.0f);
        if (xa4Var.U != null) {
        }
        atbVar2 = atbVar;
        if (xa4Var.V != null) {
            TextPaint textPaint52 = xa4Var.h;
            textPaint52.setColor(v03);
            textPaint52.setAlpha((int) (n * 255.0f));
            float S172 = gl.S1(0.875f, 1.0f, f5);
            int round32 = Math.round(gl.V1(f5, xa4Var.U == null ? r3.getHeight() : 0, xa4Var.V.getHeight()) / S172);
            canvas2.save();
            canvas2.translate(S1, S12);
            canvas2.scale(S172, S172);
            canvas2.clipRect(0, 0, xa4Var.V.getWidth(), round32);
            xa4Var.V.draw(canvas2);
            canvas2.restore();
        }
        n2 = n(f5, 0.35f, 1.0f);
        if (n2 > 0.0f) {
        }
        xa4Var2 = xa4Var;
        if (xa4Var2.N) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        float f3;
        int size = View.MeasureSpec.getSize(i);
        if (this.J == null) {
            setMeasuredDimension(size, 0);
            return;
        }
        float measureText = this.e.measureText(this.K.c) + gl.M(14.0f);
        this.K.getClass();
        this.b0 = measureText + gl.M(10.0f);
        this.c0 = this.n.measureText(this.J.e) + gl.M(20.0f);
        this.f0 = -1.0f;
        int length = this.a0.length;
        ua4 ua4Var = this.T;
        RectF[] rectFArr = ua4Var.e;
        RectF rectF = ua4Var.c;
        RectF rectF2 = ua4Var.a;
        RectF rectF3 = ua4Var.b;
        int length2 = rectFArr.length;
        ua4 ua4Var2 = this.S;
        if (length2 != length) {
            ua4Var.e = new RectF[length];
            ua4Var2.e = new RectF[length];
            for (int i4 = 0; i4 < length; i4++) {
                ua4Var.e[i4] = new RectF();
                ua4Var2.e[i4] = new RectF();
            }
        }
        boolean z = this.K.a;
        TextPaint textPaint = this.h;
        TextPaint textPaint2 = this.f;
        if (z == 2) {
            int M = gl.M(12.0f);
            int M2 = gl.M(14.0f);
            int M3 = gl.M(6.0f);
            float f4 = size - (M << 1);
            int M4 = gl.M(56.0f);
            float f5 = M2;
            float f6 = f4 - f5;
            this.U = k(this.J.d, textPaint2, (int) (((f6 - gl.M(52.0f)) - f5) - (this.M ? gl.M(12.0f) + M4 : 0)), 2, 19);
            float max = Math.max(gl.M(40.0f), this.U.getHeight() + gl.M(22.0f));
            if (this.M) {
                max = Math.max(max, M4);
            }
            float f7 = M3 + M2;
            float f8 = max + f7 + f5;
            float f9 = M3;
            ua4Var2.p = (int) (f8 + f9);
            RectF rectF4 = ua4Var2.c;
            RectF rectF5 = ua4Var2.b;
            RectF rectF6 = ua4Var2.a;
            float f10 = M;
            int i5 = size - M;
            float f11 = i5;
            rectF4.set(f10, f9, f11, r1 - M3);
            float f12 = M + M2;
            rectF6.set(f12, f7, gl.M(40.0f) + r2, gl.M(40.0f) + r13);
            ua4Var2.h = 1.0f;
            ua4Var2.f = rectF6.right + gl.M(12.0f);
            ua4Var2.g = gl.M(10.0f) + r13;
            ua4Var2.k = ua4Var2.f;
            ua4Var2.l = gl.M(22.0f) + r13;
            int i6 = i5 - M2;
            float f13 = i6 - M4;
            float f14 = i6;
            rectF5.set(f13, f7, f14, r13 + M4);
            float M5 = gl.M(10.0f);
            ua4Var2.o = M5;
            ua4Var2.n = M5;
            if (this.M) {
                f3 = j(f4, 0.75f, or7.W4) + f9;
                rectF3.set(f10, f9, f11, f3);
            } else {
                rectF3.set(rectF5);
                f3 = f9;
            }
            ua4Var.n = gl.M(16.0f);
            ua4Var.o = 0.0f;
            float f15 = f3 + f5;
            rectF2.set(f12, f15, gl.M(40.0f) + r2, gl.M(40.0f) + f15);
            ua4Var.h = 1.0f;
            ua4Var.f = rectF2.right + gl.M(12.0f);
            ua4Var.g = gl.M(20.0f) + f15;
            this.V = k(this.J.d, textPaint, (int) (f4 - (M2 << 1)), 40, 21);
            ua4Var.k = f12;
            float M6 = f15 + gl.M(52.0f);
            ua4Var.l = M6;
            rectF.set(f10, f9, f11, o(f12, f14, M6 + this.V.getHeight()) + f5);
            ua4Var.p = (int) (rectF.bottom + f9);
            i(rectF4.bottom - f5);
            ua4Var2.i = f14 - this.b0;
            if (this.M) {
                ua4Var2.i = (rectF5.left - gl.M(10.0f)) - this.b0;
            }
            ua4Var2.j = rectF6.top + gl.M(10.0f);
            this.d0 = (ua4Var2.i - gl.M(8.0f)) - ua4Var2.f;
            float M7 = (((f6 - gl.M(52.0f)) - f5) - this.b0) - gl.M(8.0f);
            this.e0 = M7;
            ua4Var.i = m(M7) + ua4Var.f + gl.M(8.0f);
            ua4Var.j = ua4Var.g;
            i3 = size;
        } else if (z == 3) {
            this.U = k(this.J.d, textPaint2, ((size - gl.M(66.0f)) - gl.M(14.0f)) - (this.M ? gl.M(12.0f) + gl.M(48.0f) : 0), 1, 19);
            ua4Var2.p = gl.M(64.0f);
            RectF rectF7 = ua4Var2.b;
            ua4Var2.a.set(gl.M(14.0f), gl.M(12.0f), gl.M(54.0f), gl.M(52.0f));
            ua4Var2.h = 1.0f;
            ua4Var2.f = gl.M(66.0f);
            ua4Var2.g = gl.M(22.0f);
            ua4Var2.k = gl.M(66.0f);
            ua4Var2.l = gl.M(33.0f);
            i3 = size;
            rectF7.set(rw6.y(14.0f, i3, r2), gl.M(8.0f), i3 - gl.M(14.0f), gl.M(8.0f) + r2);
            float M8 = gl.M(8.0f);
            ua4Var2.o = M8;
            ua4Var2.n = M8;
            ua4Var2.m = gl.M(66.0f);
            if (this.M) {
                float f16 = i3;
                float j = j(f16, 0.66f, 360);
                f = 0.0f;
                rectF3.set(0.0f, 0.0f, f16, j);
                f2 = j;
            } else {
                f = 0.0f;
                rectF3.set(rectF7);
                f2 = 0.0f;
            }
            ua4Var.o = f;
            ua4Var.n = f;
            float M9 = f2 + gl.M(12.0f);
            rectF2.set(gl.M(14.0f), M9, gl.M(54.0f), gl.M(40.0f) + M9);
            ua4Var.h = 1.0f;
            ua4Var.f = gl.M(66.0f);
            ua4Var.g = gl.M(10.0f) + M9;
            this.V = k(this.J.d, textPaint, i3 - gl.M(80.0f), 40, 21);
            ua4Var.k = gl.M(66.0f);
            ua4Var.l = M9 + gl.M(22.0f);
            ua4Var.p = gl.M(14.0f) + ((int) o(gl.M(66.0f), i3 - gl.M(14.0f), ua4Var.l + this.V.getHeight()));
            ua4Var.m = gl.M(14.0f);
            i(ua4Var2.p - gl.M(4.0f));
            this.d0 = ((r4 + (this.M ? r2 + gl.M(12.0f) : 0)) - this.b0) - gl.M(8.0f);
            this.e0 = ((i3 - gl.M(80.0f)) - this.b0) - gl.M(8.0f);
            ua4Var2.i = m(this.d0) + gl.M(66.0f) + gl.M(6.0f);
            ua4Var.i = m(this.e0) + gl.M(66.0f) + gl.M(6.0f);
            ua4Var2.j = ua4Var2.g;
            ua4Var.j = ua4Var.g;
        } else {
            i3 = size;
            int M10 = i3 - gl.M(this.M ? 112.0f : 25.0f);
            this.U = k(this.J.d, textPaint2, M10, 3, 19);
            ua4Var2.p = Math.max(gl.M((Math.max(1, r4.getLineCount()) * 19) + 42), this.M ? gl.M(94.0f) : 0);
            RectF rectF8 = ua4Var2.b;
            ua4Var2.a.set(gl.M(14.0f), gl.M(10.0f), gl.M(30.0f), gl.M(26.0f));
            ua4Var2.h = 0.8666667f;
            ua4Var2.f = gl.M(36.0f);
            ua4Var2.g = gl.M(18.0f);
            ua4Var2.k = gl.M(14.0f);
            ua4Var2.l = gl.M(31.0f);
            rectF8.set(i3 - gl.M(83.0f), gl.M(10.0f), i3 - gl.M(11.0f), gl.M(82.0f));
            float M11 = gl.M(8.0f);
            ua4Var2.o = M11;
            ua4Var2.n = M11;
            ua4Var2.m = gl.M(14.0f);
            int M12 = i3 - gl.M(74.0f);
            this.V = k(this.J.d, textPaint, M12, 40, 21);
            rectF2.set(gl.M(14.0f), gl.M(12.0f), gl.M(50.0f), gl.M(48.0f));
            ua4Var.h = 1.0f;
            ua4Var.f = gl.M(60.0f);
            ua4Var.g = gl.M(22.0f);
            ua4Var.k = gl.M(60.0f);
            float M13 = gl.M(36.0f);
            ua4Var.l = M13;
            float height = M13 + this.V.getHeight();
            if (this.M) {
                rectF3.set(gl.M(60.0f), gl.M(10.0f) + height, gl.M(60.0f) + M12, height + gl.M(10.0f) + j(M12, 1.25f, 420));
                height = rectF3.bottom;
            } else {
                rectF3.set(rectF8);
            }
            float M14 = gl.M(10.0f);
            ua4Var.o = M14;
            ua4Var.n = M14;
            ua4Var.p = gl.M(14.0f) + ((int) o(gl.M(60.0f), gl.M(60.0f) + M12, height));
            ua4Var.m = gl.M(60.0f);
            i(ua4Var2.p - gl.M(4.0f));
            float M15 = M10 - gl.M(28.0f);
            float f17 = this.b0;
            this.d0 = (M15 - f17) / ua4Var2.h;
            this.e0 = (M12 - f17) - gl.M(8.0f);
            ua4Var2.i = (m(this.d0) * ua4Var2.h) + ua4Var2.f + gl.M(6.0f);
            ua4Var.i = m(this.e0) + ua4Var.f + gl.M(8.0f);
            ua4Var2.j = ua4Var2.g;
            ua4Var.j = ua4Var.g;
        }
        setMeasuredDimension(i3, Math.round((1.0f - this.g0) * gl.V1(this.Q, ua4Var2.p, ua4Var.p)));
    }

    public final void p() {
        va4 va4Var = this.I;
        if (va4Var != null) {
            setProgress(((dq7) va4Var).v3.V.a);
        }
    }

    public void setCollapse(float f) {
        if (this.g0 == f) {
            return;
        }
        this.g0 = f;
        requestLayout();
    }

    public void setHost(va4 va4Var) {
        this.I = va4Var;
    }

    public void setProgress(float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        if (this.Q == max) {
            return;
        }
        this.Q = max;
        requestLayout();
        invalidate();
    }

    @Override // gx5
    public void setScrimHidden(boolean z) {
        if (this.P != z) {
            this.P = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }
}
