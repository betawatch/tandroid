// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wt0 extends q0b {
    public final /* synthetic */ cu0 u3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt0(cu0 cu0Var, Context context) {
        super(context, null);
        this.u3 = cu0Var;
    }

    @Override // q0b, un9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        super.dispatchDraw(canvas);
        cu0 cu0Var = this.u3;
        ci5 ci5Var = cu0Var.h;
        zt0 zt0Var = cu0Var.I;
        int i2 = 0;
        zt0Var.setVisibility(cu0Var.n.b() > 0 ? 0 : 8);
        if (ci5Var == null || !ci5Var.g()) {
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
            ei5 ei5Var = ci5Var.c;
            int c = ei5Var.c(0);
            if (c < 1) {
                i = 0;
            } else {
                i = ((((ei5Var.q(c) ? 1 : 0) + (((ei5Var.k ? 1 : 0) + ei5Var.l) + (ei5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = ((i * ei5Var.F) + ei5Var.a(0)) - (i > 0 ? ei5Var.D : 0.0f);
            int c2 = ei5Var.c(1);
            if (c2 >= 1) {
                i2 = ((((ei5Var.q(c2) ? 1 : 0) + (((ei5Var.k ? 1 : 0) + ei5Var.l) + (ei5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            f = ((((((i2 * ei5Var.F) + ei5Var.a(1)) - (i2 > 0 ? ei5Var.D : 0.0f)) - a) * ei5Var.G) + a) - getPaddingTop();
        }
        zt0Var.setTranslationY(f);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        cu0 cu0Var = this.u3;
        ci5 ci5Var = cu0Var.h;
        if (ci5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            ci5Var.c();
        }
        cu0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
