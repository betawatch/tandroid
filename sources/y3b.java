// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class y3b extends FrameLayout {
    public final /* synthetic */ z3b a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3b(z3b z3bVar, Context context) {
        super(context);
        this.a = z3bVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        z3b z3bVar = this.a;
        lo5 lo5Var = z3bVar.i;
        if (lo5Var == null || lo5Var.d.getChildCount() < 2 || z3bVar.u == null || z3bVar.n == null) {
            return;
        }
        View childAt = lo5Var.d.getChildAt(1);
        float f = 0.0f;
        float f2 = 0.0f;
        while (childAt != null) {
            if (childAt == z3bVar.n) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) z3bVar.u.getLayoutParams();
                z3bVar.u.setTranslationY(((f2 - z3bVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - z3bVar.u.getMeasuredHeight());
                z3bVar.u.p(0.0f, ((r3.getMeasuredWidth() / 2.0f) + ((f - z3bVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - bm.M(12.0f));
                return;
            } else {
                f += childAt.getLeft() - childAt.getScrollX();
                f2 += childAt.getTop() - childAt.getScrollY();
                childAt = childAt.getParent() instanceof View ? (View) childAt.getParent() : null;
            }
        }
    }
}
