// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
