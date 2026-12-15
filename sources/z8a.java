// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class z8a extends ac5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ maa R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z8a(maa maaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = maaVar;
    }

    @Override // pg9
    public final void u0(RecyclerView recyclerView, bh9 bh9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    cz3 cz3Var = new cz3((byte) 3, recyclerView.getContext(), this);
                    cz3Var.a = i;
                    v0(cz3Var);
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                }
            default:
                try {
                    cz3 cz3Var2 = new cz3((byte) 5, recyclerView.getContext(), this);
                    cz3Var2.a = i;
                    v0(cz3Var2);
                    break;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
        }
    }
}
