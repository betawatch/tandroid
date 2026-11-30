// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wxa extends FrameLayout {
    public final int[] a;
    public final /* synthetic */ xxa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wxa(xxa xxaVar, Context context) {
        super(context);
        this.b = xxaVar;
        this.a = new int[2];
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        xxa xxaVar = this.b;
        ck5 ck5Var = xxaVar.i;
        if (ck5Var == null || ck5Var.d.getChildCount() < 2 || xxaVar.u == null || (frameLayout = xxaVar.n) == null) {
            return;
        }
        int[] iArr = this.a;
        frameLayout.getLocationInWindow(iArr);
        float translationX = iArr[0] - xxaVar.n.getTranslationX();
        float translationY = iArr[1] - xxaVar.n.getTranslationY();
        View childAt = ck5Var.d.getChildAt(1);
        childAt.getLocationInWindow(iArr);
        float translationX2 = iArr[0] - childAt.getTranslationX();
        float translationY2 = iArr[1] - childAt.getTranslationY();
        xxaVar.u.setTranslationY(((translationY2 - translationY) - r8.getMeasuredHeight()) - ck5Var.getMeasuredHeight());
        xxaVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + (translationX2 - translationX)) - hl.M(12.0f));
    }
}
