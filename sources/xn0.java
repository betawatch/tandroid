// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class xn0 extends woc {
    private final Path W;
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public final boolean d0;
    public final /* synthetic */ e8a e0;
    public final /* synthetic */ stb f0;
    public final /* synthetic */ xo0 g0;
    public final /* synthetic */ ao0 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn0(ao0 ao0Var, Context context, e8a e8aVar, stb stbVar, xo0 xo0Var) {
        super(context, null);
        this.h0 = ao0Var;
        this.e0 = e8aVar;
        this.f0 = stbVar;
        this.g0 = xo0Var;
        this.W = new Path();
        this.a0 = new Paint(1);
        this.d0 = ol.P1();
    }

    @Override // woc
    public final boolean c(MotionEvent motionEvent) {
        return this.h0.h1.getCurrentPosition() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        ao0 ao0Var = this.h0;
        xn0 xn0Var = ao0Var.h1;
        int v0 = xtb.v0(xtb.h5, this.f0);
        Paint paint = this.a0;
        paint.setColor(v0);
        if (!this.b0) {
            if (this.d0 || ao0Var.j1) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            super.dispatchDraw(canvas);
            return;
        }
        int i = -ol.M(16.0f);
        xo0 xo0Var = this.g0;
        int M = ol.M(10.0f) + Math.max(i, xo0Var.j2 - (xo0Var.k1.getVisibility() == 0 ? ol.M(16.0f) + ol.m : 0));
        e8a e8aVar = this.e0;
        int max = Math.max(0, e8aVar.k2 - (e8aVar.d2.c == 1.0f ? ol.m : 0));
        float abs = Math.abs(M - max);
        if (xn0Var.getCurrentPosition() == 0) {
            float positionAnimated = xn0Var.getPositionAnimated() * abs;
            f = M < max ? M + positionAnimated : M - positionAnimated;
        } else {
            float positionAnimated2 = (1.0f - xn0Var.getPositionAnimated()) * abs;
            f = max < M ? max + positionAnimated2 : max - positionAnimated2;
        }
        int i2 = (int) f;
        float M2 = ol.M(14.0f);
        RectF rectF = ol.P;
        rectF.set(0.0f, i2, getWidth(), ol.M(8.0f) + getHeight());
        canvas.drawRoundRect(rectF, M2, M2, paint);
        canvas.save();
        this.W.rewind();
        this.W.addRoundRect(rectF, M2, M2, Path.Direction.CW);
        canvas.clipPath(this.W);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // woc
    public final float getAvailableTranslationX() {
        return (this.d0 || this.h0.j1) ? getMeasuredWidth() : super.getAvailableTranslationX();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = this.c0;
        boolean z3 = this.h0.d;
        if (z2 != z3) {
            this.c0 = z3;
            if (z3) {
                this.e0.Z0(true);
            }
        }
    }

    @Override // woc
    public final void t() {
        this.b0 = false;
        this.h0.h1.invalidate();
    }

    @Override // woc
    public final void v(boolean z) {
        ao0 ao0Var = this.h0;
        xn0 xn0Var = ao0Var.h1;
        float positionAnimated = xn0Var.getPositionAnimated();
        if (positionAnimated <= 0.0f || positionAnimated >= 1.0f) {
            this.b0 = false;
        } else if (!this.b0) {
            this.b0 = true;
            if (ao0Var.d) {
                ol.u1(ao0Var.i1.b);
            }
        }
        xn0Var.invalidate();
    }
}
