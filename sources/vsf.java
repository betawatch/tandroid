// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vsf extends View {
    public float H;
    public ObjectAnimator I;
    public final View J;
    public int[] K;
    public final w30 L;
    public final Paint M;
    public float N;
    public final wie a;
    public final dha b;
    public final Paint c;
    public final Paint d;
    public final TextPaint e;
    public final Paint f;
    public String h;
    public int n;
    public int r;
    public final RectF s;
    public boolean w;
    public final Canvas x;
    public final Bitmap y;

    public vsf(Context context, boolean z, View view, wie wieVar) {
        super(context);
        this.K = new int[4];
        this.L = new w30(this);
        this.M = new Paint(1);
        this.a = wieVar;
        this.b = new dha(wieVar);
        this.s = new RectF();
        if (z) {
            Bitmap createBitmap = Bitmap.createBitmap(nm.M(18.0f), nm.M(18.0f), Bitmap.Config.ARGB_4444);
            this.y = createBitmap;
            this.x = new Canvas(createBitmap);
        }
        this.J = view;
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(nm.M(14.0f));
        textPaint.setTypeface(nm.o());
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setColor(0);
        paint.setStrokeCap(Paint.Cap.ROUND);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        paint.setXfermode(new PorterDuffXfermode(mode));
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint2.setColor(0);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.f = new Paint(1);
    }

    private void setProgress(float f) {
        if (this.H == f) {
            return;
        }
        this.H = f;
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        if (z == this.w) {
            return;
        }
        this.w = z;
        if (z2) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, this.L, z ? 1.0f : 0.0f);
            this.I = ofFloat;
            ofFloat.setDuration(300L);
            this.I.start();
            return;
        }
        ObjectAnimator objectAnimator = this.I;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.H = z ? 1.0f : 0.0f;
        invalidate();
    }

    public final void b(int i, int i2) {
        int[] iArr = this.K;
        if (iArr == null) {
            iArr = new int[4];
            this.K = iArr;
        }
        iArr[i] = i2;
        invalidate();
    }

    public TextPaint getTextPaint() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        Canvas canvas2 = canvas;
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.s;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        View view = this.J;
        dha dhaVar = this.b;
        aje.H1(this, view, dhaVar);
        canvas2.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, dhaVar.b(1.0f, 1));
        if (this.N > 0.0f) {
            canvas2.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, this.M);
        }
        int i = aje.Tc;
        wie wieVar = this.a;
        int u0 = aje.u0(i, wieVar);
        TextPaint textPaint = this.e;
        textPaint.setColor(u0);
        int E = vs8.E(28.0f, getMeasuredWidth() - this.n, 2);
        canvas2.drawText(this.h, nm.M(28.0f) + E, nm.M(21.0f), textPaint);
        canvas2.save();
        canvas2.translate(E, nm.M(7.0f));
        Bitmap bitmap = this.y;
        int i2 = 0;
        Paint paint = this.f;
        if (bitmap != null) {
            float f3 = this.H;
            float f4 = f3 / 0.5f;
            if (f3 <= 0.5f) {
                f = f4;
                f2 = 1.0f;
            } else {
                f4 = 2.0f - f4;
                f = 1.0f;
                f2 = 1.0f;
            }
            float M = nm.M(f2) * f4;
            rectF.set(M, M, nm.M(18.0f) - M, nm.M(18.0f) - M);
            bitmap.eraseColor(0);
            paint.setColor(aje.u0(i, wieVar));
            float width = rectF.width() / 2.0f;
            float height = rectF.height() / 2.0f;
            Canvas canvas3 = this.x;
            canvas3.drawRoundRect(rectF, width, height, paint);
            if (f != f2) {
                float min = Math.min(nm.M(7.0f), (nm.M(7.0f) * f) + M);
                rectF.set(nm.M(2.0f) + min, nm.M(2.0f) + min, nm.M(16.0f) - min, nm.M(16.0f) - min);
                canvas3.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, this.c);
            }
            if (this.H > 0.5f) {
                float f5 = f2 - f4;
                Paint paint2 = this.d;
                canvas3.drawLine(nm.M(7.3f), nm.M(13.0f), (int) (nm.M(7.3f) - (nm.M(2.5f) * f5)), (int) (nm.M(13.0f) - (nm.M(2.5f) * f5)), paint2);
                canvas3.drawLine(nm.M(7.3f), nm.M(13.0f), (int) ((nm.M(6.0f) * f5) + nm.M(7.3f)), (int) (nm.M(13.0f) - (nm.M(6.0f) * f5)), paint2);
            }
            canvas2.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        } else {
            rectF.set(0.0f, 0.0f, nm.M(18.0f), nm.M(18.0f));
            int[] iArr = this.K;
            if (iArr[3] != 0) {
                while (i2 < 4) {
                    paint.setColor(this.K[i2]);
                    RectF rectF2 = rectF;
                    canvas2.drawArc(rectF2, (i2 * 90) - 90, 90.0f, true, paint);
                    i2++;
                    rectF = rectF2;
                    canvas2 = canvas;
                }
            } else {
                RectF rectF3 = rectF;
                if (iArr[2] != 0) {
                    while (i2 < 3) {
                        paint.setColor(this.K[i2]);
                        RectF rectF4 = rectF3;
                        canvas.drawArc(rectF4, (i2 * yv7.E1) - 90, 120.0f, true, paint);
                        rectF3 = rectF4;
                        i2++;
                    }
                } else if (iArr[1] != 0) {
                    while (i2 < 2) {
                        paint.setColor(this.K[i2]);
                        RectF rectF5 = rectF3;
                        canvas.drawArc(rectF5, (i2 * yv7.J2) - 90, 180.0f, true, paint);
                        i2++;
                        rectF3 = rectF5;
                    }
                } else {
                    canvas2 = canvas;
                    paint.setColor(iArr[0]);
                    canvas2.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.height() / 2.0f, paint);
                }
            }
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(56.0f) + this.r, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), TLObject.FLAG_30));
    }

    public void setDimAmount(float f) {
        this.N = f;
        this.M.setColor(ro2.p(-16777216, (int) (f * 255.0f)));
        invalidate();
    }
}
