// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class x19 extends mf0 implements fs5 {
    public static final pn h0 = new pn("crossfadeProgress", (byte) 11);
    public boolean H;
    public float I;
    public float J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public final Path O;
    public final RectF P;
    public final Paint Q;
    public boolean R;
    public float S;
    public float T;
    public ImageReceiver U;
    public final ImageReceiver V;
    public float W;
    public iu5 a0;
    public boolean b0;
    public float c0;
    public y39 d0;
    public boolean e0;
    public float f0;
    public o39 g0;

    public x19(Context context) {
        super(context);
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.O = new Path();
        this.P = new RectF();
        this.R = true;
        this.S = 1.0f;
        this.b0 = true;
        this.f0 = 1.0f;
        this.g0 = null;
        setLayerType(2, null);
        this.V = new ImageReceiver(this);
        Paint paint = new Paint(1);
        this.Q = paint;
        paint.setColor(-16777216);
    }

    @Override // fs5
    public final void a(o39 o39Var) {
        this.g0 = o39Var;
    }

    public float getForegroundAlpha() {
        return this.W;
    }

    public k02 getPrevFragment() {
        return null;
    }

    public int getRoundRadiusForExpand() {
        return !this.N ? getRoundRadius()[0] : this.L;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        y39 y39Var = this.d0;
        if (y39Var != null) {
            y39Var.invalidate();
        }
        o39 o39Var = this.g0;
        if (o39Var != null) {
            o39Var.run();
        }
    }

    @Override // mf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.V.H();
    }

    @Override // mf0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.V.J();
        iu5 iu5Var = this.a0;
        if (iu5Var != null) {
            iu5Var.a();
            this.a0 = null;
        }
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        p39 p39Var;
        boolean z;
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        y39 y39Var = this.d0;
        boolean z2 = y39Var != null && y39Var.getVisibility() == 0 && this.N && this.I > 0.0f;
        if (z2) {
            p39 blurDrawer = this.d0.getBlurDrawer();
            p39Var = blurDrawer;
            z2 = blurDrawer != null;
        } else {
            p39Var = null;
        }
        float f5 = ho4.f(1.0f, this.W, this.f0, (1.0f - this.c0) * (this.e0 ? (int) bm.O(3.5f) : 0.0f));
        qm qmVar = this.e;
        ImageReceiver imageReceiver = qmVar != null ? qmVar.k : this.a;
        int i2 = this.L;
        if (i2 > 0) {
            this.O.rewind();
            RectF rectF = bm.P;
            rectF.set(f5, f5, measuredWidth - f5, measuredHeight - f5);
            float f6 = i2;
            this.O.addRoundRect(rectF, f6, f6, Path.Direction.CW);
            canvas.clipPath(this.O);
        }
        canvas.save();
        float f7 = this.S;
        float f8 = measuredWidth;
        float f9 = measuredHeight;
        canvas.scale(f7, f7, f8 / 2.0f, f9 / 2.0f);
        if (z2) {
            measuredHeight = this.H ? Math.min(measuredHeight, measuredWidth) : (int) (f9 - bm.V1(0.0f, this.M / this.J, this.I));
        }
        ImageReceiver imageReceiver2 = this.U;
        if (imageReceiver2 != null) {
            float f10 = this.T;
            float f11 = (1.0f - f10) * 1.0f;
            if (f10 > 0.0f) {
                float f12 = imageReceiver2.L0;
                float f13 = imageReceiver2.M0;
                f2 = 2.0f;
                float f14 = imageReceiver2.N0;
                f = 0.0f;
                float f15 = imageReceiver2.O0;
                float alpha = imageReceiver2.getAlpha();
                i = 0;
                float f16 = f5 * 2.0f;
                z = z2;
                f4 = f11;
                this.U.g0(f5, f5, f8 - f16, measuredHeight - f16);
                this.U.setAlpha(f10);
                this.U.g(canvas);
                this.U.g0(f12, f13, f14, f15);
                this.U.setAlpha(alpha);
            } else {
                z = z2;
                f = 0.0f;
                f4 = f11;
                f2 = 2.0f;
                i = 0;
            }
            f3 = f4;
        } else {
            z = z2;
            f = 0.0f;
            f2 = 2.0f;
            i = 0;
            f3 = 1.0f;
        }
        if (imageReceiver != null && f3 > f && (this.W < 1.0f || !this.b0)) {
            float f17 = f5 * f2;
            imageReceiver.g0(f5, f5, f8 - f17, measuredHeight - f17);
            float alpha2 = imageReceiver.getAlpha();
            imageReceiver.setAlpha(alpha2 * f3);
            if (this.R) {
                int i3 = imageReceiver.X0[i];
                if (z) {
                    imageReceiver.o0(i);
                }
                imageReceiver.g(canvas);
                if (z) {
                    imageReceiver.o0(i3);
                }
            }
            imageReceiver.setAlpha(alpha2);
        }
        if (this.W > f && this.b0 && f3 > f) {
            ImageReceiver imageReceiver3 = this.V;
            if (imageReceiver3.s() != null) {
                float f18 = f5 * f2;
                imageReceiver3.g0(f5, f5, f8 - f18, measuredHeight - f18);
                imageReceiver3.setAlpha(this.W * f3);
                imageReceiver3.g(canvas);
            } else {
                RectF rectF2 = this.P;
                float f19 = f;
                rectF2.set(f19, f19, f8, measuredHeight);
                int i4 = (int) (this.W * f3 * 255.0f);
                Paint paint = this.Q;
                paint.setAlpha(i4);
                float f20 = imageReceiver3.X0[0];
                canvas.drawRoundRect(rectF2, f20, f20, paint);
            }
        }
        if (z) {
            float f21 = measuredHeight;
            canvas.translate(f5, f5 + f21);
            float f22 = f5 * f2;
            p39Var.d(canvas, this, f8 - f22, f21 - f22, true, (this.H || p39Var.a || this.d0.getRealPosition() == 0) ? 1.0f - this.I : 1.0f, f3);
        }
        canvas.restore();
    }

    public void setAnimateFromImageReceiver(ImageReceiver imageReceiver) {
        this.U = imageReceiver;
    }

    public void setAvatarsViewPager(y39 y39Var) {
        this.d0 = y39Var;
    }

    public void setCrossfadeProgress(float f) {
        this.T = f;
        invalidate();
    }

    public void setForegroundAlpha(float f) {
        this.W = f;
        invalidate();
    }

    public void setForegroundImageDrawable(iu5 iu5Var) {
        if (iu5Var != null) {
            this.V.e0(iu5Var.d);
        }
        iu5 iu5Var2 = this.a0;
        if (iu5Var2 != null) {
            iu5Var2.a();
            this.a0 = null;
        }
        this.a0 = iu5Var;
    }

    public void setHasStories(boolean z) {
        if (this.e0 == z) {
            return;
        }
        this.e0 = z;
        invalidate();
    }

    public void setProgressToExpand(float f) {
        if (this.c0 == f) {
            return;
        }
        this.c0 = f;
        invalidate();
    }

    public void setProgressToStoriesInsets(float f) {
        if (f == this.f0) {
            return;
        }
        this.f0 = f;
        invalidate();
    }

    @Override // mf0
    public void setRoundRadius(int i) {
        super.setRoundRadius(i);
        this.V.o0(i);
    }

    public void setRoundRadiusCollapse(int i) {
        int i2 = this.K;
        this.K = i;
        if (i2 != i) {
            super.invalidate();
        }
    }

    public void setRoundRadiusForExpand(int i) {
        if (!this.N) {
            setRoundRadius(i);
        } else {
            this.L = i;
            setRoundRadius(i);
        }
    }

    public final void v(int i) {
        this.M = i;
        this.N = true;
    }

    public final void w(gu5 gu5Var, String str, Drawable drawable) {
        this.V.a0(gu5Var, str, drawable, 0L, null, null, 0);
        iu5 iu5Var = this.a0;
        if (iu5Var != null) {
            iu5Var.a();
            this.a0 = null;
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        o39 o39Var = this.g0;
        if (o39Var != null) {
            o39Var.run();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        o39 o39Var = this.g0;
        if (o39Var != null) {
            o39Var.run();
        }
    }
}
