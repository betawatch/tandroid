// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vp0 extends fpe {
    private final Path c0;
    public final Paint d0;
    public boolean e0;
    public boolean f0;
    public final boolean g0;
    public final /* synthetic */ yka h0;
    public final /* synthetic */ krd i0;
    public final /* synthetic */ vq0 j0;
    public final /* synthetic */ yp0 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vp0(yp0 yp0Var, Context context, yka ykaVar, krd krdVar, vq0 vq0Var) {
        super(context, null);
        this.k0 = yp0Var;
        this.h0 = ykaVar;
        this.i0 = krdVar;
        this.j0 = vq0Var;
        this.c0 = new Path();
        this.d0 = new Paint(1);
        this.g0 = an.S1();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        yp0 yp0Var = this.k0;
        vp0 vp0Var = yp0Var.k1;
        int u0 = ord.u0(ord.b5, this.i0);
        Paint paint = this.d0;
        paint.setColor(u0);
        if (!this.e0) {
            if (this.g0 || yp0Var.m1) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            super.dispatchDraw(canvas);
            return;
        }
        int i = -an.M(16.0f);
        vq0 vq0Var = this.j0;
        int M = an.M(10.0f) + Math.max(i, vq0Var.m2 - (vq0Var.n1.getVisibility() == 0 ? an.M(16.0f) + an.m : 0));
        yka ykaVar = this.h0;
        int max = Math.max(0, ykaVar.n2 - (ykaVar.g2.c == 1.0f ? an.m : 0));
        float abs = Math.abs(M - max);
        if (vp0Var.getCurrentPosition() == 0) {
            float positionAnimated = vp0Var.getPositionAnimated() * abs;
            f = M < max ? M + positionAnimated : M - positionAnimated;
        } else {
            float positionAnimated2 = (1.0f - vp0Var.getPositionAnimated()) * abs;
            f = max < M ? max + positionAnimated2 : max - positionAnimated2;
        }
        int i2 = (int) f;
        float M2 = an.M(14.0f);
        RectF rectF = an.P;
        rectF.set(0.0f, i2, getWidth(), an.M(8.0f) + getHeight());
        canvas.drawRoundRect(rectF, M2, M2, paint);
        canvas.save();
        this.c0.rewind();
        this.c0.addRoundRect(rectF, M2, M2, Path.Direction.CW);
        canvas.clipPath(this.c0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // fpe
    public final boolean f(MotionEvent motionEvent) {
        return this.k0.k1.getCurrentPosition() == 1;
    }

    @Override // fpe
    public final float getAvailableTranslationX() {
        return (this.g0 || this.k0.m1) ? getMeasuredWidth() : super.getAvailableTranslationX();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = this.f0;
        boolean z3 = this.k0.d;
        if (z2 != z3) {
            this.f0 = z3;
            if (z3) {
                this.h0.a1(true);
            }
        }
    }

    @Override // fpe
    public final void t() {
        this.e0 = false;
        this.k0.k1.invalidate();
    }

    @Override // fpe
    public final void v(boolean z) {
        yp0 yp0Var = this.k0;
        vp0 vp0Var = yp0Var.k1;
        float positionAnimated = vp0Var.getPositionAnimated();
        if (positionAnimated <= 0.0f || positionAnimated >= 1.0f) {
            this.e0 = false;
        } else if (!this.e0) {
            this.e0 = true;
            if (yp0Var.d) {
                an.x1(yp0Var.l1.b);
            }
        }
        vp0Var.invalidate();
    }
}
