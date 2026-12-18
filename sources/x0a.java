// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x0a extends yz9 implements Drawable.Callback {
    public final htc c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public e4g h0;
    public Bitmap i0;

    public x0a(d1a d1aVar, Rect rect, int i, int i2, int i3) {
        super(d1aVar, rect, i);
        this.f0 = i2;
        this.g0 = i3;
        htc htcVar = new htc();
        this.c0 = htcVar;
        htcVar.setCallback(this);
        htcVar.n = on6.M0(2131743353, null);
        htcVar.o = on6.M0(2131743354, null);
        htcVar.p = on6.M0(2131743348, null);
        htcVar.j = new w0a(d1aVar, (byte) 0);
        int i4 = this.c;
        this.d0 = i4;
        this.e0 = htcVar.a(i4);
    }

    @Override // yz9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.e0 + rect.bottom;
    }

    @Override // yz9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.b0;
        if (view != null) {
            return this.c0.i.a(view, motionEvent);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    public final float j0(if2 if2Var) {
        int i;
        if (if2Var != null) {
            d1a d1aVar = this.a;
            if (d1aVar.s || d1aVar.u) {
                i = cm.X1(Math.max(0.0f, Math.min(1.0f, if2Var.L1)), this.V, this.T);
                return i;
            }
        }
        i = this.T;
        return i;
    }

    public final float k0(if2 if2Var) {
        if (if2Var != null) {
            d1a d1aVar = this.a;
            if (d1aVar.s || d1aVar.u) {
                return cm.U1(this.U, this.S, Math.max(0.0f, Math.min(1.0f, if2Var.L1)));
            }
        }
        return this.S;
    }

    @Override // yz9
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        int i3 = this.d0 + i;
        int i4 = this.e0 + i2;
        htc htcVar = this.c0;
        htcVar.setBounds(i, i2, i3, i4);
        htcVar.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
