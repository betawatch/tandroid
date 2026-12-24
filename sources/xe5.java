// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xe5 extends qo8 {
    public final /* synthetic */ jg5 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe5(jg5 jg5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = jg5Var;
    }

    @Override // qo8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        jg5 jg5Var = this.T;
        fe5 fe5Var = jg5Var.h1;
        he5 he5Var = jg5Var.o4;
        if (f > 0.0f) {
            float x = jg5Var.b.getX() + he5Var.getX();
            float y = jg5Var.b.getY() + he5Var.getY();
            RectF rectF = bm.P;
            rectF.set(x, y, fe5Var.getMeasuredWidth() + x, fe5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            he5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // qo8
    public final void f() {
        fe5 fe5Var = this.T.h1;
        super.f();
        for (int i = 0; i < fe5Var.getChildCount(); i++) {
            fe5Var.getChildAt(i).invalidate();
        }
    }
}
