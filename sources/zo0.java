// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zo0 extends tff {
    private final Path c0;
    public final Paint d0;
    public boolean e0;
    public boolean f0;
    public final boolean g0;
    public final /* synthetic */ waa h0;
    public final /* synthetic */ wie i0;
    public final /* synthetic */ yp0 j0;
    public final /* synthetic */ bp0 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo0(bp0 bp0Var, Context context, waa waaVar, wie wieVar, yp0 yp0Var) {
        super(context, null);
        this.k0 = bp0Var;
        this.h0 = waaVar;
        this.i0 = wieVar;
        this.j0 = yp0Var;
        this.c0 = new Path();
        this.d0 = new Paint(1);
        this.g0 = nm.S1();
    }

    @Override // tff
    public final boolean d(MotionEvent motionEvent) {
        return this.k0.k1.getCurrentPosition() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        bp0 bp0Var = this.k0;
        zo0 zo0Var = bp0Var.k1;
        int u0 = aje.u0(aje.b5, this.i0);
        Paint paint = this.d0;
        paint.setColor(u0);
        if (!this.e0) {
            if (this.g0 || bp0Var.m1) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            super.dispatchDraw(canvas);
            return;
        }
        int i = -nm.M(16.0f);
        yp0 yp0Var = this.j0;
        int M = nm.M(10.0f) + Math.max(i, yp0Var.m2 - (yp0Var.n1.getVisibility() == 0 ? nm.M(16.0f) + nm.m : 0));
        waa waaVar = this.h0;
        int max = Math.max(0, waaVar.n2 - (waaVar.g2.c == 1.0f ? nm.m : 0));
        float abs = Math.abs(M - max);
        if (zo0Var.getCurrentPosition() == 0) {
            float positionAnimated = zo0Var.getPositionAnimated() * abs;
            f = M < max ? M + positionAnimated : M - positionAnimated;
        } else {
            float positionAnimated2 = (1.0f - zo0Var.getPositionAnimated()) * abs;
            f = max < M ? max + positionAnimated2 : max - positionAnimated2;
        }
        int i2 = (int) f;
        float M2 = nm.M(14.0f);
        RectF rectF = nm.P;
        rectF.set(0.0f, i2, getWidth(), nm.M(8.0f) + getHeight());
        canvas.drawRoundRect(rectF, M2, M2, paint);
        canvas.save();
        this.c0.rewind();
        this.c0.addRoundRect(rectF, M2, M2, Path.Direction.CW);
        canvas.clipPath(this.c0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // tff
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

    @Override // tff
    public final void u() {
        this.e0 = false;
        this.k0.k1.invalidate();
    }

    @Override // tff
    public final void w(boolean z) {
        bp0 bp0Var = this.k0;
        zo0 zo0Var = bp0Var.k1;
        float positionAnimated = zo0Var.getPositionAnimated();
        if (positionAnimated <= 0.0f || positionAnimated >= 1.0f) {
            this.e0 = false;
        } else if (!this.e0) {
            this.e0 = true;
            if (bp0Var.d) {
                nm.x1(bp0Var.l1.b);
            }
        }
        zo0Var.invalidate();
    }
}
