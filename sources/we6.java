// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class we6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ xe6 a;

    public we6(xe6 xe6Var) {
        this.a = xe6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        xe6 xe6Var = this.a;
        ve6 ve6Var = xe6Var.H;
        nq nqVar = xe6Var.P;
        if (i != 1 || nqVar.getInputMethodMode() == 2 || nqVar.getContentView() == null) {
            return;
        }
        xe6Var.L.removeCallbacks(ve6Var);
        ve6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
