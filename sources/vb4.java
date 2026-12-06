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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vb4 extends View implements ry5 {
    public final RectF E;
    public final Paint F;
    private final Path G;
    public final Drawable H;
    public tb4 I;
    public sr7 J;
    public ub4 K;
    public float L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public float Q;
    public Bitmap R;
    public final sb4 S;
    public final sb4 T;
    public StaticLayout U;
    public StaticLayout V;
    public CharSequence W;
    public final nvb a;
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

    public vb4(Context context, nvb nvbVar) {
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
        this.K = new ub4();
        this.L = 1.5f;
        this.S = new sb4();
        this.T = new sb4();
        this.W = "";
        this.a0 = new CharSequence[0];
        this.f0 = -1.0f;
        this.h0 = new RectF();
        this.a = nvbVar;
        textPaint.setTypeface(ul.o());
        textPaint.setTextSize(ul.M(15.0f));
        textPaint2.setTextSize(ul.M(12.0f));
        textPaint3.setTextSize(ul.M(15.0f));
        textPaint4.setTextSize(ul.M(16.0f));
        textPaint5.setTypeface(ul.o());
        textPaint5.setTextSize(ul.M(15.0f));
        textPaint6.setTypeface(ul.o());
        textPaint6.setTextSize(ul.M(14.0f));
        textPaint7.setTextSize(ul.M(14.0f));
        this.H = context.getDrawable(R.drawable.mini_external_link).mutate();
        yt7.i(this);
    }

    public static float b(TextPaint textPaint, float f) {
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        return gu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, f);
    }

    public static StaticLayout k(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3) {
        int max = Math.max(1, i);
        return d8b.c(yx3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0), textPaint, max, Layout.Alignment.ALIGN_NORMAL, Math.max(0.0f, ul.M(i3) - textPaint.getFontSpacing()), TextUtils.TruncateAt.END, max, i2, true);
    }

    public static void l(float f, RectF rectF, RectF rectF2, RectF rectF3) {
        rectF.set(ul.T1(rectF2.left, rectF3.left, f), ul.T1(rectF2.top, rectF3.top, f), ul.T1(rectF2.right, rectF3.right, f), ul.T1(rectF2.bottom, rectF3.bottom, f));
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
        sb4 sb4Var = this.T;
        sb4 sb4Var2 = this.S;
        if (!a) {
            l(f, rectF, sb4Var2.d, sb4Var.d);
            return;
        }
        RectF rectF2 = sb4Var2.b;
        RectF rectF3 = sb4Var.b;
        RectF rectF4 = this.E;
        l(f, rectF4, rectF2, rectF3);
        byte b = this.K.b;
        if (b == 2) {
            rectF.set(rectF4.left, rectF4.bottom - ul.M(48.0f), rectF4.right, rectF4.bottom);
        } else if (b != 3) {
            rectF.set(rectF4.left + ul.M(10.0f), rectF4.bottom - ul.M(50.0f), rectF4.right - ul.M(10.0f), rectF4.bottom - ul.M(10.0f));
        } else {
            rectF.set((rectF4.right - ul.M(10.0f)) - (this.c0 + ul.M(32.0f)), rectF4.bottom - ul.M(46.0f), rectF4.right - ul.M(10.0f), rectF4.bottom - ul.M(10.0f));
        }
    }

    @Override // ry5
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // ry5
    public final void e(Canvas canvas, float f) {
        this.O = true;
        draw(canvas);
        this.O = false;
    }

    public final void f(float f, float f2, float f3, int i, Canvas canvas) {
        TextPaint textPaint = this.n;
        textPaint.setColor(i);
        int i2 = (int) (f3 * 255.0f);
        textPaint.setAlpha(i2);
        canvas.drawText(this.J.e, f, b(textPaint, f2), textPaint);
        float measureText = textPaint.measureText(this.J.e) + f + ul.M(4.0f);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        Drawable drawable = this.H;
        drawable.setColorFilter(porterDuffColorFilter);
        drawable.setAlpha(i2);
        int i3 = (int) measureText;
        drawable.setBounds(i3, (int) (f2 - ul.M(8.0f)), ul.M(16.0f) + i3, (int) (f2 + ul.M(8.0f)));
        float f4 = ul.p * 0.05f;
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
        float max = Math.max(1, ul.M(0.66f));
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

    public sr7 getAd() {
        return this.J;
    }

    public int getMorphHeight() {
        return Math.round((1.0f - this.g0) * ul.W1(this.Q, this.S.p, this.T.p));
    }

    public float getProgress() {
        return this.Q;
    }

    public ub4 getStyle() {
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
            sb4 sb4Var = this.T;
            RectF[] rectFArr = sb4Var.e;
            int length = rectFArr.length;
            sb4 sb4Var2 = this.S;
            if (i >= length) {
                RectF rectF = sb4Var2.d;
                RectF rectF2 = sb4Var.d;
                rectF.set(rectF2.left, f, rectF2.right, f);
                return;
            } else {
                RectF rectF3 = sb4Var2.e[i];
                RectF rectF4 = rectFArr[i];
                rectF3.set(rectF4.left, f, rectF4.right, f);
                i++;
            }
        }
    }

    public final float j(float f, float f2, int i) {
        return Math.min(f / this.L, Math.min(f * f2, ul.M(i)));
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
        float v;
        float f4;
        sb4 sb4Var = this.T;
        RectF[] rectFArr = sb4Var.e;
        RectF rectF = sb4Var.d;
        int length = rectFArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int i2 = i / 2;
            float M = ((f2 - f) - ul.M(8.0f)) / 2.0f;
            if (i == length + (-1) && i % 2 == 0) {
                v = f;
                f4 = f2;
            } else {
                v = to9.v(M, ul.M(8.0f), i % 2, f);
                f4 = M + v;
            }
            float M2 = ul.M(10.0f) + f3 + (ul.M(48.0f) * i2);
            sb4Var.e[i].set(v, M2, f4, ul.M(40.0f) + M2);
            i++;
        }
        if (length > 0) {
            f3 = sb4Var.e[length - 1].bottom;
        }
        if (a()) {
            return f3;
        }
        if (this.K.b == 4) {
            return f3;
        }
        rectF.set(f, ul.M(10.0f) + f3, f2, f3 + ul.M(50.0f));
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
        sb4 sb4Var;
        nvb nvbVar;
        boolean z;
        sb4 sb4Var2;
        RectF rectF;
        vb4 vb4Var;
        float max;
        float f;
        Canvas canvas2;
        int i2;
        float T1;
        float T12;
        float n;
        nvb nvbVar2;
        float n2;
        vb4 vb4Var2;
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
        int i4 = svb.n6;
        nvb nvbVar3 = this.a;
        int w0 = svb.w0(i4, nvbVar3);
        int w02 = svb.w0(svb.d6, nvbVar3);
        int w03 = svb.w0(svb.G6, nvbVar3);
        boolean z2 = this.K.a == 2;
        Paint paint2 = this.w;
        sb4 sb4Var3 = this.T;
        sb4 sb4Var4 = this.S;
        RectF rectF2 = this.y;
        if (z2) {
            i = 0;
            l(f5, rectF2, sb4Var4.c, sb4Var3.c);
            paint2.setColor(qo2.f(svb.I.o() ? 0.1f : 0.06f, w02, w0));
            canvas3.drawRoundRect(rectF2, ul.M(16.0f), ul.M(16.0f), paint2);
            this.G.rewind();
            this.G.addRoundRect(rectF2, ul.M(16.0f), ul.M(16.0f), Path.Direction.CW);
            canvas3.save();
            canvas3.clipPath(this.G);
        } else {
            i = 0;
        }
        if (this.M) {
            RectF rectF3 = sb4Var4.b;
            RectF rectF4 = sb4Var3.b;
            RectF rectF5 = this.E;
            l(f5, rectF5, rectF3, rectF4);
            int round = Math.round(ul.T1(sb4Var4.n, sb4Var3.n, f5));
            int round2 = Math.round(ul.T1(sb4Var4.o, sb4Var3.o, f5));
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
                        textPaint.setTextSize(ul.M(14.0f));
                        textPaint.setColor(-1);
                        textPaint.setAlpha((int) (204.0f * f2));
                        String str2 = this.J.f;
                        if (str2 != null && (indexOf = (str = str2.replaceFirst("^https?://", "")).indexOf(47)) > 0) {
                            str = str.substring(0, indexOf);
                        }
                        CharSequence ellipsize = TextUtils.ellipsize(str, textPaint, (rectF2.width() - this.c0) - ul.M(42.0f), TextUtils.TruncateAt.END);
                        canvas3.drawText(ellipsize, 0, ellipsize.length(), rectF2.left + ul.M(14.0f), b(textPaint, rectF2.centerY()), textPaint);
                        canvas3 = canvas;
                        f((rectF2.right - ul.M(14.0f)) - this.c0, rectF2.centerY(), f2, -1, canvas3);
                        vb4Var = this;
                        nvbVar = nvbVar3;
                        rectF = rectF2;
                        paint = paint2;
                        sb4Var = sb4Var3;
                        sb4Var2 = sb4Var4;
                    } else {
                        vb4Var = this;
                        float f8 = f2;
                        if (b == 3) {
                            textPaint.setTextSize(ul.M(13.0f));
                            float M = ((rectF2.left - ul.M(8.0f)) - (rectF5.left + ul.M(10.0f))) - ul.M(24.0f);
                            String str3 = vb4Var.J.f;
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
                                float measureText = textPaint.measureText(ellipsize2, i3, ellipsize2.length()) + ul.M(24.0f);
                                float M2 = rectF5.left + ul.M(10.0f);
                                float f9 = rectF2.top;
                                float M3 = rectF5.left + ul.M(10.0f) + measureText;
                                float f10 = rectF2.bottom;
                                RectF rectF6 = vb4Var.h0;
                                rectF6.set(M2, f9, M3, f10);
                                vb4Var.g(canvas3, rectF6, f8);
                                textPaint.setColor(-1);
                                textPaint.setAlpha((int) (217.0f * f8));
                                int length = ellipsize2.length();
                                float M4 = rectF6.left + ul.M(12.0f);
                                float b2 = b(textPaint, rectF6.centerY());
                                f4 = f8;
                                nvbVar = nvbVar3;
                                paint = paint2;
                                sb4Var2 = sb4Var4;
                                rectF = rectF2;
                                sb4Var = sb4Var3;
                                canvas.drawText(ellipsize2, 0, length, M4, b2, textPaint);
                                canvas3 = canvas;
                            } else {
                                f4 = f8;
                                paint = paint2;
                                nvbVar = nvbVar3;
                                sb4Var = sb4Var3;
                                sb4Var2 = sb4Var4;
                                rectF = rectF2;
                            }
                            vb4Var.g(canvas3, rectF, f4);
                            vb4Var.f(ul.M(16.0f) + rectF.left, rectF.centerY(), f4, -1, canvas3);
                        } else {
                            paint = paint2;
                            nvbVar = nvbVar3;
                            sb4Var = sb4Var3;
                            sb4Var2 = sb4Var4;
                            rectF = rectF2;
                            vb4Var.g(canvas3, rectF, f8);
                            vb4Var.f(rectF.centerX() - (vb4Var.c0 / 2.0f), rectF.centerY(), f8, -1, canvas3);
                        }
                    }
                    if (z) {
                        canvas3.restore();
                    }
                    l(f5, rectF, sb4Var2.a, sb4Var.a);
                    int width = (int) (rectF.width() / 2.0f);
                    ImageReceiver imageReceiver2 = vb4Var.b;
                    imageReceiver2.q0(width);
                    imageReceiver2.i0(rectF.left, rectF.top, rectF.width(), rectF.height());
                    imageReceiver2.h(canvas3, null);
                    max = Math.max(0.0f, ul.T1(vb4Var.d0, vb4Var.e0, f5));
                    f = vb4Var.f0;
                    TextPaint textPaint2 = vb4Var.d;
                    if (max != f) {
                        vb4Var.f0 = max;
                        vb4Var.W = TextUtils.ellipsize(vb4Var.J.c, textPaint2, max, TextUtils.TruncateAt.END);
                    }
                    float T13 = ul.T1(sb4Var2.h, sb4Var.h, f5);
                    textPaint2.setColor(w03);
                    canvas3.save();
                    canvas3.translate(ul.T1(sb4Var2.f, sb4Var.f, f5), ul.T1(sb4Var2.g, sb4Var.g, f5));
                    canvas3.scale(T13, T13);
                    CharSequence charSequence = vb4Var.W;
                    canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, b(textPaint2, 0.0f), textPaint2);
                    canvas2 = canvas;
                    canvas2.restore();
                    float T14 = ul.T1(sb4Var2.i, sb4Var.i, f5);
                    float T15 = ul.T1(sb4Var2.j, sb4Var.j, f5);
                    rectF.set(T14, T15 - ul.M(9.0f), vb4Var.b0 + T14, ul.M(9.0f) + T15);
                    paint.setColor(qo2.o(w0, 34));
                    canvas2.drawRoundRect(rectF, ul.M(9.0f), ul.M(9.0f), paint);
                    TextPaint textPaint3 = vb4Var.e;
                    textPaint3.setColor(w0);
                    canvas2.drawText(vb4Var.K.c, ul.M(7.0f) + T14, b(textPaint3, T15), textPaint3);
                    vb4Var.K.getClass();
                    paint.setColor(w0);
                    float M5 = (T14 + vb4Var.b0) - ul.M(8.5f);
                    float M6 = ul.M(1.1f);
                    for (i2 = -1; i2 <= 1; i2++) {
                        canvas2.drawCircle(M5, (ul.M(3.4f) * i2) + T15, M6, paint);
                    }
                    T1 = ul.T1(sb4Var2.k, sb4Var.k, f5);
                    T12 = ul.T1(sb4Var2.l, sb4Var.l, f5);
                    float n5 = n(f5, 0.0f, 0.6f);
                    n = n(f5, 0.3f, 1.0f);
                    if (vb4Var.U != null || n5 >= 1.0f) {
                        nvbVar2 = nvbVar;
                    } else {
                        nvbVar2 = nvbVar;
                        int w04 = svb.w0(svb.g9, nvbVar2);
                        TextPaint textPaint4 = vb4Var.f;
                        textPaint4.setColor(w04);
                        textPaint4.setAlpha((int) ((1.0f - n5) * 255.0f));
                        float T16 = ul.T1(1.0f, 1.0666667f, f5);
                        canvas2.save();
                        canvas2.translate(T1, T12);
                        canvas2.scale(T16, T16);
                        vb4Var.U.draw(canvas2);
                        canvas2.restore();
                    }
                    if (vb4Var.V != null && n > 0.0f) {
                        TextPaint textPaint5 = vb4Var.h;
                        textPaint5.setColor(w03);
                        textPaint5.setAlpha((int) (n * 255.0f));
                        float T17 = ul.T1(0.875f, 1.0f, f5);
                        int round3 = Math.round(ul.W1(f5, vb4Var.U == null ? r3.getHeight() : 0, vb4Var.V.getHeight()) / T17);
                        canvas2.save();
                        canvas2.translate(T1, T12);
                        canvas2.scale(T17, T17);
                        canvas2.clipRect(0, 0, vb4Var.V.getWidth(), round3);
                        vb4Var.V.draw(canvas2);
                        canvas2.restore();
                    }
                    n2 = n(f5, 0.35f, 1.0f);
                    if (n2 > 0.0f) {
                        int i5 = 0;
                        while (true) {
                            RectF[] rectFArr = sb4Var.e;
                            if (i5 >= rectFArr.length) {
                                break;
                            }
                            l(f5, rectF, sb4Var2.e[i5], rectFArr[i5]);
                            vb4Var.h(canvas2, rectF, qo2.o(w0, z ? 38 : 26), n2);
                            if (rectF.height() > ul.M(20.0f)) {
                                TextPaint textPaint6 = vb4Var.r;
                                textPaint6.setColor(w0);
                                textPaint6.setAlpha((int) (n2 * 255.0f));
                                CharSequence ellipsize3 = TextUtils.ellipsize(vb4Var.a0[i5], textPaint6, rectF.width() - ul.M(16.0f), TextUtils.TruncateAt.END);
                                Canvas canvas4 = canvas2;
                                canvas4.drawText(ellipsize3, 0, ellipsize3.length(), rectF.centerX() - (textPaint6.measureText(ellipsize3, 0, ellipsize3.length()) / 2.0f), b(textPaint6, rectF.centerY()), textPaint6);
                                canvas2 = canvas4;
                            }
                            i5++;
                        }
                        if (!vb4Var.a() && vb4Var.K.b != 4) {
                            vb4Var.c(rectF, f5);
                            boolean z3 = vb4Var.K.a == 3;
                            vb4Var.h(canvas2, rectF, z3 ? svb.w0(svb.Di, nvbVar2) : qo2.o(w0, z ? 38 : 26), n2);
                            if (rectF.height() > ul.M(20.0f)) {
                                float centerX = rectF.centerX() - (vb4Var.c0 / 2.0f);
                                float centerY = rectF.centerY();
                                if (z3) {
                                    w0 = svb.w0(svb.Hi, nvbVar2);
                                }
                                vb4Var2 = vb4Var;
                                vb4Var2.f(centerX, centerY, n2, w0, canvas2);
                                if (!vb4Var2.N || z || vb4Var2.O) {
                                    return;
                                }
                                canvas.drawLine(ul.T1(sb4Var2.m, sb4Var.m, f5), vb4Var2.getHeight() - 1, vb4Var2.getWidth(), vb4Var2.getHeight() - 1, svb.j0);
                                return;
                            }
                        }
                    }
                    vb4Var2 = vb4Var;
                    if (vb4Var2.N) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            paint = paint2;
            nvbVar = nvbVar3;
            sb4Var = sb4Var3;
            sb4Var2 = sb4Var4;
        } else {
            paint = paint2;
            sb4Var = sb4Var3;
            nvbVar = nvbVar3;
            z = z2;
            sb4Var2 = sb4Var4;
        }
        rectF = rectF2;
        vb4Var = this;
        if (z) {
        }
        l(f5, rectF, sb4Var2.a, sb4Var.a);
        int width2 = (int) (rectF.width() / 2.0f);
        ImageReceiver imageReceiver22 = vb4Var.b;
        imageReceiver22.q0(width2);
        imageReceiver22.i0(rectF.left, rectF.top, rectF.width(), rectF.height());
        imageReceiver22.h(canvas3, null);
        max = Math.max(0.0f, ul.T1(vb4Var.d0, vb4Var.e0, f5));
        f = vb4Var.f0;
        TextPaint textPaint22 = vb4Var.d;
        if (max != f) {
        }
        float T132 = ul.T1(sb4Var2.h, sb4Var.h, f5);
        textPaint22.setColor(w03);
        canvas3.save();
        canvas3.translate(ul.T1(sb4Var2.f, sb4Var.f, f5), ul.T1(sb4Var2.g, sb4Var.g, f5));
        canvas3.scale(T132, T132);
        CharSequence charSequence2 = vb4Var.W;
        canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, b(textPaint22, 0.0f), textPaint22);
        canvas2 = canvas;
        canvas2.restore();
        float T142 = ul.T1(sb4Var2.i, sb4Var.i, f5);
        float T152 = ul.T1(sb4Var2.j, sb4Var.j, f5);
        rectF.set(T142, T152 - ul.M(9.0f), vb4Var.b0 + T142, ul.M(9.0f) + T152);
        paint.setColor(qo2.o(w0, 34));
        canvas2.drawRoundRect(rectF, ul.M(9.0f), ul.M(9.0f), paint);
        TextPaint textPaint32 = vb4Var.e;
        textPaint32.setColor(w0);
        canvas2.drawText(vb4Var.K.c, ul.M(7.0f) + T142, b(textPaint32, T152), textPaint32);
        vb4Var.K.getClass();
        paint.setColor(w0);
        float M52 = (T142 + vb4Var.b0) - ul.M(8.5f);
        float M62 = ul.M(1.1f);
        while (i2 <= 1) {
        }
        T1 = ul.T1(sb4Var2.k, sb4Var.k, f5);
        T12 = ul.T1(sb4Var2.l, sb4Var.l, f5);
        float n52 = n(f5, 0.0f, 0.6f);
        n = n(f5, 0.3f, 1.0f);
        if (vb4Var.U != null) {
        }
        nvbVar2 = nvbVar;
        if (vb4Var.V != null) {
            TextPaint textPaint52 = vb4Var.h;
            textPaint52.setColor(w03);
            textPaint52.setAlpha((int) (n * 255.0f));
            float T172 = ul.T1(0.875f, 1.0f, f5);
            int round32 = Math.round(ul.W1(f5, vb4Var.U == null ? r3.getHeight() : 0, vb4Var.V.getHeight()) / T172);
            canvas2.save();
            canvas2.translate(T1, T12);
            canvas2.scale(T172, T172);
            canvas2.clipRect(0, 0, vb4Var.V.getWidth(), round32);
            vb4Var.V.draw(canvas2);
            canvas2.restore();
        }
        n2 = n(f5, 0.35f, 1.0f);
        if (n2 > 0.0f) {
        }
        vb4Var2 = vb4Var;
        if (vb4Var2.N) {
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
        float measureText = this.e.measureText(this.K.c) + ul.M(14.0f);
        this.K.getClass();
        this.b0 = measureText + ul.M(10.0f);
        this.c0 = this.n.measureText(this.J.e) + ul.M(20.0f);
        this.f0 = -1.0f;
        int length = this.a0.length;
        sb4 sb4Var = this.T;
        RectF[] rectFArr = sb4Var.e;
        RectF rectF = sb4Var.c;
        RectF rectF2 = sb4Var.a;
        RectF rectF3 = sb4Var.b;
        int length2 = rectFArr.length;
        sb4 sb4Var2 = this.S;
        if (length2 != length) {
            sb4Var.e = new RectF[length];
            sb4Var2.e = new RectF[length];
            for (int i4 = 0; i4 < length; i4++) {
                sb4Var.e[i4] = new RectF();
                sb4Var2.e[i4] = new RectF();
            }
        }
        boolean z = this.K.a;
        TextPaint textPaint = this.h;
        TextPaint textPaint2 = this.f;
        if (z == 2) {
            int M = ul.M(12.0f);
            int M2 = ul.M(14.0f);
            int M3 = ul.M(6.0f);
            float f4 = size - (M << 1);
            int M4 = ul.M(56.0f);
            float f5 = M2;
            float f6 = f4 - f5;
            this.U = k(this.J.d, textPaint2, (int) (((f6 - ul.M(52.0f)) - f5) - (this.M ? ul.M(12.0f) + M4 : 0)), 2, 19);
            float max = Math.max(ul.M(40.0f), this.U.getHeight() + ul.M(22.0f));
            if (this.M) {
                max = Math.max(max, M4);
            }
            float f7 = M3 + M2;
            float f8 = max + f7 + f5;
            float f9 = M3;
            sb4Var2.p = (int) (f8 + f9);
            RectF rectF4 = sb4Var2.c;
            RectF rectF5 = sb4Var2.b;
            RectF rectF6 = sb4Var2.a;
            float f10 = M;
            int i5 = size - M;
            float f11 = i5;
            rectF4.set(f10, f9, f11, r1 - M3);
            float f12 = M + M2;
            rectF6.set(f12, f7, ul.M(40.0f) + r2, ul.M(40.0f) + r13);
            sb4Var2.h = 1.0f;
            sb4Var2.f = rectF6.right + ul.M(12.0f);
            sb4Var2.g = ul.M(10.0f) + r13;
            sb4Var2.k = sb4Var2.f;
            sb4Var2.l = ul.M(22.0f) + r13;
            int i6 = i5 - M2;
            float f13 = i6 - M4;
            float f14 = i6;
            rectF5.set(f13, f7, f14, r13 + M4);
            float M5 = ul.M(10.0f);
            sb4Var2.o = M5;
            sb4Var2.n = M5;
            if (this.M) {
                f3 = j(f4, 0.75f, yt7.W4) + f9;
                rectF3.set(f10, f9, f11, f3);
            } else {
                rectF3.set(rectF5);
                f3 = f9;
            }
            sb4Var.n = ul.M(16.0f);
            sb4Var.o = 0.0f;
            float f15 = f3 + f5;
            rectF2.set(f12, f15, ul.M(40.0f) + r2, ul.M(40.0f) + f15);
            sb4Var.h = 1.0f;
            sb4Var.f = rectF2.right + ul.M(12.0f);
            sb4Var.g = ul.M(20.0f) + f15;
            this.V = k(this.J.d, textPaint, (int) (f4 - (M2 << 1)), 40, 21);
            sb4Var.k = f12;
            float M6 = f15 + ul.M(52.0f);
            sb4Var.l = M6;
            rectF.set(f10, f9, f11, o(f12, f14, M6 + this.V.getHeight()) + f5);
            sb4Var.p = (int) (rectF.bottom + f9);
            i(rectF4.bottom - f5);
            sb4Var2.i = f14 - this.b0;
            if (this.M) {
                sb4Var2.i = (rectF5.left - ul.M(10.0f)) - this.b0;
            }
            sb4Var2.j = rectF6.top + ul.M(10.0f);
            this.d0 = (sb4Var2.i - ul.M(8.0f)) - sb4Var2.f;
            float M7 = (((f6 - ul.M(52.0f)) - f5) - this.b0) - ul.M(8.0f);
            this.e0 = M7;
            sb4Var.i = m(M7) + sb4Var.f + ul.M(8.0f);
            sb4Var.j = sb4Var.g;
            i3 = size;
        } else if (z == 3) {
            this.U = k(this.J.d, textPaint2, ((size - ul.M(66.0f)) - ul.M(14.0f)) - (this.M ? ul.M(12.0f) + ul.M(48.0f) : 0), 1, 19);
            sb4Var2.p = ul.M(64.0f);
            RectF rectF7 = sb4Var2.b;
            sb4Var2.a.set(ul.M(14.0f), ul.M(12.0f), ul.M(54.0f), ul.M(52.0f));
            sb4Var2.h = 1.0f;
            sb4Var2.f = ul.M(66.0f);
            sb4Var2.g = ul.M(22.0f);
            sb4Var2.k = ul.M(66.0f);
            sb4Var2.l = ul.M(33.0f);
            i3 = size;
            rectF7.set(ez6.x(14.0f, i3, r2), ul.M(8.0f), i3 - ul.M(14.0f), ul.M(8.0f) + r2);
            float M8 = ul.M(8.0f);
            sb4Var2.o = M8;
            sb4Var2.n = M8;
            sb4Var2.m = ul.M(66.0f);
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
            sb4Var.o = f;
            sb4Var.n = f;
            float M9 = f2 + ul.M(12.0f);
            rectF2.set(ul.M(14.0f), M9, ul.M(54.0f), ul.M(40.0f) + M9);
            sb4Var.h = 1.0f;
            sb4Var.f = ul.M(66.0f);
            sb4Var.g = ul.M(10.0f) + M9;
            this.V = k(this.J.d, textPaint, i3 - ul.M(80.0f), 40, 21);
            sb4Var.k = ul.M(66.0f);
            sb4Var.l = M9 + ul.M(22.0f);
            sb4Var.p = ul.M(14.0f) + ((int) o(ul.M(66.0f), i3 - ul.M(14.0f), sb4Var.l + this.V.getHeight()));
            sb4Var.m = ul.M(14.0f);
            i(sb4Var2.p - ul.M(4.0f));
            this.d0 = ((r4 + (this.M ? r2 + ul.M(12.0f) : 0)) - this.b0) - ul.M(8.0f);
            this.e0 = ((i3 - ul.M(80.0f)) - this.b0) - ul.M(8.0f);
            sb4Var2.i = m(this.d0) + ul.M(66.0f) + ul.M(6.0f);
            sb4Var.i = m(this.e0) + ul.M(66.0f) + ul.M(6.0f);
            sb4Var2.j = sb4Var2.g;
            sb4Var.j = sb4Var.g;
        } else {
            i3 = size;
            int M10 = i3 - ul.M(this.M ? 112.0f : 25.0f);
            this.U = k(this.J.d, textPaint2, M10, 3, 19);
            sb4Var2.p = Math.max(ul.M((Math.max(1, r4.getLineCount()) * 19) + 42), this.M ? ul.M(94.0f) : 0);
            RectF rectF8 = sb4Var2.b;
            sb4Var2.a.set(ul.M(14.0f), ul.M(10.0f), ul.M(30.0f), ul.M(26.0f));
            sb4Var2.h = 0.8666667f;
            sb4Var2.f = ul.M(36.0f);
            sb4Var2.g = ul.M(18.0f);
            sb4Var2.k = ul.M(14.0f);
            sb4Var2.l = ul.M(31.0f);
            rectF8.set(i3 - ul.M(83.0f), ul.M(10.0f), i3 - ul.M(11.0f), ul.M(82.0f));
            float M11 = ul.M(8.0f);
            sb4Var2.o = M11;
            sb4Var2.n = M11;
            sb4Var2.m = ul.M(14.0f);
            int M12 = i3 - ul.M(74.0f);
            this.V = k(this.J.d, textPaint, M12, 40, 21);
            rectF2.set(ul.M(14.0f), ul.M(12.0f), ul.M(50.0f), ul.M(48.0f));
            sb4Var.h = 1.0f;
            sb4Var.f = ul.M(60.0f);
            sb4Var.g = ul.M(22.0f);
            sb4Var.k = ul.M(60.0f);
            float M13 = ul.M(36.0f);
            sb4Var.l = M13;
            float height = M13 + this.V.getHeight();
            if (this.M) {
                rectF3.set(ul.M(60.0f), ul.M(10.0f) + height, ul.M(60.0f) + M12, height + ul.M(10.0f) + j(M12, 1.25f, 420));
                height = rectF3.bottom;
            } else {
                rectF3.set(rectF8);
            }
            float M14 = ul.M(10.0f);
            sb4Var.o = M14;
            sb4Var.n = M14;
            sb4Var.p = ul.M(14.0f) + ((int) o(ul.M(60.0f), ul.M(60.0f) + M12, height));
            sb4Var.m = ul.M(60.0f);
            i(sb4Var2.p - ul.M(4.0f));
            float M15 = M10 - ul.M(28.0f);
            float f17 = this.b0;
            this.d0 = (M15 - f17) / sb4Var2.h;
            this.e0 = (M12 - f17) - ul.M(8.0f);
            sb4Var2.i = (m(this.d0) * sb4Var2.h) + sb4Var2.f + ul.M(6.0f);
            sb4Var.i = m(this.e0) + sb4Var.f + ul.M(8.0f);
            sb4Var2.j = sb4Var2.g;
            sb4Var.j = sb4Var.g;
        }
        setMeasuredDimension(i3, Math.round((1.0f - this.g0) * ul.W1(this.Q, sb4Var2.p, sb4Var.p)));
    }

    public final void p() {
        tb4 tb4Var = this.I;
        if (tb4Var != null) {
            setProgress(((mr7) tb4Var).F3.V.a);
        }
    }

    public void setCollapse(float f) {
        if (this.g0 == f) {
            return;
        }
        this.g0 = f;
        requestLayout();
    }

    public void setHost(tb4 tb4Var) {
        this.I = tb4Var;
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

    @Override // ry5
    public void setScrimHidden(boolean z) {
        if (this.P != z) {
            this.P = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }
}
