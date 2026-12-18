// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xs0 extends c0b {
    public final /* synthetic */ dt0 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs0(dt0 dt0Var, Context context) {
        super(context, null);
        this.v3 = dt0Var;
    }

    @Override // c0b, bn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        super.dispatchDraw(canvas);
        dt0 dt0Var = this.v3;
        zg5 zg5Var = dt0Var.h;
        at0 at0Var = dt0Var.I;
        int i2 = 0;
        at0Var.setVisibility(dt0Var.n.b() > 0 ? 0 : 8);
        if (zg5Var == null || !zg5Var.g()) {
            int i3 = 0;
            while (i2 < getChildCount()) {
                int bottom = getChildAt(i2).getBottom() - getPaddingTop();
                if (bottom > i3) {
                    i3 = bottom;
                }
                i2++;
            }
            f = i3;
        } else {
            bh5 bh5Var = zg5Var.c;
            int c = bh5Var.c(0);
            if (c < 1) {
                i = 0;
            } else {
                i = ((((bh5Var.q(c) ? 1 : 0) + (((bh5Var.k ? 1 : 0) + bh5Var.l) + (bh5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = ((i * bh5Var.F) + bh5Var.a(0)) - (i > 0 ? bh5Var.D : 0.0f);
            int c2 = bh5Var.c(1);
            if (c2 >= 1) {
                i2 = ((((bh5Var.q(c2) ? 1 : 0) + (((bh5Var.k ? 1 : 0) + bh5Var.l) + (bh5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            f = ((((((i2 * bh5Var.F) + bh5Var.a(1)) - (i2 > 0 ? bh5Var.D : 0.0f)) - a) * bh5Var.G) + a) - getPaddingTop();
        }
        at0Var.setTranslationY(f);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        dt0 dt0Var = this.v3;
        zg5 zg5Var = dt0Var.h;
        if (zg5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            zg5Var.c();
        }
        dt0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
