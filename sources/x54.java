// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x54 extends FrameLayout {
    public final Paint a;
    public final /* synthetic */ i84 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x54(i84 i84Var, Context context) {
        super(context);
        this.b = i84Var;
        this.a = new Paint();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        i84 i84Var = this.b;
        w54 w54Var = i84Var.F0;
        float M = cm.M(50.0f) * i84Var.x1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int x = i84Var.x(j6c.tf);
        Paint paint = this.a;
        paint.setColor(x);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), w54Var.getExpandedOffset() + cm.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (w54Var.s != null) {
            canvas.save();
            float f = w54Var.g0 - w54Var.h0;
            float f2 = w54Var.w;
            if (f2 > 0.0f) {
                f = ((w54Var.s.getX() - w54Var.getScrollX()) * w54Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            w54Var.s.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b.Y();
    }
}
