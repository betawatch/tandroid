// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x15 extends Drawable {
    public final Paint a;
    private final Path b;
    public boolean c;
    public float d;
    public float e;
    public ValueAnimator f;
    public ValueAnimator g;

    public x15(int i) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        this.c = false;
        this.d = 0.0f;
        paint.setColor(i);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(1.33f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    public final void a(Canvas canvas, float f, float f2, float f3) {
        this.b.rewind();
        float f4 = f3 * 4.0f;
        float f5 = (f2 - f4) * f;
        this.b.moveTo(18.25f * f, f5);
        this.b.lineTo(27.0f * f, (f2 + f4) * f);
        this.b.lineTo(f * 35.75f, f5);
        canvas.drawPath(this.b, this.a);
    }

    public final void b(int i, boolean z) {
        ValueAnimator valueAnimator;
        float f = i == 0 ? 1.0f : 0.0f;
        final byte b = 0;
        final byte b2 = 1;
        if (i != 0) {
            boolean z2 = i == 2;
            boolean z3 = z && this.e < 0.5f;
            if (this.c != z2 || ((valueAnimator = this.g) != null && valueAnimator.isRunning())) {
                this.c = z2;
                ValueAnimator valueAnimator2 = this.g;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                if (z3) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z2 ? 1.0f : 0.0f);
                    this.g = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: w15
                        public final /* synthetic */ x15 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                            byte b3 = b2;
                            x15 x15Var = this.b;
                            switch (b3) {
                                case 0:
                                    x15Var.e = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                    x15Var.invalidateSelf();
                                    break;
                                default:
                                    x15Var.d = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                    x15Var.invalidateSelf();
                                    break;
                            }
                        }
                    });
                    this.g.setDuration(260L);
                    this.g.setInterpolator(i63.h);
                    this.g.start();
                } else {
                    this.d = z2 ? 1.0f : 0.0f;
                    invalidateSelf();
                }
            }
        }
        ValueAnimator valueAnimator3 = this.f;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        if (!z) {
            this.e = f;
            invalidateSelf();
            return;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.e, f);
        this.f = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: w15
            public final /* synthetic */ x15 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b;
                x15 x15Var = this.b;
                switch (b3) {
                    case 0:
                        x15Var.e = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        x15Var.invalidateSelf();
                        break;
                    default:
                        x15Var.d = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        x15Var.invalidateSelf();
                        break;
                }
            }
        });
        this.f.setDuration(220L);
        this.f.setInterpolator(i63.h);
        this.f.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float width = bounds.width() / 54.0f;
        float f = this.e;
        float f2 = this.d;
        float f3 = ((1.0f - f) * f2) + f;
        float z = sh4.z(1.0f, f2, 1.0f - f, f);
        float f4 = 1.0f - f;
        Paint paint = this.a;
        int alpha = paint.getAlpha();
        canvas.save();
        canvas.translate(bounds.left, bounds.top);
        if (f3 > 0.0f) {
            paint.setAlpha(Math.round(alpha * f3));
            a(canvas, width, nm.V1(15.5f, 27.0f, f4), -1.0f);
        }
        if (z > 0.0f) {
            paint.setAlpha(Math.round(alpha * z));
            a(canvas, width, nm.V1(38.5f, 27.0f, f4), 1.0f);
        }
        paint.setAlpha(alpha);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return nm.M(14.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return nm.M(14.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
