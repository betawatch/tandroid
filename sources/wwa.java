// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wwa extends FrameLayout {
    public final int[] a;
    public final /* synthetic */ xwa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wwa(xwa xwaVar, Context context) {
        super(context);
        this.b = xwaVar;
        this.a = new int[2];
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        xwa xwaVar = this.b;
        tj5 tj5Var = xwaVar.i;
        if (tj5Var == null || tj5Var.d.getChildCount() < 2 || xwaVar.u == null || (frameLayout = xwaVar.n) == null) {
            return;
        }
        int[] iArr = this.a;
        frameLayout.getLocationInWindow(iArr);
        float translationX = iArr[0] - xwaVar.n.getTranslationX();
        float translationY = iArr[1] - xwaVar.n.getTranslationY();
        View childAt = tj5Var.d.getChildAt(1);
        childAt.getLocationInWindow(iArr);
        float translationX2 = iArr[0] - childAt.getTranslationX();
        float translationY2 = iArr[1] - childAt.getTranslationY();
        xwaVar.u.setTranslationY(((translationY2 - translationY) - r8.getMeasuredHeight()) - tj5Var.getMeasuredHeight());
        xwaVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + (translationX2 - translationX)) - hm.L(12.0f));
    }
}
