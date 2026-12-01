// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class va6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ wa6 a;

    public va6(wa6 wa6Var) {
        this.a = wa6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        wa6 wa6Var = this.a;
        ua6 ua6Var = wa6Var.H;
        mp mpVar = wa6Var.P;
        if (i != 1 || mpVar.getInputMethodMode() == 2 || mpVar.getContentView() == null) {
            return;
        }
        wa6Var.L.removeCallbacks(ua6Var);
        ua6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
