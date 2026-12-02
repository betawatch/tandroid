// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class x14 extends r85 {
    public final /* synthetic */ w34 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x14(w34 w34Var) {
        super(8);
        this.Q = w34Var;
    }

    @Override // kc9
    public final void u0(RecyclerView recyclerView, wc9 wc9Var, int i) {
        try {
            kx3 kx3Var = new kx3((byte) 2, recyclerView.getContext(), this);
            kx3Var.a = i;
            v0(kx3Var);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
