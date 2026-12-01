// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y14 extends s85 {
    public final /* synthetic */ x34 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y14(x34 x34Var) {
        super(8);
        this.Q = x34Var;
    }

    @Override // jc9
    public final void u0(RecyclerView recyclerView, vc9 vc9Var, int i) {
        try {
            kx3 kx3Var = new kx3((byte) 2, recyclerView.getContext(), this);
            kx3Var.a = i;
            v0(kx3Var);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
