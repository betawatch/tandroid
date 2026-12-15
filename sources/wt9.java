// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wt9 extends ys9 implements Drawable.Callback {
    public final lkc Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public suf e0;
    public Bitmap f0;

    public wt9(cu9 cu9Var, Rect rect, int i, int i2, int i3) {
        super(cu9Var, rect, i);
        this.c0 = i2;
        this.d0 = i3;
        lkc lkcVar = new lkc();
        this.Z = lkcVar;
        lkcVar.setCallback(this);
        lkcVar.n = hi6.M0(2131743389, null);
        lkcVar.o = hi6.M0(2131743390, null);
        lkcVar.p = hi6.M0(2131743384, null);
        lkcVar.j = new i49(cu9Var, (byte) 28);
        int i4 = this.c;
        this.a0 = i4;
        this.b0 = lkcVar.a(i4);
    }

    @Override // ys9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.b0 + rect.bottom;
    }

    @Override // ys9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view != null) {
            return this.Z.i.a(view, motionEvent);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    public final float j0(fe2 fe2Var) {
        int i;
        if (fe2Var != null) {
            cu9 cu9Var = this.a;
            if (cu9Var.s || cu9Var.u) {
                i = bm.X1(Math.max(0.0f, Math.min(1.0f, fe2Var.L1)), this.S, this.Q);
                return i;
            }
        }
        i = this.Q;
        return i;
    }

    public final float k0(fe2 fe2Var) {
        if (fe2Var != null) {
            cu9 cu9Var = this.a;
            if (cu9Var.s || cu9Var.u) {
                return bm.U1(this.R, this.P, Math.max(0.0f, Math.min(1.0f, fe2Var.L1)));
            }
        }
        return this.P;
    }

    @Override // ys9
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        int i3 = this.a0 + i;
        int i4 = this.b0 + i2;
        lkc lkcVar = this.Z;
        lkcVar.setBounds(i, i2, i3, i4);
        lkcVar.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
