// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class z3b extends FrameLayout {
    public final /* synthetic */ a4b a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3b(a4b a4bVar, Context context) {
        super(context);
        this.a = a4bVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a4b a4bVar = this.a;
        oo5 oo5Var = a4bVar.i;
        if (oo5Var == null || oo5Var.d.getChildCount() < 2 || a4bVar.u == null || a4bVar.n == null) {
            return;
        }
        View childAt = oo5Var.d.getChildAt(1);
        float f = 0.0f;
        float f2 = 0.0f;
        while (childAt != null) {
            if (childAt == a4bVar.n) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) a4bVar.u.getLayoutParams();
                a4bVar.u.setTranslationY(((f2 - a4bVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - a4bVar.u.getMeasuredHeight());
                a4bVar.u.q(0.0f, ((r3.getMeasuredWidth() / 2.0f) + ((f - a4bVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - nm.M(12.0f));
                return;
            } else {
                f += childAt.getLeft() - childAt.getScrollX();
                f2 += childAt.getTop() - childAt.getScrollY();
                childAt = childAt.getParent() instanceof View ? (View) childAt.getParent() : null;
            }
        }
    }
}
