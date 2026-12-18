// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wga extends tg5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ iia R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wga(iia iiaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = iiaVar;
    }

    @Override // nn9
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    x14 x14Var = new x14((byte) 3, recyclerView.getContext(), this);
                    x14Var.a = i;
                    v0(x14Var);
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            default:
                try {
                    x14 x14Var2 = new x14((byte) 5, recyclerView.getContext(), this);
                    x14Var2.a = i;
                    v0(x14Var2);
                    break;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
        }
    }
}
