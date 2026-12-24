// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xt0 extends q1b {
    public final /* synthetic */ du0 u3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt0(du0 du0Var, Context context) {
        super(context, null);
        this.u3 = du0Var;
    }

    @Override // q1b, uo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        super.dispatchDraw(canvas);
        du0 du0Var = this.u3;
        gi5 gi5Var = du0Var.h;
        au0 au0Var = du0Var.I;
        int i2 = 0;
        au0Var.setVisibility(du0Var.n.b() > 0 ? 0 : 8);
        if (gi5Var == null || !gi5Var.g()) {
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
            ii5 ii5Var = gi5Var.c;
            int c = ii5Var.c(0);
            if (c < 1) {
                i = 0;
            } else {
                i = ((((ii5Var.q(c) ? 1 : 0) + (((ii5Var.k ? 1 : 0) + ii5Var.l) + (ii5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = ((i * ii5Var.F) + ii5Var.a(0)) - (i > 0 ? ii5Var.D : 0.0f);
            int c2 = ii5Var.c(1);
            if (c2 >= 1) {
                i2 = ((((ii5Var.q(c2) ? 1 : 0) + (((ii5Var.k ? 1 : 0) + ii5Var.l) + (ii5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            f = ((((((i2 * ii5Var.F) + ii5Var.a(1)) - (i2 > 0 ? ii5Var.D : 0.0f)) - a) * ii5Var.G) + a) - getPaddingTop();
        }
        au0Var.setTranslationY(f);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        du0 du0Var = this.u3;
        gi5 gi5Var = du0Var.h;
        if (gi5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            gi5Var.c();
        }
        du0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
