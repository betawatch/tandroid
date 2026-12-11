// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z24 extends gb5 {
    public final /* synthetic */ y44 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z24(y44 y44Var) {
        super(8);
        this.Q = y44Var;
    }

    @Override // kf9
    public final void u0(RecyclerView recyclerView, wf9 wf9Var, int i) {
        try {
            my3 my3Var = new my3((byte) 2, recyclerView.getContext(), this);
            my3Var.a = i;
            v0(my3Var);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
