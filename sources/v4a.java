// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v4a extends s85 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ h6a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v4a(h6a h6aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = h6aVar;
    }

    @Override // jc9
    public final void u0(RecyclerView recyclerView, vc9 vc9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    kx3 kx3Var = new kx3((byte) 3, recyclerView.getContext(), this);
                    kx3Var.a = i;
                    v0(kx3Var);
                    break;
                } catch (Exception e) {
                    ae4.g(e, true);
                }
            default:
                try {
                    kx3 kx3Var2 = new kx3((byte) 5, recyclerView.getContext(), this);
                    kx3Var2.a = i;
                    v0(kx3Var2);
                    break;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
        }
    }
}
