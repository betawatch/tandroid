// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class x96 implements AbsListView.OnScrollListener {
    public final /* synthetic */ y96 a;

    public x96(y96 y96Var) {
        this.a = y96Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        y96 y96Var = this.a;
        w96 w96Var = y96Var.H;
        np npVar = y96Var.P;
        if (i != 1 || npVar.getInputMethodMode() == 2 || npVar.getContentView() == null) {
            return;
        }
        y96Var.L.removeCallbacks(w96Var);
        w96Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
