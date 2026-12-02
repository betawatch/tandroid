// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ya5 extends si8 {
    public final /* synthetic */ jc5 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya5(jc5 jc5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = jc5Var;
    }

    @Override // si8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        jc5 jc5Var = this.T;
        ga5 ga5Var = jc5Var.h1;
        ia5 ia5Var = jc5Var.o4;
        if (f > 0.0f) {
            float x = jc5Var.b.getX() + ia5Var.getX();
            float y = jc5Var.b.getY() + ia5Var.getY();
            RectF rectF = gl.P;
            rectF.set(x, y, ga5Var.getMeasuredWidth() + x, ga5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            ia5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // si8
    public final void f() {
        ga5 ga5Var = this.T.h1;
        super.f();
        for (int i = 0; i < ga5Var.getChildCount(); i++) {
            ga5Var.getChildAt(i).invalidate();
        }
    }
}
