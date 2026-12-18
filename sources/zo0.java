// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zo0 extends p3d {
    private final Path c0;
    public final Paint d0;
    public boolean e0;
    public boolean f0;
    public final boolean g0;
    public final /* synthetic */ nja h0;
    public final /* synthetic */ f6c i0;
    public final /* synthetic */ zp0 j0;
    public final /* synthetic */ cp0 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo0(cp0 cp0Var, Context context, nja njaVar, f6c f6cVar, zp0 zp0Var) {
        super(context, null);
        this.k0 = cp0Var;
        this.h0 = njaVar;
        this.i0 = f6cVar;
        this.j0 = zp0Var;
        this.c0 = new Path();
        this.d0 = new Paint(1);
        this.g0 = cm.R1();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        cp0 cp0Var = this.k0;
        zo0 zo0Var = cp0Var.k1;
        int u0 = j6c.u0(j6c.b5, this.i0);
        Paint paint = this.d0;
        paint.setColor(u0);
        if (!this.e0) {
            if (this.g0 || cp0Var.m1) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            super.dispatchDraw(canvas);
            return;
        }
        int i = -cm.M(16.0f);
        zp0 zp0Var = this.j0;
        int M = cm.M(10.0f) + Math.max(i, zp0Var.m2 - (zp0Var.n1.getVisibility() == 0 ? cm.M(16.0f) + cm.m : 0));
        nja njaVar = this.h0;
        int max = Math.max(0, njaVar.n2 - (njaVar.g2.c == 1.0f ? cm.m : 0));
        float abs = Math.abs(M - max);
        if (zo0Var.getCurrentPosition() == 0) {
            float positionAnimated = zo0Var.getPositionAnimated() * abs;
            f = M < max ? M + positionAnimated : M - positionAnimated;
        } else {
            float positionAnimated2 = (1.0f - zo0Var.getPositionAnimated()) * abs;
            f = max < M ? max + positionAnimated2 : max - positionAnimated2;
        }
        int i2 = (int) f;
        float M2 = cm.M(14.0f);
        RectF rectF = cm.P;
        rectF.set(0.0f, i2, getWidth(), cm.M(8.0f) + getHeight());
        canvas.drawRoundRect(rectF, M2, M2, paint);
        canvas.save();
        this.c0.rewind();
        this.c0.addRoundRect(rectF, M2, M2, Path.Direction.CW);
        canvas.clipPath(this.c0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // p3d
    public final boolean f(MotionEvent motionEvent) {
        return this.k0.k1.getCurrentPosition() == 1;
    }

    @Override // p3d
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
                this.h0.Z0(true);
            }
        }
    }

    @Override // p3d
    public final void u() {
        this.e0 = false;
        this.k0.k1.invalidate();
    }

    @Override // p3d
    public final void w(boolean z) {
        cp0 cp0Var = this.k0;
        zo0 zo0Var = cp0Var.k1;
        float positionAnimated = zo0Var.getPositionAnimated();
        if (positionAnimated <= 0.0f || positionAnimated >= 1.0f) {
            this.e0 = false;
        } else if (!this.e0) {
            this.e0 = true;
            if (cp0Var.d) {
                cm.w1(cp0Var.l1.b);
            }
        }
        zo0Var.invalidate();
    }
}
