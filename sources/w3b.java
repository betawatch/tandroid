// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class w3b extends FrameLayout {
    public final /* synthetic */ x3b a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3b(x3b x3bVar, Context context) {
        super(context);
        this.a = x3bVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        x3b x3bVar = this.a;
        jo5 jo5Var = x3bVar.i;
        if (jo5Var == null || jo5Var.d.getChildCount() < 2 || x3bVar.u == null || x3bVar.n == null) {
            return;
        }
        View childAt = jo5Var.d.getChildAt(1);
        float f = 0.0f;
        float f2 = 0.0f;
        while (childAt != null) {
            if (childAt == x3bVar.n) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) x3bVar.u.getLayoutParams();
                x3bVar.u.setTranslationY(((f2 - x3bVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - x3bVar.u.getMeasuredHeight());
                x3bVar.u.p(0.0f, ((r3.getMeasuredWidth() / 2.0f) + ((f - x3bVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - bm.M(12.0f));
                return;
            } else {
                f += childAt.getLeft() - childAt.getScrollX();
                f2 += childAt.getTop() - childAt.getScrollY();
                childAt = childAt.getParent() instanceof View ? (View) childAt.getParent() : null;
            }
        }
    }
}
