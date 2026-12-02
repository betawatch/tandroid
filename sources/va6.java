// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
