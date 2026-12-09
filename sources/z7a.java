// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class z7a extends gb5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ m9a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z7a(m9a m9aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = m9aVar;
    }

    @Override // tf9
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    oy3 oy3Var = new oy3((byte) 3, recyclerView.getContext(), this);
                    oy3Var.a = i;
                    v0(oy3Var);
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            default:
                try {
                    oy3 oy3Var2 = new oy3((byte) 5, recyclerView.getContext(), this);
                    oy3Var2.a = i;
                    v0(oy3Var2);
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
        }
    }
}
