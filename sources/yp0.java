// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yp0 extends o4d {
    private final Path c0;
    public final Paint d0;
    public boolean e0;
    public boolean f0;
    public final boolean g0;
    public final /* synthetic */ fka h0;
    public final /* synthetic */ z6c i0;
    public final /* synthetic */ yq0 j0;
    public final /* synthetic */ bq0 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp0(bq0 bq0Var, Context context, fka fkaVar, z6c z6cVar, yq0 yq0Var) {
        super(context, null);
        this.k0 = bq0Var;
        this.h0 = fkaVar;
        this.i0 = z6cVar;
        this.j0 = yq0Var;
        this.c0 = new Path();
        this.d0 = new Paint(1);
        this.g0 = cn.S1();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        bq0 bq0Var = this.k0;
        yp0 yp0Var = bq0Var.k1;
        int u0 = d7c.u0(d7c.b5, this.i0);
        Paint paint = this.d0;
        paint.setColor(u0);
        if (!this.e0) {
            if (this.g0 || bq0Var.m1) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            super.dispatchDraw(canvas);
            return;
        }
        int i = -cn.M(16.0f);
        yq0 yq0Var = this.j0;
        int M = cn.M(10.0f) + Math.max(i, yq0Var.m2 - (yq0Var.n1.getVisibility() == 0 ? cn.M(16.0f) + cn.m : 0));
        fka fkaVar = this.h0;
        int max = Math.max(0, fkaVar.n2 - (fkaVar.g2.c == 1.0f ? cn.m : 0));
        float abs = Math.abs(M - max);
        if (yp0Var.getCurrentPosition() == 0) {
            float positionAnimated = yp0Var.getPositionAnimated() * abs;
            f = M < max ? M + positionAnimated : M - positionAnimated;
        } else {
            float positionAnimated2 = (1.0f - yp0Var.getPositionAnimated()) * abs;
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

    @Override // o4d
    public final boolean f(MotionEvent motionEvent) {
        return this.k0.k1.getCurrentPosition() == 1;
    }

    @Override // o4d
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

    @Override // o4d
    public final void u() {
        this.e0 = false;
        this.k0.k1.invalidate();
    }

    @Override // o4d
    public final void w(boolean z) {
        bq0 bq0Var = this.k0;
        yp0 yp0Var = bq0Var.k1;
        float positionAnimated = yp0Var.getPositionAnimated();
        if (positionAnimated <= 0.0f || positionAnimated >= 1.0f) {
            this.e0 = false;
        } else if (!this.e0) {
            this.e0 = true;
            if (bq0Var.d) {
                cn.x1(bq0Var.l1.b);
            }
        }
        yp0Var.invalidate();
    }
}
