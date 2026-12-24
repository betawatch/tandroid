// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class z10 extends w85 {
    public final RectF B0;
    public final RectF C0;
    Path D0;
    public final /* synthetic */ c20 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z10(c20 c20Var, Context context, int i, h8c h8cVar) {
        super(i, h8cVar, context);
        this.E0 = c20Var;
        this.B0 = new RectF();
        this.C0 = new RectF();
        this.D0 = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        c20 c20Var = this.E0;
        x10 x10Var = c20Var.U1;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout) {
            FrameLayout frameLayout2 = x10Var.b;
            w10 w10Var = c20Var.S1;
            RectF rectF = this.B0;
            if (!c6d.c(frameLayout2, w10Var, rectF)) {
                return true;
            }
            RectF rectF2 = this.C0;
            if (!c6d.c(frameLayout, this, rectF2)) {
                return true;
            }
            float centerX = rectF2.centerX() - cn.M(40.0f);
            float centerY = rectF2.centerY() - cn.M(40.0f);
            if (!rectF.isEmpty()) {
                canvas.save();
                canvas.clipPath(this.D0);
                canvas.scale(0.6f, 0.6f, rectF2.centerX(), rectF2.centerY());
                dg9.n(x10Var.getHeight(), 2.0f, rectF2.centerY(), rectF2.centerX() - (x10Var.getWidth() / 2.0f), canvas);
                x10Var.b(x10Var.getWidth() / 2.0f, cn.M(104.0f), x10Var.getWidth(), x10Var.getHeight(), canvas);
                x10Var.c(x10Var.getWidth() / 2.0f, cn.M(104.0f), x10Var.getWidth(), x10Var.getHeight(), canvas);
                canvas.restore();
                canvas.save();
                canvas.translate(centerX, centerY);
                canvas.scale(cn.M(80.0f) / rectF.width(), cn.M(80.0f) / rectF.height());
                x10Var.b.draw(canvas);
                canvas.restore();
            }
        }
        return drawChild;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.D0.rewind();
        RectF rectF = this.B0;
        rectF.set(0.0f, 0.0f, i, i2);
        rectF.inset(cn.M(3.33f), cn.M(4.0f));
        this.D0.addRoundRect(rectF, cn.M(11.0f), cn.M(11.0f), Path.Direction.CW);
    }
}
