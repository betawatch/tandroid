// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class vn4 extends ViewGroup {
    public final /* synthetic */ wn4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vn4(wn4 wn4Var, Activity activity) {
        super(activity);
        this.a = wn4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wn4 wn4Var = this.a;
        boolean z = wn4Var.d;
        if (z && etb.k3 != null) {
            int M = z ? gl.M(3.0f) : 0;
            etb.k3.setAlpha(or7.d4);
            etb.k3.setBounds(M - gl.M(2.0f), M - gl.M(1.0f), gl.M(2.0f) + (wn4Var.A - M), gl.M(2.0f) + (wn4Var.B - M));
            etb.k3.draw(canvas);
            Paint paint = etb.S1;
            if (paint != null) {
                paint.setColor(etb.w0(null, etb.ra, false));
                canvas.drawCircle(wn4Var.A / 2.0f, wn4Var.B / 2.0f, ((r2 - (M << 1)) / 2.0f) - gl.M(0.5f), etb.S1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.a.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(r0.A / r0.k.getWidth(), r0.B / r0.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wn4 wn4Var = this.a;
        int M = wn4Var.d ? gl.M(3.0f) : 0;
        wn4Var.k.layout(M, M, wn4Var.A - M, wn4Var.B - M);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        wn4 wn4Var = this.a;
        int M = (wn4Var.d ? gl.M(3.0f) : 0) << 1;
        wn4Var.k.measure(View.MeasureSpec.makeMeasureSpec(wn4Var.A - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(wn4Var.B - M, TLObject.FLAG_30));
    }
}
