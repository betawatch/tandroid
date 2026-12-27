// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x64 extends FrameLayout {
    public final Paint a;
    public final /* synthetic */ i94 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x64(i94 i94Var, Context context) {
        super(context);
        this.b = i94Var;
        this.a = new Paint();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        i94 i94Var = this.b;
        w64 w64Var = i94Var.F0;
        float M = an.M(50.0f) * i94Var.x1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int x = i94Var.x(fqd.tf);
        Paint paint = this.a;
        paint.setColor(x);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), w64Var.getExpandedOffset() + an.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (w64Var.s != null) {
            canvas.save();
            float f = w64Var.g0 - w64Var.h0;
            float f2 = w64Var.w;
            if (f2 > 0.0f) {
                f = ((w64Var.s.getX() - w64Var.getScrollX()) * w64Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            w64Var.s.draw(canvas);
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
