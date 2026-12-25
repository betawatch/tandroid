// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vk6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ wk6 a;

    public vk6(wk6 wk6Var) {
        this.a = wk6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        wk6 wk6Var = this.a;
        uk6 uk6Var = wk6Var.K;
        or orVar = wk6Var.S;
        if (i != 1 || orVar.getInputMethodMode() == 2 || orVar.getContentView() == null) {
            return;
        }
        wk6Var.O.removeCallbacks(uk6Var);
        uk6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
