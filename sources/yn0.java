// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class yn0 extends woc {
    private final Path W;
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public final boolean d0;
    public final /* synthetic */ e8a e0;
    public final /* synthetic */ stb f0;
    public final /* synthetic */ yo0 g0;
    public final /* synthetic */ bo0 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn0(bo0 bo0Var, Context context, e8a e8aVar, stb stbVar, yo0 yo0Var) {
        super(context, null);
        this.h0 = bo0Var;
        this.e0 = e8aVar;
        this.f0 = stbVar;
        this.g0 = yo0Var;
        this.W = new Path();
        this.a0 = new Paint(1);
        this.d0 = pl.Q1();
    }

    @Override // woc
    public final boolean c(MotionEvent motionEvent) {
        return this.h0.h1.getCurrentPosition() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        bo0 bo0Var = this.h0;
        yn0 yn0Var = bo0Var.h1;
        int v0 = wtb.v0(wtb.h5, this.f0);
        Paint paint = this.a0;
        paint.setColor(v0);
        if (!this.b0) {
            if (this.d0 || bo0Var.j1) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            super.dispatchDraw(canvas);
            return;
        }
        int i = -pl.M(16.0f);
        yo0 yo0Var = this.g0;
        int M = pl.M(10.0f) + Math.max(i, yo0Var.j2 - (yo0Var.k1.getVisibility() == 0 ? pl.M(16.0f) + pl.m : 0));
        e8a e8aVar = this.e0;
        int max = Math.max(0, e8aVar.k2 - (e8aVar.d2.c == 1.0f ? pl.m : 0));
        float abs = Math.abs(M - max);
        if (yn0Var.getCurrentPosition() == 0) {
            float positionAnimated = yn0Var.getPositionAnimated() * abs;
            f = M < max ? M + positionAnimated : M - positionAnimated;
        } else {
            float positionAnimated2 = (1.0f - yn0Var.getPositionAnimated()) * abs;
            f = max < M ? max + positionAnimated2 : max - positionAnimated2;
        }
        int i2 = (int) f;
        float M2 = pl.M(14.0f);
        RectF rectF = pl.P;
        rectF.set(0.0f, i2, getWidth(), pl.M(8.0f) + getHeight());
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
        bo0 bo0Var = this.h0;
        yn0 yn0Var = bo0Var.h1;
        float positionAnimated = yn0Var.getPositionAnimated();
        if (positionAnimated <= 0.0f || positionAnimated >= 1.0f) {
            this.b0 = false;
        } else if (!this.b0) {
            this.b0 = true;
            if (bo0Var.d) {
                pl.v1(bo0Var.i1.b);
            }
        }
        yn0Var.invalidate();
    }
}
