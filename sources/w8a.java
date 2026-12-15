// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w8a extends yb5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ jaa R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w8a(jaa jaaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = jaaVar;
    }

    @Override // mg9
    public final void u0(RecyclerView recyclerView, yg9 yg9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    az3 az3Var = new az3((byte) 3, recyclerView.getContext(), this);
                    az3Var.a = i;
                    v0(az3Var);
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            default:
                try {
                    az3 az3Var2 = new az3((byte) 5, recyclerView.getContext(), this);
                    az3Var2.a = i;
                    v0(az3Var2);
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }
}
