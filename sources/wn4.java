// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wn4 extends ViewGroup {
    public final /* synthetic */ xn4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn4(xn4 xn4Var, Activity activity) {
        super(activity);
        this.a = xn4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xn4 xn4Var = this.a;
        boolean z = xn4Var.d;
        if (z && ctb.k3 != null) {
            int M = z ? gl.M(3.0f) : 0;
            ctb.k3.setAlpha(nr7.d4);
            ctb.k3.setBounds(M - gl.M(2.0f), M - gl.M(1.0f), gl.M(2.0f) + (xn4Var.A - M), gl.M(2.0f) + (xn4Var.B - M));
            ctb.k3.draw(canvas);
            Paint paint = ctb.S1;
            if (paint != null) {
                paint.setColor(ctb.w0(null, ctb.ra, false));
                canvas.drawCircle(xn4Var.A / 2.0f, xn4Var.B / 2.0f, ((r2 - (M << 1)) / 2.0f) - gl.M(0.5f), ctb.S1);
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
        xn4 xn4Var = this.a;
        int M = xn4Var.d ? gl.M(3.0f) : 0;
        xn4Var.k.layout(M, M, xn4Var.A - M, xn4Var.B - M);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        xn4 xn4Var = this.a;
        int M = (xn4Var.d ? gl.M(3.0f) : 0) << 1;
        xn4Var.k.measure(View.MeasureSpec.makeMeasureSpec(xn4Var.A - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(xn4Var.B - M, TLObject.FLAG_30));
    }
}
