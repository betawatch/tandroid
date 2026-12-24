// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xk6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ yk6 a;

    public xk6(yk6 yk6Var) {
        this.a = yk6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        yk6 yk6Var = this.a;
        wk6 wk6Var = yk6Var.K;
        or orVar = yk6Var.S;
        if (i != 1 || orVar.getInputMethodMode() == 2 || orVar.getContentView() == null) {
            return;
        }
        yk6Var.O.removeCallbacks(wk6Var);
        wk6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
