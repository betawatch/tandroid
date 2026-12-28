// default package

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wf8 extends NestedScrollView {
    public View c0;
    public final /* synthetic */ zf8 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf8(zf8 zf8Var, Activity activity) {
        super(activity);
        this.d0 = zf8Var;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final int c(Rect rect) {
        if (this.c0 == null || this.d0.m1.getTop() != getPaddingTop()) {
            return 0;
        }
        int c = super.c(rect);
        int currentActionBarHeight = a.getCurrentActionBarHeight() - (((this.c0.getTop() - getScrollY()) + rect.top) + c);
        return currentActionBarHeight > 0 ? vs8.C(10.0f, currentActionBarHeight, c) : c;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        this.c0 = view2;
        super.requestChildFocus(view, view2);
    }
}
