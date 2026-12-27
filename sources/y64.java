// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y64 extends FrameLayout {
    public final Paint a;
    public final /* synthetic */ j94 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y64(j94 j94Var, Context context) {
        super(context);
        this.b = j94Var;
        this.a = new Paint();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        j94 j94Var = this.b;
        x64 x64Var = j94Var.F0;
        float M = an.M(50.0f) * j94Var.x1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int x = j94Var.x(ord.tf);
        Paint paint = this.a;
        paint.setColor(x);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), x64Var.getExpandedOffset() + an.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (x64Var.s != null) {
            canvas.save();
            float f = x64Var.g0 - x64Var.h0;
            float f2 = x64Var.w;
            if (f2 > 0.0f) {
                f = ((x64Var.s.getX() - x64Var.getScrollX()) * x64Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            x64Var.s.draw(canvas);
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
