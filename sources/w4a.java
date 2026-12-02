// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class w4a extends r85 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ i6a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w4a(i6a i6aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = i6aVar;
    }

    @Override // kc9
    public final void u0(RecyclerView recyclerView, wc9 wc9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    kx3 kx3Var = new kx3((byte) 3, recyclerView.getContext(), this);
                    kx3Var.a = i;
                    v0(kx3Var);
                    break;
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            default:
                try {
                    kx3 kx3Var2 = new kx3((byte) 5, recyclerView.getContext(), this);
                    kx3Var2.a = i;
                    v0(kx3Var2);
                    break;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
        }
    }
}
