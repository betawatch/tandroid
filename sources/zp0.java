// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zp0 extends z5d {
    private final Path c0;
    public final Paint d0;
    public boolean e0;
    public boolean f0;
    public final boolean g0;
    public final /* synthetic */ gla h0;
    public final /* synthetic */ h8c i0;
    public final /* synthetic */ zq0 j0;
    public final /* synthetic */ cq0 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp0(cq0 cq0Var, Context context, gla glaVar, h8c h8cVar, zq0 zq0Var) {
        super(context, null);
        this.k0 = cq0Var;
        this.h0 = glaVar;
        this.i0 = h8cVar;
        this.j0 = zq0Var;
        this.c0 = new Path();
        this.d0 = new Paint(1);
        this.g0 = cn.S1();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        cq0 cq0Var = this.k0;
        zp0 zp0Var = cq0Var.k1;
        int u0 = l8c.u0(l8c.b5, this.i0);
        Paint paint = this.d0;
        paint.setColor(u0);
        if (!this.e0) {
            if (this.g0 || cq0Var.m1) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            super.dispatchDraw(canvas);
            return;
        }
        int i = -cn.M(16.0f);
        zq0 zq0Var = this.j0;
        int M = cn.M(10.0f) + Math.max(i, zq0Var.m2 - (zq0Var.n1.getVisibility() == 0 ? cn.M(16.0f) + cn.m : 0));
        gla glaVar = this.h0;
        int max = Math.max(0, glaVar.n2 - (glaVar.g2.c == 1.0f ? cn.m : 0));
        float abs = Math.abs(M - max);
        if (zp0Var.getCurrentPosition() == 0) {
            float positionAnimated = zp0Var.getPositionAnimated() * abs;
            f = M < max ? M + positionAnimated : M - positionAnimated;
        } else {
            float positionAnimated2 = (1.0f - zp0Var.getPositionAnimated()) * abs;
            f = max < M ? max + positionAnimated2 : max - positionAnimated2;
        }
        int i2 = (int) f;
        float M2 = cn.M(14.0f);
        RectF rectF = cn.P;
        rectF.set(0.0f, i2, getWidth(), cn.M(8.0f) + getHeight());
        canvas.drawRoundRect(rectF, M2, M2, paint);
        canvas.save();
        this.c0.rewind();
        this.c0.addRoundRect(rectF, M2, M2, Path.Direction.CW);
        canvas.clipPath(this.c0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // z5d
    public final boolean f(MotionEvent motionEvent) {
        return this.k0.k1.getCurrentPosition() == 1;
    }

    @Override // z5d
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

    @Override // z5d
    public final void u() {
        this.e0 = false;
        this.k0.k1.invalidate();
    }

    @Override // z5d
    public final void w(boolean z) {
        cq0 cq0Var = this.k0;
        zp0 zp0Var = cq0Var.k1;
        float positionAnimated = zp0Var.getPositionAnimated();
        if (positionAnimated <= 0.0f || positionAnimated >= 1.0f) {
            this.e0 = false;
        } else if (!this.e0) {
            this.e0 = true;
            if (cq0Var.d) {
                cn.x1(cq0Var.l1.b);
            }
        }
        zp0Var.invalidate();
    }
}
