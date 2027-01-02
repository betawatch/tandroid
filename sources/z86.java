// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z86 implements AbsListView.OnScrollListener {
    public final /* synthetic */ a96 a;

    public z86(a96 a96Var) {
        this.a = a96Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        a96 a96Var = this.a;
        y86 y86Var = a96Var.K;
        br brVar = a96Var.S;
        if (i != 1 || brVar.getInputMethodMode() == 2 || brVar.getContentView() == null) {
            return;
        }
        a96Var.O.removeCallbacks(y86Var);
        y86Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
